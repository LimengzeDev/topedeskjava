package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

public class ChainRun extends WidgetRun {
   private int chainStyle;
   ArrayList<WidgetRun> widgets = new ArrayList();

   public ChainRun(ConstraintWidget var1, int var2) {
      super(var1);
      this.orientation = var2;
      this.build();
   }

   private void build() {
      ConstraintWidget var3 = this.widget;

      ConstraintWidget var2;
      ConstraintWidget var4;
      for(var2 = var3.getPreviousChainMember(this.orientation); var2 != null; var2 = var4) {
         var4 = var2.getPreviousChainMember(this.orientation);
         var3 = var2;
      }

      this.widget = var3;
      this.widgets.add(var3.getRun(this.orientation));

      for(var2 = var3.getNextChainMember(this.orientation); var2 != null; var2 = var2.getNextChainMember(this.orientation)) {
         this.widgets.add(var2.getRun(this.orientation));
      }

      Iterator var6 = this.widgets.iterator();

      while(var6.hasNext()) {
         WidgetRun var7 = (WidgetRun)var6.next();
         if (this.orientation == 0) {
            var7.widget.horizontalChainRun = this;
         } else if (this.orientation == 1) {
            var7.widget.verticalChainRun = this;
         }
      }

      boolean var1;
      if (this.orientation == 0 && ((ConstraintWidgetContainer)this.widget.getParent()).isRtl()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1 && this.widgets.size() > 1) {
         ArrayList var8 = this.widgets;
         this.widget = ((WidgetRun)var8.get(var8.size() - 1)).widget;
      }

      int var5;
      if (this.orientation == 0) {
         var5 = this.widget.getHorizontalChainStyle();
      } else {
         var5 = this.widget.getVerticalChainStyle();
      }

      this.chainStyle = var5;
   }

   private ConstraintWidget getFirstVisibleWidget() {
      for(int var1 = 0; var1 < this.widgets.size(); ++var1) {
         WidgetRun var2 = (WidgetRun)this.widgets.get(var1);
         if (var2.widget.getVisibility() != 8) {
            return var2.widget;
         }
      }

      return null;
   }

   private ConstraintWidget getLastVisibleWidget() {
      for(int var1 = this.widgets.size() - 1; var1 >= 0; --var1) {
         WidgetRun var2 = (WidgetRun)this.widgets.get(var1);
         if (var2.widget.getVisibility() != 8) {
            return var2.widget;
         }
      }

      return null;
   }

   void apply() {
      Iterator var2 = this.widgets.iterator();

      while(var2.hasNext()) {
         ((WidgetRun)var2.next()).apply();
      }

      int var1 = this.widgets.size();
      if (var1 >= 1) {
         ConstraintWidget var3 = ((WidgetRun)this.widgets.get(0)).widget;
         ConstraintWidget var5 = ((WidgetRun)this.widgets.get(var1 - 1)).widget;
         ConstraintAnchor var4;
         ConstraintAnchor var6;
         DependencyNode var7;
         ConstraintWidget var8;
         if (this.orientation == 0) {
            var4 = var3.mLeft;
            var6 = var5.mRight;
            var7 = this.getTarget(var4, 0);
            var1 = var4.getMargin();
            var8 = this.getFirstVisibleWidget();
            if (var8 != null) {
               var1 = var8.mLeft.getMargin();
            }

            if (var7 != null) {
               this.addTarget(this.start, var7, var1);
            }

            var7 = this.getTarget(var6, 0);
            var1 = var6.getMargin();
            var5 = this.getLastVisibleWidget();
            if (var5 != null) {
               var1 = var5.mRight.getMargin();
            }

            if (var7 != null) {
               this.addTarget(this.end, var7, -var1);
            }
         } else {
            var4 = var3.mTop;
            var6 = var5.mBottom;
            var7 = this.getTarget(var4, 1);
            var1 = var4.getMargin();
            var8 = this.getFirstVisibleWidget();
            if (var8 != null) {
               var1 = var8.mTop.getMargin();
            }

            if (var7 != null) {
               this.addTarget(this.start, var7, var1);
            }

            var7 = this.getTarget(var6, 1);
            var1 = var6.getMargin();
            var5 = this.getLastVisibleWidget();
            if (var5 != null) {
               var1 = var5.mBottom.getMargin();
            }

            if (var7 != null) {
               this.addTarget(this.end, var7, -var1);
            }
         }

         this.start.updateDelegate = this;
         this.end.updateDelegate = this;
      }
   }

