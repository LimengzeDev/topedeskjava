package com.tpln.view.personpage;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"},
   d2 = {"Lcom/tpln/view/personpage/UpdateTimeMessage;", "", "time", "", "(I)V", "getTime", "()I", "setTime", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class UpdateTimeMessage {
   private int time;

   public UpdateTimeMessage() {
      this(0, 1, (DefaultConstructorMarker)null);
   }

   public UpdateTimeMessage(int var1) {
      this.time = var1;
   }

   // $FF: synthetic method
   public UpdateTimeMessage(int var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = 0;
      }

      this(var1);
   }

   public final int getTime() {
      return this.time;
   }

   public final void setTime(int var1) {
      this.time = var1;
   }
}
