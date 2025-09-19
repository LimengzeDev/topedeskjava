package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

public final class AddressBookAUResultParser extends ResultParser {
   private static String[] matchMultipleValuePrefix(String var0, int var1, String var2, boolean var3) {
      int var4 = 1;

      ArrayList var5;
      ArrayList var8;
      for(var5 = null; var4 <= var1; var5 = var8) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var0);
         var6.append(var4);
         var6.append(':');
         String var7 = matchSinglePrefixedField(var6.toString(), var2, '\r', var3);
         if (var7 == null) {
            break;
         }

         var8 = var5;
         if (var5 == null) {
            var8 = new ArrayList(var1);
         }

         var8.add(var7);
         ++var4;
      }

      return var5 == null ? null : (String[])var5.toArray(EMPTY_STR_ARRAY);
   }

   public AddressBookParsedResult parse(Result var1) {
      String var8 = getMassagedText(var1);
      boolean var2 = var8.contains("MEMORY");
      String[] var9 = null;
      if (var2 && var8.contains("\r\n")) {
         String var6 = matchSinglePrefixedField("NAME1:", var8, '\r', true);
         String var4 = matchSinglePrefixedField("NAME2:", var8, '\r', true);
         String[] var7 = matchMultipleValuePrefix("TEL", 3, var8, true);
         String[] var5 = matchMultipleValuePrefix("MAIL", 3, var8, true);
         String var3 = matchSinglePrefixedField("MEMORY:", var8, '\r', false);
         var8 = matchSinglePrefixedField("ADD:", var8, '\r', true);
         if (var8 != null) {
            var9 = new String[]{var8};
         }

         return new AddressBookParsedResult(maybeWrap(var6), (String[])null, var4, var7, (String[])null, var5, (String[])null, (String)null, var3, var9, (String[])null, (String)null, (String)null, (String)null, (String[])null, (String[])null);
      } else {
         return null;
      }
   }
}
