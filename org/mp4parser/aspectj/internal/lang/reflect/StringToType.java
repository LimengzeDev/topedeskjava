package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;

public class StringToType {
   public static Type[] commaSeparatedListToTypeArray(String var0, Class var1) throws ClassNotFoundException {
      StringTokenizer var3 = new StringTokenizer(var0, ",");
      Type[] var4 = new Type[var3.countTokens()];

      for(int var2 = 0; var3.hasMoreTokens(); ++var2) {
         var4[var2] = stringToType(var3.nextToken().trim(), var1);
      }

      return var4;
   }

   private static Type makeParameterizedType(String var0, Class var1) throws ClassNotFoundException {
      int var2 = var0.indexOf(60);
      Class var3 = Class.forName(var0.substring(0, var2), false, var1.getClassLoader());
      return new ParameterizedType(commaSeparatedListToTypeArray(var0.substring(var2 + 1, var0.lastIndexOf(62)), var1), var3) {
         final Class val$baseClass;
         final Type[] val$typeParams;

         {
            this.val$typeParams = var1;
            this.val$baseClass = var2;
         }

         public Type[] getActualTypeArguments() {
            return this.val$typeParams;
         }

         public Type getOwnerType() {
            return this.val$baseClass.getEnclosingClass();
         }

         public Type getRawType() {
            return this.val$baseClass;
         }
      };
   }

   public static Type stringToType(String var0, Class var1) throws ClassNotFoundException {
      int var2 = 0;

      try {
         if (var0.indexOf("<") == -1) {
            return AjTypeSystem.getAjType(Class.forName(var0, false, var1.getClassLoader()));
         } else {
            Type var3 = makeParameterizedType(var0, var1);
            return var3;
         }
      } catch (ClassNotFoundException var4) {
         for(TypeVariable[] var5 = var1.getTypeParameters(); var2 < var5.length; ++var2) {
            if (var5[var2].getName().equals(var0)) {
               return var5[var2];
            }
         }

         throw new ClassNotFoundException(var0);
      }
   }
}
