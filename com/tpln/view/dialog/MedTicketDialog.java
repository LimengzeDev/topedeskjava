package com.tpln.view.dialog;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogMedTipsRootBinding;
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
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012#\b\u0002\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b\u0012#\b\u0002\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0002\u0010\u0012J\b\u0010E\u001a\u00020\u0010H\u0016J\b\u0010F\u001a\u00020\u0014H\u0016J\u0010\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u0002H\u0016J\u0006\u0010I\u001a\u00020\u0010J\u0010\u0010J\u001a\u00020\u00102\b\u0010K\u001a\u0004\u0018\u00010\bR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R,\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR,\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u0010\u0010-\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\u001a\u00101\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010(\"\u0004\b3\u0010*R\u001a\u00104\u001a\u00020'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00109\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\"\"\u0004\b;\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\"\"\u0004\b=\u0010$R\u001a\u0010>\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u0016\"\u0004\b@\u0010\u0018R\u0010\u0010A\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\bC\u0010D¨\u0006L"},
   d2 = {"Lcom/tpln/view/dialog/MedTicketDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogMedTipsRootBinding;", "context", "Landroid/content/Context;", "type", "Lcom/tpln/view/dialog/DialogType;", "title", "", "content", "clickOk", "Lkotlin/Function1;", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "view", "", "clickCancel", "(Landroid/content/Context;Lcom/tpln/view/dialog/DialogType;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "backgroundRes", "", "getBackgroundRes", "()I", "setBackgroundRes", "(I)V", "btnCancel", "Landroid/widget/TextView;", "btnClose", "Landroid/widget/ImageView;", "btnSure", "getClickCancel", "()Lkotlin/jvm/functions/Function1;", "getClickOk", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "contentTips", "isCanAutoDismiss", "", "()Z", "setCanAutoDismiss", "(Z)V", "isCanPlay", "setCanPlay", "ivBg", "mCancelable", "getMCancelable", "setMCancelable", "mCanceledOnTouchOutside", "getMCanceledOnTouchOutside", "setMCanceledOnTouchOutside", "mShowClose", "getMShowClose", "setMShowClose", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "mp3Url", "getMp3Url", "setMp3Url", "getTitle", "setTitle", "titleRes", "getTitleRes", "setTitleRes", "tvContent", "tvTitle", "getType", "()Lcom/tpln/view/dialog/DialogType;", "dismiss", "getLayoutId", "initView", "binding", "releaseMedia", "setContentTips", "tips", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MedTicketDialog extends BaseDialog<DialogMedTipsRootBinding> {
   private int backgroundRes;
   private TextView btnCancel;
   private ImageView btnClose;
   private TextView btnSure;
   private final Function1<View, Unit> clickCancel;
   private final Function1<View, Unit> clickOk;
   private String content;
   private String contentTips;
   private boolean isCanAutoDismiss;
   private boolean isCanPlay;
   private ImageView ivBg;
   private boolean mCancelable;
   private boolean mCanceledOnTouchOutside;
   private boolean mShowClose;
   private MediaPlayerUtil mediaPlayerUtil;
   private String mp3Url;
   private String title;
   private int titleRes;
   private TextView tvContent;
   private TextView tvTitle;
   private final DialogType type;

   public MedTicketDialog(Context var1, DialogType var2, String var3, String var4, Function1<? super View, Unit> var5, Function1<? super View, Unit> var6) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var5, "clickOk");
      Intrinsics.checkNotNullParameter(var6, "clickCancel");
      super(var1, 16973835);
      this.type = var2;
      this.title = var3;
      this.content = var4;
      this.clickOk = var5;
      this.clickCancel = var6;
      this.mCanceledOnTouchOutside = true;
      this.mCancelable = true;
      this.isCanAutoDismiss = true;
      this.mp3Url = "";
      this.mShowClose = true;
   }

   // $FF: synthetic method
   public MedTicketDialog(Context var1, DialogType var2, String var3, String var4, Function1 var5, Function1 var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 2) != 0) {
         var2 = DialogType.WEB_GAME_ABNORMAL_EXIT;
      }

      if ((var7 & 4) != 0) {
         var3 = "";
      }

      if ((var7 & 8) != 0) {
         var4 = ResourceUtils.getString(R.string.please_wait_moment);
      }

      if ((var7 & 16) != 0) {
         var5 = (Function1)null.INSTANCE;
      }

      if ((var7 & 32) != 0) {
         var6 = (Function1)null.INSTANCE;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   public void dismiss() {
      label46: {
         Exception var10000;
         label49: {
            ImageView var1;
            boolean var10001;
            try {
               var1 = this.ivBg;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label49;
            }

            if (var1 != null) {
               try {
                  var1.clearAnimation();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label49;
               }
            }

            try {
               this.ivBg = null;
               var1 = this.btnClose;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label49;
            }

            if (var1 != null) {
               try {
                  var1.clearAnimation();
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label49;
               }
            }

            try {
               this.btnClose = null;
               break label46;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
      }

      super.dismiss();
      MediaPlayerUtil var8 = this.mediaPlayerUtil;
      if (var8 != null) {
         var8.destroy();
      }

   }

   public final int getBackgroundRes() {
      return this.backgroundRes;
   }

   public final Function1<View, Unit> getClickCancel() {
      return this.clickCancel;
   }

   public final Function1<View, Unit> getClickOk() {
      return this.clickOk;
   }

   public final String getContent() {
      return this.content;
   }

   public int getLayoutId() {
      return R.layout.dialog_med_tips_root;
   }

   public final boolean getMCancelable() {
      return this.mCancelable;
   }

   public final boolean getMCanceledOnTouchOutside() {
      return this.mCanceledOnTouchOutside;
   }

   public final boolean getMShowClose() {
      return this.mShowClose;
   }

   public final String getMp3Url() {
      return this.mp3Url;
   }

   public final String getTitle() {
      return this.title;
   }

   public final int getTitleRes() {
      return this.titleRes;
   }

   public final DialogType getType() {
      return this.type;
   }

   public void initView(DialogMedTipsRootBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      LayoutInflater var3 = LayoutInflater.from(this.getContext());
      DialogType var4 = this.type;
      int var2 = MedTicketDialog.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         var2 = R.layout.dialog_med_web_game_dub_abnormal_exit;
      } else {
         var2 = R.layout.dialog_med_web_game_abnormal_exit;
      }

      var4 = null;
      View var5 = var3.inflate(var2, (ViewGroup)null, false);
      var1.llDialogEnCommonTipsRoot.setLayoutParams((ViewGroup.LayoutParams)(new FrameLayout.LayoutParams(-1, -2)));
      ImageView var6;
      if (var5 != null) {
         var6 = (ImageView)var5.findViewById(R.id.initiation_ticket_receive_bg);
      } else {
         var6 = null;
      }

      this.ivBg = var6;
      TextView var7;
      if (var5 != null) {
         var7 = (TextView)var5.findViewById(R.id.tv_title);
      } else {
         var7 = null;
      }

      this.tvTitle = var7;
      if (var5 != null) {
         var7 = (TextView)var5.findViewById(R.id.initiation_receive_tv);
      } else {
         var7 = null;
      }

      this.tvContent = var7;
      if (var5 != null) {
         var7 = (TextView)var5.findViewById(R.id.initiation_receive_tv_btn);
      } else {
         var7 = null;
      }

      this.btnSure = var7;
      if (var5 != null) {
         var7 = (TextView)var5.findViewById(R.id.initiation_receive_tv_cancel);
      } else {
         var7 = null;
      }

      this.btnCancel = var7;
      var6 = var4;
      if (var5 != null) {
         var6 = (ImageView)var5.findViewById(R.id.ivClose);
      }

      this.btnClose = var6;
      if (this.mShowClose) {
         if (var6 != null) {
            ViewKt.visible((View)var6);
         }
      } else if (var6 != null) {
         ViewKt.gone((View)var6);
      }

      var2 = this.backgroundRes;
      if (var2 > 0) {
         var6 = this.ivBg;
         if (var6 != null) {
            var6.setImageResource(var2);
         }
      }

      this.setCanceledOnTouchOutside(this.mCanceledOnTouchOutside);
      this.setCancelable(this.mCancelable);
      String var8 = this.contentTips;
      if (var8 != null) {
         var7 = this.tvContent;
         if (var7 != null) {
            var7.setText((CharSequence)var8);
         }
      } else {
         var7 = this.tvContent;
         if (var7 != null) {
            var7.setText((CharSequence)this.content);
         }
      }

      if (!TextUtils.isEmpty((CharSequence)this.title)) {
         var7 = this.tvTitle;
         if (var7 != null) {
            var7.setText((CharSequence)this.title);
         }
      } else {
         var2 = this.titleRes;
         if (var2 > 0) {
            var7 = this.tvTitle;
            if (var7 != null) {
               var7.setBackgroundResource(var2);
            }
         }
      }

      if (this.isCanPlay && !TextUtils.isEmpty((CharSequence)this.mp3Url)) {
         MediaPlayerUtil var9 = new MediaPlayerUtil(true, (Function0)null, (Function2)null, (Function2)null, (Function0)null, (Function3)null, 62, (DefaultConstructorMarker)null);
         this.mediaPlayerUtil = var9;
         var9.playAssetFileDescriptor(this.getContext().getAssets().openFd(this.mp3Url));
      }

      var7 = this.btnSure;
      if (var7 != null) {
         ViewKt.clickDelay$default((View)var7, (Function1)(new Function1<TextView, Unit>(this) {
            final MedTicketDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.isCanAutoDismiss()) {
                  this.this$0.dismiss();
               }

               this.this$0.getClickOk().invoke(var1);
            }
         }), 0, 0, false, 14, (Object)null);
      }

      var7 = this.btnCancel;
      if (var7 != null) {
         ViewKt.clickDelay$default((View)var7, (Function1)(new Function1<TextView, Unit>(this) {
            final MedTicketDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (this.this$0.isCanAutoDismiss()) {
                  this.this$0.dismiss();
               }

               this.this$0.getClickCancel().invoke(var1);
            }
         }), 0, 0, false, 14, (Object)null);
      }

      var6 = this.btnClose;
      if (var6 != null) {
         ViewKt.clickDelay$default((View)var6, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedTicketDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.dismiss();
            }
         }), 0, 0, false, 14, (Object)null);
      }

      Window var10 = this.getWindow();
      if (var10 != null) {
         var10.setBackgroundDrawableResource(17170445);
      }

      if (var10 != null) {
         var10.setGravity(17);
      }

      var1.llDialogEnCommonTipsRoot.addView(var5);
   }

   public final boolean isCanAutoDismiss() {
      return this.isCanAutoDismiss;
   }

   public final boolean isCanPlay() {
      return this.isCanPlay;
   }

   public final void releaseMedia() {
      MediaPlayerUtil var1 = this.mediaPlayerUtil;
      if (var1 != null) {
         var1.destroy();
      }

   }

   public final void setBackgroundRes(int var1) {
      this.backgroundRes = var1;
   }

   public final void setCanAutoDismiss(boolean var1) {
      this.isCanAutoDismiss = var1;
   }

   public final void setCanPlay(boolean var1) {
      this.isCanPlay = var1;
   }

   public final void setContent(String var1) {
      this.content = var1;
   }

   public final void setContentTips(String var1) {
      this.contentTips = var1;
      TextView var2 = this.tvContent;
      if (var2 != null) {
         var2.setText((CharSequence)var1);
      }

   }

   public final void setMCancelable(boolean var1) {
      this.mCancelable = var1;
   }

   public final void setMCanceledOnTouchOutside(boolean var1) {
      this.mCanceledOnTouchOutside = var1;
   }

   public final void setMShowClose(boolean var1) {
      this.mShowClose = var1;
   }

   public final void setMp3Url(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mp3Url = var1;
   }

   public final void setTitle(String var1) {
      this.title = var1;
   }

   public final void setTitleRes(int var1) {
      this.titleRes = var1;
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
         int[] var0 = new int[DialogType.values().length];
         var0[DialogType.WEB_GAME_ABNORMAL_EXIT.ordinal()] = 1;
         var0[DialogType.WEB_GAME_DUB_ABNORMAL_EXIT.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
