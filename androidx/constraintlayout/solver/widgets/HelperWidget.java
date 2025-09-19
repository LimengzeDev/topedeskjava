package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.analyzer.Grouping;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class HelperWidget extends ConstraintWidget implements Helper {
   public ConstraintWidget[] mWidgets = new ConstraintWidget[4];
   public int mWidgetsCount = 0;

   public void add(ConstraintWidget var1) {
      if (var1 != this && var1 != null) {
         int var2 = this.mWidgetsCount;
         ConstraintWidget[] var3 = this.mWidgets;
         if (var2 + 1 > var3.length) {
            this.mWidgets = (ConstraintWidget[])Arrays.copyOf(var3, var3.length * 2);
         }

         var3 = this.mWidgets;
         var2 = this.mWidgetsCount;
         var3[var2] = var1;
         this.mWidgetsCount = var2 + 1;
      }

   }

   public void addDependents(ArrayList<WidgetGroup> var1, int var2, WidgetGroup var3) {
      byte var6 = 0;
      int var5 = 0;

      while(true) {
         int var4 = var6;
         if (var5 >= this.mWidgetsCount) {
            while(var4 < this.mWidgetsCount) {
               Grouping.findDependents(this.mWidgets[var4], var2, var1, var3);
               ++var4;
            }

            return;
         }

         var3.add(this.mWidgets[var5]);
         ++var5;
      }
   }

   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      super.copy(var1, var2);
      HelperWidget var5 = (HelperWidget)var1;
      int var3 = 0;
      this.mWidgetsCount = 0;

      for(int var4 = var5.mWidgetsCount; var3 < var4; ++var3) {
         this.add((ConstraintWidget)var2.get(var5.mWidgets[var3]));
      }

   }

   public int findGroupInDependents(int var1) {
      for(int var2 = 0; var2 < this.mWidgetsCount; ++var2) {
         ConstraintWidget var3 = this.mWidgets[var2];
         if (var1 == 0 && var3.horizontalGroup != -1) {
            return var3.horizontalGroup;
         }

         if (var1 == 1 && var3.verticalGroup != -1) {
            return var3.verticalGroup;
         }
      }

      return -1;
   }

   public void removeAllIds() {
      this.mWidgetsCount = 0;
      Arrays.fill(this.mWidgets, (Object)null);
   }

   public void updateConstraints(ConstraintWidgetContainer var1) {
   }
}
