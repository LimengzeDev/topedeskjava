package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.DefaultHttpContent;
import io.netty.handler.codec.http.EmptyHttpHeaders;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.stream.ChunkedInput;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;

public class HttpPostRequestEncoder implements ChunkedInput<HttpContent> {
   private static final Map.Entry[] percentEncodings = new Map.Entry[]{new AbstractMap.SimpleImmutableEntry(Pattern.compile("\\*"), "%2A"), new AbstractMap.SimpleImmutableEntry(Pattern.compile("\\+"), "%20"), new AbstractMap.SimpleImmutableEntry(Pattern.compile("~"), "%7E")};
   private final List<InterfaceHttpData> bodyListDatas;
   private final Charset charset;
   private ByteBuf currentBuffer;
   private InterfaceHttpData currentData;
   private FileUpload currentFileUpload;
   private boolean duringMixedMode;
   private final EncoderMode encoderMode;
   private final HttpDataFactory factory;
   private long globalBodySize;
   private long globalProgress;
   private boolean headerFinalized;
   private boolean isChunked;
   private boolean isKey;
   private boolean isLastChunk;
   private boolean isLastChunkSent;
   private final boolean isMultipart;
   private ListIterator<InterfaceHttpData> iterator;
   String multipartDataBoundary;
   final List<InterfaceHttpData> multipartHttpDatas;
   String multipartMixedBoundary;
   private final HttpRequest request;

   public HttpPostRequestEncoder(HttpRequest var1, boolean var2) throws ErrorDataEncoderException {
      this(new DefaultHttpDataFactory(16384L), var1, var2, HttpConstants.DEFAULT_CHARSET, HttpPostRequestEncoder.EncoderMode.RFC1738);
   }

   public HttpPostRequestEncoder(HttpDataFactory var1, HttpRequest var2, boolean var3) throws ErrorDataEncoderException {
      this(var1, var2, var3, HttpConstants.DEFAULT_CHARSET, HttpPostRequestEncoder.EncoderMode.RFC1738);
   }

   public HttpPostRequestEncoder(HttpDataFactory var1, HttpRequest var2, boolean var3, Charset var4, EncoderMode var5) throws ErrorDataEncoderException {
      this.isKey = true;
      this.request = (HttpRequest)ObjectUtil.checkNotNull(var2, "request");
      this.charset = (Charset)ObjectUtil.checkNotNull(var4, "charset");
      this.factory = (HttpDataFactory)ObjectUtil.checkNotNull(var1, "factory");
      if (!HttpMethod.TRACE.equals(var2.method())) {
         this.bodyListDatas = new ArrayList();
         this.isLastChunk = false;
         this.isLastChunkSent = false;
         this.isMultipart = var3;
         this.multipartHttpDatas = new ArrayList();
         this.encoderMode = var5;
         if (var3) {
            this.initDataMultipart();
         }

      } else {
         throw new ErrorDataEncoderException("Cannot create a Encoder if request is a TRACE");
      }
   }

   private int calculateRemainingSize() {
      ByteBuf var2 = this.currentBuffer;
      int var1 = 8096;
      if (var2 != null) {
         var1 = 8096 - var2.readableBytes();
      }

      return var1;
   }

