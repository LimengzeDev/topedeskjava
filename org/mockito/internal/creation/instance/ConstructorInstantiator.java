package org.mockito.internal.creation.instance;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.creation.instance.Instantiator;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.util.Primitives;
import org.mockito.internal.util.StringUtil;

public class ConstructorInstantiator implements Instantiator {
   private final Object[] constructorArgs;
   private final boolean hasOuterClassInstance;

   public ConstructorInstantiator(boolean var1, Object... var2) {
      this.hasOuterClassInstance = var1;
      this.constructorArgs = var2;
   }

   private String constructorArgTypes() {
      byte var2 = this.hasOuterClassInstance;
      String[] var4 = new String[this.constructorArgs.length - var2];
      int var1 = var2;

      while(true) {
         Object[] var3 = this.constructorArgs;
         if (var1 >= var3.length) {
            return Arrays.toString(var4);
         }

         String var5;
         if (var3[var1] == null) {
            var5 = null;
         } else {
            var5 = var3[var1].getClass().getName();
         }

         var4[var1 - var2] = var5;
         ++var1;
      }
   }

   private String constructorArgsString() {
      Object[] var1 = this.constructorArgs;
      String var4;
      if (var1.length == 0 || this.hasOuterClassInstance && var1.length == 1) {
         var4 = "a 0-arg constructor";
      } else {
         String var2 = this.constructorArgTypes();
         StringBuilder var3 = new StringBuilder();
         var3.append("a constructor that matches these argument types: ");
         var3.append(var2);
         var4 = var3.toString();
      }

      return var4;
   }

   private void evaluateConstructor(List<Constructor<?>> var1, Constructor<?> var2) {
      Class[] var9 = var2.getParameterTypes();
      int var5 = 0;
      boolean var4 = false;

      boolean var3;
      boolean var7;
      for(var3 = false; var5 < var9.length; var3 = var7) {
         Class var8 = var9[var5];
         boolean var6 = var4;
         var7 = var3;
         if (!var8.isPrimitive()) {
            Iterator var11 = var1.iterator();

            while(true) {
               var6 = var4;
               var7 = var3;
               if (!var11.hasNext()) {
                  break;
               }

               Class var10 = ((Constructor)var11.next()).getParameterTypes()[var5];
               if (var8 != var10) {
                  if (var8.isAssignableFrom(var10)) {
                     var4 = true;
                  } else {
                     var3 = true;
                  }
               }
            }
         }

         ++var5;
         var4 = var6;
      }

      if (!var4) {
         var1.clear();
      }

      if (var3 || !var4) {
         var1.add(var2);
      }

   }

   private static <T> T invokeConstructor(Constructor<?> var0, Object... var1) throws InstantiationException, IllegalAccessException, InvocationTargetException {
      return Plugins.getMemberAccessor().newInstance(var0, var1);
   }

   private org.mockito.creation.instance.InstantiationException multipleMatchingConstructors(Class<?> var1, List<Constructor<?>> var2) {
      String var5 = var1.getSimpleName();
      StringBuilder var3 = new StringBuilder();
      var3.append("Unable to create instance of '");
      var3.append(var5);
      var3.append("'.");
      String var6 = var3.toString();
      var5 = this.constructorArgTypes();
      StringBuilder var4 = new StringBuilder();
      var4.append("Multiple constructors could be matched to arguments of types ");
      var4.append(var5);
      var4.append(":");
      return new org.mockito.creation.instance.InstantiationException(StringUtil.join(var6, var4.toString(), StringUtil.join("", " - ", var2), "If you believe that Mockito could do a better job deciding on which constructor to use, please let us know.", "Ticket 685 contains the discussion and a workaround for ambiguous constructors using inner class.", "See https://github.com/mockito/mockito/issues/685"), (Throwable)null);
   }

   private org.mockito.creation.instance.InstantiationException noMatchingConstructor(Class<?> var1) {
      String var3 = this.constructorArgsString();
      String var2;
      if (this.hasOuterClassInstance) {
         var2 = " and provided outer instance is correct";
      } else {
         var2 = "";
      }

      String var4 = var1.getSimpleName();
      StringBuilder var5 = new StringBuilder();
      var5.append("Unable to create instance of '");
      var5.append(var4);
      var5.append("'.");
      var4 = var5.toString();
      var5 = new StringBuilder();
      var5.append("Please ensure that the target class has ");
      var5.append(var3);
      var5.append(var2);
      var5.append(".");
      return new org.mockito.creation.instance.InstantiationException(StringUtil.join(var4, var5.toString()), (Throwable)null);
   }

   private org.mockito.creation.instance.InstantiationException paramsException(Class<?> var1, Exception var2) {
      String var5 = var1.getSimpleName();
      StringBuilder var3 = new StringBuilder();
      var3.append("Unable to create instance of '");
      var3.append(var5);
      var3.append("'.");
      String var7 = var3.toString();
      String var4 = this.constructorArgsString();
      StringBuilder var6 = new StringBuilder();
      var6.append("Please ensure the target class has ");
      var6.append(var4);
      var6.append(" and executes cleanly.");
      return new org.mockito.creation.instance.InstantiationException(StringUtil.join(var7, var6.toString()), var2);
   }

   private static boolean paramsMatch(Class<?>[] var0, Object[] var1) {
      if (var1.length != var0.length) {
         return false;
      } else {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null) {
               if (var0[var2].isPrimitive()) {
                  return false;
               }
            } else if (!var0[var2].isPrimitive() && !var0[var2].isInstance(var1[var2]) || var0[var2].isPrimitive() && !var0[var2].equals(Primitives.primitiveTypeOf(var1[var2].getClass()))) {
               return false;
            }
         }

         return true;
      }
   }

   private <T> T withParams(Class<T> var1, Object... var2) {
      LinkedList var5 = new LinkedList();

      Exception var10000;
      label54: {
         int var4;
         Constructor[] var6;
         boolean var10001;
         try {
            var6 = var1.getDeclaredConstructors();
            var4 = var6.length;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
            break label54;
         }

         for(int var3 = 0; var3 < var4; ++var3) {
            Constructor var7 = var6[var3];

            try {
               if (paramsMatch(var7.getParameterTypes(), var2)) {
                  this.evaluateConstructor(var5, var7);
               }
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label54;
            }
         }

         try {
            if (var5.size() == 1) {
               Object var12 = invokeConstructor((Constructor)var5.get(0), var2);
               return var12;
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label54;
         }

         if (var5.isEmpty()) {
            throw this.noMatchingConstructor(var1);
         }

         throw this.multipleMatchingConstructors(var1, var5);
      }

      Exception var11 = var10000;
      throw this.paramsException(var1, var11);
   }

   public <T> T newInstance(Class<T> var1) {
      return this.withParams(var1, this.constructorArgs);
   }
}
