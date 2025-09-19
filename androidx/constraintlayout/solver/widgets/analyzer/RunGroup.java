package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

class RunGroup {
   public static final int BASELINE = 2;
   public static final int END = 1;
   public static final int START = 0;
   public static int index;
   int direction;
   public boolean dual = false;
   WidgetRun firstRun = null;
   int groupIndex = 0;
   WidgetRun lastRun = null;
   public int position = 0;
   ArrayList<WidgetRun> runs = new ArrayList();

   public RunGroup(WidgetRun var1, int var2) {
      int var3 = index;
      this.groupIndex = var3;
      index = var3 + 1;
      this.firstRun = var1;
      this.lastRun = var1;
      this.direction = var2;
   }

   private boolean defineTerminalWidget(WidgetRun var1, int var2) {
      if (!var1.widget.isTerminalWidget[var2]) {
         return false;
      } else {
         Iterator var3 = var1.start.dependencies.iterator();

         while(true) {
            DependencyNode var6;
            do {
               do {
                  Dependency var4;
                  do {
                     if (!var3.hasNext()) {
                        var3 = var1.end.dependencies.iterator();

                        while(true) {
                           DependencyNode var8;
                           do {
                              do {
                                 do {
                                    if (!var3.hasNext()) {
                                       return false;
                                    }

                                    var4 = (Dependency)var3.next();
                                 } while(!(var4 instanceof DependencyNode));

                                 var8 = (DependencyNode)var4;
                              } while(var8.run == var1);
                           } while(var8 != var8.run.start);

                           if (var1 instanceof ChainRun) {
                              Iterator var7 = ((ChainRun)var1).widgets.iterator();

                              while(var7.hasNext()) {
                                 this.defineTerminalWidget((WidgetRun)var7.next(), var2);
                              }
                           } else if (!(var1 instanceof HelperReferences)) {
                              var1.widget.isTerminalWidget[var2] = false;
                           }

                           this.defineTerminalWidget(var8.run, var2);
                        }
                     }

                     var4 = (Dependency)var3.next();
                  } while(!(var4 instanceof DependencyNode));

                  var6 = (DependencyNode)var4;
               } while(var6.run == var1);
            } while(var6 != var6.run.start);

            if (var1 instanceof ChainRun) {
               Iterator var5 = ((ChainRun)var1).widgets.iterator();

               while(var5.hasNext()) {
                  this.defineTerminalWidget((WidgetRun)var5.next(), var2);
               }
            } else if (!(var1 instanceof HelperReferences)) {
               var1.widget.isTerminalWidget[var2] = false;
            }

            this.defineTerminalWidget(var6.run, var2);
         }
      }
   }

   private long traverseEnd(DependencyNode var1, long var2) {
      WidgetRun var10 = var1.run;
      if (var10 instanceof HelperReferences) {
         return var2;
      } else {
         int var5 = var1.dependencies.size();
         int var4 = 0;

         long var6;
         long var8;
         for(var6 = var2; var4 < var5; var6 = var8) {
            Dependency var11 = (Dependency)var1.dependencies.get(var4);
            var8 = var6;
            if (var11 instanceof DependencyNode) {
               DependencyNode var12 = (DependencyNode)var11;
               if (var12.run == var10) {
                  var8 = var6;
               } else {
                  var8 = Math.min(var6, this.traverseEnd(var12, (long)var12.margin + var2));
               }
            }

            ++var4;
         }

         var8 = var6;
         if (var1 == var10.end) {
            var8 = var10.getWrapDimension();
            var1 = var10.start;
            var2 -= var8;
            var8 = Math.min(Math.min(var6, this.traverseEnd(var1, var2)), var2 - (long)var10.start.margin);
         }

         return var8;
      }
   }

