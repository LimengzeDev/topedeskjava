package com.tope.db.core;

import android.database.Cursor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J)\u0010\u0004\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\bH¦@ø\u0001\u0000¢\u0006\u0002\u0010\tJC\u0010\n\u001a\u0002H\u0005\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u0002H\u00050\u0010H&¢\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"},
   d2 = {"Lcom/tope/db/core/IDbAccess;", "", "close", "", "dao", "T", "Lcom/tope/db/core/IDao;", "daoImpl", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exeSQL", "sql", "", "args", "", "result", "Lkotlin/Function1;", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public interface IDbAccess {
   void close();

   <T extends IDao> Object dao(KClass<T> var1, Continuation<? super T> var2);

   <T> T exeSQL(String var1, Object[] var2, Function1<? super Cursor, ? extends T> var3);

   @Metadata(
      bv = {1, 0, 3},
      k = 3,
      mv = {1, 4, 0}
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static Object exeSQL$default(IDbAccess var0, String var1, Object[] var2, Function1 var3, int var4, Object var5) {
         if (var5 == null) {
            if ((var4 & 2) != 0) {
               var2 = null;
               Object[] var6 = (Object[])null;
            }

            return var0.exeSQL(var1, var2, var3);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exeSQL");
         }
      }
   }
}
