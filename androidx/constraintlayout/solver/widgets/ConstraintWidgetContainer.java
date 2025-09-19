package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.solver.widgets.analyzer.Direct;
import androidx.constraintlayout.solver.widgets.analyzer.Grouping;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintWidgetContainer extends WidgetContainer {
   private static final boolean DEBUG = false;
   static final boolean DEBUG_GRAPH = false;
   private static final boolean DEBUG_LAYOUT = false;
   private static final int MAX_ITERATIONS = 8;
   static int mycounter;
   private WeakReference<ConstraintAnchor> horizontalWrapMax = null;
   private WeakReference<ConstraintAnchor> horizontalWrapMin = null;
   BasicMeasure mBasicMeasureSolver = new BasicMeasure(this);
   int mDebugSolverPassCount = 0;
   public DependencyGraph mDependencyGraph = new DependencyGraph(this);
   public boolean mGroupsWrapOptimized = false;
   private boolean mHeightMeasuredTooSmall = false;
   ChainHead[] mHorizontalChainsArray = new ChainHead[4];
   public int mHorizontalChainsSize = 0;
   public boolean mHorizontalWrapOptimized = false;
   private boolean mIsRtl = false;
   public BasicMeasure.Measure mMeasure = new BasicMeasure.Measure();
   protected BasicMeasure.Measurer mMeasurer = null;
   public Metrics mMetrics;
   private int mOptimizationLevel = 257;
   int mPaddingBottom;
   int mPaddingLeft;
   int mPaddingRight;
   int mPaddingTop;
   public boolean mSkipSolver = false;
   protected LinearSystem mSystem = new LinearSystem();
   ChainHead[] mVerticalChainsArray = new ChainHead[4];
   public int mVerticalChainsSize = 0;
   public boolean mVerticalWrapOptimized = false;
   private boolean mWidthMeasuredTooSmall = false;
   public int mWrapFixedHeight = 0;
   public int mWrapFixedWidth = 0;
   private WeakReference<ConstraintAnchor> verticalWrapMax = null;
   private WeakReference<ConstraintAnchor> verticalWrapMin = null;

   public ConstraintWidgetContainer() {
   }

   public ConstraintWidgetContainer(int var1, int var2) {
      super(var1, var2);
   }

   public ConstraintWidgetContainer(int var1, int var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public ConstraintWidgetContainer(String var1, int var2, int var3) {
      super(var2, var3);
      this.setDebugName(var1);
   }

   private void addHorizontalChain(ConstraintWidget var1) {
      int var2 = this.mHorizontalChainsSize;
      ChainHead[] var3 = this.mHorizontalChainsArray;
      if (var2 + 1 >= var3.length) {
         this.mHorizontalChainsArray = (ChainHead[])Arrays.copyOf(var3, var3.length * 2);
      }

      this.mHorizontalChainsArray[this.mHorizontalChainsSize] = new ChainHead(var1, 0, this.isRtl());
      ++this.mHorizontalChainsSize;
   }

   private void addMaxWrap(ConstraintAnchor var1, SolverVariable var2) {
      SolverVariable var3 = this.mSystem.createObjectVariable(var1);
      this.mSystem.addGreaterThan(var2, var3, 0, 5);
   }

   private void addMinWrap(ConstraintAnchor var1, SolverVariable var2) {
      SolverVariable var3 = this.mSystem.createObjectVariable(var1);
      this.mSystem.addGreaterThan(var3, var2, 0, 5);
   }

   private void addVerticalChain(ConstraintWidget var1) {
      int var2 = this.mVerticalChainsSize;
      ChainHead[] var3 = this.mVerticalChainsArray;
      if (var2 + 1 >= var3.length) {
         this.mVerticalChainsArray = (ChainHead[])Arrays.copyOf(var3, var3.length * 2);
      }

      this.mVerticalChainsArray[this.mVerticalChainsSize] = new ChainHead(var1, 1, this.isRtl());
      ++this.mVerticalChainsSize;
   }

   public static boolean measure(ConstraintWidget var0, BasicMeasure.Measurer var1, BasicMeasure.Measure var2, int var3) {
      if (var1 == null) {
         return false;
      } else {
         var2.horizontalBehavior = var0.getHorizontalDimensionBehaviour();
         var2.verticalBehavior = var0.getVerticalDimensionBehaviour();
         var2.horizontalDimension = var0.getWidth();
         var2.verticalDimension = var0.getHeight();
         var2.measuredNeedsSolverPass = false;
         var2.measureStrategy = var3;
         boolean var4;
         if (var2.horizontalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var4 = true;
         } else {
            var4 = false;
         }

         boolean var8;
         if (var2.verticalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var8 = true;
         } else {
            var8 = false;
         }

         boolean var7;
         if (var4 && var0.mDimensionRatio > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         boolean var6;
         if (var8 && var0.mDimensionRatio > 0.0F) {
            var6 = true;
         } else {
            var6 = false;
         }

         boolean var5 = var4;
         if (var4) {
            var5 = var4;
            if (var0.hasDanglingDimension(0)) {
               var5 = var4;
               if (var0.mMatchConstraintDefaultWidth == 0) {
                  var5 = var4;
                  if (!var7) {
                     var2.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                     if (var8 && var0.mMatchConstraintDefaultHeight == 0) {
                        var2.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                     }

                     var5 = false;
                  }
               }
            }
         }

         var4 = var8;
         if (var8) {
            var4 = var8;
            if (var0.hasDanglingDimension(1)) {
               var4 = var8;
               if (var0.mMatchConstraintDefaultHeight == 0) {
                  var4 = var8;
                  if (!var6) {
                     var2.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                     if (var5 && var0.mMatchConstraintDefaultWidth == 0) {
                        var2.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                     }

                     var4 = false;
                  }
               }
            }
         }

         if (var0.isResolvedHorizontally()) {
            var2.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            var5 = false;
         }

         if (var0.isResolvedVertically()) {
            var2.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            var4 = false;
         }

         if (var7) {
            if (var0.mResolvedMatchConstraintDefault[0] == 4) {
               var2.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!var4) {
               if (var2.verticalBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                  var3 = var2.verticalDimension;
               } else {
                  var2.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var1.measure(var0, var2);
                  var3 = var2.measuredHeight;
               }

               var2.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
               if (var0.mDimensionRatioSide != 0 && var0.mDimensionRatioSide != -1) {
                  var2.horizontalDimension = (int)(var0.getDimensionRatio() / (float)var3);
               } else {
                  var2.horizontalDimension = (int)(var0.getDimensionRatio() * (float)var3);
               }
            }
         }

         if (var6) {
            if (var0.mResolvedMatchConstraintDefault[1] == 4) {
               var2.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!var5) {
               if (var2.horizontalBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                  var3 = var2.horizontalDimension;
               } else {
                  var2.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var1.measure(var0, var2);
                  var3 = var2.measuredWidth;
               }

               var2.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
               if (var0.mDimensionRatioSide != 0 && var0.mDimensionRatioSide != -1) {
                  var2.verticalDimension = (int)((float)var3 * var0.getDimensionRatio());
               } else {
                  var2.verticalDimension = (int)((float)var3 / var0.getDimensionRatio());
               }
            }
         }

         var1.measure(var0, var2);
         var0.setWidth(var2.measuredWidth);
         var0.setHeight(var2.measuredHeight);
         var0.setHasBaseline(var2.measuredHasBaseline);
         var0.setBaselineDistance(var2.measuredBaseline);
         var2.measureStrategy = BasicMeasure.Measure.SELF_DIMENSIONS;
         return var2.measuredNeedsSolverPass;
      }
   }

   private void resetChains() {
      this.mHorizontalChainsSize = 0;
      this.mVerticalChainsSize = 0;
   }

   void addChain(ConstraintWidget var1, int var2) {
      if (var2 == 0) {
         this.addHorizontalChain(var1);
      } else if (var2 == 1) {
         this.addVerticalChain(var1);
      }

   }

   public boolean addChildrenToSolver(LinearSystem var1) {
      boolean var5 = this.optimizeFor(64);
      this.addToSolver(var1, var5);
      int var4 = this.mChildren.size();
      int var2 = 0;

      boolean var3;
      ConstraintWidget var6;
      for(var3 = false; var2 < var4; ++var2) {
         var6 = (ConstraintWidget)this.mChildren.get(var2);
         var6.setInBarrier(0, false);
         var6.setInBarrier(1, false);
         if (var6 instanceof Barrier) {
            var3 = true;
         }
      }

      if (var3) {
         for(var2 = 0; var2 < var4; ++var2) {
            var6 = (ConstraintWidget)this.mChildren.get(var2);
            if (var6 instanceof Barrier) {
               ((Barrier)var6).markWidgets();
            }
         }
      }

      for(var2 = 0; var2 < var4; ++var2) {
         var6 = (ConstraintWidget)this.mChildren.get(var2);
         if (var6.addFirst()) {
            var6.addToSolver(var1, var5);
         }
      }

      if (LinearSystem.USE_DEPENDENCY_ORDERING) {
         HashSet var10 = new HashSet();

         ConstraintWidget var7;
         for(var2 = 0; var2 < var4; ++var2) {
            var7 = (ConstraintWidget)this.mChildren.get(var2);
            if (!var7.addFirst()) {
               var10.add(var7);
            }
         }

         byte var9;
         if (this.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var9 = 0;
         } else {
            var9 = 1;
         }

         this.addChildrenToSolverByDependency(this, var1, var10, var9, false);
         Iterator var11 = var10.iterator();

         while(var11.hasNext()) {
            var7 = (ConstraintWidget)var11.next();
            Optimizer.checkMatchParent(this, var1, var7);
            var7.addToSolver(var1, var5);
         }
      } else {
         for(var2 = 0; var2 < var4; ++var2) {
            ConstraintWidget var8 = (ConstraintWidget)this.mChildren.get(var2);
            if (var8 instanceof ConstraintWidgetContainer) {
               ConstraintWidget.DimensionBehaviour var12 = var8.mListDimensionBehaviors[0];
               ConstraintWidget.DimensionBehaviour var13 = var8.mListDimensionBehaviors[1];
               if (var12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               }

               if (var13 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               }

               var8.addToSolver(var1, var5);
               if (var12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setHorizontalDimensionBehaviour(var12);
               }

               if (var13 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setVerticalDimensionBehaviour(var13);
               }
            } else {
               Optimizer.checkMatchParent(this, var1, var8);
               if (!var8.addFirst()) {
                  var8.addToSolver(var1, var5);
               }
            }
         }
      }

      if (this.mHorizontalChainsSize > 0) {
         Chain.applyChainConstraints(this, var1, (ArrayList)null, 0);
      }

      if (this.mVerticalChainsSize > 0) {
         Chain.applyChainConstraints(this, var1, (ArrayList)null, 1);
      }

      return true;
   }

   public void addHorizontalWrapMaxVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.horizontalWrapMax;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > ((ConstraintAnchor)this.horizontalWrapMax.get()).getFinalValue()) {
         this.horizontalWrapMax = new WeakReference(var1);
      }

   }

   public void addHorizontalWrapMinVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.horizontalWrapMin;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > ((ConstraintAnchor)this.horizontalWrapMin.get()).getFinalValue()) {
         this.horizontalWrapMin = new WeakReference(var1);
      }

   }

   void addVerticalWrapMaxVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.verticalWrapMax;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > ((ConstraintAnchor)this.verticalWrapMax.get()).getFinalValue()) {
         this.verticalWrapMax = new WeakReference(var1);
      }

   }

   void addVerticalWrapMinVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.verticalWrapMin;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > ((ConstraintAnchor)this.verticalWrapMin.get()).getFinalValue()) {
         this.verticalWrapMin = new WeakReference(var1);
      }

   }

   public void defineTerminalWidgets() {
      this.mDependencyGraph.defineTerminalWidgets(this.getHorizontalDimensionBehaviour(), this.getVerticalDimensionBehaviour());
   }

   public boolean directMeasure(boolean var1) {
      return this.mDependencyGraph.directMeasure(var1);
   }

   public boolean directMeasureSetup(boolean var1) {
      return this.mDependencyGraph.directMeasureSetup(var1);
   }

   public boolean directMeasureWithOrientation(boolean var1, int var2) {
      return this.mDependencyGraph.directMeasureWithOrientation(var1, var2);
   }

   public void fillMetrics(Metrics var1) {
      this.mMetrics = var1;
      this.mSystem.fillMetrics(var1);
   }

   public ArrayList<Guideline> getHorizontalGuidelines() {
      ArrayList var3 = new ArrayList();
      int var2 = this.mChildren.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         ConstraintWidget var4 = (ConstraintWidget)this.mChildren.get(var1);
         if (var4 instanceof Guideline) {
            Guideline var5 = (Guideline)var4;
            if (var5.getOrientation() == 0) {
               var3.add(var5);
            }
         }
      }

      return var3;
   }

   public BasicMeasure.Measurer getMeasurer() {
      return this.mMeasurer;
   }

   public int getOptimizationLevel() {
      return this.mOptimizationLevel;
   }

   public LinearSystem getSystem() {
      return this.mSystem;
   }

   public String getType() {
      return "ConstraintLayout";
   }

   public ArrayList<Guideline> getVerticalGuidelines() {
      ArrayList var3 = new ArrayList();
      int var2 = this.mChildren.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         ConstraintWidget var4 = (ConstraintWidget)this.mChildren.get(var1);
         if (var4 instanceof Guideline) {
            Guideline var5 = (Guideline)var4;
            if (var5.getOrientation() == 1) {
               var3.add(var5);
            }
         }
      }

      return var3;
   }

   public boolean handlesInternalConstraints() {
      return false;
   }

   public void invalidateGraph() {
      this.mDependencyGraph.invalidateGraph();
   }

   public void invalidateMeasures() {
      this.mDependencyGraph.invalidateMeasures();
   }

   public boolean isHeightMeasuredTooSmall() {
      return this.mHeightMeasuredTooSmall;
   }

   public boolean isRtl() {
      return this.mIsRtl;
   }

   public boolean isWidthMeasuredTooSmall() {
      return this.mWidthMeasuredTooSmall;
   }

   public void layout() {
      this.mX = 0;
      this.mY = 0;
      this.mWidthMeasuredTooSmall = false;
      this.mHeightMeasuredTooSmall = false;
      int var9 = this.mChildren.size();
      int var2 = Math.max(0, this.getWidth());
      int var3 = Math.max(0, this.getHeight());
      ConstraintWidget.DimensionBehaviour var14 = this.mListDimensionBehaviors[1];
      ConstraintWidget.DimensionBehaviour var15 = this.mListDimensionBehaviors[0];
      Metrics var16 = this.mMetrics;
      if (var16 != null) {
         ++var16.layouts;
      }

      int var1;
      if (Optimizer.enabled(this.mOptimizationLevel, 1)) {
         Direct.solvingPass(this, this.getMeasurer());

         for(var1 = 0; var1 < var9; ++var1) {
            ConstraintWidget var46 = (ConstraintWidget)this.mChildren.get(var1);
            if (var46.isMeasureRequested() && !(var46 instanceof Guideline) && !(var46 instanceof Barrier) && !(var46 instanceof VirtualLayout) && !var46.isInVirtualLayout()) {
               ConstraintWidget.DimensionBehaviour var18 = var46.getDimensionBehaviour(0);
               ConstraintWidget.DimensionBehaviour var17 = var46.getDimensionBehaviour(1);
               boolean var4;
               if (var18 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var46.mMatchConstraintDefaultWidth != 1 && var17 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var46.mMatchConstraintDefaultHeight != 1) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var4) {
                  BasicMeasure.Measure var48 = new BasicMeasure.Measure();
                  measure(var46, this.mMeasurer, var48, BasicMeasure.Measure.SELF_DIMENSIONS);
               }
            }
         }
      }

      int var5;
      boolean var42;
      int var45;
      if (var9 > 2 && (var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && Optimizer.enabled(this.mOptimizationLevel, 1024) && Grouping.simpleSolvingPass(this, this.getMeasurer())) {
         var1 = var2;
         if (var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if (var2 < this.getWidth() && var2 > 0) {
               this.setWidth(var2);
               this.mWidthMeasuredTooSmall = true;
               var1 = var2;
            } else {
               var1 = this.getWidth();
            }
         }

         var2 = var3;
         if (var14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if (var3 < this.getHeight() && var3 > 0) {
               this.setHeight(var3);
               this.mHeightMeasuredTooSmall = true;
               var2 = var3;
            } else {
               var2 = this.getHeight();
            }
         }

         var45 = var1;
         var42 = true;
         var5 = var2;
      } else {
         var42 = false;
         var5 = var3;
         var45 = var2;
      }

      boolean var43;
      if (!this.optimizeFor(64) && !this.optimizeFor(128)) {
         var43 = false;
      } else {
         var43 = true;
      }

      this.mSystem.graphOptimizer = false;
      this.mSystem.newgraphOptimizer = false;
      if (this.mOptimizationLevel != 0 && var43) {
         this.mSystem.newgraphOptimizer = true;
      }

      ArrayList var47 = this.mChildren;
      boolean var6;
      if (this.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var6 = false;
      } else {
         var6 = true;
      }

      this.resetChains();

      ConstraintWidget var49;
      for(var2 = 0; var2 < var9; ++var2) {
         var49 = (ConstraintWidget)this.mChildren.get(var2);
         if (var49 instanceof WidgetContainer) {
            ((WidgetContainer)var49).layout();
         }
      }

      boolean var13 = this.optimizeFor(64);
      var2 = 0;

      int var8;
      for(boolean var11 = true; var11; var2 = var8) {
         var8 = var2 + 1;
         boolean var10 = var11;

         label349: {
            label348: {
               Exception var10000;
               label430: {
                  boolean var10001;
                  try {
                     this.mSystem.reset();
                  } catch (Exception var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label430;
                  }

                  var10 = var11;

                  try {
                     this.resetChains();
                  } catch (Exception var40) {
                     var10000 = var40;
                     var10001 = false;
                     break label430;
                  }

                  var10 = var11;

                  try {
                     this.createObjectVariables(this.mSystem);
                  } catch (Exception var39) {
                     var10000 = var39;
                     var10001 = false;
                     break label430;
                  }

                  for(var2 = 0; var2 < var9; ++var2) {
                     var10 = var11;

                     try {
                        ((ConstraintWidget)this.mChildren.get(var2)).createObjectVariables(this.mSystem);
                     } catch (Exception var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label430;
                     }
                  }

                  var10 = var11;

                  try {
                     var11 = this.addChildrenToSolver(this.mSystem);
                  } catch (Exception var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label430;
                  }

                  var10 = var11;

                  WeakReference var50;
                  try {
                     var50 = this.verticalWrapMin;
                  } catch (Exception var36) {
                     var10000 = var36;
                     var10001 = false;
                     break label430;
                  }

                  if (var50 != null) {
                     label432: {
                        var10 = var11;

                        try {
                           if (var50.get() == null) {
                              break label432;
                           }
                        } catch (Exception var35) {
                           var10000 = var35;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.addMinWrap((ConstraintAnchor)this.verticalWrapMin.get(), this.mSystem.createObjectVariable(this.mTop));
                        } catch (Exception var34) {
                           var10000 = var34;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.verticalWrapMin = null;
                        } catch (Exception var33) {
                           var10000 = var33;
                           var10001 = false;
                           break label430;
                        }
                     }
                  }

                  var10 = var11;

                  try {
                     var50 = this.verticalWrapMax;
                  } catch (Exception var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label430;
                  }

                  if (var50 != null) {
                     label433: {
                        var10 = var11;

                        try {
                           if (var50.get() == null) {
                              break label433;
                           }
                        } catch (Exception var31) {
                           var10000 = var31;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.addMaxWrap((ConstraintAnchor)this.verticalWrapMax.get(), this.mSystem.createObjectVariable(this.mBottom));
                        } catch (Exception var30) {
                           var10000 = var30;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.verticalWrapMax = null;
                        } catch (Exception var29) {
                           var10000 = var29;
                           var10001 = false;
                           break label430;
                        }
                     }
                  }

                  var10 = var11;

                  try {
                     var50 = this.horizontalWrapMin;
                  } catch (Exception var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label430;
                  }

                  if (var50 != null) {
                     label434: {
                        var10 = var11;

                        try {
                           if (var50.get() == null) {
                              break label434;
                           }
                        } catch (Exception var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.addMinWrap((ConstraintAnchor)this.horizontalWrapMin.get(), this.mSystem.createObjectVariable(this.mLeft));
                        } catch (Exception var26) {
                           var10000 = var26;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.horizontalWrapMin = null;
                        } catch (Exception var25) {
                           var10000 = var25;
                           var10001 = false;
                           break label430;
                        }
                     }
                  }

                  var10 = var11;

                  try {
                     var50 = this.horizontalWrapMax;
                  } catch (Exception var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label430;
                  }

                  if (var50 != null) {
                     label435: {
                        var10 = var11;

                        try {
                           if (var50.get() == null) {
                              break label435;
                           }
                        } catch (Exception var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.addMaxWrap((ConstraintAnchor)this.horizontalWrapMax.get(), this.mSystem.createObjectVariable(this.mRight));
                        } catch (Exception var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label430;
                        }

                        var10 = var11;

                        try {
                           this.horizontalWrapMax = null;
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label430;
                        }
                     }
                  }

                  var10 = var11;
                  if (!var11) {
                     break label349;
                  }

                  var10 = var11;

                  try {
                     this.mSystem.minimize();
                     break label348;
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                  }
               }

               Exception var52 = var10000;
               var52.printStackTrace();
               PrintStream var51 = System.out;
               StringBuilder var19 = new StringBuilder();
               var19.append("EXCEPTION : ");
               var19.append(var52);
               var51.println(var19.toString());
               break label349;
            }

            var10 = var11;
         }

         if (var10) {
            this.updateChildrenFromSolver(this.mSystem, Optimizer.flags);
         } else {
            this.updateFromSolver(this.mSystem, var13);

            for(var2 = 0; var2 < var9; ++var2) {
               ((ConstraintWidget)this.mChildren.get(var2)).updateFromSolver(this.mSystem, var13);
            }
         }

         if (var6 && var8 < 8 && Optimizer.flags[2]) {
            var3 = 0;
            int var7 = 0;

            for(var2 = 0; var3 < var9; ++var3) {
               var49 = (ConstraintWidget)this.mChildren.get(var3);
               var7 = Math.max(var7, var49.mX + var49.getWidth());
               var2 = Math.max(var2, var49.mY + var49.getHeight());
            }

            var7 = Math.max(this.mMinWidth, var7);
            var3 = Math.max(this.mMinHeight, var2);
            if (var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this.getWidth() < var7) {
               this.setWidth(var7);
               this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
               var11 = true;
               var43 = true;
            } else {
               var11 = false;
               var43 = var42;
            }

            var10 = var11;
            var42 = var43;
            if (var14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var10 = var11;
               var42 = var43;
               if (this.getHeight() < var3) {
                  this.setHeight(var3);
                  this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var10 = true;
                  var42 = true;
               }
            }
         } else {
            var10 = false;
         }

         var2 = Math.max(this.mMinWidth, this.getWidth());
         if (var2 > this.getWidth()) {
            this.setWidth(var2);
            this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
            var10 = true;
            var42 = true;
         }

         var2 = Math.max(this.mMinHeight, this.getHeight());
         if (var2 > this.getHeight()) {
            this.setHeight(var2);
            this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
            var10 = true;
            var42 = true;
         }

         var11 = var10;
         var43 = var42;
         if (!var42) {
            boolean var12 = var10;
            boolean var44 = var42;
            if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var12 = var10;
               var44 = var42;
               if (var45 > 0) {
                  var12 = var10;
                  var44 = var42;
                  if (this.getWidth() > var45) {
                     this.mWidthMeasuredTooSmall = true;
                     this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                     this.setWidth(var45);
                     var12 = true;
                     var44 = true;
                  }
               }
            }

            var11 = var12;
            var43 = var44;
            if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var11 = var12;
               var43 = var44;
               if (var5 > 0) {
                  var11 = var12;
                  var43 = var44;
                  if (this.getHeight() > var5) {
                     this.mHeightMeasuredTooSmall = true;
                     this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                     this.setHeight(var5);
                     var42 = true;
                     var11 = true;
                     continue;
                  }
               }
            }
         }

         var42 = var43;
      }

      ArrayList var53 = (ArrayList)var47;
      this.mChildren = var47;
      if (var42) {
         this.mListDimensionBehaviors[0] = var15;
         this.mListDimensionBehaviors[1] = var14;
      }

      this.resetSolverVariables(this.mSystem.getCache());
   }

   public long measure(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.mPaddingLeft = var8;
      this.mPaddingTop = var9;
      return this.mBasicMeasureSolver.solverMeasure(this, var1, var8, var9, var2, var3, var4, var5, var6, var7);
   }

   public boolean optimizeFor(int var1) {
      boolean var2;
      if ((this.mOptimizationLevel & var1) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void reset() {
      this.mSystem.reset();
      this.mPaddingLeft = 0;
      this.mPaddingRight = 0;
      this.mPaddingTop = 0;
      this.mPaddingBottom = 0;
      this.mSkipSolver = false;
      super.reset();
   }

   public void setMeasurer(BasicMeasure.Measurer var1) {
      this.mMeasurer = var1;
      this.mDependencyGraph.setMeasurer(var1);
   }

   public void setOptimizationLevel(int var1) {
      this.mOptimizationLevel = var1;
      LinearSystem.USE_DEPENDENCY_ORDERING = this.optimizeFor(512);
   }

   public void setPadding(int var1, int var2, int var3, int var4) {
      this.mPaddingLeft = var1;
      this.mPaddingTop = var2;
      this.mPaddingRight = var3;
      this.mPaddingBottom = var4;
   }

   public void setRtl(boolean var1) {
      this.mIsRtl = var1;
   }

   public void updateChildrenFromSolver(LinearSystem var1, boolean[] var2) {
      int var3 = 0;
      var2[2] = false;
      boolean var5 = this.optimizeFor(64);
      this.updateFromSolver(var1, var5);

      for(int var4 = this.mChildren.size(); var3 < var4; ++var3) {
         ((ConstraintWidget)this.mChildren.get(var3)).updateFromSolver(var1, var5);
      }

   }

   public void updateFromRuns(boolean var1, boolean var2) {
      super.updateFromRuns(var1, var2);
      int var4 = this.mChildren.size();

      for(int var3 = 0; var3 < var4; ++var3) {
         ((ConstraintWidget)this.mChildren.get(var3)).updateFromRuns(var1, var2);
      }

   }

   public void updateHierarchy() {
      this.mBasicMeasureSolver.updateHierarchy(this);
   }
}
