package kotlin.reflect.jvm.internal.impl.incremental.components;

import kotlin.jvm.internal.Intrinsics;

public interface LookupTracker {
   boolean getRequiresPosition();

   void record(String var1, Position var2, String var3, ScopeKind var4, String var5);

   public static final class DO_NOTHING implements LookupTracker {
      public static final DO_NOTHING INSTANCE = new DO_NOTHING();

      private DO_NOTHING() {
      }

      public boolean getRequiresPosition() {
         return false;
      }

      public void record(String var1, Position var2, String var3, ScopeKind var4, String var5) {
         Intrinsics.checkNotNullParameter(var1, "filePath");
         Intrinsics.checkNotNullParameter(var2, "position");
         Intrinsics.checkNotNullParameter(var3, "scopeFqName");
         Intrinsics.checkNotNullParameter(var4, "scopeKind");
         Intrinsics.checkNotNullParameter(var5, "name");
      }
   }
}
