package com.tpln.msgpush.netty;

import android.util.Log;
import com.tpln.core.utils.international.InternationalConfig;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u00020\b8FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"},
   d2 = {"Lcom/tpln/msgpush/netty/MsgConstants;", "", "()V", "MSG_PUSH_CLICK", "", "MSG_PUSH_MSG_URL", "MSG_PUSH_SEND_MSG_URL", "nettySwitch", "", "getNettySwitch", "()Z", "setNettySwitch", "(Z)V", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgConstants {
   public static final MsgConstants INSTANCE = new MsgConstants();
   public static final String MSG_PUSH_CLICK = "msg_push_click";
   public static final String MSG_PUSH_MSG_URL = "S2C_MathGame";
   public static final String MSG_PUSH_SEND_MSG_URL = "C2S_MathGame";
   private static boolean nettySwitch = true;

   private MsgConstants() {
   }

   public final boolean getNettySwitch() {
      boolean var1 = InternationalConfig.getStatus("useNettyOptimize");
      StringBuilder var2 = new StringBuilder();
      var2.append("nettySwitch = ");
      var2.append(var1);
      Log.e("Netty", var2.toString());
      return var1;
   }

   public final void setNettySwitch(boolean var1) {
      nettySwitch = var1;
   }
}
