package io.netty.util;

public interface ByteProcessor {
   ByteProcessor FIND_ASCII_SPACE = new IndexOfProcessor((byte)32);
   ByteProcessor FIND_COMMA = new IndexOfProcessor((byte)44);
   ByteProcessor FIND_CR = new IndexOfProcessor((byte)13);
   ByteProcessor FIND_CRLF = new ByteProcessor() {
      public boolean process(byte var1) {
         boolean var2;
         if (var1 != 13 && var1 != 10) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   ByteProcessor FIND_LF = new IndexOfProcessor((byte)10);
   ByteProcessor FIND_LINEAR_WHITESPACE = new ByteProcessor() {
      public boolean process(byte var1) {
         boolean var2;
         if (var1 != 32 && var1 != 9) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   ByteProcessor FIND_NON_CR = new IndexNotOfProcessor((byte)13);
   ByteProcessor FIND_NON_CRLF = new ByteProcessor() {
      public boolean process(byte var1) {
         boolean var2;
         if (var1 != 13 && var1 != 10) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   };
   ByteProcessor FIND_NON_LF = new IndexNotOfProcessor((byte)10);
   ByteProcessor FIND_NON_LINEAR_WHITESPACE = new ByteProcessor() {
      public boolean process(byte var1) {
         boolean var2;
         if (var1 != 32 && var1 != 9) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   };
   ByteProcessor FIND_NON_NUL = new IndexNotOfProcessor((byte)0);
   ByteProcessor FIND_NUL = new IndexOfProcessor((byte)0);
   ByteProcessor FIND_SEMI_COLON = new IndexOfProcessor((byte)59);

   boolean process(byte var1) throws Exception;

   public static class IndexNotOfProcessor implements ByteProcessor {
      private final byte byteToNotFind;

      public IndexNotOfProcessor(byte var1) {
         this.byteToNotFind = var1;
      }

      public boolean process(byte var1) {
         boolean var2;
         if (var1 == this.byteToNotFind) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static class IndexOfProcessor implements ByteProcessor {
      private final byte byteToFind;

      public IndexOfProcessor(byte var1) {
         this.byteToFind = var1;
      }

      public boolean process(byte var1) {
         boolean var2;
         if (var1 != this.byteToFind) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
