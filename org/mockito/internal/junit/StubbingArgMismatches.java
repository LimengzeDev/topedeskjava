package org.mockito.internal.junit;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.mockito.invocation.Invocation;
import org.mockito.plugins.MockitoLogger;

class StubbingArgMismatches {
   final Map<Invocation, Set<Invocation>> mismatches = new LinkedHashMap();

   // $FF: synthetic method
   static Set lambda$add$0(Invocation var0) {
      return new LinkedHashSet();
   }

   public void add(Invocation var1, Invocation var2) {
      ((Set)this.mismatches.computeIfAbsent(var2, StubbingArgMismatches$$ExternalSyntheticLambda0.INSTANCE)).add(var1);
   }

   public void format(String var1, MockitoLogger var2) {
      if (!this.mismatches.isEmpty()) {
         StubbingHint var6 = new StubbingHint(var1);
         Iterator var4 = this.mismatches.entrySet().iterator();

         for(int var3 = 1; var4.hasNext(); ++var3) {
            Map.Entry var5 = (Map.Entry)var4.next();
            var6.appendLine(var3, ". Unused... ", ((Invocation)var5.getKey()).getLocation());
            Iterator var7 = ((Set)var5.getValue()).iterator();

            while(var7.hasNext()) {
               var6.appendLine(" ...args ok? ", ((Invocation)var7.next()).getLocation());
            }
         }

         var2.log(var6.toString());
      }
   }

   public int size() {
      return this.mismatches.size();
   }

   public String toString() {
      Map var2 = this.mismatches;
      StringBuilder var1 = new StringBuilder();
      var1.append(var2);
      return var1.toString();
   }
}
