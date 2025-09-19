package com.tope.db.sample;

import android.util.Log;
import com.tope.db.TpDatabaseHelper;
import com.tope.db.core.IDbAccess;
import com.tope.db.dao.AppDao;
import com.tope.db.dao.SensorsDao;
import com.tpln.core.utils.gson.JsonUtil;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u0006"},
   d2 = {"Lcom/tope/db/sample/SensorsDemo;", "", "()V", "exeSQL", "", "testSensor", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class SensorsDemo {
   public final void exeSQL() {
      IDbAccess var1 = TpDatabaseHelper.Companion.getInstance();
      if (var1 != null) {
         Unit var10000 = (Unit)IDbAccess.DefaultImpls.exeSQL$default(var1, "select * from sensors_db", (Object[])null, (Function1)null.INSTANCE, 2, (Object)null);
      }

   }

   public final void testSensor() {
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         int label;
         private CoroutineScope p$;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               CoroutineScope var3 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var5 = this.p$;
               IDbAccess var6 = TpDatabaseHelper.Companion.getInstance();
               if (var6 == null) {
                  return Unit.INSTANCE;
               }

               KClass var8 = Reflection.getOrCreateKotlinClass(SensorsDao.class);
               this.L$0 = var5;
               this.label = 1;
               Object var9 = var6.dao(var8, this);
               var1 = var9;
               if (var9 == var4) {
                  return var4;
               }
            }

            SensorsDao var7 = (SensorsDao)var1;
            if (var7 != null) {
               var7.delete(SensorsDao.DefaultImpls.getSensorsLimit$default(var7, 0, 1, (Object)null));
               StringBuilder var10 = new StringBuilder();
               var10.append("====== ");
               var10.append(JsonUtil.INSTANCE.toJson(Boxing.boxInt(SensorsDao.DefaultImpls.toBeUploadCount$default(var7, 0, 1, (Object)null))));
               Log.v("======", var10.toString());
               var10 = new StringBuilder();
               var10.append("====== ");
               var10.append(JsonUtil.INSTANCE.toJson(SensorsDao.DefaultImpls.getSensorsLimit$default(var7, 0, 1, (Object)null)));
               Log.v("======", var10.toString());
            }

            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         int label;
         private CoroutineScope p$;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "completion");
            Function2 var3 = new <anonymous constructor>(var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            CoroutineScope var3;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var3 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = this.p$;
               IDbAccess var5 = TpDatabaseHelper.Companion.getInstance();
               if (var5 == null) {
                  return Unit.INSTANCE;
               }

               KClass var6 = Reflection.getOrCreateKotlinClass(AppDao.class);
               this.L$0 = var3;
               this.label = 1;
               Object var8 = var5.dao(var6, this);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            AppDao var7 = (AppDao)var1;
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }
}
