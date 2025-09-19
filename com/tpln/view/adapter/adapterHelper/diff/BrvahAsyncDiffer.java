package com.tpln.view.adapter.adapterHelper.diff;

import android.os.Handler;
import android.os.Looper;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001/B%\u0012\u0010\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u001b\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J%\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00028\u00002\b\u0010\u001f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010 J\u0006\u0010!\u001a\u00020\u0013J(\u0010\"\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J \u0010(\u001a\u00020\u00132\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J\u0013\u0010*\u001a\u00020\u00132\u0006\u0010+\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J\u000e\u0010,\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000eJ\u0014\u0010-\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\nJ$\u0010.\u001a\u00020\u00132\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0007R\u0018\u0010\u0003\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDiffer;", "T", "Lcom/tpln/view/adapter/adapterHelper/diff/DifferImp;", "adapter", "Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;", "config", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;", "(Lcom/tpln/view/adapter/adapterHelper/BaseQuickAdapter;Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;)V", "mListeners", "", "Lcom/tpln/view/adapter/adapterHelper/diff/ListChangeListener;", "mMainThreadExecutor", "Ljava/util/concurrent/Executor;", "mMaxScheduledGeneration", "", "mUpdateCallback", "Landroidx/recyclerview/widget/ListUpdateCallback;", "sMainThreadExecutor", "addData", "", "data", "(Ljava/lang/Object;)V", "index", "(ILjava/lang/Object;)V", "addList", "list", "", "addListListener", "listener", "changeData", "newData", "payload", "(ILjava/lang/Object;Ljava/lang/Object;)V", "clearAllListListener", "latchList", "newList", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "commitCallback", "Ljava/lang/Runnable;", "onCurrentListChanged", "previousList", "remove", "t", "removeAt", "removeListListener", "submitList", "MainThreadExecutor", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BrvahAsyncDiffer<T> implements DifferImp<T> {
   private final BaseQuickAdapter<T, ?> adapter;
   private final BrvahAsyncDifferConfig<T> config;
   private final List<ListChangeListener<T>> mListeners;
   private Executor mMainThreadExecutor;
   private int mMaxScheduledGeneration;
   private final ListUpdateCallback mUpdateCallback;
   private final Executor sMainThreadExecutor;

   // $FF: synthetic method
   public static void $r8$lambda$PybDoE_ZeKgnUJLqRwRnFo8aIJQ/* $FF was: $r8$lambda$PybDoE-ZeKgnUJLqRwRnFo8aIJQ*/(BrvahAsyncDiffer var0, int var1, List var2, DiffUtil.DiffResult var3, Runnable var4) {
      submitList$lambda-1$lambda-0(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void $r8$lambda$nwkhPI6GJrklQpnNll5ISr43Jfc(BrvahAsyncDiffer var0, List var1, List var2, int var3, Runnable var4) {
      submitList$lambda-1(var0, var1, var2, var3, var4);
   }

   public BrvahAsyncDiffer(BaseQuickAdapter<T, ?> var1, BrvahAsyncDifferConfig<T> var2) {
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Intrinsics.checkNotNullParameter(var2, "config");
      super();
      this.adapter = var1;
      this.config = var2;
      this.mUpdateCallback = (ListUpdateCallback)(new BrvahListUpdateCallback(var1));
      Executor var3 = (Executor)(new MainThreadExecutor());
      this.sMainThreadExecutor = var3;
      Executor var4 = var2.getMainThreadExecutor();
      if (var4 != null) {
         var3 = var4;
      }

      this.mMainThreadExecutor = var3;
      this.mListeners = (List)(new CopyOnWriteArrayList());
   }

   private final void latchList(List<T> var1, DiffUtil.DiffResult var2, Runnable var3) {
      List var4 = this.adapter.getData();
      this.adapter.setData$view_release(var1);
      var2.dispatchUpdatesTo(this.mUpdateCallback);
      this.onCurrentListChanged(var4, var3);
   }

   private final void onCurrentListChanged(List<? extends T> var1, Runnable var2) {
      Iterator var3 = this.mListeners.iterator();

      while(var3.hasNext()) {
         ((ListChangeListener)var3.next()).onCurrentListChanged(var1, this.adapter.getData());
      }

      if (var2 != null) {
         var2.run();
      }

   }

   // $FF: synthetic method
   public static void submitList$default(BrvahAsyncDiffer var0, List var1, Runnable var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.submitList(var1, var2);
   }

   private static final void submitList$lambda_1/* $FF was: submitList$lambda-1*/(BrvahAsyncDiffer var0, List var1, List var2, int var3, Runnable var4) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$oldList");
      DiffUtil.DiffResult var5 = DiffUtil.calculateDiff((DiffUtil.Callback)(new DiffUtil.Callback(var1, var2, var0) {
         final List<T> $newList;
         final List<T> $oldList;
         final BrvahAsyncDiffer<T> this$0;

         {
            this.$oldList = var1;
            this.$newList = var2;
            this.this$0 = var3;
         }

         public boolean areContentsTheSame(int var1, int var2) {
            Object var3 = this.$oldList.get(var1);
            Object var4 = this.$newList.get(var2);
            if (var3 != null && var4 != null) {
               return this.this$0.config.getDiffCallback().areContentsTheSame(var3, var4);
            } else if (var3 == null && var4 == null) {
               return true;
            } else {
               throw new AssertionError();
            }
         }

         public boolean areItemsTheSame(int var1, int var2) {
            Object var5 = this.$oldList.get(var1);
            Object var4 = this.$newList.get(var2);
            boolean var3;
            if (var5 != null && var4 != null) {
               var3 = this.this$0.config.getDiffCallback().areItemsTheSame(var5, var4);
            } else if (var5 == null && var4 == null) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }

         public Object getChangePayload(int var1, int var2) {
            Object var3 = this.$oldList.get(var1);
            Object var4 = this.$newList.get(var2);
            if (var3 != null && var4 != null) {
               return this.this$0.config.getDiffCallback().getChangePayload(var3, var4);
            } else {
               throw new AssertionError();
            }
         }

         public int getNewListSize() {
            return this.$newList.size();
         }

         public int getOldListSize() {
            return this.$oldList.size();
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var5, "@JvmOverloads\n    fun su…        }\n        }\n    }");
      var0.mMainThreadExecutor.execute(new BrvahAsyncDiffer$$ExternalSyntheticLambda0(var0, var3, var2, var5, var4));
   }

   private static final void submitList$lambda_1$lambda_0/* $FF was: submitList$lambda-1$lambda-0*/(BrvahAsyncDiffer var0, int var1, List var2, DiffUtil.DiffResult var3, Runnable var4) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var3, "$result");
      if (var0.mMaxScheduledGeneration == var1) {
         var0.latchList(var2, var3, var4);
      }

   }

   public final void addData(int var1, T var2) {
      List var3 = this.adapter.getData();
      this.adapter.getData().add(var1, var2);
      this.mUpdateCallback.onInserted(var1, 1);
      this.onCurrentListChanged(var3, (Runnable)null);
   }

   public final void addData(T var1) {
      List var2 = this.adapter.getData();
      this.adapter.getData().add(var1);
      this.mUpdateCallback.onInserted(var2.size(), 1);
      this.onCurrentListChanged(var2, (Runnable)null);
   }

   public final void addList(List<? extends T> var1) {
      if (var1 != null) {
         List var2 = this.adapter.getData();
         this.adapter.getData().addAll((Collection)var1);
         this.mUpdateCallback.onInserted(var2.size(), var1.size());
         this.onCurrentListChanged(var2, (Runnable)null);
      }
   }

   public void addListListener(ListChangeListener<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.mListeners.add(var1);
   }

   public final void changeData(int var1, T var2, T var3) {
      List var4 = this.adapter.getData();
      this.adapter.getData().set(var1, var2);
      this.mUpdateCallback.onChanged(var1, 1, var3);
      this.onCurrentListChanged(var4, (Runnable)null);
   }

   public final void clearAllListListener() {
      this.mListeners.clear();
   }

   public final void remove(T var1) {
      List var3 = this.adapter.getData();
      int var2 = this.adapter.getData().indexOf(var1);
      if (var2 != -1) {
         this.adapter.getData().remove(var2);
         this.mUpdateCallback.onRemoved(var2, 1);
         this.onCurrentListChanged(var3, (Runnable)null);
      }
   }

   public final void removeAt(int var1) {
      List var2 = this.adapter.getData();
      this.adapter.getData().remove(var1);
      this.mUpdateCallback.onRemoved(var1, 1);
      this.onCurrentListChanged(var2, (Runnable)null);
   }

   public final void removeListListener(ListChangeListener<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.mListeners.remove(var1);
   }

   public final void submitList(List<T> var1) {
      submitList$default(this, var1, (Runnable)null, 2, (Object)null);
   }

   public final void submitList(List<T> var1, Runnable var2) {
      int var3 = this.mMaxScheduledGeneration + 1;
      this.mMaxScheduledGeneration = var3;
      if (var1 == this.adapter.getData()) {
         if (var2 != null) {
            var2.run();
         }

      } else {
         List var4 = this.adapter.getData();
         if (var1 == null) {
            var3 = this.adapter.getData().size();
            this.adapter.setData$view_release((List)(new ArrayList()));
            this.mUpdateCallback.onRemoved(0, var3);
            this.onCurrentListChanged(var4, var2);
         } else if (this.adapter.getData().isEmpty()) {
            this.adapter.setData$view_release(var1);
            this.mUpdateCallback.onInserted(0, var1.size());
            this.onCurrentListChanged(var4, var2);
         } else {
            this.config.getBackgroundThreadExecutor().execute(new BrvahAsyncDiffer$$ExternalSyntheticLambda1(this, var4, var1, var3, var2));
         }
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDiffer$MainThreadExecutor;", "Ljava/util/concurrent/Executor;", "()V", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "execute", "", "command", "Ljava/lang/Runnable;", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class MainThreadExecutor implements Executor {
      private final Handler mHandler = new Handler(Looper.getMainLooper());

      public MainThreadExecutor() {
      }

      public void execute(Runnable var1) {
         Intrinsics.checkNotNullParameter(var1, "command");
         this.mHandler.post(var1);
      }

      public final Handler getMHandler() {
         return this.mHandler;
      }
   }
}
