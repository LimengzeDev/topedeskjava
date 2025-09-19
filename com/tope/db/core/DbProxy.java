package com.tope.db.core;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.tope.db.comm.DaoLruCache;
import com.tope.db.db.TpDatabase;
import com.tpln.core.utils.L;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\nH\u0016J)\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010JA\u0010\u0011\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0012\u001a\u00020\u00132\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u0014\u0010\u0017\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\u0004\u0012\u0002H\f0\u0018H\u0016¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"},
   d2 = {"Lcom/tope/db/core/DbProxy;", "Lcom/tope/db/core/IDbAccess;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "proxyDb", "Lcom/tope/db/db/TpDatabase;", "checkUpdate", "", "close", "", "dao", "T", "Lcom/tope/db/core/IDao;", "daoImpl", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exeSQL", "sql", "", "args", "", "", "result", "Lkotlin/Function1;", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "isSqlSafe", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class DbProxy implements IDbAccess {
   private TpDatabase proxyDb;

   public DbProxy(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super();
      RoomDatabase.Builder var2 = Room.databaseBuilder(var1.getApplicationContext(), TpDatabase.class, "tp-db");
      var2.addCallback((RoomDatabase.Callback)(new RoomDatabase.Callback(this, var1) {
         final Context $context$inlined;
         final DbProxy this$0;

         {
            this.this$0 = var1;
            this.$context$inlined = var2;
         }

         public void onCreate(SupportSQLiteDatabase var1) {
            Intrinsics.checkNotNullParameter(var1, "db");
            super.onCreate(var1);
         }

         public void onDestructiveMigration(SupportSQLiteDatabase var1) {
            Intrinsics.checkNotNullParameter(var1, "db");
            super.onDestructiveMigration(var1);
            SharedPreferences var2 = this.$context$inlined.getSharedPreferences("db_ver_pref", 0);
            var2.edit().putInt("ver_new_key", var2.getInt("ver_old_key", 0)).apply();
         }

         public void onOpen(SupportSQLiteDatabase var1) {
            Intrinsics.checkNotNullParameter(var1, "db");
            super.onOpen(var1);
         }
      }));
      if (this.checkUpdate(var1)) {
         var2.addMigrations(new Migration[0]);
         var2.fallbackToDestructiveMigration();
      }

      TpDatabase var3 = (TpDatabase)var2.build();
      Intrinsics.checkNotNullExpressionValue(var3, "with(\n            Room.d…        build()\n        }");
      this.proxyDb = var3;
   }

   // $FF: synthetic method
   public static final void access$setProxyDb$p(DbProxy var0, TpDatabase var1) {
      var0.proxyDb = var1;
   }

   private final boolean checkUpdate(Context var1) {
      boolean var4 = false;
      SharedPreferences var5 = var1.getSharedPreferences("db_ver_pref", 0);
      Intrinsics.checkNotNullExpressionValue(var5, "context.getSharedPrefere…EF, Context.MODE_PRIVATE)");
      int var3 = var5.getInt("ver_new_key", 0);
      int var2 = var3;
      if (var3 != 2) {
         var5.edit().putInt("ver_new_key", 2).apply();
         var5.edit().putInt("ver_old_key", var3).apply();
         var2 = var3;
         if (var3 == 0) {
            var2 = 2;
         }
      }

      if (var2 < 2) {
         var4 = true;
      }

      return var4;
   }

   private final boolean isSqlSafe(String var1) {
      return !StringsKt.contains$default((CharSequence)var1, (CharSequence)"DROP", false, 2, (Object)null);
   }

   public void close() {
      this.proxyDb.close();
   }

   public <T extends IDao> Object dao(KClass<T> var1, Continuation<? super T> var2) {
      Object var10;
      label30: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var10 = var4;
               break label30;
            }
         }

         var10 = new ContinuationImpl(this, var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;
            final DbProxy this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.dao((KClass)null, this);
            }
         };
      }

      Object var13 = ((<undefinedtype>)var10).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var10).label;
      Object var11;
      IDao var12;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Ref.ObjectRef var8 = (Ref.ObjectRef)((<undefinedtype>)var10).L$2;
         var1 = (KClass)((<undefinedtype>)var10).L$1;
         DbProxy var9 = (DbProxy)((<undefinedtype>)var10).L$0;
         ResultKt.throwOnFailure(var13);
         var11 = var13;
      } else {
         ResultKt.throwOnFailure(var13);
         SupportSQLiteOpenHelper var14 = this.proxyDb.getOpenHelper();
         Intrinsics.checkNotNullExpressionValue(var14, "proxyDb.openHelper");
         var14.getWritableDatabase();
         Ref.ObjectRef var6 = new Ref.ObjectRef();
         var6.element = Intrinsics.stringPlus(var1.getQualifiedName(), "_Impl");
         IDao var15 = DaoLruCache.INSTANCE.getDao((String)var6.element);
         if (var15 != null) {
            var12 = var15;
            return var12;
         }

         CoroutineContext var7 = (CoroutineContext)Dispatchers.getIO();
         Function2 var16 = (Function2)(new Function2<CoroutineScope, Continuation<? super T>, Object>(this, var6, (Continuation)null) {
            final Ref.ObjectRef $clzName;
            int label;
            private CoroutineScope p$;
            final DbProxy this$0;

            {
               this.this$0 = var1;
               this.$clzName = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Intrinsics.checkNotNullParameter(var2, "completion");
               Function2 var3 = new <anonymous constructor>(this.this$0, this.$clzName, var2);
               var3.p$ = (CoroutineScope)var1;
               return var3;
            }

            public final Object invoke(Object var1, Object var2) {
               return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  var1 = Class.forName((String)this.$clzName.element).getConstructor(RoomDatabase.class).newInstance(this.this$0.proxyDb);
                  Objects.requireNonNull(var1, "null cannot be cast to non-null type T");
                  IDao var2 = (IDao)var1;
                  DaoLruCache.INSTANCE.put((String)this.$clzName.element, var2);
                  return var2;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         });
         ((<undefinedtype>)var10).L$0 = this;
         ((<undefinedtype>)var10).L$1 = var1;
         ((<undefinedtype>)var10).L$2 = var6;
         ((<undefinedtype>)var10).label = 1;
         var10 = BuildersKt.withContext(var7, var16, (Continuation)var10);
         var11 = var10;
         if (var10 == var5) {
            return var5;
         }
      }

      var12 = (IDao)var11;
      return var12;
   }

   public <T> T exeSQL(String var1, Object[] var2, Function1<? super Cursor, ? extends T> var3) {
      Intrinsics.checkNotNullParameter(var1, "sql");
      Intrinsics.checkNotNullParameter(var3, "result");
      Intrinsics.checkNotNullExpressionValue("DbProxy", "DbProxy::class.java.simpleName");
      StringBuilder var4 = new StringBuilder();
      var4.append("SQL: ");
      var4.append(var1);
      L.dl("DbProxy", var4.toString());
      Object var5;
      if (this.isSqlSafe(var1)) {
         var5 = var3.invoke(this.proxyDb.query(var1, var2));
      } else {
         var5 = var3.invoke((Object)null);
      }

      return var5;
   }
}
