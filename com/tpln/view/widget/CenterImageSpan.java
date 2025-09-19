package com.tpln.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.view.R;

public class CenterImageSpan extends ImageSpan {
   public CenterImageSpan(Context var1, int var2) {
      super(var1, var2);
   }

   public void draw(Canvas var1, CharSequence var2, int var3, int var4, float var5, int var6, int var7, int var8, Paint var9) {
      Drawable var10 = this.getDrawable();
      Paint.FontMetricsInt var11 = var9.getFontMetricsInt();
      var3 = (var11.descent + var7 + var7 + var11.ascent) / 2;
      var4 = var10.getBounds().bottom / 2;
      var1.save();
      var1.translate(var5 + (float)ResourceUtils.getDimens(R.dimen.dp_2), (float)(var3 - var4));
      var10.draw(var1);
      var1.restore();
   }
}
