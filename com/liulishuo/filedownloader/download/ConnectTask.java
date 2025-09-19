package com.liulishuo.filedownloader.download;

import android.text.TextUtils;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.connection.RedirectHandler;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ConnectTask {
   final int downloadId;
   private String etag;
   final FileDownloadHeader header;
   private ConnectionProfile profile;
   private List<String> redirectedUrlList;
   private Map<String, List<String>> requestHeader;
   final String url;

   private ConnectTask(ConnectionProfile var1, int var2, String var3, String var4, FileDownloadHeader var5) {
      this.downloadId = var2;
      this.url = var3;
      this.etag = var4;
      this.header = var5;
      this.profile = var1;
   }

   // $FF: synthetic method
   ConnectTask(ConnectionProfile var1, int var2, String var3, String var4, FileDownloadHeader var5, Object var6) {
      this(var1, var2, var3, var4, var5);
   }

   private void addRangeHeader(FileDownloadConnection var1) throws ProtocolException {
      if (!var1.dispatchAddResumeOffset(this.etag, this.profile.startOffset)) {
         if (!TextUtils.isEmpty(this.etag)) {
            var1.addHeader("If-Match", this.etag);
         }

         this.profile.processProfile(var1);
      }
   }

   private void addUserRequiredHeader(FileDownloadConnection var1) {
      FileDownloadHeader var2 = this.header;
      if (var2 != null) {
         HashMap var5 = var2.getHeaders();
         if (var5 != null) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.v(this, "%d add outside header: %s", this.downloadId, var5);
            }

            Iterator var6 = var5.entrySet().iterator();

            while(true) {
               String var3;
               List var7;
               do {
                  if (!var6.hasNext()) {
                     return;
                  }

                  Map.Entry var4 = (Map.Entry)var6.next();
                  var3 = (String)var4.getKey();
                  var7 = (List)var4.getValue();
               } while(var7 == null);

               Iterator var8 = var7.iterator();

               while(var8.hasNext()) {
                  var1.addHeader(var3, (String)var8.next());
               }
            }
         }
      }

   }

   private void fixNeededHeader(FileDownloadConnection var1) {
      FileDownloadHeader var2 = this.header;
      if (var2 == null || var2.getHeaders().get("User-Agent") == null) {
         var1.addHeader("User-Agent", FileDownloadUtils.defaultUserAgent());
      }

   }

   FileDownloadConnection connect() throws IOException, IllegalAccessException {
      FileDownloadConnection var1 = CustomComponentHolder.getImpl().createConnection(this.url);
      this.addUserRequiredHeader(var1);
      this.addRangeHeader(var1);
      this.fixNeededHeader(var1);
      this.requestHeader = var1.getRequestHeaderFields();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "<---- %s request header %s", this.downloadId, this.requestHeader);
      }

      var1.execute();
      ArrayList var2 = new ArrayList();
      this.redirectedUrlList = var2;
      var1 = RedirectHandler.process(this.requestHeader, var1, var2);
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "----> %s response header %s", this.downloadId, var1.getResponseHeaderFields());
      }

      return var1;
   }

   String getFinalRedirectedUrl() {
      List var1 = this.redirectedUrlList;
      if (var1 != null && !var1.isEmpty()) {
         var1 = this.redirectedUrlList;
         return (String)var1.get(var1.size() - 1);
      } else {
         return null;
      }
   }

   public ConnectionProfile getProfile() {
      return this.profile;
   }

   public Map<String, List<String>> getRequestHeader() {
      return this.requestHeader;
   }

   boolean isRangeNotFromBeginning() {
      boolean var1;
      if (this.profile.currentOffset > 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void retryOnConnectedWithNewParam(ConnectionProfile var1, String var2) throws Reconnect {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         this.profile = var1;
         this.etag = var2;
         throw new Reconnect(this);
      }
   }

   void updateConnectionProfile(long var1) {
      if (var1 == this.profile.currentOffset) {
         FileDownloadLog.w(this, "no data download, no need to update");
      } else {
         long var5 = this.profile.contentLength;
         long var3 = this.profile.currentOffset;
         this.profile = ConnectionProfile.ConnectionProfileBuild.buildConnectionProfile(this.profile.startOffset, var1, this.profile.endOffset, var5 - (var1 - var3));
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.i(this, "after update profile:%s", this.profile);
         }

      }
   }

   static class Builder {
      private ConnectionProfile connectionProfile;
      private Integer downloadId;
      private String etag;
      private FileDownloadHeader header;
      private String url;

      ConnectTask build() {
         Integer var2 = this.downloadId;
         if (var2 != null) {
            ConnectionProfile var1 = this.connectionProfile;
            if (var1 != null && this.url != null) {
               return new ConnectTask(var1, var2, this.url, this.etag, this.header);
            }
         }

         throw new IllegalArgumentException();
      }

      public Builder setConnectionProfile(ConnectionProfile var1) {
         this.connectionProfile = var1;
         return this;
      }

      public Builder setDownloadId(int var1) {
         this.downloadId = var1;
         return this;
      }

      public Builder setEtag(String var1) {
         this.etag = var1;
         return this;
      }

      public Builder setHeader(FileDownloadHeader var1) {
         this.header = var1;
         return this;
      }

      public Builder setUrl(String var1) {
         this.url = var1;
         return this;
      }
   }

   class Reconnect extends Throwable {
      final ConnectTask this$0;

      Reconnect(ConnectTask var1) {
         this.this$0 = var1;
      }
   }
}
