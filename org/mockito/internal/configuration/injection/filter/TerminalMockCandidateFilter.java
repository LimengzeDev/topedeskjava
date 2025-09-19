package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.util.Collection;
import java.util.List;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.reflection.BeanPropertySetter;
import org.mockito.plugins.MemberAccessor;

public class TerminalMockCandidateFilter implements MockCandidateFilter {
   // $FF: synthetic method
   static Object lambda$filterCandidate$0(Object var0, Field var1, Object var2, MemberAccessor var3) {
      try {
         BeanPropertySetter var4 = new BeanPropertySetter(var0, var1);
         if (!var4.set(var2)) {
            var3.set(var1, var0, var2);
         }

         return var2;
      } catch (RuntimeException var5) {
         var0 = var5;
      } catch (IllegalAccessException var6) {
         var0 = var6;
      }

      throw Reporter.cannotInjectDependency(var1, var2, (Exception)var0);
   }

   public OngoingInjector filterCandidate(Collection<Object> var1, Field var2, List<Field> var3, Object var4, Field var5) {
      return (OngoingInjector)(var1.size() == 1 ? new TerminalMockCandidateFilter$$ExternalSyntheticLambda0(var4, var2, var1.iterator().next(), Plugins.getMemberAccessor()) : OngoingInjector.nop);
   }
}
