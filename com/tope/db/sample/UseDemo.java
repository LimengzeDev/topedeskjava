package com.tope.db.sample;

import com.tope.db.TpDatabaseHelper;
import com.tope.db.core.IDbAccess;
import com.tope.db.dao.EntityDao;
import com.tope.db.tables.Entity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0003\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"},
   d2 = {"Lcom/tope/db/sample/UseDemo;", "", "()V", "call", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exeSQL", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class UseDemo {
   public final Object call(Continuation<? super Unit> var1) {
      Object var6;
      label34: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var6 = var3;
               break label34;
            }
         }

         var6 = new ContinuationImpl(this, var1) {
            Object L$0;
            int label;
            Object result;
            final UseDemo this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.call(this);
            }
         };
      }

      EntityDao var9;
      label29: {
         Object var8 = ((<undefinedtype>)var6).result;
         Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var6).label;
         if (var2 != 0) {
            if (var2 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            UseDemo var7 = (UseDemo)((<undefinedtype>)var6).L$0;
            ResultKt.throwOnFailure(var8);
            var6 = var8;
         } else {
            ResultKt.throwOnFailure(var8);
            IDbAccess var5 = TpDatabaseHelper.Companion.getInstance();
            if (var5 == null) {
               var9 = null;
               break label29;
            }

            KClass var10 = Reflection.getOrCreateKotlinClass(EntityDao.class);
            ((<undefinedtype>)var6).L$0 = this;
            ((<undefinedtype>)var6).label = 1;
            var8 = var5.dao(var10, (Continuation)var6);
            var6 = var8;
            if (var8 == var4) {
               return var4;
            }
         }

         var9 = (EntityDao)var6;
      }

      if (var9 != null) {
         var9.insertEntity(new Entity(1, "张三"));
      }

      return Unit.INSTANCE;
   }

   public final void exeSQL() {
      IDbAccess var1 = TpDatabaseHelper.Companion.getInstance();
      if (var1 != null) {
         Unit var10000 = (Unit)IDbAccess.DefaultImpls.exeSQL$default(var1, "select * from user", (Object[])null, (Function1)null.INSTANCE, 2, (Object)null);
      }

   }
}
