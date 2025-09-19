package org.mockito.internal.matchers.text;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.matchers.ContainsExtraTypeInfo;
import org.mockito.internal.reporting.PrintSettings;

public class MatchersPrinter {
   private Iterator<FormattedText> applyPrintSettings(List<ArgumentMatcher> var1, PrintSettings var2) {
      LinkedList var5 = new LinkedList();
      Iterator var6 = var1.iterator();

      for(int var3 = 0; var6.hasNext(); ++var3) {
         ArgumentMatcher var7 = (ArgumentMatcher)var6.next();
         if (var7 instanceof ContainsExtraTypeInfo) {
            ContainsExtraTypeInfo var8 = (ContainsExtraTypeInfo)var7;
            Object var9 = var8.getWanted();
            String var4 = "";
            String var10;
            if (var9 != null) {
               var10 = var9.getClass().getSimpleName();
            } else {
               var10 = "";
            }

            if (var9 != null) {
               var4 = var9.getClass().getCanonicalName();
            }

            if (var2.extraTypeInfoFor(var3)) {
               var5.add(new FormattedText(var8.toStringWithType(var10)));
            } else if (var2.fullyQualifiedNameFor(var10)) {
               var5.add(new FormattedText(var8.toStringWithType(var4)));
            } else {
               var5.add(new FormattedText(MatcherToString.toString(var7)));
            }
         } else {
            var5.add(new FormattedText(MatcherToString.toString(var7)));
         }
      }

      return var5.iterator();
   }

   public String getArgumentsBlock(List<ArgumentMatcher> var1, PrintSettings var2) {
      return ValuePrinter.printValues("(\n    ", ",\n    ", "\n);", this.applyPrintSettings(var1, var2));
   }

   public String getArgumentsLine(List<ArgumentMatcher> var1, PrintSettings var2) {
      return ValuePrinter.printValues("(", ", ", ");", this.applyPrintSettings(var1, var2));
   }
}
