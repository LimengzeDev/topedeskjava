package org.mockito.internal.creation.bytebuddy;

import java.util.function.Predicate;

// $FF: synthetic class
public final class InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda0 implements Predicate {
   public final InlineDelegateByteBuddyMockMaker f$0;
   public final ThreadLocal f$1;
   public final ThreadLocal f$2;
   public final Predicate f$3;

   // $FF: synthetic method
   public InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda0(InlineDelegateByteBuddyMockMaker var1, ThreadLocal var2, ThreadLocal var3, Predicate var4) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
   }

   public final boolean test(Object var1) {
      return this.f$0.lambda$new$2$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker(this.f$1, this.f$2, this.f$3, (Class)var1);
   }
}
