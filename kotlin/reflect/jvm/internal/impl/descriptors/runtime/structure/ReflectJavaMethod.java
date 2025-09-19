package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaMethod extends ReflectJavaMember implements JavaMethod {
   private final Method member;

   public ReflectJavaMethod(Method var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      super();
      this.member = var1;
   }

   public JavaAnnotationArgument getAnnotationParameterDefaultValue() {
      Object var2 = this.getMember().getDefaultValue();
      ReflectJavaAnnotationArgument var1 = null;
      if (var2 != null) {
         var1 = ReflectJavaAnnotationArgument.Factory.create(var2, (Name)null);
      }

      return (JavaAnnotationArgument)var1;
   }

   public boolean getHasAnnotationParameterDefaultValue() {
      return JavaMethod.DefaultImpls.getHasAnnotationParameterDefaultValue(this);
   }

   public Method getMember() {
      return this.member;
   }

   public ReflectJavaType getReturnType() {
      ReflectJavaType.Factory var1 = ReflectJavaType.Factory;
      Type var2 = this.getMember().getGenericReturnType();
      Intrinsics.checkNotNullExpressionValue(var2, "member.genericReturnType");
      return var1.create(var2);
   }

   public List<ReflectJavaTypeParameter> getTypeParameters() {
      TypeVariable[] var3 = this.getMember().getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "member.typeParameters");
      Object[] var5 = (Object[])var3;
      Collection var4 = (Collection)(new ArrayList(var5.length));
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var4.add(new ReflectJavaTypeParameter((TypeVariable)var5[var1]));
      }

      return (List)var4;
   }

   public List<JavaValueParameter> getValueParameters() {
      Type[] var1 = this.getMember().getGenericParameterTypes();
      Intrinsics.checkNotNullExpressionValue(var1, "member.genericParameterTypes");
      Annotation[][] var2 = this.getMember().getParameterAnnotations();
      Intrinsics.checkNotNullExpressionValue(var2, "member.parameterAnnotations");
      return this.getValueParameters(var1, (Annotation[][])var2, this.getMember().isVarArgs());
   }
}
