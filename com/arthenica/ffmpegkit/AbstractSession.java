package com.arthenica.ffmpegkit;

import com.arthenica.smartexception.java.Exceptions;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

public abstract class AbstractSession implements Session {
   public static final int DEFAULT_TIMEOUT_FOR_ASYNCHRONOUS_MESSAGES_IN_TRANSMIT = 5000;
   protected static final AtomicLong sessionIdGenerator = new AtomicLong(1L);
   protected final String[] arguments;
   protected final Date createTime;
   protected Date endTime;
   protected String failStackTrace;
   protected Future<?> future;
   protected final LogCallback logCallback;
   protected final LogRedirectionStrategy logRedirectionStrategy;
   protected final List<Log> logs;
   protected final Object logsLock;
   protected ReturnCode returnCode;
   protected final long sessionId;
   protected Date startTime;
   protected SessionState state;

   protected AbstractSession(String[] var1, LogCallback var2, LogRedirectionStrategy var3) {
      this.sessionId = sessionIdGenerator.getAndIncrement();
      this.logCallback = var2;
      this.createTime = new Date();
      this.startTime = null;
      this.endTime = null;
      this.arguments = var1;
      this.logs = new LinkedList();
      this.logsLock = new Object();
      this.future = null;
      this.state = SessionState.CREATED;
      this.returnCode = null;
      this.failStackTrace = null;
      this.logRedirectionStrategy = var3;
      FFmpegKitConfig.addSession(this);
   }

   public void addLog(Log param1) {
      // $FF: Couldn't be decompiled
   }

   public void cancel() {
      if (this.state == SessionState.RUNNING) {
         FFmpegKit.cancel(this.sessionId);
      }

   }

   void complete(ReturnCode var1) {
      this.returnCode = var1;
      this.state = SessionState.COMPLETED;
      this.endTime = new Date();
   }

   void fail(Exception var1) {
      this.failStackTrace = Exceptions.getStackTraceString(var1);
      this.state = SessionState.FAILED;
      this.endTime = new Date();
   }

   public List<Log> getAllLogs() {
      return this.getAllLogs(5000);
   }

   public List<Log> getAllLogs(int var1) {
      this.waitForAsynchronousMessagesInTransmit(var1);
      if (this.thereAreAsynchronousMessagesInTransmit()) {
         android.util.Log.i("ffmpeg-kit", String.format("getAllLogs was called to return all logs but there are still logs being transmitted for session id %d.", this.sessionId));
      }

      return this.getLogs();
   }

   public String getAllLogsAsString() {
      return this.getAllLogsAsString(5000);
   }

   public String getAllLogsAsString(int var1) {
      this.waitForAsynchronousMessagesInTransmit(var1);
      if (this.thereAreAsynchronousMessagesInTransmit()) {
         android.util.Log.i("ffmpeg-kit", String.format("getAllLogsAsString was called to return all logs but there are still logs being transmitted for session id %d.", this.sessionId));
      }

      return this.getLogsAsString();
   }

   public String[] getArguments() {
      return this.arguments;
   }

   public String getCommand() {
      return FFmpegKitConfig.argumentsToString(this.arguments);
   }

   public Date getCreateTime() {
      return this.createTime;
   }

   public long getDuration() {
      Date var2 = this.startTime;
      Date var1 = this.endTime;
      return var2 != null && var1 != null ? var1.getTime() - var2.getTime() : 0L;
   }

   public Date getEndTime() {
      return this.endTime;
   }

   public String getFailStackTrace() {
      return this.failStackTrace;
   }

   public Future<?> getFuture() {
      return this.future;
   }

   public LogCallback getLogCallback() {
      return this.logCallback;
   }

   public LogRedirectionStrategy getLogRedirectionStrategy() {
      return this.logRedirectionStrategy;
   }

   public List<Log> getLogs() {
      // $FF: Couldn't be decompiled
   }

   public String getLogsAsString() {
      StringBuilder var2 = new StringBuilder();
      Object var1 = this.logsLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label210: {
         Iterator var3;
         try {
            var3 = this.logs.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label210;
         }

         while(true) {
            try {
               if (var3.hasNext()) {
                  var2.append(((Log)var3.next()).getMessage());
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }

            try {
               return var2.toString();
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public String getOutput() {
      return this.getAllLogsAsString();
   }

   public ReturnCode getReturnCode() {
      return this.returnCode;
   }

   public long getSessionId() {
      return this.sessionId;
   }

   public Date getStartTime() {
      return this.startTime;
   }

   public SessionState getState() {
      return this.state;
   }

   void setFuture(Future<?> var1) {
      this.future = var1;
   }

   void startRunning() {
      this.state = SessionState.RUNNING;
      this.startTime = new Date();
   }

   public boolean thereAreAsynchronousMessagesInTransmit() {
      boolean var1;
      if (FFmpegKitConfig.messagesInTransmit(this.sessionId) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void waitForAsynchronousMessagesInTransmit(int var1) {
      long var2 = System.currentTimeMillis();

      while(this.thereAreAsynchronousMessagesInTransmit() && System.currentTimeMillis() < (long)var1 + var2) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label183: {
            try {
               try {
                  this.wait(100L);
               } catch (InterruptedException var19) {
               }
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label183;
            }

            label168:
            try {
               continue;
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label168;
            }
         }

         while(true) {
            Throwable var4 = var10000;

            try {
               throw var4;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               continue;
            }
         }
      }

   }
}
