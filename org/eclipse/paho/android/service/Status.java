package org.eclipse.paho.android.service;

enum Status {
   private static final Status[] $VALUES;
   ERROR,
   NO_RESULT,
   OK;

   static {
      Status var2 = new Status("OK", 0);
      OK = var2;
      Status var1 = new Status("ERROR", 1);
      ERROR = var1;
      Status var0 = new Status("NO_RESULT", 2);
      NO_RESULT = var0;
      $VALUES = new Status[]{var2, var1, var0};
   }
}
