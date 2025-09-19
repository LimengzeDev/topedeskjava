package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Iterator;

class HelperReferences extends WidgetRun {
   public HelperReferences(ConstraintWidget var1) {
      super(var1);
   }

   private void addDependency(DependencyNode var1) {
      this.start.dependencies.add(var1);
      var1.targets.add(this.start);
   }

   void apply() {
      if (this.widget instanceof Barrier) {
         this.start.delegateToWidgetRun = true;
         Barrier var7 = (Barrier)this.widget;
         int var5 = var7.getBarrierType();
         boolean var6 = var7.allowsGoneWidget();
         byte var4 = 0;
         byte var3 = 0;
         byte var2 = 0;
         int var1 = 0;
         ConstraintWidget var8;
         DependencyNode var9;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 == 3) {
                     for(this.start.type = DependencyNode.Type.BOTTOM; var1 < var7.mWidgetsCount; ++var1) {
                        var8 = var7.mWidgets[var1];
                        if (var6 || var8.getVisibility() != 8) {
                           var9 = var8.verticalRun.end;
                           var9.dependencies.add(this.start);
                           this.start.targets.add(var9);
                        }
                     }

                     this.addDependency(this.widget.verticalRun.start);
                     this.addDependency(this.widget.verticalRun.end);
                  }
               } else {
                  this.start.type = DependencyNode.Type.TOP;

                  for(var1 = var4; var1 < var7.mWidgetsCount; ++var1) {
                     var8 = var7.mWidgets[var1];
                     if (var6 || var8.getVisibility() != 8) {
                        var9 = var8.verticalRun.start;
                        var9.dependencies.add(this.start);
                        this.start.targets.add(var9);
                     }
                  }

                  this.addDependency(this.widget.verticalRun.start);
                  this.addDependency(this.widget.verticalRun.end);
               }
            } else {
               this.start.type = DependencyNode.Type.RIGHT;

               for(var1 = var3; var1 < var7.mWidgetsCount; ++var1) {
                  var8 = var7.mWidgets[var1];
                  if (var6 || var8.getVisibility() != 8) {
                     var9 = var8.horizontalRun.end;
                     var9.dependencies.add(this.start);
                     this.start.targets.add(var9);
                  }
               }

               this.addDependency(this.widget.horizontalRun.start);
               this.addDependency(this.widget.horizontalRun.end);
            }
         } else {
            this.start.type = DependencyNode.Type.LEFT;

            for(var1 = var2; var1 < var7.mWidgetsCount; ++var1) {
               var8 = var7.mWidgets[var1];
               if (var6 || var8.getVisibility() != 8) {
                  var9 = var8.horizontalRun.start;
                  var9.dependencies.add(this.start);
                  this.start.targets.add(var9);
               }
            }

            this.addDependency(this.widget.horizontalRun.start);
            this.addDependency(this.widget.horizontalRun.end);
         }
      }

   }

   public void applyToWidget() {
      if (this.widget instanceof Barrier) {
         int var1 = ((Barrier)this.widget).getBarrierType();
         if (var1 != 0 && var1 != 1) {
            this.widget.setY(this.start.value);
         } else {
            this.widget.setX(this.start.value);
         }
      }

   }

   void clear() {
      this.runGroup = null;
      this.start.clear();
   }

   void reset() {
      this.start.resolved = false;
   }

   boolean supportsWrapComputation() {
      return false;
   }

   public void update(Dependency var1) {
      Barrier var8 = (Barrier)this.widget;
      int var6 = var8.getBarrierType();
      Iterator var7 = this.start.targets.iterator();
      int var3 = 0;
      int var4 = -1;

      while(var7.hasNext()) {
         int var2;
         int var5;
         label27: {
            var5 = ((DependencyNode)var7.next()).value;
            if (var4 != -1) {
               var2 = var4;
               if (var5 >= var4) {
                  break label27;
               }
            }

            var2 = var5;
         }

         var4 = var2;
         if (var3 < var5) {
            var3 = var5;
            var4 = var2;
         }
      }

      if (var6 != 0 && var6 != 2) {
         this.start.resolve(var3 + var8.getMargin());
      } else {
         this.start.resolve(var4 + var8.getMargin());
      }

   }
}
