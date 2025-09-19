package io.netty.handler.codec.http.multipart;

import java.io.Serializable;
import java.util.Comparator;

final class CaseIgnoringComparator implements Comparator<CharSequence>, Serializable {
   static final CaseIgnoringComparator INSTANCE = new CaseIgnoringComparator();
   private static final long serialVersionUID = 4582133183775373862L;

   private CaseIgnoringComparator() {
   }

   private Object readResolve() {
      return INSTANCE;
   }

   public int compare(CharSequence var1, CharSequence var2) {
      int var8 = var1.length();
      int var7 = var2.length();
      int var6 = Math.min(var8, var7);

      for(int var5 = 0; var5 < var6; ++var5) {
         char var4 = var1.charAt(var5);
         char var3 = var2.charAt(var5);
         if (var4 != var3) {
            var4 = Character.toUpperCase(var4);
            var3 = Character.toUpperCase(var3);
            if (var4 != var3) {
               char var10 = Character.toLowerCase(var4);
               char var9 = Character.toLowerCase(var3);
               if (var10 != var9) {
                  return var10 - var9;
               }
            }
         }
      }

      return var8 - var7;
   }
}
