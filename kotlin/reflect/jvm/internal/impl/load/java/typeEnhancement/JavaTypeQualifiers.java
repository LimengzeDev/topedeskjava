package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;

public final class JavaTypeQualifiers {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final JavaTypeQualifiers NONE = new JavaTypeQualifiers((NullabilityQualifier)null, (MutabilityQualifier)null, false, false, 8, (DefaultConstructorMarker)null);
   private final boolean definitelyNotNull;
   private final boolean isNullabilityQualifierForWarning;
   private final MutabilityQualifier mutability;
   private final NullabilityQualifier nullability;

   public JavaTypeQualifiers(NullabilityQualifier var1, MutabilityQualifier var2, boolean var3, boolean var4) {
      this.nullability = var1;
      this.mutability = var2;
      this.definitelyNotNull = var3;
      this.isNullabilityQualifierForWarning = var4;
   }

   // $FF: synthetic method
   public JavaTypeQualifiers(NullabilityQualifier var1, MutabilityQualifier var2, boolean var3, boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      this(var1, var2, var3, var4);
   }

   public final boolean getDefinitelyNotNull() {
      return this.definitelyNotNull;
   }

   public final MutabilityQualifier getMutability() {
      return this.mutability;
   }

   public final NullabilityQualifier getNullability() {
      return this.nullability;
   }

   public final boolean isNullabilityQualifierForWarning() {
      return this.isNullabilityQualifierForWarning;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final JavaTypeQualifiers getNONE() {
         return JavaTypeQualifiers.NONE;
      }
   }
}
