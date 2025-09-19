package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Helper;

public class HorizontalWidgetRun extends WidgetRun {
   private static int[] tempDimensions = new int[2];

   public HorizontalWidgetRun(ConstraintWidget var1) {
      super(var1);
      this.start.type = DependencyNode.Type.LEFT;
      this.end.type = DependencyNode.Type.RIGHT;
      this.orientation = 0;
   }

   private void computeInsetRatio(int[] var1, int var2, int var3, int var4, int var5, float var6, int var7) {
      var2 = var3 - var2;
      var3 = var5 - var4;
      if (var7 != -1) {
         if (var7 != 0) {
            if (var7 == 1) {
               var3 = (int)((float)var2 * var6 + 0.5F);
               var1[0] = var2;
               var1[1] = var3;
            }
         } else {
            var1[0] = (int)((float)var3 * var6 + 0.5F);
            var1[1] = var3;
         }
      } else {
         var4 = (int)((float)var3 * var6 + 0.5F);
         var5 = (int)((float)var2 / var6 + 0.5F);
         if (var4 <= var2) {
            var1[0] = var4;
            var1[1] = var3;
         } else if (var5 <= var3) {
            var1[0] = var2;
            var1[1] = var5;
         }
      }

   }

   void apply() {
      if (this.widget.measured) {
         this.dimension.resolve(this.widget.getWidth());
      }

      int var1;
      ConstraintWidget var4;
      if (!this.dimension.resolved) {
         super.dimensionBehavior = this.widget.getHorizontalDimensionBehaviour();
         if (super.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
               var4 = this.widget.getParent();
               if (var4 != null && var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  int var2 = var4.getWidth();
                  var1 = this.widget.mLeft.getMargin();
                  int var3 = this.widget.mRight.getMargin();
                  this.addTarget(this.start, var4.horizontalRun.start, this.widget.mLeft.getMargin());
                  this.addTarget(this.end, var4.horizontalRun.end, -this.widget.mRight.getMargin());
                  this.dimension.resolve(var2 - var1 - var3);
                  return;
               }
            }

            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
               this.dimension.resolve(this.widget.getWidth());
            }
         }
      } else if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
         var4 = this.widget.getParent();
         if (var4 != null && var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED || var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            this.addTarget(this.start, var4.horizontalRun.start, this.widget.mLeft.getMargin());
            this.addTarget(this.end, var4.horizontalRun.end, -this.widget.mRight.getMargin());
            return;
         }
      }

      DependencyNode var7;
      if (this.dimension.resolved && this.widget.measured) {
         if (this.widget.mListAnchors[0].mTarget != null && this.widget.mListAnchors[1].mTarget != null) {
            if (this.widget.isInHorizontalChain()) {
               this.start.margin = this.widget.mListAnchors[0].getMargin();
               this.end.margin = -this.widget.mListAnchors[1].getMargin();
            } else {
               var7 = this.getTarget(this.widget.mListAnchors[0]);
               if (var7 != null) {
                  this.addTarget(this.start, var7, this.widget.mListAnchors[0].getMargin());
               }

               var7 = this.getTarget(this.widget.mListAnchors[1]);
               if (var7 != null) {
                  this.addTarget(this.end, var7, -this.widget.mListAnchors[1].getMargin());
               }

               this.start.delegateToWidgetRun = true;
               this.end.delegateToWidgetRun = true;
            }
         } else if (this.widget.mListAnchors[0].mTarget != null) {
            var7 = this.getTarget(this.widget.mListAnchors[0]);
            if (var7 != null) {
               this.addTarget(this.start, var7, this.widget.mListAnchors[0].getMargin());
               this.addTarget(this.end, this.start, this.dimension.value);
            }
         } else if (this.widget.mListAnchors[1].mTarget != null) {
            var7 = this.getTarget(this.widget.mListAnchors[1]);
            if (var7 != null) {
               this.addTarget(this.end, var7, -this.widget.mListAnchors[1].getMargin());
               this.addTarget(this.start, this.end, -this.dimension.value);
            }
         } else if (!(this.widget instanceof Helper) && this.widget.getParent() != null && this.widget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget == null) {
            var7 = this.widget.getParent().horizontalRun.start;
            this.addTarget(this.start, var7, this.widget.getX());
            this.addTarget(this.end, this.start, this.dimension.value);
         }
      } else {
         if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var1 = this.widget.mMatchConstraintDefaultWidth;
            DimensionDependency var6;
            if (var1 != 2) {
               if (var1 == 3) {
                  if (this.widget.mMatchConstraintDefaultHeight == 3) {
                     this.start.updateDelegate = this;
                     this.end.updateDelegate = this;
                     this.widget.verticalRun.start.updateDelegate = this;
                     this.widget.verticalRun.end.updateDelegate = this;
                     this.dimension.updateDelegate = this;
                     if (this.widget.isInVerticalChain()) {
                        this.dimension.targets.add(this.widget.verticalRun.dimension);
                        this.widget.verticalRun.dimension.dependencies.add(this.dimension);
                        this.widget.verticalRun.dimension.updateDelegate = this;
                        this.dimension.targets.add(this.widget.verticalRun.start);
                        this.dimension.targets.add(this.widget.verticalRun.end);
                        this.widget.verticalRun.start.dependencies.add(this.dimension);
                        this.widget.verticalRun.end.dependencies.add(this.dimension);
                     } else if (this.widget.isInHorizontalChain()) {
                        this.widget.verticalRun.dimension.targets.add(this.dimension);
                        this.dimension.dependencies.add(this.widget.verticalRun.dimension);
                     } else {
                        this.widget.verticalRun.dimension.targets.add(this.dimension);
                     }
                  } else {
                     var6 = this.widget.verticalRun.dimension;
                     this.dimension.targets.add(var6);
                     var6.dependencies.add(this.dimension);
                     this.widget.verticalRun.start.dependencies.add(this.dimension);
                     this.widget.verticalRun.end.dependencies.add(this.dimension);
                     this.dimension.delegateToWidgetRun = true;
                     this.dimension.dependencies.add(this.start);
                     this.dimension.dependencies.add(this.end);
                     this.start.targets.add(this.dimension);
                     this.end.targets.add(this.dimension);
                  }
               }
            } else {
               var4 = this.widget.getParent();
               if (var4 != null) {
                  var6 = var4.verticalRun.dimension;
                  this.dimension.targets.add(var6);
                  var6.dependencies.add(this.dimension);
                  this.dimension.delegateToWidgetRun = true;
                  this.dimension.dependencies.add(this.start);
                  this.dimension.dependencies.add(this.end);
               }
            }
         }

         if (this.widget.mListAnchors[0].mTarget != null && this.widget.mListAnchors[1].mTarget != null) {
            if (this.widget.isInHorizontalChain()) {
               this.start.margin = this.widget.mListAnchors[0].getMargin();
               this.end.margin = -this.widget.mListAnchors[1].getMargin();
            } else {
               var7 = this.getTarget(this.widget.mListAnchors[0]);
               DependencyNode var5 = this.getTarget(this.widget.mListAnchors[1]);
               var7.addDependency(this);
               var5.addDependency(this);
               this.mRunType = WidgetRun.RunType.CENTER;
            }
         } else if (this.widget.mListAnchors[0].mTarget != null) {
            var7 = this.getTarget(this.widget.mListAnchors[0]);
            if (var7 != null) {
               this.addTarget(this.start, var7, this.widget.mListAnchors[0].getMargin());
               this.addTarget(this.end, this.start, 1, this.dimension);
            }
         } else if (this.widget.mListAnchors[1].mTarget != null) {
            var7 = this.getTarget(this.widget.mListAnchors[1]);
            if (var7 != null) {
               this.addTarget(this.end, var7, -this.widget.mListAnchors[1].getMargin());
               this.addTarget(this.start, this.end, -1, this.dimension);
            }
         } else if (!(this.widget instanceof Helper) && this.widget.getParent() != null) {
            var7 = this.widget.getParent().horizontalRun.start;
            this.addTarget(this.start, var7, this.widget.getX());
            this.addTarget(this.end, this.start, 1, this.dimension);
         }
      }

   }

   public void applyToWidget() {
      if (this.start.resolved) {
         this.widget.setX(this.start.value);
      }

   }

   void clear() {
      this.runGroup = null;
      this.start.clear();
      this.end.clear();
      this.dimension.clear();
      this.resolved = false;
   }

   void reset() {
      this.resolved = false;
      this.start.clear();
      this.start.resolved = false;
      this.end.clear();
      this.end.resolved = false;
      this.dimension.resolved = false;
   }

   boolean supportsWrapComputation() {
      if (super.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         return super.widget.mMatchConstraintDefaultWidth == 0;
      } else {
         return true;
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HorizontalRun ");
      var1.append(this.widget.getDebugName());
      return var1.toString();
   }

   public void update(Dependency var1) {
      int var4 = null.$SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType[this.mRunType.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 == 3) {
               this.updateRunCenter(var1, this.widget.mLeft, this.widget.mRight, 0);
               return;
            }
         } else {
            this.updateRunEnd(var1);
         }
      } else {
         this.updateRunStart(var1);
      }

      float var2;
      DependencyNode var13;
      DependencyNode var15;
      int var17;
      int var18;
      if (!this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var4 = this.widget.mMatchConstraintDefaultWidth;
         if (var4 != 2) {
            if (var4 == 3) {
               if (this.widget.mMatchConstraintDefaultHeight != 0 && this.widget.mMatchConstraintDefaultHeight != 3) {
                  label195: {
                     label194: {
                        var4 = this.widget.getDimensionRatioSide();
                        float var3;
                        if (var4 != -1) {
                           if (var4 == 0) {
                              var2 = (float)this.widget.verticalRun.dimension.value / this.widget.getDimensionRatio();
                              break label194;
                           }

                           if (var4 != 1) {
                              var4 = 0;
                              break label195;
                           }

                           var3 = (float)this.widget.verticalRun.dimension.value;
                           var2 = this.widget.getDimensionRatio();
                        } else {
                           var3 = (float)this.widget.verticalRun.dimension.value;
                           var2 = this.widget.getDimensionRatio();
                        }

                        var2 = var3 * var2;
                     }

                     var4 = (int)(var2 + 0.5F);
                  }

                  this.dimension.resolve(var4);
               } else {
                  var15 = this.widget.verticalRun.start;
                  var13 = this.widget.verticalRun.end;
                  boolean var16;
                  if (this.widget.mLeft.mTarget != null) {
                     var16 = true;
                  } else {
                     var16 = false;
                  }

                  boolean var5;
                  if (this.widget.mTop.mTarget != null) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  boolean var6;
                  if (this.widget.mRight.mTarget != null) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  boolean var7;
                  if (this.widget.mBottom.mTarget != null) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  int var8 = this.widget.getDimensionRatioSide();
                  if (var16 && var5 && var6 && var7) {
                     var2 = this.widget.getDimensionRatio();
                     int var9;
                     int var10;
                     int var11;
                     int var12;
                     int var19;
                     if (var15.resolved && var13.resolved) {
                        if (this.start.readyToSolve && this.end.readyToSolve) {
                           var19 = ((DependencyNode)this.start.targets.get(0)).value;
                           var12 = this.start.margin;
                           var17 = ((DependencyNode)this.end.targets.get(0)).value;
                           var10 = this.end.margin;
                           var11 = var15.value;
                           var9 = var15.margin;
                           var18 = var13.value;
                           var4 = var13.margin;
                           this.computeInsetRatio(tempDimensions, var19 + var12, var17 - var10, var11 + var9, var18 - var4, var2, var8);
                           this.dimension.resolve(tempDimensions[0]);
                           this.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                        }

                        return;
                     }

                     if (this.start.resolved && this.end.resolved) {
                        if (!var15.readyToSolve || !var13.readyToSolve) {
                           return;
                        }

                        var10 = this.start.value;
                        var4 = this.start.margin;
                        var19 = this.end.value;
                        var17 = this.end.margin;
                        var18 = ((DependencyNode)var15.targets.get(0)).value;
                        var9 = var15.margin;
                        var12 = ((DependencyNode)var13.targets.get(0)).value;
                        var11 = var13.margin;
                        this.computeInsetRatio(tempDimensions, var10 + var4, var19 - var17, var18 + var9, var12 - var11, var2, var8);
                        this.dimension.resolve(tempDimensions[0]);
                        this.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                     }

                     if (!this.start.readyToSolve || !this.end.readyToSolve || !var15.readyToSolve || !var13.readyToSolve) {
                        return;
                     }

                     var11 = ((DependencyNode)this.start.targets.get(0)).value;
                     var4 = this.start.margin;
                     var10 = ((DependencyNode)this.end.targets.get(0)).value;
                     var17 = this.end.margin;
                     var18 = ((DependencyNode)var15.targets.get(0)).value;
                     var12 = var15.margin;
                     var9 = ((DependencyNode)var13.targets.get(0)).value;
                     var19 = var13.margin;
                     this.computeInsetRatio(tempDimensions, var11 + var4, var10 - var17, var18 + var12, var9 - var19, var2, var8);
                     this.dimension.resolve(tempDimensions[0]);
                     this.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                  } else if (var16 && var6) {
                     if (!this.start.readyToSolve || !this.end.readyToSolve) {
                        return;
                     }

                     var2 = this.widget.getDimensionRatio();
                     var4 = ((DependencyNode)this.start.targets.get(0)).value + this.start.margin;
                     var17 = ((DependencyNode)this.end.targets.get(0)).value - this.end.margin;
                     if (var8 != -1 && var8 != 0) {
                        if (var8 == 1) {
                           var4 = this.getLimitedDimension(var17 - var4, 0);
                           var18 = (int)((float)var4 / var2 + 0.5F);
                           var17 = this.getLimitedDimension(var18, 1);
                           if (var18 != var17) {
                              var4 = (int)((float)var17 * var2 + 0.5F);
                           }

                           this.dimension.resolve(var4);
                           this.widget.verticalRun.dimension.resolve(var17);
                        }
                     } else {
                        var4 = this.getLimitedDimension(var17 - var4, 0);
                        var18 = (int)((float)var4 * var2 + 0.5F);
                        var17 = this.getLimitedDimension(var18, 1);
                        if (var18 != var17) {
                           var4 = (int)((float)var17 / var2 + 0.5F);
                        }

                        this.dimension.resolve(var4);
                        this.widget.verticalRun.dimension.resolve(var17);
                     }
                  } else if (var5 && var7) {
                     label267: {
                        if (!var15.readyToSolve || !var13.readyToSolve) {
                           return;
                        }

                        var2 = this.widget.getDimensionRatio();
                        var17 = ((DependencyNode)var15.targets.get(0)).value + var15.margin;
                        var4 = ((DependencyNode)var13.targets.get(0)).value - var13.margin;
                        if (var8 != -1) {
                           if (var8 == 0) {
                              var4 = this.getLimitedDimension(var4 - var17, 1);
                              var18 = (int)((float)var4 * var2 + 0.5F);
                              var17 = this.getLimitedDimension(var18, 0);
                              if (var18 != var17) {
                                 var4 = (int)((float)var17 / var2 + 0.5F);
                              }

                              this.dimension.resolve(var17);
                              this.widget.verticalRun.dimension.resolve(var4);
                              break label267;
                           }

                           if (var8 != 1) {
                              break label267;
                           }
                        }

                        var4 = this.getLimitedDimension(var4 - var17, 1);
                        var18 = (int)((float)var4 / var2 + 0.5F);
                        var17 = this.getLimitedDimension(var18, 0);
                        if (var18 != var17) {
                           var4 = (int)((float)var17 * var2 + 0.5F);
                        }

                        this.dimension.resolve(var17);
                        this.widget.verticalRun.dimension.resolve(var4);
                     }
                  }
               }
            }
         } else {
            ConstraintWidget var14 = this.widget.getParent();
            if (var14 != null && var14.horizontalRun.dimension.resolved) {
               var2 = this.widget.mMatchConstraintPercentWidth;
               var4 = (int)((float)var14.horizontalRun.dimension.value * var2 + 0.5F);
               this.dimension.resolve(var4);
            }
         }
      }

      if (this.start.readyToSolve && this.end.readyToSolve) {
         if (this.start.resolved && this.end.resolved && this.dimension.resolved) {
            return;
         }

         if (!this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.widget.mMatchConstraintDefaultWidth == 0 && !this.widget.isInHorizontalChain()) {
            var15 = (DependencyNode)this.start.targets.get(0);
            var13 = (DependencyNode)this.end.targets.get(0);
            var17 = var15.value + this.start.margin;
            var4 = var13.value + this.end.margin;
            this.start.resolve(var17);
            this.end.resolve(var4);
            this.dimension.resolve(var4 - var17);
            return;
         }

         if (!this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.matchConstraintsType == 1 && this.start.targets.size() > 0 && this.end.targets.size() > 0) {
            var13 = (DependencyNode)this.start.targets.get(0);
            var15 = (DependencyNode)this.end.targets.get(0);
            var4 = var13.value;
            var17 = this.start.margin;
            var4 = Math.min(var15.value + this.end.margin - (var4 + var17), this.dimension.wrapValue);
            var18 = this.widget.mMatchConstraintMaxWidth;
            var17 = Math.max(this.widget.mMatchConstraintMinWidth, var4);
            var4 = var17;
            if (var18 > 0) {
               var4 = Math.min(var18, var17);
            }

            this.dimension.resolve(var4);
         }

         if (!this.dimension.resolved) {
            return;
         }

         var15 = (DependencyNode)this.start.targets.get(0);
         var13 = (DependencyNode)this.end.targets.get(0);
         var4 = var15.value + this.start.margin;
         var17 = var13.value + this.end.margin;
         var2 = this.widget.getHorizontalBiasPercent();
         if (var15 == var13) {
            var4 = var15.value;
            var17 = var13.value;
            var2 = 0.5F;
         }

         var18 = this.dimension.value;
         this.start.resolve((int)((float)var4 + 0.5F + (float)(var17 - var4 - var18) * var2));
         this.end.resolve(this.start.value + this.dimension.value);
      }

   }
}
