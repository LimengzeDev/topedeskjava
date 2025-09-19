package com.tpln.view.dialog;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.view.R;
import com.tpln.view.databinding.DialogEnCommonTipsRootBinding;
import com.tpln.view.exts.DialogKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001OBÃ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\u0012\b\u0002\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n¢\u0006\u0002\u0010\u0013J\b\u00100\u001a\u00020\u000bH\u0016J\b\u00101\u001a\u000202H\u0016J\u0010\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0002H\u0016J\b\u00105\u001a\u00020\u000bH\u0016J\b\u00106\u001a\u00020\u000bH\u0002J\u0018\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u0002022\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\u000bH\u0002J\b\u0010<\u001a\u00020\u000bH\u0002J\b\u0010=\u001a\u00020\u000bH\u0002J\b\u0010>\u001a\u00020\u000bH\u0002J\u0010\u0010?\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020(H\u0002J\b\u0010A\u001a\u00020\u000bH\u0002J\b\u0010B\u001a\u00020\u000bH\u0002J\b\u0010C\u001a\u00020\u000bH\u0002J\b\u0010D\u001a\u00020\u000bH\u0002J\u0010\u0010E\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010H\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010J\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010K\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010L\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010M\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002J\u0010\u0010N\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0006H\u0002R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082D¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0010\u0010-\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006P"},
   d2 = {"Lcom/tpln/view/dialog/MedSkipDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/view/databinding/DialogEnCommonTipsRootBinding;", "mContext", "Landroid/content/Context;", "showGuide", "", "titleTips", "", "singleSkipClick", "Lkotlin/Function0;", "", "skipAllClick", "continueClick", "singleSkipNextClick", "skipAllNextClick", "continueNextClick", "onGuideDismiss", "onDialogDismiss", "(Landroid/content/Context;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "NO_MP3_DELAY", "", "ivContinue", "Landroid/widget/ImageView;", "ivContinueNext", "ivSingleSkip", "ivSingleSkipNext", "ivSkipAll", "ivSkipAllNext", "llContinueTip", "Landroid/widget/RelativeLayout;", "llContinueTipLottie", "Lcom/airbnb/lottie/LottieAnimationView;", "llSingleSkipTip", "llSingleSkipTipLottie", "llSkipAllTip", "llSkipAllTipLottie", "getMContext", "()Landroid/content/Context;", "mCurrMediaType", "Lcom/tpln/view/dialog/MedSkipDialog$MediaType;", "mMediaPlayer", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "getTitleTips", "()Ljava/lang/String;", "waveHandLottie1", "waveHandLottie2", "waveHandLottie3", "dismiss", "getLayoutId", "", "initView", "binding", "initWidthHeight", "onContinueMp3Completion", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onSingleSkipMp3Completion", "onSkipAllMp3Completion", "onTitleMp3Completion", "playContinueMp3", "playMediaMp3", "type", "playSingleSkipMp3", "playSkipAllMp3", "playSkipTitleMp3", "releaseResources", "showContinueAnimation", "isShow", "showContinueTipView", "showSingleSkipAnimation", "showSingleSkipTipView", "showSkipAllAnimation", "showSkipAllTipView", "showWaveHandOneAnimation", "showWaveHandThreeAnimation", "showWaveHandTwoAnimation", "MediaType", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MedSkipDialog extends BaseDialog<DialogEnCommonTipsRootBinding> {
   private final long NO_MP3_DELAY;
   private final Function0<Unit> continueClick;
   private final Function0<Unit> continueNextClick;
   private ImageView ivContinue;
   private ImageView ivContinueNext;
   private ImageView ivSingleSkip;
   private ImageView ivSingleSkipNext;
   private ImageView ivSkipAll;
   private ImageView ivSkipAllNext;
   private RelativeLayout llContinueTip;
   private LottieAnimationView llContinueTipLottie;
   private RelativeLayout llSingleSkipTip;
   private LottieAnimationView llSingleSkipTipLottie;
   private RelativeLayout llSkipAllTip;
   private LottieAnimationView llSkipAllTipLottie;
   private final Context mContext;
   private MediaType mCurrMediaType;
   private MediaPlayerUtil mMediaPlayer;
   private final Function0<Unit> onDialogDismiss;
   private final Function0<Unit> onGuideDismiss;
   private final boolean showGuide;
   private final Function0<Unit> singleSkipClick;
   private final Function0<Unit> singleSkipNextClick;
   private final Function0<Unit> skipAllClick;
   private final Function0<Unit> skipAllNextClick;
   private final String titleTips;
   private LottieAnimationView waveHandLottie1;
   private LottieAnimationView waveHandLottie2;
   private LottieAnimationView waveHandLottie3;

   // $FF: synthetic method
   public static void $r8$lambda$AozOYNM5efGvMmyxe_mmkWhCvC0/* $FF was: $r8$lambda$AozOYNM5efGvMmyxe-mmkWhCvC0*/(MedSkipDialog var0) {
      playSkipTitleMp3$lambda-8(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$L0v_f37qgZ0wfQ_n52UyA7ttbtI/* $FF was: $r8$lambda$L0v-f37qgZ0wfQ_n52UyA7ttbtI*/(MedSkipDialog var0) {
      playContinueMp3$lambda-11(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$MsQfg_cGBe1o9XyJLEc9HpwMS3w(MedSkipDialog var0) {
      playSingleSkipMp3$lambda-9(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$TsQYoVshujQ8C8bQBPMLVhdS5d8(MedSkipDialog var0) {
      playSkipAllMp3$lambda-10(var0);
   }

   public MedSkipDialog(Context var1, boolean var2, String var3, Function0<Unit> var4, Function0<Unit> var5, Function0<Unit> var6, Function0<Unit> var7, Function0<Unit> var8, Function0<Unit> var9, Function0<Unit> var10, Function0<Unit> var11) {
      Intrinsics.checkNotNullParameter(var1, "mContext");
      super(var1);
      this.mContext = var1;
      this.showGuide = var2;
      this.titleTips = var3;
      this.singleSkipClick = var4;
      this.skipAllClick = var5;
      this.continueClick = var6;
      this.singleSkipNextClick = var7;
      this.skipAllNextClick = var8;
      this.continueNextClick = var9;
      this.onGuideDismiss = var10;
      this.onDialogDismiss = var11;
      this.NO_MP3_DELAY = 5000L;
      this.mCurrMediaType = MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_NOT_START;
      this.mMediaPlayer = new MediaPlayerUtil(true, (Function0)null.INSTANCE, (Function2)null, (Function2)null, (Function0)(new Function0<Unit>(this) {
         final MedSkipDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            MediaType var2 = this.this$0.mCurrMediaType;
            int var1 = null.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 == 4) {
                        this.this$0.onContinueMp3Completion();
                     }
                  } else {
                     this.this$0.onSkipAllMp3Completion();
                  }
               } else {
                  this.this$0.onSingleSkipMp3Completion();
               }
            } else {
               this.this$0.onTitleMp3Completion();
            }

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
               int[] var0 = new int[MedSkipDialog.MediaType.values().length];
               var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_TITLE.ordinal()] = 1;
               var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_SINGLE_SKIP.ordinal()] = 2;
               var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_SKIP_ALL.ordinal()] = 3;
               var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_CONTINUE.ordinal()] = 4;
               $EnumSwitchMapping$0 = var0;
            }
         }
      }), (Function3)(new Function3<MediaPlayer, Integer, Integer, Unit>(this) {
         final MedSkipDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(MediaPlayer var1, int var2, int var3) {
            Activity var4 = (Activity)this.this$0.getMContext();
            if (var4 != null && !var4.isDestroyed() && !var4.isFinishing()) {
               StringBuilder var5 = new StringBuilder();
               var5.append("err ");
               var5.append(var2);
               var5.append("; ");
               var5.append(var3);
               UIExtsKt.toast$default(var4, var5.toString(), 0, 2, (Object)null);
            }

         }
      }), 12, (DefaultConstructorMarker)null);
   }

   // $FF: synthetic method
   public MedSkipDialog(Context var1, boolean var2, String var3, Function0 var4, Function0 var5, Function0 var6, Function0 var7, Function0 var8, Function0 var9, Function0 var10, Function0 var11, int var12, DefaultConstructorMarker var13) {
      if ((var12 & 2) != 0) {
         var2 = false;
      }

      var13 = null;
      if ((var12 & 4) != 0) {
         var3 = null;
      }

      if ((var12 & 8) != 0) {
         var4 = null;
      }

      if ((var12 & 16) != 0) {
         var5 = null;
      }

      if ((var12 & 32) != 0) {
         var6 = null;
      }

      if ((var12 & 64) != 0) {
         var7 = null;
      }

      if ((var12 & 128) != 0) {
         var8 = null;
      }

      if ((var12 & 256) != 0) {
         var9 = null;
      }

      if ((var12 & 512) != 0) {
         var10 = null;
      }

      if ((var12 & 1024) != 0) {
         var11 = var13;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   private final void onContinueMp3Completion() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.showWaveHandTwoAnimation(false);
         this.showWaveHandThreeAnimation(true);
      }

      this.showContinueAnimation(false);
      ImageView var1 = this.ivContinueNext;
      if (var1 != null) {
         var1.setEnabled(true);
      }

      Function0 var2 = this.onGuideDismiss;
      if (var2 != null) {
         Unit var3 = (Unit)var2.invoke();
      }

   }

   private final void onSingleSkipMp3Completion() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.showWaveHandTwoAnimation(false);
         this.showWaveHandThreeAnimation(true);
      }

      this.showSingleSkipAnimation(false);
      ImageView var1 = this.ivSingleSkipNext;
      if (var1 != null) {
         var1.setEnabled(true);
      }

   }

   private final void onSkipAllMp3Completion() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.showWaveHandTwoAnimation(false);
         this.showWaveHandThreeAnimation(true);
      }

      this.showSkipAllAnimation(false);
      ImageView var1 = this.ivSkipAllNext;
      if (var1 != null) {
         var1.setEnabled(true);
      }

   }

   private final void onTitleMp3Completion() {
      this.showWaveHandTwoAnimation(false);
      this.showWaveHandThreeAnimation(true);
      if (this.showGuide) {
         if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
            this.showWaveHandThreeAnimation(false);
            this.showWaveHandTwoAnimation(true);
         }

         this.showSingleSkipTipView(true);
         this.playSingleSkipMp3();
         this.showSingleSkipAnimation(true);
      }

   }

   private final void playContinueMp3() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.playMediaMp3(MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_CONTINUE);
      } else {
         (new Handler(Looper.getMainLooper())).postDelayed(new MedSkipDialog$$ExternalSyntheticLambda1(this), this.NO_MP3_DELAY);
      }

   }

   private static final void playContinueMp3$lambda_11/* $FF was: playContinueMp3$lambda-11*/(MedSkipDialog var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.onContinueMp3Completion();
   }

   private final void playMediaMp3(MediaType var1) {
      Activity var6 = (Activity)this.mContext;
      if (var6 != null && !var6.isDestroyed() && !var6.isFinishing()) {
         this.mCurrMediaType = var1;
         int var2 = MedSkipDialog.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
         Object var5 = null;
         AssetFileDescriptor var7 = null;
         AssetManager var4 = null;
         MediaPlayerUtil var3 = null;
         AssetManager var8;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 == 4) {
                     var4 = var6.getAssets();
                     var7 = var3;
                     if (var4 != null) {
                        var7 = var4.openFd(String.valueOf(ResourceUtils.getString(R.string.med_skip_guide_audio_continue)));
                     }

                     var3 = this.mMediaPlayer;
                     if (var3 != null) {
                        var3.playAssetFileDescriptor(var7);
                     }
                  }
               } else {
                  var8 = var6.getAssets();
                  var7 = (AssetFileDescriptor)var5;
                  if (var8 != null) {
                     var7 = var8.openFd(String.valueOf(ResourceUtils.getString(R.string.med_skip_guide_audio_skip_all)));
                  }

                  var3 = this.mMediaPlayer;
                  if (var3 != null) {
                     var3.playAssetFileDescriptor(var7);
                  }
               }
            } else {
               var8 = var6.getAssets();
               if (var8 != null) {
                  var7 = var8.openFd(String.valueOf(ResourceUtils.getString(R.string.med_skip_guide_audio_single_skip)));
               }

               var3 = this.mMediaPlayer;
               if (var3 != null) {
                  var3.playAssetFileDescriptor(var7);
               }
            }
         } else {
            var8 = var6.getAssets();
            var7 = var4;
            if (var8 != null) {
               var7 = var8.openFd(String.valueOf(ResourceUtils.getString(R.string.med_skip_audio_title)));
            }

            var3 = this.mMediaPlayer;
            if (var3 != null) {
               var3.playAssetFileDescriptor(var7);
            }
         }
      }

   }

   private final void playSingleSkipMp3() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.playMediaMp3(MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_SINGLE_SKIP);
      } else {
         (new Handler(Looper.getMainLooper())).postDelayed(new MedSkipDialog$$ExternalSyntheticLambda2(this), this.NO_MP3_DELAY);
      }

   }

   private static final void playSingleSkipMp3$lambda_9/* $FF was: playSingleSkipMp3$lambda-9*/(MedSkipDialog var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.onSingleSkipMp3Completion();
   }

   private final void playSkipAllMp3() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.playMediaMp3(MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_SKIP_ALL);
      } else {
         (new Handler(Looper.getMainLooper())).postDelayed(new MedSkipDialog$$ExternalSyntheticLambda3(this), this.NO_MP3_DELAY);
      }

   }

   private static final void playSkipAllMp3$lambda_10/* $FF was: playSkipAllMp3$lambda-10*/(MedSkipDialog var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.onSkipAllMp3Completion();
   }

   private final void playSkipTitleMp3() {
      if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
         this.playMediaMp3(MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_TITLE);
      } else {
         (new Handler(Looper.getMainLooper())).postDelayed(new MedSkipDialog$$ExternalSyntheticLambda0(this), this.NO_MP3_DELAY);
      }

   }

   private static final void playSkipTitleMp3$lambda_8/* $FF was: playSkipTitleMp3$lambda-8*/(MedSkipDialog var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.onTitleMp3Completion();
   }

   private final void releaseResources() {
      Exception var10000;
      label207: {
         MediaPlayerUtil var1;
         boolean var10001;
         try {
            var1 = this.mMediaPlayer;
         } catch (Exception var29) {
            var10000 = var29;
            var10001 = false;
            break label207;
         }

         if (var1 != null) {
            try {
               var1.destroy();
            } catch (Exception var28) {
               var10000 = var28;
               var10001 = false;
               break label207;
            }
         }

         LottieAnimationView var30;
         try {
            var30 = this.waveHandLottie1;
         } catch (Exception var27) {
            var10000 = var27;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.removeAllAnimatorListeners();
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.waveHandLottie1;
         } catch (Exception var25) {
            var10000 = var25;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.cancelAnimation();
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.waveHandLottie1;
         } catch (Exception var23) {
            var10000 = var23;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.clearAnimation();
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.waveHandLottie2;
         } catch (Exception var21) {
            var10000 = var21;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.cancelAnimation();
            } catch (Exception var20) {
               var10000 = var20;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.waveHandLottie2;
         } catch (Exception var19) {
            var10000 = var19;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.clearAnimation();
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.waveHandLottie3;
         } catch (Exception var17) {
            var10000 = var17;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.cancelAnimation();
            } catch (Exception var16) {
               var10000 = var16;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.waveHandLottie3;
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.clearAnimation();
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.llSingleSkipTipLottie;
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.cancelAnimation();
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.llSingleSkipTipLottie;
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.clearAnimation();
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.llSkipAllTipLottie;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.cancelAnimation();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.llSkipAllTipLottie;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.clearAnimation();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.llContinueTipLottie;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label207;
         }

         if (var30 != null) {
            try {
               var30.cancelAnimation();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label207;
            }
         }

         try {
            var30 = this.llContinueTipLottie;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
            break label207;
         }

         if (var30 == null) {
            return;
         }

         try {
            var30.clearAnimation();
            return;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var31 = var10000;
      var31.printStackTrace();
   }

   private final void showContinueAnimation(boolean var1) {
      LottieAnimationView var3;
      if (var1) {
         Activity var2 = (Activity)this.mContext;
         if (var2 != null && !var2.isDestroyed() && !var2.isFinishing()) {
            var3 = this.llContinueTipLottie;
            if (var3 != null) {
               ViewKt.visible((View)var3);
            }

            var3 = this.llContinueTipLottie;
            if (var3 != null) {
               var3.playAnimation();
            }
         }
      } else {
         var3 = this.llContinueTipLottie;
         if (var3 != null) {
            var3.cancelAnimation();
         }

         var3 = this.llContinueTipLottie;
         if (var3 != null) {
            var3.clearAnimation();
         }

         var3 = this.llContinueTipLottie;
         if (var3 != null) {
            ViewKt.gone((View)var3);
         }
      }

   }

   private final void showContinueTipView(boolean var1) {
      RelativeLayout var3;
      if (var1) {
         ImageView var2 = this.ivContinueNext;
         if (var2 != null) {
            var2.setEnabled(false);
         }

         var3 = this.llContinueTip;
         if (var3 != null) {
            ViewKt.visible((View)var3);
         }
      } else {
         var3 = this.llContinueTip;
         if (var3 != null) {
            ViewKt.inVisible((View)var3);
         }
      }

   }

   private final void showSingleSkipAnimation(boolean var1) {
      LottieAnimationView var3;
      if (var1) {
         Activity var2 = (Activity)this.mContext;
         if (var2 != null && !var2.isDestroyed() && !var2.isFinishing()) {
            var3 = this.llSingleSkipTipLottie;
            if (var3 != null) {
               ViewKt.visible((View)var3);
            }

            var3 = this.llSingleSkipTipLottie;
            if (var3 != null) {
               var3.playAnimation();
            }
         }
      } else {
         var3 = this.llSingleSkipTipLottie;
         if (var3 != null) {
            var3.cancelAnimation();
         }

         var3 = this.llSingleSkipTipLottie;
         if (var3 != null) {
            var3.clearAnimation();
         }

         var3 = this.llSingleSkipTipLottie;
         if (var3 != null) {
            ViewKt.gone((View)var3);
         }
      }

   }

   private final void showSingleSkipTipView(boolean var1) {
      RelativeLayout var3;
      if (var1) {
         ImageView var2 = this.ivSingleSkipNext;
         if (var2 != null) {
            var2.setEnabled(false);
         }

         var3 = this.llSingleSkipTip;
         if (var3 != null) {
            ViewKt.visible((View)var3);
         }
      } else {
         var3 = this.llSingleSkipTip;
         if (var3 != null) {
            ViewKt.inVisible((View)var3);
         }
      }

   }

   private final void showSkipAllAnimation(boolean var1) {
      LottieAnimationView var3;
      if (var1) {
         Activity var2 = (Activity)this.mContext;
         if (var2 != null && !var2.isDestroyed() && !var2.isFinishing()) {
            var3 = this.llSkipAllTipLottie;
            if (var3 != null) {
               ViewKt.visible((View)var3);
            }

            var3 = this.llSkipAllTipLottie;
            if (var3 != null) {
               var3.playAnimation();
            }
         }
      } else {
         var3 = this.llSkipAllTipLottie;
         if (var3 != null) {
            var3.cancelAnimation();
         }

         var3 = this.llSkipAllTipLottie;
         if (var3 != null) {
            var3.clearAnimation();
         }

         var3 = this.llSkipAllTipLottie;
         if (var3 != null) {
            ViewKt.gone((View)var3);
         }
      }

   }

   private final void showSkipAllTipView(boolean var1) {
      RelativeLayout var3;
      if (var1) {
         ImageView var2 = this.ivSkipAllNext;
         if (var2 != null) {
            var2.setEnabled(false);
         }

         var3 = this.llSkipAllTip;
         if (var3 != null) {
            ViewKt.visible((View)var3);
         }
      } else {
         var3 = this.llSkipAllTip;
         if (var3 != null) {
            ViewKt.inVisible((View)var3);
         }
      }

   }

   private final void showWaveHandOneAnimation(boolean var1) {
      LottieAnimationView var3;
      if (var1) {
         Activity var2 = (Activity)this.mContext;
         if (var2 != null && !var2.isDestroyed() && !var2.isFinishing()) {
            var3 = this.waveHandLottie1;
            if (var3 != null) {
               ViewKt.visible((View)var3);
            }

            var3 = this.waveHandLottie1;
            if (var3 != null) {
               var3.playAnimation();
            }
         }
      } else {
         var3 = this.waveHandLottie1;
         if (var3 != null) {
            var3.cancelAnimation();
         }

         var3 = this.waveHandLottie1;
         if (var3 != null) {
            var3.clearAnimation();
         }

         var3 = this.waveHandLottie1;
         if (var3 != null) {
            ViewKt.gone((View)var3);
         }
      }

   }

   private final void showWaveHandThreeAnimation(boolean var1) {
      LottieAnimationView var4;
      if (var1) {
         Activity var3 = (Activity)this.mContext;
         if (var3 != null && !var3.isDestroyed() && !var3.isFinishing()) {
            var4 = this.waveHandLottie3;
            boolean var2 = true;
            if (var4 == null || !var4.isAnimating()) {
               var2 = false;
            }

            if (var2) {
               var4 = this.waveHandLottie3;
               if (var4 != null) {
                  var4.cancelAnimation();
               }

               var4 = this.waveHandLottie3;
               if (var4 != null) {
                  var4.clearAnimation();
               }
            }

            var4 = this.waveHandLottie3;
            if (var4 != null) {
               ViewKt.visible((View)var4);
            }

            var4 = this.waveHandLottie3;
            if (var4 != null) {
               var4.playAnimation();
            }
         }
      } else {
         var4 = this.waveHandLottie3;
         if (var4 != null) {
            var4.cancelAnimation();
         }

         var4 = this.waveHandLottie3;
         if (var4 != null) {
            var4.clearAnimation();
         }

         var4 = this.waveHandLottie3;
         if (var4 != null) {
            ViewKt.gone((View)var4);
         }
      }

   }

   private final void showWaveHandTwoAnimation(boolean var1) {
      LottieAnimationView var4;
      if (var1) {
         Activity var3 = (Activity)this.mContext;
         if (var3 != null && !var3.isDestroyed() && !var3.isFinishing()) {
            var4 = this.waveHandLottie2;
            boolean var2 = true;
            if (var4 == null || !var4.isAnimating()) {
               var2 = false;
            }

            if (var2) {
               var4 = this.waveHandLottie2;
               if (var4 != null) {
                  var4.cancelAnimation();
               }

               var4 = this.waveHandLottie2;
               if (var4 != null) {
                  var4.clearAnimation();
               }
            }

            var4 = this.waveHandLottie2;
            if (var4 != null) {
               ViewKt.visible((View)var4);
            }

            var4 = this.waveHandLottie2;
            if (var4 != null) {
               var4.playAnimation();
            }
         }
      } else {
         var4 = this.waveHandLottie2;
         if (var4 != null) {
            var4.cancelAnimation();
         }

         var4 = this.waveHandLottie2;
         if (var4 != null) {
            var4.clearAnimation();
         }

         var4 = this.waveHandLottie2;
         if (var4 != null) {
            ViewKt.gone((View)var4);
         }
      }

   }

   public void dismiss() {
      this.releaseResources();
      Function0 var1 = this.onDialogDismiss;
      if (var1 != null) {
         Unit var2 = (Unit)var1.invoke();
      }

      super.dismiss();
   }

   public int getLayoutId() {
      return R.layout.dialog_en_common_tips_root;
   }

   public final Context getMContext() {
      return this.mContext;
   }

   public final String getTitleTips() {
      return this.titleTips;
   }

   public void initView(DialogEnCommonTipsRootBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      Boolean var4 = AppManagerKt.isPlugin();
      Boolean var7 = true;
      Context var10;
      if (Intrinsics.areEqual((Object)var4, (Object)var7)) {
         var10 = RePlugin.getHostContext();
      } else {
         var10 = this.mContext;
      }

      LayoutInflater var6 = LayoutInflater.from(this.mContext);
      int var2;
      if (var10.getResources().getConfiguration().orientation == 2 && Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)var7)) {
         var2 = R.layout.med_skip_dialog_land;
      } else {
         var2 = R.layout.med_skip_dialog;
      }

      Object var5 = null;
      View var12 = var6.inflate(var2, (ViewGroup)null, false);
      byte var3 = 50;
      short var9;
      if (this.showGuide) {
         var9 = 110;
      } else {
         var9 = 230;
      }

      LinearLayout var8 = var1.llDialogEnCommonTipsRoot;
      if (var10.getResources().getConfiguration().orientation == 2 && Intrinsics.areEqual((Object)AppManagerKt.isPlugin(), (Object)var7)) {
         var9 = var3;
      }

      var8.setPadding(0, var9, 0, 0);
      this.setCancelable(false);
      this.setCanceledOnTouchOutside(false);
      String var14 = this.titleTips;
      if (var14 != null) {
         TextView var11;
         if (var12 != null) {
            var11 = (TextView)var12.findViewById(R.id.tvTitle);
         } else {
            var11 = null;
         }

         if (var11 != null) {
            var11.setText((CharSequence)var14);
         }
      }

      ImageView var13;
      if (var12 != null) {
         var13 = (ImageView)var12.findViewById(R.id.ivSingleSkip);
      } else {
         var13 = null;
      }

      this.ivSingleSkip = var13;
      if (var12 != null) {
         var13 = (ImageView)var12.findViewById(R.id.ivSkipAll);
      } else {
         var13 = null;
      }

      this.ivSkipAll = var13;
      if (var12 != null) {
         var13 = (ImageView)var12.findViewById(R.id.ivContinue);
      } else {
         var13 = null;
      }

      this.ivContinue = var13;
      if (var12 != null) {
         var13 = (ImageView)var12.findViewById(R.id.ivSingleSkipNext);
      } else {
         var13 = null;
      }

      this.ivSingleSkipNext = var13;
      if (var12 != null) {
         var13 = (ImageView)var12.findViewById(R.id.ivSkipAllNext);
      } else {
         var13 = null;
      }

      this.ivSkipAllNext = var13;
      if (var12 != null) {
         var13 = (ImageView)var12.findViewById(R.id.ivContinueNext);
      } else {
         var13 = null;
      }

      this.ivContinueNext = var13;
      LottieAnimationView var15;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.waveHandLottie1);
      } else {
         var15 = null;
      }

      this.waveHandLottie1 = var15;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.waveHandLottie2);
      } else {
         var15 = null;
      }

      this.waveHandLottie2 = var15;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.waveHandLottie3);
      } else {
         var15 = null;
      }

      this.waveHandLottie3 = var15;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.llSingleSkipTipLottie);
      } else {
         var15 = null;
      }

      this.llSingleSkipTipLottie = var15;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.llSkipAllTipLottie);
      } else {
         var15 = null;
      }

      this.llSkipAllTipLottie = var15;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.llContinueTipLottie);
      } else {
         var15 = null;
      }

      this.llContinueTipLottie = var15;
      RelativeLayout var16;
      if (var12 != null) {
         var16 = (RelativeLayout)var12.findViewById(R.id.llSingleSkipTip);
      } else {
         var16 = null;
      }

      this.llSingleSkipTip = var16;
      if (var12 != null) {
         var16 = (RelativeLayout)var12.findViewById(R.id.llSkipAllTip);
      } else {
         var16 = null;
      }

      this.llSkipAllTip = var16;
      if (var12 != null) {
         var16 = (RelativeLayout)var12.findViewById(R.id.llContinueTip);
      } else {
         var16 = null;
      }

      this.llContinueTip = var16;
      var13 = this.ivSingleSkip;
      if (var13 != null) {
         var13.setEnabled(this.showGuide ^ true);
      }

      var13 = this.ivSkipAll;
      if (var13 != null) {
         var13.setEnabled(this.showGuide ^ true);
      }

      var13 = this.ivContinue;
      if (var13 != null) {
         var13.setEnabled(this.showGuide ^ true);
      }

      var15 = (LottieAnimationView)var5;
      if (var12 != null) {
         var15 = (LottieAnimationView)var12.findViewById(R.id.waveHandLottie1);
      }

      if (var15 != null) {
         var15.addAnimatorListener((Animator.AnimatorListener)(new Animator.AnimatorListener(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationCancel(Animator var1) {
               Intrinsics.checkNotNullParameter(var1, "animation");
            }

            public void onAnimationEnd(Animator var1) {
               Intrinsics.checkNotNullParameter(var1, "animation");
               this.this$0.showWaveHandOneAnimation(false);
               this.this$0.showWaveHandTwoAnimation(true);
               this.this$0.playSkipTitleMp3();
            }

            public void onAnimationRepeat(Animator var1) {
               Intrinsics.checkNotNullParameter(var1, "animation");
            }

            public void onAnimationStart(Animator var1) {
               Intrinsics.checkNotNullParameter(var1, "animation");
            }
         }));
      }

      this.showWaveHandOneAnimation(true);
      var13 = this.ivSingleSkip;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.dismiss();
               Function0 var2 = this.this$0.singleSkipClick;
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      var13 = this.ivSkipAll;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.dismiss();
               Function0 var2 = this.this$0.skipAllClick;
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      var13 = this.ivContinue;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.dismiss();
               Function0 var2 = this.this$0.continueClick;
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      var13 = this.ivSingleSkipNext;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
                  this.this$0.showWaveHandThreeAnimation(false);
                  this.this$0.showWaveHandTwoAnimation(true);
               }

               this.this$0.showSingleSkipTipView(false);
               this.this$0.showSkipAllTipView(true);
               this.this$0.showSkipAllAnimation(true);
               this.this$0.playSkipAllMp3();
               Function0 var2 = this.this$0.singleSkipNextClick;
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      var13 = this.ivSkipAllNext;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               if (InternationalConfig.getStatus("initiationVideoAndAudio")) {
                  this.this$0.showWaveHandThreeAnimation(false);
                  this.this$0.showWaveHandTwoAnimation(true);
               }

               this.this$0.showSkipAllTipView(false);
               this.this$0.showContinueTipView(true);
               this.this$0.showContinueAnimation(true);
               this.this$0.playContinueMp3();
               Function0 var2 = this.this$0.skipAllNextClick;
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      var13 = this.ivContinueNext;
      if (var13 != null) {
         ViewKt.clickDelay$default((View)var13, (Function1)(new Function1<ImageView, Unit>(this) {
            final MedSkipDialog this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.showContinueTipView(false);
               var1 = this.this$0.ivSingleSkip;
               if (var1 != null) {
                  var1.setEnabled(true);
               }

               var1 = this.this$0.ivSkipAll;
               if (var1 != null) {
                  var1.setEnabled(true);
               }

               var1 = this.this$0.ivContinue;
               if (var1 != null) {
                  var1.setEnabled(true);
               }

               Function0 var2 = this.this$0.continueNextClick;
               if (var2 != null) {
                  Unit var3 = (Unit)var2.invoke();
               }

            }
         }), 0, 0, false, 14, (Object)null);
      }

      Window var17 = this.getWindow();
      if (var17 != null) {
         var17.setBackgroundDrawableResource(17170445);
      }

      if (var17 != null) {
         var17.setGravity(17);
      }

      var1.llDialogEnCommonTipsRoot.addView(var12);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidth(var1, 1.0F);
      DialogKt.setHeight(var1, 1.0F);
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      Intrinsics.checkNotNullParameter(var2, "event");
      if (var1 == 4) {
         this.dismiss();
         return true;
      } else {
         return super.onKeyDown(var1, var2);
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"},
      d2 = {"Lcom/tpln/view/dialog/MedSkipDialog$MediaType;", "", "index", "", "aliasName", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getAliasName", "()Ljava/lang/String;", "getIndex", "()I", "PLAY_MEDIA_TYPE_NOT_START", "PLAY_MEDIA_TYPE_TITLE", "PLAY_MEDIA_TYPE_SINGLE_SKIP", "PLAY_MEDIA_TYPE_SKIP_ALL", "PLAY_MEDIA_TYPE_CONTINUE", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum MediaType {
      private static final MediaType[] $VALUES = $values();
      PLAY_MEDIA_TYPE_CONTINUE(3, "播放继续游戏引导音频"),
      PLAY_MEDIA_TYPE_NOT_START(-1, "未播放"),
      PLAY_MEDIA_TYPE_SINGLE_SKIP(1, "播放跳过当前游戏引导音频"),
      PLAY_MEDIA_TYPE_SKIP_ALL(2, "播放跳过全部游戏引导音频"),
      PLAY_MEDIA_TYPE_TITLE(0, "播放弹框标题音频");

      private final String aliasName;
      private final int index;

      // $FF: synthetic method
      private static final MediaType[] $values() {
         return new MediaType[]{PLAY_MEDIA_TYPE_NOT_START, PLAY_MEDIA_TYPE_TITLE, PLAY_MEDIA_TYPE_SINGLE_SKIP, PLAY_MEDIA_TYPE_SKIP_ALL, PLAY_MEDIA_TYPE_CONTINUE};
      }

      private MediaType(int var3, String var4) {
         this.index = var3;
         this.aliasName = var4;
      }

      public final String getAliasName() {
         return this.aliasName;
      }

      public final int getIndex() {
         return this.index;
      }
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
         int[] var0 = new int[MedSkipDialog.MediaType.values().length];
         var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_TITLE.ordinal()] = 1;
         var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_SINGLE_SKIP.ordinal()] = 2;
         var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_SKIP_ALL.ordinal()] = 3;
         var0[MedSkipDialog.MediaType.PLAY_MEDIA_TYPE_CONTINUE.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
