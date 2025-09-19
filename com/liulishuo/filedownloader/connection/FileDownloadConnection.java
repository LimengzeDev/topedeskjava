package com.liulishuo.filedownloader.connection;

import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

public interface FileDownloadConnection {
   int NO_RESPONSE_CODE = 0;
   int RESPONSE_CODE_FROM_OFFSET = 1;

   void addHeader(String var1, String var2);

   boolean dispatchAddResumeOffset(String var1, long var2);

   void ending();

   void execute() throws IOException;

   InputStream getInputStream() throws IOException;

   Map<String, List<String>> getRequestHeaderFields();

   int getResponseCode() throws IOException;

   String getResponseHeaderField(String var1);

   Map<String, List<String>> getResponseHeaderFields();

   boolean setRequestMethod(String var1) throws ProtocolException;
}
