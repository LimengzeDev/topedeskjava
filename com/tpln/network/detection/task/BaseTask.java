package com.tpln.network.detection.task;

public abstract class BaseTask {
   TaskCallBack callBack;
   String host;
   String tag;

   public BaseTask(String var1, TaskCallBack var2) {
      this.host = var1;
      this.callBack = var2;
   }

   public void doTask() {
      StringBuilder var1 = new StringBuilder();
      var1.append(System.currentTimeMillis());
      var1.append("");
      this.tag = var1.toString();
      if (this instanceof TraceTask) {
         this.getExecRunnable().run();
      } else {
         (new Thread(this.getExecRunnable())).start();
      }

   }

   public abstract Runnable getExecRunnable();
}
