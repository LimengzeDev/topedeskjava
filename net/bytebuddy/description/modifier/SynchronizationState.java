package net.bytebuddy.description.modifier;

public enum SynchronizationState implements ModifierContributor.ForMethod {
   private static final SynchronizationState[] $VALUES;
   PLAIN,
   SYNCHRONIZED;

   private final int mask;

   static {
      SynchronizationState var1 = new SynchronizationState("PLAIN", 0, 0);
      PLAIN = var1;
      SynchronizationState var0 = new SynchronizationState("SYNCHRONIZED", 1, 32);
      SYNCHRONIZED = var0;
      $VALUES = new SynchronizationState[]{var1, var0};
   }

   private SynchronizationState(int var3) {
      this.mask = var3;
   }

   public int getMask() {
      return this.mask;
   }

   public int getRange() {
      return 32;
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

   public boolean isSynchronized() {
      boolean var1;
      if (this == SYNCHRONIZED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
