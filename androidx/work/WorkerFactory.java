package androidx.work;

import android.content.Context;

public abstract class WorkerFactory {
   private static final String TAG = Logger.tagWithPrefix("WorkerFactory");

   public static WorkerFactory getDefaultWorkerFactory() {
      return new WorkerFactory() {
         public ListenableWorker createWorker(Context var1, String var2, WorkerParameters var3) {
            return null;
         }
      };
   }

   public abstract ListenableWorker createWorker(Context var1, String var2, WorkerParameters var3);

   public final ListenableWorker createWorkerWithDefaultFallback(Context var1, String var2, WorkerParameters var3) {
      ListenableWorker var6 = this.createWorker(var1, var2, var3);
      ListenableWorker var4 = var6;
      if (var6 == null) {
         Class var5 = null;

         label28: {
            Class var14;
            try {
               var14 = Class.forName(var2).asSubclass(ListenableWorker.class);
            } catch (ClassNotFoundException var10) {
               Logger var13 = Logger.get();
               String var7 = TAG;
               StringBuilder var8 = new StringBuilder();
               var8.append("Class not found: ");
               var8.append(var2);
               var13.error(var7, var8.toString());
               break label28;
            }

            var5 = var14;
         }

         var4 = var6;
         if (var5 != null) {
            try {
               var4 = (ListenableWorker)var5.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(var1, var3);
            } catch (Exception var9) {
               Logger var11 = Logger.get();
               String var12 = TAG;
               StringBuilder var15 = new StringBuilder();
               var15.append("Could not instantiate ");
               var15.append(var2);
               var11.error(var12, var15.toString(), var9);
               var4 = var6;
            }
         }
      }

      if (var4 != null && var4.isUsed()) {
         throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", this.getClass().getName(), var2));
      } else {
         return var4;
      }
   }
}
