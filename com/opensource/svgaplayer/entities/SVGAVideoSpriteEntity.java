package com.opensource.svgaplayer.entities;

import com.opensource.svgaplayer.proto.FrameEntity;
import com.opensource.svgaplayer.proto.SpriteEntity;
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
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u0012"},
   d2 = {"Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteEntity;", "", "obj", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "Lcom/opensource/svgaplayer/proto/SpriteEntity;", "(Lcom/opensource/svgaplayer/proto/SpriteEntity;)V", "frames", "", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "getFrames", "()Ljava/util/List;", "imageKey", "", "getImageKey", "()Ljava/lang/String;", "matteKey", "getMatteKey", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGAVideoSpriteEntity {
   private final List<SVGAVideoSpriteFrameEntity> frames;
   private final String imageKey;
   private final String matteKey;

   public SVGAVideoSpriteEntity(SpriteEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      super();
      this.imageKey = var1.imageKey;
      this.matteKey = var1.matteKey;
      List var5 = var1.frames;
      if (var5 != null) {
         Iterable var6 = (Iterable)var5;
         Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
         Iterator var4 = var6.iterator();

         SVGAVideoSpriteFrameEntity var8;
         for(SVGAVideoSpriteFrameEntity var7 = null; var4.hasNext(); var7 = var8) {
            FrameEntity var2 = (FrameEntity)var4.next();
            Intrinsics.checkNotNullExpressionValue(var2, "it");
            var8 = new SVGAVideoSpriteFrameEntity(var2);
            if (((Collection)var8.getShapes()).isEmpty() ^ true && ((SVGAVideoShapeEntity)CollectionsKt.first(var8.getShapes())).isKeep() && var7 != null) {
               var8.setShapes(var7.getShapes());
            }

            var3.add(var8);
         }

         var5 = (List)var3;
      } else {
         var5 = CollectionsKt.emptyList();
      }

      this.frames = var5;
   }

   public SVGAVideoSpriteEntity(JSONObject var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      super();
      this.imageKey = var1.optString("imageKey");
      this.matteKey = var1.optString("matteKey");
      List var4 = (List)(new ArrayList());
      JSONArray var6 = var1.optJSONArray("frames");
      if (var6 != null) {
         int var2 = 0;

         for(int var3 = var6.length(); var2 < var3; ++var2) {
            JSONObject var5 = var6.optJSONObject(var2);
            if (var5 != null) {
               Intrinsics.checkNotNullExpressionValue(var5, "optJSONObject(i)");
               SVGAVideoSpriteFrameEntity var7 = new SVGAVideoSpriteFrameEntity(var5);
               if (((Collection)var7.getShapes()).isEmpty() ^ true && ((SVGAVideoShapeEntity)CollectionsKt.first(var7.getShapes())).isKeep() && var4.size() > 0) {
                  var7.setShapes(((SVGAVideoSpriteFrameEntity)CollectionsKt.last(var4)).getShapes());
               }

               var4.add(var7);
            }
         }
      }

      this.frames = CollectionsKt.toList((Iterable)var4);
   }

   public final List<SVGAVideoSpriteFrameEntity> getFrames() {
      return this.frames;
   }

   public final String getImageKey() {
      return this.imageKey;
   }

   public final String getMatteKey() {
      return this.matteKey;
   }
}
