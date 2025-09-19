package kotlin.reflect.jvm.internal.impl.load.java.components;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaResolverCache {
   JavaResolverCache EMPTY = new JavaResolverCache() {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         switch (var0) {
            case 1:
               var1[0] = "member";
               break;
            case 2:
            case 4:
            case 6:
            case 8:
               var1[0] = "descriptor";
               break;
            case 3:
               var1[0] = "element";
               break;
            case 5:
               var1[0] = "field";
               break;
            case 7:
               var1[0] = "javaClass";
               break;
            default:
               var1[0] = "fqName";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
         switch (var0) {
            case 1:
            case 2:
               var1[2] = "recordMethod";
               break;
            case 3:
            case 4:
               var1[2] = "recordConstructor";
               break;
            case 5:
            case 6:
               var1[2] = "recordField";
               break;
            case 7:
            case 8:
               var1[2] = "recordClass";
               break;
            default:
               var1[2] = "getClassResolvedFromSource";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      public ClassDescriptor getClassResolvedFromSource(FqName var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         return null;
      }

      public void recordClass(JavaClass var1, ClassDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         if (var2 == null) {
            $$$reportNull$$$0(8);
         }

      }

      public void recordConstructor(JavaElement var1, ConstructorDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         if (var2 == null) {
            $$$reportNull$$$0(4);
         }

      }

      public void recordField(JavaField var1, PropertyDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

      }

      public void recordMethod(JavaMember var1, SimpleFunctionDescriptor var2) {
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

      }
   };

   ClassDescriptor getClassResolvedFromSource(FqName var1);

   void recordClass(JavaClass var1, ClassDescriptor var2);

   void recordConstructor(JavaElement var1, ConstructorDescriptor var2);

   void recordField(JavaField var1, PropertyDescriptor var2);

   void recordMethod(JavaMember var1, SimpleFunctionDescriptor var2);
}
