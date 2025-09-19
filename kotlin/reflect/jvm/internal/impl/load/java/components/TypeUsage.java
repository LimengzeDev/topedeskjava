package kotlin.reflect.jvm.internal.impl.load.java.components;

public enum TypeUsage {
   private static final TypeUsage[] $VALUES;
   COMMON,
   SUPERTYPE;

   static {
      TypeUsage var0 = new TypeUsage("SUPERTYPE", 0);
      SUPERTYPE = var0;
      TypeUsage var1 = new TypeUsage("COMMON", 1);
      COMMON = var1;
      $VALUES = new TypeUsage[]{var0, var1};
   }
}
