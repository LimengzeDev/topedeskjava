package com.trello.rxlifecycle3.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.trello.rxlifecycle3.LifecycleProvider;
import com.trello.rxlifecycle3.LifecycleTransformer;
import com.trello.rxlifecycle3.RxLifecycle;
import com.trello.rxlifecycle3.android.FragmentEvent;
import com.trello.rxlifecycle3.android.RxLifecycleAndroid;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;

public abstract class RxAppCompatDialogFragment extends AppCompatDialogFragment implements LifecycleProvider<FragmentEvent> {
   private final BehaviorSubject<FragmentEvent> lifecycleSubject = BehaviorSubject.create();

   public final <T> LifecycleTransformer<T> bindToLifecycle() {
      return RxLifecycleAndroid.bindFragment(this.lifecycleSubject);
   }

   public final <T> LifecycleTransformer<T> bindUntilEvent(FragmentEvent var1) {
      return RxLifecycle.bindUntilEvent(this.lifecycleSubject, var1);
   }

   public final Observable<FragmentEvent> lifecycle() {
      return this.lifecycleSubject.hide();
   }

   public void onAttach(Activity var1) {
      super.onAttach(var1);
      this.lifecycleSubject.onNext(FragmentEvent.ATTACH);
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.lifecycleSubject.onNext(FragmentEvent.CREATE);
   }

   public void onDestroy() {
      this.lifecycleSubject.onNext(FragmentEvent.DESTROY);
      super.onDestroy();
   }

   public void onDestroyView() {
      this.lifecycleSubject.onNext(FragmentEvent.DESTROY_VIEW);
      super.onDestroyView();
   }

   public void onDetach() {
      this.lifecycleSubject.onNext(FragmentEvent.DETACH);
      super.onDetach();
   }

   public void onPause() {
      this.lifecycleSubject.onNext(FragmentEvent.PAUSE);
      super.onPause();
   }

   public void onResume() {
      super.onResume();
      this.lifecycleSubject.onNext(FragmentEvent.RESUME);
   }

   public void onStart() {
      super.onStart();
      this.lifecycleSubject.onNext(FragmentEvent.START);
   }

   public void onStop() {
      this.lifecycleSubject.onNext(FragmentEvent.STOP);
      super.onStop();
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      this.lifecycleSubject.onNext(FragmentEvent.CREATE_VIEW);
   }
}
