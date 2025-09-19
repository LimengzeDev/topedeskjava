package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.Marker;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class LottieComposition {
   private Rect bounds;
   private SparseArrayCompat<FontCharacter> characters;
   private float endFrame;
   private Map<String, Font> fonts;
   private float frameRate;
   private boolean hasDashPattern;
   private Map<String, LottieImageAsset> images;
   private LongSparseArray<Layer> layerMap;
   private List<Layer> layers;
   private List<Marker> markers;
   private int maskAndMatteCount = 0;
   private final PerformanceTracker performanceTracker = new PerformanceTracker();
   private Map<String, List<Layer>> precomps;
   private float startFrame;
   private final HashSet<String> warnings = new HashSet();

   public void addWarning(String var1) {
      Logger.warning(var1);
      this.warnings.add(var1);
   }

   public Rect getBounds() {
      return this.bounds;
   }

   public SparseArrayCompat<FontCharacter> getCharacters() {
      return this.characters;
   }

   public float getDuration() {
      return (float)((long)(this.getDurationFrames() / this.frameRate * 1000.0F));
   }

   public float getDurationFrames() {
      return this.endFrame - this.startFrame;
   }

   public float getEndFrame() {
      return this.endFrame;
   }

   public Map<String, Font> getFonts() {
      return this.fonts;
   }

   public float getFrameForProgress(float var1) {
      return MiscUtils.lerp(this.startFrame, this.endFrame, var1);
   }

   public float getFrameRate() {
      return this.frameRate;
   }

   public Map<String, LottieImageAsset> getImages() {
      return this.images;
   }

   public List<Layer> getLayers() {
      return this.layers;
   }

   public Marker getMarker(String var1) {
      int var3 = this.markers.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         Marker var4 = (Marker)this.markers.get(var2);
         if (var4.matchesName(var1)) {
            return var4;
         }
      }

      return null;
   }

   public List<Marker> getMarkers() {
      return this.markers;
   }

   public int getMaskAndMatteCount() {
      return this.maskAndMatteCount;
   }

   public PerformanceTracker getPerformanceTracker() {
      return this.performanceTracker;
   }

   public List<Layer> getPrecomps(String var1) {
      return (List)this.precomps.get(var1);
   }

   public float getProgressForFrame(float var1) {
      float var2 = this.startFrame;
      return (var1 - var2) / (this.endFrame - var2);
   }

   public float getStartFrame() {
      return this.startFrame;
   }

   public ArrayList<String> getWarnings() {
      HashSet var1 = this.warnings;
      return new ArrayList(Arrays.asList((String[])var1.toArray(new String[var1.size()])));
   }

   public boolean hasDashPattern() {
      return this.hasDashPattern;
   }

   public boolean hasImages() {
      return this.images.isEmpty() ^ true;
   }

   public void incrementMatteOrMaskCount(int var1) {
      this.maskAndMatteCount += var1;
   }

   public void init(Rect var1, float var2, float var3, float var4, List<Layer> var5, LongSparseArray<Layer> var6, Map<String, List<Layer>> var7, Map<String, LottieImageAsset> var8, SparseArrayCompat<FontCharacter> var9, Map<String, Font> var10, List<Marker> var11) {
      this.bounds = var1;
      this.startFrame = var2;
      this.endFrame = var3;
      this.frameRate = var4;
      this.layers = var5;
      this.layerMap = var6;
      this.precomps = var7;
      this.images = var8;
      this.characters = var9;
      this.fonts = var10;
      this.markers = var11;
   }

   public Layer layerModelForId(long var1) {
      return (Layer)this.layerMap.get(var1);
   }

   public void setHasDashPattern(boolean var1) {
      this.hasDashPattern = var1;
   }

   public void setPerformanceTrackingEnabled(boolean var1) {
      this.performanceTracker.setEnabled(var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("LottieComposition:\n");
      Iterator var2 = this.layers.iterator();

      while(var2.hasNext()) {
         var1.append(((Layer)var2.next()).toString("\t"));
      }

      return var1.toString();
   }

   @Deprecated
   public static class Factory {
      private Factory() {
      }

      @Deprecated
      public static Cancellable fromAssetFileName(Context var0, String var1, OnCompositionLoadedListener var2) {
         ListenerAdapter var3 = new ListenerAdapter(var2);
         LottieCompositionFactory.fromAsset(var0, var1).addListener(var3);
         return var3;
      }

      @Deprecated
      public static LottieComposition fromFileSync(Context var0, String var1) {
         return (LottieComposition)LottieCompositionFactory.fromAssetSync(var0, var1).getValue();
      }

      @Deprecated
      public static Cancellable fromInputStream(InputStream var0, OnCompositionLoadedListener var1) {
         ListenerAdapter var2 = new ListenerAdapter(var1);
         LottieCompositionFactory.fromJsonInputStream(var0, (String)null).addListener(var2);
         return var2;
      }

      @Deprecated
      public static LottieComposition fromInputStreamSync(InputStream var0) {
         return (LottieComposition)LottieCompositionFactory.fromJsonInputStreamSync(var0, (String)null).getValue();
      }

      @Deprecated
      public static LottieComposition fromInputStreamSync(InputStream var0, boolean var1) {
         if (var1) {
            Logger.warning("Lottie now auto-closes input stream!");
         }

         return (LottieComposition)LottieCompositionFactory.fromJsonInputStreamSync(var0, (String)null).getValue();
      }

      @Deprecated
      public static Cancellable fromJsonReader(JsonReader var0, OnCompositionLoadedListener var1) {
         ListenerAdapter var2 = new ListenerAdapter(var1);
         LottieCompositionFactory.fromJsonReader(var0, (String)null).addListener(var2);
         return var2;
      }

      @Deprecated
      public static Cancellable fromJsonString(String var0, OnCompositionLoadedListener var1) {
         ListenerAdapter var2 = new ListenerAdapter(var1);
         LottieCompositionFactory.fromJsonString(var0, (String)null).addListener(var2);
         return var2;
      }

      @Deprecated
      public static LottieComposition fromJsonSync(Resources var0, JSONObject var1) {
         return (LottieComposition)LottieCompositionFactory.fromJsonSync(var1, (String)null).getValue();
      }

      @Deprecated
      public static LottieComposition fromJsonSync(JsonReader var0) {
         return (LottieComposition)LottieCompositionFactory.fromJsonReaderSync(var0, (String)null).getValue();
      }

      @Deprecated
      public static LottieComposition fromJsonSync(String var0) {
         return (LottieComposition)LottieCompositionFactory.fromJsonStringSync(var0, (String)null).getValue();
      }

      @Deprecated
      public static Cancellable fromRawFile(Context var0, int var1, OnCompositionLoadedListener var2) {
         ListenerAdapter var3 = new ListenerAdapter(var2);
         LottieCompositionFactory.fromRawRes(var0, var1).addListener(var3);
         return var3;
      }

      private static final class ListenerAdapter implements LottieListener<LottieComposition>, Cancellable {
         private boolean cancelled;
         private final OnCompositionLoadedListener listener;

         private ListenerAdapter(OnCompositionLoadedListener var1) {
            this.cancelled = false;
            this.listener = var1;
         }

         // $FF: synthetic method
         ListenerAdapter(OnCompositionLoadedListener var1, Object var2) {
            this(var1);
         }

         public void cancel() {
            this.cancelled = true;
         }

         public void onResult(LottieComposition var1) {
            if (!this.cancelled) {
               this.listener.onCompositionLoaded(var1);
            }
         }
      }
   }
}
