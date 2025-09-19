package androidx.work.impl.model;

import androidx.lifecycle.LiveData;

public interface PreferenceDao {
   Long getLongValue(String var1);

   LiveData<Long> getObservableLongValue(String var1);

   void insertPreference(Preference var1);
}
