package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.bean.Icon;
import com.tpln.clauncher.bean.IconCategory;
import com.tpln.clauncher.databinding.DialogIconRepositoryBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.GlideHelper;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0001\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0002H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\f\u0010\u001e\u001a\u00020\u001b*\u00020\u001fH\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006 "},
   d2 = {"Lcom/tpln/clauncher/dialog/IconDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogIconRepositoryBinding;", "activity", "Landroidx/fragment/app/FragmentActivity;", "lists", "", "Lcom/tpln/clauncher/bean/IconCategory;", "continuation", "Lkotlin/coroutines/Continuation;", "", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Lkotlin/coroutines/Continuation;)V", "getActivity", "()Landroidx/fragment/app/FragmentActivity;", "getContinuation", "()Lkotlin/coroutines/Continuation;", "iconAdapter", "com/tpln/clauncher/dialog/IconDialog$iconAdapter$2$1", "getIconAdapter", "()Lcom/tpln/clauncher/dialog/IconDialog$iconAdapter$2$1;", "iconAdapter$delegate", "Lkotlin/Lazy;", "getLists", "()Ljava/util/List;", "getLayoutId", "", "initView", "", "binding", "initWidthHeight", "changeBg", "Landroid/widget/TextView;", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class IconDialog extends BaseDialog<DialogIconRepositoryBinding> {
   private final FragmentActivity activity;
   private final Continuation<String> continuation;
   private final Lazy iconAdapter$delegate;
   private final List<IconCategory> lists;

   // $FF: synthetic method
   public static void $r8$lambda$8N_v_4suNQwtDjNNPITIlITN4C0/* $FF was: $r8$lambda$8N-v-4suNQwtDjNNPITIlITN4C0*/(IconDialog var0, TextView var1, DialogIconRepositoryBinding var2, View var3) {
      initView$lambda$7$lambda$5$lambda$3$lambda$2$lambda$1(var0, var1, var2, var3);
   }

   public IconDialog(FragmentActivity var1, List<IconCategory> var2, Continuation<? super String> var3) {
      // $FF: Couldn't be decompiled
   }

   private final void changeBg(TextView var1) {
      var1.setBackground(ContextCompat.getDrawable(var1.getContext(), 2131624174));
      var1.setTextColor(Color.parseColor("#FF5161FF"));
      LinearLayout var5 = ((DialogIconRepositoryBinding)this.getBinding()).llIconCategory;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.llIconCategory");
      ViewGroup var7 = (ViewGroup)var5;
      int var4 = var7.getChildCount();
      if (var4 > 0) {
         int var2 = 0;

         while(true) {
            int var3 = var2 + 1;
            View var6 = var7.getChildAt(var2);
            Intrinsics.checkNotNullExpressionValue(var6, "getChildAt(index)");
            if (var2 != ((DialogIconRepositoryBinding)this.getBinding()).llIconCategory.indexOfChild((View)var1)) {
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type android.widget.TextView");
               TextView var8 = (TextView)var6;
               var8.setBackground(ContextCompat.getDrawable(var1.getContext(), 2131100117));
               var8.setTextColor(Color.parseColor("#FFD4D6EB"));
            }

            if (var3 >= var4) {
               break;
            }

            var2 = var3;
         }
      }

   }

   private final <undefinedtype> getIconAdapter() {
      return (<undefinedtype>)this.iconAdapter$delegate.getValue();
   }

   private static final void initView$lambda$7$lambda$5$lambda$3$lambda$2$lambda$1(IconDialog var0, TextView var1, DialogIconRepositoryBinding var2, View var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$this_apply");
      Intrinsics.checkNotNullParameter(var2, "$binding");
      var0.changeBg(var1);
      var0.getIconAdapter().setData(((IconCategory)var0.lists.get(var2.llIconCategory.indexOfChild((View)var1))).getDailyPlans());
      SensorsDataAutoTrackHelper.trackViewOnClick(var3);
   }

   public final FragmentActivity getActivity() {
      return this.activity;
   }

   public final Continuation<String> getContinuation() {
      return this.continuation;
   }

   public int getLayoutId() {
      return 2131492982;
   }

   public final List<IconCategory> getLists() {
      return this.lists;
   }

   public void initView(DialogIconRepositoryBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      LinearLayout var2 = var1.llIconCategory;
      Iterator var4 = ((Iterable)this.lists).iterator();

      while(var4.hasNext()) {
         IconCategory var3 = (IconCategory)var4.next();
         View var5 = LayoutInflater.from(var2.getContext()).inflate(2131493166, (ViewGroup)null);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type android.widget.TextView");
         TextView var12 = (TextView)var5;
         LinearLayout.LayoutParams var6 = new LinearLayout.LayoutParams(ScreenUtils.dp2px(75.0F), ScreenUtils.dp2px(42.0F));
         var6.bottomMargin = ScreenUtils.dp2px(15.0F);
         var6.gravity = 1;
         var12.setText((CharSequence)var3.getPlanName());
         var12.setOnClickListener(new IconDialog$$ExternalSyntheticLambda0(this, var12, var1));
         var2.addView((View)var12, (ViewGroup.LayoutParams)var6);
      }

      View var8 = var2.getChildAt(0);
      var8.setBackground(ContextCompat.getDrawable(var8.getContext(), 2131624174));
      Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type android.widget.TextView");
      ((TextView)var8).setTextColor(Color.parseColor("#FF5161FF"));
      RecyclerView var11 = var1.rvIcon;
      <undefinedtype> var9 = this.getIconAdapter();
      var9.setData(((IconCategory)this.lists.get(0)).getDailyPlans());
      var11.setAdapter((RecyclerView.Adapter)var9);
      ViewKt.clickDelay$default((View)var1.lTitle.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final IconDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.lTitle.tvOk, (Function1)(new Function1<TextView, Unit>(this) {
         final IconDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            Continuation var4 = this.this$0.getContinuation();
            Iterable var7 = (Iterable)this.this$0.getLists();
            Collection var5 = (Collection)(new ArrayList());

            List var3;
            List var8;
            for(Iterator var6 = var7.iterator(); var6.hasNext(); CollectionsKt.addAll(var5, (Iterable)var8)) {
               var3 = ((IconCategory)var6.next()).getDailyPlans();
               var8 = var3;
               if (var3 == null) {
                  var8 = CollectionsKt.emptyList();
               }
            }

            Iterator var12 = ((Iterable)((List)var5)).iterator();

            Object var9;
            do {
               boolean var2 = var12.hasNext();
               var3 = null;
               if (!var2) {
                  var9 = null;
                  break;
               }

               var9 = var12.next();
            } while(!((Icon)var9).isSelected());

            Icon var13 = (Icon)var9;
            String var10 = var3;
            if (var13 != null) {
               var10 = var13.getDailyPlanIconOrigin();
            }

            Result.Companion var11 = Result.Companion;
            var4.resumeWith(Result.constructor-impl(var10));
         }
      }), 0, 0, false, 14, (Object)null);
      var1.lTitle.tvTitle.setText((CharSequence)this.activity.getString(2131820953));
      GlideHelper var10 = GlideHelper.INSTANCE;
      ImageView var7 = var1.ivShowSelect;
      ((RequestBuilder)Glide.with(var7.getContext()).load("http://resource.tope365.com/plan/img/icon_moren.png").placeholder(2131624123)).into(var7);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 0.58F);
      Window var2 = this.getWindow();
      WindowManager.LayoutParams var3;
      if (var2 != null) {
         var3 = var2.getAttributes();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var3.gravity = 80;
      }

      var2 = this.getWindow();
      if (var2 != null) {
         var2.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }
}
