package net.bytebuddy.description.modifier;

public enum MethodArguments implements ModifierContributor.ForMethod {
   private static final MethodArguments[] $VALUES;
   PLAIN,
   VARARGS;

   private final int mask;

   static {
      MethodArguments var0 = new MethodArguments("PLAIN", 0, 0);
      PLAIN = var0;
      MethodArguments var1 = new MethodArguments("VARARGS", 1, 128);
      VARARGS = var1;
      $VALUES = new MethodArguments[]{var0, var1};
   }

   private MethodArguments(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 128;
   }

   public boolean isDefault() {
      boolean var1;
      if (this == PLAIN) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isVarArgs() {
      boolean var1;
      if (this == VARARGS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
