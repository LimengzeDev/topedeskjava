package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.Grouping;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintAnchor {
   private static final boolean ALLOW_BINARY = false;
   private static final int UNSET_GONE_MARGIN = -1;
   private HashSet<ConstraintAnchor> mDependents = null;
   private int mFinalValue;
   int mGoneMargin = -1;
   private boolean mHasFinalValue;
   public int mMargin = 0;
   public final ConstraintWidget mOwner;
   SolverVariable mSolverVariable;
   public ConstraintAnchor mTarget;
   public final Type mType;

   public ConstraintAnchor(ConstraintWidget var1, Type var2) {
      this.mOwner = var1;
      this.mType = var2;
   }

   private boolean isConnectionToMe(ConstraintWidget var1, HashSet<ConstraintWidget> var2) {
      if (var2.contains(var1)) {
         return false;
      } else {
         var2.add(var1);
         if (var1 == this.getOwner()) {
            return true;
         } else {
            ArrayList var6 = var1.getAnchors();
            int var4 = var6.size();

            for(int var3 = 0; var3 < var4; ++var3) {
               ConstraintAnchor var5 = (ConstraintAnchor)var6.get(var3);
               if (var5.isSimilarDimensionConnection(this) && var5.isConnected() && this.isConnectionToMe(var5.getTarget().getOwner(), var2)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public boolean connect(ConstraintAnchor var1, int var2) {
      return this.connect(var1, var2, -1, false);
   }

   public boolean connect(ConstraintAnchor var1, int var2, int var3, boolean var4) {
      if (var1 == null) {
         this.reset();
         return true;
      } else if (!var4 && !this.isValidConnection(var1)) {
         return false;
      } else {
         this.mTarget = var1;
         if (var1.mDependents == null) {
            var1.mDependents = new HashSet();
         }

         HashSet var5 = this.mTarget.mDependents;
         if (var5 != null) {
            var5.add(this);
         }

         if (var2 > 0) {
            this.mMargin = var2;
         } else {
            this.mMargin = 0;
         }

         this.mGoneMargin = var3;
         return true;
      }
   }

   public void copyFrom(ConstraintAnchor var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      ConstraintAnchor var3 = this.mTarget;
      if (var3 != null) {
         HashSet var5 = var3.mDependents;
         if (var5 != null) {
            var5.remove(this);
         }
      }

      var3 = var1.mTarget;
      if (var3 != null) {
         Type var6 = var3.getType();
         this.mTarget = ((ConstraintWidget)var2.get(var1.mTarget.mOwner)).getAnchor(var6);
      } else {
         this.mTarget = null;
      }

      ConstraintAnchor var4 = this.mTarget;
      if (var4 != null) {
         if (var4.mDependents == null) {
            var4.mDependents = new HashSet();
         }

         this.mTarget.mDependents.add(this);
      }

      this.mMargin = var1.mMargin;
      this.mGoneMargin = var1.mGoneMargin;
   }

   public void findDependents(int var1, ArrayList<WidgetGroup> var2, WidgetGroup var3) {
      HashSet var4 = this.mDependents;
      if (var4 != null) {
         Iterator var5 = var4.iterator();

         while(var5.hasNext()) {
            Grouping.findDependents(((ConstraintAnchor)var5.next()).mOwner, var1, var2, var3);
         }
      }

   }

   public HashSet<ConstraintAnchor> getDependents() {
      return this.mDependents;
   }

   public int getFinalValue() {
      return !this.mHasFinalValue ? 0 : this.mFinalValue;
   }

   public int getMargin() {
      if (this.mOwner.getVisibility() == 8) {
         return 0;
      } else {
         if (this.mGoneMargin > -1) {
            ConstraintAnchor var1 = this.mTarget;
            if (var1 != null && var1.mOwner.getVisibility() == 8) {
               return this.mGoneMargin;
            }
         }

         return this.mMargin;
      }
   }

   public final ConstraintAnchor getOpposite() {
      switch (null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
         case 1:
         case 6:
         case 7:
         case 8:
         case 9:
            return null;
         case 2:
            return this.mOwner.mRight;
         case 3:
            return this.mOwner.mLeft;
         case 4:
            return this.mOwner.mBottom;
         case 5:
            return this.mOwner.mTop;
         default:
            throw new AssertionError(this.mType.name());
      }
   }

   public ConstraintWidget getOwner() {
      return this.mOwner;
   }

   public SolverVariable getSolverVariable() {
      return this.mSolverVariable;
   }

   public ConstraintAnchor getTarget() {
      return this.mTarget;
   }

   public Type getType() {
      return this.mType;
   }

   public boolean hasCenteredDependents() {
      HashSet var1 = this.mDependents;
      if (var1 == null) {
         return false;
      } else {
         Iterator var2 = var1.iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!((ConstraintAnchor)var2.next()).getOpposite().isConnected());

         return true;
      }
   }

   public boolean hasDependents() {
      HashSet var2 = this.mDependents;
      boolean var1 = false;
      if (var2 == null) {
         return false;
      } else {
         if (var2.size() > 0) {
            var1 = true;
         }

         return var1;
      }
   }

   public boolean hasFinalValue() {
      return this.mHasFinalValue;
   }

   public boolean isConnected() {
      boolean var1;
      if (this.mTarget != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isConnectionAllowed(ConstraintWidget var1) {
      if (this.isConnectionToMe(var1, new HashSet())) {
         return false;
      } else {
         ConstraintWidget var2 = this.getOwner().getParent();
         if (var2 == var1) {
            return true;
         } else {
            return var1.getParent() == var2;
         }
      }
   }

   public boolean isConnectionAllowed(ConstraintWidget var1, ConstraintAnchor var2) {
      return this.isConnectionAllowed(var1);
   }

   public boolean isSideAnchor() {
      switch (null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
         case 1:
         case 6:
         case 7:
         case 8:
         case 9:
            return false;
         case 2:
         case 3:
         case 4:
         case 5:
            return true;
         default:
            throw new AssertionError(this.mType.name());
      }
   }

   public boolean isSimilarDimensionConnection(ConstraintAnchor var1) {
      Type var5 = var1.getType();
      Type var6 = this.mType;
      boolean var3 = true;
      boolean var2 = true;
      boolean var4 = true;
      if (var5 == var6) {
         return true;
      } else {
         switch (null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
            case 1:
               if (var5 == ConstraintAnchor.Type.BASELINE) {
                  var2 = false;
               }

               return var2;
            case 2:
            case 3:
            case 7:
               var2 = var3;
               if (var5 != ConstraintAnchor.Type.LEFT) {
                  var2 = var3;
                  if (var5 != ConstraintAnchor.Type.RIGHT) {
                     if (var5 == ConstraintAnchor.Type.CENTER_X) {
                        var2 = var3;
                     } else {
                        var2 = false;
                     }
                  }
               }

               return var2;
            case 4:
            case 5:
            case 6:
            case 8:
               var2 = var4;
               if (var5 != ConstraintAnchor.Type.TOP) {
                  var2 = var4;
                  if (var5 != ConstraintAnchor.Type.BOTTOM) {
                     var2 = var4;
                     if (var5 != ConstraintAnchor.Type.CENTER_Y) {
                        if (var5 == ConstraintAnchor.Type.BASELINE) {
                           var2 = var4;
                        } else {
                           var2 = false;
                        }
                     }
                  }
               }

               return var2;
            case 9:
               return false;
            default:
               throw new AssertionError(this.mType.name());
         }
      }
   }

   public boolean isValidConnection(ConstraintAnchor var1) {
      boolean var4 = false;
      boolean var3 = false;
      boolean var5 = false;
      if (var1 == null) {
         return false;
      } else {
         Type var6 = var1.getType();
         Type var7 = this.mType;
         if (var6 == var7) {
            return var7 != ConstraintAnchor.Type.BASELINE || var1.getOwner().hasBaseline() && this.getOwner().hasBaseline();
         } else {
            boolean var2;
            switch (null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
               case 1:
                  var2 = var3;
                  if (var6 != ConstraintAnchor.Type.BASELINE) {
                     var2 = var3;
                     if (var6 != ConstraintAnchor.Type.CENTER_X) {
                        var2 = var3;
                        if (var6 != ConstraintAnchor.Type.CENTER_Y) {
                           var2 = true;
                        }
                     }
                  }

                  return var2;
               case 2:
               case 3:
                  if (var6 != ConstraintAnchor.Type.LEFT && var6 != ConstraintAnchor.Type.RIGHT) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  var3 = var2;
                  if (var1.getOwner() instanceof Guideline) {
                     label76: {
                        if (!var2) {
                           var2 = var4;
                           if (var6 != ConstraintAnchor.Type.CENTER_X) {
                              break label76;
                           }
                        }

                        var2 = true;
                     }

                     var3 = var2;
                  }

                  return var3;
               case 4:
               case 5:
                  if (var6 != ConstraintAnchor.Type.TOP && var6 != ConstraintAnchor.Type.BOTTOM) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  var3 = var2;
                  if (var1.getOwner() instanceof Guideline) {
                     label60: {
                        if (!var2) {
                           var2 = var5;
                           if (var6 != ConstraintAnchor.Type.CENTER_Y) {
                              break label60;
                           }
                        }

                        var2 = true;
                     }

                     var3 = var2;
                  }

                  return var3;
               case 6:
               case 7:
               case 8:
               case 9:
                  return false;
               default:
                  throw new AssertionError(this.mType.name());
            }
         }
      }
   }

   public boolean isVerticalAnchor() {
      switch (null.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
         case 1:
         case 2:
         case 3:
         case 7:
            return false;
         case 4:
         case 5:
         case 6:
         case 8:
         case 9:
            return true;
         default:
            throw new AssertionError(this.mType.name());
      }
   }

   public void reset() {
      ConstraintAnchor var1 = this.mTarget;
      if (var1 != null) {
         HashSet var2 = var1.mDependents;
         if (var2 != null) {
            var2.remove(this);
            if (this.mTarget.mDependents.size() == 0) {
               this.mTarget.mDependents = null;
            }
         }
      }

      this.mDependents = null;
      this.mTarget = null;
      this.mMargin = 0;
      this.mGoneMargin = -1;
      this.mHasFinalValue = false;
      this.mFinalValue = 0;
   }

   public void resetFinalResolution() {
      this.mHasFinalValue = false;
      this.mFinalValue = 0;
   }

   public void resetSolverVariable(Cache var1) {
      SolverVariable var2 = this.mSolverVariable;
      if (var2 == null) {
         this.mSolverVariable = new SolverVariable(SolverVariable.Type.UNRESTRICTED, (String)null);
      } else {
         var2.reset();
      }

   }

   public void setFinalValue(int var1) {
      this.mFinalValue = var1;
      this.mHasFinalValue = true;
   }

   public void setGoneMargin(int var1) {
      if (this.isConnected()) {
         this.mGoneMargin = var1;
      }

   }

   public void setMargin(int var1) {
      if (this.isConnected()) {
         this.mMargin = var1;
      }

   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.mOwner.getDebugName());
      var1.append(":");
      var1.append(this.mType.toString());
      return var1.toString();
   }

   public static enum Type {
      private static final Type[] $VALUES;
      BASELINE,
      BOTTOM,
      CENTER,
      CENTER_X,
      CENTER_Y,
      LEFT,
      NONE,
      RIGHT,
      TOP;

      static {
         Type var6 = new Type("NONE", 0);
         NONE = var6;
         Type var7 = new Type("LEFT", 1);
         LEFT = var7;
         Type var4 = new Type("TOP", 2);
         TOP = var4;
         Type var8 = new Type("RIGHT", 3);
         RIGHT = var8;
         Type var1 = new Type("BOTTOM", 4);
         BOTTOM = var1;
         Type var5 = new Type("BASELINE", 5);
         BASELINE = var5;
         Type var0 = new Type("CENTER", 6);
         CENTER = var0;
         Type var2 = new Type("CENTER_X", 7);
         CENTER_X = var2;
         Type var3 = new Type("CENTER_Y", 8);
         CENTER_Y = var3;
         $VALUES = new Type[]{var6, var7, var4, var8, var1, var5, var0, var2, var3};
      }
   }
}
