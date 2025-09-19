package androidx.lifecycle;

import androidx.arch.core.util.Function;

public class Transformations {
   private Transformations() {
   }

   public static <X> LiveData<X> distinctUntilChanged(LiveData<X> var0) {
      MediatorLiveData var1 = new MediatorLiveData();
      var1.addSource(var0, new Observer<X>(var1) {
         boolean mFirstTime;
         final MediatorLiveData val$outputLiveData;

         {
            this.val$outputLiveData = var1;
            this.mFirstTime = true;
         }

         public void onChanged(X var1) {
            Object var2 = this.val$outputLiveData.getValue();
            if (this.mFirstTime || var2 == null && var1 != null || var2 != null && !var2.equals(var1)) {
               this.mFirstTime = false;
               this.val$outputLiveData.setValue(var1);
            }

         }
      });
      return var1;
   }

   public static <X, Y> LiveData<Y> map(LiveData<X> var0, Function<X, Y> var1) {
      MediatorLiveData var2 = new MediatorLiveData();
      var2.addSource(var0, new Observer<X>(var2, var1) {
         final Function val$mapFunction;
         final MediatorLiveData val$result;

         {
            this.val$result = var1;
            this.val$mapFunction = var2;
         }

         public void onChanged(X var1) {
            this.val$result.setValue(this.val$mapFunction.apply(var1));
         }
      });
      return var2;
   }

   public static <X, Y> LiveData<Y> switchMap(LiveData<X> var0, Function<X, LiveData<Y>> var1) {
      MediatorLiveData var2 = new MediatorLiveData();
      var2.addSource(var0, new Observer<X>(var1, var2) {
         LiveData<Y> mSource;
         final MediatorLiveData val$result;
         final Function val$switchMapFunction;

         {
            this.val$switchMapFunction = var1;
            this.val$result = var2;
         }

         public void onChanged(X var1) {
            LiveData var2 = (LiveData)this.val$switchMapFunction.apply(var1);
            LiveData var3 = this.mSource;
            if (var3 != var2) {
               if (var3 != null) {
                  this.val$result.removeSource(var3);
               }

               this.mSource = var2;
               if (var2 != null) {
                  this.val$result.addSource(var2, new Observer<Y>(this) {
                     final <undefinedtype> this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onChanged(Y var1) {
                        this.this$0.val$result.setValue(var1);
                     }
                  });
               }

            }
         }
      });
      return var2;
   }
}
