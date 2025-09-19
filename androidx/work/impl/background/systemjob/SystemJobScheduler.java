package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.os.Build.VERSION;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.IdGenerator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class SystemJobScheduler implements Scheduler {
   private static final String TAG = Logger.tagWithPrefix("SystemJobScheduler");
   private final Context mContext;
   private final JobScheduler mJobScheduler;
   private final SystemJobInfoConverter mSystemJobInfoConverter;
   private final WorkManagerImpl mWorkManager;

   public SystemJobScheduler(Context var1, WorkManagerImpl var2) {
      this(var1, var2, (JobScheduler)var1.getSystemService("jobscheduler"), new SystemJobInfoConverter(var1));
   }

   public SystemJobScheduler(Context var1, WorkManagerImpl var2, JobScheduler var3, SystemJobInfoConverter var4) {
      this.mContext = var1;
      this.mWorkManager = var2;
      this.mJobScheduler = var3;
      this.mSystemJobInfoConverter = var4;
   }

   public static void cancelAll(Context var0) {
      JobScheduler var1 = (JobScheduler)var0.getSystemService("jobscheduler");
      if (var1 != null) {
         List var2 = getPendingJobs(var0, var1);
         if (var2 != null && !var2.isEmpty()) {
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               cancelJobById(var1, ((JobInfo)var3.next()).getId());
            }
         }
      }

   }

   public static void cancelInvalidJobs(Context var0) {
      JobScheduler var1 = (JobScheduler)var0.getSystemService("jobscheduler");
      if (var1 != null) {
         List var3 = getPendingJobs(var0, var1);
         if (var3 != null && !var3.isEmpty()) {
            Iterator var2 = var3.iterator();

            while(var2.hasNext()) {
               JobInfo var4 = (JobInfo)var2.next();
               if (getWorkSpecIdFromJobInfo(var4) == null) {
                  cancelJobById(var1, var4.getId());
               }
            }
         }
      }

   }

   private static void cancelJobById(JobScheduler var0, int var1) {
      try {
         var0.cancel(var1);
      } catch (Throwable var3) {
         Logger.get().error(TAG, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", var1), var3);
         return;
      }

   }

   private static List<Integer> getPendingJobIds(Context var0, JobScheduler var1, String var2) {
      List var5 = getPendingJobs(var0, var1);
      if (var5 == null) {
         return null;
      } else {
         ArrayList var4 = new ArrayList(2);
         Iterator var3 = var5.iterator();

         while(var3.hasNext()) {
            JobInfo var6 = (JobInfo)var3.next();
            if (var2.equals(getWorkSpecIdFromJobInfo(var6))) {
               var4.add(var6.getId());
            }
         }

         return var4;
      }
   }

   private static List<JobInfo> getPendingJobs(Context var0, JobScheduler var1) {
      List var7;
      label47:
      try {
         var7 = var1.getAllPendingJobs();
      } catch (Throwable var5) {
         Logger.get().error(TAG, "getAllPendingJobs() is not reliable on this device.", var5);
         var7 = null;
         break label47;
      }

      if (var7 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList(var7.size());
         ComponentName var6 = new ComponentName(var0, SystemJobService.class);
         Iterator var3 = var7.iterator();

         while(var3.hasNext()) {
            JobInfo var8 = (JobInfo)var3.next();
            if (var6.equals(var8.getService())) {
               var2.add(var8);
            }
         }

         return var2;
      }
   }

   private static String getWorkSpecIdFromJobInfo(JobInfo var0) {
      PersistableBundle var2 = var0.getExtras();
      if (var2 != null) {
         try {
            if (var2.containsKey("EXTRA_WORK_SPEC_ID")) {
               String var3 = var2.getString("EXTRA_WORK_SPEC_ID");
               return var3;
            }
         } catch (NullPointerException var1) {
         }
      }

      return null;
   }

   public void cancel(String var1) {
      List var3 = getPendingJobIds(this.mContext, this.mJobScheduler, var1);
      if (var3 != null && !var3.isEmpty()) {
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            int var2 = (Integer)var4.next();
            cancelJobById(this.mJobScheduler, var2);
         }

         this.mWorkManager.getWorkDatabase().systemIdInfoDao().removeSystemIdInfo(var1);
      }

   }

   public void schedule(WorkSpec... var1) {
      WorkDatabase var5 = this.mWorkManager.getWorkDatabase();
      IdGenerator var7 = new IdGenerator(var5);
      int var4 = var1.length;

      for(int var2 = 0; var2 < var4; ++var2) {
         WorkSpec var6 = var1[var2];
         var5.beginTransaction();

         label1666: {
            Throwable var10000;
            label1674: {
               WorkSpec var8;
               boolean var10001;
               try {
                  var8 = var5.workSpecDao().getWorkSpec(var6.id);
               } catch (Throwable var219) {
                  var10000 = var219;
                  var10001 = false;
                  break label1674;
               }

               if (var8 == null) {
                  label1617:
                  try {
                     Logger var227 = Logger.get();
                     String var224 = TAG;
                     StringBuilder var226 = new StringBuilder();
                     var226.append("Skipping scheduling ");
                     var226.append(var6.id);
                     var226.append(" because it's no longer in the DB");
                     var227.warning(var224, var226.toString());
                     var5.setTransactionSuccessful();
                  } catch (Throwable var207) {
                     var10000 = var207;
                     var10001 = false;
                     break label1617;
                  }
               } else {
                  label1676: {
                     try {
                        if (var8.state != WorkInfo.State.ENQUEUED) {
                           Logger var225 = Logger.get();
                           String var10 = TAG;
                           StringBuilder var9 = new StringBuilder();
                           var9.append("Skipping scheduling ");
                           var9.append(var6.id);
                           var9.append(" because it is no longer enqueued");
                           var225.warning(var10, var9.toString());
                           var5.setTransactionSuccessful();
                           break label1666;
                        }
                     } catch (Throwable var220) {
                        var10000 = var220;
                        var10001 = false;
                        break label1676;
                     }

                     SystemIdInfo var222;
                     try {
                        var222 = var5.systemIdInfoDao().getSystemIdInfo(var6.id);
                     } catch (Throwable var218) {
                        var10000 = var218;
                        var10001 = false;
                        break label1676;
                     }

                     int var3;
                     if (var222 != null) {
                        try {
                           var3 = var222.systemId;
                        } catch (Throwable var217) {
                           var10000 = var217;
                           var10001 = false;
                           break label1676;
                        }
                     } else {
                        try {
                           var3 = var7.nextJobSchedulerIdWithRange(this.mWorkManager.getConfiguration().getMinJobSchedulerId(), this.mWorkManager.getConfiguration().getMaxJobSchedulerId());
                        } catch (Throwable var216) {
                           var10000 = var216;
                           var10001 = false;
                           break label1676;
                        }
                     }

                     if (var222 == null) {
                        try {
                           var222 = new SystemIdInfo(var6.id, var3);
                           this.mWorkManager.getWorkDatabase().systemIdInfoDao().insertSystemIdInfo(var222);
                        } catch (Throwable var215) {
                           var10000 = var215;
                           var10001 = false;
                           break label1676;
                        }
                     }

                     label1641: {
                        List var223;
                        try {
                           this.scheduleInternal(var6, var3);
                           if (VERSION.SDK_INT != 23) {
                              break label1641;
                           }

                           var223 = getPendingJobIds(this.mContext, this.mJobScheduler, var6.id);
                        } catch (Throwable var214) {
                           var10000 = var214;
                           var10001 = false;
                           break label1676;
                        }

                        if (var223 != null) {
                           try {
                              var3 = var223.indexOf(var3);
                           } catch (Throwable var212) {
                              var10000 = var212;
                              var10001 = false;
                              break label1676;
                           }

                           if (var3 >= 0) {
                              try {
                                 var223.remove(var3);
                              } catch (Throwable var211) {
                                 var10000 = var211;
                                 var10001 = false;
                                 break label1676;
                              }
                           }

                           label1677: {
                              try {
                                 if (!var223.isEmpty()) {
                                    var3 = (Integer)var223.get(0);
                                    break label1677;
                                 }
                              } catch (Throwable var213) {
                                 var10000 = var213;
                                 var10001 = false;
                                 break label1676;
                              }

                              try {
                                 var3 = var7.nextJobSchedulerIdWithRange(this.mWorkManager.getConfiguration().getMinJobSchedulerId(), this.mWorkManager.getConfiguration().getMaxJobSchedulerId());
                              } catch (Throwable var210) {
                                 var10000 = var210;
                                 var10001 = false;
                                 break label1676;
                              }
                           }

                           try {
                              this.scheduleInternal(var6, var3);
                           } catch (Throwable var209) {
                              var10000 = var209;
                              var10001 = false;
                              break label1676;
                           }
                        }
                     }

                     label1619:
                     try {
                        var5.setTransactionSuccessful();
                     } catch (Throwable var208) {
                        var10000 = var208;
                        var10001 = false;
                        break label1619;
                     }
                  }
               }
               break label1666;
            }

            Throwable var221 = var10000;
            var5.endTransaction();
            throw var221;
         }

         var5.endTransaction();
      }

   }

   public void scheduleInternal(WorkSpec var1, int var2) {
      JobInfo var3 = this.mSystemJobInfoConverter.convert(var1, var2);
      Logger.get().debug(TAG, String.format("Scheduling work ID %s Job ID %s", var1.id, var2));

      IllegalStateException var8;
      try {
         try {
            this.mJobScheduler.schedule(var3);
            return;
         } catch (IllegalStateException var6) {
            var8 = var6;
         }
      } catch (Throwable var7) {
         Logger.get().error(TAG, String.format("Unable to schedule %s", var1), var7);
         return;
      }

      List var9 = getPendingJobs(this.mContext, this.mJobScheduler);
      if (var9 != null) {
         var2 = var9.size();
      } else {
         var2 = 0;
      }

      String var10 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", var2, this.mWorkManager.getWorkDatabase().workSpecDao().getScheduledWork().size(), this.mWorkManager.getConfiguration().getMaxSchedulerLimit());
      Logger.get().error(TAG, var10);
      throw new IllegalStateException(var10, var8);
   }
}
