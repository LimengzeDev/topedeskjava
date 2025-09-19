package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Flow;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.HelperWidget;
import java.util.ArrayList;
import java.util.Iterator;

public class Grouping {
   private static final boolean DEBUG = false;
   private static final boolean DEBUG_GROUPING = false;

   public static WidgetGroup findDependents(ConstraintWidget var0, int var1, ArrayList<WidgetGroup> var2, WidgetGroup var3) {
      int var4;
      if (var1 == 0) {
         var4 = var0.horizontalGroup;
      } else {
         var4 = var0.verticalGroup;
      }

      byte var6 = 0;
      int var5;
      WidgetGroup var7;
      if (var4 != -1 && (var3 == null || var4 != var3.id)) {
         var5 = 0;

         while(true) {
            var7 = var3;
            if (var5 >= var2.size()) {
               break;
            }

            var7 = (WidgetGroup)var2.get(var5);
            if (var7.getId() == var4) {
               if (var3 != null) {
                  var3.moveTo(var1, var7);
                  var2.remove(var3);
               }
               break;
            }

            ++var5;
         }
      } else {
         var7 = var3;
         if (var4 != -1) {
            return var3;
         }
      }

      var3 = var7;
      if (var7 == null) {
         var3 = var7;
         if (var0 instanceof HelperWidget) {
            var5 = ((HelperWidget)var0).findGroupInDependents(var1);
            var3 = var7;
            if (var5 != -1) {
               var4 = 0;

               while(true) {
                  var3 = var7;
                  if (var4 >= var2.size()) {
                     break;
                  }

                  var3 = (WidgetGroup)var2.get(var4);
                  if (var3.getId() == var5) {
                     break;
                  }

                  ++var4;
               }
            }
         }

         var7 = var3;
         if (var3 == null) {
            var7 = new WidgetGroup(var1);
         }

         var2.add(var7);
         var3 = var7;
      }

      if (var3.add(var0)) {
         if (var0 instanceof Guideline) {
            Guideline var8 = (Guideline)var0;
            ConstraintAnchor var10 = var8.getAnchor();
            byte var9 = var6;
            if (var8.getOrientation() == 0) {
               var9 = 1;
            }

            var10.findDependents(var9, var2, var3);
         }

         if (var1 == 0) {
            var0.horizontalGroup = var3.getId();
            var0.mLeft.findDependents(var1, var2, var3);
            var0.mRight.findDependents(var1, var2, var3);
         } else {
            var0.verticalGroup = var3.getId();
            var0.mTop.findDependents(var1, var2, var3);
            var0.mBaseline.findDependents(var1, var2, var3);
            var0.mBottom.findDependents(var1, var2, var3);
         }

         var0.mCenter.findDependents(var1, var2, var3);
      }

      return var3;
   }

   private static WidgetGroup findGroup(ArrayList<WidgetGroup> var0, int var1) {
      int var3 = var0.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         WidgetGroup var4 = (WidgetGroup)var0.get(var2);
         if (var1 == var4.id) {
            return var4;
         }
      }

