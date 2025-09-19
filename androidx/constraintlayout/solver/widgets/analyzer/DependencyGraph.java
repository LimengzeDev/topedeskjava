package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class DependencyGraph {
   private static final boolean USE_GROUPS = true;
   private ConstraintWidgetContainer container;
   private ConstraintWidgetContainer mContainer;
   ArrayList<RunGroup> mGroups = new ArrayList();
   private BasicMeasure.Measure mMeasure = new BasicMeasure.Measure();
   private BasicMeasure.Measurer mMeasurer = null;
   private boolean mNeedBuildGraph = true;
   private boolean mNeedRedoMeasures = true;
   private ArrayList<WidgetRun> mRuns = new ArrayList();
   private ArrayList<RunGroup> runGroups = new ArrayList();

   public DependencyGraph(ConstraintWidgetContainer var1) {
      this.container = var1;
      this.mContainer = var1;
   }

   private void applyGroup(DependencyNode var1, int var2, int var3, DependencyNode var4, ArrayList<RunGroup> var5, RunGroup var6) {
      WidgetRun var7 = var1.run;
      if (var7.runGroup == null && var7 != this.container.horizontalRun && var7 != this.container.verticalRun) {
         RunGroup var11 = var6;
         if (var6 == null) {
            var11 = new RunGroup(var7, var3);
            var5.add(var11);
         }

         var7.runGroup = var11;
         var11.add(var7);
         Iterator var8 = var7.start.dependencies.iterator();

         while(var8.hasNext()) {
            Dependency var12 = (Dependency)var8.next();
            if (var12 instanceof DependencyNode) {
               this.applyGroup((DependencyNode)var12, var2, 0, var4, var5, var11);
            }
         }

         Iterator var13 = var7.end.dependencies.iterator();

         Dependency var16;
         while(var13.hasNext()) {
            var16 = (Dependency)var13.next();
            if (var16 instanceof DependencyNode) {
               this.applyGroup((DependencyNode)var16, var2, 1, var4, var5, var11);
            }
         }

         if (var2 == 1 && var7 instanceof VerticalWidgetRun) {
            var13 = ((VerticalWidgetRun)var7).baseline.dependencies.iterator();

            while(var13.hasNext()) {
               var16 = (Dependency)var13.next();
               if (var16 instanceof DependencyNode) {
                  this.applyGroup((DependencyNode)var16, var2, 2, var4, var5, var11);
               }
            }
         }

         DependencyNode var14;
         for(var8 = var7.start.targets.iterator(); var8.hasNext(); this.applyGroup(var14, var2, 0, var4, var5, var11)) {
            var14 = (DependencyNode)var8.next();
            if (var14 == var4) {
               var11.dual = true;
            }
         }

         for(var8 = var7.end.targets.iterator(); var8.hasNext(); this.applyGroup(var14, var2, 1, var4, var5, var11)) {
            var14 = (DependencyNode)var8.next();
            if (var14 == var4) {
               var11.dual = true;
            }
         }

         if (var2 == 1 && var7 instanceof VerticalWidgetRun) {
            Iterator var15 = ((VerticalWidgetRun)var7).baseline.targets.iterator();

            while(var15.hasNext()) {
               var14 = (DependencyNode)var15.next();

               try {
                  this.applyGroup(var14, var2, 2, var4, var5, var11);
               } finally {
                  ;
               }
            }
         }
      }

   }

   private boolean basicMeasureWidgets(ConstraintWidgetContainer var1) {
      Iterator var11 = var1.mChildren.iterator();

      while(true) {
         while(var11.hasNext()) {
            ConstraintWidget var12 = (ConstraintWidget)var11.next();
            ConstraintWidget.DimensionBehaviour var9 = var12.mListDimensionBehaviors[0];
            ConstraintWidget.DimensionBehaviour var10 = var12.mListDimensionBehaviors[1];
            if (var12.getVisibility() == 8) {
               var12.measured = true;
            } else {
               if (var12.mMatchConstraintPercentWidth < 1.0F && var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var12.mMatchConstraintDefaultWidth = 2;
               }

               if (var12.mMatchConstraintPercentHeight < 1.0F && var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var12.mMatchConstraintDefaultHeight = 2;
               }

               if (var12.getDimensionRatio() > 0.0F) {
                  if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (var10 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var10 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                     var12.mMatchConstraintDefaultWidth = 3;
                  } else if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                     var12.mMatchConstraintDefaultHeight = 3;
                  } else if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     if (var12.mMatchConstraintDefaultWidth == 0) {
                        var12.mMatchConstraintDefaultWidth = 3;
                     }

                     if (var12.mMatchConstraintDefaultHeight == 0) {
                        var12.mMatchConstraintDefaultHeight = 3;
                     }
                  }
               }

               ConstraintWidget.DimensionBehaviour var8 = var9;
               if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var8 = var9;
                  if (var12.mMatchConstraintDefaultWidth == 1) {
                     label206: {
                        if (var12.mLeft.mTarget != null) {
                           var8 = var9;
                           if (var12.mRight.mTarget != null) {
                              break label206;
                           }
                        }

                        var8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                     }
                  }
               }

               var9 = var8;
               if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var12.mMatchConstraintDefaultHeight != 1 || var12.mTop.mTarget != null && var12.mBottom.mTarget != null) {
                  var8 = var10;
               } else {
                  var8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
               }

               var12.horizontalRun.dimensionBehavior = var9;
               var12.horizontalRun.matchConstraintsType = var12.mMatchConstraintDefaultWidth;
               var12.verticalRun.dimensionBehavior = var8;
               var12.verticalRun.matchConstraintsType = var12.mMatchConstraintDefaultHeight;
               int var4;
               int var5;
               if ((var9 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || var9 == ConstraintWidget.DimensionBehaviour.FIXED || var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (var8 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT || var8 == ConstraintWidget.DimensionBehaviour.FIXED || var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                  var4 = var12.getWidth();
                  int var6;
                  if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                     var5 = var1.getWidth();
                     var4 = var12.mLeft.mMargin;
                     var6 = var12.mRight.mMargin;
                     var9 = ConstraintWidget.DimensionBehaviour.FIXED;
                     var4 = var5 - var4 - var6;
                  }

                  var5 = var12.getHeight();
                  if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                     int var7 = var1.getHeight();
                     var6 = var12.mTop.mMargin;
                     var5 = var12.mBottom.mMargin;
                     var8 = ConstraintWidget.DimensionBehaviour.FIXED;
                     var5 = var7 - var6 - var5;
                  }

                  this.measure(var12, var9, var4, var8, var5);
                  var12.horizontalRun.dimension.resolve(var12.getWidth());
                  var12.verticalRun.dimension.resolve(var12.getHeight());
                  var12.measured = true;
               } else {
                  if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var8 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                     if (var12.mMatchConstraintDefaultWidth == 3) {
                        if (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                           this.measure(var12, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                        }

                        var5 = var12.getHeight();
                        var4 = (int)((float)var5 * var12.mDimensionRatio + 0.5F);
                        this.measure(var12, ConstraintWidget.DimensionBehaviour.FIXED, var4, ConstraintWidget.DimensionBehaviour.FIXED, var5);
                        var12.horizontalRun.dimension.resolve(var12.getWidth());
                        var12.verticalRun.dimension.resolve(var12.getHeight());
                        var12.measured = true;
                        continue;
                     }

                     if (var12.mMatchConstraintDefaultWidth == 1) {
                        this.measure(var12, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, var8, 0);
                        var12.horizontalRun.dimension.wrapValue = var12.getWidth();
                        continue;
                     }

                     if (var12.mMatchConstraintDefaultWidth == 2) {
                        if (var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED || var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                           var4 = (int)(var12.mMatchConstraintPercentWidth * (float)var1.getWidth() + 0.5F);
                           var5 = var12.getHeight();
                           this.measure(var12, ConstraintWidget.DimensionBehaviour.FIXED, var4, var8, var5);
                           var12.horizontalRun.dimension.resolve(var12.getWidth());
                           var12.verticalRun.dimension.resolve(var12.getHeight());
                           var12.measured = true;
                           continue;
                        }
                     } else if (var12.mListAnchors[0].mTarget == null || var12.mListAnchors[1].mTarget == null) {
                        this.measure(var12, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, var8, 0);
                        var12.horizontalRun.dimension.resolve(var12.getWidth());
                        var12.verticalRun.dimension.resolve(var12.getHeight());
                        var12.measured = true;
                        continue;
                     }
                  }

                  float var2;
                  float var3;
                  if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && (var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                     if (var12.mMatchConstraintDefaultHeight == 3) {
                        if (var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                           this.measure(var12, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                        }

                        var4 = var12.getWidth();
                        var3 = var12.mDimensionRatio;
                        var2 = var3;
                        if (var12.getDimensionRatioSide() == -1) {
                           var2 = 1.0F / var3;
                        }

                        var5 = (int)((float)var4 * var2 + 0.5F);
                        this.measure(var12, ConstraintWidget.DimensionBehaviour.FIXED, var4, ConstraintWidget.DimensionBehaviour.FIXED, var5);
                        var12.horizontalRun.dimension.resolve(var12.getWidth());
                        var12.verticalRun.dimension.resolve(var12.getHeight());
                        var12.measured = true;
                        continue;
                     }

                     if (var12.mMatchConstraintDefaultHeight == 1) {
                        this.measure(var12, var9, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                        var12.verticalRun.dimension.wrapValue = var12.getHeight();
                        continue;
                     }

                     if (var12.mMatchConstraintDefaultHeight == 2) {
                        if (var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED || var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                           var2 = var12.mMatchConstraintPercentHeight;
                           var4 = var12.getWidth();
                           var5 = (int)(var2 * (float)var1.getHeight() + 0.5F);
                           this.measure(var12, var9, var4, ConstraintWidget.DimensionBehaviour.FIXED, var5);
                           var12.horizontalRun.dimension.resolve(var12.getWidth());
                           var12.verticalRun.dimension.resolve(var12.getHeight());
                           var12.measured = true;
                           continue;
                        }
                     } else if (var12.mListAnchors[2].mTarget == null || var12.mListAnchors[3].mTarget == null) {
                        this.measure(var12, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, var8, 0);
                        var12.horizontalRun.dimension.resolve(var12.getWidth());
                        var12.verticalRun.dimension.resolve(var12.getHeight());
                        var12.measured = true;
                        continue;
                     }
                  }

                  if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     if (var12.mMatchConstraintDefaultWidth != 1 && var12.mMatchConstraintDefaultHeight != 1) {
                        if (var12.mMatchConstraintDefaultHeight == 2 && var12.mMatchConstraintDefaultWidth == 2 && (var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED || var1.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED) && (var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED || var1.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED)) {
                           var2 = var12.mMatchConstraintPercentWidth;
                           var3 = var12.mMatchConstraintPercentHeight;
                           var4 = (int)(var2 * (float)var1.getWidth() + 0.5F);
                           var5 = (int)(var3 * (float)var1.getHeight() + 0.5F);
                           this.measure(var12, ConstraintWidget.DimensionBehaviour.FIXED, var4, ConstraintWidget.DimensionBehaviour.FIXED, var5);
                           var12.horizontalRun.dimension.resolve(var12.getWidth());
                           var12.verticalRun.dimension.resolve(var12.getHeight());
                           var12.measured = true;
                        }
                     } else {
                        this.measure(var12, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, 0);
                        var12.horizontalRun.dimension.wrapValue = var12.getWidth();
                        var12.verticalRun.dimension.wrapValue = var12.getHeight();
                     }
                  }
               }
            }
         }

         return false;
      }
   }

   private int computeWrap(ConstraintWidgetContainer var1, int var2) {
      int var4 = this.mGroups.size();
      long var5 = 0L;

      for(int var3 = 0; var3 < var4; ++var3) {
         var5 = Math.max(var5, ((RunGroup)this.mGroups.get(var3)).computeWrapSize(var1, var2));
      }

      return (int)var5;
   }

   private void displayGraph() {
      Iterator var2 = this.mRuns.iterator();

      String var1;
      for(var1 = "digraph {\n"; var2.hasNext(); var1 = this.generateDisplayGraph((WidgetRun)var2.next(), var1)) {
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append("\n}\n");
      String var6 = var5.toString();
      PrintStream var4 = System.out;
      StringBuilder var3 = new StringBuilder();
      var3.append("content:<<\n");
      var3.append(var6);
      var3.append("\n>>");
      var4.println(var3.toString());
   }

   private void findGroup(WidgetRun var1, int var2, ArrayList<RunGroup> var3) {
      Iterator var4 = var1.start.dependencies.iterator();

      Dependency var5;
      while(var4.hasNext()) {
         var5 = (Dependency)var4.next();
         if (var5 instanceof DependencyNode) {
            this.applyGroup((DependencyNode)var5, var2, 0, var1.end, var3, (RunGroup)null);
         } else if (var5 instanceof WidgetRun) {
            this.applyGroup(((WidgetRun)var5).start, var2, 0, var1.end, var3, (RunGroup)null);
         }
      }

      var4 = var1.end.dependencies.iterator();

      while(var4.hasNext()) {
         var5 = (Dependency)var4.next();
         if (var5 instanceof DependencyNode) {
            this.applyGroup((DependencyNode)var5, var2, 1, var1.start, var3, (RunGroup)null);
         } else if (var5 instanceof WidgetRun) {
            this.applyGroup(((WidgetRun)var5).end, var2, 1, var1.start, var3, (RunGroup)null);
         }
      }

      if (var2 == 1) {
         Iterator var6 = ((VerticalWidgetRun)var1).baseline.dependencies.iterator();

         while(var6.hasNext()) {
            Dependency var7 = (Dependency)var6.next();
            if (var7 instanceof DependencyNode) {
               this.applyGroup((DependencyNode)var7, var2, 2, (DependencyNode)null, var3, (RunGroup)null);
            }
         }
      }

   }

   private String generateChainDisplayGraph(ChainRun var1, String var2) {
      int var3 = var1.orientation;
      StringBuilder var4 = new StringBuilder();
      var4.append("cluster_");
      var4.append(var1.widget.getDebugName());
      String var10 = var4.toString();
      StringBuilder var5;
      if (var3 == 0) {
         var5 = new StringBuilder();
         var5.append(var10);
         var5.append("_h");
         var10 = var5.toString();
      } else {
         var5 = new StringBuilder();
         var5.append(var10);
         var5.append("_v");
         var10 = var5.toString();
      }

      var5 = new StringBuilder();
      var5.append("subgraph ");
      var5.append(var10);
      var5.append(" {\n");
      var10 = var5.toString();
      Iterator var6 = var1.widgets.iterator();

      WidgetRun var7;
      String var9;
      for(var9 = ""; var6.hasNext(); var9 = this.generateDisplayGraph(var7, var9)) {
         var7 = (WidgetRun)var6.next();
         String var11 = var7.widget.getDebugName();
         StringBuilder var8;
         if (var3 == 0) {
            var8 = new StringBuilder();
            var8.append(var11);
            var8.append("_HORIZONTAL");
            var11 = var8.toString();
         } else {
            var8 = new StringBuilder();
            var8.append(var11);
            var8.append("_VERTICAL");
            var11 = var8.toString();
         }

         var8 = new StringBuilder();
         var8.append(var10);
         var8.append(var11);
         var8.append(";\n");
         var10 = var8.toString();
      }

      var5 = new StringBuilder();
      var5.append(var10);
      var5.append("}\n");
      var10 = var5.toString();
      var5 = new StringBuilder();
      var5.append(var2);
      var5.append(var9);
      var5.append(var10);
      return var5.toString();
   }

   private String generateDisplayGraph(WidgetRun var1, String var2) {
      DependencyNode var6 = var1.start;
      DependencyNode var7 = var1.end;
      if (!(var1 instanceof HelperReferences) && var6.dependencies.isEmpty() && var7.dependencies.isEmpty() & var6.targets.isEmpty() && var7.targets.isEmpty()) {
         return var2;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(this.nodeDefinition(var1));
         var2 = var5.toString();
         boolean var4 = this.isCenteredConnection(var6, var7);
         var2 = this.generateDisplayNode(var7, var4, this.generateDisplayNode(var6, var4, var2));
         boolean var3 = var1 instanceof VerticalWidgetRun;
         String var10 = var2;
         if (var3) {
            var10 = this.generateDisplayNode(((VerticalWidgetRun)var1).baseline, var4, var2);
         }

         ConstraintWidget.DimensionBehaviour var8;
         StringBuilder var9;
         StringBuilder var12;
         if (!(var1 instanceof HorizontalWidgetRun)) {
            var4 = var1 instanceof ChainRun;
            if (!var4 || ((ChainRun)var1).orientation != 0) {
               if (!var3) {
                  var2 = var10;
                  if (!var4) {
                     return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
                  }

                  var2 = var10;
                  if (((ChainRun)var1).orientation != 1) {
                     return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
                  }
               }

               var8 = var1.widget.getVerticalDimensionBehaviour();
               if (var8 != ConstraintWidget.DimensionBehaviour.FIXED && var8 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var2 = var10;
                  if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var2 = var10;
                     if (var1.widget.getDimensionRatio() > 0.0F) {
                        var1.widget.getDebugName();
                        var2 = var10;
                     }

                     return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
                  }

                  return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
               } else {
                  if (!var6.targets.isEmpty() && var7.targets.isEmpty()) {
                     var9 = new StringBuilder();
                     var9.append("\n");
                     var9.append(var7.name());
                     var9.append(" -> ");
                     var9.append(var6.name());
                     var9.append("\n");
                     var2 = var9.toString();
                     var12 = new StringBuilder();
                     var12.append(var10);
                     var12.append(var2);
                     var2 = var12.toString();
                  } else {
                     var2 = var10;
                     if (var6.targets.isEmpty()) {
                        var2 = var10;
                        if (!var7.targets.isEmpty()) {
                           var9 = new StringBuilder();
                           var9.append("\n");
                           var9.append(var6.name());
                           var9.append(" -> ");
                           var9.append(var7.name());
                           var9.append("\n");
                           var2 = var9.toString();
                           var12 = new StringBuilder();
                           var12.append(var10);
                           var12.append(var2);
                           var2 = var12.toString();
                        }

                        return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
                     }
                  }

                  return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
               }
            }
         }

         var8 = var1.widget.getHorizontalDimensionBehaviour();
         if (var8 != ConstraintWidget.DimensionBehaviour.FIXED && var8 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var2 = var10;
            if (var8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var2 = var10;
               if (var1.widget.getDimensionRatio() > 0.0F) {
                  var1.widget.getDebugName();
                  var2 = var10;
               }
            }
         } else if (!var6.targets.isEmpty() && var7.targets.isEmpty()) {
            var9 = new StringBuilder();
            var9.append("\n");
            var9.append(var7.name());
            var9.append(" -> ");
            var9.append(var6.name());
            var9.append("\n");
            var2 = var9.toString();
            var12 = new StringBuilder();
            var12.append(var10);
            var12.append(var2);
            var2 = var12.toString();
         } else {
            var2 = var10;
            if (var6.targets.isEmpty()) {
               var2 = var10;
               if (!var7.targets.isEmpty()) {
                  var9 = new StringBuilder();
                  var9.append("\n");
                  var9.append(var6.name());
                  var9.append(" -> ");
                  var9.append(var7.name());
                  var9.append("\n");
                  String var11 = var9.toString();
                  var9 = new StringBuilder();
                  var9.append(var10);
                  var9.append(var11);
                  var2 = var9.toString();
               }
            }
         }

         return var1 instanceof ChainRun ? this.generateChainDisplayGraph((ChainRun)var1, var2) : var2;
      }
   }

   private String generateDisplayNode(DependencyNode var1, boolean var2, String var3) {
      Iterator var6 = var1.targets.iterator();

      StringBuilder var4;
      String var5;
      for(var5 = var3; var6.hasNext(); var5 = var4.toString()) {
         label37: {
            DependencyNode var8 = (DependencyNode)var6.next();
            var4 = new StringBuilder();
            var4.append("\n");
            var4.append(var1.name());
            String var10 = var4.toString();
            StringBuilder var7 = new StringBuilder();
            var7.append(var10);
            var7.append(" -> ");
            var7.append(var8.name());
            var10 = var7.toString();
            if (var1.margin <= 0 && !var2) {
               var3 = var10;
               if (!(var1.run instanceof HelperReferences)) {
                  break label37;
               }
            }

            StringBuilder var9 = new StringBuilder();
            var9.append(var10);
            var9.append("[");
            var10 = var9.toString();
            var3 = var10;
            if (var1.margin > 0) {
               var9 = new StringBuilder();
               var9.append(var10);
               var9.append("label=\"");
               var9.append(var1.margin);
               var9.append("\"");
               var10 = var9.toString();
               var3 = var10;
               if (var2) {
                  var9 = new StringBuilder();
                  var9.append(var10);
                  var9.append(",");
                  var3 = var9.toString();
               }
            }

            var10 = var3;
            if (var2) {
               var4 = new StringBuilder();
               var4.append(var3);
               var4.append(" style=dashed ");
               var10 = var4.toString();
            }

            var3 = var10;
            if (var1.run instanceof HelperReferences) {
               var9 = new StringBuilder();
               var9.append(var10);
               var9.append(" style=bold,color=gray ");
               var3 = var9.toString();
            }

            var4 = new StringBuilder();
            var4.append(var3);
            var4.append("]");
            var3 = var4.toString();
         }

         var4 = new StringBuilder();
         var4.append(var3);
         var4.append("\n");
         var3 = var4.toString();
         var4 = new StringBuilder();
         var4.append(var5);
         var4.append(var3);
      }

      return var5;
   }

   private boolean isCenteredConnection(DependencyNode var1, DependencyNode var2) {
      Iterator var7 = var1.targets.iterator();
      boolean var6 = false;
      int var3 = 0;

      while(var7.hasNext()) {
         if ((DependencyNode)var7.next() != var2) {
            ++var3;
         }
      }

      Iterator var8 = var2.targets.iterator();
      int var4 = 0;

      while(var8.hasNext()) {
         if ((DependencyNode)var8.next() != var1) {
            ++var4;
         }
      }

      boolean var5 = var6;
      if (var3 > 0) {
         var5 = var6;
         if (var4 > 0) {
            var5 = true;
         }
      }

      return var5;
   }

   private void measure(ConstraintWidget var1, ConstraintWidget.DimensionBehaviour var2, int var3, ConstraintWidget.DimensionBehaviour var4, int var5) {
      this.mMeasure.horizontalBehavior = var2;
      this.mMeasure.verticalBehavior = var4;
      this.mMeasure.horizontalDimension = var3;
      this.mMeasure.verticalDimension = var5;
      this.mMeasurer.measure(var1, this.mMeasure);
      var1.setWidth(this.mMeasure.measuredWidth);
      var1.setHeight(this.mMeasure.measuredHeight);
      var1.setHasBaseline(this.mMeasure.measuredHasBaseline);
      var1.setBaselineDistance(this.mMeasure.measuredBaseline);
   }

   private String nodeDefinition(WidgetRun var1) {
      boolean var2 = var1 instanceof VerticalWidgetRun;
      String var6 = var1.widget.getDebugName();
      ConstraintWidget var3 = var1.widget;
      ConstraintWidget.DimensionBehaviour var4;
      if (!var2) {
         var4 = var3.getHorizontalDimensionBehaviour();
      } else {
         var4 = var3.getVerticalDimensionBehaviour();
      }

      RunGroup var7 = var1.runGroup;
      StringBuilder var10;
      String var11;
      if (!var2) {
         var10 = new StringBuilder();
         var10.append(var6);
         var10.append("_HORIZONTAL");
         var11 = var10.toString();
      } else {
         var10 = new StringBuilder();
         var10.append(var6);
         var10.append("_VERTICAL");
         var11 = var10.toString();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var11);
      var5.append(" [shape=none, label=<");
      var11 = var5.toString();
      var5 = new StringBuilder();
      var5.append(var11);
      var5.append("<TABLE BORDER=\"0\" CELLSPACING=\"0\" CELLPADDING=\"2\">");
      String var13 = var5.toString();
      var10 = new StringBuilder();
      var10.append(var13);
      var10.append("  <TR>");
      var11 = var10.toString();
      if (!var2) {
         var5 = new StringBuilder();
         var5.append(var11);
         var5.append("    <TD ");
         var13 = var5.toString();
         var11 = var13;
         if (var1.start.resolved) {
            var10 = new StringBuilder();
            var10.append(var13);
            var10.append(" BGCOLOR=\"green\"");
            var11 = var10.toString();
         }

         var5 = new StringBuilder();
         var5.append(var11);
         var5.append(" PORT=\"LEFT\" BORDER=\"1\">L</TD>");
         var11 = var5.toString();
      } else {
         var5 = new StringBuilder();
         var5.append(var11);
         var5.append("    <TD ");
         var13 = var5.toString();
         var11 = var13;
         if (var1.start.resolved) {
            var10 = new StringBuilder();
            var10.append(var13);
            var10.append(" BGCOLOR=\"green\"");
            var11 = var10.toString();
         }

         var5 = new StringBuilder();
         var5.append(var11);
         var5.append(" PORT=\"TOP\" BORDER=\"1\">T</TD>");
         var11 = var5.toString();
      }

      var5 = new StringBuilder();
      var5.append(var11);
      var5.append("    <TD BORDER=\"1\" ");
      var13 = var5.toString();
      if (var1.dimension.resolved && !var1.widget.measured) {
         var10 = new StringBuilder();
         var10.append(var13);
         var10.append(" BGCOLOR=\"green\" ");
         var11 = var10.toString();
      } else if (var1.dimension.resolved && var1.widget.measured) {
         var10 = new StringBuilder();
         var10.append(var13);
         var10.append(" BGCOLOR=\"lightgray\" ");
         var11 = var10.toString();
      } else {
         var11 = var13;
         if (!var1.dimension.resolved) {
            var11 = var13;
            if (var1.widget.measured) {
               var10 = new StringBuilder();
               var10.append(var13);
               var10.append(" BGCOLOR=\"yellow\" ");
               var11 = var10.toString();
            }
         }
      }

      var13 = var11;
      StringBuilder var12;
      if (var4 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var12 = new StringBuilder();
         var12.append(var11);
         var12.append("style=\"dashed\"");
         var13 = var12.toString();
      }

      if (var7 != null) {
         var10 = new StringBuilder();
         var10.append(" [");
         var10.append(var7.groupIndex + 1);
         var10.append("/");
         var10.append(RunGroup.index);
         var10.append("]");
         var11 = var10.toString();
      } else {
         var11 = "";
      }

      var12 = new StringBuilder();
      var12.append(var13);
      var12.append(">");
      var12.append(var6);
      var12.append(var11);
      var12.append(" </TD>");
      var11 = var12.toString();
      StringBuilder var8;
      String var9;
      String var14;
      if (!var2) {
         var12 = new StringBuilder();
         var12.append(var11);
         var12.append("    <TD ");
         var14 = var12.toString();
         var11 = var14;
         if (var1.end.resolved) {
            var8 = new StringBuilder();
            var8.append(var14);
            var8.append(" BGCOLOR=\"green\"");
            var11 = var8.toString();
         }

         var8 = new StringBuilder();
         var8.append(var11);
         var8.append(" PORT=\"RIGHT\" BORDER=\"1\">R</TD>");
         var9 = var8.toString();
      } else {
         var12 = new StringBuilder();
         var12.append(var11);
         var12.append("    <TD ");
         var14 = var12.toString();
         var11 = var14;
         if (var2) {
            var11 = var14;
            if (((VerticalWidgetRun)var1).baseline.resolved) {
               var10 = new StringBuilder();
               var10.append(var14);
               var10.append(" BGCOLOR=\"green\"");
               var11 = var10.toString();
            }
         }

         var12 = new StringBuilder();
         var12.append(var11);
         var12.append(" PORT=\"BASELINE\" BORDER=\"1\">b</TD>");
         var14 = var12.toString();
         var10 = new StringBuilder();
         var10.append(var14);
         var10.append("    <TD ");
         var14 = var10.toString();
         var11 = var14;
         if (var1.end.resolved) {
            var8 = new StringBuilder();
            var8.append(var14);
            var8.append(" BGCOLOR=\"green\"");
            var11 = var8.toString();
         }

         var8 = new StringBuilder();
         var8.append(var11);
         var8.append(" PORT=\"BOTTOM\" BORDER=\"1\">B</TD>");
         var9 = var8.toString();
      }

      var10 = new StringBuilder();
      var10.append(var9);
      var10.append("  </TR></TABLE>");
      var9 = var10.toString();
      var10 = new StringBuilder();
      var10.append(var9);
      var10.append(">];\n");
      return var10.toString();
   }

   public void buildGraph() {
      this.buildGraph(this.mRuns);
      this.mGroups.clear();
      RunGroup.index = 0;
      this.findGroup(this.container.horizontalRun, 0, this.mGroups);
      this.findGroup(this.container.verticalRun, 1, this.mGroups);
      this.mNeedBuildGraph = false;
   }

   public void buildGraph(ArrayList<WidgetRun> var1) {
      var1.clear();
      this.mContainer.horizontalRun.clear();
      this.mContainer.verticalRun.clear();
      var1.add(this.mContainer.horizontalRun);
      var1.add(this.mContainer.verticalRun);
      Iterator var4 = this.mContainer.mChildren.iterator();
      HashSet var2 = null;

      while(var4.hasNext()) {
         ConstraintWidget var5 = (ConstraintWidget)var4.next();
         if (var5 instanceof Guideline) {
            var1.add(new GuidelineReference(var5));
         } else {
            HashSet var3;
            if (var5.isInHorizontalChain()) {
               if (var5.horizontalChainRun == null) {
                  var5.horizontalChainRun = new ChainRun(var5, 0);
               }

               var3 = var2;
               if (var2 == null) {
                  var3 = new HashSet();
               }

               var3.add(var5.horizontalChainRun);
               var2 = var3;
            } else {
               var1.add(var5.horizontalRun);
            }

            if (var5.isInVerticalChain()) {
               if (var5.verticalChainRun == null) {
                  var5.verticalChainRun = new ChainRun(var5, 1);
               }

               var3 = var2;
               if (var2 == null) {
                  var3 = new HashSet();
               }

               var3.add(var5.verticalChainRun);
            } else {
               var1.add(var5.verticalRun);
               var3 = var2;
            }

            var2 = var3;
            if (var5 instanceof HelperWidget) {
               var1.add(new HelperReferences(var5));
               var2 = var3;
            }
         }
      }

      if (var2 != null) {
         var1.addAll(var2);
      }

      Iterator var7 = var1.iterator();

      while(var7.hasNext()) {
         ((WidgetRun)var7.next()).clear();
      }

      Iterator var6 = var1.iterator();

      while(var6.hasNext()) {
         WidgetRun var8 = (WidgetRun)var6.next();
         if (var8.widget != this.mContainer) {
            var8.apply();
         }
      }

   }

   public void defineTerminalWidgets(ConstraintWidget.DimensionBehaviour var1, ConstraintWidget.DimensionBehaviour var2) {
      if (this.mNeedBuildGraph) {
         this.buildGraph();
         Iterator var7 = this.container.mChildren.iterator();
         boolean var3 = false;

         while(var7.hasNext()) {
            ConstraintWidget var6 = (ConstraintWidget)var7.next();
            var6.isTerminalWidget[0] = true;
            var6.isTerminalWidget[1] = true;
            if (var6 instanceof Barrier) {
               var3 = true;
            }
         }

         boolean var4;
         boolean var5;
         RunGroup var9;
         if (!var3) {
            for(Iterator var8 = this.mGroups.iterator(); var8.hasNext(); var9.defineTerminalWidgets(var4, var5)) {
               var9 = (RunGroup)var8.next();
               if (var1 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var5 = true;
               } else {
                  var5 = false;
               }
            }
         }
      }

   }

   public boolean directMeasure(boolean var1) {
      boolean var6 = true;
      boolean var3 = var1 & true;
      if (this.mNeedBuildGraph || this.mNeedRedoMeasures) {
         Iterator var7 = this.container.mChildren.iterator();

         while(var7.hasNext()) {
            ConstraintWidget var8 = (ConstraintWidget)var7.next();
            var8.ensureWidgetRuns();
            var8.measured = false;
            var8.horizontalRun.reset();
            var8.verticalRun.reset();
         }

         this.container.ensureWidgetRuns();
         this.container.measured = false;
         this.container.horizontalRun.reset();
         this.container.verticalRun.reset();
         this.mNeedRedoMeasures = false;
      }

      if (this.basicMeasureWidgets(this.mContainer)) {
         return false;
      } else {
         this.container.setX(0);
         this.container.setY(0);
         ConstraintWidget.DimensionBehaviour var13 = this.container.getDimensionBehaviour(0);
         ConstraintWidget.DimensionBehaviour var12 = this.container.getDimensionBehaviour(1);
         if (this.mNeedBuildGraph) {
            this.buildGraph();
         }

         int var5 = this.container.getX();
         int var4 = this.container.getY();
         this.container.horizontalRun.start.resolve(var5);
         this.container.verticalRun.start.resolve(var4);
         this.measureWidgets();
         boolean var2;
         if (var13 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var2 = var3;
            if (var3) {
               Iterator var9 = this.mRuns.iterator();

               while(true) {
                  var2 = var3;
                  if (!var9.hasNext()) {
                     break;
                  }

                  if (!((WidgetRun)var9.next()).supportsWrapComputation()) {
                     var2 = false;
                     break;
                  }
               }
            }

            ConstraintWidgetContainer var14;
            if (var2 && var13 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               this.container.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               var14 = this.container;
               var14.setWidth(this.computeWrap(var14, 0));
               this.container.horizontalRun.dimension.resolve(this.container.getWidth());
            }

            if (var2 && var12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               this.container.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               var14 = this.container;
               var14.setHeight(this.computeWrap(var14, 1));
               this.container.verticalRun.dimension.resolve(this.container.getHeight());
            }
         }

         if (this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.FIXED && this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
            var2 = false;
         } else {
            int var11 = this.container.getWidth() + var5;
            this.container.horizontalRun.end.resolve(var11);
            this.container.horizontalRun.dimension.resolve(var11 - var5);
            this.measureWidgets();
            if (this.container.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED || this.container.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
               var11 = this.container.getHeight() + var4;
               this.container.verticalRun.end.resolve(var11);
               this.container.verticalRun.dimension.resolve(var11 - var4);
            }

            this.measureWidgets();
            var2 = true;
         }

         Iterator var10 = this.mRuns.iterator();

         while(true) {
            WidgetRun var15;
            do {
               if (!var10.hasNext()) {
                  var10 = this.mRuns.iterator();

                  while(true) {
                     var1 = var6;
                     if (!var10.hasNext()) {
                        break;
                     }

                     var15 = (WidgetRun)var10.next();
                     if ((var2 || var15.widget != this.container) && (!var15.start.resolved || !var15.end.resolved && !(var15 instanceof GuidelineReference) || !var15.dimension.resolved && !(var15 instanceof ChainRun) && !(var15 instanceof GuidelineReference))) {
                        var1 = false;
                        break;
                     }
                  }

                  this.container.setHorizontalDimensionBehaviour(var13);
                  this.container.setVerticalDimensionBehaviour(var12);
                  return var1;
               }

               var15 = (WidgetRun)var10.next();
            } while(var15.widget == this.container && !var15.resolved);

            var15.applyToWidget();
         }
      }
   }

   public boolean directMeasureSetup(boolean var1) {
      if (this.mNeedBuildGraph) {
         Iterator var2 = this.container.mChildren.iterator();

         while(var2.hasNext()) {
            ConstraintWidget var3 = (ConstraintWidget)var2.next();
            var3.ensureWidgetRuns();
            var3.measured = false;
            var3.horizontalRun.dimension.resolved = false;
            var3.horizontalRun.resolved = false;
            var3.horizontalRun.reset();
            var3.verticalRun.dimension.resolved = false;
            var3.verticalRun.resolved = false;
            var3.verticalRun.reset();
         }

         this.container.ensureWidgetRuns();
         this.container.measured = false;
         this.container.horizontalRun.dimension.resolved = false;
         this.container.horizontalRun.resolved = false;
         this.container.horizontalRun.reset();
         this.container.verticalRun.dimension.resolved = false;
         this.container.verticalRun.resolved = false;
         this.container.verticalRun.reset();
         this.buildGraph();
      }

      if (this.basicMeasureWidgets(this.mContainer)) {
         return false;
      } else {
         this.container.setX(0);
         this.container.setY(0);
         this.container.horizontalRun.start.resolve(0);
         this.container.verticalRun.start.resolve(0);
         return true;
      }
   }

   public boolean directMeasureWithOrientation(boolean var1, int var2) {
      boolean var7 = true;
      boolean var4 = var1 & true;
      ConstraintWidget.DimensionBehaviour var8 = this.container.getDimensionBehaviour(0);
      ConstraintWidget.DimensionBehaviour var9 = this.container.getDimensionBehaviour(1);
      int var5 = this.container.getX();
      int var6 = this.container.getY();
      boolean var3;
      if (var4 && (var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
         Iterator var10 = this.mRuns.iterator();

         while(true) {
            var3 = var4;
            if (!var10.hasNext()) {
               break;
            }

            WidgetRun var11 = (WidgetRun)var10.next();
            if (var11.orientation == var2 && !var11.supportsWrapComputation()) {
               var3 = false;
               break;
            }
         }

         ConstraintWidgetContainer var13;
         if (var2 == 0) {
            if (var3 && var8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               this.container.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               var13 = this.container;
               var13.setWidth(this.computeWrap(var13, 0));
               this.container.horizontalRun.dimension.resolve(this.container.getWidth());
            }
         } else if (var3 && var9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            this.container.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            var13 = this.container;
            var13.setHeight(this.computeWrap(var13, 1));
            this.container.verticalRun.dimension.resolve(this.container.getHeight());
         }
      }

      label98: {
         label97: {
            int var12;
            if (var2 == 0) {
               if (this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.FIXED && this.container.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  break label97;
               }

               var12 = this.container.getWidth() + var5;
               this.container.horizontalRun.end.resolve(var12);
               this.container.horizontalRun.dimension.resolve(var12 - var5);
            } else {
               if (this.container.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.FIXED && this.container.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
                  break label97;
               }

               var12 = this.container.getHeight() + var6;
               this.container.verticalRun.end.resolve(var12);
               this.container.verticalRun.dimension.resolve(var12 - var6);
            }

            var3 = true;
            break label98;
         }

         var3 = false;
      }

      this.measureWidgets();
      Iterator var15 = this.mRuns.iterator();

      while(true) {
         WidgetRun var14;
         do {
            do {
               if (!var15.hasNext()) {
                  var15 = this.mRuns.iterator();

                  while(true) {
                     var1 = var7;
                     if (!var15.hasNext()) {
                        break;
                     }

                     var14 = (WidgetRun)var15.next();
                     if (var14.orientation == var2 && (var3 || var14.widget != this.container) && (!var14.start.resolved || !var14.end.resolved || !(var14 instanceof ChainRun) && !var14.dimension.resolved)) {
                        var1 = false;
                        break;
                     }
                  }

                  this.container.setHorizontalDimensionBehaviour(var8);
                  this.container.setVerticalDimensionBehaviour(var9);
                  return var1;
               }

               var14 = (WidgetRun)var15.next();
            } while(var14.orientation != var2);
         } while(var14.widget == this.container && !var14.resolved);

         var14.applyToWidget();
      }
   }

   public void invalidateGraph() {
      this.mNeedBuildGraph = true;
   }

   public void invalidateMeasures() {
      this.mNeedRedoMeasures = true;
   }

   public void measureWidgets() {
      Iterator var7 = this.container.mChildren.iterator();

      while(true) {
         ConstraintWidget var8;
         do {
            if (!var7.hasNext()) {
               return;
            }

            var8 = (ConstraintWidget)var7.next();
         } while(var8.measured);

         ConstraintWidget.DimensionBehaviour[] var9 = var8.mListDimensionBehaviors;
         boolean var3 = false;
         ConstraintWidget.DimensionBehaviour var12 = var9[0];
         ConstraintWidget.DimensionBehaviour var10 = var8.mListDimensionBehaviors[1];
         int var1 = var8.mMatchConstraintDefaultWidth;
         int var4 = var8.mMatchConstraintDefaultHeight;
         boolean var11;
         if (var12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var12 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var1 == 1) {
            var11 = true;
         } else {
            var11 = false;
         }

         boolean var2;
         label61: {
            if (var10 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var2 = var3;
               if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  break label61;
               }

               var2 = var3;
               if (var4 != 1) {
                  break label61;
               }
            }

            var2 = true;
         }

         boolean var6 = var8.horizontalRun.dimension.resolved;
         boolean var5 = var8.verticalRun.dimension.resolved;
         if (var6 && var5) {
            this.measure(var8, ConstraintWidget.DimensionBehaviour.FIXED, var8.horizontalRun.dimension.value, ConstraintWidget.DimensionBehaviour.FIXED, var8.verticalRun.dimension.value);
            var8.measured = true;
         } else if (var6 && var2) {
            this.measure(var8, ConstraintWidget.DimensionBehaviour.FIXED, var8.horizontalRun.dimension.value, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, var8.verticalRun.dimension.value);
            if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var8.verticalRun.dimension.wrapValue = var8.getHeight();
            } else {
               var8.verticalRun.dimension.resolve(var8.getHeight());
               var8.measured = true;
            }
         } else if (var5 && var11) {
            this.measure(var8, ConstraintWidget.DimensionBehaviour.WRAP_CONTENT, var8.horizontalRun.dimension.value, ConstraintWidget.DimensionBehaviour.FIXED, var8.verticalRun.dimension.value);
            if (var12 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var8.horizontalRun.dimension.wrapValue = var8.getWidth();
            } else {
               var8.horizontalRun.dimension.resolve(var8.getWidth());
               var8.measured = true;
            }
         }

         if (var8.measured && var8.verticalRun.baselineDimension != null) {
            var8.verticalRun.baselineDimension.resolve(var8.getBaselineDistance());
         }
      }
   }

   public void setMeasurer(BasicMeasure.Measurer var1) {
      this.mMeasurer = var1;
   }
}
