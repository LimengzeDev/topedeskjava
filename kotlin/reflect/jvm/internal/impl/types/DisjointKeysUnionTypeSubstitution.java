package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class DisjointKeysUnionTypeSubstitution extends TypeSubstitution {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final TypeSubstitution first;
   private final TypeSubstitution second;

   private DisjointKeysUnionTypeSubstitution(TypeSubstitution var1, TypeSubstitution var2) {
      this.first = var1;
      this.second = var2;
   }

   // $FF: synthetic method
   public DisjointKeysUnionTypeSubstitution(TypeSubstitution var1, TypeSubstitution var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   @JvmStatic
   public static final TypeSubstitution create(TypeSubstitution var0, TypeSubstitution var1) {
      return Companion.create(var0, var1);
   }

   public boolean approximateCapturedTypes() {
      boolean var1;
      if (!this.first.approximateCapturedTypes() && !this.second.approximateCapturedTypes()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean approximateContravariantCapturedTypes() {
      boolean var1;
      if (!this.first.approximateContravariantCapturedTypes() && !this.second.approximateContravariantCapturedTypes()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public Annotations filterAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      return this.second.filterAnnotations(this.first.filterAnnotations(var1));
   }

   public TypeProjection get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      TypeProjection var3 = this.first.get(var1);
      TypeProjection var2 = var3;
      if (var3 == null) {
         var2 = this.second.get(var1);
      }

      return var2;
   }

   public boolean isEmpty() {
      return false;
   }

   public KotlinType prepareTopLevelType(KotlinType var1, Variance var2) {
      Intrinsics.checkNotNullParameter(var1, "topLevelType");
      Intrinsics.checkNotNullParameter(var2, "position");
      return this.second.prepareTopLevelType(this.first.prepareTopLevelType(var1, var2), var2);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final TypeSubstitution create(TypeSubstitution var1, TypeSubstitution var2) {
         Intrinsics.checkNotNullParameter(var1, "first");
         Intrinsics.checkNotNullParameter(var2, "second");
         if (var1.isEmpty()) {
            return var2;
         } else {
            return var2.isEmpty() ? var1 : (TypeSubstitution)(new DisjointKeysUnionTypeSubstitution(var1, var2, (DefaultConstructorMarker)null));
         }
      }
   }
}
