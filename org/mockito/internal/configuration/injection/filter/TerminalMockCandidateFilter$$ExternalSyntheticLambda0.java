package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import org.mockito.plugins.MemberAccessor;

// $FF: synthetic class
public final class TerminalMockCandidateFilter$$ExternalSyntheticLambda0 implements OngoingInjector {
   public final Object f$0;
   public final Field f$1;
   public final Object f$2;
   public final MemberAccessor f$3;

   // $FF: synthetic method
   public TerminalMockCandidateFilter$$ExternalSyntheticLambda0(Object var1, Field var2, Object var3, MemberAccessor var4) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
      this.f$3 = var4;
   }

   public final Object thenInject() {
      return TerminalMockCandidateFilter.lambda$filterCandidate$0(this.f$0, this.f$1, this.f$2, this.f$3);
   }
}
