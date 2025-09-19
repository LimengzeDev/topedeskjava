package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaConstructor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;

public final class ReflectJavaConstructor extends ReflectJavaMember implements JavaConstructor {
   private final Constructor<?> member;

   public ReflectJavaConstructor(Constructor<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      super();
      this.member = var1;
   }

   public Constructor<?> getMember() {
      return this.member;
   }

   public List<ReflectJavaTypeParameter> getTypeParameters() {
      TypeVariable[] var3 = this.getMember().getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "member.typeParameters");
      Object[] var4 = (Object[])var3;
      Collection var5 = (Collection)(new ArrayList(var4.length));
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var5.add(new ReflectJavaTypeParameter((TypeVariable)var4[var1]));
      }

      return (List)var5;
   }

   public List<JavaValueParameter> getValueParameters() {
      Type[] var3 = this.getMember().getGenericParameterTypes();
      Intrinsics.checkNotNullExpressionValue(var3, "types");
      boolean var1;
      if (var3.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return CollectionsKt.emptyList();
      } else {
         Class var4 = this.getMember().getDeclaringClass();
         Type[] var2 = var3;
         if (var4.getDeclaringClass() != null) {
            var2 = var3;
            if (!Modifier.isStatic(var4.getModifiers())) {
               var2 = (Type[])ArraysKt.copyOfRange(var3, 1, var3.length);
            }
         }

         Annotation[][] var8 = this.getMember().getParameterAnnotations();
         Object[] var5 = (Object[])var8;
         if (var5.length >= var2.length) {
            Annotation[][] var6 = var8;
            if (var5.length > var2.length) {
               Intrinsics.checkNotNullExpressionValue(var8, "annotations");
               var6 = (Annotation[][])ArraysKt.copyOfRange(var5, var5.length - var2.length, var5.length);
            }

            Intrinsics.checkNotNullExpressionValue(var2, "realTypes");
            Intrinsics.checkNotNullExpressionValue(var6, "realAnnotations");
            return this.getValueParameters(var2, var6, this.getMember().isVarArgs());
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Illegal generic signature: ");
            var7.append(this.getMember());
            throw new IllegalStateException(var7.toString());
         }
      }
   }
}
