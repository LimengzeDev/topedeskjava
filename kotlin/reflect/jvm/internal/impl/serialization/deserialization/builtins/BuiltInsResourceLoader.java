package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import kotlin.jvm.internal.Intrinsics;

public final class BuiltInsResourceLoader {
   public final InputStream loadResource(String var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      ClassLoader var2 = this.getClass().getClassLoader();
      if (var2 == null) {
         return ClassLoader.getSystemResourceAsStream(var1);
      } else {
         URL var3 = var2.getResource(var1);
         if (var3 == null) {
            return null;
         } else {
            URLConnection var4 = var3.openConnection();
            var4.setUseCaches(false);
            return var4.getInputStream();
         }
      }
   }
}
