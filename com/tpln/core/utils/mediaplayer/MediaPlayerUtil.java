package com.tpln.core.utils.mediaplayer;

import android.app.Application;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.timing.TimingObserver;
import java.io.File;
import java.io.FileInputStream;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u008d\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u001a\b\u0002\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\t0\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\"\b\u0002\u0010\u000f\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\u0002\u0010\u0012J\u0006\u0010$\u001a\u00020\tJ\u0006\u0010%\u001a\u00020\fJ\u0006\u0010&\u001a\u00020\fJ\u0006\u0010'\u001a\u00020\u0006J\u001a\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u00112\u0006\u0010*\u001a\u00020\fH\u0016J\u0012\u0010+\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016J\"\u0010,\u001a\u00020\u00062\b\u0010)\u001a\u0004\u0018\u00010\u00112\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\fH\u0016J\u0012\u0010/\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0011H\u0016J\u0006\u00100\u001a\u00020\tJ\u0010\u00101\u001a\u00020\t2\b\u00102\u001a\u0004\u0018\u000103J\u0006\u00104\u001a\u00020\tJ\u0006\u00105\u001a\u00020\tJ\u0010\u00106\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0014J\u0010\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\u0006J\u0010\u0010:\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u0014J\u000e\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020=R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R%\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR+\u0010\u000f\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR#\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"},
   d2 = {"Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "Landroid/media/MediaPlayer$OnBufferingUpdateListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "autoStart", "", "prepared", "Lkotlin/Function0;", "", "progress", "Lkotlin/Function2;", "", "bufferingUpdate", "completion", "error", "Lkotlin/Function3;", "Landroid/media/MediaPlayer;", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;)V", "TIME_KEY", "", "getAutoStart", "()Z", "getBufferingUpdate", "()Lkotlin/jvm/functions/Function2;", "getCompletion", "()Lkotlin/jvm/functions/Function0;", "getError", "()Lkotlin/jvm/functions/Function3;", "isPrepared", "mPlayUrl", "mediaPlayer", "getPrepared", "getProgress", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "destroy", "getCurrentPosition", "getDuration", "isPlaying", "onBufferingUpdate", "mp", "percent", "onCompletion", "onError", "what", "extra", "onPrepared", "pause", "playAssetFileDescriptor", "assetFileDescriptor", "Landroid/content/res/AssetFileDescriptor;", "playOrContinue", "playOrPause", "playUrl", "url", "reset", "isPlay", "setPlayUrl", "setPlaybackSpeed", "speed", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MediaPlayerUtil implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
   private final String TIME_KEY;
   private final boolean autoStart;
   private final Function2<Integer, Integer, Unit> bufferingUpdate;
   private final Function0<Unit> completion;
   private final Function3<MediaPlayer, Integer, Integer, Unit> error;
   private volatile boolean isPrepared;
   private volatile String mPlayUrl;
   private MediaPlayer mediaPlayer;
   private final Function0<Unit> prepared;
   private final Function2<Integer, Integer, Unit> progress;
   private final TimingObserver timingObserver;

   public MediaPlayerUtil() {
      this(false, (Function0)null, (Function2)null, (Function2)null, (Function0)null, (Function3)null, 63, (DefaultConstructorMarker)null);
   }

   public MediaPlayerUtil(boolean var1, Function0<Unit> var2, Function2<? super Integer, ? super Integer, Unit> var3, Function2<? super Integer, ? super Integer, Unit> var4, Function0<Unit> var5, Function3<? super MediaPlayer, ? super Integer, ? super Integer, Unit> var6) {
      Intrinsics.checkNotNullParameter(var2, "prepared");
      Intrinsics.checkNotNullParameter(var3, "progress");
      Intrinsics.checkNotNullParameter(var4, "bufferingUpdate");
      Intrinsics.checkNotNullParameter(var5, "completion");
      Intrinsics.checkNotNullParameter(var6, "error");
      super();
      this.autoStart = var1;
      this.prepared = var2;
      this.progress = var3;
      this.bufferingUpdate = var4;
      this.completion = var5;
      this.error = var6;
      String var7 = UUID.randomUUID().toString();
      Intrinsics.checkNotNullExpressionValue(var7, "randomUUID().toString()");
      this.TIME_KEY = var7;
      TimingObserver var8 = new TimingObserver();
      var8.spaceTime(500L);
      this.timingObserver = var8;
      MediaPlayer var9 = new MediaPlayer();
      this.mediaPlayer = var9;
      var9.setAudioStreamType(3);
      var9 = this.mediaPlayer;
      if (var9 != null) {
         var9.setOnBufferingUpdateListener((MediaPlayer.OnBufferingUpdateListener)this);
      }

      var9 = this.mediaPlayer;
      if (var9 != null) {
         var9.setOnPreparedListener((MediaPlayer.OnPreparedListener)this);
      }

      var9 = this.mediaPlayer;
      if (var9 != null) {
         var9.setOnCompletionListener((MediaPlayer.OnCompletionListener)this);
      }

      var9 = this.mediaPlayer;
      if (var9 != null) {
         var9.setOnErrorListener((MediaPlayer.OnErrorListener)this);
      }

   }

   // $FF: synthetic method
   public MediaPlayerUtil(boolean var1, Function0 var2, Function2 var3, Function2 var4, Function0 var5, Function3 var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 1) != 0) {
         var1 = false;
      }

      if ((var7 & 2) != 0) {
         var2 = (Function0)null.INSTANCE;
      }

      if ((var7 & 4) != 0) {
         var3 = (Function2)null.INSTANCE;
      }

      if ((var7 & 8) != 0) {
         var4 = (Function2)null.INSTANCE;
      }

      if ((var7 & 16) != 0) {
         var5 = (Function0)null.INSTANCE;
      }

      if ((var7 & 32) != 0) {
         var6 = (Function3)null.INSTANCE;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static void reset$default(MediaPlayerUtil var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      var0.reset(var1);
   }

   public final void destroy() {
      this.timingObserver.removeObserver(this.TIME_KEY);
      MediaPlayer var1;
      if (this.isPrepared) {
         var1 = this.mediaPlayer;
         if (var1 != null) {
            var1.stop();
         }
      }

      this.isPrepared = false;
      var1 = this.mediaPlayer;
      if (var1 != null) {
         var1.release();
      }

      this.mediaPlayer = null;
   }

   public final boolean getAutoStart() {
      return this.autoStart;
   }

   public final Function2<Integer, Integer, Unit> getBufferingUpdate() {
      return this.bufferingUpdate;
   }

   public final Function0<Unit> getCompletion() {
      return this.completion;
   }

   public final int getCurrentPosition() {
      MediaPlayer var2 = this.mediaPlayer;
      int var1;
      if (var2 != null) {
         var1 = var2.getCurrentPosition();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public final int getDuration() {
      boolean var3 = this.isPrepared;
      byte var2 = 0;
      int var1 = var2;
      if (var3) {
         MediaPlayer var4 = this.mediaPlayer;
         var1 = var2;
         if (var4 != null) {
            var1 = var4.getDuration();
         }
      }

      return var1;
   }

   public final Function3<MediaPlayer, Integer, Integer, Unit> getError() {
      return this.error;
   }

   public final Function0<Unit> getPrepared() {
      return this.prepared;
   }

   public final Function2<Integer, Integer, Unit> getProgress() {
      return this.progress;
   }

   public final boolean isPlaying() {
      boolean var2 = false;
      boolean var1 = var2;

      label30: {
         boolean var10001;
         MediaPlayer var3;
         try {
            if (!this.isPrepared) {
               return var1;
            }

            var3 = this.mediaPlayer;
         } catch (IllegalStateException var5) {
            var10001 = false;
            break label30;
         }

         var1 = var2;
         if (var3 == null) {
            return var1;
         }

         try {
            var1 = var3.isPlaying();
            return var1;
         } catch (IllegalStateException var4) {
            var10001 = false;
         }
      }

      var1 = var2;
      return var1;
   }

   public void onBufferingUpdate(MediaPlayer var1, int var2) {
      if (this.isPrepared) {
         Function2 var3 = this.bufferingUpdate;
         Integer var4;
         if (var1 != null) {
            var4 = var1.getDuration();
         } else {
            var4 = null;
         }

         var3.invoke(var2, var4);
      }

   }

   public void onCompletion(MediaPlayer var1) {
      this.completion.invoke();
   }

   public boolean onError(MediaPlayer var1, int var2, int var3) {
      this.error.invoke(var1, var2, var3);
      return false;
   }

   public void onPrepared(MediaPlayer var1) {
      this.isPrepared = true;
      this.prepared.invoke();
      if (this.autoStart) {
         this.playOrContinue();
      }

   }

   public final void pause() {
      IllegalStateException var10000;
      label47: {
         boolean var10001;
         MediaPlayer var7;
         try {
            TimingObserver var2 = new TimingObserver();
            var2.removeObserver(this.getClass().getSimpleName());
            var7 = this.mediaPlayer;
         } catch (IllegalStateException var6) {
            var10000 = var6;
            var10001 = false;
            break label47;
         }

         boolean var1;
         label40: {
            var1 = true;
            if (var7 != null) {
               try {
                  if (var7.isPlaying()) {
                     break label40;
                  }
               } catch (IllegalStateException var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label47;
               }
            }

            var1 = false;
         }

         if (!var1) {
            return;
         }

         try {
            var7 = this.mediaPlayer;
         } catch (IllegalStateException var4) {
            var10000 = var4;
            var10001 = false;
            break label47;
         }

         if (var7 == null) {
            return;
         }

         try {
            var7.pause();
            return;
         } catch (IllegalStateException var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      IllegalStateException var8 = var10000;
      var8.printStackTrace();
   }

   public final void playAssetFileDescriptor(AssetFileDescriptor var1) {
      if (var1 == null) {
         String var16 = this.getClass().getSimpleName();
         Intrinsics.checkNotNullExpressionValue(var16, "this.javaClass.simpleName");
         L.el(var16, "播放的本地文件对象为空");
      } else {
         Exception var10000;
         label92: {
            MediaPlayer var3;
            boolean var10001;
            try {
               var3 = this.mediaPlayer;
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label92;
            }

            boolean var2;
            label82: {
               var2 = true;
               if (var3 != null) {
                  try {
                     if (var3.isPlaying()) {
                        break label82;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label92;
                  }
               }

               var2 = false;
            }

            if (var2) {
               try {
                  var3 = this.mediaPlayer;
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label92;
               }

               if (var3 != null) {
                  try {
                     var3.stop();
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label92;
                  }
               }
            }

            try {
               var3 = this.mediaPlayer;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label92;
            }

            if (var3 != null) {
               try {
                  var3.reset();
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label92;
               }
            }

            try {
               var3 = this.mediaPlayer;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label92;
            }

            if (var3 != null) {
               try {
                  var3.setDataSource(var1.getFileDescriptor(), var1.getStartOffset(), var1.getLength());
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label92;
               }
            }

            MediaPlayer var14;
            try {
               var14 = this.mediaPlayer;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label92;
            }

            if (var14 == null) {
               return;
            }

            try {
               var14.prepareAsync();
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var15 = var10000;
         var15.printStackTrace();
      }
   }

   public final void playOrContinue() {
      // $FF: Couldn't be decompiled
   }

   public final void playOrPause() {
      if (this.isPrepared) {
         try {
            if (this.isPlaying()) {
               this.pause();
            } else {
               this.playOrContinue();
            }
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      } else {
         this.playUrl(this.mPlayUrl);
      }

   }

   public final void playUrl(String var1) {
      if (TextUtils.isEmpty((CharSequence)var1)) {
         var1 = this.getClass().getSimpleName();
         Intrinsics.checkNotNullExpressionValue(var1, "this.javaClass.simpleName");
         L.el(var1, "播放的地址为空");
      } else {
         this.mPlayUrl = var1;

         Exception var10000;
         label271: {
            String var6;
            boolean var10001;
            try {
               var6 = this.mPlayUrl;
            } catch (Exception var33) {
               var10000 = var33;
               var10001 = false;
               break label271;
            }

            boolean var2;
            boolean var3;
            boolean var4;
            MediaPlayer var5;
            label262: {
               label261: {
                  var5 = null;
                  var3 = true;
                  var4 = true;
                  if (var6 != null) {
                     try {
                        if (StringsKt.startsWith$default(var6, "http", false, 2, (Object)null)) {
                           break label261;
                        }
                     } catch (Exception var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label271;
                     }
                  }

                  var2 = false;
                  break label262;
               }

               var2 = true;
            }

            if (var2) {
               label272: {
                  MediaPlayer var41;
                  try {
                     var41 = this.mediaPlayer;
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label272;
                  }

                  label170: {
                     label169: {
                        if (var41 != null) {
                           try {
                              if (var41.isPlaying()) {
                                 break label169;
                              }
                           } catch (Exception var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label272;
                           }
                        }

                        var2 = false;
                        break label170;
                     }

                     var2 = var4;
                  }

                  if (var2) {
                     try {
                        var41 = this.mediaPlayer;
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label272;
                     }

                     if (var41 != null) {
                        try {
                           var41.stop();
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label272;
                        }
                     }
                  }

                  try {
                     var41 = this.mediaPlayer;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label272;
                  }

                  if (var41 != null) {
                     try {
                        var41.reset();
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label272;
                     }
                  }

                  try {
                     var41 = this.mediaPlayer;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label272;
                  }

                  if (var41 == null) {
                     return;
                  }

                  try {
                     var41.setDataSource(this.mPlayUrl);
                     var41.prepareAsync();
                     return;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                  }
               }
            } else {
               label276: {
                  try {
                     var6 = this.mPlayUrl;
                  } catch (Exception var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label276;
                  }

                  label251: {
                     label250: {
                        if (var6 != null) {
                           try {
                              CharSequence var7 = (CharSequence)var6;
                              var6 = Environment.getExternalStorageDirectory().getAbsolutePath();
                              Intrinsics.checkNotNullExpressionValue(var6, "getExternalStorageDirectory().absolutePath");
                              if (StringsKt.contains$default(var7, (CharSequence)var6, false, 2, (Object)null)) {
                                 break label250;
                              }
                           } catch (Exception var37) {
                              var10000 = var37;
                              var10001 = false;
                              break label276;
                           }
                        }

                        var2 = false;
                        break label251;
                     }

                     var2 = true;
                  }

                  if (!var2) {
                     try {
                        var6 = this.mPlayUrl;
                     } catch (Exception var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label276;
                     }

                     label240: {
                        label239: {
                           if (var6 != null) {
                              try {
                                 CharSequence var44 = (CharSequence)var6;
                                 String var45 = Environment.getDataDirectory().getAbsolutePath();
                                 Intrinsics.checkNotNullExpressionValue(var45, "getDataDirectory().absolutePath");
                                 if (StringsKt.contains$default(var44, (CharSequence)var45, false, 2, (Object)null)) {
                                    break label239;
                                 }
                              } catch (Exception var36) {
                                 var10000 = var36;
                                 var10001 = false;
                                 break label276;
                              }
                           }

                           var2 = false;
                           break label240;
                        }

                        var2 = true;
                     }

                     if (!var2) {
                        try {
                           var6 = this.mPlayUrl;
                        } catch (Exception var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label276;
                        }

                        if (var6 == null) {
                           return;
                        }

                        Application var48;
                        try {
                           var48 = AppManagerKt.getApplication();
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label276;
                        }

                        AssetFileDescriptor var40 = var5;
                        if (var48 != null) {
                           Resources var49;
                           try {
                              var49 = var48.getResources();
                           } catch (Exception var20) {
                              var10000 = var20;
                              var10001 = false;
                              break label276;
                           }

                           var40 = var5;
                           if (var49 != null) {
                              AssetManager var50;
                              try {
                                 var50 = var49.getAssets();
                              } catch (Exception var19) {
                                 var10000 = var19;
                                 var10001 = false;
                                 break label276;
                              }

                              var40 = var5;
                              if (var50 != null) {
                                 try {
                                    var40 = var50.openFd(var6);
                                 } catch (Exception var18) {
                                    var10000 = var18;
                                    var10001 = false;
                                    break label276;
                                 }
                              }
                           }
                        }

                        try {
                           this.playAssetFileDescriptor(var40);
                           return;
                        } catch (Exception var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label276;
                        }
                     }
                  }

                  try {
                     var5 = this.mediaPlayer;
                  } catch (Exception var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label276;
                  }

                  label231: {
                     label230: {
                        if (var5 != null) {
                           try {
                              if (var5.isPlaying()) {
                                 break label230;
                              }
                           } catch (Exception var35) {
                              var10000 = var35;
                              var10001 = false;
                              break label276;
                           }
                        }

                        var2 = false;
                        break label231;
                     }

                     var2 = var3;
                  }

                  if (var2) {
                     try {
                        var5 = this.mediaPlayer;
                     } catch (Exception var29) {
                        var10000 = var29;
                        var10001 = false;
                        break label276;
                     }

                     if (var5 != null) {
                        try {
                           var5.stop();
                        } catch (Exception var28) {
                           var10000 = var28;
                           var10001 = false;
                           break label276;
                        }
                     }
                  }

                  try {
                     var5 = this.mediaPlayer;
                  } catch (Exception var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label276;
                  }

                  if (var5 != null) {
                     try {
                        var5.reset();
                     } catch (Exception var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label276;
                     }
                  }

                  MediaPlayer var8;
                  try {
                     var8 = this.mediaPlayer;
                  } catch (Exception var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label276;
                  }

                  if (var8 == null) {
                     return;
                  }

                  File var47;
                  try {
                     var47 = new File;
                     var6 = this.mPlayUrl;
                  } catch (Exception var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label276;
                  }

                  String var43 = var6;
                  if (var6 == null) {
                     var43 = "";
                  }

                  try {
                     var47.<init>(var43);
                     if (var47.exists()) {
                        FileInputStream var39 = new FileInputStream(var47);
                        var8.setDataSource(var39.getFD());
                        var8.prepareAsync();
                        return;
                     }
                  } catch (Exception var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label276;
                  }

                  try {
                     var6 = var8.getClass().getSimpleName();
                     Intrinsics.checkNotNullExpressionValue(var6, "this.javaClass.simpleName");
                     StringBuilder var46 = new StringBuilder();
                     var46.append("播放的本地文件不存在= ");
                     var46.append(var1);
                     L.el(var6, var46.toString());
                     return;
                  } catch (Exception var23) {
                     var10000 = var23;
                     var10001 = false;
                  }
               }
            }
         }

         Exception var42 = var10000;
         var42.printStackTrace();
      }
   }

   public final void reset(boolean var1) {
      IllegalStateException var10000;
      label73: {
         MediaPlayer var2;
         boolean var10001;
         try {
            if (!this.isPrepared) {
               return;
            }

            var2 = this.mediaPlayer;
         } catch (IllegalStateException var10) {
            var10000 = var10;
            var10001 = false;
            break label73;
         }

         if (var2 != null) {
            try {
               var2.pause();
            } catch (IllegalStateException var9) {
               var10000 = var9;
               var10001 = false;
               break label73;
            }
         }

         try {
            var2 = this.mediaPlayer;
         } catch (IllegalStateException var8) {
            var10000 = var8;
            var10001 = false;
            break label73;
         }

         if (var2 != null) {
            try {
               var2.stop();
            } catch (IllegalStateException var7) {
               var10000 = var7;
               var10001 = false;
               break label73;
            }
         }

         try {
            var2 = this.mediaPlayer;
         } catch (IllegalStateException var6) {
            var10000 = var6;
            var10001 = false;
            break label73;
         }

         if (var2 != null) {
            try {
               var2.reset();
            } catch (IllegalStateException var5) {
               var10000 = var5;
               var10001 = false;
               break label73;
            }
         }

         if (!var1) {
            return;
         }

         try {
            var2 = this.mediaPlayer;
         } catch (IllegalStateException var4) {
            var10000 = var4;
            var10001 = false;
            break label73;
         }

         if (var2 == null) {
            return;
         }

         try {
            var2.start();
            return;
         } catch (IllegalStateException var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      IllegalStateException var11 = var10000;
      var11.printStackTrace();
   }

   public final void setPlayUrl(String var1) {
      this.mPlayUrl = var1;
      this.isPrepared = false;
   }

   public final boolean setPlaybackSpeed(float var1) {
      if (this.isPrepared && this.mediaPlayer != null) {
         Exception var10000;
         label35: {
            boolean var10001;
            label40: {
               MediaPlayer var2;
               PlaybackParams var3;
               try {
                  if (VERSION.SDK_INT < 23) {
                     break label40;
                  }

                  var3 = new PlaybackParams();
                  var3.setSpeed(var1);
                  var2 = this.mediaPlayer;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label35;
               }

               if (var2 != null) {
                  try {
                     var2.setPlaybackParams(var3);
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label35;
                  }
               }

               return true;
            }

            try {
               String var8 = this.getClass().getSimpleName();
               Intrinsics.checkNotNullExpressionValue(var8, "this.javaClass.simpleName");
               L.el(var8, "该设备不支持调整播放速度");
               return false;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
      }

      return false;
   }
}
