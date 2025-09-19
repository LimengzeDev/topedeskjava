package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class KClassValue extends ConstantValue<Value> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   public KClassValue(ClassId var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      this(new ClassLiteralValue(var1, var2));
   }

   public KClassValue(ClassLiteralValue var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      this((Value)(new Value.NormalClass(var1)));
   }

   public KClassValue(Value var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      super(var1);
   }

   public final KotlinType getArgumentType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Value var4 = (Value)this.getValue();
      if (var4 instanceof Value.LocalClass) {
         return ((Value.LocalClass)this.getValue()).getType();
      } else if (!(var4 instanceof Value.NormalClass)) {
         throw new NoWhenBranchMatchedException();
      } else {
         ClassLiteralValue var5 = ((Value.NormalClass)this.getValue()).getValue();
         ClassId var7 = var5.component1();
         int var3 = var5.component2();
         ClassDescriptor var10 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, var7);
         int var2 = 0;
         if (var10 == null) {
            ErrorTypeKind var6 = ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE;
            String var11 = var7.toString();
            Intrinsics.checkNotNullExpressionValue(var11, "classId.toString()");
            return (KotlinType)ErrorUtils.createErrorType(var6, var11, String.valueOf(var3));
         } else {
            SimpleType var8 = var10.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(var8, "descriptor.defaultType");

            Object var9;
            for(var9 = TypeUtilsKt.replaceArgumentsWithStarProjections((KotlinType)var8); var2 < var3; ++var2) {
               var9 = var1.getBuiltIns().getArrayType(Variance.INVARIANT, (KotlinType)var9);
               Intrinsics.checkNotNullExpressionValue(var9, "module.builtIns.getArray…Variance.INVARIANT, type)");
            }

            return (KotlinType)var9;
         }
      }
   }

   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      TypeAttributes var3 = TypeAttributes.Companion.getEmpty();
      ClassDescriptor var2 = var1.getBuiltIns().getKClass();
      Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.kClass");
      return (KotlinType)KotlinTypeFactory.simpleNotNullType(var3, var2, CollectionsKt.listOf(new TypeProjectionImpl(this.getArgumentType(var1))));
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final ConstantValue<?> create(KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "argumentType");
         boolean var3 = KotlinTypeKt.isError(var1);
         Object var5 = null;
         if (var3) {
            return null;
         } else {
            KotlinType var4 = var1;

            int var2;
            for(var2 = 0; KotlinBuiltIns.isArray(var4); ++var2) {
               var4 = ((TypeProjection)CollectionsKt.single(var4.getArguments())).getType();
               Intrinsics.checkNotNullExpressionValue(var4, "type.arguments.single().type");
            }

            ClassifierDescriptor var8 = var4.getConstructor().getDeclarationDescriptor();
            ConstantValue var6;
            if (var8 instanceof ClassDescriptor) {
               ClassId var9 = DescriptorUtilsKt.getClassId(var8);
               if (var9 == null) {
                  return (ConstantValue)(new KClassValue((Value)(new Value.LocalClass(var1))));
               }

               var6 = (ConstantValue)(new KClassValue(var9, var2));
            } else {
               var6 = (ConstantValue)var5;
               if (var8 instanceof TypeParameterDescriptor) {
                  ClassId var7 = ClassId.topLevel(StandardNames.FqNames.any.toSafe());
                  Intrinsics.checkNotNullExpressionValue(var7, "topLevel(StandardNames.FqNames.any.toSafe())");
                  var6 = (ConstantValue)(new KClassValue(var7, 0));
               }
            }

            return var6;
         }
      }
   }

   public abstract static class Value {
      private Value() {
      }

      // $FF: synthetic method
      public Value(DefaultConstructorMarker var1) {
         this();
      }

      public static final class LocalClass extends Value {
         private final KotlinType type;

         public LocalClass(KotlinType var1) {
            Intrinsics.checkNotNullParameter(var1, "type");
            super((DefaultConstructorMarker)null);
            this.type = var1;
         }

         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof LocalClass)) {
               return false;
            } else {
               LocalClass var2 = (LocalClass)var1;
               return Intrinsics.areEqual(this.type, var2.type);
            }
         }

         public final KotlinType getType() {
            return this.type;
         }

         public int hashCode() {
            return this.type.hashCode();
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("LocalClass(type=");
            var1.append(this.type);
            var1.append(')');
            return var1.toString();
         }
      }

      public static final class NormalClass extends Value {
         private final ClassLiteralValue value;

         public NormalClass(ClassLiteralValue var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            super((DefaultConstructorMarker)null);
            this.value = var1;
         }

         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof NormalClass)) {
               return false;
            } else {
               NormalClass var2 = (NormalClass)var1;
               return Intrinsics.areEqual(this.value, var2.value);
            }
         }

         public final int getArrayDimensions() {
            return this.value.getArrayNestedness();
         }

         public final ClassId getClassId() {
            return this.value.getClassId();
         }

         public final ClassLiteralValue getValue() {
            return this.value;
         }

         public int hashCode() {
            return this.value.hashCode();
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("NormalClass(value=");
            var1.append(this.value);
            var1.append(')');
            return var1.toString();
         }
      }
   }
}
