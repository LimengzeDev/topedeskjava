package androidx.room.util;

public class SneakyThrow {
   private SneakyThrow() {
   }

   public static void reThrow(Exception var0) {
      sneakyThrow(var0);
   }

   private static <E extends Throwable> void sneakyThrow(Throwable var0) throws E {
      throw var0;
   }
}
