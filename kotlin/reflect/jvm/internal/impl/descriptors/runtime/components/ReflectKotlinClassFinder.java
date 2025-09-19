package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsResourceLoader;

public final class ReflectKotlinClassFinder implements KotlinClassFinder {
   private final BuiltInsResourceLoader builtInsResourceLoader;
   private final ClassLoader classLoader;

   public ReflectKotlinClassFinder(ClassLoader var1) {
      Intrinsics.checkNotNullParameter(var1, "classLoader");
      super();
      this.classLoader = var1;
      this.builtInsResourceLoader = new BuiltInsResourceLoader();
   }

   private final KotlinClassFinder.Result findKotlinClass(String var1) {
      Class var3 = ReflectJavaClassFinderKt.tryLoadClass(this.classLoader, var1);
      Object var2 = null;
      KotlinClassFinder.Result.KotlinClass var4 = (KotlinClassFinder.Result.KotlinClass)var2;
      if (var3 != null) {
         ReflectKotlinClass var5 = ReflectKotlinClass.Factory.create(var3);
         var4 = (KotlinClassFinder.Result.KotlinClass)var2;
         if (var5 != null) {
            var4 = new KotlinClassFinder.Result.KotlinClass((KotlinJvmBinaryClass)var5, (byte[])null, 2, (DefaultConstructorMarker)null);
         }
      }

      return (KotlinClassFinder.Result)var4;
   }

   public InputStream findBuiltInsData(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      return !var1.startsWith(StandardNames.BUILT_INS_PACKAGE_NAME) ? null : this.builtInsResourceLoader.loadResource(BuiltInSerializerProtocol.INSTANCE.getBuiltInsFilePath(var1));
   }

   public KotlinClassFinder.Result findKotlinClassOrContent(JavaClass var1) {
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      FqName var2 = var1.getFqName();
      if (var2 != null) {
         String var3 = var2.asString();
         if (var3 != null) {
            return this.findKotlinClass(var3);
         }
      }

      return null;
   }

   public KotlinClassFinder.Result findKotlinClassOrContent(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      return this.findKotlinClass(ReflectKotlinClassFinderKt.access$toRuntimeFqName(var1));
   }
}
