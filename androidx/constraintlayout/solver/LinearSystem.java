package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

public class LinearSystem {
   public static long ARRAY_ROW_CREATION;
   public static final boolean DEBUG = false;
   private static final boolean DEBUG_CONSTRAINTS = false;
   public static final boolean FULL_DEBUG = false;
   public static final boolean MEASURE = false;
   public static long OPTIMIZED_ARRAY_ROW_CREATION;
   public static boolean OPTIMIZED_ENGINE;
   private static int POOL_SIZE;
   public static boolean SIMPLIFY_SYNONYMS;
   public static boolean SKIP_COLUMNS;
   public static boolean USE_BASIC_SYNONYMS;
   public static boolean USE_DEPENDENCY_ORDERING;
   public static boolean USE_SYNONYMS;
   public static Metrics sMetrics;
   private int TABLE_SIZE = 32;
   public boolean graphOptimizer = false;
   public boolean hasSimpleDefinition = false;
   private boolean[] mAlreadyTestedCandidates = new boolean[32];
   final Cache mCache;
   private Row mGoal;
   private int mMaxColumns = 32;
   private int mMaxRows = 32;
   int mNumColumns = 1;
   int mNumRows = 0;
   private SolverVariable[] mPoolVariables;
   private int mPoolVariablesCount;
   ArrayRow[] mRows = null;
   private Row mTempGoal;
   private HashMap<String, SolverVariable> mVariables = null;
   int mVariablesID = 0;
   public boolean newgraphOptimizer = false;

   public LinearSystem() {
      this.mPoolVariables = new SolverVariable[POOL_SIZE];
      this.mPoolVariablesCount = 0;
      this.mRows = new ArrayRow[32];
      this.releaseRows();
      Cache var1 = new Cache();
      this.mCache = var1;
      this.mGoal = new PriorityGoalRow(var1);
      if (OPTIMIZED_ENGINE) {
         this.mTempGoal = new ValuesRow(this, var1);
      } else {
         this.mTempGoal = new ArrayRow(var1);
      }

   }

   private SolverVariable acquireSolverVariable(SolverVariable.Type var1, String var2) {
      SolverVariable var5 = (SolverVariable)this.mCache.solverVariablePool.acquire();
      SolverVariable var6;
      if (var5 == null) {
         var5 = new SolverVariable(var1, var2);
         var5.setType(var1, var2);
         var6 = var5;
      } else {
         var5.reset();
         var5.setType(var1, var2);
         var6 = var5;
      }

      int var4 = this.mPoolVariablesCount;
      int var3 = POOL_SIZE;
      if (var4 >= var3) {
         var3 *= 2;
         POOL_SIZE = var3;
         this.mPoolVariables = (SolverVariable[])Arrays.copyOf(this.mPoolVariables, var3);
      }

      SolverVariable[] var7 = this.mPoolVariables;
      var3 = this.mPoolVariablesCount++;
      var7[var3] = var6;
      return var6;
   }

   private void addError(ArrayRow var1) {
      var1.addError(this, 0);
   }

   private final void addRow(ArrayRow var1) {
      if (SIMPLIFY_SYNONYMS && var1.isSimpleDefinition) {
         var1.variable.setFinalValue(this, var1.constantValue);
      } else {
         this.mRows[this.mNumRows] = var1;
         var1.variable.definitionId = this.mNumRows++;
         var1.variable.updateReferencesWithNewDefinition(this, var1);
      }

      if (SIMPLIFY_SYNONYMS && this.hasSimpleDefinition) {
         int var3;
         for(int var2 = 0; var2 < this.mNumRows; var2 = var3 + 1) {
            if (this.mRows[var2] == null) {
               System.out.println("WTF");
            }

            ArrayRow[] var6 = this.mRows;
            var3 = var2;
            if (var6[var2] != null) {
               var3 = var2;
               if (var6[var2].isSimpleDefinition) {
                  var1 = this.mRows[var2];
                  var1.variable.setFinalValue(this, var1.constantValue);
                  if (OPTIMIZED_ENGINE) {
                     this.mCache.optimizedArrayRowPool.release(var1);
                  } else {
                     this.mCache.arrayRowPool.release(var1);
                  }

                  this.mRows[var2] = null;
                  var3 = var2 + 1;
                  int var4 = var3;

                  while(true) {
                     int var5 = this.mNumRows;
                     if (var3 >= var5) {
                        if (var4 < var5) {
                           this.mRows[var4] = null;
                        }

                        this.mNumRows = var5 - 1;
                        var3 = var2 - 1;
                        break;
                     }

                     var6 = this.mRows;
                     var4 = var3 - 1;
                     var6[var4] = var6[var3];
                     if (var6[var4].variable.definitionId == var3) {
                        this.mRows[var4].variable.definitionId = var4;
                     }

                     var4 = var3++;
                  }
               }
            }
         }

         this.hasSimpleDefinition = false;
      }

   }

   private void addSingleError(ArrayRow var1, int var2) {
      this.addSingleError(var1, var2, 0);
   }

   private void computeValues() {
      for(int var1 = 0; var1 < this.mNumRows; ++var1) {
         ArrayRow var2 = this.mRows[var1];
         var2.variable.computedValue = var2.constantValue;
      }

   }

