package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class ReflectJavaClassifierType extends ReflectJavaType implements JavaClassifierType {
   private final JavaClassifier classifier;
   private final Type reflectType;

   public ReflectJavaClassifierType(Type var1) {
      Intrinsics.checkNotNullParameter(var1, "reflectType");
      super();
      this.reflectType = var1;
      ReflectJavaClassifierType var3 = (ReflectJavaClassifierType)this;
      Type var2 = this.getReflectType();
      JavaClassifier var4;
      if (var2 instanceof Class) {
         var4 = (JavaClassifier)(new ReflectJavaClass((Class)var2));
      } else if (var2 instanceof TypeVariable) {
         var4 = (JavaClassifier)(new ReflectJavaTypeParameter((TypeVariable)var2));
      } else {
         if (!(var2 instanceof ParameterizedType)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Not a classifier type (");
            var5.append(var2.getClass());
            var5.append("): ");
            var5.append(var2);
            throw new IllegalStateException(var5.toString());
         }

         var1 = ((ParameterizedType)var2).getRawType();
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type java.lang.Class<*>");
         var4 = (JavaClassifier)(new ReflectJavaClass((Class)var1));
      }

      this.classifier = var4;
   }

   public JavaAnnotation findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return null;
   }

   public Collection<JavaAnnotation> getAnnotations() {
      return (Collection)CollectionsKt.emptyList();
   }

   public JavaClassifier getClassifier() {
      return this.classifier;
   }

   public String getClassifierQualifiedName() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Type not found: ");
      var1.append(this.getReflectType());
      throw new UnsupportedOperationException(var1.toString());
   }

   public String getPresentableText() {
      return this.getReflectType().toString();
   }

   public Type getReflectType() {
      return this.reflectType;
   }

   public List<JavaType> getTypeArguments() {
      Iterable var3 = (Iterable)ReflectClassUtilKt.getParameterizedTypeArguments(this.getReflectType());
      ReflectJavaType.Factory var1 = ReflectJavaType.Factory;
      Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         var2.add(var1.create((Type)var4.next()));
      }

      return (List)var2;
   }

   public boolean isDeprecatedInJavaDoc() {
      return false;
   }

   public boolean isRaw() {
      Type var5 = this.getReflectType();
      boolean var4 = var5 instanceof Class;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         TypeVariable[] var6 = ((Class)var5).getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var6, "getTypeParameters()");
         boolean var1;
         if (((Object[])var6).length == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         var2 = var3;
         if (var1 ^ true) {
            var2 = true;
         }
      }

      return var2;
   }
}
