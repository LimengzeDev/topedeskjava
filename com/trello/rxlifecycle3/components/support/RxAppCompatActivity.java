package com.trello.rxlifecycle3.components.support;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.trello.rxlifecycle3.LifecycleProvider;
import com.trello.rxlifecycle3.LifecycleTransformer;
import com.trello.rxlifecycle3.RxLifecycle;
import com.trello.rxlifecycle3.android.ActivityEvent;
import com.trello.rxlifecycle3.android.RxLifecycleAndroid;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;

public abstract class RxAppCompatActivity extends AppCompatActivity implements LifecycleProvider<ActivityEvent> {
   private final BehaviorSubject<ActivityEvent> lifecycleSubject = BehaviorSubject.create();

   public RxAppCompatActivity() {
   }

   public RxAppCompatActivity(int var1) {
      super(var1);
   }

   public final <T> LifecycleTransformer<T> bindToLifecycle() {
      return RxLifecycleAndroid.bindActivity(this.lifecycleSubject);
   }

   public final <T> LifecycleTransformer<T> bindUntilEvent(ActivityEvent var1) {
      return RxLifecycle.bindUntilEvent(this.lifecycleSubject, var1);
   }

   public final Observable<ActivityEvent> lifecycle() {
      return this.lifecycleSubject.hide();
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.lifecycleSubject.onNext(ActivityEvent.CREATE);
   }

   protected void onDestroy() {
      this.lifecycleSubject.onNext(ActivityEvent.DESTROY);
      super.onDestroy();
   }

   protected void onPause() {
      this.lifecycleSubject.onNext(ActivityEvent.PAUSE);
      super.onPause();
   }

   protected void onResume() {
      super.onResume();
      this.lifecycleSubject.onNext(ActivityEvent.RESUME);
   }

   protected void onStart() {
      super.onStart();
      this.lifecycleSubject.onNext(ActivityEvent.START);
   }

   protected void onStop() {
      this.lifecycleSubject.onNext(ActivityEvent.STOP);
      super.onStop();
   }
}
