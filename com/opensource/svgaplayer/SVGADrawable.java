package com.opensource.svgaplayer;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.media.SoundPool;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.opensource.svgaplayer.drawer.SVGACanvasDrawer;
import com.opensource.svgaplayer.entities.SVGAAudioEntity;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010!\u001a\u00020\"J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u000fH\u0016J\u0006\u0010'\u001a\u00020\"J\u0006\u0010(\u001a\u00020\"J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u000fH\u0016J\u0012\u0010+\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0006\u0010.\u001a\u00020\"R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000f@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"},
   d2 = {"Lcom/opensource/svgaplayer/SVGADrawable;", "Landroid/graphics/drawable/Drawable;", "videoItem", "Lcom/opensource/svgaplayer/SVGAVideoEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;)V", "dynamicItem", "Lcom/opensource/svgaplayer/SVGADynamicEntity;", "(Lcom/opensource/svgaplayer/SVGAVideoEntity;Lcom/opensource/svgaplayer/SVGADynamicEntity;)V", "value", "", "cleared", "getCleared", "()Z", "setCleared$view_release", "(Z)V", "", "currentFrame", "getCurrentFrame", "()I", "setCurrentFrame$view_release", "(I)V", "drawer", "Lcom/opensource/svgaplayer/drawer/SVGACanvasDrawer;", "getDynamicItem", "()Lcom/opensource/svgaplayer/SVGADynamicEntity;", "scaleType", "Landroid/widget/ImageView$ScaleType;", "getScaleType", "()Landroid/widget/ImageView$ScaleType;", "setScaleType", "(Landroid/widget/ImageView$ScaleType;)V", "getVideoItem", "()Lcom/opensource/svgaplayer/SVGAVideoEntity;", "clear", "", "draw", "canvas", "Landroid/graphics/Canvas;", "getOpacity", "pause", "resume", "setAlpha", "alpha", "setColorFilter", "colorFilter", "Landroid/graphics/ColorFilter;", "stop", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGADrawable extends Drawable {
   private boolean cleared;
   private int currentFrame;
   private final SVGACanvasDrawer drawer;
   private final SVGADynamicEntity dynamicItem;
   private ImageView.ScaleType scaleType;
   private final SVGAVideoEntity videoItem;

   public SVGADrawable(SVGAVideoEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "videoItem");
      this(var1, new SVGADynamicEntity());
   }

   public SVGADrawable(SVGAVideoEntity var1, SVGADynamicEntity var2) {
      Intrinsics.checkNotNullParameter(var1, "videoItem");
      Intrinsics.checkNotNullParameter(var2, "dynamicItem");
      super();
      this.videoItem = var1;
      this.dynamicItem = var2;
      this.cleared = true;
      this.scaleType = ScaleType.MATRIX;
      this.drawer = new SVGACanvasDrawer(var1, var2);
   }

   public final void clear() {
      SVGAAudioEntity var3;
      for(Iterator var2 = ((Iterable)this.videoItem.getAudioList$view_release()).iterator(); var2.hasNext(); var3.setPlayID((Integer)null)) {
         var3 = (SVGAAudioEntity)var2.next();
         Integer var4 = var3.getPlayID();
         if (var4 != null) {
            int var1 = ((Number)var4).intValue();
            SoundPool var5 = this.videoItem.getSoundPool$view_release();
            if (var5 != null) {
               var5.stop(var1);
            }
         }
      }

      this.videoItem.clear();
   }

   public void draw(Canvas var1) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      if (!this.cleared) {
         this.drawer.drawFrame(var1, this.currentFrame, this.scaleType);
      }
   }

   public final boolean getCleared() {
      return this.cleared;
   }

   public final int getCurrentFrame() {
      return this.currentFrame;
   }

   public final SVGADynamicEntity getDynamicItem() {
      return this.dynamicItem;
   }

   public int getOpacity() {
      return -2;
   }

   public final ImageView.ScaleType getScaleType() {
      return this.scaleType;
   }

   public final SVGAVideoEntity getVideoItem() {
      return this.videoItem;
   }

   public final void pause() {
      Iterator var2 = ((Iterable)this.videoItem.getAudioList$view_release()).iterator();

      while(var2.hasNext()) {
         Integer var3 = ((SVGAAudioEntity)var2.next()).getPlayID();
         if (var3 != null) {
            int var1 = ((Number)var3).intValue();
            SoundPool var4 = this.videoItem.getSoundPool$view_release();
            if (var4 != null) {
               var4.pause(var1);
            }
         }
      }

   }

   public final void resume() {
      Iterator var2 = ((Iterable)this.videoItem.getAudioList$view_release()).iterator();

      while(var2.hasNext()) {
         Integer var3 = ((SVGAAudioEntity)var2.next()).getPlayID();
         if (var3 != null) {
            int var1 = ((Number)var3).intValue();
            SoundPool var4 = this.videoItem.getSoundPool$view_release();
            if (var4 != null) {
               var4.resume(var1);
            }
         }
      }

   }

   public void setAlpha(int var1) {
   }

   public final void setCleared$view_release(boolean var1) {
      if (this.cleared != var1) {
         this.cleared = var1;
         this.invalidateSelf();
      }
   }

   public void setColorFilter(ColorFilter var1) {
   }

   public final void setCurrentFrame$view_release(int var1) {
      if (this.currentFrame != var1) {
         this.currentFrame = var1;
         this.invalidateSelf();
      }
   }

   public final void setScaleType(ImageView.ScaleType var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.scaleType = var1;
   }

   public final void stop() {
      Iterator var2 = ((Iterable)this.videoItem.getAudioList$view_release()).iterator();

      while(var2.hasNext()) {
         Integer var3 = ((SVGAAudioEntity)var2.next()).getPlayID();
         if (var3 != null) {
            int var1 = ((Number)var3).intValue();
            SoundPool var4 = this.videoItem.getSoundPool$view_release();
            if (var4 != null) {
               var4.stop(var1);
            }
         }
      }

   }
}
