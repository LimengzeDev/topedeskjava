package com.google.thirdparty.publicsuffix;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import java.util.List;

final class TrieParser {
   private static final Joiner PREFIX_JOINER = Joiner.on("");

   private static int doParseTrieToBuilder(List<CharSequence> var0, CharSequence var1, int var2, ImmutableMap.Builder<String, PublicSuffixType> var3) {
      int var8 = var1.length();
      int var6 = var2;

      char var4;
      char var5;
      for(var4 = 0; var6 < var8; var4 = var5) {
         var5 = var1.charAt(var6);
         var4 = var5;
         if (var5 == '&') {
            break;
         }

         var4 = var5;
         if (var5 == '?') {
            break;
         }

         var4 = var5;
         if (var5 == '!') {
            break;
         }

         var4 = var5;
         if (var5 == ':') {
            break;
         }

         if (var5 == ',') {
            var4 = var5;
            break;
         }

         ++var6;
      }

      var0.add(0, reverse(var1.subSequence(var2, var6)));
      if (var4 == '!' || var4 == '?' || var4 == ':' || var4 == ',') {
         String var9 = PREFIX_JOINER.join(var0);
         if (var9.length() > 0) {
            var3.put(var9, PublicSuffixType.fromCode(var4));
         }
      }

      ++var6;
      int var7 = var6;
      if (var4 != '?') {
         var7 = var6;
         if (var4 != ',') {
            label67: {
               do {
                  var7 = var6;
                  if (var6 >= var8) {
                     break label67;
                  }

                  var7 = var6 + doParseTrieToBuilder(var0, var1, var6, var3);
                  if (var1.charAt(var7) == '?') {
                     break;
                  }

                  var6 = var7;
               } while(var1.charAt(var7) != ',');

               ++var7;
            }
         }
      }

      var0.remove(0);
      return var7 - var2;
   }

   static ImmutableMap<String, PublicSuffixType> parseTrie(CharSequence var0) {
      ImmutableMap.Builder var3 = ImmutableMap.builder();
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; var1 += doParseTrieToBuilder(Lists.newLinkedList(), var0, var1, var3)) {
      }

      return var3.build();
   }

   private static CharSequence reverse(CharSequence var0) {
      return (new StringBuilder(var0)).reverse();
   }
}
