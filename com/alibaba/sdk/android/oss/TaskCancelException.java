package com.alibaba.sdk.android.oss;

public class TaskCancelException extends Exception {
   public TaskCancelException() {
   }

   public TaskCancelException(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("[ErrorMessage]: ");
      var2.append(var1);
      super(var2.toString());
   }

   public TaskCancelException(Throwable var1) {
      super(var1);
   }
}
