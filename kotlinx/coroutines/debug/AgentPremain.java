package kotlinx.coroutines.debug;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.debug.internal.AgentInstallationType;
import kotlinx.coroutines.debug.internal.DebugProbesImpl;
import sun.misc.Signal;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lkotlinx/coroutines/debug/AgentPremain;", "", "()V", "enableCreationStackTraces", "", "installSignalHandler", "", "premain", "args", "", "instrumentation", "Ljava/lang/instrument/Instrumentation;", "DebugProbesTransformer", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AgentPremain {
   public static final AgentPremain INSTANCE = new AgentPremain();
   private static final boolean enableCreationStackTraces;

   // $FF: synthetic method
   public static void $r8$lambda$8e1eAWGNJu9vYr96rU9gzKJ_uMQ(Signal var0) {
      installSignalHandler$lambda-1(var0);
   }

   static {
      Object var2 = null;

      Boolean var17;
      Object var18;
      label153: {
         Throwable var10000;
         Result.Companion var1;
         label157: {
            String var16;
            boolean var10001;
            try {
               var1 = Result.Companion;
               var16 = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label157;
            }

            if (var16 == null) {
               var17 = null;
            } else {
               try {
                  var17 = Boolean.parseBoolean(var16);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label157;
               }
            }

            label145:
            try {
               var18 = Result.constructor-impl(var17);
               break label153;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label145;
            }
         }

         Throwable var3 = var10000;
         var1 = Result.Companion;
         var18 = Result.constructor-impl(ResultKt.createFailure(var3));
      }

      if (Result.isFailure-impl(var18)) {
         var18 = var2;
      }

      var17 = (Boolean)var18;
      boolean var0;
      if (var17 == null) {
         var0 = DebugProbesImpl.INSTANCE.getEnableCreationStackTraces();
      } else {
         var0 = var17;
      }

      enableCreationStackTraces = var0;
   }

   private AgentPremain() {
   }

   private final void installSignalHandler() {
      try {
         Signal var1 = new Signal("TRAP");
         Signal.handle(var1, AgentPremain$$ExternalSyntheticLambda0.INSTANCE);
      } finally {
         return;
      }

   }

   private static final void installSignalHandler$lambda_1/* $FF was: installSignalHandler$lambda-1*/(Signal var0) {
      if (DebugProbesImpl.INSTANCE.isInstalled$kotlinx_coroutines_core()) {
         DebugProbesImpl.INSTANCE.dumpCoroutines(System.out);
      } else {
         System.out.println("Cannot perform coroutines dump, debug probes are disabled");
      }

   }

   @JvmStatic
   public static final void premain(String var0, Instrumentation var1) {
      AgentInstallationType.INSTANCE.setInstalledStatically$kotlinx_coroutines_core(true);
      var1.addTransformer((ClassFileTransformer)AgentPremain.DebugProbesTransformer.INSTANCE);
      DebugProbesImpl.INSTANCE.setEnableCreationStackTraces(enableCreationStackTraces);
      DebugProbesImpl.INSTANCE.install();
      INSTANCE.installSignalHandler();
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000e"},
      d2 = {"Lkotlinx/coroutines/debug/AgentPremain$DebugProbesTransformer;", "Ljava/lang/instrument/ClassFileTransformer;", "()V", "transform", "", "loader", "Ljava/lang/ClassLoader;", "className", "", "classBeingRedefined", "Ljava/lang/Class;", "protectionDomain", "Ljava/security/ProtectionDomain;", "classfileBuffer", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DebugProbesTransformer implements ClassFileTransformer {
      public static final DebugProbesTransformer INSTANCE = new DebugProbesTransformer();

      private DebugProbesTransformer() {
      }

      public byte[] transform(ClassLoader var1, String var2, Class<?> var3, ProtectionDomain var4, byte[] var5) {
         if (!Intrinsics.areEqual(var2, "kotlin/coroutines/jvm/internal/DebugProbesKt")) {
            return null;
         } else {
            AgentInstallationType.INSTANCE.setInstalledStatically$kotlinx_coroutines_core(true);
            return ByteStreamsKt.readBytes(var1.getResourceAsStream("DebugProbesKt.bin"));
         }
      }
   }
}
