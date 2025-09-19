package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

public final class JvmFlags {
   public static final JvmFlags INSTANCE = new JvmFlags();
   private static final Flags.BooleanFlagField IS_COMPILED_IN_COMPATIBILITY_MODE;
   private static final Flags.BooleanFlagField IS_COMPILED_IN_JVM_DEFAULT_MODE;
   private static final Flags.BooleanFlagField IS_MOVED_FROM_INTERFACE_COMPANION = Flags.FlagField.booleanFirst();

   static {
      Flags.BooleanFlagField var0 = Flags.FlagField.booleanFirst();
      IS_COMPILED_IN_JVM_DEFAULT_MODE = var0;
      IS_COMPILED_IN_COMPATIBILITY_MODE = Flags.FlagField.booleanAfter((Flags.FlagField)var0);
   }

   private JvmFlags() {
   }

   public final Flags.BooleanFlagField getIS_MOVED_FROM_INTERFACE_COMPANION() {
      return IS_MOVED_FROM_INTERFACE_COMPANION;
   }
}
