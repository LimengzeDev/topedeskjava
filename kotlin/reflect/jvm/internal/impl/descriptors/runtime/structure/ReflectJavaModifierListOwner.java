package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Modifier;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner;

public interface ReflectJavaModifierListOwner extends JavaModifierListOwner {
   int getModifiers();

   public static final class DefaultImpls {
      public static Visibility getVisibility(ReflectJavaModifierListOwner var0) {
         int var1 = var0.getModifiers();
         Visibility var2;
         if (Modifier.isPublic(var1)) {
            var2 = (Visibility)Visibilities.Public.INSTANCE;
         } else if (Modifier.isPrivate(var1)) {
            var2 = (Visibility)Visibilities.Private.INSTANCE;
         } else if (Modifier.isProtected(var1)) {
            if (Modifier.isStatic(var1)) {
               var2 = (Visibility)JavaVisibilities.ProtectedStaticVisibility.INSTANCE;
            } else {
               var2 = (Visibility)JavaVisibilities.ProtectedAndPackage.INSTANCE;
            }
         } else {
            var2 = (Visibility)JavaVisibilities.PackageVisibility.INSTANCE;
         }

         return var2;
      }

      public static boolean isAbstract(ReflectJavaModifierListOwner var0) {
         return Modifier.isAbstract(var0.getModifiers());
      }

      public static boolean isFinal(ReflectJavaModifierListOwner var0) {
         return Modifier.isFinal(var0.getModifiers());
      }

      public static boolean isStatic(ReflectJavaModifierListOwner var0) {
         return Modifier.isStatic(var0.getModifiers());
      }
   }
}
