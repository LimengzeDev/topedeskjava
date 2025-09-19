package com.tpln.msgpush.utils;

import android.content.Context;
import android.os.Build.VERSION;
import android.provider.Settings;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.msgpush.entity.MsgPushItemEntity;
import com.tpln.msgpush.entity.UserInfo;
import com.tpln.msgpush.exts.TpskvExtKt;
import com.tpln.msgpush.floatview.FloatingBellWindow;
import com.tpln.msgpush.floatview.FloatingMsgWindow;
import com.tpln.msgpush.netty.CommonNettyConnectListener;
import com.tpln.msgpush.netty.MsgNettyRespCallback;
import com.tpln.netty.TpNetty;
import com.tpln.netty.socket.NettyConnectListener;
import com.tpln.netty.socket.SocketResListener;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J \u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0006\u0010\u0017\u001a\u00020\u000fJ\u0006\u0010\u0018\u001a\u00020\u000fJ\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u000fJ\u0010\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u001d\u001a\u00020\u000fJ\u0006\u0010\u001e\u001a\u00020\u000fR\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"},
   d2 = {"Lcom/tpln/msgpush/utils/FloatWindowManager;", "", "()V", "bellWindow", "Ljava/lang/ref/SoftReference;", "Lcom/tpln/msgpush/floatview/FloatingBellWindow;", "mNettyConnectListener", "Lcom/tpln/msgpush/netty/CommonNettyConnectListener;", "mNettyMsgPushRespCallBack", "Lcom/tpln/msgpush/netty/MsgNettyRespCallback;", "getMNettyMsgPushRespCallBack", "()Lcom/tpln/msgpush/netty/MsgNettyRespCallback;", "msgWindow", "Lcom/tpln/msgpush/floatview/FloatingMsgWindow;", "initDisturbData", "", "initMsgPush", "cluster", "", "messageWay", "", "messageDest", "initNetty", "onConfigurationChanged", "onDestroy", "onDestroyMsg", "playAnimation", "receiveMsg", "pushMsg", "showBell", "showMsg", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FloatWindowManager {
   public static final FloatWindowManager INSTANCE = new FloatWindowManager();
   private static volatile SoftReference<FloatingBellWindow> bellWindow;
   private static final CommonNettyConnectListener mNettyConnectListener = new CommonNettyConnectListener();
   private static final MsgNettyRespCallback mNettyMsgPushRespCallBack = new MsgNettyRespCallback();
   private static volatile SoftReference<FloatingMsgWindow> msgWindow;

   private FloatWindowManager() {
   }

   private final void initDisturbData() {
      if (!TpskvExtKt.isInitDisturbData(TPSKV.INSTANCE)) {
         BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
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
                  DisturbManager var5 = DisturbManager.INSTANCE;
                  Continuation var4 = (Continuation)this;
                  this.label = 1;
                  if (var5.initDisturbTime(var4) == var3) {
                     return var3;
                  }
               }

               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
         TpskvExtKt.setInitDisturbData(TPSKV.INSTANCE);
      }

   }

   private final void initNetty(String var1, int var2, int var3) {
      TpNetty.INSTANCE.init(var1, var2, (NettyConnectListener)mNettyConnectListener, var3);
      TpNetty.INSTANCE.addRespListener(var2, (SocketResListener)mNettyMsgPushRespCallBack);
   }

   public final MsgNettyRespCallback getMNettyMsgPushRespCallBack() {
      return mNettyMsgPushRespCallBack;
   }

   public final void initMsgPush(String var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "cluster");
      this.initNetty(var1, var2, var3);
      this.initDisturbData();
      if (VERSION.SDK_INT < 23 || Settings.canDrawOverlays((Context)AppManagerKt.getApplication())) {
         this.showBell();
      }

   }

   public final void onConfigurationChanged() {
      boolean var1;
      SoftReference var2;
      FloatingBellWindow var3;
      label22: {
         var2 = bellWindow;
         var1 = true;
         if (var2 != null) {
            var3 = (FloatingBellWindow)var2.get();
            if (var3 != null && var3.isShowing()) {
               break label22;
            }
         }

         var1 = false;
      }

      if (var1) {
         var2 = bellWindow;
         if (var2 != null) {
            var3 = (FloatingBellWindow)var2.get();
            if (var3 != null) {
               var3.onConfigurationChanged();
            }
         }
      }

   }

   public final void onDestroy() {
      TpNetty.INSTANCE.logOut();
      TpNetty.INSTANCE.removeRespListener(13, (SocketResListener)mNettyMsgPushRespCallBack);
      SoftReference var1 = msgWindow;
      if (var1 != null) {
         FloatingMsgWindow var2 = (FloatingMsgWindow)var1.get();
         if (var2 != null) {
            var2.onDestroy();
         }
      }

      var1 = bellWindow;
      if (var1 != null) {
         FloatingBellWindow var3 = (FloatingBellWindow)var1.get();
         if (var3 != null) {
            var3.onDestroy();
         }
      }

      var1 = msgWindow;
      if (var1 != null) {
         var1.clear();
      }

      var1 = bellWindow;
      if (var1 != null) {
         var1.clear();
      }

      msgWindow = null;
      bellWindow = null;
   }

   public final void onDestroyMsg() {
      SoftReference var1 = msgWindow;
      if (var1 != null) {
         FloatingMsgWindow var2 = (FloatingMsgWindow)var1.get();
         if (var2 != null) {
            var2.onDestroy();
         }
      }

      var1 = msgWindow;
      if (var1 != null) {
         var1.clear();
      }

      msgWindow = null;
   }

   public final void playAnimation() {
      SoftReference var3 = bellWindow;
      boolean var2 = false;
      boolean var1 = var2;
      FloatingBellWindow var4;
      if (var3 != null) {
         var4 = (FloatingBellWindow)var3.get();
         var1 = var2;
         if (var4 != null) {
            var1 = var2;
            if (!var4.isShowing()) {
               var1 = true;
            }
         }
      }

      if (var1) {
         this.showBell();
      }

      var3 = bellWindow;
      if (var3 != null) {
         var4 = (FloatingBellWindow)var3.get();
         if (var4 != null) {
            var4.play();
         }
      }

   }

   public final void receiveMsg(String var1) {
      if (var1 != null && JsonUtil.INSTANCE.isJson(var1)) {
         BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
            final String $it;
            private Object L$0;
            Object L$1;
            int label;

            {
               this.$it = var1;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Function2 var3 = new <anonymous constructor>(this.$it, var2);
               var3.L$0 = var1;
               return (Continuation)var3;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               boolean var3;
               MsgPushItemEntity var4;
               Object var5;
               Object var7;
               boolean var13;
               SoftReference var14;
               label115: {
                  String var6;
                  MsgPushItemEntity var10;
                  label106: {
                     String var15;
                     MsgPushItemEntity var17;
                     label95: {
                        var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        var3 = false;
                        String var11;
                        switch (var2) {
                           case 0:
                              ResultKt.throwOnFailure(var1);
                              CoroutineScope var20 = (CoroutineScope)this.L$0;
                              var17 = (MsgPushItemEntity)JsonUtil.INSTANCE.fromJson(this.$it, MsgPushItemEntity.class);
                              if (var17 == null) {
                                 return Unit.INSTANCE;
                              }

                              label83: {
                                 UserInfo var12 = var17.getUserInfo();
                                 if (var12 != null) {
                                    var15 = var12.getSourceUserId();
                                    var11 = var15;
                                    if (var15 != null) {
                                       break label83;
                                    }
                                 }

                                 var11 = "";
                              }

                              Deferred var18 = BuildersKt.async$default(var20, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var17, (Continuation)null) {
                                 final MsgPushItemEntity $entity;
                                 int label;

                                 {
                                    this.$entity = var1;
                                 }

                                 public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                    return (Continuation)(new <anonymous constructor>(this.$entity, var2));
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
                                       MsgOperationManager var6 = MsgOperationManager.INSTANCE;
                                       MsgPushItemEntity var3 = this.$entity;
                                       Continuation var5 = (Continuation)this;
                                       this.label = 1;
                                       Object var7 = var6.insertMsgItem(var3, var5);
                                       var1 = var7;
                                       if (var7 == var4) {
                                          return var4;
                                       }
                                    }

                                    return var1;
                                 }
                              }), 3, (Object)null);
                              this.L$0 = var17;
                              this.L$1 = var11;
                              this.label = 1;
                              if (var18.await(this) == var7) {
                                 return var7;
                              }
                              break;
                           case 1:
                              var15 = (String)this.L$1;
                              var17 = (MsgPushItemEntity)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              var11 = var15;
                              break;
                           case 2:
                              var15 = (String)this.L$1;
                              var17 = (MsgPushItemEntity)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              break label95;
                           case 3:
                              var6 = (String)this.L$1;
                              var4 = (MsgPushItemEntity)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              var10 = var4;
                              break label106;
                           case 4:
                              var4 = (MsgPushItemEntity)this.L$0;
                              ResultKt.throwOnFailure(var1);
                              var5 = var1;
                              break label115;
                           case 5:
                           case 6:
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        MsgOperationManager var19 = MsgOperationManager.INSTANCE;
                        this.L$0 = var17;
                        this.L$1 = var11;
                        this.label = 2;
                        Object var22 = var19.getNewData(this);
                        var15 = var11;
                        var1 = var22;
                        if (var22 == var7) {
                           return var7;
                        }
                     }

                     MsgPushItemEntity var8;
                     label74: {
                        var8 = (MsgPushItemEntity)var1;
                        MsgOperationManager.INSTANCE.updateList(var8);
                        var14 = FloatWindowManager.msgWindow;
                        if (var14 != null) {
                           FloatingMsgWindow var16 = (FloatingMsgWindow)var14.get();
                           if (var16 != null && var16.isShowing()) {
                              var13 = true;
                              break label74;
                           }
                        }

                        var13 = false;
                     }

                     var6 = var15;
                     var10 = var17;
                     if (var13) {
                        CoroutineContext var9 = (CoroutineContext)Dispatchers.getMain();
                        Function2 var28 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var8, (Continuation)null) {
                           final MsgPushItemEntity $newData;
                           int label;

                           {
                              this.$newData = var1;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return (Continuation)(new <anonymous constructor>(this.$newData, var2));
                           }

                           public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                              return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                           }

                           public final Object invokeSuspend(Object var1) {
                              IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              if (this.label != 0) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 SoftReference var2 = FloatWindowManager.msgWindow;
                                 Unit var4;
                                 if (var2 != null) {
                                    FloatingMsgWindow var3 = (FloatingMsgWindow)var2.get();
                                    if (var3 != null) {
                                       var3.upDateList(this.$newData);
                                       var4 = Unit.INSTANCE;
                                       return var4;
                                    }
                                 }

                                 var4 = null;
                                 return var4;
                              }
                           }
                        });
                        this.L$0 = var17;
                        this.L$1 = var15;
                        this.label = 3;
                        var6 = var15;
                        var10 = var17;
                        if (BuildersKt.withContext(var9, var28, this) == var7) {
                           return var7;
                        }
                     }
                  }

                  DisturbManager.INSTANCE.calculationTimes();
                  DisturbManager var24 = DisturbManager.INSTANCE;
                  this.L$0 = var10;
                  this.L$1 = null;
                  this.label = 4;
                  var5 = var24.isInDisturb(var6, this);
                  if (var5 == var7) {
                     return var7;
                  }

                  var4 = var10;
               }

               if (!(Boolean)var5 && var4.getMsgInnerStatus() != 1) {
                  CoroutineContext var25 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var27 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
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
                           FloatWindowManager.INSTANCE.playAnimation();
                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  this.L$0 = null;
                  this.label = 5;
                  if (BuildersKt.withContext(var25, var27, this) == var7) {
                     return var7;
                  }
               } else {
                  var14 = FloatWindowManager.bellWindow;
                  var13 = var3;
                  if (var14 != null) {
                     FloatingBellWindow var21 = (FloatingBellWindow)var14.get();
                     var13 = var3;
                     if (var21 != null) {
                        var13 = var3;
                        if (!var21.isShowing()) {
                           var13 = true;
                        }
                     }
                  }

                  if (var13 && (VERSION.SDK_INT < 23 || Settings.canDrawOverlays((Context)AppManagerKt.getApplication()))) {
                     CoroutineContext var26 = (CoroutineContext)Dispatchers.getMain();
                     Function2 var23 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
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
                              FloatWindowManager.INSTANCE.showBell();
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     });
                     this.L$0 = null;
                     this.label = 6;
                     if (BuildersKt.withContext(var26, var23, this) == var7) {
                        return var7;
                     }
                  }
               }

               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
      }

   }

   public final void showBell() {
      FloatWindowManager var1 = INSTANCE;
      synchronized(var1){}

      try {
         Unit var2 = (Unit)UtilExtsKt.todo(bellWindow, (Function0)null.INSTANCE, (Function0)null.INSTANCE);
      } finally {
         ;
      }

   }

   public final void showMsg() {
      FloatWindowManager var1 = INSTANCE;
      synchronized(var1){}

      try {
         Unit var2 = (Unit)UtilExtsKt.todo(msgWindow, (Function0)null.INSTANCE, (Function0)null.INSTANCE);
      } finally {
         ;
      }

   }
}
