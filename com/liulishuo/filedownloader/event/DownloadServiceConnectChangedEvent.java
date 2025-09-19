package com.liulishuo.filedownloader.event;

public class DownloadServiceConnectChangedEvent extends IDownloadEvent {
   public static final String ID = "event.service.connect.changed";
   private final Class<?> serviceClass;
   private final ConnectStatus status;

   public DownloadServiceConnectChangedEvent(ConnectStatus var1, Class<?> var2) {
      super("event.service.connect.changed");
      this.status = var1;
      this.serviceClass = var2;
   }

   public ConnectStatus getStatus() {
      return this.status;
   }

   public boolean isSuchService(Class<?> var1) {
      Class var3 = this.serviceClass;
      boolean var2;
      if (var3 != null && var3.getName().equals(var1.getName())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static enum ConnectStatus {
      private static final ConnectStatus[] $VALUES;
      connected,
      disconnected,
      lost;

      static {
         ConnectStatus var0 = new ConnectStatus("connected", 0);
         connected = var0;
         ConnectStatus var1 = new ConnectStatus("disconnected", 1);
         disconnected = var1;
         ConnectStatus var2 = new ConnectStatus("lost", 2);
         lost = var2;
         $VALUES = new ConnectStatus[]{var0, var1, var2};
      }
   }
}
