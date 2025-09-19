package org.mp4parser.aspectj.runtime.reflect;

import org.mp4parser.aspectj.lang.reflect.MemberSignature;

abstract class MemberSignatureImpl extends SignatureImpl implements MemberSignature {
   MemberSignatureImpl(int var1, String var2, Class var3) {
      super(var1, var2, var3);
   }

   public MemberSignatureImpl(String var1) {
      super(var1);
   }
}
