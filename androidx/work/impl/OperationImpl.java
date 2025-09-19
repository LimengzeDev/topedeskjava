package androidx.work.impl;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.impl.utils.futures.SettableFuture;
import com.google.common.util.concurrent.ListenableFuture;

public class OperationImpl implements Operation {
   private final SettableFuture<Operation.State.SUCCESS> mOperationFuture = SettableFuture.create();
   private final MutableLiveData<Operation.State> mOperationState = new MutableLiveData();

   public OperationImpl() {
      this.setState(Operation.IN_PROGRESS);
   }

   public ListenableFuture<Operation.State.SUCCESS> getResult() {
      return this.mOperationFuture;
   }

   public LiveData<Operation.State> getState() {
      return this.mOperationState;
   }

   public void setState(Operation.State var1) {
      this.mOperationState.postValue(var1);
      if (var1 instanceof Operation.State.SUCCESS) {
         this.mOperationFuture.set((Operation.State.SUCCESS)var1);
      } else if (var1 instanceof Operation.State.FAILURE) {
         Operation.State.FAILURE var2 = (Operation.State.FAILURE)var1;
         this.mOperationFuture.setException(var2.getThrowable());
      }

   }
}
