package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeMappingMode {
   public static final TypeMappingMode CLASS_DECLARATION;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final TypeMappingMode DEFAULT;
   public static final TypeMappingMode DEFAULT_UAST;
   public static final TypeMappingMode GENERIC_ARGUMENT;
   public static final TypeMappingMode GENERIC_ARGUMENT_UAST;
   public static final TypeMappingMode RETURN_TYPE_BOXED;
   public static final TypeMappingMode SUPER_TYPE;
   public static final TypeMappingMode SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS;
   public static final TypeMappingMode VALUE_FOR_ANNOTATION;
   private final TypeMappingMode genericArgumentMode;
   private final TypeMappingMode genericContravariantArgumentMode;
   private final TypeMappingMode genericInvariantArgumentMode;
   private final boolean isForAnnotationParameter;
   private final boolean kotlinCollectionsToJavaCollections;
   private final boolean mapTypeAliases;
   private final boolean needInlineClassWrapping;
   private final boolean needPrimitiveBoxing;
   private final boolean skipDeclarationSiteWildcards;
   private final boolean skipDeclarationSiteWildcardsIfPossible;

   static {
      TypeMappingMode var0 = new TypeMappingMode(false, false, false, false, false, (TypeMappingMode)null, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 1023, (DefaultConstructorMarker)null);
      GENERIC_ARGUMENT = var0;
      TypeMappingMode var1 = new TypeMappingMode(false, false, false, false, false, (TypeMappingMode)null, false, (TypeMappingMode)null, (TypeMappingMode)null, true, 511, (DefaultConstructorMarker)null);
      GENERIC_ARGUMENT_UAST = var1;
      RETURN_TYPE_BOXED = new TypeMappingMode(false, true, false, false, false, (TypeMappingMode)null, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 1021, (DefaultConstructorMarker)null);
      DEFAULT = new TypeMappingMode(false, false, false, false, false, var0, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 988, (DefaultConstructorMarker)null);
      DEFAULT_UAST = new TypeMappingMode(false, false, false, false, false, var1, false, (TypeMappingMode)null, (TypeMappingMode)null, true, 476, (DefaultConstructorMarker)null);
      CLASS_DECLARATION = new TypeMappingMode(false, true, false, false, false, var0, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 988, (DefaultConstructorMarker)null);
      SUPER_TYPE = new TypeMappingMode(false, false, false, true, false, var0, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 983, (DefaultConstructorMarker)null);
      SUPER_TYPE_KOTLIN_COLLECTIONS_AS_IS = new TypeMappingMode(false, false, false, true, false, var0, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 919, (DefaultConstructorMarker)null);
      VALUE_FOR_ANNOTATION = new TypeMappingMode(false, false, true, false, false, var0, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 984, (DefaultConstructorMarker)null);
   }

   public TypeMappingMode() {
      this(false, false, false, false, false, (TypeMappingMode)null, false, (TypeMappingMode)null, (TypeMappingMode)null, false, 1023, (DefaultConstructorMarker)null);
   }

   public TypeMappingMode(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, TypeMappingMode var6, boolean var7, TypeMappingMode var8, TypeMappingMode var9, boolean var10) {
      this.needPrimitiveBoxing = var1;
      this.needInlineClassWrapping = var2;
      this.isForAnnotationParameter = var3;
      this.skipDeclarationSiteWildcards = var4;
      this.skipDeclarationSiteWildcardsIfPossible = var5;
      this.genericArgumentMode = var6;
      this.kotlinCollectionsToJavaCollections = var7;
      this.genericContravariantArgumentMode = var8;
      this.genericInvariantArgumentMode = var9;
      this.mapTypeAliases = var10;
   }

   // $FF: synthetic method
   public TypeMappingMode(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, TypeMappingMode var6, boolean var7, TypeMappingMode var8, TypeMappingMode var9, boolean var10, int var11, DefaultConstructorMarker var12) {
      boolean var13 = true;
      if ((var11 & 1) != 0) {
         var1 = true;
      }

      if ((var11 & 2) != 0) {
         var2 = true;
      }

      boolean var14 = false;
      if ((var11 & 4) != 0) {
         var3 = false;
      }

      if ((var11 & 8) != 0) {
         var4 = false;
      }

      if ((var11 & 16) != 0) {
         var5 = false;
      }

      if ((var11 & 32) != 0) {
         var6 = null;
      }

      if ((var11 & 64) != 0) {
         var7 = var13;
      }

      if ((var11 & 128) != 0) {
         var8 = var6;
      }

      if ((var11 & 256) != 0) {
         var9 = var6;
      }

      if ((var11 & 512) != 0) {
         var10 = var14;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public final boolean getKotlinCollectionsToJavaCollections() {
      return this.kotlinCollectionsToJavaCollections;
   }

   public final boolean getMapTypeAliases() {
      return this.mapTypeAliases;
   }

   public final boolean getNeedInlineClassWrapping() {
      return this.needInlineClassWrapping;
   }

   public final boolean getNeedPrimitiveBoxing() {
      return this.needPrimitiveBoxing;
   }

   public final boolean isForAnnotationParameter() {
      return this.isForAnnotationParameter;
   }

   public final TypeMappingMode toGenericArgumentMode(Variance var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "effectiveVariance");
      TypeMappingMode var5;
      if (!var2 || !this.isForAnnotationParameter) {
         int var3 = TypeMappingMode.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
         TypeMappingMode var4;
         if (var3 != 1) {
            if (var3 != 2) {
               var4 = this.genericArgumentMode;
               var5 = var4;
               if (var4 != null) {
                  return var5;
               }
            } else {
               var4 = this.genericInvariantArgumentMode;
               var5 = var4;
               if (var4 != null) {
                  return var5;
               }
            }
         } else {
            var4 = this.genericContravariantArgumentMode;
            var5 = var4;
            if (var4 != null) {
               return var5;
            }
         }
      }

      var5 = this;
      return var5;
   }

   public final TypeMappingMode wrapInlineClassesMode() {
      return new TypeMappingMode(this.needPrimitiveBoxing, true, this.isForAnnotationParameter, this.skipDeclarationSiteWildcards, this.skipDeclarationSiteWildcardsIfPossible, this.genericArgumentMode, this.kotlinCollectionsToJavaCollections, this.genericContravariantArgumentMode, this.genericInvariantArgumentMode, false, 512, (DefaultConstructorMarker)null);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Variance.values().length];
         var0[Variance.IN_VARIANCE.ordinal()] = 1;
         var0[Variance.INVARIANT.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
