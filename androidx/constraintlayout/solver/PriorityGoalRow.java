package androidx.constraintlayout.solver;

import java.util.Arrays;
import java.util.Comparator;

public class PriorityGoalRow extends ArrayRow {
   private static final boolean DEBUG = false;
   static final int NOT_FOUND = -1;
   private static final float epsilon = 1.0E-4F;
   private int TABLE_SIZE = 128;
   GoalVariableAccessor accessor = new GoalVariableAccessor(this, this);
   private SolverVariable[] arrayGoals = new SolverVariable[128];
   Cache mCache;
   private int numGoals = 0;
   private SolverVariable[] sortArray = new SolverVariable[128];

   public PriorityGoalRow(Cache var1) {
      super(var1);
      this.mCache = var1;
   }

   private final void addToGoal(SolverVariable var1) {
      int var2 = this.numGoals;
      SolverVariable[] var5 = this.arrayGoals;
      if (var2 + 1 > var5.length) {
         var5 = (SolverVariable[])Arrays.copyOf(var5, var5.length * 2);
         this.arrayGoals = var5;
         this.sortArray = (SolverVariable[])Arrays.copyOf(var5, var5.length * 2);
      }

      var5 = this.arrayGoals;
      var2 = this.numGoals;
      var5[var2] = var1;
      ++var2;
      this.numGoals = var2;
      if (var2 > 1 && var5[var2 - 1].id > var1.id) {
         byte var3 = 0;
         var2 = 0;

         while(true) {
            int var4 = this.numGoals;
            if (var2 >= var4) {
               Arrays.sort(this.sortArray, 0, var4, new Comparator<SolverVariable>(this) {
                  final PriorityGoalRow this$0;

                  {
                     this.this$0 = var1;
                  }

                  public int compare(SolverVariable var1, SolverVariable var2) {
                     return var1.id - var2.id;
                  }
               });

               for(var2 = var3; var2 < this.numGoals; ++var2) {
                  this.arrayGoals[var2] = this.sortArray[var2];
               }
               break;
            }

            this.sortArray[var2] = this.arrayGoals[var2];
            ++var2;
         }
      }

      var1.inGoal = true;
      var1.addToRow(this);
   }

   private final void removeGoal(SolverVariable var1) {
      for(int var2 = 0; var2 < this.numGoals; ++var2) {
         if (this.arrayGoals[var2] == var1) {
            while(true) {
               int var3 = this.numGoals;
               if (var2 >= var3 - 1) {
                  this.numGoals = var3 - 1;
                  var1.inGoal = false;
                  return;
               }

               SolverVariable[] var4 = this.arrayGoals;
               var3 = var2 + 1;
               var4[var2] = var4[var3];
               var2 = var3;
            }
         }
      }

   }

   public void addError(SolverVariable var1) {
      this.accessor.init(var1);
      this.accessor.reset();
      var1.goalStrengthVector[var1.strength] = 1.0F;
      this.addToGoal(var1);
   }

   public void clear() {
      this.numGoals = 0;
      this.constantValue = 0.0F;
   }

   public SolverVariable getPivotCandidate(LinearSystem var1, boolean[] var2) {
      int var3 = 0;

      int var4;
      int var5;
      for(var4 = -1; var3 < this.numGoals; var4 = var5) {
         SolverVariable var6 = this.arrayGoals[var3];
         if (var2[var6.id]) {
            var5 = var4;
         } else {
            label33: {
               this.accessor.init(var6);
               if (var4 == -1) {
                  var5 = var4;
                  if (!this.accessor.isNegative()) {
                     break label33;
                  }
               } else {
                  var5 = var4;
                  if (!this.accessor.isSmallerThan(this.arrayGoals[var4])) {
                     break label33;
                  }
               }

               var5 = var3;
            }
         }

         ++var3;
      }

      if (var4 == -1) {
         return null;
      } else {
         return this.arrayGoals[var4];
      }
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.numGoals == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("");
      var2.append(" goal -> (");
      var2.append(this.constantValue);
      var2.append(") : ");
      String var4 = var2.toString();

      for(int var1 = 0; var1 < this.numGoals; ++var1) {
         SolverVariable var3 = this.arrayGoals[var1];
         this.accessor.init(var3);
         StringBuilder var5 = new StringBuilder();
         var5.append(var4);
         var5.append(this.accessor);
         var5.append(" ");
         var4 = var5.toString();
      }

      return var4;
   }

