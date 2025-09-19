package org.mockito.internal.creation.bytebuddy;

import org.mockito.plugins.MemberAccessor;

// $FF: synthetic class
public final class InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda4 implements MemberAccessor.OnConstruction {
   public final InlineDelegateByteBuddyMockMaker f$0;

   // $FF: synthetic method
   public InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda4(InlineDelegateByteBuddyMockMaker var1) {
      this.f$0 = var1;
   }

   public final Object invoke(MemberAccessor.ConstructionDispatcher var1) {
      return this.f$0.lambda$newInstance$4$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker(var1);
   }
}
