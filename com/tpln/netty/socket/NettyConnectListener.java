package com.tpln.netty.socket;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\n"},
   d2 = {"Lcom/tpln/netty/socket/NettyConnectListener;", "", "onConnect", "", "isSuccess", "", "code", "", "msg", "", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface NettyConnectListener {
   void onConnect(boolean var1, int var2, String var3);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void onConnect$default(NettyConnectListener var0, boolean var1, int var2, String var3, int var4, Object var5) {
         if (var5 == null) {
            if ((var4 & 2) != 0) {
               var2 = 0;
            }

            if ((var4 & 4) != 0) {
               var3 = "";
            }

            var0.onConnect(var1, var2, var3);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onConnect");
         }
      }
   }
}
