package androidx.databinding;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.library.R;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewbinding.ViewBinding;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

public abstract class ViewDataBinding extends BaseObservable implements ViewBinding {
   private static final int BINDING_NUMBER_START = 8;
   public static final String BINDING_TAG_PREFIX = "binding_";
   private static final CreateWeakListener CREATE_LIST_LISTENER;
   private static final CreateWeakListener CREATE_LIVE_DATA_LISTENER;
   private static final CreateWeakListener CREATE_MAP_LISTENER;
   private static final CreateWeakListener CREATE_PROPERTY_LISTENER;
   private static final int HALTED = 2;
   private static final int REBIND = 1;
   private static final CallbackRegistry.NotifierCallback<OnRebindCallback, ViewDataBinding, Void> REBIND_NOTIFIER;
   private static final int REBOUND = 3;
   private static final View.OnAttachStateChangeListener ROOT_REATTACHED_LISTENER;
   static int SDK_INT;
   private static final boolean USE_CHOREOGRAPHER;
   private static final ReferenceQueue<ViewDataBinding> sReferenceQueue;
   protected final DataBindingComponent mBindingComponent;
   private Choreographer mChoreographer;
   private ViewDataBinding mContainingBinding;
   private final Choreographer.FrameCallback mFrameCallback;
   private boolean mInLiveDataRegisterObserver;
   protected boolean mInStateFlowRegisterObserver;
   private boolean mIsExecutingPendingBindings;
   private LifecycleOwner mLifecycleOwner;
   private WeakListener[] mLocalFieldObservers;
   private OnStartListener mOnStartListener;
   private boolean mPendingRebind;
   private CallbackRegistry<OnRebindCallback, ViewDataBinding, Void> mRebindCallbacks;
   private boolean mRebindHalted;
   private final Runnable mRebindRunnable;
   private final View mRoot;
   private Handler mUIThreadHandler;

