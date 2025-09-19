package org.jsoup.parser;

import java.util.ArrayList;

public class ParseErrorList extends ArrayList<ParseError> {
   private static final int INITIAL_CAPACITY = 16;
   private final int maxSize;

   ParseErrorList(int var1, int var2) {
      super(var1);
      this.maxSize = var2;
   }

   public static ParseErrorList noTracking() {
      return new ParseErrorList(0, 0);
   }

   public static ParseErrorList tracking(int var0) {
      return new ParseErrorList(16, var0);
   }

   boolean canAddError() {
      boolean var1;
      if (this.size() < this.maxSize) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   int getMaxSize() {
      return this.maxSize;
   }
}
