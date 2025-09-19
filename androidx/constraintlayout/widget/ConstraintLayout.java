package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.HashMap;

public class ConstraintLayout extends ViewGroup {
   private static final boolean DEBUG = false;
   private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
   public static final int DESIGN_INFO_ID = 0;
   private static final boolean MEASURE = false;
   private static final String TAG = "ConstraintLayout";
   private static final boolean USE_CONSTRAINTS_HELPER = true;
   public static final String VERSION = "ConstraintLayout-2.0.4";
   SparseArray<View> mChildrenByIds = new SparseArray();
   private ArrayList<ConstraintHelper> mConstraintHelpers = new ArrayList(4);
   protected ConstraintLayoutStates mConstraintLayoutSpec = null;
   private ConstraintSet mConstraintSet = null;
   private int mConstraintSetId = -1;
   private ConstraintsChangedListener mConstraintsChangedListener;
   private HashMap<String, Integer> mDesignIds = new HashMap();
   protected boolean mDirtyHierarchy = true;
   private int mLastMeasureHeight = -1;
   int mLastMeasureHeightMode = 0;
   int mLastMeasureHeightSize = -1;
   private int mLastMeasureWidth = -1;
   int mLastMeasureWidthMode = 0;
   int mLastMeasureWidthSize = -1;
   protected ConstraintWidgetContainer mLayoutWidget = new ConstraintWidgetContainer();
   private int mMaxHeight = Integer.MAX_VALUE;
   private int mMaxWidth = Integer.MAX_VALUE;
   Measurer mMeasurer = new Measurer(this, this);
   private Metrics mMetrics;
   private int mMinHeight = 0;
   private int mMinWidth = 0;
   private int mOnMeasureHeightMeasureSpec = 0;
   private int mOnMeasureWidthMeasureSpec = 0;
   private int mOptimizationLevel = 257;
   private SparseArray<ConstraintWidget> mTempMapIdToWidget = new SparseArray();

   public ConstraintLayout(Context var1) {
      super(var1);
      this.init((AttributeSet)null, 0, 0);
   }

