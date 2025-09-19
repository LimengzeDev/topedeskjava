package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

@Metadata(
   d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0005\u001a\u00020\u0006H\u0000\u001a\u0010\u0010\u0007\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\bH\u0000\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"moduleByClassLoader", "Ljava/util/concurrent/ConcurrentMap;", "Lkotlin/reflect/jvm/internal/WeakClassLoaderBox;", "Ljava/lang/ref/WeakReference;", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "clearModuleByClassLoaderCache", "", "getOrCreateModule", "Ljava/lang/Class;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ModuleByClassLoaderKt {
   private static final ConcurrentMap<WeakClassLoaderBox, WeakReference<RuntimeModuleData>> moduleByClassLoader = (ConcurrentMap)(new ConcurrentHashMap());

   public static final void clearModuleByClassLoaderCache() {
      moduleByClassLoader.clear();
   }

   public static final RuntimeModuleData getOrCreateModule(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassLoader var2 = ReflectClassUtilKt.getSafeClassLoader(var0);
      WeakClassLoaderBox var17 = new WeakClassLoaderBox(var2);
      ConcurrentMap var4 = moduleByClassLoader;
      WeakReference var3 = (WeakReference)var4.get(var17);
      RuntimeModuleData var1;
      if (var3 != null) {
         var1 = (RuntimeModuleData)var3.get();
         if (var1 != null) {
            return var1;
         }

         var4.remove(var17, var3);
      }

      var1 = RuntimeModuleData.Companion.create(var2);

      Throwable var10000;
      while(true) {
         boolean var10001;
         ConcurrentMap var19;
         WeakReference var21;
         try {
            var19 = moduleByClassLoader;
            var3 = new WeakReference(var1);
            var21 = (WeakReference)var19.putIfAbsent(var17, var3);
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break;
         }

         if (var21 == null) {
            var17.setTemporaryStrongRef((ClassLoader)null);
            return var1;
         }

         RuntimeModuleData var20;
         try {
            var20 = (RuntimeModuleData)var21.get();
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break;
         }

         if (var20 != null) {
            var17.setTemporaryStrongRef((ClassLoader)null);
            return var20;
         }

         try {
            var19.remove(var17, var21);
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break;
         }
      }

      Throwable var18 = var10000;
      var17.setTemporaryStrongRef((ClassLoader)null);
      throw var18;
   }
}
