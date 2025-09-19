package io.netty.util;

public interface HashingStrategy<T> {
   HashingStrategy JAVA_HASHER = new HashingStrategy() {
      public boolean equals(Object var1, Object var2) {
         boolean var3;
         if (var1 == var2 || var1 != null && var1.equals(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public int hashCode(Object var1) {
         int var2;
         if (var1 != null) {
            var2 = var1.hashCode();
         } else {
            var2 = 0;
         }

         return var2;
      }
   };

   boolean equals(T var1, T var2);

   int hashCode(T var1);
}