   public void applyToWidget() {
      for(int var1 = 0; var1 < this.widgets.size(); ++var1) {
         ((WidgetRun)this.widgets.get(var1)).applyToWidget();
      }

   }

   void clear() {
      this.runGroup = null;
      Iterator var1 = this.widgets.iterator();

      while(var1.hasNext()) {
         ((WidgetRun)var1.next()).clear();
      }

   }

   public long getWrapDimension() {
      int var2 = this.widgets.size();
      long var3 = 0L;

      for(int var1 = 0; var1 < var2; ++var1) {
         WidgetRun var5 = (WidgetRun)this.widgets.get(var1);
         var3 = var3 + (long)var5.start.margin + var5.getWrapDimension() + (long)var5.end.margin;
      }

      return var3;
   }

   void reset() {
      this.start.resolved = false;
      this.end.resolved = false;
   }

   boolean supportsWrapComputation() {
      int var2 = this.widgets.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         if (!((WidgetRun)this.widgets.get(var1)).supportsWrapComputation()) {
            return false;
         }
      }

      return true;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("ChainRun ");
      String var1;
      if (this.orientation == 0) {
         var1 = "horizontal : ";
      } else {
         var1 = "vertical : ";
      }

      var2.append(var1);
      var1 = var2.toString();

      StringBuilder var6;
      for(Iterator var5 = this.widgets.iterator(); var5.hasNext(); var1 = var6.toString()) {
         WidgetRun var3 = (WidgetRun)var5.next();
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("<");
         String var8 = var4.toString();
         var6 = new StringBuilder();
         var6.append(var8);
         var6.append(var3);
         String var7 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var7);
         var6.append("> ");
      }

      return var1;
   }

   public void update(Dependency var1) {
      if (this.start.resolved && this.end.resolved) {
         ConstraintWidget var22 = this.widget.getParent();
         boolean var21;
         if (var22 != null && var22 instanceof ConstraintWidgetContainer) {
            var21 = ((ConstraintWidgetContainer)var22).isRtl();
         } else {
            var21 = false;
         }

         int var20 = this.end.value - this.start.value;
         int var19 = this.widgets.size();
         int var5 = 0;

         int var6;
         int var14;
         while(true) {
            var6 = -1;
            if (var5 >= var19) {
               var14 = -1;
               break;
            }

            var14 = var5;
            if (((WidgetRun)this.widgets.get(var5)).widget.getVisibility() != 8) {
               break;
            }

            ++var5;
         }

         int var18 = var19 - 1;
         var5 = var18;

         int var15;
         while(true) {
            var15 = var6;
            if (var5 < 0) {
               break;
            }

            if (((WidgetRun)this.widgets.get(var5)).widget.getVisibility() != 8) {
               var15 = var5;
               break;
            }

            --var5;
         }

         int var9 = 0;

         float var2;
         float var3;
         int var7;
         int var8;
         int var10;
         int var11;
         int var12;
         int var16;
         WidgetRun var23;
         while(true) {
            if (var9 >= 2) {
               var16 = 0;
               var7 = 0;
               var6 = 0;
               var2 = 0.0F;
               break;
            }

            var10 = 0;
            var7 = 0;
            var5 = 0;
            var8 = 0;

            for(var2 = 0.0F; var10 < var19; var5 = var11) {
               var23 = (WidgetRun)this.widgets.get(var10);
               if (var23.widget.getVisibility() == 8) {
                  var6 = var7;
                  var11 = var5;
               } else {
                  var16 = var8 + 1;
                  var6 = var7;
                  if (var10 > 0) {
                     var6 = var7;
                     if (var10 >= var14) {
                        var6 = var7 + var23.start.margin;
                     }
                  }

                  var11 = var23.dimension.value;
                  boolean var24;
                  if (var23.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var24 = true;
                  } else {
                     var24 = false;
                  }

                  boolean var13;
                  if (var24) {
                     if (this.orientation == 0 && !var23.widget.horizontalRun.dimension.resolved) {
                        return;
                     }

                     var13 = var24;
                     var12 = var11;
                     var7 = var5;
                     if (this.orientation == 1) {
                        var13 = var24;
                        var12 = var11;
                        var7 = var5;
                        if (!var23.widget.verticalRun.dimension.resolved) {
                           return;
                        }
                     }
                  } else {
                     label498: {
                        if (var23.matchConstraintsType == 1 && var9 == 0) {
                           var7 = var23.dimension.wrapValue;
                           var8 = var5 + 1;
                           var5 = var7;
                           var7 = var8;
                        } else {
                           var13 = var24;
                           var12 = var11;
                           var7 = var5;
                           if (!var23.dimension.resolved) {
                              break label498;
                           }

                           var7 = var5;
                           var5 = var11;
                        }

                        var13 = true;
                        var12 = var5;
                     }
                  }

                  if (!var13) {
                     var8 = var7 + 1;
                     float var4 = var23.widget.mWeight[this.orientation];
                     var5 = var6;
                     var7 = var8;
                     var3 = var2;
                     if (var4 >= 0.0F) {
                        var3 = var2 + var4;
                        var5 = var6;
                        var7 = var8;
                     }
                  } else {
                     var5 = var6 + var12;
                     var3 = var2;
                  }

                  var6 = var5;
                  var11 = var7;
                  var8 = var16;
                  var2 = var3;
                  if (var10 < var18) {
                     var6 = var5;
                     var11 = var7;
                     var8 = var16;
                     var2 = var3;
                     if (var10 < var15) {
                        var6 = var5 + -var23.end.margin;
                        var2 = var3;
                        var8 = var16;
                        var11 = var7;
                     }
                  }
               }

               ++var10;
               var7 = var6;
            }

            if (var7 < var20 || var5 == 0) {
               var16 = var8;
               var6 = var5;
               break;
            }

            ++var9;
         }

         var8 = this.start.value;
         if (var21) {
            var8 = this.end.value;
         }

         var5 = var8;
         if (var7 > var20) {
            if (var21) {
               var5 = var8 + (int)((float)(var7 - var20) / 2.0F + 0.5F);
            } else {
               var5 = var8 - (int)((float)(var7 - var20) / 2.0F + 0.5F);
            }
         }

         if (var6 <= 0) {
            var9 = var6;
         } else {
            var3 = (float)(var20 - var7);
            var10 = (int)(var3 / (float)var6 + 0.5F);
            int var17 = 0;
            var8 = 0;
            var11 = var5;

            while(true) {
               if (var17 >= var19) {
                  if (var8 > 0) {
                     var9 = var6 - var8;
                     var6 = 0;

                     for(var5 = 0; var6 < var19; ++var6) {
                        var23 = (WidgetRun)this.widgets.get(var6);
                        if (var23.widget.getVisibility() != 8) {
                           var7 = var5;
                           if (var6 > 0) {
                              var7 = var5;
                              if (var6 >= var14) {
                                 var7 = var5 + var23.start.margin;
                              }
                           }

                           var7 += var23.dimension.value;
                           var5 = var7;
                           if (var6 < var18) {
                              var5 = var7;
                              if (var6 < var15) {
                                 var5 = var7 + -var23.end.margin;
                              }
                           }
                        }
                     }

                     var6 = var9;
                  } else {
                     var5 = var7;
                  }

                  if (this.chainStyle == 2 && var8 == 0) {
                     this.chainStyle = 0;
                     var7 = var5;
                     var9 = var6;
                     var5 = var11;
                     break;
                  }

                  var7 = var5;
                  var9 = var6;
                  var5 = var11;
                  break;
               }

               var23 = (WidgetRun)this.widgets.get(var17);
               if (var23.widget.getVisibility() != 8 && var23.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var23.dimension.resolved) {
                  if (var2 > 0.0F) {
                     var5 = (int)(var23.widget.mWeight[this.orientation] * var3 / var2 + 0.5F);
                  } else {
                     var5 = var10;
                  }

                  int var25;
                  if (this.orientation == 0) {
                     var25 = var23.widget.mMatchConstraintMaxWidth;
                     var12 = var23.widget.mMatchConstraintMinWidth;
                     if (var23.matchConstraintsType == 1) {
                        var7 = Math.min(var5, var23.dimension.wrapValue);
                     } else {
                        var7 = var5;
                     }

                     var7 = Math.max(var12, var7);
                     var12 = var7;
                     if (var25 > 0) {
                        var12 = Math.min(var25, var7);
                     }

                     var25 = var5;
                     var7 = var8;
                     if (var12 != var5) {
                        var7 = var8 + 1;
                        var25 = var12;
                     }
                  } else {
                     var25 = var23.widget.mMatchConstraintMaxHeight;
                     var12 = var23.widget.mMatchConstraintMinHeight;
                     if (var23.matchConstraintsType == 1) {
                        var7 = Math.min(var5, var23.dimension.wrapValue);
                     } else {
                        var7 = var5;
                     }

                     var7 = Math.max(var12, var7);
                     var12 = var7;
                     if (var25 > 0) {
                        var12 = Math.min(var25, var7);
                     }

                     var25 = var5;
                     var7 = var8;
                     if (var12 != var5) {
                        var7 = var8 + 1;
                        var25 = var12;
                     }
                  }

                  var23.dimension.resolve(var25);
               } else {
                  var7 = var8;
               }

               ++var17;
               var8 = var7;
            }
         }

         if (var7 > var20) {
            this.chainStyle = 2;
         }

         if (var16 > 0 && var9 == 0 && var14 == var15) {
            this.chainStyle = 2;
         }

         var6 = this.chainStyle;
         if (var6 == 1) {
            if (var16 > 1) {
               var6 = (var20 - var7) / (var16 - 1);
            } else if (var16 == 1) {
               var6 = (var20 - var7) / 2;
            } else {
               var6 = 0;
            }

            var8 = var6;
            if (var9 > 0) {
               var8 = 0;
            }

            var6 = 0;

            for(var7 = var5; var6 < var19; var7 = var5) {
               if (var21) {
                  var5 = var19 - (var6 + 1);
               } else {
                  var5 = var6;
               }

               var23 = (WidgetRun)this.widgets.get(var5);
               if (var23.widget.getVisibility() == 8) {
                  var23.start.resolve(var7);
                  var23.end.resolve(var7);
                  var5 = var7;
               } else {
                  var5 = var7;
                  if (var6 > 0) {
                     if (var21) {
                        var5 = var7 - var8;
                     } else {
                        var5 = var7 + var8;
                     }
                  }

                  var7 = var5;
                  if (var6 > 0) {
                     var7 = var5;
                     if (var6 >= var14) {
                        if (var21) {
                           var7 = var5 - var23.start.margin;
                        } else {
                           var7 = var5 + var23.start.margin;
                        }
                     }
                  }

                  if (var21) {
                     var23.end.resolve(var7);
                  } else {
                     var23.start.resolve(var7);
                  }

                  var9 = var23.dimension.value;
                  var5 = var9;
                  if (var23.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var5 = var9;
                     if (var23.matchConstraintsType == 1) {
                        var5 = var23.dimension.wrapValue;
                     }
                  }

                  if (var21) {
                     var7 -= var5;
                  } else {
                     var7 += var5;
                  }

                  if (var21) {
                     var23.start.resolve(var7);
                  } else {
                     var23.end.resolve(var7);
                  }

                  var23.resolved = true;
                  var5 = var7;
                  if (var6 < var18) {
                     var5 = var7;
                     if (var6 < var15) {
                        if (var21) {
                           var5 = var7 - -var23.end.margin;
                        } else {
                           var5 = var7 + -var23.end.margin;
                        }
                     }
                  }
               }

               ++var6;
            }
         } else if (var6 == 0) {
            var8 = (var20 - var7) / (var16 + 1);
            if (var9 > 0) {
               var8 = 0;
            }

            for(var6 = 0; var6 < var19; ++var6) {
               if (var21) {
                  var7 = var19 - (var6 + 1);
               } else {
                  var7 = var6;
               }

               var23 = (WidgetRun)this.widgets.get(var7);
               if (var23.widget.getVisibility() == 8) {
                  var23.start.resolve(var5);
                  var23.end.resolve(var5);
               } else {
                  if (var21) {
                     var7 = var5 - var8;
                  } else {
                     var7 = var5 + var8;
                  }

                  var5 = var7;
                  if (var6 > 0) {
                     var5 = var7;
                     if (var6 >= var14) {
                        if (var21) {
                           var5 = var7 - var23.start.margin;
                        } else {
                           var5 = var7 + var23.start.margin;
                        }
                     }
                  }

                  if (var21) {
                     var23.end.resolve(var5);
                  } else {
                     var23.start.resolve(var5);
                  }

                  var9 = var23.dimension.value;
                  var7 = var9;
                  if (var23.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var7 = var9;
                     if (var23.matchConstraintsType == 1) {
                        var7 = Math.min(var9, var23.dimension.wrapValue);
                     }
                  }

                  if (var21) {
                     var7 = var5 - var7;
                  } else {
                     var7 += var5;
                  }

                  if (var21) {
                     var23.start.resolve(var7);
                  } else {
                     var23.end.resolve(var7);
                  }

                  var5 = var7;
                  if (var6 < var18) {
                     var5 = var7;
                     if (var6 < var15) {
                        if (var21) {
                           var5 = var7 - -var23.end.margin;
                        } else {
                           var5 = var7 + -var23.end.margin;
                        }
                     }
                  }
               }
            }
         } else if (var6 == 2) {
            if (this.orientation == 0) {
               var2 = this.widget.getHorizontalBiasPercent();
            } else {
               var2 = this.widget.getVerticalBiasPercent();
            }

            var3 = var2;
            if (var21) {
               var3 = 1.0F - var2;
            }

            var6 = (int)((float)(var20 - var7) * var3 + 0.5F);
            if (var6 < 0 || var9 > 0) {
               var6 = 0;
            }

            if (var21) {
               var5 -= var6;
            } else {
               var5 += var6;
            }

            for(var6 = 0; var6 < var19; ++var6) {
               if (var21) {
                  var7 = var19 - (var6 + 1);
               } else {
                  var7 = var6;
               }

               var23 = (WidgetRun)this.widgets.get(var7);
               if (var23.widget.getVisibility() == 8) {
                  var23.start.resolve(var5);
                  var23.end.resolve(var5);
               } else {
                  var7 = var5;
                  if (var6 > 0) {
                     var7 = var5;
                     if (var6 >= var14) {
                        if (var21) {
                           var7 = var5 - var23.start.margin;
                        } else {
                           var7 = var5 + var23.start.margin;
                        }
                     }
                  }

                  if (var21) {
                     var23.end.resolve(var7);
                  } else {
                     var23.start.resolve(var7);
                  }

                  var5 = var23.dimension.value;
                  if (var23.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var23.matchConstraintsType == 1) {
                     var5 = var23.dimension.wrapValue;
                  }

                  if (var21) {
                     var7 -= var5;
                  } else {
                     var7 += var5;
                  }

                  if (var21) {
                     var23.start.resolve(var7);
                  } else {
                     var23.end.resolve(var7);
                  }

                  var5 = var7;
                  if (var6 < var18) {
                     var5 = var7;
                     if (var6 < var15) {
                        if (var21) {
                           var5 = var7 - -var23.end.margin;
                        } else {
                           var5 = var7 + -var23.end.margin;
                        }
                     }
                  }
               }
            }
         }
      }

   }
}
