package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface ListBasedJavaAnnotationOwner extends JavaAnnotationOwner {
   public static final class DefaultImpls {
      public static JavaAnnotation findAnnotation(ListBasedJavaAnnotationOwner var0, FqName var1) {
         Intrinsics.checkNotNullParameter(var1, "fqName");
         Iterator var5 = ((Iterable)var0.getAnnotations()).iterator();

         Object var7;
         while(true) {
            boolean var2 = var5.hasNext();
            var7 = null;
            Object var4 = null;
            if (!var2) {
               break;
            }

            Object var3 = var5.next();
            ClassId var6 = ((JavaAnnotation)var3).getClassId();
            FqName var8 = (FqName)var4;
            if (var6 != null) {
               var8 = var6.asSingleFqName();
            }

            if (Intrinsics.areEqual(var8, var1)) {
               var7 = var3;
               break;
            }
         }

         return (JavaAnnotation)var7;
      }
   }
}
