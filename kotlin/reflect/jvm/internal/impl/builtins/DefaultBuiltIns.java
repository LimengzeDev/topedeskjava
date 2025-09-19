package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class DefaultBuiltIns extends KotlinBuiltIns {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final DefaultBuiltIns Instance = new DefaultBuiltIns(false, 1, (DefaultConstructorMarker)null);

   public DefaultBuiltIns() {
      this(false, 1, (DefaultConstructorMarker)null);
   }

   public DefaultBuiltIns(boolean var1) {
      super((StorageManager)(new LockBasedStorageManager("DefaultBuiltIns")));
      if (var1) {
         this.createBuiltInsModule(false);
      }

   }

   // $FF: synthetic method
   public DefaultBuiltIns(boolean var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      this(var1);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final DefaultBuiltIns getInstance() {
         return DefaultBuiltIns.Instance;
      }
   }
}
