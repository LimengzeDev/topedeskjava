package com.google.protobuf;

import java.util.Arrays;

public final class TextFormatParseLocation {
   public static final TextFormatParseLocation EMPTY = new TextFormatParseLocation(-1, -1);
   private final int column;
   private final int line;

   private TextFormatParseLocation(int var1, int var2) {
      this.line = var1;
      this.column = var2;
   }

   static TextFormatParseLocation create(int var0, int var1) {
      if (var0 == -1 && var1 == -1) {
         return EMPTY;
      } else if (var0 >= 0 && var1 >= 0) {
         return new TextFormatParseLocation(var0, var1);
      } else {
         throw new IllegalArgumentException(String.format("line and column values must be >= 0: line %d, column: %d", var0, var1));
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof TextFormatParseLocation)) {
         return false;
      } else {
         TextFormatParseLocation var3 = (TextFormatParseLocation)var1;
         if (this.line != var3.getLine() || this.column != var3.getColumn()) {
            var2 = false;
         }

         return var2;
      }
   }

   public int getColumn() {
      return this.column;
   }

   public int getLine() {
      return this.line;
   }

   public int hashCode() {
      return Arrays.hashCode(new int[]{this.line, this.column});
   }

   public String toString() {
      return String.format("ParseLocation{line=%d, column=%d}", this.line, this.column);
   }
}
