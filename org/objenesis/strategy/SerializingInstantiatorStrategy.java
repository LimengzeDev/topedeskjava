package org.objenesis.strategy;

import java.io.NotSerializableException;
import java.io.Serializable;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.android.AndroidSerializationInstantiator;
import org.objenesis.instantiator.basic.ObjectInputStreamInstantiator;
import org.objenesis.instantiator.basic.ObjectStreamClassInstantiator;
import org.objenesis.instantiator.gcj.GCJSerializationInstantiator;
import org.objenesis.instantiator.perc.PercSerializationInstantiator;
import org.objenesis.instantiator.sun.SunReflectionFactorySerializationInstantiator;

public class SerializingInstantiatorStrategy extends BaseInstantiatorStrategy {
   public <T> ObjectInstantiator<T> newInstantiatorOf(Class<T> var1) {
      if (Serializable.class.isAssignableFrom(var1)) {
         if (!PlatformDescription.JVM_NAME.startsWith("Java HotSpot") && !PlatformDescription.isThisJVM("OpenJDK")) {
            if (PlatformDescription.JVM_NAME.startsWith("Dalvik")) {
               return (ObjectInstantiator)(PlatformDescription.isAndroidOpenJDK() ? new ObjectStreamClassInstantiator(var1) : new AndroidSerializationInstantiator(var1));
            } else if (PlatformDescription.JVM_NAME.startsWith("GNU libgcj")) {
               return new GCJSerializationInstantiator(var1);
            } else {
               return (ObjectInstantiator)(PlatformDescription.JVM_NAME.startsWith("PERC") ? new PercSerializationInstantiator(var1) : new SunReflectionFactorySerializationInstantiator(var1));
            }
         } else {
            return (ObjectInstantiator)(PlatformDescription.isGoogleAppEngine() && PlatformDescription.SPECIFICATION_VERSION.equals("1.7") ? new ObjectInputStreamInstantiator(var1) : new SunReflectionFactorySerializationInstantiator(var1));
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" not serializable");
         throw new ObjenesisException(new NotSerializableException(var2.toString()));
      }
   }
}
