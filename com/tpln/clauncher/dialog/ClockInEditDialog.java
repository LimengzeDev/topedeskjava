package com.tpln.clauncher.dialog;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tpln.clauncher.bean.DailyPlanItem;
import com.tpln.clauncher.databinding.DialogClockInEditBinding;
import com.tpln.clauncher.utils.KeyboardUtil;
import com.tpln.clauncher.utils.SoftKeyBoardListener;
import com.tpln.clauncher.utils.ViewAnimationUtil;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BB\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012#\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n¢\u0006\u0002\u0010\u0010J\b\u0010)\u001a\u00020\u000fH\u0016J\b\u0010*\u001a\u00020\u000fH\u0002J\b\u0010+\u001a\u00020\u0006H\u0016J\b\u0010,\u001a\u00020\u000fH\u0002J\u0010\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u0002H\u0016J\b\u0010/\u001a\u00020\u000fH\u0016J\u000e\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020\u000f2\u0006\u00104\u001a\u000202J\u0016\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u0006J\b\u00109\u001a\u00020\u000fH\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR7\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R\u001a\u0010&\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"¨\u0006:"},
   d2 = {"Lcom/tpln/clauncher/dialog/ClockInEditDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/DialogClockInEditBinding;", "context", "Landroid/content/Context;", "experienceStatus", "", "dailyPlanItem", "Lcom/tpln/clauncher/bean/DailyPlanItem;", "editClick", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "content", "", "(Landroid/content/Context;ILcom/tpln/clauncher/bean/DailyPlanItem;Lkotlin/jvm/functions/Function1;)V", "getDailyPlanItem", "()Lcom/tpln/clauncher/bean/DailyPlanItem;", "setDailyPlanItem", "(Lcom/tpln/clauncher/bean/DailyPlanItem;)V", "editAreaIsUp", "", "getEditAreaIsUp", "()Z", "setEditAreaIsUp", "(Z)V", "getEditClick", "()Lkotlin/jvm/functions/Function1;", "setEditClick", "(Lkotlin/jvm/functions/Function1;)V", "getExperienceStatus", "()I", "setExperienceStatus", "(I)V", "keyboardHeight", "getKeyboardHeight", "setKeyboardHeight", "textBottom", "getTextBottom", "setTextBottom", "dismiss", "downEditRect", "getLayoutId", "hideEditRect", "initView", "binding", "initWidthHeight", "makeEditAreaOriginal", "from", "", "makeEditAreaUpAndSmall", "to", "showEditRect", "view", "Landroid/view/View;", "bottom", "startAnimation", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClockInEditDialog extends BaseDialog<DialogClockInEditBinding> {
   private DailyPlanItem dailyPlanItem;
   private boolean editAreaIsUp;
   private Function1<? super String, Unit> editClick;
   private int experienceStatus;
   private int keyboardHeight;
   private int textBottom;

   // $FF: synthetic method
   public static void $r8$lambda$GCBrcf2k6O8yJg4AfQfOXc2T_p8(ClockInEditDialog var0, int var1) {
      showEditRect$lambda$5(var0, var1);
   }

   public ClockInEditDialog(Context var1, int var2, DailyPlanItem var3, Function1<? super String, Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var3, "dailyPlanItem");
      super(var1);
      this.experienceStatus = var2;
      this.dailyPlanItem = var3;
      this.editClick = var4;
   }

   private final void downEditRect() {
      int var1 = this.textBottom;
      if (var1 > 0) {
         this.makeEditAreaOriginal((float)var1);
         this.textBottom = 0;
      }

   }

   private final void hideEditRect() {
      KeyboardUtil var2 = KeyboardUtil.INSTANCE;
      EditText var1 = ((DialogClockInEditBinding)this.getBinding()).etContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.etContent");
      var2.hideKeyboard((View)var1);
      this.downEditRect();
   }

   private static final void showEditRect$lambda$5(ClockInEditDialog var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      int var2 = var0.keyboardHeight;
      if (var2 != 0 && var1 - var2 > 0) {
         var0.textBottom = 130;
         var0.makeEditAreaUpAndSmall((float)130);
      }

   }

   private final void startAnimation() {
      ((DialogClockInEditBinding)this.getBinding()).lottieAnimation.setImageAssetsFolder("images/");
      ((DialogClockInEditBinding)this.getBinding()).lottieAnimation.setAnimation("danci.json");
      ((DialogClockInEditBinding)this.getBinding()).lottieAnimation.setRepeatCount(-1);
      ((DialogClockInEditBinding)this.getBinding()).lottieAnimation.playAnimation();
   }

   public void dismiss() {
      super.dismiss();
      ((DialogClockInEditBinding)this.getBinding()).lottieAnimation.cancelAnimation();
   }

   public final DailyPlanItem getDailyPlanItem() {
      return this.dailyPlanItem;
   }

   public final boolean getEditAreaIsUp() {
      return this.editAreaIsUp;
   }

   public final Function1<String, Unit> getEditClick() {
      return this.editClick;
   }

   public final int getExperienceStatus() {
      return this.experienceStatus;
   }

   public final int getKeyboardHeight() {
      return this.keyboardHeight;
   }

   public int getLayoutId() {
      return 2131492961;
   }

   public final int getTextBottom() {
      return this.textBottom;
   }

   public void initView(DialogClockInEditBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      Window var2 = this.getWindow();
      if (var2 != null) {
         var2.setSoftInputMode(32);
      }

      ViewKt.clickDelay$default((View)var1.tvCancel, (Function1)(new Function1<TextView, Unit>(this) {
         final ClockInEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      EditText var5 = var1.etContent;
      Intrinsics.checkNotNullExpressionValue(var5, "etContent");
      ((TextView)var5).addTextChangedListener((TextWatcher)(new TextWatcher(var1, this) {
         final DialogClockInEditBinding $this_run$inlined;
         final ClockInEditDialog this$0;

         public {
            this.$this_run$inlined = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            StringBuilder var5 = new StringBuilder();
            byte var6 = 0;
            if (var1 != null) {
               var2 = var1.length();
            } else {
               var2 = 0;
            }

            var5.append(var2);
            var5.append("/100");
            String var7 = var5.toString();
            this.$this_run$inlined.tvNum.setText((CharSequence)var7);
            TextView var8 = this.$this_run$inlined.tvNum;
            var2 = var6;
            if (var1 != null) {
               var2 = var1.length();
            }

            if (var2 == 100) {
               var2 = ContextCompat.getColor(this.this$0.getContext(), 2131099904);
            } else {
               var2 = ContextCompat.getColor(this.this$0.getContext(), 2131099899);
            }

            var8.setTextColor(var2);
         }
      }));
      String var6;
      if (this.experienceStatus == 0) {
         var1.tvCommit.setText((CharSequence)this.getContext().getString(2131820830));
      } else {
         EditText var4 = var1.etContent;
         String var3 = this.dailyPlanItem.getPlanExperience();
         var6 = var3;
         if (var3 == null) {
            var6 = "";
         }

         var4.setText((CharSequence)var6);
         var1.etContent.setSelection(var1.etContent.getText().length());
         var1.tvCommit.setText((CharSequence)this.getContext().getString(2131820831));
      }

      ViewKt.clickDelay$default((View)var1.tvCommit, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final DialogClockInEditBinding $this_run;
         final ClockInEditDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Function1 var2 = this.this$0.getEditClick();
            if (var2 != null) {
               var2.invoke(this.$this_run.etContent.getText().toString());
            }

            this.this$0.cancel();
         }
      }), 0, 0, false, 14, (Object)null);
      ImageView var7 = var1.imgIcon;
      Intrinsics.checkNotNullExpressionValue(var7, "imgIcon");
      ImageViewKt.showImage(var7, this.dailyPlanItem.getDailyPlanIcon());
      var6 = this.dailyPlanItem.getTimeString();
      var1.tvPlanTime.setText((CharSequence)var6);
      var1.tvPlanName.setText((CharSequence)this.dailyPlanItem.getPlanName());
      var2 = this.getWindow();
      if (var2 != null) {
         View var8 = var2.getDecorView();
         if (var8 != null) {
            SoftKeyBoardListener.setListener(var8, (SoftKeyBoardListener.OnSoftKeyBoardChangeListener)(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener(this, var1) {
               final DialogClockInEditBinding $this_run;
               final ClockInEditDialog this$0;

               {
                  this.this$0 = var1;
                  this.$this_run = var2;
               }

               public void keyBoardHide(int var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("键盘隐藏 高度");
                  var2.append(var1);
                  Log.e("软键盘", var2.toString());
                  this.this$0.downEditRect();
               }

               public void keyBoardShow(int var1) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("键盘显示 高度");
                  var3.append(var1);
                  Log.e("软键盘", var3.toString());
                  this.this$0.setKeyboardHeight(var1);
                  int[] var5 = new int[2];
                  this.$this_run.etContent.getLocationInWindow(var5);
                  int[] var4 = new int[2];
                  this.$this_run.etContent.getLocationOnScreen(var4);
                  int var2 = var5[1];
                  var1 = this.$this_run.etContent.getMeasuredHeight();
                  ClockInEditDialog var6 = this.this$0;
                  EditText var7 = this.$this_run.etContent;
                  Intrinsics.checkNotNullExpressionValue(var7, "etContent");
                  var6.showEditRect((View)var7, var2 + var1);
               }
            }));
         }
      }

      this.startAnimation();
   }

   public void initWidthHeight() {
      DialogKt.setWidthHeight((BaseDialog)this, 1.0F, 1.0F);
   }

   public final void makeEditAreaOriginal(float var1) {
      if (this.editAreaIsUp) {
         ViewAnimationUtil.INSTANCE.editAreaAnimator((View)((DialogClockInEditBinding)this.getBinding()).rootLayout, -var1, 0.0F, 1.0F, 1.0F, false);
         this.editAreaIsUp = false;
      }

   }

   public final void makeEditAreaUpAndSmall(float var1) {
      if (!this.editAreaIsUp) {
         ViewAnimationUtil.INSTANCE.editAreaAnimator((View)((DialogClockInEditBinding)this.getBinding()).rootLayout, 0.0F, -var1, 1.0F, 1.0F, false);
         this.editAreaIsUp = true;
      }

   }

   public final void setDailyPlanItem(DailyPlanItem var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.dailyPlanItem = var1;
   }

   public final void setEditAreaIsUp(boolean var1) {
      this.editAreaIsUp = var1;
   }

   public final void setEditClick(Function1<? super String, Unit> var1) {
      this.editClick = var1;
   }

   public final void setExperienceStatus(int var1) {
      this.experienceStatus = var1;
   }

   public final void setKeyboardHeight(int var1) {
      this.keyboardHeight = var1;
   }

   public final void setTextBottom(int var1) {
      this.textBottom = var1;
   }

   public final void showEditRect(View var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "view");
      var1.postDelayed(new ClockInEditDialog$$ExternalSyntheticLambda0(this, var2), 0L);
   }
}
