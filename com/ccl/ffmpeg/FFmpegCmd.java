package com.ccl.ffmpeg;

import android.content.Context;
import android.util.Log;
import com.arthenica.ffmpegkit.FFmpegKit;
import com.getkeepsafe.relinker.ReLinker;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\b¨\u0006\n"},
   d2 = {"Lcom/ccl/ffmpeg/FFmpegCmd;", "", "()V", "execute", "", "commands", "", "", "([Ljava/lang/String;)I", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FFmpegCmd {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Lazy<FFmpegCmd> instance$delegate;

   static {
      instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0)null.INSTANCE);
      ReLinker.loadLibrary((Context)AppManagerKt.getApplication(), "media-handle");
   }

   private FFmpegCmd() {
   }

   // $FF: synthetic method
   public FFmpegCmd(DefaultConstructorMarker var1) {
      this();
   }

   @JvmStatic
   private static final native int doCommands(String[] var0);

   public final int execute(String[] var1) {
      Intrinsics.checkNotNullParameter(var1, "commands");

      boolean var10001;
      int var2;
      label182: {
         try {
            if (Intrinsics.areEqual(TPSKV.INSTANCE.getFFmpegVersion(), "6")) {
               var2 = ArraysKt.indexOf(var1, "ffmpeg");
               break label182;
            }
         } catch (Throwable var22) {
            var10001 = false;
            return 0;
         }

         try {
            Companion.doCommands(var1);
            return 0;
         } catch (Throwable var21) {
            var10001 = false;
            return 0;
         }
      }

      if (var2 != -1) {
         try {
            FFmpegKit.executeWithArguments((String[])ArraysKt.copyOfRange(var1, var2 + 1, var1.length)).getReturnCode().getValue();
         } catch (Throwable var19) {
            var10001 = false;
            return 0;
         }
      } else {
         try {
            FFmpegKit.executeWithArguments(var1).getReturnCode().getValue();
         } catch (Throwable var20) {
            var10001 = false;
            return 0;
         }
      }

      return 0;
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ9\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0019J5\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0002\u0010\u001eJ-\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001b\u001a\u00020\u001c¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0083 J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ%\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ/\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010'\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010*J%\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010,\u001a\u0004\u0018\u00010\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u000eJ7\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u000b2\u0006\u00100\u001a\u00020\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u00101J/\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010*J/\u00103\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010(\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010*J/\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u00105\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010*R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u00066"},
      d2 = {"Lcom/ccl/ffmpeg/FFmpegCmd$Companion;", "", "()V", "instance", "Lcom/ccl/ffmpeg/FFmpegCmd;", "getInstance", "()Lcom/ccl/ffmpeg/FFmpegCmd;", "instance$delegate", "Lkotlin/Lazy;", "AR2To1", "", "", "basePCM", "targetPCMFile", "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "audioMP32PCM", "mp3File", "audioPCM2MP3", "PCMFILE", "targetMP3File", "clipVideoCmd", "srcFile", "startTime", "duration", "targetFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "cutPCM", "start", "", "end", "(Ljava/lang/String;Ljava/lang/String;FF)[Ljava/lang/String;", "cutPCM1", "(Ljava/lang/String;Ljava/lang/String;F)[Ljava/lang/String;", "doCommands", "", "commands", "extractAudio", "extractVideo", "mediaMux", "videoFile", "audioFile", "muxFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "mergeMp3Cmd", "mp3ListFile", "resultFile", "mixAudio", "mixPCM", "offset", "(Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;)[Ljava/lang/String;", "mixAudio1", "muxAacMp4", "volumeUp", "volume", "core_release"},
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

      @JvmStatic
      private final int doCommands(String[] var1) {
         return FFmpegCmd.doCommands(var1);
      }

      public final String[] AR2To1(String var1, String var2) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -y -f s16le -ar 16000 -ac 2 -i %s -f s16le -ar 16000 -ac 1 %s", Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var4 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var4;
      }

      public final String[] audioMP32PCM(String var1, String var2) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -y -i %s -f s16le -ar 16000 -ac 2 -acodec pcm_s16le %s", Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var4 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var4;
      }

      public final String[] audioPCM2MP3(String var1, String var2) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -f s16le -ar 16000 -ac 2 -i %s %s", Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var4 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var4;
      }

      public final String[] clipVideoCmd(String var1, String var2, String var3, String var4) {
         StringCompanionObject var5 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -accurate_seek -i %s -ss %s -to %s -codec copy %s", Arrays.copyOf(new Object[]{var1, var2, var3, var4}, 4));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         StringBuilder var7 = new StringBuilder();
         var7.append("muxAacMp4WithSpecificDuration clipVideoCmd commandline:");
         var7.append(var1);
         L.e(var7.toString());
         Object[] var6 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var6;
      }

      public final String[] cutPCM(String var1, String var2, float var3, float var4) {
         StringCompanionObject var5 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -y -f s16le -ar 16000 -ac 2 -i %s -ss %3f -to %3f -c copy -f s16le -ar 16000 -ac 2 %s", Arrays.copyOf(new Object[]{var1, var3, var4, var2}, 4));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var6 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var6;
      }

      public final String[] cutPCM1(String var1, String var2, float var3) {
         StringCompanionObject var4 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -y -f s16le -ar 16000 -ac 2 -i %s -ss %3f -c copy -f s16le -ar 16000 -ac 2 %s", Arrays.copyOf(new Object[]{var1, var3, var2}, 3));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var5 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var5;
      }

      public final String[] extractAudio(String var1, String var2) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -i %s -acodec copy -vn %s", Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var4 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var4;
      }

      public final String[] extractVideo(String var1, String var2) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -i %s -vcodec copy -an %s", Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var4 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var4;
      }

      public final FFmpegCmd getInstance() {
         return (FFmpegCmd)FFmpegCmd.instance$delegate.getValue();
      }

      public final String[] mediaMux(String var1, String var2, String var3) {
         StringCompanionObject var4 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -i %s -f s16le -ar 44100 -ac 2 -i %s %s", Arrays.copyOf(new Object[]{var1, var2, var3}, 3));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var5 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var5;
      }

      public final String[] mergeMp3Cmd(String var1, String var2) {
         StringCompanionObject var3 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -i concat:%s -acodec copy %s", Arrays.copyOf(new Object[]{var1, var2}, 2));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var4 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var4;
      }

      public final String[] mixAudio(String var1, String var2, float var3, String var4) {
         String var5 = (new DecimalFormat(".000")).format((double)var3);
         StringBuilder var6 = new StringBuilder();
         var6.append("ffmpeg -y -f s16le -ar 44100 -ac 2 -i %s -itsoffset ");
         var6.append(var5);
         var6.append(" -f s32le -ar 44100 -ac 1 -i %s -filter_complex amix=inputs=2:duration=first:dropout_transition=0 -async 1 -f s16le -ar 44100 -ac 2 %s");
         var5 = var6.toString();
         StringCompanionObject var8 = StringCompanionObject.INSTANCE;
         var1 = String.format(var5, Arrays.copyOf(new Object[]{var1, var2, var4}, 3));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var7 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var7;
      }

      public final String[] mixAudio1(String var1, String var2, String var3) {
         float var5 = TPSKV.INSTANCE.getMixBgVolume();
         float var4 = TPSKV.INSTANCE.getMixFgVolume();
         StringBuilder var6 = new StringBuilder();
         var6.append("ffmpeg -y -f s16le -ar 16000 -ac 2 -i %s -f s16le -ar 16000 -ac 1 -i %s -filter_complex [0:a]volume=");
         var6.append(var5);
         var6.append("[a0];[1:a]volume=");
         var6.append(var4);
         var6.append("[a1];[a0][a1]amix=inputs=2:duration=first:dropout_transition=0 -f s16le -ar 16000 -ac 2 %s");
         String var10 = var6.toString();
         StringCompanionObject var7 = StringCompanionObject.INSTANCE;
         var2 = String.format(var10, Arrays.copyOf(new Object[]{var1, var2, var3}, 3));
         Intrinsics.checkNotNullExpressionValue(var2, "format(format, *args)");
         StringBuilder var8 = new StringBuilder();
         var8.append("mixAudio1:");
         var8.append(var2);
         Log.e("FFmpegCmd", var8.toString());
         Object[] var9 = ((Collection)StringsKt.split$default((CharSequence)var2, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var9, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var9;
      }

      public final String[] muxAacMp4(String var1, String var2, String var3) {
         StringCompanionObject var4 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -i %s -i %s -map 0:v -map 1:a -c:v copy -shortest %s", Arrays.copyOf(new Object[]{var1, var2, var3}, 3));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var5 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var5;
      }

      public final String[] volumeUp(String var1, String var2, String var3) {
         StringCompanionObject var4 = StringCompanionObject.INSTANCE;
         var1 = String.format("ffmpeg -y -f s16le -ar 16000 -ac 2 -i %s -af volume=%s -f s16le -ar 16000 -ac 2 %s", Arrays.copyOf(new Object[]{var1, var2, var3}, 3));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
         Object[] var5 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{" "}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var5;
      }
   }
}
