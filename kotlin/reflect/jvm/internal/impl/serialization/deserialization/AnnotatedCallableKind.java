package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

public enum AnnotatedCallableKind {
   private static final AnnotatedCallableKind[] $VALUES;
   FUNCTION,
   PROPERTY,
   PROPERTY_GETTER,
   PROPERTY_SETTER;

   static {
      AnnotatedCallableKind var1 = new AnnotatedCallableKind("FUNCTION", 0);
      FUNCTION = var1;
      AnnotatedCallableKind var2 = new AnnotatedCallableKind("PROPERTY", 1);
      PROPERTY = var2;
      AnnotatedCallableKind var3 = new AnnotatedCallableKind("PROPERTY_GETTER", 2);
      PROPERTY_GETTER = var3;
      AnnotatedCallableKind var0 = new AnnotatedCallableKind("PROPERTY_SETTER", 3);
      PROPERTY_SETTER = var0;
      $VALUES = new AnnotatedCallableKind[]{var1, var2, var3, var0};
   }
}
