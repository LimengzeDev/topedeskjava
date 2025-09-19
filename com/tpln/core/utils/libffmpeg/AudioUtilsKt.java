package com.tpln.core.utils.libffmpeg;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.ccl.ffmpeg.FFmpegCmd;
import com.coremedia.iso.boxes.Container;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator;
import com.googlecode.mp4parser.authoring.tracks.AACTrackImpl;
import com.tpln.core.R.string;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.gson.JsonUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000r\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001c\u001a\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002\u001a\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u001a\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002\u001a\u0006\u0010\u0010\u001a\u00020\u0011\u001a(\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0002\u001a \u0010\u0017\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0002\u001a(\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0002H\u0002\u001a\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0002\u001a\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002\u001a\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a\u0018\u0010)\u001a\u00020 2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0002\u001a\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010/2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a\u0010\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020\nH\u0002\u001a%\u00102\u001a\u00020\u00112\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001042\b\u00105\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u00106\u001a\u001e\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00022\u0006\u0010:\u001a\u00020'\u001a\u0018\u0010;\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u0002H\u0002\u001a\"\u0010<\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002\u001a\u0010\u0010=\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a\u0018\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a \u0010@\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010?\u001a\u00020'2\b\u0010A\u001a\u0004\u0018\u00010B\u001a\u0010\u0010C\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a\u0018\u0010D\u001a\u00020\r2\u0006\u0010?\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a \u0010E\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010?\u001a\u00020'2\b\u0010A\u001a\u0004\u0018\u00010B\u001a\u0018\u0010F\u001a\u00020\r2\u0006\u0010?\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0002H\u0002\u001a\"\u0010G\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00022\u0006\u0010A\u001a\u00020B2\b\b\u0002\u0010H\u001a\u00020\u0002H\u0007\u001a \u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0002\u001a.\u0010L\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u0002\u001a \u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\u00022\u0006\u0010Q\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u0002H\u0003\u001a\u0018\u0010S\u001a\u00020\r2\u0006\u0010T\u001a\u00020\u00022\u0006\u0010U\u001a\u00020\u0002H\u0007\u001a,\u0010V\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010B2\u0010\b\u0002\u0010W\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H\u0007\u001a#\u0010X\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u00022\b\u0010A\u001a\u0004\u0018\u00010BH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010Y\u001a)\u0010Z\u001a\u00020\r2\u0006\u0010?\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00022\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010\\\u001a\u001a\u0010]\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0002\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u000e¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006^"},
   d2 = {"pcmFinishStatuses", "", "", "Lcom/tpln/core/utils/libffmpeg/PCMFinishStatus;", "srtData", "", "aR2To1", "basePath", "outPcmPath", "audioFormatFix", "Landroid/media/MediaFormat;", "audioFormat", "audioMP32PCM", "", "mp3Path", "pcmPath", "checkAudioRecordPermission", "", "concatPCM", "startPCM", "mixPCM", "endPCM", "outPutPCM", "cutPCM", "cutInfo", "outPath", "cutPCMBG", "outPath1", "outpath2", "extractVideo", "outVideoPath", "getClosetSyncSample", "", "track", "Lcom/googlecode/mp4parser/authoring/Track;", "timeInSeconds", "", "getMixFailIndex", "Ljava/util/HashSet;", "", "path", "getSampleTime", "mediaExtractor", "Landroid/media/MediaExtractor;", "buffer", "Ljava/nio/ByteBuffer;", "getSrtList", "Ljava/util/ArrayList;", "getVideoSampleTime", "videoFormat", "mergeFiles", "fpaths", "", "resultPath", "([Ljava/lang/String;Ljava/lang/String;)Z", "mergeMP3ByGroup", "mp3ListFile", "resultFile", "count", "mergeVideoMethod", "mixAudio", "mixCompletion", "mixComplex", "index", "mixData", "listener", "Lcom/tpln/core/utils/libffmpeg/OnTaskStatusListener;", "mixSegCompletion", "mixSegComplex", "mixSegData", "mixSimple", "muxAVData", "finalPcmName", "muxAacMp4", "aacPath", "mp4Path", "muxAacMp4WithSpecificDuration", "start", "end", "muxVideoAndAudio", "videoPath", "audioPath", "muxPath", "pcmToAcc", "inputPath", "outputPath", "prepareData", "targetSentenceList", "preparePcmFiles", "(Ljava/lang/String;Lcom/tpln/core/utils/libffmpeg/OnTaskStatusListener;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveMixFailIndex", "isRemove", "(ILjava/lang/String;Ljava/lang/Boolean;)V", "volumeUp", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class AudioUtilsKt {
   private static Map<String, PCMFinishStatus> pcmFinishStatuses = (Map)(new LinkedHashMap());
   private static final List<String> srtData = (List)(new ArrayList());

   private static final String aR2To1(String var0, String var1) {
      if (!FileUtilKt.isFileExists(var0)) {
         return null;
      } else {
         FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.AR2To1(var0, var1));
         return var1;
      }
   }

   public static final MediaFormat audioFormatFix(MediaFormat var0) {
      Intrinsics.checkNotNullParameter(var0, "audioFormat");
      MediaFormat var1 = new MediaFormat();
      if (!var0.containsKey("track-id")) {
         var1.setInteger("track-id", 1);
      }

      if (!var0.containsKey("profile")) {
         var1.setInteger("profile", 1);
      }

      var1.setInteger("channel-count", var0.getInteger("channel-count"));
      var1.setByteBuffer("csd-0", var0.getByteBuffer("csd-0"));
      var1.setLong("durationUs", var0.getLong("durationUs"));
      var1.setInteger("sample-rate", var0.getInteger("sample-rate"));
      var1.setString("mime", var0.getString("mime"));
      return var1;
   }

   public static final void audioMP32PCM(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "mp3Path");
      Intrinsics.checkNotNullParameter(var1, "pcmPath");
      if (FileUtilKt.isFileExists(var0)) {
         UnsatisfiedLinkError var10000;
         label33: {
            boolean var10001;
            String[] var4;
            try {
               var4 = FFmpegCmd.Companion.audioMP32PCM(var0, var1);
            } catch (UnsatisfiedLinkError var3) {
               var10000 = var3;
               var10001 = false;
               break label33;
            }

            if (var4 == null) {
               return;
            }

            try {
               FFmpegCmd.Companion.getInstance().execute(var4);
               return;
            } catch (UnsatisfiedLinkError var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         UnsatisfiedLinkError var5 = var10000;
         L.el("AudioMP32PCM", var5.getMessage());
      }

   }

   public static final boolean checkAudioRecordPermission() {
      AudioRecord var0;
      label41: {
         IllegalArgumentException var6;
         label42: {
            IllegalStateException var1;
            label37: {
               try {
                  Process.setThreadPriority(-19);
                  var0 = new AudioRecord(1, 16000, 2, 2, 8192);
               } catch (IllegalArgumentException var4) {
                  var6 = var4;
                  var0 = null;
                  break label42;
               } catch (IllegalStateException var5) {
                  var1 = var5;
                  var0 = null;
                  break label37;
               }

               try {
                  var0.startRecording();
                  if (var0.read(new byte[8192], 0, 8192) <= 0) {
                     var0.stop();
                     var0.release();
                     return false;
                  }
                  break label41;
               } catch (IllegalArgumentException var2) {
                  var6 = var2;
                  break label42;
               } catch (IllegalStateException var3) {
                  var1 = var3;
               }
            }

            Intrinsics.checkNotNull(var0);
            if (var0.getRecordingState() == 3) {
               var0.stop();
            }

            var0.release();
            var1.printStackTrace();
            return false;
         }

         if (var0 != null) {
            var0.release();
         }

         var6.printStackTrace();
         return false;
      }

      var0.stop();
      var0.release();
      return true;
   }

   private static final void concatPCM(String var0, String var1, String var2, String var3) {
      if (FileUtilKt.isFileExists(var0)) {
         if (FileUtilKt.isFileExists(var1)) {
            String[] var4;
            if (!FileUtilKt.isFileExists(var2)) {
               String[] var5 = new String[]{var0, var1};
               var4 = var5;
            } else {
               var4 = new String[]{var0, var1, var2};
            }

            mergeFiles(var4, var3);
         }
      }
   }

   private static final void cutPCM(String var0, String var1, String var2) {
      if (FileUtilKt.isFileExists(var0)) {
         CharSequence var3 = (CharSequence)var1;
         Object[] var5 = ((Collection)StringsKt.split$default(var3, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var1 = ((String[])var5)[0];
         Object[] var6 = ((Collection)StringsKt.split$default(var3, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         String var7 = ((String[])var6)[1];
         String[] var4 = FFmpegCmd.Companion.cutPCM(var0, var2, Float.parseFloat(var1), Float.parseFloat(var7));
         if (var4 == null) {
            return;
         }

         FFmpegCmd.Companion.getInstance().execute(var4);
      } else {
         L.dl("cutPCM", "basePath 地址错误");
      }

   }

   private static final void cutPCMBG(String var0, String var1, String var2, String var3) {
      if (FileUtilKt.isFileExists(var0)) {
         CharSequence var4 = (CharSequence)var1;
         Object[] var6 = ((Collection)StringsKt.split$default(var4, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var1 = ((String[])var6)[0];
         Object[] var8 = ((Collection)StringsKt.split$default(var4, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         String var9 = ((String[])var8)[1];
         String[] var7 = FFmpegCmd.Companion.cutPCM(var0, var2, 0.0F, Float.parseFloat(var1));
         FFmpegCmd.Companion.getInstance().execute(var7);
         String[] var5 = FFmpegCmd.Companion.cutPCM1(var0, var3, Float.parseFloat(var9));
         FFmpegCmd.Companion.getInstance().execute(var5);
      }
   }

   private static final void extractVideo(String var0, String var1) {
      if (FileUtilKt.isFileExists(var0)) {
         String[] var2 = FFmpegCmd.Companion.extractVideo(var0, var1);
         FFmpegCmd.Companion.getInstance().execute(var2);
      } else {
         L.dl("extractVideo", "basePath 地址错误");
      }

   }

   private static final long getClosetSyncSample(Track var0, double var1) {
      long[] var15 = var0.getSyncSamples();
      long[] var16 = var0.getSampleDurations();
      long var11 = (long)(var1 * (double)var0.getTrackMetaData().getTimescale());
      int var4 = var16.length;
      long var5 = 0L;
      long var7 = 0L;

      long var9;
      for(int var3 = 0; var3 < var4; var5 = var9) {
         long var13 = var16[var3];
         Intrinsics.checkNotNullExpressionValue(var15, "times");
         var9 = 1L + var5;
         if (ArraysKt.contains(var15, var9) && var7 > var11) {
            return var5;
         }

         var7 += var13;
         ++var3;
      }

      return var5;
   }

   private static final HashSet<Integer> getMixFailIndex(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0);
      var1.append("mix_fail.json");
      File var4 = new File(var1.toString());
      HashSet var5;
      if (var4.exists()) {
         Object var3 = null;
         String var6 = FilesKt.readText$default(var4, (Charset)null, 1, (Object)null);
         Gson var2 = JsonUtil.INSTANCE.getMMapGson();
         if (var2 != null) {
            var3 = var2.fromJson(var6, (new TypeToken<HashSet<Integer>>() {
            }).getType());
         }

         var5 = (HashSet)var3;
      } else {
         var5 = new HashSet();
      }

      HashSet var7 = var5;
      if (var5 == null) {
         var7 = new HashSet();
      }

      return var7;
   }

   private static final long getSampleTime(MediaExtractor var0, ByteBuffer var1) {
      var0.readSampleData(var1, 0);
      if (var0.getSampleFlags() == 1) {
         var0.advance();
      }

      var0.readSampleData(var1, 0);
      long var2 = var0.getSampleTime();
      var0.advance();
      var0.readSampleData(var1, 0);
      return Math.abs(var0.getSampleTime() - var2);
   }

   private static final ArrayList<String> getSrtList(String param0) {
      // $FF: Couldn't be decompiled
   }

   private static final long getVideoSampleTime(MediaFormat var0) {
      int var1;
      long var2;
      try {
         var1 = 1000000 / var0.getInteger("frame-rate");
      } catch (Exception var4) {
         var2 = 40000L;
         return var2;
      }

      var2 = (long)var1;
      return var2;
   }

   public static final boolean mergeFiles(String[] var0, String var1) {
      if (var0 != null) {
         boolean var2;
         if (var0.length == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2 && !TextUtils.isEmpty((CharSequence)var1)) {
            File var4 = new File(var1);
            if (var4.exists()) {
               FileUtilKt.deleteFileByFile(var4);
            }

            if (var0.length == 1) {
               return (new File(var0[0])).renameTo(new File(var1));
            }

            File[] var15 = new File[var0.length];
            int var3 = var0.length;
            int var14 = 0;

            while(true) {
               File var5;
               if (var14 >= var3) {
                  var5 = new File(var1);

                  Exception var10000;
                  label85: {
                     FileChannel var13;
                     boolean var10001;
                     try {
                        FileOutputStream var12 = new FileOutputStream(var5, true);
                        var13 = var12.getChannel();
                        var3 = var0.length;
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label85;
                     }

                     for(var14 = 0; var14 < var3; ++var14) {
                        try {
                           FileInputStream var9 = new FileInputStream(var15[var14]);
                           FileChannel var10 = var9.getChannel();
                           var13.transferFrom((ReadableByteChannel)var10, var13.size(), var10.size());
                           var10.close();
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label85;
                        }
                     }

                     try {
                        var13.close();
                        return true;
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                     }
                  }

                  Exception var11 = var10000;
                  var11.printStackTrace();
                  break;
               }

               var15[var14] = new File(var0[var14]);
               if (TextUtils.isEmpty((CharSequence)var0[var14])) {
                  return false;
               }

               var5 = var15[var14];
               Intrinsics.checkNotNull(var5);
               if (!var5.exists()) {
                  return false;
               }

               var5 = var15[var14];
               Intrinsics.checkNotNull(var5);
               if (!var5.isFile()) {
                  return false;
               }

               ++var14;
            }
         }
      }

      return false;
   }

   public static final void mergeMP3ByGroup(String var0, String var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "mp3ListFile");
      Intrinsics.checkNotNullParameter(var1, "resultFile");
      Object[] var12 = ((Collection)StringsKt.split$default((CharSequence)var0, new String[]{"\\|"}, false, 0, 6, (Object)null)).toArray(new String[0]);
      Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      String[] var10 = (String[])var12;
      int var6 = var10.length % var2;
      int var5 = var10.length;
      StringBuilder var11 = new StringBuilder();
      int var7 = var10.length;
      String var8 = "";
      int var4 = 0;

      for(int var3 = 0; var4 < var7; var8 = var0) {
         label55: {
            label54: {
               if (var4 < var5 - var6) {
                  if (var3 == 0) {
                     var11.append(var10[var4]);
                  } else {
                     var11.append("|");
                     var11.append(var10[var4]);
                  }

                  if (var3 < var2 - 1) {
                     break label54;
                  }

                  var0 = var11.toString();
                  Intrinsics.checkNotNullExpressionValue(var0, "mp3FileStringBuilder.toString()");
                  String var9 = var0;
                  if (!TextUtils.isEmpty((CharSequence)var8)) {
                     StringBuilder var16 = new StringBuilder();
                     var16.append(var8);
                     var16.append('|');
                     var16.append(var0);
                     var9 = var16.toString();
                  }

                  if (var4 == var10.length - 1) {
                     var0 = var1;
                  } else {
                     var12 = ((Collection)StringsKt.split$default((CharSequence)var1, new String[]{"\\."}, false, 0, 6, (Object)null)).toArray(new String[0]);
                     Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                     String[] var13 = (String[])var12;
                     StringBuilder var15 = new StringBuilder();
                     var15.append(var13[0]);
                     var15.append(var4);
                     var15.append(".mp3");
                     var0 = var15.toString();
                  }

                  mergeVideoMethod(var9, var0);
                  var11.setLength(0);
               } else {
                  if (var3 < var6 - 1) {
                     if (var3 == 0) {
                        var11.append(var10[var4]);
                     } else {
                        var11.append("|");
                        var11.append(var10[var4]);
                     }
                     break label54;
                  }

                  StringBuilder var14;
                  if (TextUtils.isEmpty((CharSequence)var11.toString())) {
                     if (var10.length > 3) {
                        var14 = new StringBuilder();
                        var14.append(var8);
                        var14.append('|');
                        var14.append(var10[var4]);
                        var0 = var14.toString();
                     } else {
                        var14 = new StringBuilder();
                        var14.append(var8);
                        var14.append(var10[var4]);
                        var0 = var14.toString();
                     }
                  } else {
                     var11.append("|");
                     var11.append(var10[var4]);
                     if (var10.length > 3) {
                        var14 = new StringBuilder();
                        var14.append(var8);
                        var14.append('|');
                        var14.append(var11);
                        var0 = var14.toString();
                     } else {
                        var14 = new StringBuilder();
                        var14.append(var8);
                        var14.append(var11);
                        var0 = var14.toString();
                     }
                  }

                  mergeVideoMethod(var0, var1);
                  var11.setLength(0);
                  var0 = var8;
               }

               var3 = 0;
               break label55;
            }

            ++var3;
            var0 = var8;
         }

         ++var4;
      }

   }

   private static final void mergeVideoMethod(String var0, String var1) {
      if (!TextUtils.isEmpty((CharSequence)var0) && !TextUtils.isEmpty((CharSequence)var1)) {
         String[] var2 = FFmpegCmd.Companion.mergeMp3Cmd(var0, var1);
         FFmpegCmd.Companion.getInstance().execute(var2);
      } else {
         UIExtsKt.globalToast$default(string.spoken_merge_error, 0, 2, (Object)null);
      }
   }

   private static final String mixAudio(String var0, String var1, String var2) {
      if (FileUtilKt.isFileExists(var0) && FileUtilKt.isFileExists(var1)) {
         FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.mixAudio1(var0, var1, var2));
         return var2;
      } else {
         return null;
      }
   }

   private static final void mixCompletion(String var0) {
      HashSet var1 = getMixFailIndex(var0);
      if (((Collection)var1).isEmpty() ^ true) {
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            Integer var2 = (Integer)var3.next();
            Intrinsics.checkNotNullExpressionValue(var2, "index");
            if (var2 <= srtData.size()) {
               mixComplex(var2, var0);
            }
         }
      }

   }

   private static final void mixComplex(int var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("AudioUtils mixComplex start index=");
      var2.append(var0);
      L.e(var2.toString());
      String var7 = (String)srtData.get(var0 - 1);
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("video_bg_base.pcm");
      String var8 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix.pcm");
      cutPCM(var8, var7, var4.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_mix.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append(".pcm");
      String var9 = var4.toString();
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(var0);
      var5.append("_final1.pcm");
      mixAudio(var8, var9, var5.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final1.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_final.pcm");
      volumeUp(var8, var4.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_final_play.pcm");
      aR2To1(var8, var4.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_mix.pcm");
      FileUtilKt.deleteFileByPath(var3.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final1.pcm");
      FileUtilKt.deleteFileByPath(var3.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append("video_bg_mix.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix_start.pcm");
      var9 = var4.toString();
      var5 = new StringBuilder();
      var5.append(var1);
      var5.append(var0);
      var5.append("_mix_end.pcm");
      cutPCMBG(var8, var7, var9, var5.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append("_mix_start.pcm");
      var7 = var2.toString();
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix_end.pcm");
      var9 = var4.toString();
      var5 = new StringBuilder();
      var5.append(var1);
      var5.append("video_bg_mix.pcm");
      concatPCM(var7, var8, var9, var5.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append("_mix_start.pcm");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append("_mix_end.pcm");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_bg_mix.pcm");
      if (!FileUtilKt.isFileExists(var2.toString())) {
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("video_bg_base.pcm");
         File var10 = new File(var2.toString());
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("video_bg_mix.pcm");
         FileUtilKt.fileCopy(var10, new File(var2.toString()));
      }

      saveMixFailIndex(var0, var1, true);
      StringBuilder var6 = new StringBuilder();
      var6.append("AudioUtils mixComplex end index=");
      var6.append(var0);
      L.e(var6.toString());
   }

   public static final void mixData(String var0, int var1, OnTaskStatusListener var2) {
      Intrinsics.checkNotNullParameter(var0, "path");
      List var3 = srtData;
      if (!var3.isEmpty() && var3.size() >= var1) {
         var0 = StringsKt.replace$default(var0, "//", "/", false, 4, (Object)null);
         StringBuilder var4 = new StringBuilder();
         var4.append("AudioUtils preparePcmFiles pcmFinishStatus path=");
         var4.append(var0);
         var4.append(",index=");
         var4.append(var1);
         var4.append(",pcmFinishStatuses=");
         var4.append(pcmFinishStatuses.get(var0));
         L.e(var4.toString());
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, var2, (Continuation)null) {
            final int $index;
            final OnTaskStatusListener $listener;
            final String $path;
            int label;

            {
               this.$path = var1;
               this.$index = var2;
               this.$listener = var3;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$path, this.$index, this.$listener, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               Function2 var5;
               CoroutineContext var13;
               Continuation var14;
               Exception var10000;
               boolean var10001;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                     return Unit.INSTANCE;
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                     return Unit.INSTANCE;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                  }
               } else {
                  label81: {
                     ResultKt.throwOnFailure(var1);

                     PCMFinishStatus var12;
                     try {
                        var12 = (PCMFinishStatus)AudioUtilsKt.pcmFinishStatuses.get(this.$path);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label81;
                     }

                     if (var12 == null) {
                        var2 = -1;
                     } else {
                        try {
                           var2 = null.WhenMappings.$EnumSwitchMapping$0[var12.ordinal()];
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label81;
                        }
                     }

                     if (var2 == 1) {
                        try {
                           AudioUtilsKt.mixComplex(this.$index, this.$path);
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label81;
                        }
                     } else {
                        try {
                           AudioUtilsKt.mixSimple(this.$index, this.$path);
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label81;
                        }
                     }

                     try {
                        var13 = (CoroutineContext)Dispatchers.getMain();
                        Function2 var15 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$path, this.$index, this.$listener, (Continuation)null) {
                           final int $index;
                           final OnTaskStatusListener $listener;
                           final String $path;
                           int label;

                           {
                              this.$path = var1;
                              this.$index = var2;
                              this.$listener = var3;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return (Continuation)(new <anonymous constructor>(this.$path, this.$index, this.$listener, var2));
                           }

                           public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                              return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                           }

                           public final Object invokeSuspend(Object var1) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label == 0) {
                                 ResultKt.throwOnFailure(var1);
                                 StringBuilder var5 = new StringBuilder();
                                 var5.append(this.$path);
                                 var5.append(this.$index);
                                 var5.append("_final_play.pcm");
                                 String var4 = var5.toString();
                                 boolean var2 = FileUtilKt.isFileExists(var4);
                                 Unit var6 = null;
                                 OnTaskStatusListener var3;
                                 if (var2) {
                                    var3 = this.$listener;
                                    if (var3 != null) {
                                       var3.success(var4);
                                       var6 = Unit.INSTANCE;
                                    }
                                 } else {
                                    var3 = this.$listener;
                                    if (var3 != null) {
                                       var3.fail("target file not exit");
                                       var6 = Unit.INSTANCE;
                                    }
                                 }

                                 return var6;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        };
                        var5 = (Function2)var15;
                        var14 = (Continuation)this;
                        this.label = 1;
                        var1 = BuildersKt.withContext(var13, var5, var14);
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label81;
                     }

                     if (var1 == var3) {
                        return var3;
                     }

                     return Unit.INSTANCE;
                  }
               }

               Exception var4 = var10000;
               var4.printStackTrace();
               AudioUtilsKt.saveMixFailIndex(this.$index, this.$path, Boxing.boxBoolean(false));
               var13 = (CoroutineContext)Dispatchers.getMain();
               var5 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listener, var4, (Continuation)null) {
                  final Exception $e;
                  final OnTaskStatusListener $listener;
                  int label;

                  {
                     this.$listener = var1;
                     this.$e = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$listener, this.$e, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        OnTaskStatusListener var2 = this.$listener;
                        Unit var3;
                        if (var2 != null) {
                           var2.fail(this.$e.getMessage());
                           var3 = Unit.INSTANCE;
                        } else {
                           var3 = null;
                        }

                        return var3;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               var14 = (Continuation)this;
               this.label = 2;
               if (BuildersKt.withContext(var13, var5, var14) == var3) {
                  return var3;
               } else {
                  return Unit.INSTANCE;
               }
            }

            // $FF: synthetic class
            @Metadata(
               k = 3,
               mv = {1, 6, 0},
               xi = 48
            )
            public final class WhenMappings {
               public static final int[] $EnumSwitchMapping$0;

               static {
                  int[] var0 = new int[PCMFinishStatus.values().length];
                  var0[PCMFinishStatus.SUCCESS.ordinal()] = 1;
                  $EnumSwitchMapping$0 = var0;
               }
            }
         }), 2, (Object)null);
      } else {
         if (var2 != null) {
            var2.fail("srtData.isEmpty() or srtData.size < index");
         }

      }
   }

   private static final void mixSegCompletion(String var0) {
      HashSet var1 = getMixFailIndex(var0);
      if (((Collection)var1).isEmpty() ^ true) {
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            Integer var2 = (Integer)var3.next();
            Intrinsics.checkNotNullExpressionValue(var2, "index");
            if (var2 <= srtData.size()) {
               mixSegComplex(var2, var0);
            }
         }
      }

   }

   private static final void mixSegComplex(int var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("AudioUtils mixSegComplex start index=");
      var2.append(var0);
      L.e(var2.toString());
      String var7 = (String)srtData.get(var0 - 1);
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("video_bg_base.pcm");
      String var8 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix.pcm");
      cutPCM(var8, var7, var4.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_mix.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append(".pcm");
      String var9 = var4.toString();
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(var0);
      var5.append("_final1.pcm");
      mixAudio(var8, var9, var5.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final1.pcm");
      var9 = var3.toString();
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final.pcm");
      volumeUp(var9, var3.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final.pcm");
      var9 = var3.toString();
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final_play.pcm");
      aR2To1(var9, var3.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_mix.pcm");
      FileUtilKt.deleteFileByPath(var3.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final1.pcm");
      FileUtilKt.deleteFileByPath(var3.toString());
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append("video_mix.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix_start.pcm");
      String var11 = var4.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix_end.pcm");
      cutPCMBG(var8, var7, var11, var4.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append("_mix_start.pcm");
      var7 = var2.toString();
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final.pcm");
      var8 = var3.toString();
      var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var0);
      var4.append("_mix_end.pcm");
      var9 = var4.toString();
      var5 = new StringBuilder();
      var5.append(var1);
      var5.append("video_mix.pcm");
      concatPCM(var7, var8, var9, var5.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append("_mix_start.pcm");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append("_mix_end.pcm");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_bg_mix.pcm");
      if (!FileUtilKt.isFileExists(var2.toString())) {
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("video_bg_base.pcm");
         File var10 = new File(var2.toString());
         var3 = new StringBuilder();
         var3.append(var1);
         var3.append("video_bg_mix.pcm");
         FileUtilKt.fileCopy(var10, new File(var3.toString()));
      }

      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("video_mix.pcm");
      if (!FileUtilKt.isFileExists(var2.toString())) {
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("video_base.pcm");
         File var12 = new File(var2.toString());
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append("video_mix.pcm");
         FileUtilKt.fileCopy(var12, new File(var2.toString()));
      }

      saveMixFailIndex(var0, var1, true);
      StringBuilder var6 = new StringBuilder();
      var6.append("AudioUtils mixSegComplex end index=");
      var6.append(var0);
      L.e(var6.toString());
   }

   public static final void mixSegData(String var0, int var1, OnTaskStatusListener var2) {
      Intrinsics.checkNotNullParameter(var0, "path");
      List var3 = srtData;
      if (!var3.isEmpty() && var3.size() >= var1) {
         String var5 = StringsKt.replace$default(var0, "//", "/", false, 4, (Object)null);
         StringBuilder var4 = new StringBuilder();
         var4.append("AudioUtils preparePcmFiles pcmFinishStatus path=");
         var4.append(var5);
         var4.append(",index=");
         var4.append(var1);
         var4.append(",pcmFinishStatuses=");
         var4.append(pcmFinishStatuses.get(var5));
         L.e(var4.toString());
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, var1, var2, (Continuation)null) {
            final int $index;
            final OnTaskStatusListener $listener;
            final String $path;
            int label;

            {
               this.$path = var1;
               this.$index = var2;
               this.$listener = var3;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$path, this.$index, this.$listener, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               Continuation var5;
               CoroutineContext var13;
               Function2 var14;
               Exception var10000;
               boolean var10001;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                     return Unit.INSTANCE;
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                     return Unit.INSTANCE;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                  }
               } else {
                  label81: {
                     ResultKt.throwOnFailure(var1);

                     PCMFinishStatus var12;
                     try {
                        var12 = (PCMFinishStatus)AudioUtilsKt.pcmFinishStatuses.get(this.$path);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label81;
                     }

                     if (var12 == null) {
                        var2 = -1;
                     } else {
                        try {
                           var2 = null.WhenMappings.$EnumSwitchMapping$0[var12.ordinal()];
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label81;
                        }
                     }

                     if (var2 == 1) {
                        try {
                           AudioUtilsKt.mixSegComplex(this.$index, this.$path);
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label81;
                        }
                     } else {
                        try {
                           AudioUtilsKt.mixSimple(this.$index, this.$path);
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label81;
                        }
                     }

                     try {
                        var13 = (CoroutineContext)Dispatchers.getMain();
                        var14 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$path, this.$index, this.$listener, (Continuation)null) {
                           final int $index;
                           final OnTaskStatusListener $listener;
                           final String $path;
                           int label;

                           {
                              this.$path = var1;
                              this.$index = var2;
                              this.$listener = var3;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return (Continuation)(new <anonymous constructor>(this.$path, this.$index, this.$listener, var2));
                           }

                           public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                              return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                           }

                           public final Object invokeSuspend(Object var1) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label == 0) {
                                 ResultKt.throwOnFailure(var1);
                                 StringBuilder var5 = new StringBuilder();
                                 var5.append(this.$path);
                                 var5.append(this.$index);
                                 var5.append("_final_play.pcm");
                                 String var3 = var5.toString();
                                 boolean var2 = FileUtilKt.isFileExists(var3);
                                 Unit var6 = null;
                                 if (var2) {
                                    OnTaskStatusListener var4 = this.$listener;
                                    if (var4 != null) {
                                       var4.success(var3);
                                       var6 = Unit.INSTANCE;
                                    }
                                 } else {
                                    OnTaskStatusListener var7 = this.$listener;
                                    if (var7 != null) {
                                       var7.fail("target file not exit");
                                       var6 = Unit.INSTANCE;
                                    }
                                 }

                                 return var6;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        };
                        var14 = (Function2)var14;
                        var5 = (Continuation)this;
                        this.label = 1;
                        var1 = BuildersKt.withContext(var13, var14, var5);
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label81;
                     }

                     if (var1 == var3) {
                        return var3;
                     }

                     return Unit.INSTANCE;
                  }
               }

               Exception var4 = var10000;
               var4.printStackTrace();
               AudioUtilsKt.saveMixFailIndex(this.$index, this.$path, Boxing.boxBoolean(false));
               var13 = (CoroutineContext)Dispatchers.getMain();
               var14 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listener, var4, (Continuation)null) {
                  final Exception $e;
                  final OnTaskStatusListener $listener;
                  int label;

                  {
                     this.$listener = var1;
                     this.$e = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$listener, this.$e, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        OnTaskStatusListener var2 = this.$listener;
                        Unit var3;
                        if (var2 != null) {
                           var2.fail(this.$e.getMessage());
                           var3 = Unit.INSTANCE;
                        } else {
                           var3 = null;
                        }

                        return var3;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               var5 = (Continuation)this;
               this.label = 2;
               if (BuildersKt.withContext(var13, var14, var5) == var3) {
                  return var3;
               } else {
                  return Unit.INSTANCE;
               }
            }

            // $FF: synthetic class
            @Metadata(
               k = 3,
               mv = {1, 6, 0},
               xi = 48
            )
            public final class WhenMappings {
               public static final int[] $EnumSwitchMapping$0;

               static {
                  int[] var0 = new int[PCMFinishStatus.values().length];
                  var0[PCMFinishStatus.SUCCESS.ordinal()] = 1;
                  $EnumSwitchMapping$0 = var0;
               }
            }
         }), 2, (Object)null);
      } else {
         if (var2 != null) {
            var2.fail("srtData.isEmpty() or srtData.size < index");
         }

      }
   }

   private static final void mixSimple(int var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("mixSimple start index=");
      var2.append(var0);
      L.e(var2.toString());
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append(var0);
      var2.append(".pcm");
      File var5 = new File(var2.toString());
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var0);
      var3.append("_final_play.pcm");
      FileUtilKt.fileCopy(var5, new File(var3.toString()));
      saveMixFailIndex(var0, var1, false);
      StringBuilder var4 = new StringBuilder();
      var4.append("mixSimple start end=");
      var4.append(var0);
      L.e(var4.toString());
   }

   public static final void muxAVData(String var0, OnTaskStatusListener var1) {
      Intrinsics.checkNotNullParameter(var0, "path");
      Intrinsics.checkNotNullParameter(var1, "listener");
      muxAVData$default(var0, var1, (String)null, 4, (Object)null);
   }

   public static final void muxAVData(String var0, OnTaskStatusListener var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "path");
      Intrinsics.checkNotNullParameter(var1, "listener");
      Intrinsics.checkNotNullParameter(var2, "finalPcmName");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var2, var1, (Continuation)null) {
         final String $finalPcmName;
         final OnTaskStatusListener $listener;
         final String $path;
         int label;

         {
            this.$path = var1;
            this.$finalPcmName = var2;
            this.$listener = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$path, this.$finalPcmName, this.$listener, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               if (StringsKt.contains$default((CharSequence)this.$path, (CharSequence)"dub", false, 2, (Object)null)) {
                  AudioUtilsKt.mixSegCompletion(this.$path);
               } else {
                  AudioUtilsKt.mixCompletion(this.$path);
               }

               StringBuilder var7 = new StringBuilder();
               var7.append(this.$path);
               var7.append(this.$finalPcmName);
               String var8 = var7.toString();
               StringBuilder var5 = new StringBuilder();
               var5.append(this.$path);
               var5.append("final_acc.acc");
               AudioUtilsKt.pcmToAcc(var8, var5.toString());
               var7 = new StringBuilder();
               var7.append(this.$path);
               var7.append("final_acc.acc");
               var8 = var7.toString();
               var5 = new StringBuilder();
               var5.append(this.$path);
               var5.append("video.mp4");
               String var6 = var5.toString();
               var5 = new StringBuilder();
               var5.append(this.$path);
               var5.append("final.mp4");
               boolean var3 = AudioUtilsKt.muxAacMp4(var8, var6, var5.toString());
               CoroutineContext var11 = (CoroutineContext)Dispatchers.getMain();
               Function2 var10 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, this.$listener, this.$path, (Continuation)null) {
                  final boolean $isSuccess;
                  final OnTaskStatusListener $listener;
                  final String $path;
                  int label;

                  {
                     this.$isSuccess = var1;
                     this.$listener = var2;
                     this.$path = var3;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$isSuccess, this.$listener, this.$path, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        if (this.$isSuccess) {
                           OnTaskStatusListener var2 = this.$listener;
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.$path);
                           var3.append("final.mp4");
                           var2.success(var3.toString());
                        } else {
                           OnTaskStatusListener.DefaultImpls.fail$default(this.$listener, (String)null, 1, (Object)null);
                        }

                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var9 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var11, var10, var9) == var4) {
                  return var4;
               }
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   // $FF: synthetic method
   public static void muxAVData$default(String var0, OnTaskStatusListener var1, String var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = "video_bg_mix.pcm";
      }

      muxAVData(var0, var1, var2);
   }

   private static final boolean muxAacMp4(String var0, String var1, String var2) {
      boolean var4 = FileUtilKt.isFileExists(var0);
      boolean var3 = false;
      if (!var4) {
         return false;
      } else if (!FileUtilKt.isFileExists(var1)) {
         return false;
      } else if (VERSION.SDK_INT <= 19) {
         return false;
      } else {
         label66: {
            Exception var10000;
            label58: {
               AACTrackImpl var5;
               Movie var13;
               boolean var10001;
               try {
                  FileDataSourceImpl var6 = new FileDataSourceImpl(var0);
                  var5 = new AACTrackImpl((DataSource)var6);
                  var13 = MovieCreator.build(var1);
                  Intrinsics.checkNotNullExpressionValue(var13, "build(mp4Path)");
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label58;
               }

               Track var11 = null;

               Iterator var19;
               try {
                  var19 = var13.getTracks().iterator();
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label58;
               }

               while(true) {
                  Track var15;
                  try {
                     if (!var19.hasNext()) {
                        break;
                     }

                     var15 = (Track)var19.next();
                     if (!Intrinsics.areEqual("vide", var15.getHandler())) {
                        continue;
                     }
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label58;
                  }

                  var11 = var15;
               }

               try {
                  var13 = new Movie();
                  var13.addTrack(var11);
                  var13.addTrack((Track)var5);
                  DefaultMp4Builder var14 = new DefaultMp4Builder();
                  Container var16 = var14.build(var13);
                  Intrinsics.checkNotNullExpressionValue(var16, "DefaultMp4Builder().build(resultMovie)");
                  File var18 = new File(var2);
                  FileOutputStream var17 = new FileOutputStream(var18);
                  var16.writeContainer((WritableByteChannel)var17.getChannel());
                  var17.close();
                  break label66;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            Exception var12 = var10000;
            var12.printStackTrace();
            return var3;
         }

         var3 = true;
         return var3;
      }
   }

   public static final boolean muxAacMp4WithSpecificDuration(String var0, String var1, String var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var0, "aacPath");
      Intrinsics.checkNotNullParameter(var1, "mp4Path");
      Intrinsics.checkNotNullParameter(var2, "outPath");
      Intrinsics.checkNotNullParameter(var3, "start");
      Intrinsics.checkNotNullParameter(var4, "end");
      boolean var5 = FileUtilKt.isFileExists(var0);
      boolean var6 = false;
      if (!var5) {
         return false;
      } else if (!FileUtilKt.isFileExists(var1)) {
         return false;
      } else {
         Exception var10000;
         label35: {
            String var13;
            boolean var10001;
            try {
               StringBuilder var7 = new StringBuilder();
               var7.append("muxAacMp4WithSpecificDuration start:");
               var7.append(var3);
               var7.append(" end:");
               var7.append(var4);
               L.e(var7.toString());
               var7 = new StringBuilder();
               File var8 = new File(var2);
               var7.append(var8.getParentFile().getAbsolutePath());
               var7.append("/temp.mp4");
               var13 = var7.toString();
               String[] var12 = FFmpegCmd.Companion.clipVideoCmd(var1, var3, var4, var13);
               FFmpegCmd.Companion.getInstance().execute(var12);
               L.e("muxAacMp4WithSpecificDuration clipVideoCmd execute end");
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label35;
            }

            var5 = var6;

            try {
               if (FileUtilKt.isFileExists(var13)) {
                  var5 = muxAacMp4(var0, var13, var2);
                  L.e("muxAacMp4WithSpecificDuration muxAacMp4 execute end");
               }

               return var5;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         Exception var11 = var10000;
         var11.printStackTrace();
         var5 = var6;
         return var5;
      }
   }

   private static final void muxVideoAndAudio(String var0, String var1, String var2) {
      if (FileUtilKt.isFileExists(var0) && FileUtilKt.isFileExists(var1)) {
         IOException var10000;
         label160: {
            int var5;
            MediaExtractor var13;
            boolean var10001;
            try {
               var13 = new MediaExtractor();
               var13.setDataSource(var0);
               var5 = var13.getTrackCount();
            } catch (IOException var31) {
               var10000 = var31;
               var10001 = false;
               break label160;
            }

            MediaFormat var32 = null;
            int var3 = 0;

            int var6;
            int var37;
            MediaFormat var39;
            while(true) {
               var6 = -1;
               if (var3 >= var5) {
                  var37 = -1;
                  var39 = var32;
                  break;
               }

               String var12;
               try {
                  var32 = var13.getTrackFormat(var3);
                  var12 = var32.getString("mime");
               } catch (IOException var29) {
                  var10000 = var29;
                  var10001 = false;
                  break label160;
               }

               boolean var4;
               label143: {
                  label142: {
                     if (var12 != null) {
                        try {
                           if (StringsKt.startsWith$default(var12, "video/", false, 2, (Object)null)) {
                              break label142;
                           }
                        } catch (IOException var30) {
                           var10000 = var30;
                           var10001 = false;
                           break label160;
                        }
                     }

                     var4 = false;
                     break label143;
                  }

                  var4 = true;
               }

               if (var4) {
                  var37 = var3;
                  var39 = var32;
                  break;
               }

               ++var3;
            }

            int var7;
            MediaExtractor var14;
            try {
               var14 = new MediaExtractor();
               var14.setDataSource(var1);
               var7 = var14.getTrackCount();
            } catch (IOException var28) {
               var10000 = var28;
               var10001 = false;
               break label160;
            }

            var32 = null;
            var3 = 0;

            while(true) {
               var5 = var6;
               if (var3 >= var7) {
                  break;
               }

               try {
                  var32 = var14.getTrackFormat(var3);
                  var1 = var32.getString("mime");
               } catch (IOException var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label160;
               }

               boolean var38;
               label123: {
                  label122: {
                     if (var1 != null) {
                        try {
                           if (StringsKt.startsWith$default(var1, "audio/", false, 2, (Object)null)) {
                              break label122;
                           }
                        } catch (IOException var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label160;
                        }
                     }

                     var38 = false;
                     break label123;
                  }

                  var38 = true;
               }

               if (var38) {
                  var5 = var3;
                  break;
               }

               ++var3;
            }

            MediaCodec.BufferInfo var15;
            MediaMuxer var16;
            MediaCodec.BufferInfo var33;
            ByteBuffer var34;
            try {
               var13.selectTrack(var37);
               var14.selectTrack(var5);
               var15 = new MediaCodec.BufferInfo();
               var33 = new MediaCodec.BufferInfo();
               var16 = new MediaMuxer(var2, 0);
               Intrinsics.checkNotNull(var39);
               var6 = var16.addTrack(var39);
               Intrinsics.checkNotNull(var32);
               var3 = var16.addTrack(var32);
               var16.start();
               var34 = ByteBuffer.allocate(512000);
               var13.unselectTrack(var37);
               var13.selectTrack(var37);
            } catch (IOException var25) {
               var10000 = var25;
               var10001 = false;
               break label160;
            }

            long var8 = 0L;

            label105:
            while(true) {
               try {
                  var37 = var13.readSampleData(var34, 0);
               } catch (IOException var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }

               if (var37 < 0) {
                  try {
                     var14.unselectTrack(var5);
                     var14.selectTrack(var5);
                  } catch (IOException var20) {
                     var10000 = var20;
                     var10001 = false;
                     break;
                  }

                  while(true) {
                     try {
                        var37 = var14.readSampleData(var34, 0);
                     } catch (IOException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label105;
                     }

                     if (var37 < 0) {
                        try {
                           var16.stop();
                           var16.release();
                           var13.release();
                           var14.release();
                           return;
                        } catch (IOException var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label105;
                        }
                     }

                     try {
                        var33.size = var37;
                        var33.presentationTimeUs = var14.getSampleTime();
                        var33.offset = 0;
                        var33.flags = var14.getSampleFlags();
                        var16.writeSampleData(var3, var34, var33);
                        var14.advance();
                     } catch (IOException var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label105;
                     }
                  }
               }

               long var10;
               try {
                  var10 = var13.getSampleTime();
               } catch (IOException var24) {
                  var10000 = var24;
                  var10001 = false;
                  break;
               }

               if (var10 >= var8) {
                  try {
                     var15.size = var37;
                     var15.presentationTimeUs = var10;
                     var15.offset = 0;
                     var15.flags = var13.getSampleFlags();
                     var16.writeSampleData(var6, var34, var15);
                     var13.advance();
                  } catch (IOException var23) {
                     var10000 = var23;
                     var10001 = false;
                     break;
                  }

                  var8 = var10;
               } else {
                  try {
                     var13.advance();
                  } catch (IOException var22) {
                     var10000 = var22;
                     var10001 = false;
                     break;
                  }
               }
            }
         }

         IOException var36 = var10000;
         var36.printStackTrace();
      } else {
         StringBuilder var35 = new StringBuilder();
         var35.append("文件参数错误  ");
         var35.append(var0);
         var35.append("   ");
         var35.append(var1);
         L.e(var35.toString());
      }

   }

   public static final void pcmToAcc(String param0, String param1) {
      // $FF: Couldn't be decompiled
   }

   public static final void prepareData(String var0, OnTaskStatusListener var1) {
      Intrinsics.checkNotNullParameter(var0, "path");
      prepareData$default(var0, var1, (List)null, 4, (Object)null);
   }

   public static final void prepareData(String var0, OnTaskStatusListener var1, List<String> var2) {
      Intrinsics.checkNotNullParameter(var0, "path");
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var2, var1, (Continuation)null) {
         final OnTaskStatusListener $listener;
         final String $path;
         final List<String> $targetSentenceList;
         Object L$0;
         int label;

         {
            this.$path = var1;
            this.$targetSentenceList = var2;
            this.$listener = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$path, this.$targetSentenceList, this.$listener, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            String var4;
            String var9;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var4 = (String)this.L$0;
               ResultKt.throwOnFailure(var1);
               var9 = var4;
            } else {
               ResultKt.throwOnFailure(var1);
               var4 = StringsKt.replace$default(this.$path, "//", "/", false, 4, (Object)null);
               List var5 = this.$targetSentenceList;
               List var10 = var5;
               if (var5 == null) {
                  var10 = (List)AudioUtilsKt.getSrtList(var4);
               }

               var5 = AudioUtilsKt.srtData;
               var5.clear();
               boolean var3 = false;
               boolean var11 = var3;
               if (var10 != null) {
                  var11 = var3;
                  if (((Collection)var10).isEmpty() ^ true) {
                     var11 = true;
                  }
               }

               if (var11) {
                  var5.addAll((Collection)var10);
               }

               CoroutineContext var8 = (CoroutineContext)Dispatchers.getMain();
               Function2 var13 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$listener, var4, (Continuation)null) {
                  final OnTaskStatusListener $listener;
                  final String $path;
                  int label;

                  {
                     this.$listener = var1;
                     this.$path = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$listener, this.$path, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        OnTaskStatusListener var2 = this.$listener;
                        Unit var4;
                        if (var2 != null) {
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.$path);
                           var3.append("video_no_audio.mp4");
                           var2.success(var3.toString());
                           var4 = Unit.INSTANCE;
                        } else {
                           var4 = null;
                        }

                        return var4;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var7 = (Continuation)this;
               this.L$0 = var4;
               this.label = 1;
               var9 = var4;
               if (BuildersKt.withContext(var8, var13, var7) == var6) {
                  return var6;
               }
            }

            OnTaskStatusListener var12 = this.$listener;
            Continuation var14 = (Continuation)this;
            this.L$0 = null;
            this.label = 2;
            if (AudioUtilsKt.preparePcmFiles(var9, var12, var14) == var6) {
               return var6;
            } else {
               return Unit.INSTANCE;
            }
         }
      }), 2, (Object)null);
   }

   // $FF: synthetic method
   public static void prepareData$default(String var0, OnTaskStatusListener var1, List var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = null;
      }

      prepareData(var0, var1, var2);
   }

   private static final Object preparePcmFiles(String var0, OnTaskStatusListener var1, Continuation<? super Unit> var2) {
      Object var5;
      label775: {
         if (var2 instanceof <undefinedtype>) {
            var5 = (<undefinedtype>)var2;
            if ((((<undefinedtype>)var5).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var5).label += Integer.MIN_VALUE;
               break label775;
            }
         }

         var5 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return AudioUtilsKt.preparePcmFiles((String)null, (OnTaskStatusListener)null, (Continuation)this);
            }
         };
      }

      label769: {
         Object var7 = ((<undefinedtype>)var5).result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var3 = ((<undefinedtype>)var5).label;
         OnTaskStatusListener var4;
         Exception var10000;
         boolean var10001;
         String var109;
         if (var3 != 0) {
            if (var3 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var4 = (OnTaskStatusListener)((<undefinedtype>)var5).L$1;
            var0 = (String)((<undefinedtype>)var5).L$0;
            var109 = var0;

            try {
               ResultKt.throwOnFailure(var7);
               break label769;
            } catch (Exception var50) {
               var10000 = var50;
               var10001 = false;
            }
         } else {
            label779: {
               ResultKt.throwOnFailure(var7);
               var109 = var0;
               var4 = var1;

               label780: {
                  try {
                     if (pcmFinishStatuses.get(var0) == PCMFinishStatus.PROCESSING) {
                        break label780;
                     }
                  } catch (Exception var106) {
                     var10000 = var106;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     pcmFinishStatuses.put(var0, PCMFinishStatus.PROCESSING);
                  } catch (Exception var105) {
                     var10000 = var105;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     L.e("AudioUtils preparePcmFiles set PROCESSING");
                  } catch (Exception var104) {
                     var10000 = var104;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  StringBuilder var113;
                  try {
                     var113 = new StringBuilder;
                  } catch (Exception var103) {
                     var10000 = var103;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.<init>();
                  } catch (Exception var102) {
                     var10000 = var102;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append(var0);
                  } catch (Exception var101) {
                     var10000 = var101;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append("video_bg_base.pcm");
                  } catch (Exception var100) {
                     var10000 = var100;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  String var8;
                  label781: {
                     try {
                        if (FileUtilKt.isFileExists(var113.toString())) {
                           break label781;
                        }
                     } catch (Exception var99) {
                        var10000 = var99;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var97) {
                        var10000 = var97;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var96) {
                        var10000 = var96;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var95) {
                        var10000 = var95;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video_bg.mp3");
                     } catch (Exception var94) {
                        var10000 = var94;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        if (!FileUtilKt.isFileExists(var113.toString())) {
                           break label781;
                        }
                     } catch (Exception var98) {
                        var10000 = var98;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var93) {
                        var10000 = var93;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var92) {
                        var10000 = var92;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var91) {
                        var10000 = var91;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video_bg.mp3");
                     } catch (Exception var90) {
                        var10000 = var90;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var8 = var113.toString();
                     } catch (Exception var89) {
                        var10000 = var89;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var88) {
                        var10000 = var88;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var87) {
                        var10000 = var87;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var86) {
                        var10000 = var86;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video_bg_base.pcm");
                     } catch (Exception var85) {
                        var10000 = var85;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        audioMP32PCM(var8, var113.toString());
                     } catch (Exception var84) {
                        var10000 = var84;
                        var10001 = false;
                        break label779;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113 = new StringBuilder;
                  } catch (Exception var83) {
                     var10000 = var83;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.<init>();
                  } catch (Exception var82) {
                     var10000 = var82;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append(var0);
                  } catch (Exception var81) {
                     var10000 = var81;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append("video_base.pcm");
                  } catch (Exception var80) {
                     var10000 = var80;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  label782: {
                     try {
                        if (FileUtilKt.isFileExists(var113.toString())) {
                           break label782;
                        }
                     } catch (Exception var79) {
                        var10000 = var79;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var77) {
                        var10000 = var77;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var76) {
                        var10000 = var76;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var75) {
                        var10000 = var75;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video.mp3");
                     } catch (Exception var74) {
                        var10000 = var74;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        if (!FileUtilKt.isFileExists(var113.toString())) {
                           break label782;
                        }
                     } catch (Exception var78) {
                        var10000 = var78;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var73) {
                        var10000 = var73;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var72) {
                        var10000 = var72;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var71) {
                        var10000 = var71;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video.mp3");
                     } catch (Exception var70) {
                        var10000 = var70;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var8 = var113.toString();
                     } catch (Exception var69) {
                        var10000 = var69;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var68) {
                        var10000 = var68;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var67) {
                        var10000 = var67;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var66) {
                        var10000 = var66;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video_base.pcm");
                     } catch (Exception var65) {
                        var10000 = var65;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        audioMP32PCM(var8, var113.toString());
                     } catch (Exception var64) {
                        var10000 = var64;
                        var10001 = false;
                        break label779;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113 = new StringBuilder;
                  } catch (Exception var63) {
                     var10000 = var63;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.<init>();
                  } catch (Exception var62) {
                     var10000 = var62;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append(var0);
                  } catch (Exception var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var113.append("video_bg_base.pcm");
                  } catch (Exception var60) {
                     var10000 = var60;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  label783: {
                     try {
                        if (FileUtilKt.isFileExists(var113.toString())) {
                           break label783;
                        }
                     } catch (Exception var59) {
                        var10000 = var59;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     CoroutineContext var116;
                     try {
                        var116 = (CoroutineContext)Dispatchers.getMain();
                     } catch (Exception var58) {
                        var10000 = var58;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     Function2 var115;
                     try {
                        var115 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>() {
                           final OnTaskStatusListener $listener;
                           int label;

                           {
                              this.$listener = var1;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return (Continuation)(new <anonymous constructor>(this.$listener, var2));
                           }

                           public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                              return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                           }

                           public final Object invokeSuspend(Object var1) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label == 0) {
                                 ResultKt.throwOnFailure(var1);
                                 OnTaskStatusListener var2 = this.$listener;
                                 Unit var3;
                                 if (var2 != null) {
                                    var2.fail("video_bg_base.pcm not exit");
                                    var3 = Unit.INSTANCE;
                                 } else {
                                    var3 = null;
                                 }

                                 return var3;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        };
                     } catch (Exception var57) {
                        var10000 = var57;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var115.<init>(var1, (Continuation)null);
                     } catch (Exception var56) {
                        var10000 = var56;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var115 = (Function2)var115;
                     } catch (Exception var55) {
                        var10000 = var55;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        ((<undefinedtype>)var5).L$0 = var0;
                     } catch (Exception var54) {
                        var10000 = var54;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        ((<undefinedtype>)var5).L$1 = var1;
                     } catch (Exception var53) {
                        var10000 = var53;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        ((<undefinedtype>)var5).label = 1;
                     } catch (Exception var52) {
                        var10000 = var52;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     Object var107;
                     try {
                        var107 = BuildersKt.withContext(var116, var115, (Continuation)var5);
                     } catch (Exception var51) {
                        var10000 = var51;
                        var10001 = false;
                        break label779;
                     }

                     if (var107 == var6) {
                        return var6;
                     }
                     break label769;
                  }

                  var109 = var0;
                  var4 = var1;

                  StringBuilder var110;
                  try {
                     var110 = new StringBuilder;
                  } catch (Exception var49) {
                     var10000 = var49;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110.<init>();
                  } catch (Exception var48) {
                     var10000 = var48;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110.append(var0);
                  } catch (Exception var47) {
                     var10000 = var47;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110.append("video_bg_mix.pcm");
                  } catch (Exception var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  File var111;
                  StringBuilder var112;
                  label784: {
                     try {
                        if (FileUtilKt.isFileExists(var110.toString())) {
                           break label784;
                        }
                     } catch (Exception var45) {
                        var10000 = var45;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var111 = new File;
                     } catch (Exception var44) {
                        var10000 = var44;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112 = new StringBuilder;
                     } catch (Exception var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.<init>();
                     } catch (Exception var42) {
                        var10000 = var42;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.append(var0);
                     } catch (Exception var41) {
                        var10000 = var41;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.append("video_bg_base.pcm");
                     } catch (Exception var40) {
                        var10000 = var40;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var111.<init>(var112.toString());
                     } catch (Exception var39) {
                        var10000 = var39;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     File var117;
                     try {
                        var117 = new File;
                     } catch (Exception var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112 = new StringBuilder;
                     } catch (Exception var37) {
                        var10000 = var37;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.<init>();
                     } catch (Exception var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.append(var0);
                     } catch (Exception var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.append("video_bg_mix.pcm");
                     } catch (Exception var34) {
                        var10000 = var34;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var117.<init>(var112.toString());
                     } catch (Exception var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        FileUtilKt.fileCopy(var111, var117);
                     } catch (Exception var32) {
                        var10000 = var32;
                        var10001 = false;
                        break label779;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110 = new StringBuilder;
                  } catch (Exception var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110.<init>();
                  } catch (Exception var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110.append(var0);
                  } catch (Exception var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     var110.append("video_mix.pcm");
                  } catch (Exception var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  label785: {
                     try {
                        if (FileUtilKt.isFileExists(var110.toString())) {
                           break label785;
                        }
                     } catch (Exception var27) {
                        var10000 = var27;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var111 = new File;
                     } catch (Exception var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112 = new StringBuilder;
                     } catch (Exception var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.<init>();
                     } catch (Exception var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.append(var0);
                     } catch (Exception var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var112.append("video_base.pcm");
                     } catch (Exception var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var111.<init>(var112.toString());
                     } catch (Exception var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     File var114;
                     try {
                        var114 = new File;
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113 = new StringBuilder;
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.<init>();
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append(var0);
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var113.append("video_mix.pcm");
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        var114.<init>(var113.toString());
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label779;
                     }

                     var109 = var0;
                     var4 = var1;

                     try {
                        FileUtilKt.fileCopy(var111, var114);
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label779;
                     }
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     pcmFinishStatuses.put(var0, PCMFinishStatus.SUCCESS);
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     L.e("AudioUtils preparePcmFiles set SUCCESS");
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label779;
                  }

                  var109 = var0;
                  var4 = var1;

                  try {
                     return Unit.INSTANCE;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label779;
                  }
               }

               var109 = var0;
               var4 = var1;

               try {
                  L.e("AudioUtils preparePcmFiles PROCESSING return");
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label779;
               }

               var109 = var0;
               var4 = var1;

               try {
                  return Unit.INSTANCE;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            }
         }

         Exception var108 = var10000;
         var108.printStackTrace();
         var0 = var109;
         if (var4 != null) {
            var4.fail(var108.getMessage());
            var0 = var109;
         }
      }

      UIExtsKt.globalToast$default("pcm file error,please check", 0, 2, (Object)null);
      pcmFinishStatuses.put(var0, PCMFinishStatus.DEFAULT);
      L.e("AudioUtils preparePcmFiles set FAIL");
      return Unit.INSTANCE;
   }

   private static final void saveMixFailIndex(int var0, String var1, Boolean var2) {
      Exception var10000;
      label78: {
         File var4;
         String var6;
         boolean var10001;
         String var20;
         Gson var21;
         label74: {
            try {
               HashSet var3 = SetsKt.hashSetOf(new Integer[]{var0});
               var20 = JsonUtil.INSTANCE.toJson(var3);
               StringBuilder var5 = new StringBuilder();
               var5.append(var1);
               var5.append("mix_fail.json");
               var4 = new File(var5.toString());
               if (var4.exists()) {
                  var6 = FilesKt.readText$default(var4, (Charset)null, 1, (Object)null);
                  var21 = JsonUtil.INSTANCE.getMMapGson();
                  break label74;
               }
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label78;
            }

            try {
               FilesKt.writeText$default(var4, var20, (Charset)null, 2, (Object)null);
               return;
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label78;
            }
         }

         Object var16;
         if (var21 != null) {
            try {
               TypeToken var15 = new TypeToken<HashSet<Integer>>() {
               };
               var16 = var21.fromJson(var6, var15.getType());
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label78;
            }
         } else {
            var16 = null;
         }

         HashSet var18;
         try {
            var18 = (HashSet)var16;
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label78;
         }

         if (var18 != null) {
            label79: {
               label52: {
                  try {
                     if (Intrinsics.areEqual(var2, true)) {
                        var18.remove(var0);
                        break label52;
                     }
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label79;
                  }

                  try {
                     var18.add(var0);
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label79;
                  }
               }

               try {
                  FilesKt.writeText$default(var4, JsonUtil.INSTANCE.toJson(var18), (Charset)null, 2, (Object)null);
                  return;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }
         } else {
            try {
               FilesKt.writeText$default(var4, var20, (Charset)null, 2, (Object)null);
               return;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
            }
         }
      }

      Exception var17 = var10000;
      StringBuilder var19 = new StringBuilder();
      var19.append("Error handling file operations: ");
      var19.append(var17.getMessage());
      L.e(var19.toString());
   }

   // $FF: synthetic method
   static void saveMixFailIndex$default(int var0, String var1, Boolean var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = false;
      }

      saveMixFailIndex(var0, var1, var2);
   }

   private static final String volumeUp(String var0, String var1) {
      if (!FileUtilKt.isFileExists(var0)) {
         return null;
      } else {
         FFmpegCmd.Companion.getInstance().execute(FFmpegCmd.Companion.volumeUp(var0, "5", var1));
         return var1;
      }
   }
}
