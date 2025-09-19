package org.mp4parser.aspectj.runtime.reflect;

import java.lang.reflect.Method;
import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.reflect.AdviceSignature;

class AdviceSignatureImpl extends CodeSignatureImpl implements AdviceSignature {
   private Method adviceMethod = null;
   Class returnType;

   AdviceSignatureImpl(int var1, String var2, Class var3, Class[] var4, String[] var5, Class[] var6, Class var7) {
      super(var1, var2, var3, var4, var5, var6);
      this.returnType = var7;
   }

   AdviceSignatureImpl(String var1) {
      super(var1);
   }

   private String toAdviceName(String var1) {
      if (var1.indexOf(36) == -1) {
         return var1;
      } else {
         StringTokenizer var2 = new StringTokenizer(var1, "$");

         String var3;
         do {
            if (!var2.hasMoreTokens()) {
               return var1;
            }

            var3 = var2.nextToken();
         } while(!var3.startsWith("before") && !var3.startsWith("after") && !var3.startsWith("around"));

         return var3;
      }
   }

   protected String createToString(StringMaker var1) {
      StringBuffer var2 = new StringBuffer();
      if (var1.includeArgs) {
         var2.append(var1.makeTypeName(this.getReturnType()));
      }

      if (var1.includeArgs) {
         var2.append(" ");
      }

      var2.append(var1.makePrimaryTypeName(this.getDeclaringType(), this.getDeclaringTypeName()));
      var2.append(".");
      var2.append(this.toAdviceName(this.getName()));
      var1.addSignature(var2, this.getParameterTypes());
      var1.addThrows(var2, this.getExceptionTypes());
      return var2.toString();
   }

   public Method getAdvice() {
      if (this.adviceMethod == null) {
         try {
            this.adviceMethod = this.getDeclaringType().getDeclaredMethod(this.getName(), this.getParameterTypes());
         } catch (Exception var2) {
         }
      }

      return this.adviceMethod;
   }

   public Class getReturnType() {
      if (this.returnType == null) {
         this.returnType = this.extractType(6);
      }

      return this.returnType;
   }
}
