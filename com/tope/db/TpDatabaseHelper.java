package com.tope.db;

import android.content.Context;
import com.tope.db.core.DbProxy;
import com.tope.db.core.IDbAccess;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"},
   d2 = {"Lcom/tope/db/TpDatabaseHelper;", "", "()V", "Companion", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class TpDatabaseHelper {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static volatile IDbAccess instance;

   // $FF: synthetic method
   public static final IDbAccess access$getInstance$cp() {
      return instance;
   }

   // $FF: synthetic method
   public static final void access$setInstance$cp(IDbAccess var0) {
      instance = var0;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\b\u0010\b\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"},
      d2 = {"Lcom/tope/db/TpDatabaseHelper$Companion;", "", "()V", "instance", "Lcom/tope/db/core/IDbAccess;", "buildDatabase", "context", "Landroid/content/Context;", "getInstance", "database_release"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final IDbAccess buildDatabase(Context var1) {
         return (IDbAccess)(new DbProxy(var1));
      }

      public final IDbAccess getInstance() {
         // $FF: Couldn't be decompiled
      }
   }
}
