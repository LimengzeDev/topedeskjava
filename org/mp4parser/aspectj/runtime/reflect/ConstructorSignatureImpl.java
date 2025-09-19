package org.mp4parser.aspectj.runtime.reflect;

import java.lang.reflect.Constructor;
import org.mp4parser.aspectj.lang.reflect.ConstructorSignature;

class ConstructorSignatureImpl extends CodeSignatureImpl implements ConstructorSignature {
   private Constructor constructor;

   ConstructorSignatureImpl(int var1, Class var2, Class[] var3, String[] var4, Class[] var5) {
      super(var1, "<init>", var2, var3, var4, var5);
   }

   ConstructorSignatureImpl(String var1) {
      super(var1);
   }

   protected String createToString(StringMaker var1) {
      StringBuffer var2 = new StringBuffer();
      var2.append(var1.makeModifiersString(this.getModifiers()));
      var2.append(var1.makePrimaryTypeName(this.getDeclaringType(), this.getDeclaringTypeName()));
      var1.addSignature(var2, this.getParameterTypes());
      var1.addThrows(var2, this.getExceptionTypes());
      return var2.toString();
   }

   public Constructor getConstructor() {
      if (this.constructor == null) {
         try {
            this.constructor = this.getDeclaringType().getDeclaredConstructor(this.getParameterTypes());
         } catch (Exception var2) {
         }
      }

      return this.constructor;
   }

   public String getName() {
      return "<init>";
   }
}
