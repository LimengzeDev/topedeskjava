package androidx.core.location;

import android.location.LocationListener;
import android.os.Bundle;

public interface LocationListenerCompat extends LocationListener {
   void onProviderDisabled(String var1);

   void onProviderEnabled(String var1);

   void onStatusChanged(String var1, int var2, Bundle var3);
}
