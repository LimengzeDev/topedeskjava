package com.tpln.core.utils.libffmpeg;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.tpln.core.utils.L;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J\u0006\u0010*\u001a\u00020%J\u0010\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001fH\u0002J\u000e\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020'R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082D¢\u0006\u0002\n\u0000R$\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006/"},
   d2 = {"Lcom/tpln/core/utils/libffmpeg/AacEncode;", "", "()V", "bufferInfo", "Landroid/media/MediaCodec$BufferInfo;", "getBufferInfo", "()Landroid/media/MediaCodec$BufferInfo;", "setBufferInfo", "(Landroid/media/MediaCodec$BufferInfo;)V", "inputBuffers", "", "Ljava/nio/ByteBuffer;", "getInputBuffers", "()[Ljava/nio/ByteBuffer;", "setInputBuffers", "([Ljava/nio/ByteBuffer;)V", "[Ljava/nio/ByteBuffer;", "mediaCodec", "Landroid/media/MediaCodec;", "mediaType", "", "outputBuffers", "getOutputBuffers", "setOutputBuffers", "outputStream", "Ljava/io/ByteArrayOutputStream;", "getOutputStream", "()Ljava/io/ByteArrayOutputStream;", "setOutputStream", "(Ljava/io/ByteArrayOutputStream;)V", "presentationTimeUs", "", "getPresentationTimeUs", "()J", "setPresentationTimeUs", "(J)V", "addADTStoPacket", "", "packet", "", "packetLen", "", "close", "computePresentationTime", "frameIndex", "offerEncoder", "input", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AacEncode {
   private MediaCodec.BufferInfo bufferInfo;
   private ByteBuffer[] inputBuffers;
   private MediaCodec mediaCodec;
   private final String mediaType = "OMX.google.aac.encoder";
   private ByteBuffer[] outputBuffers;
   private ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
   private long presentationTimeUs;

   public AacEncode() {
      try {
         this.mediaCodec = MediaCodec.createEncoderByType("audio/mp4a-latm");
      } catch (IOException var3) {
         var3.printStackTrace();
      }

      MediaFormat var1 = MediaFormat.createAudioFormat("audio/mp4a-latm", (new int[]{8000, 11025, 22050, 16000, 44100})[3], 2);
      Intrinsics.checkNotNullExpressionValue(var1, "createAudioFormat(\n     …mpleRates[3], 2\n        )");
      var1.setString("mime", "audio/mp4a-latm");
      var1.setInteger("aac-profile", 2);
      var1.setInteger("bitrate", (new int[]{64000, 96000, 128000})[2]);
      var1.setInteger("max-input-size", 8192);
      MediaCodec var2 = this.mediaCodec;
      if (var2 != null) {
         var2.configure(var1, (Surface)null, (MediaCrypto)null, 1);
      }

      MediaCodec var4 = this.mediaCodec;
      if (var4 != null) {
         var4.start();
      }

      var4 = this.mediaCodec;
      Intrinsics.checkNotNull(var4);
      this.inputBuffers = var4.getInputBuffers();
      var4 = this.mediaCodec;
      Intrinsics.checkNotNull(var4);
      this.outputBuffers = var4.getOutputBuffers();
      this.bufferInfo = new MediaCodec.BufferInfo();
   }

   private final void addADTStoPacket(byte[] var1, int var2) {
      var1[0] = -1;
      var1[1] = -7;
      var1[2] = (byte)96;
      var1[3] = (byte)(128 + (var2 >> 11));
      var1[4] = (byte)((var2 & 2047) >> 3);
      var1[5] = (byte)(((var2 & 7) << 5) + 31);
      var1[6] = -4;
   }

   private final long computePresentationTime(long var1) {
      return var1 * (long)90000 * (long)1024 / (long)'걄';
   }

   public final void close() {
      Exception var10000;
      label30: {
         MediaCodec var1;
         boolean var10001;
         try {
            var1 = this.mediaCodec;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label30;
         }

         if (var1 != null) {
            try {
               var1.stop();
               var1.release();
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label30;
            }
         }

         try {
            this.outputStream.flush();
            this.outputStream.close();
            return;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var5 = var10000;
      var5.printStackTrace();
   }

   public final MediaCodec.BufferInfo getBufferInfo() {
      return this.bufferInfo;
   }

   public final ByteBuffer[] getInputBuffers() {
      return this.inputBuffers;
   }

   public final ByteBuffer[] getOutputBuffers() {
      return this.outputBuffers;
   }

   public final ByteArrayOutputStream getOutputStream() {
      return this.outputStream;
   }

   public final long getPresentationTimeUs() {
      return this.presentationTimeUs;
   }

   public final byte[] offerEncoder(byte[] var1) throws Exception {
      Intrinsics.checkNotNullParameter(var1, "input");
      StringBuilder var5 = new StringBuilder();
      var5.append(var1.length);
      var5.append(" is coming");
      L.el("offerEncoder", var5.toString());
      MediaCodec var8 = this.mediaCodec;
      int var2;
      if (var8 != null) {
         var2 = var8.dequeueInputBuffer(-1L);
      } else {
         var2 = 0;
      }

      ByteBuffer var10;
      if (var2 >= 0) {
         ByteBuffer[] var9 = this.inputBuffers;
         Intrinsics.checkNotNull(var9);
         var10 = var9[var2];
         var10.clear();
         var10.put(var1);
         var10.limit(var1.length);
         this.computePresentationTime(this.presentationTimeUs);
         var8 = this.mediaCodec;
         if (var8 != null) {
            var8.queueInputBuffer(var2, 0, var1.length, 0L, 0);
         }

         ++this.presentationTimeUs;
      }

      MediaCodec var6 = this.mediaCodec;
      Intrinsics.checkNotNull(var6);

      for(var2 = var6.dequeueOutputBuffer(this.bufferInfo, 0L); var2 >= 0; var2 = var6.dequeueOutputBuffer(this.bufferInfo, 0L)) {
         int var3 = this.bufferInfo.size;
         int var4 = var3 + 7;
         ByteBuffer[] var7 = this.outputBuffers;
         Intrinsics.checkNotNull(var7);
         var10 = var7[var2];
         var10.position(this.bufferInfo.offset);
         var10.limit(this.bufferInfo.offset + var3);
         var1 = new byte[var4];
         this.addADTStoPacket(var1, var4);
         var10.get(var1, 7, var3);
         var10.position(this.bufferInfo.offset);
         this.outputStream.write(var1);
         var6 = this.mediaCodec;
         Intrinsics.checkNotNull(var6);
         var6.releaseOutputBuffer(var2, false);
         var6 = this.mediaCodec;
         Intrinsics.checkNotNull(var6);
      }

      var1 = this.outputStream.toByteArray();
      this.outputStream.flush();
      this.outputStream.reset();
      Intrinsics.checkNotNullExpressionValue(var1, "out");
      return var1;
   }

   public final void setBufferInfo(MediaCodec.BufferInfo var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.bufferInfo = var1;
   }

   public final void setInputBuffers(ByteBuffer[] var1) {
      this.inputBuffers = var1;
   }

   public final void setOutputBuffers(ByteBuffer[] var1) {
      this.outputBuffers = var1;
   }

   public final void setOutputStream(ByteArrayOutputStream var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.outputStream = var1;
   }

   public final void setPresentationTimeUs(long var1) {
      this.presentationTimeUs = var1;
   }
}
