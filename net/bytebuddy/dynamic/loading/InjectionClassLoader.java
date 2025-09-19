package net.bytebuddy.dynamic.loading;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

public abstract class InjectionClassLoader extends ClassLoader {
   private final AtomicBoolean sealed;

   static {
      doRegisterAsParallelCapable();
   }

   protected InjectionClassLoader(@MaybeNull ClassLoader var1, boolean var2) {
      super(var1);
      this.sealed = new AtomicBoolean(var2);
   }

   private static void doRegisterAsParallelCapable() {
      try {
         Method var0 = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable");
         var0.setAccessible(true);
         var0.invoke((Object)null);
      } finally {
         return;
      }

   }

   public Class<?> defineClass(String var1, byte[] var2) throws ClassNotFoundException {
      return (Class)this.defineClasses(Collections.singletonMap(var1, var2)).get(var1);
   }

   public Map<String, Class<?>> defineClasses(Map<String, byte[]> var1) throws ClassNotFoundException {
      if (!this.sealed.get()) {
         return this.doDefineClasses(var1);
      } else {
         throw new IllegalStateException("Cannot inject classes into a sealed class loader");
      }
   }

   protected abstract Map<String, Class<?>> doDefineClasses(Map<String, byte[]> var1) throws ClassNotFoundException;

   public boolean isSealed() {
      return this.sealed.get();
   }

   public boolean seal() {
      return this.sealed.getAndSet(true) ^ true;
   }

   public static enum Strategy implements ClassLoadingStrategy<InjectionClassLoader> {
      private static final Strategy[] $VALUES;
      INSTANCE;

      static {
         Strategy var0 = new Strategy("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Strategy[]{var0};
      }

      public Map<TypeDescription, Class<?>> load(@MaybeNull InjectionClassLoader var1, Map<TypeDescription, byte[]> var2) {
         StringBuilder var9;
         if (var1 == null) {
            var9 = new StringBuilder();
            var9.append("Cannot add types to bootstrap class loader: ");
            var9.append(var2);
            throw new IllegalArgumentException(var9.toString());
         } else {
            LinkedHashMap var4 = new LinkedHashMap();
            HashMap var3 = new HashMap();
            Iterator var6 = var2.entrySet().iterator();

            while(var6.hasNext()) {
               Map.Entry var5 = (Map.Entry)var6.next();
               var4.put(((TypeDescription)var5.getKey()).getName(), var5.getValue());
               var3.put(((TypeDescription)var5.getKey()).getName(), var5.getKey());
            }

            HashMap var13 = new HashMap();

            ClassNotFoundException var10000;
            label34: {
               Iterator var12;
               boolean var10001;
               try {
                  var12 = var1.defineClasses(var4).entrySet().iterator();
               } catch (ClassNotFoundException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label34;
               }

               while(true) {
                  try {
                     if (!var12.hasNext()) {
                        return var13;
                     }

                     Map.Entry var10 = (Map.Entry)var12.next();
                     var13.put(var3.get(var10.getKey()), var10.getValue());
                  } catch (ClassNotFoundException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }
               }
            }

            ClassNotFoundException var11 = var10000;
            var9 = new StringBuilder();
            var9.append("Cannot load classes: ");
            var9.append(var2);
            throw new IllegalStateException(var9.toString(), var11);
         }
      }
   }
}
