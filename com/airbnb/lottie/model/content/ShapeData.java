package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

public class ShapeData {
   private boolean closed;
   private final List<CubicCurveData> curves;
   private PointF initialPoint;

   public ShapeData() {
      this.curves = new ArrayList();
   }

   public ShapeData(PointF var1, boolean var2, List<CubicCurveData> var3) {
      this.initialPoint = var1;
      this.closed = var2;
      this.curves = new ArrayList(var3);
   }

   private void setInitialPoint(float var1, float var2) {
      if (this.initialPoint == null) {
         this.initialPoint = new PointF();
      }

      this.initialPoint.set(var1, var2);
   }

   public List<CubicCurveData> getCurves() {
      return this.curves;
   }

   public PointF getInitialPoint() {
      return this.initialPoint;
   }

   public void interpolateBetween(ShapeData var1, ShapeData var2, float var3) {
      if (this.initialPoint == null) {
         this.initialPoint = new PointF();
      }

      boolean var6;
      if (!var1.isClosed() && !var2.isClosed()) {
         var6 = false;
      } else {
         var6 = true;
      }

      this.closed = var6;
      if (var1.getCurves().size() != var2.getCurves().size()) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Curves must have the same number of control points. Shape 1: ");
         var7.append(var1.getCurves().size());
         var7.append("\tShape 2: ");
         var7.append(var2.getCurves().size());
         Logger.warning(var7.toString());
      }

      int var5 = Math.min(var1.getCurves().size(), var2.getCurves().size());
      int var4;
      if (this.curves.size() < var5) {
         for(var4 = this.curves.size(); var4 < var5; ++var4) {
            this.curves.add(new CubicCurveData());
         }
      } else if (this.curves.size() > var5) {
         for(var4 = this.curves.size() - 1; var4 >= var5; --var4) {
            List var13 = this.curves;
            var13.remove(var13.size() - 1);
         }
      }

      PointF var14 = var1.getInitialPoint();
      PointF var8 = var2.getInitialPoint();
      this.setInitialPoint(MiscUtils.lerp(var14.x, var8.x, var3), MiscUtils.lerp(var14.y, var8.y, var3));

      for(var4 = this.curves.size() - 1; var4 >= 0; --var4) {
         CubicCurveData var10 = (CubicCurveData)var1.getCurves().get(var4);
         CubicCurveData var9 = (CubicCurveData)var2.getCurves().get(var4);
         var14 = var10.getControlPoint1();
         var8 = var10.getControlPoint2();
         PointF var11 = var10.getVertex();
         PointF var16 = var9.getControlPoint1();
         PointF var12 = var9.getControlPoint2();
         PointF var15 = var9.getVertex();
         ((CubicCurveData)this.curves.get(var4)).setControlPoint1(MiscUtils.lerp(var14.x, var16.x, var3), MiscUtils.lerp(var14.y, var16.y, var3));
         ((CubicCurveData)this.curves.get(var4)).setControlPoint2(MiscUtils.lerp(var8.x, var12.x, var3), MiscUtils.lerp(var8.y, var12.y, var3));
         ((CubicCurveData)this.curves.get(var4)).setVertex(MiscUtils.lerp(var11.x, var15.x, var3), MiscUtils.lerp(var11.y, var15.y, var3));
      }

   }

   public boolean isClosed() {
      return this.closed;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ShapeData{numCurves=");
      var1.append(this.curves.size());
      var1.append("closed=");
      var1.append(this.closed);
      var1.append('}');
      return var1.toString();
   }
}
