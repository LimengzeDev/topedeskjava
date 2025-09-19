package androidx.databinding;

import androidx.lifecycle.LifecycleOwner;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

class WeakListener<T> extends WeakReference<ViewDataBinding> {
   protected final int mLocalFieldId;
   private final ObservableReference<T> mObservable;
   private T mTarget;

   public WeakListener(ViewDataBinding var1, int var2, ObservableReference<T> var3, ReferenceQueue<ViewDataBinding> var4) {
      super(var1, var4);
      this.mLocalFieldId = var2;
      this.mObservable = var3;
   }

   protected ViewDataBinding getBinder() {
      ViewDataBinding var1 = (ViewDataBinding)this.get();
      if (var1 == null) {
         this.unregister();
      }

      return var1;
   }

   public T getTarget() {
      return this.mTarget;
   }

   public void setLifecycleOwner(LifecycleOwner var1) {
      this.mObservable.setLifecycleOwner(var1);
   }

   public void setTarget(T var1) {
      this.unregister();
      this.mTarget = var1;
      if (var1 != null) {
         this.mObservable.addListener(var1);
      }

   }

   public boolean unregister() {
      Object var2 = this.mTarget;
      boolean var1;
      if (var2 != null) {
         this.mObservable.removeListener(var2);
         var1 = true;
      } else {
         var1 = false;
      }

      this.mTarget = null;
      return var1;
   }
}
