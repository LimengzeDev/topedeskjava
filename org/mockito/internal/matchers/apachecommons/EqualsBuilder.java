package org.mockito.internal.matchers.apachecommons;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.plugins.MemberAccessor;

class EqualsBuilder {
   private boolean isEquals = true;

   public EqualsBuilder() {
   }

   private static boolean reflectionAppend(Object var0, Object var1, Class<?> var2, EqualsBuilder var3, boolean var4, String[] var5) {
      Field[] var7 = var2.getDeclaredFields();
      List var10;
      if (var5 != null) {
         var10 = Arrays.asList(var5);
      } else {
         var10 = Collections.emptyList();
      }

      MemberAccessor var8 = Plugins.getMemberAccessor();

      for(int var6 = 0; var6 < var7.length && var3.isEquals; ++var6) {
         Field var11 = var7[var6];
         if (!var10.contains(var11.getName()) && var11.getName().indexOf(36) == -1 && (var4 || !Modifier.isTransient(var11.getModifiers())) && !Modifier.isStatic(var11.getModifiers())) {
            try {
               var3.append(var8.get(var11, var0), var8.get(var11, var1));
            } catch (IllegalAccessException | RuntimeException var9) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean reflectionEquals(Object var0, Object var1) {
      return reflectionEquals(var0, var1, false, (Class)null, (String[])null);
   }

   public static boolean reflectionEquals(Object var0, Object var1, boolean var2) {
      return reflectionEquals(var0, var1, var2, (Class)null, (String[])null);
   }

   public static boolean reflectionEquals(Object var0, Object var1, boolean var2, Class<?> var3) {
      return reflectionEquals(var0, var1, var2, var3, (String[])null);
   }

   public static boolean reflectionEquals(Object var0, Object var1, boolean var2, Class<?> var3, String[] var4) {
      if (var0 == var1) {
         return true;
      } else if (var0 == null || var1 == null) {
         return false;
      } else {
         Class var5;
         Class var6;
         label56: {
            var5 = var0.getClass();
            var6 = var1.getClass();
            if (var5.isInstance(var1)) {
               if (var6.isInstance(var0)) {
                  break label56;
               }
            } else {
               if (!var6.isInstance(var0)) {
                  return false;
               }

               if (!var5.isInstance(var1)) {
                  break label56;
               }
            }

            var5 = var6;
         }

         EqualsBuilder var7 = new EqualsBuilder();
         var6 = var5;
         if (reflectionAppend(var0, var1, var5, var7, var2, var4)) {
            return false;
         } else {
            while(var6.getSuperclass() != null && var6 != var3) {
               var5 = var6.getSuperclass();
               var6 = var5;
               if (reflectionAppend(var0, var1, var5, var7, var2, var4)) {
                  return false;
               }
            }

            return var7.isEquals();
         }
      }
   }

   public static boolean reflectionEquals(Object var0, Object var1, String[] var2) {
      return reflectionEquals(var0, var1, false, (Class)null, var2);
   }

   public EqualsBuilder append(byte var1, byte var2) {
      boolean var3 = this.isEquals;
      boolean var4;
      if (var1 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isEquals = var4 & var3;
      return this;
   }

   public EqualsBuilder append(char var1, char var2) {
      boolean var3 = this.isEquals;
      boolean var4;
      if (var1 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isEquals = var4 & var3;
      return this;
   }

   public EqualsBuilder append(double var1, double var3) {
      return !this.isEquals ? this : this.append(Double.doubleToLongBits(var1), Double.doubleToLongBits(var3));
   }

   public EqualsBuilder append(float var1, float var2) {
      return !this.isEquals ? this : this.append(Float.floatToIntBits(var1), Float.floatToIntBits(var2));
   }

   public EqualsBuilder append(int var1, int var2) {
      boolean var3 = this.isEquals;
      boolean var4;
      if (var1 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isEquals = var4 & var3;
      return this;
   }

   public EqualsBuilder append(long var1, long var3) {
      boolean var6 = this.isEquals;
      boolean var5;
      if (var1 == var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.isEquals = var5 & var6;
      return this;
   }

   public EqualsBuilder append(Object var1, Object var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         boolean var3 = false;
         if (var1 != null && var2 != null) {
            if (!var1.getClass().isArray()) {
               if (var1 instanceof BigDecimal && var2 instanceof BigDecimal) {
                  if (((BigDecimal)var1).compareTo((BigDecimal)var2) == 0) {
                     var3 = true;
                  }

                  this.isEquals = var3;
               } else {
                  this.isEquals = var1.equals(var2);
               }
            } else if (var1.getClass() != var2.getClass()) {
               this.setEquals(false);
            } else if (var1 instanceof long[]) {
               this.append((long[])var1, (long[])var2);
            } else if (var1 instanceof int[]) {
               this.append((int[])var1, (int[])var2);
            } else if (var1 instanceof short[]) {
               this.append((short[])var1, (short[])var2);
            } else if (var1 instanceof char[]) {
               this.append((char[])var1, (char[])var2);
            } else if (var1 instanceof byte[]) {
               this.append((byte[])var1, (byte[])var2);
            } else if (var1 instanceof double[]) {
               this.append((double[])var1, (double[])var2);
            } else if (var1 instanceof float[]) {
               this.append((float[])var1, (float[])var2);
            } else if (var1 instanceof boolean[]) {
               this.append((boolean[])var1, (boolean[])var2);
            } else {
               this.append((Object[])var1, (Object[])var2);
            }

            return this;
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(short var1, short var2) {
      boolean var3 = this.isEquals;
      boolean var4;
      if (var1 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isEquals = var4 & var3;
      return this;
   }

   public EqualsBuilder append(boolean var1, boolean var2) {
      boolean var4 = this.isEquals;
      boolean var3;
      if (var1 == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.isEquals = var3 & var4;
      return this;
   }

   public EqualsBuilder append(byte[] var1, byte[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(char[] var1, char[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(double[] var1, double[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(float[] var1, float[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(int[] var1, int[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(long[] var1, long[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(Object[] var1, Object[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(short[] var1, short[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder append(boolean[] var1, boolean[] var2) {
      if (!this.isEquals) {
         return this;
      } else if (var1 == var2) {
         return this;
      } else {
         int var3 = 0;
         if (var1 != null && var2 != null) {
            if (var1.length != var2.length) {
               this.setEquals(false);
               return this;
            } else {
               while(var3 < var1.length && this.isEquals) {
                  this.append(var1[var3], var2[var3]);
                  ++var3;
               }

               return this;
            }
         } else {
            this.setEquals(false);
            return this;
         }
      }
   }

   public EqualsBuilder appendSuper(boolean var1) {
      this.isEquals &= var1;
      return this;
   }

   public boolean isEquals() {
      return this.isEquals;
   }

   protected void setEquals(boolean var1) {
      this.isEquals = var1;
   }
}
