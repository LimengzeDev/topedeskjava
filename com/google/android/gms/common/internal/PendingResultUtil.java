package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public class PendingResultUtil {
   private static final zaa zaou = new zai();

   public static <R extends Result, T extends Response<R>> Task<T> toResponseTask(PendingResult<R> var0, T var1) {
      return toTask(var0, new zak(var1));
   }

   public static <R extends Result, T> Task<T> toTask(PendingResult<R> var0, ResultConverter<R, T> var1) {
      zaa var2 = zaou;
      TaskCompletionSource var3 = new TaskCompletionSource();
      var0.addStatusListener(new zaj(var0, var3, var1, var2));
      return var3.getTask();
   }

   public static <R extends Result> Task<Void> toVoidTask(PendingResult<R> var0) {
      return toTask(var0, new zal());
   }

   public interface ResultConverter<R extends Result, T> {
      T convert(R var1);
   }

   public interface zaa {
      ApiException zaf(Status var1);
   }
}
