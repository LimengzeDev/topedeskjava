package com.tpln.core.utils.tts;

import android.content.Context;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.text.TextUtils;
import com.tpln.core.R.string;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0006\u0010\u0014\u001a\u00020\u0013J&\u0010\u0005\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/core/utils/tts/SystemTextToSpeechModel;", "Lcom/tpln/core/utils/tts/ITextToSpeech;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "ttsCanPlay", "", "readText", "", "text", "loc", "Ljava/util/Locale;", "utteranceProgressListener", "Lcom/tpln/core/utils/tts/UtteranceProgressListener;", "setLanguage", "", "stop", "", "stopRead", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class SystemTextToSpeechModel implements ITextToSpeech {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String TAG = "TextToSpeech";
   private final Context context;
   private TextToSpeech textToSpeech;
   private boolean ttsCanPlay;

   // $FF: synthetic method
   public static void $r8$lambda$ReReG895Fd7NUy0xDUIj3HJIn_s/* $FF was: $r8$lambda$ReReG895Fd7NUy0xDUIj3HJIn-s*/(SystemTextToSpeechModel var0, int var1) {
      _init_$lambda-0(var0, var1);
   }

   public SystemTextToSpeechModel(Context var1) {
      this.context = var1;
      this.textToSpeech = new TextToSpeech(var1, new SystemTextToSpeechModel$$ExternalSyntheticLambda0(this));
   }

   private static final void _init_$lambda_0/* $FF was: _init_$lambda-0*/(SystemTextToSpeechModel var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (var1 == 0 && var0.textToSpeech != null) {
         var0.ttsCanPlay = true;
         Locale var2 = Locale.US;
         Intrinsics.checkNotNullExpressionValue(var2, "US");
         var0.setLanguage("", var2);
         var2 = Locale.UK;
         Intrinsics.checkNotNullExpressionValue(var2, "UK");
         var0.setLanguage("", var2);
      }

   }

   public String readText(String var1, Locale var2) {
      Intrinsics.checkNotNullParameter(var1, "text");
      Intrinsics.checkNotNullParameter(var2, "loc");
      String var3 = this.textToSpeech(var1, var2, (UtteranceProgressListener)null);
      var1 = var3;
      if (var3 == null) {
         var1 = "";
      }

      return var1;
   }

   public String readText(String var1, Locale var2, UtteranceProgressListener var3) {
      Intrinsics.checkNotNullParameter(var1, "text");
      Intrinsics.checkNotNullParameter(var2, "loc");
      Intrinsics.checkNotNullParameter(var3, "utteranceProgressListener");
      String var4 = this.textToSpeech(var1, var2, var3);
      var1 = var4;
      if (var4 == null) {
         var1 = "";
      }

      return var1;
   }

   public final int setLanguage(String var1, Locale var2) {
      Intrinsics.checkNotNullParameter(var2, "loc");
      TextToSpeech var5 = this.textToSpeech;
      byte var4 = 0;
      if (var5 == null) {
         return 0;
      } else {
         int var3;
         if (var5 != null) {
            var3 = var5.setLanguage(var2);
         } else {
            var3 = 0;
         }

         byte var8;
         if (var3 != -2 && var3 != -1) {
            var5 = this.textToSpeech;
            if (var5 != null) {
               CharSequence var7 = (CharSequence)var1;
               if (var1 != null) {
                  var1 = Integer.valueOf(var1.hashCode()).toString();
               } else {
                  var1 = null;
               }

               var5.speak(var7, 0, (Bundle)null, var1);
            }

            var8 = 1;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("系统不支持该单词发音 ");
            var6.append(var2.getCountry());
            L.el("TextToSpeech", var6.toString());
            var8 = var4;
         }

         return var8;
      }
   }

   public void stop() {
      this.stopRead();
   }

   public final void stopRead() {
      Exception var10000;
      label44: {
         TextToSpeech var1;
         boolean var10001;
         try {
            var1 = this.textToSpeech;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label44;
         }

         if (var1 != null) {
            try {
               var1.stop();
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label44;
            }
         }

         try {
            var1 = this.textToSpeech;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label44;
         }

         if (var1 != null) {
            try {
               var1.shutdown();
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label44;
            }
         }

         try {
            this.textToSpeech = null;
            return;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
   }

   public String textToSpeech(String var1, Locale var2, UtteranceProgressListener var3) {
      Intrinsics.checkNotNullParameter(var2, "loc");
      if (TextUtils.isEmpty((CharSequence)var1)) {
         return ResourceUtils.getString(string.text_cannot_be_empty);
      } else {
         TextToSpeech var4 = this.textToSpeech;
         Context var5;
         if (var4 == null) {
            var5 = this.context;
            if (var5 != null) {
               UIExtsKt.toast$default((Context)var5, ResourceUtils.getString(string.no_such_pronunciation), 0, 2, (Object)null);
            }

            return ResourceUtils.getString(string.no_such_pronunciation);
         } else {
            if (var4 != null) {
               var4.setOnUtteranceProgressListener((android.speech.tts.UtteranceProgressListener)(new android.speech.tts.UtteranceProgressListener(var3) {
                  final UtteranceProgressListener $utteranceProgressListener;

                  {
                     this.$utteranceProgressListener = var1;
                  }

                  public void onDone(String var1) {
                     Intrinsics.checkNotNullParameter(var1, "utteranceId");
                     UtteranceProgressListener var2 = this.$utteranceProgressListener;
                     if (var2 != null) {
                        var2.onDone(var1);
                     }

                  }

                  public void onError(String var1) {
                     Intrinsics.checkNotNullParameter(var1, "utteranceId");
                     UtteranceProgressListener var2 = this.$utteranceProgressListener;
                     if (var2 != null) {
                        var2.onError(var1);
                     }

                  }

                  public void onStart(String var1) {
                     Intrinsics.checkNotNullParameter(var1, "utteranceId");
                     UtteranceProgressListener var2 = this.$utteranceProgressListener;
                     if (var2 != null) {
                        var2.onStart(var1);
                     }

                  }
               }));
            }

            if (this.ttsCanPlay) {
               TextToSpeech var6 = this.textToSpeech;
               if (var6 != null) {
                  var6.stop();
               }

               if (this.setLanguage(var1, var2) == 0) {
                  if (var2 == Locale.UK) {
                     var2 = Locale.US;
                     Intrinsics.checkNotNullExpressionValue(var2, "US");
                     if (this.setLanguage(var1, var2) == 0) {
                        var5 = this.context;
                        if (var5 != null) {
                           UIExtsKt.toast$default((Context)var5, ResourceUtils.getString(string.no_such_pronunciation), 0, 2, (Object)null);
                        }

                        return ResourceUtils.getString(string.no_such_pronunciation);
                     }
                  } else if (var2 == Locale.US) {
                     var2 = Locale.UK;
                     Intrinsics.checkNotNullExpressionValue(var2, "UK");
                     if (this.setLanguage(var1, var2) == 0) {
                        var5 = this.context;
                        if (var5 != null) {
                           UIExtsKt.toast$default((Context)var5, ResourceUtils.getString(string.no_such_pronunciation), 0, 2, (Object)null);
                        }

                        return ResourceUtils.getString(string.no_such_pronunciation);
                     }
                  }
               }

               return ResourceUtils.getString(string.pronounced);
            } else {
               L.el("TextToSpeech", "tts 初始化失败");
               var5 = this.context;
               if (var5 != null) {
                  UIExtsKt.toast$default((Context)var5, ResourceUtils.getString(string.no_such_pronunciation), 0, 2, (Object)null);
               }

               return ResourceUtils.getString(string.no_such_pronunciation);
            }
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tpln/core/utils/tts/SystemTextToSpeechModel$Companion;", "", "()V", "TAG", "", "core_release"},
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
