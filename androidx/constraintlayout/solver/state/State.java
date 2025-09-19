package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.state.helpers.AlignHorizontallyReference;
import androidx.constraintlayout.solver.state.helpers.AlignVerticallyReference;
import androidx.constraintlayout.solver.state.helpers.BarrierReference;
import androidx.constraintlayout.solver.state.helpers.GuidelineReference;
import androidx.constraintlayout.solver.state.helpers.HorizontalChainReference;
import androidx.constraintlayout.solver.state.helpers.VerticalChainReference;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.HashMap;
import java.util.Iterator;

public class State {
   static final int CONSTRAINT_RATIO = 2;
   static final int CONSTRAINT_SPREAD = 0;
   static final int CONSTRAINT_WRAP = 1;
   public static final Integer PARENT = 0;
   static final int UNKNOWN = -1;
   protected HashMap<Object, HelperReference> mHelperReferences = new HashMap();
   public final ConstraintReference mParent;
   protected HashMap<Object, Reference> mReferences = new HashMap();
   private int numHelpers;

   public State() {
      ConstraintReference var1 = new ConstraintReference(this);
      this.mParent = var1;
      this.numHelpers = 0;
      this.mReferences.put(PARENT, var1);
   }

   private String createHelperKey() {
      StringBuilder var2 = new StringBuilder();
      var2.append("__HELPER_KEY_");
      int var1 = this.numHelpers++;
      var2.append(var1);
      var2.append("__");
      return var2.toString();
   }

   public void apply(ConstraintWidgetContainer var1) {
      var1.removeAllChildren();
      this.mParent.getWidth().apply(this, var1, 0);
      this.mParent.getHeight().apply(this, var1, 1);
      Iterator var5 = this.mHelperReferences.keySet().iterator();

      Object var2;
      while(var5.hasNext()) {
         Object var6 = var5.next();
         HelperWidget var4 = ((HelperReference)this.mHelperReferences.get(var6)).getHelperWidget();
         if (var4 != null) {
            Reference var3 = (Reference)this.mReferences.get(var6);
            var2 = var3;
            if (var3 == null) {
               var2 = this.constraints(var6);
            }

            ((Reference)var2).setConstraintWidget(var4);
         }
      }

      Iterator var9 = this.mReferences.keySet().iterator();

      Reference var14;
      while(var9.hasNext()) {
         Object var10 = var9.next();
         var14 = (Reference)this.mReferences.get(var10);
         if (var14 != this.mParent) {
            ConstraintWidget var11 = var14.getConstraintWidget();
            var11.setParent((ConstraintWidget)null);
            if (var14 instanceof GuidelineReference) {
               var14.apply();
            }

            var1.add(var11);
         } else {
            var14.setConstraintWidget(var1);
         }
      }

      Iterator var7 = this.mHelperReferences.keySet().iterator();

      while(true) {
         HelperReference var12;
         do {
            if (!var7.hasNext()) {
               var9 = this.mReferences.keySet().iterator();

               while(var9.hasNext()) {
                  Object var8 = var9.next();
                  ((Reference)this.mReferences.get(var8)).apply();
               }

               return;
            }

            var2 = var7.next();
            var12 = (HelperReference)this.mHelperReferences.get(var2);
         } while(var12.getHelperWidget() == null);

         Iterator var13 = var12.mReferences.iterator();

         while(var13.hasNext()) {
            Object var15 = var13.next();
            var14 = (Reference)this.mReferences.get(var15);
            var12.getHelperWidget().add(var14.getConstraintWidget());
         }

         var12.apply();
      }
   }

   public BarrierReference barrier(Object var1, Direction var2) {
      BarrierReference var3 = (BarrierReference)this.helper(var1, State.Helper.BARRIER);
      var3.setBarrierDirection(var2);
      return var3;
   }

   public AlignHorizontallyReference centerHorizontally(Object... var1) {
      AlignHorizontallyReference var2 = (AlignHorizontallyReference)this.helper((Object)null, State.Helper.ALIGN_HORIZONTALLY);
      var2.add(var1);
      return var2;
   }

   public AlignVerticallyReference centerVertically(Object... var1) {
      AlignVerticallyReference var2 = (AlignVerticallyReference)this.helper((Object)null, State.Helper.ALIGN_VERTICALLY);
      var2.add(var1);
      return var2;
   }

