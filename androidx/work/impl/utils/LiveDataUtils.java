package androidx.work.impl.utils;

import androidx.arch.core.util.Function;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class LiveDataUtils {
   private LiveDataUtils() {
   }

   public static <In, Out> LiveData<Out> dedupedMappedLiveDataFor(LiveData<In> var0, Function<In, Out> var1, TaskExecutor var2) {
      Object var3 = new Object();
      MediatorLiveData var4 = new MediatorLiveData();
      var4.addSource(var0, new Observer<In>(var2, var3, var1, var4) {
         Out mCurrentOutput;
         final Object val$lock;
         final Function val$mappingMethod;
         final MediatorLiveData val$outputLiveData;
         final TaskExecutor val$workTaskExecutor;

         {
            this.val$workTaskExecutor = var1;
            this.val$lock = var2;
            this.val$mappingMethod = var3;
            this.val$outputLiveData = var4;
            this.mCurrentOutput = null;
         }

         public void onChanged(In var1) {
            this.val$workTaskExecutor.executeOnBackgroundThread(new Runnable(this, var1) {
               final <undefinedtype> this$0;
               final Object val$input;

               {
                  this.this$0 = var1;
                  this.val$input = var2;
               }

               public void run() {
                  Object var1 = this.this$0.val$lock;
                  synchronized(var1){}

                  Throwable var10000;
                  boolean var10001;
                  label274: {
                     label273: {
                        Object var2;
                        label272: {
                           try {
                              var2 = this.this$0.val$mappingMethod.apply(this.val$input);
                              if (this.this$0.mCurrentOutput != null) {
                                 break label272;
                              }
                           } catch (Throwable var32) {
                              var10000 = var32;
                              var10001 = false;
                              break label274;
                           }

                           if (var2 != null) {
                              try {
                                 this.this$0.mCurrentOutput = var2;
                                 this.this$0.val$outputLiveData.postValue(var2);
                                 break label273;
                              } catch (Throwable var31) {
                                 var10000 = var31;
                                 var10001 = false;
                                 break label274;
                              }
                           }
                        }

                        try {
                           if (this.this$0.mCurrentOutput != null && !this.this$0.mCurrentOutput.equals(var2)) {
                              this.this$0.mCurrentOutput = var2;
                              this.this$0.val$outputLiveData.postValue(var2);
                           }
                        } catch (Throwable var30) {
                           var10000 = var30;
                           var10001 = false;
                           break label274;
                        }
                     }

                     label262:
                     try {
                        return;
                     } catch (Throwable var29) {
                        var10000 = var29;
                        var10001 = false;
                        break label262;
                     }
                  }

                  while(true) {
                     Throwable var33 = var10000;

                     try {
                        throw var33;
                     } catch (Throwable var28) {
                        var10000 = var28;
                        var10001 = false;
                        continue;
                     }
                  }
               }
            });
         }
      });
      return var4;
   }
}
