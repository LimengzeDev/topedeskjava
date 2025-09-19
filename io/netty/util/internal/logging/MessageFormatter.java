package io.netty.util.internal.logging;

import java.io.PrintStream;
import java.util.HashSet;
import java.util.Set;

final class MessageFormatter {
   private static final String DELIM_STR = "{}";
   private static final char ESCAPE_CHAR = '\\';

   private MessageFormatter() {
   }

   static FormattingTuple arrayFormat(String var0, Object[] var1) {
      Object var10 = null;
      if (var1 != null && var1.length != 0) {
         int var8 = var1.length - 1;
         Object var9 = var1[var8];
         Throwable var15;
         if (var9 instanceof Throwable) {
            var15 = (Throwable)var9;
         } else {
            var15 = null;
         }

         if (var0 == null) {
            return new FormattingTuple((String)null, var15);
         } else {
            int var4 = var0.indexOf("{}");
            if (var4 == -1) {
               return new FormattingTuple(var0, var15);
            } else {
               StringBuilder var11 = new StringBuilder(var0.length() + 50);
               int var5 = 0;
               int var3 = 0;

               int var6;
               int var7;
               int var14;
               do {
                  boolean var2;
                  if (var4 != 0 && var0.charAt(var4 - 1) == '\\') {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  if (var2) {
                     var11.append(var0, var5, var4);
                  } else {
                     var11.append(var0, var5, var4 - 1);
                     if (var4 >= 2 && var0.charAt(var4 - 2) == '\\') {
                        var2 = true;
                     } else {
                        var2 = false;
                     }
                  }

                  var6 = var4 + 2;
                  if (var2) {
                     deeplyAppendParameter(var11, var1[var3], (Set)null);
                     ++var3;
                     var14 = var3;
                     if (var3 > var8) {
                        var14 = var3;
                        break;
                     }
                  } else {
                     var11.append("{}");
                     var14 = var3;
                  }

                  var7 = var0.indexOf("{}", var6);
                  var4 = var7;
                  var5 = var6;
                  var3 = var14;
               } while(var7 != -1);

               var11.append(var0, var6, var0.length());
               String var13 = var11.toString();
               Throwable var12 = (Throwable)var10;
               if (var14 <= var8) {
                  var12 = var15;
               }

               return new FormattingTuple(var13, var12);
            }
         }
      } else {
         return new FormattingTuple(var0, (Throwable)null);
      }
   }

   private static void booleanArrayAppend(StringBuilder var0, boolean[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   private static void byteArrayAppend(StringBuilder var0, byte[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   private static void charArrayAppend(StringBuilder var0, char[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   private static void deeplyAppendParameter(StringBuilder var0, Object var1, Set<Object[]> var2) {
      if (var1 == null) {
         var0.append("null");
      } else {
         Class var3 = var1.getClass();
         if (!var3.isArray()) {
            if (Number.class.isAssignableFrom(var3)) {
               if (var3 == Long.class) {
                  var0.append((Long)var1);
               } else if (var3 != Integer.class && var3 != Short.class && var3 != Byte.class) {
                  if (var3 == Double.class) {
                     var0.append((Double)var1);
                  } else if (var3 == Float.class) {
                     var0.append((Float)var1);
                  } else {
                     safeObjectAppend(var0, var1);
                  }
               } else {
                  var0.append(((Number)var1).intValue());
               }
            } else {
               safeObjectAppend(var0, var1);
            }
         } else {
            var0.append('[');
            if (var3 == boolean[].class) {
               booleanArrayAppend(var0, (boolean[])var1);
            } else if (var3 == byte[].class) {
               byteArrayAppend(var0, (byte[])var1);
            } else if (var3 == char[].class) {
               charArrayAppend(var0, (char[])var1);
            } else if (var3 == short[].class) {
               shortArrayAppend(var0, (short[])var1);
            } else if (var3 == int[].class) {
               intArrayAppend(var0, (int[])var1);
            } else if (var3 == long[].class) {
               longArrayAppend(var0, (long[])var1);
            } else if (var3 == float[].class) {
               floatArrayAppend(var0, (float[])var1);
            } else if (var3 == double[].class) {
               doubleArrayAppend(var0, (double[])var1);
            } else {
               objectArrayAppend(var0, (Object[])var1, var2);
            }

            var0.append(']');
         }

      }
   }

   private static void doubleArrayAppend(StringBuilder var0, double[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   private static void floatArrayAppend(StringBuilder var0, float[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   static FormattingTuple format(String var0, Object var1) {
      return arrayFormat(var0, new Object[]{var1});
   }

   static FormattingTuple format(String var0, Object var1, Object var2) {
      return arrayFormat(var0, new Object[]{var1, var2});
   }

   private static void intArrayAppend(StringBuilder var0, int[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   private static void longArrayAppend(StringBuilder var0, long[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }

   private static void objectArrayAppend(StringBuilder var0, Object[] var1, Set<Object[]> var2) {
      if (var1.length != 0) {
         Object var4 = var2;
         if (var2 == null) {
            var4 = new HashSet(var1.length);
         }

         if (((Set)var4).add(var1)) {
            deeplyAppendParameter(var0, var1[0], (Set)var4);

            for(int var3 = 1; var3 < var1.length; ++var3) {
               var0.append(", ");
               deeplyAppendParameter(var0, var1[var3], (Set)var4);
            }

            ((Set)var4).remove(var1);
         } else {
            var0.append("...");
         }

      }
   }

   private static void safeObjectAppend(StringBuilder var0, Object var1) {
      try {
         var0.append(var1.toString());
      } catch (Throwable var6) {
         PrintStream var4 = System.err;
         StringBuilder var3 = new StringBuilder();
         var3.append("SLF4J: Failed toString() invocation on an object of type [");
         var3.append(var1.getClass().getName());
         var3.append(']');
         var4.println(var3.toString());
         var6.printStackTrace();
         var0.append("[FAILED toString()]");
         return;
      }

   }

   private static void shortArrayAppend(StringBuilder var0, short[] var1) {
      if (var1.length != 0) {
         var0.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var0.append(", ");
            var0.append(var1[var2]);
         }

      }
   }
}
