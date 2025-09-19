package org.mockito.internal.util.reflection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.plugins.MemberAccessor;

public class BeanPropertySetter {
   private static final String SET_PREFIX = "set";
   private final Field field;
   private final boolean reportNoSetterFound;
   private final Object target;

   public BeanPropertySetter(Object var1, Field var2) {
      this(var1, var2, false);
   }

   public BeanPropertySetter(Object var1, Field var2, boolean var3) {
      this.field = var2;
      this.target = var1;
      this.reportNoSetterFound = var3;
   }

   private void reportNoSetterFound() {
      if (this.reportNoSetterFound) {
         Object var3 = this.target;
         String var1 = this.field.getName();
         StringBuilder var2 = new StringBuilder();
         var2.append("Problems setting value on object: [");
         var2.append(var3);
         var2.append("] for property : [");
         var2.append(var1);
         var2.append("], setter not found");
         throw new RuntimeException(var2.toString());
      }
   }

   private String setterName(String var1) {
      StringBuilder var2 = new StringBuilder("set");
      var2.append(var1.substring(0, 1).toUpperCase(Locale.ENGLISH));
      var2.append(var1, 1, var1.length());
      return var2.toString();
   }

   public boolean set(Object var1) {
      MemberAccessor var4 = Plugins.getMemberAccessor();
      Method var2 = null;

      InvocationTargetException var19;
      label35: {
         IllegalAccessException var10000;
         label34: {
            label39: {
               Method var3;
               boolean var10001;
               try {
                  var3 = this.target.getClass().getMethod(this.setterName(this.field.getName()), this.field.getType());
               } catch (InvocationTargetException var10) {
                  var19 = var10;
                  var10001 = false;
                  break label35;
               } catch (IllegalAccessException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label34;
               } catch (NoSuchMethodException var12) {
                  var10001 = false;
                  break label39;
               }

               var2 = var3;

               try {
                  var4.invoke(var3, this.target, var1);
                  return true;
               } catch (InvocationTargetException var7) {
                  var19 = var7;
                  var10001 = false;
                  break label35;
               } catch (IllegalAccessException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label34;
               } catch (NoSuchMethodException var9) {
                  var10001 = false;
               }
            }

            this.reportNoSetterFound();
            this.reportNoSetterFound();
            return false;
         }

         IllegalAccessException var16 = var10000;
         Field var13 = this.field;
         Object var14 = this.target;
         StringBuilder var5 = new StringBuilder();
         var5.append("Access not authorized on field '");
         var5.append(var13);
         var5.append("' of object '");
         var5.append(var14);
         var5.append("' with value: '");
         var5.append(var1);
         var5.append("'");
         throw new RuntimeException(var5.toString(), var16);
      }

      InvocationTargetException var15 = var19;
      Object var18 = this.target;
      Throwable var6 = var15.getTargetException();
      StringBuilder var17 = new StringBuilder();
      var17.append("Setter '");
      var17.append(var2);
      var17.append("' of '");
      var17.append(var18);
      var17.append("' with value '");
      var17.append(var1);
      var17.append("' threw exception : '");
      var17.append(var6);
      var17.append("'");
      throw new RuntimeException(var17.toString(), var15);
   }
}
