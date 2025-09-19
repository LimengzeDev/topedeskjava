package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;

public final class RuntimeModuleData {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final DeserializationComponents deserialization;
   private final PackagePartScopeCache packagePartScopeCache;

   private RuntimeModuleData(DeserializationComponents var1, PackagePartScopeCache var2) {
      this.deserialization = var1;
      this.packagePartScopeCache = var2;
   }

   // $FF: synthetic method
   public RuntimeModuleData(DeserializationComponents var1, PackagePartScopeCache var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   public final DeserializationComponents getDeserialization() {
      return this.deserialization;
   }

   public final ModuleDescriptor getModule() {
      return this.deserialization.getModuleDescriptor();
   }

   public final PackagePartScopeCache getPackagePartScopeCache() {
      return this.packagePartScopeCache;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final RuntimeModuleData create(ClassLoader var1) {
         Intrinsics.checkNotNullParameter(var1, "classLoader");
         ReflectKotlinClassFinder var2 = new ReflectKotlinClassFinder(var1);
         DeserializationComponentsForJava.Companion var4 = DeserializationComponentsForJava.Companion;
         KotlinClassFinder var3 = (KotlinClassFinder)var2;
         ClassLoader var5 = Unit.class.getClassLoader();
         Intrinsics.checkNotNullExpressionValue(var5, "Unit::class.java.classLoader");
         KotlinClassFinder var8 = (KotlinClassFinder)(new ReflectKotlinClassFinder(var5));
         JavaClassFinder var6 = (JavaClassFinder)(new ReflectJavaClassFinder(var1));
         StringBuilder var7 = new StringBuilder();
         var7.append("runtime module for ");
         var7.append(var1);
         DeserializationComponentsForJava.ModuleData var9 = var4.createModuleData(var3, var8, var6, var7.toString(), (ErrorReporter)RuntimeErrorReporter.INSTANCE, (JavaSourceElementFactory)RuntimeSourceElementFactory.INSTANCE);
         return new RuntimeModuleData(var9.getDeserializationComponentsForJava().getComponents(), new PackagePartScopeCache(var9.getDeserializedDescriptorResolver(), var2), (DefaultConstructorMarker)null);
      }
   }
}
