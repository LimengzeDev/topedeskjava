package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.collection.ArraySet;
import androidx.collection.LongSparseArray;
import androidx.core.util.Preconditions;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;

public abstract class FragmentStateAdapter extends RecyclerView.Adapter<FragmentViewHolder> implements StatefulAdapter {
   private static final long GRACE_WINDOW_TIME_MS = 10000L;
   private static final String KEY_PREFIX_FRAGMENT = "f#";
   private static final String KEY_PREFIX_STATE = "s#";
   final FragmentManager mFragmentManager;
   private FragmentMaxLifecycleEnforcer mFragmentMaxLifecycleEnforcer;
   final LongSparseArray<Fragment> mFragments;
   private boolean mHasStaleFragments;
   boolean mIsInGracePeriod;
   private final LongSparseArray<Integer> mItemIdToViewHolder;
   final Lifecycle mLifecycle;
   private final LongSparseArray<Fragment.SavedState> mSavedStates;

   public FragmentStateAdapter(Fragment var1) {
      this(var1.getChildFragmentManager(), var1.getLifecycle());
   }

   public FragmentStateAdapter(FragmentActivity var1) {
      this(var1.getSupportFragmentManager(), var1.getLifecycle());
   }

   public FragmentStateAdapter(FragmentManager var1, Lifecycle var2) {
      this.mFragments = new LongSparseArray();
      this.mSavedStates = new LongSparseArray();
      this.mItemIdToViewHolder = new LongSparseArray();
      this.mIsInGracePeriod = false;
      this.mHasStaleFragments = false;
      this.mFragmentManager = var1;
      this.mLifecycle = var2;
      super.setHasStableIds(true);
   }

   private static String createKey(String var0, long var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append(var1);
      return var3.toString();
   }

   private void ensureFragment(int var1) {
      long var2 = this.getItemId(var1);
      if (!this.mFragments.containsKey(var2)) {
         Fragment var4 = this.createFragment(var1);
         var4.setInitialSavedState((Fragment.SavedState)this.mSavedStates.get(var2));
         this.mFragments.put(var2, var4);
      }

   }

   private boolean isFragmentViewBound(long var1) {
      boolean var4 = this.mItemIdToViewHolder.containsKey(var1);
      boolean var3 = true;
      if (var4) {
         return true;
      } else {
         Fragment var5 = (Fragment)this.mFragments.get(var1);
         if (var5 == null) {
            return false;
         } else {
            View var6 = var5.getView();
            if (var6 == null) {
               return false;
            } else {
               if (var6.getParent() == null) {
                  var3 = false;
               }

               return var3;
            }
         }
      }
   }

   private static boolean isValidKey(String var0, String var1) {
      boolean var2;
      if (var0.startsWith(var1) && var0.length() > var1.length()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private Long itemForViewHolder(int var1) {
      Long var3 = null;

      Long var4;
      for(int var2 = 0; var2 < this.mItemIdToViewHolder.size(); var3 = var4) {
         var4 = var3;
         if ((Integer)this.mItemIdToViewHolder.valueAt(var2) == var1) {
            if (var3 != null) {
               throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
            }

            var4 = this.mItemIdToViewHolder.keyAt(var2);
         }

         ++var2;
      }

      return var3;
   }

   private static long parseIdFromKey(String var0, String var1) {
      return Long.parseLong(var0.substring(var1.length()));
   }

   private void removeFragment(long var1) {
      Fragment var4 = (Fragment)this.mFragments.get(var1);
      if (var4 != null) {
         if (var4.getView() != null) {
            ViewParent var3 = var4.getView().getParent();
            if (var3 != null) {
               ((FrameLayout)var3).removeAllViews();
            }
         }

         if (!this.containsItem(var1)) {
            this.mSavedStates.remove(var1);
         }

         if (!var4.isAdded()) {
            this.mFragments.remove(var1);
         } else if (this.shouldDelayFragmentTransactions()) {
            this.mHasStaleFragments = true;
         } else {
            if (var4.isAdded() && this.containsItem(var1)) {
               this.mSavedStates.put(var1, this.mFragmentManager.saveFragmentInstanceState(var4));
            }

            this.mFragmentManager.beginTransaction().remove(var4).commitNow();
            this.mFragments.remove(var1);
         }
      }
   }

   private void scheduleGracePeriodEnd() {
      Handler var1 = new Handler(Looper.getMainLooper());
      Runnable var2 = new Runnable(this) {
         final FragmentStateAdapter this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mIsInGracePeriod = false;
            this.this$0.gcFragments();
         }
      };
      this.mLifecycle.addObserver(new LifecycleEventObserver(this, var1, var2) {
         final FragmentStateAdapter this$0;
         final Handler val$handler;
         final Runnable val$runnable;

         {
            this.this$0 = var1;
            this.val$handler = var2;
            this.val$runnable = var3;
         }

         public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
            if (var2 == Lifecycle.Event.ON_DESTROY) {
               this.val$handler.removeCallbacks(this.val$runnable);
               var1.getLifecycle().removeObserver(this);
            }

         }
      });
      var1.postDelayed(var2, 10000L);
   }

