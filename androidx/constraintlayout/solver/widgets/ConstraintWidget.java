package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.ChainRun;
import androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintWidget {
   public static final int ANCHOR_BASELINE = 4;
   public static final int ANCHOR_BOTTOM = 3;
   public static final int ANCHOR_LEFT = 0;
   public static final int ANCHOR_RIGHT = 1;
   public static final int ANCHOR_TOP = 2;
   private static final boolean AUTOTAG_CENTER = false;
   public static final int BOTH = 2;
   public static final int CHAIN_PACKED = 2;
   public static final int CHAIN_SPREAD = 0;
   public static final int CHAIN_SPREAD_INSIDE = 1;
   public static float DEFAULT_BIAS;
   static final int DIMENSION_HORIZONTAL = 0;
   static final int DIMENSION_VERTICAL = 1;
   protected static final int DIRECT = 2;
   public static final int GONE = 8;
   public static final int HORIZONTAL = 0;
   public static final int INVISIBLE = 4;
   public static final int MATCH_CONSTRAINT_PERCENT = 2;
   public static final int MATCH_CONSTRAINT_RATIO = 3;
   public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
   public static final int MATCH_CONSTRAINT_SPREAD = 0;
   public static final int MATCH_CONSTRAINT_WRAP = 1;
   protected static final int SOLVER = 1;
   public static final int UNKNOWN = -1;
   private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
   public static final int VERTICAL = 1;
   public static final int VISIBLE = 0;
   private static final int WRAP = -2;
   private boolean OPTIMIZE_WRAP;
   private boolean OPTIMIZE_WRAP_ON_RESOLVED;
   private boolean hasBaseline;
   public ChainRun horizontalChainRun;
   public int horizontalGroup;
   public HorizontalWidgetRun horizontalRun;
   private boolean inPlaceholder;
   public boolean[] isTerminalWidget;
   protected ArrayList<ConstraintAnchor> mAnchors;
   public ConstraintAnchor mBaseline;
   int mBaselineDistance;
   public ConstraintAnchor mBottom;
   boolean mBottomHasCentered;
   public ConstraintAnchor mCenter;
   ConstraintAnchor mCenterX;
   ConstraintAnchor mCenterY;
   private float mCircleConstraintAngle;
   private Object mCompanionWidget;
   private int mContainerItemSkip;
   private String mDebugName;
   public float mDimensionRatio;
   protected int mDimensionRatioSide;
   int mDistToBottom;
   int mDistToLeft;
   int mDistToRight;
   int mDistToTop;
   boolean mGroupsToSolver;
   int mHeight;
   float mHorizontalBiasPercent;
   boolean mHorizontalChainFixedPosition;
   int mHorizontalChainStyle;
   ConstraintWidget mHorizontalNextWidget;
   public int mHorizontalResolution;
   boolean mHorizontalWrapVisited;
   private boolean mInVirtuaLayout;
   public boolean mIsHeightWrapContent;
   private boolean[] mIsInBarrier;
   public boolean mIsWidthWrapContent;
   private int mLastHorizontalMeasureSpec;
   private int mLastVerticalMeasureSpec;
   public ConstraintAnchor mLeft;
   boolean mLeftHasCentered;
   public ConstraintAnchor[] mListAnchors;
   public DimensionBehaviour[] mListDimensionBehaviors;
   protected ConstraintWidget[] mListNextMatchConstraintsWidget;
   public int mMatchConstraintDefaultHeight;
   public int mMatchConstraintDefaultWidth;
   public int mMatchConstraintMaxHeight;
   public int mMatchConstraintMaxWidth;
   public int mMatchConstraintMinHeight;
   public int mMatchConstraintMinWidth;
   public float mMatchConstraintPercentHeight;
   public float mMatchConstraintPercentWidth;
   private int[] mMaxDimension;
   private boolean mMeasureRequested;
   protected int mMinHeight;
   protected int mMinWidth;
   protected ConstraintWidget[] mNextChainWidget;
   protected int mOffsetX;
   protected int mOffsetY;
   public ConstraintWidget mParent;
   int mRelX;
   int mRelY;
   float mResolvedDimensionRatio;
   int mResolvedDimensionRatioSide;
   boolean mResolvedHasRatio;
   public int[] mResolvedMatchConstraintDefault;
   public ConstraintAnchor mRight;
   boolean mRightHasCentered;
   public ConstraintAnchor mTop;
   boolean mTopHasCentered;
   private String mType;
   float mVerticalBiasPercent;
   boolean mVerticalChainFixedPosition;
   int mVerticalChainStyle;
   ConstraintWidget mVerticalNextWidget;
   public int mVerticalResolution;
   boolean mVerticalWrapVisited;
   private int mVisibility;
   public float[] mWeight;
   int mWidth;
   protected int mX;
   protected int mY;
   public boolean measured;
   private boolean resolvedHorizontal;
   private boolean resolvedVertical;
   public WidgetRun[] run;
   public ChainRun verticalChainRun;
   public int verticalGroup;
   public VerticalWidgetRun verticalRun;

   public ConstraintWidget() {
      this.measured = false;
      this.run = new WidgetRun[2];
      this.horizontalRun = null;
      this.verticalRun = null;
      this.isTerminalWidget = new boolean[]{(boolean)1, (boolean)1};
      this.mResolvedHasRatio = false;
      this.mMeasureRequested = true;
      this.OPTIMIZE_WRAP = false;
      this.OPTIMIZE_WRAP_ON_RESOLVED = true;
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mResolvedMatchConstraintDefault = new int[2];
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMaxWidth = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintMinHeight = 0;
      this.mMatchConstraintMaxHeight = 0;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
      this.mCircleConstraintAngle = 0.0F;
      this.hasBaseline = false;
      this.mInVirtuaLayout = false;
      this.mLastHorizontalMeasureSpec = 0;
      this.mLastVerticalMeasureSpec = 0;
      this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
      this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
      this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
      this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
      this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
      this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
      this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
      ConstraintAnchor var2 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
      this.mCenter = var2;
      this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, var2};
      this.mAnchors = new ArrayList();
      this.mIsInBarrier = new boolean[2];
      this.mListDimensionBehaviors = new DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED};
      this.mParent = null;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mRelX = 0;
      this.mRelY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      float var1 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var1;
      this.mVerticalBiasPercent = var1;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mDebugName = null;
      this.mType = null;
      this.mGroupsToSolver = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mWeight = new float[]{-1.0F, -1.0F};
      this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
      this.mNextChainWidget = new ConstraintWidget[]{null, null};
      this.mHorizontalNextWidget = null;
      this.mVerticalNextWidget = null;
      this.horizontalGroup = -1;
      this.verticalGroup = -1;
      this.addAnchors();
   }

   public ConstraintWidget(int var1, int var2) {
      this(0, 0, var1, var2);
   }

   public ConstraintWidget(int var1, int var2, int var3, int var4) {
      this.measured = false;
      this.run = new WidgetRun[2];
      this.horizontalRun = null;
      this.verticalRun = null;
      this.isTerminalWidget = new boolean[]{(boolean)1, (boolean)1};
      this.mResolvedHasRatio = false;
      this.mMeasureRequested = true;
      this.OPTIMIZE_WRAP = false;
      this.OPTIMIZE_WRAP_ON_RESOLVED = true;
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mResolvedMatchConstraintDefault = new int[2];
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMaxWidth = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintMinHeight = 0;
      this.mMatchConstraintMaxHeight = 0;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
      this.mCircleConstraintAngle = 0.0F;
      this.hasBaseline = false;
      this.mInVirtuaLayout = false;
      this.mLastHorizontalMeasureSpec = 0;
      this.mLastVerticalMeasureSpec = 0;
      this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
      this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
      this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
      this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
      this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
      this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
      this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
      ConstraintAnchor var6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
      this.mCenter = var6;
      this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, var6};
      this.mAnchors = new ArrayList();
      this.mIsInBarrier = new boolean[2];
      this.mListDimensionBehaviors = new DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED};
      this.mParent = null;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mRelX = 0;
      this.mRelY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      float var5 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var5;
      this.mVerticalBiasPercent = var5;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mDebugName = null;
      this.mType = null;
      this.mGroupsToSolver = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mWeight = new float[]{-1.0F, -1.0F};
      this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
      this.mNextChainWidget = new ConstraintWidget[]{null, null};
      this.mHorizontalNextWidget = null;
      this.mVerticalNextWidget = null;
      this.horizontalGroup = -1;
      this.verticalGroup = -1;
      this.mX = var1;
      this.mY = var2;
      this.mWidth = var3;
      this.mHeight = var4;
      this.addAnchors();
   }

   public ConstraintWidget(String var1) {
      this.measured = false;
      this.run = new WidgetRun[2];
      this.horizontalRun = null;
      this.verticalRun = null;
      this.isTerminalWidget = new boolean[]{(boolean)1, (boolean)1};
      this.mResolvedHasRatio = false;
      this.mMeasureRequested = true;
      this.OPTIMIZE_WRAP = false;
      this.OPTIMIZE_WRAP_ON_RESOLVED = true;
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mResolvedMatchConstraintDefault = new int[2];
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMaxWidth = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintMinHeight = 0;
      this.mMatchConstraintMaxHeight = 0;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
      this.mCircleConstraintAngle = 0.0F;
      this.hasBaseline = false;
      this.mInVirtuaLayout = false;
      this.mLastHorizontalMeasureSpec = 0;
      this.mLastVerticalMeasureSpec = 0;
      this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
      this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
      this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
      this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
      this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
      this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
      this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
      ConstraintAnchor var3 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
      this.mCenter = var3;
      this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, var3};
      this.mAnchors = new ArrayList();
      this.mIsInBarrier = new boolean[2];
      this.mListDimensionBehaviors = new DimensionBehaviour[]{ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED};
      this.mParent = null;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mRelX = 0;
      this.mRelY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      float var2 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var2;
      this.mVerticalBiasPercent = var2;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mDebugName = null;
      this.mType = null;
      this.mGroupsToSolver = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mWeight = new float[]{-1.0F, -1.0F};
      this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
      this.mNextChainWidget = new ConstraintWidget[]{null, null};
      this.mHorizontalNextWidget = null;
      this.mVerticalNextWidget = null;
      this.horizontalGroup = -1;
      this.verticalGroup = -1;
      this.addAnchors();
      this.setDebugName(var1);
   }

   public ConstraintWidget(String var1, int var2, int var3) {
      this(var2, var3);
      this.setDebugName(var1);
   }

   public ConstraintWidget(String var1, int var2, int var3, int var4, int var5) {
      this(var2, var3, var4, var5);
      this.setDebugName(var1);
   }

   private void addAnchors() {
      this.mAnchors.add(this.mLeft);
      this.mAnchors.add(this.mTop);
      this.mAnchors.add(this.mRight);
      this.mAnchors.add(this.mBottom);
      this.mAnchors.add(this.mCenterX);
      this.mAnchors.add(this.mCenterY);
      this.mAnchors.add(this.mCenter);
      this.mAnchors.add(this.mBaseline);
   }

   private void applyConstraints(LinearSystem var1, boolean var2, boolean var3, boolean var4, boolean var5, SolverVariable var6, SolverVariable var7, DimensionBehaviour var8, boolean var9, ConstraintAnchor var10, ConstraintAnchor var11, int var12, int var13, int var14, int var15, float var16, boolean var17, boolean var18, boolean var19, boolean var20, boolean var21, int var22, int var23, int var24, int var25, float var26, boolean var27) {
      SolverVariable var38 = var1.createObjectVariable(var10);
      SolverVariable var35 = var1.createObjectVariable(var11);
      SolverVariable var39 = var1.createObjectVariable(var10.getTarget());
      SolverVariable var37 = var1.createObjectVariable(var11.getTarget());
      if (LinearSystem.getMetrics() != null) {
         Metrics var36 = LinearSystem.getMetrics();
         ++var36.nonresolvedWidgets;
      }

      byte var32 = var10.isConnected();
      boolean var33 = var11.isConnected();
      boolean var34 = this.mCenter.isConnected();
      int var28;
      if (var33) {
         var28 = var32 + 1;
      } else {
         var28 = var32;
      }

      int var31 = var28;
      if (var34) {
         var31 = var28 + 1;
      }

      int var30;
      if (var17) {
         var30 = 3;
      } else {
         var30 = var22;
      }

      var22 = null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintWidget$DimensionBehaviour[var8.ordinal()];
      boolean var51;
      if (var22 != 1 && var22 != 2 && var22 != 3 && var22 == 4 && var30 != 4) {
         var51 = true;
      } else {
         var51 = false;
      }

      if (this.mVisibility == 8) {
         var13 = 0;
         var51 = false;
      }

      if (var27) {
         if (var32 == 0 && !var33 && !var34) {
            var1.addEquality(var38, var12);
         } else if (var32 != 0 && !var33) {
            var1.addEquality(var38, var39, var10.getMargin(), 8);
         }
      }

      boolean var29;
      boolean var54;
      label544: {
         label595: {
            if (!var51) {
               if (var9) {
                  var1.addEquality(var35, var38, 0, 3);
                  if (var14 > 0) {
                     var1.addGreaterThan(var35, var38, var14, 8);
                  }

                  if (var15 < Integer.MAX_VALUE) {
                     var1.addLowerThan(var35, var38, var15, 8);
                  }
               } else {
                  var1.addEquality(var35, var38, var13, 8);
               }

               var12 = var24;
               var15 = var25;
            } else {
               if (var31 != 2 && !var17 && (var30 == 1 || var30 == 0)) {
                  var13 = Math.max(var24, var13);
                  var12 = var13;
                  if (var25 > 0) {
                     var12 = Math.min(var25, var13);
                  }

                  var1.addEquality(var35, var38, var12, 8);
                  var12 = var24;
                  var15 = var25;
                  var29 = false;
                  break label595;
               }

               if (var24 == -2) {
                  var12 = var13;
               } else {
                  var12 = var24;
               }

               if (var25 == -2) {
                  var15 = var13;
               } else {
                  var15 = var25;
               }

               var24 = var13;
               if (var13 > 0) {
                  var24 = var13;
                  if (var30 != 1) {
                     var24 = 0;
                  }
               }

               var13 = var24;
               if (var12 > 0) {
                  var1.addGreaterThan(var35, var38, var12, 8);
                  var13 = Math.max(var24, var12);
               }

               if (var15 > 0) {
                  if (var3 && var30 == 1) {
                     var54 = false;
                  } else {
                     var54 = true;
                  }

                  if (var54) {
                     var1.addLowerThan(var35, var38, var15, 8);
                  }

                  var13 = Math.min(var13, var15);
               }

               if (var30 != 1) {
                  if (var30 == 2) {
                     SolverVariable var44;
                     SolverVariable var58;
                     if (var10.getType() != ConstraintAnchor.Type.TOP && var10.getType() != ConstraintAnchor.Type.BOTTOM) {
                        var58 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                        var44 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                     } else {
                        var58 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.TOP));
                        var44 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                     }

                     var1.addConstraint(var1.createRow().createRowDimensionRatio(var35, var38, var44, var58, var26));
                     var29 = false;
                     var28 = var12;
                  } else {
                     var5 = true;
                     var29 = var51;
                     var28 = var12;
                  }
                  break label544;
               }

               if (var3) {
                  var1.addEquality(var35, var38, var13, 8);
               } else if (var19) {
                  var1.addEquality(var35, var38, var13, 5);
                  var1.addLowerThan(var35, var38, var13, 8);
               } else {
                  var1.addEquality(var35, var38, var13, 5);
                  var1.addLowerThan(var35, var38, var13, 8);
               }
            }

            var29 = var51;
         }

         var28 = var12;
      }

      ConstraintWidget var42;
      boolean var46;
      if (var27 && !var19) {
         if ((var32 != 0 || var33 || var34) && (var32 == 0 || var33)) {
            ConstraintWidget var45;
            if (var32 == 0 && var33) {
               var1.addEquality(var35, var37, -var11.getMargin(), 8);
               if (var3) {
                  label468: {
                     if (this.OPTIMIZE_WRAP && var38.isFinalValue) {
                        var45 = this.mParent;
                        if (var45 != null) {
                           ConstraintWidgetContainer var43 = (ConstraintWidgetContainer)var45;
                           if (var2) {
                              var43.addHorizontalWrapMinVariable(var10);
                           } else {
                              var43.addVerticalWrapMinVariable(var10);
                           }
                           break label468;
                        }
                     }

                     var1.addGreaterThan(var38, var6, 0, 5);
                  }
               }
            } else if (var32 != 0 && var33) {
               ConstraintWidget var40;
               byte var47;
               byte var48;
               byte var49;
               boolean var52;
               byte var57;
               ConstraintWidget var59;
               label459: {
                  label458: {
                     byte var53;
                     label457: {
                        label456: {
                           var59 = var10.mTarget.mOwner;
                           var45 = var11.mTarget.mOwner;
                           var40 = this.getParent();
                           var57 = 6;
                           if (var29) {
                              if (var30 == 0) {
                                 if (var15 == 0 && var28 == 0) {
                                    if (var39.isFinalValue && var37.isFinalValue) {
                                       var1.addEquality(var38, var39, var10.getMargin(), 8);
                                       var1.addEquality(var35, var37, -var11.getMargin(), 8);
                                       return;
                                    }

                                    var54 = false;
                                    var46 = true;
                                    var51 = false;
                                    var48 = 8;
                                    var49 = 8;
                                 } else {
                                    var54 = true;
                                    var46 = false;
                                    var51 = true;
                                    var48 = 5;
                                    var49 = 5;
                                 }

                                 if (var59 instanceof Barrier || var45 instanceof Barrier) {
                                    var49 = 4;
                                 }

                                 var53 = var48;
                                 var48 = 6;
                                 var52 = var46;
                                 var47 = var53;
                                 break label459;
                              }

                              if (var30 == 1) {
                                 var47 = 6;
                                 var52 = false;
                                 var49 = 4;
                                 break label457;
                              }

                              if (var30 == 3) {
                                 if (this.mResolvedDimensionRatioSide == -1) {
                                    if (var20) {
                                       if (var3) {
                                          var47 = 5;
                                       } else {
                                          var47 = 4;
                                       }
                                    } else {
                                       var47 = 8;
                                    }

                                    var52 = true;
                                    var49 = 5;
                                    break label457;
                                 }

                                 if (var17) {
                                    if (var23 != 2 && var23 != 1) {
                                       var46 = false;
                                    } else {
                                       var46 = true;
                                    }

                                    if (!var46) {
                                       var49 = 8;
                                       var47 = 5;
                                    } else {
                                       var49 = 5;
                                       var47 = 4;
                                    }

                                    var53 = var49;
                                    var54 = true;
                                    var48 = 6;
                                    var51 = true;
                                    var52 = true;
                                    var49 = var47;
                                    var47 = var53;
                                    break label459;
                                 }

                                 if (var15 > 0) {
                                    var54 = true;
                                    var51 = true;
                                    var52 = true;
                                    var49 = 5;
                                    break label458;
                                 }

                                 if (var15 == 0 && var28 == 0) {
                                    if (var20) {
                                       if (var59 != var40 && var45 != var40) {
                                          var47 = 4;
                                       } else {
                                          var47 = 5;
                                       }

                                       var54 = true;
                                       var48 = 6;
                                       var51 = true;
                                       var52 = true;
                                       var49 = 4;
                                       break label459;
                                    }

                                    var54 = true;
                                    var51 = true;
                                    var52 = true;
                                    var49 = 8;
                                    break label458;
                                 }

                                 var54 = true;
                                 var51 = true;
                                 var52 = true;
                                 break label456;
                              }

                              var54 = false;
                              var51 = false;
                           } else {
                              if (var39.isFinalValue && var37.isFinalValue) {
                                 var1.addCentering(var38, var39, var10.getMargin(), var16, var37, var35, var11.getMargin(), 8);
                                 if (var3 && var5) {
                                    if (var11.mTarget != null) {
                                       var12 = var11.getMargin();
                                    } else {
                                       var12 = 0;
                                    }

                                    if (var37 != var7) {
                                       var1.addGreaterThan(var7, var35, var12, 5);
                                    }
                                 }

                                 return;
                              }

                              var54 = true;
                              var51 = true;
                           }

                           var52 = false;
                        }

                        var49 = 4;
                        break label458;
                     }

                     var54 = true;
                     var51 = true;
                     var53 = 8;
                     var48 = var47;
                     var47 = var53;
                     break label459;
                  }

                  var48 = 6;
                  var47 = 5;
               }

               boolean var55;
               if (var51 && var39 == var37 && var59 != var40) {
                  var51 = false;
                  var55 = false;
               } else {
                  var55 = true;
               }

               if (var54) {
                  boolean var50;
                  byte var56;
                  if (!var29 && !var18 && !var20 && var39 == var6 && var37 == var7) {
                     var3 = false;
                     var56 = 8;
                     var50 = false;
                     var47 = 8;
                  } else {
                     var56 = var48;
                     var50 = var55;
                  }

                  var1.addCentering(var38, var39, var10.getMargin(), var16, var37, var35, var11.getMargin(), var56);
                  var55 = var50;
               }

               if (this.mVisibility == 8 && !var11.hasDependents()) {
                  return;
               }

               if (var51) {
                  if (var3 && var39 != var37 && !var29 && (var59 instanceof Barrier || var45 instanceof Barrier)) {
                     var47 = 6;
                  }

                  var1.addGreaterThan(var38, var39, var10.getMargin(), var47);
                  var1.addLowerThan(var35, var37, -var11.getMargin(), var47);
               }

               if (var3 && var21 && !(var59 instanceof Barrier) && !(var45 instanceof Barrier)) {
                  var47 = 6;
                  var48 = 6;
                  var55 = true;
               } else {
                  var48 = var47;
                  var47 = var49;
               }

               if (var55) {
                  if (var52 && (!var20 || var4)) {
                     var49 = var57;
                     if (var59 != var40) {
                        if (var45 == var40) {
                           var49 = var57;
                        } else {
                           var49 = var47;
                        }
                     }

                     if (var59 instanceof Guideline || var45 instanceof Guideline) {
                        var49 = 5;
                     }

                     if (var59 instanceof Barrier || var45 instanceof Barrier) {
                        var49 = 5;
                     }

                     if (var20) {
                        var49 = 5;
                     }

                     var13 = Math.max(var49, var47);
                  } else {
                     var13 = var47;
                  }

                  var12 = var13;
                  if (var3) {
                     var13 = Math.min(var48, var13);
                     var12 = var13;
                     if (var17) {
                        var12 = var13;
                        if (!var20) {
                           label349: {
                              if (var59 != var40) {
                                 var12 = var13;
                                 if (var45 != var40) {
                                    break label349;
                                 }
                              }

                              var12 = 4;
                           }
                        }
                     }
                  }

                  var1.addEquality(var38, var39, var10.getMargin(), var12);
                  var1.addEquality(var35, var37, -var11.getMargin(), var12);
               }

               if (var3) {
                  if (var6 == var39) {
                     var12 = var10.getMargin();
                  } else {
                     var12 = 0;
                  }

                  if (var39 != var6) {
                     var1.addGreaterThan(var38, var6, var12, 5);
                  }
               }

               if (var3 && var29 && var14 == 0 && var28 == 0) {
                  if (var29 && var30 == 3) {
                     var1.addGreaterThan(var35, var38, 0, 8);
                  } else {
                     var1.addGreaterThan(var35, var38, 0, 5);
                  }
               }
            }
         }

         var12 = 0;
         if (var3 && var5) {
            if (var11.mTarget != null) {
               var12 = var11.getMargin();
            }

            if (var37 != var7) {
               if (this.OPTIMIZE_WRAP && var35.isFinalValue) {
                  var42 = this.mParent;
                  if (var42 != null) {
                     ConstraintWidgetContainer var41 = (ConstraintWidgetContainer)var42;
                     if (var2) {
                        var41.addHorizontalWrapMaxVariable(var11);
                     } else {
                        var41.addVerticalWrapMaxVariable(var11);
                     }

                     return;
                  }
               }

               var1.addGreaterThan(var7, var35, var12, 5);
            }
         }

      } else {
         if (var31 < 2 && var3 && var5) {
            var1.addGreaterThan(var38, var6, 0, 8);
            if (!var2 && this.mBaseline.mTarget != null) {
               var46 = false;
            } else {
               var46 = true;
            }

            if (!var2 && this.mBaseline.mTarget != null) {
               var42 = this.mBaseline.mTarget.mOwner;
               if (var42.mDimensionRatio != 0.0F && var42.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var42.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var46 = true;
               } else {
                  var46 = false;
               }
            }

            if (var46) {
               var1.addGreaterThan(var7, var35, 0, 8);
            }
         }

      }
   }

   private boolean isChainHead(int var1) {
      var1 *= 2;
      ConstraintAnchor var3 = this.mListAnchors[var1].mTarget;
      boolean var2 = true;
      if (var3 != null) {
         var3 = this.mListAnchors[var1].mTarget.mTarget;
         ConstraintAnchor[] var4 = this.mListAnchors;
         if (var3 != var4[var1]) {
            ++var1;
            if (var4[var1].mTarget != null && this.mListAnchors[var1].mTarget.mTarget == this.mListAnchors[var1]) {
               return var2;
            }
         }
      }

      var2 = false;
      return var2;
   }

   public void addChildrenToSolverByDependency(ConstraintWidgetContainer var1, LinearSystem var2, HashSet<ConstraintWidget> var3, int var4, boolean var5) {
      if (var5) {
         if (!var3.contains(this)) {
            return;
         }

         Optimizer.checkMatchParent(var1, var2, this);
         var3.remove(this);
         this.addToSolver(var2, var1.optimizeFor(64));
      }

      HashSet var6;
      Iterator var10;
      if (var4 == 0) {
         var6 = this.mLeft.getDependents();
         if (var6 != null) {
            var10 = var6.iterator();

            while(var10.hasNext()) {
               ((ConstraintAnchor)var10.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }

         var6 = this.mRight.getDependents();
         if (var6 != null) {
            var10 = var6.iterator();

            while(var10.hasNext()) {
               ((ConstraintAnchor)var10.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }
      } else {
         var6 = this.mTop.getDependents();
         if (var6 != null) {
            var10 = var6.iterator();

            while(var10.hasNext()) {
               ((ConstraintAnchor)var10.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }

         var6 = this.mBottom.getDependents();
         if (var6 != null) {
            var10 = var6.iterator();

            while(var10.hasNext()) {
               ((ConstraintAnchor)var10.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }

         var6 = this.mBaseline.getDependents();
         if (var6 != null) {
            Iterator var7 = var6.iterator();

            while(var7.hasNext()) {
               ConstraintWidget var11 = ((ConstraintAnchor)var7.next()).mOwner;

               try {
                  var11.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
               } finally {
                  ;
               }
            }
         }
      }

   }

   boolean addFirst() {
      boolean var1;
      if (!(this instanceof VirtualLayout) && !(this instanceof Guideline)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void addToSolver(LinearSystem var1, boolean var2) {
      SolverVariable var29 = var1.createObjectVariable(this.mLeft);
      SolverVariable var28 = var1.createObjectVariable(this.mRight);
      SolverVariable var27 = var1.createObjectVariable(this.mTop);
      SolverVariable var26 = var1.createObjectVariable(this.mBottom);
      SolverVariable var30 = var1.createObjectVariable(this.mBaseline);
      ConstraintWidget var24 = this.mParent;
      boolean var11;
      boolean var12;
      boolean var13;
      boolean var14;
      if (var24 != null) {
         if (var24 != null && var24.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var11 = true;
         } else {
            var11 = false;
         }

         var24 = this.mParent;
         if (var24 != null && var24.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var12 = true;
         } else {
            var12 = false;
         }

         var13 = var11;
         var14 = var12;
      } else {
         var13 = false;
         var14 = false;
      }

      boolean[] var36;
      if (this.mVisibility == 8 && !this.hasDependencies()) {
         var36 = this.mIsInBarrier;
         if (!var36[0] && !var36[1]) {
            return;
         }
      }

      var11 = this.resolvedHorizontal;
      if (var11 || this.resolvedVertical) {
         ConstraintWidgetContainer var37;
         if (var11) {
            var1.addEquality(var29, this.mX);
            var1.addEquality(var28, this.mX + this.mWidth);
            if (var13) {
               var24 = this.mParent;
               if (var24 != null) {
                  if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                     var37 = (ConstraintWidgetContainer)var24;
                     var37.addVerticalWrapMinVariable(this.mLeft);
                     var37.addHorizontalWrapMaxVariable(this.mRight);
                  } else {
                     var1.addGreaterThan(var1.createObjectVariable(var24.mRight), var28, 0, 5);
                  }
               }
            }
         }

         if (this.resolvedVertical) {
            var1.addEquality(var27, this.mY);
            var1.addEquality(var26, this.mY + this.mHeight);
            if (this.mBaseline.hasDependents()) {
               var1.addEquality(var30, this.mY + this.mBaselineDistance);
            }

            if (var14) {
               var24 = this.mParent;
               if (var24 != null) {
                  if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                     var37 = (ConstraintWidgetContainer)var24;
                     var37.addVerticalWrapMinVariable(this.mTop);
                     var37.addVerticalWrapMaxVariable(this.mBottom);
                  } else {
                     var1.addGreaterThan(var1.createObjectVariable(var24.mBottom), var26, 0, 5);
                  }
               }
            }
         }

         if (this.resolvedHorizontal && this.resolvedVertical) {
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
            return;
         }
      }

      Metrics var40;
      if (LinearSystem.sMetrics != null) {
         var40 = LinearSystem.sMetrics;
         ++var40.widgets;
      }

      HorizontalWidgetRun var41;
      if (var2) {
         var41 = this.horizontalRun;
         if (var41 != null && this.verticalRun != null && var41.start.resolved && this.horizontalRun.end.resolved && this.verticalRun.start.resolved && this.verticalRun.end.resolved) {
            if (LinearSystem.sMetrics != null) {
               var40 = LinearSystem.sMetrics;
               ++var40.graphSolved;
            }

            var1.addEquality(var29, this.horizontalRun.start.value);
            var1.addEquality(var28, this.horizontalRun.end.value);
            var1.addEquality(var27, this.verticalRun.start.value);
            var1.addEquality(var26, this.verticalRun.end.value);
            var1.addEquality(var30, this.verticalRun.baseline.value);
            if (this.mParent != null) {
               if (var13 && this.isTerminalWidget[0] && !this.isInHorizontalChain()) {
                  var1.addGreaterThan(var1.createObjectVariable(this.mParent.mRight), var28, 0, 8);
               }

               if (var14 && this.isTerminalWidget[1] && !this.isInVerticalChain()) {
                  var1.addGreaterThan(var1.createObjectVariable(this.mParent.mBottom), var26, 0, 8);
               }
            }

            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
            return;
         }
      }

      if (LinearSystem.sMetrics != null) {
         var40 = LinearSystem.sMetrics;
         ++var40.linearSolved;
      }

      boolean var15;
      if (this.mParent != null) {
         if (this.isChainHead(0)) {
            ((ConstraintWidgetContainer)this.mParent).addChain(this, 0);
            var11 = true;
         } else {
            var11 = this.isInHorizontalChain();
         }

         if (this.isChainHead(1)) {
            ((ConstraintWidgetContainer)this.mParent).addChain(this, 1);
            var12 = true;
         } else {
            var12 = this.isInVerticalChain();
         }

         if (!var11 && var13 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
            var1.addGreaterThan(var1.createObjectVariable(this.mParent.mRight), var28, 0, 1);
         }

         if (!var12 && var14 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
            var1.addGreaterThan(var1.createObjectVariable(this.mParent.mBottom), var26, 0, 1);
         }

         var15 = var12;
         var12 = var11;
      } else {
         var15 = false;
         var12 = false;
      }

      int var5 = this.mWidth;
      int var6 = this.mMinWidth;
      int var4 = var5;
      if (var5 < var6) {
         var4 = var6;
      }

      int var7 = this.mHeight;
      var6 = this.mMinHeight;
      var5 = var7;
      if (var7 < var6) {
         var5 = var6;
      }

      if (this.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var11 = true;
      } else {
         var11 = false;
      }

      boolean var16;
      if (this.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var16 = true;
      } else {
         var16 = false;
      }

      this.mResolvedDimensionRatioSide = this.mDimensionRatioSide;
      float var3 = this.mDimensionRatio;
      this.mResolvedDimensionRatio = var3;
      var7 = this.mMatchConstraintDefaultWidth;
      int var8 = this.mMatchConstraintDefaultHeight;
      if (var3 > 0.0F && this.mVisibility != 8) {
         label429: {
            var6 = var7;
            if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var6 = var7;
               if (var7 == 0) {
                  var6 = 3;
               }
            }

            var7 = var8;
            if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var7 = var8;
               if (var8 == 0) {
                  var7 = 3;
               }
            }

            label387: {
               label442: {
                  if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var6 == 3 && var7 == 3) {
                     this.setupDimensionRatio(var13, var14, var11, var16);
                  } else {
                     DimensionBehaviour var25;
                     DimensionBehaviour var42;
                     if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var6 == 3) {
                        this.mResolvedDimensionRatioSide = 0;
                        var4 = (int)(this.mResolvedDimensionRatio * (float)this.mHeight);
                        var25 = this.mListDimensionBehaviors[1];
                        var42 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        var8 = var7;
                        if (var25 != var42) {
                           var6 = var5;
                           var11 = false;
                           var7 = 4;
                           var5 = var4;
                           var4 = var6;
                           var6 = var8;
                           break label429;
                        }

                        var8 = var4;
                        break label442;
                     }

                     if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var7 == 3) {
                        this.mResolvedDimensionRatioSide = 1;
                        if (this.mDimensionRatioSide == -1) {
                           this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
                        }

                        var8 = (int)(this.mResolvedDimensionRatio * (float)this.mWidth);
                        var42 = this.mListDimensionBehaviors[0];
                        var25 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (var42 != var25) {
                           var7 = var6;
                           var11 = false;
                           var6 = 4;
                           var5 = var4;
                           var4 = var8;
                           break label429;
                        }

                        var5 = var4;
                        var4 = var8;
                        break label387;
                     }
                  }

                  var8 = var4;
               }

               var4 = var5;
               var5 = var8;
            }

            var8 = var6;
            var6 = var7;
            var11 = true;
            var7 = var8;
         }
      } else {
         var6 = var8;
         var8 = var4;
         var4 = var5;
         var11 = false;
         var5 = var8;
      }

      boolean var17;
      label364: {
         int[] var43 = this.mResolvedMatchConstraintDefault;
         var43[0] = var7;
         var43[1] = var6;
         this.mResolvedHasRatio = var11;
         if (var11) {
            var8 = this.mResolvedDimensionRatioSide;
            if (var8 == 0 || var8 == -1) {
               var17 = true;
               break label364;
            }
         }

         var17 = false;
      }

      label355: {
         if (var11) {
            var8 = this.mResolvedDimensionRatioSide;
            if (var8 == 1 || var8 == -1) {
               var16 = true;
               break label355;
            }
         }

         var16 = false;
      }

      boolean var18;
      if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this instanceof ConstraintWidgetContainer) {
         var18 = true;
      } else {
         var18 = false;
      }

      if (var18) {
         var5 = 0;
      }

      boolean var20 = this.mCenter.isConnected() ^ true;
      var36 = this.mIsInBarrier;
      boolean var22 = var36[0];
      boolean var21 = var36[1];
      int var9;
      boolean var19;
      ConstraintWidget var38;
      SolverVariable var39;
      SolverVariable var44;
      if (this.mHorizontalResolution != 2 && !this.resolvedHorizontal) {
         label432: {
            if (var2) {
               var41 = this.horizontalRun;
               if (var41 != null && var41.start.resolved && this.horizontalRun.end.resolved) {
                  if (var2) {
                     var1.addEquality(var29, this.horizontalRun.start.value);
                     var1.addEquality(var28, this.horizontalRun.end.value);
                     if (this.mParent != null && var13 && this.isTerminalWidget[0] && !this.isInHorizontalChain()) {
                        var1.addGreaterThan(var1.createObjectVariable(this.mParent.mRight), var28, 0, 8);
                     }
                  }
                  break label432;
               }
            }

            var24 = this.mParent;
            if (var24 != null) {
               var44 = var1.createObjectVariable(var24.mRight);
            } else {
               var44 = null;
            }

            var38 = this.mParent;
            if (var38 != null) {
               var39 = var1.createObjectVariable(var38.mLeft);
            } else {
               var39 = null;
            }

            boolean var23 = this.isTerminalWidget[0];
            DimensionBehaviour[] var31 = this.mListDimensionBehaviors;
            DimensionBehaviour var33 = var31[0];
            ConstraintAnchor var34 = this.mLeft;
            ConstraintAnchor var32 = this.mRight;
            var8 = this.mX;
            var9 = this.mMinWidth;
            int var10 = this.mMaxDimension[0];
            var3 = this.mHorizontalBiasPercent;
            if (var31[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var19 = true;
            } else {
               var19 = false;
            }

            this.applyConstraints(var1, true, var13, var14, var23, var39, var44, var33, var18, var34, var32, var8, var5, var9, var10, var3, var17, var19, var12, var15, var22, var7, var6, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, var20);
         }
      }

      boolean var35;
      label332: {
         if (var2) {
            VerticalWidgetRun var45 = this.verticalRun;
            if (var45 != null && var45.start.resolved && this.verticalRun.end.resolved) {
               var5 = this.verticalRun.start.value;
               var1.addEquality(var27, var5);
               var5 = this.verticalRun.end.value;
               var1.addEquality(var26, var5);
               var1.addEquality(var30, this.verticalRun.baseline.value);
               var24 = this.mParent;
               if (var24 != null && !var15 && var14 && this.isTerminalWidget[1]) {
                  var1.addGreaterThan(var1.createObjectVariable(var24.mBottom), var26, 0, 8);
               }

               var35 = false;
               break label332;
            }
         }

         var35 = true;
      }

      if (this.mVerticalResolution == 2) {
         var35 = false;
      }

      if (var35 && !this.resolvedVertical) {
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this instanceof ConstraintWidgetContainer) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var4 = 0;
         }

         var24 = this.mParent;
         if (var24 != null) {
            var44 = var1.createObjectVariable(var24.mBottom);
         } else {
            var44 = null;
         }

         var38 = this.mParent;
         if (var38 != null) {
            var39 = var1.createObjectVariable(var38.mTop);
         } else {
            var39 = null;
         }

         label439: {
            if (this.mBaselineDistance > 0 || this.mVisibility == 8) {
               if (this.mBaseline.mTarget != null) {
                  var1.addEquality(var30, var27, this.getBaselineDistance(), 8);
                  var1.addEquality(var30, var1.createObjectVariable(this.mBaseline.mTarget), 0, 8);
                  if (var14) {
                     var1.addGreaterThan(var44, var1.createObjectVariable(this.mBottom), 0, 5);
                  }

                  var17 = false;
                  break label439;
               }

               if (this.mVisibility == 8) {
                  var1.addEquality(var30, var27, 0, 8);
               } else {
                  var1.addEquality(var30, var27, this.getBaselineDistance(), 8);
               }
            }

            var17 = var20;
         }

         var19 = this.isTerminalWidget[1];
         DimensionBehaviour[] var48 = this.mListDimensionBehaviors;
         DimensionBehaviour var46 = var48[1];
         ConstraintAnchor var49 = this.mTop;
         ConstraintAnchor var47 = this.mBottom;
         var9 = this.mY;
         var8 = this.mMinHeight;
         var5 = this.mMaxDimension[1];
         var3 = this.mVerticalBiasPercent;
         if (var48[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var18 = true;
         } else {
            var18 = false;
         }

         this.applyConstraints(var1, false, var14, var13, var19, var39, var44, var46, var2, var49, var47, var9, var4, var8, var5, var3, var16, var18, var15, var12, var21, var6, var7, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, var17);
      }

      if (var11) {
         if (this.mResolvedDimensionRatioSide == 1) {
            var1.addRatio(var26, var27, var28, var29, this.mResolvedDimensionRatio, 8);
         } else {
            var1.addRatio(var28, var29, var26, var27, this.mResolvedDimensionRatio, 8);
         }
      }

      if (this.mCenter.isConnected()) {
         var1.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float)Math.toRadians((double)(this.mCircleConstraintAngle + 90.0F)), this.mCenter.getMargin());
      }

      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
   }

   public boolean allowedInBarrier() {
      boolean var1;
      if (this.mVisibility != 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void connect(ConstraintAnchor.Type var1, ConstraintWidget var2, ConstraintAnchor.Type var3) {
      this.connect(var1, var2, var3, 0);
   }

   public void connect(ConstraintAnchor.Type var1, ConstraintWidget var2, ConstraintAnchor.Type var3, int var4) {
      ConstraintAnchor var6;
      ConstraintAnchor var10;
      ConstraintAnchor var12;
      if (var1 == ConstraintAnchor.Type.CENTER) {
         if (var3 == ConstraintAnchor.Type.CENTER) {
            ConstraintAnchor var7 = this.getAnchor(ConstraintAnchor.Type.LEFT);
            var10 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
            var12 = this.getAnchor(ConstraintAnchor.Type.TOP);
            var6 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
            boolean var5 = true;
            boolean var13;
            if ((var7 == null || !var7.isConnected()) && (var10 == null || !var10.isConnected())) {
               this.connect(ConstraintAnchor.Type.LEFT, var2, ConstraintAnchor.Type.LEFT, 0);
               this.connect(ConstraintAnchor.Type.RIGHT, var2, ConstraintAnchor.Type.RIGHT, 0);
               var13 = true;
            } else {
               var13 = false;
            }

            if ((var12 == null || !var12.isConnected()) && (var6 == null || !var6.isConnected())) {
               this.connect(ConstraintAnchor.Type.TOP, var2, ConstraintAnchor.Type.TOP, 0);
               this.connect(ConstraintAnchor.Type.BOTTOM, var2, ConstraintAnchor.Type.BOTTOM, 0);
            } else {
               var5 = false;
            }

            if (var13 && var5) {
               this.getAnchor(ConstraintAnchor.Type.CENTER).connect(var2.getAnchor(ConstraintAnchor.Type.CENTER), 0);
            } else if (var13) {
               this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(var2.getAnchor(ConstraintAnchor.Type.CENTER_X), 0);
            } else if (var5) {
               this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(var2.getAnchor(ConstraintAnchor.Type.CENTER_Y), 0);
            }
         } else if (var3 != ConstraintAnchor.Type.LEFT && var3 != ConstraintAnchor.Type.RIGHT) {
            if (var3 == ConstraintAnchor.Type.TOP || var3 == ConstraintAnchor.Type.BOTTOM) {
               this.connect(ConstraintAnchor.Type.TOP, var2, var3, 0);
               this.connect(ConstraintAnchor.Type.BOTTOM, var2, var3, 0);
               this.getAnchor(ConstraintAnchor.Type.CENTER).connect(var2.getAnchor(var3), 0);
            }
         } else {
            this.connect(ConstraintAnchor.Type.LEFT, var2, var3, 0);
            var1 = ConstraintAnchor.Type.RIGHT;

            try {
               this.connect(var1, var2, var3, 0);
            } finally {
               ;
            }

            this.getAnchor(ConstraintAnchor.Type.CENTER).connect(var2.getAnchor(var3), 0);
         }
      } else {
         ConstraintAnchor var11;
         if (var1 != ConstraintAnchor.Type.CENTER_X || var3 != ConstraintAnchor.Type.LEFT && var3 != ConstraintAnchor.Type.RIGHT) {
            if (var1 == ConstraintAnchor.Type.CENTER_Y && (var3 == ConstraintAnchor.Type.TOP || var3 == ConstraintAnchor.Type.BOTTOM)) {
               var10 = var2.getAnchor(var3);
               this.getAnchor(ConstraintAnchor.Type.TOP).connect(var10, 0);
               this.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(var10, 0);
               this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(var10, 0);
            } else if (var1 == ConstraintAnchor.Type.CENTER_X && var3 == ConstraintAnchor.Type.CENTER_X) {
               this.getAnchor(ConstraintAnchor.Type.LEFT).connect(var2.getAnchor(ConstraintAnchor.Type.LEFT), 0);
               this.getAnchor(ConstraintAnchor.Type.RIGHT).connect(var2.getAnchor(ConstraintAnchor.Type.RIGHT), 0);
               this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(var2.getAnchor(var3), 0);
            } else if (var1 == ConstraintAnchor.Type.CENTER_Y && var3 == ConstraintAnchor.Type.CENTER_Y) {
               this.getAnchor(ConstraintAnchor.Type.TOP).connect(var2.getAnchor(ConstraintAnchor.Type.TOP), 0);
               this.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(var2.getAnchor(ConstraintAnchor.Type.BOTTOM), 0);
               this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(var2.getAnchor(var3), 0);
            } else {
               var6 = this.getAnchor(var1);
               var11 = var2.getAnchor(var3);
               if (var6.isValidConnection(var11)) {
                  int var14;
                  if (var1 == ConstraintAnchor.Type.BASELINE) {
                     var12 = this.getAnchor(ConstraintAnchor.Type.TOP);
                     var10 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
                     if (var12 != null) {
                        var12.reset();
                     }

                     if (var10 != null) {
                        var10.reset();
                     }

                     var14 = 0;
                  } else if (var1 != ConstraintAnchor.Type.TOP && var1 != ConstraintAnchor.Type.BOTTOM) {
                     label336: {
                        if (var1 != ConstraintAnchor.Type.LEFT) {
                           var14 = var4;
                           if (var1 != ConstraintAnchor.Type.RIGHT) {
                              break label336;
                           }
                        }

                        var12 = this.getAnchor(ConstraintAnchor.Type.CENTER);
                        if (var12.getTarget() != var11) {
                           var12.reset();
                        }

                        var12 = this.getAnchor(var1).getOpposite();
                        var10 = this.getAnchor(ConstraintAnchor.Type.CENTER_X);
                        var14 = var4;
                        if (var10.isConnected()) {
                           var12.reset();
                           var10.reset();
                           var14 = var4;
                        }
                     }
                  } else {
                     var12 = this.getAnchor(ConstraintAnchor.Type.BASELINE);
                     if (var12 != null) {
                        var12.reset();
                     }

                     var12 = this.getAnchor(ConstraintAnchor.Type.CENTER);
                     if (var12.getTarget() != var11) {
                        var12.reset();
                     }

                     var12 = this.getAnchor(var1).getOpposite();
                     var10 = this.getAnchor(ConstraintAnchor.Type.CENTER_Y);
                     var14 = var4;
                     if (var10.isConnected()) {
                        var12.reset();
                        var10.reset();
                        var14 = var4;
                     }
                  }

                  var6.connect(var11, var14);
               }
            }
         } else {
            var10 = this.getAnchor(ConstraintAnchor.Type.LEFT);
            var11 = var2.getAnchor(var3);
            var12 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
            var10.connect(var11, 0);
            var12.connect(var11, 0);
            this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(var11, 0);
         }
      }

   }

   public void connect(ConstraintAnchor var1, ConstraintAnchor var2, int var3) {
      if (var1.getOwner() == this) {
         this.connect(var1.getType(), var2.getOwner(), var2.getType(), var3);
      }

   }

   public void connectCircularConstraint(ConstraintWidget var1, float var2, int var3) {
      this.immediateConnect(ConstraintAnchor.Type.CENTER, var1, ConstraintAnchor.Type.CENTER, var3, 0);
      this.mCircleConstraintAngle = var2;
   }

   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      this.mHorizontalResolution = var1.mHorizontalResolution;
      this.mVerticalResolution = var1.mVerticalResolution;
      this.mMatchConstraintDefaultWidth = var1.mMatchConstraintDefaultWidth;
      this.mMatchConstraintDefaultHeight = var1.mMatchConstraintDefaultHeight;
      int[] var3 = this.mResolvedMatchConstraintDefault;
      int[] var4 = var1.mResolvedMatchConstraintDefault;
      var3[0] = var4[0];
      var3[1] = var4[1];
      this.mMatchConstraintMinWidth = var1.mMatchConstraintMinWidth;
      this.mMatchConstraintMaxWidth = var1.mMatchConstraintMaxWidth;
      this.mMatchConstraintMinHeight = var1.mMatchConstraintMinHeight;
      this.mMatchConstraintMaxHeight = var1.mMatchConstraintMaxHeight;
      this.mMatchConstraintPercentHeight = var1.mMatchConstraintPercentHeight;
      this.mIsWidthWrapContent = var1.mIsWidthWrapContent;
      this.mIsHeightWrapContent = var1.mIsHeightWrapContent;
      this.mResolvedDimensionRatioSide = var1.mResolvedDimensionRatioSide;
      this.mResolvedDimensionRatio = var1.mResolvedDimensionRatio;
      var3 = var1.mMaxDimension;
      this.mMaxDimension = Arrays.copyOf(var3, var3.length);
      this.mCircleConstraintAngle = var1.mCircleConstraintAngle;
      this.hasBaseline = var1.hasBaseline;
      this.inPlaceholder = var1.inPlaceholder;
      this.mLeft.reset();
      this.mTop.reset();
      this.mRight.reset();
      this.mBottom.reset();
      this.mBaseline.reset();
      this.mCenterX.reset();
      this.mCenterY.reset();
      this.mCenter.reset();
      this.mListDimensionBehaviors = (DimensionBehaviour[])Arrays.copyOf(this.mListDimensionBehaviors, 2);
      ConstraintWidget var6 = this.mParent;
      Object var7 = null;
      if (var6 == null) {
         var6 = null;
      } else {
         var6 = (ConstraintWidget)var2.get(var1.mParent);
      }

      this.mParent = var6;
      this.mWidth = var1.mWidth;
      this.mHeight = var1.mHeight;
      this.mDimensionRatio = var1.mDimensionRatio;
      this.mDimensionRatioSide = var1.mDimensionRatioSide;
      this.mX = var1.mX;
      this.mY = var1.mY;
      this.mRelX = var1.mRelX;
      this.mRelY = var1.mRelY;
      this.mOffsetX = var1.mOffsetX;
      this.mOffsetY = var1.mOffsetY;
      this.mBaselineDistance = var1.mBaselineDistance;
      this.mMinWidth = var1.mMinWidth;
      this.mMinHeight = var1.mMinHeight;
      this.mHorizontalBiasPercent = var1.mHorizontalBiasPercent;
      this.mVerticalBiasPercent = var1.mVerticalBiasPercent;
      this.mCompanionWidget = var1.mCompanionWidget;
      this.mContainerItemSkip = var1.mContainerItemSkip;
      this.mVisibility = var1.mVisibility;
      this.mDebugName = var1.mDebugName;
      this.mType = var1.mType;
      this.mDistToTop = var1.mDistToTop;
      this.mDistToLeft = var1.mDistToLeft;
      this.mDistToRight = var1.mDistToRight;
      this.mDistToBottom = var1.mDistToBottom;
      this.mLeftHasCentered = var1.mLeftHasCentered;
      this.mRightHasCentered = var1.mRightHasCentered;
      this.mTopHasCentered = var1.mTopHasCentered;
      this.mBottomHasCentered = var1.mBottomHasCentered;
      this.mHorizontalWrapVisited = var1.mHorizontalWrapVisited;
      this.mVerticalWrapVisited = var1.mVerticalWrapVisited;
      this.mHorizontalChainStyle = var1.mHorizontalChainStyle;
      this.mVerticalChainStyle = var1.mVerticalChainStyle;
      this.mHorizontalChainFixedPosition = var1.mHorizontalChainFixedPosition;
      this.mVerticalChainFixedPosition = var1.mVerticalChainFixedPosition;
      float[] var8 = this.mWeight;
      float[] var5 = var1.mWeight;
      var8[0] = var5[0];
      var8[1] = var5[1];
      ConstraintWidget[] var9 = this.mListNextMatchConstraintsWidget;
      ConstraintWidget[] var10 = var1.mListNextMatchConstraintsWidget;
      var9[0] = var10[0];
      var9[1] = var10[1];
      var9 = this.mNextChainWidget;
      var10 = var1.mNextChainWidget;
      var9[0] = var10[0];
      var9[1] = var10[1];
      var6 = var1.mHorizontalNextWidget;
      if (var6 == null) {
         var6 = null;
      } else {
         var6 = (ConstraintWidget)var2.get(var6);
      }

      this.mHorizontalNextWidget = var6;
      var1 = var1.mVerticalNextWidget;
      if (var1 == null) {
         var1 = (ConstraintWidget)var7;
      } else {
         var1 = (ConstraintWidget)var2.get(var1);
      }

      this.mVerticalNextWidget = var1;
   }

   public void createObjectVariables(LinearSystem var1) {
      var1.createObjectVariable(this.mLeft);
      var1.createObjectVariable(this.mTop);
      var1.createObjectVariable(this.mRight);
      var1.createObjectVariable(this.mBottom);
      if (this.mBaselineDistance > 0) {
         var1.createObjectVariable(this.mBaseline);
      }

   }

   public void ensureMeasureRequested() {
      this.mMeasureRequested = true;
   }

   public void ensureWidgetRuns() {
      if (this.horizontalRun == null) {
         this.horizontalRun = new HorizontalWidgetRun(this);
      }

      if (this.verticalRun == null) {
         this.verticalRun = new VerticalWidgetRun(this);
      }

   }

   public ConstraintAnchor getAnchor(ConstraintAnchor.Type var1) {
      switch (null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[var1.ordinal()]) {
         case 1:
            return this.mLeft;
         case 2:
            return this.mTop;
         case 3:
            return this.mRight;
         case 4:
            return this.mBottom;
         case 5:
            return this.mBaseline;
         case 6:
            return this.mCenter;
         case 7:
            return this.mCenterX;
         case 8:
            return this.mCenterY;
         case 9:
            return null;
         default:
            throw new AssertionError(var1.name());
      }
   }

   public ArrayList<ConstraintAnchor> getAnchors() {
      return this.mAnchors;
   }

   public int getBaselineDistance() {
      return this.mBaselineDistance;
   }

   public float getBiasPercent(int var1) {
      if (var1 == 0) {
         return this.mHorizontalBiasPercent;
      } else {
         return var1 == 1 ? this.mVerticalBiasPercent : -1.0F;
      }
   }

   public int getBottom() {
      return this.getY() + this.mHeight;
   }

   public Object getCompanionWidget() {
      return this.mCompanionWidget;
   }

   public int getContainerItemSkip() {
      return this.mContainerItemSkip;
   }

   public String getDebugName() {
      return this.mDebugName;
   }

   public DimensionBehaviour getDimensionBehaviour(int var1) {
      if (var1 == 0) {
         return this.getHorizontalDimensionBehaviour();
      } else {
         return var1 == 1 ? this.getVerticalDimensionBehaviour() : null;
      }
   }

   public float getDimensionRatio() {
      return this.mDimensionRatio;
   }

   public int getDimensionRatioSide() {
      return this.mDimensionRatioSide;
   }

   public boolean getHasBaseline() {
      return this.hasBaseline;
   }

   public int getHeight() {
      return this.mVisibility == 8 ? 0 : this.mHeight;
   }

   public float getHorizontalBiasPercent() {
      return this.mHorizontalBiasPercent;
   }

   public ConstraintWidget getHorizontalChainControlWidget() {
      boolean var1 = this.isInHorizontalChain();
      ConstraintWidget var2 = null;
      if (var1) {
         var2 = this;
         ConstraintWidget var3 = null;

         while(var3 == null && var2 != null) {
            ConstraintAnchor var4 = var2.getAnchor(ConstraintAnchor.Type.LEFT);
            if (var4 == null) {
               var4 = null;
            } else {
               var4 = var4.getTarget();
            }

            ConstraintWidget var6;
            if (var4 == null) {
               var6 = null;
            } else {
               var6 = var4.getOwner();
            }

            if (var6 == this.getParent()) {
               return var2;
            }

            ConstraintAnchor var5;
            if (var6 == null) {
               var5 = null;
            } else {
               var5 = var6.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            }

            if (var5 != null && var5.getOwner() != var2) {
               var3 = var2;
            } else {
               var2 = var6;
            }
         }

         var2 = var3;
      }

      return var2;
   }

   public int getHorizontalChainStyle() {
      return this.mHorizontalChainStyle;
   }

   public DimensionBehaviour getHorizontalDimensionBehaviour() {
      return this.mListDimensionBehaviors[0];
   }

   public int getHorizontalMargin() {
      ConstraintAnchor var3 = this.mLeft;
      int var1 = 0;
      if (var3 != null) {
         var1 = 0 + var3.mMargin;
      }

      var3 = this.mRight;
      int var2 = var1;
      if (var3 != null) {
         var2 = var1 + var3.mMargin;
      }

      return var2;
   }

   public int getLastHorizontalMeasureSpec() {
      return this.mLastHorizontalMeasureSpec;
   }

   public int getLastVerticalMeasureSpec() {
      return this.mLastVerticalMeasureSpec;
   }

   public int getLeft() {
      return this.getX();
   }

   public int getLength(int var1) {
      if (var1 == 0) {
         return this.getWidth();
      } else {
         return var1 == 1 ? this.getHeight() : 0;
      }
   }

   public int getMaxHeight() {
      return this.mMaxDimension[1];
   }

   public int getMaxWidth() {
      return this.mMaxDimension[0];
   }

   public int getMinHeight() {
      return this.mMinHeight;
   }

   public int getMinWidth() {
      return this.mMinWidth;
   }

   public ConstraintWidget getNextChainMember(int var1) {
      ConstraintAnchor var2;
      ConstraintAnchor var3;
      if (var1 == 0) {
         if (this.mRight.mTarget != null) {
            var2 = this.mRight.mTarget.mTarget;
            var3 = this.mRight;
            if (var2 == var3) {
               return var3.mTarget.mOwner;
            }
         }
      } else if (var1 == 1 && this.mBottom.mTarget != null) {
         var2 = this.mBottom.mTarget.mTarget;
         var3 = this.mBottom;
         if (var2 == var3) {
            return var3.mTarget.mOwner;
         }
      }

      return null;
   }

   public int getOptimizerWrapHeight() {
      int var1 = this.mHeight;
      int var2 = var1;
      if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         if (this.mMatchConstraintDefaultHeight == 1) {
            var1 = Math.max(this.mMatchConstraintMinHeight, var1);
         } else {
            var1 = this.mMatchConstraintMinHeight;
            if (var1 > 0) {
               this.mHeight = var1;
            } else {
               var1 = 0;
            }
         }

         int var3 = this.mMatchConstraintMaxHeight;
         var2 = var1;
         if (var3 > 0) {
            var2 = var1;
            if (var3 < var1) {
               var2 = var3;
            }
         }
      }

      return var2;
   }

   public int getOptimizerWrapWidth() {
      int var1 = this.mWidth;
      int var2 = var1;
      if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         if (this.mMatchConstraintDefaultWidth == 1) {
            var1 = Math.max(this.mMatchConstraintMinWidth, var1);
         } else {
            var1 = this.mMatchConstraintMinWidth;
            if (var1 > 0) {
               this.mWidth = var1;
            } else {
               var1 = 0;
            }
         }

         int var3 = this.mMatchConstraintMaxWidth;
         var2 = var1;
         if (var3 > 0) {
            var2 = var1;
            if (var3 < var1) {
               var2 = var3;
            }
         }
      }

      return var2;
   }

   public ConstraintWidget getParent() {
      return this.mParent;
   }

   public ConstraintWidget getPreviousChainMember(int var1) {
      ConstraintAnchor var2;
      ConstraintAnchor var3;
      if (var1 == 0) {
         if (this.mLeft.mTarget != null) {
            var2 = this.mLeft.mTarget.mTarget;
            var3 = this.mLeft;
            if (var2 == var3) {
               return var3.mTarget.mOwner;
            }
         }
      } else if (var1 == 1 && this.mTop.mTarget != null) {
         var3 = this.mTop.mTarget.mTarget;
         var2 = this.mTop;
         if (var3 == var2) {
            return var2.mTarget.mOwner;
         }
      }

      return null;
   }

   int getRelativePositioning(int var1) {
      if (var1 == 0) {
         return this.mRelX;
      } else {
         return var1 == 1 ? this.mRelY : 0;
      }
   }

   public int getRight() {
      return this.getX() + this.mWidth;
   }

   protected int getRootX() {
      return this.mX + this.mOffsetX;
   }

   protected int getRootY() {
      return this.mY + this.mOffsetY;
   }

   public WidgetRun getRun(int var1) {
      if (var1 == 0) {
         return this.horizontalRun;
      } else {
         return var1 == 1 ? this.verticalRun : null;
      }
   }

   public int getTop() {
      return this.getY();
   }

   public String getType() {
      return this.mType;
   }

   public float getVerticalBiasPercent() {
      return this.mVerticalBiasPercent;
   }

   public ConstraintWidget getVerticalChainControlWidget() {
      boolean var1 = this.isInVerticalChain();
      ConstraintWidget var2 = null;
      if (var1) {
         var2 = this;
         ConstraintWidget var3 = null;

         while(var3 == null && var2 != null) {
            ConstraintAnchor var4 = var2.getAnchor(ConstraintAnchor.Type.TOP);
            if (var4 == null) {
               var4 = null;
            } else {
               var4 = var4.getTarget();
            }

            ConstraintWidget var6;
            if (var4 == null) {
               var6 = null;
            } else {
               var6 = var4.getOwner();
            }

            if (var6 == this.getParent()) {
               return var2;
            }

            ConstraintAnchor var5;
            if (var6 == null) {
               var5 = null;
            } else {
               var5 = var6.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            }

            if (var5 != null && var5.getOwner() != var2) {
               var3 = var2;
            } else {
               var2 = var6;
            }
         }

         var2 = var3;
      }

      return var2;
   }

   public int getVerticalChainStyle() {
      return this.mVerticalChainStyle;
   }

   public DimensionBehaviour getVerticalDimensionBehaviour() {
      return this.mListDimensionBehaviors[1];
   }

   public int getVerticalMargin() {
      ConstraintAnchor var3 = this.mLeft;
      int var1 = 0;
      if (var3 != null) {
         var1 = 0 + this.mTop.mMargin;
      }

      int var2 = var1;
      if (this.mRight != null) {
         var2 = var1 + this.mBottom.mMargin;
      }

      return var2;
   }

   public int getVisibility() {
      return this.mVisibility;
   }

   public int getWidth() {
      return this.mVisibility == 8 ? 0 : this.mWidth;
   }

   public int getX() {
      ConstraintWidget var1 = this.mParent;
      return var1 != null && var1 instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer)var1).mPaddingLeft + this.mX : this.mX;
   }

   public int getY() {
      ConstraintWidget var1 = this.mParent;
      return var1 != null && var1 instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer)var1).mPaddingTop + this.mY : this.mY;
   }

   public boolean hasBaseline() {
      return this.hasBaseline;
   }

   public boolean hasDanglingDimension(int var1) {
      boolean var5 = true;
      boolean var4 = true;
      byte var2;
      byte var6;
      if (var1 == 0) {
         if (this.mLeft.mTarget != null) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         if (this.mRight.mTarget != null) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (var6 + var2 >= 2) {
            var4 = false;
         }

         return var4;
      } else {
         if (this.mTop.mTarget != null) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         if (this.mBottom.mTarget != null) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         byte var3;
         if (this.mBaseline.mTarget != null) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         if (var6 + var2 + var3 < 2) {
            var4 = var5;
         } else {
            var4 = false;
         }

         return var4;
      }
   }

   public boolean hasDependencies() {
      int var2 = this.mAnchors.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         if (((ConstraintAnchor)this.mAnchors.get(var1)).hasDependents()) {
            return true;
         }
      }

      return false;
   }

   public void immediateConnect(ConstraintAnchor.Type var1, ConstraintWidget var2, ConstraintAnchor.Type var3, int var4, int var5) {
      this.getAnchor(var1).connect(var2.getAnchor(var3), var4, var5, true);
   }

   public boolean isHeightWrapContent() {
      return this.mIsHeightWrapContent;
   }

   public boolean isInHorizontalChain() {
      return this.mLeft.mTarget != null && this.mLeft.mTarget.mTarget == this.mLeft || this.mRight.mTarget != null && this.mRight.mTarget.mTarget == this.mRight;
   }

   public boolean isInPlaceholder() {
      return this.inPlaceholder;
   }

   public boolean isInVerticalChain() {
      return this.mTop.mTarget != null && this.mTop.mTarget.mTarget == this.mTop || this.mBottom.mTarget != null && this.mBottom.mTarget.mTarget == this.mBottom;
   }

   public boolean isInVirtualLayout() {
      return this.mInVirtuaLayout;
   }

   public boolean isMeasureRequested() {
      boolean var1;
      if (this.mMeasureRequested && this.mVisibility != 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isResolvedHorizontally() {
      boolean var1;
      if (this.resolvedHorizontal || this.mLeft.hasFinalValue() && this.mRight.hasFinalValue()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isResolvedVertically() {
      boolean var1;
      if (this.resolvedVertical || this.mTop.hasFinalValue() && this.mBottom.hasFinalValue()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isRoot() {
      boolean var1;
      if (this.mParent == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSpreadHeight() {
      int var1 = this.mMatchConstraintDefaultHeight;
      boolean var2 = true;
      if (var1 != 0 || this.mDimensionRatio != 0.0F || this.mMatchConstraintMinHeight != 0 || this.mMatchConstraintMaxHeight != 0 || this.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var2 = false;
      }

      return var2;
   }

   public boolean isSpreadWidth() {
      int var1 = this.mMatchConstraintDefaultWidth;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 == 0) {
         var2 = var3;
         if (this.mDimensionRatio == 0.0F) {
            var2 = var3;
            if (this.mMatchConstraintMinWidth == 0) {
               var2 = var3;
               if (this.mMatchConstraintMaxWidth == 0) {
                  var2 = var3;
                  if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var2 = true;
                  }
               }
            }
         }
      }

      return var2;
   }

   public boolean isWidthWrapContent() {
      return this.mIsWidthWrapContent;
   }

   public boolean oppositeDimensionDependsOn(int var1) {
      boolean var3 = true;
      byte var2;
      if (var1 == 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      DimensionBehaviour[] var5 = this.mListDimensionBehaviors;
      DimensionBehaviour var4 = var5[var1];
      DimensionBehaviour var6 = var5[var2];
      if (var4 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var6 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var3 = false;
      }

      return var3;
   }

   public boolean oppositeDimensionsTied() {
      DimensionBehaviour[] var3 = this.mListDimensionBehaviors;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var1 = var2;
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var1 = true;
         }
      }

      return var1;
   }

   public void reset() {
      this.mLeft.reset();
      this.mTop.reset();
      this.mRight.reset();
      this.mBottom.reset();
      this.mBaseline.reset();
      this.mCenterX.reset();
      this.mCenterY.reset();
      this.mCenter.reset();
      this.mParent = null;
      this.mCircleConstraintAngle = 0.0F;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      this.mMinWidth = 0;
      this.mMinHeight = 0;
      float var1 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var1;
      this.mVerticalBiasPercent = var1;
      this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
      this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
      this.mCompanionWidget = null;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mType = null;
      this.mHorizontalWrapVisited = false;
      this.mVerticalWrapVisited = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mHorizontalChainFixedPosition = false;
      this.mVerticalChainFixedPosition = false;
      float[] var2 = this.mWeight;
      var2[0] = -1.0F;
      var2[1] = -1.0F;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      int[] var3 = this.mMaxDimension;
      var3[0] = Integer.MAX_VALUE;
      var3[1] = Integer.MAX_VALUE;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
      this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMinHeight = 0;
      this.mResolvedHasRatio = false;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mGroupsToSolver = false;
      boolean[] var4 = this.isTerminalWidget;
      var4[0] = true;
      var4[1] = true;
      this.mInVirtuaLayout = false;
      var4 = this.mIsInBarrier;
      var4[0] = false;
      var4[1] = false;
      this.mMeasureRequested = true;
   }

   public void resetAllConstraints() {
      this.resetAnchors();
      this.setVerticalBiasPercent(DEFAULT_BIAS);
      this.setHorizontalBiasPercent(DEFAULT_BIAS);
   }

   public void resetAnchor(ConstraintAnchor var1) {
      if (this.getParent() == null || !(this.getParent() instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer)this.getParent()).handlesInternalConstraints()) {
         ConstraintAnchor var2 = this.getAnchor(ConstraintAnchor.Type.LEFT);
         ConstraintAnchor var8 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
         ConstraintAnchor var5 = this.getAnchor(ConstraintAnchor.Type.TOP);
         ConstraintAnchor var3 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
         ConstraintAnchor var4 = this.getAnchor(ConstraintAnchor.Type.CENTER);
         ConstraintAnchor var7 = this.getAnchor(ConstraintAnchor.Type.CENTER_X);
         ConstraintAnchor var6 = this.getAnchor(ConstraintAnchor.Type.CENTER_Y);
         if (var1 == var4) {
            if (var2.isConnected() && var8.isConnected() && var2.getTarget() == var8.getTarget()) {
               var2.reset();
               var8.reset();
            }

            if (var5.isConnected() && var3.isConnected() && var5.getTarget() == var3.getTarget()) {
               var5.reset();
               var3.reset();
            }

            this.mHorizontalBiasPercent = 0.5F;
            this.mVerticalBiasPercent = 0.5F;
         } else if (var1 == var7) {
            if (var2.isConnected() && var8.isConnected() && var2.getTarget().getOwner() == var8.getTarget().getOwner()) {
               var2.reset();
               var8.reset();
            }

            this.mHorizontalBiasPercent = 0.5F;
         } else if (var1 == var6) {
            if (var5.isConnected() && var3.isConnected() && var5.getTarget().getOwner() == var3.getTarget().getOwner()) {
               var5.reset();
               var3.reset();
            }

            this.mVerticalBiasPercent = 0.5F;
         } else if (var1 != var2 && var1 != var8) {
            if ((var1 == var5 || var1 == var3) && var5.isConnected() && var5.getTarget() == var3.getTarget()) {
               var4.reset();
            }
         } else if (var2.isConnected() && var2.getTarget() == var8.getTarget()) {
            var4.reset();
         }

         var1.reset();
      }
   }

   public void resetAnchors() {
      ConstraintWidget var3 = this.getParent();
      if (var3 == null || !(var3 instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer)this.getParent()).handlesInternalConstraints()) {
         int var1 = 0;

         for(int var2 = this.mAnchors.size(); var1 < var2; ++var1) {
            ((ConstraintAnchor)this.mAnchors.get(var1)).reset();
         }

      }
   }

   public void resetFinalResolution() {
      int var1 = 0;
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;

      for(int var2 = this.mAnchors.size(); var1 < var2; ++var1) {
         ((ConstraintAnchor)this.mAnchors.get(var1)).resetFinalResolution();
      }

   }

   public void resetSolverVariables(Cache var1) {
      this.mLeft.resetSolverVariable(var1);
      this.mTop.resetSolverVariable(var1);
      this.mRight.resetSolverVariable(var1);
      this.mBottom.resetSolverVariable(var1);
      this.mBaseline.resetSolverVariable(var1);
      this.mCenter.resetSolverVariable(var1);
      this.mCenterX.resetSolverVariable(var1);
      this.mCenterY.resetSolverVariable(var1);
   }

   public void setBaselineDistance(int var1) {
      this.mBaselineDistance = var1;
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.hasBaseline = var2;
   }

   public void setCompanionWidget(Object var1) {
      this.mCompanionWidget = var1;
   }

   public void setContainerItemSkip(int var1) {
      if (var1 >= 0) {
         this.mContainerItemSkip = var1;
      } else {
         this.mContainerItemSkip = 0;
      }

   }

   public void setDebugName(String var1) {
      this.mDebugName = var1;
   }

   public void setDebugSolverName(LinearSystem var1, String var2) {
      this.mDebugName = var2;
      SolverVariable var6 = var1.createObjectVariable(this.mLeft);
      SolverVariable var5 = var1.createObjectVariable(this.mTop);
      SolverVariable var4 = var1.createObjectVariable(this.mRight);
      SolverVariable var3 = var1.createObjectVariable(this.mBottom);
      StringBuilder var7 = new StringBuilder();
      var7.append(var2);
      var7.append(".left");
      var6.setName(var7.toString());
      StringBuilder var12 = new StringBuilder();
      var12.append(var2);
      var12.append(".top");
      var5.setName(var12.toString());
      StringBuilder var11 = new StringBuilder();
      var11.append(var2);
      var11.append(".right");
      var4.setName(var11.toString());
      StringBuilder var10 = new StringBuilder();
      var10.append(var2);
      var10.append(".bottom");
      var3.setName(var10.toString());
      SolverVariable var8 = var1.createObjectVariable(this.mBaseline);
      StringBuilder var9 = new StringBuilder();
      var9.append(var2);
      var9.append(".baseline");
      var8.setName(var9.toString());
   }

   public void setDimension(int var1, int var2) {
      this.mWidth = var1;
      int var3 = this.mMinWidth;
      if (var1 < var3) {
         this.mWidth = var3;
      }

      this.mHeight = var2;
      var1 = this.mMinHeight;
      if (var2 < var1) {
         this.mHeight = var1;
      }

   }

   public void setDimensionRatio(float var1, int var2) {
      this.mDimensionRatio = var1;
      this.mDimensionRatioSide = var2;
   }

   public void setDimensionRatio(String var1) {
      if (var1 != null && var1.length() != 0) {
         int var6 = -1;
         int var8 = var1.length();
         int var9 = var1.indexOf(44);
         byte var7 = 0;
         byte var4 = (byte)var6;
         int var5 = var7;
         String var10;
         if (var9 > 0) {
            var4 = (byte)var6;
            var5 = var7;
            if (var9 < var8 - 1) {
               var10 = var1.substring(0, var9);
               if (var10.equalsIgnoreCase("W")) {
                  var4 = 0;
               } else {
                  var4 = (byte)var6;
                  if (var10.equalsIgnoreCase("H")) {
                     var4 = 1;
                  }
               }

               var5 = var9 + 1;
            }
         }

         float var2;
         label88: {
            var6 = var1.indexOf(58);
            boolean var10001;
            if (var6 >= 0 && var6 < var8 - 1) {
               var10 = var1.substring(var5, var6);
               var1 = var1.substring(var6 + 1);
               if (var10.length() > 0 && var1.length() > 0) {
                  label89: {
                     float var3;
                     try {
                        var3 = Float.parseFloat(var10);
                        var2 = Float.parseFloat(var1);
                     } catch (NumberFormatException var14) {
                        var10001 = false;
                        break label89;
                     }

                     if (var3 > 0.0F && var2 > 0.0F) {
                        if (var4 == 1) {
                           try {
                              var2 = Math.abs(var2 / var3);
                              break label88;
                           } catch (NumberFormatException var13) {
                              var10001 = false;
                           }
                        } else {
                           try {
                              var2 = Math.abs(var3 / var2);
                              break label88;
                           } catch (NumberFormatException var11) {
                              var10001 = false;
                           }
                        }
                     }
                  }
               }
            } else {
               var1 = var1.substring(var5);
               if (var1.length() > 0) {
                  try {
                     var2 = Float.parseFloat(var1);
                     break label88;
                  } catch (NumberFormatException var12) {
                     var10001 = false;
                  }
               }
            }

            var2 = 0.0F;
         }

         if (var2 > 0.0F) {
            this.mDimensionRatio = var2;
            this.mDimensionRatioSide = var4;
         }

      } else {
         this.mDimensionRatio = 0.0F;
      }
   }

   public void setFinalBaseline(int var1) {
      if (this.hasBaseline) {
         int var2 = var1 - this.mBaselineDistance;
         int var3 = this.mHeight;
         this.mY = var2;
         this.mTop.setFinalValue(var2);
         this.mBottom.setFinalValue(var3 + var2);
         this.mBaseline.setFinalValue(var1);
         this.resolvedVertical = true;
      }
   }

   public void setFinalFrame(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.setFrame(var1, var2, var3, var4);
      this.setBaselineDistance(var5);
      if (var6 == 0) {
         this.resolvedHorizontal = true;
         this.resolvedVertical = false;
      } else if (var6 == 1) {
         this.resolvedHorizontal = false;
         this.resolvedVertical = true;
      } else if (var6 == 2) {
         this.resolvedHorizontal = true;
         this.resolvedVertical = true;
      } else {
         this.resolvedHorizontal = false;
         this.resolvedVertical = false;
      }

   }

   public void setFinalHorizontal(int var1, int var2) {
      this.mLeft.setFinalValue(var1);
      this.mRight.setFinalValue(var2);
      this.mX = var1;
      this.mWidth = var2 - var1;
      this.resolvedHorizontal = true;
   }

   public void setFinalLeft(int var1) {
      this.mLeft.setFinalValue(var1);
      this.mX = var1;
   }

   public void setFinalTop(int var1) {
      this.mTop.setFinalValue(var1);
      this.mY = var1;
   }

   public void setFinalVertical(int var1, int var2) {
      this.mTop.setFinalValue(var1);
      this.mBottom.setFinalValue(var2);
      this.mY = var1;
      this.mHeight = var2 - var1;
      if (this.hasBaseline) {
         this.mBaseline.setFinalValue(var1 + this.mBaselineDistance);
      }

      this.resolvedVertical = true;
   }

   public void setFrame(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.setHorizontalDimension(var1, var2);
      } else if (var3 == 1) {
         this.setVerticalDimension(var1, var2);
      }

   }

   public void setFrame(int var1, int var2, int var3, int var4) {
      int var5 = var3 - var1;
      var3 = var4 - var2;
      this.mX = var1;
      this.mY = var2;
      if (this.mVisibility == 8) {
         this.mWidth = 0;
         this.mHeight = 0;
      } else {
         var1 = var5;
         if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED) {
            var2 = this.mWidth;
            var1 = var5;
            if (var5 < var2) {
               var1 = var2;
            }
         }

         var2 = var3;
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
            var4 = this.mHeight;
            var2 = var3;
            if (var3 < var4) {
               var2 = var4;
            }
         }

         this.mWidth = var1;
         this.mHeight = var2;
         var3 = this.mMinHeight;
         if (var2 < var3) {
            this.mHeight = var3;
         }

         var2 = this.mMinWidth;
         if (var1 < var2) {
            this.mWidth = var2;
         }

      }
   }

   public void setGoneMargin(ConstraintAnchor.Type var1, int var2) {
      int var3 = null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[var1.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 == 4) {
                  this.mBottom.mGoneMargin = var2;
               }
            } else {
               this.mRight.mGoneMargin = var2;
            }
         } else {
            this.mTop.mGoneMargin = var2;
         }
      } else {
         this.mLeft.mGoneMargin = var2;
      }

   }

   public void setHasBaseline(boolean var1) {
      this.hasBaseline = var1;
   }

   public void setHeight(int var1) {
      this.mHeight = var1;
      int var2 = this.mMinHeight;
      if (var1 < var2) {
         this.mHeight = var2;
      }

   }

   public void setHeightWrapContent(boolean var1) {
      this.mIsHeightWrapContent = var1;
   }

   public void setHorizontalBiasPercent(float var1) {
      this.mHorizontalBiasPercent = var1;
   }

   public void setHorizontalChainStyle(int var1) {
      this.mHorizontalChainStyle = var1;
   }

   public void setHorizontalDimension(int var1, int var2) {
      this.mX = var1;
      var1 = var2 - var1;
      this.mWidth = var1;
      var2 = this.mMinWidth;
      if (var1 < var2) {
         this.mWidth = var2;
      }

   }

   public void setHorizontalDimensionBehaviour(DimensionBehaviour var1) {
      this.mListDimensionBehaviors[0] = var1;
   }

   public void setHorizontalMatchStyle(int var1, int var2, int var3, float var4) {
      this.mMatchConstraintDefaultWidth = var1;
      this.mMatchConstraintMinWidth = var2;
      var2 = var3;
      if (var3 == Integer.MAX_VALUE) {
         var2 = 0;
      }

      this.mMatchConstraintMaxWidth = var2;
      this.mMatchConstraintPercentWidth = var4;
      if (var4 > 0.0F && var4 < 1.0F && var1 == 0) {
         this.mMatchConstraintDefaultWidth = 2;
      }

   }

   public void setHorizontalWeight(float var1) {
      this.mWeight[0] = var1;
   }

   protected void setInBarrier(int var1, boolean var2) {
      this.mIsInBarrier[var1] = var2;
   }

   public void setInPlaceholder(boolean var1) {
      this.inPlaceholder = var1;
   }

   public void setInVirtualLayout(boolean var1) {
      this.mInVirtuaLayout = var1;
   }

   public void setLastMeasureSpec(int var1, int var2) {
      this.mLastHorizontalMeasureSpec = var1;
      this.mLastVerticalMeasureSpec = var2;
      this.setMeasureRequested(false);
   }

   public void setLength(int var1, int var2) {
      if (var2 == 0) {
         this.setWidth(var1);
      } else if (var2 == 1) {
         this.setHeight(var1);
      }

   }

   public void setMaxHeight(int var1) {
      this.mMaxDimension[1] = var1;
   }

   public void setMaxWidth(int var1) {
      this.mMaxDimension[0] = var1;
   }

   public void setMeasureRequested(boolean var1) {
      this.mMeasureRequested = var1;
   }

   public void setMinHeight(int var1) {
      if (var1 < 0) {
         this.mMinHeight = 0;
      } else {
         this.mMinHeight = var1;
      }

   }

   public void setMinWidth(int var1) {
      if (var1 < 0) {
         this.mMinWidth = 0;
      } else {
         this.mMinWidth = var1;
      }

   }

   public void setOffset(int var1, int var2) {
      this.mOffsetX = var1;
      this.mOffsetY = var2;
   }

   public void setOrigin(int var1, int var2) {
      this.mX = var1;
      this.mY = var2;
   }

   public void setParent(ConstraintWidget var1) {
      this.mParent = var1;
   }

   void setRelativePositioning(int var1, int var2) {
      if (var2 == 0) {
         this.mRelX = var1;
      } else if (var2 == 1) {
         this.mRelY = var1;
      }

   }

   public void setType(String var1) {
      this.mType = var1;
   }

   public void setVerticalBiasPercent(float var1) {
      this.mVerticalBiasPercent = var1;
   }

   public void setVerticalChainStyle(int var1) {
      this.mVerticalChainStyle = var1;
   }

   public void setVerticalDimension(int var1, int var2) {
      this.mY = var1;
      var1 = var2 - var1;
      this.mHeight = var1;
      var2 = this.mMinHeight;
      if (var1 < var2) {
         this.mHeight = var2;
      }

   }

   public void setVerticalDimensionBehaviour(DimensionBehaviour var1) {
      this.mListDimensionBehaviors[1] = var1;
   }

   public void setVerticalMatchStyle(int var1, int var2, int var3, float var4) {
      this.mMatchConstraintDefaultHeight = var1;
      this.mMatchConstraintMinHeight = var2;
      var2 = var3;
      if (var3 == Integer.MAX_VALUE) {
         var2 = 0;
      }

      this.mMatchConstraintMaxHeight = var2;
      this.mMatchConstraintPercentHeight = var4;
      if (var4 > 0.0F && var4 < 1.0F && var1 == 0) {
         this.mMatchConstraintDefaultHeight = 2;
      }

   }

   public void setVerticalWeight(float var1) {
      this.mWeight[1] = var1;
   }

   public void setVisibility(int var1) {
      this.mVisibility = var1;
   }

   public void setWidth(int var1) {
      this.mWidth = var1;
      int var2 = this.mMinWidth;
      if (var1 < var2) {
         this.mWidth = var2;
      }

   }

   public void setWidthWrapContent(boolean var1) {
      this.mIsWidthWrapContent = var1;
   }

   public void setX(int var1) {
      this.mX = var1;
   }

   public void setY(int var1) {
      this.mY = var1;
   }

   public void setupDimensionRatio(boolean var1, boolean var2, boolean var3, boolean var4) {
      if (this.mResolvedDimensionRatioSide == -1) {
         if (var3 && !var4) {
            this.mResolvedDimensionRatioSide = 0;
         } else if (!var3 && var4) {
            this.mResolvedDimensionRatioSide = 1;
            if (this.mDimensionRatioSide == -1) {
               this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
            }
         }
      }

      if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
         this.mResolvedDimensionRatioSide = 1;
      } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
         this.mResolvedDimensionRatioSide = 0;
      }

      if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
         if (this.mTop.isConnected() && this.mBottom.isConnected()) {
            this.mResolvedDimensionRatioSide = 0;
         } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
            this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
            this.mResolvedDimensionRatioSide = 1;
         }
      }

      if (this.mResolvedDimensionRatioSide == -1) {
         int var5 = this.mMatchConstraintMinWidth;
         if (var5 > 0 && this.mMatchConstraintMinHeight == 0) {
            this.mResolvedDimensionRatioSide = 0;
         } else if (var5 == 0 && this.mMatchConstraintMinHeight > 0) {
            this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
            this.mResolvedDimensionRatioSide = 1;
         }
      }

   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      String var1 = this.mType;
      String var2 = "";
      StringBuilder var4;
      if (var1 != null) {
         var4 = new StringBuilder();
         var4.append("type: ");
         var4.append(this.mType);
         var4.append(" ");
         var1 = var4.toString();
      } else {
         var1 = "";
      }

      var3.append(var1);
      var1 = var2;
      if (this.mDebugName != null) {
         var4 = new StringBuilder();
         var4.append("id: ");
         var4.append(this.mDebugName);
         var4.append(" ");
         var1 = var4.toString();
      }

      var3.append(var1);
      var3.append("(");
      var3.append(this.mX);
      var3.append(", ");
      var3.append(this.mY);
      var3.append(") - (");
      var3.append(this.mWidth);
      var3.append(" x ");
      var3.append(this.mHeight);
      var3.append(")");
      return var3.toString();
   }

   public void updateFromRuns(boolean var1, boolean var2) {
      int var3;
      int var4;
      int var5;
      int var6;
      boolean var8;
      boolean var9;
      label63: {
         var9 = var1 & this.horizontalRun.isResolved();
         var8 = var2 & this.verticalRun.isResolved();
         var4 = this.horizontalRun.start.value;
         var3 = this.verticalRun.start.value;
         var6 = this.horizontalRun.end.value;
         int var7 = this.verticalRun.end.value;
         if (var6 - var4 >= 0 && var7 - var3 >= 0 && var4 != Integer.MIN_VALUE && var4 != Integer.MAX_VALUE && var3 != Integer.MIN_VALUE && var3 != Integer.MAX_VALUE && var6 != Integer.MIN_VALUE && var6 != Integer.MAX_VALUE && var7 != Integer.MIN_VALUE) {
            var5 = var7;
            if (var7 != Integer.MAX_VALUE) {
               break label63;
            }
         }

         var4 = 0;
         var3 = 0;
         var6 = 0;
         var5 = 0;
      }

      var6 -= var4;
      var5 -= var3;
      if (var9) {
         this.mX = var4;
      }

      if (var8) {
         this.mY = var3;
      }

      if (this.mVisibility == 8) {
         this.mWidth = 0;
         this.mHeight = 0;
      } else {
         if (var9) {
            var3 = var6;
            if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED) {
               var4 = this.mWidth;
               var3 = var6;
               if (var6 < var4) {
                  var3 = var4;
               }
            }

            this.mWidth = var3;
            var4 = this.mMinWidth;
            if (var3 < var4) {
               this.mWidth = var4;
            }
         }

         if (var8) {
            var3 = var5;
            if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
               var4 = this.mHeight;
               var3 = var5;
               if (var5 < var4) {
                  var3 = var4;
               }
            }

            this.mHeight = var3;
            var4 = this.mMinHeight;
            if (var3 < var4) {
               this.mHeight = var4;
            }
         }

      }
   }

   public void updateFromSolver(LinearSystem var1, boolean var2) {
      int var4 = var1.getObjectVariableValue(this.mLeft);
      int var8 = var1.getObjectVariableValue(this.mTop);
      int var6 = var1.getObjectVariableValue(this.mRight);
      int var7 = var1.getObjectVariableValue(this.mBottom);
      int var5 = var4;
      int var3 = var6;
      if (var2) {
         HorizontalWidgetRun var9 = this.horizontalRun;
         var5 = var4;
         var3 = var6;
         if (var9 != null) {
            var5 = var4;
            var3 = var6;
            if (var9.start.resolved) {
               var5 = var4;
               var3 = var6;
               if (this.horizontalRun.end.resolved) {
                  var5 = this.horizontalRun.start.value;
                  var3 = this.horizontalRun.end.value;
               }
            }
         }
      }

      var6 = var8;
      var4 = var7;
      if (var2) {
         VerticalWidgetRun var10 = this.verticalRun;
         var6 = var8;
         var4 = var7;
         if (var10 != null) {
            var6 = var8;
            var4 = var7;
            if (var10.start.resolved) {
               var6 = var8;
               var4 = var7;
               if (this.verticalRun.end.resolved) {
                  var6 = this.verticalRun.start.value;
                  var4 = this.verticalRun.end.value;
               }
            }
         }
      }

      label44: {
         if (var3 - var5 >= 0 && var4 - var6 >= 0 && var5 != Integer.MIN_VALUE && var5 != Integer.MAX_VALUE && var6 != Integer.MIN_VALUE && var6 != Integer.MAX_VALUE && var3 != Integer.MIN_VALUE && var3 != Integer.MAX_VALUE && var4 != Integer.MIN_VALUE) {
            var7 = var5;
            var5 = var3;
            var3 = var4;
            if (var4 != Integer.MAX_VALUE) {
               break label44;
            }
         }

         var3 = 0;
         var7 = 0;
         var6 = 0;
         var5 = 0;
      }

      this.setFrame(var7, var6, var5, var3);
   }

   public static enum DimensionBehaviour {
      private static final DimensionBehaviour[] $VALUES;
      FIXED,
      MATCH_CONSTRAINT,
      MATCH_PARENT,
      WRAP_CONTENT;

      static {
         DimensionBehaviour var3 = new DimensionBehaviour("FIXED", 0);
         FIXED = var3;
         DimensionBehaviour var0 = new DimensionBehaviour("WRAP_CONTENT", 1);
         WRAP_CONTENT = var0;
         DimensionBehaviour var1 = new DimensionBehaviour("MATCH_CONSTRAINT", 2);
         MATCH_CONSTRAINT = var1;
         DimensionBehaviour var2 = new DimensionBehaviour("MATCH_PARENT", 3);
         MATCH_PARENT = var2;
         $VALUES = new DimensionBehaviour[]{var3, var0, var1, var2};
      }
   }
}
