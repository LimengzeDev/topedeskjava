package com.opensource.svgaplayer.entities;

import android.graphics.Matrix;
import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.Layout;
import com.opensource.svgaplayer.proto.ShapeEntity;
import com.opensource.svgaplayer.proto.Transform;
import com.opensource.svgaplayer.utils.SVGARect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"},
   d2 = {"Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/opensource/svgaplayer/proto/FrameEntity;", "(Lcom/opensource/svgaplayer/proto/FrameEntity;)V", "alpha", "", "getAlpha", "()D", "setAlpha", "(D)V", "layout", "Lcom/opensource/svgaplayer/utils/SVGARect;", "getLayout", "()Lcom/opensource/svgaplayer/utils/SVGARect;", "setLayout", "(Lcom/opensource/svgaplayer/utils/SVGARect;)V", "maskPath", "Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "getMaskPath", "()Lcom/opensource/svgaplayer/entities/SVGAPathEntity;", "setMaskPath", "(Lcom/opensource/svgaplayer/entities/SVGAPathEntity;)V", "shapes", "", "Lcom/opensource/svgaplayer/entities/SVGAVideoShapeEntity;", "getShapes", "()Ljava/util/List;", "setShapes", "(Ljava/util/List;)V", "transform", "Landroid/graphics/Matrix;", "getTransform", "()Landroid/graphics/Matrix;", "setTransform", "(Landroid/graphics/Matrix;)V", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAVideoSpriteFrameEntity {
   private double alpha;
   private SVGARect layout;
   private SVGAPathEntity maskPath;
   private List<SVGAVideoShapeEntity> shapes;
   private Matrix transform;

   public SVGAVideoSpriteFrameEntity(FrameEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      super();
      this.layout = new SVGARect(0.0, 0.0, 0.0, 0.0);
      this.transform = new Matrix();
      this.shapes = CollectionsKt.emptyList();
      Float var15 = var1.alpha;
      float var8;
      if (var15 != null) {
         var8 = var15;
      } else {
         var8 = 0.0F;
      }

      this.alpha = (double)var8;
      Layout var19 = var1.layout;
      Float var16;
      if (var19 != null) {
         var16 = var19.x;
         if (var16 != null) {
            var8 = var16;
         } else {
            var8 = 0.0F;
         }

         double var2 = (double)var8;
         var16 = var19.y;
         if (var16 != null) {
            var8 = var16;
         } else {
            var8 = 0.0F;
         }

         double var4 = (double)var8;
         var16 = var19.width;
         if (var16 != null) {
            var8 = var16;
         } else {
            var8 = 0.0F;
         }

         double var6 = (double)var8;
         var15 = var19.height;
         if (var15 != null) {
            var8 = var15;
         } else {
            var8 = 0.0F;
         }

         this.layout = new SVGARect(var2, var4, var6, (double)var8);
      }

      Transform var20 = var1.transform;
      boolean var14 = true;
      if (var20 != null) {
         var16 = var20.a;
         if (var16 == null) {
            var8 = 1.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var16, "it.a ?: 1.0f");
            var8 = var16;
         }

         var16 = var20.b;
         float var9;
         if (var16 == null) {
            var9 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var16, "it.b ?: 0.0f");
            var9 = var16;
         }

         var16 = var20.c;
         float var10;
         if (var16 == null) {
            var10 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var16, "it.c ?: 0.0f");
            var10 = var16;
         }

         var16 = var20.d;
         float var11;
         if (var16 == null) {
            var11 = 1.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var16, "it.d ?: 1.0f");
            var11 = var16;
         }

         var16 = var20.tx;
         float var12;
         if (var16 == null) {
            var12 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var16, "it.tx ?: 0.0f");
            var12 = var16;
         }

         var15 = var20.ty;
         float var13;
         if (var15 == null) {
            var13 = 0.0F;
         } else {
            Intrinsics.checkNotNullExpressionValue(var15, "it.ty ?: 0.0f");
            var13 = var15;
         }

         this.transform.setValues(new float[]{var8, var10, var12, var9, var11, var13, 0.0F, 0.0F, 1.0F});
      }

      String var21 = var1.clipPath;
      if (var21 != null) {
         if (((CharSequence)var21).length() <= 0) {
            var14 = false;
         }

         if (!var14) {
            var21 = null;
         }

         if (var21 != null) {
            this.maskPath = new SVGAPathEntity(var21);
         }
      }

      List var17 = var1.shapes;
      Intrinsics.checkNotNullExpressionValue(var17, "obj.shapes");
      Iterable var22 = (Iterable)var17;
      Collection var18 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var22, 10)));
      Iterator var23 = var22.iterator();

      while(var23.hasNext()) {
         ShapeEntity var24 = (ShapeEntity)var23.next();
         Intrinsics.checkNotNullExpressionValue(var24, "it");
         var18.add(new SVGAVideoShapeEntity(var24));
      }

      this.shapes = (List)var18;
   }

   public SVGAVideoSpriteFrameEntity(JSONObject var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      super();
      this.layout = new SVGARect(0.0, 0.0, 0.0, 0.0);
      this.transform = new Matrix();
      this.shapes = CollectionsKt.emptyList();
      this.alpha = var1.optDouble("alpha", 0.0);
      JSONObject var22 = var1.optJSONObject("layout");
      if (var22 != null) {
         this.layout = new SVGARect(var22.optDouble("x", 0.0), var22.optDouble("y", 0.0), var22.optDouble("width", 0.0), var22.optDouble("height", 0.0));
      }

      var22 = var1.optJSONObject("transform");
      if (var22 != null) {
         double var2 = var22.optDouble("a", 1.0);
         double var6 = var22.optDouble("b", 0.0);
         double var12 = var22.optDouble("c", 0.0);
         double var10 = var22.optDouble("d", 1.0);
         double var8 = var22.optDouble("tx", 0.0);
         double var4 = var22.optDouble("ty", 0.0);
         float var15 = (float)var2;
         float var18 = (float)var12;
         float var19 = (float)var8;
         float var16 = (float)var6;
         float var14 = (float)var10;
         float var17 = (float)var4;
         this.transform.setValues(new float[]{var15, var18, var19, var16, var14, var17, 0.0F, 0.0F, 1.0F});
      }

      boolean var20 = true;
      String var25 = var1.optString("clipPath");
      if (var25 != null) {
         if (((CharSequence)var25).length() <= 0) {
            var20 = false;
         }

         if (var20) {
            this.maskPath = new SVGAPathEntity(var25);
         }
      }

      JSONArray var26 = var1.optJSONArray("shapes");
      if (var26 != null) {
         List var23 = (List)(new ArrayList());
         int var21 = var26.length();

         for(int var24 = 0; var24 < var21; ++var24) {
            var22 = var26.optJSONObject(var24);
            if (var22 != null) {
               Intrinsics.checkNotNullExpressionValue(var22, "optJSONObject(i)");
               var23.add(new SVGAVideoShapeEntity(var22));
            }
         }

         this.shapes = CollectionsKt.toList((Iterable)var23);
      }

   }

   public final double getAlpha() {
      return this.alpha;
   }

   public final SVGARect getLayout() {
      return this.layout;
   }

   public final SVGAPathEntity getMaskPath() {
      return this.maskPath;
   }

   public final List<SVGAVideoShapeEntity> getShapes() {
      return this.shapes;
   }

   public final Matrix getTransform() {
      return this.transform;
   }

   public final void setAlpha(double var1) {
      this.alpha = var1;
   }

   public final void setLayout(SVGARect var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.layout = var1;
   }

   public final void setMaskPath(SVGAPathEntity var1) {
      this.maskPath = var1;
   }

   public final void setShapes(List<SVGAVideoShapeEntity> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.shapes = var1;
   }

   public final void setTransform(Matrix var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.transform = var1;
   }
}