   static {
      int var0 = VERSION.SDK_INT;
      SDK_INT = var0;
      boolean var1;
      if (var0 >= 16) {
         var1 = true;
      } else {
         var1 = false;
      }

      USE_CHOREOGRAPHER = var1;
      CREATE_PROPERTY_LISTENER = new CreateWeakListener() {
         public WeakListener create(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
            return (new WeakPropertyListener(var1, var2, var3)).getListener();
         }
      };
      CREATE_LIST_LISTENER = new CreateWeakListener() {
         public WeakListener create(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
            return (new WeakListListener(var1, var2, var3)).getListener();
         }
      };
      CREATE_MAP_LISTENER = new CreateWeakListener() {
         public WeakListener create(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
            return (new WeakMapListener(var1, var2, var3)).getListener();
         }
      };
      CREATE_LIVE_DATA_LISTENER = new CreateWeakListener() {
         public WeakListener create(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
            return (new LiveDataListener(var1, var2, var3)).getListener();
         }
      };
      REBIND_NOTIFIER = new CallbackRegistry.NotifierCallback<OnRebindCallback, ViewDataBinding, Void>() {
         public void onNotifyCallback(OnRebindCallback var1, ViewDataBinding var2, int var3, Void var4) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 == 3) {
                     var1.onBound(var2);
                  }
               } else {
                  var1.onCanceled(var2);
               }
            } else if (!var1.onPreBind(var2)) {
               var2.mRebindHalted = true;
            }

         }
      };
      sReferenceQueue = new ReferenceQueue();
      if (VERSION.SDK_INT < 19) {
         ROOT_REATTACHED_LISTENER = null;
      } else {
         ROOT_REATTACHED_LISTENER = new View.OnAttachStateChangeListener() {
            public void onViewAttachedToWindow(View var1) {
               ViewDataBinding.getBinding(var1).mRebindRunnable.run();
               var1.removeOnAttachStateChangeListener(this);
            }

            public void onViewDetachedFromWindow(View var1) {
            }
         };
      }

   }

   protected ViewDataBinding(DataBindingComponent var1, View var2, int var3) {
      this.mRebindRunnable = new Runnable(this) {
         final ViewDataBinding this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            // $FF: Couldn't be decompiled
         }
      };
      this.mPendingRebind = false;
      this.mRebindHalted = false;
      this.mBindingComponent = var1;
      this.mLocalFieldObservers = new WeakListener[var3];
      this.mRoot = var2;
      if (Looper.myLooper() != null) {
         if (USE_CHOREOGRAPHER) {
            this.mChoreographer = Choreographer.getInstance();
            this.mFrameCallback = new Choreographer.FrameCallback(this) {
               final ViewDataBinding this$0;

               {
                  this.this$0 = var1;
               }

               public void doFrame(long var1) {
                  this.this$0.mRebindRunnable.run();
               }
            };
         } else {
            this.mFrameCallback = null;
            this.mUIThreadHandler = new Handler(Looper.myLooper());
         }

      } else {
         throw new IllegalStateException("DataBinding must be created in view's UI Thread");
      }
   }

   protected ViewDataBinding(Object var1, View var2, int var3) {
      this(checkAndCastToBindingComponent(var1), var2, var3);
   }

   // $FF: synthetic method
   static boolean access$202(ViewDataBinding var0, boolean var1) {
      var0.mPendingRebind = var1;
      return var1;
   }

   // $FF: synthetic method
   static void access$300() {
      processReferenceQueue();
   }

   // $FF: synthetic method
   static View access$400(ViewDataBinding var0) {
      return var0.mRoot;
   }

   // $FF: synthetic method
   static View.OnAttachStateChangeListener access$500() {
      return ROOT_REATTACHED_LISTENER;
   }

   protected static ViewDataBinding bind(Object var0, View var1, int var2) {
      return DataBindingUtil.bind(checkAndCastToBindingComponent(var0), var1, var2);
   }

   private static DataBindingComponent checkAndCastToBindingComponent(Object var0) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof DataBindingComponent) {
         return (DataBindingComponent)var0;
      } else {
         throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
      }
   }

   private void executeBindingsInternal() {
      if (this.mIsExecutingPendingBindings) {
         this.requestRebind();
      } else if (this.hasPendingBindings()) {
         this.mIsExecutingPendingBindings = true;
         this.mRebindHalted = false;
         CallbackRegistry var1 = this.mRebindCallbacks;
         if (var1 != null) {
            var1.notifyCallbacks(this, 1, (Object)null);
            if (this.mRebindHalted) {
               this.mRebindCallbacks.notifyCallbacks(this, 2, (Object)null);
            }
         }

         if (!this.mRebindHalted) {
            this.executeBindings();
            var1 = this.mRebindCallbacks;
            if (var1 != null) {
               var1.notifyCallbacks(this, 3, (Object)null);
            }
         }

         this.mIsExecutingPendingBindings = false;
      }
   }

   protected static void executeBindingsOn(ViewDataBinding var0) {
      var0.executeBindingsInternal();
   }

   private static int findIncludeIndex(String var0, int var1, IncludedLayouts var2, int var3) {
      CharSequence var4 = var0.subSequence(var0.indexOf(47) + 1, var0.length() - 2);
      String[] var5 = var2.layouts[var3];

      for(var3 = var5.length; var1 < var3; ++var1) {
         if (TextUtils.equals(var4, var5[var1])) {
            return var1;
         }
      }

      return -1;
   }

   private static int findLastMatching(ViewGroup var0, int var1) {
      String var7 = (String)var0.getChildAt(var1).getTag();
      String var8 = var7.substring(0, var7.length() - 1);
      int var4 = var8.length();
      int var5 = var0.getChildCount();
      int var2 = var1 + 1;
      int var3 = var1;

      for(var1 = var2; var1 < var5; var3 = var2) {
         View var6 = var0.getChildAt(var1);
         String var9;
         if (var6.getTag() instanceof String) {
            var9 = (String)var6.getTag();
         } else {
            var9 = null;
         }

         var2 = var3;
         if (var9 != null) {
            var2 = var3;
            if (var9.startsWith(var8)) {
               if (var9.length() == var7.length() && var9.charAt(var9.length() - 1) == '0') {
                  return var3;
               }

               var2 = var3;
               if (isNumeric(var9, var4)) {
                  var2 = var1;
               }
            }
         }

         ++var1;
      }

      return var3;
   }

   static ViewDataBinding getBinding(View var0) {
      return var0 != null ? (ViewDataBinding)var0.getTag(R.id.dataBinding) : null;
   }

   public static int getBuildSdkInt() {
      return SDK_INT;
   }

   protected static int getColorFromResource(View var0, int var1) {
      return VERSION.SDK_INT >= 23 ? var0.getContext().getColor(var1) : var0.getResources().getColor(var1);
   }

   protected static ColorStateList getColorStateListFromResource(View var0, int var1) {
      return VERSION.SDK_INT >= 23 ? var0.getContext().getColorStateList(var1) : var0.getResources().getColorStateList(var1);
   }

   protected static Drawable getDrawableFromResource(View var0, int var1) {
      return VERSION.SDK_INT >= 21 ? var0.getContext().getDrawable(var1) : var0.getResources().getDrawable(var1);
   }

   protected static <K, T> T getFrom(Map<K, T> var0, K var1) {
      return var0 == null ? null : var0.get(var1);
   }

   protected static byte getFromArray(byte[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0;
   }

   protected static char getFromArray(char[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : '\u0000';
   }

   protected static double getFromArray(double[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0.0;
   }

   protected static float getFromArray(float[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0.0F;
   }

   protected static int getFromArray(int[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0;
   }

   protected static long getFromArray(long[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0L;
   }

   protected static <T> T getFromArray(T[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : null;
   }

   protected static short getFromArray(short[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : 0;
   }

   protected static boolean getFromArray(boolean[] var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.length ? var0[var1] : false;
   }

   protected static int getFromList(SparseIntArray var0, int var1) {
      return var0 != null && var1 >= 0 ? var0.get(var1) : 0;
   }

   protected static long getFromList(SparseLongArray var0, int var1) {
      return var0 != null && var1 >= 0 ? var0.get(var1) : 0L;
   }

   protected static <T> T getFromList(LongSparseArray<T> var0, int var1) {
      return var0 != null && var1 >= 0 ? var0.get((long)var1) : null;
   }

   protected static <T> T getFromList(SparseArray<T> var0, int var1) {
      return var0 != null && var1 >= 0 ? var0.get(var1) : null;
   }

   protected static <T> T getFromList(androidx.collection.LongSparseArray<T> var0, int var1) {
      return var0 != null && var1 >= 0 ? var0.get((long)var1) : null;
   }

   protected static <T> T getFromList(List<T> var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.size() ? var0.get(var1) : null;
   }

   protected static boolean getFromList(SparseBooleanArray var0, int var1) {
      return var0 != null && var1 >= 0 ? var0.get(var1) : false;
   }

   protected static <T extends ViewDataBinding> T inflateInternal(LayoutInflater var0, int var1, ViewGroup var2, boolean var3, Object var4) {
      return DataBindingUtil.inflate(var0, var1, var2, var3, checkAndCastToBindingComponent(var4));
   }

   private static boolean isNumeric(String var0, int var1) {
      int var3 = var0.length();
      int var2 = var1;
      if (var3 == var1) {
         return false;
      } else {
         while(var2 < var3) {
            if (!Character.isDigit(var0.charAt(var2))) {
               return false;
            }

            ++var2;
         }

         return true;
      }
   }

   private static void mapBindings(DataBindingComponent var0, View var1, Object[] var2, IncludedLayouts var3, SparseIntArray var4, boolean var5) {
      if (getBinding(var1) == null) {
         Object var14 = var1.getTag();
         String var19;
         if (var14 instanceof String) {
            var19 = (String)var14;
         } else {
            var19 = null;
         }

         boolean var6;
         int var7;
         int var17;
         if (var5 && var19 != null && var19.startsWith("layout")) {
            label104: {
               var17 = var19.lastIndexOf(95);
               if (var17 > 0) {
                  ++var17;
                  if (isNumeric(var19, var17)) {
                     var7 = parseTagInt(var19, var17);
                     if (var2[var7] == null) {
                        var2[var7] = var1;
                     }

                     if (var3 == null) {
                        var7 = -1;
                     }

                     var6 = true;
                     break label104;
                  }
               }

               var7 = -1;
               var6 = false;
            }
         } else if (var19 != null && var19.startsWith("binding_")) {
            var17 = parseTagInt(var19, BINDING_NUMBER_START);
            if (var2[var17] == null) {
               var2[var17] = var1;
            }

            if (var3 == null) {
               var17 = -1;
            }

            var7 = var17;
            var6 = true;
         } else {
            var6 = false;
            var7 = -1;
         }

         if (!var6) {
            var17 = var1.getId();
            if (var17 > 0 && var4 != null) {
               var17 = var4.get(var17, -1);
               if (var17 >= 0 && var2[var17] == null) {
                  var2[var17] = var1;
               }
            }
         }

         if (var1 instanceof ViewGroup) {
            ViewGroup var16 = (ViewGroup)var1;
            int var11 = var16.getChildCount();
            var17 = 0;

            int var9;
            for(int var8 = 0; var17 < var11; var17 = var9) {
               boolean var18;
               View var21;
               label89: {
                  var21 = var16.getChildAt(var17);
                  if (var7 >= 0 && var21.getTag() instanceof String) {
                     String var15 = (String)var21.getTag();
                     if (var15.endsWith("_0") && var15.startsWith("layout") && var15.indexOf(47) > 0) {
                        var9 = findIncludeIndex(var15, var8, var3, var7);
                        if (var9 >= 0) {
                           int var12 = var3.indexes[var7][var9];
                           int var10 = var3.layoutIds[var7][var9];
                           var8 = findLastMatching(var16, var17);
                           if (var8 == var17) {
                              var2[var12] = DataBindingUtil.bind(var0, var21, var10);
                           } else {
                              int var13 = var8 - var17 + 1;
                              View[] var20 = new View[var13];

                              for(var8 = 0; var8 < var13; ++var8) {
                                 var20[var8] = var16.getChildAt(var17 + var8);
                              }

                              var2[var12] = DataBindingUtil.bind(var0, var20, var10);
                              var17 += var13 - 1;
                           }

                           var10 = var9 + 1;
                           var18 = true;
                           var9 = var17;
                           var17 = var10;
                           break label89;
                        }
                     }
                  }

                  var9 = var17;
                  var17 = var8;
                  var18 = false;
               }

               if (!var18) {
                  mapBindings(var0, var21, var2, var3, var4, false);
               }

               ++var9;
               var8 = var17;
            }
         }

      }
   }

   protected static Object[] mapBindings(DataBindingComponent var0, View var1, int var2, IncludedLayouts var3, SparseIntArray var4) {
      Object[] var5 = new Object[var2];
      mapBindings(var0, var1, var5, var3, var4, true);
      return var5;
   }

   protected static Object[] mapBindings(DataBindingComponent var0, View[] var1, int var2, IncludedLayouts var3, SparseIntArray var4) {
      Object[] var5 = new Object[var2];

      for(var2 = 0; var2 < var1.length; ++var2) {
         mapBindings(var0, var1[var2], var5, var3, var4, true);
      }

      return var5;
   }

   protected static byte parse(String var0, byte var1) {
      try {
         byte var2 = Byte.parseByte(var0);
         return var2;
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   protected static char parse(String var0, char var1) {
      return var0 != null && !var0.isEmpty() ? var0.charAt(0) : var1;
   }

   protected static double parse(String var0, double var1) {
      try {
         double var3 = Double.parseDouble(var0);
         return var3;
      } catch (NumberFormatException var5) {
         return var1;
      }
   }

   protected static float parse(String var0, float var1) {
      try {
         float var2 = Float.parseFloat(var0);
         return var2;
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   protected static int parse(String var0, int var1) {
      try {
         int var2 = Integer.parseInt(var0);
         return var2;
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   protected static long parse(String var0, long var1) {
      try {
         long var3 = Long.parseLong(var0);
         return var3;
      } catch (NumberFormatException var5) {
         return var1;
      }
   }

   protected static short parse(String var0, short var1) {
      try {
         short var2 = Short.parseShort(var0);
         return var2;
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   protected static boolean parse(String var0, boolean var1) {
      return var0 == null ? var1 : Boolean.parseBoolean(var0);
   }

   private static int parseTagInt(String var0, int var1) {
      int var3 = var0.length();

      int var2;
      for(var2 = 0; var1 < var3; ++var1) {
         var2 = var2 * 10 + (var0.charAt(var1) - 48);
      }

      return var2;
   }

   private static void processReferenceQueue() {
      while(true) {
         Reference var0 = sReferenceQueue.poll();
         if (var0 == null) {
            return;
         }

         if (var0 instanceof WeakListener) {
            ((WeakListener)var0).unregister();
         }
      }
   }

   protected static byte safeUnbox(Byte var0) {
      byte var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static char safeUnbox(Character var0) {
      char var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static double safeUnbox(Double var0) {
      double var1;
      if (var0 == null) {
         var1 = 0.0;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static float safeUnbox(Float var0) {
      float var1;
      if (var0 == null) {
         var1 = 0.0F;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static int safeUnbox(Integer var0) {
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static long safeUnbox(Long var0) {
      long var1;
      if (var0 == null) {
         var1 = 0L;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static short safeUnbox(Short var0) {
      short var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static boolean safeUnbox(Boolean var0) {
      boolean var1;
      if (var0 == null) {
         var1 = false;
      } else {
         var1 = var0;
      }

      return var1;
   }

   protected static void setBindingInverseListener(ViewDataBinding var0, InverseBindingListener var1, PropertyChangedInverseListener var2) {
      if (var1 != var2) {
         if (var1 != null) {
            var0.removeOnPropertyChangedCallback((PropertyChangedInverseListener)var1);
         }

         if (var2 != null) {
            var0.addOnPropertyChangedCallback(var2);
         }
      }

   }

   protected static <T> void setTo(LongSparseArray<T> var0, int var1, T var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.put((long)var1, var2);
      }

   }

   protected static <T> void setTo(SparseArray<T> var0, int var1, T var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.put(var1, var2);
      }

   }

   protected static void setTo(SparseBooleanArray var0, int var1, boolean var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.put(var1, var2);
      }

   }

   protected static void setTo(SparseIntArray var0, int var1, int var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.put(var1, var2);
      }

   }

   protected static void setTo(SparseLongArray var0, int var1, long var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.put(var1, var2);
      }

   }

   protected static <T> void setTo(androidx.collection.LongSparseArray<T> var0, int var1, T var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.put((long)var1, var2);
      }

   }

   protected static <T> void setTo(List<T> var0, int var1, T var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.size()) {
         var0.set(var1, var2);
      }

   }

   protected static <K, T> void setTo(Map<K, T> var0, K var1, T var2) {
      if (var0 != null) {
         var0.put(var1, var2);
      }
   }

   protected static void setTo(byte[] var0, int var1, byte var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(char[] var0, int var1, char var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(double[] var0, int var1, double var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(float[] var0, int var1, float var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(int[] var0, int var1, int var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(long[] var0, int var1, long var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static <T> void setTo(T[] var0, int var1, T var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(short[] var0, int var1, short var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   protected static void setTo(boolean[] var0, int var1, boolean var2) {
      if (var0 != null && var1 >= 0 && var1 < var0.length) {
         var0[var1] = var2;
      }

   }

   public void addOnRebindCallback(OnRebindCallback var1) {
      if (this.mRebindCallbacks == null) {
         this.mRebindCallbacks = new CallbackRegistry(REBIND_NOTIFIER);
      }

      this.mRebindCallbacks.add(var1);
   }

   protected void ensureBindingComponentIsNotNull(Class<?> var1) {
      if (this.mBindingComponent == null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Required DataBindingComponent is null in class ");
         var2.append(this.getClass().getSimpleName());
         var2.append(". A BindingAdapter in ");
         var2.append(var1.getCanonicalName());
         var2.append(" is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
         throw new IllegalStateException(var2.toString());
      }
   }

   protected abstract void executeBindings();

   public void executePendingBindings() {
      ViewDataBinding var1 = this.mContainingBinding;
      if (var1 == null) {
         this.executeBindingsInternal();
      } else {
         var1.executePendingBindings();
      }

   }

   void forceExecuteBindings() {
      this.executeBindings();
   }

   public LifecycleOwner getLifecycleOwner() {
      return this.mLifecycleOwner;
   }

   protected Object getObservedField(int var1) {
      WeakListener var2 = this.mLocalFieldObservers[var1];
      return var2 == null ? null : var2.getTarget();
   }

   public View getRoot() {
      return this.mRoot;
   }

   protected void handleFieldChange(int var1, Object var2, int var3) {
      if (!this.mInLiveDataRegisterObserver && !this.mInStateFlowRegisterObserver && this.onFieldChange(var1, var2, var3)) {
         this.requestRebind();
      }

   }

   public abstract boolean hasPendingBindings();

   public abstract void invalidateAll();

   protected abstract boolean onFieldChange(int var1, Object var2, int var3);

   protected void registerTo(int var1, Object var2, CreateWeakListener var3) {
      if (var2 != null) {
         WeakListener var5 = this.mLocalFieldObservers[var1];
         WeakListener var4 = var5;
         if (var5 == null) {
            WeakListener var7 = var3.create(this, var1, sReferenceQueue);
            this.mLocalFieldObservers[var1] = var7;
            LifecycleOwner var6 = this.mLifecycleOwner;
            var4 = var7;
            if (var6 != null) {
               var7.setLifecycleOwner(var6);
               var4 = var7;
            }
         }

         var4.setTarget(var2);
      }
   }

   public void removeOnRebindCallback(OnRebindCallback var1) {
      CallbackRegistry var2 = this.mRebindCallbacks;
      if (var2 != null) {
         var2.remove(var1);
      }

   }

   protected void requestRebind() {
      Throwable var10000;
      boolean var10001;
      label199: {
         ViewDataBinding var1 = this.mContainingBinding;
         if (var1 != null) {
            var1.requestRebind();
         } else {
            LifecycleOwner var14 = this.mLifecycleOwner;
            if (var14 != null && !var14.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
               return;
            }

            synchronized(this){}

            try {
               if (this.mPendingRebind) {
                  return;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label199;
            }

            try {
               this.mPendingRebind = true;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label199;
            }

            if (USE_CHOREOGRAPHER) {
               this.mChoreographer.postFrameCallback(this.mFrameCallback);
            } else {
               this.mUIThreadHandler.post(this.mRebindRunnable);
            }
         }

         return;
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            continue;
         }
      }
   }

   protected void setContainedBinding(ViewDataBinding var1) {
      if (var1 != null) {
         var1.mContainingBinding = this;
      }

   }

   public void setLifecycleOwner(LifecycleOwner var1) {
      if (var1 instanceof Fragment) {
         Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
      }

      LifecycleOwner var4 = this.mLifecycleOwner;
      if (var4 != var1) {
         if (var4 != null) {
            var4.getLifecycle().removeObserver(this.mOnStartListener);
         }

         this.mLifecycleOwner = var1;
         if (var1 != null) {
            if (this.mOnStartListener == null) {
               this.mOnStartListener = new OnStartListener(this);
            }

            var1.getLifecycle().addObserver(this.mOnStartListener);
         }

         WeakListener[] var5 = this.mLocalFieldObservers;
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            WeakListener var6 = var5[var2];
            if (var6 != null) {
               var6.setLifecycleOwner(var1);
            }
         }

      }
   }

   protected void setRootTag(View var1) {
      var1.setTag(R.id.dataBinding, this);
   }

   protected void setRootTag(View[] var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1[var2].setTag(R.id.dataBinding, this);
      }

   }

   public abstract boolean setVariable(int var1, Object var2);

   public void unbind() {
      WeakListener[] var3 = this.mLocalFieldObservers;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         WeakListener var4 = var3[var1];
         if (var4 != null) {
            var4.unregister();
         }
      }

   }

   protected boolean unregisterFrom(int var1) {
      WeakListener var2 = this.mLocalFieldObservers[var1];
      return var2 != null ? var2.unregister() : false;
   }

   protected boolean updateLiveDataRegistration(int var1, LiveData<?> var2) {
      this.mInLiveDataRegisterObserver = true;

      boolean var3;
      try {
         var3 = this.updateRegistration(var1, var2, CREATE_LIVE_DATA_LISTENER);
      } finally {
         this.mInLiveDataRegisterObserver = false;
      }

      return var3;
   }

   protected boolean updateRegistration(int var1, Observable var2) {
      return this.updateRegistration(var1, var2, CREATE_PROPERTY_LISTENER);
   }

   protected boolean updateRegistration(int var1, ObservableList var2) {
      return this.updateRegistration(var1, var2, CREATE_LIST_LISTENER);
   }

   protected boolean updateRegistration(int var1, ObservableMap var2) {
      return this.updateRegistration(var1, var2, CREATE_MAP_LISTENER);
   }

   protected boolean updateRegistration(int var1, Object var2, CreateWeakListener var3) {
      if (var2 == null) {
         return this.unregisterFrom(var1);
      } else {
         WeakListener var4 = this.mLocalFieldObservers[var1];
         if (var4 == null) {
            this.registerTo(var1, var2, var3);
            return true;
         } else if (var4.getTarget() == var2) {
            return false;
         } else {
            this.unregisterFrom(var1);
            this.registerTo(var1, var2, var3);
            return true;
         }
      }
   }

   protected static class IncludedLayouts {
      public final int[][] indexes;
      public final int[][] layoutIds;
      public final String[][] layouts;

      public IncludedLayouts(int var1) {
         this.layouts = new String[var1][];
         this.indexes = new int[var1][];
         this.layoutIds = new int[var1][];
      }

      public void setIncludes(int var1, String[] var2, int[] var3, int[] var4) {
         this.layouts[var1] = var2;
         this.indexes[var1] = var3;
         this.layoutIds[var1] = var4;
      }
   }

   private static class LiveDataListener implements Observer, ObservableReference<LiveData<?>> {
      WeakReference<LifecycleOwner> mLifecycleOwnerRef = null;
      final WeakListener<LiveData<?>> mListener;

      public LiveDataListener(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
         this.mListener = new WeakListener(var1, var2, this, var3);
      }

      private LifecycleOwner getLifecycleOwner() {
         WeakReference var1 = this.mLifecycleOwnerRef;
         return var1 == null ? null : (LifecycleOwner)var1.get();
      }

      public void addListener(LiveData<?> var1) {
         LifecycleOwner var2 = this.getLifecycleOwner();
         if (var2 != null) {
            var1.observe(var2, this);
         }

      }

      public WeakListener<LiveData<?>> getListener() {
         return this.mListener;
      }

      public void onChanged(Object var1) {
         ViewDataBinding var2 = this.mListener.getBinder();
         if (var2 != null) {
            var2.handleFieldChange(this.mListener.mLocalFieldId, this.mListener.getTarget(), 0);
         }

      }

      public void removeListener(LiveData<?> var1) {
         var1.removeObserver(this);
      }

      public void setLifecycleOwner(LifecycleOwner var1) {
         LifecycleOwner var2 = this.getLifecycleOwner();
         LiveData var3 = (LiveData)this.mListener.getTarget();
         if (var3 != null) {
            if (var2 != null) {
               var3.removeObserver(this);
            }

            if (var1 != null) {
               var3.observe(var1, this);
            }
         }

         if (var1 != null) {
            this.mLifecycleOwnerRef = new WeakReference(var1);
         }

      }
   }

   static class OnStartListener implements LifecycleObserver {
      final WeakReference<ViewDataBinding> mBinding;

      private OnStartListener(ViewDataBinding var1) {
         this.mBinding = new WeakReference(var1);
      }

      // $FF: synthetic method
      OnStartListener(ViewDataBinding var1, Object var2) {
         this(var1);
      }

      @OnLifecycleEvent(Lifecycle.Event.ON_START)
      public void onStart() {
         ViewDataBinding var1 = (ViewDataBinding)this.mBinding.get();
         if (var1 != null) {
            var1.executePendingBindings();
         }

      }
   }

   protected abstract static class PropertyChangedInverseListener extends Observable.OnPropertyChangedCallback implements InverseBindingListener {
      final int mPropertyId;

      public PropertyChangedInverseListener(int var1) {
         this.mPropertyId = var1;
      }

      public void onPropertyChanged(Observable var1, int var2) {
         if (var2 == this.mPropertyId || var2 == 0) {
            this.onChange();
         }

      }
   }

   private static class WeakListListener extends ObservableList.OnListChangedCallback implements ObservableReference<ObservableList> {
      final WeakListener<ObservableList> mListener;

      public WeakListListener(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
         this.mListener = new WeakListener(var1, var2, this, var3);
      }

      public void addListener(ObservableList var1) {
         var1.addOnListChangedCallback(this);
      }

      public WeakListener<ObservableList> getListener() {
         return this.mListener;
      }

      public void onChanged(ObservableList var1) {
         ViewDataBinding var2 = this.mListener.getBinder();
         if (var2 != null) {
            ObservableList var3 = (ObservableList)this.mListener.getTarget();
            if (var3 == var1) {
               var2.handleFieldChange(this.mListener.mLocalFieldId, var3, 0);
            }
         }
      }

      public void onItemRangeChanged(ObservableList var1, int var2, int var3) {
         this.onChanged(var1);
      }

      public void onItemRangeInserted(ObservableList var1, int var2, int var3) {
         this.onChanged(var1);
      }

      public void onItemRangeMoved(ObservableList var1, int var2, int var3, int var4) {
         this.onChanged(var1);
      }

      public void onItemRangeRemoved(ObservableList var1, int var2, int var3) {
         this.onChanged(var1);
      }

      public void removeListener(ObservableList var1) {
         var1.removeOnListChangedCallback(this);
      }

      public void setLifecycleOwner(LifecycleOwner var1) {
      }
   }

   private static class WeakMapListener extends ObservableMap.OnMapChangedCallback implements ObservableReference<ObservableMap> {
      final WeakListener<ObservableMap> mListener;

      public WeakMapListener(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
         this.mListener = new WeakListener(var1, var2, this, var3);
      }

      public void addListener(ObservableMap var1) {
         var1.addOnMapChangedCallback(this);
      }

      public WeakListener<ObservableMap> getListener() {
         return this.mListener;
      }

      public void onMapChanged(ObservableMap var1, Object var2) {
         ViewDataBinding var3 = this.mListener.getBinder();
         if (var3 != null && var1 == this.mListener.getTarget()) {
            var3.handleFieldChange(this.mListener.mLocalFieldId, var1, 0);
         }

      }

      public void removeListener(ObservableMap var1) {
         var1.removeOnMapChangedCallback(this);
      }

      public void setLifecycleOwner(LifecycleOwner var1) {
      }
   }

   private static class WeakPropertyListener extends Observable.OnPropertyChangedCallback implements ObservableReference<Observable> {
      final WeakListener<Observable> mListener;

      public WeakPropertyListener(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
         this.mListener = new WeakListener(var1, var2, this, var3);
      }

      public void addListener(Observable var1) {
         var1.addOnPropertyChangedCallback(this);
      }

      public WeakListener<Observable> getListener() {
         return this.mListener;
      }

      public void onPropertyChanged(Observable var1, int var2) {
         ViewDataBinding var3 = this.mListener.getBinder();
         if (var3 != null) {
            if ((Observable)this.mListener.getTarget() == var1) {
               var3.handleFieldChange(this.mListener.mLocalFieldId, var1, var2);
            }
         }
      }

      public void removeListener(Observable var1) {
         var1.removeOnPropertyChangedCallback(this);
      }

      public void setLifecycleOwner(LifecycleOwner var1) {
      }
   }
}
