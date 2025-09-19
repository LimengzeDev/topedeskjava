package com.airbnb.lottie.parser.moshi;

final class JsonScope {
   static final int CLOSED = 8;
   static final int DANGLING_NAME = 4;
   static final int EMPTY_ARRAY = 1;
   static final int EMPTY_DOCUMENT = 6;
   static final int EMPTY_OBJECT = 3;
   static final int NONEMPTY_ARRAY = 2;
   static final int NONEMPTY_DOCUMENT = 7;
   static final int NONEMPTY_OBJECT = 5;

   private JsonScope() {
   }

   static String getPath(int var0, int[] var1, String[] var2, int[] var3) {
      StringBuilder var6 = new StringBuilder();
      var6.append('$');

      for(int var4 = 0; var4 < var0; ++var4) {
         int var5 = var1[var4];
         if (var5 != 1 && var5 != 2) {
            if (var5 == 3 || var5 == 4 || var5 == 5) {
               var6.append('.');
               if (var2[var4] != null) {
                  var6.append(var2[var4]);
               }
            }
         } else {
            var6.append('[');
            var6.append(var3[var4]);
            var6.append(']');
         }
      }

      return var6.toString();
   }
}
