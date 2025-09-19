package com.tpln.view.jumpbook;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"},
   d2 = {"Lcom/tpln/view/jumpbook/CommonStatus;", "", "()V", "status", "Lcom/tpln/view/jumpbook/ControllStatus;", "getStatus", "()Lcom/tpln/view/jumpbook/ControllStatus;", "setStatus", "(Lcom/tpln/view/jumpbook/ControllStatus;)V", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class CommonStatus {
   private ControllStatus status;

   public CommonStatus() {
      this.status = (ControllStatus)ControllStatus.CanRead.INSTANCE;
   }

   public final ControllStatus getStatus() {
      return this.status;
   }

   public final void setStatus(ControllStatus var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.status = var1;
   }
}
