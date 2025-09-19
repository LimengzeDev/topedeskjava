package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.StringsKt;

public final class ReflectJavaClassFinder implements JavaClassFinder {
   private final ClassLoader classLoader;

   public ReflectJavaClassFinder(ClassLoader var1) {
      Intrinsics.checkNotNullParameter(var1, "classLoader");
      super();
      this.classLoader = var1;
   }

   public JavaClass findClass(JavaClassFinder.Request var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      ClassId var4 = var1.getClassId();
      FqName var2 = var4.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var2, "classId.packageFqName");
      String var5 = var4.getRelativeClassName().asString();
      Intrinsics.checkNotNullExpressionValue(var5, "classId.relativeClassName.asString()");
      var5 = StringsKt.replace$default(var5, '.', '$', false, 4, (Object)null);
      if (!var2.isRoot()) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2.asString());
         var3.append('.');
         var3.append(var5);
         var5 = var3.toString();
      }

      Class var6 = ReflectJavaClassFinderKt.tryLoadClass(this.classLoader, var5);
      JavaClass var7;
      if (var6 != null) {
         var7 = (JavaClass)(new ReflectJavaClass(var6));
      } else {
         var7 = null;
      }

      return var7;
   }

   public JavaPackage findPackage(FqName var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return (JavaPackage)(new ReflectJavaPackage(var1));
   }

   public Set<String> knownClassNamesInPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFqName");
      return null;
   }
}
