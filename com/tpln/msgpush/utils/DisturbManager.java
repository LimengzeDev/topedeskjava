package com.tpln.msgpush.utils;

import com.tpln.core.storage.TPSKV;
import com.tpln.msgpush.dao.MsgDisturbDao;
import com.tpln.msgpush.db.MsgPushDbHelper;
import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.entity.DisturbUserEntity;
import com.tpln.msgpush.exts.TpskvExtKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0011\u0010\u001c\u001a\u00020\u0010H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u001b\u0010\u001d\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u0019\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u00020\u0016H\u0002J\u0019\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020%H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010&J\u000e\u0010'\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007J\u0019\u0010(\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\u0019\u0010)\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001b\u0010*\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"},
   d2 = {"Lcom/tpln/msgpush/utils/DisturbManager;", "", "()V", "MAX_NOTIFICATIONS_PER_MINUTE", "", "disturbUsers", "", "", "getDisturbUsers", "()Ljava/util/List;", "disturbUsers$delegate", "Lkotlin/Lazy;", "lastMinuteTimestamp", "", "notificationCount", "calculationTimes", "", "deleteDisturbTime", "disturbTime", "Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "(Lcom/tpln/msgpush/entity/DisturbTimeEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDisturbUser", "", "userId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllDisturbTime", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNewDisturbData", "initDisturbTime", "insertDisturbTime", "insertDisturbUser", "disturbUser", "Lcom/tpln/msgpush/entity/DisturbUserEntity;", "(Lcom/tpln/msgpush/entity/DisturbUserEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDisturbMinuteTimes", "isDisturbTime", "currentTime", "Ljava/util/Calendar;", "(Ljava/util/Calendar;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isDisturbUser", "isInDisturb", "isRepeat", "updateDisturbTime", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbManager {
   public static final DisturbManager INSTANCE = new DisturbManager();
   private static final int MAX_NOTIFICATIONS_PER_MINUTE = 3;
   private static final Lazy disturbUsers$delegate;
   private static long lastMinuteTimestamp;
   private static int notificationCount = 1;

   static {
      disturbUsers$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   private DisturbManager() {
   }

   // $FF: synthetic method
   public static final Object access$isDisturbTime(DisturbManager var0, Calendar var1, Continuation var2) {
      return var0.isDisturbTime(var1, var2);
   }

   private final List<String> getDisturbUsers() {
      return (List)disturbUsers$delegate.getValue();
   }

   private final boolean isDisturbMinuteTimes() {
      boolean var1;
      if (notificationCount > 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private final Object isDisturbTime(Calendar var1, Continuation<? super Boolean> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(var1, (Continuation)null) {
         final Calendar $currentTime;
         int label;

         {
            this.$currentTime = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$currentTime, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
               int var3;
               int var4;
               List var13;
               label60: {
                  ResultKt.throwOnFailure(var1);
                  var3 = this.$currentTime.get(11) * 60 + this.$currentTime.get(12);
                  var4 = this.$currentTime.get(7) - 1;
                  MsgDisturbDao var12 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
                  if (var12 != null) {
                     List var11 = var12.getEnabledDisturbTimes();
                     var13 = var11;
                     if (var11 != null) {
                        break label60;
                     }
                  }

                  var13 = (List)(new ArrayList());
               }

               Iterator var14 = var13.iterator();

               boolean var2;
               long var5;
               long var9;
               DisturbTimeEntity var15;
               do {
                  label53:
                  do {
                     do {
                        if (!var14.hasNext()) {
                           return Boxing.boxBoolean(false);
                        }

                        var15 = (DisturbTimeEntity)var14.next();
                        var5 = var15.getStartTime();
                        long var7 = var15.getEndTime();
                        if (var7 < var5) {
                           var9 = (long)var3;
                           if (0L <= var9 && var9 <= var7) {
                              var2 = true;
                           } else {
                              var2 = false;
                           }
                           continue label53;
                        }

                        var9 = (long)var3;
                        if (var5 <= var9 && var9 <= var7) {
                           var2 = true;
                        } else {
                           var2 = false;
                        }
                     } while(!var2 || !StringsKt.contains$default((CharSequence)var15.getRepeatDays(), (CharSequence)String.valueOf(var4), false, 2, (Object)null));

                     return Boxing.boxBoolean(true);
                  } while(!var2 && var9 < var5);
               } while(!StringsKt.contains$default((CharSequence)var15.getRepeatDays(), (CharSequence)String.valueOf(var4), false, 2, (Object)null));

               return Boxing.boxBoolean(true);
            }
         }
      }), var2);
   }

   public final void calculationTimes() {
      long var1 = System.currentTimeMillis() / (long)'\uea60';
      if (var1 > lastMinuteTimestamp) {
         notificationCount = 1;
         lastMinuteTimestamp = var1;
      } else {
         ++notificationCount;
      }

   }

   public final Object deleteDisturbTime(DisturbTimeEntity var1, Continuation<? super Unit> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final DisturbTimeEntity $disturbTime;
         int label;

         {
            this.$disturbTime = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$disturbTime, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               Unit var3;
               if (var2 != null) {
                  var2.deleteDisturbTime(this.$disturbTime);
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

   public final Object deleteDisturbUser(String var1, Continuation<? super Boolean> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(var1, (Continuation)null) {
         final String $userId;
         int label;

         {
            this.$userId = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$userId, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               if (var2 != null) {
                  var2.deleteDisturbUserByUserId(this.$userId);
               }

               return Boxing.boxBoolean(DisturbManager.INSTANCE.getDisturbUsers().remove(this.$userId));
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var2);
   }

   public final Object getAllDisturbTime(Continuation<? super List<DisturbTimeEntity>> var1) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super List<DisturbTimeEntity>>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super List<DisturbTimeEntity>> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var3 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               List var4;
               if (var3 != null) {
                  List var2 = var3.getAllDisturbTimes();
                  var4 = var2;
                  if (var2 != null) {
                     return var4;
                  }
               }

               var4 = (List)(new ArrayList());
               return var4;
            }
         }
      }), var1);
   }

   public final Object getNewDisturbData(Continuation<? super DisturbTimeEntity> var1) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super DisturbTimeEntity>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super DisturbTimeEntity> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               DisturbTimeEntity var3;
               if (var2 != null) {
                  var3 = var2.getNewInsertedData();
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

   public final Object initDisturbTime(Continuation<? super Unit> var1) {
      Object var2 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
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
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               List var3;
               if (var2 != null) {
                  var3 = var2.getAllDisturbTimes();
               } else {
                  var3 = null;
               }

               if ((var3 == null || var3.size() == 0) && var2 != null) {
                  var2.insertDisturbTime(new DisturbTimeEntity(0L, 540L, 1080L, "1,2,3,4,5", "周一 周二 周三 周四 周五", false, true, 1, (DefaultConstructorMarker)null));
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var1);
      return var2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var2 : Unit.INSTANCE;
   }

   public final Object insertDisturbTime(DisturbTimeEntity var1, Continuation<? super Unit> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final DisturbTimeEntity $disturbTime;
         int label;

         {
            this.$disturbTime = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$disturbTime, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               Unit var3;
               if (var2 != null) {
                  var2.insertDisturbTime(this.$disturbTime);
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

   public final Object insertDisturbUser(DisturbUserEntity var1, Continuation<? super Boolean> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(var1, (Continuation)null) {
         final DisturbUserEntity $disturbUser;
         int label;

         {
            this.$disturbUser = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$disturbUser, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               if (var2 != null) {
                  var2.insertOrUpdateDisturbUser(this.$disturbUser);
               }

               return Boxing.boxBoolean(DisturbManager.INSTANCE.getDisturbUsers().add(this.$disturbUser.getUserId()));
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var2);
   }

   public final boolean isDisturbUser(String var1) {
      Intrinsics.checkNotNullParameter(var1, "userId");
      return this.getDisturbUsers().contains(var1);
   }

   public final Object isInDisturb(String var1, Continuation<? super Boolean> var2) {
      Calendar var3 = Calendar.getInstance();
      if (!TpskvExtKt.getDisturbAll(TPSKV.INSTANCE) && !this.isDisturbMinuteTimes() && !this.isDisturbUser(var1)) {
         Intrinsics.checkNotNullExpressionValue(var3, "currentTime");
         return this.isDisturbTime(var3, var2);
      } else {
         return Boxing.boxBoolean(true);
      }
   }

   public final Object isRepeat(DisturbTimeEntity var1, Continuation<? super Boolean> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(var1, (Continuation)null) {
         final DisturbTimeEntity $disturbTime;
         int label;

         {
            this.$disturbTime = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$disturbTime, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Boolean> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var4 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               boolean var3 = false;
               int var2;
               if (var4 != null) {
                  var2 = var4.countDuplicateTimes(this.$disturbTime.getStartTime(), this.$disturbTime.getEndTime(), this.$disturbTime.getRepeatDays());
               } else {
                  var2 = 0;
               }

               if (var2 > 0) {
                  var3 = true;
               }

               return Boxing.boxBoolean(var3);
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), var2);
   }

   public final Object updateDisturbTime(DisturbTimeEntity var1, Continuation<? super Unit> var2) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final DisturbTimeEntity $disturbTime;
         int label;

         {
            this.$disturbTime = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$disturbTime, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               MsgDisturbDao var2 = MsgPushDbHelper.Companion.getHelper().getDisturbDao();
               Unit var3;
               if (var2 != null) {
                  var2.updateDisturbTime(this.$disturbTime);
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
