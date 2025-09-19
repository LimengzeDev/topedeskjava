package androidx.work.impl;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.work.ArrayCreatingInputMerger;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.Operation;
import androidx.work.WorkContinuation;
import androidx.work.WorkInfo;
import androidx.work.WorkRequest;
import androidx.work.impl.utils.EnqueueRunnable;
import androidx.work.impl.utils.StatusRunnable;
import androidx.work.impl.workers.CombineContinuationsWorker;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class WorkContinuationImpl extends WorkContinuation {
   private static final String TAG = Logger.tagWithPrefix("WorkContinuationImpl");
   private final List<String> mAllIds;
   private boolean mEnqueued;
   private final ExistingWorkPolicy mExistingWorkPolicy;
   private final List<String> mIds;
   private final String mName;
   private Operation mOperation;
   private final List<WorkContinuationImpl> mParents;
   private final List<? extends WorkRequest> mWork;
   private final WorkManagerImpl mWorkManagerImpl;

   WorkContinuationImpl(WorkManagerImpl var1, String var2, ExistingWorkPolicy var3, List<? extends WorkRequest> var4) {
      this(var1, var2, var3, var4, (List)null);
   }

   WorkContinuationImpl(WorkManagerImpl var1, String var2, ExistingWorkPolicy var3, List<? extends WorkRequest> var4, List<WorkContinuationImpl> var5) {
      this.mWorkManagerImpl = var1;
      this.mName = var2;
      this.mExistingWorkPolicy = var3;
      this.mWork = var4;
      this.mParents = var5;
      this.mIds = new ArrayList(var4.size());
      this.mAllIds = new ArrayList();
      if (var5 != null) {
         Iterator var7 = var5.iterator();

         while(var7.hasNext()) {
            WorkContinuationImpl var9 = (WorkContinuationImpl)var7.next();
            this.mAllIds.addAll(var9.mAllIds);
         }
      }

      for(int var6 = 0; var6 < var4.size(); ++var6) {
         String var8 = ((WorkRequest)var4.get(var6)).getStringId();
         this.mIds.add(var8);
         this.mAllIds.add(var8);
      }

   }

   WorkContinuationImpl(WorkManagerImpl var1, List<? extends WorkRequest> var2) {
      this(var1, (String)null, ExistingWorkPolicy.KEEP, var2, (List)null);
   }

   private static boolean hasCycles(WorkContinuationImpl var0, Set<String> var1) {
      var1.addAll(var0.getIds());
      Set var2 = prerequisitesFor(var0);
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         if (var2.contains((String)var3.next())) {
            return true;
         }
      }

      List var4 = var0.getParents();
      if (var4 != null && !var4.isEmpty()) {
         Iterator var5 = var4.iterator();

         while(var5.hasNext()) {
            if (hasCycles((WorkContinuationImpl)var5.next(), var1)) {
               return true;
            }
         }
      }

      var1.removeAll(var0.getIds());
      return false;
   }

   public static Set<String> prerequisitesFor(WorkContinuationImpl var0) {
      HashSet var1 = new HashSet();
      List var2 = var0.getParents();
      if (var2 != null && !var2.isEmpty()) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            var1.addAll(((WorkContinuationImpl)var3.next()).getIds());
         }
      }

      return var1;
   }

   protected WorkContinuation combineInternal(List<WorkContinuation> var1) {
      OneTimeWorkRequest var3 = (OneTimeWorkRequest)(new OneTimeWorkRequest.Builder(CombineContinuationsWorker.class)).setInputMerger(ArrayCreatingInputMerger.class).build();
      ArrayList var2 = new ArrayList(var1.size());
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         var2.add((WorkContinuationImpl)((WorkContinuation)var4.next()));
      }

      return new WorkContinuationImpl(this.mWorkManagerImpl, (String)null, ExistingWorkPolicy.KEEP, Collections.singletonList(var3), var2);
   }

   public Operation enqueue() {
      if (!this.mEnqueued) {
         EnqueueRunnable var1 = new EnqueueRunnable(this);
         this.mWorkManagerImpl.getWorkTaskExecutor().executeOnBackgroundThread(var1);
         this.mOperation = var1.getOperation();
      } else {
         Logger.get().warning(TAG, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.mIds)));
      }

      return this.mOperation;
   }

   public List<String> getAllIds() {
      return this.mAllIds;
   }

   public ExistingWorkPolicy getExistingWorkPolicy() {
      return this.mExistingWorkPolicy;
   }

   public List<String> getIds() {
      return this.mIds;
   }

   public String getName() {
      return this.mName;
   }

   public List<WorkContinuationImpl> getParents() {
      return this.mParents;
   }

   public List<? extends WorkRequest> getWork() {
      return this.mWork;
   }

   public ListenableFuture<List<WorkInfo>> getWorkInfos() {
      StatusRunnable var1 = StatusRunnable.forStringIds(this.mWorkManagerImpl, this.mAllIds);
      this.mWorkManagerImpl.getWorkTaskExecutor().executeOnBackgroundThread(var1);
      return var1.getFuture();
   }

   public LiveData<List<WorkInfo>> getWorkInfosLiveData() {
      return this.mWorkManagerImpl.getWorkInfosById(this.mAllIds);
   }

   public WorkManagerImpl getWorkManagerImpl() {
      return this.mWorkManagerImpl;
   }

   public boolean hasCycles() {
      return hasCycles(this, new HashSet());
   }

   public boolean isEnqueued() {
      return this.mEnqueued;
   }

   public void markEnqueued() {
      this.mEnqueued = true;
   }

   public WorkContinuation then(List<OneTimeWorkRequest> var1) {
      return var1.isEmpty() ? this : new WorkContinuationImpl(this.mWorkManagerImpl, this.mName, ExistingWorkPolicy.KEEP, var1, Collections.singletonList(this));
   }
}
