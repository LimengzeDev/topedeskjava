package io.netty.handler.codec.http.multipart;

import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.util.internal.StringUtil;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Objects;

public class HttpPostRequestDecoder implements InterfaceHttpPostRequestDecoder {
   static final int DEFAULT_DISCARD_THRESHOLD = 10485760;
   private final InterfaceHttpPostRequestDecoder decoder;

   public HttpPostRequestDecoder(HttpRequest var1) {
      this(new DefaultHttpDataFactory(16384L), var1, HttpConstants.DEFAULT_CHARSET);
   }

   public HttpPostRequestDecoder(HttpDataFactory var1, HttpRequest var2) {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public HttpPostRequestDecoder(HttpDataFactory var1, HttpRequest var2, Charset var3) {
      Objects.requireNonNull(var1, "factory");
      Objects.requireNonNull(var2, "request");
      Objects.requireNonNull(var3, "charset");
      if (isMultipart(var2)) {
         this.decoder = new HttpPostMultipartRequestDecoder(var1, var2, var3);
      } else {
         this.decoder = new HttpPostStandardRequestDecoder(var1, var2, var3);
      }

   }

   protected static String[] getMultipartDataBoundary(String var0) {
      byte var1;
      int var2;
      String[] var4;
      label32: {
         var4 = splitHeaderContentType(var0);
         var0 = HttpHeaderValues.MULTIPART_FORM_DATA.toString();
         if (var4[0].regionMatches(true, 0, var0, 0, var0.length())) {
            var0 = HttpHeaderValues.BOUNDARY.toString();
            if (var4[1].regionMatches(true, 0, var0, 0, var0.length())) {
               var2 = 1;
               var1 = 2;
               break label32;
            }

            if (var4[2].regionMatches(true, 0, var0, 0, var0.length())) {
               var2 = 2;
               var1 = 1;
               break label32;
            }
         }

         return null;
      }

      String var3 = StringUtil.substringAfter(var4[var2], '=');
      if (var3 != null) {
         var0 = var3;
         if (var3.charAt(0) == '"') {
            String var5 = var3.trim();
            var2 = var5.length() - 1;
            var0 = var3;
            if (var5.charAt(var2) == '"') {
               var0 = var5.substring(1, var2);
            }
         }

         var3 = HttpHeaderValues.CHARSET.toString();
         StringBuilder var6;
         if (var4[var1].regionMatches(true, 0, var3, 0, var3.length())) {
            String var7 = StringUtil.substringAfter(var4[var1], '=');
            if (var7 != null) {
               var6 = new StringBuilder();
               var6.append("--");
               var6.append(var0);
               return new String[]{var6.toString(), var7};
            }
         }

         var6 = new StringBuilder();
         var6.append("--");
         var6.append(var0);
         return new String[]{var6.toString()};
      } else {
         throw new ErrorDataDecoderException("Needs a boundary value");
      }
   }

   public static boolean isMultipart(HttpRequest var0) {
      boolean var3 = var0.headers().contains((CharSequence)HttpHeaderNames.CONTENT_TYPE);
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         var1 = var2;
         if (getMultipartDataBoundary(var0.headers().get((CharSequence)HttpHeaderNames.CONTENT_TYPE)) != null) {
            var1 = true;
         }
      }

      return var1;
   }

   private static String[] splitHeaderContentType(String var0) {
      int var5 = HttpPostBodyUtil.findNonWhitespace(var0, 0);
      int var2 = var0.indexOf(59);
      if (var2 == -1) {
         return new String[]{var0, "", ""};
      } else {
         int var4 = HttpPostBodyUtil.findNonWhitespace(var0, var2 + 1);
         int var1 = var2;
         if (var0.charAt(var2 - 1) == ' ') {
            var1 = var2 - 1;
         }

         int var3 = var0.indexOf(59, var4);
         if (var3 == -1) {
            var2 = HttpPostBodyUtil.findEndOfString(var0);
            return new String[]{var0.substring(var5, var1), var0.substring(var4, var2), ""};
         } else {
            int var6 = HttpPostBodyUtil.findNonWhitespace(var0, var3 + 1);
            var2 = var3;
            if (var0.charAt(var3 - 1) == ' ') {
               var2 = var3 - 1;
            }

            var3 = HttpPostBodyUtil.findEndOfString(var0);
            return new String[]{var0.substring(var5, var1), var0.substring(var4, var2), var0.substring(var6, var3)};
         }
      }
   }

   public void cleanFiles() {
      this.decoder.cleanFiles();
   }

   public InterfaceHttpData currentPartialHttpData() {
      return this.decoder.currentPartialHttpData();
   }

   public void destroy() {
      this.decoder.destroy();
   }

