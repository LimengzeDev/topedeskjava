package org.mp4parser.aspectj.runtime.reflect;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;
import org.mp4parser.aspectj.lang.reflect.MethodSignature;

class MethodSignatureImpl extends CodeSignatureImpl implements MethodSignature {
   private Method method;
   Class returnType;

   MethodSignatureImpl(int var1, String var2, Class var3, Class[] var4, String[] var5, Class[] var6, Class var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.returnType = var7;
   }

   MethodSignatureImpl(String var1) {
      super(var1);
   }

   private Method search(Class var1, String var2, Class[] var3, Set var4) {
      if (var1 == null) {
         return null;
      } else {
         Method var6;
         if (!var4.contains(var1)) {
            var4.add(var1);

            try {
               var6 = var1.getDeclaredMethod(var2, var3);
               return var6;
            } catch (NoSuchMethodException var7) {
            }
         }

         var6 = this.search(var1.getSuperclass(), var2, var3, var4);
         if (var6 != null) {
            return var6;
         } else {
            Class[] var9 = var1.getInterfaces();
            if (var9 != null) {
               for(int var5 = 0; var5 < var9.length; ++var5) {
                  Method var8 = this.search(var9[var5], var2, var3, var4);
                  if (var8 != null) {
                     return var8;
                  }
               }
            }

            return null;
         }
      }
   }

   protected String createToString(StringMaker var1) {
      StringBuffer var2 = new StringBuffer();
      var2.append(var1.makeModifiersString(this.getModifiers()));
      if (var1.includeArgs) {
         var2.append(var1.makeTypeName(this.getReturnType()));
      }

      if (var1.includeArgs) {
         var2.append(" ");
      }

      var2.append(var1.makePrimaryTypeName(this.getDeclaringType(), this.getDeclaringTypeName()));
      var2.append(".");
      var2.append(this.getName());
      var1.addSignature(var2, this.getParameterTypes());
      var1.addThrows(var2, this.getExceptionTypes());
      return var2.toString();
   }

   public Method getMethod() {
      if (this.method == null) {
         Class var1 = this.getDeclaringType();

         try {
            this.method = var1.getDeclaredMethod(this.getName(), this.getParameterTypes());
         } catch (NoSuchMethodException var3) {
            HashSet var2 = new HashSet();
            var2.add(var1);
            this.method = this.search(var1, this.getName(), this.getParameterTypes(), var2);
         }
      }

      return this.method;
   }

   public Class getReturnType() {
      if (this.returnType == null) {
         this.returnType = this.extractType(6);
      }

      return this.returnType;
   }
}