   public ConstraintReference constraints(Object var1) {
      Reference var3 = (Reference)this.mReferences.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = this.createConstraintReference(var1);
         this.mReferences.put(var1, var2);
         ((Reference)var2).setKey(var1);
      }

      return var2 instanceof ConstraintReference ? (ConstraintReference)var2 : null;
   }

   public int convertDimension(Object var1) {
      if (var1 instanceof Float) {
         return ((Float)var1).intValue();
      } else {
         return var1 instanceof Integer ? (Integer)var1 : 0;
      }
   }

   public ConstraintReference createConstraintReference(Object var1) {
      return new ConstraintReference(this);
   }

   public void directMapping() {
      Iterator var2 = this.mReferences.keySet().iterator();

      while(var2.hasNext()) {
         Object var1 = var2.next();
         this.constraints(var1).setView(var1);
      }

   }

   public GuidelineReference guideline(Object var1, int var2) {
      Reference var4 = (Reference)this.mReferences.get(var1);
      Object var3 = var4;
      if (var4 == null) {
         var3 = new GuidelineReference(this);
         ((GuidelineReference)var3).setOrientation(var2);
         ((GuidelineReference)var3).setKey(var1);
         this.mReferences.put(var1, var3);
      }

      return (GuidelineReference)var3;
   }

   public State height(Dimension var1) {
      return this.setHeight(var1);
   }

   public HelperReference helper(Object var1, Helper var2) {
      Object var4 = var1;
      if (var1 == null) {
         var4 = this.createHelperKey();
      }

      HelperReference var5 = (HelperReference)this.mHelperReferences.get(var4);
      var1 = var5;
      if (var5 == null) {
         int var3 = null.$SwitchMap$androidx$constraintlayout$solver$state$State$Helper[var2.ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     if (var3 != 5) {
                        var1 = new HelperReference(this, var2);
                     } else {
                        var1 = new BarrierReference(this);
                     }
                  } else {
                     var1 = new AlignVerticallyReference(this);
                  }
               } else {
                  var1 = new AlignHorizontallyReference(this);
               }
            } else {
               var1 = new VerticalChainReference(this);
            }
         } else {
            var1 = new HorizontalChainReference(this);
         }

         this.mHelperReferences.put(var4, var1);
      }

      return (HelperReference)var1;
   }

   public HorizontalChainReference horizontalChain(Object... var1) {
      HorizontalChainReference var2 = (HorizontalChainReference)this.helper((Object)null, State.Helper.HORIZONTAL_CHAIN);
      var2.add(var1);
      return var2;
   }

   public GuidelineReference horizontalGuideline(Object var1) {
      return this.guideline(var1, 0);
   }

   public void map(Object var1, Object var2) {
      this.constraints(var1).setView(var2);
   }

   Reference reference(Object var1) {
      return (Reference)this.mReferences.get(var1);
   }

   public void reset() {
      this.mHelperReferences.clear();
   }

   public State setHeight(Dimension var1) {
      this.mParent.setHeight(var1);
      return this;
   }

   public State setWidth(Dimension var1) {
      this.mParent.setWidth(var1);
      return this;
   }

   public VerticalChainReference verticalChain(Object... var1) {
      VerticalChainReference var2 = (VerticalChainReference)this.helper((Object)null, State.Helper.VERTICAL_CHAIN);
      var2.add(var1);
      return var2;
   }

   public GuidelineReference verticalGuideline(Object var1) {
      return this.guideline(var1, 1);
   }

   public State width(Dimension var1) {
      return this.setWidth(var1);
   }

   public static enum Chain {
      private static final Chain[] $VALUES;
      PACKED,
      SPREAD,
      SPREAD_INSIDE;

      static {
         Chain var1 = new Chain("SPREAD", 0);
         SPREAD = var1;
         Chain var2 = new Chain("SPREAD_INSIDE", 1);
         SPREAD_INSIDE = var2;
         Chain var0 = new Chain("PACKED", 2);
         PACKED = var0;
         $VALUES = new Chain[]{var1, var2, var0};
      }
   }

   public static enum Constraint {
      private static final Constraint[] $VALUES;
      BASELINE_TO_BASELINE,
      BOTTOM_TO_BOTTOM,
      BOTTOM_TO_TOP,
      CENTER_HORIZONTALLY,
      CENTER_VERTICALLY,
      END_TO_END,
      END_TO_START,
      LEFT_TO_LEFT,
      LEFT_TO_RIGHT,
      RIGHT_TO_LEFT,
      RIGHT_TO_RIGHT,
      START_TO_END,
      START_TO_START,
      TOP_TO_BOTTOM,
      TOP_TO_TOP;

      static {
         Constraint var5 = new Constraint("LEFT_TO_LEFT", 0);
         LEFT_TO_LEFT = var5;
         Constraint var8 = new Constraint("LEFT_TO_RIGHT", 1);
         LEFT_TO_RIGHT = var8;
         Constraint var9 = new Constraint("RIGHT_TO_LEFT", 2);
         RIGHT_TO_LEFT = var9;
         Constraint var12 = new Constraint("RIGHT_TO_RIGHT", 3);
         RIGHT_TO_RIGHT = var12;
         Constraint var7 = new Constraint("START_TO_START", 4);
         START_TO_START = var7;
         Constraint var4 = new Constraint("START_TO_END", 5);
         START_TO_END = var4;
         Constraint var0 = new Constraint("END_TO_START", 6);
         END_TO_START = var0;
         Constraint var10 = new Constraint("END_TO_END", 7);
         END_TO_END = var10;
         Constraint var13 = new Constraint("TOP_TO_TOP", 8);
         TOP_TO_TOP = var13;
         Constraint var11 = new Constraint("TOP_TO_BOTTOM", 9);
         TOP_TO_BOTTOM = var11;
         Constraint var6 = new Constraint("BOTTOM_TO_TOP", 10);
         BOTTOM_TO_TOP = var6;
         Constraint var1 = new Constraint("BOTTOM_TO_BOTTOM", 11);
         BOTTOM_TO_BOTTOM = var1;
         Constraint var14 = new Constraint("BASELINE_TO_BASELINE", 12);
         BASELINE_TO_BASELINE = var14;
         Constraint var2 = new Constraint("CENTER_HORIZONTALLY", 13);
         CENTER_HORIZONTALLY = var2;
         Constraint var3 = new Constraint("CENTER_VERTICALLY", 14);
         CENTER_VERTICALLY = var3;
         $VALUES = new Constraint[]{var5, var8, var9, var12, var7, var4, var0, var10, var13, var11, var6, var1, var14, var2, var3};
      }
   }

   public static enum Direction {
      private static final Direction[] $VALUES;
      BOTTOM,
      END,
      LEFT,
      RIGHT,
      START,
      TOP;

      static {
         Direction var0 = new Direction("LEFT", 0);
         LEFT = var0;
         Direction var4 = new Direction("RIGHT", 1);
         RIGHT = var4;
         Direction var5 = new Direction("START", 2);
         START = var5;
         Direction var1 = new Direction("END", 3);
         END = var1;
         Direction var3 = new Direction("TOP", 4);
         TOP = var3;
         Direction var2 = new Direction("BOTTOM", 5);
         BOTTOM = var2;
         $VALUES = new Direction[]{var0, var4, var5, var1, var3, var2};
      }
   }

   public static enum Helper {
      private static final Helper[] $VALUES;
      ALIGN_HORIZONTALLY,
      ALIGN_VERTICALLY,
      BARRIER,
      FLOW,
      HORIZONTAL_CHAIN,
      LAYER,
      VERTICAL_CHAIN;

      static {
         Helper var3 = new Helper("HORIZONTAL_CHAIN", 0);
         HORIZONTAL_CHAIN = var3;
         Helper var2 = new Helper("VERTICAL_CHAIN", 1);
         VERTICAL_CHAIN = var2;
         Helper var4 = new Helper("ALIGN_HORIZONTALLY", 2);
         ALIGN_HORIZONTALLY = var4;
         Helper var0 = new Helper("ALIGN_VERTICALLY", 3);
         ALIGN_VERTICALLY = var0;
         Helper var6 = new Helper("BARRIER", 4);
         BARRIER = var6;
         Helper var5 = new Helper("LAYER", 5);
         LAYER = var5;
         Helper var1 = new Helper("FLOW", 6);
         FLOW = var1;
         $VALUES = new Helper[]{var3, var2, var4, var0, var6, var5, var1};
      }
   }
}
