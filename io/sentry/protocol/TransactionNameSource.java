package io.sentry.protocol;

import java.util.Locale;

public enum TransactionNameSource {
   private static final TransactionNameSource[] $VALUES;
   COMPONENT,
   CUSTOM,
   ROUTE,
   TASK,
   URL,
   VIEW;

   static {
      TransactionNameSource var5 = new TransactionNameSource("CUSTOM", 0);
      CUSTOM = var5;
      TransactionNameSource var1 = new TransactionNameSource("URL", 1);
      URL = var1;
      TransactionNameSource var4 = new TransactionNameSource("ROUTE", 2);
      ROUTE = var4;
      TransactionNameSource var0 = new TransactionNameSource("VIEW", 3);
      VIEW = var0;
      TransactionNameSource var3 = new TransactionNameSource("COMPONENT", 4);
      COMPONENT = var3;
      TransactionNameSource var2 = new TransactionNameSource("TASK", 5);
      TASK = var2;
      $VALUES = new TransactionNameSource[]{var5, var1, var4, var0, var3, var2};
   }

   public String apiName() {
      return this.name().toLowerCase(Locale.ROOT);
   }
}