   private String encodeAttribute(String var1, Charset var2) throws ErrorDataEncoderException {
      if (var1 == null) {
         return "";
      } else {
         UnsupportedEncodingException var10000;
         label47: {
            boolean var10001;
            try {
               var1 = URLEncoder.encode(var1, var2.name());
            } catch (UnsupportedEncodingException var10) {
               var10000 = var10;
               var10001 = false;
               break label47;
            }

            String var5 = var1;

            int var4;
            Map.Entry[] var6;
            try {
               if (this.encoderMode != HttpPostRequestEncoder.EncoderMode.RFC3986) {
                  return var5;
               }

               var6 = percentEncodings;
               var4 = var6.length;
            } catch (UnsupportedEncodingException var9) {
               var10000 = var9;
               var10001 = false;
               break label47;
            }

            int var3 = 0;

            while(true) {
               var5 = var1;
               if (var3 >= var4) {
                  return var5;
               }

               Map.Entry var12 = var6[var3];

               try {
                  String var7 = (String)var12.getValue();
                  var1 = ((Pattern)var12.getKey()).matcher(var1).replaceAll(var7);
               } catch (UnsupportedEncodingException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               ++var3;
            }
         }

         UnsupportedEncodingException var11 = var10000;
         throw new ErrorDataEncoderException(var2.name(), var11);
      }
   }

   private HttpContent encodeNextChunkMultipart(int var1) throws ErrorDataEncoderException {
      InterfaceHttpData var2 = this.currentData;
      if (var2 == null) {
         return null;
      } else {
         ByteBuf var3;
         ByteBuf var5;
         if (var2 instanceof InternalAttribute) {
            var5 = ((InternalAttribute)var2).toByteBuf();
            this.currentData = null;
         } else {
            try {
               var3 = ((HttpData)var2).getChunk(var1);
            } catch (IOException var4) {
               throw new ErrorDataEncoderException(var4);
            }

            var5 = var3;
            if (var3.capacity() == 0) {
               this.currentData = null;
               return null;
            }
         }

         var3 = this.currentBuffer;
         if (var3 == null) {
            this.currentBuffer = var5;
         } else {
            this.currentBuffer = Unpooled.wrappedBuffer(var3, var5);
         }

         if (this.currentBuffer.readableBytes() < 8096) {
            this.currentData = null;
            return null;
         } else {
            return new DefaultHttpContent(this.fillByteBuf());
         }
      }
   }

   private HttpContent encodeNextChunkUrlEncoded(int var1) throws ErrorDataEncoderException {
      InterfaceHttpData var3 = this.currentData;
      if (var3 == null) {
         return null;
      } else {
         int var2 = var1;
         ByteBuf var4;
         ByteBuf var7;
         if (this.isKey) {
            var7 = Unpooled.wrappedBuffer(var3.getName().getBytes());
            this.isKey = false;
            var4 = this.currentBuffer;
            if (var4 == null) {
               this.currentBuffer = Unpooled.wrappedBuffer(var7, Unpooled.wrappedBuffer("=".getBytes()));
               var2 = var7.readableBytes();
            } else {
               this.currentBuffer = Unpooled.wrappedBuffer(var4, var7, Unpooled.wrappedBuffer("=".getBytes()));
               var2 = var7.readableBytes();
            }

            var2 = var1 - (var2 + 1);
            if (this.currentBuffer.readableBytes() >= 8096) {
               return new DefaultHttpContent(this.fillByteBuf());
            }
         }

         try {
            var4 = ((HttpData)this.currentData).getChunk(var2);
         } catch (IOException var6) {
            throw new ErrorDataEncoderException(var6);
         }

         label59: {
            if (var4.readableBytes() < var2) {
               this.isKey = true;
               if (this.iterator.hasNext()) {
                  var7 = Unpooled.wrappedBuffer("&".getBytes());
                  break label59;
               }
            }

            var7 = null;
         }

         if (var4.capacity() == 0) {
            this.currentData = null;
            var4 = this.currentBuffer;
            if (var4 == null) {
               this.currentBuffer = var7;
            } else if (var7 != null) {
               this.currentBuffer = Unpooled.wrappedBuffer(var4, var7);
            }

            return this.currentBuffer.readableBytes() >= 8096 ? new DefaultHttpContent(this.fillByteBuf()) : null;
         } else {
            ByteBuf var5 = this.currentBuffer;
            if (var5 == null) {
               if (var7 != null) {
                  this.currentBuffer = Unpooled.wrappedBuffer(var4, var7);
               } else {
                  this.currentBuffer = var4;
               }
            } else if (var7 != null) {
               this.currentBuffer = Unpooled.wrappedBuffer(var5, var4, var7);
            } else {
               this.currentBuffer = Unpooled.wrappedBuffer(var5, var4);
            }

            if (this.currentBuffer.readableBytes() < 8096) {
               this.currentData = null;
               this.isKey = true;
               return null;
            } else {
               return new DefaultHttpContent(this.fillByteBuf());
            }
         }
      }
   }

   private ByteBuf fillByteBuf() {
      if (this.currentBuffer.readableBytes() > 8096) {
         return this.currentBuffer.readRetainedSlice(8096);
      } else {
         ByteBuf var1 = this.currentBuffer;
         this.currentBuffer = null;
         return var1;
      }
   }

   private static String getNewMultipartDelimiter() {
      return Long.toHexString(PlatformDependent.threadLocalRandom().nextLong());
   }

   private void initDataMultipart() {
      this.multipartDataBoundary = getNewMultipartDelimiter();
   }

   private void initMixedMultipart() {
      this.multipartMixedBoundary = getNewMultipartDelimiter();
   }

   private HttpContent lastChunk() {
      this.isLastChunk = true;
      ByteBuf var1 = this.currentBuffer;
      if (var1 == null) {
         this.isLastChunkSent = true;
         return LastHttpContent.EMPTY_LAST_CONTENT;
      } else {
         this.currentBuffer = null;
         return new DefaultHttpContent(var1);
      }
   }

   private HttpContent nextChunk() throws ErrorDataEncoderException {
      if (this.isLastChunk) {
         this.isLastChunkSent = true;
         return LastHttpContent.EMPTY_LAST_CONTENT;
      } else {
         int var2 = this.calculateRemainingSize();
         if (var2 <= 0) {
            return new DefaultHttpContent(this.fillByteBuf());
         } else {
            int var1 = var2;
            HttpContent var3;
            if (this.currentData != null) {
               if (this.isMultipart) {
                  var3 = this.encodeNextChunkMultipart(var2);
               } else {
                  var3 = this.encodeNextChunkUrlEncoded(var2);
               }

               if (var3 != null) {
                  return var3;
               }

               var1 = this.calculateRemainingSize();
            }

            if (!this.iterator.hasNext()) {
               return this.lastChunk();
            } else {
               while(var1 > 0 && this.iterator.hasNext()) {
                  this.currentData = (InterfaceHttpData)this.iterator.next();
                  if (this.isMultipart) {
                     var3 = this.encodeNextChunkMultipart(var1);
                  } else {
                     var3 = this.encodeNextChunkUrlEncoded(var1);
                  }

                  if (var3 != null) {
                     return var3;
                  }

                  var1 = this.calculateRemainingSize();
               }

               return this.lastChunk();
            }
         }
      }
   }

   public void addBodyAttribute(String var1, String var2) throws ErrorDataEncoderException {
      if (var2 == null) {
         var2 = "";
      }

      this.addBodyHttpData(this.factory.createAttribute(this.request, (String)ObjectUtil.checkNotNull(var1, "name"), var2));
   }

   public void addBodyFileUpload(String var1, File var2, String var3, boolean var4) throws ErrorDataEncoderException {
      this.addBodyFileUpload(var1, var2.getName(), var2, var3, var4);
   }

   public void addBodyFileUpload(String var1, String var2, File var3, String var4, boolean var5) throws ErrorDataEncoderException {
      ObjectUtil.checkNotNull(var1, "name");
      ObjectUtil.checkNotNull(var3, "file");
      String var6 = var2;
      if (var2 == null) {
         var6 = "";
      }

      Object var7 = null;
      var2 = var4;
      if (var4 == null) {
         if (var5) {
            var2 = "text/plain";
         } else {
            var2 = "application/octet-stream";
         }
      }

      var4 = (String)var7;
      if (!var5) {
         var4 = HttpPostBodyUtil.TransferEncodingMechanism.BINARY.value();
      }

      FileUpload var9 = this.factory.createFileUpload(this.request, var1, var6, var2, var4, (Charset)null, var3.length());

      try {
         var9.setContent(var3);
      } catch (IOException var8) {
         throw new ErrorDataEncoderException(var8);
      }

      this.addBodyHttpData(var9);
   }

   public void addBodyFileUploads(String var1, File[] var2, String[] var3, boolean[] var4) throws ErrorDataEncoderException {
      if (var2.length != var3.length && var2.length != var4.length) {
         throw new IllegalArgumentException("Different array length");
      } else {
         for(int var5 = 0; var5 < var2.length; ++var5) {
            this.addBodyFileUpload(var1, var2[var5], var3[var5], var4[var5]);
         }

      }
   }

   public void addBodyHttpData(InterfaceHttpData var1) throws ErrorDataEncoderException {
      if (!this.headerFinalized) {
         this.bodyListDatas.add(ObjectUtil.checkNotNull(var1, "data"));
         if (!this.isMultipart) {
            String var8;
            Attribute var9;
            String var15;
            if (var1 instanceof Attribute) {
               Attribute var14 = (Attribute)var1;

               try {
                  var8 = this.encodeAttribute(var14.getName(), this.charset);
                  var15 = this.encodeAttribute(var14.getValue(), this.charset);
                  var9 = this.factory.createAttribute(this.request, var8, var15);
                  this.multipartHttpDatas.add(var9);
                  this.globalBodySize += (long)(var9.getName().length() + 1) + var9.length() + 1L;
               } catch (IOException var7) {
                  throw new ErrorDataEncoderException(var7);
               }
            } else if (var1 instanceof FileUpload) {
               FileUpload var16 = (FileUpload)var1;
               var8 = this.encodeAttribute(var16.getName(), this.charset);
               var15 = this.encodeAttribute(var16.getFilename(), this.charset);
               var9 = this.factory.createAttribute(this.request, var8, var15);
               this.multipartHttpDatas.add(var9);
               this.globalBodySize += (long)(var9.getName().length() + 1) + var9.length() + 1L;
            }

         } else {
            StringBuilder var5;
            InternalAttribute var10;
            if (var1 instanceof Attribute) {
               if (this.duringMixedMode) {
                  InternalAttribute var4 = new InternalAttribute(this.charset);
                  StringBuilder var3 = new StringBuilder();
                  var3.append("\r\n--");
                  var3.append(this.multipartMixedBoundary);
                  var3.append("--");
                  var4.addValue(var3.toString());
                  this.multipartHttpDatas.add(var4);
                  this.multipartMixedBoundary = null;
                  this.currentFileUpload = null;
                  this.duringMixedMode = false;
               }

               var10 = new InternalAttribute(this.charset);
               if (!this.multipartHttpDatas.isEmpty()) {
                  var10.addValue("\r\n");
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("--");
               var11.append(this.multipartDataBoundary);
               var11.append("\r\n");
               var10.addValue(var11.toString());
               Attribute var12 = (Attribute)var1;
               var5 = new StringBuilder();
               var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
               var5.append(": ");
               var5.append(HttpHeaderValues.FORM_DATA);
               var5.append("; ");
               var5.append(HttpHeaderValues.NAME);
               var5.append("=\"");
               var5.append(var12.getName());
               var5.append("\"\r\n");
               var10.addValue(var5.toString());
               var5 = new StringBuilder();
               var5.append(HttpHeaderNames.CONTENT_LENGTH);
               var5.append(": ");
               var5.append(var12.length());
               var5.append("\r\n");
               var10.addValue(var5.toString());
               Charset var6 = var12.getCharset();
               if (var6 != null) {
                  var5 = new StringBuilder();
                  var5.append(HttpHeaderNames.CONTENT_TYPE);
                  var5.append(": ");
                  var5.append("text/plain");
                  var5.append("; ");
                  var5.append(HttpHeaderValues.CHARSET);
                  var5.append('=');
                  var5.append(var6.name());
                  var5.append("\r\n");
                  var10.addValue(var5.toString());
               }

               var10.addValue("\r\n");
               this.multipartHttpDatas.add(var10);
               this.multipartHttpDatas.add(var1);
               this.globalBodySize += var12.length() + (long)var10.size();
            } else if (var1 instanceof FileUpload) {
               FileUpload var13 = (FileUpload)var1;
               var10 = new InternalAttribute(this.charset);
               if (!this.multipartHttpDatas.isEmpty()) {
                  var10.addValue("\r\n");
               }

               boolean var2;
               label90: {
                  FileUpload var17;
                  if (this.duringMixedMode) {
                     var17 = this.currentFileUpload;
                     if (var17 != null && var17.getName().equals(var13.getName())) {
                        var2 = true;
                        break label90;
                     }

                     var5 = new StringBuilder();
                     var5.append("--");
                     var5.append(this.multipartMixedBoundary);
                     var5.append("--");
                     var10.addValue(var5.toString());
                     this.multipartHttpDatas.add(var10);
                     this.multipartMixedBoundary = null;
                     var10 = new InternalAttribute(this.charset);
                     var10.addValue("\r\n");
                     this.currentFileUpload = var13;
                     this.duringMixedMode = false;
                  } else {
                     if (this.encoderMode != HttpPostRequestEncoder.EncoderMode.HTML5) {
                        var17 = this.currentFileUpload;
                        if (var17 != null && var17.getName().equals(var13.getName())) {
                           this.initMixedMultipart();
                           List var19 = this.multipartHttpDatas;
                           InternalAttribute var18 = (InternalAttribute)var19.get(var19.size() - 2);
                           this.globalBodySize -= (long)var18.size();
                           var5 = new StringBuilder(this.multipartDataBoundary.length() + 139 + this.multipartMixedBoundary.length() * 2 + var13.getFilename().length() + var13.getName().length());
                           var5.append("--");
                           var5.append(this.multipartDataBoundary);
                           var5.append("\r\n");
                           var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
                           var5.append(": ");
                           var5.append(HttpHeaderValues.FORM_DATA);
                           var5.append("; ");
                           var5.append(HttpHeaderValues.NAME);
                           var5.append("=\"");
                           var5.append(var13.getName());
                           var5.append("\"\r\n");
                           var5.append(HttpHeaderNames.CONTENT_TYPE);
                           var5.append(": ");
                           var5.append(HttpHeaderValues.MULTIPART_MIXED);
                           var5.append("; ");
                           var5.append(HttpHeaderValues.BOUNDARY);
                           var5.append('=');
                           var5.append(this.multipartMixedBoundary);
                           var5.append("\r\n\r\n");
                           var5.append("--");
                           var5.append(this.multipartMixedBoundary);
                           var5.append("\r\n");
                           var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
                           var5.append(": ");
                           var5.append(HttpHeaderValues.ATTACHMENT);
                           if (!var13.getFilename().isEmpty()) {
                              var5.append("; ");
                              var5.append(HttpHeaderValues.FILENAME);
                              var5.append("=\"");
                              var5.append(var13.getFilename());
                              var5.append('"');
                           }

                           var5.append("\r\n");
                           var18.setValue(var5.toString(), 1);
                           var18.setValue("", 2);
                           this.globalBodySize += (long)var18.size();
                           var2 = true;
                           this.duringMixedMode = true;
                           break label90;
                        }
                     }

                     this.currentFileUpload = var13;
                     this.duringMixedMode = false;
                  }

                  var2 = false;
               }

               if (var2) {
                  var5 = new StringBuilder();
                  var5.append("--");
                  var5.append(this.multipartMixedBoundary);
                  var5.append("\r\n");
                  var10.addValue(var5.toString());
                  if (var13.getFilename().isEmpty()) {
                     var5 = new StringBuilder();
                     var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
                     var5.append(": ");
                     var5.append(HttpHeaderValues.ATTACHMENT);
                     var5.append("\r\n");
                     var10.addValue(var5.toString());
                  } else {
                     var5 = new StringBuilder();
                     var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
                     var5.append(": ");
                     var5.append(HttpHeaderValues.ATTACHMENT);
                     var5.append("; ");
                     var5.append(HttpHeaderValues.FILENAME);
                     var5.append("=\"");
                     var5.append(var13.getFilename());
                     var5.append("\"\r\n");
                     var10.addValue(var5.toString());
                  }
               } else {
                  var5 = new StringBuilder();
                  var5.append("--");
                  var5.append(this.multipartDataBoundary);
                  var5.append("\r\n");
                  var10.addValue(var5.toString());
                  if (var13.getFilename().isEmpty()) {
                     var5 = new StringBuilder();
                     var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
                     var5.append(": ");
                     var5.append(HttpHeaderValues.FORM_DATA);
                     var5.append("; ");
                     var5.append(HttpHeaderValues.NAME);
                     var5.append("=\"");
                     var5.append(var13.getName());
                     var5.append("\"\r\n");
                     var10.addValue(var5.toString());
                  } else {
                     var5 = new StringBuilder();
                     var5.append(HttpHeaderNames.CONTENT_DISPOSITION);
                     var5.append(": ");
                     var5.append(HttpHeaderValues.FORM_DATA);
                     var5.append("; ");
                     var5.append(HttpHeaderValues.NAME);
                     var5.append("=\"");
                     var5.append(var13.getName());
                     var5.append("\"; ");
                     var5.append(HttpHeaderValues.FILENAME);
                     var5.append("=\"");
                     var5.append(var13.getFilename());
                     var5.append("\"\r\n");
                     var10.addValue(var5.toString());
                  }
               }

               var5 = new StringBuilder();
               var5.append(HttpHeaderNames.CONTENT_LENGTH);
               var5.append(": ");
               var5.append(var13.length());
               var5.append("\r\n");
               var10.addValue(var5.toString());
               var5 = new StringBuilder();
               var5.append(HttpHeaderNames.CONTENT_TYPE);
               var5.append(": ");
               var5.append(var13.getContentType());
               var10.addValue(var5.toString());
               String var20 = var13.getContentTransferEncoding();
               if (var20 != null && var20.equals(HttpPostBodyUtil.TransferEncodingMechanism.BINARY.value())) {
                  var5 = new StringBuilder();
                  var5.append("\r\n");
                  var5.append(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
                  var5.append(": ");
                  var5.append(HttpPostBodyUtil.TransferEncodingMechanism.BINARY.value());
                  var5.append("\r\n\r\n");
                  var10.addValue(var5.toString());
               } else if (var13.getCharset() != null) {
                  var5 = new StringBuilder();
                  var5.append("; ");
                  var5.append(HttpHeaderValues.CHARSET);
                  var5.append('=');
                  var5.append(var13.getCharset().name());
                  var5.append("\r\n\r\n");
                  var10.addValue(var5.toString());
               } else {
                  var10.addValue("\r\n\r\n");
               }

               this.multipartHttpDatas.add(var10);
               this.multipartHttpDatas.add(var1);
               this.globalBodySize += var13.length() + (long)var10.size();
            }

         }
      } else {
         throw new ErrorDataEncoderException("Cannot add value once finalized");
      }
   }

   public void cleanFiles() {
      this.factory.cleanRequestHttpData(this.request);
   }

   public void close() throws Exception {
   }

   public HttpRequest finalizeRequest() throws ErrorDataEncoderException {
      if (!this.headerFinalized) {
         if (this.isMultipart) {
            InternalAttribute var3 = new InternalAttribute(this.charset);
            StringBuilder var4;
            if (this.duringMixedMode) {
               var4 = new StringBuilder();
               var4.append("\r\n--");
               var4.append(this.multipartMixedBoundary);
               var4.append("--");
               var3.addValue(var4.toString());
            }

            var4 = new StringBuilder();
            var4.append("\r\n--");
            var4.append(this.multipartDataBoundary);
            var4.append("--\r\n");
            var3.addValue(var4.toString());
            this.multipartHttpDatas.add(var3);
            this.multipartMixedBoundary = null;
            this.currentFileUpload = null;
            this.duringMixedMode = false;
            this.globalBodySize += (long)var3.size();
         }

         this.headerFinalized = true;
         HttpHeaders var8 = this.request.headers();
         List var5 = var8.getAll((CharSequence)HttpHeaderNames.CONTENT_TYPE);
         List var11 = var8.getAll((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
         Iterator var13;
         if (var5 != null) {
            var8.remove((CharSequence)HttpHeaderNames.CONTENT_TYPE);
            var13 = var5.iterator();

            while(var13.hasNext()) {
               String var7 = (String)var13.next();
               String var6 = var7.toLowerCase();
               if (!var6.startsWith(HttpHeaderValues.MULTIPART_FORM_DATA.toString()) && !var6.startsWith(HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED.toString())) {
                  var8.add((CharSequence)HttpHeaderNames.CONTENT_TYPE, (Object)var7);
               }
            }
         }

         if (this.isMultipart) {
            StringBuilder var15 = new StringBuilder();
            var15.append(HttpHeaderValues.MULTIPART_FORM_DATA);
            var15.append("; ");
            var15.append(HttpHeaderValues.BOUNDARY);
            var15.append('=');
            var15.append(this.multipartDataBoundary);
            String var17 = var15.toString();
            var8.add((CharSequence)HttpHeaderNames.CONTENT_TYPE, (Object)var17);
         } else {
            var8.add((CharSequence)HttpHeaderNames.CONTENT_TYPE, (Object)HttpHeaderValues.APPLICATION_X_WWW_FORM_URLENCODED);
         }

         long var1 = this.globalBodySize;
         if (this.isMultipart) {
            this.iterator = this.multipartHttpDatas.listIterator();
         } else {
            --var1;
            this.iterator = this.multipartHttpDatas.listIterator();
         }

         var8.set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (Object)String.valueOf(var1));
         if (var1 <= 8096L && !this.isMultipart) {
            HttpContent var14 = this.nextChunk();
            HttpRequest var9 = this.request;
            if (var9 instanceof FullHttpRequest) {
               FullHttpRequest var10 = (FullHttpRequest)var9;
               ByteBuf var16 = var14.content();
               if (var10.content() != var16) {
                  var10.content().clear().writeBytes(var16);
                  var16.release();
               }

               return var10;
            } else {
               return new WrappedFullHttpRequest(var9, var14);
            }
         } else {
            this.isChunked = true;
            if (var11 != null) {
               var8.remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
               var13 = var11.iterator();

               while(var13.hasNext()) {
                  CharSequence var12 = (CharSequence)var13.next();
                  if (!HttpHeaderValues.CHUNKED.contentEqualsIgnoreCase(var12)) {
                     var8.add((CharSequence)HttpHeaderNames.TRANSFER_ENCODING, (Object)var12);
                  }
               }
            }

            HttpUtil.setTransferEncodingChunked(this.request, true);
            return new WrappedHttpRequest(this.request);
         }
      } else {
         throw new ErrorDataEncoderException("Header already encoded");
      }
   }

   public List<InterfaceHttpData> getBodyListAttributes() {
      return this.bodyListDatas;
   }

   public boolean isChunked() {
      return this.isChunked;
   }

   public boolean isEndOfInput() throws Exception {
      return this.isLastChunkSent;
   }

   public boolean isMultipart() {
      return this.isMultipart;
   }

   public long length() {
      long var1;
      if (this.isMultipart) {
         var1 = this.globalBodySize;
      } else {
         var1 = this.globalBodySize - 1L;
      }

      return var1;
   }

   public long progress() {
      return this.globalProgress;
   }

   public HttpContent readChunk(ByteBufAllocator var1) throws Exception {
      if (this.isLastChunkSent) {
         return null;
      } else {
         HttpContent var2 = this.nextChunk();
         this.globalProgress += (long)var2.content().readableBytes();
         return var2;
      }
   }

   @Deprecated
   public HttpContent readChunk(ChannelHandlerContext var1) throws Exception {
      return this.readChunk(var1.alloc());
   }

   public void setBodyHttpDatas(List<InterfaceHttpData> var1) throws ErrorDataEncoderException {
      Objects.requireNonNull(var1, "datas");
      this.globalBodySize = 0L;
      this.bodyListDatas.clear();
      this.currentFileUpload = null;
      this.duringMixedMode = false;
      this.multipartHttpDatas.clear();
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         this.addBodyHttpData((InterfaceHttpData)var2.next());
      }

   }

   public static enum EncoderMode {
      private static final EncoderMode[] $VALUES;
      HTML5,
      RFC1738,
      RFC3986;

      static {
         EncoderMode var1 = new EncoderMode("RFC1738", 0);
         RFC1738 = var1;
         EncoderMode var2 = new EncoderMode("RFC3986", 1);
         RFC3986 = var2;
         EncoderMode var0 = new EncoderMode("HTML5", 2);
         HTML5 = var0;
         $VALUES = new EncoderMode[]{var1, var2, var0};
      }
   }

   public static class ErrorDataEncoderException extends Exception {
      private static final long serialVersionUID = 5020247425493164465L;

      public ErrorDataEncoderException() {
      }

      public ErrorDataEncoderException(String var1) {
         super(var1);
      }

      public ErrorDataEncoderException(String var1, Throwable var2) {
         super(var1, var2);
      }

      public ErrorDataEncoderException(Throwable var1) {
         super(var1);
      }
   }

   private static final class WrappedFullHttpRequest extends WrappedHttpRequest implements FullHttpRequest {
      private final HttpContent content;

      private WrappedFullHttpRequest(HttpRequest var1, HttpContent var2) {
         super(var1);
         this.content = var2;
      }

      // $FF: synthetic method
      WrappedFullHttpRequest(HttpRequest var1, HttpContent var2, Object var3) {
         this(var1, var2);
      }

      public ByteBuf content() {
         return this.content.content();
      }

      public FullHttpRequest copy() {
         return this.replace(this.content().copy());
      }

      public FullHttpRequest duplicate() {
         return this.replace(this.content().duplicate());
      }

      public int refCnt() {
         return this.content.refCnt();
      }

      public boolean release() {
         return this.content.release();
      }

      public boolean release(int var1) {
         return this.content.release(var1);
      }

      public FullHttpRequest replace(ByteBuf var1) {
         DefaultFullHttpRequest var2 = new DefaultFullHttpRequest(this.protocolVersion(), this.method(), this.uri(), var1);
         var2.headers().set(this.headers());
         var2.trailingHeaders().set(this.trailingHeaders());
         return var2;
      }

      public FullHttpRequest retain() {
         this.content.retain();
         return this;
      }

      public FullHttpRequest retain(int var1) {
         this.content.retain(var1);
         return this;
      }

      public FullHttpRequest retainedDuplicate() {
         return this.replace(this.content().retainedDuplicate());
      }

      public FullHttpRequest setMethod(HttpMethod var1) {
         super.setMethod(var1);
         return this;
      }

      public FullHttpRequest setProtocolVersion(HttpVersion var1) {
         super.setProtocolVersion(var1);
         return this;
      }

      public FullHttpRequest setUri(String var1) {
         super.setUri(var1);
         return this;
      }

      public FullHttpRequest touch() {
         this.content.touch();
         return this;
      }

      public FullHttpRequest touch(Object var1) {
         this.content.touch(var1);
         return this;
      }

      public HttpHeaders trailingHeaders() {
         HttpContent var1 = this.content;
         return (HttpHeaders)(var1 instanceof LastHttpContent ? ((LastHttpContent)var1).trailingHeaders() : EmptyHttpHeaders.INSTANCE);
      }
   }

   private static class WrappedHttpRequest implements HttpRequest {
      private final HttpRequest request;

      WrappedHttpRequest(HttpRequest var1) {
         this.request = var1;
      }

      public DecoderResult decoderResult() {
         return this.request.decoderResult();
      }

      @Deprecated
      public DecoderResult getDecoderResult() {
         return this.request.getDecoderResult();
      }

      public HttpMethod getMethod() {
         return this.request.method();
      }

      public HttpVersion getProtocolVersion() {
         return this.request.protocolVersion();
      }

      public String getUri() {
         return this.request.uri();
      }

      public HttpHeaders headers() {
         return this.request.headers();
      }

      public HttpMethod method() {
         return this.request.method();
      }

      public HttpVersion protocolVersion() {
         return this.request.protocolVersion();
      }

      public void setDecoderResult(DecoderResult var1) {
         this.request.setDecoderResult(var1);
      }

      public HttpRequest setMethod(HttpMethod var1) {
         this.request.setMethod(var1);
         return this;
      }

      public HttpRequest setProtocolVersion(HttpVersion var1) {
         this.request.setProtocolVersion(var1);
         return this;
      }

      public HttpRequest setUri(String var1) {
         this.request.setUri(var1);
         return this;
      }

      public String uri() {
         return this.request.uri();
      }
   }
}
