package com.tpln.view.widget.note;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\b\t\nJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"},
   d2 = {"Lcom/tpln/view/widget/note/AudioChunk;", "", "maxAmplitude", "", "toBytes", "", "toShorts", "", "AbstractAudioChunk", "Bytes", "Shorts", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface AudioChunk {
   double maxAmplitude();

   byte[] toBytes();

   short[] toShorts();

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b&\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"},
      d2 = {"Lcom/tpln/view/widget/note/AudioChunk$AbstractAudioChunk;", "Lcom/tpln/view/widget/note/AudioChunk;", "()V", "maxAmplitude", "", "Companion", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public abstract static class AbstractAudioChunk implements AudioChunk {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      private static final double REFERENCE = 0.6;

      public double maxAmplitude() {
         short[] var6 = this.toShorts();
         int var5 = var6.length;
         int var1 = 0;

         short var2;
         short var3;
         for(var2 = 0; var1 < var5; var2 = var3) {
            short var4 = var6[var1];
            var3 = var2;
            if (var4 > var2) {
               var3 = var4;
            }

            ++var1;
         }

         return (double)20 * Math.log10((double)var2 / 0.6);
      }

      @Metadata(
         d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
         d2 = {"Lcom/tpln/view/widget/note/AudioChunk$AbstractAudioChunk$Companion;", "", "()V", "REFERENCE", "", "view_release"},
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
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/tpln/view/widget/note/AudioChunk$Bytes;", "Lcom/tpln/view/widget/note/AudioChunk$AbstractAudioChunk;", "bytes", "", "([B)V", "toBytes", "toShorts", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Bytes extends AbstractAudioChunk {
      private final byte[] bytes;

      public Bytes(byte[] var1) {
         Intrinsics.checkNotNullParameter(var1, "bytes");
         super();
         this.bytes = var1;
      }

      public byte[] toBytes() {
         return this.bytes;
      }

      public short[] toShorts() {
         byte[] var1 = this.bytes;
         short[] var2 = new short[var1.length / 2];
         ByteBuffer.wrap(var1).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(var2);
         return var2;
      }
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lcom/tpln/view/widget/note/AudioChunk$Shorts;", "Lcom/tpln/view/widget/note/AudioChunk$AbstractAudioChunk;", "shorts", "", "([S)V", "isOverSilence", "", "()Z", "toBytes", "", "toShorts", "Companion", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Shorts extends AbstractAudioChunk {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      private static final short SILENCE_THRESHOLD = 2700;
      private final short[] shorts;

      public Shorts(short[] var1) {
         Intrinsics.checkNotNullParameter(var1, "shorts");
         super();
         this.shorts = var1;
      }

      public final boolean isOverSilence() {
         short[] var4 = this.shorts;
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            short var3 = var4[var1];
            if (var3 > 2700 || var3 < -2700) {
               return true;
            }
         }

         return false;
      }

      public byte[] toBytes() {
         short[] var5 = this.shorts;
         byte[] var4 = new byte[var5.length * 2];
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            int var3 = var1 * 2;
            var5 = this.shorts;
            var4[var3] = (byte)((short)(var5[var1] & 255));
            var4[var3 + 1] = (byte)((short)(var5[var1] & -256) >> 8);
         }

         return var4;
      }

      public short[] toShorts() {
         return this.shorts;
      }

      @Metadata(
         d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
         d2 = {"Lcom/tpln/view/widget/note/AudioChunk$Shorts$Companion;", "", "()V", "SILENCE_THRESHOLD", "", "view_release"},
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
   }
}
