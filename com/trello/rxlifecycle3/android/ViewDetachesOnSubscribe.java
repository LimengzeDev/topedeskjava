package com.trello.rxlifecycle3.android;

import android.view.View;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.MainThreadDisposable;

final class ViewDetachesOnSubscribe implements ObservableOnSubscribe<Object> {
   static final Object SIGNAL = new Object();
   final View view;

   public ViewDetachesOnSubscribe(View var1) {
      this.view = var1;
   }

   public void subscribe(ObservableEmitter<Object> var1) throws Exception {
      MainThreadDisposable.verifyMainThread();
      EmitterListener var2 = new EmitterListener(this, var1);
      var1.setDisposable(var2);
      this.view.addOnAttachStateChangeListener(var2);
   }

   class EmitterListener extends MainThreadDisposable implements View.OnAttachStateChangeListener {
      final ObservableEmitter<Object> emitter;
      final ViewDetachesOnSubscribe this$0;

      public EmitterListener(ViewDetachesOnSubscribe var1, ObservableEmitter var2) {
         this.this$0 = var1;
         this.emitter = var2;
      }

      protected void onDispose() {
         this.this$0.view.removeOnAttachStateChangeListener(this);
      }

      public void onViewAttachedToWindow(View var1) {
      }

      public void onViewDetachedFromWindow(View var1) {
         this.emitter.onNext(ViewDetachesOnSubscribe.SIGNAL);
      }
   }
}
