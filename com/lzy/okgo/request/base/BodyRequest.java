package com.lzy.okgo.request.base;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.utils.HttpUtils;
import com.lzy.okgo.utils.OkLogger;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class BodyRequest<T, R extends BodyRequest> extends Request<T, R> implements HasBody<R> {
   private static final long serialVersionUID = -6459175248476927501L;
   protected byte[] bs;
   protected String content;
   protected transient File file;
   protected boolean isMultipart = false;
   protected boolean isSpliceUrl = false;
   protected transient MediaType mediaType;
   protected RequestBody requestBody;

   public BodyRequest(String var1) {
      super(var1);
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      String var2 = (String)var1.readObject();
      if (!TextUtils.isEmpty(var2)) {
         this.mediaType = MediaType.parse(var2);
      }

   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      MediaType var2 = this.mediaType;
      String var3;
      if (var2 == null) {
         var3 = "";
      } else {
         var3 = var2.toString();
      }

      var1.writeObject(var3);
   }

   public R addFileParams(String var1, List<File> var2) {
      this.params.putFileParams(var1, var2);
      return this;
   }

   public R addFileWrapperParams(String var1, List<HttpParams.FileWrapper> var2) {
      this.params.putFileWrapperParams(var1, var2);
      return this;
   }

   public RequestBody generateRequestBody() {
      if (this.isSpliceUrl) {
         this.url = HttpUtils.createUrlFromParams(this.baseUrl, this.params.urlParamsMap);
      }

      RequestBody var1 = this.requestBody;
      if (var1 != null) {
         return var1;
      } else {
         String var2 = this.content;
         MediaType var3;
         if (var2 != null) {
            var3 = this.mediaType;
            if (var3 != null) {
               return RequestBody.create(var3, var2);
            }
         }

         byte[] var4 = this.bs;
         if (var4 != null) {
            var3 = this.mediaType;
            if (var3 != null) {
               return RequestBody.create(var3, var4);
            }
         }

         File var5 = this.file;
         if (var5 != null) {
            var3 = this.mediaType;
            if (var3 != null) {
               return RequestBody.create(var3, var5);
            }
         }

         return HttpUtils.generateMultipartRequestBody(this.params, this.isMultipart);
      }
   }

   protected okhttp3.Request.Builder generateRequestBuilder(RequestBody var1) {
      try {
         this.headers("Content-Length", String.valueOf(var1.contentLength()));
      } catch (IOException var2) {
         OkLogger.printStackTrace(var2);
      }

      return HttpUtils.appendHeaders(new okhttp3.Request.Builder(), this.headers);
   }

   public R isMultipart(boolean var1) {
      this.isMultipart = var1;
      return this;
   }

   public R isSpliceUrl(boolean var1) {
      this.isSpliceUrl = var1;
      return this;
   }

   public R params(String var1, File var2) {
      this.params.put(var1, var2);
      return this;
   }

   public R params(String var1, File var2, String var3) {
      this.params.put(var1, var2, var3);
      return this;
   }

   public R params(String var1, File var2, String var3, MediaType var4) {
      this.params.put(var1, var2, var3, var4);
      return this;
   }

   public R upBytes(byte[] var1) {
      this.bs = var1;
      this.mediaType = HttpParams.MEDIA_TYPE_STREAM;
      return this;
   }

   public R upBytes(byte[] var1, MediaType var2) {
      this.bs = var1;
      this.mediaType = var2;
      return this;
   }

   public R upFile(File var1) {
      this.file = var1;
      this.mediaType = HttpUtils.guessMimeType(var1.getName());
      return this;
   }

   public R upFile(File var1, MediaType var2) {
      this.file = var1;
      this.mediaType = var2;
      return this;
   }

   public R upJson(String var1) {
      this.content = var1;
      this.mediaType = HttpParams.MEDIA_TYPE_JSON;
      return this;
   }

   public R upJson(JSONArray var1) {
      this.content = var1.toString();
      this.mediaType = HttpParams.MEDIA_TYPE_JSON;
      return this;
   }

   public R upJson(JSONObject var1) {
      this.content = var1.toString();
      this.mediaType = HttpParams.MEDIA_TYPE_JSON;
      return this;
   }

   public R upRequestBody(RequestBody var1) {
      this.requestBody = var1;
      return this;
   }

   public R upString(String var1) {
      this.content = var1;
      this.mediaType = HttpParams.MEDIA_TYPE_PLAIN;
      return this;
   }

   public R upString(String var1, MediaType var2) {
      this.content = var1;
      this.mediaType = var2;
      return this;
   }
}
