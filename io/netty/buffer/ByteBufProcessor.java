package io.netty.buffer;

import io.netty.util.ByteProcessor;

@Deprecated
public interface ByteBufProcessor extends ByteProcessor {
   @Deprecated
   ByteBufProcessor FIND_CR = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 13) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_CRLF = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 13 && var1 != 10) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_LF = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 10) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_LINEAR_WHITESPACE = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 32 && var1 != 9) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_NON_CR = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 == 13) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_NON_CRLF = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 13 && var1 != 10) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_NON_LF = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 == 10) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_NON_LINEAR_WHITESPACE = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 32 && var1 != 9) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_NON_NUL = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
   @Deprecated
   ByteBufProcessor FIND_NUL = new ByteBufProcessor() {
      public boolean process(byte var1) throws Exception {
         boolean var2;
         if (var1 != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   };
}