   public static ArrayRow createRowDimensionPercent(LinearSystem var0, SolverVariable var1, SolverVariable var2, float var3) {
      return var0.createRow().createRowDimensionPercent(var1, var2, var3);
   }

   private SolverVariable createVariable(String var1, SolverVariable.Type var2) {
      Metrics var4 = sMetrics;
      if (var4 != null) {
         ++var4.variables;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var5 = this.acquireSolverVariable(var2, (String)null);
      var5.setName(var1);
      int var3 = this.mVariablesID + 1;
      this.mVariablesID = var3;
      ++this.mNumColumns;
      var5.id = var3;
      if (this.mVariables == null) {
         this.mVariables = new HashMap();
      }

      this.mVariables.put(var1, var5);
      this.mCache.mIndexedVariables[this.mVariablesID] = var5;
      return var5;
   }

   private void displayRows() {
      this.displaySolverVariables();
      String var2 = "";

      StringBuilder var3;
      for(int var1 = 0; var1 < this.mNumRows; ++var1) {
         var3 = new StringBuilder();
         var3.append(var2);
         var3.append(this.mRows[var1]);
         var2 = var3.toString();
         var3 = new StringBuilder();
         var3.append(var2);
         var3.append("\n");
         var2 = var3.toString();
      }

      var3 = new StringBuilder();
      var3.append(var2);
      var3.append(this.mGoal);
      var3.append("\n");
      var2 = var3.toString();
      System.out.println(var2);
   }

   private void displaySolverVariables() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Display Rows (");
      var1.append(this.mNumRows);
      var1.append("x");
      var1.append(this.mNumColumns);
      var1.append(")\n");
      String var2 = var1.toString();
      System.out.println(var2);
   }

   private int enforceBFS(Row var1) throws Exception {
      int var5 = 0;

      boolean var20;
      while(true) {
         if (var5 >= this.mNumRows) {
            var20 = false;
            break;
         }

         if (this.mRows[var5].variable.mType != SolverVariable.Type.UNRESTRICTED && this.mRows[var5].constantValue < 0.0F) {
            var20 = true;
            break;
         }

         ++var5;
      }

      if (var20) {
         boolean var9 = false;
         var5 = 0;

         while(!var9) {
            Metrics var18 = sMetrics;
            if (var18 != null) {
               ++var18.bfs;
            }

            int var15 = var5 + 1;
            float var2 = Float.MAX_VALUE;
            var5 = 0;
            int var7 = -1;
            int var8 = -1;

            int var12;
            for(int var6 = 0; var5 < this.mNumRows; var6 = var12) {
               ArrayRow var19 = this.mRows[var5];
               float var3;
               int var11;
               int var13;
               if (var19.variable.mType == SolverVariable.Type.UNRESTRICTED) {
                  var3 = var2;
                  var13 = var7;
                  var11 = var8;
                  var12 = var6;
               } else if (var19.isSimpleDefinition) {
                  var3 = var2;
                  var13 = var7;
                  var11 = var8;
                  var12 = var6;
               } else {
                  var3 = var2;
                  var13 = var7;
                  var11 = var8;
                  var12 = var6;
                  if (var19.constantValue < 0.0F) {
                     float var4;
                     int var10;
                     int var14;
                     SolverVariable var17;
                     if (SKIP_COLUMNS) {
                        int var16 = var19.variables.getCurrentSize();
                        var14 = 0;

                        while(true) {
                           var3 = var2;
                           var13 = var7;
                           var11 = var8;
                           var12 = var6;
                           if (var14 >= var16) {
                              break;
                           }

                           var17 = var19.variables.getVariable(var14);
                           var4 = var19.variables.get(var17);
                           if (var4 <= 0.0F) {
                              var3 = var2;
                              var13 = var7;
                              var12 = var8;
                              var11 = var6;
                           } else {
                              byte var21 = 0;
                              var10 = var7;
                              var7 = var21;

                              while(true) {
                                 var3 = var2;
                                 var13 = var10;
                                 var12 = var8;
                                 var11 = var6;
                                 if (var7 >= 9) {
                                    break;
                                 }

                                 label156: {
                                    var3 = var17.strengthVector[var7] / var4;
                                    if (!(var3 < var2) || var7 != var6) {
                                       var11 = var6;
                                       if (var7 <= var6) {
                                          break label156;
                                       }
                                    }

                                    var8 = var17.id;
                                    var11 = var7;
                                    var10 = var5;
                                    var2 = var3;
                                 }

                                 ++var7;
                                 var6 = var11;
                              }
                           }

                           ++var14;
                           var2 = var3;
                           var7 = var13;
                           var8 = var12;
                           var6 = var11;
                        }
                     } else {
                        var10 = 1;

                        while(true) {
                           var3 = var2;
                           var13 = var7;
                           var11 = var8;
                           var12 = var6;
                           if (var10 >= this.mNumColumns) {
                              break;
                           }

                           var17 = this.mCache.mIndexedVariables[var10];
                           var4 = var19.variables.get(var17);
                           if (var4 <= 0.0F) {
                              var3 = var2;
                              var14 = var7;
                              var12 = var8;
                              var13 = var6;
                           } else {
                              byte var22 = 0;
                              var11 = var6;
                              var6 = var22;

                              while(true) {
                                 var3 = var2;
                                 var14 = var7;
                                 var12 = var8;
                                 var13 = var11;
                                 if (var6 >= 9) {
                                    break;
                                 }

                                 label157: {
                                    var3 = var17.strengthVector[var6] / var4;
                                    if (!(var3 < var2) || var6 != var11) {
                                       var12 = var11;
                                       if (var6 <= var11) {
                                          break label157;
                                       }
                                    }

                                    var8 = var10;
                                    var12 = var6;
                                    var7 = var5;
                                    var2 = var3;
                                 }

                                 ++var6;
                                 var11 = var12;
                              }
                           }

                           ++var10;
                           var2 = var3;
                           var7 = var14;
                           var8 = var12;
                           var6 = var13;
                        }
                     }
                  }
               }

               ++var5;
               var2 = var3;
               var7 = var13;
               var8 = var11;
            }

            if (var7 != -1) {
               ArrayRow var23 = this.mRows[var7];
               var23.variable.definitionId = -1;
               var18 = sMetrics;
               if (var18 != null) {
                  ++var18.pivots;
               }

               var23.pivot(this.mCache.mIndexedVariables[var8]);
               var23.variable.definitionId = var7;
               var23.variable.updateReferencesWithNewDefinition(this, var23);
            } else {
               var9 = true;
            }

            var5 = var15;
            if (var15 > this.mNumColumns / 2) {
               var9 = true;
               var5 = var15;
            }
         }
      } else {
         var5 = 0;
      }

      return var5;
   }

   private String getDisplaySize(int var1) {
      int var2 = var1 * 4;
      int var3 = var2 / 1024;
      var1 = var3 / 1024;
      StringBuilder var4;
      if (var1 > 0) {
         var4 = new StringBuilder();
         var4.append("");
         var4.append(var1);
         var4.append(" Mb");
         return var4.toString();
      } else if (var3 > 0) {
         var4 = new StringBuilder();
         var4.append("");
         var4.append(var3);
         var4.append(" Kb");
         return var4.toString();
      } else {
         var4 = new StringBuilder();
         var4.append("");
         var4.append(var2);
         var4.append(" bytes");
         return var4.toString();
      }
   }

   private String getDisplayStrength(int var1) {
      if (var1 == 1) {
         return "LOW";
      } else if (var1 == 2) {
         return "MEDIUM";
      } else if (var1 == 3) {
         return "HIGH";
      } else if (var1 == 4) {
         return "HIGHEST";
      } else if (var1 == 5) {
         return "EQUALITY";
      } else if (var1 == 8) {
         return "FIXED";
      } else {
         return var1 == 6 ? "BARRIER" : "NONE";
      }
   }

   public static Metrics getMetrics() {
      return sMetrics;
   }

   private void increaseTableSize() {
      int var1 = this.TABLE_SIZE * 2;
      this.TABLE_SIZE = var1;
      this.mRows = (ArrayRow[])Arrays.copyOf(this.mRows, var1);
      Cache var2 = this.mCache;
      var2.mIndexedVariables = (SolverVariable[])Arrays.copyOf(var2.mIndexedVariables, this.TABLE_SIZE);
      var1 = this.TABLE_SIZE;
      this.mAlreadyTestedCandidates = new boolean[var1];
      this.mMaxColumns = var1;
      this.mMaxRows = var1;
      Metrics var3 = sMetrics;
      if (var3 != null) {
         ++var3.tableSizeIncrease;
         var3 = sMetrics;
         var3.maxTableSize = Math.max(var3.maxTableSize, (long)this.TABLE_SIZE);
         var3 = sMetrics;
         var3.lastTableSize = var3.maxTableSize;
      }

   }

   private final int optimize(Row var1, boolean var2) {
      Metrics var11 = sMetrics;
      if (var11 != null) {
         ++var11.optimize;
      }

      int var6;
      for(var6 = 0; var6 < this.mNumColumns; ++var6) {
         this.mAlreadyTestedCandidates[var6] = false;
      }

      boolean var7 = false;
      var6 = 0;

      while(true) {
         while(!var7) {
            var11 = sMetrics;
            if (var11 != null) {
               ++var11.iterations;
            }

            int var10 = var6 + 1;
            if (var10 >= this.mNumColumns * 2) {
               return var10;
            }

            if (var1.getKey() != null) {
               this.mAlreadyTestedCandidates[var1.getKey().id] = true;
            }

            SolverVariable var14 = var1.getPivotCandidate(this, this.mAlreadyTestedCandidates);
            if (var14 != null) {
               if (this.mAlreadyTestedCandidates[var14.id]) {
                  return var10;
               }

               this.mAlreadyTestedCandidates[var14.id] = true;
            }

            if (var14 != null) {
               float var3 = Float.MAX_VALUE;
               var6 = 0;

               int var8;
               int var9;
               for(var8 = -1; var6 < this.mNumRows; var8 = var9) {
                  ArrayRow var12 = this.mRows[var6];
                  float var4;
                  if (var12.variable.mType == SolverVariable.Type.UNRESTRICTED) {
                     var4 = var3;
                     var9 = var8;
                  } else if (var12.isSimpleDefinition) {
                     var4 = var3;
                     var9 = var8;
                  } else {
                     var4 = var3;
                     var9 = var8;
                     if (var12.hasVariable(var14)) {
                        float var5 = var12.variables.get(var14);
                        var4 = var3;
                        var9 = var8;
                        if (var5 < 0.0F) {
                           var5 = -var12.constantValue / var5;
                           var4 = var3;
                           var9 = var8;
                           if (var5 < var3) {
                              var9 = var6;
                              var4 = var5;
                           }
                        }
                     }
                  }

                  ++var6;
                  var3 = var4;
               }

               var6 = var10;
               if (var8 > -1) {
                  ArrayRow var13 = this.mRows[var8];
                  var13.variable.definitionId = -1;
                  Metrics var15 = sMetrics;
                  if (var15 != null) {
                     ++var15.pivots;
                  }

                  var13.pivot(var14);
                  var13.variable.definitionId = var8;
                  var13.variable.updateReferencesWithNewDefinition(this, var13);
                  var6 = var10;
               }
            } else {
               var7 = true;
               var6 = var10;
            }
         }

         return var6;
      }
   }

   private void releaseRows() {
      boolean var3 = OPTIMIZED_ENGINE;
      int var1 = 0;
      byte var2 = 0;
      ArrayRow var4;
      if (var3) {
         for(var1 = var2; var1 < this.mNumRows; ++var1) {
            var4 = this.mRows[var1];
            if (var4 != null) {
               this.mCache.optimizedArrayRowPool.release(var4);
            }

            this.mRows[var1] = null;
         }
      } else {
         while(var1 < this.mNumRows) {
            var4 = this.mRows[var1];
            if (var4 != null) {
               this.mCache.arrayRowPool.release(var4);
            }

            this.mRows[var1] = null;
            ++var1;
         }
      }

   }

   public void addCenterPoint(ConstraintWidget var1, ConstraintWidget var2, float var3, int var4) {
      SolverVariable var12 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.LEFT));
      SolverVariable var13 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.TOP));
      SolverVariable var11 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.RIGHT));
      SolverVariable var16 = this.createObjectVariable(var1.getAnchor(ConstraintAnchor.Type.BOTTOM));
      SolverVariable var14 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.LEFT));
      SolverVariable var15 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.TOP));
      SolverVariable var18 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.RIGHT));
      SolverVariable var19 = this.createObjectVariable(var2.getAnchor(ConstraintAnchor.Type.BOTTOM));
      ArrayRow var17 = this.createRow();
      double var9 = (double)var3;
      double var5 = Math.sin(var9);
      double var7 = (double)var4;
      var17.createRowWithAngle(var13, var16, var15, var19, (float)(var5 * var7));
      this.addConstraint(var17);
      ArrayRow var20 = this.createRow();
      var20.createRowWithAngle(var12, var11, var14, var18, (float)(Math.cos(var9) * var7));
      this.addConstraint(var20);
   }

   public void addCentering(SolverVariable var1, SolverVariable var2, int var3, float var4, SolverVariable var5, SolverVariable var6, int var7, int var8) {
      ArrayRow var9 = this.createRow();
      var9.createRowCentering(var1, var2, var3, var4, var5, var6, var7);
      if (var8 != 8) {
         var9.addError(this, var8);
      }

      this.addConstraint(var9);
   }

   public void addConstraint(ArrayRow var1) {
      if (var1 != null) {
         Metrics var4 = sMetrics;
         if (var4 != null) {
            ++var4.constraints;
            if (var1.isSimpleDefinition) {
               var4 = sMetrics;
               ++var4.simpleconstraints;
            }
         }

         int var2 = this.mNumRows;
         boolean var3 = true;
         if (var2 + 1 >= this.mMaxRows || this.mNumColumns + 1 >= this.mMaxColumns) {
            this.increaseTableSize();
         }

         boolean var6 = false;
         if (!var1.isSimpleDefinition) {
            var1.updateFromSystem(this);
            if (var1.isEmpty()) {
               return;
            }

            label54: {
               var1.ensurePositiveConstant();
               if (var1.chooseSubject(this)) {
                  SolverVariable var7 = this.createExtraVariable();
                  var1.variable = var7;
                  var2 = this.mNumRows;
                  this.addRow(var1);
                  if (this.mNumRows == var2 + 1) {
                     this.mTempGoal.initFromRow(var1);
                     this.optimize(this.mTempGoal, true);
                     var6 = var3;
                     if (var7.definitionId == -1) {
                        if (var1.variable == var7) {
                           SolverVariable var5 = var1.pickPivot(var7);
                           if (var5 != null) {
                              var4 = sMetrics;
                              if (var4 != null) {
                                 ++var4.pivots;
                              }

                              var1.pivot(var5);
                           }
                        }

                        if (!var1.isSimpleDefinition) {
                           var1.variable.updateReferencesWithNewDefinition(this, var1);
                        }

                        if (OPTIMIZED_ENGINE) {
                           this.mCache.optimizedArrayRowPool.release(var1);
                        } else {
                           this.mCache.arrayRowPool.release(var1);
                        }

                        --this.mNumRows;
                        var6 = var3;
                     }
                     break label54;
                  }
               }

               var6 = false;
            }

            if (!var1.hasKeyVariable()) {
               return;
            }
         }

         if (!var6) {
            this.addRow(var1);
         }

      }
   }

   public ArrayRow addEquality(SolverVariable var1, SolverVariable var2, int var3, int var4) {
      if (USE_BASIC_SYNONYMS && var4 == 8 && var2.isFinalValue && var1.definitionId == -1) {
         var1.setFinalValue(this, var2.computedValue + (float)var3);
         return null;
      } else {
         ArrayRow var5 = this.createRow();
         var5.createRowEquals(var1, var2, var3);
         if (var4 != 8) {
            var5.addError(this, var4);
         }

         this.addConstraint(var5);
         return var5;
      }
   }

   public void addEquality(SolverVariable var1, int var2) {
      if (USE_BASIC_SYNONYMS && var1.definitionId == -1) {
         float var3 = (float)var2;
         var1.setFinalValue(this, var3);

         for(var2 = 0; var2 < this.mVariablesID + 1; ++var2) {
            SolverVariable var6 = this.mCache.mIndexedVariables[var2];
            if (var6 != null && var6.isSynonym && var6.synonym == var1.id) {
               var6.setFinalValue(this, var6.synonymDelta + var3);
            }
         }

      } else {
         int var4 = var1.definitionId;
         ArrayRow var5;
         if (var1.definitionId != -1) {
            var5 = this.mRows[var4];
            if (var5.isSimpleDefinition) {
               var5.constantValue = (float)var2;
            } else if (var5.variables.getCurrentSize() == 0) {
               var5.isSimpleDefinition = true;
               var5.constantValue = (float)var2;
            } else {
               var5 = this.createRow();
               var5.createRowEquals(var1, var2);
               this.addConstraint(var5);
            }
         } else {
            var5 = this.createRow();
            var5.createRowDefinition(var1, var2);
            this.addConstraint(var5);
         }

      }
   }

   public void addGreaterBarrier(SolverVariable var1, SolverVariable var2, int var3, boolean var4) {
      ArrayRow var5 = this.createRow();
      SolverVariable var6 = this.createSlackVariable();
      var6.strength = 0;
      var5.createRowGreaterThan(var1, var2, var6, var3);
      this.addConstraint(var5);
   }

   public void addGreaterThan(SolverVariable var1, SolverVariable var2, int var3, int var4) {
      ArrayRow var6 = this.createRow();
      SolverVariable var5 = this.createSlackVariable();
      var5.strength = 0;
      var6.createRowGreaterThan(var1, var2, var5, var3);
      if (var4 != 8) {
         this.addSingleError(var6, (int)(var6.variables.get(var5) * -1.0F), var4);
      }

      this.addConstraint(var6);
   }

   public void addLowerBarrier(SolverVariable var1, SolverVariable var2, int var3, boolean var4) {
      ArrayRow var5 = this.createRow();
      SolverVariable var6 = this.createSlackVariable();
      var6.strength = 0;
      var5.createRowLowerThan(var1, var2, var6, var3);
      this.addConstraint(var5);
   }

   public void addLowerThan(SolverVariable var1, SolverVariable var2, int var3, int var4) {
      ArrayRow var6 = this.createRow();
      SolverVariable var5 = this.createSlackVariable();
      var5.strength = 0;
      var6.createRowLowerThan(var1, var2, var5, var3);
      if (var4 != 8) {
         this.addSingleError(var6, (int)(var6.variables.get(var5) * -1.0F), var4);
      }

      this.addConstraint(var6);
   }

   public void addRatio(SolverVariable var1, SolverVariable var2, SolverVariable var3, SolverVariable var4, float var5, int var6) {
      ArrayRow var7 = this.createRow();
      var7.createRowDimensionRatio(var1, var2, var3, var4, var5);
      if (var6 != 8) {
         var7.addError(this, var6);
      }

      this.addConstraint(var7);
   }

   void addSingleError(ArrayRow var1, int var2, int var3) {
      var1.addSingleError(this.createErrorVariable(var3, (String)null), var2);
   }

   public void addSynonym(SolverVariable var1, SolverVariable var2, int var3) {
      if (var1.definitionId == -1 && var3 == 0) {
         SolverVariable var5 = var2;
         float var4;
         if (var2.isSynonym) {
            var4 = var2.synonymDelta;
            var5 = this.mCache.mIndexedVariables[var2.synonym];
         }

         if (var1.isSynonym) {
            var4 = var1.synonymDelta;
            SolverVariable var10000 = this.mCache.mIndexedVariables[var1.synonym];
         } else {
            var1.setSynonym(this, var5, 0.0F);
         }
      } else {
         this.addEquality(var1, var2, var3, 8);
      }

   }

   final void cleanupRows() {
      int var2;
      for(int var1 = 0; var1 < this.mNumRows; var1 = var2 + 1) {
         ArrayRow var4 = this.mRows[var1];
         if (var4.variables.getCurrentSize() == 0) {
            var4.isSimpleDefinition = true;
         }

         var2 = var1;
         if (var4.isSimpleDefinition) {
            var4.variable.computedValue = var4.constantValue;
            var4.variable.removeFromRow(var4);
            var2 = var1;

            while(true) {
               int var3 = this.mNumRows;
               if (var2 >= var3 - 1) {
                  this.mRows[var3 - 1] = null;
                  this.mNumRows = var3 - 1;
                  var2 = var1 - 1;
                  if (OPTIMIZED_ENGINE) {
                     this.mCache.optimizedArrayRowPool.release(var4);
                  } else {
                     this.mCache.arrayRowPool.release(var4);
                  }
                  break;
               }

               ArrayRow[] var5 = this.mRows;
               var3 = var2 + 1;
               var5[var2] = var5[var3];
               var2 = var3;
            }
         }
      }

   }

   public SolverVariable createErrorVariable(int var1, String var2) {
      Metrics var4 = sMetrics;
      if (var4 != null) {
         ++var4.errors;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var5 = this.acquireSolverVariable(SolverVariable.Type.ERROR, var2);
      int var3 = this.mVariablesID + 1;
      this.mVariablesID = var3;
      ++this.mNumColumns;
      var5.id = var3;
      var5.strength = var1;
      this.mCache.mIndexedVariables[this.mVariablesID] = var5;
      this.mGoal.addError(var5);
      return var5;
   }

   public SolverVariable createExtraVariable() {
      Metrics var2 = sMetrics;
      if (var2 != null) {
         ++var2.extravariables;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var3 = this.acquireSolverVariable(SolverVariable.Type.SLACK, (String)null);
      int var1 = this.mVariablesID + 1;
      this.mVariablesID = var1;
      ++this.mNumColumns;
      var3.id = var1;
      this.mCache.mIndexedVariables[this.mVariablesID] = var3;
      return var3;
   }

   public SolverVariable createObjectVariable(Object var1) {
      SolverVariable var3 = null;
      if (var1 == null) {
         return null;
      } else {
         if (this.mNumColumns + 1 >= this.mMaxColumns) {
            this.increaseTableSize();
         }

         if (var1 instanceof ConstraintAnchor) {
            ConstraintAnchor var4 = (ConstraintAnchor)var1;
            var3 = var4.getSolverVariable();
            SolverVariable var5 = var3;
            if (var3 == null) {
               var4.resetSolverVariable(this.mCache);
               var5 = var4.getSolverVariable();
            }

            if (var5.id != -1 && var5.id <= this.mVariablesID) {
               var3 = var5;
               if (this.mCache.mIndexedVariables[var5.id] != null) {
                  return var3;
               }
            }

            if (var5.id != -1) {
               var5.reset();
            }

            int var2 = this.mVariablesID + 1;
            this.mVariablesID = var2;
            ++this.mNumColumns;
            var5.id = var2;
            var5.mType = SolverVariable.Type.UNRESTRICTED;
            this.mCache.mIndexedVariables[this.mVariablesID] = var5;
            var3 = var5;
         }

         return var3;
      }
   }

   public ArrayRow createRow() {
      Object var1;
      if (OPTIMIZED_ENGINE) {
         var1 = (ArrayRow)this.mCache.optimizedArrayRowPool.acquire();
         if (var1 == null) {
            var1 = new ValuesRow(this, this.mCache);
            ++OPTIMIZED_ARRAY_ROW_CREATION;
         } else {
            ((ArrayRow)var1).reset();
         }
      } else {
         var1 = (ArrayRow)this.mCache.arrayRowPool.acquire();
         if (var1 == null) {
            var1 = new ArrayRow(this.mCache);
            ++ARRAY_ROW_CREATION;
         } else {
            ((ArrayRow)var1).reset();
         }
      }

      SolverVariable.increaseErrorId();
      return (ArrayRow)var1;
   }

   public SolverVariable createSlackVariable() {
      Metrics var2 = sMetrics;
      if (var2 != null) {
         ++var2.slackvariables;
      }

      if (this.mNumColumns + 1 >= this.mMaxColumns) {
         this.increaseTableSize();
      }

      SolverVariable var3 = this.acquireSolverVariable(SolverVariable.Type.SLACK, (String)null);
      int var1 = this.mVariablesID + 1;
      this.mVariablesID = var1;
      ++this.mNumColumns;
      var3.id = var1;
      this.mCache.mIndexedVariables[this.mVariablesID] = var3;
      return var3;
   }

   public void displayReadableRows() {
      this.displaySolverVariables();
      StringBuilder var3 = new StringBuilder();
      var3.append(" num vars ");
      var3.append(this.mVariablesID);
      var3.append("\n");
      String var7 = var3.toString();
      byte var2 = 0;

      int var1;
      String var4;
      SolverVariable var5;
      StringBuilder var8;
      for(var1 = 0; var1 < this.mVariablesID + 1; var7 = var4) {
         var5 = this.mCache.mIndexedVariables[var1];
         var4 = var7;
         if (var5 != null) {
            var4 = var7;
            if (var5.isFinalValue) {
               var8 = new StringBuilder();
               var8.append(var7);
               var8.append(" $[");
               var8.append(var1);
               var8.append("] => ");
               var8.append(var5);
               var8.append(" = ");
               var8.append(var5.computedValue);
               var8.append("\n");
               var4 = var8.toString();
            }
         }

         ++var1;
      }

      var8 = new StringBuilder();
      var8.append(var7);
      var8.append("\n");
      var7 = var8.toString();

      for(var1 = 0; var1 < this.mVariablesID + 1; var7 = var4) {
         var5 = this.mCache.mIndexedVariables[var1];
         var4 = var7;
         if (var5 != null) {
            var4 = var7;
            if (var5.isSynonym) {
               SolverVariable var9 = this.mCache.mIndexedVariables[var5.synonym];
               StringBuilder var6 = new StringBuilder();
               var6.append(var7);
               var6.append(" ~[");
               var6.append(var1);
               var6.append("] => ");
               var6.append(var5);
               var6.append(" = ");
               var6.append(var9);
               var6.append(" + ");
               var6.append(var5.synonymDelta);
               var6.append("\n");
               var4 = var6.toString();
            }
         }

         ++var1;
      }

      var8 = new StringBuilder();
      var8.append(var7);
      var8.append("\n\n #  ");
      var7 = var8.toString();

      for(var1 = var2; var1 < this.mNumRows; ++var1) {
         var8 = new StringBuilder();
         var8.append(var7);
         var8.append(this.mRows[var1].toReadableString());
         var7 = var8.toString();
         var8 = new StringBuilder();
         var8.append(var7);
         var8.append("\n #  ");
         var7 = var8.toString();
      }

      var4 = var7;
      if (this.mGoal != null) {
         var8 = new StringBuilder();
         var8.append(var7);
         var8.append("Goal: ");
         var8.append(this.mGoal);
         var8.append("\n");
         var4 = var8.toString();
      }

      System.out.println(var4);
   }

   void displaySystemInformations() {
      int var2 = 0;

      int var1;
      int var3;
      ArrayRow[] var5;
      for(var1 = 0; var2 < this.TABLE_SIZE; var1 = var3) {
         var5 = this.mRows;
         var3 = var1;
         if (var5[var2] != null) {
            var3 = var1 + var5[var2].sizeInBytes();
         }

         ++var2;
      }

      int var4 = 0;

      for(var2 = 0; var4 < this.mNumRows; var2 = var3) {
         var5 = this.mRows;
         var3 = var2;
         if (var5[var4] != null) {
            var3 = var2 + var5[var4].sizeInBytes();
         }

         ++var4;
      }

      PrintStream var7 = System.out;
      StringBuilder var6 = new StringBuilder();
      var6.append("Linear System -> Table size: ");
      var6.append(this.TABLE_SIZE);
      var6.append(" (");
      var3 = this.TABLE_SIZE;
      var6.append(this.getDisplaySize(var3 * var3));
      var6.append(") -- row sizes: ");
      var6.append(this.getDisplaySize(var1));
      var6.append(", actual size: ");
      var6.append(this.getDisplaySize(var2));
      var6.append(" rows: ");
      var6.append(this.mNumRows);
      var6.append("/");
      var6.append(this.mMaxRows);
      var6.append(" cols: ");
      var6.append(this.mNumColumns);
      var6.append("/");
      var6.append(this.mMaxColumns);
      var6.append(" ");
      var6.append(0);
      var6.append(" occupied cells, ");
      var6.append(this.getDisplaySize(0));
      var7.println(var6.toString());
   }

   public void displayVariablesReadableRows() {
      this.displaySolverVariables();
      String var2 = "";

      String var3;
      StringBuilder var4;
      for(int var1 = 0; var1 < this.mNumRows; var2 = var3) {
         var3 = var2;
         if (this.mRows[var1].variable.mType == SolverVariable.Type.UNRESTRICTED) {
            var4 = new StringBuilder();
            var4.append(var2);
            var4.append(this.mRows[var1].toReadableString());
            var2 = var4.toString();
            var4 = new StringBuilder();
            var4.append(var2);
            var4.append("\n");
            var3 = var4.toString();
         }

         ++var1;
      }

      var4 = new StringBuilder();
      var4.append(var2);
      var4.append(this.mGoal);
      var4.append("\n");
      var2 = var4.toString();
      System.out.println(var2);
   }

   public void fillMetrics(Metrics var1) {
      sMetrics = var1;
   }

   public Cache getCache() {
      return this.mCache;
   }

   Row getGoal() {
      return this.mGoal;
   }

   public int getMemoryUsed() {
      int var1 = 0;

      int var2;
      int var3;
      for(var3 = 0; var1 < this.mNumRows; var3 = var2) {
         ArrayRow[] var4 = this.mRows;
         var2 = var3;
         if (var4[var1] != null) {
            var2 = var3 + var4[var1].sizeInBytes();
         }

         ++var1;
      }

      return var3;
   }

   public int getNumEquations() {
      return this.mNumRows;
   }

   public int getNumVariables() {
      return this.mVariablesID;
   }

   public int getObjectVariableValue(Object var1) {
      SolverVariable var2 = ((ConstraintAnchor)var1).getSolverVariable();
      return var2 != null ? (int)(var2.computedValue + 0.5F) : 0;
   }

   ArrayRow getRow(int var1) {
      return this.mRows[var1];
   }

   float getValueFor(String var1) {
      SolverVariable var2 = this.getVariable(var1, SolverVariable.Type.UNRESTRICTED);
      return var2 == null ? 0.0F : var2.computedValue;
   }

   SolverVariable getVariable(String var1, SolverVariable.Type var2) {
      if (this.mVariables == null) {
         this.mVariables = new HashMap();
      }

      SolverVariable var4 = (SolverVariable)this.mVariables.get(var1);
      SolverVariable var3 = var4;
      if (var4 == null) {
         var3 = this.createVariable(var1, var2);
      }

      return var3;
   }

   public void minimize() throws Exception {
      Metrics var3 = sMetrics;
      if (var3 != null) {
         ++var3.minimize;
      }

      if (this.mGoal.isEmpty()) {
         this.computeValues();
      } else {
         if (!this.graphOptimizer && !this.newgraphOptimizer) {
            this.minimizeGoal(this.mGoal);
         } else {
            var3 = sMetrics;
            if (var3 != null) {
               ++var3.graphOptimizer;
            }

            boolean var2 = false;
            int var1 = 0;

            boolean var4;
            while(true) {
               if (var1 >= this.mNumRows) {
                  var4 = true;
                  break;
               }

               if (!this.mRows[var1].isSimpleDefinition) {
                  var4 = var2;
                  break;
               }

               ++var1;
            }

            if (!var4) {
               this.minimizeGoal(this.mGoal);
            } else {
               var3 = sMetrics;
               if (var3 != null) {
                  ++var3.fullySolved;
               }

               this.computeValues();
            }
         }

      }
   }

   void minimizeGoal(Row var1) throws Exception {
      Metrics var2 = sMetrics;
      if (var2 != null) {
         ++var2.minimizeGoal;
         var2 = sMetrics;
         var2.maxVariables = Math.max(var2.maxVariables, (long)this.mNumColumns);
         var2 = sMetrics;
         var2.maxRows = Math.max(var2.maxRows, (long)this.mNumRows);
      }

      this.enforceBFS(var1);
      this.optimize(var1, false);
      this.computeValues();
   }

   public void removeRow(ArrayRow var1) {
      if (var1.isSimpleDefinition && var1.variable != null) {
         if (var1.variable.definitionId != -1) {
            int var2 = var1.variable.definitionId;

            while(true) {
               int var3 = this.mNumRows;
               if (var2 >= var3 - 1) {
                  this.mNumRows = var3 - 1;
                  break;
               }

               ArrayRow[] var4 = this.mRows;
               var3 = var2 + 1;
               SolverVariable var5 = var4[var3].variable;
               if (var5.definitionId == var3) {
                  var5.definitionId = var2;
               }

               var4 = this.mRows;
               var4[var2] = var4[var3];
               var2 = var3;
            }
         }

         if (!var1.variable.isFinalValue) {
            var1.variable.setFinalValue(this, var1.constantValue);
         }

         if (OPTIMIZED_ENGINE) {
            this.mCache.optimizedArrayRowPool.release(var1);
         } else {
            this.mCache.arrayRowPool.release(var1);
         }
      }

   }

   public void reset() {
      int var1;
      for(var1 = 0; var1 < this.mCache.mIndexedVariables.length; ++var1) {
         SolverVariable var2 = this.mCache.mIndexedVariables[var1];
         if (var2 != null) {
            var2.reset();
         }
      }

      this.mCache.solverVariablePool.releaseAll(this.mPoolVariables, this.mPoolVariablesCount);
      this.mPoolVariablesCount = 0;
      Arrays.fill(this.mCache.mIndexedVariables, (Object)null);
      HashMap var3 = this.mVariables;
      if (var3 != null) {
         var3.clear();
      }

      this.mVariablesID = 0;
      this.mGoal.clear();
      this.mNumColumns = 1;

      for(var1 = 0; var1 < this.mNumRows; ++var1) {
         ArrayRow[] var4 = this.mRows;
         if (var4[var1] != null) {
            var4[var1].used = false;
         }
      }

      this.releaseRows();
      this.mNumRows = 0;
      if (OPTIMIZED_ENGINE) {
         this.mTempGoal = new ValuesRow(this, this.mCache);
      } else {
         this.mTempGoal = new ArrayRow(this.mCache);
      }

   }

   interface Row {
      void addError(SolverVariable var1);

      void clear();

      SolverVariable getKey();

      SolverVariable getPivotCandidate(LinearSystem var1, boolean[] var2);

      void initFromRow(Row var1);

      boolean isEmpty();

      void updateFromFinalVariable(LinearSystem var1, SolverVariable var2, boolean var3);

      void updateFromRow(LinearSystem var1, ArrayRow var2, boolean var3);

      void updateFromSystem(LinearSystem var1);
   }

   class ValuesRow extends ArrayRow {
      final LinearSystem this$0;

      public ValuesRow(LinearSystem var1, Cache var2) {
         this.this$0 = var1;
         this.variables = new SolverVariableValues(this, var2);
      }
   }
}
