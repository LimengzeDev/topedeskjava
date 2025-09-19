package com.trello.rxlifecycle3.internal;

import java.util.Objects;

public final class Preconditions {
   private Preconditions() {
      throw new AssertionError("No instances.");
   }

   public static <T> T checkNotNull(T var0, String var1) {
      Objects.requireNonNull(var0, var1);
      return var0;
   }
}
