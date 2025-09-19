package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.view.Choreographer;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

class AnimationHandler {
   private static final long FRAME_DELAY_MS = 10L;
   public static final ThreadLocal<AnimationHandler> sAnimatorHandler = new ThreadLocal();
   final ArrayList<AnimationFrameCallback> mAnimationCallbacks = new ArrayList();
   private final AnimationCallbackDispatcher mCallbackDispatcher = new AnimationCallbackDispatcher(this);
   long mCurrentFrameTime = 0L;
   private final SimpleArrayMap<AnimationFrameCallback, Long> mDelayedCallbackStartTime = new SimpleArrayMap();
   private boolean mListDirty = false;
   private AnimationFrameCallbackProvider mProvider;

   private void cleanUpList() {
      if (this.mListDirty) {
         for(int var1 = this.mAnimationCallbacks.size() - 1; var1 >= 0; --var1) {
            if (this.mAnimationCallbacks.get(var1) == null) {
               this.mAnimationCallbacks.remove(var1);
            }
         }

         this.mListDirty = false;
      }

   }

   public static long getFrameTime() {
      ThreadLocal var0 = sAnimatorHandler;
      return var0.get() == null ? 0L : ((AnimationHandler)var0.get()).mCurrentFrameTime;
   }

   public static AnimationHandler getInstance() {
      ThreadLocal var0 = sAnimatorHandler;
      if (var0.get() == null) {
         var0.set(new AnimationHandler());
      }

      return (AnimationHandler)var0.get();
   }

   private boolean isCallbackDue(AnimationFrameCallback var1, long var2) {
      Long var4 = (Long)this.mDelayedCallbackStartTime.get(var1);
      if (var4 == null) {
         return true;
      } else if (var4 < var2) {
         this.mDelayedCallbackStartTime.remove(var1);
         return true;
      } else {
         return false;
      }
   }

   public void addAnimationFrameCallback(AnimationFrameCallback var1, long var2) {
      if (this.mAnimationCallbacks.size() == 0) {
         this.getProvider().postFrameCallback();
      }

      if (!this.mAnimationCallbacks.contains(var1)) {
         this.mAnimationCallbacks.add(var1);
      }

      if (var2 > 0L) {
         this.mDelayedCallbackStartTime.put(var1, SystemClock.uptimeMillis() + var2);
      }

   }

   void doAnimationFrame(long var1) {
      long var4 = SystemClock.uptimeMillis();

      for(int var3 = 0; var3 < this.mAnimationCallbacks.size(); ++var3) {
         AnimationFrameCallback var6 = (AnimationFrameCallback)this.mAnimationCallbacks.get(var3);
         if (var6 != null && this.isCallbackDue(var6, var4)) {
            var6.doAnimationFrame(var1);
         }
      }

      this.cleanUpList();
   }

   AnimationFrameCallbackProvider getProvider() {
      if (this.mProvider == null) {
         if (VERSION.SDK_INT >= 16) {
            this.mProvider = new FrameCallbackProvider16(this.mCallbackDispatcher);
         } else {
            this.mProvider = new FrameCallbackProvider14(this.mCallbackDispatcher);
         }
      }

      return this.mProvider;
   }

   public void removeCallback(AnimationFrameCallback var1) {
      this.mDelayedCallbackStartTime.remove(var1);
      int var2 = this.mAnimationCallbacks.indexOf(var1);
      if (var2 >= 0) {
         this.mAnimationCallbacks.set(var2, (Object)null);
         this.mListDirty = true;
      }

   }

   public void setProvider(AnimationFrameCallbackProvider var1) {
      this.mProvider = var1;
   }

   class AnimationCallbackDispatcher {
      final AnimationHandler this$0;

      AnimationCallbackDispatcher(AnimationHandler var1) {
         this.this$0 = var1;
      }

      void dispatchAnimationFrame() {
         this.this$0.mCurrentFrameTime = SystemClock.uptimeMillis();
         AnimationHandler var1 = this.this$0;
         var1.doAnimationFrame(var1.mCurrentFrameTime);
         if (this.this$0.mAnimationCallbacks.size() > 0) {
            this.this$0.getProvider().postFrameCallback();
         }

      }
   }

   interface AnimationFrameCallback {
      boolean doAnimationFrame(long var1);
   }

   abstract static class AnimationFrameCallbackProvider {
      final AnimationCallbackDispatcher mDispatcher;

      AnimationFrameCallbackProvider(AnimationCallbackDispatcher var1) {
         this.mDispatcher = var1;
      }

      abstract void postFrameCallback();
   }

   private static class FrameCallbackProvider14 extends AnimationFrameCallbackProvider {
      private final Handler mHandler = new Handler(Looper.myLooper());
      long mLastFrameTime = -1L;
      private final Runnable mRunnable = new Runnable(this) {
         final FrameCallbackProvider14 this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.mLastFrameTime = SystemClock.uptimeMillis();
            this.this$0.mDispatcher.dispatchAnimationFrame();
         }
      };

      FrameCallbackProvider14(AnimationCallbackDispatcher var1) {
         super(var1);
      }

      void postFrameCallback() {
         long var1 = Math.max(10L - (SystemClock.uptimeMillis() - this.mLastFrameTime), 0L);
         this.mHandler.postDelayed(this.mRunnable, var1);
      }
   }

   private static class FrameCallbackProvider16 extends AnimationFrameCallbackProvider {
      private final Choreographer mChoreographer = Choreographer.getInstance();
      private final Choreographer.FrameCallback mChoreographerCallback = new Choreographer.FrameCallback(this) {
         final FrameCallbackProvider16 this$0;

         {
            this.this$0 = var1;
         }

         public void doFrame(long var1) {
            this.this$0.mDispatcher.dispatchAnimationFrame();
         }
      };

      FrameCallbackProvider16(AnimationCallbackDispatcher var1) {
         super(var1);
      }

      void postFrameCallback() {
         this.mChoreographer.postFrameCallback(this.mChoreographerCallback);
      }
   }
}
