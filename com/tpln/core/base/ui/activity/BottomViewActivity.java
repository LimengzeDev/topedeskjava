package com.tpln.core.base.ui.activity;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tpln.core.R;
import com.tpln.core.base.ui.fragment.BaseFragment;
import com.tpln.core.base.widget.bottom.BottomView;
import com.tpln.core.utils.BottomViewController;
import com.tpln.core.utils.BottomViewController.DefaultImpls;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u001a\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0012\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u001fH&J\u0014\u0010 \u001a\u00020\u00182\n\u0010!\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\""},
   d2 = {"Lcom/tpln/core/base/ui/activity/BottomViewActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/core/base/ui/activity/BaseActivity;", "Lcom/tpln/core/utils/BottomViewController;", "()V", "bottomViews", "", "Lcom/tpln/core/base/widget/bottom/BottomView;", "currentIndex", "", "getCurrentIndex", "()I", "setCurrentIndex", "(I)V", "lastFragment", "Lcom/tpln/core/base/ui/fragment/BaseFragment;", "getLastFragment", "()Lcom/tpln/core/base/ui/fragment/BaseFragment;", "setLastFragment", "(Lcom/tpln/core/base/ui/fragment/BaseFragment;)V", "addFooterViews", "bottomClick", "Lkotlin/Function2;", "", "changeBottomStatus", "expectView", "getContext", "Landroid/content/Context;", "initFooterViews", "initFragment", "", "showOrHideFragment", "fragment", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BottomViewActivity<T extends ViewDataBinding> extends BaseActivity<T> implements BottomViewController {
   private List<BottomView> bottomViews;
   private int currentIndex;
   private BaseFragment<?> lastFragment;

   private final void changeBottomStatus(BottomView var1) {
      Iterator var2 = ((Iterable)this.addFooterViews()).iterator();

      while(var2.hasNext()) {
         BottomView var3 = (BottomView)var2.next();
         if (!Intrinsics.areEqual(var3, var1)) {
            var3.recoverStatus();
         }
      }

   }

   private final void showOrHideFragment(BaseFragment<?> var1) {
      FragmentTransaction var2 = this.getSupportFragmentManager().beginTransaction();
      BaseFragment var3 = this.lastFragment;
      if (var3 != null) {
         var2.hide((Fragment)var3).commit();
      }

      if (var1.isAdded()) {
         var2.show((Fragment)var1).commitAllowingStateLoss();
      } else {
         var2.add(R.id.content, (Fragment)var1).commitAllowingStateLoss();
      }

   }

   public List<BottomView> addFooterViews() {
      if (this.bottomViews == null) {
         this.bottomViews = this.initFooterViews();
      }

      List var1 = this.bottomViews;
      Intrinsics.checkNotNull(var1);
      return var1;
   }

   public Function2<BottomView, Integer, Unit> bottomClick() {
      return (Function2)(new Function2<BottomView, Integer, Unit>(this) {
         final BottomViewActivity<T> this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(BottomView var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "bottomView");
            this.this$0.setCurrentIndex(var2);
            if (this.this$0.getCurrentIndex() < this.this$0.initFragment().size()) {
               BaseFragment var4 = (BaseFragment)this.this$0.initFragment().get(var2);
               if (!Intrinsics.areEqual(var4, this.this$0.getLastFragment())) {
                  BottomViewActivity var3 = this.this$0;
                  var3.showOrHideFragment((BaseFragment)var3.initFragment().get(this.this$0.getCurrentIndex()));
                  this.this$0.setLastFragment(var4);
                  this.this$0.changeBottomStatus(var1);
               }
            }

         }
      });
   }

   public Context getContext() {
      return (Context)this;
   }

   public final int getCurrentIndex() {
      return this.currentIndex;
   }

   public Void getFooterLayoutId() {
      return DefaultImpls.getFooterLayoutId(this);
   }

   public View getFooterView() {
      return DefaultImpls.getFooterView(this);
   }

   public final BaseFragment<?> getLastFragment() {
      return this.lastFragment;
   }

   public abstract List<BottomView> initFooterViews();

   public abstract List<BaseFragment<?>> initFragment();

   public final void setCurrentIndex(int var1) {
      this.currentIndex = var1;
   }

   public final void setLastFragment(BaseFragment<?> var1) {
      this.lastFragment = var1;
   }
}
