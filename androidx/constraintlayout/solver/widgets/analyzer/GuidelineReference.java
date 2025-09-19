package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.Guideline;

class GuidelineReference extends WidgetRun {
   public GuidelineReference(ConstraintWidget var1) {
      super(var1);
      var1.horizontalRun.clear();
      var1.verticalRun.clear();
      this.orientation = ((Guideline)var1).getOrientation();
   }

   private void addDependency(DependencyNode var1) {
      this.start.dependencies.add(var1);
      var1.targets.add(this.start);
   }

   void apply() {
      Guideline var3 = (Guideline)this.widget;
      int var2 = var3.getRelativeBegin();
      int var1 = var3.getRelativeEnd();
      var3.getRelativePercent();
      if (var3.getOrientation() == 1) {
         if (var2 != -1) {
            this.start.targets.add(this.widget.mParent.horizontalRun.start);
            this.widget.mParent.horizontalRun.start.dependencies.add(this.start);
            this.start.margin = var2;
         } else if (var1 != -1) {
            this.start.targets.add(this.widget.mParent.horizontalRun.end);
            this.widget.mParent.horizontalRun.end.dependencies.add(this.start);
            this.start.margin = -var1;
         } else {
            this.start.delegateToWidgetRun = true;
            this.start.targets.add(this.widget.mParent.horizontalRun.end);
            this.widget.mParent.horizontalRun.end.dependencies.add(this.start);
         }

         this.addDependency(this.widget.horizontalRun.start);
         this.addDependency(this.widget.horizontalRun.end);
      } else {
         if (var2 != -1) {
            this.start.targets.add(this.widget.mParent.verticalRun.start);
            this.widget.mParent.verticalRun.start.dependencies.add(this.start);
            this.start.margin = var2;
         } else if (var1 != -1) {
            this.start.targets.add(this.widget.mParent.verticalRun.end);
            this.widget.mParent.verticalRun.end.dependencies.add(this.start);
            this.start.margin = -var1;
         } else {
            this.start.delegateToWidgetRun = true;
            this.start.targets.add(this.widget.mParent.verticalRun.end);
            this.widget.mParent.verticalRun.end.dependencies.add(this.start);
         }

         this.addDependency(this.widget.verticalRun.start);
         this.addDependency(this.widget.verticalRun.end);
      }

   }

   public void applyToWidget() {
      if (((Guideline)this.widget).getOrientation() == 1) {
         this.widget.setX(this.start.value);
      } else {
         this.widget.setY(this.start.value);
      }

   }

   void clear() {
      this.start.clear();
   }

   void reset() {
      this.start.resolved = false;
      this.end.resolved = false;
   }

   boolean supportsWrapComputation() {
      return false;
   }

   public void update(Dependency var1) {
      if (this.start.readyToSolve) {
         if (!this.start.resolved) {
            DependencyNode var3 = (DependencyNode)this.start.targets.get(0);
            Guideline var4 = (Guideline)this.widget;
            int var2 = (int)((float)var3.value * var4.getRelativePercent() + 0.5F);
            this.start.resolve(var2);
         }
      }
   }
}
