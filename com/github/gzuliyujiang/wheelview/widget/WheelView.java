package com.github.gzuliyujiang.wheelview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.graphics.Region.Op;
import android.os.Handler;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.View.MeasureSpec;
import android.widget.Scroller;
import com.github.gzuliyujiang.wheelview.R;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.contract.TextProvider;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public class WheelView extends View implements Runnable {
   public static final int SCROLL_STATE_DRAGGING = 1;
   public static final int SCROLL_STATE_IDLE = 0;
   public static final int SCROLL_STATE_SCROLLING = 2;
   protected boolean atmosphericEnabled;
   private final AttributeSet attrs;
   private final Camera camera;
   protected int currentPosition;
   protected int curtainColor;
   protected boolean curtainEnabled;
   protected boolean curvedEnabled;
   protected int curvedMaxAngle;
   protected boolean cyclicEnabled;
   protected List<?> data;
   protected Object defaultItem;
   protected int defaultItemPosition;
   private int downPointYCoordinate;
   private int drawnCenterXCoordinate;
   private int drawnCenterYCoordinate;
   private int drawnItemCount;
   protected WheelFormatter formatter;
   private int halfDrawnItemCount;
   private int halfItemHeight;
   private int halfWheelHeight;
   private final Handler handler;
   protected int indicatorColor;
   protected boolean indicatorEnabled;
   protected float indicatorSize;
   private boolean isClick;
   private boolean isForceFinishScroll;
   private int itemHeight;
   protected int itemSpace;
   private int lastPointYCoordinate;
   private int lastScrollPosition;
   private final Matrix matrixDepth;
   private final Matrix matrixRotate;
   private int maxFlingYCoordinate;
   protected String maxWidthText;
   private final int maximumVelocity;
   private int minFlingYCoordinate;
   private final int minimumVelocity;
   private OnWheelChangedListener onWheelChangedListener;
   private final Paint paint;
   private final Rect rectCurrentItem;
   private final Rect rectDrawn;
   private final Rect rectIndicatorFoot;
   private final Rect rectIndicatorHead;
   protected boolean sameWidthEnabled;
   private int scrollOffsetYCoordinate;
   private final Scroller scroller;
   protected int textAlign;
   protected int textColor;
   protected int textColorSelected;
   private int textMaxHeight;
   private int textMaxWidth;
   protected int textSize;
   private final int touchSlop;
   private VelocityTracker tracker;
   protected int visibleItemCount;
   private int wheelCenterXCoordinate;
   private int wheelCenterYCoordinate;

   public WheelView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public WheelView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.WheelStyle);
   }

   public WheelView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.data = new ArrayList();
      this.curvedMaxAngle = 90;
      this.handler = new Handler();
      Paint var4 = new Paint(69);
      this.paint = var4;
      this.rectDrawn = new Rect();
      this.rectIndicatorHead = new Rect();
      this.rectIndicatorFoot = new Rect();
      this.rectCurrentItem = new Rect();
      this.camera = new Camera();
      this.matrixRotate = new Matrix();
      this.matrixDepth = new Matrix();
      this.attrs = var2;
      this.initAttrs(var1, var2, var3, R.style.WheelDefault);
      this.updateVisibleItemCount();
      var4.setTextSize((float)this.textSize);
      this.scroller = new Scroller(var1);
      ViewConfiguration var5 = ViewConfiguration.get(var1);
      this.minimumVelocity = var5.getScaledMinimumFlingVelocity();
      this.maximumVelocity = var5.getScaledMaximumFlingVelocity();
      this.touchSlop = var5.getScaledTouchSlop();
      if (this.isInEditMode()) {
         this.setData(this.generatePreviewData());
      }

   }

   private void cancelTracker() {
      VelocityTracker var1 = this.tracker;
      if (var1 != null) {
         var1.recycle();
         this.tracker = null;
      }

   }

   private float clamp(float var1, float var2, float var3) {
      return var1 < var2 ? var2 : Math.min(var1, var3);
   }

   private void computeAndSetAtmospheric(int var1) {
      if (this.atmosphericEnabled) {
         int var2 = this.drawnCenterYCoordinate;
         var1 = Math.max((int)((float)(var2 - var1) * 1.0F / (float)var2 * 255.0F), 0);
         this.paint.setAlpha(var1);
      }

   }

   private void computeCurrentItemRect() {
      if (this.curtainEnabled || this.textColorSelected != -1) {
         this.rectCurrentItem.set(this.rectDrawn.left, this.wheelCenterYCoordinate - this.halfItemHeight, this.rectDrawn.right, this.wheelCenterYCoordinate + this.halfItemHeight);
      }
   }

   private float computeDegree(int var1, float var2) {
      int var3 = this.drawnCenterYCoordinate;
      byte var4;
      if (var1 > var3) {
         var4 = 1;
      } else if (var1 < var3) {
         var4 = -1;
      } else {
         var4 = 0;
      }

      var2 = -(1.0F - var2);
      var3 = this.curvedMaxAngle;
      return this.clamp(var2 * (float)var3 * (float)var4, (float)(-var3), (float)var3);
   }

   private int computeDepth(float var1) {
      return (int)((double)this.halfWheelHeight - Math.cos(Math.toRadians((double)var1)) * (double)this.halfWheelHeight);
   }

   private int computeDistanceToEndPoint(int var1) {
      if (Math.abs(var1) > this.halfItemHeight) {
         int var2;
         if (this.scrollOffsetYCoordinate < 0) {
            var2 = -this.itemHeight;
         } else {
            var2 = this.itemHeight;
         }

         return var2 - var1;
      } else {
         return var1 * -1;
      }
   }

   private void computeDrawnCenterCoordinate() {
      int var1 = this.textAlign;
      if (var1 != 1) {
         if (var1 != 2) {
            this.drawnCenterXCoordinate = this.wheelCenterXCoordinate;
         } else {
            this.drawnCenterXCoordinate = this.rectDrawn.right;
         }
      } else {
         this.drawnCenterXCoordinate = this.rectDrawn.left;
      }

      this.drawnCenterYCoordinate = (int)((float)this.wheelCenterYCoordinate - (this.paint.ascent() + this.paint.descent()) / 2.0F);
   }

   private void computeFlingLimitYCoordinate() {
      int var2 = this.defaultItemPosition;
      int var1 = this.itemHeight;
      var2 *= var1;
      if (this.cyclicEnabled) {
         var1 = Integer.MIN_VALUE;
      } else {
         var1 = -var1 * (this.getItemCount() - 1) + var2;
      }

      this.minFlingYCoordinate = var1;
      var1 = var2;
      if (this.cyclicEnabled) {
         var1 = Integer.MAX_VALUE;
      }

      this.maxFlingYCoordinate = var1;
   }

   private void computeIndicatorRect() {
      if (this.indicatorEnabled) {
         int var2 = (int)(this.indicatorSize / 2.0F);
         int var3 = this.wheelCenterYCoordinate;
         int var4 = this.halfItemHeight;
         int var1 = var3 + var4;
         var3 -= var4;
         this.rectIndicatorHead.set(this.rectDrawn.left, var1 - var2, this.rectDrawn.right, var1 + var2);
         this.rectIndicatorFoot.set(this.rectDrawn.left, var3 - var2, this.rectDrawn.right, var3 + var2);
      }
   }

   private int computePosition(int var1) {
      return (this.scrollOffsetYCoordinate * -1 / this.itemHeight + this.defaultItemPosition) % var1;
   }

   private void computeTextWidthAndHeight() {
      int var1 = 0;
      this.textMaxHeight = 0;
      this.textMaxWidth = 0;
      if (this.sameWidthEnabled) {
         this.textMaxWidth = (int)this.paint.measureText(this.formatItem(0));
      } else if (!TextUtils.isEmpty(this.maxWidthText)) {
         this.textMaxWidth = (int)this.paint.measureText(this.maxWidthText);
      } else {
         for(int var2 = this.getItemCount(); var1 < var2; ++var1) {
            int var3 = (int)this.paint.measureText(this.formatItem(var1));
            this.textMaxWidth = Math.max(this.textMaxWidth, var3);
         }
      }

      Paint.FontMetrics var4 = this.paint.getFontMetrics();
      this.textMaxHeight = (int)(var4.bottom - var4.top);
   }

   private float computeYCoordinateAtAngle(float var1) {
      return this.sinDegree(var1) / this.sinDegree((float)this.curvedMaxAngle) * (float)this.halfWheelHeight;
   }

   private void drawAllItemText(Canvas var1) {
      int var9 = this.scrollOffsetYCoordinate * -1 / this.itemHeight;
      int var8 = this.halfDrawnItemCount;
      int var11 = var9 - var8;
      int var10 = this.defaultItemPosition + var11;

      for(var9 = var8 * -1; var10 < this.defaultItemPosition + var11 + this.drawnItemCount; ++var9) {
         this.paint.setColor(this.textColor);
         this.paint.setStyle(Style.FILL);
         var8 = this.drawnCenterYCoordinate;
         int var12 = this.itemHeight;
         var12 = var9 * var12 + var8 + this.scrollOffsetYCoordinate % var12;
         int var13 = Math.abs(var8 - var12);
         float var2 = this.computeDegree(var12, (float)(this.drawnCenterYCoordinate - var13 - this.rectDrawn.top) * 1.0F / (float)(this.drawnCenterYCoordinate - this.rectDrawn.top));
         float var5 = this.computeYCoordinateAtAngle(var2);
         if (this.curvedEnabled) {
            var8 = this.wheelCenterXCoordinate;
            int var14 = this.textAlign;
            if (var14 != 1) {
               if (var14 == 2) {
                  var8 = this.rectDrawn.right;
               }
            } else {
               var8 = this.rectDrawn.left;
            }

            float var4 = (float)this.wheelCenterYCoordinate - var5;
            this.camera.save();
            this.camera.rotateX(var2);
            this.camera.getMatrix(this.matrixRotate);
            this.camera.restore();
            Matrix var15 = this.matrixRotate;
            float var7 = (float)(-var8);
            float var3 = -var4;
            var15.preTranslate(var7, var3);
            var15 = this.matrixRotate;
            float var6 = (float)var8;
            var15.postTranslate(var6, var4);
            this.camera.save();
            this.camera.translate(0.0F, 0.0F, (float)this.computeDepth(var2));
            this.camera.getMatrix(this.matrixDepth);
            this.camera.restore();
            this.matrixDepth.preTranslate(var7, var3);
            this.matrixDepth.postTranslate(var6, var4);
            this.matrixRotate.postConcat(this.matrixDepth);
         }

         this.computeAndSetAtmospheric(var13);
         if (this.curvedEnabled) {
            var2 = (float)this.drawnCenterYCoordinate - var5;
         } else {
            var2 = (float)var12;
         }

         String var16 = this.obtainItemText(var10);
         String var17 = var16;
         if (this.paint.measureText(var16) - (float)this.getMeasuredWidth() > 0.0F) {
            StringBuilder var18 = new StringBuilder();
            var18.append(var16.substring(0, var16.length() - 3));
            var18.append("...");
            var17 = var18.toString();
         }

         this.drawItemText(var1, var17, var2);
         ++var10;
      }

   }

   private void drawCurtain(Canvas var1) {
      if (this.curtainEnabled) {
         int var3 = Color.red(this.curtainColor);
         int var2 = Color.green(this.curtainColor);
         int var4 = Color.blue(this.curtainColor);
         this.paint.setColor(Color.argb(128, var3, var2, var4));
         this.paint.setStyle(Style.FILL);
         var1.drawRect(this.rectCurrentItem, this.paint);
      }

   }

   private void drawIndicator(Canvas var1) {
      if (this.indicatorEnabled) {
         this.paint.setColor(this.indicatorColor);
         this.paint.setStyle(Style.FILL);
         var1.drawRect(this.rectIndicatorHead, this.paint);
         var1.drawRect(this.rectIndicatorFoot, this.paint);
      }

   }

   private void drawItemText(Canvas var1, String var2, float var3) {
      if (this.textColorSelected == -1) {
         var1.save();
         var1.clipRect(this.rectDrawn);
         if (this.curvedEnabled) {
            var1.concat(this.matrixRotate);
         }

         var1.drawText(var2, (float)this.drawnCenterXCoordinate, var3, this.paint);
         var1.restore();
      } else {
         var1.save();
         if (this.curvedEnabled) {
            var1.concat(this.matrixRotate);
         }

         if (VERSION.SDK_INT >= 26) {
            var1.clipOutRect(this.rectCurrentItem);
         } else {
            var1.clipRect(this.rectCurrentItem, Op.DIFFERENCE);
         }

         var1.drawText(var2, (float)this.drawnCenterXCoordinate, var3, this.paint);
         var1.restore();
         this.paint.setColor(this.textColorSelected);
         var1.save();
         if (this.curvedEnabled) {
            var1.concat(this.matrixRotate);
         }

         var1.clipRect(this.rectCurrentItem);
         var1.drawText(var2, (float)this.drawnCenterXCoordinate, var3, this.paint);
         var1.restore();
      }
   }

   private void handleActionCancel(MotionEvent var1) {
      if (this.getParent() != null) {
         this.getParent().requestDisallowInterceptTouchEvent(false);
      }

      this.cancelTracker();
   }

   private void handleActionDown(MotionEvent var1) {
      if (this.getParent() != null) {
         this.getParent().requestDisallowInterceptTouchEvent(true);
      }

      this.obtainOrClearTracker();
      this.tracker.addMovement(var1);
      if (!this.scroller.isFinished()) {
         this.scroller.abortAnimation();
         this.isForceFinishScroll = true;
      }

      int var2 = (int)var1.getY();
      this.lastPointYCoordinate = var2;
      this.downPointYCoordinate = var2;
   }

   private void handleActionMove(MotionEvent var1) {
      int var3 = this.computeDistanceToEndPoint(this.scroller.getFinalY() % this.itemHeight);
      if (Math.abs((float)this.downPointYCoordinate - var1.getY()) < (float)this.touchSlop && var3 > 0) {
         this.isClick = true;
      } else {
         this.isClick = false;
         VelocityTracker var4 = this.tracker;
         if (var4 != null) {
            var4.addMovement(var1);
         }

         OnWheelChangedListener var5 = this.onWheelChangedListener;
         if (var5 != null) {
            var5.onWheelScrollStateChanged(this, 1);
         }

         float var2 = var1.getY() - (float)this.lastPointYCoordinate;
         if (!(Math.abs(var2) < 1.0F)) {
            this.scrollOffsetYCoordinate = (int)((float)this.scrollOffsetYCoordinate + var2);
            this.lastPointYCoordinate = (int)var1.getY();
            this.invalidate();
         }
      }
   }

   private void handleActionUp(MotionEvent var1) {
      if (this.getParent() != null) {
         this.getParent().requestDisallowInterceptTouchEvent(false);
      }

      if (!this.isClick) {
         VelocityTracker var4 = this.tracker;
         int var2;
         if (var4 != null) {
            var4.addMovement(var1);
            this.tracker.computeCurrentVelocity(1000, (float)this.maximumVelocity);
            var2 = (int)this.tracker.getYVelocity();
         } else {
            var2 = 0;
         }

         this.isForceFinishScroll = false;
         if (Math.abs(var2) > this.minimumVelocity) {
            this.scroller.fling(0, this.scrollOffsetYCoordinate, 0, var2, 0, 0, this.minFlingYCoordinate, this.maxFlingYCoordinate);
            var2 = this.computeDistanceToEndPoint(this.scroller.getFinalY() % this.itemHeight);
            Scroller var5 = this.scroller;
            var5.setFinalY(var5.getFinalY() + var2);
         } else {
            var2 = this.computeDistanceToEndPoint(this.scrollOffsetYCoordinate % this.itemHeight);
            this.scroller.startScroll(0, this.scrollOffsetYCoordinate, 0, var2);
         }

         if (!this.cyclicEnabled) {
            var2 = this.scroller.getFinalY();
            int var3 = this.maxFlingYCoordinate;
            if (var2 > var3) {
               this.scroller.setFinalY(var3);
            } else {
               var3 = this.scroller.getFinalY();
               var2 = this.minFlingYCoordinate;
               if (var3 < var2) {
                  this.scroller.setFinalY(var2);
               }
            }
         }

         this.handler.post(this);
         this.cancelTracker();
      }
   }

   private void initAttrs(Context var1, AttributeSet var2, int var3, int var4) {
      if (var2 == null) {
         this.textSize = (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F);
         this.visibleItemCount = 5;
         this.defaultItemPosition = 0;
         this.sameWidthEnabled = false;
         this.maxWidthText = "";
         this.textColorSelected = -16777216;
         this.textColor = -7829368;
         this.itemSpace = (int)(var1.getResources().getDisplayMetrics().density * 20.0F);
         this.cyclicEnabled = false;
         this.indicatorEnabled = true;
         this.indicatorColor = -3552823;
         this.indicatorSize = var1.getResources().getDisplayMetrics().density * 1.0F;
         this.curtainEnabled = false;
         this.curtainColor = -1;
         this.atmosphericEnabled = false;
         this.curvedEnabled = false;
         this.curvedMaxAngle = 90;
         this.textAlign = 0;
      } else {
         TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.WheelView, var3, var4);
         this.onAttributeSet(var1, var5);
         var5.recycle();
      }
   }

   private boolean isPositionInRange(int var1, int var2) {
      boolean var3;
      if (var1 >= 0 && var1 < var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private int measureSize(int var1, int var2, int var3) {
      if (var1 != 1073741824) {
         if (var1 == Integer.MIN_VALUE) {
            var2 = Math.min(var3, var2);
         } else {
            var2 = var3;
         }
      }

      return var2;
   }

   private String obtainItemText(int var1) {
      int var3 = this.getItemCount();
      String var4;
      if (this.cyclicEnabled) {
         if (var3 != 0) {
            int var2 = var1 % var3;
            var1 = var2;
            if (var2 < 0) {
               var1 = var2 + var3;
            }

            var4 = this.formatItem(var1);
            return var4;
         }
      } else if (this.isPositionInRange(var1, var3)) {
         var4 = this.formatItem(var1);
         return var4;
      }

      var4 = "";
      return var4;
   }

   private void obtainOrClearTracker() {
      VelocityTracker var1 = this.tracker;
      if (var1 == null) {
         this.tracker = VelocityTracker.obtain();
      } else {
         var1.clear();
      }

   }

   private float sinDegree(float var1) {
      return (float)Math.sin(Math.toRadians((double)var1));
   }

   private void updatePaintTextAlign() {
      int var1 = this.textAlign;
      if (var1 != 1) {
         if (var1 != 2) {
            this.paint.setTextAlign(Align.CENTER);
         } else {
            this.paint.setTextAlign(Align.RIGHT);
         }
      } else {
         this.paint.setTextAlign(Align.LEFT);
      }

   }

   private void updateVisibleItemCount() {
      int var1 = this.visibleItemCount;
      if (var1 >= 2) {
         if (var1 % 2 == 0) {
            this.visibleItemCount = var1 + 1;
         }

         var1 = this.visibleItemCount + 2;
         this.drawnItemCount = var1;
         this.halfDrawnItemCount = var1 / 2;
      } else {
         throw new ArithmeticException("Visible item count can not be less than 2");
      }
   }

   public String formatItem(int var1) {
      Object var2 = this.getItem(var1);
      if (var2 instanceof TextProvider) {
         return ((TextProvider)var2).provideText();
      } else {
         WheelFormatter var3 = this.formatter;
         return var3 != null ? var3.formatItem(var2) : var2.toString();
      }
   }

   protected List<?> generatePreviewData() {
      ArrayList var1 = new ArrayList();
      var1.add("贵州穿青人");
      var1.add("大定府羡民");
      var1.add("不在五十六个民族之内");
      var1.add("已识别待定民族");
      var1.add("穿青山魈人马");
      var1.add("李裕江");
      return var1;
   }

   public Object getCurrentItem() {
      return this.getItem(this.currentPosition);
   }

   public int getCurrentPosition() {
      return this.currentPosition;
   }

   public int getCurtainColor() {
      return this.curtainColor;
   }

   public int getCurvedMaxAngle() {
      return this.curvedMaxAngle;
   }

   public List<?> getData() {
      return this.data;
   }

   public int getIndicatorColor() {
      return this.indicatorColor;
   }

   public float getIndicatorSize() {
      return this.indicatorSize;
   }

   public Object getItem(int var1) {
      int var2 = this.data.size();
      if (var2 == 0) {
         return null;
      } else {
         var1 = (var1 + var2) % var2;
         return var1 >= 0 && var1 <= var2 - 1 ? this.data.get(var1) : null;
      }
   }

   public int getItemCount() {
      return this.data.size();
   }

   public int getItemSpace() {
      return this.itemSpace;
   }

   public String getMaxWidthText() {
      return this.maxWidthText;
   }

   public int getPosition(Object var1) {
      return var1 == null ? 0 : this.data.indexOf(var1);
   }

   public int getSelectedTextColor() {
      return this.textColorSelected;
   }

   public int getTextAlign() {
      return this.textAlign;
   }

   public int getTextColor() {
      return this.textColor;
   }

   public int getTextSize() {
      return this.textSize;
   }

   public Typeface getTypeface() {
      Paint var1 = this.paint;
      return var1 != null ? var1.getTypeface() : null;
   }

   public int getVisibleItemCount() {
      return this.visibleItemCount;
   }

   public boolean isAtmosphericEnabled() {
      return this.atmosphericEnabled;
   }

   public boolean isCurtainEnabled() {
      return this.curtainEnabled;
   }

   public boolean isCurvedEnabled() {
      return this.curvedEnabled;
   }

   public boolean isCyclicEnabled() {
      return this.cyclicEnabled;
   }

   public boolean isIndicatorEnabled() {
      return this.indicatorEnabled;
   }

   public boolean isSameWidthEnabled() {
      return this.sameWidthEnabled;
   }

   public void notifyDataSetChanged() {
      this.defaultItem = this.getItem(0);
      this.defaultItemPosition = 0;
      this.currentPosition = 0;
      this.scrollOffsetYCoordinate = 0;
      this.updatePaintTextAlign();
      this.computeTextWidthAndHeight();
      this.computeFlingLimitYCoordinate();
      this.requestLayout();
      this.invalidate();
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      float var4 = var1.getResources().getDisplayMetrics().scaledDensity;
      this.textSize = var2.getDimensionPixelSize(R.styleable.WheelView_wheel_itemTextSize, (int)(var4 * 15.0F));
      this.visibleItemCount = var2.getInt(R.styleable.WheelView_wheel_visibleItemCount, 5);
      this.sameWidthEnabled = var2.getBoolean(R.styleable.WheelView_wheel_sameWidthEnabled, false);
      this.maxWidthText = var2.getString(R.styleable.WheelView_wheel_maxWidthText);
      this.textColorSelected = var2.getColor(R.styleable.WheelView_wheel_itemTextColorSelected, -16777216);
      this.textColor = var2.getColor(R.styleable.WheelView_wheel_itemTextColor, -7829368);
      this.itemSpace = var2.getDimensionPixelSize(R.styleable.WheelView_wheel_itemSpace, (int)(20.0F * var3));
      this.cyclicEnabled = var2.getBoolean(R.styleable.WheelView_wheel_cyclicEnabled, false);
      this.indicatorEnabled = var2.getBoolean(R.styleable.WheelView_wheel_indicatorEnabled, true);
      this.indicatorColor = var2.getColor(R.styleable.WheelView_wheel_indicatorColor, -3552823);
      this.indicatorSize = var2.getDimension(R.styleable.WheelView_wheel_indicatorSize, var3 * 1.0F);
      this.curtainEnabled = var2.getBoolean(R.styleable.WheelView_wheel_curtainEnabled, false);
      this.curtainColor = var2.getColor(R.styleable.WheelView_wheel_curtainColor, -1);
      this.atmosphericEnabled = var2.getBoolean(R.styleable.WheelView_wheel_atmosphericEnabled, false);
      this.curvedEnabled = var2.getBoolean(R.styleable.WheelView_wheel_curvedEnabled, false);
      this.curvedMaxAngle = var2.getInteger(R.styleable.WheelView_wheel_curvedMaxAngle, 90);
      this.textAlign = var2.getInt(R.styleable.WheelView_wheel_itemTextAlign, 0);
   }

   protected void onDraw(Canvas var1) {
      OnWheelChangedListener var2 = this.onWheelChangedListener;
      if (var2 != null) {
         var2.onWheelScrolled(this, this.scrollOffsetYCoordinate);
      }

      if (this.itemHeight - this.halfDrawnItemCount > 0) {
         this.drawAllItemText(var1);
         this.drawCurtain(var1);
         this.drawIndicator(var1);
      }
   }

   protected void onMeasure(int var1, int var2) {
      int var4 = MeasureSpec.getMode(var1);
      int var3 = MeasureSpec.getMode(var2);
      int var5 = MeasureSpec.getSize(var1);
      int var7 = MeasureSpec.getSize(var2);
      int var6 = this.textMaxWidth;
      var2 = this.textMaxHeight;
      var1 = this.visibleItemCount;
      var2 = var2 * var1 + this.itemSpace * (var1 - 1);
      var1 = var2;
      if (this.curvedEnabled) {
         var1 = (int)((double)(var2 * 2) / Math.PI);
      }

      var2 = this.getPaddingLeft();
      int var8 = this.getPaddingRight();
      int var10 = this.getPaddingTop();
      int var9 = this.getPaddingBottom();
      this.setMeasuredDimension(this.measureSize(var4, var5, var6 + var2 + var8), this.measureSize(var3, var7, var1 + var10 + var9));
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      this.rectDrawn.set(this.getPaddingLeft(), this.getPaddingTop(), this.getWidth() - this.getPaddingRight(), this.getHeight() - this.getPaddingBottom());
      this.wheelCenterXCoordinate = this.rectDrawn.centerX();
      this.wheelCenterYCoordinate = this.rectDrawn.centerY();
      this.computeDrawnCenterCoordinate();
      this.halfWheelHeight = this.rectDrawn.height() / 2;
      var1 = this.rectDrawn.height() / this.visibleItemCount;
      this.itemHeight = var1;
      this.halfItemHeight = var1 / 2;
      this.computeFlingLimitYCoordinate();
      this.computeIndicatorRect();
      this.computeCurrentItemRect();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.isEnabled()) {
         int var2 = var1.getAction();
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 == 3) {
                     this.handleActionCancel(var1);
                  }
               } else {
                  this.handleActionMove(var1);
               }
            } else {
               this.handleActionUp(var1);
            }
         } else {
            this.handleActionDown(var1);
         }
      }

      if (this.isClick) {
         this.performClick();
      }

      return true;
   }

   public boolean performClick() {
      return super.performClick();
   }

   public void run() {
      if (this.itemHeight != 0) {
         int var3 = this.getItemCount();
         if (var3 != 0) {
            int var1;
            int var2;
            OnWheelChangedListener var4;
            if (this.scroller.isFinished() && !this.isForceFinishScroll) {
               var2 = this.computePosition(var3);
               var1 = var2;
               if (var2 < 0) {
                  var1 = var2 + var3;
               }

               this.currentPosition = var1;
               var4 = this.onWheelChangedListener;
               if (var4 != null) {
                  var4.onWheelSelected(this, var1);
                  this.onWheelChangedListener.onWheelScrollStateChanged(this, 0);
               }

               this.postInvalidate();
            } else {
               if (this.scroller.computeScrollOffset()) {
                  var4 = this.onWheelChangedListener;
                  if (var4 != null) {
                     var4.onWheelScrollStateChanged(this, 2);
                  }

                  this.scrollOffsetYCoordinate = this.scroller.getCurrY();
                  var2 = this.computePosition(var3);
                  var1 = this.lastScrollPosition;
                  if (var1 != var2) {
                     if (var2 == 0 && var1 == var3 - 1) {
                        var4 = this.onWheelChangedListener;
                        if (var4 != null) {
                           var4.onWheelLoopFinished(this);
                        }
                     }

                     this.lastScrollPosition = var2;
                  }

                  this.postInvalidate();
                  this.handler.postDelayed(this, 16L);
               }

            }
         }
      }
   }

   public final void scrollTo(int var1) {
      int var2 = this.currentPosition;
      if (var1 != var2) {
         int var3 = this.scrollOffsetYCoordinate;
         ValueAnimator var4 = ValueAnimator.ofInt(new int[]{var3, (var2 - var1) * this.itemHeight + var3});
         var4.setDuration(300L);
         var4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            final WheelView this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0.scrollOffsetYCoordinate = (Integer)var1.getAnimatedValue();
               this.this$0.invalidate();
            }
         });
         var4.addListener(new AnimatorListenerAdapter(this, var1) {
            final WheelView this$0;
            final int val$position;

            {
               this.this$0 = var1;
               this.val$position = var2;
            }

            public void onAnimationEnd(Animator var1) {
               this.this$0.currentPosition = this.val$position;
            }
         });
         var4.start();
      }
   }

   public void setAtmosphericEnabled(boolean var1) {
      this.atmosphericEnabled = var1;
      this.invalidate();
   }

   public void setCurtainColor(int var1) {
      this.curtainColor = var1;
      this.invalidate();
   }

   public void setCurtainEnabled(boolean var1) {
      this.curtainEnabled = var1;
      this.computeCurrentItemRect();
      this.invalidate();
   }

   public void setCurvedEnabled(boolean var1) {
      this.curvedEnabled = var1;
      this.requestLayout();
      this.invalidate();
   }

   public void setCurvedMaxAngle(int var1) {
      this.curvedMaxAngle = var1;
      this.requestLayout();
      this.invalidate();
   }

   public void setCyclicEnabled(boolean var1) {
      this.cyclicEnabled = var1;
      this.computeFlingLimitYCoordinate();
      this.invalidate();
   }

   public void setData(List<?> var1) {
      Object var2 = var1;
      if (var1 == null) {
         var2 = new ArrayList();
      }

      this.data = (List)var2;
      this.notifyDataSetChanged();
   }

   public void setDefaultPosition(int var1) {
      var1 = Math.max(Math.min(var1, this.getItemCount() - 1), 0);
      this.defaultItem = this.getItem(var1);
      this.defaultItemPosition = var1;
      this.currentPosition = var1;
      this.scrollOffsetYCoordinate = 0;
      this.computeFlingLimitYCoordinate();
      this.requestLayout();
      this.invalidate();
   }

   public void setDefaultValue(Object var1) {
      if (var1 != null) {
         int var2 = 0;

         for(Iterator var4 = this.data.iterator(); var4.hasNext(); ++var2) {
            Object var3 = var4.next();
            if (var3.equals(var1) || var3 instanceof TextProvider && ((TextProvider)var3).provideText().equals(var1)) {
               break;
            }
         }

         this.setDefaultPosition(var2);
      }
   }

   public void setFormatter(WheelFormatter var1) {
      this.formatter = var1;
   }

   public void setIndicatorColor(int var1) {
      this.indicatorColor = var1;
      this.invalidate();
   }

   public void setIndicatorEnabled(boolean var1) {
      this.indicatorEnabled = var1;
      this.computeIndicatorRect();
      this.invalidate();
   }

   public void setIndicatorSize(float var1) {
      this.indicatorSize = var1;
      this.computeIndicatorRect();
      this.invalidate();
   }

   public void setItemSpace(int var1) {
      this.itemSpace = var1;
      this.requestLayout();
      this.invalidate();
   }

   public void setMaxWidthText(String var1) {
      Objects.requireNonNull(var1, "Maximum width text can not be null!");
      this.maxWidthText = var1;
      this.computeTextWidthAndHeight();
      this.requestLayout();
      this.invalidate();
   }

   public void setOnWheelChangedListener(OnWheelChangedListener var1) {
      this.onWheelChangedListener = var1;
   }

   public void setSameWidthEnabled(boolean var1) {
      this.sameWidthEnabled = var1;
      this.computeTextWidthAndHeight();
      this.requestLayout();
      this.invalidate();
   }

   public void setSelectedTextColor(int var1) {
      this.textColorSelected = var1;
      this.computeCurrentItemRect();
      this.invalidate();
   }

   public void setStyle(int var1) {
      if (this.attrs != null) {
         this.initAttrs(this.getContext(), this.attrs, R.attr.WheelStyle, var1);
         this.requestLayout();
         this.invalidate();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Please use ");
         var2.append(this.getClass().getSimpleName());
         var2.append(" in xml");
         throw new RuntimeException(var2.toString());
      }
   }

   public void setTextAlign(int var1) {
      this.textAlign = var1;
      this.updatePaintTextAlign();
      this.computeDrawnCenterCoordinate();
      this.invalidate();
   }

   public void setTextColor(int var1) {
      this.textColor = var1;
      this.invalidate();
   }

   public void setTextSize(int var1) {
      this.textSize = var1;
      this.paint.setTextSize((float)var1);
      this.computeTextWidthAndHeight();
      this.requestLayout();
      this.invalidate();
   }

   public void setTypeface(Typeface var1) {
      Paint var2 = this.paint;
      if (var2 != null && var1 != null) {
         var2.setTypeface(var1);
         this.computeTextWidthAndHeight();
         this.requestLayout();
         this.invalidate();
      }

   }

   public void setVisibleItemCount(int var1) {
      this.visibleItemCount = var1;
      this.updateVisibleItemCount();
      this.requestLayout();
   }
}
