package androidx.room;

import androidx.lifecycle.LiveData;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

class InvalidationLiveDataContainer {
   private final RoomDatabase mDatabase;
   final Set<LiveData> mLiveDataSet = Collections.newSetFromMap(new IdentityHashMap());

   InvalidationLiveDataContainer(RoomDatabase var1) {
      this.mDatabase = var1;
   }

   <T> LiveData<T> create(String[] var1, boolean var2, Callable<T> var3) {
      return new RoomTrackingLiveData(this.mDatabase, this, var2, var3, var1);
   }

   void onActive(LiveData var1) {
      this.mLiveDataSet.add(var1);
   }

   void onInactive(LiveData var1) {
      this.mLiveDataSet.remove(var1);
   }
}
