package com.tpln.network.detection.service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LDNetTraceRoute {
   private static final String MATCH_PING_IP = "(?<=from ).*(?=: icmp_seq=1 ttl=)";
   private static final String MATCH_PING_TIME = "(?<=time=).*?ms";
   private static final String MATCH_TRACE_IP = "(?<=From )(?:[0-9]{1,3}\\.){3}[0-9]{1,3}";
   private static LDNetTraceRoute instance;
   LDNetTraceRouteListener listener;

   private LDNetTraceRoute() {
   }

   private String execPing(PingTask param1) {
      // $FF: Couldn't be decompiled
   }

   private void execTrace(TraceTask param1) {
      // $FF: Couldn't be decompiled
   }

   public static LDNetTraceRoute getInstance() {
      if (instance == null) {
         instance = new LDNetTraceRoute();
      }

      return instance;
   }

   public void initListenter(LDNetTraceRouteListener var1) {
      this.listener = var1;
   }

   public void resetInstance() {
      if (instance != null) {
         instance = null;
      }

   }

   public void startTraceRoute(String var1) {
      this.execTrace(new TraceTask(this, var1, 1));
   }

   public interface LDNetTraceRouteListener {
      void OnNetTraceFinished();

      void OnNetTraceUpdated(String var1);
   }

   private class PingTask {
      private static final String MATCH_PING_HOST_IP = "(?<=\\().*?(?=\\))";
      private String host;
      final LDNetTraceRoute this$0;

      public PingTask(LDNetTraceRoute var1, String var2) {
         this.this$0 = var1;
         this.host = var2;
         Matcher var3 = Pattern.compile("(?<=\\().*?(?=\\))").matcher(var2);
         if (var3.find()) {
            this.host = var3.group();
         }

      }

      public String getHost() {
         return this.host;
      }
   }

   private class TraceTask {
      private int hop;
      private final String host;
      final LDNetTraceRoute this$0;

      public TraceTask(LDNetTraceRoute var1, String var2, int var3) {
         this.this$0 = var1;
         this.host = var2;
         this.hop = var3;
      }

      public int getHop() {
         return this.hop;
      }

      public String getHost() {
         return this.host;
      }

      public void setHop(int var1) {
         this.hop = var1;
      }
   }
}
