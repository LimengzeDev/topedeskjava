package com.tpln.network.detection.service;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.network.detection.utils.LDNetUtil;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class LDNetDiagnoService extends LDNetAsyncTaskEx<String, String, String> implements LDNetPing.LDNetPingListener, LDNetTraceRoute.LDNetTraceRouteListener, LDNetSocket.LDNetSocketListener {
   private static final int CORE_POOL_SIZE = 1;
   private static final int KEEP_ALIVE = 10;
   private static final int MAXIMUM_POOL_SIZE = 1;
   private static ThreadPoolExecutor sExecutor = null;
   private static final ThreadFactory sThreadFactory = new ThreadFactory() {
      private final AtomicInteger mCount = new AtomicInteger(1);

      public Thread newThread(Runnable var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Trace #");
         var2.append(this.mCount.getAndIncrement());
         Thread var3 = new Thread(var1, var2.toString());
         var3.setPriority(1);
         return var3;
      }
   };
   private static final BlockingQueue<Runnable> sWorkQueue = new LinkedBlockingQueue(2);
   private String _ISOCountryCode;
   private String _MobileCountryCode;
   private String _MobileNetCode;
   private String _UID;
   private boolean _alwaysPing;
   private String _appCode;
   private String _appName;
   private String _appVersion;
   private String _carrierName;
   private Context _context;
   private String _deviceID;
   private String _dns1;
   private String _dns2;
   private String _dormain;
   private String _gateWay;
   private boolean _isDomainParseOk;
   private boolean _isNetConnected;
   private boolean _isRunning;
   private boolean _isSocketConnected;
   private String _localIp;
   private final StringBuilder _logInfo = new StringBuilder(256);
   private LDNetDiagnoListener _netDiagnolistener;
   private LDNetPing _netPinger;
   private LDNetSocket _netSocker;
   private String _netType;
   private InetAddress[] _remoteInet;
   private List<String> _remoteIpList;
   private TelephonyManager _telManager = null;
   private LDNetTraceRoute _traceRouter;

   public LDNetDiagnoService(Context var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, Boolean var12, LDNetDiagnoListener var13) {
      this._context = var1;
      this._appCode = var2;
      this._appName = var3;
      this._appVersion = var4;
      this._UID = var5;
      this._deviceID = var6;
      this._dormain = var7;
      this._alwaysPing = var12;
      this._carrierName = var8;
      this._ISOCountryCode = var9;
      this._MobileCountryCode = var10;
      this._MobileNetCode = var11;
      this._netDiagnolistener = var13;
      this._isRunning = false;
      this._remoteIpList = new ArrayList();
      this._telManager = (TelephonyManager)var1.getSystemService("phone");
      sExecutor = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, sWorkQueue, sThreadFactory);
   }

   private boolean parseDomain(String var1) {
      Map var5 = LDNetUtil.getDomainIp(var1);
      String var7 = (String)var5.get("useTime");
      this._remoteInet = (InetAddress[])var5.get("remoteInet");
      String var6;
      StringBuilder var10;
      if (Integer.parseInt(var7) > 5000) {
         var10 = new StringBuilder();
         var10.append(" (");
         var10.append(Integer.parseInt(var7) / 1000);
         var10.append("s)");
         var6 = var10.toString();
      } else {
         var10 = new StringBuilder();
         var10.append(" (");
         var10.append(var7);
         var10.append("ms)");
         var6 = var10.toString();
      }

      InetAddress[] var8 = this._remoteInet;
      boolean var4 = false;
      String var11 = "";
      int var2;
      int var3;
      StringBuilder var9;
      if (var8 != null) {
         var3 = var8.length;

         for(var2 = 0; var2 < var3; ++var2) {
            this._remoteIpList.add(this._remoteInet[var2].getHostAddress());
            var9 = new StringBuilder();
            var9.append(var11);
            var9.append(this._remoteInet[var2].getHostAddress());
            var9.append(",");
            var11 = var9.toString();
         }

         var1 = var11.substring(0, var11.length() - 1);
         var10 = new StringBuilder();
         var10.append("DNS解析结果:\t");
         var10.append(var1);
         var10.append(var6);
         this.recordStepInfo(var10.toString());
      } else {
         if (Integer.parseInt(var7) <= 10000) {
            var9 = new StringBuilder();
            var9.append("DNS解析结果:\t解析失败");
            var9.append(var6);
            this.recordStepInfo(var9.toString());
            return var4;
         }

         Map var12 = LDNetUtil.getDomainIp(var1);
         var1 = (String)var12.get("useTime");
         this._remoteInet = (InetAddress[])var12.get("remoteInet");
         StringBuilder var13;
         if (Integer.parseInt(var1) > 5000) {
            var13 = new StringBuilder();
            var13.append(" (");
            var13.append(Integer.parseInt(var1) / 1000);
            var13.append("s)");
            var1 = var13.toString();
         } else {
            var13 = new StringBuilder();
            var13.append(" (");
            var13.append(var1);
            var13.append("ms)");
            var1 = var13.toString();
         }

         InetAddress[] var14 = this._remoteInet;
         if (var14 == null) {
            var10 = new StringBuilder();
            var10.append("DNS解析结果:\t解析失败");
            var10.append(var1);
            this.recordStepInfo(var10.toString());
            return var4;
         }

         var3 = var14.length;

         for(var2 = 0; var2 < var3; ++var2) {
            this._remoteIpList.add(this._remoteInet[var2].getHostAddress());
            var13 = new StringBuilder();
            var13.append(var11);
            var13.append(this._remoteInet[var2].getHostAddress());
            var13.append(",");
            var11 = var13.toString();
         }

         var11 = var11.substring(0, var11.length() - 1);
         var13 = new StringBuilder();
         var13.append("DNS解析结果:\t");
         var13.append(var11);
         var13.append(var1);
         this.recordStepInfo(var13.toString());
      }

      var4 = true;
      return var4;
   }

   private void recordCurrentAppVersion() {
      SimpleDateFormat var1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
      StringBuilder var2 = new StringBuilder();
      var2.append("诊断时间:");
      var2.append(var1.format(new Date()));
      this.recordStepInfo(var2.toString());
      StringBuilder var3;
      if (!TextUtils.isEmpty(this._appCode)) {
         var3 = new StringBuilder();
         var3.append("应用code:\t");
         var3.append(this._appCode);
         this.recordStepInfo(var3.toString());
      }

      if (!TextUtils.isEmpty(this._appName)) {
         var3 = new StringBuilder();
         var3.append("应用名称:\t");
         var3.append(this._appName);
         this.recordStepInfo(var3.toString());
      }

      var3 = new StringBuilder();
      var3.append("机器型号:\t");
      var3.append(Build.MANUFACTURER);
      var3.append(":");
      var3.append(Build.BRAND);
      var3.append(":");
      var3.append(Build.MODEL);
      this.recordStepInfo(var3.toString());
      var3 = new StringBuilder();
      var3.append("Android系统版本:\t");
      var3.append(VERSION.RELEASE);
      this.recordStepInfo(var3.toString());
      if (!TextUtils.isEmpty(this._deviceID)) {
         var3 = new StringBuilder();
         var3.append("设备IMEI号:\t");
         var3.append(AppManagerKt.getIMEI());
         this.recordStepInfo(var3.toString());
      }

      if (TextUtils.isEmpty(this._carrierName)) {
         this._carrierName = LDNetUtil.getMobileOperator(this._context);
      }

      var3 = new StringBuilder();
      var3.append("SIM卡运营商:\t");
      var3.append(this._carrierName);
      this.recordStepInfo(var3.toString());
   }

   private void recordLocalNetEnvironmentInfo() {
      StringBuilder var1 = new StringBuilder();
      var1.append("\n诊断域名 ");
      var1.append(this._dormain);
      var1.append("...");
      this.recordStepInfo(var1.toString());
      if (LDNetUtil.isNetworkConnected(this._context)) {
         this._isNetConnected = true;
         this.recordStepInfo("当前是否联网:\t已联网");
      } else {
         this._isNetConnected = false;
         this.recordStepInfo("当前是否联网:\t未联网");
      }

      this._netType = LDNetUtil.getNetWorkType(this._context);
      var1 = new StringBuilder();
      var1.append("当前联网类型:\t");
      var1.append(this._netType);
      this.recordStepInfo(var1.toString());
      if (this._isNetConnected) {
         if ("WIFI".equals(this._netType)) {
            this._localIp = LDNetUtil.getLocalIpByWifi(this._context);
            this._gateWay = LDNetUtil.pingGateWayInWifi(this._context);
         } else {
            this._localIp = LDNetUtil.getLocalIpBy3G();
         }

         var1 = new StringBuilder();
         var1.append("本地IP:\t");
         var1.append(this._localIp);
         this.recordStepInfo(var1.toString());
      } else {
         this.recordStepInfo("本地IP:\t127.0.0.1");
      }

      if (this._gateWay != null) {
         var1 = new StringBuilder();
         var1.append("本地网关:\t");
         var1.append(this._gateWay);
         this.recordStepInfo(var1.toString());
      }

      if (this._isNetConnected) {
         String[] var2 = LDNetUtil.getLocalDns(this._context);
         if (var2 != null && var2.length > 0) {
            this._dns1 = var2[0];
            if (var2.length > 1) {
               this._dns2 = var2[1];
            }
         }

         var1 = new StringBuilder();
         var1.append("本地DNS:\t");
         var1.append(this._dns1);
         var1.append(",");
         var1.append(this._dns2);
         this.recordStepInfo(var1.toString());
      } else {
         this.recordStepInfo("本地DNS:\t0.0.0.0,0.0.0.0");
      }

      if (this._isNetConnected) {
         var1 = new StringBuilder();
         var1.append("远端域名:\t");
         var1.append(this._dormain);
         this.recordStepInfo(var1.toString());
         this._isDomainParseOk = this.parseDomain(this._dormain);
      }

   }

   private void recordStepInfo(String var1) {
      StringBuilder var2 = this._logInfo;
      var2.append(var1);
      var2.append("\n");
      var2 = new StringBuilder();
      var2.append(var1);
      var2.append("\n");
      this.publishProgress(new String[]{var2.toString()});
   }

   private String requestOperatorInfo() {
      // $FF: Couldn't be decompiled
   }

   public void OnNetPingFinished(String var1) {
      this.recordStepInfo(var1);
   }

   public void OnNetSocketFinished(String var1) {
      this._logInfo.append(var1);
      this.publishProgress(new String[]{var1});
   }

   public void OnNetSocketUpdated(String var1) {
      this._logInfo.append(var1);
      this.publishProgress(new String[]{var1});
   }

   public void OnNetTraceFinished() {
   }

   public void OnNetTraceUpdated(String var1) {
      if (var1 != null) {
         if (this._traceRouter != null) {
            String var2;
            label19: {
               if (!var1.contains("ms") && !var1.contains("***")) {
                  var2 = var1;
                  if (!var1.contains("timeout")) {
                     break label19;
                  }
               }

               StringBuilder var3 = new StringBuilder();
               var3.append(var1);
               var3.append("\n");
               var2 = var3.toString();
            }

            this._logInfo.append(var2);
            this.publishProgress(new String[]{var2});
         } else {
            this.recordStepInfo(var1);
         }

      }
   }

   protected String doInBackground(String... var1) {
      return this.isCancelled() ? null : this.startNetDiagnosis();
   }

   protected ThreadPoolExecutor getThreadPoolExecutor() {
      return sExecutor;
   }

   protected void onCancelled() {
      this.stopNetDialogsis();
   }

   protected void onPostExecute(String var1) {
      if (!this.isCancelled()) {
         super.onPostExecute(var1);
         this.recordStepInfo("\n网络诊断结束\n");
         this.stopNetDialogsis();
         LDNetDiagnoListener var2 = this._netDiagnolistener;
         if (var2 != null) {
            var2.OnNetDiagnoFinished(this._logInfo.toString());
         }

      }
   }

   protected void onProgressUpdate(String... var1) {
      if (!this.isCancelled()) {
         super.onProgressUpdate(var1);
         LDNetDiagnoListener var2 = this._netDiagnolistener;
         if (var2 != null) {
            var2.OnNetDiagnoUpdated(var1[0]);
         }

      }
   }

   public void printLogInfo() {
      System.out.print(this._logInfo);
   }

   public String startNetDiagnosis() {
      if (TextUtils.isEmpty(this._dormain)) {
         return "";
      } else {
         this._isRunning = true;
         this._logInfo.setLength(0);
         this.recordStepInfo("开始诊断...");
         this.recordCurrentAppVersion();
         this.recordLocalNetEnvironmentInfo();
         if (!this._isNetConnected) {
            this.recordStepInfo("\n\n当前主机未联网,请检查网络！");
            return this._logInfo.toString();
         } else {
            this.recordStepInfo("\n开始TCP连接测试...");
            LDNetSocket var2 = LDNetSocket.getInstance();
            this._netSocker = var2;
            var2._remoteInet = this._remoteInet;
            this._netSocker._remoteIpList = this._remoteIpList;
            this._netSocker.initListener(this);
            boolean var1 = this._netSocker.exec(this._dormain);
            this._isSocketConnected = var1;
            if (!this._alwaysPing && this._isNetConnected && this._isDomainParseOk && var1) {
               this.recordStepInfo("\n联网&&DNS解析成功&&connect测试成功，无需ping");
            } else {
               this.recordStepInfo("\n开始ping...");
               this._netPinger = new LDNetPing(this, 4);
               StringBuilder var3 = new StringBuilder();
               var3.append("ping本机IP...");
               var3.append(this._localIp);
               this.recordStepInfo(var3.toString());
               this._netPinger.exec(this._localIp, false);
               if ("WIFI".equals(this._netType)) {
                  var3 = new StringBuilder();
                  var3.append("ping本地网关...");
                  var3.append(this._gateWay);
                  this.recordStepInfo(var3.toString());
                  this._netPinger.exec(this._gateWay, false);
               }

               var3 = new StringBuilder();
               var3.append("ping本地DNS1...");
               var3.append(this._dns1);
               this.recordStepInfo(var3.toString());
               this._netPinger.exec(this._dns1, false);
               var3 = new StringBuilder();
               var3.append("ping本地DNS2...");
               var3.append(this._dns2);
               this.recordStepInfo(var3.toString());
               this._netPinger.exec(this._dns2, false);
            }

            this.recordStepInfo("\n开始traceroute...");
            LDNetTraceRoute var4 = LDNetTraceRoute.getInstance();
            this._traceRouter = var4;
            var4.initListenter(this);
            this._traceRouter.startTraceRoute(this._dormain);
            return this._logInfo.toString();
         }
      }
   }

   public void stopNetDialogsis() {
      if (this._isRunning) {
         LDNetSocket var1 = this._netSocker;
         if (var1 != null) {
            var1.resetInstance();
            this._netSocker = null;
         }

         if (this._netPinger != null) {
            this._netPinger = null;
         }

         LDNetTraceRoute var2 = this._traceRouter;
         if (var2 != null) {
            var2.resetInstance();
            this._traceRouter = null;
         }

         this.cancel(true);
         ThreadPoolExecutor var3 = sExecutor;
         if (var3 != null && !var3.isShutdown()) {
            sExecutor.shutdown();
            sExecutor = null;
         }

         this._isRunning = false;
      }

   }
}
