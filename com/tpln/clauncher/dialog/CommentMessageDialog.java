package com.tpln.clauncher.dialog;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.activity.AddWeekPlanActivity;
import com.tpln.clauncher.api.WeekPlanService;
import com.tpln.clauncher.bean.Comment;
import com.tpln.clauncher.bean.CommentBean;
import com.tpln.clauncher.databinding.LauncherDialogCommentMessageBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import com.tpln.network.retrofit.RetrofitToolFactory.Companion;
import com.tpln.view.dialog.BaseDialog;
import com.tpln.view.exts.DialogKt;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import okhttp3.MediaType;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000Q\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017*\u0001\u000b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010!\u001a\u00020\u0000J\b\u0010\"\u001a\u00020\u0012H\u0016J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u001eJ\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u0002H\u0016J\b\u0010'\u001a\u00020\u0016H\u0016J\u0010\u0010(\u001a\u00020\u00162\u0006\u0010)\u001a\u00020\u001cH\u0002J\u0014\u0010*\u001a\u00020\u00002\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015J\u001a\u0010,\u001a\u00020\u00002\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00160\u0018J\u000e\u0010-\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001cJ\u0015\u0010.\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010/J\u0010\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\b\u00100\u001a\u00020\u0016H\u0002J\u001a\u00101\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u00192\b\b\u0002\u00103\u001a\u00020\u001eH\u0002J\u0010\u00104\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0019H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0004\n\u0002\u0010 ¨\u00065"},
   d2 = {"Lcom/tpln/clauncher/dialog/CommentMessageDialog;", "Lcom/tpln/view/dialog/BaseDialog;", "Lcom/tpln/clauncher/databinding/LauncherDialogCommentMessageBinding;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "COMMENT_WEEK_MODE", "", "PAGE_STATE_COMMENT", "PAGE_STATE_COMMENT_DETAIL", "adapter", "com/tpln/clauncher/dialog/CommentMessageDialog$adapter$2$1", "getAdapter", "()Lcom/tpln/clauncher/dialog/CommentMessageDialog$adapter$2$1;", "adapter$delegate", "Lkotlin/Lazy;", "currentPageState", "currentPosition", "", "currentShowMode", "onCancelListener", "Lkotlin/Function0;", "", "onModifyListener", "Lkotlin/Function1;", "Lcom/tpln/clauncher/bean/CommentBean;", "pageNo", "planId", "", "showDataTip", "", "subjectType", "Ljava/lang/Integer;", "changeCommentWeekMode", "getLayoutId", "initData", "refresh", "initView", "binding", "initWidthHeight", "read", "id", "setOnCancelListener", "listener", "setOnModifyListener", "setPlanId", "setSubjectType", "(Ljava/lang/Integer;)Lcom/tpln/clauncher/dialog/CommentMessageDialog;", "showDataTipView", "updateCommentDetail", "item", "openEnabled", "updateReadStatus", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CommentMessageDialog extends BaseDialog<LauncherDialogCommentMessageBinding> {
   private final String COMMENT_WEEK_MODE;
   private final String PAGE_STATE_COMMENT;
   private final String PAGE_STATE_COMMENT_DETAIL;
   private final Lazy adapter$delegate;
   private String currentPageState;
   private int currentPosition;
   private String currentShowMode;
   private Function0<Unit> onCancelListener;
   private Function1<? super CommentBean, Unit> onModifyListener;
   private int pageNo;
   private long planId;
   private boolean showDataTip;
   private Integer subjectType;

   public CommentMessageDialog(Context var1) {
      // $FF: Couldn't be decompiled
   }

   private final <undefinedtype> getAdapter() {
      return (<undefinedtype>)this.adapter$delegate.getValue();
   }

   private final void read(long var1) {
      WeekPlanService var3 = (WeekPlanService)Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(WeekPlanService.class);
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var3, var1, (Continuation)null) {
         final long $id;
         final WeekPlanService $service;
         int label;

         {
            this.$service = var1;
            this.$id = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$service, this.$id, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label67: {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               boolean var10001;
               if (var2 != 0) {
                  if (var2 != 1) {
                     if (var2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     try {
                        ResultKt.throwOnFailure(var1);
                        return Unit.INSTANCE;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label67;
                     }
                  }

                  try {
                     ResultKt.throwOnFailure(var1);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label67;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);

                  Object var16;
                  try {
                     RequestBody.Companion var6 = RequestBody.Companion;
                     JsonUtil var5 = JsonUtil.INSTANCE;
                     HashMap var3 = new HashMap();
                     var3.put("commentIds", CollectionsKt.listOf(Boxing.boxLong(this.$id)));
                     Unit var11 = Unit.INSTANCE;
                     RequestBody var18 = var6.create(var5.toJson(var3), MediaType.Companion.parse("application/json;charset=utf-8"));
                     WeekPlanService var12 = this.$service;
                     Continuation var15 = (Continuation)this;
                     this.label = 1;
                     var16 = var12.teacherCommentRead(var18, var15);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label67;
                  }

                  var1 = var16;
                  if (var16 == var4) {
                     return var4;
                  }
               }

               try {
                  BaseModel var17 = (BaseModel)var1;
                  Continuation var14 = (Continuation)this;
                  this.label = 2;
                  var1 = BaseModelKt.executeResponse$default(var17, (Function3)null, (Function2)null, var14, 3, (Object)null);
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label67;
               }

               if (var1 == var4) {
                  return var4;
               }

               return Unit.INSTANCE;
            }

            Exception var13 = var10000;
            var13.printStackTrace();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   // $FF: synthetic method
   public static CommentMessageDialog showDataTip$default(CommentMessageDialog var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return var0.showDataTip(var1);
   }

   private final void showDataTipView() {
      Group var1;
      if (this.showDataTip) {
         var1 = ((LauncherDialogCommentMessageBinding)this.getBinding()).groupDataTip;
         Intrinsics.checkNotNullExpressionValue(var1, "binding.groupDataTip");
         ViewKt.visible((View)var1);
      } else {
         var1 = ((LauncherDialogCommentMessageBinding)this.getBinding()).groupDataTip;
         Intrinsics.checkNotNullExpressionValue(var1, "binding.groupDataTip");
         ViewKt.gone((View)var1);
      }

   }

   private final void updateCommentDetail(CommentBean var1, boolean var2) {
      TextView var5 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvWeekContent;
      String var4 = var1.getPlanTitle();
      CharSequence var9;
      if (var4 != null) {
         var9 = (CharSequence)var4;
      } else {
         var9 = (CharSequence)"";
      }

      var5.setText(var9);
      TextView var7 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvWeekTeacher;
      StringBuilder var6 = new StringBuilder();
      String var10 = var1.getSubjectName();
      var4 = var10;
      if (var10 == null) {
         var4 = "";
      }

      var6.append(var4);
      var6.append('-');
      var10 = var1.getTeacherName();
      var4 = var10;
      if (var10 == null) {
         var4 = "";
      }

      var6.append(var4);
      var7.setText((CharSequence)var6.toString());
      var5 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvWeekCommentContent;
      var4 = var1.getComment();
      if (var4 != null) {
         var9 = (CharSequence)var4;
      } else {
         var9 = (CharSequence)"";
      }

      var5.setText(var9);
      var5 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvWeekTime;
      var4 = var1.getCommentTime();
      if (var4 != null) {
         var9 = (CharSequence)var4;
      } else {
         var9 = (CharSequence)"";
      }

      var5.setText(var9);
      TextView var8;
      if (var1.getCanUpdate()) {
         var8 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvModify;
         Intrinsics.checkNotNullExpressionValue(var8, "binding.tvModify");
         ViewKt.visible((View)var8);
      } else {
         var8 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvModify;
         Intrinsics.checkNotNullExpressionValue(var8, "binding.tvModify");
         ViewKt.inVisible((View)var8);
      }

      if (var2) {
         int var3 = this.currentPosition;
         if (var3 == 0) {
            ((LauncherDialogCommentMessageBinding)this.getBinding()).tvPrev.setEnabled(false);
            var8 = ((LauncherDialogCommentMessageBinding)this.getBinding()).tvNext;
            if (this.getAdapter().getMAllList().size() > 1) {
               var2 = true;
            } else {
               var2 = false;
            }

            var8.setEnabled(var2);
         } else if (var3 > 0 && var3 < this.getAdapter().getMAllList().size() - 1) {
            ((LauncherDialogCommentMessageBinding)this.getBinding()).tvPrev.setEnabled(true);
            ((LauncherDialogCommentMessageBinding)this.getBinding()).tvNext.setEnabled(true);
         } else {
            ((LauncherDialogCommentMessageBinding)this.getBinding()).tvPrev.setEnabled(true);
            ((LauncherDialogCommentMessageBinding)this.getBinding()).tvNext.setEnabled(false);
         }

         if (this.currentPosition == this.getAdapter().getMAllList().size() - 1) {
            ++this.pageNo;
            this.initData(false);
         }
      }

   }

   // $FF: synthetic method
   static void updateCommentDetail$default(CommentMessageDialog var0, CommentBean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      var0.updateCommentDetail(var1, var2);
   }

   private final void updateReadStatus(CommentBean var1) {
      if (var1.isRead() == 0) {
         this.read(var1.getCommentId());
         var1.setRead(1);
         int var2 = this.currentPosition;
         this.getAdapter().notifyItemChanged(var2 + 1);
      }

   }

   public final CommentMessageDialog changeCommentWeekMode() {
      this.currentShowMode = this.COMMENT_WEEK_MODE;
      return this;
   }

   public int getLayoutId() {
      return 2131493071;
   }

   public final void initData(boolean var1) {
      WeekPlanService var2 = (WeekPlanService)Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(WeekPlanService.class);
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, this, var1, (Continuation)null) {
         final boolean $refresh;
         final WeekPlanService $service;
         int label;
         final CommentMessageDialog this$0;

         {
            this.$service = var1;
            this.this$0 = var2;
            this.$refresh = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$service, this.this$0, this.$refresh, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Exception var10000;
            label110: {
               Object var4;
               boolean var10001;
               label97: {
                  var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  Continuation var18;
                  Object var21;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           try {
                              ResultKt.throwOnFailure(var1);
                              return Unit.INSTANCE;
                           } catch (Exception var8) {
                              var10000 = var8;
                              var10001 = false;
                              break label110;
                           }
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                           break label97;
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label110;
                        }
                     }

                     try {
                        ResultKt.throwOnFailure(var1);
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label110;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);

                     HashMap var3;
                     RequestBody.Companion var5;
                     CommentMessageDialog var6;
                     JsonUtil var17;
                     try {
                        var5 = RequestBody.Companion;
                        var17 = JsonUtil.INSTANCE;
                        var3 = new HashMap();
                        var6 = this.this$0;
                        var3.put("pageSize", "10");
                        var3.put("pageNo", String.valueOf(var6.pageNo));
                        if (var6.planId != 0L) {
                           var3.put("planId", String.valueOf(var6.planId));
                        }
                     } catch (Exception var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label110;
                     }

                     Integer var7;
                     try {
                        var7 = var6.subjectType;
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label110;
                     }

                     if (var7 != null) {
                        try {
                           ((Number)var7).intValue();
                           var3.put("subjectType", String.valueOf(var6.subjectType));
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label110;
                        }
                     }

                     try {
                        Unit var28 = Unit.INSTANCE;
                        RequestBody var25 = var5.create(var17.toJson(var3), MediaType.Companion.parse("application/json;charset=utf-8"));
                        WeekPlanService var20 = this.$service;
                        var18 = (Continuation)this;
                        this.label = 1;
                        var21 = var20.teacherComment(var25, var18);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label110;
                     }

                     var1 = var21;
                     if (var21 == var4) {
                        return var4;
                     }
                  }

                  try {
                     BaseModel var22 = (BaseModel)var1;
                     var18 = (Continuation)this;
                     this.label = 2;
                     var21 = BaseModelKt.executeResponse$default(var22, (Function3)null, (Function2)null, var18, 3, (Object)null);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label110;
                  }

                  var1 = var21;
                  if (var21 == var4) {
                     return var4;
                  }
               }

               try {
                  Result var26 = (Result)var1;
                  CoroutineContext var23 = (CoroutineContext)Dispatchers.getMain();
                  Function2 var24 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var26, this.this$0, this.$refresh, (Continuation)null) {
                     final boolean $refresh;
                     final Result<Comment> $result;
                     private Object L$0;
                     int label;
                     final CommentMessageDialog this$0;

                     {
                        this.$result = var1;
                        this.this$0 = var2;
                        this.$refresh = var3;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        Function2 var3 = new <anonymous constructor>(this.$result, this.this$0, this.$refresh, var2);
                        var3.L$0 = var1;
                        return (Continuation)var3;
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
                           CoroutineScope var5 = (CoroutineScope)this.L$0;
                           Result var6 = this.$result;
                           TextView var12;
                           Group var13;
                           if (var6 instanceof Result.Success) {
                              boolean var2;
                              Unit var8;
                              label76: {
                                 Comment var7 = (Comment)((Result.Success)var6).getData();
                                 if (var7 != null) {
                                    List var3 = var7.getList();
                                    if (var3 != null) {
                                       CommentMessageDialog var9 = this.this$0;
                                       var2 = this.$refresh;
                                       if (((Collection)var3).isEmpty() ^ true) {
                                          TextView var4 = ((LauncherDialogCommentMessageBinding)var9.getBinding()).tvNoData;
                                          Intrinsics.checkNotNullExpressionValue(var4, "binding.tvNoData");
                                          if (ViewKt.isVisible((View)var4) && Intrinsics.areEqual(var9.currentPageState, var9.PAGE_STATE_COMMENT)) {
                                             var4 = ((LauncherDialogCommentMessageBinding)var9.getBinding()).tvNoData;
                                             Intrinsics.checkNotNullExpressionValue(var4, "binding.tvNoData");
                                             ViewKt.gone((View)var4);
                                             var9.showDataTipView();
                                          }

                                          if (var9.pageNo == 1) {
                                             var9.getAdapter().setData(var3);
                                             if (var2) {
                                                ((LauncherDialogCommentMessageBinding)var9.getBinding()).xrvComment.refreshComplete();
                                             }
                                          } else {
                                             var9.getAdapter().addMoreData(var3);
                                             if (Intrinsics.areEqual(var9.currentPageState, var9.PAGE_STATE_COMMENT_DETAIL)) {
                                                ((LauncherDialogCommentMessageBinding)var9.getBinding()).tvNext.setEnabled(true);
                                             }

                                             if (!var2) {
                                                ((LauncherDialogCommentMessageBinding)var9.getBinding()).xrvComment.loadMoreComplete();
                                             }
                                          }
                                       } else if (var9.pageNo == 1) {
                                          var9.getAdapter().setData(CollectionsKt.emptyList());
                                          Group var10 = ((LauncherDialogCommentMessageBinding)var9.getBinding()).groupDataTip;
                                          Intrinsics.checkNotNullExpressionValue(var10, "binding.groupDataTip");
                                          if (ViewKt.isVisible((View)var10) && Intrinsics.areEqual(var9.currentPageState, var9.PAGE_STATE_COMMENT)) {
                                             TextView var11 = ((LauncherDialogCommentMessageBinding)var9.getBinding()).tvNoData;
                                             Intrinsics.checkNotNullExpressionValue(var11, "binding.tvNoData");
                                             ViewKt.visible((View)var11);
                                             var10 = ((LauncherDialogCommentMessageBinding)var9.getBinding()).groupDataTip;
                                             Intrinsics.checkNotNullExpressionValue(var10, "binding.groupDataTip");
                                             ViewKt.gone((View)var10);
                                          }

                                          if (var2) {
                                             ((LauncherDialogCommentMessageBinding)var9.getBinding()).xrvComment.refreshComplete();
                                          }
                                       } else if (!var2) {
                                          ((LauncherDialogCommentMessageBinding)var9.getBinding()).xrvComment.loadMoreComplete();
                                          ((LauncherDialogCommentMessageBinding)var9.getBinding()).xrvComment.setNoMore(true);
                                       }

                                       var8 = Unit.INSTANCE;
                                       break label76;
                                    }
                                 }

                                 var8 = null;
                              }

                              if (var8 == null) {
                                 CommentMessageDialog var14 = this.this$0;
                                 var2 = this.$refresh;
                                 if (var14.pageNo == 1) {
                                    var14.getAdapter().setData(CollectionsKt.emptyList());
                                    if (var2) {
                                       ((LauncherDialogCommentMessageBinding)var14.getBinding()).xrvComment.refreshComplete();
                                    }

                                    if (Intrinsics.areEqual(var14.currentPageState, var14.PAGE_STATE_COMMENT)) {
                                       var12 = ((LauncherDialogCommentMessageBinding)var14.getBinding()).tvNoData;
                                       Intrinsics.checkNotNullExpressionValue(var12, "binding.tvNoData");
                                       ViewKt.visible((View)var12);
                                       var13 = ((LauncherDialogCommentMessageBinding)var14.getBinding()).groupDataTip;
                                       Intrinsics.checkNotNullExpressionValue(var13, "binding.groupDataTip");
                                       ViewKt.gone((View)var13);
                                    }
                                 }
                              }
                           } else if (this.this$0.pageNo == 1) {
                              this.this$0.getAdapter().setData(CollectionsKt.emptyList());
                              if (this.$refresh) {
                                 ((LauncherDialogCommentMessageBinding)this.this$0.getBinding()).xrvComment.refreshComplete();
                              }

                              var13 = ((LauncherDialogCommentMessageBinding)this.this$0.getBinding()).groupDataTip;
                              Intrinsics.checkNotNullExpressionValue(var13, "binding.groupDataTip");
                              if (ViewKt.isVisible((View)var13) && Intrinsics.areEqual(this.this$0.currentPageState, this.this$0.PAGE_STATE_COMMENT)) {
                                 var12 = ((LauncherDialogCommentMessageBinding)this.this$0.getBinding()).tvNoData;
                                 Intrinsics.checkNotNullExpressionValue(var12, "binding.tvNoData");
                                 ViewKt.visible((View)var12);
                                 var13 = ((LauncherDialogCommentMessageBinding)this.this$0.getBinding()).groupDataTip;
                                 Intrinsics.checkNotNullExpressionValue(var13, "binding.groupDataTip");
                                 ViewKt.gone((View)var13);
                              }
                           } else if (!this.$refresh) {
                              ((LauncherDialogCommentMessageBinding)this.this$0.getBinding()).xrvComment.loadMoreComplete();
                              ((LauncherDialogCommentMessageBinding)this.this$0.getBinding()).xrvComment.setNoMore(true);
                           }

                           return Unit.INSTANCE;
                        }
                     }
                  };
                  var24 = (Function2)var24;
                  Continuation var27 = (Continuation)this;
                  this.label = 3;
                  var1 = BuildersKt.withContext(var23, var24, var27);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label110;
               }

               if (var1 == var4) {
                  return var4;
               }

               return Unit.INSTANCE;
            }

            Exception var19 = var10000;
            var19.printStackTrace();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }

   public void initView(LauncherDialogCommentMessageBinding var1) {
      Intrinsics.checkNotNullParameter(var1, "binding");
      this.setCanceledOnTouchOutside(true);
      var1.tvWeekCommentContent.setMovementMethod(ScrollingMovementMethod.getInstance());
      ViewKt.clickDelay$default((View)var1.ivClose, (Function1)(new Function1<ImageView, Unit>(this) {
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.dismiss();
            Function0 var2 = this.this$0.onCancelListener;
            if (var2 != null) {
               var2.invoke();
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLeft, (Function1)(new Function1<ImageView, Unit>(this, var1) {
         final LauncherDialogCommentMessageBinding $binding;
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            CommentMessageDialog var2 = this.this$0;
            var2.currentPageState = var2.PAGE_STATE_COMMENT;
            this.$binding.tvTitle.setText((CharSequence)this.this$0.getContext().getString(2131820976));
            XRecyclerView var3 = this.$binding.xrvComment;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.xrvComment");
            ViewKt.visible((View)var3);
            this.this$0.showDataTipView();
            Group var4 = this.$binding.groupCommentDetail;
            Intrinsics.checkNotNullExpressionValue(var4, "binding.groupCommentDetail");
            ViewKt.gone((View)var4);
            TextView var5 = this.$binding.tvModify;
            Intrinsics.checkNotNullExpressionValue(var5, "binding.tvModify");
            ViewKt.gone((View)var5);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvPrev, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final LauncherDialogCommentMessageBinding $binding;
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.currentPosition == 1) {
               this.$binding.tvPrev.setEnabled(false);
            }

            if (this.this$0.currentPosition == this.this$0.getAdapter().getMAllList().size() - 1) {
               this.$binding.tvNext.setEnabled(true);
            }

            CommentMessageDialog var3 = this.this$0;
            var3.currentPosition = var3.currentPosition - 1;
            CommentBean var2 = (CommentBean)CollectionsKt.getOrNull((List)this.this$0.getAdapter().getMAllList(), this.this$0.currentPosition);
            if (var2 != null) {
               var3 = this.this$0;
               var3.updateReadStatus(var2);
               CommentMessageDialog.updateCommentDetail$default(var3, var2, false, 2, (Object)null);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvNext, (Function1)(new Function1<TextView, Unit>(this, var1) {
         final LauncherDialogCommentMessageBinding $binding;
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
            this.$binding = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (this.this$0.currentPosition == 0) {
               this.$binding.tvPrev.setEnabled(true);
            }

            CommentMessageDialog var3 = this.this$0;
            var3.currentPosition = var3.currentPosition + 1;
            if (this.this$0.currentPosition == this.this$0.getAdapter().getMAllList().size() - 1) {
               this.$binding.tvNext.setEnabled(false);
               var3 = this.this$0;
               var3.pageNo = var3.pageNo + 1;
               this.this$0.initData(false);
            }

            CommentBean var4 = (CommentBean)CollectionsKt.getOrNull((List)this.this$0.getAdapter().getMAllList(), this.this$0.currentPosition);
            if (var4 != null) {
               CommentMessageDialog var2 = this.this$0;
               var2.updateReadStatus(var4);
               CommentMessageDialog.updateCommentDetail$default(var2, var4, false, 2, (Object)null);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvModify, (Function1)(new Function1<TextView, Unit>(this) {
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            CommentBean var2 = (CommentBean)CollectionsKt.getOrNull((List)this.this$0.getAdapter().getMAllList(), this.this$0.currentPosition);
            if (var2 != null) {
               CommentMessageDialog var5 = this.this$0;
               Function1 var3 = var5.onModifyListener;
               if (var3 != null) {
                  var3.invoke(var2);
               }

               AddWeekPlanActivity.Companion var4 = AddWeekPlanActivity.Companion;
               Context var6 = var5.getContext();
               Intrinsics.checkNotNullExpressionValue(var6, "context");
               var4.startForEdit(var6, var2.getUserRegularPlanId(), var2.getSubjectType());
               var5.dismiss();
            }

         }
      }), 0, 0, false, 14, (Object)null);
      var1.xrvComment.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(this.getContext())));
      var1.xrvComment.setItemAnimator((RecyclerView.ItemAnimator)null);
      var1.xrvComment.addItemDecoration((RecyclerView.ItemDecoration)(new RecyclerView.ItemDecoration(this) {
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
         }

         public void getItemOffsets(Rect var1, View var2, RecyclerView var3, RecyclerView.State var4) {
            Intrinsics.checkNotNullParameter(var1, "outRect");
            Intrinsics.checkNotNullParameter(var2, "view");
            Intrinsics.checkNotNullParameter(var3, "parent");
            Intrinsics.checkNotNullParameter(var4, "state");
            var1.set(0, 0, 0, (int)this.this$0.getContext().getResources().getDimension(2131165392));
         }
      }));
      var1.xrvComment.setAdapter((RecyclerView.Adapter)this.getAdapter());
      this.initData(true);
      var1.xrvComment.setLoadingListener((XRecyclerView.LoadingListener)(new XRecyclerView.LoadingListener(this) {
         final CommentMessageDialog this$0;

         {
            this.this$0 = var1;
         }

         public void onLoadMore() {
            CommentMessageDialog var1 = this.this$0;
            var1.pageNo = var1.pageNo + 1;
            this.this$0.initData(false);
         }

         public void onRefresh() {
            this.this$0.pageNo = 1;
            this.this$0.initData(true);
         }
      }));
      if (Intrinsics.areEqual(this.currentShowMode, this.COMMENT_WEEK_MODE)) {
         var1.tvTitle.setText((CharSequence)this.getContext().getString(2131820977));
      }

      this.showDataTipView();
   }

   public void initWidthHeight() {
      DialogKt.setWidth((BaseDialog)this, 1.0F);
      Window var1 = this.getWindow();
      WindowManager.LayoutParams var2;
      if (var1 != null) {
         var2 = var1.getAttributes();
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var2.gravity = 80;
      }

      var1 = this.getWindow();
      if (var1 != null) {
         var1.setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      }

   }

   public final CommentMessageDialog setOnCancelListener(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.onCancelListener = var1;
      return this;
   }

   public final CommentMessageDialog setOnModifyListener(Function1<? super CommentBean, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.onModifyListener = var1;
      return this;
   }

   public final CommentMessageDialog setPlanId(long var1) {
      this.planId = var1;
      return this;
   }

   public final CommentMessageDialog setSubjectType(Integer var1) {
      this.subjectType = var1;
      return this;
   }

   public final CommentMessageDialog showDataTip(boolean var1) {
      this.showDataTip = var1;
      return this;
   }
}