   public void updateFromRow(LinearSystem var1, ArrayRow var2, boolean var3) {
      SolverVariable var8 = var2.variable;
      if (var8 != null) {
         ArrayRow.ArrayRowVariables var9 = var2.variables;
         int var6 = var9.getCurrentSize();

         for(int var5 = 0; var5 < var6; ++var5) {
            SolverVariable var7 = var9.getVariable(var5);
            float var4 = var9.getVariableValue(var5);
            this.accessor.init(var7);
            if (this.accessor.addToGoal(var8, var4)) {
               this.addToGoal(var7);
            }

            this.constantValue += var2.constantValue * var4;
         }

         this.removeGoal(var8);
      }
   }

   class GoalVariableAccessor implements Comparable {
      PriorityGoalRow row;
      final PriorityGoalRow this$0;
      SolverVariable variable;

      public GoalVariableAccessor(PriorityGoalRow var1, PriorityGoalRow var2) {
         this.this$0 = var1;
         this.row = var2;
      }

      public void add(SolverVariable var1) {
         for(int var2 = 0; var2 < 9; ++var2) {
            float[] var3 = this.variable.goalStrengthVector;
            var3[var2] += var1.goalStrengthVector[var2];
            if (Math.abs(this.variable.goalStrengthVector[var2]) < 1.0E-4F) {
               this.variable.goalStrengthVector[var2] = 0.0F;
            }
         }

      }

      public boolean addToGoal(SolverVariable var1, float var2) {
         boolean var7 = this.variable.inGoal;
         boolean var6 = true;
         int var5 = 0;
         if (var7) {
            for(var5 = 0; var5 < 9; ++var5) {
               float[] var8 = this.variable.goalStrengthVector;
               var8[var5] += var1.goalStrengthVector[var5] * var2;
               if (Math.abs(this.variable.goalStrengthVector[var5]) < 1.0E-4F) {
                  this.variable.goalStrengthVector[var5] = 0.0F;
               } else {
                  var6 = false;
               }
            }

            if (var6) {
               this.this$0.removeGoal(this.variable);
            }

            return false;
         } else {
            for(; var5 < 9; ++var5) {
               float var3 = var1.goalStrengthVector[var5];
               if (var3 != 0.0F) {
                  float var4 = var3 * var2;
                  var3 = var4;
                  if (Math.abs(var4) < 1.0E-4F) {
                     var3 = 0.0F;
                  }

                  this.variable.goalStrengthVector[var5] = var3;
               } else {
                  this.variable.goalStrengthVector[var5] = 0.0F;
               }
            }

            return true;
         }
      }

      public int compareTo(Object var1) {
         SolverVariable var2 = (SolverVariable)var1;
         return this.variable.id - var2.id;
      }

      public void init(SolverVariable var1) {
         this.variable = var1;
      }

      public final boolean isNegative() {
         for(int var2 = 8; var2 >= 0; --var2) {
            float var1 = this.variable.goalStrengthVector[var2];
            if (var1 > 0.0F) {
               return false;
            }

            if (var1 < 0.0F) {
               return true;
            }
         }

         return false;
      }

      public final boolean isNull() {
         for(int var1 = 0; var1 < 9; ++var1) {
            if (this.variable.goalStrengthVector[var1] != 0.0F) {
               return false;
            }
         }

         return true;
      }

      public final boolean isSmallerThan(SolverVariable var1) {
         for(int var4 = 8; var4 >= 0; --var4) {
            float var3 = var1.goalStrengthVector[var4];
            float var2 = this.variable.goalStrengthVector[var4];
            if (var2 != var3) {
               if (var2 < var3) {
                  return true;
               }
               break;
            }
         }

         return false;
      }

      public void reset() {
         Arrays.fill(this.variable.goalStrengthVector, 0.0F);
      }

      public String toString() {
         SolverVariable var4 = this.variable;
         String var2 = "[ ";
         String var3 = var2;
         if (var4 != null) {
            int var1 = 0;

            while(true) {
               var3 = var2;
               if (var1 >= 9) {
                  break;
               }

               StringBuilder var6 = new StringBuilder();
               var6.append(var2);
               var6.append(this.variable.goalStrengthVector[var1]);
               var6.append(" ");
               var2 = var6.toString();
               ++var1;
            }
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append("] ");
         var5.append(this.variable);
         return var5.toString();
      }
   }
}
