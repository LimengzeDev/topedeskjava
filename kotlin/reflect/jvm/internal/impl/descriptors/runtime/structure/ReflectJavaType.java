package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public abstract class ReflectJavaType implements JavaType {
   public static final Factory Factory = new Factory((DefaultConstructorMarker)null);

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaType && Intrinsics.areEqual(this.getReflectType(), ((ReflectJavaType)var1).getReflectType())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public JavaAnnotation findAnnotation(FqName var1) {
      return JavaType.DefaultImpls.findAnnotation(this, var1);
   }

   protected abstract Type getReflectType();

   public int hashCode() {
      return this.getReflectType().hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.getReflectType());
      return var1.toString();
   }

   public static final class Factory {
      private Factory() {
      }

      // $FF: synthetic method
      public Factory(DefaultConstructorMarker var1) {
         this();
      }

      public final ReflectJavaType create(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         boolean var2 = var1 instanceof Class;
         ReflectJavaType var4;
         if (var2) {
            Class var3 = (Class)var1;
            if (var3.isPrimitive()) {
               var4 = (ReflectJavaType)(new ReflectJavaPrimitiveType(var3));
               return var4;
            }
         }

         if (var1 instanceof GenericArrayType || var2 && ((Class)var1).isArray()) {
            var4 = (ReflectJavaType)(new ReflectJavaArrayType(var1));
         } else if (var1 instanceof WildcardType) {
            var4 = (ReflectJavaType)(new ReflectJavaWildcardType((WildcardType)var1));
         } else {
            var4 = (ReflectJavaType)(new ReflectJavaClassifierType(var1));
         }

         return var4;
      }
   }
}
