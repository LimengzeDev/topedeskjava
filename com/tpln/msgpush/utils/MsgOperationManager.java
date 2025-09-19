package com.tpln.msgpush.utils;

import com.tpln.core.storage.TPSKV;
import com.tpln.msgpush.dao.MsgPushItemDao;
import com.tpln.msgpush.db.MsgPushDbHelper;
import com.tpln.msgpush.entity.MsgPushItemEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0007\u001a\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0013\u0010\n\u001a\u0004\u0018\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u001c\u0010\u0003\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"},
   d2 = {"Lcom/tpln/msgpush/utils/MsgOperationManager;", "", "()V", "msgList", "Ljava/lang/ref/WeakReference;", "", "Lcom/tpln/msgpush/entity/MsgPushItemEntity;", "checkMsgListAsync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAllMsg", "deleteMsgItem", "", "msgPushItemEntity", "(Lcom/tpln/msgpush/entity/MsgPushItemEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMsgList", "getNewData", "insertMsgItem", "updateList", "newEntity", "updateMsgItem", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgOperationManager {
   public static final MsgOperationManager INSTANCE = new MsgOperationManager();
   private static WeakReference<List<MsgPushItemEntity>> msgList;

   private MsgOperationManager() {
   }

   private final Object checkMsgListAsync(Continuation<? super Unit> var1) {
      Object var2 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         private Object L$0;
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Object var9 = null;
            MsgPushItemDao var8;
            List var13;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var8 = (MsgPushItemDao)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var11 = (CoroutineScope)this.L$0;
               WeakReference var12 = MsgOperationManager.msgList;
               if (var12 != null) {
                  var13 = (List)var12.get();
               } else {
                  var13 = null;
               }

               if (var13 != null) {
                  var12 = MsgOperationManager.msgList;
                  boolean var3 = false;
                  boolean var14 = var3;
                  if (var12 != null) {
                     var13 = (List)var12.get();
                     var14 = var3;
                     if (var13 != null) {
                        var14 = var3;
                        if (var13.isEmpty()) {
                           var14 = true;
                        }
                     }
                  }

                  if (!var14) {
                     return Unit.INSTANCE;
                  }
               }

               long var4 = System.currentTimeMillis();
               long var6 = (long)259200000;
               var8 = MsgPushDbHelper.Companion.getHelper().getMsgPushItemDao();
               Deferred var15 = BuildersKt.async$default(var11, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var8, var4 - var6, (Continuation)null) {
                  final MsgPushItemDao $db;
                  final long $threeDaysAgo;
                  int label;

                  {
                     this.$db = var1;
                     this.$threeDaysAgo = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$db, this.$threeDaysAgo, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        MsgPushItemDao var2 = this.$db;
                        Unit var3;
                        if (var2 != null) {
                           var2.deleteOldMsg(this.$threeDaysAgo);
                           var3 = Unit.INSTANCE;
                        } else {
                           var3 = null;
                        }

                        return var3;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               }), 3, (Object)null);
               Continuation var17 = (Continuation)this;
               this.L$0 = var8;
               this.label = 1;
               if (var15.await(var17) == var10) {
                  return var10;
               }
            }

            var13 = (List)var9;
            if (var8 != null) {
               var13 = var8.getMsgPushItems(TPSKV.INSTANCE.getStudentId());
            }

            MsgOperationManager var16 = MsgOperationManager.INSTANCE;
            MsgOperationManager.msgList = new WeakReference(var13);
            return Unit.INSTANCE;
         }
      }), var1);
      return var2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var2 : Unit.INSTANCE;
   }

   public final Object deleteAllMsg(Continuation<? super Unit> var1) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgPushItemDao var2 = MsgPushDbHelper.Companion.getHelper().getMsgPushItemDao();
               if (var2 != null) {
                  var2.deleteAllMsgPushItems(TPSKV.INSTANCE.getStudentId());
               }

               WeakReference var3 = MsgOperationManager.msgList;
               Unit var4;
               if (var3 != null) {
                  var3.clear();
                  var4 = Unit.INSTANCE;
               } else {
                  var4 = null;
               }

               return var4;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var1);
   }

   public final Object deleteMsgItem(MsgPushItemEntity var1, Continuation<? super Boolean> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(var1, (Continuation)null) {
         final MsgPushItemEntity $msgPushItemEntity;
         int label;

         {
            this.$msgPushItemEntity = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$msgPushItemEntity, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgPushItemDao var2 = MsgPushDbHelper.Companion.getHelper().getMsgPushItemDao();
               if (var2 != null) {
                  var2.deleteMsgPushItem(this.$msgPushItemEntity);
               }

               WeakReference var3 = MsgOperationManager.msgList;
               Boolean var5;
               if (var3 != null) {
                  List var4 = (List)var3.get();
                  if (var4 != null) {
                     var5 = Boxing.boxBoolean(var4.remove(this.$msgPushItemEntity));
                     return var5;
                  }
               }

               var5 = null;
               return var5;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var2);
   }

   public final Object getMsgList(Continuation<? super List<MsgPushItemEntity>> var1) {
      Object var6;
      label23: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var6 = var3;
               break label23;
            }
         }

         var6 = new ContinuationImpl(this, var1) {
            int label;
            Object result;
            final MsgOperationManager this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.getMsgList((Continuation)this);
            }
         };
      }

      Object var7 = ((<undefinedtype>)var6).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var6).label;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         ResultKt.throwOnFailure(var7);
         var6 = var7;
      } else {
         ResultKt.throwOnFailure(var7);
         CoroutineContext var8 = (CoroutineContext)Dispatchers.getIO();
         Function2 var5 = (Function2)(new Function2<CoroutineScope, Continuation<? super List<MsgPushItemEntity>>, Object>((Continuation)null) {
            int label;

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super List<MsgPushItemEntity>> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  MsgOperationManager var5 = MsgOperationManager.INSTANCE;
                  Continuation var4 = (Continuation)this;
                  this.label = 1;
                  if (var5.checkMsgListAsync(var4) == var3) {
                     return var3;
                  }
               }

               WeakReference var6 = MsgOperationManager.msgList;
               List var7;
               if (var6 != null) {
                  var7 = (List)var6.get();
               } else {
                  var7 = null;
               }

               List var8 = var7;
               if (var7 == null) {
                  var8 = (List)(new ArrayList());
               }

               return var8;
            }
         });
         ((<undefinedtype>)var6).label = 1;
         var7 = BuildersKt.withContext(var8, var5, (Continuation)var6);
         var6 = var7;
         if (var7 == var4) {
            return var4;
         }
      }

      Intrinsics.checkNotNullExpressionValue(var6, "withContext(Dispatchers.… ?: mutableListOf()\n    }");
      return var6;
   }

   public final Object getNewData(Continuation<? super MsgPushItemEntity> var1) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super MsgPushItemEntity>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super MsgPushItemEntity> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgPushItemDao var2 = MsgPushDbHelper.Companion.getHelper().getMsgPushItemDao();
               MsgPushItemEntity var3;
               if (var2 != null) {
                  var3 = var2.getNewInsertedItem(TPSKV.INSTANCE.getStudentId());
               } else {
                  var3 = null;
               }

               return var3;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var1);
   }

   public final Object insertMsgItem(MsgPushItemEntity var1, Continuation<? super Unit> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final MsgPushItemEntity $msgPushItemEntity;
         private Object L$0;
         int label;

         {
            this.$msgPushItemEntity = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$msgPushItemEntity, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               Deferred var5 = BuildersKt.async$default((CoroutineScope)this.L$0, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(MsgPushDbHelper.Companion.getHelper().getMsgPushItemDao(), this.$msgPushItemEntity, (Continuation)null) {
                  final MsgPushItemDao $db;
                  final MsgPushItemEntity $msgPushItemEntity;
                  int label;

                  {
                     this.$db = var1;
                     this.$msgPushItemEntity = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$db, this.$msgPushItemEntity, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        MsgPushItemDao var2 = this.$db;
                        Unit var3;
                        if (var2 != null) {
                           var2.insertMsgPushItem(this.$msgPushItemEntity);
                           var3 = Unit.INSTANCE;
                        } else {
                           var3 = null;
                        }

                        return var3;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               }), 3, (Object)null);
               Continuation var3 = (Continuation)this;
               this.label = 1;
               Object var6 = var5.await(var3);
               var1 = var6;
               if (var6 == var4) {
                  return var4;
               }
            }

            return var1;
         }
      }), var2);
   }

   public final void updateList(MsgPushItemEntity var1) {
      if (var1 != null) {
         WeakReference var2 = msgList;
         if (var2 != null) {
            List var3 = (List)var2.get();
            if (var3 != null) {
               var3.add(var1);
            }
         }
      }

   }

   public final Object updateMsgItem(MsgPushItemEntity var1, Continuation<? super Unit> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final MsgPushItemEntity $msgPushItemEntity;
         int label;

         {
            this.$msgPushItemEntity = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$msgPushItemEntity, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgPushItemDao var2 = MsgPushDbHelper.Companion.getHelper().getMsgPushItemDao();
               Unit var3;
               if (var2 != null) {
                  var2.updateMsgPushItem(this.$msgPushItemEntity);
                  var3 = Unit.INSTANCE;
               } else {
                  var3 = null;
               }

               return var3;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var2);
   }
}
