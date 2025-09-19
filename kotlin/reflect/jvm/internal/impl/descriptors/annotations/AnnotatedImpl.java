package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

public class AnnotatedImpl implements Annotated {
   private final Annotations annotations;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 1) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 1) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1) {
         var3[0] = "annotations";
      } else {
         var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
      }

      if (var0 != 1) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
      } else {
         var3[1] = "getAnnotations";
      }

      if (var0 != 1) {
         var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public AnnotatedImpl(Annotations var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.annotations = var1;
   }

   public Annotations getAnnotations() {
      Annotations var1 = this.annotations;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }
}
