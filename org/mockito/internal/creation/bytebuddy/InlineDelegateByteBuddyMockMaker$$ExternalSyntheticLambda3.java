package org.mockito.internal.creation.bytebuddy;

// $FF: synthetic class
public final class InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda3 implements ConstructionCallback {
   public final InlineDelegateByteBuddyMockMaker f$0;
   public final ThreadLocal f$1;
   public final ThreadLocal f$2;

   // $FF: synthetic method
   public InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda3(InlineDelegateByteBuddyMockMaker var1, ThreadLocal var2, ThreadLocal var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final Object apply(Class var1, Object var2, Object[] var3, String[] var4) {
      return this.f$0.lambda$new$3$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker(this.f$1, this.f$2, var1, var2, var3, var4);
   }
}
