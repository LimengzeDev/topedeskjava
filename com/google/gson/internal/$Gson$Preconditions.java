package com.google.gson.internal;

import java.util.Objects;

public final class $Gson$Preconditions {
   private $Gson$Preconditions() {
      throw new UnsupportedOperationException();
   }

   public static void checkArgument(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException();
      }
   }

   public static <T> T checkNotNull(T var0) {
      Objects.requireNonNull(var0);
      return var0;
   }
}
