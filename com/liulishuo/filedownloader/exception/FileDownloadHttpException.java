package com.liulishuo.filedownloader.exception;

import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FileDownloadHttpException extends IOException {
   private final int mCode;
   private final Map<String, List<String>> mRequestHeaderMap;
   private final Map<String, List<String>> mResponseHeaderMap;

   public FileDownloadHttpException(int var1, Map<String, List<String>> var2, Map<String, List<String>> var3) {
      super(FileDownloadUtils.formatString("response code error: %d, \n request headers: %s \n response headers: %s", var1, var2, var3));
      this.mCode = var1;
      this.mRequestHeaderMap = cloneSerializableMap(var2);
      this.mResponseHeaderMap = cloneSerializableMap(var2);
   }

   private static Map<String, List<String>> cloneSerializableMap(Map<String, List<String>> var0) {
      HashMap var1 = new HashMap();
      Iterator var2 = var0.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         var1.put((String)var3.getKey(), new ArrayList((Collection)var3.getValue()));
      }

      return var1;
   }

   public int getCode() {
      return this.mCode;
   }

   public Map<String, List<String>> getRequestHeader() {
      return this.mRequestHeaderMap;
   }

   public Map<String, List<String>> getResponseHeader() {
      return this.mResponseHeaderMap;
   }
}
