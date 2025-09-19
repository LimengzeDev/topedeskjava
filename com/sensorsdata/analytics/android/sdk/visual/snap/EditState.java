package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EditState extends UIThreadSet<Activity> {
   private static final String LOGTAG = "SA.EditState";
   private final Map<Activity, Set<EditBinding>> mCurrentEdits = new HashMap();
   private final Map<String, List<ViewVisitor>> mIntendedEdits = new HashMap();
   private final Handler mUiThreadHandler = new Handler(Looper.getMainLooper());

   private void applyChangesFromList(Activity var1, View var2, List<ViewVisitor> var3) {
      Map var6 = this.mCurrentEdits;
      synchronized(var6){}

      Throwable var10000;
      boolean var10001;
      label312: {
         try {
            if (!this.mCurrentEdits.containsKey(var1)) {
               Map var8 = this.mCurrentEdits;
               HashSet var7 = new HashSet();
               var8.put(var1, var7);
            }
         } catch (Throwable var38) {
            var10000 = var38;
            var10001 = false;
            break label312;
         }

         int var5;
         try {
            var5 = var3.size();
         } catch (Throwable var37) {
            var10000 = var37;
            var10001 = false;
            break label312;
         }

         for(int var4 = 0; var4 < var5; ++var4) {
            try {
               ViewVisitor var41 = (ViewVisitor)var3.get(var4);
               EditBinding var40 = new EditBinding(var2, var41, this.mUiThreadHandler);
               ((Set)this.mCurrentEdits.get(var1)).add(var40);
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label312;
            }
         }

         label293:
         try {
            return;
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label293;
         }
      }

      while(true) {
         Throwable var39 = var10000;

         try {
            throw var39;
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            continue;
         }
      }
   }

   private void applyEditsOnActivity(Activity param1) {
      // $FF: Couldn't be decompiled
   }

   private void removeChangesOnActivity(Activity var1) {
      Map var2 = this.mCurrentEdits;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label348: {
         Set var3;
         try {
            var3 = (Set)this.mCurrentEdits.get(var1);
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            break label348;
         }

         if (var3 == null) {
            label332:
            try {
               return;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label332;
            }
         } else {
            label352: {
               Iterator var47;
               try {
                  var47 = var3.iterator();
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label352;
               }

               while(true) {
                  try {
                     if (!var47.hasNext()) {
                        break;
                     }

                     ((EditBinding)var47.next()).kill();
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label352;
                  }
               }

               label334:
               try {
                  this.mCurrentEdits.remove(var1);
                  return;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label334;
               }
            }
         }
      }

      while(true) {
         Throwable var46 = var10000;

         try {
            throw var46;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            continue;
         }
      }
   }

   public void add(Activity var1) {
      super.add(var1);
      this.applyEditsOnActivity(var1);
   }

   public void remove(Activity var1) {
      super.remove(var1);
      this.removeChangesOnActivity(var1);
   }

   private static class EditBinding implements ViewTreeObserver.OnGlobalLayoutListener, Runnable {
      private boolean mAlive;
      private volatile boolean mDying;
      private final ViewVisitor mEdit;
      private final Handler mHandler;
      private final WeakReference<View> mViewRoot;

      public EditBinding(View var1, ViewVisitor var2, Handler var3) {
         this.mEdit = var2;
         this.mViewRoot = new WeakReference(var1);
         this.mHandler = var3;
         this.mAlive = true;
         this.mDying = false;
         ViewTreeObserver var4 = var1.getViewTreeObserver();
         if (var4.isAlive()) {
            var4.addOnGlobalLayoutListener(this);
         }

         this.run();
      }

      private void cleanUp() {
         if (this.mAlive) {
            View var1 = (View)this.mViewRoot.get();
            if (var1 != null) {
               ViewTreeObserver var2 = var1.getViewTreeObserver();
               if (var2.isAlive()) {
                  if (VERSION.SDK_INT < 16) {
                     var2.removeGlobalOnLayoutListener(this);
                  } else {
                     var2.removeOnGlobalLayoutListener(this);
                  }
               }
            }

            this.mEdit.cleanup();
         }

         this.mAlive = false;
      }

      public void kill() {
         this.mDying = true;
         this.mHandler.post(this);
      }

      public void onGlobalLayout() {
         this.run();
      }

      public void run() {
         if (this.mAlive) {
            View var1 = (View)this.mViewRoot.get();
            if (var1 != null && !this.mDying) {
               this.mEdit.visit(var1);
               this.mHandler.removeCallbacks(this);
               this.mHandler.postDelayed(this, 5000L);
            } else {
               this.cleanUp();
            }
         }
      }
   }
}
