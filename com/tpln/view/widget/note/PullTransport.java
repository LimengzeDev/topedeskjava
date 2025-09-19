package com.tpln.view.widget.note;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import com.readapp.tomp3.Mp3Change;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0003\u0011\u0012\u0013J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H&¨\u0006\u0014"},
   d2 = {"Lcom/tpln/view/widget/note/PullTransport;", "", "isEnableToBePulled", "", "enabledToBePulled", "", "startPoolingAndWriting", "audioRecord", "Landroid/media/AudioRecord;", "pullSizeInBytes", "", "outputStream", "Ljava/io/OutputStream;", "file", "Ljava/io/File;", "stopRecroding", "isCallback", "AbstractPullTransport", "Default", "OnAudioChunkPulledListener", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface PullTransport {
   void isEnableToBePulled(boolean var1);

   void startPoolingAndWriting(AudioRecord var1, int var2, OutputStream var3, File var4) throws IOException;

   void stopRecroding(File var1, boolean var2);

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0016J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001aR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001b"},
      d2 = {"Lcom/tpln/view/widget/note/PullTransport$AbstractPullTransport;", "Lcom/tpln/view/widget/note/PullTransport;", "()V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "onAudioChunkPulledListener", "Lcom/tpln/view/widget/note/PullTransport$OnAudioChunkPulledListener;", "getOnAudioChunkPulledListener", "()Lcom/tpln/view/widget/note/PullTransport$OnAudioChunkPulledListener;", "setOnAudioChunkPulledListener", "(Lcom/tpln/view/widget/note/PullTransport$OnAudioChunkPulledListener;)V", "pull", "", "getPull", "()Z", "setPull", "(Z)V", "isEnableToBePulled", "", "enabledToBePulled", "postPullEvent", "audioChunk", "Lcom/tpln/view/widget/note/AudioChunk;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public abstract static class AbstractPullTransport implements PullTransport {
      private Handler handler = new Handler(Looper.getMainLooper());
      private OnAudioChunkPulledListener onAudioChunkPulledListener;
      private volatile boolean pull;

      // $FF: synthetic method
      public static void $r8$lambda$yorAYk_99nu5uKf7xsZWJzCK2HI(AbstractPullTransport var0, AudioChunk var1) {
         postPullEvent$lambda-0(var0, var1);
      }

      private static final void postPullEvent$lambda_0/* $FF was: postPullEvent$lambda-0*/(AbstractPullTransport var0, AudioChunk var1) {
         Intrinsics.checkNotNullParameter(var0, "this$0");
         Intrinsics.checkNotNullParameter(var1, "$audioChunk");
         OnAudioChunkPulledListener var2 = var0.onAudioChunkPulledListener;
         Intrinsics.checkNotNull(var2);
         var2.onAudioChunkPulled(var1);
      }

      public final Handler getHandler() {
         return this.handler;
      }

      public final OnAudioChunkPulledListener getOnAudioChunkPulledListener() {
         return this.onAudioChunkPulledListener;
      }

      public final boolean getPull() {
         return this.pull;
      }

      public void isEnableToBePulled(boolean var1) {
         this.pull = var1;
      }

      public final void postPullEvent(AudioChunk var1) {
         Intrinsics.checkNotNullParameter(var1, "audioChunk");
         if (this.onAudioChunkPulledListener != null) {
            this.handler.post(new PullTransport$AbstractPullTransport$$ExternalSyntheticLambda0(this, var1));
         }

      }

      public final void setHandler(Handler var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.handler = var1;
      }

      public final void setOnAudioChunkPulledListener(OnAudioChunkPulledListener var1) {
         this.onAudioChunkPulledListener = var1;
      }

      public final void setPull(boolean var1) {
         this.pull = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
      d2 = {"Lcom/tpln/view/widget/note/PullTransport$Default;", "Lcom/tpln/view/widget/note/PullTransport$AbstractPullTransport;", "()V", "fileName", "", "rootDir", "setOnAudioChunkPulledListener", "onAudioChunkPulledListener", "Lcom/tpln/view/widget/note/PullTransport$OnAudioChunkPulledListener;", "startPoolingAndWriting", "", "audioRecord", "Landroid/media/AudioRecord;", "pullSizeInBytes", "", "outputStream", "Ljava/io/OutputStream;", "file", "Ljava/io/File;", "stopRecroding", "isCallback", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Default extends AbstractPullTransport {
      private String fileName;
      private String rootDir;

      public final Default setOnAudioChunkPulledListener(String var1, String var2, OnAudioChunkPulledListener var3) {
         this.rootDir = var1;
         this.fileName = var2;
         this.setOnAudioChunkPulledListener(var3);
         return this;
      }

      public void startPoolingAndWriting(AudioRecord var1, int var2, OutputStream var3, File var4) throws IOException {
         Intrinsics.checkNotNullParameter(var1, "audioRecord");
         Intrinsics.checkNotNullParameter(var3, "outputStream");
         Intrinsics.checkNotNullParameter(var4, "file");
         AudioChunk var6 = (AudioChunk)(new AudioChunk.Bytes(new byte[var2]));

         while(this.getPull()) {
            int var5 = var1.read(var6.toBytes(), 0, var2);
            if (-3 != var5 && -2 != var5) {
               this.postPullEvent(var6);
               var3.write(var6.toBytes());
            }
         }

      }

      public void stopRecroding(File var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "file");
         StringBuilder var3 = new StringBuilder();
         var3.append(this.rootDir);
         var3.append('/');
         var3.append(this.fileName);
         var3.append(".mp3");
         String var5 = var3.toString();
         if (this.getOnAudioChunkPulledListener() != null && var2) {
            Mp3Change.changeAudio(var1.getPath(), var5);
            OnAudioChunkPulledListener var4 = this.getOnAudioChunkPulledListener();
            Intrinsics.checkNotNull(var4);
            var4.onSuccess(var5);
         }

         var1.delete();
      }
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"},
      d2 = {"Lcom/tpln/view/widget/note/PullTransport$OnAudioChunkPulledListener;", "", "onAudioChunkPulled", "", "audioChunk", "Lcom/tpln/view/widget/note/AudioChunk;", "onSuccess", "path", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface OnAudioChunkPulledListener {
      void onAudioChunkPulled(AudioChunk var1);

      void onSuccess(String var1);
   }
}
