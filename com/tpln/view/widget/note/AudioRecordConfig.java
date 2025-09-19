package com.tpln.view.widget.note;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\tJ\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\n"},
   d2 = {"Lcom/tpln/view/widget/note/AudioRecordConfig;", "", "audioEncoding", "", "audioSource", "bitsPerSample", "", "channelPositionMask", "frequency", "Default", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface AudioRecordConfig {
   int audioEncoding();

   int audioSource();

   byte bitsPerSample();

   int channelPositionMask();

   int frequency();

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0002\u0010\bJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/tpln/view/widget/note/AudioRecordConfig$Default;", "Lcom/tpln/view/widget/note/AudioRecordConfig;", "()V", "audioSource", "", "audioEncoding", "channelPositionMask", "frequency", "(IIII)V", "bitsPerSample", "", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Default implements AudioRecordConfig {
      private final int audioEncoding;
      private final int audioSource;
      private final int channelPositionMask;
      private final int frequency;

      public Default() {
         this.audioSource = 1;
         this.audioEncoding = 2;
         this.channelPositionMask = 16;
         this.frequency = 16000;
      }

      public Default(int var1, int var2, int var3, int var4) {
         this.audioSource = var1;
         this.audioEncoding = var2;
         this.channelPositionMask = var3;
         this.frequency = var4;
      }

      public int audioEncoding() {
         return this.audioEncoding;
      }

      public int audioSource() {
         return this.audioSource;
      }

      public byte bitsPerSample() {
         int var2 = this.audioEncoding;
         byte var1 = 16;
         if (var2 != 2 && var2 == 3) {
            var1 = 8;
         }

         return var1;
      }

      public int channelPositionMask() {
         return this.channelPositionMask;
      }

      public int frequency() {
         return this.frequency;
      }
   }
}
