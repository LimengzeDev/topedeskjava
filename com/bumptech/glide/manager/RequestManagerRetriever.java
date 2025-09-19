package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import android.os.Build.VERSION;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

public class RequestManagerRetriever implements Handler.Callback {
   private static final RequestManagerFactory DEFAULT_FACTORY = new RequestManagerFactory() {
      public RequestManager build(Glide var1, Lifecycle var2, RequestManagerTreeNode var3, Context var4) {
         return new RequestManager(var1, var2, var3, var4);
      }
   };
   static final String FRAGMENT_TAG = "com.bumptech.glide.manager";
   private volatile RequestManager applicationManager;
   private final RequestManagerFactory factory;
   private final FrameWaiter frameWaiter;
   private final LifecycleRequestManagerRetriever lifecycleRequestManagerRetriever;
   private final ArrayMap<View, Fragment> tempViewToSupportFragment = new ArrayMap();

   public RequestManagerRetriever(RequestManagerFactory var1) {
      if (var1 == null) {
         var1 = DEFAULT_FACTORY;
      }

      this.factory = var1;
      this.lifecycleRequestManagerRetriever = new LifecycleRequestManagerRetriever(var1);
      this.frameWaiter = buildFrameWaiter();
   }

   private static void assertNotDestroyed(Activity var0) {
      if (VERSION.SDK_INT >= 17 && var0.isDestroyed()) {
         throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
      }
   }

   private static FrameWaiter buildFrameWaiter() {
      return (FrameWaiter)(HardwareConfigState.HARDWARE_BITMAPS_SUPPORTED && HardwareConfigState.BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED ? new FirstFrameWaiter() : new DoNothingFirstFrameWaiter());
   }

   private static Activity findActivity(Context var0) {
      if (var0 instanceof Activity) {
         return (Activity)var0;
      } else {
         return var0 instanceof ContextWrapper ? findActivity(((ContextWrapper)var0).getBaseContext()) : null;
      }
   }

   private static void findAllSupportFragmentsWithViews(Collection<Fragment> var0, Map<View, Fragment> var1) {
      if (var0 != null) {
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            Fragment var2 = (Fragment)var3.next();
            if (var2 != null && var2.getView() != null) {
               var1.put(var2.getView(), var2);
               findAllSupportFragmentsWithViews(var2.getChildFragmentManager().getFragments(), var1);
            }
         }

      }
   }

   private Fragment findSupportFragment(View var1, FragmentActivity var2) {
      this.tempViewToSupportFragment.clear();
      findAllSupportFragmentsWithViews(var2.getSupportFragmentManager().getFragments(), this.tempViewToSupportFragment);
      View var4 = var2.findViewById(16908290);
      Fragment var3 = null;
      View var6 = var1;
      Fragment var5 = var3;

      while(true) {
         var3 = var5;
         if (var6.equals(var4)) {
            break;
         }

         var5 = (Fragment)this.tempViewToSupportFragment.get(var6);
         if (var5 != null) {
            var3 = var5;
            break;
         }

         var3 = var5;
         if (!(var6.getParent() instanceof View)) {
            break;
         }

         var6 = (View)var6.getParent();
      }

      this.tempViewToSupportFragment.clear();
      return var3;
   }

   private RequestManager getApplicationManager(Context var1) {
      if (this.applicationManager == null) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.applicationManager == null) {
                  Glide var2 = Glide.get(var1.getApplicationContext());
                  RequestManagerFactory var5 = this.factory;
                  ApplicationLifecycle var3 = new ApplicationLifecycle();
                  EmptyRequestManagerTreeNode var4 = new EmptyRequestManagerTreeNode();
                  this.applicationManager = var5.build(var2, var3, var4, var1.getApplicationContext());
               }
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return this.applicationManager;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var18 = var10000;

            try {
               throw var18;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               continue;
            }
         }
      } else {
         return this.applicationManager;
      }
   }

   private static boolean isActivityVisible(Context var0) {
      Activity var2 = findActivity(var0);
      boolean var1;
      if (var2 != null && var2.isFinishing()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Deprecated
   public RequestManager get(Activity var1) {
      return this.get(var1.getApplicationContext());
   }

   @Deprecated
   public RequestManager get(android.app.Fragment var1) {
      if (var1.getActivity() != null) {
         return this.get(var1.getActivity().getApplicationContext());
      } else {
         throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
      }
   }

   public RequestManager get(Context var1) {
      if (var1 != null) {
         if (Util.isOnMainThread() && !(var1 instanceof Application)) {
            if (var1 instanceof FragmentActivity) {
               return this.get((FragmentActivity)var1);
            }

            if (var1 instanceof ContextWrapper) {
               ContextWrapper var2 = (ContextWrapper)var1;
               if (var2.getBaseContext().getApplicationContext() != null) {
                  return this.get(var2.getBaseContext());
               }
            }
         }

         return this.getApplicationManager(var1);
      } else {
         throw new IllegalArgumentException("You cannot start a load on a null Context");
      }
   }

   public RequestManager get(View var1) {
      if (Util.isOnBackgroundThread()) {
         return this.get(var1.getContext().getApplicationContext());
      } else {
         Preconditions.checkNotNull(var1);
         Preconditions.checkNotNull(var1.getContext(), "Unable to obtain a request manager for a view without a Context");
         Activity var2 = findActivity(var1.getContext());
         if (var2 == null) {
            return this.get(var1.getContext().getApplicationContext());
         } else if (var2 instanceof FragmentActivity) {
            FragmentActivity var5 = (FragmentActivity)var2;
            Fragment var3 = this.findSupportFragment(var1, var5);
            RequestManager var4;
            if (var3 != null) {
               var4 = this.get(var3);
            } else {
               var4 = this.get(var5);
            }

            return var4;
         } else {
            return this.get(var1.getContext().getApplicationContext());
         }
      }
   }

   public RequestManager get(Fragment var1) {
      Preconditions.checkNotNull(var1.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
      if (Util.isOnBackgroundThread()) {
         return this.get(var1.getContext().getApplicationContext());
      } else {
         if (var1.getActivity() != null) {
            this.frameWaiter.registerSelf(var1.getActivity());
         }

         FragmentManager var4 = var1.getChildFragmentManager();
         Context var3 = var1.getContext();
         Glide var2 = Glide.get(var3.getApplicationContext());
         return this.lifecycleRequestManagerRetriever.getOrCreate(var3, var2, var1.getLifecycle(), var4, var1.isVisible());
      }
   }

   public RequestManager get(FragmentActivity var1) {
      if (Util.isOnBackgroundThread()) {
         return this.get(var1.getApplicationContext());
      } else {
         assertNotDestroyed(var1);
         this.frameWaiter.registerSelf(var1);
         boolean var2 = isActivityVisible(var1);
         Glide var3 = Glide.get(var1.getApplicationContext());
         return this.lifecycleRequestManagerRetriever.getOrCreate(var1, var3, var1.getLifecycle(), var1.getSupportFragmentManager(), var2);
      }
   }

   @Deprecated
   public boolean handleMessage(Message var1) {
      return false;
   }

   public interface RequestManagerFactory {
      RequestManager build(Glide var1, Lifecycle var2, RequestManagerTreeNode var3, Context var4);
   }
}
