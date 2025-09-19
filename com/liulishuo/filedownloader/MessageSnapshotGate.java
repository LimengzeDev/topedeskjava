package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.Iterator;
import java.util.List;

public class MessageSnapshotGate implements MessageSnapshotFlow.MessageReceiver {
   private boolean transmitMessage(List<BaseDownloadTask.IRunningTask> param1, MessageSnapshot param2) {
      // $FF: Couldn't be decompiled
   }

   public void receive(MessageSnapshot var1) {
      String var2 = Integer.toString(var1.getId()).intern();
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label517: {
         label521: {
            List var4;
            label515: {
               try {
                  var4 = FileDownloadList.getImpl().getReceiveServiceTaskList(var1.getId());
                  if (var4.size() > 0) {
                     BaseDownloadTask var3 = ((BaseDownloadTask.IRunningTask)var4.get(0)).getOrigin();
                     if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "~~~callback %s old[%s] new[%s] %d", var1.getId(), var3.getStatus(), var1.getStatus(), var4.size());
                     }
                     break label515;
                  }
               } catch (Throwable var61) {
                  var10000 = var61;
                  var10001 = false;
                  break label517;
               }

               try {
                  FileDownloadLog.i(this, "Receive the event %d, but there isn't any running task in the upper layer", var1.getStatus());
                  break label521;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label517;
               }
            }

            StringBuilder var64;
            Iterator var65;
            try {
               if (this.transmitMessage(var4, var1)) {
                  break label521;
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("The event isn't consumed, id:");
               var5.append(var1.getId());
               var5.append(" status:");
               var5.append(var1.getStatus());
               var5.append(" task-count:");
               var5.append(var4.size());
               var64 = new StringBuilder(var5.toString());
               var65 = var4.iterator();
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label517;
            }

            while(true) {
               try {
                  if (!var65.hasNext()) {
                     break;
                  }

                  BaseDownloadTask.IRunningTask var62 = (BaseDownloadTask.IRunningTask)var65.next();
                  var64.append(" | ");
                  var64.append(var62.getOrigin().getStatus());
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label517;
               }
            }

            try {
               FileDownloadLog.i(this, var64.toString());
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label517;
            }
         }

         label492:
         try {
            return;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label492;
         }
      }

      while(true) {
         Throwable var63 = var10000;

         try {
            throw var63;
         } catch (Throwable var55) {
            var10000 = var55;
            var10001 = false;
            continue;
         }
      }
   }
}
