package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class ReflectJavaAnnotationArgument implements JavaAnnotationArgument {
   public static final Factory Factory = new Factory((DefaultConstructorMarker)null);
   private final Name name;

   private ReflectJavaAnnotationArgument(Name var1) {
      this.name = var1;
   }

   // $FF: synthetic method
   public ReflectJavaAnnotationArgument(Name var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   public Name getName() {
      return this.name;
   }

   public static final class Factory {
      private Factory() {
      }

      // $FF: synthetic method
      public Factory(DefaultConstructorMarker var1) {
         this();
      }

      public final ReflectJavaAnnotationArgument create(Object var1, Name var2) {
         Intrinsics.checkNotNullParameter(var1, "value");
         ReflectJavaAnnotationArgument var3;
         if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(var1.getClass())) {
            var3 = (ReflectJavaAnnotationArgument)(new ReflectJavaEnumValueAnnotationArgument(var2, (Enum)var1));
         } else if (var1 instanceof Annotation) {
            var3 = (ReflectJavaAnnotationArgument)(new ReflectJavaAnnotationAsAnnotationArgument(var2, (Annotation)var1));
         } else if (var1 instanceof Object[]) {
            var3 = (ReflectJavaAnnotationArgument)(new ReflectJavaArrayAnnotationArgument(var2, (Object[])var1));
         } else if (var1 instanceof Class) {
            var3 = (ReflectJavaAnnotationArgument)(new ReflectJavaClassObjectAnnotationArgument(var2, (Class)var1));
         } else {
            var3 = (ReflectJavaAnnotationArgument)(new ReflectJavaLiteralAnnotationArgument(var2, var1));
         }

         return var3;
      }
   }
}
