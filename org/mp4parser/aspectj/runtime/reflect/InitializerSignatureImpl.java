package org.mp4parser.aspectj.runtime.reflect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import org.mp4parser.aspectj.lang.reflect.InitializerSignature;

class InitializerSignatureImpl extends CodeSignatureImpl implements InitializerSignature {
   private Constructor constructor;

   InitializerSignatureImpl(int var1, Class var2) {
      String var3;
      if (Modifier.isStatic(var1)) {
         var3 = "<clinit>";
      } else {
         var3 = "<init>";
      }

      super(var1, var3, var2, SignatureImpl.EMPTY_CLASS_ARRAY, SignatureImpl.EMPTY_STRING_ARRAY, SignatureImpl.EMPTY_CLASS_ARRAY);
   }

   InitializerSignatureImpl(String var1) {
      super(var1);
   }

   protected String createToString(StringMaker var1) {
      StringBuffer var2 = new StringBuffer();
      var2.append(var1.makeModifiersString(this.getModifiers()));
      var2.append(var1.makePrimaryTypeName(this.getDeclaringType(), this.getDeclaringTypeName()));
      var2.append(".");
      var2.append(this.getName());
      return var2.toString();
   }

   public Constructor getInitializer() {
      if (this.constructor == null) {
         try {
            this.constructor = this.getDeclaringType().getDeclaredConstructor(this.getParameterTypes());
         } catch (Exception var2) {
         }
      }

      return this.constructor;
   }

   public String getName() {
      String var1;
      if (Modifier.isStatic(this.getModifiers())) {
         var1 = "<clinit>";
      } else {
         var1 = "<init>";
      }

      return var1;
   }
}
