package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.SignaturePattern;

public class SignaturePatternImpl implements SignaturePattern {
   private String sigPattern;

   public SignaturePatternImpl(String var1) {
      this.sigPattern = var1;
   }

   public String asString() {
      return this.sigPattern;
   }

   public String toString() {
      return this.asString();
   }
}
