package androidx.databinding;

public abstract class OnRebindCallback<T extends ViewDataBinding> {
   public void onBound(T var1) {
   }

   public void onCanceled(T var1) {
   }

   public boolean onPreBind(T var1) {
      return true;
   }
}
