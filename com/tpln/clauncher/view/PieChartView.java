package com.tpln.clauncher.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.tpln.core.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001PB\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0014\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\u0006\u0010*\u001a\u00020(J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020(H\u0002J\b\u0010/\u001a\u00020(H\u0002J\b\u00100\u001a\u00020(H\u0002J\u000e\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\u0013J\b\u00103\u001a\u00020(H\u0014J\b\u00104\u001a\u00020(H\u0014J\u0010\u00105\u001a\u00020(2\u0006\u00106\u001a\u00020\u0016H\u0014J0\u00107\u001a\u00020(2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010<\u001a\u00020\t2\u0006\u0010=\u001a\u00020\tH\u0014J\u0018\u0010>\u001a\u00020(2\u0006\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\tH\u0014J(\u0010A\u001a\u00020(2\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\u0006\u0010E\u001a\u00020\tH\u0014J\u0006\u0010F\u001a\u00020(J\u000e\u0010G\u001a\u00020(2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010H\u001a\u00020(2\u0006\u0010\u0010\u001a\u00020\tJ\u000e\u0010I\u001a\u00020(2\u0006\u0010#\u001a\u00020\tJ \u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020NH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"},
   d2 = {"Lcom/tpln/clauncher/view/PieChartView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "backGroundColor", "", "centerPoint", "Landroid/graphics/Point;", "defaultStartAngle", "drawLinePath", "Landroid/graphics/Path;", "endPoint", "itemTextSize", "itemTypeList", "", "Lcom/tpln/clauncher/view/PieChartView$ItemType;", "leftTypeList", "mCanvas", "Landroid/graphics/Canvas;", "mPaint", "Landroid/graphics/Paint;", "mPath", "mPathMeasure", "Landroid/graphics/PathMeasure;", "measureHeight", "pieRectF", "Landroid/graphics/RectF;", "radius", "rightTypeList", "startPoint", "tempRectF", "textPadding", "titlePadding", "viewHeight", "viewWidth", "addItemTypeList", "", "itemTypes", "clearData", "convertText", "", "str", "drawPie", "drawTitle", "init", "loadBitmap", "itemType", "onAttachedToWindow", "onDetachedFromWindow", "onDraw", "canvas", "onLayout", "changed", "", "left", "top", "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onSizeChanged", "w", "h", "oldw", "oldh", "resetPaint", "setBackGroundColor", "setItemTextSize", "setTextPadding", "zoomImage", "Landroid/graphics/Bitmap;", "bgimage", "newWidth", "", "newHeight", "ItemType", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PieChartView extends View {
   private int backGroundColor;
   private final Point centerPoint = new Point();
   private final int defaultStartAngle = -90;
   private final Path drawLinePath = new Path();
   private final Point endPoint = new Point();
   private int itemTextSize = 18;
   private List<ItemType> itemTypeList;
   private List<ItemType> leftTypeList;
   private Canvas mCanvas;
   private Paint mPaint;
   private Path mPath;
   private final PathMeasure mPathMeasure = new PathMeasure();
   private int measureHeight;
   private RectF pieRectF;
   private int radius;
   private List<ItemType> rightTypeList;
   private final Point startPoint = new Point();
   private RectF tempRectF;
   private int textPadding = 8;
   private int titlePadding = 20;
   private int viewHeight;
   private int viewWidth;

   public PieChartView(Context var1) {
      super(var1);
      this.init();
   }

   public PieChartView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   private final String convertText(String var1) {
      if (var1.length() > 4) {
         StringBuilder var2 = new StringBuilder();
         var1 = var1.substring(0, 4);
         Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         var2.append(var1);
         var2.append("...");
         var1 = var2.toString();
      }

      return var1;
   }

   private final void drawPie() {
      Canvas var13 = this.mCanvas;
      Object var15 = null;
      Canvas var12 = var13;
      if (var13 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = null;
      }

      var12.drawColor(this.backGroundColor);
      Paint var19 = this.mPaint;
      Paint var18 = var19;
      if (var19 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var18 = null;
      }

      var18.setStyle(Style.FILL);
      Bitmap var16 = BitmapFactory.decodeResource(this.getResources(), 2131624168);
      var13 = this.mCanvas;
      var12 = var13;
      if (var13 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = null;
      }

      float var5 = (float)((this.viewWidth - var16.getWidth()) / 2);
      float var6 = (float)((this.viewHeight - var16.getHeight()) / 2);
      Paint var14 = this.mPaint;
      var19 = var14;
      if (var14 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var19 = null;
      }

      var12.drawBitmap(var16, var5, var6, var19);
      int var10 = 0;
      List var21 = this.itemTypeList;
      List var22 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("itemTypeList");
         var22 = null;
      }

      Iterator var23 = var22.iterator();

      int var11;
      while(var23.hasNext()) {
         ItemType var24 = (ItemType)var23.next();
         var11 = var10 + var24.getWidget();
         var10 = var11;
         if (var24.getBitMap() == null) {
            this.loadBitmap(var24);
            var10 = var11;
         }
      }

      var6 = 360.0F / (float)var10;
      var5 = (float)this.defaultStartAngle;
      var21 = this.leftTypeList;
      var22 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("leftTypeList");
         var22 = null;
      }

      var22.clear();
      var21 = this.rightTypeList;
      var22 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("rightTypeList");
         var22 = null;
      }

      var22.clear();
      var19 = this.mPaint;
      var18 = var19;
      if (var19 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var18 = null;
      }

      var18.setStyle(Style.FILL);
      var19 = this.mPaint;
      var18 = var19;
      if (var19 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var18 = null;
      }

      var18.setColor(-1);
      var13 = this.mCanvas;
      var12 = var13;
      if (var13 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = null;
      }

      float var7 = (float)(this.viewWidth / 2);
      float var9 = (float)(this.viewHeight / 2);
      float var8 = (float)this.radius;
      var14 = this.mPaint;
      var19 = var14;
      if (var14 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var19 = null;
      }

      var12.drawCircle(var7, var9, var8, var19);
      var21 = this.itemTypeList;
      var22 = var21;
      if (var21 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("itemTypeList");
         var22 = null;
      }

      ItemType var25;
      for(Iterator var17 = var22.iterator(); var17.hasNext(); var5 += var25.getRadius()) {
         var25 = (ItemType)var17.next();
         var25.setRadius((float)var25.getWidget() * var6);
         double var1 = (double)(var25.getRadius() / (float)2 + var5) / 360.0 * 6.283185307179586;
         double var3 = Math.cos(var1);
         if (!TextUtils.isEmpty((CharSequence)var25.getType())) {
            if (var3 < 0.0) {
               var21 = this.leftTypeList;
               var22 = var21;
               if (var21 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("leftTypeList");
                  var22 = null;
               }

               var22.add(var25);
            } else {
               var21 = this.rightTypeList;
               var22 = var21;
               if (var21 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("rightTypeList");
                  var22 = null;
               }

               var22.add(var25);
            }
         }

         var25.setCenterAngle(var1);
         var19 = this.mPaint;
         var18 = var19;
         if (var19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var18 = null;
         }

         var18.setStyle(Style.FILL);
         var19 = this.mPaint;
         var18 = var19;
         if (var19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var18 = null;
         }

         var18.setColor(var25.getColor());
         var13 = this.mCanvas;
         var12 = var13;
         if (var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            var12 = null;
         }

         RectF var20 = this.pieRectF;
         RectF var26 = var20;
         if (var20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pieRectF");
            var26 = null;
         }

         var7 = var25.getRadius();
         var14 = this.mPaint;
         if (var14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var14 = null;
         }

         var12.drawArc(var26, var5, var7, true, var14);
      }

      var19 = this.mPaint;
      var18 = var19;
      if (var19 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var18 = null;
      }

      var18.setStyle(Style.FILL);
      var19 = this.mPaint;
      var18 = var19;
      if (var19 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var18 = null;
      }

      var18.setColor(-16777216);
      var16 = BitmapFactory.decodeResource(this.getResources(), 2131624169);
      var13 = this.mCanvas;
      var12 = var13;
      if (var13 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = null;
      }

      var5 = (float)((this.viewWidth - var16.getWidth()) / 2);
      var6 = (float)((this.viewHeight - var16.getHeight()) / 2);
      var14 = this.mPaint;
      var19 = var14;
      if (var14 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var19 = null;
      }

      var12.drawBitmap(var16, var5, var6, var19);
      var13 = this.mCanvas;
      var12 = var13;
      if (var13 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = null;
      }

      var12.save();
      var13 = this.mCanvas;
      var12 = var13;
      if (var13 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = null;
      }

      var12.translate((float)(this.viewWidth / 2), (float)(this.viewHeight / 2));

      for(var10 = 1; var10 < 25; ++var10) {
         var13 = this.mCanvas;
         var12 = var13;
         if (var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            var12 = null;
         }

         var12.rotate(15.0F);
         if (var10 % 3 == 0) {
            var19 = this.mPaint;
            var18 = var19;
            if (var19 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var18 = null;
            }

            var18.setColor(-16777216);
            var19 = this.mPaint;
            var18 = var19;
            if (var19 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var18 = null;
            }

            var18.setStrokeWidth(5.0F);
            var12 = this.mCanvas;
            if (var12 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
               var12 = null;
            }

            var11 = this.radius;
            var5 = -((float)var11);
            var6 = -((float)var11 - (float)15);
            var19 = this.mPaint;
            if (var19 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var19 = null;
            }

            var12.drawLine(0.0F, var5, 0.0F, var6, var19);
         } else {
            var19 = this.mPaint;
            var18 = var19;
            if (var19 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var18 = null;
            }

            var18.setColor(-7829368);
            var19 = this.mPaint;
            var18 = var19;
            if (var19 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var18 = null;
            }

            var18.setStrokeWidth(2.0F);
            var12 = this.mCanvas;
            if (var12 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
               var12 = null;
            }

            var11 = this.radius;
            var5 = -((float)var11);
            var6 = -((float)var11 - (float)10);
            var19 = this.mPaint;
            if (var19 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var19 = null;
            }

            var12.drawLine(0.0F, var5, 0.0F, var6, var19);
         }
      }

      var12 = this.mCanvas;
      if (var12 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
         var12 = (Canvas)var15;
      }

      var12.restore();
   }

   private final void drawTitle() {
      this.resetPaint();
      List var17 = this.rightTypeList;
      String var16 = "rightTypeList";
      List var15 = var17;
      if (var17 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("rightTypeList");
         var15 = null;
      }

      int var11 = var15.size();
      var17 = this.rightTypeList;
      var15 = var17;
      if (var17 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("rightTypeList");
         var15 = null;
      }

      Iterable var29 = (Iterable)var15;
      Collection var26 = (Collection)(new ArrayList());
      Iterator var18 = var29.iterator();

      boolean var5;
      while(var18.hasNext()) {
         Object var30 = var18.next();
         if (((CharSequence)((ItemType)var30).getType()).length() > 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            var26.add(var30);
         }
      }

      int var10 = ((List)var26).size();
      Bitmap var19 = BitmapFactory.decodeResource(this.getResources(), 2131624171);
      int var6;
      int var7;
      int var23;
      if (this.radius * 2 < (var19.getHeight() + this.titlePadding) * var10) {
         var23 = var19.getHeight() + this.titlePadding;
         var6 = this.viewHeight / 2;
         var7 = (var19.getHeight() + this.titlePadding) * var10 / 2;
      } else {
         if (var10 > 1) {
            var23 = this.radius * 2 / (var10 - 1);
         } else {
            var23 = this.radius;
         }

         var6 = this.viewHeight / 2;
         var7 = this.radius;
      }

      int var9 = 0;
      int var8 = 0;
      String var27 = var16;

      while(true) {
         String var31 = "decodeResource(resources…map.pie_chart_item_start)";
         double var1;
         float var3;
         float var4;
         int var12;
         int var13;
         PathMeasure var32;
         Paint var34;
         Canvas var38;
         Paint var41;
         if (var8 >= var11) {
            List var47 = this.leftTypeList;
            var16 = "leftTypeList";
            var15 = var47;
            if (var47 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("leftTypeList");
               var15 = null;
            }

            var12 = var15.size();
            var47 = this.leftTypeList;
            var15 = var47;
            if (var47 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("leftTypeList");
               var15 = null;
            }

            Iterable var52 = (Iterable)var15;
            var26 = (Collection)(new ArrayList());
            Iterator var44 = var52.iterator();

            while(var44.hasNext()) {
               Object var54 = var44.next();
               if (((CharSequence)((ItemType)var54).getType()).length() > 0) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (var5) {
                  var26.add(var54);
               }
            }

            var13 = ((List)var26).size();
            if (this.radius * 2 < (var19.getHeight() + this.titlePadding) * var13) {
               var23 = var19.getHeight() + this.titlePadding;
               var7 = this.viewHeight / 2;
               var6 = (var19.getHeight() + this.titlePadding) * var13 / 2;
            } else {
               if (var13 > 1) {
                  var23 = this.radius * 2 / (var13 - 1);
               } else {
                  var23 = this.radius;
               }

               var7 = this.viewHeight / 2;
               var6 = this.radius;
            }

            byte var24 = 0;
            var9 = 0;
            Bitmap var37 = var19;
            var8 = var10;

            for(var10 = var24; var9 < var12; ++var10) {
               Path var35 = this.mPath;
               Path var55 = var35;
               if (var35 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPath");
                  var55 = null;
               }

               var55.reset();
               List var36 = this.leftTypeList;
               var47 = var36;
               if (var36 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException(var16);
                  var47 = null;
               }

               ItemType var22 = (ItemType)var47.get(var9);
               var1 = var22.getCenterAngle();
               int var14 = (int)((double)(this.viewWidth / 2) + (double)this.radius * Math.cos(var1));
               var11 = (int)((double)(this.viewHeight / 2) + (double)this.radius * Math.sin(var1));
               this.startPoint.set(var14, var11);
               this.centerPoint.set((int)((float)(this.viewWidth / 2) - (float)this.radius * 1.1F), (var13 - 1 - var10) * var23 + (var7 - var6));
               this.endPoint.set((int)((float)this.viewWidth * 0.2F), this.centerPoint.y);
               var35 = this.mPath;
               var55 = var35;
               if (var35 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPath");
                  var55 = null;
               }

               var55.moveTo((float)this.startPoint.x, (float)this.startPoint.y);
               var35 = this.mPath;
               var55 = var35;
               if (var35 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPath");
                  var55 = null;
               }

               var55.lineTo((float)this.centerPoint.x, (float)this.centerPoint.y);
               var35 = this.mPath;
               var55 = var35;
               if (var35 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPath");
                  var55 = null;
               }

               var55.lineTo((float)this.endPoint.x, (float)this.endPoint.y);
               this.resetPaint();
               Paint var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setStrokeWidth(2.0F);
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setColor(var22.getColor());
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setAntiAlias(true);
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setDither(true);
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setStyle(Style.STROKE);
               PathMeasure var49 = this.mPathMeasure;
               var35 = this.mPath;
               var55 = var35;
               if (var35 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPath");
                  var55 = null;
               }

               var49.setPath(var55, false);
               this.drawLinePath.reset();
               var32 = this.mPathMeasure;
               var32.getSegment(0.0F, var32.getLength(), this.drawLinePath, true);
               Canvas var56 = this.mCanvas;
               var38 = var56;
               if (var56 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                  var38 = null;
               }

               Path var46 = this.drawLinePath;
               var41 = this.mPaint;
               var42 = var41;
               if (var41 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var42 = null;
               }

               var38.drawPath(var46, var42);
               if (var22.getWidget() == 0) {
                  var42 = this.mPaint;
                  var34 = var42;
                  if (var42 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                     var34 = null;
                  }

                  var34.setStyle(Style.FILL);
                  var42 = this.mPaint;
                  var34 = var42;
                  if (var42 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                     var34 = null;
                  }

                  var34.setColor(var22.getColor());
                  var56 = this.mCanvas;
                  var38 = var56;
                  if (var56 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                     var38 = null;
                  }

                  var3 = (float)this.startPoint.x;
                  var4 = (float)this.startPoint.y;
                  var41 = this.mPaint;
                  var42 = var41;
                  if (var41 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                     var42 = null;
                  }

                  var38.drawCircle(var3, var4, 8.0F, var42);
               }

               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setTextSize((float)this.itemTextSize);
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setColor(-16777216);
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setStyle(Style.FILL);
               var42 = this.mPaint;
               var34 = var42;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var34 = null;
               }

               var34.setTextAlign(Align.CENTER);
               var56 = this.mCanvas;
               var38 = var56;
               if (var56 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                  var38 = null;
               }

               var3 = (float)(this.endPoint.x - var37.getWidth());
               var4 = (float)(this.endPoint.y - var37.getHeight() / 2);
               var42 = this.mPaint;
               if (var42 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var42 = null;
               }

               var38.drawBitmap(var37, var3, var4, var42);
               var56 = this.mCanvas;
               var38 = var56;
               if (var56 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                  var38 = null;
               }

               String var50 = this.convertText(var22.getType());
               var3 = (float)(this.endPoint.x - var37.getWidth() / 2);
               var4 = (float)(this.endPoint.y + this.textPadding);
               var41 = this.mPaint;
               var42 = var41;
               if (var41 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var42 = null;
               }

               var38.drawText(var50, var3, var4, var42);
               Bitmap var61 = var22.getBitMap();
               if (var61 == null) {
                  var61 = BitmapFactory.decodeResource(this.getResources(), 2131624173);
                  Intrinsics.checkNotNullExpressionValue(var61, var31);
                  var61 = this.zoomImage(var61, 25.0, 25.0);
               }

               Canvas var57 = this.mCanvas;
               var56 = var57;
               if (var57 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                  var56 = null;
               }

               var3 = (float)(this.endPoint.x - var37.getWidth() + 3);
               var4 = (float)(this.endPoint.y - var61.getHeight() / 2);
               Paint var51 = this.mPaint;
               var41 = var51;
               if (var51 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                  var41 = null;
               }

               var56.drawBitmap(var61, var3, var4, var41);
               if (var22.getPlanStatus() == 1) {
                  Bitmap var53 = BitmapFactory.decodeResource(this.getResources(), 2131624172);
                  var56 = this.mCanvas;
                  var38 = var56;
                  if (var56 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
                     var38 = null;
                  }

                  var4 = (float)(this.endPoint.x - var53.getWidth() - this.textPadding);
                  var3 = (float)(this.endPoint.y - var53.getHeight() / 2);
                  var41 = this.mPaint;
                  var42 = var41;
                  if (var41 == null) {
                     Intrinsics.throwUninitializedPropertyAccessException("mPaint");
                     var42 = null;
                  }

                  var38.drawBitmap(var53, var4, var3, var42);
               }

               ++var9;
            }

            var23 = (var37.getHeight() + this.titlePadding) * (RangesKt.coerceAtLeast(var13, var8) + 1);
            if (this.viewHeight < var23) {
               if (this.measureHeight != var23) {
                  this.measureHeight = var23;
                  this.requestLayout();
               }
            } else {
               this.measureHeight = 0;
            }

            return;
         }

         Path var33 = this.mPath;
         Path var25 = var33;
         if (var33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            var25 = null;
         }

         var25.reset();
         var17 = this.rightTypeList;
         List var28 = var17;
         if (var17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(var27);
            var28 = null;
         }

         ItemType var21 = (ItemType)var28.get(var8);
         var1 = var21.getCenterAngle();
         var12 = (int)((double)(this.viewWidth / 2) + (double)this.radius * Math.cos(var1));
         var13 = (int)((double)(this.viewHeight / 2) + (double)this.radius * Math.sin(var1));
         this.startPoint.set(var12, var13);
         this.centerPoint.set((int)((float)(this.viewWidth / 2) + (float)this.radius * 1.1F), var23 * var9 + (var6 - var7));
         this.endPoint.set((int)((float)this.viewWidth * 0.8F), this.centerPoint.y);
         var33 = this.mPath;
         var25 = var33;
         if (var33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            var25 = null;
         }

         var25.moveTo((float)this.startPoint.x, (float)this.startPoint.y);
         var33 = this.mPath;
         var25 = var33;
         if (var33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            var25 = null;
         }

         var25.lineTo((float)this.centerPoint.x, (float)this.centerPoint.y);
         var33 = this.mPath;
         var25 = var33;
         if (var33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            var25 = null;
         }

         var25.lineTo((float)this.endPoint.x, (float)this.endPoint.y);
         this.resetPaint();
         Paint var39 = this.mPaint;
         Paint var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setStrokeWidth(2.0F);
         var39 = this.mPaint;
         var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setColor(var21.getColor());
         var39 = this.mPaint;
         var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setStyle(Style.STROKE);
         var32 = this.mPathMeasure;
         var33 = this.mPath;
         var25 = var33;
         if (var33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPath");
            var25 = null;
         }

         var32.setPath(var25, false);
         this.drawLinePath.reset();
         PathMeasure var58 = this.mPathMeasure;
         var58.getSegment(0.0F, var58.getLength(), this.drawLinePath, true);
         Canvas var48 = this.mCanvas;
         Canvas var59 = var48;
         if (var48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            var59 = null;
         }

         Path var20 = this.drawLinePath;
         var34 = this.mPaint;
         var39 = var34;
         if (var34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var39 = null;
         }

         var59.drawPath(var20, var39);
         if (var21.getWidget() == 0) {
            var39 = this.mPaint;
            var45 = var39;
            if (var39 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var45 = null;
            }

            var45.setStyle(Style.FILL);
            var39 = this.mPaint;
            var45 = var39;
            if (var39 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var45 = null;
            }

            var45.setColor(var21.getColor());
            var48 = this.mCanvas;
            var59 = var48;
            if (var48 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
               var59 = null;
            }

            var3 = (float)this.startPoint.x;
            var4 = (float)this.startPoint.y;
            var34 = this.mPaint;
            var39 = var34;
            if (var34 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var39 = null;
            }

            var59.drawCircle(var3, var4, 8.0F, var39);
         }

         var39 = this.mPaint;
         var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setTextSize((float)this.itemTextSize);
         var39 = this.mPaint;
         var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setColor(-16777216);
         var39 = this.mPaint;
         var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setStyle(Style.FILL);
         var39 = this.mPaint;
         var45 = var39;
         if (var39 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var45 = null;
         }

         var45.setTextAlign(Align.CENTER);
         var48 = this.mCanvas;
         var59 = var48;
         if (var48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            var59 = null;
         }

         var4 = (float)this.endPoint.x;
         var3 = (float)(this.endPoint.y - var19.getHeight() / 2);
         var34 = this.mPaint;
         var39 = var34;
         if (var34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var39 = null;
         }

         var59.drawBitmap(var19, var4, var3, var39);
         var48 = this.mCanvas;
         var59 = var48;
         if (var48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            var59 = null;
         }

         String var40 = this.convertText(var21.getType());
         var4 = (float)(this.endPoint.x + var19.getWidth() / 2);
         var3 = (float)(this.endPoint.y + this.textPadding);
         var34 = this.mPaint;
         var39 = var34;
         if (var34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var39 = null;
         }

         var59.drawText(var40, var4, var3, var39);
         Bitmap var60 = var21.getBitMap();
         if (var60 == null) {
            var60 = BitmapFactory.decodeResource(this.getResources(), 2131624173);
            Intrinsics.checkNotNullExpressionValue(var60, "decodeResource(resources…map.pie_chart_item_start)");
            var60 = this.zoomImage(var60, 25.0, 25.0);
         }

         var38 = this.mCanvas;
         var48 = var38;
         if (var38 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
            var48 = null;
         }

         var3 = (float)(this.endPoint.x + 3);
         var4 = (float)(this.endPoint.y - var60.getHeight() / 2);
         var41 = this.mPaint;
         var34 = var41;
         if (var41 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPaint");
            var34 = null;
         }

         var48.drawBitmap(var60, var3, var4, var34);
         if (var21.getPlanStatus() == 1) {
            Bitmap var43 = BitmapFactory.decodeResource(this.getResources(), 2131624172);
            var48 = this.mCanvas;
            var59 = var48;
            if (var48 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mCanvas");
               var59 = null;
            }

            var3 = (float)(this.endPoint.x + var19.getWidth() - var43.getWidth() - this.textPadding);
            var4 = (float)(this.endPoint.y - var43.getHeight() / 2);
            var34 = this.mPaint;
            var39 = var34;
            if (var34 == null) {
               Intrinsics.throwUninitializedPropertyAccessException("mPaint");
               var39 = null;
            }

            var59.drawBitmap(var43, var3, var4, var39);
         }

         ++var8;
         ++var9;
      }
   }

   private final void init() {
      this.mPaint = new Paint(5);
      this.mPath = new Path();
      this.pieRectF = new RectF();
      this.tempRectF = new RectF();
      this.itemTypeList = (List)(new ArrayList());
      this.leftTypeList = (List)(new ArrayList());
      this.rightTypeList = (List)(new ArrayList());
   }

   private final Bitmap zoomImage(Bitmap var1, double var2, double var4) {
      float var7 = (float)var1.getWidth();
      float var6 = (float)var1.getHeight();
      Matrix var8 = new Matrix();
      var8.postScale((float)var2 / var7, (float)var4 / var6);
      var1 = Bitmap.createBitmap(var1, 0, 0, (int)var7, (int)var6, var8, true);
      Intrinsics.checkNotNullExpressionValue(var1, "createBitmap(\n          …), matrix, true\n        )");
      return var1;
   }

   public final void addItemTypeList(List<ItemType> var1) {
      Intrinsics.checkNotNullParameter(var1, "itemTypes");
      List var3 = this.itemTypeList;
      List var2 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("itemTypeList");
         var2 = null;
      }

      var2.clear();
      var2.addAll((Collection)var1);
      this.postInvalidate();
   }

   public final void clearData() {
      List var3 = this.itemTypeList;
      Object var2 = null;
      List var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("itemTypeList");
         var1 = null;
      }

      var1.clear();
      var3 = this.leftTypeList;
      var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("leftTypeList");
         var1 = null;
      }

      var1.clear();
      var1 = this.rightTypeList;
      if (var1 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("rightTypeList");
         var1 = (List)var2;
      }

      var1.clear();
      this.measureHeight = 0;
      this.requestLayout();
      this.postInvalidate();
   }

   public final void loadBitmap(ItemType var1) {
      Intrinsics.checkNotNullParameter(var1, "itemType");
      BaseRequestOptions var2 = (new RequestOptions()).override(25, 25);
      Intrinsics.checkNotNullExpressionValue(var2, "RequestOptions()\n            .override(25, 25)");
      RequestOptions var3 = (RequestOptions)var2;
      Glide.with((View)this).asBitmap().apply((BaseRequestOptions)var3).load(var1.getImgUrl()).into((Target)(new SimpleTarget<Bitmap>(var1, this) {
         final ItemType $itemType;
         final PieChartView this$0;

         {
            this.$itemType = var1;
            this.this$0 = var2;
         }

         public void onResourceReady(Bitmap var1, Transition<? super Bitmap> var2) {
            Intrinsics.checkNotNullParameter(var1, "resource");
            Log.d("图片下载完成", this.$itemType.getImgUrl());
            this.$itemType.setBitMap(var1);
            this.this$0.postInvalidate();
         }
      }));
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.postInvalidate();
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
   }

   protected void onDraw(Canvas var1) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      super.onDraw(var1);

      try {
         this.mCanvas = var1;
         this.drawPie();
         this.drawTitle();
      } catch (Exception var2) {
         var2.printStackTrace();
      }

   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      this.setMeasuredDimension(View.getDefaultSize(ScreenUtils.getWidth(), var1), View.getDefaultSize(RangesKt.coerceAtLeast(ScreenUtils.getWidth(), this.measureHeight), var2));
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.viewWidth = var1;
      this.viewHeight = var2;
      this.radius = Math.min(var1, var2) / 100 * 25;
      RectF var7 = this.pieRectF;
      RectF var6 = var7;
      if (var7 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("pieRectF");
         var6 = null;
      }

      var1 = this.viewWidth;
      var3 = var1 / 2;
      var2 = this.radius;
      float var5 = (float)(var3 - var2);
      var3 = this.viewHeight;
      var6.set(var5, (float)(var3 / 2 - var2), (float)(var1 / 2 + var2), (float)(var3 / 2 + var2));
   }

   public final void resetPaint() {
      Paint var3 = this.mPaint;
      Object var2 = null;
      Paint var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var1 = null;
      }

      var1.reset();
      var3 = this.mPaint;
      var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var1 = null;
      }

      var1.setAntiAlias(true);
      var3 = this.mPaint;
      var1 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var1 = null;
      }

      var1.setDither(true);
      var1 = this.mPaint;
      if (var1 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("mPaint");
         var1 = (Paint)var2;
      }

      var1.setAlpha(255);
   }

   public final void setBackGroundColor(int var1) {
      this.backGroundColor = var1;
   }

   public final void setItemTextSize(int var1) {
      this.itemTextSize = var1;
   }

   public final void setTextPadding(int var1) {
      this.textPadding = var1;
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0010\u0007\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0002\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001b\"\u0004\b'\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019¨\u0006*"},
      d2 = {"Lcom/tpln/clauncher/view/PieChartView$ItemType;", "", "type", "", "widget", "", "imgUrl", "planStatus", "(Ljava/lang/String;ILjava/lang/String;I)V", "bitMap", "Landroid/graphics/Bitmap;", "getBitMap", "()Landroid/graphics/Bitmap;", "setBitMap", "(Landroid/graphics/Bitmap;)V", "centerAngle", "", "getCenterAngle", "()D", "setCenterAngle", "(D)V", "color", "getColor", "()I", "setColor", "(I)V", "getImgUrl", "()Ljava/lang/String;", "setImgUrl", "(Ljava/lang/String;)V", "getPlanStatus", "setPlanStatus", "radius", "", "getRadius", "()F", "setRadius", "(F)V", "getType", "setType", "getWidget", "setWidget", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class ItemType {
      private Bitmap bitMap;
      private double centerAngle;
      private int color;
      private String imgUrl;
      private int planStatus;
      private float radius;
      private String type;
      private int widget;

      public ItemType(String var1, int var2, String var3, int var4) {
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var3, "imgUrl");
         super();
         this.type = var1;
         this.widget = var2;
         this.imgUrl = var3;
         this.planStatus = var4;
      }

      public final Bitmap getBitMap() {
         return this.bitMap;
      }

      public final double getCenterAngle() {
         return this.centerAngle;
      }

      public final int getColor() {
         return this.color;
      }

      public final String getImgUrl() {
         return this.imgUrl;
      }

      public final int getPlanStatus() {
         return this.planStatus;
      }

      public final float getRadius() {
         return this.radius;
      }

      public final String getType() {
         return this.type;
      }

      public final int getWidget() {
         return this.widget;
      }

      public final void setBitMap(Bitmap var1) {
         this.bitMap = var1;
      }

      public final void setCenterAngle(double var1) {
         this.centerAngle = var1;
      }

      public final void setColor(int var1) {
         this.color = var1;
      }

      public final void setImgUrl(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.imgUrl = var1;
      }

      public final void setPlanStatus(int var1) {
         this.planStatus = var1;
      }

      public final void setRadius(float var1) {
         this.radius = var1;
      }

      public final void setType(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.type = var1;
      }

      public final void setWidget(int var1) {
         this.widget = var1;
      }
   }
}