   private long traverseStart(DependencyNode var1, long var2) {
      WidgetRun var10 = var1.run;
      if (var10 instanceof HelperReferences) {
         return var2;
      } else {
         int var5 = var1.dependencies.size();
         int var4 = 0;

         long var6;
         long var8;
         for(var6 = var2; var4 < var5; var6 = var8) {
            Dependency var11 = (Dependency)var1.dependencies.get(var4);
            var8 = var6;
            if (var11 instanceof DependencyNode) {
               DependencyNode var12 = (DependencyNode)var11;
               if (var12.run == var10) {
                  var8 = var6;
               } else {
                  var8 = Math.max(var6, this.traverseStart(var12, (long)var12.margin + var2));
               }
            }

            ++var4;
         }

         var8 = var6;
         if (var1 == var10.start) {
            var8 = var10.getWrapDimension();
            var1 = var10.end;
            var2 += var8;
            var8 = Math.max(Math.max(var6, this.traverseStart(var1, var2)), var2 - (long)var10.end.margin);
         }

         return var8;
      }
   }

   public void add(WidgetRun var1) {
      this.runs.add(var1);
      this.lastRun = var1;
   }

   public long computeWrapSize(ConstraintWidgetContainer var1, int var2) {
      WidgetRun var17 = this.firstRun;
      boolean var15 = var17 instanceof ChainRun;
      long var9 = 0L;
      if (var15) {
         if (((ChainRun)var17).orientation != var2) {
            return 0L;
         }
      } else if (var2 == 0) {
         if (!(var17 instanceof HorizontalWidgetRun)) {
            return 0L;
         }
      } else if (!(var17 instanceof VerticalWidgetRun)) {
         return 0L;
      }

      DependencyNode var19;
      if (var2 == 0) {
         var19 = var1.horizontalRun.start;
      } else {
         var19 = var1.verticalRun.start;
      }

      DependencyNode var18;
      if (var2 == 0) {
         var18 = var1.horizontalRun.end;
      } else {
         var18 = var1.verticalRun.end;
      }

      var15 = this.firstRun.start.targets.contains(var19);
      boolean var16 = this.firstRun.end.targets.contains(var18);
      long var13 = this.firstRun.getWrapDimension();
      long var5;
      long var7;
      if (var15 && var16) {
         var5 = this.traverseStart(this.firstRun.start, 0L);
         long var11 = this.traverseEnd(this.firstRun.end, 0L);
         var7 = var5 - var13;
         var5 = var7;
         if (var7 >= (long)(-this.firstRun.end.margin)) {
            var5 = var7 + (long)this.firstRun.end.margin;
         }

         var11 = -var11 - var13 - (long)this.firstRun.start.margin;
         var7 = var11;
         if (var11 >= (long)this.firstRun.start.margin) {
            var7 = var11 - (long)this.firstRun.start.margin;
         }

         float var3 = this.firstRun.widget.getBiasPercent(var2);
         if (var3 > 0.0F) {
            var9 = (long)((float)var7 / var3 + (float)var5 / (1.0F - var3));
         }

         float var4 = (float)var9;
         var7 = (long)(var4 * var3 + 0.5F);
         var5 = (long)(var4 * (1.0F - var3) + 0.5F);
         var5 = (long)this.firstRun.start.margin + var7 + var13 + var5;
         var2 = this.firstRun.end.margin;
      } else {
         if (var15) {
            var5 = Math.max(this.traverseStart(this.firstRun.start, (long)this.firstRun.start.margin), (long)this.firstRun.start.margin + var13);
            return var5;
         }

         if (var16) {
            var5 = this.traverseEnd(this.firstRun.end, (long)this.firstRun.end.margin);
            var7 = (long)(-this.firstRun.end.margin);
            var5 = Math.max(-var5, var7 + var13);
            return var5;
         }

         var5 = (long)this.firstRun.start.margin + this.firstRun.getWrapDimension();
         var2 = this.firstRun.end.margin;
      }

      var5 -= (long)var2;
      return var5;
   }

   public void defineTerminalWidgets(boolean var1, boolean var2) {
      WidgetRun var3;
      if (var1) {
         var3 = this.firstRun;
         if (var3 instanceof HorizontalWidgetRun) {
            this.defineTerminalWidget(var3, 0);
         }
      }

      if (var2) {
         var3 = this.firstRun;
         if (var3 instanceof VerticalWidgetRun) {
            this.defineTerminalWidget(var3, 1);
         }
      }

   }
}
