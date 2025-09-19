package com.tpln.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint.Style;
import android.os.Build.VERSION;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.TextView.BufferType;
import androidx.appcompat.widget.AppCompatTextView;
import com.tpln.view.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010'\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u001a\u0010)\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,H\u0014J0\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0014J\u0018\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\t2\u0006\u00105\u001a\u00020\tH\u0014J\u0010\u00106\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u00010\u0011J(\u0010\u001c\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ\u0010\u00108\u001a\u00020(2\u0006\u00109\u001a\u00020\tH\u0016J\u0010\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020<H\u0016J\u0010\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020\u001fH\u0016J\u0010\u0010?\u001a\u00020(2\u0006\u0010@\u001a\u00020\tH\u0016J&\u0010A\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0BJ\u0010\u0010C\u001a\u00020(2\b\u00107\u001a\u0004\u0018\u00010\u0011J:\u0010D\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u00107\u001a\u0004\u0018\u00010\u00112\b\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010$\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tJ\u0010\u0010G\u001a\u00020(2\u0006\u0010H\u001a\u00020\u001fH\u0016J\u0010\u0010I\u001a\u00020(2\u0006\u0010J\u001a\u00020\tH\u0016R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0019\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010$\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\r\"\u0004\b&\u0010\u000f¨\u0006K"},
   d2 = {"Lcom/tpln/view/widget/StrokeTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "color", "getColor", "()I", "setColor", "(I)V", "currText", "", "getCurrText", "()Ljava/lang/CharSequence;", "setCurrText", "(Ljava/lang/CharSequence;)V", "end", "getEnd", "setEnd", "isColorText", "", "()Z", "setColorText", "(Z)V", "mLetterSpacing", "", "mOutTextView", "Landroid/widget/TextView;", "mStrokeColor", "mStrokeWidth", "start", "getStart", "setStart", "init", "", "initAttribute", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onLayout", "changed", "left", "top", "right", "bottom", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setAllText", "text", "setGravity", "gravity", "setLayoutParams", "params", "Landroid/view/ViewGroup$LayoutParams;", "setLetterSpacing", "letterSpacing", "setMinimumWidth", "minWidth", "setMulWordColorText", "", "setNormalText", "setText", "type", "Landroid/widget/TextView$BufferType;", "setTextSize", "size", "setVisibility", "visibility", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class StrokeTextView extends AppCompatTextView {
   public Map<Integer, View> _$_findViewCache;
   private int color;
   private CharSequence currText;
   private int end;
   private boolean isColorText;
   private float mLetterSpacing;
   private TextView mOutTextView;
   private int mStrokeColor;
   private float mStrokeWidth;
   private int start;

   public StrokeTextView(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1);
      this.mStrokeColor = -1;
      this.mStrokeWidth = 5.0F;
      this.mOutTextView = new TextView(var1);
      this.init(var1, (AttributeSet)null);
   }

   public StrokeTextView(Context var1, AttributeSet var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2);
      this.mStrokeColor = -1;
      this.mStrokeWidth = 5.0F;
      this.mOutTextView = new TextView(var1, var2);
      this.init(var1, var2);
   }

   public StrokeTextView(Context var1, AttributeSet var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super(var1, var2, var3);
      this.mStrokeColor = -1;
      this.mStrokeWidth = 5.0F;
      this.mOutTextView = new TextView(var1, var2, var3);
      this.init(var1, var2);
   }

   private final void init(Context var1, AttributeSet var2) {
      this.initAttribute(var1, var2);
      TextView var4 = this.mOutTextView;
      TextPaint var5;
      if (var4 != null) {
         var5 = var4.getPaint();
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var5.setStrokeWidth(this.mStrokeWidth);
         var5.setStyle(Style.STROKE);
      }

      var4 = this.mOutTextView;
      if (var4 != null) {
         var4.setTextColor(this.mStrokeColor);
         var4.setGravity(var4.getGravity());
      }

      float var3 = this.mLetterSpacing;
      if (var3 > 0.0F) {
         this.setLetterSpacing(var3);
      }

   }

   private final void initAttribute(Context var1, AttributeSet var2) {
      if (var2 != null) {
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.StrokeTextView);
         Intrinsics.checkNotNullExpressionValue(var3, "context.obtainStyledAttr…styleable.StrokeTextView)");
         this.mStrokeColor = var3.getColor(R.styleable.StrokeTextView_stroke_color, -16777216);
         this.mStrokeWidth = (float)var3.getDimensionPixelSize(R.styleable.StrokeTextView_stroke_width, 0);
         this.mLetterSpacing = var3.getFloat(R.styleable.StrokeTextView_letter_spacing, 0.0F);
         var3.recycle();
      }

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

   public final int getColor() {
      return this.color;
   }

   public final CharSequence getCurrText() {
      return this.currText;
   }

   public final int getEnd() {
      return this.end;
   }

   public final int getStart() {
      return this.start;
   }

   public final boolean isColorText() {
      return this.isColorText;
   }

   protected void onDraw(Canvas var1) {
      Intrinsics.checkNotNullParameter(var1, "canvas");
      TextView var2 = this.mOutTextView;
      if (var2 != null) {
         var2.draw(var1);
      }

      super.onDraw(var1);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      TextView var6 = this.mOutTextView;
      if (var6 != null) {
         var6.layout(var2, var3, var4, var5);
      }

   }

   protected void onMeasure(int var1, int var2) {
      TextView var3 = this.mOutTextView;
      CharSequence var4;
      if (var3 != null) {
         var4 = var3.getText();
      } else {
         var4 = null;
      }

      if (var4 != null && !TextUtils.equals(var4, this.getText())) {
         if (this.isColorText) {
            SpannableStringBuilder var5 = new SpannableStringBuilder(this.getText());
            var5.setSpan(new ForegroundColorSpan(this.color), this.start, this.end, 34);
            super.setText((CharSequence)var5);
         } else {
            super.setText(this.getText());
         }

         var3 = this.mOutTextView;
         if (var3 != null) {
            var3.setText(this.getText());
         }

         this.postInvalidate();
      }

      super.onMeasure(var1, var2);
      var3 = this.mOutTextView;
      if (var3 != null) {
         var3.measure(var1, var2);
      }

   }

   public final void setAllText(CharSequence var1) {
      TextView.BufferType var4 = BufferType.SPANNABLE;
      int var3 = this.mStrokeColor;
      int var2;
      if (var1 != null) {
         var2 = var1.length();
      } else {
         var2 = 0;
      }

      this.setText(false, var1, var4, var3, 0, var2);
   }

   public final void setColor(int var1) {
      this.color = var1;
   }

   public final void setColorText(CharSequence var1, int var2, int var3, int var4) {
      this.setText(true, var1, BufferType.SPANNABLE, var2, var3, var4);
   }

   public final void setColorText(boolean var1) {
      this.isColorText = var1;
   }

   public final void setCurrText(CharSequence var1) {
      this.currText = var1;
   }

   public final void setEnd(int var1) {
      this.end = var1;
   }

   public void setGravity(int var1) {
      super.setGravity(var1);
      TextView var2 = this.mOutTextView;
      if (var2 != null) {
         var2.setGravity(var1);
      }

   }

   public void setLayoutParams(ViewGroup.LayoutParams var1) {
      Intrinsics.checkNotNullParameter(var1, "params");
      super.setLayoutParams(var1);
      TextView var2 = this.mOutTextView;
      if (var2 != null) {
         var2.setLayoutParams(var1);
      }

   }

   public void setLetterSpacing(float var1) {
      super.setLetterSpacing(var1);
      this.mLetterSpacing = var1;
      if (VERSION.SDK_INT >= 21) {
         TextView var2 = this.mOutTextView;
         if (var2 != null) {
            var2.setLetterSpacing(var1);
         }
      }

   }

   public void setMinimumWidth(int var1) {
      super.setMinimumWidth(var1);
      TextView var2 = this.mOutTextView;
      if (var2 != null) {
         var2.setMinWidth(var1);
      }

   }

   public final void setMulWordColorText(CharSequence var1, int var2, List<Integer> var3) {
      Intrinsics.checkNotNullParameter(var3, "start");
      if (var1 != null) {
         TextView.BufferType var6 = BufferType.SPANNABLE;
         this.isColorText = true;
         this.currText = var1;
         this.color = var2;
         this.end = this.end;
         SpannableStringBuilder var5 = new SpannableStringBuilder(var1);
         var5.setSpan(new ForegroundColorSpan(-16711936), 0, var1.length(), 33);
         Iterator var7 = ((Iterable)var3).iterator();

         while(var7.hasNext()) {
            int var4 = ((Number)var7.next()).intValue();
            var5.setSpan(new ForegroundColorSpan(var2), var4, var4 + 1, 33);
         }

         super.setText((CharSequence)var5, var6);
         TextView var8 = this.mOutTextView;
         if (var8 != null) {
            var8.setText(var1);
         }
      }

   }

   public final void setNormalText(CharSequence var1) {
      this.setText(false, var1, BufferType.NORMAL, -1, -1, -1);
   }

   public final void setStart(int var1) {
      this.start = var1;
   }

   public final void setText(boolean var1, CharSequence var2, TextView.BufferType var3, int var4, int var5, int var6) {
      this.isColorText = var1;
      this.currText = var2;
      this.color = var4;
      this.start = var5;
      this.end = var6;
      if (var1) {
         SpannableStringBuilder var7 = new SpannableStringBuilder(var2);
         var7.setSpan(new ForegroundColorSpan(var4), var5, var6, 34);
         super.setText((CharSequence)var7, var3);
      } else {
         super.setText(var2, var3);
      }

      if (this.mLetterSpacing > 0.0F) {
         this.measure(0, 0);
         ViewGroup.LayoutParams var8 = this.getLayoutParams();
         var8.width = this.getMeasuredWidth() + 10;
         Intrinsics.checkNotNullExpressionValue(var8, "currLayoutParams");
         this.setLayoutParams(var8);
      }

      TextView var9 = this.mOutTextView;
      if (var9 != null) {
         var9.setText(var2);
      }

   }

   public void setTextSize(float var1) {
      super.setTextSize(var1);
      TextView var2 = this.mOutTextView;
      if (var2 != null) {
         var2.setTextSize(var1);
      }

   }

   public void setVisibility(int var1) {
      super.setVisibility(var1);
      TextView var2 = this.mOutTextView;
      if (var2 != null) {
         var2.setVisibility(var1);
      }

   }
}
