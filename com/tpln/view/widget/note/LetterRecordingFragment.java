package com.tpln.view.widget.note;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Chronometer;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.LDBusEvent;
import com.tpln.view.R;
import com.tpln.view.databinding.UserLetterFragmentRecordingBinding;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0012H\u0002J\u0006\u0010\u001e\u001a\u00020\u0012J\b\u0010\u001f\u001a\u00020\u0012H\u0002J\b\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\u0012H\u0002J\u001a\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0016J\u001a\u0010\"\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"},
   d2 = {"Lcom/tpln/view/widget/note/LetterRecordingFragment;", "Landroidx/fragment/app/DialogFragment;", "Lcom/tpln/view/widget/note/PullTransport$OnAudioChunkPulledListener;", "()V", "binding", "Lcom/tpln/view/databinding/UserLetterFragmentRecordingBinding;", "isPause", "", "mOnChronometerTickListener", "Landroid/widget/Chronometer$OnChronometerTickListener;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "recorder", "Lcom/tpln/view/widget/note/DataRecorder;", "recordingTime", "", "isShowing", "onAudioChunkPulled", "", "audioChunk", "Lcom/tpln/view/widget/note/AudioChunk;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onSuccess", "path", "", "recordingContinueStart", "recordingPause", "recordingReStart", "recordingStart", "recordingStop", "show", "manager", "Landroidx/fragment/app/FragmentManager;", "tag", "", "transaction", "Landroidx/fragment/app/FragmentTransaction;", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LetterRecordingFragment extends DialogFragment implements PullTransport.OnAudioChunkPulledListener {
   public Map<Integer, View> _$_findViewCache;
   private UserLetterFragmentRecordingBinding binding;
   private boolean isPause;
   private final Chronometer.OnChronometerTickListener mOnChronometerTickListener;
   private final View.OnClickListener mOnClickListener;
   private DataRecorder recorder;
   private long recordingTime;

   // $FF: synthetic method
   public static void $r8$lambda$ZIdrDvRw3mS6PasKtFJGDkB5_6w/* $FF was: $r8$lambda$ZIdrDvRw3mS6PasKtFJGDkB5-6w*/(LetterRecordingFragment var0, View var1) {
      mOnClickListener$lambda-1(var0, var1);
   }

   // $FF: synthetic method
   public static boolean $r8$lambda$_yvqaEYfQ9wEdfQ_Fi27dhm3jnI/* $FF was: $r8$lambda$_yvqaEYfQ9wEdfQ-Fi27dhm3jnI*/(LetterRecordingFragment var0, DialogInterface var1, int var2, KeyEvent var3) {
      return onCreateDialog$lambda-0(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$nv2Y7DIcIvqh_vxpF7AJ5tNbYpM(LetterRecordingFragment var0, Chronometer var1) {
      mOnChronometerTickListener$lambda-2(var0, var1);
   }

   public LetterRecordingFragment() {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super();
      this.mOnClickListener = new LetterRecordingFragment$$ExternalSyntheticLambda1(this);
      this.mOnChronometerTickListener = new LetterRecordingFragment$$ExternalSyntheticLambda2(this);
   }

   private static final void mOnChronometerTickListener$lambda_2/* $FF was: mOnChronometerTickListener$lambda-2*/(LetterRecordingFragment var0, Chronometer var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      long var2 = SystemClock.elapsedRealtime();
      UserLetterFragmentRecordingBinding var4 = var0.binding;
      UserLetterFragmentRecordingBinding var5 = var4;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var5 = null;
      }

      if (var2 - var5.chronometer.getBase() > 60000L) {
         var0.recordingStop();
      }

   }

   private static final void mOnClickListener$lambda_1/* $FF was: mOnClickListener$lambda-1*/(LetterRecordingFragment var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      int var2 = var1.getId();
      int var3 = R.id.iv_recording_control;
      Object var8 = null;
      UserLetterFragmentRecordingBinding var7 = null;
      if (var2 == var3) {
         boolean var6 = var1.isSelected() ^ true;
         if (var6) {
            var0.recordingContinueStart();
         } else {
            var0.recordingPause();
         }

         UserLetterFragmentRecordingBinding var9 = var0.binding;
         if (var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            var9 = var7;
         }

         var9.ivRecordingControl.setSelected(var6);
      } else if (var2 == R.id.tv_recording_retry) {
         var0.recordingReStart();
      } else if (var2 == R.id.tv_recording_over) {
         long var4 = SystemClock.elapsedRealtime();
         var7 = var0.binding;
         if (var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            var7 = (UserLetterFragmentRecordingBinding)var8;
         }

         if (var4 - var7.chronometer.getBase() < 1000L) {
            UIExtsKt.globalToast(R.string.record_time_is_short, 16);
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
            return;
         }

         var0.recordingStop();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final boolean onCreateDialog$lambda_0/* $FF was: onCreateDialog$lambda-0*/(LetterRecordingFragment var0, DialogInterface var1, int var2, KeyEvent var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var3.getAction() == 0 && var2 == 4) {
         var0.dismissAllowingStateLoss();
         return true;
      } else {
         return false;
      }
   }

   private final void recordingContinueStart() {
      DataRecorder var1 = this.recorder;
      if (var1 != null) {
         var1.resumeRecording();
      }

      this.isPause = false;
      UserLetterFragmentRecordingBinding var3 = this.binding;
      Object var2 = null;
      UserLetterFragmentRecordingBinding var4 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = null;
      }

      var4.ivRecordingControl.setSelected(true);
      var3 = this.binding;
      var4 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = null;
      }

      var4.chronometer.setBase(SystemClock.elapsedRealtime() - this.recordingTime);
      var4 = this.binding;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = (UserLetterFragmentRecordingBinding)var2;
      }

      var4.chronometer.start();
   }

   private final void recordingReStart() {
      this.recordingTime = 0L;
      UserLetterFragmentRecordingBinding var2 = this.binding;
      UserLetterFragmentRecordingBinding var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var1 = null;
      }

      var1.chronometer.setBase(SystemClock.elapsedRealtime());
      DataRecorder var5 = this.recorder;
      if (var5 != null) {
         var5.onDestroy();
      }

      String var3 = ConstantsUtils.Companion.getPATH_DAY_THINK_RECORD();
      String var6 = (new SimpleDateFormat(this.getString(R.string.personal_format_time))).format(new Date());
      PullTransport var7 = (PullTransport)(new PullTransport.Default()).setOnAudioChunkPulledListener(var3, var6, (PullTransport.OnAudioChunkPulledListener)this);
      File var4 = new File(var3);
      if (!var4.exists()) {
         var4.mkdirs();
      }

      StringBuilder var8 = new StringBuilder();
      var8.append(var3);
      var8.append('/');
      var8.append(var6);
      var8.append(".pcm");
      this.recorder = new DataRecorder(new File(var8.toString()), var7);
      this.isPause = false;
      this.recordingStart();
   }

   private final void recordingStart() {
      DataRecorder var1 = this.recorder;
      if (var1 != null) {
         var1.startRecording();
      }

      UserLetterFragmentRecordingBinding var3 = this.binding;
      Object var2 = null;
      UserLetterFragmentRecordingBinding var4 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = null;
      }

      var4.ivRecordingControl.setSelected(true);
      var3 = this.binding;
      var4 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = null;
      }

      var4.chronometer.setBase(SystemClock.elapsedRealtime());
      var4 = this.binding;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var4 = (UserLetterFragmentRecordingBinding)var2;
      }

      var4.chronometer.start();
   }

   private final void recordingStop() {
      if (!this.isPause) {
         this.recordingTime = 0L;
         UserLetterFragmentRecordingBinding var5 = this.binding;
         Object var4 = null;
         UserLetterFragmentRecordingBinding var3 = var5;
         if (var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            var3 = null;
         }

         var3.chronometer.stop();
         long var1 = SystemClock.elapsedRealtime();
         var3 = this.binding;
         if (var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            var3 = (UserLetterFragmentRecordingBinding)var4;
         }

         this.recordingTime = var1 - var3.chronometer.getBase();
      }

      DataRecorder var6 = this.recorder;
      if (var6 != null) {
         var6.stopRecording();
      }

   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.getView();
         if (var2 != null) {
            var2 = var2.findViewById(var1);
            if (var2 != null) {
               var4.put(var1, var2);
               return var2;
            }
         }

         var2 = null;
      }

      return var2;
   }

   public final boolean isShowing() {
      Dialog var3 = this.getDialog();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (this.isAdded()) {
            var3 = this.getDialog();
            Intrinsics.checkNotNull(var3);
            var1 = var2;
            if (var3.isShowing()) {
               var1 = true;
            }
         }
      }

      return var1;
   }

   public void onAudioChunkPulled(AudioChunk var1) {
      Intrinsics.checkNotNullParameter(var1, "audioChunk");
      byte[] var5 = var1.toBytes();

      for(int var2 = 0; (double)var2 < var1.maxAmplitude(); var2 += 60) {
         UserLetterFragmentRecordingBinding var4 = this.binding;
         UserLetterFragmentRecordingBinding var3 = var4;
         if (var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            var3 = null;
         }

         var3.waveView.addData(var5[var2]);
      }

   }

   public Dialog onCreateDialog(Bundle var1) {
      super.onCreateDialog(var1);
      String var3 = ConstantsUtils.Companion.getPATH_DAY_THINK_RECORD();
      String var6 = (new SimpleDateFormat(this.getString(R.string.personal_format_time))).format(new Date());
      PullTransport var4 = (PullTransport)(new PullTransport.Default()).setOnAudioChunkPulledListener(var3, var6, (PullTransport.OnAudioChunkPulledListener)this);
      File var5 = new File(var3);
      if (!var5.exists()) {
         var5.mkdirs();
      }

      StringBuilder var13 = new StringBuilder();
      var13.append(var3);
      var13.append('/');
      var13.append(var6);
      var13.append(".pcm");
      this.recorder = new DataRecorder(new File(var13.toString()), var4);
      LayoutInflater var7 = LayoutInflater.from(this.getContext());
      int var2 = R.layout.user_letter_fragment_recording;
      var3 = null;
      ViewDataBinding var8 = DataBindingUtil.inflate(var7, var2, (ViewGroup)null, false);
      Intrinsics.checkNotNullExpressionValue(var8, "inflate(\n            inf…ng, null, false\n        )");
      this.binding = (UserLetterFragmentRecordingBinding)var8;
      BaseOutSideDialog var14 = (BaseOutSideDialog)(new BaseOutSideDialog(this.getActivity(), R.style.DialogStyle) {
         protected void onTouchOutside() {
            UIExtsKt.globalToast(R.string.recording, 16);
         }
      });
      var14.requestWindowFeature(1);
      UserLetterFragmentRecordingBinding var11 = this.binding;
      UserLetterFragmentRecordingBinding var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var9 = null;
      }

      var14.setContentView(var9.getRoot());
      var14.setCanceledOnTouchOutside(false);
      Window var12 = var14.getWindow();
      if (var12 != null) {
         WindowManager.LayoutParams var10 = var12.getAttributes();
         var10.width = this.getResources().getDimensionPixelOffset(R.dimen.dp_540);
         var10.height = this.getResources().getDimensionPixelOffset(R.dimen.dp_107);
         var10.y = this.getResources().getDimensionPixelOffset(R.dimen.dp_75);
         var12.setAttributes(var10);
         var12.setGravity(80);
         var12.setWindowAnimations(R.style.DialogAnimation);
      }

      var14.setOnKeyListener(new LetterRecordingFragment$$ExternalSyntheticLambda0(this));
      this.recordingStart();
      var11 = this.binding;
      var9 = var11;
      if (var11 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var9 = null;
      }

      var9.setListener(this.mOnClickListener);
      var9 = this.binding;
      if (var9 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var9 = var3;
      }

      var9.chronometer.setOnChronometerTickListener(this.mOnChronometerTickListener);
      return (Dialog)var14;
   }

   public void onDestroy() {
      super.onDestroy();
      DataRecorder var1 = this.recorder;
      if (var1 != null) {
         var1.onDestroy();
      }

   }

   // $FF: synthetic method
   public void onDestroyView() {
      super.onDestroyView();
      this._$_clearFindViewByIdCache();
   }

   public void onHiddenChanged(boolean var1) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   public void onResume() {
      super.onResume();
      SensorsDataAutoTrackHelper.trackFragmentResume(this);
   }

   public void onSuccess(String var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      ArrayList var2 = new ArrayList();
      var2.add(var1);
      var2.add(this.recordingTime);
      LDBus.INSTANCE.post(new LDBusEvent("note_finish_record", ArrayList.class, var2));
      this.dismissAllowingStateLoss();
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public final void recordingPause() {
      this.isPause = true;
      DataRecorder var3 = this.recorder;
      if (var3 != null) {
         var3.pauseRecording();
      }

      UserLetterFragmentRecordingBinding var5 = this.binding;
      Object var4 = null;
      UserLetterFragmentRecordingBinding var6 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var6 = null;
      }

      var6.ivRecordingControl.setSelected(false);
      long var1 = SystemClock.elapsedRealtime();
      var5 = this.binding;
      var6 = var5;
      if (var5 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var6 = null;
      }

      this.recordingTime = var1 - var6.chronometer.getBase();
      var6 = this.binding;
      if (var6 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("binding");
         var6 = (UserLetterFragmentRecordingBinding)var4;
      }

      var6.chronometer.stop();
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }

   public int show(FragmentTransaction var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "transaction");

      try {
         int var3 = super.show(var1, var2);
         return var3;
      } catch (IllegalStateException var4) {
         return -1;
      }
   }

   public void show(FragmentManager var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "manager");

      try {
         super.show(var1, var2);
      } catch (IllegalStateException var3) {
      }

   }
}
