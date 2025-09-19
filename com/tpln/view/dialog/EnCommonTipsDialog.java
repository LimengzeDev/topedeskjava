package com.tpln.view.dialog;

import android.content.Context;
import android.text.Html;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TextView.BufferType;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogEnCommonTipsRootBinding;
import com.tpln.view.widget.StrokeTextView;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\u000bBA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\u0010\rJ\b\u0010\u001b\u001a\u00020\nH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "},
   d2 = {"Lcom/tpln/view/dialog/EnCommonTipsDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogEnCommonTipsRootBinding;", "context", "Landroid/content/Context;", "param", "Lcom/tpln/view/dialog/DialogEnCommonInput;", "callback", "Lkotlin/Function2;", "Lcom/tpln/view/dialog/DialogButtonType;", "", "(Landroid/content/Context;Lcom/tpln/view/dialog/DialogEnCommonInput;Lkotlin/jvm/functions/Function2;)V", "pluginContext", "(Landroid/content/Context;Landroid/content/Context;Lcom/tpln/view/dialog/DialogEnCommonInput;Lkotlin/jvm/functions/Function2;)V", "btnCancel", "Landroid/widget/Button;", "btnStrokeCancel", "Lcom/tpln/view/widget/StrokeTextView;", "btnStrokeSure", "btnSure", "lavAudio", "Lcom/airbnb/lottie/LottieAnimationView;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "tvContent", "Landroid/widget/TextView;", "tvTitle", "dismiss", "getLayoutId", "", "initView", "binding", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class EnCommonTipsDialog extends BaseDialog<DialogEnCommonTipsRootBinding> {
   private Button btnCancel;
   private StrokeTextView btnStrokeCancel;
   private StrokeTextView btnStrokeSure;
   private Button btnSure;
   private Function2<? super EnCommonTipsDialog, ? super DialogButtonType, Unit> callback;
   private LottieAnimationView lavAudio;
   private MediaPlayerUtil mediaPlayerUtil;
   private DialogEnCommonInput param;
   private TextView tvContent;
   private TextView tvTitle;

   public EnCommonTipsDialog(Context var1, Context var2, DialogEnCommonInput var3, Function2<? super EnCommonTipsDialog, ? super DialogButtonType, Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var3, "param");
      Intrinsics.checkNotNullParameter(var4, "callback");
      super(var1, var2);
      this.param = new DialogEnCommonInput((DialogEnCommonType)null, (String)null, (String)null, (DialogStyles)null, (String)null, (String)null, 63, (DefaultConstructorMarker)null);
      this.callback = (Function2)null.INSTANCE;
      this.param = var3;
      this.callback = var4;
   }

   // $FF: synthetic method
   public EnCommonTipsDialog(Context var1, Context var2, DialogEnCommonInput var3, Function2 var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = new DialogEnCommonInput((DialogEnCommonType)null, (String)null, (String)null, (DialogStyles)null, (String)null, (String)null, 63, (DefaultConstructorMarker)null);
      }

      if ((var5 & 8) != 0) {
         var4 = (Function2)null.INSTANCE;
      }

      this(var1, var2, var3, var4);
   }

   public EnCommonTipsDialog(Context var1, DialogEnCommonInput var2, Function2<? super EnCommonTipsDialog, ? super DialogButtonType, Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "param");
      Intrinsics.checkNotNullParameter(var3, "callback");
      super(var1);
      this.param = new DialogEnCommonInput((DialogEnCommonType)null, (String)null, (String)null, (DialogStyles)null, (String)null, (String)null, 63, (DefaultConstructorMarker)null);
      this.callback = (Function2)null.INSTANCE;
      this.param = var2;
      this.callback = var3;
   }

   // $FF: synthetic method
   public EnCommonTipsDialog(Context var1, DialogEnCommonInput var2, Function2 var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = new DialogEnCommonInput((DialogEnCommonType)null, (String)null, (String)null, (DialogStyles)null, (String)null, (String)null, 63, (DefaultConstructorMarker)null);
      }

      if ((var4 & 4) != 0) {
         var3 = (Function2)null.INSTANCE;
      }

      this(var1, var2, var3);
   }

   public void dismiss() {
      super.dismiss();
      this.callback.invoke(this, DialogButtonType.DISMISS);
      MediaPlayerUtil var1 = this.mediaPlayerUtil;
      if (var1 != null) {
         var1.destroy();
      }

   }

   public int getLayoutId() {
      return R.layout.dialog_en_common_tips_root;
   }

   public void initView(DialogEnCommonTipsRootBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      LayoutInflater var3 = ViewUtilsKt.getMLayoutInflater();
      TextView var5 = null;
      View var6;
      if (var3 != null) {
         DialogEnCommonType var4 = this.param.getType();
         int var2;
         switch (EnCommonTipsDialog.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()]) {
            case 1:
               var2 = R.layout.dialog_en_common_tips_child_one;
               break;
            case 2:
               var2 = R.layout.dialog_en_common_tips_child_two;
               break;
            case 3:
               var2 = R.layout.dialog_en_common_tips_child_one;
               break;
            case 4:
               var2 = R.layout.dialog_en_common_tips_child_two;
               break;
            case 5:
               var2 = R.layout.dialog_en_common_tips_child_level;
               break;
            case 6:
               var2 = R.layout.dialog_en_common_tips_child_level_two;
               break;
            case 7:
               var2 = R.layout.dialog_en_common_tips_child_up_level;
               break;
            case 8:
               var2 = R.layout.dialog_en_common_tips_child_play_audio;
               break;
            case 9:
               var2 = R.layout.dialog_en_common_tips_child_question_not_pass;
               break;
            case 10:
               var2 = R.layout.dialog_en_common_tips_child_question_pass;
               break;
            case 11:
               var2 = R.layout.dialog_en_common_tips_child_question_done;
               break;
            case 12:
               var2 = R.layout.dialog_en_common_tips_child_question_not_pass_with_percent;
               break;
            case 13:
               var2 = R.layout.dialog_en_common_tips_child_question_pass_with_percent;
               break;
            case 14:
               var2 = R.layout.dialog_landscape_game_child_one;
               break;
            case 15:
               var2 = R.layout.dialog_landscape_game_child_two;
               break;
            default:
               throw new NoWhenBranchMatchedException();
         }

         var6 = var3.inflate(var2, (ViewGroup)null, false);
      } else {
         var6 = null;
      }

      TextView var7;
      if (var6 != null) {
         var7 = (TextView)var6.findViewById(R.id.tv_dialog_en_common_tips_title);
      } else {
         var7 = null;
      }

      this.tvTitle = var7;
      if (var6 != null) {
         var7 = (TextView)var6.findViewById(R.id.tv_dialog_en_common_tips_content);
      } else {
         var7 = null;
      }

      this.tvContent = var7;
      Button var8;
      if (var6 != null) {
         var8 = (Button)var6.findViewById(R.id.btn_dialog_en_common_tips_accept);
      } else {
         var8 = null;
      }

      this.btnSure = var8;
      StrokeTextView var9;
      if (var6 != null) {
         var9 = (StrokeTextView)var6.findViewById(R.id.btn_dialog_en_common_tips_accept_stroke);
      } else {
         var9 = null;
      }

      this.btnStrokeSure = var9;
      if (var6 != null) {
         var8 = (Button)var6.findViewById(R.id.btn_dialog_en_common_tips_cancel);
      } else {
         var8 = null;
      }

      this.btnCancel = var8;
      if (var6 != null) {
         var9 = (StrokeTextView)var6.findViewById(R.id.btn_dialog_en_common_tips_cancel_stroke);
      } else {
         var9 = null;
      }

      this.btnStrokeCancel = var9;
      LottieAnimationView var15 = var5;
      if (var6 != null) {
         var15 = (LottieAnimationView)var6.findViewById(R.id.lav_dialog_en_common_tips_audio);
      }

      this.lavAudio = var15;
      var8 = this.btnSure;
      if (var8 != null) {
         ViewKt.clickDelay$default((View)var8, (Function1)(new Function1<Button, Unit>(this) {
            final EnCommonTipsDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(Button var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.param.isCanAutoDismiss()) {
                  this.this$0.dismiss();
               }

               this.this$0.callback.invoke(this.this$0, DialogButtonType.SURE);
            }
         }), 0, 0, false, 14, (Object)null);
      }

      var9 = this.btnStrokeSure;
      if (var9 != null) {
         ViewKt.clickDelay$default((View)var9, (Function1)(new Function1<StrokeTextView, Unit>(this) {
            final EnCommonTipsDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(StrokeTextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.param.isCanAutoDismiss()) {
                  this.this$0.dismiss();
               }

               this.this$0.callback.invoke(this.this$0, DialogButtonType.SURE);
            }
         }), 0, 0, false, 14, (Object)null);
      }

      var8 = this.btnCancel;
      if (var8 != null) {
         ViewKt.clickDelay$default((View)var8, (Function1)(new Function1<Button, Unit>(this) {
            final EnCommonTipsDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(Button var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.param.isCanAutoDismiss()) {
                  this.this$0.dismiss();
               }

               this.this$0.callback.invoke(this.this$0, DialogButtonType.CANCEL);
            }
         }), 0, 0, false, 14, (Object)null);
      }

      var9 = this.btnStrokeCancel;
      if (var9 != null) {
         ViewKt.clickDelay$default((View)var9, (Function1)(new Function1<StrokeTextView, Unit>(this) {
            final EnCommonTipsDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(StrokeTextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.param.isCanAutoDismiss()) {
                  this.this$0.dismiss();
               }

               this.this$0.callback.invoke(this.this$0, DialogButtonType.CANCEL);
            }
         }), 0, 0, false, 14, (Object)null);
      }

      var15 = this.lavAudio;
      if (var15 != null) {
         ViewKt.clickDelay$default((View)var15, (Function1)(new Function1<LottieAnimationView, Unit>(this) {
            final EnCommonTipsDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(LottieAnimationView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               MediaPlayerUtil var3 = this.this$0.mediaPlayerUtil;
               boolean var2 = true;
               if (var3 == null || !var3.isPlaying()) {
                  var2 = false;
               }

               if (var2) {
                  var1 = this.this$0.lavAudio;
                  if (var1 != null) {
                     var1.setBackgroundResource(R.drawable.icon_common_pause_yellow);
                  }
               } else {
                  var1 = this.this$0.lavAudio;
                  if (var1 != null) {
                     var1.setBackgroundResource(R.drawable.icon_common_replay_yellow);
                  }
               }

               var3 = this.this$0.mediaPlayerUtil;
               if (var3 != null) {
                  var3.playOrPause();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      Window var16 = this.getWindow();
      if (var16 != null) {
         var16.setLayout(-1, -2);
      }

      DialogEnCommonInput var17 = this.param;
      var5 = this.tvTitle;
      if (var5 != null) {
         var5.setText((CharSequence)var17.getTitle());
      }

      if (var17.getContentIsHtml()) {
         var5 = this.tvContent;
         if (var5 != null) {
            var5.setText((CharSequence)Html.fromHtml(var17.getContentHtml()), BufferType.SPANNABLE);
         }

         var5 = this.tvContent;
         if (var5 != null) {
            var5.setMovementMethod(ScrollingMovementMethod.getInstance());
         }
      } else if (var17.getContentIsSpannableStringBuilder()) {
         var5 = this.tvContent;
         if (var5 != null) {
            var5.setText((CharSequence)var17.getContentSpan());
         }

         var5 = this.tvContent;
         if (var5 != null) {
            var5.setMovementMethod(ScrollingMovementMethod.getInstance());
         }
      } else {
         var5 = this.tvContent;
         if (var5 != null) {
            var5.setText((CharSequence)var17.getContent());
         }
      }

      DialogEnCommonType var10 = var17.getType();
      if (EnCommonTipsDialog.WhenMappings.$EnumSwitchMapping$0[var10.ordinal()] == 8) {
         LottieAnimationView var12;
         if (var17.isCanPlay()) {
            MediaPlayerUtil var11 = new MediaPlayerUtil(true, (Function0)null, (Function2)null, (Function2)null, (Function0)null, (Function3)null, 62, (DefaultConstructorMarker)null);
            this.mediaPlayerUtil = var11;
            var11.playUrl(var17.getPlayUrl());
            var12 = this.lavAudio;
            if (var12 != null) {
               var12.setVisibility(0);
            }
         } else {
            var12 = this.lavAudio;
            if (var12 != null) {
               var12.setVisibility(8);
            }
         }
      }

      var5 = this.tvTitle;
      if (var5 != null) {
         var5.setGravity(this.param.getTitleGravity());
      }

      var5 = this.tvContent;
      if (var5 != null) {
         var5.setGravity(this.param.getContentGravity());
      }

      UtilExtsKt.todo(var17.getSureTips(), (Function0)(new Function0<Unit>(this) {
         final EnCommonTipsDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            Button var1 = this.this$0.btnSure;
            if (var1 != null) {
               var1.setText((CharSequence)ResourceUtils.getString(R.string.ok));
            }

            StrokeTextView var2 = this.this$0.btnStrokeSure;
            if (var2 != null) {
               var2.setText((CharSequence)ResourceUtils.getString(R.string.ok));
            }

         }
      }), (Function0)(new Function0<Unit>(this, var17) {
         final DialogEnCommonInput $this_run;
         final EnCommonTipsDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke() {
            Button var1 = this.this$0.btnSure;
            if (var1 != null) {
               var1.setText((CharSequence)this.$this_run.getSureTips());
            }

            StrokeTextView var2 = this.this$0.btnStrokeSure;
            if (var2 != null) {
               var2.setText((CharSequence)this.$this_run.getSureTips());
            }

         }
      }));
      UtilExtsKt.todo(var17.getCancelTips(), (Function0)(new Function0<Unit>(this) {
         final EnCommonTipsDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            Button var1 = this.this$0.btnCancel;
            if (var1 != null) {
               var1.setText((CharSequence)ResourceUtils.getString(R.string.cancel));
            }

            StrokeTextView var2 = this.this$0.btnStrokeCancel;
            if (var2 != null) {
               var2.setText((CharSequence)ResourceUtils.getString(R.string.cancel));
            }

         }
      }), (Function0)(new Function0<Unit>(this, var17) {
         final DialogEnCommonInput $this_run;
         final EnCommonTipsDialog this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke() {
            Button var1 = this.this$0.btnCancel;
            if (var1 != null) {
               var1.setText((CharSequence)this.$this_run.getCancelTips());
            }

            StrokeTextView var2 = this.this$0.btnStrokeCancel;
            if (var2 != null) {
               var2.setText((CharSequence)this.$this_run.getCancelTips());
            }

         }
      }));
      Button var13;
      StrokeTextView var14;
      if (var17.getSureBackground() != 0) {
         var13 = this.btnSure;
         if (var13 != null) {
            var13.setBackgroundResource(var17.getSureBackground());
         }

         var14 = this.btnStrokeSure;
         if (var14 != null) {
            var14.setBackgroundResource(var17.getSureBackground());
         }
      }

      if (var17.getCancelBackground() != 0) {
         var13 = this.btnCancel;
         if (var13 != null) {
            var13.setBackgroundResource(var17.getCancelBackground());
         }

         var14 = this.btnStrokeCancel;
         if (var14 != null) {
            var14.setBackgroundResource(var17.getCancelBackground());
         }
      }

      if (var17.getSureTextColor() != 0) {
         var13 = this.btnSure;
         if (var13 != null) {
            var13.setTextColor(var17.getSureTextColor());
         }

         var14 = this.btnStrokeSure;
         if (var14 != null) {
            var14.setTextColor(var17.getSureTextColor());
         }
      }

      if (var17.getCancelTextColor() != 0) {
         var13 = this.btnCancel;
         if (var13 != null) {
            var13.setTextColor(var17.getCancelTextColor());
         }

         var14 = this.btnStrokeCancel;
         if (var14 != null) {
            var14.setTextColor(var17.getCancelTextColor());
         }
      }

      this.setCanceledOnTouchOutside(var17.getCanceledOnTouchOutside());
      this.setCancelable(var17.getCancelable());
      if (this.param.getType() == DialogEnCommonType.QUESTION_NOT_PASS || this.param.getType() == DialogEnCommonType.QUESTION_PASS || this.param.getType() == DialogEnCommonType.QUESTION_DONE || this.param.getType() == DialogEnCommonType.QUESTION_PASS_WITH_PERCENT || this.param.getType() == DialogEnCommonType.QUESTION_NOT_PASS_WITH_PERCENT) {
         var1.llDialogEnCommonTipsRoot.setPadding(0, 0, 0, 0);
      }

      var1.llDialogEnCommonTipsRoot.addView(var6);
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[DialogEnCommonType.values().length];
         var0[DialogEnCommonType.ONE.ordinal()] = 1;
         var0[DialogEnCommonType.TWO.ordinal()] = 2;
         var0[DialogEnCommonType.ONE_CLOSE.ordinal()] = 3;
         var0[DialogEnCommonType.TWO_CLOSE.ordinal()] = 4;
         var0[DialogEnCommonType.LEVEL.ordinal()] = 5;
         var0[DialogEnCommonType.LEVEL_TWO.ordinal()] = 6;
         var0[DialogEnCommonType.UP_LEVEL.ordinal()] = 7;
         var0[DialogEnCommonType.PLAY_AUDIO.ordinal()] = 8;
         var0[DialogEnCommonType.QUESTION_NOT_PASS.ordinal()] = 9;
         var0[DialogEnCommonType.QUESTION_PASS.ordinal()] = 10;
         var0[DialogEnCommonType.QUESTION_DONE.ordinal()] = 11;
         var0[DialogEnCommonType.QUESTION_NOT_PASS_WITH_PERCENT.ordinal()] = 12;
         var0[DialogEnCommonType.QUESTION_PASS_WITH_PERCENT.ordinal()] = 13;
         var0[DialogEnCommonType.LANDSCAPE_GAME_ONE.ordinal()] = 14;
         var0[DialogEnCommonType.LANDSCAPE_GAME_TWO.ordinal()] = 15;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
