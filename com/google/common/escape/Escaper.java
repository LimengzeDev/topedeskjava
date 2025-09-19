package com.google.common.escape;

import com.google.common.base.Function;

public abstract class Escaper {
   private final Function<String, String> asFunction = new Function<String, String>(this) {
      final Escaper this$0;

      {
         this.this$0 = var1;
      }

      public String apply(String var1) {
         return this.this$0.escape(var1);
      }
   };

   protected Escaper() {
   }

   public final Function<String, String> asFunction() {
      return this.asFunction;
   }

   public abstract String escape(String var1);
}
