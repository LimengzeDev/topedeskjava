package com.opensource.svgaplayer.drawer;

import android.graphics.Canvas;
import android.widget.ImageView;
import com.opensource.svgaplayer.SVGAVideoEntity;
import com.opensource.svgaplayer.entities.SVGAVideoSpriteEntity;
import com.opensource.svgaplayer.entities.SVGAVideoSpriteFrameEntity;
import com.opensource.svgaplayer.utils.Pools;
import com.opensource.svgaplayer.utils.SVGAScaleInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u001f\u0010\u0016\u001a\u00020\u000f2\u0010\u0010\u0017\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\u00000\u0018H\u0000¢\u0006\u0002\b\u0019J\u001f\u0010\u001a\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\u00000\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\u00000\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001d"},
   d2 = {"Lcom/opensource/svgaplayer/drawer/SGVADrawer;", "", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;)V", "scaleInfo", "Lcom/opensource/svgaplayer/utils/SVGAScaleInfo;", "getScaleInfo", "()Lcom/opensource/svgaplayer/utils/SVGAScaleInfo;", "spritePool", "Lcom/opensource/svgaplayer/utils/Pools$SimplePool;", "Lcom/opensource/svgaplayer/drawer/SGVADrawer$SVGADrawerSprite;", "getVideoItem", "()Lcom/opensource/svgaplayer/SVGAVideoEntity;", "drawFrame", "", "canvas", "Landroid/graphics/Canvas;", "frameIndex", "", "scaleType", "Landroid/widget/ImageView$ScaleType;", "releaseFrameSprites", "sprites", "", "releaseFrameSprites$view_release", "requestFrameSprites", "requestFrameSprites$view_release", "SVGADrawerSprite", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class SGVADrawer {
   private final SVGAScaleInfo scaleInfo;
   private final Pools.SimplePool<SVGADrawerSprite> spritePool;
   private final SVGAVideoEntity videoItem;

   public SGVADrawer(SVGAVideoEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "videoItem");
      super();
      this.videoItem = var1;
      this.scaleInfo = new SVGAScaleInfo();
      this.spritePool = new Pools.SimplePool(Math.max(1, var1.getSpriteList$view_release().size()));
   }

   public void drawFrame(Canvas var1, int var2, ImageView.ScaleType var3) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      Intrinsics.checkNotNullParameter(var3, "scaleType");
      this.scaleInfo.performScaleType((float)var1.getWidth(), (float)var1.getHeight(), (float)this.videoItem.getVideoSize().getWidth(), (float)this.videoItem.getVideoSize().getHeight(), var3);
   }

   public final SVGAScaleInfo getScaleInfo() {
      return this.scaleInfo;
   }

   public final SVGAVideoEntity getVideoItem() {
      return this.videoItem;
   }

   public final void releaseFrameSprites$view_release(List<SVGADrawerSprite> var1) {
      Intrinsics.checkNotNullParameter(var1, "sprites");
      Iterator var2 = ((Iterable)var1).iterator();

      while(var2.hasNext()) {
         SVGADrawerSprite var3 = (SVGADrawerSprite)var2.next();
         this.spritePool.release(var3);
      }

   }

   public final List<SVGADrawerSprite> requestFrameSprites$view_release(int var1) {
      Iterable var2 = (Iterable)this.videoItem.getSpriteList$view_release();
      Collection var4 = (Collection)(new ArrayList());
      Iterator var5 = var2.iterator();

      while(var5.hasNext()) {
         SVGAVideoSpriteEntity var6 = (SVGAVideoSpriteEntity)var5.next();
         SVGADrawerSprite var3 = null;
         SVGADrawerSprite var8 = var3;
         if (var1 >= 0) {
            var8 = var3;
            if (var1 < var6.getFrames().size()) {
               String var7 = var6.getImageKey();
               var8 = var3;
               if (var7 != null) {
                  if (!StringsKt.endsWith$default(var7, ".matte", false, 2, (Object)null) && ((SVGAVideoSpriteFrameEntity)var6.getFrames().get(var1)).getAlpha() <= 0.0) {
                     var8 = var3;
                  } else {
                     var3 = (SVGADrawerSprite)this.spritePool.acquire();
                     var8 = var3;
                     if (var3 == null) {
                        var8 = new SVGADrawerSprite(this, (String)null, (String)null, (SVGAVideoSpriteFrameEntity)null, 7, (DefaultConstructorMarker)null);
                     }

                     var8.set_matteKey(var6.getMatteKey());
                     var8.set_imageKey(var6.getImageKey());
                     var8.set_frameEntity((SVGAVideoSpriteFrameEntity)var6.getFrames().get(var1));
                  }
               }
            }
         }

         if (var8 != null) {
            var4.add(var8);
         }
      }

      return (List)var4;
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0004\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r¨\u0006\u0018"},
      d2 = {"Lcom/opensource/svgaplayer/drawer/SGVADrawer$SVGADrawerSprite;", "", "_matteKey", "", "_imageKey", "_frameEntity", "Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "(Lcom/opensource/svgaplayer/drawer/SGVADrawer;Ljava/lang/String;Ljava/lang/String;Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;)V", "get_frameEntity", "()Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;", "set_frameEntity", "(Lcom/opensource/svgaplayer/entities/SVGAVideoSpriteFrameEntity;)V", "get_imageKey", "()Ljava/lang/String;", "set_imageKey", "(Ljava/lang/String;)V", "get_matteKey", "set_matteKey", "frameEntity", "getFrameEntity", "imageKey", "getImageKey", "matteKey", "getMatteKey", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class SVGADrawerSprite {
      private SVGAVideoSpriteFrameEntity _frameEntity;
      private String _imageKey;
      private String _matteKey;
      final SGVADrawer this$0;

      public SVGADrawerSprite(SGVADrawer var1, String var2, String var3, SVGAVideoSpriteFrameEntity var4) {
         this.this$0 = var1;
         this._matteKey = var2;
         this._imageKey = var3;
         this._frameEntity = var4;
      }

      // $FF: synthetic method
      public SVGADrawerSprite(SGVADrawer var1, String var2, String var3, SVGAVideoSpriteFrameEntity var4, int var5, DefaultConstructorMarker var6) {
         if ((var5 & 1) != 0) {
            var2 = null;
         }

         if ((var5 & 2) != 0) {
            var3 = null;
         }

         if ((var5 & 4) != 0) {
            var4 = null;
         }

         this(var1, var2, var3, var4);
      }

      public final SVGAVideoSpriteFrameEntity getFrameEntity() {
         SVGAVideoSpriteFrameEntity var1 = this._frameEntity;
         Intrinsics.checkNotNull(var1);
         return var1;
      }

      public final String getImageKey() {
         return this._imageKey;
      }

      public final String getMatteKey() {
         return this._matteKey;
      }

      public final SVGAVideoSpriteFrameEntity get_frameEntity() {
         return this._frameEntity;
      }

      public final String get_imageKey() {
         return this._imageKey;
      }

      public final String get_matteKey() {
         return this._matteKey;
      }

      public final void set_frameEntity(SVGAVideoSpriteFrameEntity var1) {
         this._frameEntity = var1;
      }

      public final void set_imageKey(String var1) {
         this._imageKey = var1;
      }

      public final void set_matteKey(String var1) {
         this._matteKey = var1;
      }
   }
}