   private void scheduleViewAttach(Fragment var1, FrameLayout var2) {
      this.mFragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks(this, var1, var2) {
         final FragmentStateAdapter this$0;
         final FrameLayout val$container;
         final Fragment val$fragment;

         {
            this.this$0 = var1;
            this.val$fragment = var2;
            this.val$container = var3;
         }

         public void onFragmentViewCreated(FragmentManager var1, Fragment var2, View var3, Bundle var4) {
            if (var2 == this.val$fragment) {
               var1.unregisterFragmentLifecycleCallbacks(this);
               this.this$0.addViewToContainer(var3, this.val$container);
            }

         }
      }, false);
   }

   void addViewToContainer(View var1, FrameLayout var2) {
      if (var2.getChildCount() <= 1) {
         if (var1.getParent() != var2) {
            if (var2.getChildCount() > 0) {
               var2.removeAllViews();
            }

            if (var1.getParent() != null) {
               ((ViewGroup)var1.getParent()).removeView(var1);
            }

            var2.addView(var1);
         }
      } else {
         throw new IllegalStateException("Design assumption violated.");
      }
   }

   public boolean containsItem(long var1) {
      boolean var3;
      if (var1 >= 0L && var1 < (long)this.getItemCount()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public abstract Fragment createFragment(int var1);

   void gcFragments() {
      if (this.mHasStaleFragments && !this.shouldDelayFragmentTransactions()) {
         ArraySet var5 = new ArraySet();
         byte var2 = 0;

         int var1;
         long var3;
         for(var1 = 0; var1 < this.mFragments.size(); ++var1) {
            var3 = this.mFragments.keyAt(var1);
            if (!this.containsItem(var3)) {
               var5.add(var3);
               this.mItemIdToViewHolder.remove(var3);
            }
         }

         if (!this.mIsInGracePeriod) {
            this.mHasStaleFragments = false;

            for(var1 = var2; var1 < this.mFragments.size(); ++var1) {
               var3 = this.mFragments.keyAt(var1);
               if (!this.isFragmentViewBound(var3)) {
                  var5.add(var3);
               }
            }
         }

         Iterator var6 = var5.iterator();

         while(var6.hasNext()) {
            this.removeFragment((Long)var6.next());
         }
      }

   }

   public long getItemId(int var1) {
      return (long)var1;
   }

   public void onAttachedToRecyclerView(RecyclerView var1) {
      boolean var2;
      if (this.mFragmentMaxLifecycleEnforcer == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2);
      FragmentMaxLifecycleEnforcer var3 = new FragmentMaxLifecycleEnforcer(this);
      this.mFragmentMaxLifecycleEnforcer = var3;
      var3.register(var1);
   }

   public final void onBindViewHolder(FragmentViewHolder var1, int var2) {
      long var4 = var1.getItemId();
      int var3 = var1.getContainer().getId();
      Long var6 = this.itemForViewHolder(var3);
      if (var6 != null && var6 != var4) {
         this.removeFragment(var6);
         this.mItemIdToViewHolder.remove(var6);
      }

      this.mItemIdToViewHolder.put(var4, var3);
      this.ensureFragment(var2);
      FrameLayout var7 = var1.getContainer();
      if (ViewCompat.isAttachedToWindow(var7)) {
         if (var7.getParent() != null) {
            throw new IllegalStateException("Design assumption violated.");
         }

         var7.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this, var7, var1) {
            final FragmentStateAdapter this$0;
            final FrameLayout val$container;
            final FragmentViewHolder val$holder;

            {
               this.this$0 = var1;
               this.val$container = var2;
               this.val$holder = var3;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               if (this.val$container.getParent() != null) {
                  this.val$container.removeOnLayoutChangeListener(this);
                  this.this$0.placeFragmentInViewHolder(this.val$holder);
               }

            }
         });
      }

      this.gcFragments();
   }

   public final FragmentViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return FragmentViewHolder.create(var1);
   }

   public void onDetachedFromRecyclerView(RecyclerView var1) {
      this.mFragmentMaxLifecycleEnforcer.unregister(var1);
      this.mFragmentMaxLifecycleEnforcer = null;
   }

   public final boolean onFailedToRecycleView(FragmentViewHolder var1) {
      return true;
   }

   public final void onViewAttachedToWindow(FragmentViewHolder var1) {
      this.placeFragmentInViewHolder(var1);
      this.gcFragments();
   }

   public final void onViewRecycled(FragmentViewHolder var1) {
      Long var2 = this.itemForViewHolder(var1.getContainer().getId());
      if (var2 != null) {
         this.removeFragment(var2);
         this.mItemIdToViewHolder.remove(var2);
      }

   }

   void placeFragmentInViewHolder(FragmentViewHolder var1) {
      Fragment var2 = (Fragment)this.mFragments.get(var1.getItemId());
      if (var2 != null) {
         FrameLayout var4 = var1.getContainer();
         View var3 = var2.getView();
         if (!var2.isAdded() && var3 != null) {
            throw new IllegalStateException("Design assumption violated.");
         } else if (var2.isAdded() && var3 == null) {
            this.scheduleViewAttach(var2, var4);
         } else if (var2.isAdded() && var3.getParent() != null) {
            if (var3.getParent() != var4) {
               this.addViewToContainer(var3, var4);
            }

         } else if (var2.isAdded()) {
            this.addViewToContainer(var3, var4);
         } else {
            if (!this.shouldDelayFragmentTransactions()) {
               this.scheduleViewAttach(var2, var4);
               FragmentTransaction var5 = this.mFragmentManager.beginTransaction();
               StringBuilder var6 = new StringBuilder();
               var6.append("f");
               var6.append(var1.getItemId());
               var5.add(var2, var6.toString()).setMaxLifecycle(var2, Lifecycle.State.STARTED).commitNow();
               this.mFragmentMaxLifecycleEnforcer.updateFragmentMaxLifecycle(false);
            } else {
               if (this.mFragmentManager.isDestroyed()) {
                  return;
               }

               this.mLifecycle.addObserver(new LifecycleEventObserver(this, var1) {
                  final FragmentStateAdapter this$0;
                  final FragmentViewHolder val$holder;

                  {
                     this.this$0 = var1;
                     this.val$holder = var2;
                  }

                  public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
                     if (!this.this$0.shouldDelayFragmentTransactions()) {
                        var1.getLifecycle().removeObserver(this);
                        if (ViewCompat.isAttachedToWindow(this.val$holder.getContainer())) {
                           this.this$0.placeFragmentInViewHolder(this.val$holder);
                        }

                     }
                  }
               });
            }

         }
      } else {
         throw new IllegalStateException("Design assumption violated.");
      }
   }

   public final void restoreState(Parcelable var1) {
      if (this.mSavedStates.isEmpty() && this.mFragments.isEmpty()) {
         Bundle var4 = (Bundle)var1;
         if (var4.getClassLoader() == null) {
            var4.setClassLoader(this.getClass().getClassLoader());
         }

         Iterator var6 = var4.keySet().iterator();

         while(var6.hasNext()) {
            String var5 = (String)var6.next();
            long var2;
            if (isValidKey(var5, "f#")) {
               var2 = parseIdFromKey(var5, "f#");
               Fragment var8 = this.mFragmentManager.getFragment(var4, var5);
               this.mFragments.put(var2, var8);
            } else {
               if (!isValidKey(var5, "s#")) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Unexpected key in savedState: ");
                  var7.append(var5);
                  throw new IllegalArgumentException(var7.toString());
               }

               var2 = parseIdFromKey(var5, "s#");
               Fragment.SavedState var9 = (Fragment.SavedState)var4.getParcelable(var5);
               if (this.containsItem(var2)) {
                  this.mSavedStates.put(var2, var9);
               }
            }
         }

         if (!this.mFragments.isEmpty()) {
            this.mHasStaleFragments = true;
            this.mIsInGracePeriod = true;
            this.gcFragments();
            this.scheduleGracePeriodEnd();
         }

      } else {
         throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
      }
   }

   public final Parcelable saveState() {
      Bundle var7 = new Bundle(this.mFragments.size() + this.mSavedStates.size());
      byte var3 = 0;
      int var1 = 0;

      while(true) {
         int var2 = var3;
         long var4;
         if (var1 >= this.mFragments.size()) {
            for(; var2 < this.mSavedStates.size(); ++var2) {
               var4 = this.mSavedStates.keyAt(var2);
               if (this.containsItem(var4)) {
                  var7.putParcelable(createKey("s#", var4), (Parcelable)this.mSavedStates.get(var4));
               }
            }

            return var7;
         }

         var4 = this.mFragments.keyAt(var1);
         Fragment var6 = (Fragment)this.mFragments.get(var4);
         if (var6 != null && var6.isAdded()) {
            String var8 = createKey("f#", var4);
            this.mFragmentManager.putFragment(var7, var8, var6);
         }

         ++var1;
      }
   }

   public final void setHasStableIds(boolean var1) {
      throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
   }

   boolean shouldDelayFragmentTransactions() {
      return this.mFragmentManager.isStateSaved();
   }

   private abstract static class DataSetChangeObserver extends RecyclerView.AdapterDataObserver {
      private DataSetChangeObserver() {
      }

      // $FF: synthetic method
      DataSetChangeObserver(Object var1) {
         this();
      }

      public abstract void onChanged();

      public final void onItemRangeChanged(int var1, int var2) {
         this.onChanged();
      }

      public final void onItemRangeChanged(int var1, int var2, Object var3) {
         this.onChanged();
      }

      public final void onItemRangeInserted(int var1, int var2) {
         this.onChanged();
      }

      public final void onItemRangeMoved(int var1, int var2, int var3) {
         this.onChanged();
      }

      public final void onItemRangeRemoved(int var1, int var2) {
         this.onChanged();
      }
   }

   class FragmentMaxLifecycleEnforcer {
      private RecyclerView.AdapterDataObserver mDataObserver;
      private LifecycleEventObserver mLifecycleObserver;
      private ViewPager2.OnPageChangeCallback mPageChangeCallback;
      private long mPrimaryItemId;
      private ViewPager2 mViewPager;
      final FragmentStateAdapter this$0;

      FragmentMaxLifecycleEnforcer(FragmentStateAdapter var1) {
         this.this$0 = var1;
         this.mPrimaryItemId = -1L;
      }

      private ViewPager2 inferViewPager(RecyclerView var1) {
         ViewParent var3 = var1.getParent();
         if (var3 instanceof ViewPager2) {
            return (ViewPager2)var3;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Expected ViewPager2 instance. Got: ");
            var2.append(var3);
            throw new IllegalStateException(var2.toString());
         }
      }

      void register(RecyclerView var1) {
         this.mViewPager = this.inferViewPager(var1);
         ViewPager2.OnPageChangeCallback var2 = new ViewPager2.OnPageChangeCallback(this) {
            final FragmentMaxLifecycleEnforcer this$1;

            {
               this.this$1 = var1;
            }

            public void onPageScrollStateChanged(int var1) {
               this.this$1.updateFragmentMaxLifecycle(false);
            }

            public void onPageSelected(int var1) {
               this.this$1.updateFragmentMaxLifecycle(false);
            }
         };
         this.mPageChangeCallback = var2;
         this.mViewPager.registerOnPageChangeCallback(var2);
         DataSetChangeObserver var3 = new DataSetChangeObserver(this) {
            final FragmentMaxLifecycleEnforcer this$1;

            {
               this.this$1 = var1;
            }

            public void onChanged() {
               this.this$1.updateFragmentMaxLifecycle(true);
            }
         };
         this.mDataObserver = var3;
         this.this$0.registerAdapterDataObserver(var3);
         this.mLifecycleObserver = new LifecycleEventObserver(this) {
            final FragmentMaxLifecycleEnforcer this$1;

            {
               this.this$1 = var1;
            }

            public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
               this.this$1.updateFragmentMaxLifecycle(false);
            }
         };
         this.this$0.mLifecycle.addObserver(this.mLifecycleObserver);
      }

      void unregister(RecyclerView var1) {
         this.inferViewPager(var1).unregisterOnPageChangeCallback(this.mPageChangeCallback);
         this.this$0.unregisterAdapterDataObserver(this.mDataObserver);
         this.this$0.mLifecycle.removeObserver(this.mLifecycleObserver);
         this.mViewPager = null;
      }

      void updateFragmentMaxLifecycle(boolean var1) {
         if (!this.this$0.shouldDelayFragmentTransactions()) {
            if (this.mViewPager.getScrollState() == 0) {
               if (!this.this$0.mFragments.isEmpty() && this.this$0.getItemCount() != 0) {
                  int var2 = this.mViewPager.getCurrentItem();
                  if (var2 >= this.this$0.getItemCount()) {
                     return;
                  }

                  long var3 = this.this$0.getItemId(var2);
                  if (var3 == this.mPrimaryItemId && !var1) {
                     return;
                  }

                  Fragment var5 = (Fragment)this.this$0.mFragments.get(var3);
                  if (var5 != null && var5.isAdded()) {
                     this.mPrimaryItemId = var3;
                     FragmentTransaction var7 = this.this$0.mFragmentManager.beginTransaction();
                     var5 = null;

                     for(var2 = 0; var2 < this.this$0.mFragments.size(); ++var2) {
                        var3 = this.this$0.mFragments.keyAt(var2);
                        Fragment var6 = (Fragment)this.this$0.mFragments.valueAt(var2);
                        if (var6.isAdded()) {
                           if (var3 != this.mPrimaryItemId) {
                              var7.setMaxLifecycle(var6, Lifecycle.State.STARTED);
                           } else {
                              var5 = var6;
                           }

                           if (var3 == this.mPrimaryItemId) {
                              var1 = true;
                           } else {
                              var1 = false;
                           }

                           var6.setMenuVisibility(var1);
                        }
                     }

                     if (var5 != null) {
                        var7.setMaxLifecycle(var5, Lifecycle.State.RESUMED);
                     }

                     if (!var7.isEmpty()) {
                        var7.commitNow();
                     }
                  }
               }

            }
         }
      }
   }
}
