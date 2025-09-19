package com.tpln.view.widget.note;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import com.tpln.view.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\rJ\u0006\u0010 \u001a\u00020\u001eJ\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\u0006\u0010%\u001a\u00020\u0007J\u0006\u0010&\u001a\u00020\u001aJ\u0006\u0010'\u001a\u00020\u0015J\u0006\u0010(\u001a\u00020\u0015J\u0006\u0010)\u001a\u00020\u0007J\u0006\u0010*\u001a\u00020\u0007J\u001a\u0010+\u001a\u00020\u001e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020\u0007H\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\u0006\u0010.\u001a\u00020\u001eJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010/\u001a\u00020\u001e2\u0006\u00100\u001a\u00020#H\u0014J(\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0007H\u0014J\u000e\u00106\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u0007J\u000e\u00107\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u00108\u001a\u00020\u001e2\u0006\u00109\u001a\u00020\u0012J\u000e\u0010:\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0015J\u000e\u0010;\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u0015J\u000e\u0010<\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u0007J\u000e\u0010=\u001a\u00020\u001e2\u0006\u0010\u0016\u001a\u00020\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"},
   d2 = {"Lcom/tpln/view/widget/note/WaveView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "baseLinePaint", "Landroid/graphics/Paint;", "dataList", "Ljava/util/ArrayList;", "", "drawTime", "", "invalidateTime", "isMaxConstant", "", "mBaseLineColor", "mHeight", "", "mWaveColor", "mWavePaint", "mWidth", "max", "", "space", "waveStrokeWidth", "addData", "", "data", "clear", "drawBaseLine", "mCanvas", "Landroid/graphics/Canvas;", "drawWave", "getInvalidateTime", "getMax", "getSpace", "getWaveStrokeWidth", "getmBaseLineColor", "getmWaveColor", "init", "defStyle", "initPainters", "invalidateNow", "onDraw", "canvas", "onSizeChanged", "w", "h", "oldw", "oldh", "setInvalidateTime", "setMax", "setMaxConstant", "maxConstant", "setSpace", "setWaveStrokeWidth", "setmBaseLineColor", "setmWaveColor", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WaveView extends View {
   public Map<Integer, View> _$_findViewCache;
   private Paint baseLinePaint;
   private final ArrayList<Byte> dataList;
   private long drawTime;
   private int invalidateTime;
   private boolean isMaxConstant;
   private int mBaseLineColor;
   private float mHeight;
   private int mWaveColor;
   private Paint mWavePaint;
   private float mWidth;
   private short max;
   private float space;
   private float waveStrokeWidth;

   public WaveView(Context var1) {
      this(var1, (AttributeSet)null, 0, 6, (DefaultConstructorMarker)null);
   }

   public WaveView(Context var1, AttributeSet var2) {
      this(var1, var2, 0, 4, (DefaultConstructorMarker)null);
   }

   public WaveView(Context var1, AttributeSet var2, int var3) {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.dataList = new ArrayList();
      this.max = 300;
      this.space = 1.0F;
      this.mWaveColor = -16777216;
      this.mBaseLineColor = -16777216;
      this.waveStrokeWidth = 4.0F;
      this.invalidateTime = 10;
      this.init(var2, var3);
   }

   // $FF: synthetic method
   public WaveView(Context var1, AttributeSet var2, int var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      this(var1, var2, var3);
   }

   private final void drawBaseLine(Canvas var1) {
      float var2 = this.mWidth;
      Paint var3 = this.baseLinePaint;
      Intrinsics.checkNotNull(var3);
      var1.drawLine(0.0F, 0.0F, var2, 0.0F, var3);
   }

   private final void drawWave(Canvas var1) {
      int var6 = this.dataList.size();

      for(int var5 = 0; var5 < var6; ++var5) {
         float var2 = (float)var5 * this.space;
         float var3 = (float)((Number)this.dataList.get(var5)).byteValue() / (float)this.max * this.mHeight / (float)2;
         float var4 = -var3;
         Paint var7 = this.mWavePaint;
         Intrinsics.checkNotNull(var7);
         var1.drawLine(var2, var4, var2, var3, var7);
      }

   }

   private final void init(AttributeSet var1, int var2) {
      TypedArray var3 = this.getContext().obtainStyledAttributes(var1, R.styleable.RecordWaveView, var2, 0);
      Intrinsics.checkNotNullExpressionValue(var3, "context.obtainStyledAttr…ew, defStyle, 0\n        )");
      this.mWaveColor = var3.getColor(R.styleable.RecordWaveView_waveColor, this.mWaveColor);
      this.mBaseLineColor = var3.getColor(R.styleable.RecordWaveView_baselineColor, this.mBaseLineColor);
      this.waveStrokeWidth = var3.getDimension(R.styleable.RecordWaveView_waveStokeWidth, this.waveStrokeWidth);
      this.max = (short)var3.getInt(R.styleable.RecordWaveView_maxValue, this.max);
      this.invalidateTime = var3.getInt(R.styleable.RecordWaveView_invalidateTime, this.invalidateTime);
      this.space = var3.getDimension(R.styleable.RecordWaveView_space, this.space);
      var3.recycle();
      this.initPainters();
   }

   private final void initPainters() {
      Paint var1 = new Paint();
      this.mWavePaint = var1;
      Intrinsics.checkNotNull(var1);
      var1.setColor(this.mWaveColor);
      var1 = this.mWavePaint;
      Intrinsics.checkNotNull(var1);
      var1.setStrokeWidth(this.waveStrokeWidth);
      var1 = this.mWavePaint;
      Intrinsics.checkNotNull(var1);
      var1.setAntiAlias(true);
      var1 = this.mWavePaint;
      Intrinsics.checkNotNull(var1);
      var1.setFilterBitmap(true);
      var1 = this.mWavePaint;
      Intrinsics.checkNotNull(var1);
      var1.setStrokeCap(Cap.ROUND);
      var1 = this.mWavePaint;
      Intrinsics.checkNotNull(var1);
      var1.setStyle(Style.FILL);
      var1 = new Paint();
      this.baseLinePaint = var1;
      Intrinsics.checkNotNull(var1);
      var1.setColor(this.mBaseLineColor);
      var1 = this.baseLinePaint;
      Intrinsics.checkNotNull(var1);
      var1.setStrokeWidth(1.0F);
      var1 = this.baseLinePaint;
      Intrinsics.checkNotNull(var1);
      var1.setAntiAlias(true);
      var1 = this.baseLinePaint;
      Intrinsics.checkNotNull(var1);
      var1.setFilterBitmap(true);
      var1 = this.baseLinePaint;
      Intrinsics.checkNotNull(var1);
      var1.setStyle(Style.FILL);
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final void addData(byte var1) {
      byte var2 = var1;
      if (var1 < 0) {
         var2 = (byte)(-var1);
      }

      if (var2 > this.max && !this.isMaxConstant) {
         this.max = (short)var2;
      }

      if ((float)this.dataList.size() > this.mWidth / this.space) {
         synchronized(this){}

         try {
            this.dataList.remove(0);
            this.dataList.add(var2);
         } finally {
            ;
         }
      } else {
         this.dataList.add(var2);
      }

      if (System.currentTimeMillis() - this.drawTime > (long)this.invalidateTime) {
         this.invalidate();
         this.drawTime = System.currentTimeMillis();
      }

   }

   public final void clear() {
      this.dataList.clear();
      this.invalidateNow();
   }

   public final int getInvalidateTime() {
      return this.invalidateTime;
   }

   public final short getMax() {
      return this.max;
   }

   public final float getSpace() {
      return this.space;
   }

   public final float getWaveStrokeWidth() {
      return this.waveStrokeWidth;
   }

   public final int getmBaseLineColor() {
      return this.mBaseLineColor;
   }

   public final int getmWaveColor() {
      return this.mWaveColor;
   }

   public final void invalidateNow() {
      this.initPainters();
      this.invalidate();
   }

   public final boolean isMaxConstant() {
      return this.isMaxConstant;
   }

   protected void onDraw(Canvas var1) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      var1.translate(0.0F, this.mHeight / (float)2);
      this.drawBaseLine(var1);
      this.drawWave(var1);
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      this.mWidth = (float)var1;
      this.mHeight = (float)var2;
   }

   public final void setInvalidateTime(int var1) {
      this.invalidateTime = var1;
   }

   public final void setMax(short var1) {
      this.max = var1;
   }

   public final void setMaxConstant(boolean var1) {
      this.isMaxConstant = var1;
   }

   public final void setSpace(float var1) {
      this.space = var1;
   }

   public final void setWaveStrokeWidth(float var1) {
      this.waveStrokeWidth = var1;
      this.invalidateNow();
   }

   public final void setmBaseLineColor(int var1) {
      this.mBaseLineColor = var1;
      this.invalidateNow();
   }

   public final void setmWaveColor(int var1) {
      this.mWaveColor = var1;
      this.invalidateNow();
   }
}
