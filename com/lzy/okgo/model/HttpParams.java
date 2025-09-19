package com.lzy.okgo.model;

import com.lzy.okgo.utils.HttpUtils;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.MediaType;

public class HttpParams implements Serializable {
   public static final boolean IS_REPLACE = true;
   public static final MediaType MEDIA_TYPE_JSON = MediaType.parse("application/json;charset=utf-8");
   public static final MediaType MEDIA_TYPE_PLAIN = MediaType.parse("text/plain;charset=utf-8");
   public static final MediaType MEDIA_TYPE_STREAM = MediaType.parse("application/octet-stream");
   private static final long serialVersionUID = 7369819159227055048L;
   public LinkedHashMap<String, List<FileWrapper>> fileParamsMap;
   public LinkedHashMap<String, List<String>> urlParamsMap;

   public HttpParams() {
      this.init();
   }

   public HttpParams(String var1, File var2) {
      this.init();
      this.put(var1, var2);
   }

   public HttpParams(String var1, String var2) {
      this.init();
      this.put(var1, var2, true);
   }

   private void init() {
      this.urlParamsMap = new LinkedHashMap();
      this.fileParamsMap = new LinkedHashMap();
   }

   private void put(String var1, String var2, boolean var3) {
      if (var1 != null && var2 != null) {
         List var5 = (List)this.urlParamsMap.get(var1);
         Object var4 = var5;
         if (var5 == null) {
            var4 = new ArrayList();
            this.urlParamsMap.put(var1, var4);
         }

         if (var3) {
            ((List)var4).clear();
         }

         ((List)var4).add(var2);
      }

   }

   public void clear() {
      this.urlParamsMap.clear();
      this.fileParamsMap.clear();
   }

   public void put(HttpParams var1) {
      if (var1 != null) {
         LinkedHashMap var2 = var1.urlParamsMap;
         if (var2 != null && !var2.isEmpty()) {
            this.urlParamsMap.putAll(var1.urlParamsMap);
         }

         var2 = var1.fileParamsMap;
         if (var2 != null && !var2.isEmpty()) {
            this.fileParamsMap.putAll(var1.fileParamsMap);
         }
      }

   }

   public void put(String var1, char var2, boolean... var3) {
      if (var3 != null && var3.length > 0) {
         this.put(var1, String.valueOf(var2), var3[0]);
      } else {
         this.put(var1, String.valueOf(var2), true);
      }

   }

   public void put(String var1, double var2, boolean... var4) {
      if (var4 != null && var4.length > 0) {
         this.put(var1, String.valueOf(var2), var4[0]);
      } else {
         this.put(var1, String.valueOf(var2), true);
      }

   }

   public void put(String var1, float var2, boolean... var3) {
      if (var3 != null && var3.length > 0) {
         this.put(var1, String.valueOf(var2), var3[0]);
      } else {
         this.put(var1, String.valueOf(var2), true);
      }

   }

   public void put(String var1, int var2, boolean... var3) {
      if (var3 != null && var3.length > 0) {
         this.put(var1, String.valueOf(var2), var3[0]);
      } else {
         this.put(var1, String.valueOf(var2), true);
      }

   }

   public void put(String var1, long var2, boolean... var4) {
      if (var4 != null && var4.length > 0) {
         this.put(var1, String.valueOf(var2), var4[0]);
      } else {
         this.put(var1, String.valueOf(var2), true);
      }

   }

   public void put(String var1, FileWrapper var2) {
      if (var1 != null && var2 != null) {
         this.put(var1, var2.file, var2.fileName, var2.contentType);
      }

   }

   public void put(String var1, File var2) {
      this.put(var1, var2, var2.getName());
   }

   public void put(String var1, File var2, String var3) {
      this.put(var1, var2, var3, HttpUtils.guessMimeType(var3));
   }

   public void put(String var1, File var2, String var3, MediaType var4) {
      if (var1 != null) {
         List var6 = (List)this.fileParamsMap.get(var1);
         Object var5 = var6;
         if (var6 == null) {
            var5 = new ArrayList();
            this.fileParamsMap.put(var1, var5);
         }

         ((List)var5).add(new FileWrapper(var2, var3, var4));
      }

   }

   public void put(String var1, String var2, boolean... var3) {
      if (var3 != null && var3.length > 0) {
         this.put(var1, var2, var3[0]);
      } else {
         this.put(var1, var2, true);
      }

   }

   public void put(String var1, boolean var2, boolean... var3) {
      if (var3 != null && var3.length > 0) {
         this.put(var1, String.valueOf(var2), var3[0]);
      } else {
         this.put(var1, String.valueOf(var2), true);
      }

   }

   public void put(Map<String, String> var1, boolean... var2) {
      if (var1 != null && !var1.isEmpty()) {
         Iterator var4 = var1.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var3 = (Map.Entry)var4.next();
            this.put((String)var3.getKey(), (String)var3.getValue(), var2);
         }
      }

   }

   public void putFileParams(String var1, List<File> var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            this.put(var1, (File)var3.next());
         }
      }

   }

   public void putFileWrapperParams(String var1, List<FileWrapper> var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            this.put(var1, (FileWrapper)var3.next());
         }
      }

   }

   public void putUrlParams(String var1, List<String> var2) {
      if (var1 != null && var2 != null && !var2.isEmpty()) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            this.put(var1, (String)var3.next(), false);
         }
      }

   }

   public void remove(String var1) {
      this.removeUrl(var1);
      this.removeFile(var1);
   }

   public void removeFile(String var1) {
      this.fileParamsMap.remove(var1);
   }

   public void removeUrl(String var1) {
      this.urlParamsMap.remove(var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      Iterator var3 = this.urlParamsMap.entrySet().iterator();

      Map.Entry var2;
      while(var3.hasNext()) {
         var2 = (Map.Entry)var3.next();
         if (var1.length() > 0) {
            var1.append("&");
         }

         var1.append((String)var2.getKey());
         var1.append("=");
         var1.append(var2.getValue());
      }

      var3 = this.fileParamsMap.entrySet().iterator();

      while(var3.hasNext()) {
         var2 = (Map.Entry)var3.next();
         if (var1.length() > 0) {
            var1.append("&");
         }

         var1.append((String)var2.getKey());
         var1.append("=");
         var1.append(var2.getValue());
      }

      return var1.toString();
   }

   public static class FileWrapper implements Serializable {
      private static final long serialVersionUID = -2356139899636767776L;
      public transient MediaType contentType;
      public File file;
      public String fileName;
      public long fileSize;

      public FileWrapper(File var1, String var2, MediaType var3) {
         this.file = var1;
         this.fileName = var2;
         this.contentType = var3;
         this.fileSize = var1.length();
      }

      private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         var1.defaultReadObject();
         this.contentType = MediaType.parse((String)var1.readObject());
      }

      private void writeObject(ObjectOutputStream var1) throws IOException {
         var1.defaultWriteObject();
         var1.writeObject(this.contentType.toString());
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("FileWrapper{file=");
         var1.append(this.file);
         var1.append(", fileName=");
         var1.append(this.fileName);
         var1.append(", contentType=");
         var1.append(this.contentType);
         var1.append(", fileSize=");
         var1.append(this.fileSize);
         var1.append("}");
         return var1.toString();
      }
   }
}
