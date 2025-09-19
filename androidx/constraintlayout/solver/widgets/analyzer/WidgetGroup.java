package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.Chain;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

public class WidgetGroup {
   private static final boolean DEBUG = false;
   static int count;
   boolean authoritative = false;
   int id = -1;
   private int moveTo = -1;
   int orientation = 0;
   ArrayList<MeasureResult> results = null;
   ArrayList<ConstraintWidget> widgets = new ArrayList();

   public WidgetGroup(int var1) {
      int var2 = count++;
      this.id = var2;
      this.orientation = var1;
   }

   private boolean contains(ConstraintWidget var1) {
      return this.widgets.contains(var1);
   }

   private String getOrientationString() {
      int var1 = this.orientation;
      if (var1 == 0) {
         return "Horizontal";
      } else if (var1 == 1) {
         return "Vertical";
      } else {
         return var1 == 2 ? "Both" : "Unknown";
      }
   }

   private int measureWrap(int var1, ConstraintWidget var2) {
      ConstraintWidget.DimensionBehaviour var3 = var2.getDimensionBehaviour(var1);
      if (var3 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && var3 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var3 != ConstraintWidget.DimensionBehaviour.FIXED) {
         return -1;
      } else {
         if (var1 == 0) {
            var1 = var2.getWidth();
         } else {
            var1 = var2.getHeight();
         }

         return var1;
      }
   }

   private int solverMeasure(LinearSystem var1, ArrayList<ConstraintWidget> var2, int var3) {
      byte var5 = 0;
      ConstraintWidgetContainer var6 = (ConstraintWidgetContainer)((ConstraintWidget)var2.get(0)).getParent();
      var1.reset();
      var6.addToSolver(var1, false);

      int var4;
      for(var4 = 0; var4 < var2.size(); ++var4) {
         ((ConstraintWidget)var2.get(var4)).addToSolver(var1, false);
      }

      if (var3 == 0 && var6.mHorizontalChainsSize > 0) {
         Chain.applyChainConstraints(var6, var1, var2, 0);
      }

      if (var3 == 1 && var6.mVerticalChainsSize > 0) {
         Chain.applyChainConstraints(var6, var1, var2, 1);
      }

      try {
         var1.minimize();
      } catch (Exception var8) {
         var8.printStackTrace();
      }

      this.results = new ArrayList();

      for(var4 = var5; var4 < var2.size(); ++var4) {
         MeasureResult var7 = new MeasureResult(this, (ConstraintWidget)var2.get(var4), var1, var3);
         this.results.add(var7);
      }

      if (var3 == 0) {
         var3 = var1.getObjectVariableValue(var6.mLeft);
         var4 = var1.getObjectVariableValue(var6.mRight);
         var1.reset();
      } else {
         var3 = var1.getObjectVariableValue(var6.mTop);
         var4 = var1.getObjectVariableValue(var6.mBottom);
         var1.reset();
      }

      return var4 - var3;
   }

   public boolean add(ConstraintWidget var1) {
      if (this.widgets.contains(var1)) {
         return false;
      } else {
         this.widgets.add(var1);
         return true;
      }
   }

   public void apply() {
      if (this.results != null) {
         if (this.authoritative) {
            for(int var1 = 0; var1 < this.results.size(); ++var1) {
               ((MeasureResult)this.results.get(var1)).apply();
            }

         }
      }
   }

   public void cleanup(ArrayList<WidgetGroup> var1) {
      int var3 = this.widgets.size();
      if (this.moveTo != -1 && var3 > 0) {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            WidgetGroup var4 = (WidgetGroup)var1.get(var2);
            if (this.moveTo == var4.id) {
               this.moveTo(this.orientation, var4);
            }
         }
      }

      if (var3 == 0) {
         var1.remove(this);
      }

   }

   public void clear() {
      this.widgets.clear();
   }

   public int getId() {
      return this.id;
   }

   public int getOrientation() {
      return this.orientation;
   }

   public boolean intersectWith(WidgetGroup var1) {
      for(int var2 = 0; var2 < this.widgets.size(); ++var2) {
         if (var1.contains((ConstraintWidget)this.widgets.get(var2))) {
            return true;
         }
      }

      return false;
   }

   public boolean isAuthoritative() {
      return this.authoritative;
   }

   public int measureWrap(LinearSystem var1, int var2) {
      return this.widgets.size() == 0 ? 0 : this.solverMeasure(var1, this.widgets, var2);
   }

   public void moveTo(int var1, WidgetGroup var2) {
      Iterator var3 = this.widgets.iterator();

      while(var3.hasNext()) {
         ConstraintWidget var4 = (ConstraintWidget)var3.next();
         var2.add(var4);
         if (var1 == 0) {
            var4.horizontalGroup = var2.getId();
         } else {
            var4.verticalGroup = var2.getId();
         }
      }

      this.moveTo = var2.id;
   }

   public void setAuthoritative(boolean var1) {
      this.authoritative = var1;
   }

   public void setOrientation(int var1) {
      this.orientation = var1;
   }

   public int size() {
      return this.widgets.size();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getOrientationString());
      var1.append(" [");
      var1.append(this.id);
      var1.append("] <");
      String var5 = var1.toString();

      StringBuilder var3;
      for(Iterator var2 = this.widgets.iterator(); var2.hasNext(); var5 = var3.toString()) {
         ConstraintWidget var4 = (ConstraintWidget)var2.next();
         var3 = new StringBuilder();
         var3.append(var5);
         var3.append(" ");
         var3.append(var4.getDebugName());
      }

      StringBuilder var6 = new StringBuilder();
      var6.append(var5);
      var6.append(" >");
      return var6.toString();
   }

   class MeasureResult {
      int baseline;
      int bottom;
      int left;
      int orientation;
      int right;
      final WidgetGroup this$0;
      int top;
      WeakReference<ConstraintWidget> widgetRef;

      public MeasureResult(WidgetGroup var1, ConstraintWidget var2, LinearSystem var3, int var4) {
         this.this$0 = var1;
         this.widgetRef = new WeakReference(var2);
         this.left = var3.getObjectVariableValue(var2.mLeft);
         this.top = var3.getObjectVariableValue(var2.mTop);
         this.right = var3.getObjectVariableValue(var2.mRight);
         this.bottom = var3.getObjectVariableValue(var2.mBottom);
         this.baseline = var3.getObjectVariableValue(var2.mBaseline);
         this.orientation = var4;
      }

      public void apply() {
         ConstraintWidget var1 = (ConstraintWidget)this.widgetRef.get();
         if (var1 != null) {
            var1.setFinalFrame(this.left, this.top, this.right, this.bottom, this.baseline, this.orientation);
         }

      }
   }
}
