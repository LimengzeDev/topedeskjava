package com.tpln.view.widget.note;

import android.content.res.AssetFileDescriptor;
import android.media.MediaPlayer;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\rJ\u0006\u0010\u000f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000bJ\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\rJ\u001a\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001J\u001c\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"},
   d2 = {"Lcom/tpln/view/widget/note/MediaPlayerHelper;", "", "()V", "isRunning", "", "mOnCompletionListener", "Landroid/media/MediaPlayer$OnCompletionListener;", "mUnique", "mediaPlayer", "Landroid/media/MediaPlayer;", "continueMediaPlayer", "", "getCurrentDuration", "", "getDuration", "pauseMediaediaPlayer", "release", "seekTo", "progress", "startMediaPlayer", "fileDescriptor", "Landroid/content/res/AssetFileDescriptor;", "unique", "path", "", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MediaPlayerHelper {
   public static final MediaPlayerHelper INSTANCE = new MediaPlayerHelper();
   private static boolean isRunning;
   private static final MediaPlayer.OnCompletionListener mOnCompletionListener;
   private static Object mUnique;
   private static MediaPlayer mediaPlayer;

   // $FF: synthetic method
   public static void $r8$lambda$180hDZphnFD8tqrA8PtakQX0_gk/* $FF was: $r8$lambda$180hDZphnFD8tqrA8PtakQX0-gk*/(MediaPlayer var0) {
      mOnCompletionListener$lambda-0(var0);
   }

   static {
      mOnCompletionListener = MediaPlayerHelper$$ExternalSyntheticLambda0.INSTANCE;
   }

   private MediaPlayerHelper() {
   }

   private static final void mOnCompletionListener$lambda_0/* $FF was: mOnCompletionListener$lambda-0*/(MediaPlayer var0) {
      isRunning = false;
      if (mUnique != null) {
         SynObserver.Companion.getInstance().synEvent(4111, (Object)null, mUnique);
      }

   }

   public final void continueMediaPlayer() {
      MediaPlayer var1 = mediaPlayer;
      if (var1 != null) {
         isRunning = true;
         Intrinsics.checkNotNull(var1);
         var1.start();
      }

   }

   public final int getCurrentDuration() {
      int var1;
      if (!isRunning) {
         var1 = 0;
      } else {
         MediaPlayer var2 = mediaPlayer;
         Intrinsics.checkNotNull(var2);
         var1 = var2.getCurrentPosition();
      }

      return var1;
   }

   public final int getDuration() {
      MediaPlayer var2 = mediaPlayer;
      int var1;
      if (var2 == null) {
         var1 = 1;
      } else {
         Intrinsics.checkNotNull(var2);
         var1 = var2.getDuration() / 1000 + 2;
      }

      return var1;
   }

   public final void pauseMediaediaPlayer() {
      MediaPlayer var1 = mediaPlayer;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         if (var1.isPlaying()) {
            var1 = mediaPlayer;
            Intrinsics.checkNotNull(var1);
            var1.pause();
         }
      }

   }

   public final void release() {
      MediaPlayer var1 = mediaPlayer;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         var1.stop();
         isRunning = false;
         var1 = mediaPlayer;
         Intrinsics.checkNotNull(var1);
         var1.release();
         mediaPlayer = null;
         mUnique = null;
      }

   }

   public final void seekTo(int var1) {
      MediaPlayer var2 = mediaPlayer;
      if (var2 != null) {
         Intrinsics.checkNotNull(var2);
         var2.seekTo(var1);
      }

   }

   public final void startMediaPlayer(AssetFileDescriptor var1, Object var2) {
      Throwable var10000;
      label231: {
         IOException var35;
         label214: {
            boolean var10001;
            label219: {
               Exception var32;
               try {
                  try {
                     this.release();
                     mUnique = var2;
                     MediaPlayer var34 = new MediaPlayer();
                     mediaPlayer = var34;
                     Intrinsics.checkNotNull(var34);
                     var34.setAudioStreamType(3);
                     var34 = mediaPlayer;
                     Intrinsics.checkNotNull(var34);
                     Intrinsics.checkNotNull(var1);
                     var34.setDataSource(var1.getFileDescriptor(), var1.getStartOffset(), var1.getLength());
                     var34 = mediaPlayer;
                     Intrinsics.checkNotNull(var34);
                     var34.prepare();
                     var34 = mediaPlayer;
                     Intrinsics.checkNotNull(var34);
                     var34.setOnCompletionListener(mOnCompletionListener);
                     var34 = mediaPlayer;
                     Intrinsics.checkNotNull(var34);
                     var34.start();
                     isRunning = true;
                     break label219;
                  } catch (Exception var29) {
                     var32 = var29;
                  }
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label231;
               }

               try {
                  if (mUnique != null) {
                     SynObserver.Companion.getInstance().synEvent(4111, (Object)null, mUnique);
                  }
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label231;
               }

               try {
                  var32.printStackTrace();
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label231;
               }

               if (var1 == null) {
                  return;
               }

               try {
                  var1.close();
                  return;
               } catch (IOException var27) {
                  var35 = var27;
                  var10001 = false;
                  break label214;
               }
            }

            try {
               var1.close();
               return;
            } catch (IOException var28) {
               var35 = var28;
               var10001 = false;
            }
         }

         IOException var31 = var35;
         var31.printStackTrace();
         return;
      }

      Throwable var33 = var10000;
      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var24) {
            var24.printStackTrace();
         }
      }

      throw var33;
   }

   public final void startMediaPlayer(String var1, Object var2) {
      Exception var10000;
      label77: {
         MediaPlayer var13;
         boolean var10001;
         try {
            this.release();
            mUnique = var2;
            var13 = new MediaPlayer();
            mediaPlayer = var13;
            var13.setAudioStreamType(3);
            var13 = mediaPlayer;
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label77;
         }

         if (var13 != null) {
            try {
               var13.setDataSource(var1);
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label77;
            }
         }

         MediaPlayer var12;
         try {
            var12 = mediaPlayer;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label77;
         }

         if (var12 != null) {
            try {
               var12.prepare();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label77;
            }
         }

         try {
            var12 = mediaPlayer;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label77;
         }

         if (var12 != null) {
            try {
               var12.setOnCompletionListener(mOnCompletionListener);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label77;
            }
         }

         try {
            var12 = mediaPlayer;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label77;
         }

         if (var12 != null) {
            try {
               var12.start();
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label77;
            }
         }

         try {
            isRunning = true;
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var14 = var10000;
      if (mUnique != null) {
         SynObserver.Companion.getInstance().synEvent(4111, (Object)null, mUnique);
      }

      var14.printStackTrace();
   }
}
