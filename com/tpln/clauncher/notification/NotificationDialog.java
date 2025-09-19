package com.tpln.clauncher.notification;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.bean.NotificationItemBean;
import com.tpln.clauncher.databinding.DialogNotificationBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ScreenUtils;
import com.tpln.view.adapter.SpaceItemDecoration;
import com.tpln.view.dialog.BaseDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;

@Metadata(
   d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0007H\u0016J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0002H\u0016J\u0012\u0010\u001f\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u0018H\u0014J\u0010\u0010#\u001a\u00020\u00102\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0018H\u0002J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0007H\u0002J\u001a\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u00152\b\b\u0002\u0010+\u001a\u00020\u0010H\u0002J\b\u0010,\u001a\u00020\u0018H\u0002J\b\u0010-\u001a\u00020\u0018H\u0002J\b\u0010.\u001a\u00020\u0018H\u0016J\"\u0010/\u001a\u00020\u00182\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u0015012\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\b\u00103\u001a\u00020\u0018H\u0002J\b\u00104\u001a\u00020\u0018H\u0002J)\u00105\u001a\b\u0012\u0004\u0012\u0002H706\"\n\b\u0000\u00107\u0018\u0001*\u000208*\u0002092\b\b\u0001\u0010:\u001a\u00020\u0007H\u0086\bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0007X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"},
   d2 = {"Lcom/tpln/clauncher/notification/NotificationDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogNotificationBinding;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "EXPEND_STATUS_CLOSE", "", "getEXPEND_STATUS_CLOSE", "()I", "EXPEND_STATUS_EXPEND", "getEXPEND_STATUS_EXPEND", "autoRemoveNotifyJob", "Lkotlinx/coroutines/Job;", "expendStatus", "flagHasNoRemoveNotify", "", "notifyAdapter", "Lcom/tpln/clauncher/notification/NotificationAdapter;", "notifyDataList", "", "Lcom/tpln/clauncher/bean/NotificationItemBean;", "onDetailClick", "Lkotlin/Function0;", "", "dismiss", "expendNotifyLayout", "getLayoutId", "getMaxRvHeight", "initView", "binding", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "refreshRVHeight", "removeNotifyItem", "position", "secondNotifyLayoutVisibleWithAnim", "secondNotifyBean", "withAnim", "setRecyclerViewLayout", "setWindowLayoutParam", "show", "showNotifications", "notifyBeans", "", "onClick", "startRemoveNotifyTimer", "stopRemoveNotifyTimer", "bind", "Lkotlin/Lazy;", "T", "Landroidx/databinding/ViewDataBinding;", "Landroid/app/Dialog;", "layout", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NotificationDialog extends BaseDialog<DialogNotificationBinding> {
   private final int EXPEND_STATUS_CLOSE;
   private final int EXPEND_STATUS_EXPEND;
   private Job autoRemoveNotifyJob;
   private int expendStatus;
   private boolean flagHasNoRemoveNotify;
   private NotificationAdapter notifyAdapter;
   private List<NotificationItemBean> notifyDataList;
   private Function0<Unit> onDetailClick;

   public NotificationDialog(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      Context var2 = (Context)var1;
      super(var2);
      this.notifyDataList = (List)(new ArrayList());
      this.notifyAdapter = new NotificationAdapter(var1, (List)(new ArrayList()));
      this.EXPEND_STATUS_CLOSE = 1;
      this.EXPEND_STATUS_EXPEND = 2;
      this.expendStatus = 1;
      L.dl("CustomDialog", "Initializing CustomDialog");
      Window var3 = this.getWindow();
      if (var3 != null) {
         var3.requestFeature(1);
         var3.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
         WindowManager.LayoutParams var4 = var3.getAttributes();
         var4.gravity = 48;
         L.dl("CustomDialog", "Window animations set to notificationDialogAnimation");
         var3.clearFlags(2);
         var3.addFlags(32);
         var3.setAttributes(var4);
         if (VERSION.SDK_INT >= 23 && Settings.canDrawOverlays(var2)) {
            if (VERSION.SDK_INT >= 26) {
               var3.setType(2038);
            } else {
               var3.setType(2003);
            }
         }
      }

      this.setCancelable(true);
      this.flagHasNoRemoveNotify = true;
   }

   private final void expendNotifyLayout() {
      this.notifyAdapter.showAllNotify(this.notifyDataList);
      this.expendStatus = this.EXPEND_STATUS_EXPEND;
      this.stopRemoveNotifyTimer();
      DialogNotificationBinding var1 = (DialogNotificationBinding)this.getBinding();
      RecyclerView var2 = var1.rvNotify;
      Intrinsics.checkNotNullExpressionValue(var2, "rvNotify");
      ViewKt.visible((View)var2);
      LinearLayout var4 = var1.llCloseExpend;
      Intrinsics.checkNotNullExpressionValue(var4, "llCloseExpend");
      ViewKt.visible((View)var4);
      ConstraintLayout var3 = var1.clMoreNotify;
      Intrinsics.checkNotNullExpressionValue(var3, "clMoreNotify");
      ViewKt.gone((View)var3);
      this.setRecyclerViewLayout();
   }

   private final int getMaxRvHeight() {
      RecyclerView.LayoutManager var4 = ((DialogNotificationBinding)this.getBinding()).rvNotify.getLayoutManager();
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
      LinearLayoutManager var5 = (LinearLayoutManager)var4;
      int var2 = 0;

      int var1;
      for(var1 = 0; var2 < 4; ++var2) {
         RecyclerView.ViewHolder var6 = ((DialogNotificationBinding)this.getBinding()).rvNotify.findViewHolderForAdapterPosition(var2);
         int var3;
         if (var6 != null) {
            View var7 = var6.itemView;
            Intrinsics.checkNotNullExpressionValue(var7, "viewHolder.itemView");
            var3 = var7.getMeasuredHeight();
         } else {
            var3 = ScreenUtils.dp2px(136.0F);
         }

         var1 += var3;
      }

      return var1 + ScreenUtils.dp2px(8.0F) * 4;
   }

   private final void refreshRVHeight() {
      if (this.expendStatus == this.EXPEND_STATUS_EXPEND) {
         int var1 = this.notifyDataList.size();
         ViewGroup.LayoutParams var2;
         TextView var3;
         if (var1 >= 5) {
            var1 = this.getMaxRvHeight();
            var2 = ((DialogNotificationBinding)this.getBinding()).rvNotify.getLayoutParams();
            var2.height = var1;
            ((DialogNotificationBinding)this.getBinding()).rvNotify.setLayoutParams(var2);
            var3 = ((DialogNotificationBinding)this.getBinding()).tvScrollTips;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.tvScrollTips");
            ViewKt.visible((View)var3);
         } else if (var1 < 5) {
            var2 = ((DialogNotificationBinding)this.getBinding()).rvNotify.getLayoutParams();
            var2.height = -2;
            ((DialogNotificationBinding)this.getBinding()).rvNotify.setLayoutParams(var2);
            var3 = ((DialogNotificationBinding)this.getBinding()).tvScrollTips;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.tvScrollTips");
            ViewKt.gone((View)var3);
         }
      }

   }

   private final void removeNotifyItem(int var1) {
      if (this.notifyDataList.size() <= 1) {
         this.dismiss();
      } else {
         int var2 = this.expendStatus;
         if (var2 == this.EXPEND_STATUS_EXPEND) {
            this.notifyAdapter.removeItemByPosition(var1);
            this.notifyDataList.remove(var1);
         } else if (var2 == this.EXPEND_STATUS_CLOSE) {
            this.notifyAdapter.removeItemByPosition(var1);
            this.notifyDataList.remove(var1);
            if (this.notifyDataList.size() < 2) {
               ConstraintLayout var3 = ((DialogNotificationBinding)this.getBinding()).clMoreNotify;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.clMoreNotify");
               ViewKt.gone((View)var3);
            } else {
               this.secondNotifyLayoutVisibleWithAnim((NotificationItemBean)this.notifyDataList.get(1), false);
            }
         }
      }

      try {
         if (this.isShowing()) {
            this.startRemoveNotifyTimer();
         }
      } catch (Exception var4) {
         var4.printStackTrace();
         L.dl("清除出错", Unit.INSTANCE.toString());
      }

   }

   private final void secondNotifyLayoutVisibleWithAnim(NotificationItemBean var1, boolean var2) {
      DialogNotificationBinding var3 = (DialogNotificationBinding)this.getBinding();
      var3.tvNotificationTime.setText((CharSequence)var1.getTime());
      var3.tvSecondContent.setText((CharSequence)var1.getContent());
      ConstraintLayout var5 = ((DialogNotificationBinding)this.getBinding()).clMoreNotify;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.clMoreNotify");
      ViewKt.visible((View)var5);
      if (var2) {
         TranslateAnimation var4 = new TranslateAnimation(0.0F, 0.0F, -100.0F, 0.0F);
         var4.setDuration(200L);
         var4.setFillAfter(true);
         AlphaAnimation var6 = new AlphaAnimation(1.0F, 0.5F);
         var6.setDuration(300L);
         AnimationSet var7 = new AnimationSet(true);
         var7.addAnimation((Animation)var4);
         var7.addAnimation((Animation)var6);
         ((DialogNotificationBinding)this.getBinding()).clMoreNotify.startAnimation((Animation)var7);
      }

   }

   // $FF: synthetic method
   static void secondNotifyLayoutVisibleWithAnim$default(NotificationDialog var0, NotificationItemBean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = true;
      }

      var0.secondNotifyLayoutVisibleWithAnim(var1, var2);
   }

   private final void setRecyclerViewLayout() {
      int var1 = this.expendStatus;
      if (var1 == this.EXPEND_STATUS_EXPEND) {
         ((DialogNotificationBinding)this.getBinding()).rvNotify.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.getContext())));
         ((DialogNotificationBinding)this.getBinding()).rvNotify.setNestedScrollingEnabled(true);
         this.notifyAdapter.updateDisplayCount(-1);
         ((DialogNotificationBinding)this.getBinding()).rvNotify.setItemAnimator((RecyclerView.ItemAnimator)(new NotifyListItemAnimator((Function0)(new Function0<Unit>(this) {
            final NotificationDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               this.this$0.refreshRVHeight();
            }
         }))));
         this.refreshRVHeight();
      } else if (var1 == this.EXPEND_STATUS_CLOSE) {
         ((DialogNotificationBinding)this.getBinding()).rvNotify.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.getContext())));
         ((DialogNotificationBinding)this.getBinding()).rvNotify.setNestedScrollingEnabled(false);
         this.notifyAdapter.updateDisplayCount(1);
         ((DialogNotificationBinding)this.getBinding()).rvNotify.setItemAnimator((RecyclerView.ItemAnimator)(new NotifyCloseItemAnimator((Function0)null.INSTANCE)));
      }

      this.notifyAdapter.notifyDataSetChanged();
   }

   private final void setWindowLayoutParam() {
      Window var1 = this.getWindow();
      Intrinsics.checkNotNull(var1);
      WindowManager.LayoutParams var3 = var1.getAttributes();
      var3.width = -1;
      var3.height = -2;
      var3.dimAmount = 0.0F;
      Window var2 = this.getWindow();
      Intrinsics.checkNotNull(var2);
      var2.setAttributes(var3);
   }

   private final void startRemoveNotifyTimer() {
      Job var1 = this.autoRemoveNotifyJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.autoRemoveNotifyJob = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getMain()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final NotificationDialog this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (DelayKt.delay(5000L, var4) == var3) {
                  return var3;
               }
            }

            if (this.this$0.isShowing()) {
               this.this$0.removeNotifyItem(0);
            }

            if (this.this$0.flagHasNoRemoveNotify) {
               this.this$0.startRemoveNotifyTimer();
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
   }

   private final void stopRemoveNotifyTimer() {
      Job var1 = this.autoRemoveNotifyJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.autoRemoveNotifyJob = null;
   }

   // $FF: synthetic method
   public final <T extends ViewDataBinding> Lazy<T> bind(Dialog var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.needClassReification();
      return LazyKt.lazy((Function0)(new Function0<T>(var1, var2) {
         final int $layout;
         final Dialog $this_bind;

         public {
            this.$this_bind = var1;
            this.$layout = var2;
         }

         public final T invoke() {
            ViewDataBinding var1 = DataBindingUtil.inflate(LayoutInflater.from(this.$this_bind.getContext()), this.$layout, (ViewGroup)null, false);
            Intrinsics.checkNotNullExpressionValue(var1, "inflate(LayoutInflater.f…xt), layout, null, false)");
            this.$this_bind.setContentView(var1.getRoot());
            return var1;
         }
      }));
   }

   public void dismiss() {
      super.dismiss();
      this.stopRemoveNotifyTimer();
   }

   public final int getEXPEND_STATUS_CLOSE() {
      return this.EXPEND_STATUS_CLOSE;
   }

   public final int getEXPEND_STATUS_EXPEND() {
      return this.EXPEND_STATUS_EXPEND;
   }

   public int getLayoutId() {
      return 2131492991;
   }

   public void initView(DialogNotificationBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      L.dl("CustomDialog", "Dialog content view set to dialog_layout");
      ItemTouchHelper var2 = new ItemTouchHelper((ItemTouchHelper.Callback)(new SwipeToDeleteCallback((Function1)(new Function1<Integer, Unit>(this) {
         final NotificationDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(int var1) {
            this.this$0.removeNotifyItem(var1);
         }
      }))));
      var1.rvNotify.setAdapter((RecyclerView.Adapter)this.notifyAdapter);
      var1.rvNotify.addItemDecoration((RecyclerView.ItemDecoration)(new SpaceItemDecoration(ScreenUtils.dp2px(8.0F), 0, 0, false, 14, (DefaultConstructorMarker)null)));
      this.notifyAdapter.setOnItemClick((Function1)(new Function1<Integer, Unit>(this) {
         final NotificationDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(int var1) {
            if (this.this$0.expendStatus == this.this$0.getEXPEND_STATUS_CLOSE()) {
               this.this$0.expendNotifyLayout();
            }

         }
      }));
      var2.attachToRecyclerView(var1.rvNotify);
      ViewKt.clickDelay$default((View)var1.clMoreNotify, (Function1)(new Function1<ConstraintLayout, Unit>(this) {
         final NotificationDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ConstraintLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.expendNotifyLayout();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.llCloseExpend, (Function1)(new Function1<LinearLayout, Unit>(this) {
         final NotificationDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(LinearLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
         }
      }), 0, 0, false, 14, (Object)null);
      this.setWindowLayoutParam();
      var1.rvNotify.setOnTouchListener((View.OnTouchListener)(new View.OnTouchListener(this) {
         private float startX;
         private float startY;
         final NotificationDialog this$0;

         {
            this.this$0 = var1;
         }

         public boolean onTouch(View var1, MotionEvent var2) {
            int var5;
            label26: {
               Intrinsics.checkNotNullParameter(var1, "view");
               Intrinsics.checkNotNullParameter(var2, "motionEvent");
               Window var7 = this.this$0.getWindow();
               if (var7 != null) {
                  View var8 = var7.getDecorView();
                  if (var8 != null) {
                     var5 = var8.getHeight();
                     break label26;
                  }
               }

               var5 = 0;
            }

            int var6 = var2.getAction();
            if (var6 != 0) {
               if (var6 == 1) {
                  float var4 = var2.getX();
                  float var3 = var2.getY();
                  var4 = Math.abs(var4 - this.startX);
                  var3 = Math.abs(var3 - this.startY);
                  if (this.this$0.expendStatus == this.this$0.getEXPEND_STATUS_CLOSE() && var3 > var4 && var3 > (float)(var5 / 2)) {
                     this.this$0.dismiss();
                     return true;
                  }
               }
            } else {
               this.startX = var2.getX();
               this.startY = var2.getY();
            }

            return var1.onTouchEvent(var2);
         }
      }));
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
   }

   protected void onStart() {
      super.onStart();
      Window var2 = this.getWindow();
      if (var2 != null) {
         WindowManager.LayoutParams var1 = var2.getAttributes();
         var1.windowAnimations = 2131886830;
         var2.setAttributes(var1);
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      if (this.expendStatus == this.EXPEND_STATUS_CLOSE) {
         float var2;
         int var3;
         label18: {
            var2 = var1.getY();
            Window var4 = this.getWindow();
            if (var4 != null) {
               View var5 = var4.getDecorView();
               if (var5 != null) {
                  var3 = var5.getHeight();
                  break label18;
               }
            }

            var3 = 0;
         }

         if (var1.getAction() == 1 && var2 < (float)(var3 / 2)) {
            this.dismiss();
            return true;
         }
      }

      return super.onTouchEvent(var1);
   }

   public void show() {
      Window var1 = this.getWindow();
      if (var1 != null) {
         var1.addFlags(8);
      }

      super.show();
      var1 = this.getWindow();
      if (var1 != null) {
         var1.clearFlags(8);
      }

      this.startRemoveNotifyTimer();
      this.setRecyclerViewLayout();
   }

   public final void showNotifications(List<NotificationItemBean> var1, Function0<Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "notifyBeans");
      Intrinsics.checkNotNullParameter(var2, "onClick");
      this.notifyDataList.addAll((Collection)var1);
      this.notifyAdapter.addNotifies(var1);
      if (this.expendStatus == this.EXPEND_STATUS_CLOSE) {
         if (this.notifyDataList.size() >= 2) {
            ConstraintLayout var4 = ((DialogNotificationBinding)this.getBinding()).clMoreNotify;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.clMoreNotify");
            boolean var3;
            if (((View)var4).getVisibility() == 8) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               secondNotifyLayoutVisibleWithAnim$default(this, (NotificationItemBean)this.notifyDataList.get(1), false, 2, (Object)null);
            }
         }

         this.startRemoveNotifyTimer();
      } else {
         this.refreshRVHeight();
      }

      this.onDetailClick = var2;
      if (!this.isShowing()) {
         this.show();
      }

   }
}