      return null;
   }

   public static boolean simpleSolvingPass(ConstraintWidgetContainer var0, BasicMeasure.Measurer var1) {
      ArrayList var16 = var0.getChildren();
      int var3 = var16.size();

      int var2;
      ConstraintWidget var5;
      for(var2 = 0; var2 < var3; ++var2) {
         var5 = (ConstraintWidget)var16.get(var2);
         if (!validInGroup(var0.getHorizontalDimensionBehaviour(), var0.getVerticalDimensionBehaviour(), var5.getHorizontalDimensionBehaviour(), var5.getVerticalDimensionBehaviour())) {
            return false;
         }

         if (var5 instanceof Flow) {
            return false;
         }
      }

      if (var0.mMetrics != null) {
         Metrics var22 = var0.mMetrics;
         ++var22.grouping;
      }

      var2 = 0;
      ArrayList var11 = null;
      ArrayList var23 = null;
      ArrayList var7 = null;
      ArrayList var6 = null;
      ArrayList var9 = null;

      boolean var4;
      ArrayList var8;
      ArrayList var10;
      ArrayList var15;
      for(var8 = null; var2 < var3; var8 = var15) {
         ConstraintWidget var17 = (ConstraintWidget)var16.get(var2);
         if (!validInGroup(var0.getHorizontalDimensionBehaviour(), var0.getVerticalDimensionBehaviour(), var17.getHorizontalDimensionBehaviour(), var17.getVerticalDimensionBehaviour())) {
            ConstraintWidgetContainer.measure(var17, var1, var0.mMeasure, BasicMeasure.Measure.SELF_DIMENSIONS);
         }

         var4 = var17 instanceof Guideline;
         ArrayList var13 = var11;
         ArrayList var12 = var7;
         if (var4) {
            Guideline var14 = (Guideline)var17;
            var10 = var7;
            if (var14.getOrientation() == 0) {
               var10 = var7;
               if (var7 == null) {
                  var10 = new ArrayList();
               }

               var10.add(var14);
            }

            var13 = var11;
            var12 = var10;
            if (var14.getOrientation() == 1) {
               var7 = var11;
               if (var11 == null) {
                  var7 = new ArrayList();
               }

               var7.add(var14);
               var12 = var10;
               var13 = var7;
            }
         }

         var7 = var23;
         var10 = var6;
         if (var17 instanceof HelperWidget) {
            if (var17 instanceof Barrier) {
               Barrier var32 = (Barrier)var17;
               var11 = var23;
               if (var32.getOrientation() == 0) {
                  var11 = var23;
                  if (var23 == null) {
                     var11 = new ArrayList();
                  }

                  var11.add(var32);
               }

               var7 = var11;
               var10 = var6;
               if (var32.getOrientation() == 1) {
                  var10 = var6;
                  if (var6 == null) {
                     var10 = new ArrayList();
                  }

                  var10.add(var32);
                  var7 = var11;
               }
            } else {
               HelperWidget var30 = (HelperWidget)var17;
               var7 = var23;
               if (var23 == null) {
                  var7 = new ArrayList();
               }

               var7.add(var30);
               var10 = var6;
               if (var6 == null) {
                  var10 = new ArrayList();
               }

               var10.add(var30);
            }
         }

         ArrayList var33 = var9;
         if (var17.mLeft.mTarget == null) {
            var33 = var9;
            if (var17.mRight.mTarget == null) {
               var33 = var9;
               if (!var4) {
                  var33 = var9;
                  if (!(var17 instanceof Barrier)) {
                     var23 = var9;
                     if (var9 == null) {
                        var23 = new ArrayList();
                     }

                     var23.add(var17);
                     var33 = var23;
                  }
               }
            }
         }

         var15 = var8;
         if (var17.mTop.mTarget == null) {
            var15 = var8;
            if (var17.mBottom.mTarget == null) {
               var15 = var8;
               if (var17.mBaseline.mTarget == null) {
                  var15 = var8;
                  if (!var4) {
                     var15 = var8;
                     if (!(var17 instanceof Barrier)) {
                        var23 = var8;
                        if (var8 == null) {
                           var23 = new ArrayList();
                        }

                        var23.add(var17);
                        var15 = var23;
                     }
                  }
               }
            }
         }

         ++var2;
         var11 = var13;
         var23 = var7;
         var7 = var12;
         var6 = var10;
         var9 = var33;
      }

      var10 = new ArrayList();
      Iterator var19;
      if (var11 != null) {
         var19 = var11.iterator();

         while(var19.hasNext()) {
            findDependents((Guideline)var19.next(), 0, var10, (WidgetGroup)null);
         }
      }

      HelperWidget var20;
      WidgetGroup var27;
      if (var23 != null) {
         Iterator var31 = var23.iterator();

         while(var31.hasNext()) {
            var20 = (HelperWidget)var31.next();
            var27 = findDependents(var20, 0, var10, (WidgetGroup)null);
            var20.addDependents(var10, 0, var27);
            var27.cleanup(var10);
         }
      }

      ConstraintAnchor var21 = var0.getAnchor(ConstraintAnchor.Type.LEFT);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 0, var10, (WidgetGroup)null);
         }
      }

      var21 = var0.getAnchor(ConstraintAnchor.Type.RIGHT);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 0, var10, (WidgetGroup)null);
         }
      }

      var21 = var0.getAnchor(ConstraintAnchor.Type.CENTER);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 0, var10, (WidgetGroup)null);
         }
      }

      if (var9 != null) {
         var19 = var9.iterator();

         while(var19.hasNext()) {
            findDependents((ConstraintWidget)var19.next(), 0, var10, (WidgetGroup)null);
         }
      }

      if (var7 != null) {
         var19 = var7.iterator();

         while(var19.hasNext()) {
            findDependents((Guideline)var19.next(), 1, var10, (WidgetGroup)null);
         }
      }

      WidgetGroup var24;
      if (var6 != null) {
         Iterator var28 = var6.iterator();

         while(var28.hasNext()) {
            var20 = (HelperWidget)var28.next();
            var24 = findDependents(var20, 1, var10, (WidgetGroup)null);
            var20.addDependents(var10, 1, var24);
            var24.cleanup(var10);
         }
      }

      var21 = var0.getAnchor(ConstraintAnchor.Type.TOP);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 1, var10, (WidgetGroup)null);
         }
      }

      var21 = var0.getAnchor(ConstraintAnchor.Type.BASELINE);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 1, var10, (WidgetGroup)null);
         }
      }

      var21 = var0.getAnchor(ConstraintAnchor.Type.BOTTOM);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 1, var10, (WidgetGroup)null);
         }
      }

      var21 = var0.getAnchor(ConstraintAnchor.Type.CENTER);
      if (var21.getDependents() != null) {
         var19 = var21.getDependents().iterator();

         while(var19.hasNext()) {
            findDependents(((ConstraintAnchor)var19.next()).mOwner, 1, var10, (WidgetGroup)null);
         }
      }

      if (var8 != null) {
         var19 = var8.iterator();

         while(var19.hasNext()) {
            findDependents((ConstraintWidget)var19.next(), 1, var10, (WidgetGroup)null);
         }
      }

      WidgetGroup var26;
      for(var2 = 0; var2 < var3; ++var2) {
         var5 = (ConstraintWidget)var16.get(var2);
         if (var5.oppositeDimensionsTied()) {
            var26 = findGroup(var10, var5.horizontalGroup);
            var27 = findGroup(var10, var5.verticalGroup);
            if (var26 != null && var27 != null) {
               var26.moveTo(0, var27);
               var27.setOrientation(2);
               var10.remove(var26);
            }
         }
      }

      if (var10.size() <= 1) {
         return false;
      } else {
         label224: {
            if (var0.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               Iterator var25 = var10.iterator();
               var26 = null;
               var2 = 0;

               while(var25.hasNext()) {
                  var27 = (WidgetGroup)var25.next();
                  if (var27.getOrientation() != 1) {
                     var27.setAuthoritative(false);
                     var3 = var27.measureWrap(var0.getSystem(), 0);
                     if (var3 > var2) {
                        var26 = var27;
                        var2 = var3;
                     }
                  }
               }

               if (var26 != null) {
                  var0.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                  var0.setWidth(var2);
                  var26.setAuthoritative(true);
                  var27 = var26;
                  break label224;
               }
            }

            var27 = null;
         }

         WidgetGroup var18;
         label213: {
            if (var0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               Iterator var29 = var10.iterator();
               var26 = null;
               var2 = 0;

               while(var29.hasNext()) {
                  var24 = (WidgetGroup)var29.next();
                  if (var24.getOrientation() != 0) {
                     var24.setAuthoritative(false);
                     var3 = var24.measureWrap(var0.getSystem(), 1);
                     if (var3 > var2) {
                        var26 = var24;
                        var2 = var3;
                     }
                  }
               }

               if (var26 != null) {
                  var0.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
                  var0.setHeight(var2);
                  var26.setAuthoritative(true);
                  var18 = var26;
                  break label213;
               }
            }

            var18 = null;
         }

         if (var27 == null && var18 == null) {
            var4 = false;
         } else {
            var4 = true;
         }

         return var4;
      }
   }

   public static boolean validInGroup(ConstraintWidget.DimensionBehaviour var0, ConstraintWidget.DimensionBehaviour var1, ConstraintWidget.DimensionBehaviour var2, ConstraintWidget.DimensionBehaviour var3) {
      boolean var4;
      if (var2 == ConstraintWidget.DimensionBehaviour.FIXED || var2 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var2 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var0 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var5;
      if (var3 == ConstraintWidget.DimensionBehaviour.FIXED || var3 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var3 == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var1 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var4 || var5;
   }
}
