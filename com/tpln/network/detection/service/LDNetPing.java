package com.tpln.network.detection.service;

import android.text.TextUtils;
import com.tpln.network.detection.utils.LDPingParse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LDNetPing {
   private static final String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
   private final int _sendCount;
   LDNetPingListener listener;

   public LDNetPing(LDNetPingListener var1, int var2) {
      this.listener = var1;
      this._sendCount = var2;
   }

   private String execPing(PingTask param1, boolean param2) {
      // $FF: Couldn't be decompiled
   }

   public void exec(String var1, boolean var2) {
      PingTask var4 = new PingTask(this, var1);
      StringBuilder var3 = new StringBuilder(256);
      String var6 = this.execPing(var4, var2);
      if (Pattern.compile("(?<=from ).*(?=: icmp_seq=1 ttl=)").matcher(var6).find()) {
         StringBuilder var5 = new StringBuilder();
         var5.append("\t");
         var5.append(var6);
         var3.append(var5.toString());
      } else if (var6.length() == 0) {
         var3.append("unknown host or network error");
      } else {
         var3.append("timeout");
      }

      var1 = LDPingParse.getFormattingStr(var1, var3.toString());
      this.listener.OnNetPingFinished(var1);
   }

   public interface LDNetPingListener {
      void OnNetPingFinished(String var1);
   }

   private class PingTask {
      private static final String MATCH_PING_HOST_IP = "(?<=\\().*?(?=\\))";
      private String host;
      final LDNetPing this$0;

      public PingTask(LDNetPing var1, String var2) {
         this.this$0 = var1;
         if (!TextUtils.isEmpty(var2)) {
            this.host = var2;
            Matcher var3 = Pattern.compile("(?<=\\().*?(?=\\))").matcher(var2);
            if (var3.find()) {
               this.host = var3.group();
            }

         }
      }

      public String getHost() {
         return this.host;
      }
   }
}
