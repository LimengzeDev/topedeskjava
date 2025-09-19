package com.tpln.webview;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000 &2\u00020\u0001:\u0004&'()B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010\u001a\u001a\u00020\nJ\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u001c\u001a\u00020\u001dJ\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\nJ\u0006\u0010 \u001a\u00020\u001dJ\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0016J\u0010\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\u0013J\u0006\u0010%\u001a\u00020\u001dR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0018\u00010\bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0018\u00010\u0011R\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"},
   d2 = {"Lcom/tpln/webview/VolumeChangeUtil;", "", "context", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "curSound", "", "headsetPlugReceiver", "Lcom/tpln/webview/VolumeChangeUtil$HeadsetPlugReceiver;", "isHeadset", "", "isHeadsetFirst", "mAudioManager", "Landroid/media/AudioManager;", "mContext", "mRegistered", "mVolumeBroadcastReceiver", "Lcom/tpln/webview/VolumeChangeUtil$VolumeBroadcastReceiver;", "mVolumeChangeListener", "Lcom/tpln/webview/VolumeChangeUtil$VolumeChangeListener;", "maxVolume", "sound", "", "getCurSound", "getCurrentMusicVolume", "getMaxMusicVolume", "getSystemCurSound", "getVolumeChangeListener", "registerReceiver", "", "setHeadsetFirst", "headsetFirst", "setNormalSound", "setSound", "s", "setVolumeChangeListener", "volumeChangeListener", "unregisterReceiver", "Companion", "HeadsetPlugReceiver", "VolumeBroadcastReceiver", "VolumeChangeListener", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class VolumeChangeUtil {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String EXTRA_VOLUME_STREAM_TYPE = "android.media.EXTRA_VOLUME_STREAM_TYPE";
   public static final String VOLUME_CHANGED_ACTION = "android.media.VOLUME_CHANGED_ACTION";
   private int curSound;
   private HeadsetPlugReceiver headsetPlugReceiver;
   private boolean isHeadset;
   private boolean isHeadsetFirst;
   private AudioManager mAudioManager;
   private Activity mContext;
   private boolean mRegistered;
   private VolumeBroadcastReceiver mVolumeBroadcastReceiver;
   private VolumeChangeListener mVolumeChangeListener;
   private int maxVolume;
   private double sound;

   public VolumeChangeUtil(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super();
      this.isHeadsetFirst = true;
      this.sound = 0.5;
      this.mContext = var1;
      int var2 = 15;
      this.maxVolume = 15;
      Object var3 = var1.getApplicationContext().getSystemService("audio");
      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.media.AudioManager");
      AudioManager var4 = (AudioManager)var3;
      this.mAudioManager = var4;
      if (var4 != null) {
         var2 = var4.getStreamMaxVolume(3);
      }

      this.maxVolume = var2;
      if (!this.getSystemCurSound()) {
         this.setNormalSound();
      }

   }

   public final int getCurSound() {
      return this.curSound;
   }

   public final int getCurrentMusicVolume() {
      AudioManager var2 = this.mAudioManager;
      int var1;
      if (var2 != null) {
         var1 = var2.getStreamVolume(3);
      } else {
         var1 = -1;
      }

      return var1;
   }

   public final int getMaxMusicVolume() {
      AudioManager var2 = this.mAudioManager;
      int var1;
      if (var2 != null) {
         var1 = var2.getStreamMaxVolume(3);
      } else {
         var1 = 15;
      }

      return var1;
   }

   public final boolean getSystemCurSound() {
      boolean var1;
      if ((double)this.getCurrentMusicVolume() > (double)this.getMaxMusicVolume() * this.sound) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final VolumeChangeListener getVolumeChangeListener() {
      return this.mVolumeChangeListener;
   }

   public final void registerReceiver() {
      this.mVolumeBroadcastReceiver = new VolumeBroadcastReceiver(this, this);
      IntentFilter var1 = new IntentFilter();
      var1.addAction("android.media.VOLUME_CHANGED_ACTION");
      Activity var2 = this.mContext;
      if (var2 != null) {
         var2.registerReceiver((BroadcastReceiver)this.mVolumeBroadcastReceiver, var1);
      }

      this.headsetPlugReceiver = new HeadsetPlugReceiver(this, this);
      IntentFilter var4 = new IntentFilter();
      var4.addAction("android.intent.action.HEADSET_PLUG");
      Activity var3 = this.mContext;
      if (var3 != null) {
         var3.registerReceiver((BroadcastReceiver)this.headsetPlugReceiver, var4);
      }

      this.mRegistered = true;
   }

   public final void setHeadsetFirst(boolean var1) {
      this.isHeadsetFirst = var1;
   }

   public final void setNormalSound() {
      AudioManager var1 = this.mAudioManager;
      if (var1 != null) {
         var1.setStreamVolume(3, (int)((double)this.getMaxMusicVolume() * this.sound + (double)1), 4);
      }

   }

   public final void setSound(double var1) {
      this.sound = var1;
   }

   public final void setVolumeChangeListener(VolumeChangeListener var1) {
      this.mVolumeChangeListener = var1;
   }

   public final void unregisterReceiver() {
      if (this.mRegistered) {
         Exception var10000;
         label46: {
            Activity var1;
            boolean var10001;
            try {
               var1 = this.mContext;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label46;
            }

            if (var1 != null) {
               try {
                  var1.unregisterReceiver((BroadcastReceiver)this.mVolumeBroadcastReceiver);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label46;
               }
            }

            try {
               var1 = this.mContext;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label46;
            }

            if (var1 != null) {
               try {
                  var1.unregisterReceiver((BroadcastReceiver)this.headsetPlugReceiver);
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label46;
               }
            }

            try {
               this.mVolumeChangeListener = null;
               this.mRegistered = false;
               return;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"},
      d2 = {"Lcom/tpln/webview/VolumeChangeUtil$Companion;", "", "()V", "EXTRA_VOLUME_STREAM_TYPE", "", "VOLUME_CHANGED_ACTION", "webview_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/tpln/webview/VolumeChangeUtil$HeadsetPlugReceiver;", "Landroid/content/BroadcastReceiver;", "volumeChangeObserver", "Lcom/tpln/webview/VolumeChangeUtil;", "(Lcom/tpln/webview/VolumeChangeUtil;Lcom/tpln/webview/VolumeChangeUtil;)V", "mObserverWeakReference", "Ljava/lang/ref/WeakReference;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "webview_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class HeadsetPlugReceiver extends BroadcastReceiver {
      private final WeakReference<VolumeChangeUtil> mObserverWeakReference;
      final VolumeChangeUtil this$0;

      public HeadsetPlugReceiver(VolumeChangeUtil var1, VolumeChangeUtil var2) {
         Intrinsics.checkNotNullParameter(var2, "volumeChangeObserver");
         this.this$0 = var1;
         super();
         this.mObserverWeakReference = new WeakReference(var2);
      }

      public void onReceive(Context var1, Intent var2) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "intent");
         if (var2.hasExtra("state")) {
            VolumeChangeUtil var3 = (VolumeChangeUtil)this.mObserverWeakReference.get();
            if (var3 != null) {
               VolumeChangeListener var4 = var3.getVolumeChangeListener();
               if (var2.getIntExtra("state", 0) == 0) {
                  if (var4 != null) {
                     var4.onVolumeChanged(999);
                     this.this$0.curSound = 999;
                     this.this$0.isHeadset = false;
                  }
               } else if (var2.getIntExtra("state", 0) == 1 && var4 != null) {
                  var4.onVolumeChanged(-999);
                  this.this$0.curSound = -999;
                  this.this$0.isHeadset = true;
               }
            }
         }

      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/tpln/webview/VolumeChangeUtil$VolumeBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "volumeChangeObserver", "Lcom/tpln/webview/VolumeChangeUtil;", "(Lcom/tpln/webview/VolumeChangeUtil;Lcom/tpln/webview/VolumeChangeUtil;)V", "mObserverWeakReference", "Ljava/lang/ref/WeakReference;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "webview_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class VolumeBroadcastReceiver extends BroadcastReceiver {
      private final WeakReference<VolumeChangeUtil> mObserverWeakReference;
      final VolumeChangeUtil this$0;

      public VolumeBroadcastReceiver(VolumeChangeUtil var1, VolumeChangeUtil var2) {
         Intrinsics.checkNotNullParameter(var2, "volumeChangeObserver");
         this.this$0 = var1;
         super();
         this.mObserverWeakReference = new WeakReference(var2);
      }

      public void onReceive(Context var1, Intent var2) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "intent");
         if (Intrinsics.areEqual((Object)"android.media.VOLUME_CHANGED_ACTION", (Object)var2.getAction()) && var2.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3) {
            VolumeChangeUtil var5 = (VolumeChangeUtil)this.mObserverWeakReference.get();
            if (var5 != null) {
               VolumeChangeListener var4 = var5.getVolumeChangeListener();
               if (var4 != null) {
                  int var3 = var5.getCurrentMusicVolume();
                  if (this.this$0.isHeadsetFirst && this.this$0.isHeadset) {
                     return;
                  }

                  var5 = this.this$0;
                  if ((double)var3 >= (double)var5.maxVolume * this.this$0.sound) {
                     var4.onVolumeChanged(var3);
                  } else {
                     var3 = -var3;
                     var4.onVolumeChanged(var3);
                  }

                  var5.curSound = var3;
               }
            }
         }

      }
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"},
      d2 = {"Lcom/tpln/webview/VolumeChangeUtil$VolumeChangeListener;", "", "onVolumeChanged", "", "volume", "", "webview_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface VolumeChangeListener {
      void onVolumeChanged(int var1);
   }
}
