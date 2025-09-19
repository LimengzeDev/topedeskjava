package kotlin.reflect.jvm.internal;

class Util {
   public static Object getEnumConstantByName(Class<? extends Enum<?>> var0, String var1) {
      return Enum.valueOf(var0, var1);
   }
}
