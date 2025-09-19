package kotlinx.coroutines.internal;

import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J*\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\tj\u0002`\n2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u0005\u001a(\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\tj\u0002`\n0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lkotlinx/coroutines/internal/WeakMapCtorCache;", "Lkotlinx/coroutines/internal/CtorCache;", "()V", "cacheLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "exceptionCtors", "Ljava/util/WeakHashMap;", "Ljava/lang/Class;", "", "Lkotlin/Function1;", "Lkotlinx/coroutines/internal/Ctor;", "get", "key", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class WeakMapCtorCache extends CtorCache {
   public static final WeakMapCtorCache INSTANCE = new WeakMapCtorCache();
   private static final ReentrantReadWriteLock cacheLock = new ReentrantReadWriteLock();
   private static final WeakHashMap<Class<? extends Throwable>, Function1<Throwable, Throwable>> exceptionCtors = new WeakHashMap();

   private WeakMapCtorCache() {
   }

   public Function1<Throwable, Throwable> get(Class<? extends Throwable> var1) {
      ReentrantReadWriteLock var8 = cacheLock;
      ReentrantReadWriteLock.ReadLock var7 = var8.readLock();
      var7.lock();

      Function1 var9;
      try {
         var9 = (Function1)exceptionCtors.get(var1);
      } finally {
         var7.unlock();
      }

      if (var9 != null) {
         return var9;
      } else {
         var7 = var8.readLock();
         int var2 = var8.getWriteHoldCount();
         byte var6 = 0;
         byte var4 = 0;
         byte var5 = 0;
         if (var2 == 0) {
            var2 = var8.getReadHoldCount();
         } else {
            var2 = 0;
         }

         int var3 = 0;

         while(var3 < var2) {
            ++var3;
            var7.unlock();
         }

         ReentrantReadWriteLock.WriteLock var24 = var8.writeLock();
         var24.lock();

         Throwable var10000;
         label300: {
            Function1 var10;
            boolean var10001;
            WeakHashMap var25;
            try {
               var25 = exceptionCtors;
               var10 = (Function1)var25.get(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label300;
            }

            var3 = var6;
            if (var10 != null) {
               while(var3 < var2) {
                  ++var3;
                  var7.lock();
               }

               var24.unlock();
               return var10;
            }

            try {
               var10 = ExceptionsConstructorKt.access$createConstructor(var1);
               ((Map)var25).put(var1, var10);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label300;
            }

            var3 = var5;

            while(var3 < var2) {
               ++var3;
               var7.lock();
            }

            var24.unlock();
            return var10;
         }

         Throwable var23 = var10000;
         var3 = var4;

         while(var3 < var2) {
            ++var3;
            var7.lock();
         }

         var24.unlock();
         throw var23;
      }
   }
}
