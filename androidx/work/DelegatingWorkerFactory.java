package androidx.work;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class DelegatingWorkerFactory extends WorkerFactory {
   private static final String TAG = Logger.tagWithPrefix("DelegatingWkrFctry");
   private final List<WorkerFactory> mFactories = new LinkedList();

   public final void addFactory(WorkerFactory var1) {
      this.mFactories.add(var1);
   }

   public final ListenableWorker createWorker(Context var1, String var2, WorkerParameters var3) {
      Iterator var4 = this.mFactories.iterator();

      while(var4.hasNext()) {
         WorkerFactory var5 = (WorkerFactory)var4.next();

         ListenableWorker var8;
         try {
            var8 = var5.createWorker(var1, var2, var3);
         } catch (Throwable var7) {
            var2 = String.format("Unable to instantiate a ListenableWorker (%s)", var2);
            Logger.get().error(TAG, var2, var7);
            throw var7;
         }

         if (var8 != null) {
            return var8;
         }
      }

      return null;
   }

   List<WorkerFactory> getFactories() {
      return this.mFactories;
   }
}
