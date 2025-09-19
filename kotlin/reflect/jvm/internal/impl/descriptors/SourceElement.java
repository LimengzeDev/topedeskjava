package kotlin.reflect.jvm.internal.impl.descriptors;

public interface SourceElement {
   SourceElement NO_SOURCE = new SourceElement() {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1", "getContainingFile"));
      }

      public SourceFile getContainingFile() {
         SourceFile var1 = SourceFile.NO_SOURCE_FILE;
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         return var1;
      }

      public String toString() {
         return "NO_SOURCE";
      }
   };

   SourceFile getContainingFile();
}
