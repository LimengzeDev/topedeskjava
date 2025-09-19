package com.contrarywind.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.Paint.Style;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.MeasureSpec;
import com.contrarywind.adapter.WheelAdapter;
import com.contrarywind.interfaces.IPickerViewData;
import com.contrarywind.listener.LoopViewGestureListener;
import com.contrarywind.listener.OnItemSelectedListener;
import com.contrarywind.timer.InertiaTimerTask;
import com.contrarywind.timer.MessageHandler;
import com.contrarywind.timer.SmoothScrollTimerTask;
import com.tpln.view.R.dimen;
import com.tpln.view.R.styleable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class WheelView extends View {
   private static final float SCALE_CONTENT = 0.8F;
   private static final String[] TIME_NUM = new String[]{"00", "01", "02", "03", "04", "05", "06", "07", "08", "09"};
   private static final int VELOCITY_FLING = 5;
   private float CENTER_CONTENT_OFFSET;
   private WheelAdapter adapter;
   private float centerY;
   private Context context;
   private int dividerColor;
   private DividerType dividerType;
   private int dividerWidth;
   private int drawCenterContentStart;
   private int drawOutContentStart;
   private float firstLineY;
   private GestureDetector gestureDetector;
   private Handler handler;
   private int initPosition;
   private boolean isAlphaGradient;
   private boolean isCenterLabel;
   private boolean isLoop;
   private boolean isOptions;
   private float itemHeight;
   private int itemsVisible;
   private String label;
   private float lineSpacingMultiplier;
   private ScheduledExecutorService mExecutor;
   private ScheduledFuture<?> mFuture;
   private int mGravity;
   private int mOffset;
   private int maxTextHeight;
   private int maxTextWidth;
   private int measuredHeight;
   private int measuredWidth;
   private OnItemSelectedListener onItemSelectedListener;
   private Paint paintCenterText;
   private Paint paintIndicator;
   private Paint paintOuterText;
   private int preCurrentIndex;
   private float previousY;
   private int radius;
   private float secondLineY;
   private int selectedItem;
   private long startTime;
   private int textColorCenter;
   private int textColorOut;
   private int textSize;
   private int textXOffset;
   private float totalScrollY;
   private Typeface typeface;
   private int widthMeasureSpec;

   public WheelView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public WheelView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.isOptions = false;
      this.isCenterLabel = true;
      this.mExecutor = Executors.newSingleThreadScheduledExecutor();
      this.typeface = Typeface.MONOSPACE;
      this.lineSpacingMultiplier = 1.6F;
      this.itemsVisible = 11;
      this.mOffset = 0;
      this.previousY = 0.0F;
      this.startTime = 0L;
      this.mGravity = 17;
      this.drawCenterContentStart = 0;
      this.drawOutContentStart = 0;
      this.isAlphaGradient = false;
      this.textSize = this.getResources().getDimensionPixelSize(dimen.pickerview_textsize);
      float var3 = this.getResources().getDisplayMetrics().density;
      if (var3 < 1.0F) {
         this.CENTER_CONTENT_OFFSET = 2.4F;
      } else if (1.0F <= var3 && var3 < 2.0F) {
         this.CENTER_CONTENT_OFFSET = 4.0F;
      } else if (2.0F <= var3 && var3 < 3.0F) {
         this.CENTER_CONTENT_OFFSET = 6.0F;
      } else if (var3 >= 3.0F) {
         this.CENTER_CONTENT_OFFSET = var3 * 2.5F;
      }

      if (var2 != null) {
         TypedArray var4 = var1.obtainStyledAttributes(var2, styleable.pickerview, 0, 0);
         this.mGravity = var4.getInt(styleable.pickerview_wheelview_gravity, 17);
         this.textColorOut = var4.getColor(styleable.pickerview_wheelview_textColorOut, -5723992);
         this.textColorCenter = var4.getColor(styleable.pickerview_wheelview_textColorCenter, -14013910);
         this.dividerColor = var4.getColor(styleable.pickerview_wheelview_dividerColor, -2763307);
         this.dividerWidth = var4.getDimensionPixelSize(styleable.pickerview_wheelview_dividerWidth, 2);
         this.textSize = var4.getDimensionPixelOffset(styleable.pickerview_wheelview_textSize, this.textSize);
         this.lineSpacingMultiplier = var4.getFloat(styleable.pickerview_wheelview_lineSpacingMultiplier, this.lineSpacingMultiplier);
         var4.recycle();
      }

      this.judgeLineSpace();
      this.initLoopView(var1);
   }

   private String getContentText(Object var1) {
      if (var1 == null) {
         return "";
      } else if (var1 instanceof IPickerViewData) {
         return ((IPickerViewData)var1).getPickerViewText();
      } else {
         return var1 instanceof Integer ? this.getFixNum((Integer)var1) : var1.toString();
      }
   }

   private String getFixNum(int var1) {
      String var2;
      if (var1 >= 0 && var1 < 10) {
         var2 = TIME_NUM[var1];
      } else {
         var2 = String.valueOf(var1);
      }

      return var2;
   }

   private int getLoopMappingIndex(int var1) {
      int var2;
      if (var1 < 0) {
         var2 = this.getLoopMappingIndex(var1 + this.adapter.getItemsCount());
      } else {
         var2 = var1;
         if (var1 > this.adapter.getItemsCount() - 1) {
            var2 = this.getLoopMappingIndex(var1 - this.adapter.getItemsCount());
         }
      }

      return var2;
   }

   private void initLoopView(Context var1) {
      this.context = var1;
      this.handler = new MessageHandler(this);
      GestureDetector var2 = new GestureDetector(var1, new LoopViewGestureListener(this));
      this.gestureDetector = var2;
      var2.setIsLongpressEnabled(false);
      this.isLoop = true;
      this.totalScrollY = 0.0F;
      this.initPosition = -1;
      this.initPaints();
   }

   private void initPaints() {
      Paint var1 = new Paint();
      this.paintOuterText = var1;
      var1.setColor(this.textColorOut);
      this.paintOuterText.setAntiAlias(true);
      this.paintOuterText.setTypeface(this.typeface);
      this.paintOuterText.setTextSize((float)this.textSize);
      var1 = new Paint();
      this.paintCenterText = var1;
      var1.setColor(this.textColorCenter);
      this.paintCenterText.setAntiAlias(true);
      this.paintCenterText.setTextScaleX(1.1F);
      this.paintCenterText.setTypeface(this.typeface);
      this.paintCenterText.setTextSize((float)this.textSize);
      var1 = new Paint();
      this.paintIndicator = var1;
      var1.setColor(this.dividerColor);
      this.paintIndicator.setAntiAlias(true);
      this.setLayerType(1, (Paint)null);
   }

   private void judgeLineSpace() {
      float var1 = this.lineSpacingMultiplier;
      if (var1 < 1.0F) {
         this.lineSpacingMultiplier = 1.0F;
      } else if (var1 > 4.0F) {
         this.lineSpacingMultiplier = 4.0F;
      }

   }

   private void measureTextWidthHeight() {
      Rect var4 = new Rect();

      int var1;
      for(var1 = 0; var1 < this.adapter.getItemsCount(); ++var1) {
         String var3 = this.getContentText(this.adapter.getItem(var1));
         this.paintCenterText.getTextBounds(var3, 0, var3.length(), var4);
         int var2 = var4.width();
         if (var2 > this.maxTextWidth) {
            this.maxTextWidth = var2;
         }
      }

      this.paintCenterText.getTextBounds("星期", 0, 2, var4);
      var1 = var4.height() + 2;
      this.maxTextHeight = var1;
      this.itemHeight = this.lineSpacingMultiplier * (float)var1;
   }

   private void measuredCenterContentStart(String var1) {
      Rect var3 = new Rect();
      this.paintCenterText.getTextBounds(var1, 0, var1.length(), var3);
      int var2 = this.mGravity;
      if (var2 != 3) {
         if (var2 != 5) {
            if (var2 == 17) {
               if (!this.isOptions) {
                  var1 = this.label;
                  if (var1 != null && !var1.equals("") && this.isCenterLabel) {
                     this.drawCenterContentStart = (int)((double)(this.measuredWidth - var3.width()) * 0.25);
                     return;
                  }
               }

               this.drawCenterContentStart = (int)((double)(this.measuredWidth - var3.width()) * 0.5);
            }
         } else {
            this.drawCenterContentStart = this.measuredWidth - var3.width() - (int)this.CENTER_CONTENT_OFFSET;
         }
      } else {
         this.drawCenterContentStart = 0;
      }

   }

   private void measuredOutContentStart(String var1) {
      Rect var3 = new Rect();
      this.paintOuterText.getTextBounds(var1, 0, var1.length(), var3);
      int var2 = this.mGravity;
      if (var2 != 3) {
         if (var2 != 5) {
            if (var2 == 17) {
               if (!this.isOptions) {
                  var1 = this.label;
                  if (var1 != null && !var1.equals("") && this.isCenterLabel) {
                     this.drawOutContentStart = (int)((double)(this.measuredWidth - var3.width()) * 0.25);
                     return;
                  }
               }

               this.drawOutContentStart = (int)((double)(this.measuredWidth - var3.width()) * 0.5);
            }
         } else {
            this.drawOutContentStart = this.measuredWidth - var3.width() - (int)this.CENTER_CONTENT_OFFSET;
         }
      } else {
         this.drawOutContentStart = 0;
      }

   }

   private void reMeasure() {
      if (this.adapter != null) {
         this.measureTextWidthHeight();
         int var3 = (int)(this.itemHeight * (float)(this.itemsVisible - 1));
         this.measuredHeight = (int)((double)(var3 * 2) / Math.PI);
         this.radius = (int)((double)var3 / Math.PI);
         this.measuredWidth = MeasureSpec.getSize(this.widthMeasureSpec);
         var3 = this.measuredHeight;
         float var2 = (float)var3;
         float var1 = this.itemHeight;
         this.firstLineY = (var2 - var1) / 2.0F;
         var2 = ((float)var3 + var1) / 2.0F;
         this.secondLineY = var2;
         this.centerY = var2 - (var1 - (float)this.maxTextHeight) / 2.0F - this.CENTER_CONTENT_OFFSET;
         if (this.initPosition == -1) {
            if (this.isLoop) {
               this.initPosition = (this.adapter.getItemsCount() + 1) / 2;
            } else {
               this.initPosition = 0;
            }
         }

         this.preCurrentIndex = this.initPosition;
      }
   }

   private void reMeasureTextSize(String var1) {
      Rect var4 = new Rect();
      this.paintCenterText.getTextBounds(var1, 0, var1.length(), var4);
      int var3 = var4.width();

      int var2;
      for(var2 = this.textSize; var3 > this.measuredWidth; var3 = var4.width()) {
         --var2;
         this.paintCenterText.setTextSize((float)var2);
         this.paintCenterText.getTextBounds(var1, 0, var1.length(), var4);
      }

      this.paintOuterText.setTextSize((float)var2);
   }

   private void setOutPaintStyle(float var1, float var2) {
      int var3 = this.textXOffset;
      byte var4 = -1;
      byte var6;
      if (var3 > 0) {
         var6 = 1;
      } else if (var3 < 0) {
         var6 = -1;
      } else {
         var6 = 0;
      }

      Paint var5 = this.paintOuterText;
      if (!(var2 > 0.0F)) {
         var4 = 1;
      }

      var5.setTextSkewX((float)(var6 * var4) * 0.5F * var1);
      if (this.isAlphaGradient) {
         var3 = (int)((90.0F - Math.abs(var2)) / 90.0F * 255.0F);
      } else {
         var3 = 255;
      }

      this.paintOuterText.setAlpha(var3);
   }

   public void cancelFuture() {
      ScheduledFuture var1 = this.mFuture;
      if (var1 != null && !var1.isCancelled()) {
         this.mFuture.cancel(true);
         this.mFuture = null;
      }

   }

   public final WheelAdapter getAdapter() {
      return this.adapter;
   }

   public final int getCurrentItem() {
      WheelAdapter var2 = this.adapter;
      if (var2 == null) {
         return 0;
      } else {
         if (this.isLoop) {
            int var1 = this.selectedItem;
            if (var1 < 0 || var1 >= var2.getItemsCount()) {
               return Math.max(0, Math.min(Math.abs(Math.abs(this.selectedItem) - this.adapter.getItemsCount()), this.adapter.getItemsCount() - 1));
            }
         }

         return Math.max(0, Math.min(this.selectedItem, this.adapter.getItemsCount() - 1));
      }
   }

   public Handler getHandler() {
      return this.handler;
   }

   public int getInitPosition() {
      return this.initPosition;
   }

   public float getItemHeight() {
      return this.itemHeight;
   }

   public int getItemsCount() {
      WheelAdapter var2 = this.adapter;
      int var1;
      if (var2 != null) {
         var1 = var2.getItemsCount();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getTextWidth(Paint var1, String var2) {
      int var5 = 0;
      int var4 = 0;
      int var3 = var5;
      if (var2 != null) {
         var3 = var5;
         if (var2.length() > 0) {
            var5 = var2.length();
            float[] var6 = new float[var5];
            var1.getTextWidths(var2, var6);

            for(var3 = 0; var4 < var5; ++var4) {
               var3 += (int)Math.ceil((double)var6[var4]);
            }
         }
      }

      return var3;
   }

   public float getTotalScrollY() {
      return this.totalScrollY;
   }

   public void isCenterLabel(boolean var1) {
      this.isCenterLabel = var1;
   }

   public boolean isLoop() {
      return this.isLoop;
   }

   protected void onDraw(Canvas var1) {
      if (this.adapter != null) {
         int var10 = Math.min(Math.max(0, this.initPosition), this.adapter.getItemsCount() - 1);
         this.initPosition = var10;
         int var11 = (int)(this.totalScrollY / this.itemHeight);

         try {
            this.preCurrentIndex = var10 + var11 % this.adapter.getItemsCount();
         } catch (ArithmeticException var15) {
            Log.e("WheelView", "出错了！adapter.getItemsCount() == 0，联动数据不匹配");
         }

         if (!this.isLoop) {
            if (this.preCurrentIndex < 0) {
               this.preCurrentIndex = 0;
            }

            if (this.preCurrentIndex > this.adapter.getItemsCount() - 1) {
               this.preCurrentIndex = this.adapter.getItemsCount() - 1;
            }
         } else {
            if (this.preCurrentIndex < 0) {
               this.preCurrentIndex += this.adapter.getItemsCount();
            }

            if (this.preCurrentIndex > this.adapter.getItemsCount() - 1) {
               this.preCurrentIndex -= this.adapter.getItemsCount();
            }
         }

         float var5 = this.totalScrollY % this.itemHeight;
         DividerType var14 = this.dividerType;
         DividerType var13 = WheelView.DividerType.WRAP;
         float var6 = 10.0F;
         float var4;
         float var7;
         if (var14 == var13) {
            if (TextUtils.isEmpty(this.label)) {
               var10 = (this.measuredWidth - this.maxTextWidth) / 2;
            } else {
               var10 = (this.measuredWidth - this.maxTextWidth) / 4;
            }

            var4 = (float)(var10 - 12);
            if (var4 <= 0.0F) {
               var4 = 10.0F;
            }

            var6 = (float)this.measuredWidth - var4;
            var7 = this.firstLineY;
            var1.drawLine(var4, var7, var6, var7, this.paintIndicator);
            var7 = this.secondLineY;
            var1.drawLine(var4, var7, var6, var7, this.paintIndicator);
         } else if (this.dividerType == WheelView.DividerType.CIRCLE) {
            this.paintIndicator.setStyle(Style.STROKE);
            this.paintIndicator.setStrokeWidth((float)this.dividerWidth);
            if (TextUtils.isEmpty(this.label)) {
               var4 = (float)(this.measuredWidth - this.maxTextWidth) / 2.0F;
            } else {
               var4 = (float)(this.measuredWidth - this.maxTextWidth) / 4.0F;
            }

            var4 -= 12.0F;
            if (var4 <= 0.0F) {
               var4 = var6;
            }

            var4 = Math.max((float)this.measuredWidth - var4 - var4, this.itemHeight) / 1.8F;
            var1.drawCircle((float)this.measuredWidth / 2.0F, (float)this.measuredHeight / 2.0F, var4, this.paintIndicator);
         } else {
            var4 = this.firstLineY;
            var1.drawLine(0.0F, var4, (float)this.measuredWidth, var4, this.paintIndicator);
            var4 = this.secondLineY;
            var1.drawLine(0.0F, var4, (float)this.measuredWidth, var4, this.paintIndicator);
         }

         if (!TextUtils.isEmpty(this.label) && this.isCenterLabel) {
            var11 = this.measuredWidth;
            var10 = this.getTextWidth(this.paintCenterText, this.label);
            var1.drawText(this.label, (float)(var11 - var10) - this.CENTER_CONTENT_OFFSET, this.centerY, this.paintCenterText);
         }

         var10 = 0;
         var4 = var5;

         while(true) {
            var11 = this.itemsVisible;
            if (var10 >= var11) {
               return;
            }

            var11 = this.preCurrentIndex - (var11 / 2 - var10);
            boolean var12 = this.isLoop;
            Object var16 = "";
            if (var12) {
               var11 = this.getLoopMappingIndex(var11);
               var16 = this.adapter.getItem(var11);
            } else if (var11 >= 0 && var11 <= this.adapter.getItemsCount() - 1) {
               var16 = this.adapter.getItem(var11);
            }

            var1.save();
            double var2 = (double)((this.itemHeight * (float)var10 - var4) / (float)this.radius);
            var5 = (float)(90.0 - var2 / Math.PI * 180.0);
            if (!(var5 > 90.0F) && !(var5 < -90.0F)) {
               String var18;
               if (!this.isCenterLabel && !TextUtils.isEmpty(this.label) && !TextUtils.isEmpty(this.getContentText(var16))) {
                  StringBuilder var17 = new StringBuilder();
                  var17.append(this.getContentText(var16));
                  var17.append(this.label);
                  var18 = var17.toString();
               } else {
                  var18 = this.getContentText(var16);
               }

               var7 = (float)Math.pow((double)(Math.abs(var5) / 90.0F), 2.2);
               this.reMeasureTextSize(var18);
               this.measuredCenterContentStart(var18);
               this.measuredOutContentStart(var18);
               var6 = (float)((double)this.radius - Math.cos(var2) * (double)this.radius - Math.sin(var2) * (double)this.maxTextHeight / 2.0);
               var1.translate(0.0F, var6);
               float var9 = this.firstLineY;
               if (var6 <= var9 && (float)this.maxTextHeight + var6 >= var9) {
                  var1.save();
                  var1.clipRect(0.0F, 0.0F, (float)this.measuredWidth, this.firstLineY - var6);
                  var1.scale(1.0F, (float)Math.sin(var2) * 0.8F);
                  this.setOutPaintStyle(var7, var5);
                  var1.drawText(var18, (float)this.drawOutContentStart, (float)this.maxTextHeight, this.paintOuterText);
                  var1.restore();
                  var1.save();
                  var1.clipRect(0.0F, this.firstLineY - var6, (float)this.measuredWidth, (float)((int)this.itemHeight));
                  var1.scale(1.0F, (float)Math.sin(var2) * 1.0F);
                  var1.drawText(var18, (float)this.drawCenterContentStart, (float)this.maxTextHeight - this.CENTER_CONTENT_OFFSET, this.paintCenterText);
                  var1.restore();
               } else {
                  float var8 = this.secondLineY;
                  if (var6 <= var8 && (float)this.maxTextHeight + var6 >= var8) {
                     var1.save();
                     var1.clipRect(0.0F, 0.0F, (float)this.measuredWidth, this.secondLineY - var6);
                     var1.scale(1.0F, (float)Math.sin(var2) * 1.0F);
                     var1.drawText(var18, (float)this.drawCenterContentStart, (float)this.maxTextHeight - this.CENTER_CONTENT_OFFSET, this.paintCenterText);
                     var1.restore();
                     var1.save();
                     var1.clipRect(0.0F, this.secondLineY - var6, (float)this.measuredWidth, (float)((int)this.itemHeight));
                     var1.scale(1.0F, (float)Math.sin(var2) * 0.8F);
                     this.setOutPaintStyle(var7, var5);
                     var1.drawText(var18, (float)this.drawOutContentStart, (float)this.maxTextHeight, this.paintOuterText);
                     var1.restore();
                  } else {
                     label139: {
                        if (var6 >= var9) {
                           var11 = this.maxTextHeight;
                           if ((float)var11 + var6 <= var8) {
                              var5 = (float)var11;
                              var6 = this.CENTER_CONTENT_OFFSET;
                              var1.drawText(var18, (float)this.drawCenterContentStart, var5 - var6, this.paintCenterText);
                              this.selectedItem = this.preCurrentIndex - (this.itemsVisible / 2 - var10);
                              break label139;
                           }
                        }

                        var1.save();
                        var1.clipRect(0, 0, this.measuredWidth, (int)this.itemHeight);
                        var1.scale(1.0F, (float)Math.sin(var2) * 0.8F);
                        this.setOutPaintStyle(var7, var5);
                        var1.drawText(var18, (float)this.drawOutContentStart + (float)this.textXOffset * var7, (float)this.maxTextHeight, this.paintOuterText);
                        var1.restore();
                     }
                  }
               }

               var1.restore();
               this.paintCenterText.setTextSize((float)this.textSize);
            } else {
               var1.restore();
            }

            ++var10;
         }
      }
   }

   public final void onItemSelected() {
      if (this.onItemSelectedListener != null) {
         this.postDelayed(new Runnable(this) {
            final WheelView this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.onItemSelectedListener.onItemSelected(this.this$0.getCurrentItem());
            }
         }, 200L);
      }

   }

   protected void onMeasure(int var1, int var2) {
      this.widthMeasureSpec = var1;
      this.reMeasure();
      this.setMeasuredDimension(this.measuredWidth, this.measuredHeight);
   }

   public boolean onTouchEvent(MotionEvent var1) {
      boolean var15 = this.gestureDetector.onTouchEvent(var1);
      float var11 = (float)(-this.initPosition);
      float var9 = this.itemHeight;
      float var6 = (float)(this.adapter.getItemsCount() - 1 - this.initPosition);
      float var7 = this.itemHeight;
      int var13 = var1.getAction();
      boolean var14 = false;
      boolean var16;
      if (var13 != 0) {
         if (var13 != 2) {
            var16 = var14;
            if (!var15) {
               var6 = var1.getY();
               var13 = this.radius;
               double var2 = Math.acos((double)(((float)var13 - var6) / (float)var13));
               double var4 = (double)this.radius;
               var6 = this.itemHeight;
               var13 = (int)((var2 * var4 + (double)(var6 / 2.0F)) / (double)var6);
               var7 = this.totalScrollY;
               this.mOffset = (int)((float)(var13 - this.itemsVisible / 2) * var6 - (var7 % var6 + var6) % var6);
               if (System.currentTimeMillis() - this.startTime > 120L) {
                  this.smoothScroll(WheelView.ACTION.DAGGLE);
                  var16 = var14;
               } else {
                  this.smoothScroll(WheelView.ACTION.CLICK);
                  var16 = var14;
               }
            }
         } else {
            float var12 = this.previousY - var1.getRawY();
            this.previousY = var1.getRawY();
            float var8 = this.totalScrollY + var12;
            this.totalScrollY = var8;
            var16 = var14;
            if (!this.isLoop) {
               label42: {
                  float var10 = this.itemHeight;
                  if (!(var8 - var10 * 0.25F < var11 * var9) || !(var12 < 0.0F)) {
                     var16 = var14;
                     if (!(var10 * 0.25F + var8 > var6 * var7)) {
                        break label42;
                     }

                     var16 = var14;
                     if (!(var12 > 0.0F)) {
                        break label42;
                     }
                  }

                  this.totalScrollY = var8 - var12;
                  var16 = true;
               }
            }
         }
      } else {
         this.startTime = System.currentTimeMillis();
         this.cancelFuture();
         this.previousY = var1.getRawY();
         var16 = var14;
      }

      if (!var16 && var1.getAction() != 0) {
         this.invalidate();
      }

      return true;
   }

   public final void scrollBy(float var1) {
      this.cancelFuture();
      this.mFuture = this.mExecutor.scheduleWithFixedDelay(new InertiaTimerTask(this, var1), 0L, 5L, TimeUnit.MILLISECONDS);
   }

   public final void setAdapter(WheelAdapter var1) {
      this.adapter = var1;
      this.reMeasure();
      this.invalidate();
   }

   public void setAlphaGradient(boolean var1) {
      this.isAlphaGradient = var1;
   }

   public final void setCurrentItem(int var1) {
      this.selectedItem = var1;
      this.initPosition = var1;
      this.totalScrollY = 0.0F;
      this.invalidate();
   }

   public final void setCyclic(boolean var1) {
      this.isLoop = var1;
   }

   public void setDividerColor(int var1) {
      this.dividerColor = var1;
      this.paintIndicator.setColor(var1);
   }

   public void setDividerType(DividerType var1) {
      this.dividerType = var1;
   }

   public void setDividerWidth(int var1) {
      this.dividerWidth = var1;
      this.paintIndicator.setStrokeWidth((float)var1);
   }

   public void setGravity(int var1) {
      this.mGravity = var1;
   }

   public void setIsOptions(boolean var1) {
      this.isOptions = var1;
   }

   public void setItemsVisibleCount(int var1) {
      int var2 = var1;
      if (var1 % 2 == 0) {
         var2 = var1 + 1;
      }

      this.itemsVisible = var2 + 2;
   }

   public void setLabel(String var1) {
      this.label = var1;
   }

   public void setLineSpacingMultiplier(float var1) {
      if (var1 != 0.0F) {
         this.lineSpacingMultiplier = var1;
         this.judgeLineSpace();
      }

   }

   public final void setOnItemSelectedListener(OnItemSelectedListener var1) {
      this.onItemSelectedListener = var1;
   }

   public void setTextColorCenter(int var1) {
      this.textColorCenter = var1;
      this.paintCenterText.setColor(var1);
   }

   public void setTextColorOut(int var1) {
      this.textColorOut = var1;
      this.paintOuterText.setColor(var1);
   }

   public final void setTextSize(float var1) {
      if (var1 > 0.0F) {
         int var2 = (int)(this.context.getResources().getDisplayMetrics().density * var1);
         this.textSize = var2;
         this.paintOuterText.setTextSize((float)var2);
         this.paintCenterText.setTextSize((float)this.textSize);
      }

   }

   public void setTextXOffset(int var1) {
      this.textXOffset = var1;
      if (var1 != 0) {
         this.paintCenterText.setTextScaleX(1.0F);
      }

   }

   public void setTotalScrollY(float var1) {
      this.totalScrollY = var1;
   }

   public final void setTypeface(Typeface var1) {
      this.typeface = var1;
      this.paintOuterText.setTypeface(var1);
      this.paintCenterText.setTypeface(this.typeface);
   }

   public void smoothScroll(ACTION var1) {
      this.cancelFuture();
      if (var1 == WheelView.ACTION.FLING || var1 == WheelView.ACTION.DAGGLE) {
         float var2 = this.totalScrollY;
         float var3 = this.itemHeight;
         int var4 = (int)((var2 % var3 + var3) % var3);
         this.mOffset = var4;
         if ((float)var4 > var3 / 2.0F) {
            this.mOffset = (int)(var3 - (float)var4);
         } else {
            this.mOffset = -var4;
         }
      }

      this.mFuture = this.mExecutor.scheduleWithFixedDelay(new SmoothScrollTimerTask(this, this.mOffset), 0L, 10L, TimeUnit.MILLISECONDS);
   }

   public static enum ACTION {
      private static final ACTION[] $VALUES = $values();
      CLICK,
      DAGGLE,
      FLING;

      // $FF: synthetic method
      private static ACTION[] $values() {
         return new ACTION[]{CLICK, FLING, DAGGLE};
      }
   }

   public static enum DividerType {
      private static final DividerType[] $VALUES = $values();
      CIRCLE,
      FILL,
      WRAP;

      // $FF: synthetic method
      private static DividerType[] $values() {
         return new DividerType[]{FILL, WRAP, CIRCLE};
      }
   }
}
