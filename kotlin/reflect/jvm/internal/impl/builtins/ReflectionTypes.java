package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;

public final class ReflectionTypes {
   static final KProperty<Object>[] $$delegatedProperties;
   public static final Companion Companion;
   private final ClassLookup kClass$delegate;
   private final ClassLookup kMutableProperty0$delegate;
   private final ClassLookup kMutableProperty1$delegate;
   private final ClassLookup kMutableProperty2$delegate;
   private final ClassLookup kProperty$delegate;
   private final ClassLookup kProperty0$delegate;
   private final ClassLookup kProperty1$delegate;
   private final ClassLookup kProperty2$delegate;
   private final Lazy kotlinReflectScope$delegate;
   private final NotFoundClasses notFoundClasses;

   static {
      Class var0 = ReflectionTypes.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")))};
      Companion = new Companion((DefaultConstructorMarker)null);
   }

   public ReflectionTypes(ModuleDescriptor var1, NotFoundClasses var2) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      super();
      this.notFoundClasses = var2;
      this.kotlinReflectScope$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<MemberScope>(var1) {
         final ModuleDescriptor $module;

         {
            this.$module = var1;
         }

         public final MemberScope invoke() {
            return this.$module.getPackage(StandardNames.KOTLIN_REFLECT_FQ_NAME).getMemberScope();
         }
      }));
      this.kClass$delegate = new ClassLookup(1);
      this.kProperty$delegate = new ClassLookup(1);
      this.kProperty0$delegate = new ClassLookup(1);
      this.kProperty1$delegate = new ClassLookup(2);
      this.kProperty2$delegate = new ClassLookup(3);
      this.kMutableProperty0$delegate = new ClassLookup(1);
      this.kMutableProperty1$delegate = new ClassLookup(2);
      this.kMutableProperty2$delegate = new ClassLookup(3);
   }

   private final ClassDescriptor find(String var1, int var2) {
      Name var4 = Name.identifier(var1);
      Intrinsics.checkNotNullExpressionValue(var4, "identifier(className)");
      ClassifierDescriptor var5 = this.getKotlinReflectScope().getContributedClassifier(var4, (LookupLocation)NoLookupLocation.FROM_REFLECTION);
      ClassDescriptor var6;
      if (var5 instanceof ClassDescriptor) {
         var6 = (ClassDescriptor)var5;
      } else {
         var6 = null;
      }

      ClassDescriptor var3 = var6;
      if (var6 == null) {
         var3 = this.notFoundClasses.getClass(new ClassId(StandardNames.KOTLIN_REFLECT_FQ_NAME, var4), CollectionsKt.listOf(var2));
      }

      return var3;
   }

   private final MemberScope getKotlinReflectScope() {
      return (MemberScope)this.kotlinReflectScope$delegate.getValue();
   }

   public final ClassDescriptor getKClass() {
      return this.kClass$delegate.getValue(this, $$delegatedProperties[0]);
   }

   private static final class ClassLookup {
      private final int numberOfTypeParameters;

      public ClassLookup(int var1) {
         this.numberOfTypeParameters = var1;
      }

      public final ClassDescriptor getValue(ReflectionTypes var1, KProperty<?> var2) {
         Intrinsics.checkNotNullParameter(var1, "types");
         Intrinsics.checkNotNullParameter(var2, "property");
         return var1.find(CapitalizeDecapitalizeKt.capitalizeAsciiOnly(var2.getName()), this.numberOfTypeParameters);
      }
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final KotlinType createKPropertyStarType(ModuleDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "module");
         ClassDescriptor var4 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, StandardNames.FqNames.kProperty);
         if (var4 == null) {
            return null;
         } else {
            TypeAttributes var2 = TypeAttributes.Companion.getEmpty();
            List var3 = var4.getTypeConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var3, "kPropertyClass.typeConstructor.parameters");
            Object var5 = CollectionsKt.single(var3);
            Intrinsics.checkNotNullExpressionValue(var5, "kPropertyClass.typeConstructor.parameters.single()");
            return (KotlinType)KotlinTypeFactory.simpleNotNullType(var2, var4, CollectionsKt.listOf(new StarProjectionImpl((TypeParameterDescriptor)var5)));
         }
      }
   }
}
