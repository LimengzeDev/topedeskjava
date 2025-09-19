package com.opensource.svgaplayer;

import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build.VERSION;
import com.opensource.svgaplayer.bitmap.SVGABitmapByteArrayDecoder;
import com.opensource.svgaplayer.bitmap.SVGABitmapFileDecoder;
import com.opensource.svgaplayer.entities.SVGAAudioEntity;
import com.opensource.svgaplayer.entities.SVGAVideoSpriteEntity;
import com.opensource.svgaplayer.proto.AudioEntity;
import com.opensource.svgaplayer.proto.MovieEntity;
import com.opensource.svgaplayer.proto.MovieParams;
import com.opensource.svgaplayer.proto.SpriteEntity;
import com.opensource.svgaplayer.utils.SVGARect;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okio.ByteString;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nB\u0017\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\rB'\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\u000eJ\u0006\u0010@\u001a\u00020AJ\u001a\u0010B\u001a\u0004\u0018\u00010%2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020$H\u0002J\u0012\u0010B\u001a\u0004\u0018\u00010%2\u0006\u0010E\u001a\u00020$H\u0002J$\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020H2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050#H\u0002J\u0018\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\u00052\u0006\u0010L\u001a\u00020DH\u0002J\u001c\u0010M\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00050#2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001c\u0010N\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020D0#2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010O\u001a\u00020$2\u0006\u0010P\u001a\u00020$2\u0006\u0010Q\u001a\u00020$H\u0002J\u0018\u0010R\u001a\n S*\u0004\u0018\u000103032\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010T\u001a\u00020A2\u0006\u0010U\u001a\u00020\fH\u0002J\u0010\u0010T\u001a\u00020A2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001b\u0010V\u001a\u00020A2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020A0XH\u0000¢\u0006\u0002\bYJ\u0010\u0010Z\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010Z\u001a\u00020A2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u001e\u0010[\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020A0XH\u0002J\u0010\u0010]\u001a\u00020A2\u0006\u0010^\u001a\u00020\u0003H\u0002J\u0010\u0010_\u001a\u00020A2\u0006\u0010`\u001a\u00020aH\u0002J\u001e\u0010b\u001a\u00020A2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020A0XH\u0002R\u001e\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0012R&\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010-\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R \u00108\u001a\b\u0012\u0004\u0012\u0002090\u001aX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR\u001e\u0010=\u001a\u00020<2\u0006\u0010\u000f\u001a\u00020<@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?¨\u0006c"},
   d2 = {"Lcom/opensource/svgaplayer/SVGAVideoEntity;", "", "json", "Lorg/json/JSONObject;", "cacheDir", "Ljava/io/File;", "(Lorg/json/JSONObject;Ljava/io/File;)V", "frameWidth", "", "frameHeight", "(Lorg/json/JSONObject;Ljava/io/File;II)V", "entity", "Lcom/opensource/svgaplayer/proto/MovieEntity;", "(Lcom/opensource/svgaplayer/proto/MovieEntity;Ljava/io/File;)V", "(Lcom/opensource/svgaplayer/proto/MovieEntity;Ljava/io/File;II)V", "<set-?>", "FPS", "getFPS", "()I", "antiAlias", "", "getAntiAlias", "()Z", "setAntiAlias", "(Z)V", "audioList", "", "Lcom/opensource/svgaplayer/entities/SVGAAudioEntity;", "getAudioList$view_release", "()Ljava/util/List;", "setAudioList$view_release", "(Ljava/util/List;)V", "frames", "getFrames", "imageMap", "Ljava/util/HashMap;", "", "Landroid/graphics/Bitmap;", "getImageMap$view_release", "()Ljava/util/HashMap;", "setImageMap$view_release", "(Ljava/util/HashMap;)V", "mCacheDir", "mFrameHeight", "mFrameWidth", "movieItem", "getMovieItem", "()Lcom/opensource/svgaplayer/proto/MovieEntity;", "setMovieItem", "(Lcom/opensource/svgaplayer/proto/MovieEntity;)V", "soundPool", "Landroid/media/SoundPool;", "getSoundPool$view_release", "()Landroid/media/SoundPool;", "setSoundPool$view_release", "(Landroid/media/SoundPool;)V", "spriteList", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteEntity;", "getSpriteList$view_release", "setSpriteList$view_release", "Lcom/opensource/svgaplayer/utils/SVGARect;", "videoSize", "getVideoSize", "()Lcom/opensource/svgaplayer/utils/SVGARect;", "clear", "", "createBitmap", "byteArray", "", "filePath", "createSvgaAudioEntity", "audio", "Lcom/opensource/svgaplayer/proto/AudioEntity;", "audiosFileMap", "generateAudioFile", "audioCache", "value", "generateAudioFileMap", "generateAudioMap", "generateBitmapFilePath", "imgName", "imgKey", "generateSoundPool", "kotlin.jvm.PlatformType", "parserImages", "obj", "prepare", "callback", "Lkotlin/Function0;", "prepare$view_release", "resetSprites", "setupAudios", "completionBlock", "setupByJson", "movieObject", "setupByMovie", "movieParams", "Lcom/opensource/svgaplayer/proto/MovieParams;", "setupSoundPool", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAVideoEntity {
   private int FPS;
   private boolean antiAlias;
   private List<SVGAAudioEntity> audioList;
   private int frames;
   private HashMap<String, Bitmap> imageMap;
   private File mCacheDir;
   private int mFrameHeight;
   private int mFrameWidth;
   private MovieEntity movieItem;
   private SoundPool soundPool;
   private List<SVGAVideoSpriteEntity> spriteList;
   private SVGARect videoSize;

   // $FF: synthetic method
   public static void $r8$lambda$4E2qgg3kKM0kcnC09mrFVS8mcKI(Ref.IntRef var0, MovieEntity var1, Function0 var2, SoundPool var3, int var4, int var5) {
      setupSoundPool$lambda-13(var0, var1, var2, var3, var4, var5);
   }

   public SVGAVideoEntity(MovieEntity var1, File var2) {
      Intrinsics.checkNotNullParameter(var1, "entity");
      Intrinsics.checkNotNullParameter(var2, "cacheDir");
      this((MovieEntity)var1, var2, 0, 0);
   }

   public SVGAVideoEntity(MovieEntity var1, File var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "entity");
      Intrinsics.checkNotNullParameter(var2, "cacheDir");
      super();
      this.antiAlias = true;
      this.videoSize = new SVGARect(0.0, 0.0, 0.0, 0.0);
      this.FPS = 15;
      this.spriteList = CollectionsKt.emptyList();
      this.audioList = CollectionsKt.emptyList();
      this.imageMap = new HashMap();
      this.mFrameWidth = var3;
      this.mFrameHeight = var4;
      this.mCacheDir = var2;
      this.movieItem = var1;
      MovieParams var7 = var1.params;
      if (var7 != null) {
         this.setupByMovie(var7);
      }

      try {
         this.parserImages(var1);
      } catch (Exception var5) {
         var5.printStackTrace();
      } catch (OutOfMemoryError var6) {
         var6.printStackTrace();
      }

      this.resetSprites(var1);
   }

   public SVGAVideoEntity(JSONObject var1, File var2) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "cacheDir");
      this((JSONObject)var1, var2, 0, 0);
   }

   public SVGAVideoEntity(JSONObject var1, File var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "json");
      Intrinsics.checkNotNullParameter(var2, "cacheDir");
      super();
      this.antiAlias = true;
      this.videoSize = new SVGARect(0.0, 0.0, 0.0, 0.0);
      this.FPS = 15;
      this.spriteList = CollectionsKt.emptyList();
      this.audioList = CollectionsKt.emptyList();
      this.imageMap = new HashMap();
      this.mFrameWidth = var3;
      this.mFrameHeight = var4;
      this.mCacheDir = var2;
      JSONObject var7 = var1.optJSONObject("movie");
      if (var7 != null) {
         this.setupByJson(var7);

         try {
            this.parserImages(var1);
         } catch (Exception var5) {
            var5.printStackTrace();
         } catch (OutOfMemoryError var6) {
            var6.printStackTrace();
         }

         this.resetSprites(var1);
      }
   }

   private final Bitmap createBitmap(String var1) {
      return SVGABitmapFileDecoder.INSTANCE.decodeBitmapFrom(var1, this.mFrameWidth, this.mFrameHeight);
   }

   private final Bitmap createBitmap(byte[] var1, String var2) {
      Bitmap var3 = SVGABitmapByteArrayDecoder.INSTANCE.decodeBitmapFrom(var1, this.mFrameWidth, this.mFrameHeight);
      Bitmap var4 = var3;
      if (var3 == null) {
         var4 = this.createBitmap(var2);
      }

      return var4;
   }

   private final SVGAAudioEntity createSvgaAudioEntity(AudioEntity param1, HashMap<String, File> param2) {
      // $FF: Couldn't be decompiled
   }

   private final File generateAudioFile(File var1, byte[] var2) {
      var1.createNewFile();
      (new FileOutputStream(var1)).write(var2);
      return var1;
   }

   private final HashMap<String, File> generateAudioFileMap(MovieEntity var1) {
      HashMap var9 = this.generateAudioMap(var1);
      HashMap var4 = new HashMap();
      Map var10 = (Map)var9;
      File var2;
      Object var6;
      Map var7;
      if (var10.size() > 0) {
         for(Iterator var5 = var10.entrySet().iterator(); var5.hasNext(); var7.put(var6, var2)) {
            Map.Entry var8 = (Map.Entry)var5.next();
            File var3 = SVGACache.INSTANCE.buildAudioFile((String)var8.getKey());
            var7 = (Map)var4;
            var6 = var8.getKey();
            File var11;
            if (var3.exists()) {
               var11 = var3;
            } else {
               var11 = null;
            }

            var2 = var11;
            if (var11 == null) {
               var2 = this.generateAudioFile(var3, (byte[])var8.getValue());
            }
         }
      }

      return var4;
   }

   private final HashMap<String, byte[]> generateAudioMap(MovieEntity var1) {
      HashMap var2 = new HashMap();
      Map var6 = var1.images;
      if (var6 != null) {
         Set var7 = var6.entrySet();
         if (var7 != null) {
            Iterator var3 = ((Iterable)var7).iterator();

            while(var3.hasNext()) {
               Map.Entry var4 = (Map.Entry)var3.next();
               String var8 = (String)var4.getKey();
               byte[] var9 = ((ByteString)var4.getValue()).toByteArray();
               if (var9.length >= 4) {
                  List var5 = ArraysKt.slice(var9, new IntRange(0, 3));
                  if (((Number)var5.get(0)).byteValue() == 73 && ((Number)var5.get(1)).byteValue() == 68 && ((Number)var5.get(2)).byteValue() == 51) {
                     Map var10 = (Map)var2;
                     Intrinsics.checkNotNullExpressionValue(var8, "imageKey");
                     var10.put(var8, var9);
                  }
               }
            }
         }
      }

      return var2;
   }

   private final String generateBitmapFilePath(String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.mCacheDir.getAbsolutePath());
      var3.append('/');
      var3.append(var1);
      var1 = var3.toString();
      var3 = new StringBuilder();
      var3.append(var1);
      var3.append(".png");
      String var5 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(this.mCacheDir.getAbsolutePath());
      var4.append('/');
      var4.append(var2);
      var4.append(".png");
      var2 = var4.toString();
      if (!(new File(var1)).exists()) {
         if ((new File(var5)).exists()) {
            var1 = var5;
         } else if ((new File(var2)).exists()) {
            var1 = var2;
         } else {
            var1 = "";
         }
      }

      return var1;
   }

   private final SoundPool generateSoundPool(MovieEntity var1) {
      List var3;
      SoundPool var4;
      if (VERSION.SDK_INT >= 21) {
         AudioAttributes var2 = (new AudioAttributes.Builder()).setUsage(1).build();
         SoundPool.Builder var5 = (new SoundPool.Builder()).setAudioAttributes(var2);
         var3 = var1.audios;
         Intrinsics.checkNotNullExpressionValue(var3, "entity.audios");
         var4 = var5.setMaxStreams(RangesKt.coerceAtMost(12, ((Collection)var3).size())).build();
      } else {
         var3 = var1.audios;
         Intrinsics.checkNotNullExpressionValue(var3, "entity.audios");
         var4 = new SoundPool(RangesKt.coerceAtMost(12, ((Collection)var3).size()), 3, 0);
      }

      return var4;
   }

   private final void parserImages(MovieEntity var1) {
      Map var6 = var1.images;
      if (var6 != null) {
         Set var7 = var6.entrySet();
         if (var7 != null) {
            Iterator var8 = ((Iterable)var7).iterator();

            while(true) {
               Map.Entry var2;
               byte[] var3;
               List var4;
               do {
                  do {
                     if (!var8.hasNext()) {
                        return;
                     }

                     var2 = (Map.Entry)var8.next();
                     var3 = ((ByteString)var2.getValue()).toByteArray();
                  } while(var3.length < 4);

                  var4 = ArraysKt.slice(var3, new IntRange(0, 3));
               } while(((Number)var4.get(0)).byteValue() == 73 && ((Number)var4.get(1)).byteValue() == 68 && ((Number)var4.get(2)).byteValue() == 51);

               String var11 = ((ByteString)var2.getValue()).utf8();
               Object var5 = var2.getKey();
               Intrinsics.checkNotNullExpressionValue(var5, "entry.key");
               Bitmap var10 = this.createBitmap(var3, this.generateBitmapFilePath(var11, (String)var5));
               if (var10 != null) {
                  Map var12 = (Map)this.imageMap;
                  Object var9 = var2.getKey();
                  Intrinsics.checkNotNullExpressionValue(var9, "entry.key");
                  var12.put(var9, var10);
               }
            }
         }
      }

   }

   private final void parserImages(JSONObject var1) {
      JSONObject var3 = var1.optJSONObject("images");
      if (var3 != null) {
         Iterator var6 = var3.keys();
         Intrinsics.checkNotNullExpressionValue(var6, "imgJson.keys()");

         while(var6.hasNext()) {
            String var5 = (String)var6.next();
            String var4 = var3.get(var5).toString();
            Intrinsics.checkNotNullExpressionValue(var5, "imgKey");
            var4 = this.generateBitmapFilePath(var4, var5);
            boolean var2;
            if (((CharSequence)var4).length() == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               return;
            }

            var5 = StringsKt.replace$default(var5, ".matte", "", false, 4, (Object)null);
            Bitmap var7 = this.createBitmap(var4);
            if (var7 != null) {
               ((Map)this.imageMap).put(var5, var7);
            }
         }

      }
   }

   private final void resetSprites(MovieEntity var1) {
      List var4 = var1.sprites;
      if (var4 != null) {
         Iterable var2 = (Iterable)var4;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            SpriteEntity var6 = (SpriteEntity)var3.next();
            Intrinsics.checkNotNullExpressionValue(var6, "it");
            var5.add(new SVGAVideoSpriteEntity(var6));
         }

         var4 = (List)var5;
      } else {
         var4 = CollectionsKt.emptyList();
      }

      this.spriteList = var4;
   }

   private final void resetSprites(JSONObject var1) {
      List var4 = (List)(new ArrayList());
      JSONArray var6 = var1.optJSONArray("sprites");
      if (var6 != null) {
         int var2 = 0;

         for(int var3 = var6.length(); var2 < var3; ++var2) {
            JSONObject var5 = var6.optJSONObject(var2);
            if (var5 != null) {
               Intrinsics.checkNotNullExpressionValue(var5, "optJSONObject(i)");
               var4.add(new SVGAVideoSpriteEntity(var5));
            }
         }
      }

      this.spriteList = CollectionsKt.toList((Iterable)var4);
   }

   private final void setupAudios(MovieEntity var1, Function0<Unit> var2) {
      if (var1.audios != null && !var1.audios.isEmpty()) {
         this.setupSoundPool(var1, var2);
         HashMap var7 = this.generateAudioFileMap(var1);
         List var5 = var1.audios;
         Intrinsics.checkNotNullExpressionValue(var5, "entity.audios");
         Iterable var3 = (Iterable)var5;
         Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var8 = var3.iterator();

         while(var8.hasNext()) {
            AudioEntity var4 = (AudioEntity)var8.next();
            Intrinsics.checkNotNullExpressionValue(var4, "audio");
            var6.add(this.createSvgaAudioEntity(var4, var7));
         }

         this.audioList = (List)var6;
      } else {
         var2.invoke();
      }
   }

   private final void setupByJson(JSONObject var1) {
      JSONObject var2 = var1.optJSONObject("viewBox");
      if (var2 != null) {
         this.videoSize = new SVGARect(0.0, 0.0, var2.optDouble("width", 0.0), var2.optDouble("height", 0.0));
      }

      this.FPS = var1.optInt("fps", 20);
      this.frames = var1.optInt("frames", 0);
   }

   private final void setupByMovie(MovieParams var1) {
      Float var7 = var1.viewBoxWidth;
      float var5 = 0.0F;
      float var4;
      if (var7 != null) {
         var4 = var7;
      } else {
         var4 = 0.0F;
      }

      double var2 = (double)var4;
      var7 = var1.viewBoxHeight;
      var4 = var5;
      if (var7 != null) {
         var4 = var7;
      }

      this.videoSize = new SVGARect(0.0, 0.0, var2, (double)var4);
      Integer var9 = var1.fps;
      int var6;
      if (var9 == null) {
         var6 = 20;
      } else {
         var6 = var9;
      }

      this.FPS = var6;
      Integer var8 = var1.frames;
      if (var8 == null) {
         var6 = 0;
      } else {
         var6 = var8;
      }

      this.frames = var6;
   }

   private final void setupSoundPool(MovieEntity var1, Function0<Unit> var2) {
      Ref.IntRef var3 = new Ref.IntRef();
      SoundPool var4 = this.generateSoundPool(var1);
      this.soundPool = var4;
      if (var4 != null) {
         var4.setOnLoadCompleteListener(new SVGAVideoEntity$$ExternalSyntheticLambda0(var3, var1, var2));
      }

   }

   private static final void setupSoundPool$lambda_13/* $FF was: setupSoundPool$lambda-13*/(Ref.IntRef var0, MovieEntity var1, Function0 var2, SoundPool var3, int var4, int var5) {
      Intrinsics.checkNotNullParameter(var0, "$soundLoaded");
      Intrinsics.checkNotNullParameter(var1, "$entity");
      Intrinsics.checkNotNullParameter(var2, "$completionBlock");
      ++var0.element;
      var4 = var0.element;
      List var6 = var1.audios;
      Intrinsics.checkNotNullExpressionValue(var6, "entity.audios");
      if (var4 >= ((Collection)var6).size()) {
         var2.invoke();
      }

   }

   public final void clear() {
      SoundPool var1 = this.soundPool;
      if (var1 != null) {
         var1.release();
      }

      this.soundPool = null;
      this.audioList = CollectionsKt.emptyList();
      this.spriteList = CollectionsKt.emptyList();
      this.imageMap.clear();
   }

   public final boolean getAntiAlias() {
      return this.antiAlias;
   }

   public final List<SVGAAudioEntity> getAudioList$view_release() {
      return this.audioList;
   }

   public final int getFPS() {
      return this.FPS;
   }

   public final int getFrames() {
      return this.frames;
   }

   public final HashMap<String, Bitmap> getImageMap$view_release() {
      return this.imageMap;
   }

   public final MovieEntity getMovieItem() {
      return this.movieItem;
   }

   public final SoundPool getSoundPool$view_release() {
      return this.soundPool;
   }

   public final List<SVGAVideoSpriteEntity> getSpriteList$view_release() {
      return this.spriteList;
   }

   public final SVGARect getVideoSize() {
      return this.videoSize;
   }

   public final void prepare$view_release(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "callback");
      MovieEntity var2 = this.movieItem;
      if (var2 == null) {
         var1.invoke();
      } else {
         Intrinsics.checkNotNull(var2);
         this.setupAudios(var2, (Function0)(new Function0<Unit>(var1) {
            final Function0<Unit> $callback;

            {
               this.$callback = var1;
            }

            public final void invoke() {
               this.$callback.invoke();
            }
         }));
      }

   }

   public final void setAntiAlias(boolean var1) {
      this.antiAlias = var1;
   }

   public final void setAudioList$view_release(List<SVGAAudioEntity> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.audioList = var1;
   }

   public final void setImageMap$view_release(HashMap<String, Bitmap> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.imageMap = var1;
   }

   public final void setMovieItem(MovieEntity var1) {
      this.movieItem = var1;
   }

   public final void setSoundPool$view_release(SoundPool var1) {
      this.soundPool = var1;
   }

   public final void setSpriteList$view_release(List<SVGAVideoSpriteEntity> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.spriteList = var1;
   }
}
