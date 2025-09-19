package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import java.util.ArrayList;

public class WidgetContainer extends ConstraintWidget {
   public ArrayList<ConstraintWidget> mChildren = new ArrayList();

   public WidgetContainer() {
   }

   public WidgetContainer(int var1, int var2) {
      super(var1, var2);
   }

   public WidgetContainer(int var1, int var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public void add(ConstraintWidget var1) {
      this.mChildren.add(var1);
      if (var1.getParent() != null) {
         ((WidgetContainer)var1.getParent()).remove(var1);
      }

      var1.setParent(this);
   }

   public void add(ConstraintWidget... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         this.add(var1[var2]);
      }

   }

   public ArrayList<ConstraintWidget> getChildren() {
      return this.mChildren;
   }

   public ConstraintWidgetContainer getRootConstraintContainer() {
      ConstraintWidget var2 = this.getParent();
      ConstraintWidgetContainer var1;
      if (this instanceof ConstraintWidgetContainer) {
         var1 = (ConstraintWidgetContainer)this;
      } else {
         var1 = null;
      }

      ConstraintWidget var3;
      for(; var2 != null; var2 = var3) {
         var3 = var2.getParent();
         if (var2 instanceof ConstraintWidgetContainer) {
            var1 = (ConstraintWidgetContainer)var2;
         }
      }

      return var1;
   }

   public void layout() {
      ArrayList var3 = this.mChildren;
      if (var3 != null) {
         int var2 = var3.size();

         for(int var1 = 0; var1 < var2; ++var1) {
            ConstraintWidget var4 = (ConstraintWidget)this.mChildren.get(var1);
            if (var4 instanceof WidgetContainer) {
               ((WidgetContainer)var4).layout();
            }
         }

      }
   }

   public void remove(ConstraintWidget var1) {
      this.mChildren.remove(var1);
      var1.reset();
   }

   public void removeAllChildren() {
      this.mChildren.clear();
   }

   public void reset() {
      this.mChildren.clear();
      super.reset();
   }

   public void resetSolverVariables(Cache var1) {
      super.resetSolverVariables(var1);
      int var3 = this.mChildren.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         ((ConstraintWidget)this.mChildren.get(var2)).resetSolverVariables(var1);
      }

   }

   public void setOffset(int var1, int var2) {
      super.setOffset(var1, var2);
      var2 = this.mChildren.size();

      for(var1 = 0; var1 < var2; ++var1) {
         ((ConstraintWidget)this.mChildren.get(var1)).setOffset(this.getRootX(), this.getRootY());
      }

   }
}
