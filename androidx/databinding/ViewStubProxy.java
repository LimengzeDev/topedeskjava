package androidx.databinding;

import android.view.View;
import android.view.ViewStub;

public class ViewStubProxy {
   private ViewDataBinding mContainingBinding;
   private ViewStub.OnInflateListener mOnInflateListener;
   private ViewStub.OnInflateListener mProxyListener;
   private View mRoot;
   private ViewDataBinding mViewDataBinding;
   private ViewStub mViewStub;

   public ViewStubProxy(ViewStub var1) {
      ViewStub.OnInflateListener var2 = new ViewStub.OnInflateListener(this) {
         final ViewStubProxy this$0;

         {
            this.this$0 = var1;
         }

         public void onInflate(ViewStub var1, View var2) {
            this.this$0.mRoot = var2;
            ViewStubProxy var3 = this.this$0;
            var3.mViewDataBinding = DataBindingUtil.bind(var3.mContainingBinding.mBindingComponent, var2, var1.getLayoutResource());
            this.this$0.mViewStub = null;
            if (this.this$0.mOnInflateListener != null) {
               this.this$0.mOnInflateListener.onInflate(var1, var2);
               this.this$0.mOnInflateListener = null;
            }

            this.this$0.mContainingBinding.invalidateAll();
            this.this$0.mContainingBinding.forceExecuteBindings();
         }
      };
      this.mProxyListener = var2;
      this.mViewStub = var1;
      var1.setOnInflateListener(var2);
   }

   public ViewDataBinding getBinding() {
      return this.mViewDataBinding;
   }

   public View getRoot() {
      return this.mRoot;
   }

   public ViewStub getViewStub() {
      return this.mViewStub;
   }

   public boolean isInflated() {
      boolean var1;
      if (this.mRoot != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setContainingBinding(ViewDataBinding var1) {
      this.mContainingBinding = var1;
   }

   public void setOnInflateListener(ViewStub.OnInflateListener var1) {
      if (this.mViewStub != null) {
         this.mOnInflateListener = var1;
      }

   }
}
