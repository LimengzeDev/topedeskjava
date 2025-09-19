package com.android.volley.toolbox;

import com.android.volley.Header;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public final class HttpResponse {
   private final InputStream mContent;
   private final byte[] mContentBytes;
   private final int mContentLength;
   private final List<Header> mHeaders;
   private final int mStatusCode;

   public HttpResponse(int var1, List<Header> var2) {
      this(var1, var2, -1, (InputStream)null);
   }

   public HttpResponse(int var1, List<Header> var2, int var3, InputStream var4) {
      this.mStatusCode = var1;
      this.mHeaders = var2;
      this.mContentLength = var3;
      this.mContent = var4;
      this.mContentBytes = null;
   }

   public HttpResponse(int var1, List<Header> var2, byte[] var3) {
      this.mStatusCode = var1;
      this.mHeaders = var2;
      this.mContentLength = var3.length;
      this.mContentBytes = var3;
      this.mContent = null;
   }

   public final InputStream getContent() {
      InputStream var1 = this.mContent;
      if (var1 != null) {
         return var1;
      } else {
         return this.mContentBytes != null ? new ByteArrayInputStream(this.mContentBytes) : null;
      }
   }

   public final byte[] getContentBytes() {
      return this.mContentBytes;
   }

   public final int getContentLength() {
      return this.mContentLength;
   }

   public final List<Header> getHeaders() {
      return Collections.unmodifiableList(this.mHeaders);
   }

   public final int getStatusCode() {
      return this.mStatusCode;
   }
}
