package com.trello.rxlifecycle3.android;

import android.view.View;
import com.trello.rxlifecycle3.LifecycleTransformer;
import com.trello.rxlifecycle3.OutsideLifecycleException;
import com.trello.rxlifecycle3.RxLifecycle;
import com.trello.rxlifecycle3.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

public class RxLifecycleAndroid {
   private static final Function<ActivityEvent, ActivityEvent> ACTIVITY_LIFECYCLE = new Function<ActivityEvent, ActivityEvent>() {
      public ActivityEvent apply(ActivityEvent var1) throws Exception {
         switch (null.$SwitchMap$com$trello$rxlifecycle3$android$ActivityEvent[var1.ordinal()]) {
            case 1:
               return ActivityEvent.DESTROY;
            case 2:
               return ActivityEvent.STOP;
            case 3:
               return ActivityEvent.PAUSE;
            case 4:
               return ActivityEvent.STOP;
            case 5:
               return ActivityEvent.DESTROY;
            case 6:
               throw new OutsideLifecycleException("Cannot bind to Activity lifecycle when outside of it.");
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append("Binding to ");
               var2.append(var1);
               var2.append(" not yet implemented");
               throw new UnsupportedOperationException(var2.toString());
         }
      }
   };
   private static final Function<FragmentEvent, FragmentEvent> FRAGMENT_LIFECYCLE = new Function<FragmentEvent, FragmentEvent>() {
      public FragmentEvent apply(FragmentEvent var1) throws Exception {
         switch (null.$SwitchMap$com$trello$rxlifecycle3$android$FragmentEvent[var1.ordinal()]) {
            case 1:
               return FragmentEvent.DETACH;
            case 2:
               return FragmentEvent.DESTROY;
            case 3:
               return FragmentEvent.DESTROY_VIEW;
            case 4:
               return FragmentEvent.STOP;
            case 5:
               return FragmentEvent.PAUSE;
            case 6:
               return FragmentEvent.STOP;
            case 7:
               return FragmentEvent.DESTROY_VIEW;
            case 8:
               return FragmentEvent.DESTROY;
            case 9:
               return FragmentEvent.DETACH;
            case 10:
               throw new OutsideLifecycleException("Cannot bind to Fragment lifecycle when outside of it.");
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append("Binding to ");
               var2.append(var1);
               var2.append(" not yet implemented");
               throw new UnsupportedOperationException(var2.toString());
         }
      }
   };

   private RxLifecycleAndroid() {
      throw new AssertionError("No instances");
   }

   public static <T> LifecycleTransformer<T> bindActivity(Observable<ActivityEvent> var0) {
      return RxLifecycle.bind(var0, ACTIVITY_LIFECYCLE);
   }

   public static <T> LifecycleTransformer<T> bindFragment(Observable<FragmentEvent> var0) {
      return RxLifecycle.bind(var0, FRAGMENT_LIFECYCLE);
   }

   public static <T> LifecycleTransformer<T> bindView(View var0) {
      Preconditions.checkNotNull(var0, "view == null");
      return RxLifecycle.bind(Observable.create(new ViewDetachesOnSubscribe(var0)));
   }
}
