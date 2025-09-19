package com.tpln.msgpush.dialog;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ToastUtils;
import com.tpln.msgpush.R;
import com.tpln.msgpush.databinding.MsgPushDialogDisturbAddEditBinding;
import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.ui.DialogActivity;
import com.tpln.msgpush.utils.DisturbManager;
import com.tpln.msgpush.utils.MsgPushUtils;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0002H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J3\u0010\u0017\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/msgpush/dialog/DisturbAddEditDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/msgpush/databinding/MsgPushDialogDisturbAddEditBinding;", "mData", "Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "position", "", "context", "Lcom/tpln/msgpush/ui/DialogActivity;", "(Lcom/tpln/msgpush/entity/DisturbTimeEntity;ILcom/tpln/msgpush/ui/DialogActivity;)V", "endTime", "", "mRepeatDays", "", "mRepeatDaysStr", "startTime", "clickCommit", "", "dismiss", "getLayoutId", "initView", "binding", "initWidthHeight", "refreshData", "repeatDays", "repeatDaysStr", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "updateAllData", "data", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DisturbAddEditDialog extends BaseDialog<MsgPushDialogDisturbAddEditBinding> {
   private final DialogActivity context;
   private long endTime;
   private DisturbTimeEntity mData;
   private String mRepeatDays;
   private String mRepeatDaysStr;
   private final int position;
   private long startTime;

   public DisturbAddEditDialog(DisturbTimeEntity var1, int var2, DialogActivity var3) {
      Intrinsics.checkNotNullParameter(var3, "context");
      super((Context)var3);
      this.mData = var1;
      this.position = var2;
      this.context = var3;
      this.startTime = -1L;
      this.endTime = -1L;
      this.mRepeatDays = "";
      this.mRepeatDaysStr = "";
   }

   // $FF: synthetic method
   public DisturbAddEditDialog(DisturbTimeEntity var1, int var2, DialogActivity var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = -1;
      }

      this(var1, var2, var3);
   }

   private final void clickCommit() {
      UtilExtsKt.todo(this.mData, (Function0)(new Function0<Job>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final Job invoke() {
            return BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
               Object L$0;
               Object L$1;
               Object L$2;
               int label;
               final DisturbAddEditDialog this$0;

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
                  DisturbAddEditDialog var6;
                  Object var7;
                  DisturbTimeEntity var8;
                  Object var10;
                  DisturbTimeEntity var11;
                  Function2 var19;
                  CoroutineContext var22;
                  label176: {
                     Function2 var13;
                     Continuation var23;
                     label110: {
                        label127: {
                           var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var9;
                           DisturbTimeEntity var17;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure(var1);
                                 long var4 = this.this$0.startTime;
                                 boolean var3 = true;
                                 if (var4 < 0L) {
                                    CoroutineContext var15 = (CoroutineContext)Dispatchers.getMain();
                                    var19 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                                       int label;
                                       final DisturbAddEditDialog this$0;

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
                                             ToastUtils.show((Context)this.this$0.context, "请设置开始时间！");
                                             return Unit.INSTANCE;
                                          } else {
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }
                                    });
                                    Continuation var24 = (Continuation)this;
                                    this.label = 1;
                                    if (BuildersKt.withContext(var15, var19, var24) == var10) {
                                       return var10;
                                    }

                                    return Unit.INSTANCE;
                                 }

                                 if (this.this$0.endTime < 0L) {
                                    var22 = (CoroutineContext)Dispatchers.getMain();
                                    var13 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                                       int label;
                                       final DisturbAddEditDialog this$0;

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
                                             ToastUtils.show((Context)this.this$0.context, "请设置结束时间！");
                                             return Unit.INSTANCE;
                                          } else {
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }
                                    });
                                    var23 = (Continuation)this;
                                    this.label = 2;
                                    if (BuildersKt.withContext(var22, var13, var23) == var10) {
                                       return var10;
                                    }

                                    return Unit.INSTANCE;
                                 }

                                 if (this.this$0.startTime == this.this$0.endTime) {
                                    var22 = (CoroutineContext)Dispatchers.getMain();
                                    var19 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                                       int label;
                                       final DisturbAddEditDialog this$0;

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
                                             ToastUtils.show((Context)this.this$0.context, "开始时间不能和结束时间相同！");
                                             return Unit.INSTANCE;
                                          } else {
                                             throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                          }
                                       }
                                    });
                                    Continuation var14 = (Continuation)this;
                                    this.label = 3;
                                    if (BuildersKt.withContext(var22, var19, var14) == var10) {
                                       return var10;
                                    }

                                    return Unit.INSTANCE;
                                 }

                                 boolean var2;
                                 if (((CharSequence)this.this$0.mRepeatDays).length() == 0) {
                                    var2 = true;
                                 } else {
                                    var2 = false;
                                 }

                                 if (var2) {
                                    break label110;
                                 }

                                 if (((CharSequence)this.this$0.mRepeatDaysStr).length() == 0) {
                                    var2 = var3;
                                 } else {
                                    var2 = false;
                                 }

                                 if (var2) {
                                    break label110;
                                 }

                                 var17 = new DisturbTimeEntity(0L, this.this$0.startTime, this.this$0.endTime, this.this$0.mRepeatDays, this.this$0.mRepeatDaysStr, false, false, 97, (DefaultConstructorMarker)null);
                                 var6 = this.this$0;
                                 DisturbManager var12 = DisturbManager.INSTANCE;
                                 this.L$0 = var17;
                                 this.L$1 = var6;
                                 this.L$2 = var17;
                                 this.label = 5;
                                 var9 = var12.isRepeat(var17, this);
                                 if (var9 == var10) {
                                    return var10;
                                 }

                                 var11 = var17;
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              case 2:
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              case 3:
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              case 4:
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              case 5:
                                 var17 = (DisturbTimeEntity)this.L$2;
                                 var6 = (DisturbAddEditDialog)this.L$1;
                                 var8 = (DisturbTimeEntity)this.L$0;
                                 ResultKt.throwOnFailure(var1);
                                 var9 = var1;
                                 var11 = var8;
                                 break;
                              case 6:
                              case 9:
                                 DisturbTimeEntity var16 = (DisturbTimeEntity)this.L$0;
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              case 7:
                                 var6 = (DisturbAddEditDialog)this.L$1;
                                 var17 = (DisturbTimeEntity)this.L$0;
                                 ResultKt.throwOnFailure(var1);
                                 var11 = var17;
                                 break label127;
                              case 8:
                                 var6 = (DisturbAddEditDialog)this.L$1;
                                 var8 = (DisturbTimeEntity)this.L$0;
                                 ResultKt.throwOnFailure(var1);
                                 var7 = var1;
                                 var11 = var8;
                                 break label176;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           if ((Boolean)var9) {
                              var22 = (CoroutineContext)Dispatchers.getMain();
                              var19 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var6, (Continuation)null) {
                                 int label;
                                 final DisturbAddEditDialog this$0;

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
                                       ToastUtils.show((Context)this.this$0.context, "存在相同的时间段，请勿重复设置！");
                                       return Unit.INSTANCE;
                                    } else {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                 }
                              });
                              this.L$0 = var11;
                              this.L$1 = null;
                              this.L$2 = null;
                              this.label = 6;
                              if (BuildersKt.withContext(var22, var19, this) == var10) {
                                 return var10;
                              }

                              return Unit.INSTANCE;
                           }

                           DisturbManager var20 = DisturbManager.INSTANCE;
                           this.L$0 = var11;
                           this.L$1 = var6;
                           this.L$2 = null;
                           this.label = 7;
                           if (var20.insertDisturbTime(var17, this) == var10) {
                              return var10;
                           }
                        }

                        DisturbManager var18 = DisturbManager.INSTANCE;
                        this.L$0 = var11;
                        this.L$1 = var6;
                        this.label = 8;
                        Object var21 = var18.getNewDisturbData(this);
                        var7 = var21;
                        if (var21 == var10) {
                           return var10;
                        }
                        break label176;
                     }

                     var22 = (CoroutineContext)Dispatchers.getMain();
                     var13 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                        int label;
                        final DisturbAddEditDialog this$0;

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
                              ToastUtils.show((Context)this.this$0.context, "请设置重复时间！");
                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     });
                     var23 = (Continuation)this;
                     this.label = 4;
                     if (BuildersKt.withContext(var22, var13, var23) == var10) {
                        return var10;
                     }

                     return Unit.INSTANCE;
                  }

                  var8 = (DisturbTimeEntity)var7;
                  var22 = (CoroutineContext)Dispatchers.getMain();
                  var19 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var6, var8, (Continuation)null) {
                     final DisturbTimeEntity $data;
                     int label;
                     final DisturbAddEditDialog this$0;

                     {
                        this.this$0 = var1;
                        this.$data = var2;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, this.$data, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this.this$0)) {
                              DisturbTimeEntity var2 = this.$data;
                              if (var2 != null) {
                                 this.this$0.context.addData(var2);
                              }

                              this.this$0.context.dismissAddDialog();
                           }

                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  this.L$0 = var11;
                  this.L$1 = null;
                  this.label = 9;
                  if (BuildersKt.withContext(var22, var19, this) == var10) {
                     return var10;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), 3, (Object)null);
         }
      }), (Function0)(new Function0<Job>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final Job invoke() {
            return BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
               Object L$0;
               Object L$1;
               int label;
               final DisturbAddEditDialog this$0;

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
                  Object var6;
                  DisturbTimeEntity var8;
                  Function2 var9;
                  DisturbAddEditDialog var10;
                  CoroutineContext var12;
                  label61: {
                     var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     DisturbTimeEntity var3;
                     Object var4;
                     DisturbAddEditDialog var7;
                     DisturbManager var11;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           if (var2 != 2) {
                              if (var2 == 3) {
                                 ResultKt.throwOnFailure(var1);
                                 return Unit.INSTANCE;
                              }

                              if (var2 == 4) {
                                 var3 = (DisturbTimeEntity)this.L$1;
                                 var10 = (DisturbAddEditDialog)this.L$0;
                                 ResultKt.throwOnFailure(var1);
                                 var8 = var3;
                                 break label61;
                              }

                              if (var2 != 5) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }

                           ResultKt.throwOnFailure(var1);
                           return Unit.INSTANCE;
                        }

                        var3 = (DisturbTimeEntity)this.L$1;
                        DisturbAddEditDialog var5 = (DisturbAddEditDialog)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var4 = var1;
                        var7 = var5;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var3 = this.this$0.mData;
                        if (var3 == null) {
                           return Unit.INSTANCE;
                        }

                        var7 = this.this$0;
                        var3 = new DisturbTimeEntity(var3.getId(), var7.startTime, var7.endTime, var7.mRepeatDays, var7.mRepeatDaysStr, var3.isEnabled(), var3.isCommon());
                        var11 = DisturbManager.INSTANCE;
                        this.L$0 = var7;
                        this.L$1 = var3;
                        this.label = 1;
                        var4 = var11.isRepeat(var3, this);
                        if (var4 == var6) {
                           return var6;
                        }
                     }

                     if ((Boolean)var4) {
                        var12 = (CoroutineContext)Dispatchers.getMain();
                        var9 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var7, (Continuation)null) {
                           int label;
                           final DisturbAddEditDialog this$0;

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
                                 ToastUtils.show((Context)this.this$0.context, "存在相同的时间段，请勿重复设置！");
                                 return Unit.INSTANCE;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        });
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(var12, var9, this) == var6) {
                           return var6;
                        }

                        return Unit.INSTANCE;
                     }

                     if (var7.startTime == var7.endTime) {
                        var12 = (CoroutineContext)Dispatchers.getMain();
                        var9 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var7, (Continuation)null) {
                           int label;
                           final DisturbAddEditDialog this$0;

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
                                 ToastUtils.show((Context)this.this$0.context, "开始时间不能和结束时间相同！");
                                 return Unit.INSTANCE;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        });
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 3;
                        if (BuildersKt.withContext(var12, var9, this) == var6) {
                           return var6;
                        }

                        return Unit.INSTANCE;
                     }

                     var11 = DisturbManager.INSTANCE;
                     this.L$0 = var7;
                     this.L$1 = var3;
                     this.label = 4;
                     if (var11.updateDisturbTime(var3, this) == var6) {
                        return var6;
                     }

                     var10 = var7;
                     var8 = var3;
                  }

                  var10.mData = var8;
                  var12 = (CoroutineContext)Dispatchers.getMain();
                  var9 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var10, var8, (Continuation)null) {
                     final DisturbTimeEntity $bean;
                     int label;
                     final DisturbAddEditDialog this$0;

                     {
                        this.this$0 = var1;
                        this.$bean = var2;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, this.$bean, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this.this$0)) {
                              this.this$0.context.updateData(this.$bean, this.this$0.position);
                              this.this$0.context.dismissAddDialog();
                           }

                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  this.L$0 = null;
                  this.L$1 = null;
                  this.label = 5;
                  if (BuildersKt.withContext(var12, var9, this) == var6) {
                     return var6;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), 3, (Object)null);
         }
      }));
   }

   public void dismiss() {
      if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this)) {
         this.mData = null;
         super.dismiss();
      }
   }

   public int getLayoutId() {
      return R.layout.msg_push_dialog_disturb_add_edit;
   }

   public void initView(MsgPushDialogDisturbAddEditBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      DisturbTimeEntity var3 = this.mData;
      if (var3 != null) {
         this.startTime = var3.getStartTime();
         this.endTime = var3.getEndTime();
         this.mRepeatDays = var3.getRepeatDays();
         this.mRepeatDaysStr = var3.getRepeatDaysStr();
         var1.tvTitle.setText((CharSequence)this.context.getString(R.string.msg_push_edit_title));
         Button var4 = var1.btnDelete;
         Intrinsics.checkNotNullExpressionValue(var4, "binding.btnDelete");
         View var7 = (View)var4;
         boolean var2 = false;
         var7.setVisibility(0);
         Iterable var5 = (Iterable)StringsKt.split$default((CharSequence)var3.getRepeatDays(), new String[]{","}, false, 0, 6, (Object)null);
         Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
         Iterator var10 = var5.iterator();

         while(var10.hasNext()) {
            var8.add(Integer.parseInt(StringsKt.trim((CharSequence)((String)var10.next())).toString()));
         }

         label50: {
            Set var9 = CollectionsKt.toSet((Iterable)((List)var8));
            var5 = (Iterable)SetsKt.setOf(new Integer[]{1, 2, 3, 4, 5, 6, 7});
            if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
               var10 = var5.iterator();

               while(var10.hasNext()) {
                  if (!var9.contains(((Number)var10.next()).intValue())) {
                     break label50;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            var1.tvRepeatContent.setText((CharSequence)this.context.getString(R.string.msg_push_every_day));
         } else {
            var1.tvRepeatContent.setText((CharSequence)var3.getRepeatDaysStr());
         }

         var1.tvStartContent.setText((CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var3.getStartTime()));
         TextView var11 = var1.tvEndContent;
         CharSequence var6;
         if (var3.getEndTime() < var3.getStartTime()) {
            StringBuilder var12 = new StringBuilder();
            var12.append("次日");
            var12.append(MsgPushUtils.INSTANCE.formatTimeMinute(var3.getEndTime()));
            var6 = (CharSequence)var12.toString();
         } else {
            var6 = (CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var3.getEndTime());
         }

         var11.setText(var6);
      }

      ViewKt.clickDelay$default((View)var1.btnDelete, (Function1)((Function1)(new Function1<Button, Unit>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            (new DisturbDeleteDialog((Function0)(new Function0<Unit>(this.this$0) {
               final DisturbAddEditDialog this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke() {
                  BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                     int label;
                     final DisturbAddEditDialog this$0;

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
                        Object var4;
                        label28: {
                           var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
                              DisturbTimeEntity var6 = this.this$0.mData;
                              if (var6 == null) {
                                 break label28;
                              }

                              DisturbManager var3 = DisturbManager.INSTANCE;
                              this.label = 1;
                              Object var9 = var3.deleteDisturbTime(var6, this);
                              var1 = var9;
                              if (var9 == var4) {
                                 return var4;
                              }
                           }

                           Unit var7 = (Unit)var1;
                        }

                        CoroutineContext var8 = (CoroutineContext)Dispatchers.getMain();
                        Function2 var10 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                           int label;
                           final DisturbAddEditDialog this$0;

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
                                 if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this.this$0)) {
                                    this.this$0.context.dismissAddDialog();
                                    this.this$0.context.deleteData(this.this$0.position);
                                 }

                                 return Unit.INSTANCE;
                              } else {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }
                           }
                        });
                        Continuation var5 = (Continuation)this;
                        this.label = 2;
                        if (BuildersKt.withContext(var8, var10, var5) == var4) {
                           return var4;
                        } else {
                           return Unit.INSTANCE;
                        }
                     }
                  }), 3, (Object)null);
               }
            }), (Context)this.this$0.context)).show();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.btnCommit, (Function1)((Function1)(new Function1<Button, Unit>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.clickCommit();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.clRepeat, (Function1)((Function1)(new Function1<ConstraintLayout, Unit>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ConstraintLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            String var2;
            if (this.this$0.mData == null) {
               var2 = this.this$0.mRepeatDays;
            } else {
               DisturbTimeEntity var3 = this.this$0.mData;
               if (var3 != null) {
                  var2 = var3.getRepeatDays();
               } else {
                  var2 = null;
               }
            }

            (new WeekSelectDialog(var2, this.this$0.context)).show();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.clStart, (Function1)((Function1)(new Function1<ConstraintLayout, Unit>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ConstraintLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Long var4;
            if (this.this$0.mData == null) {
               var4 = this.this$0.startTime;
            } else {
               DisturbTimeEntity var5 = this.this$0.mData;
               if (var5 != null) {
                  var4 = var5.getStartTime();
               } else {
                  var4 = null;
               }
            }

            long var2;
            if (var4 != null) {
               var2 = var4;
            } else {
               var2 = 0L;
            }

            (new TimeSelectDialog(var2, 0, this.this$0.context)).show();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.clEnd, (Function1)((Function1)(new Function1<ConstraintLayout, Unit>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ConstraintLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            DisturbTimeEntity var6 = this.this$0.mData;
            Object var4 = null;
            Long var7;
            if (var6 != null) {
               var7 = var6.getStartTime();
            } else {
               var7 = null;
            }

            long var2 = 0L;
            if (var7 == null && this.this$0.startTime < 0L) {
               ToastUtils.show((Context)this.this$0.context, "请选择开始时间！");
            } else {
               if (this.this$0.mData == null) {
                  var7 = this.this$0.endTime;
               } else {
                  DisturbTimeEntity var5 = this.this$0.mData;
                  var7 = (Long)var4;
                  if (var5 != null) {
                     var7 = var5.getEndTime();
                  }
               }

               if (var7 != null) {
                  var2 = var7;
               }

               (new TimeSelectDialog(var2, 1, this.this$0.context)).show();
            }
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!DialogKt.checkActivityIsDestroyed((BaseDialog)this.this$0)) {
               this.this$0.context.dismissAddDialog();
            }

         }
      })), 0, 0, false, 14, (Object)null);
   }

   public void initWidthHeight() {
      BaseDialog var1 = (BaseDialog)this;
      DialogKt.setWidthValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_360));
      DialogKt.setHeightValue(var1, this.context.getResources().getDimensionPixelOffset(R.dimen.dp_250));
   }

   public final void refreshData(Long var1, Long var2, String var3, String var4) {
      UtilExtsKt.todo(this.mData, (Function0)(new Function0<Unit>(var1, var2, var3, var4, this) {
         final Long $endTime;
         final String $repeatDays;
         final String $repeatDaysStr;
         final Long $startTime;
         final DisturbAddEditDialog this$0;

         {
            this.$startTime = var1;
            this.$endTime = var2;
            this.$repeatDays = var3;
            this.$repeatDaysStr = var4;
            this.this$0 = var5;
         }

         public final Unit invoke() {
            Long var5 = this.$startTime;
            long var3;
            if (var5 != null) {
               DisturbAddEditDialog var6 = this.this$0;
               var3 = ((Number)var5).longValue();
               var6.startTime = var3;
               ((MsgPushDialogDisturbAddEditBinding)var6.getBinding()).tvStartContent.setText((CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var3));
            }

            Long var12 = this.$endTime;
            DisturbAddEditDialog var9;
            if (var12 != null) {
               var9 = this.this$0;
               var3 = ((Number)var12).longValue();
               var9.endTime = var3;
               TextView var13 = ((MsgPushDialogDisturbAddEditBinding)var9.getBinding()).tvEndContent;
               CharSequence var10;
               if (var9.startTime > 0L && var9.endTime < var9.startTime) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("次日");
                  var11.append(MsgPushUtils.INSTANCE.formatTimeMinute(var3));
                  var10 = (CharSequence)var11.toString();
               } else {
                  var10 = (CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var3);
               }

               var13.setText(var10);
            }

            String var7 = this.$repeatDays;
            if (var7 != null) {
               var9 = this.this$0;
               String var14 = this.$repeatDaysStr;
               var9.mRepeatDays = var7;
               Iterable var8 = (Iterable)StringsKt.split$default((CharSequence)var7, new String[]{","}, false, 0, 6, (Object)null);
               Collection var15 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
               Iterator var19 = var8.iterator();

               while(var19.hasNext()) {
                  var15.add(Integer.parseInt(StringsKt.trim((CharSequence)((String)var19.next())).toString()));
               }

               Set var18 = CollectionsKt.toSet((Iterable)((List)var15));
               boolean var2 = true;
               var8 = (Iterable)SetsKt.setOf(new Integer[]{1, 2, 3, 4, 5, 6, 7});
               boolean var1;
               if (var8 instanceof Collection && ((Collection)var8).isEmpty()) {
                  var1 = var2;
               } else {
                  var19 = var8.iterator();

                  while(true) {
                     var1 = var2;
                     if (!var19.hasNext()) {
                        break;
                     }

                     if (!var18.contains(((Number)var19.next()).intValue())) {
                        var1 = false;
                        break;
                     }
                  }
               }

               if (var1) {
                  ((MsgPushDialogDisturbAddEditBinding)var9.getBinding()).tvRepeatContent.setText((CharSequence)var9.context.getString(R.string.msg_push_every_day));
               } else {
                  ((MsgPushDialogDisturbAddEditBinding)var9.getBinding()).tvRepeatContent.setText((CharSequence)var14);
               }
            }

            String var16 = this.$repeatDaysStr;
            Unit var17;
            if (var16 != null) {
               this.this$0.mRepeatDaysStr = var16;
               var17 = Unit.INSTANCE;
            } else {
               var17 = null;
            }

            return var17;
         }
      }), (Function0)(new Function0<Unit>(this, var1, var2, var3, var4) {
         final Long $endTime;
         final String $repeatDays;
         final String $repeatDaysStr;
         final Long $startTime;
         final DisturbAddEditDialog this$0;

         {
            this.this$0 = var1;
            this.$startTime = var2;
            this.$endTime = var3;
            this.$repeatDays = var4;
            this.$repeatDaysStr = var5;
         }

         public final Unit invoke() {
            DisturbTimeEntity var9 = this.this$0.mData;
            Object var4 = null;
            Unit var3 = (Unit)var4;
            if (var9 != null) {
               Long var8 = this.$startTime;
               Long var10 = this.$endTime;
               String var7 = this.$repeatDays;
               String var5 = this.$repeatDaysStr;
               DisturbAddEditDialog var6 = this.this$0;
               if (var8 != null) {
                  ((Number)var8).longValue();
                  var6.startTime = var8;
                  ((MsgPushDialogDisturbAddEditBinding)var6.getBinding()).tvStartContent.setText((CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var8));
               }

               if (var10 != null) {
                  ((Number)var10).longValue();
                  var6.endTime = var10;
                  TextView var16 = ((MsgPushDialogDisturbAddEditBinding)var6.getBinding()).tvEndContent;
                  CharSequence var11;
                  if (var9.getEndTime() < var9.getStartTime()) {
                     StringBuilder var17 = new StringBuilder();
                     var17.append("次日");
                     var17.append(MsgPushUtils.INSTANCE.formatTimeMinute(var10));
                     var11 = (CharSequence)var17.toString();
                  } else {
                     var11 = (CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var10);
                  }

                  var16.setText(var11);
               }

               if (var7 != null) {
                  var6.mRepeatDays = var7;
                  Iterable var14 = (Iterable)StringsKt.split$default((CharSequence)var7, new String[]{","}, false, 0, 6, (Object)null);
                  Collection var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10)));
                  Iterator var15 = var14.iterator();

                  while(var15.hasNext()) {
                     var12.add(Integer.parseInt(StringsKt.trim((CharSequence)((String)var15.next())).toString()));
                  }

                  Set var13 = CollectionsKt.toSet((Iterable)((List)var12));
                  boolean var2 = true;
                  var14 = (Iterable)SetsKt.setOf(new Integer[]{1, 2, 3, 4, 5, 6, 7});
                  boolean var1;
                  if (var14 instanceof Collection && ((Collection)var14).isEmpty()) {
                     var1 = var2;
                  } else {
                     var15 = var14.iterator();

                     while(true) {
                        var1 = var2;
                        if (!var15.hasNext()) {
                           break;
                        }

                        if (!var13.contains(((Number)var15.next()).intValue())) {
                           var1 = false;
                           break;
                        }
                     }
                  }

                  if (var1) {
                     ((MsgPushDialogDisturbAddEditBinding)var6.getBinding()).tvRepeatContent.setText((CharSequence)var6.context.getString(R.string.msg_push_every_day));
                  } else {
                     ((MsgPushDialogDisturbAddEditBinding)var6.getBinding()).tvRepeatContent.setText((CharSequence)var5);
                  }
               }

               var3 = (Unit)var4;
               if (var5 != null) {
                  var6.mRepeatDaysStr = var5;
                  var3 = Unit.INSTANCE;
               }
            }

            return var3;
         }
      }));
   }

   public final void updateAllData(DisturbTimeEntity var1) {
      this.mData = var1;
      if (var1 != null) {
         this.startTime = var1.getStartTime();
         this.endTime = var1.getEndTime();
         this.mRepeatDays = var1.getRepeatDays();
         this.mRepeatDaysStr = var1.getRepeatDaysStr();
         ((MsgPushDialogDisturbAddEditBinding)this.getBinding()).tvTitle.setText((CharSequence)this.context.getString(R.string.msg_push_edit_title));
         Button var3 = ((MsgPushDialogDisturbAddEditBinding)this.getBinding()).btnDelete;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.btnDelete");
         View var6 = (View)var3;
         boolean var2 = false;
         var6.setVisibility(0);
         Iterable var4 = (Iterable)StringsKt.split$default((CharSequence)var1.getRepeatDays(), new String[]{","}, false, 0, 6, (Object)null);
         Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
         Iterator var9 = var4.iterator();

         while(var9.hasNext()) {
            var7.add(Integer.parseInt(StringsKt.trim((CharSequence)((String)var9.next())).toString()));
         }

         label50: {
            Set var8 = CollectionsKt.toSet((Iterable)((List)var7));
            var4 = (Iterable)SetsKt.setOf(new Integer[]{1, 2, 3, 4, 5, 6, 7});
            if (!(var4 instanceof Collection) || !((Collection)var4).isEmpty()) {
               var9 = var4.iterator();

               while(var9.hasNext()) {
                  if (!var8.contains(((Number)var9.next()).intValue())) {
                     break label50;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            ((MsgPushDialogDisturbAddEditBinding)this.getBinding()).tvRepeatContent.setText((CharSequence)this.context.getString(R.string.msg_push_every_day));
         } else {
            ((MsgPushDialogDisturbAddEditBinding)this.getBinding()).tvRepeatContent.setText((CharSequence)var1.getRepeatDaysStr());
         }

         ((MsgPushDialogDisturbAddEditBinding)this.getBinding()).tvStartContent.setText((CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var1.getStartTime()));
         TextView var10 = ((MsgPushDialogDisturbAddEditBinding)this.getBinding()).tvEndContent;
         CharSequence var5;
         if (var1.getEndTime() < var1.getStartTime()) {
            StringBuilder var11 = new StringBuilder();
            var11.append("次日");
            var11.append(MsgPushUtils.INSTANCE.formatTimeMinute(var1.getEndTime()));
            var5 = (CharSequence)var11.toString();
         } else {
            var5 = (CharSequence)MsgPushUtils.INSTANCE.formatTimeMinute(var1.getEndTime());
         }

         var10.setText(var5);
      }

   }
}
