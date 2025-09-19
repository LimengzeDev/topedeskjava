package com.squareup.javapoet;

import java.io.IOException;

final class LineWrapper {
   private final StringBuilder buffer = new StringBuilder();
   private boolean closed;
   private int column = 0;
   private final int columnLimit;
   private final String indent;
   private int indentLevel = -1;
   private final Appendable out;

   LineWrapper(Appendable var1, String var2, int var3) {
      Util.checkNotNull(var1, "out == null");
      this.out = var1;
      this.indent = var2;
      this.columnLimit = var3;
   }

   private void flush(boolean var1) throws IOException {
      if (var1) {
         this.out.append('\n');
         int var2 = 0;

         while(true) {
            int var3 = this.indentLevel;
            if (var2 >= var3) {
               var2 = var3 * this.indent.length();
               this.column = var2;
               this.column = var2 + this.buffer.length();
               break;
            }

            this.out.append(this.indent);
            ++var2;
         }
      } else {
         this.out.append(' ');
      }

      this.out.append(this.buffer);
      StringBuilder var4 = this.buffer;
      var4.delete(0, var4.length());
      this.indentLevel = -1;
   }

   void append(String var1) throws IOException {
      if (this.closed) {
         throw new IllegalStateException("closed");
      } else {
         int var2;
         if (this.indentLevel != -1) {
            var2 = var1.indexOf(10);
            if (var2 == -1 && this.column + var1.length() <= this.columnLimit) {
               this.buffer.append(var1);
               this.column += var1.length();
               return;
            }

            boolean var3;
            if (var2 != -1 && this.column + var2 <= this.columnLimit) {
               var3 = false;
            } else {
               var3 = true;
            }

            this.flush(var3);
         }

         this.out.append(var1);
         var2 = var1.lastIndexOf(10);
         if (var2 != -1) {
            var2 = var1.length() - var2 - 1;
         } else {
            var2 = this.column;
            var2 += var1.length();
         }

         this.column = var2;
      }
   }

   void close() throws IOException {
      if (this.indentLevel != -1) {
         this.flush(false);
      }

      this.closed = true;
   }

   void wrappingSpace(int var1) throws IOException {
      if (!this.closed) {
         if (this.indentLevel != -1) {
            this.flush(false);
         }

         ++this.column;
         this.indentLevel = var1;
      } else {
         throw new IllegalStateException("closed");
      }
   }
}
