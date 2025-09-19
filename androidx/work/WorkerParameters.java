package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

public final class WorkerParameters {
   private Executor mBackgroundExecutor;
   private ForegroundUpdater mForegroundUpdater;
   private UUID mId;
   private Data mInputData;
   private ProgressUpdater mProgressUpdater;
   private int mRunAttemptCount;
   private RuntimeExtras mRuntimeExtras;
   private Set<String> mTags;
   private TaskExecutor mWorkTaskExecutor;
   private WorkerFactory mWorkerFactory;

   public WorkerParameters(UUID var1, Data var2, Collection<String> var3, RuntimeExtras var4, int var5, Executor var6, TaskExecutor var7, WorkerFactory var8, ProgressUpdater var9, ForegroundUpdater var10) {
      this.mId = var1;
      this.mInputData = var2;
      this.mTags = new HashSet(var3);
      this.mRuntimeExtras = var4;
      this.mRunAttemptCount = var5;
      this.mBackgroundExecutor = var6;
      this.mWorkTaskExecutor = var7;
      this.mWorkerFactory = var8;
      this.mProgressUpdater = var9;
      this.mForegroundUpdater = var10;
   }

   public Executor getBackgroundExecutor() {
      return this.mBackgroundExecutor;
   }

   public ForegroundUpdater getForegroundUpdater() {
      return this.mForegroundUpdater;
   }

   public UUID getId() {
      return this.mId;
   }

   public Data getInputData() {
      return this.mInputData;
   }

   public Network getNetwork() {
      return this.mRuntimeExtras.network;
   }

   public ProgressUpdater getProgressUpdater() {
      return this.mProgressUpdater;
   }

   public int getRunAttemptCount() {
      return this.mRunAttemptCount;
   }

   public Set<String> getTags() {
      return this.mTags;
   }

   public TaskExecutor getTaskExecutor() {
      return this.mWorkTaskExecutor;
   }

   public List<String> getTriggeredContentAuthorities() {
      return this.mRuntimeExtras.triggeredContentAuthorities;
   }

   public List<Uri> getTriggeredContentUris() {
      return this.mRuntimeExtras.triggeredContentUris;
   }

   public WorkerFactory getWorkerFactory() {
      return this.mWorkerFactory;
   }

   public static class RuntimeExtras {
      public Network network;
      public List<String> triggeredContentAuthorities = Collections.emptyList();
      public List<Uri> triggeredContentUris = Collections.emptyList();
   }
}
