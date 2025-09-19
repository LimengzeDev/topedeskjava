package javax.annotation.meta;

public enum When {
   private static final When[] $VALUES;
   ALWAYS,
   MAYBE,
   NEVER,
   UNKNOWN;

   static {
      When var2 = new When("ALWAYS", 0);
      ALWAYS = var2;
      When var3 = new When("UNKNOWN", 1);
      UNKNOWN = var3;
      When var1 = new When("MAYBE", 2);
      MAYBE = var1;
      When var0 = new When("NEVER", 3);
      NEVER = var0;
      $VALUES = new When[]{var2, var3, var1, var0};
   }
}
