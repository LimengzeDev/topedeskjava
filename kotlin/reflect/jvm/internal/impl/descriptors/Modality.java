package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.DefaultConstructorMarker;

public enum Modality {
   private static final Modality[] $VALUES = $values();
   ABSTRACT;

   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   FINAL,
   OPEN,
   SEALED;

   // $FF: synthetic method
   private static final Modality[] $values() {
      return new Modality[]{FINAL, SEALED, OPEN, ABSTRACT};
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Modality convertFromFlags(boolean var1, boolean var2, boolean var3) {
         Modality var4;
         if (var1) {
            var4 = Modality.SEALED;
         } else if (var2) {
            var4 = Modality.ABSTRACT;
         } else if (var3) {
            var4 = Modality.OPEN;
         } else {
            var4 = Modality.FINAL;
         }

         return var4;
      }
   }
}
