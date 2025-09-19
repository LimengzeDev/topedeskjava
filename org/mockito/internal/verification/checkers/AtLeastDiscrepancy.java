package org.mockito.internal.verification.checkers;

import org.mockito.internal.reporting.Discrepancy;

public class AtLeastDiscrepancy extends Discrepancy {
   public AtLeastDiscrepancy(int var1, int var2) {
      super(var1, var2);
   }

   public String getPluralizedWantedCount() {
      String var2 = super.getPluralizedWantedCount();
      StringBuilder var1 = new StringBuilder();
      var1.append("*at least* ");
      var1.append(var2);
      return var1.toString();
   }
}
