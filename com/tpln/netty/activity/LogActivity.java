package com.tpln.netty.activity;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.utils.LDBus;
import com.tpln.netty.R;
import com.tpln.netty.TpNetty;
import com.tpln.netty.util.NetUti;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0012B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000bH\u0014J\b\u0010\u0010\u001a\u00020\u000bH\u0014J\b\u0010\u0011\u001a\u00020\u000bH\u0003R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/netty/activity/LogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "dataList", "", "", "lastTime", "", "logList", "Landroidx/recyclerview/widget/RecyclerView;", "initRecyclerView", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "registLogObs", "TextListAdapter", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LogActivity extends AppCompatActivity {
   public Map<Integer, View> _$_findViewCache;
   private final List<String> dataList;
   private long lastTime;
   private RecyclerView logList;

   // $FF: synthetic method
   public static boolean $r8$lambda$ifwnSQU4j51bRQgJzjzEpyQVN8c(LogActivity var0, View var1, MotionEvent var2) {
      return registLogObs$lambda-0(var0, var1, var2);
   }

   public LogActivity() {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super();
      this.dataList = (List)(new ArrayList());
   }

   private final void initRecyclerView() {
      View var1 = this.findViewById(R.id.logList);
      Intrinsics.checkNotNullExpressionValue(var1, "findViewById(R.id.logList)");
      RecyclerView var3 = (RecyclerView)var1;
      this.logList = var3;
      Object var2 = null;
      RecyclerView var4 = var3;
      if (var3 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("logList");
         var4 = null;
      }

      var4.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this)));
      var4 = this.logList;
      if (var4 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("logList");
         var4 = (RecyclerView)var2;
      }

      var4.setAdapter((RecyclerView.Adapter)(new TextListAdapter(this.dataList)));
   }

   private final void registLogObs() {
      LDBus.INSTANCE.multiObservers((LifecycleOwner)this, "netty-log", (Function1)(new Function1<Object, Unit>(this) {
         final LogActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var1, (Continuation)null) {
               final Object $it;
               int label;
               final LogActivity this$0;

               {
                  this.this$0 = var1;
                  this.$it = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$it, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     int var2 = this.this$0.dataList.size();
                     Object var3 = null;
                     RecyclerView var4;
                     RecyclerView var5;
                     RecyclerView.Adapter var6;
                     if (var2 > 10000) {
                        this.this$0.dataList.remove(0);
                        var4 = this.this$0.logList;
                        var5 = var4;
                        if (var4 == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("logList");
                           var5 = null;
                        }

                        var6 = var5.getAdapter();
                        if (var6 != null) {
                           var6.notifyItemRemoved(0);
                        }
                     }

                     this.this$0.dataList.add(this.$it.toString());
                     var4 = this.this$0.logList;
                     var5 = var4;
                     if (var4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("logList");
                        var5 = null;
                     }

                     var6 = var5.getAdapter();
                     if (var6 != null) {
                        var6.notifyItemInserted(this.this$0.dataList.size() - 1);
                     }

                     if (System.currentTimeMillis() - this.this$0.lastTime > 2000L) {
                        var5 = this.this$0.logList;
                        if (var5 == null) {
                           Intrinsics.throwUninitializedPropertyAccessException("logList");
                           var5 = (RecyclerView)var3;
                        }

                        var5.scrollToPosition(this.this$0.dataList.size() - 1);
                     }

                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }), 2, (Object)null);
         }
      }));
      RecyclerView var2 = this.logList;
      RecyclerView var1 = var2;
      if (var2 == null) {
         Intrinsics.throwUninitializedPropertyAccessException("logList");
         var1 = null;
      }

      var1.setOnTouchListener(new LogActivity$$ExternalSyntheticLambda0(this));
   }

   private static final boolean registLogObs$lambda_0/* $FF was: registLogObs$lambda-0*/(LogActivity var0, View var1, MotionEvent var2) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.lastTime = System.currentTimeMillis();
      return false;
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      NetUti.INSTANCE.setNeedSendLogByLDbus(true);
      this.setContentView(R.layout.netty_log_activity);
      this.initRecyclerView();
      this.registLogObs();
   }

   protected void onDestroy() {
      super.onDestroy();
      NetUti.INSTANCE.setNeedSendLogByLDbus(false);
      LDBus.INSTANCE.remove("netty-log");
      this.dataList.clear();
   }

   protected void onResume() {
      super.onResume();
      TpNetty.INSTANCE.checkAndReConnect();
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0011B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\bH\u0017J\u001c\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lcom/tpln/netty/activity/LogActivity$TextListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/tpln/netty/activity/LogActivity$TextListAdapter$TextViewHolder;", "dataList", "", "", "(Ljava/util/List;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "TextViewHolder", "netty_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class TextListAdapter extends RecyclerView.Adapter<TextViewHolder> {
      private final List<String> dataList;

      public TextListAdapter(List<String> var1) {
         Intrinsics.checkNotNullParameter(var1, "dataList");
         super();
         this.dataList = var1;
      }

      public int getItemCount() {
         return this.dataList.size();
      }

      public void onBindViewHolder(TextViewHolder var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "holder");
         if (var2 % 2 == 0) {
            var1.getTextView().setBackgroundColor(Color.parseColor("#eeeeee"));
         } else {
            var1.getTextView().setBackgroundColor(-1);
         }

         var1.getTextView().setText((CharSequence)this.dataList.get(var2));
         var1.getTextPosition().setText((CharSequence)String.valueOf(var2 + 1));
      }

      public TextViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "parent");
         View var3 = LayoutInflater.from(var1.getContext()).inflate(R.layout.text_view_item, var1, false);
         Intrinsics.checkNotNullExpressionValue(var3, "view");
         return new TextViewHolder(this, var3);
      }

      @Metadata(
         d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"},
         d2 = {"Lcom/tpln/netty/activity/LogActivity$TextListAdapter$TextViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Lcom/tpln/netty/activity/LogActivity$TextListAdapter;Landroid/view/View;)V", "textPosition", "Landroid/widget/TextView;", "getTextPosition", "()Landroid/widget/TextView;", "textView", "getTextView", "netty_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public final class TextViewHolder extends RecyclerView.ViewHolder {
         private final TextView textPosition;
         private final TextView textView;
         final TextListAdapter this$0;

         public TextViewHolder(TextListAdapter var1, View var2) {
            Intrinsics.checkNotNullParameter(var2, "itemView");
            this.this$0 = var1;
            super(var2);
            View var3 = var2.findViewById(R.id.logTv);
            Intrinsics.checkNotNullExpressionValue(var3, "itemView.findViewById(R.id.logTv)");
            this.textView = (TextView)var3;
            var3 = var2.findViewById(R.id.positionTv);
            Intrinsics.checkNotNullExpressionValue(var3, "itemView.findViewById(R.id.positionTv)");
            this.textPosition = (TextView)var3;
         }

         public final TextView getTextPosition() {
            return this.textPosition;
         }

         public final TextView getTextView() {
            return this.textView;
         }
      }
   }
}
