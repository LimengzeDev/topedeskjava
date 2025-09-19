package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;

public abstract class ReflectJavaMember extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaMember {
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaMember && Intrinsics.areEqual(this.getMember(), ((ReflectJavaMember)var1).getMember())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public ReflectJavaAnnotation findAnnotation(FqName var1) {
      return ReflectJavaAnnotationOwner.DefaultImpls.findAnnotation(this, var1);
   }

   public List<ReflectJavaAnnotation> getAnnotations() {
      return ReflectJavaAnnotationOwner.DefaultImpls.getAnnotations(this);
   }

   public ReflectJavaClass getContainingClass() {
      Class var1 = this.getMember().getDeclaringClass();
      Intrinsics.checkNotNullExpressionValue(var1, "member.declaringClass");
      return new ReflectJavaClass(var1);
   }

   public AnnotatedElement getElement() {
      Member var1 = this.getMember();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
      return (AnnotatedElement)var1;
   }

   public abstract Member getMember();

   public int getModifiers() {
      return this.getMember().getModifiers();
   }

   public Name getName() {
      String var1 = this.getMember().getName();
      Name var3;
      if (var1 != null) {
         var3 = Name.identifier(var1);
      } else {
         var3 = null;
      }

      Name var2 = var3;
      if (var3 == null) {
         var2 = SpecialNames.NO_NAME_PROVIDED;
      }

      return var2;
   }

   protected final List<JavaValueParameter> getValueParameters(Type[] var1, Annotation[][] var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "parameterTypes");
      Intrinsics.checkNotNullParameter(var2, "parameterAnnotations");
      ArrayList var10 = new ArrayList(var1.length);
      List var11 = Java8ParameterNamesLoader.INSTANCE.loadParameterNames(this.getMember());
      int var4;
      if (var11 != null) {
         var4 = var11.size() - var1.length;
      } else {
         var4 = 0;
      }

      int var6 = var1.length;

      for(int var5 = 0; var5 < var6; ++var5) {
         ReflectJavaType var9 = ReflectJavaType.Factory.create(var1[var5]);
         String var8;
         if (var11 != null) {
            var8 = (String)CollectionsKt.getOrNull(var11, var5 + var4);
            if (var8 == null) {
               StringBuilder var12 = new StringBuilder();
               var12.append("No parameter with index ");
               var12.append(var5);
               var12.append('+');
               var12.append(var4);
               var12.append(" (name=");
               var12.append(this.getName());
               var12.append(" type=");
               var12.append(var9);
               var12.append(") in ");
               var12.append(this);
               throw new IllegalStateException(var12.toString().toString());
            }
         } else {
            var8 = null;
         }

         boolean var7;
         if (var3 && var5 == ArraysKt.getLastIndex(var1)) {
            var7 = true;
         } else {
            var7 = false;
         }

         var10.add(new ReflectJavaValueParameter(var9, var2[var5], var8, var7));
      }

      return (List)var10;
   }

   public Visibility getVisibility() {
      return ReflectJavaModifierListOwner.DefaultImpls.getVisibility(this);
   }

   public int hashCode() {
      return this.getMember().hashCode();
   }

   public boolean isAbstract() {
      return ReflectJavaModifierListOwner.DefaultImpls.isAbstract(this);
   }

   public boolean isDeprecatedInJavaDoc() {
      return ReflectJavaAnnotationOwner.DefaultImpls.isDeprecatedInJavaDoc(this);
   }

   public boolean isFinal() {
      return ReflectJavaModifierListOwner.DefaultImpls.isFinal(this);
   }

   public boolean isStatic() {
      return ReflectJavaModifierListOwner.DefaultImpls.isStatic(this);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.getMember());
      return var1.toString();
   }
}
