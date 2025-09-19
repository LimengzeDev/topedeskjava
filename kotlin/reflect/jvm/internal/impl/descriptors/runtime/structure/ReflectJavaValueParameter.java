package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaValueParameter extends ReflectJavaElement implements JavaValueParameter {
   private final boolean isVararg;
   private final Annotation[] reflectAnnotations;
   private final String reflectName;
   private final ReflectJavaType type;

   public ReflectJavaValueParameter(ReflectJavaType var1, Annotation[] var2, String var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "reflectAnnotations");
      super();
      this.type = var1;
      this.reflectAnnotations = var2;
      this.reflectName = var3;
      this.isVararg = var4;
   }

   public ReflectJavaAnnotation findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return ReflectJavaAnnotationOwnerKt.findAnnotation(this.reflectAnnotations, var1);
   }

   public List<ReflectJavaAnnotation> getAnnotations() {
      return ReflectJavaAnnotationOwnerKt.getAnnotations(this.reflectAnnotations);
   }

   public Name getName() {
      String var1 = this.reflectName;
      Name var2;
      if (var1 != null) {
         var2 = Name.guessByFirstCharacter(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ReflectJavaType getType() {
      return this.type;
   }

   public boolean isDeprecatedInJavaDoc() {
      return false;
   }

   public boolean isVararg() {
      return this.isVararg;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getClass().getName());
      var2.append(": ");
      String var1;
      if (this.isVararg()) {
         var1 = "vararg ";
      } else {
         var1 = "";
      }

      var2.append(var1);
      var2.append(this.getName());
      var2.append(": ");
      var2.append(this.getType());
      return var2.toString();
   }
}
