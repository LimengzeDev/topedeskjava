package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

public final class BizcardResultParser extends AbstractDoCoMoResultParser {
   private static String buildName(String var0, String var1) {
      if (var0 == null) {
         return var1;
      } else if (var1 == null) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append(' ');
         var2.append(var1);
         return var2.toString();
      }
   }

   private static String[] buildPhoneNumbers(String var0, String var1, String var2) {
      ArrayList var4 = new ArrayList(3);
      if (var0 != null) {
         var4.add(var0);
      }

      if (var1 != null) {
         var4.add(var1);
      }

      if (var2 != null) {
         var4.add(var2);
      }

      int var3 = var4.size();
      return var3 == 0 ? null : (String[])var4.toArray(new String[var3]);
   }

   public AddressBookParsedResult parse(Result var1) {
      String var8 = getMassagedText(var1);
      if (!var8.startsWith("BIZCARD:")) {
         return null;
      } else {
         String var9 = buildName(matchSingleDoCoMoPrefixedField("N:", var8, true), matchSingleDoCoMoPrefixedField("X:", var8, true));
         String var4 = matchSingleDoCoMoPrefixedField("T:", var8, true);
         String var5 = matchSingleDoCoMoPrefixedField("C:", var8, true);
         String[] var7 = matchDoCoMoPrefixedField("A:", var8, true);
         String var6 = matchSingleDoCoMoPrefixedField("B:", var8, true);
         String var3 = matchSingleDoCoMoPrefixedField("M:", var8, true);
         String var2 = matchSingleDoCoMoPrefixedField("F:", var8, true);
         var8 = matchSingleDoCoMoPrefixedField("E:", var8, true);
         return new AddressBookParsedResult(maybeWrap(var9), (String[])null, (String)null, buildPhoneNumbers(var6, var3, var2), (String[])null, maybeWrap(var8), (String[])null, (String)null, (String)null, var7, (String[])null, var5, (String)null, var4, (String[])null, (String[])null);
      }
   }
}
