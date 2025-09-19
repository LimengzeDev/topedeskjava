package net.bytebuddy.agent;

import java.lang.instrument.Instrumentation;
import net.bytebuddy.agent.utility.nullability.MaybeNull;

public class Installer {
   @MaybeNull
   private static volatile Instrumentation instrumentation;

   private Installer() {
      throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
   }

   public static void agentmain(String var0, Instrumentation var1) {
      instrumentation = var1;
   }

   public static Instrumentation getInstrumentation() {
      // $FF: Couldn't be decompiled
   }

   public static void premain(String var0, Instrumentation var1) {
      instrumentation = var1;
   }
}
