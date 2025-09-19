package org.objenesis.strategy;

import java.io.Serializable;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.android.Android10Instantiator;
import org.objenesis.instantiator.android.Android17Instantiator;
import org.objenesis.instantiator.android.Android18Instantiator;
import org.objenesis.instantiator.basic.AccessibleInstantiator;
import org.objenesis.instantiator.basic.ObjectInputStreamInstantiator;
import org.objenesis.instantiator.gcj.GCJInstantiator;
import org.objenesis.instantiator.perc.PercInstantiator;
import org.objenesis.instantiator.sun.SunReflectionFactoryInstantiator;
import org.objenesis.instantiator.sun.UnsafeFactoryInstantiator;

public class StdInstantiatorStrategy extends BaseInstantiatorStrategy {
   public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> var1) {
      if (!PlatformDescription.isThisJVM("Java HotSpot") && !PlatformDescription.isThisJVM("OpenJDK")) {
         if (PlatformDescription.isThisJVM("Dalvik")) {
            if (PlatformDescription.isAndroidOpenJDK()) {
               return new UnsafeFactoryInstantiator(var1);
            } else if (PlatformDescription.ANDROID_VERSION <= 10) {
               return new Android10Instantiator(var1);
            } else {
               return (ObjectInstantiator)(PlatformDescription.ANDROID_VERSION <= 17 ? new Android17Instantiator(var1) : new Android18Instantiator(var1));
            }
         } else if (PlatformDescription.isThisJVM("GNU libgcj")) {
            return new GCJInstantiator(var1);
         } else {
            return (ObjectInstantiator)(PlatformDescription.isThisJVM("PERC") ? new PercInstantiator(var1) : new UnsafeFactoryInstantiator(var1));
         }
      } else if (PlatformDescription.isGoogleAppEngine() && PlatformDescription.SPECIFICATION_VERSION.equals("1.7")) {
         return (ObjectInstantiator)(Serializable.class.isAssignableFrom(var1) ? new ObjectInputStreamInstantiator(var1) : new AccessibleInstantiator(var1));
      } else {
         return new SunReflectionFactoryInstantiator(var1);
      }
   }
}
