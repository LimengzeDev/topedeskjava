package com.image.crop.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;

public class CropImageView extends ImageViewTouchBase {
   Context context;
   ArrayList<HighlightView> highlightViews = new ArrayList();
   private float lastX;
   private float lastY;
   private int motionEdge;
   HighlightView motionHighlightView;
   private int validPointerId;

   public CropImageView(Context var1) {
      super(var1);
   }

   public CropImageView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public CropImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   private void centerBasedOnHighlightView(HighlightView var1) {
      Rect var6 = var1.drawRect;
      float var3 = (float)var6.width();
      float var4 = (float)var6.height();
      float var5 = (float)this.getWidth();
      float var2 = (float)this.getHeight();
      var2 = Math.max(1.0F, Math.min(var5 / var3 * 0.6F, var2 / var4 * 0.6F) * this.getScale());
      if ((double)(Math.abs(var2 - this.getScale()) / var2) > 0.1) {
         float[] var7 = new float[]{var1.cropRect.centerX(), var1.cropRect.centerY()};
         this.getUnrotatedMatrix().mapPoints(var7);
         this.zoomTo(var2, var7[0], var7[1], 300.0F);
      }

      this.ensureVisible(var1);
   }

   private void ensureVisible(HighlightView var1) {
      Rect var6 = var1.drawRect;
      int var2 = Math.max(0, this.getLeft() - var6.left);
      int var5 = Math.min(0, this.getRight() - var6.right);
      int var4 = Math.max(0, this.getTop() - var6.top);
      int var3 = Math.min(0, this.getBottom() - var6.bottom);
      if (var2 == 0) {
         var2 = var5;
      }

      if (var4 != 0) {
         var3 = var4;
      }

      if (var2 != 0 || var3 != 0) {
         this.panBy((float)var2, (float)var3);
      }

   }

   public void add(HighlightView var1) {
      this.highlightViews.add(var1);
      this.invalidate();
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      Iterator var2 = this.highlightViews.iterator();

      while(var2.hasNext()) {
         ((HighlightView)var2.next()).draw(var1);
      }

   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (this.bitmapDisplayed.getBitmap() != null) {
         Iterator var7 = this.highlightViews.iterator();

         while(var7.hasNext()) {
            HighlightView var6 = (HighlightView)var7.next();
            var6.matrix.set(this.getUnrotatedMatrix());
            var6.invalidate();
            if (var6.hasFocus()) {
               this.centerBasedOnHighlightView(var6);
            }
         }
      }

   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (((CropImageActivity)this.context).isSaving()) {
         return false;
      } else {
         int var2 = var1.getAction();
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 == 2) {
                  if (this.motionHighlightView != null && var1.getPointerId(var1.getActionIndex()) == this.validPointerId) {
                     this.motionHighlightView.handleMotion(this.motionEdge, var1.getX() - this.lastX, var1.getY() - this.lastY);
                     this.lastX = var1.getX();
                     this.lastY = var1.getY();
                  }

                  if (this.getScale() == 1.0F) {
                     this.center();
                  }
               }
            } else {
               HighlightView var5 = this.motionHighlightView;
               if (var5 != null) {
                  this.centerBasedOnHighlightView(var5);
                  this.motionHighlightView.setMode(HighlightView.ModifyMode.None);
               }

               this.motionHighlightView = null;
               this.center();
            }
         } else {
            Iterator var3 = this.highlightViews.iterator();

            while(var3.hasNext()) {
               HighlightView var4 = (HighlightView)var3.next();
               var2 = var4.getHit(var1.getX(), var1.getY());
               if (var2 != 1) {
                  this.motionEdge = var2;
                  this.motionHighlightView = var4;
                  this.lastX = var1.getX();
                  this.lastY = var1.getY();
                  this.validPointerId = var1.getPointerId(var1.getActionIndex());
                  HighlightView var7 = this.motionHighlightView;
                  HighlightView.ModifyMode var6;
                  if (var2 == 32) {
                     var6 = HighlightView.ModifyMode.Move;
                  } else {
                     var6 = HighlightView.ModifyMode.Grow;
                  }

                  var7.setMode(var6);
                  break;
               }
            }
         }

         return true;
      }
   }

   protected void postTranslate(float var1, float var2) {
      super.postTranslate(var1, var2);
      Iterator var4 = this.highlightViews.iterator();

      while(var4.hasNext()) {
         HighlightView var3 = (HighlightView)var4.next();
         var3.matrix.postTranslate(var1, var2);
         var3.invalidate();
      }

   }

   protected void zoomIn() {
      super.zoomIn();
      Iterator var2 = this.highlightViews.iterator();

      while(var2.hasNext()) {
         HighlightView var1 = (HighlightView)var2.next();
         var1.matrix.set(this.getUnrotatedMatrix());
         var1.invalidate();
      }

   }

   protected void zoomOut() {
      super.zoomOut();
      Iterator var2 = this.highlightViews.iterator();

      while(var2.hasNext()) {
         HighlightView var1 = (HighlightView)var2.next();
         var1.matrix.set(this.getUnrotatedMatrix());
         var1.invalidate();
      }

   }

   protected void zoomTo(float var1, float var2, float var3) {
      super.zoomTo(var1, var2, var3);
      Iterator var5 = this.highlightViews.iterator();

      while(var5.hasNext()) {
         HighlightView var4 = (HighlightView)var5.next();
         var4.matrix.set(this.getUnrotatedMatrix());
         var4.invalidate();
      }

   }
}
