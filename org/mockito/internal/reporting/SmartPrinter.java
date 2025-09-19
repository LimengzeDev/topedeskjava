package org.mockito.internal.reporting;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.MatchableInvocation;

public class SmartPrinter {
   private final List<String> actuals;
   private final String wanted;

   public SmartPrinter(MatchableInvocation var1, List<Invocation> var2, Integer[] var3, Set<String> var4) {
      PrintSettings var5 = new PrintSettings();
      var5.setMultiline(isMultiLine(var1, var2));
      var5.setMatchersToBeDescribedWithExtraTypeInfo(var3);
      var5.setMatchersToBeDescribedWithFullName(var4);
      this.wanted = var5.print(var1);
      ArrayList var6 = new ArrayList();
      Iterator var7 = var2.iterator();

      while(var7.hasNext()) {
         var6.add(var5.print((Invocation)var7.next()));
      }

      this.actuals = Collections.unmodifiableList(var6);
   }

   public SmartPrinter(MatchableInvocation var1, Invocation var2, Integer... var3) {
      this(var1, Collections.singletonList(var2), var3, Collections.emptySet());
   }

   private static boolean isMultiLine(MatchableInvocation var0, List<Invocation> var1) {
      boolean var4 = var0.toString().contains("\n");
      Iterator var5 = var1.iterator();
      boolean var3 = false;

      boolean var2;
      for(var2 = false; var5.hasNext(); var2 |= ((Invocation)var5.next()).toString().contains("\n")) {
      }

      if (var4 || var2) {
         var3 = true;
      }

      return var3;
   }

   public List<String> getActuals() {
      return this.actuals;
   }

   public String getWanted() {
      return this.wanted;
   }
}
