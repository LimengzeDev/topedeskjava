package org.mp4parser.aspectj.runtime.reflect;

import org.mp4parser.aspectj.lang.reflect.CatchClauseSignature;

class CatchClauseSignatureImpl extends SignatureImpl implements CatchClauseSignature {
   String parameterName;
   Class parameterType;

   CatchClauseSignatureImpl(Class var1, Class var2, String var3) {
      super(0, "catch", var1);
      this.parameterType = var2;
      this.parameterName = var3;
   }

   CatchClauseSignatureImpl(String var1) {
      super(var1);
   }

   protected String createToString(StringMaker var1) {
      StringBuffer var2 = new StringBuffer();
      var2.append("catch(");
      var2.append(var1.makeTypeName(this.getParameterType()));
      var2.append(")");
      return var2.toString();
   }

   public String getParameterName() {
      if (this.parameterName == null) {
         this.parameterName = this.extractString(4);
      }

      return this.parameterName;
   }

   public Class getParameterType() {
      if (this.parameterType == null) {
         this.parameterType = this.extractType(3);
      }

      return this.parameterType;
   }
}
