package com.trello.rxlifecycle3.components.support;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.trello.rxlifecycle3.LifecycleProvider;
import com.trello.rxlifecycle3.LifecycleTransformer;
import com.trello.rxlifecycle3.RxLifecycle;
import com.trello.rxlifecycle3.android.FragmentEvent;
import com.trello.rxlifecycle3.android.RxLifecycleAndroid;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;

public abstract class RxFragment extends Fragment implements LifecycleProvider<FragmentEvent> {
   private final BehaviorSubject<FragmentEvent> lifecycleSubject = BehaviorSubject.create();

   public RxFragment() {
   }

   public RxFragment(int var1) {
      super(var1);
   }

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

   public void onHiddenChanged(boolean var1) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   public void onPause() {
      this.lifecycleSubject.onNext(FragmentEvent.PAUSE);
      super.onPause();
   }

   public void onResume() {
      super.onResume();
      this.lifecycleSubject.onNext(FragmentEvent.RESUME);
      SensorsDataAutoTrackHelper.trackFragmentResume(this);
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
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }
}
