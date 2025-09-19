package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.mockito.internal.util.MockUtil;

public class NameBasedCandidateFilter implements MockCandidateFilter {
   private final MockCandidateFilter next;

   public NameBasedCandidateFilter(MockCandidateFilter var1) {
      this.next = var1;
   }

   private boolean anotherCandidateMatchesMockName(Collection<Object> var1, Field var2, List<Field> var3) {
      String var5 = MockUtil.getMockName(var1.iterator().next()).toString();
      Iterator var4 = var3.iterator();

      Field var6;
      do {
         if (!var4.hasNext()) {
            return false;
         }

         var6 = (Field)var4.next();
      } while(var6.equals(var2) || !var6.getType().equals(var2.getType()) || !var6.getName().equals(var5));

      return true;
   }

   private List<Object> selectMatchingName(Collection<Object> var1, Field var2) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         Object var5 = var4.next();
         if (var2.getName().equals(MockUtil.getMockName(var5).toString())) {
            var3.add(var5);
         }
      }

      return var3;
   }

   private boolean tooMany(Collection<Object> var1) {
      int var2 = var1.size();
      boolean var3 = true;
      if (var2 <= 1) {
         var3 = false;
      }

      return var3;
   }

   public OngoingInjector filterCandidate(Collection<Object> var1, Field var2, List<Field> var3, Object var4, Field var5) {
      if (var1.size() == 1 && this.anotherCandidateMatchesMockName(var1, var2, var3)) {
         return OngoingInjector.nop;
      } else {
         MockCandidateFilter var7 = this.next;
         Object var6 = var1;
         if (this.tooMany(var1)) {
            var6 = this.selectMatchingName(var1, var2);
         }

         return var7.filterCandidate((Collection)var6, var2, var3, var4, var5);
      }
   }
}
