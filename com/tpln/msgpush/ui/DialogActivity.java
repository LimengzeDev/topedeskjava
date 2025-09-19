package com.tpln.msgpush.ui;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.tpln.msgpush.dialog.DisturbAddEditDialog;
import com.tpln.msgpush.dialog.DisturbSettingDialog;
import com.tpln.msgpush.entity.DisturbTimeEntity;
import com.tpln.msgpush.utils.DisturbManager;
import com.tpln.msgpush.utils.FloatWindowManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\bJ\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\bH\u0014J\u0018\u0010\u0013\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u0014\u001a\u00020\bH\u0002J3\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"},
   d2 = {"Lcom/tpln/msgpush/ui/DialogActivity;", "Landroid/app/Activity;", "()V", "addDialog", "Lcom/tpln/msgpush/dialog/DisturbAddEditDialog;", "dialog", "Lcom/tpln/msgpush/dialog/DisturbSettingDialog;", "addData", "", "disturbTimeEntity", "Lcom/tpln/msgpush/entity/DisturbTimeEntity;", "deleteData", "position", "", "dismissAddDialog", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "showAddEditDialog", "showSettingDialog", "updateAddDialogData", "startTime", "", "endTime", "repeatDays", "", "repeatDaysStr", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "updateData", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DialogActivity extends Activity {
   private DisturbAddEditDialog addDialog;
   private DisturbSettingDialog dialog;

   private final void showSettingDialog() {
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope((CoroutineContext)Dispatchers.getIO()), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final DialogActivity this$0;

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
               DisturbManager var6 = DisturbManager.INSTANCE;
               Continuation var3 = (Continuation)this;
               this.label = 1;
               Object var8 = var6.getAllDisturbTime(var3);
               var1 = var8;
               if (var8 == var4) {
                  return var4;
               }
            }

            List var9 = (List)var1;
            CoroutineContext var7 = (CoroutineContext)Dispatchers.getMain();
            Function2 var10 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var9, (Continuation)null) {
               final List<DisturbTimeEntity> $dataList;
               int label;
               final DialogActivity this$0;

               {
                  this.this$0 = var1;
                  this.$dataList = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$dataList, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     if (this.this$0.dialog == null) {
                        this.this$0.dialog = new DisturbSettingDialog(this.$dataList, this.this$0);
                     }

                     DisturbSettingDialog var2 = this.this$0.dialog;
                     if (var2 != null) {
                        var2.setCancelable(false);
                     }

                     var2 = this.this$0.dialog;
                     if (var2 != null) {
                        var2.setCanceledOnTouchOutside(false);
                     }

                     var2 = this.this$0.dialog;
                     if (var2 != null) {
                        var2.show();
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
   }

   public final void addData(DisturbTimeEntity var1) {
      Intrinsics.checkNotNullParameter(var1, "disturbTimeEntity");
      DisturbSettingDialog var4 = this.dialog;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if (!var4.isShowing()) {
            var2 = true;
         }
      }

      if (var2) {
         this.showSettingDialog();
      }

      var4 = this.dialog;
      if (var4 != null) {
         var4.addData(var1);
      }

   }

   public final void deleteData(int var1) {
      DisturbSettingDialog var4 = this.dialog;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if (!var4.isShowing()) {
            var2 = true;
         }
      }

      if (var2) {
         this.showSettingDialog();
      }

      var4 = this.dialog;
      if (var4 != null) {
         var4.deleteData(var1);
      }

   }

   public final void dismissAddDialog() {
      DisturbAddEditDialog var2 = this.addDialog;
      boolean var1 = true;
      if (var2 == null || !var2.isShowing()) {
         var1 = false;
      }

      if (var1) {
         var2 = this.addDialog;
         if (var2 != null) {
            var2.dismiss();
         }

         this.addDialog = null;
      }

   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      FloatWindowManager.INSTANCE.onDestroyMsg();
      this.getWindow().setBackgroundDrawable((Drawable)(new ColorDrawable(0)));
      this.showSettingDialog();
   }

   protected void onDestroy() {
      super.onDestroy();
      DisturbSettingDialog var1 = this.dialog;
      if (var1 != null) {
         var1.dismiss();
      }

      this.dialog = null;
      DisturbAddEditDialog var2 = this.addDialog;
      if (var2 != null) {
         var2.dismiss();
      }

      this.addDialog = null;
   }

   public final void showAddEditDialog(DisturbTimeEntity var1, int var2) {
      DisturbAddEditDialog var3 = this.addDialog;
      if (var3 == null) {
         this.addDialog = new DisturbAddEditDialog(var1, var2, this);
      } else if (var3 != null) {
         var3.updateAllData(var1);
      }

      DisturbAddEditDialog var4 = this.addDialog;
      if (var4 != null) {
         var4.setCancelable(false);
      }

      var4 = this.addDialog;
      if (var4 != null) {
         var4.setCanceledOnTouchOutside(false);
      }

      var4 = this.addDialog;
      if (var4 != null) {
         var4.show();
      }

   }

   public final void updateAddDialogData(Long var1, Long var2, String var3, String var4) {
      DisturbAddEditDialog var5 = this.addDialog;
      if (var5 != null) {
         var5.refreshData(var1, var2, var3, var4);
      }

   }

   public final void updateData(DisturbTimeEntity var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "disturbTimeEntity");
      DisturbSettingDialog var5 = this.dialog;
      boolean var4 = false;
      boolean var3 = var4;
      if (var5 != null) {
         var3 = var4;
         if (!var5.isShowing()) {
            var3 = true;
         }
      }

      if (var3) {
         this.showSettingDialog();
      }

      var5 = this.dialog;
      if (var5 != null) {
         var5.updateData(var1, var2);
      }

   }
}
