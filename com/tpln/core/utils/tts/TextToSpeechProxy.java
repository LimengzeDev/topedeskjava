package com.tpln.core.utils.tts;

import android.content.Context;
import com.tpln.core.R.string;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.ChannelType;
import com.tpln.core.utils.ResourceUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/tpln/core/utils/tts/TextToSpeechProxy;", "Lcom/tpln/core/utils/tts/ITextToSpeech;", "()V", "mITextToSpeech", "init", "context", "Landroid/content/Context;", "iTextToSpeech", "readText", "", "text", "loc", "Ljava/util/Locale;", "utteranceProgressListener", "Lcom/tpln/core/utils/tts/UtteranceProgressListener;", "stop", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TextToSpeechProxy implements ITextToSpeech {
   private ITextToSpeech mITextToSpeech;

   public final TextToSpeechProxy init(Context var1) {
      this.mITextToSpeech = (ITextToSpeech)(new SystemTextToSpeechModel(var1));
      return this;
   }

   public final TextToSpeechProxy init(ITextToSpeech var1) {
      this.mITextToSpeech = var1;
      return this;
   }

   public String readText(String var1, Locale var2) {
      Intrinsics.checkNotNullParameter(var1, "text");
      Intrinsics.checkNotNullParameter(var2, "loc");
      boolean var3 = AppManagerKt.isChannel(ChannelType.IFrench);
      String var4 = "";
      String var6;
      if (var3) {
         var6 = ResourceUtils.getString(string.french_without_TTS);
         var1 = var6;
         if (var6 == null) {
            var1 = var4;
         }
      } else {
         ITextToSpeech var5 = this.mITextToSpeech;
         if (var5 != null) {
            var6 = var5.readText(var1, var2);
            var1 = var6;
            if (var6 != null) {
               return var1;
            }
         }

         var6 = ResourceUtils.getString(string.uninitialized_TTS);
         var1 = var6;
         if (var6 == null) {
            var1 = var4;
         }
      }

      return var1;
   }

   public String readText(String var1, Locale var2, UtteranceProgressListener var3) {
      Intrinsics.checkNotNullParameter(var1, "text");
      Intrinsics.checkNotNullParameter(var2, "loc");
      Intrinsics.checkNotNullParameter(var3, "utteranceProgressListener");
      ITextToSpeech var4 = this.mITextToSpeech;
      String var5;
      if (var4 != null) {
         var5 = var4.readText(var1, var2, var3);
         var1 = var5;
         if (var5 != null) {
            return var1;
         }
      }

      var5 = ResourceUtils.getString(string.uninitialized_TTS);
      var1 = var5;
      if (var5 == null) {
         var1 = "";
      }

      return var1;
   }

   public void stop() {
      ITextToSpeech var1 = this.mITextToSpeech;
      if (var1 != null) {
         Intrinsics.checkNotNull(var1);
         var1.stop();
      }

   }
}
