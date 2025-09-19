package com.trello.rxlifecycle3;

import javax.annotation.Nullable;

public class OutsideLifecycleException extends IllegalStateException {
   public OutsideLifecycleException(@Nullable String var1) {
      super(var1);
   }
}