   public InterfaceHttpData getBodyHttpData(String var1) {
      return this.decoder.getBodyHttpData(var1);
   }

   public List<InterfaceHttpData> getBodyHttpDatas() {
      return this.decoder.getBodyHttpDatas();
   }

   public List<InterfaceHttpData> getBodyHttpDatas(String var1) {
      return this.decoder.getBodyHttpDatas(var1);
   }

   public int getDiscardThreshold() {
      return this.decoder.getDiscardThreshold();
   }

   public boolean hasNext() {
      return this.decoder.hasNext();
   }

   public boolean isMultipart() {
      return this.decoder.isMultipart();
   }

   public InterfaceHttpData next() {
      return this.decoder.next();
   }

   public InterfaceHttpPostRequestDecoder offer(HttpContent var1) {
      return this.decoder.offer(var1);
   }

   public void removeHttpDataFromClean(InterfaceHttpData var1) {
      this.decoder.removeHttpDataFromClean(var1);
   }

   public void setDiscardThreshold(int var1) {
      this.decoder.setDiscardThreshold(var1);
   }

   public static class EndOfDataDecoderException extends DecoderException {
      private static final long serialVersionUID = 1336267941020800769L;
   }

   public static class ErrorDataDecoderException extends DecoderException {
      private static final long serialVersionUID = 5020247425493164465L;

      public ErrorDataDecoderException() {
      }

      public ErrorDataDecoderException(String var1) {
         super(var1);
      }

      public ErrorDataDecoderException(String var1, Throwable var2) {
         super(var1, var2);
      }

      public ErrorDataDecoderException(Throwable var1) {
         super(var1);
      }
   }

   protected static enum MultiPartStatus {
      private static final MultiPartStatus[] $VALUES;
      CLOSEDELIMITER,
      DISPOSITION,
      EPILOGUE,
      FIELD,
      FILEUPLOAD,
      HEADERDELIMITER,
      MIXEDCLOSEDELIMITER,
      MIXEDDELIMITER,
      MIXEDDISPOSITION,
      MIXEDFILEUPLOAD,
      MIXEDPREAMBLE,
      NOTSTARTED,
      PREAMBLE,
      PREEPILOGUE;

      static {
         MultiPartStatus var4 = new MultiPartStatus("NOTSTARTED", 0);
         NOTSTARTED = var4;
         MultiPartStatus var8 = new MultiPartStatus("PREAMBLE", 1);
         PREAMBLE = var8;
         MultiPartStatus var12 = new MultiPartStatus("HEADERDELIMITER", 2);
         HEADERDELIMITER = var12;
         MultiPartStatus var5 = new MultiPartStatus("DISPOSITION", 3);
         DISPOSITION = var5;
         MultiPartStatus var10 = new MultiPartStatus("FIELD", 4);
         FIELD = var10;
         MultiPartStatus var0 = new MultiPartStatus("FILEUPLOAD", 5);
         FILEUPLOAD = var0;
         MultiPartStatus var11 = new MultiPartStatus("MIXEDPREAMBLE", 6);
         MIXEDPREAMBLE = var11;
         MultiPartStatus var6 = new MultiPartStatus("MIXEDDELIMITER", 7);
         MIXEDDELIMITER = var6;
         MultiPartStatus var2 = new MultiPartStatus("MIXEDDISPOSITION", 8);
         MIXEDDISPOSITION = var2;
         MultiPartStatus var3 = new MultiPartStatus("MIXEDFILEUPLOAD", 9);
         MIXEDFILEUPLOAD = var3;
         MultiPartStatus var9 = new MultiPartStatus("MIXEDCLOSEDELIMITER", 10);
         MIXEDCLOSEDELIMITER = var9;
         MultiPartStatus var1 = new MultiPartStatus("CLOSEDELIMITER", 11);
         CLOSEDELIMITER = var1;
         MultiPartStatus var13 = new MultiPartStatus("PREEPILOGUE", 12);
         PREEPILOGUE = var13;
         MultiPartStatus var7 = new MultiPartStatus("EPILOGUE", 13);
         EPILOGUE = var7;
         $VALUES = new MultiPartStatus[]{var4, var8, var12, var5, var10, var0, var11, var6, var2, var3, var9, var1, var13, var7};
      }
   }

   public static class NotEnoughDataDecoderException extends DecoderException {
      private static final long serialVersionUID = -7846841864603865638L;

      public NotEnoughDataDecoderException() {
      }

      public NotEnoughDataDecoderException(String var1) {
         super(var1);
      }

      public NotEnoughDataDecoderException(String var1, Throwable var2) {
         super(var1, var2);
      }

      public NotEnoughDataDecoderException(Throwable var1) {
         super(var1);
      }
   }
}
