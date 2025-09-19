package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;

public abstract class DescriptorRenderer {
   public static final DescriptorRenderer COMPACT;
   public static final DescriptorRenderer COMPACT_WITHOUT_SUPERTYPES;
   public static final DescriptorRenderer COMPACT_WITH_MODIFIERS;
   public static final DescriptorRenderer COMPACT_WITH_SHORT_TYPES;
   public static final Companion Companion;
   public static final DescriptorRenderer DEBUG_TEXT;
   public static final DescriptorRenderer FQ_NAMES_IN_TYPES;
   public static final DescriptorRenderer FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS;
   public static final DescriptorRenderer HTML;
   public static final DescriptorRenderer ONLY_NAMES_WITH_SHORT_TYPES;
   public static final DescriptorRenderer SHORT_NAMES_IN_TYPES;

   static {
      Companion var0 = new Companion((DefaultConstructorMarker)null);
      Companion = var0;
      COMPACT_WITH_MODIFIERS = var0.withOptions((Function1)null.INSTANCE);
      COMPACT = var0.withOptions((Function1)null.INSTANCE);
      COMPACT_WITHOUT_SUPERTYPES = var0.withOptions((Function1)null.INSTANCE);
      COMPACT_WITH_SHORT_TYPES = var0.withOptions((Function1)null.INSTANCE);
      ONLY_NAMES_WITH_SHORT_TYPES = var0.withOptions((Function1)null.INSTANCE);
      FQ_NAMES_IN_TYPES = var0.withOptions((Function1)null.INSTANCE);
      FQ_NAMES_IN_TYPES_WITH_ANNOTATIONS = var0.withOptions((Function1)null.INSTANCE);
      SHORT_NAMES_IN_TYPES = var0.withOptions((Function1)null.INSTANCE);
      DEBUG_TEXT = var0.withOptions((Function1)null.INSTANCE);
      HTML = var0.withOptions((Function1)null.INSTANCE);
   }

   // $FF: synthetic method
   public static String renderAnnotation$default(DescriptorRenderer var0, AnnotationDescriptor var1, AnnotationUseSiteTarget var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = null;
         }

         return var0.renderAnnotation(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderAnnotation");
      }
   }

   public abstract String render(DeclarationDescriptor var1);

   public abstract String renderAnnotation(AnnotationDescriptor var1, AnnotationUseSiteTarget var2);

   public abstract String renderFlexibleType(String var1, String var2, KotlinBuiltIns var3);

   public abstract String renderFqName(FqNameUnsafe var1);

   public abstract String renderName(Name var1, boolean var2);

   public abstract String renderType(KotlinType var1);

   public abstract String renderTypeProjection(TypeProjection var1);

   public final DescriptorRenderer withOptions(Function1<? super DescriptorRendererOptions, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "changeOptions");
      Intrinsics.checkNotNull(this, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
      DescriptorRendererOptionsImpl var2 = ((DescriptorRendererImpl)this).getOptions().copy();
      var1.invoke(var2);
      var2.lock();
      return (DescriptorRenderer)(new DescriptorRendererImpl(var2));
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final String getClassifierKindPrefix(ClassifierDescriptorWithTypeParameters var1) {
         Intrinsics.checkNotNullParameter(var1, "classifier");
         String var3;
         if (var1 instanceof TypeAliasDescriptor) {
            var3 = "typealias";
         } else {
            if (!(var1 instanceof ClassDescriptor)) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unexpected classifier: ");
               var2.append(var1);
               throw new AssertionError(var2.toString());
            }

            ClassDescriptor var4 = (ClassDescriptor)var1;
            if (var4.isCompanionObject()) {
               var3 = "companion object";
            } else {
               ClassKind var5 = var4.getKind();
               switch (DescriptorRenderer.Companion.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()]) {
                  case 1:
                     var3 = "class";
                     break;
                  case 2:
                     var3 = "interface";
                     break;
                  case 3:
                     var3 = "enum class";
                     break;
                  case 4:
                     var3 = "object";
                     break;
                  case 5:
                     var3 = "annotation class";
                     break;
                  case 6:
                     var3 = "enum entry";
                     break;
                  default:
                     throw new NoWhenBranchMatchedException();
               }
            }
         }

         return var3;
      }

      public final DescriptorRenderer withOptions(Function1<? super DescriptorRendererOptions, Unit> var1) {
         Intrinsics.checkNotNullParameter(var1, "changeOptions");
         DescriptorRendererOptionsImpl var2 = new DescriptorRendererOptionsImpl();
         var1.invoke(var2);
         var2.lock();
         return (DescriptorRenderer)(new DescriptorRendererImpl(var2));
      }

      // $FF: synthetic class
      public final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[ClassKind.values().length];
            var0[ClassKind.CLASS.ordinal()] = 1;
            var0[ClassKind.INTERFACE.ordinal()] = 2;
            var0[ClassKind.ENUM_CLASS.ordinal()] = 3;
            var0[ClassKind.OBJECT.ordinal()] = 4;
            var0[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
            var0[ClassKind.ENUM_ENTRY.ordinal()] = 6;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }

   public interface ValueParametersHandler {
      void appendAfterValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4);

      void appendAfterValueParameters(int var1, StringBuilder var2);

      void appendBeforeValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4);

      void appendBeforeValueParameters(int var1, StringBuilder var2);

      public static final class DEFAULT implements ValueParametersHandler {
         public static final DEFAULT INSTANCE = new DEFAULT();

         private DEFAULT() {
         }

         public void appendAfterValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4) {
            Intrinsics.checkNotNullParameter(var1, "parameter");
            Intrinsics.checkNotNullParameter(var4, "builder");
            if (var2 != var3 - 1) {
               var4.append(", ");
            }

         }

         public void appendAfterValueParameters(int var1, StringBuilder var2) {
            Intrinsics.checkNotNullParameter(var2, "builder");
            var2.append(")");
         }

         public void appendBeforeValueParameter(ValueParameterDescriptor var1, int var2, int var3, StringBuilder var4) {
            Intrinsics.checkNotNullParameter(var1, "parameter");
            Intrinsics.checkNotNullParameter(var4, "builder");
         }

         public void appendBeforeValueParameters(int var1, StringBuilder var2) {
            Intrinsics.checkNotNullParameter(var2, "builder");
            var2.append("(");
         }
      }
   }
}
