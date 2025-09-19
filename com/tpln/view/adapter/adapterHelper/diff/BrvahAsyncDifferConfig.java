package com.tpln.view.adapter.adapterHelper.diff;

import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u000eB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;", "T", "", "mainThreadExecutor", "Ljava/util/concurrent/Executor;", "backgroundThreadExecutor", "diffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "getBackgroundThreadExecutor", "()Ljava/util/concurrent/Executor;", "getDiffCallback", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "getMainThreadExecutor", "Builder", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BrvahAsyncDifferConfig<T> {
   private final Executor backgroundThreadExecutor;
   private final DiffUtil.ItemCallback<T> diffCallback;
   private final Executor mainThreadExecutor;

   public BrvahAsyncDifferConfig(Executor var1, Executor var2, DiffUtil.ItemCallback<T> var3) {
      Intrinsics.checkNotNullParameter(var2, "backgroundThreadExecutor");
      Intrinsics.checkNotNullParameter(var3, "diffCallback");
      super();
      this.mainThreadExecutor = var1;
      this.backgroundThreadExecutor = var2;
      this.diffCallback = var3;
   }

   public final Executor getBackgroundThreadExecutor() {
      return this.backgroundThreadExecutor;
   }

   public final DiffUtil.ItemCallback<T> getDiffCallback() {
      return this.diffCallback;
   }

   public final Executor getMainThreadExecutor() {
      return this.mainThreadExecutor;
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u000eB\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0002\u0010\u0005J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"},
      d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig$Builder;", "T", "", "mDiffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "(Landroidx/recyclerview/widget/DiffUtil$ItemCallback;)V", "mBackgroundThreadExecutor", "Ljava/util/concurrent/Executor;", "mMainThreadExecutor", "build", "Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig;", "setBackgroundThreadExecutor", "executor", "setMainThreadExecutor", "Companion", "view_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder<T> {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      private static Executor sDiffExecutor;
      private static final Object sExecutorLock = new Object();
      private Executor mBackgroundThreadExecutor;
      private final DiffUtil.ItemCallback<T> mDiffCallback;
      private Executor mMainThreadExecutor;

      public Builder(DiffUtil.ItemCallback<T> var1) {
         Intrinsics.checkNotNullParameter(var1, "mDiffCallback");
         super();
         this.mDiffCallback = var1;
      }

      public final BrvahAsyncDifferConfig<T> build() {
         if (this.mBackgroundThreadExecutor == null) {
            Object var1 = sExecutorLock;
            synchronized(var1){}

            try {
               if (sDiffExecutor == null) {
                  sDiffExecutor = (Executor)Executors.newFixedThreadPool(2);
               }

               Unit var2 = Unit.INSTANCE;
            } finally {
               ;
            }

            this.mBackgroundThreadExecutor = sDiffExecutor;
         }

         Executor var6 = this.mMainThreadExecutor;
         Executor var5 = this.mBackgroundThreadExecutor;
         Intrinsics.checkNotNull(var5);
         return new BrvahAsyncDifferConfig(var6, var5, this.mDiffCallback);
      }

      public final Builder<T> setBackgroundThreadExecutor(Executor var1) {
         this.mBackgroundThreadExecutor = var1;
         return this;
      }

      public final Builder<T> setMainThreadExecutor(Executor var1) {
         this.mMainThreadExecutor = var1;
         return this;
      }

      @Metadata(
         d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"},
         d2 = {"Lcom/tpln/view/adapter/adapterHelper/diff/BrvahAsyncDifferConfig$Builder$Companion;", "", "()V", "sDiffExecutor", "Ljava/util/concurrent/Executor;", "sExecutorLock", "view_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class Companion {
         private Companion() {
         }

         // $FF: synthetic method
         public Companion(DefaultConstructorMarker var1) {
            this();
         }
      }
   }
}
