package kotlin.reflect.jvm.internal.impl.descriptors;

public enum ClassKind {
   private static final ClassKind[] $VALUES = $values();
   ANNOTATION_CLASS("annotation class"),
   CLASS("class"),
   ENUM_CLASS("enum class"),
   ENUM_ENTRY((String)null),
   INTERFACE("interface"),
   OBJECT("object");

   private final String codeRepresentation;

   // $FF: synthetic method
   private static final ClassKind[] $values() {
      return new ClassKind[]{CLASS, INTERFACE, ENUM_CLASS, ENUM_ENTRY, ANNOTATION_CLASS, OBJECT};
   }

   private ClassKind(String var3) {
      this.codeRepresentation = var3;
   }

   public final boolean isSingleton() {
      boolean var1;
      if (this != OBJECT && this != ENUM_ENTRY) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
