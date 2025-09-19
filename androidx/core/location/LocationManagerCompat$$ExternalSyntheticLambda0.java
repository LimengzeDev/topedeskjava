package androidx.core.location;

import android.location.Location;
import androidx.core.util.Consumer;

// $FF: synthetic class
public final class LocationManagerCompat$$ExternalSyntheticLambda0 implements Runnable {
   public final Consumer f$0;
   public final Location f$1;

   // $FF: synthetic method
   public LocationManagerCompat$$ExternalSyntheticLambda0(Consumer var1, Location var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run() {
      LocationManagerCompat.lambda$getCurrentLocation$0(this.f$0, this.f$1);
   }
}
