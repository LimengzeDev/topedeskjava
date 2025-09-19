package org.mp4parser.aspectj.runtime.reflect;

import org.mp4parser.aspectj.lang.reflect.LockSignature;

class LockSignatureImpl extends SignatureImpl implements LockSignature {
   private Class parameterType;

   LockSignatureImpl(Class var1) {
      super(8, "lock", var1);
      this.parameterType = var1;
   }

   LockSignatureImpl(String var1) {
      super(var1);
   }

   protected String createToString(StringMaker var1) {
      if (this.parameterType == null) {
         this.parameterType = this.extractType(3);
      }

      StringBuffer var2 = new StringBuffer();
      var2.append("lock(");
      var2.append(var1.makeTypeName(this.parameterType));
      var2.append(")");
      return var2.toString();
   }

   public Class getParameterType() {
      if (this.parameterType == null) {
         this.parameterType = this.extractType(3);
      }

      return this.parameterType;
   }
}
