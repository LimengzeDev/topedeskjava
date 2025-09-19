package com.tpln.msgpush.floatview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.ItemTouchHelper.Callback;
import com.google.protobuf.ByteString;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ToastUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.msgpush.R;
import com.tpln.msgpush.adapter.MsgItemAdapter;
import com.tpln.msgpush.entity.DisturbUserEntity;
import com.tpln.msgpush.entity.MsgClickEntity;
import com.tpln.msgpush.entity.MsgPushItemEntity;
import com.tpln.msgpush.entity.UserInfo;
import com.tpln.msgpush.exts.TpskvExtKt;
import com.tpln.msgpush.ui.DialogActivity;
import com.tpln.msgpush.utils.DisturbManager;
import com.tpln.msgpush.utils.FloatWindowManager;
import com.tpln.msgpush.utils.MsgOperationManager;
import com.tpln.msgpush.utils.MsgPushUtils;
import com.tpln.netty.TpNetty;
import com.tpln.netty.pd.TopeProto2ResponseBody;
import com.tpln.netty.socket.SocketResListener;
import com.tpln.view.adapter.SpaceItemDecoration;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import me.jessyan.autosize.utils.AutoSizeUtils;
import me.jessyan.autosize.utils.ScreenUtils;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002,-B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\b\u0010\"\u001a\u00020\u0012H\u0002J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\b\u0010&\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020$H\u0002J\u0006\u0010(\u001a\u00020$J\b\u0010)\u001a\u00020$H\u0002J\u0010\u0010*\u001a\u00020$2\b\u0010+\u001a\u0004\u0018\u00010\u001fR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."},
   d2 = {"Lcom/tpln/msgpush/floatview/FloatingMsgWindow;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/tpln/msgpush/adapter/MsgItemAdapter;", "dismissRunnable", "Ljava/lang/Runnable;", "expandButton", "Landroid/widget/ImageView;", "expandDuration", "", "floatView", "Landroid/view/View;", "handler", "Landroid/os/Handler;", "isExpanded", "", "<set-?>", "isShowing", "()Z", "layoutParams", "Landroid/view/WindowManager$LayoutParams;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "windowManager", "Landroid/view/WindowManager;", "createLayoutParams", "getAllData", "", "Lcom/tpln/msgpush/entity/MsgPushItemEntity;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getInitialData", "isFullScreen", "onDestroy", "", "resetHandler", "setClickListener", "setRecycleView", "showMsg", "toggleExpand", "upDateList", "entity", "FloatingWindowItemScrollListener", "SwipeToDeleteCallback", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FloatingMsgWindow {
   private MsgItemAdapter adapter;
   private final Context context;
   private final Runnable dismissRunnable;
   private ImageView expandButton;
   private long expandDuration;
   private View floatView;
   private final Handler handler;
   private boolean isExpanded;
   private boolean isShowing;
   private WindowManager.LayoutParams layoutParams;
   private RecyclerView recyclerView;
   private WindowManager windowManager;

   // $FF: synthetic method
   public static void $r8$lambda$MuoTz5byJbtBSo6Q7Y05eTkfV6E() {
      dismissRunnable$lambda-0();
   }

   // $FF: synthetic method
   public static void $r8$lambda$cfwrDzG8OV9a61KkCiPvh94YhAs(FloatingMsgWindow var0, BaseQuickAdapter var1, View var2, int var3) {
      setRecycleView$lambda-4(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static void $r8$lambda$qIEwmjut__4PA9tpV5c_ZJD2f3I/* $FF was: $r8$lambda$qIEwmjut_-4PA9tpV5c_ZJD2f3I*/(FloatingMsgWindow var0) {
      toggleExpand$lambda-5(var0);
   }

   public FloatingMsgWindow(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      super();
      this.context = var1;
      this.handler = new Handler(Looper.getMainLooper());
      this.dismissRunnable = FloatingMsgWindow$$ExternalSyntheticLambda2.INSTANCE;
      this.expandDuration = 3000L;
   }

   private final WindowManager.LayoutParams createLayoutParams() {
      short var2;
      if (VERSION.SDK_INT >= 26) {
         var2 = 2038;
      } else {
         var2 = 2002;
      }

      Context var6 = this.context;
      float var1;
      if (this.isFullScreen()) {
         var1 = 0.0F;
      } else {
         var1 = (float)ScreenUtils.getStatusBarHeight();
      }

      int var3 = AutoSizeUtils.dp2px(var6, var1);
      int var5 = AutoSizeUtils.dp2px(this.context, 60.0F);
      int var4 = (int)this.context.getResources().getDimension(R.dimen.floating_window_item_height);
      WindowManager.LayoutParams var7 = new WindowManager.LayoutParams(AutoSizeUtils.dp2px(this.context, 300.0F), var5 + var4 + var3, var2, 264, -3);
      var7.gravity = 49;
      var7.y = var3;
      return var7;
   }

   private static final void dismissRunnable$lambda_0/* $FF was: dismissRunnable$lambda-0*/() {
      FloatWindowManager.INSTANCE.onDestroyMsg();
   }

   private final Object getAllData(Continuation<? super List<MsgPushItemEntity>> var1) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super List<MsgPushItemEntity>>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super List<MsgPushItemEntity>> var2) {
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
               CoroutineContext var5 = (CoroutineContext)Dispatchers.getIO();
               Function2 var3 = (Function2)(new Function2<CoroutineScope, Continuation<? super List<MsgPushItemEntity>>, Object>((Continuation)null) {
                  int label;

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super List<MsgPushItemEntity>> var2) {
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
                        MsgOperationManager var3 = MsgOperationManager.INSTANCE;
                        Continuation var5 = (Continuation)this;
                        this.label = 1;
                        Object var6 = var3.getMsgList(var5);
                        var1 = var6;
                        if (var6 == var4) {
                           return var4;
                        }
                     }

                     return var1;
                  }
               });
               Continuation var6 = (Continuation)this;
               this.label = 1;
               Object var7 = BuildersKt.withContext(var5, var3, var6);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            return var1;
         }
      }), var1);
   }

   private final Object getInitialData(Continuation<? super List<MsgPushItemEntity>> var1) {
      return CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super List<MsgPushItemEntity>>, Object>((Continuation)null) {
         private Object L$0;
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super List<MsgPushItemEntity>> var2) {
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
               Deferred var5 = BuildersKt.async$default((CoroutineScope)this.L$0, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super MsgPushItemEntity>, Object>((Continuation)null) {
                  int label;

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super MsgPushItemEntity> var2) {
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
                        MsgOperationManager var5 = MsgOperationManager.INSTANCE;
                        Continuation var3 = (Continuation)this;
                        this.label = 1;
                        Object var6 = var5.getNewData(var3);
                        var1 = var6;
                        if (var6 == var4) {
                           return var4;
                        }
                     }

                     return var1;
                  }
               }), 2, (Object)null);
               Continuation var3 = (Continuation)this;
               this.label = 1;
               Object var8 = var5.await(var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            MsgPushItemEntity var6 = (MsgPushItemEntity)var1;
            List var7;
            if (var6 != null) {
               List var9 = CollectionsKt.mutableListOf(new MsgPushItemEntity[]{var6});
               var7 = var9;
               if (var9 != null) {
                  return var7;
               }
            }

            var7 = (List)(new ArrayList());
            return var7;
         }
      }), var1);
   }

   private final boolean isFullScreen() {
      int var1 = MyUtilsKt.getMActivityList().size();
      String var5 = null;
      Activity var4;
      if (var1 > 0) {
         var4 = (Activity)MyUtilsKt.getMActivityList().getLast();
      } else {
         var4 = null;
      }

      StringBuilder var6 = new StringBuilder();
      var6.append("赋值结束");
      if (var4 != null) {
         var5 = var4.getLocalClassName();
      }

      var6.append(var5);
      Log.e("FloatingWindow", var6.toString());
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if ((var4.getWindow().getAttributes().flags & 1024) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   private final void setClickListener() {
      View var1 = this.floatView;
      ImageView var4 = null;
      ImageView var6;
      if (var1 != null) {
         var6 = (ImageView)var1.findViewById(R.id.iv_setting);
      } else {
         var6 = null;
      }

      View var2 = this.floatView;
      TextView var7;
      if (var2 != null) {
         var7 = (TextView)var2.findViewById(R.id.tv_disturb_all);
      } else {
         var7 = null;
      }

      View var3 = this.floatView;
      TextView var8;
      if (var3 != null) {
         var8 = (TextView)var3.findViewById(R.id.tv_delete_all);
      } else {
         var8 = null;
      }

      if (TpskvExtKt.getDisturbAll(TPSKV.INSTANCE)) {
         if (var7 != null) {
            var7.setText((CharSequence)this.context.getString(R.string.msg_push_disturb));
         }
      } else if (var7 != null) {
         var7.setText((CharSequence)this.context.getString(R.string.msg_push_not_disturb));
      }

      View var5 = this.floatView;
      if (var5 != null) {
         var4 = (ImageView)var5.findViewById(R.id.iv_arrow);
      }

      this.expandButton = var4;
      if (var4 != null) {
         ViewKt.clickDelay$default((View)var4, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
            final FloatingMsgWindow this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               MsgItemAdapter var3 = this.this$0.adapter;
               if (var3 != null) {
                  List var2 = var3.getData();
                  if (var2 != null) {
                     FloatingMsgWindow var4 = this.this$0;
                     if (var2.size() > 0 || var4.isExpanded) {
                        RecyclerView var5 = var4.recyclerView;
                        if (var5 != null) {
                           ((View)var5).setVisibility(4);
                        }

                        var4.toggleExpand();
                     }

                     return;
                  }
               }

               this.this$0.resetHandler();
            }
         })), 0, 0, false, 14, (Object)null);
      }

      if (var6 != null) {
         ViewKt.clickDelay$default((View)var6, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
            final FloatingMsgWindow this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(ImageView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               Intent var2 = new Intent(this.this$0.context, DialogActivity.class);
               var2.addFlags(268435456);
               this.this$0.context.startActivity(var2);
            }
         })), 0, 0, false, 14, (Object)null);
      }

      if (var8 != null) {
         ViewKt.clickDelay$default((View)var8, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
            final FloatingMsgWindow this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.resetHandler();
               MsgItemAdapter var3 = this.this$0.adapter;
               if (var3 != null) {
                  List var4 = var3.getData();
                  if (var4 != null) {
                     FloatingMsgWindow var2 = this.this$0;
                     if (var4.size() > 0) {
                        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, (Continuation)null) {
                           int label;
                           final FloatingMsgWindow this$0;

                           {
                              this.this$0 = var1;
                           }

                           public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                              return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                           }

                           public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                              return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                           }

                           public final Object invokeSuspend(Object var1) {
                              Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              int var2 = this.label;
                              if (var2 != 0) {
                                 if (var2 != 1) {
                                    if (var2 != 2) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    ResultKt.throwOnFailure(var1);
                                    return Unit.INSTANCE;
                                 }

                                 ResultKt.throwOnFailure(var1);
                              } else {
                                 ResultKt.throwOnFailure(var1);
                                 MsgOperationManager var6 = MsgOperationManager.INSTANCE;
                                 Continuation var4 = (Continuation)this;
                                 this.label = 1;
                                 if (var6.deleteAllMsg(var4) == var3) {
                                    return var3;
                                 }
                              }

                              CoroutineContext var8 = (CoroutineContext)Dispatchers.getMain();
                              Function2 var5 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                                 int label;
                                 final FloatingMsgWindow this$0;

                                 {
                                    this.this$0 = var1;
                                 }

                                 public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                    return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                                 }

                                 public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                    return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                                 }

                                 public final Object invokeSuspend(Object var1) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    if (this.label == 0) {
                                       ResultKt.throwOnFailure(var1);
                                       MsgItemAdapter var2 = this.this$0.adapter;
                                       if (var2 != null) {
                                          var2.setList((Collection)((List)(new ArrayList())));
                                       }

                                       return Unit.INSTANCE;
                                    } else {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }
                              });
                              Continuation var7 = (Continuation)this;
                              this.label = 2;
                              if (BuildersKt.withContext(var8, var5, var7) == var3) {
                                 return var3;
                              } else {
                                 return Unit.INSTANCE;
                              }
                           }
                        }), 3, (Object)null);
                     }
                  }
               }

            }
         })), 0, 0, false, 14, (Object)null);
      }

      if (var7 != null) {
         ViewKt.clickDelay$default((View)var7, (Function1)((Function1)(new Function1<TextView, Unit>(this, var7) {
            final TextView $tvDisturbAll;
            final FloatingMsgWindow this$0;

            {
               this.this$0 = var1;
               this.$tvDisturbAll = var2;
            }

            public final void invoke(TextView var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               this.this$0.resetHandler();
               boolean var2 = TpskvExtKt.getDisturbAll(TPSKV.INSTANCE) ^ true;
               TpskvExtKt.setDisturbAll(TPSKV.INSTANCE, var2);
               if (var2) {
                  this.$tvDisturbAll.setText((CharSequence)this.this$0.context.getString(R.string.msg_push_disturb));
                  MsgPushUtils.INSTANCE.bindTracks("消息下拉框");
               } else {
                  this.$tvDisturbAll.setText((CharSequence)this.this$0.context.getString(R.string.msg_push_not_disturb));
               }

            }
         })), 0, 0, false, 14, (Object)null);
      }

   }

   private final void setRecycleView() {
      View var1 = this.floatView;
      RecyclerView var2;
      if (var1 != null) {
         var2 = (RecyclerView)var1.findViewById(R.id.recyclerView);
      } else {
         var2 = null;
      }

      this.recyclerView = var2;
      if (var2 != null) {
         var2.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.context)));
      }

      var2 = this.recyclerView;
      if (var2 != null) {
         var2.addOnScrollListener((RecyclerView.OnScrollListener)(new FloatingWindowItemScrollListener(this)));
      }

      MsgItemAdapter var3 = new MsgItemAdapter((List)null, (MsgItemAdapter.OnItemBtnClickListener)(new MsgItemAdapter.OnItemBtnClickListener(this) {
         final FloatingMsgWindow this$0;

         {
            this.this$0 = var1;
         }

         public void onItemDeleteClick(MsgPushItemEntity var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "entity");
            this.this$0.resetHandler();
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.this$0, (Continuation)null) {
               final MsgPushItemEntity $entity;
               int label;
               final FloatingMsgWindow this$0;

               {
                  this.$entity = var1;
                  this.this$0 = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$entity, this.this$0, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var4;
                  Continuation var5;
                  label37: {
                     var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           if (var2 != 2) {
                              if (var2 != 3) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           }

                           ResultKt.throwOnFailure(var1);
                           break label37;
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        MsgOperationManager var3 = MsgOperationManager.INSTANCE;
                        MsgPushItemEntity var6 = this.$entity;
                        var5 = (Continuation)this;
                        this.label = 1;
                        if (var3.deleteMsgItem(var6, var5) == var4) {
                           return var4;
                        }
                     }

                     if (this.this$0.isExpanded) {
                        return Unit.INSTANCE;
                     }

                     FloatingMsgWindow var9 = this.this$0;
                     Continuation var7 = (Continuation)this;
                     this.label = 2;
                     Object var10 = var9.getInitialData(var7);
                     var1 = var10;
                     if (var10 == var4) {
                        return var4;
                     }
                  }

                  List var11 = (List)var1;
                  CoroutineContext var8 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var12 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var11, (Continuation)null) {
                     final List<MsgPushItemEntity> $list;
                     int label;
                     final FloatingMsgWindow this$0;

                     {
                        this.this$0 = var1;
                        this.$list = var2;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, this.$list, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           MsgItemAdapter var2 = this.this$0.adapter;
                           Unit var3;
                           if (var2 != null) {
                              var2.setList((Collection)this.$list);
                              var3 = Unit.INSTANCE;
                           } else {
                              var3 = null;
                           }

                           return var3;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  var5 = (Continuation)this;
                  this.label = 3;
                  if (BuildersKt.withContext(var8, var12, var5) == var4) {
                     return var4;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), 3, (Object)null);
         }

         public void onItemDisturbClick(MsgPushItemEntity var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "entity");
            this.this$0.resetHandler();
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.this$0, (Continuation)null) {
               final MsgPushItemEntity $entity;
               Object L$0;
               int label;
               final FloatingMsgWindow this$0;

               {
                  this.$entity = var1;
                  this.this$0 = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$entity, this.this$0, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  FloatingMsgWindow var6;
                  if (var2 != 0) {
                     if (var2 != 1 && var2 != 2) {
                        if (var2 != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     }

                     FloatingMsgWindow var3 = (FloatingMsgWindow)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var6 = var3;
                  } else {
                     ResultKt.throwOnFailure(var1);
                     UserInfo var7 = this.$entity.getUserInfo();
                     if (var7 == null) {
                        return Unit.INSTANCE;
                     }

                     String var9 = var7.getSourceUserId();
                     if (var9 == null) {
                        return Unit.INSTANCE;
                     }

                     var6 = this.this$0;
                     DisturbManager var5;
                     if (DisturbManager.INSTANCE.isDisturbUser(var9)) {
                        var5 = DisturbManager.INSTANCE;
                        this.L$0 = var6;
                        this.label = 1;
                        if (var5.deleteDisturbUser(var9, this) == var4) {
                           return var4;
                        }
                     } else {
                        var5 = DisturbManager.INSTANCE;
                        DisturbUserEntity var10 = new DisturbUserEntity(var9);
                        this.L$0 = var6;
                        this.label = 2;
                        if (var5.insertDisturbUser(var10, this) == var4) {
                           return var4;
                        }
                     }
                  }

                  CoroutineContext var11 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var8 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var6, (Continuation)null) {
                     int label;
                     final FloatingMsgWindow this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           MsgItemAdapter var2 = this.this$0.adapter;
                           if (var2 != null) {
                              var2.notifyItemRangeChanged(0, var2.getItemCount(), Boxing.boxInt(0));
                           }

                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  this.L$0 = null;
                  this.label = 3;
                  if (BuildersKt.withContext(var11, var8, this) == var4) {
                     return var4;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), 3, (Object)null);
         }
      }));
      this.adapter = var3;
      var3.setOnItemClickListener(new FloatingMsgWindow$$ExternalSyntheticLambda0(this));
      var2 = this.recyclerView;
      if (var2 != null) {
         var2.setAdapter((RecyclerView.Adapter)this.adapter);
      }

      var3 = this.adapter;
      if (var3 != null) {
         var3.setEmptyView(R.layout.item_msg_empty_view);
      }

      var2 = this.recyclerView;
      if (var2 != null) {
         var2.addItemDecoration((RecyclerView.ItemDecoration)(new SpaceItemDecoration(6, 0, 0, false, 14, (DefaultConstructorMarker)null)));
      }

      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final FloatingMsgWindow this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               FloatingMsgWindow var6 = this.this$0;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               Object var8 = var6.getInitialData(var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            List var9 = (List)var1;
            CoroutineContext var7 = (CoroutineContext)Dispatchers.getMain();
            Function2 var10 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var9, (Continuation)null) {
               final List<MsgPushItemEntity> $list;
               int label;
               final FloatingMsgWindow this$0;

               {
                  this.this$0 = var1;
                  this.$list = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$list, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     MsgItemAdapter var2 = this.this$0.adapter;
                     if (var2 != null) {
                        var2.setList((Collection)this.$list);
                     }

                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            });
            Continuation var5 = (Continuation)this;
            this.label = 2;
            if (BuildersKt.withContext(var7, var10, var5) == var4) {
               return var4;
            } else {
               return Unit.INSTANCE;
            }
         }
      }), 3, (Object)null);
      (new ItemTouchHelper((ItemTouchHelper.Callback)(new SwipeToDeleteCallback(this, this.adapter)))).attachToRecyclerView(this.recyclerView);
   }

   private static final void setRecycleView$lambda_4/* $FF was: setRecycleView$lambda-4*/(FloatingMsgWindow var0, BaseQuickAdapter var1, View var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Intrinsics.checkNotNullParameter(var2, "<anonymous parameter 1>");
      if (AppManagerKt.getDeviceType() == PadType.I3) {
         ToastUtils.show(var0.context, "当前设备不支持安装iMaths产品，请联系客服升级您的PAD！");
      }

      Object var5 = var1.getData().get(var3);
      if (var5 instanceof MsgPushItemEntity) {
         JSONObject var7 = new JSONObject();
         MsgPushItemEntity var10 = (MsgPushItemEntity)var5;
         var7.put("sourceAppId", var10.getSourceAppId());
         var7.put("destAppId", var10.getDestAppId());
         var7.put("openPackage", var10.getOpenPackage());
         var3 = var10.getMsgType();
         String var6;
         if (var3 != 1) {
            if (var3 != 2) {
               var6 = String.valueOf(var10.getMsgType());
            } else {
               var6 = "5";
            }
         } else {
            var6 = "4";
         }

         var7.put("msgType", var6);
         var7.put("msgInnerStatus", var10.getMsgInnerStatus());
         var7.put("createTime", var10.getCreateTime());
         var7.put("msgContent", var10.getMsgContent());
         var7.put("userInfo", JsonUtil.INSTANCE.toJson(var10.getUserInfo()));
         var7.put("gameInfo", JsonUtil.INSTANCE.toJson(var10.getGameInfo()));
         var7.put("nettyInfo", JsonUtil.INSTANCE.toJson(var10.getNettyInfo()));
         if (var10.getMsgType() == 1 || var10.getMsgType() == 2) {
            TopeProto2ResponseBody.ResponseBody.Builder var9 = TopeProto2ResponseBody.ResponseBody.newBuilder();
            var9.setMessage("");
            var9.setCode("");
            var9.setUrl("C2S_MathGame");
            String var4 = var7.toString();
            Intrinsics.checkNotNullExpressionValue(var4, "sendMsg.toString()");
            byte[] var13 = var4.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).getBytes(charset)");
            var9.setData(ByteString.copyFrom(var13));
            TpNetty var14 = TpNetty.INSTANCE;
            byte[] var11 = var9.build().toByteArray();
            Intrinsics.checkNotNullExpressionValue(var11, "response.build().toByteArray()");
            var14.sendMsg(var11, 13, (SocketResListener)FloatWindowManager.INSTANCE.getMNettyMsgPushRespCallBack(), "C2S_MathGame");
         }

         if (var10.getMsgType() != 4) {
            var6 = var10.getOpenPackage();
            if (var6 != null) {
               LDBus var15 = LDBus.INSTANCE;
               String var12 = String.valueOf(var10.getDestAppId());
               String var8 = var7.toString();
               Intrinsics.checkNotNullExpressionValue(var8, "sendMsg.toString()");
               var15.sendSpecial("msg_push_click", new MsgClickEntity(var12, var6, var8));
               FloatWindowManager.INSTANCE.onDestroyMsg();
            }
         }
      }

   }

   private final void toggleExpand() {
      this.isExpanded ^= true;
      this.handler.removeCallbacks(this.dismissRunnable);
      CoroutineScope var7 = CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getMain());
      ViewGroup.LayoutParams var6 = null;
      BuildersKt.launch$default(var7, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final FloatingMsgWindow this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            List var6;
            label34: {
               label33: {
                  Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 == 1) {
                        ResultKt.throwOnFailure(var1);
                        break label33;
                     }

                     if (var2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     FloatingMsgWindow var3;
                     Continuation var5;
                     Object var7;
                     if (this.this$0.isExpanded) {
                        var3 = this.this$0;
                        var5 = (Continuation)this;
                        this.label = 1;
                        var7 = var3.getAllData(var5);
                        var1 = var7;
                        if (var7 == var4) {
                           return var4;
                        }
                        break label33;
                     }

                     var3 = this.this$0;
                     var5 = (Continuation)this;
                     this.label = 2;
                     var7 = var3.getInitialData(var5);
                     var1 = var7;
                     if (var7 == var4) {
                        return var4;
                     }
                  }

                  var6 = (List)var1;
                  break label34;
               }

               var6 = (List)var1;
            }

            MsgItemAdapter var8 = this.this$0.adapter;
            if (var8 != null) {
               var8.setList((Collection)var6);
            }

            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
      Context var8 = this.context;
      float var1;
      if (this.isFullScreen()) {
         var1 = 0.0F;
      } else {
         var1 = (float)ScreenUtils.getStatusBarHeight();
      }

      int var4 = AutoSizeUtils.dp2px(var8, var1);
      int var3 = AutoSizeUtils.dp2px(this.context, 60.0F);
      int var2 = (int)this.context.getResources().getDimension(R.dimen.floating_window_item_height);
      int var5 = AutoSizeUtils.dp2px(this.context, 6.0F);
      ImageView var9;
      WindowManager.LayoutParams var10;
      if (this.isExpanded) {
         this.expandDuration = 7000L;
         var9 = this.expandButton;
         if (var9 != null) {
            var9.setImageResource(R.drawable.notice_sprite_expand2);
         }

         var2 = var2 * 4 + var5 * 3;
         var10 = this.layoutParams;
         if (var10 != null) {
            var10.height = var3 + var2 + var4;
         }
      } else {
         this.expandDuration = 3000L;
         var9 = this.expandButton;
         if (var9 != null) {
            var9.setImageResource(R.drawable.notice_sprite_expand);
         }

         var10 = this.layoutParams;
         if (var10 != null) {
            var10.height = var3 + var2 + var4 + var5;
         }

         var2 += var5;
      }

      WindowManager var11 = this.windowManager;
      if (var11 != null) {
         var11.updateViewLayout(this.floatView, (ViewGroup.LayoutParams)this.layoutParams);
      }

      RecyclerView var12 = this.recyclerView;
      if (var12 != null) {
         var6 = var12.getLayoutParams();
      }

      if (var6 != null) {
         var6.height = var2;
      }

      this.handler.postDelayed(new FloatingMsgWindow$$ExternalSyntheticLambda1(this), 100L);
      this.handler.postDelayed(this.dismissRunnable, this.expandDuration);
   }

   private static final void toggleExpand$lambda_5/* $FF was: toggleExpand$lambda-5*/(FloatingMsgWindow var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      RecyclerView var1 = var0.recyclerView;
      if (var1 != null) {
         ((View)var1).setVisibility(0);
      }

   }

   public final boolean isShowing() {
      return this.isShowing;
   }

   public final void onDestroy() {
      this.expandDuration = 3000L;
      this.adapter = null;
      this.isExpanded = false;
      this.isShowing = false;
      this.handler.removeCallbacks(this.dismissRunnable);
      WindowManager var1 = this.windowManager;
      if (var1 != null) {
         var1.removeView(this.floatView);
      }

      this.windowManager = null;
      this.layoutParams = null;
      this.floatView = null;
   }

   public final void resetHandler() {
      this.handler.removeCallbacks(this.dismissRunnable);
      this.handler.postDelayed(this.dismissRunnable, this.expandDuration);
   }

   public final void showMsg() {
      if (!this.isShowing) {
         this.isShowing = true;
         Object var1 = this.context.getSystemService("layout_inflater");
         Objects.requireNonNull(var1, "null cannot be cast to non-null type android.view.LayoutInflater");
         this.floatView = ((LayoutInflater)var1).inflate(R.layout.floating_window_layout, (ViewGroup)null, false);
         this.setClickListener();
         this.setRecycleView();
         this.layoutParams = this.createLayoutParams();
         var1 = this.context.getSystemService("window");
         Objects.requireNonNull(var1, "null cannot be cast to non-null type android.view.WindowManager");
         WindowManager var2 = (WindowManager)var1;
         this.windowManager = var2;
         if (var2 != null) {
            var2.addView(this.floatView, (ViewGroup.LayoutParams)this.layoutParams);
         }

         this.handler.postDelayed(this.dismissRunnable, this.expandDuration);
      }
   }

   public final void upDateList(MsgPushItemEntity var1) {
      if (var1 != null) {
         MsgItemAdapter var2;
         if (this.isExpanded) {
            var2 = this.adapter;
            if (var2 != null) {
               var2.addData(0, var1);
            }

            RecyclerView var3 = this.recyclerView;
            if (var3 != null) {
               var3.scrollToPosition(0);
            }
         } else {
            var2 = this.adapter;
            if (var2 != null) {
               var2.setData(0, var1);
            }
         }
      }

   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"},
      d2 = {"Lcom/tpln/msgpush/floatview/FloatingMsgWindow$FloatingWindowItemScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "(Lcom/tpln/msgpush/floatview/FloatingMsgWindow;)V", "onScrollStateChanged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", "", "msgpush_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class FloatingWindowItemScrollListener extends RecyclerView.OnScrollListener {
      final FloatingMsgWindow this$0;

      public FloatingWindowItemScrollListener(FloatingMsgWindow var1) {
         this.this$0 = var1;
      }

      public void onScrollStateChanged(RecyclerView var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "recyclerView");
         super.onScrollStateChanged(var1, var2);
         if (var2 != 0) {
            this.this$0.handler.removeCallbacks(this.this$0.dismissRunnable);
         } else {
            this.this$0.handler.postDelayed(this.this$0.dismissRunnable, this.this$0.expandDuration);
         }

      }
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/tpln/msgpush/floatview/FloatingMsgWindow$SwipeToDeleteCallback;", "Landroidx/recyclerview/widget/ItemTouchHelper$Callback;", "mAdapter", "Lcom/tpln/msgpush/adapter/MsgItemAdapter;", "(Lcom/tpln/msgpush/floatview/FloatingMsgWindow;Lcom/tpln/msgpush/adapter/MsgItemAdapter;)V", "getMovementFlags", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "isItemViewSwipeEnabled", "", "onMove", "target", "onSwiped", "", "direction", "msgpush_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class SwipeToDeleteCallback extends ItemTouchHelper.Callback {
      private final MsgItemAdapter mAdapter;
      final FloatingMsgWindow this$0;

      public SwipeToDeleteCallback(FloatingMsgWindow var1, MsgItemAdapter var2) {
         this.this$0 = var1;
         this.mAdapter = var2;
      }

      public int getMovementFlags(RecyclerView var1, RecyclerView.ViewHolder var2) {
         Intrinsics.checkNotNullParameter(var1, "recyclerView");
         Intrinsics.checkNotNullParameter(var2, "viewHolder");
         this.this$0.handler.removeCallbacks(this.this$0.dismissRunnable);
         return Callback.makeMovementFlags(0, 32);
      }

      public boolean isItemViewSwipeEnabled() {
         MsgItemAdapter var1 = this.mAdapter;
         return var1 != null && var1.getData().size() <= 0 ? false : super.isItemViewSwipeEnabled();
      }

      public boolean onMove(RecyclerView var1, RecyclerView.ViewHolder var2, RecyclerView.ViewHolder var3) {
         Intrinsics.checkNotNullParameter(var1, "recyclerView");
         Intrinsics.checkNotNullParameter(var2, "viewHolder");
         Intrinsics.checkNotNullParameter(var3, "target");
         return false;
      }

      public void onSwiped(RecyclerView.ViewHolder var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "viewHolder");
         MsgItemAdapter var3 = this.mAdapter;
         if (var3 != null) {
            FloatingMsgWindow var4 = this.this$0;
            if (var3.getData().size() > 0) {
               var2 = var1.getAdapterPosition();
               this.mAdapter.deleteItem(var2);
               var4.handler.postDelayed(var4.dismissRunnable, var4.expandDuration);
            }
         }

      }
   }
}