   public ConstraintLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var2, 0, 0);
   }

   public ConstraintLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var2, var3, 0);
   }

   public ConstraintLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.init(var2, var3, var4);
   }

   private int getPaddingWidth() {
      int var2 = this.getPaddingLeft();
      int var1 = 0;
      var2 = Math.max(0, var2) + Math.max(0, this.getPaddingRight());
      if (android.os.Build.VERSION.SDK_INT >= 17) {
         var1 = Math.max(0, this.getPaddingStart());
         var1 += Math.max(0, this.getPaddingEnd());
      }

      if (var1 > 0) {
         var2 = var1;
      }

      return var2;
   }

   private final ConstraintWidget getTargetWidget(int var1) {
      if (var1 == 0) {
         return this.mLayoutWidget;
      } else {
         View var3 = (View)this.mChildrenByIds.get(var1);
         View var2 = var3;
         if (var3 == null) {
            var3 = this.findViewById(var1);
            var2 = var3;
            if (var3 != null) {
               var2 = var3;
               if (var3 != this) {
                  var2 = var3;
                  if (var3.getParent() == this) {
                     this.onViewAdded(var3);
                     var2 = var3;
                  }
               }
            }
         }

         if (var2 == this) {
            return this.mLayoutWidget;
         } else {
            ConstraintWidget var4;
            if (var2 == null) {
               var4 = null;
            } else {
               var4 = ((LayoutParams)var2.getLayoutParams()).widget;
            }

            return var4;
         }
      }
   }

   private void init(AttributeSet var1, int var2, int var3) {
      this.mLayoutWidget.setCompanionWidget(this);
      this.mLayoutWidget.setMeasurer(this.mMeasurer);
      this.mChildrenByIds.put(this.getId(), this);
      this.mConstraintSet = null;
      if (var1 != null) {
         TypedArray var8 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_Layout, var2, var3);
         var3 = var8.getIndexCount();

         for(var2 = 0; var2 < var3; ++var2) {
            int var4 = var8.getIndex(var2);
            if (var4 == R.styleable.ConstraintLayout_Layout_android_minWidth) {
               this.mMinWidth = var8.getDimensionPixelOffset(var4, this.mMinWidth);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_minHeight) {
               this.mMinHeight = var8.getDimensionPixelOffset(var4, this.mMinHeight);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_maxWidth) {
               this.mMaxWidth = var8.getDimensionPixelOffset(var4, this.mMaxWidth);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_maxHeight) {
               this.mMaxHeight = var8.getDimensionPixelOffset(var4, this.mMaxHeight);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
               this.mOptimizationLevel = var8.getInt(var4, this.mOptimizationLevel);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_layoutDescription) {
               var4 = var8.getResourceId(var4, 0);
               if (var4 != 0) {
                  try {
                     this.parseLayoutDescription(var4);
                  } catch (Resources.NotFoundException var7) {
                     this.mConstraintLayoutSpec = null;
                  }
               }
            } else if (var4 == R.styleable.ConstraintLayout_Layout_constraintSet) {
               var4 = var8.getResourceId(var4, 0);

               try {
                  ConstraintSet var5 = new ConstraintSet();
                  this.mConstraintSet = var5;
                  var5.load(this.getContext(), var4);
               } catch (Resources.NotFoundException var6) {
                  this.mConstraintSet = null;
               }

               this.mConstraintSetId = var4;
            }
         }

         var8.recycle();
      }

      this.mLayoutWidget.setOptimizationLevel(this.mOptimizationLevel);
   }

   private void markHierarchyDirty() {
      this.mDirtyHierarchy = true;
      this.mLastMeasureWidth = -1;
      this.mLastMeasureHeight = -1;
      this.mLastMeasureWidthSize = -1;
      this.mLastMeasureHeightSize = -1;
      this.mLastMeasureWidthMode = 0;
      this.mLastMeasureHeightMode = 0;
   }

   private void setChildrenConstraints() {
      boolean var4 = this.isInEditMode();
      int var2 = this.getChildCount();

      int var1;
      ConstraintWidget var5;
      for(var1 = 0; var1 < var2; ++var1) {
         var5 = this.getViewWidget(this.getChildAt(var1));
         if (var5 != null) {
            var5.reset();
         }
      }

      int var3;
      if (var4) {
         for(var1 = 0; var1 < var2; ++var1) {
            View var7 = this.getChildAt(var1);

            String var6;
            boolean var10001;
            try {
               var6 = this.getResources().getResourceName(var7.getId());
               this.setDesignInformation(0, var6, var7.getId());
               var3 = var6.indexOf(47);
            } catch (Resources.NotFoundException var10) {
               var10001 = false;
               continue;
            }

            String var11 = var6;
            if (var3 != -1) {
               try {
                  var11 = var6.substring(var3 + 1);
               } catch (Resources.NotFoundException var9) {
                  var10001 = false;
                  continue;
               }
            }

            try {
               this.getTargetWidget(var7.getId()).setDebugName(var11);
            } catch (Resources.NotFoundException var8) {
               var10001 = false;
            }
         }
      }

      View var12;
      if (this.mConstraintSetId != -1) {
         for(var1 = 0; var1 < var2; ++var1) {
            var12 = this.getChildAt(var1);
            if (var12.getId() == this.mConstraintSetId && var12 instanceof Constraints) {
               this.mConstraintSet = ((Constraints)var12).getConstraintSet();
            }
         }
      }

      ConstraintSet var14 = this.mConstraintSet;
      if (var14 != null) {
         var14.applyToInternal(this, true);
      }

      this.mLayoutWidget.removeAllChildren();
      var3 = this.mConstraintHelpers.size();
      if (var3 > 0) {
         for(var1 = 0; var1 < var3; ++var1) {
            ((ConstraintHelper)this.mConstraintHelpers.get(var1)).updatePreLayout(this);
         }
      }

      for(var1 = 0; var1 < var2; ++var1) {
         var12 = this.getChildAt(var1);
         if (var12 instanceof Placeholder) {
            ((Placeholder)var12).updatePreLayout(this);
         }
      }

      this.mTempMapIdToWidget.clear();
      this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
      this.mTempMapIdToWidget.put(this.getId(), this.mLayoutWidget);

      View var13;
      for(var1 = 0; var1 < var2; ++var1) {
         var13 = this.getChildAt(var1);
         var5 = this.getViewWidget(var13);
         this.mTempMapIdToWidget.put(var13.getId(), var5);
      }

      for(var1 = 0; var1 < var2; ++var1) {
         var13 = this.getChildAt(var1);
         var5 = this.getViewWidget(var13);
         if (var5 != null) {
            LayoutParams var15 = (LayoutParams)var13.getLayoutParams();
            this.mLayoutWidget.add(var5);
            this.applyConstraintsFromLayoutParams(var4, var13, var5, var15, this.mTempMapIdToWidget);
         }
      }

   }

   private boolean updateHierarchy() {
      int var2 = this.getChildCount();
      boolean var4 = false;
      int var1 = 0;

      boolean var3;
      while(true) {
         var3 = var4;
         if (var1 >= var2) {
            break;
         }

         if (this.getChildAt(var1).isLayoutRequested()) {
            var3 = true;
            break;
         }

         ++var1;
      }

      if (var3) {
         this.setChildrenConstraints();
      }

      return var3;
   }

   public void addView(View var1, int var2, ViewGroup.LayoutParams var3) {
      super.addView(var1, var2, var3);
      if (android.os.Build.VERSION.SDK_INT < 14) {
         this.onViewAdded(var1);
      }

   }

   protected void applyConstraintsFromLayoutParams(boolean var1, View var2, ConstraintWidget var3, LayoutParams var4, SparseArray<ConstraintWidget> var5) {
      var4.validate();
      var4.helped = false;
      var3.setVisibility(var2.getVisibility());
      if (var4.isInPlaceholder) {
         var3.setInPlaceholder(true);
         var3.setVisibility(8);
      }

      var3.setCompanionWidget(var2);
      if (var2 instanceof ConstraintHelper) {
         ((ConstraintHelper)var2).resolveRtl(var3, this.mLayoutWidget.isRtl());
      }

      float var6;
      int var7;
      int var8;
      if (var4.isGuideline) {
         androidx.constraintlayout.solver.widgets.Guideline var16 = (androidx.constraintlayout.solver.widgets.Guideline)var3;
         var7 = var4.resolvedGuideBegin;
         var8 = var4.resolvedGuideEnd;
         var6 = var4.resolvedGuidePercent;
         if (android.os.Build.VERSION.SDK_INT < 17) {
            var7 = var4.guideBegin;
            var8 = var4.guideEnd;
            var6 = var4.guidePercent;
         }

         if (var6 != -1.0F) {
            var16.setGuidePercent(var6);
         } else if (var7 != -1) {
            var16.setGuideBegin(var7);
         } else if (var8 != -1) {
            var16.setGuideEnd(var8);
         }
      } else {
         var7 = var4.resolvedLeftToLeft;
         int var12 = var4.resolvedLeftToRight;
         int var11 = var4.resolvedRightToLeft;
         int var9 = var4.resolvedRightToRight;
         var8 = var4.resolveGoneLeftMargin;
         int var10 = var4.resolveGoneRightMargin;
         var6 = var4.resolvedHorizontalBias;
         if (android.os.Build.VERSION.SDK_INT < 17) {
            var9 = var4.leftToLeft;
            var10 = var4.leftToRight;
            var11 = var4.rightToLeft;
            int var14 = var4.rightToRight;
            int var13 = var4.goneLeftMargin;
            var12 = var4.goneRightMargin;
            var6 = var4.horizontalBias;
            var7 = var9;
            var8 = var10;
            if (var9 == -1) {
               var7 = var9;
               var8 = var10;
               if (var10 == -1) {
                  if (var4.startToStart != -1) {
                     var7 = var4.startToStart;
                     var8 = var10;
                  } else {
                     var7 = var9;
                     var8 = var10;
                     if (var4.startToEnd != -1) {
                        var8 = var4.startToEnd;
                        var7 = var9;
                     }
                  }
               }
            }

            var10 = var11;
            var9 = var14;
            if (var11 == -1) {
               var10 = var11;
               var9 = var14;
               if (var14 == -1) {
                  if (var4.endToStart != -1) {
                     var10 = var4.endToStart;
                     var9 = var14;
                  } else {
                     var10 = var11;
                     var9 = var14;
                     if (var4.endToEnd != -1) {
                        var9 = var4.endToEnd;
                        var10 = var11;
                     }
                  }
               }
            }

            var11 = var10;
            var10 = var12;
            var12 = var8;
            var8 = var13;
         }

         ConstraintWidget var17;
         if (var4.circleConstraint != -1) {
            var17 = (ConstraintWidget)var5.get(var4.circleConstraint);
            if (var17 != null) {
               var3.connectCircularConstraint(var17, var4.circleAngle, var4.circleRadius);
            }
         } else {
            if (var7 != -1) {
               var17 = (ConstraintWidget)var5.get(var7);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.LEFT, var17, ConstraintAnchor.Type.LEFT, var4.leftMargin, var8);
               }
            } else if (var12 != -1) {
               var17 = (ConstraintWidget)var5.get(var12);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.LEFT, var17, ConstraintAnchor.Type.RIGHT, var4.leftMargin, var8);
               }
            }

            if (var11 != -1) {
               var17 = (ConstraintWidget)var5.get(var11);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.RIGHT, var17, ConstraintAnchor.Type.LEFT, var4.rightMargin, var10);
               }
            } else if (var9 != -1) {
               var17 = (ConstraintWidget)var5.get(var9);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.RIGHT, var17, ConstraintAnchor.Type.RIGHT, var4.rightMargin, var10);
               }
            }

            if (var4.topToTop != -1) {
               var17 = (ConstraintWidget)var5.get(var4.topToTop);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.TOP, var17, ConstraintAnchor.Type.TOP, var4.topMargin, var4.goneTopMargin);
               }
            } else if (var4.topToBottom != -1) {
               var17 = (ConstraintWidget)var5.get(var4.topToBottom);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.TOP, var17, ConstraintAnchor.Type.BOTTOM, var4.topMargin, var4.goneTopMargin);
               }
            }

            if (var4.bottomToTop != -1) {
               var17 = (ConstraintWidget)var5.get(var4.bottomToTop);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.BOTTOM, var17, ConstraintAnchor.Type.TOP, var4.bottomMargin, var4.goneBottomMargin);
               }
            } else if (var4.bottomToBottom != -1) {
               var17 = (ConstraintWidget)var5.get(var4.bottomToBottom);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.BOTTOM, var17, ConstraintAnchor.Type.BOTTOM, var4.bottomMargin, var4.goneBottomMargin);
               }
            }

            if (var4.baselineToBaseline != -1) {
               View var15 = (View)this.mChildrenByIds.get(var4.baselineToBaseline);
               var17 = (ConstraintWidget)var5.get(var4.baselineToBaseline);
               if (var17 != null && var15 != null && var15.getLayoutParams() instanceof LayoutParams) {
                  LayoutParams var18 = (LayoutParams)var15.getLayoutParams();
                  var4.needsBaseline = true;
                  var18.needsBaseline = true;
                  var3.getAnchor(ConstraintAnchor.Type.BASELINE).connect(var17.getAnchor(ConstraintAnchor.Type.BASELINE), 0, -1, true);
                  var3.setHasBaseline(true);
                  var18.widget.setHasBaseline(true);
                  var3.getAnchor(ConstraintAnchor.Type.TOP).reset();
                  var3.getAnchor(ConstraintAnchor.Type.BOTTOM).reset();
               }
            }

            if (var6 >= 0.0F) {
               var3.setHorizontalBiasPercent(var6);
            }

            if (var4.verticalBias >= 0.0F) {
               var3.setVerticalBiasPercent(var4.verticalBias);
            }
         }

         if (var1 && (var4.editorAbsoluteX != -1 || var4.editorAbsoluteY != -1)) {
            var3.setOrigin(var4.editorAbsoluteX, var4.editorAbsoluteY);
         }

         if (!var4.horizontalDimensionFixed) {
            if (var4.width == -1) {
               if (var4.constrainedWidth) {
                  var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               } else {
                  var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
               }

               var3.getAnchor(ConstraintAnchor.Type.LEFT).mMargin = var4.leftMargin;
               var3.getAnchor(ConstraintAnchor.Type.RIGHT).mMargin = var4.rightMargin;
            } else {
               var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               var3.setWidth(0);
            }
         } else {
            var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            var3.setWidth(var4.width);
            if (var4.width == -2) {
               var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
         }

         if (!var4.verticalDimensionFixed) {
            if (var4.height == -1) {
               if (var4.constrainedHeight) {
                  var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               } else {
                  var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
               }

               var3.getAnchor(ConstraintAnchor.Type.TOP).mMargin = var4.topMargin;
               var3.getAnchor(ConstraintAnchor.Type.BOTTOM).mMargin = var4.bottomMargin;
            } else {
               var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               var3.setHeight(0);
            }
         } else {
            var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            var3.setHeight(var4.height);
            if (var4.height == -2) {
               var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
         }

         var3.setDimensionRatio(var4.dimensionRatio);
         var3.setHorizontalWeight(var4.horizontalWeight);
         var3.setVerticalWeight(var4.verticalWeight);
         var3.setHorizontalChainStyle(var4.horizontalChainStyle);
         var3.setVerticalChainStyle(var4.verticalChainStyle);
         var3.setHorizontalMatchStyle(var4.matchConstraintDefaultWidth, var4.matchConstraintMinWidth, var4.matchConstraintMaxWidth, var4.matchConstraintPercentWidth);
         var3.setVerticalMatchStyle(var4.matchConstraintDefaultHeight, var4.matchConstraintMinHeight, var4.matchConstraintMaxHeight, var4.matchConstraintPercentHeight);
      }

   }

   protected boolean checkLayoutParams(ViewGroup.LayoutParams var1) {
      return var1 instanceof LayoutParams;
   }

   protected void dispatchDraw(Canvas var1) {
      ArrayList var14 = this.mConstraintHelpers;
      int var8;
      int var9;
      if (var14 != null) {
         var9 = var14.size();
         if (var9 > 0) {
            for(var8 = 0; var8 < var9; ++var8) {
               ((ConstraintHelper)this.mConstraintHelpers.get(var8)).updatePreDraw(this);
            }
         }
      }

      super.dispatchDraw(var1);
      if (this.isInEditMode()) {
         var9 = this.getChildCount();
         float var2 = (float)this.getWidth();
         float var5 = (float)this.getHeight();

         for(var8 = 0; var8 < var9; ++var8) {
            View var15 = this.getChildAt(var8);
            if (var15.getVisibility() != 8) {
               Object var16 = var15.getTag();
               if (var16 != null && var16 instanceof String) {
                  String[] var17 = ((String)var16).split(",");
                  if (var17.length == 4) {
                     int var10 = Integer.parseInt(var17[0]);
                     int var13 = Integer.parseInt(var17[1]);
                     int var12 = Integer.parseInt(var17[2]);
                     int var11 = Integer.parseInt(var17[3]);
                     var10 = (int)((float)var10 / 1080.0F * var2);
                     var13 = (int)((float)var13 / 1920.0F * var5);
                     var12 = (int)((float)var12 / 1080.0F * var2);
                     var11 = (int)((float)var11 / 1920.0F * var5);
                     Paint var18 = new Paint();
                     var18.setColor(-65536);
                     float var7 = (float)var10;
                     float var6 = (float)var13;
                     float var3 = (float)(var10 + var12);
                     var1.drawLine(var7, var6, var3, var6, var18);
                     float var4 = (float)(var13 + var11);
                     var1.drawLine(var3, var6, var3, var4, var18);
                     var1.drawLine(var3, var4, var7, var4, var18);
                     var1.drawLine(var7, var4, var7, var6, var18);
                     var18.setColor(-16711936);
                     var1.drawLine(var7, var6, var3, var4, var18);
                     var1.drawLine(var7, var4, var3, var6, var18);
                  }
               }
            }
         }
      }

   }

   public void fillMetrics(Metrics var1) {
      this.mMetrics = var1;
      this.mLayoutWidget.fillMetrics(var1);
   }

   public void forceLayout() {
      this.markHierarchyDirty();
      super.forceLayout();
   }

   protected LayoutParams generateDefaultLayoutParams() {
      return new LayoutParams(-2, -2);
   }

   protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams var1) {
      return new LayoutParams(var1);
   }

   public LayoutParams generateLayoutParams(AttributeSet var1) {
      return new LayoutParams(this.getContext(), var1);
   }

   public Object getDesignInformation(int var1, Object var2) {
      if (var1 == 0 && var2 instanceof String) {
         String var3 = (String)var2;
         HashMap var4 = this.mDesignIds;
         if (var4 != null && var4.containsKey(var3)) {
            return this.mDesignIds.get(var3);
         }
      }

      return null;
   }

   public int getMaxHeight() {
      return this.mMaxHeight;
   }

   public int getMaxWidth() {
      return this.mMaxWidth;
   }

   public int getMinHeight() {
      return this.mMinHeight;
   }

   public int getMinWidth() {
      return this.mMinWidth;
   }

   public int getOptimizationLevel() {
      return this.mLayoutWidget.getOptimizationLevel();
   }

   public View getViewById(int var1) {
      return (View)this.mChildrenByIds.get(var1);
   }

   public final ConstraintWidget getViewWidget(View var1) {
      if (var1 == this) {
         return this.mLayoutWidget;
      } else {
         ConstraintWidget var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = ((LayoutParams)var1.getLayoutParams()).widget;
         }

         return var2;
      }
   }

   protected boolean isRtl() {
      int var1 = android.os.Build.VERSION.SDK_INT;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 17) {
         boolean var4;
         if ((this.getContext().getApplicationInfo().flags & 4194304) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         var2 = var3;
         if (var4) {
            var2 = var3;
            if (1 == this.getLayoutDirection()) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public void loadLayoutDescription(int var1) {
      if (var1 != 0) {
         try {
            ConstraintLayoutStates var2 = new ConstraintLayoutStates(this.getContext(), this, var1);
            this.mConstraintLayoutSpec = var2;
         } catch (Resources.NotFoundException var3) {
            this.mConstraintLayoutSpec = null;
         }
      } else {
         this.mConstraintLayoutSpec = null;
      }

   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      var4 = this.getChildCount();
      var1 = this.isInEditMode();
      byte var12 = 0;

      for(var2 = 0; var2 < var4; ++var2) {
         View var9 = this.getChildAt(var2);
         LayoutParams var10 = (LayoutParams)var9.getLayoutParams();
         ConstraintWidget var11 = var10.widget;
         if ((var9.getVisibility() != 8 || var10.isGuideline || var10.isHelper || var10.isVirtualGroup || var1) && !var10.isInPlaceholder) {
            int var7 = var11.getX();
            int var8 = var11.getY();
            var5 = var11.getWidth() + var7;
            int var6 = var11.getHeight() + var8;
            var9.layout(var7, var8, var5, var6);
            if (var9 instanceof Placeholder) {
               var9 = ((Placeholder)var9).getContent();
               if (var9 != null) {
                  var9.setVisibility(0);
                  var9.layout(var7, var8, var5, var6);
               }
            }
         }
      }

      var4 = this.mConstraintHelpers.size();
      if (var4 > 0) {
         for(var2 = var12; var2 < var4; ++var2) {
            ((ConstraintHelper)this.mConstraintHelpers.get(var2)).updatePostLayout(this);
         }
      }

   }

   protected void onMeasure(int var1, int var2) {
      int var3;
      if (!this.mDirtyHierarchy) {
         int var4 = this.getChildCount();

         for(var3 = 0; var3 < var4; ++var3) {
            if (this.getChildAt(var3).isLayoutRequested()) {
               this.mDirtyHierarchy = true;
               break;
            }
         }
      }

      if (!this.mDirtyHierarchy) {
         var3 = this.mOnMeasureWidthMeasureSpec;
         if (var3 == var1 && this.mOnMeasureHeightMeasureSpec == var2) {
            this.resolveMeasuredDimension(var1, var2, this.mLayoutWidget.getWidth(), this.mLayoutWidget.getHeight(), this.mLayoutWidget.isWidthMeasuredTooSmall(), this.mLayoutWidget.isHeightMeasuredTooSmall());
            return;
         }

         if (var3 == var1 && MeasureSpec.getMode(var1) == 1073741824 && MeasureSpec.getMode(var2) == Integer.MIN_VALUE && MeasureSpec.getMode(this.mOnMeasureHeightMeasureSpec) == Integer.MIN_VALUE && MeasureSpec.getSize(var2) >= this.mLayoutWidget.getHeight()) {
            this.mOnMeasureWidthMeasureSpec = var1;
            this.mOnMeasureHeightMeasureSpec = var2;
            this.resolveMeasuredDimension(var1, var2, this.mLayoutWidget.getWidth(), this.mLayoutWidget.getHeight(), this.mLayoutWidget.isWidthMeasuredTooSmall(), this.mLayoutWidget.isHeightMeasuredTooSmall());
            return;
         }
      }

      this.mOnMeasureWidthMeasureSpec = var1;
      this.mOnMeasureHeightMeasureSpec = var2;
      this.mLayoutWidget.setRtl(this.isRtl());
      if (this.mDirtyHierarchy) {
         this.mDirtyHierarchy = false;
         if (this.updateHierarchy()) {
            this.mLayoutWidget.updateHierarchy();
         }
      }

      this.resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, var1, var2);
      this.resolveMeasuredDimension(var1, var2, this.mLayoutWidget.getWidth(), this.mLayoutWidget.getHeight(), this.mLayoutWidget.isWidthMeasuredTooSmall(), this.mLayoutWidget.isHeightMeasuredTooSmall());
   }

   public void onViewAdded(View var1) {
      if (android.os.Build.VERSION.SDK_INT >= 14) {
         super.onViewAdded(var1);
      }

      ConstraintWidget var2 = this.getViewWidget(var1);
      if (var1 instanceof Guideline && !(var2 instanceof androidx.constraintlayout.solver.widgets.Guideline)) {
         LayoutParams var3 = (LayoutParams)var1.getLayoutParams();
         var3.widget = new androidx.constraintlayout.solver.widgets.Guideline();
         var3.isGuideline = true;
         ((androidx.constraintlayout.solver.widgets.Guideline)var3.widget).setOrientation(var3.orientation);
      }

      if (var1 instanceof ConstraintHelper) {
         ConstraintHelper var4 = (ConstraintHelper)var1;
         var4.validateParams();
         ((LayoutParams)var1.getLayoutParams()).isHelper = true;
         if (!this.mConstraintHelpers.contains(var4)) {
            this.mConstraintHelpers.add(var4);
         }
      }

      this.mChildrenByIds.put(var1.getId(), var1);
      this.mDirtyHierarchy = true;
   }

   public void onViewRemoved(View var1) {
      if (android.os.Build.VERSION.SDK_INT >= 14) {
         super.onViewRemoved(var1);
      }

      this.mChildrenByIds.remove(var1.getId());
      ConstraintWidget var2 = this.getViewWidget(var1);
      this.mLayoutWidget.remove(var2);
      this.mConstraintHelpers.remove(var1);
      this.mDirtyHierarchy = true;
   }

   protected void parseLayoutDescription(int var1) {
      this.mConstraintLayoutSpec = new ConstraintLayoutStates(this.getContext(), this, var1);
   }

   public void removeView(View var1) {
      super.removeView(var1);
      if (android.os.Build.VERSION.SDK_INT < 14) {
         this.onViewRemoved(var1);
      }

   }

   public void requestLayout() {
      this.markHierarchyDirty();
      super.requestLayout();
   }

   protected void resolveMeasuredDimension(int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      int var7 = this.mMeasurer.paddingHeight;
      var3 += this.mMeasurer.paddingWidth;
      var4 += var7;
      if (android.os.Build.VERSION.SDK_INT >= 11) {
         var1 = resolveSizeAndState(var3, var1, 0);
         var3 = resolveSizeAndState(var4, var2, 0);
         var2 = Math.min(this.mMaxWidth, var1 & 16777215);
         var3 = Math.min(this.mMaxHeight, var3 & 16777215);
         var1 = var2;
         if (var5) {
            var1 = var2 | 16777216;
         }

         var2 = var3;
         if (var6) {
            var2 = var3 | 16777216;
         }

         this.setMeasuredDimension(var1, var2);
         this.mLastMeasureWidth = var1;
         this.mLastMeasureHeight = var2;
      } else {
         this.setMeasuredDimension(var3, var4);
         this.mLastMeasureWidth = var3;
         this.mLastMeasureHeight = var4;
      }

   }

   protected void resolveSystem(ConstraintWidgetContainer var1, int var2, int var3, int var4) {
      int var6 = MeasureSpec.getMode(var3);
      int var11 = MeasureSpec.getSize(var3);
      int var5 = MeasureSpec.getMode(var4);
      int var9 = MeasureSpec.getSize(var4);
      int var7 = Math.max(0, this.getPaddingTop());
      int var12 = Math.max(0, this.getPaddingBottom());
      int var8 = var7 + var12;
      int var10 = this.getPaddingWidth();
      this.mMeasurer.captureLayoutInfos(var3, var4, var7, var12, var10, var8);
      if (android.os.Build.VERSION.SDK_INT >= 17) {
         var3 = Math.max(0, this.getPaddingStart());
         var4 = Math.max(0, this.getPaddingEnd());
         if (var3 <= 0 && var4 <= 0) {
            var3 = Math.max(0, this.getPaddingLeft());
         } else if (this.isRtl()) {
            var3 = var4;
         }
      } else {
         var3 = Math.max(0, this.getPaddingLeft());
      }

      var4 = var11 - var10;
      var8 = var9 - var8;
      this.setSelfDimensionBehaviour(var1, var6, var4, var5, var8);
      var1.measure(var2, var6, var4, var5, var8, this.mLastMeasureWidth, this.mLastMeasureHeight, var3, var7);
   }

   public void setConstraintSet(ConstraintSet var1) {
      this.mConstraintSet = var1;
   }

   public void setDesignInformation(int var1, Object var2, Object var3) {
      if (var1 == 0 && var2 instanceof String && var3 instanceof Integer) {
         if (this.mDesignIds == null) {
            this.mDesignIds = new HashMap();
         }

         String var4 = (String)var2;
         var1 = var4.indexOf("/");
         String var5 = var4;
         if (var1 != -1) {
            var5 = var4.substring(var1 + 1);
         }

         var1 = (Integer)var3;
         this.mDesignIds.put(var5, var1);
      }

   }

   public void setId(int var1) {
      this.mChildrenByIds.remove(this.getId());
      super.setId(var1);
      this.mChildrenByIds.put(this.getId(), this);
   }

   public void setMaxHeight(int var1) {
      if (var1 != this.mMaxHeight) {
         this.mMaxHeight = var1;
         this.requestLayout();
      }
   }

   public void setMaxWidth(int var1) {
      if (var1 != this.mMaxWidth) {
         this.mMaxWidth = var1;
         this.requestLayout();
      }
   }

   public void setMinHeight(int var1) {
      if (var1 != this.mMinHeight) {
         this.mMinHeight = var1;
         this.requestLayout();
      }
   }

   public void setMinWidth(int var1) {
      if (var1 != this.mMinWidth) {
         this.mMinWidth = var1;
         this.requestLayout();
      }
   }

   public void setOnConstraintsChanged(ConstraintsChangedListener var1) {
      this.mConstraintsChangedListener = var1;
      ConstraintLayoutStates var2 = this.mConstraintLayoutSpec;
      if (var2 != null) {
         var2.setOnConstraintsChanged(var1);
      }

   }

   public void setOptimizationLevel(int var1) {
      this.mOptimizationLevel = var1;
      this.mLayoutWidget.setOptimizationLevel(var1);
   }

   protected void setSelfDimensionBehaviour(ConstraintWidgetContainer var1, int var2, int var3, int var4, int var5) {
      int var6 = this.mMeasurer.paddingHeight;
      int var7 = this.mMeasurer.paddingWidth;
      ConstraintWidget.DimensionBehaviour var9 = ConstraintWidget.DimensionBehaviour.FIXED;
      ConstraintWidget.DimensionBehaviour var10 = ConstraintWidget.DimensionBehaviour.FIXED;
      int var8 = this.getChildCount();
      ConstraintWidget.DimensionBehaviour var11;
      if (var2 != Integer.MIN_VALUE) {
         label44: {
            if (var2 != 0) {
               if (var2 == 1073741824) {
                  var3 = Math.min(this.mMaxWidth - var7, var3);
                  break label44;
               }
            } else {
               var11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
               var9 = var11;
               if (var8 == 0) {
                  var3 = Math.max(0, this.mMinWidth);
                  var9 = var11;
                  break label44;
               }
            }

            var3 = 0;
         }
      } else {
         var11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
         var9 = var11;
         if (var8 == 0) {
            var3 = Math.max(0, this.mMinWidth);
            var9 = var11;
         }
      }

      if (var4 != Integer.MIN_VALUE) {
         label37: {
            if (var4 != 0) {
               if (var4 == 1073741824) {
                  var5 = Math.min(this.mMaxHeight - var6, var5);
                  break label37;
               }
            } else {
               var11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
               var10 = var11;
               if (var8 == 0) {
                  var5 = Math.max(0, this.mMinHeight);
                  var10 = var11;
                  break label37;
               }
            }

            var5 = 0;
         }
      } else {
         var11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
         var10 = var11;
         if (var8 == 0) {
            var5 = Math.max(0, this.mMinHeight);
            var10 = var11;
         }
      }

      if (var3 != var1.getWidth() || var5 != var1.getHeight()) {
         var1.invalidateMeasures();
      }

      var1.setX(0);
      var1.setY(0);
      var1.setMaxWidth(this.mMaxWidth - var7);
      var1.setMaxHeight(this.mMaxHeight - var6);
      var1.setMinWidth(0);
      var1.setMinHeight(0);
      var1.setHorizontalDimensionBehaviour(var9);
      var1.setWidth(var3);
      var1.setVerticalDimensionBehaviour(var10);
      var1.setHeight(var5);
      var1.setMinWidth(this.mMinWidth - var7);
      var1.setMinHeight(this.mMinHeight - var6);
   }

   public void setState(int var1, int var2, int var3) {
      ConstraintLayoutStates var4 = this.mConstraintLayoutSpec;
      if (var4 != null) {
         var4.updateConstraints(var1, (float)var2, (float)var3);
      }

   }

   public boolean shouldDelayChildPressedState() {
      return false;
   }

   public static class LayoutParams extends ViewGroup.MarginLayoutParams {
      public static final int BASELINE = 5;
      public static final int BOTTOM = 4;
      public static final int CHAIN_PACKED = 2;
      public static final int CHAIN_SPREAD = 0;
      public static final int CHAIN_SPREAD_INSIDE = 1;
      public static final int END = 7;
      public static final int HORIZONTAL = 0;
      public static final int LEFT = 1;
      public static final int MATCH_CONSTRAINT = 0;
      public static final int MATCH_CONSTRAINT_PERCENT = 2;
      public static final int MATCH_CONSTRAINT_SPREAD = 0;
      public static final int MATCH_CONSTRAINT_WRAP = 1;
      public static final int PARENT_ID = 0;
      public static final int RIGHT = 2;
      public static final int START = 6;
      public static final int TOP = 3;
      public static final int UNSET = -1;
      public static final int VERTICAL = 1;
      public int baselineToBaseline = -1;
      public int bottomToBottom = -1;
      public int bottomToTop = -1;
      public float circleAngle = 0.0F;
      public int circleConstraint = -1;
      public int circleRadius = 0;
      public boolean constrainedHeight = false;
      public boolean constrainedWidth = false;
      public String constraintTag = null;
      public String dimensionRatio = null;
      int dimensionRatioSide = 1;
      float dimensionRatioValue = 0.0F;
      public int editorAbsoluteX = -1;
      public int editorAbsoluteY = -1;
      public int endToEnd = -1;
      public int endToStart = -1;
      public int goneBottomMargin = -1;
      public int goneEndMargin = -1;
      public int goneLeftMargin = -1;
      public int goneRightMargin = -1;
      public int goneStartMargin = -1;
      public int goneTopMargin = -1;
      public int guideBegin = -1;
      public int guideEnd = -1;
      public float guidePercent = -1.0F;
      public boolean helped = false;
      public float horizontalBias = 0.5F;
      public int horizontalChainStyle = 0;
      boolean horizontalDimensionFixed = true;
      public float horizontalWeight = -1.0F;
      boolean isGuideline = false;
      boolean isHelper = false;
      boolean isInPlaceholder = false;
      boolean isVirtualGroup = false;
      public int leftToLeft = -1;
      public int leftToRight = -1;
      public int matchConstraintDefaultHeight = 0;
      public int matchConstraintDefaultWidth = 0;
      public int matchConstraintMaxHeight = 0;
      public int matchConstraintMaxWidth = 0;
      public int matchConstraintMinHeight = 0;
      public int matchConstraintMinWidth = 0;
      public float matchConstraintPercentHeight = 1.0F;
      public float matchConstraintPercentWidth = 1.0F;
      boolean needsBaseline = false;
      public int orientation = -1;
      int resolveGoneLeftMargin = -1;
      int resolveGoneRightMargin = -1;
      int resolvedGuideBegin;
      int resolvedGuideEnd;
      float resolvedGuidePercent;
      float resolvedHorizontalBias = 0.5F;
      int resolvedLeftToLeft = -1;
      int resolvedLeftToRight = -1;
      int resolvedRightToLeft = -1;
      int resolvedRightToRight = -1;
      public int rightToLeft = -1;
      public int rightToRight = -1;
      public int startToEnd = -1;
      public int startToStart = -1;
      public int topToBottom = -1;
      public int topToTop = -1;
      public float verticalBias = 0.5F;
      public int verticalChainStyle = 0;
      boolean verticalDimensionFixed = true;
      public float verticalWeight = -1.0F;
      ConstraintWidget widget = new ConstraintWidget();

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
         TypedArray var19 = var1.obtainStyledAttributes(var2, R.styleable.ConstraintLayout_Layout);
         int var7 = var19.getIndexCount();

         for(int var5 = 0; var5 < var7; ++var5) {
            int var6 = var19.getIndex(var5);
            int var8 = ConstraintLayout.LayoutParams.Table.map.get(var6);
            float var3;
            switch (var8) {
               case 1:
                  this.orientation = var19.getInt(var6, this.orientation);
                  continue;
               case 2:
                  var8 = var19.getResourceId(var6, this.circleConstraint);
                  this.circleConstraint = var8;
                  if (var8 == -1) {
                     this.circleConstraint = var19.getInt(var6, -1);
                  }
                  continue;
               case 3:
                  this.circleRadius = var19.getDimensionPixelSize(var6, this.circleRadius);
                  continue;
               case 4:
                  var3 = var19.getFloat(var6, this.circleAngle) % 360.0F;
                  this.circleAngle = var3;
                  if (var3 < 0.0F) {
                     this.circleAngle = (360.0F - var3) % 360.0F;
                  }
                  continue;
               case 5:
                  this.guideBegin = var19.getDimensionPixelOffset(var6, this.guideBegin);
                  continue;
               case 6:
                  this.guideEnd = var19.getDimensionPixelOffset(var6, this.guideEnd);
                  continue;
               case 7:
                  this.guidePercent = var19.getFloat(var6, this.guidePercent);
                  continue;
               case 8:
                  var8 = var19.getResourceId(var6, this.leftToLeft);
                  this.leftToLeft = var8;
                  if (var8 == -1) {
                     this.leftToLeft = var19.getInt(var6, -1);
                  }
                  continue;
               case 9:
                  var8 = var19.getResourceId(var6, this.leftToRight);
                  this.leftToRight = var8;
                  if (var8 == -1) {
                     this.leftToRight = var19.getInt(var6, -1);
                  }
                  continue;
               case 10:
                  var8 = var19.getResourceId(var6, this.rightToLeft);
                  this.rightToLeft = var8;
                  if (var8 == -1) {
                     this.rightToLeft = var19.getInt(var6, -1);
                  }
                  continue;
               case 11:
                  var8 = var19.getResourceId(var6, this.rightToRight);
                  this.rightToRight = var8;
                  if (var8 == -1) {
                     this.rightToRight = var19.getInt(var6, -1);
                  }
                  continue;
               case 12:
                  var8 = var19.getResourceId(var6, this.topToTop);
                  this.topToTop = var8;
                  if (var8 == -1) {
                     this.topToTop = var19.getInt(var6, -1);
                  }
                  continue;
               case 13:
                  var8 = var19.getResourceId(var6, this.topToBottom);
                  this.topToBottom = var8;
                  if (var8 == -1) {
                     this.topToBottom = var19.getInt(var6, -1);
                  }
                  continue;
               case 14:
                  var8 = var19.getResourceId(var6, this.bottomToTop);
                  this.bottomToTop = var8;
                  if (var8 == -1) {
                     this.bottomToTop = var19.getInt(var6, -1);
                  }
                  continue;
               case 15:
                  var8 = var19.getResourceId(var6, this.bottomToBottom);
                  this.bottomToBottom = var8;
                  if (var8 == -1) {
                     this.bottomToBottom = var19.getInt(var6, -1);
                  }
                  continue;
               case 16:
                  var8 = var19.getResourceId(var6, this.baselineToBaseline);
                  this.baselineToBaseline = var8;
                  if (var8 == -1) {
                     this.baselineToBaseline = var19.getInt(var6, -1);
                  }
                  continue;
               case 17:
                  var8 = var19.getResourceId(var6, this.startToEnd);
                  this.startToEnd = var8;
                  if (var8 == -1) {
                     this.startToEnd = var19.getInt(var6, -1);
                  }
                  continue;
               case 18:
                  var8 = var19.getResourceId(var6, this.startToStart);
                  this.startToStart = var8;
                  if (var8 == -1) {
                     this.startToStart = var19.getInt(var6, -1);
                  }
                  continue;
               case 19:
                  var8 = var19.getResourceId(var6, this.endToStart);
                  this.endToStart = var8;
                  if (var8 == -1) {
                     this.endToStart = var19.getInt(var6, -1);
                  }
                  continue;
               case 20:
                  var8 = var19.getResourceId(var6, this.endToEnd);
                  this.endToEnd = var8;
                  if (var8 == -1) {
                     this.endToEnd = var19.getInt(var6, -1);
                  }
                  continue;
               case 21:
                  this.goneLeftMargin = var19.getDimensionPixelSize(var6, this.goneLeftMargin);
                  continue;
               case 22:
                  this.goneTopMargin = var19.getDimensionPixelSize(var6, this.goneTopMargin);
                  continue;
               case 23:
                  this.goneRightMargin = var19.getDimensionPixelSize(var6, this.goneRightMargin);
                  continue;
               case 24:
                  this.goneBottomMargin = var19.getDimensionPixelSize(var6, this.goneBottomMargin);
                  continue;
               case 25:
                  this.goneStartMargin = var19.getDimensionPixelSize(var6, this.goneStartMargin);
                  continue;
               case 26:
                  this.goneEndMargin = var19.getDimensionPixelSize(var6, this.goneEndMargin);
                  continue;
               case 27:
                  this.constrainedWidth = var19.getBoolean(var6, this.constrainedWidth);
                  continue;
               case 28:
                  this.constrainedHeight = var19.getBoolean(var6, this.constrainedHeight);
                  continue;
               case 29:
                  this.horizontalBias = var19.getFloat(var6, this.horizontalBias);
                  continue;
               case 30:
                  this.verticalBias = var19.getFloat(var6, this.verticalBias);
                  continue;
               case 31:
                  var6 = var19.getInt(var6, 0);
                  this.matchConstraintDefaultWidth = var6;
                  if (var6 == 1) {
                     Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                  }
                  continue;
               case 32:
                  var6 = var19.getInt(var6, 0);
                  this.matchConstraintDefaultHeight = var6;
                  if (var6 == 1) {
                     Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                  }
                  continue;
               case 33:
                  try {
                     this.matchConstraintMinWidth = var19.getDimensionPixelSize(var6, this.matchConstraintMinWidth);
                  } catch (Exception var14) {
                     if (var19.getInt(var6, this.matchConstraintMinWidth) == -2) {
                        this.matchConstraintMinWidth = -2;
                     }
                  }
                  continue;
               case 34:
                  try {
                     this.matchConstraintMaxWidth = var19.getDimensionPixelSize(var6, this.matchConstraintMaxWidth);
                  } catch (Exception var13) {
                     if (var19.getInt(var6, this.matchConstraintMaxWidth) == -2) {
                        this.matchConstraintMaxWidth = -2;
                     }
                  }
                  continue;
               case 35:
                  this.matchConstraintPercentWidth = Math.max(0.0F, var19.getFloat(var6, this.matchConstraintPercentWidth));
                  this.matchConstraintDefaultWidth = 2;
                  continue;
               case 36:
                  try {
                     this.matchConstraintMinHeight = var19.getDimensionPixelSize(var6, this.matchConstraintMinHeight);
                  } catch (Exception var12) {
                     if (var19.getInt(var6, this.matchConstraintMinHeight) == -2) {
                        this.matchConstraintMinHeight = -2;
                     }
                  }
                  continue;
               case 37:
                  try {
                     this.matchConstraintMaxHeight = var19.getDimensionPixelSize(var6, this.matchConstraintMaxHeight);
                  } catch (Exception var11) {
                     if (var19.getInt(var6, this.matchConstraintMaxHeight) == -2) {
                        this.matchConstraintMaxHeight = -2;
                     }
                  }
                  continue;
               case 38:
                  this.matchConstraintPercentHeight = Math.max(0.0F, var19.getFloat(var6, this.matchConstraintPercentHeight));
                  this.matchConstraintDefaultHeight = 2;
                  continue;
            }

            switch (var8) {
               case 44:
                  String var20 = var19.getString(var6);
                  this.dimensionRatio = var20;
                  this.dimensionRatioValue = Float.NaN;
                  this.dimensionRatioSide = -1;
                  if (var20 == null) {
                     break;
                  }

                  var8 = var20.length();
                  var6 = this.dimensionRatio.indexOf(44);
                  if (var6 > 0 && var6 < var8 - 1) {
                     var20 = this.dimensionRatio.substring(0, var6);
                     if (var20.equalsIgnoreCase("W")) {
                        this.dimensionRatioSide = 0;
                     } else if (var20.equalsIgnoreCase("H")) {
                        this.dimensionRatioSide = 1;
                     }

                     ++var6;
                  } else {
                     var6 = 0;
                  }

                  int var9 = this.dimensionRatio.indexOf(58);
                  boolean var10001;
                  if (var9 >= 0 && var9 < var8 - 1) {
                     String var10 = this.dimensionRatio.substring(var6, var9);
                     var20 = this.dimensionRatio.substring(var9 + 1);
                     if (var10.length() > 0 && var20.length() > 0) {
                        float var4;
                        try {
                           var4 = Float.parseFloat(var10);
                           var3 = Float.parseFloat(var20);
                        } catch (NumberFormatException var17) {
                           var10001 = false;
                           break;
                        }

                        if (var4 > 0.0F && var3 > 0.0F) {
                           try {
                              if (this.dimensionRatioSide == 1) {
                                 this.dimensionRatioValue = Math.abs(var3 / var4);
                                 break;
                              }
                           } catch (NumberFormatException var18) {
                              var10001 = false;
                              break;
                           }

                           try {
                              this.dimensionRatioValue = Math.abs(var4 / var3);
                           } catch (NumberFormatException var15) {
                              var10001 = false;
                           }
                        }
                     }
                  } else {
                     var20 = this.dimensionRatio.substring(var6);
                     if (var20.length() > 0) {
                        try {
                           this.dimensionRatioValue = Float.parseFloat(var20);
                        } catch (NumberFormatException var16) {
                           var10001 = false;
                        }
                     }
                  }
                  break;
               case 45:
                  this.horizontalWeight = var19.getFloat(var6, this.horizontalWeight);
                  break;
               case 46:
                  this.verticalWeight = var19.getFloat(var6, this.verticalWeight);
                  break;
               case 47:
                  this.horizontalChainStyle = var19.getInt(var6, 0);
                  break;
               case 48:
                  this.verticalChainStyle = var19.getInt(var6, 0);
                  break;
               case 49:
                  this.editorAbsoluteX = var19.getDimensionPixelOffset(var6, this.editorAbsoluteX);
                  break;
               case 50:
                  this.editorAbsoluteY = var19.getDimensionPixelOffset(var6, this.editorAbsoluteY);
                  break;
               case 51:
                  this.constraintTag = var19.getString(var6);
            }
         }

         var19.recycle();
         this.validate();
      }

      public LayoutParams(ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(LayoutParams var1) {
         super(var1);
         this.guideBegin = var1.guideBegin;
         this.guideEnd = var1.guideEnd;
         this.guidePercent = var1.guidePercent;
         this.leftToLeft = var1.leftToLeft;
         this.leftToRight = var1.leftToRight;
         this.rightToLeft = var1.rightToLeft;
         this.rightToRight = var1.rightToRight;
         this.topToTop = var1.topToTop;
         this.topToBottom = var1.topToBottom;
         this.bottomToTop = var1.bottomToTop;
         this.bottomToBottom = var1.bottomToBottom;
         this.baselineToBaseline = var1.baselineToBaseline;
         this.circleConstraint = var1.circleConstraint;
         this.circleRadius = var1.circleRadius;
         this.circleAngle = var1.circleAngle;
         this.startToEnd = var1.startToEnd;
         this.startToStart = var1.startToStart;
         this.endToStart = var1.endToStart;
         this.endToEnd = var1.endToEnd;
         this.goneLeftMargin = var1.goneLeftMargin;
         this.goneTopMargin = var1.goneTopMargin;
         this.goneRightMargin = var1.goneRightMargin;
         this.goneBottomMargin = var1.goneBottomMargin;
         this.goneStartMargin = var1.goneStartMargin;
         this.goneEndMargin = var1.goneEndMargin;
         this.horizontalBias = var1.horizontalBias;
         this.verticalBias = var1.verticalBias;
         this.dimensionRatio = var1.dimensionRatio;
         this.dimensionRatioValue = var1.dimensionRatioValue;
         this.dimensionRatioSide = var1.dimensionRatioSide;
         this.horizontalWeight = var1.horizontalWeight;
         this.verticalWeight = var1.verticalWeight;
         this.horizontalChainStyle = var1.horizontalChainStyle;
         this.verticalChainStyle = var1.verticalChainStyle;
         this.constrainedWidth = var1.constrainedWidth;
         this.constrainedHeight = var1.constrainedHeight;
         this.matchConstraintDefaultWidth = var1.matchConstraintDefaultWidth;
         this.matchConstraintDefaultHeight = var1.matchConstraintDefaultHeight;
         this.matchConstraintMinWidth = var1.matchConstraintMinWidth;
         this.matchConstraintMaxWidth = var1.matchConstraintMaxWidth;
         this.matchConstraintMinHeight = var1.matchConstraintMinHeight;
         this.matchConstraintMaxHeight = var1.matchConstraintMaxHeight;
         this.matchConstraintPercentWidth = var1.matchConstraintPercentWidth;
         this.matchConstraintPercentHeight = var1.matchConstraintPercentHeight;
         this.editorAbsoluteX = var1.editorAbsoluteX;
         this.editorAbsoluteY = var1.editorAbsoluteY;
         this.orientation = var1.orientation;
         this.horizontalDimensionFixed = var1.horizontalDimensionFixed;
         this.verticalDimensionFixed = var1.verticalDimensionFixed;
         this.needsBaseline = var1.needsBaseline;
         this.isGuideline = var1.isGuideline;
         this.resolvedLeftToLeft = var1.resolvedLeftToLeft;
         this.resolvedLeftToRight = var1.resolvedLeftToRight;
         this.resolvedRightToLeft = var1.resolvedRightToLeft;
         this.resolvedRightToRight = var1.resolvedRightToRight;
         this.resolveGoneLeftMargin = var1.resolveGoneLeftMargin;
         this.resolveGoneRightMargin = var1.resolveGoneRightMargin;
         this.resolvedHorizontalBias = var1.resolvedHorizontalBias;
         this.constraintTag = var1.constraintTag;
         this.widget = var1.widget;
      }

      public String getConstraintTag() {
         return this.constraintTag;
      }

      public ConstraintWidget getConstraintWidget() {
         return this.widget;
      }

      public void reset() {
         ConstraintWidget var1 = this.widget;
         if (var1 != null) {
            var1.reset();
         }

      }

      public void resolveLayoutDirection(int var1) {
         boolean var4;
         int var5;
         int var6;
         int var7;
         boolean var10;
         label120: {
            var5 = this.leftMargin;
            var6 = this.rightMargin;
            var7 = android.os.Build.VERSION.SDK_INT;
            var4 = false;
            if (var7 >= 17) {
               super.resolveLayoutDirection(var1);
               if (1 == this.getLayoutDirection()) {
                  var10 = true;
                  break label120;
               }
            }

            var10 = false;
         }

         this.resolvedRightToLeft = -1;
         this.resolvedRightToRight = -1;
         this.resolvedLeftToLeft = -1;
         this.resolvedLeftToRight = -1;
         this.resolveGoneLeftMargin = -1;
         this.resolveGoneRightMargin = -1;
         this.resolveGoneLeftMargin = this.goneLeftMargin;
         this.resolveGoneRightMargin = this.goneRightMargin;
         float var3 = this.horizontalBias;
         this.resolvedHorizontalBias = var3;
         var7 = this.guideBegin;
         this.resolvedGuideBegin = var7;
         int var8 = this.guideEnd;
         this.resolvedGuideEnd = var8;
         float var2 = this.guidePercent;
         this.resolvedGuidePercent = var2;
         if (var10) {
            label113: {
               var1 = this.startToEnd;
               if (var1 != -1) {
                  this.resolvedRightToLeft = var1;
               } else {
                  int var9 = this.startToStart;
                  var10 = var4;
                  if (var9 == -1) {
                     break label113;
                  }

                  this.resolvedRightToRight = var9;
               }

               var10 = true;
            }

            int var11 = this.endToStart;
            if (var11 != -1) {
               this.resolvedLeftToRight = var11;
               var10 = true;
            }

            var11 = this.endToEnd;
            if (var11 != -1) {
               this.resolvedLeftToLeft = var11;
               var10 = true;
            }

            var11 = this.goneStartMargin;
            if (var11 != -1) {
               this.resolveGoneRightMargin = var11;
            }

            var11 = this.goneEndMargin;
            if (var11 != -1) {
               this.resolveGoneLeftMargin = var11;
            }

            if (var10) {
               this.resolvedHorizontalBias = 1.0F - var3;
            }

            if (this.isGuideline && this.orientation == 1) {
               if (var2 != -1.0F) {
                  this.resolvedGuidePercent = 1.0F - var2;
                  this.resolvedGuideBegin = -1;
                  this.resolvedGuideEnd = -1;
               } else if (var7 != -1) {
                  this.resolvedGuideEnd = var7;
                  this.resolvedGuideBegin = -1;
                  this.resolvedGuidePercent = -1.0F;
               } else if (var8 != -1) {
                  this.resolvedGuideBegin = var8;
                  this.resolvedGuideEnd = -1;
                  this.resolvedGuidePercent = -1.0F;
               }
            }
         } else {
            var1 = this.startToEnd;
            if (var1 != -1) {
               this.resolvedLeftToRight = var1;
            }

            var1 = this.startToStart;
            if (var1 != -1) {
               this.resolvedLeftToLeft = var1;
            }

            var1 = this.endToStart;
            if (var1 != -1) {
               this.resolvedRightToLeft = var1;
            }

            var1 = this.endToEnd;
            if (var1 != -1) {
               this.resolvedRightToRight = var1;
            }

            var1 = this.goneStartMargin;
            if (var1 != -1) {
               this.resolveGoneLeftMargin = var1;
            }

            var1 = this.goneEndMargin;
            if (var1 != -1) {
               this.resolveGoneRightMargin = var1;
            }
         }

         if (this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
            var1 = this.rightToLeft;
            if (var1 != -1) {
               this.resolvedRightToLeft = var1;
               if (this.rightMargin <= 0 && var6 > 0) {
                  this.rightMargin = var6;
               }
            } else {
               var1 = this.rightToRight;
               if (var1 != -1) {
                  this.resolvedRightToRight = var1;
                  if (this.rightMargin <= 0 && var6 > 0) {
                     this.rightMargin = var6;
                  }
               }
            }

            var1 = this.leftToLeft;
            if (var1 != -1) {
               this.resolvedLeftToLeft = var1;
               if (this.leftMargin <= 0 && var5 > 0) {
                  this.leftMargin = var5;
               }
            } else {
               var1 = this.leftToRight;
               if (var1 != -1) {
                  this.resolvedLeftToRight = var1;
                  if (this.leftMargin <= 0 && var5 > 0) {
                     this.leftMargin = var5;
                  }
               }
            }
         }

      }

      public void setWidgetDebugName(String var1) {
         this.widget.setDebugName(var1);
      }

      public void validate() {
         this.isGuideline = false;
         this.horizontalDimensionFixed = true;
         this.verticalDimensionFixed = true;
         if (this.width == -2 && this.constrainedWidth) {
            this.horizontalDimensionFixed = false;
            if (this.matchConstraintDefaultWidth == 0) {
               this.matchConstraintDefaultWidth = 1;
            }
         }

         if (this.height == -2 && this.constrainedHeight) {
            this.verticalDimensionFixed = false;
            if (this.matchConstraintDefaultHeight == 0) {
               this.matchConstraintDefaultHeight = 1;
            }
         }

         if (this.width == 0 || this.width == -1) {
            this.horizontalDimensionFixed = false;
            if (this.width == 0 && this.matchConstraintDefaultWidth == 1) {
               this.width = -2;
               this.constrainedWidth = true;
            }
         }

         if (this.height == 0 || this.height == -1) {
            this.verticalDimensionFixed = false;
            if (this.height == 0 && this.matchConstraintDefaultHeight == 1) {
               this.height = -2;
               this.constrainedHeight = true;
            }
         }

         if (this.guidePercent != -1.0F || this.guideBegin != -1 || this.guideEnd != -1) {
            this.isGuideline = true;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            if (!(this.widget instanceof androidx.constraintlayout.solver.widgets.Guideline)) {
               this.widget = new androidx.constraintlayout.solver.widgets.Guideline();
            }

            ((androidx.constraintlayout.solver.widgets.Guideline)this.widget).setOrientation(this.orientation);
         }

      }

      private static class Table {
         public static final int ANDROID_ORIENTATION = 1;
         public static final int LAYOUT_CONSTRAINED_HEIGHT = 28;
         public static final int LAYOUT_CONSTRAINED_WIDTH = 27;
         public static final int LAYOUT_CONSTRAINT_BASELINE_CREATOR = 43;
         public static final int LAYOUT_CONSTRAINT_BASELINE_TO_BASELINE_OF = 16;
         public static final int LAYOUT_CONSTRAINT_BOTTOM_CREATOR = 42;
         public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_BOTTOM_OF = 15;
         public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_TOP_OF = 14;
         public static final int LAYOUT_CONSTRAINT_CIRCLE = 2;
         public static final int LAYOUT_CONSTRAINT_CIRCLE_ANGLE = 4;
         public static final int LAYOUT_CONSTRAINT_CIRCLE_RADIUS = 3;
         public static final int LAYOUT_CONSTRAINT_DIMENSION_RATIO = 44;
         public static final int LAYOUT_CONSTRAINT_END_TO_END_OF = 20;
         public static final int LAYOUT_CONSTRAINT_END_TO_START_OF = 19;
         public static final int LAYOUT_CONSTRAINT_GUIDE_BEGIN = 5;
         public static final int LAYOUT_CONSTRAINT_GUIDE_END = 6;
         public static final int LAYOUT_CONSTRAINT_GUIDE_PERCENT = 7;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_DEFAULT = 32;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_MAX = 37;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_MIN = 36;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_PERCENT = 38;
         public static final int LAYOUT_CONSTRAINT_HORIZONTAL_BIAS = 29;
         public static final int LAYOUT_CONSTRAINT_HORIZONTAL_CHAINSTYLE = 47;
         public static final int LAYOUT_CONSTRAINT_HORIZONTAL_WEIGHT = 45;
         public static final int LAYOUT_CONSTRAINT_LEFT_CREATOR = 39;
         public static final int LAYOUT_CONSTRAINT_LEFT_TO_LEFT_OF = 8;
         public static final int LAYOUT_CONSTRAINT_LEFT_TO_RIGHT_OF = 9;
         public static final int LAYOUT_CONSTRAINT_RIGHT_CREATOR = 41;
         public static final int LAYOUT_CONSTRAINT_RIGHT_TO_LEFT_OF = 10;
         public static final int LAYOUT_CONSTRAINT_RIGHT_TO_RIGHT_OF = 11;
         public static final int LAYOUT_CONSTRAINT_START_TO_END_OF = 17;
         public static final int LAYOUT_CONSTRAINT_START_TO_START_OF = 18;
         public static final int LAYOUT_CONSTRAINT_TAG = 51;
         public static final int LAYOUT_CONSTRAINT_TOP_CREATOR = 40;
         public static final int LAYOUT_CONSTRAINT_TOP_TO_BOTTOM_OF = 13;
         public static final int LAYOUT_CONSTRAINT_TOP_TO_TOP_OF = 12;
         public static final int LAYOUT_CONSTRAINT_VERTICAL_BIAS = 30;
         public static final int LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE = 48;
         public static final int LAYOUT_CONSTRAINT_VERTICAL_WEIGHT = 46;
         public static final int LAYOUT_CONSTRAINT_WIDTH_DEFAULT = 31;
         public static final int LAYOUT_CONSTRAINT_WIDTH_MAX = 34;
         public static final int LAYOUT_CONSTRAINT_WIDTH_MIN = 33;
         public static final int LAYOUT_CONSTRAINT_WIDTH_PERCENT = 35;
         public static final int LAYOUT_EDITOR_ABSOLUTEX = 49;
         public static final int LAYOUT_EDITOR_ABSOLUTEY = 50;
         public static final int LAYOUT_GONE_MARGIN_BOTTOM = 24;
         public static final int LAYOUT_GONE_MARGIN_END = 26;
         public static final int LAYOUT_GONE_MARGIN_LEFT = 21;
         public static final int LAYOUT_GONE_MARGIN_RIGHT = 23;
         public static final int LAYOUT_GONE_MARGIN_START = 25;
         public static final int LAYOUT_GONE_MARGIN_TOP = 22;
         public static final int UNUSED = 0;
         public static final SparseIntArray map;

         static {
            SparseIntArray var0 = new SparseIntArray();
            map = var0;
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
            var0.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
         }
      }
   }

   class Measurer implements BasicMeasure.Measurer {
      ConstraintLayout layout;
      int layoutHeightSpec;
      int layoutWidthSpec;
      int paddingBottom;
      int paddingHeight;
      int paddingTop;
      int paddingWidth;
      final ConstraintLayout this$0;

      public Measurer(ConstraintLayout var1, ConstraintLayout var2) {
         this.this$0 = var1;
         this.layout = var2;
      }

      private boolean isSimilarSpec(int var1, int var2, int var3) {
         if (var1 == var2) {
            return true;
         } else {
            int var4 = MeasureSpec.getMode(var1);
            MeasureSpec.getSize(var1);
            var1 = MeasureSpec.getMode(var2);
            var2 = MeasureSpec.getSize(var2);
            return var1 == 1073741824 && (var4 == Integer.MIN_VALUE || var4 == 0) && var3 == var2;
         }
      }

      public void captureLayoutInfos(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.paddingTop = var3;
         this.paddingBottom = var4;
         this.paddingWidth = var5;
         this.paddingHeight = var6;
         this.layoutWidthSpec = var1;
         this.layoutHeightSpec = var2;
      }

      public final void didMeasures() {
         int var3 = this.layout.getChildCount();
         byte var2 = 0;

         int var1;
         for(var1 = 0; var1 < var3; ++var1) {
            View var4 = this.layout.getChildAt(var1);
            if (var4 instanceof Placeholder) {
               ((Placeholder)var4).updatePostMeasure(this.layout);
            }
         }

         var3 = this.layout.mConstraintHelpers.size();
         if (var3 > 0) {
            for(var1 = var2; var1 < var3; ++var1) {
               ((ConstraintHelper)this.layout.mConstraintHelpers.get(var1)).updatePostMeasure(this.layout);
            }
         }

      }

      public final void measure(ConstraintWidget var1, BasicMeasure.Measure var2) {
         if (var1 != null) {
            if (var1.getVisibility() == 8 && !var1.isInPlaceholder()) {
               var2.measuredWidth = 0;
               var2.measuredHeight = 0;
               var2.measuredBaseline = 0;
            } else if (var1.getParent() != null) {
               ConstraintWidget.DimensionBehaviour var20 = var2.horizontalBehavior;
               ConstraintWidget.DimensionBehaviour var21 = var2.verticalBehavior;
               int var6 = var2.horizontalDimension;
               int var8 = var2.verticalDimension;
               int var7 = this.paddingTop + this.paddingBottom;
               int var4 = this.paddingWidth;
               View var19 = (View)var1.getCompanionWidget();
               int var5 = null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[var20.ordinal()];
               boolean var24;
               if (var5 != 1) {
                  if (var5 != 2) {
                     if (var5 != 3) {
                        if (var5 != 4) {
                           var4 = 0;
                        } else {
                           label322: {
                              var6 = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, var4, -2);
                              if (var1.mMatchConstraintDefaultWidth == 1) {
                                 var24 = true;
                              } else {
                                 var24 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) {
                                 var4 = var6;
                                 if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) {
                                    break label322;
                                 }
                              }

                              boolean var23;
                              if (var19.getMeasuredHeight() == var1.getHeight()) {
                                 var23 = true;
                              } else {
                                 var23 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS && var24 && (!var24 || !var23) && !(var19 instanceof Placeholder) && !var1.isResolvedHorizontally()) {
                                 var24 = false;
                              } else {
                                 var24 = true;
                              }

                              var4 = var6;
                              if (var24) {
                                 var4 = MeasureSpec.makeMeasureSpec(var1.getWidth(), 1073741824);
                              }
                           }
                        }
                     } else {
                        var4 = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, var4 + var1.getHorizontalMargin(), -1);
                     }
                  } else {
                     var4 = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, var4, -2);
                  }
               } else {
                  var4 = MeasureSpec.makeMeasureSpec(var6, 1073741824);
               }

               var5 = null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[var21.ordinal()];
               boolean var25;
               if (var5 != 1) {
                  if (var5 != 2) {
                     if (var5 != 3) {
                        if (var5 != 4) {
                           var5 = 0;
                        } else {
                           label323: {
                              var7 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, var7, -2);
                              if (var1.mMatchConstraintDefaultHeight == 1) {
                                 var25 = true;
                              } else {
                                 var25 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) {
                                 var5 = var7;
                                 if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) {
                                    break label323;
                                 }
                              }

                              if (var19.getMeasuredWidth() == var1.getWidth()) {
                                 var24 = true;
                              } else {
                                 var24 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS && var25 && (!var25 || !var24) && !(var19 instanceof Placeholder) && !var1.isResolvedVertically()) {
                                 var25 = false;
                              } else {
                                 var25 = true;
                              }

                              var5 = var7;
                              if (var25) {
                                 var5 = MeasureSpec.makeMeasureSpec(var1.getHeight(), 1073741824);
                              }
                           }
                        }
                     } else {
                        var5 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, var7 + var1.getVerticalMargin(), -1);
                     }
                  } else {
                     var5 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, var7, -2);
                  }
               } else {
                  var5 = MeasureSpec.makeMeasureSpec(var8, 1073741824);
               }

               ConstraintWidgetContainer var22 = (ConstraintWidgetContainer)var1.getParent();
               if (var22 != null && Optimizer.enabled(this.this$0.mOptimizationLevel, 256) && var19.getMeasuredWidth() == var1.getWidth() && var19.getMeasuredWidth() < var22.getWidth() && var19.getMeasuredHeight() == var1.getHeight() && var19.getMeasuredHeight() < var22.getHeight() && var19.getBaseline() == var1.getBaselineDistance() && !var1.isMeasureRequested()) {
                  if (this.isSimilarSpec(var1.getLastHorizontalMeasureSpec(), var4, var1.getWidth()) && this.isSimilarSpec(var1.getLastVerticalMeasureSpec(), var5, var1.getHeight())) {
                     var25 = true;
                  } else {
                     var25 = false;
                  }

                  if (var25) {
                     var2.measuredWidth = var1.getWidth();
                     var2.measuredHeight = var1.getHeight();
                     var2.measuredBaseline = var1.getBaselineDistance();
                     return;
                  }
               }

               if (var20 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var25 = true;
               } else {
                  var25 = false;
               }

               boolean var26;
               if (var21 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var26 = true;
               } else {
                  var26 = false;
               }

               boolean var10;
               if (var21 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var21 != ConstraintWidget.DimensionBehaviour.FIXED) {
                  var10 = false;
               } else {
                  var10 = true;
               }

               boolean var11;
               if (var20 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var20 != ConstraintWidget.DimensionBehaviour.FIXED) {
                  var11 = false;
               } else {
                  var11 = true;
               }

               boolean var12;
               if (var25 && var1.mDimensionRatio > 0.0F) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               boolean var13;
               if (var26 && var1.mDimensionRatio > 0.0F) {
                  var13 = true;
               } else {
                  var13 = false;
               }

               if (var19 != null) {
                  LayoutParams var29 = (LayoutParams)var19.getLayoutParams();
                  int var9;
                  int var27;
                  if (var2.measureStrategy != BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS && var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS && var25 && var1.mMatchConstraintDefaultWidth == 0 && var26 && var1.mMatchConstraintDefaultHeight == 0) {
                     var6 = 0;
                     var9 = 0;
                     var27 = 0;
                  } else {
                     label321: {
                        if (var19 instanceof VirtualLayout && var1 instanceof androidx.constraintlayout.solver.widgets.VirtualLayout) {
                           androidx.constraintlayout.solver.widgets.VirtualLayout var28 = (androidx.constraintlayout.solver.widgets.VirtualLayout)var1;
                           ((VirtualLayout)var19).onMeasure(var28, var4, var5);
                        } else {
                           var19.measure(var4, var5);
                        }

                        var1.setLastMeasureSpec(var4, var5);
                        int var15 = var19.getMeasuredWidth();
                        int var14 = var19.getMeasuredHeight();
                        int var16 = var19.getBaseline();
                        if (var1.mMatchConstraintMinWidth > 0) {
                           var7 = Math.max(var1.mMatchConstraintMinWidth, var15);
                        } else {
                           var7 = var15;
                        }

                        var6 = var7;
                        if (var1.mMatchConstraintMaxWidth > 0) {
                           var6 = Math.min(var1.mMatchConstraintMaxWidth, var7);
                        }

                        if (var1.mMatchConstraintMinHeight > 0) {
                           var7 = Math.max(var1.mMatchConstraintMinHeight, var14);
                        } else {
                           var7 = var14;
                        }

                        var9 = var7;
                        if (var1.mMatchConstraintMaxHeight > 0) {
                           var9 = Math.min(var1.mMatchConstraintMaxHeight, var7);
                        }

                        var8 = var6;
                        var7 = var9;
                        if (!Optimizer.enabled(this.this$0.mOptimizationLevel, 1)) {
                           float var3;
                           if (var12 && var10) {
                              var3 = var1.mDimensionRatio;
                              var8 = (int)((float)var9 * var3 + 0.5F);
                              var7 = var9;
                           } else {
                              var8 = var6;
                              var7 = var9;
                              if (var13) {
                                 var8 = var6;
                                 var7 = var9;
                                 if (var11) {
                                    var3 = var1.mDimensionRatio;
                                    var7 = (int)((float)var6 / var3 + 0.5F);
                                    var8 = var6;
                                 }
                              }
                           }
                        }

                        if (var15 == var8) {
                           var6 = var16;
                           var9 = var8;
                           var27 = var7;
                           if (var14 == var7) {
                              break label321;
                           }
                        }

                        if (var15 != var8) {
                           var4 = MeasureSpec.makeMeasureSpec(var8, 1073741824);
                        }

                        if (var14 != var7) {
                           var5 = MeasureSpec.makeMeasureSpec(var7, 1073741824);
                        }

                        var19.measure(var4, var5);
                        var1.setLastMeasureSpec(var4, var5);
                        var9 = var19.getMeasuredWidth();
                        var27 = var19.getMeasuredHeight();
                        var6 = var19.getBaseline();
                     }
                  }

                  boolean var17;
                  if (var6 != -1) {
                     var17 = true;
                  } else {
                     var17 = false;
                  }

                  boolean var18;
                  if (var9 == var2.horizontalDimension && var27 == var2.verticalDimension) {
                     var18 = false;
                  } else {
                     var18 = true;
                  }

                  var2.measuredNeedsSolverPass = var18;
                  if (var29.needsBaseline) {
                     var17 = true;
                  }

                  if (var17 && var6 != -1 && var1.getBaselineDistance() != var6) {
                     var2.measuredNeedsSolverPass = true;
                  }

                  var2.measuredWidth = var9;
                  var2.measuredHeight = var27;
                  var2.measuredHasBaseline = var17;
                  var2.measuredBaseline = var6;
               }
            }
         }
      }
   }
}
