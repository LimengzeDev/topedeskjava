package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.handler.codec.http.QueryStringDecoder;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class HttpPostMultipartRequestDecoder implements InterfaceHttpPostRequestDecoder {
   private static final String FILENAME_ENCODED;
   private final List<InterfaceHttpData> bodyListHttpData;
   private int bodyListHttpDataRank;
   private final Map<String, List<InterfaceHttpData>> bodyMapHttpData;
   private Charset charset;
   private Attribute currentAttribute;
   private Map<CharSequence, Attribute> currentFieldAttributes;
   private FileUpload currentFileUpload;
   private HttpPostRequestDecoder.MultiPartStatus currentStatus;
   private boolean destroyed;
   private int discardThreshold;
   private final HttpDataFactory factory;
   private boolean isLastChunk;
   private String multipartDataBoundary;
   private String multipartMixedBoundary;
   private final HttpRequest request;
   private ByteBuf undecodedChunk;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(HttpHeaderValues.FILENAME.toString());
      var0.append('*');
      FILENAME_ENCODED = var0.toString();
   }

   public HttpPostMultipartRequestDecoder(HttpRequest var1) {
      this(new DefaultHttpDataFactory(16384L), var1, HttpConstants.DEFAULT_CHARSET);
   }

   public HttpPostMultipartRequestDecoder(HttpDataFactory var1, HttpRequest var2) {
      this(var1, var2, HttpConstants.DEFAULT_CHARSET);
   }

   public HttpPostMultipartRequestDecoder(HttpDataFactory var1, HttpRequest var2, Charset var3) {
      this.bodyListHttpData = new ArrayList();
      this.bodyMapHttpData = new TreeMap(CaseIgnoringComparator.INSTANCE);
      this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.NOTSTARTED;
      this.discardThreshold = 10485760;
      HttpRequest var4 = (HttpRequest)ObjectUtil.checkNotNull(var2, "request");
      this.request = var4;
      this.charset = (Charset)ObjectUtil.checkNotNull(var3, "charset");
      this.factory = (HttpDataFactory)ObjectUtil.checkNotNull(var1, "factory");
      this.setMultipart(var4.headers().get((CharSequence)HttpHeaderNames.CONTENT_TYPE));
      if (var2 instanceof HttpContent) {
         this.offer((HttpContent)var2);
      } else {
         this.undecodedChunk = Unpooled.buffer();
         this.parseBody();
      }

   }

   private void checkDestroyed() {
      if (this.destroyed) {
         StringBuilder var1 = new StringBuilder();
         var1.append("HttpPostMultipartRequestDecoder");
         var1.append(" was destroyed already");
         throw new IllegalStateException(var1.toString());
      }
   }

   private void cleanMixedAttributes() {
      this.currentFieldAttributes.remove(HttpHeaderValues.CHARSET);
      this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_LENGTH);
      this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
      this.currentFieldAttributes.remove(HttpHeaderNames.CONTENT_TYPE);
      this.currentFieldAttributes.remove(HttpHeaderValues.FILENAME);
   }

   private static String cleanString(String var0) {
      int var3 = var0.length();
      StringBuilder var4 = new StringBuilder(var3);

      for(int var2 = 0; var2 < var3; ++var2) {
         char var1 = var0.charAt(var2);
         if (var1 != '\t') {
            if (var1 == '"') {
               continue;
            }

            if (var1 != ',' && var1 != '=' && var1 != ':' && var1 != ';') {
               var4.append(var1);
               continue;
            }
         }

         var4.append(' ');
      }

      return var4.toString().trim();
   }

   private InterfaceHttpData decodeMultipart(HttpPostRequestDecoder.MultiPartStatus var1) {
      switch (null.$SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[var1.ordinal()]) {
         case 1:
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("Should not be called with the current getStatus");
         case 2:
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("Should not be called with the current getStatus");
         case 3:
            return this.findMultipartDelimiter(this.multipartDataBoundary, HttpPostRequestDecoder.MultiPartStatus.DISPOSITION, HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE);
         case 4:
            return this.findMultipartDisposition();
         case 5:
            Attribute var16 = (Attribute)this.currentFieldAttributes.get(HttpHeaderValues.CHARSET);
            Charset var17;
            if (var16 != null) {
               try {
                  var17 = Charset.forName(var16.getValue());
               } catch (IOException var6) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var6);
               } catch (UnsupportedCharsetException var7) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var7);
               }
            } else {
               var17 = null;
            }

            Attribute var4 = (Attribute)this.currentFieldAttributes.get(HttpHeaderValues.NAME);
            if (this.currentAttribute == null) {
               long var2;
               label80: {
                  Attribute var5 = (Attribute)this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_LENGTH);
                  if (var5 != null) {
                     try {
                        var2 = Long.parseLong(var5.getValue());
                        break label80;
                     } catch (IOException var14) {
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var14);
                     } catch (NumberFormatException var15) {
                     }
                  }

                  var2 = 0L;
               }

               label74: {
                  NullPointerException var22;
                  label73: {
                     IllegalArgumentException var21;
                     label72: {
                        IOException var10000;
                        boolean var10001;
                        if (var2 > 0L) {
                           try {
                              this.currentAttribute = this.factory.createAttribute(this.request, cleanString(var4.getValue()), var2);
                              break label74;
                           } catch (NullPointerException var8) {
                              var22 = var8;
                              var10001 = false;
                              break label73;
                           } catch (IllegalArgumentException var9) {
                              var21 = var9;
                              var10001 = false;
                              break label72;
                           } catch (IOException var10) {
                              var10000 = var10;
                              var10001 = false;
                           }
                        } else {
                           try {
                              this.currentAttribute = this.factory.createAttribute(this.request, cleanString(var4.getValue()));
                              break label74;
                           } catch (NullPointerException var11) {
                              var22 = var11;
                              var10001 = false;
                              break label73;
                           } catch (IllegalArgumentException var12) {
                              var21 = var12;
                              var10001 = false;
                              break label72;
                           } catch (IOException var13) {
                              var10000 = var13;
                              var10001 = false;
                           }
                        }

                        IOException var18 = var10000;
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var18);
                     }

                     IllegalArgumentException var19 = var21;
                     throw new HttpPostRequestDecoder.ErrorDataDecoderException(var19);
                  }

                  NullPointerException var20 = var22;
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var20);
               }

               if (var17 != null) {
                  this.currentAttribute.setCharset(var17);
               }
            }

            if (!loadDataMultipart(this.undecodedChunk, this.multipartDataBoundary, this.currentAttribute)) {
               return null;
            }

            var16 = this.currentAttribute;
            this.currentAttribute = null;
            this.currentFieldAttributes = null;
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER;
            return var16;
         case 6:
            return this.getFileUpload(this.multipartDataBoundary);
         case 7:
            return this.findMultipartDelimiter(this.multipartMixedBoundary, HttpPostRequestDecoder.MultiPartStatus.MIXEDDISPOSITION, HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER);
         case 8:
            return this.findMultipartDisposition();
         case 9:
            return this.getFileUpload(this.multipartMixedBoundary);
         case 10:
         case 11:
            return null;
         default:
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("Shouldn't reach here.");
      }
   }

   private InterfaceHttpData findMultipartDelimiter(String var1, HttpPostRequestDecoder.MultiPartStatus var2, HttpPostRequestDecoder.MultiPartStatus var3) {
      int var4 = this.undecodedChunk.readerIndex();

      try {
         skipControlCharacters(this.undecodedChunk);
      } catch (HttpPostRequestDecoder.NotEnoughDataDecoderException var7) {
         this.undecodedChunk.readerIndex(var4);
         return null;
      }

      this.skipOneLine();

      String var5;
      try {
         var5 = readDelimiter(this.undecodedChunk, var1);
      } catch (HttpPostRequestDecoder.NotEnoughDataDecoderException var6) {
         this.undecodedChunk.readerIndex(var4);
         return null;
      }

      if (var5.equals(var1)) {
         this.currentStatus = var2;
         return this.decodeMultipart(var2);
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append(var1);
         var8.append("--");
         if (var5.equals(var8.toString())) {
            this.currentStatus = var3;
            if (var3 == HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER) {
               this.currentFieldAttributes = null;
               return this.decodeMultipart(HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER);
            } else {
               return null;
            }
         } else {
            this.undecodedChunk.readerIndex(var4);
            throw new HttpPostRequestDecoder.ErrorDataDecoderException("No Multipart delimiter found");
         }
      }
   }

   private InterfaceHttpData findMultipartDisposition() {
      int var2 = this.undecodedChunk.readerIndex();
      if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.DISPOSITION) {
         this.currentFieldAttributes = new TreeMap(CaseIgnoringComparator.INSTANCE);
      }

      Attribute var20;
      while(!this.skipOneLine()) {
         String var6;
         try {
            skipControlCharacters(this.undecodedChunk);
            var6 = readLine(this.undecodedChunk, this.charset);
         } catch (HttpPostRequestDecoder.NotEnoughDataDecoderException var18) {
            this.undecodedChunk.readerIndex(var2);
            return null;
         }

         String[] var5 = splitMultipartHeader(var6);
         AsciiString var7 = HttpHeaderNames.CONTENT_DISPOSITION;
         boolean var3 = false;
         boolean var4 = var7.contentEqualsIgnoreCase(var5[0]);
         int var1 = 1;
         Attribute var22;
         if (!var4) {
            if (HttpHeaderNames.CONTENT_TRANSFER_ENCODING.contentEqualsIgnoreCase(var5[0])) {
               try {
                  var20 = this.factory.createAttribute(this.request, HttpHeaderNames.CONTENT_TRANSFER_ENCODING.toString(), cleanString(var5[1]));
               } catch (NullPointerException var14) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var14);
               } catch (IllegalArgumentException var15) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var15);
               }

               this.currentFieldAttributes.put(HttpHeaderNames.CONTENT_TRANSFER_ENCODING, var20);
            } else if (HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(var5[0])) {
               try {
                  var20 = this.factory.createAttribute(this.request, HttpHeaderNames.CONTENT_LENGTH.toString(), cleanString(var5[1]));
               } catch (NullPointerException var12) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var12);
               } catch (IllegalArgumentException var13) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var13);
               }

               this.currentFieldAttributes.put(HttpHeaderNames.CONTENT_LENGTH, var20);
            } else {
               StringBuilder var19;
               if (!HttpHeaderNames.CONTENT_TYPE.contentEqualsIgnoreCase(var5[0])) {
                  var19 = new StringBuilder();
                  var19.append("Unknown Params: ");
                  var19.append(var6);
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var19.toString());
               }

               if (HttpHeaderValues.MULTIPART_MIXED.contentEqualsIgnoreCase(var5[1])) {
                  if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.DISPOSITION) {
                     var6 = StringUtil.substringAfter(var5[2], '=');
                     var19 = new StringBuilder();
                     var19.append("--");
                     var19.append(var6);
                     this.multipartMixedBoundary = var19.toString();
                     this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.MIXEDDELIMITER;
                     return this.decodeMultipart(HttpPostRequestDecoder.MultiPartStatus.MIXEDDELIMITER);
                  }

                  throw new HttpPostRequestDecoder.ErrorDataDecoderException("Mixed Multipart found in a previous Mixed Multipart");
               }

               for(; var1 < var5.length; ++var1) {
                  var6 = HttpHeaderValues.CHARSET.toString();
                  if (var5[var1].regionMatches(true, 0, var6, 0, var6.length())) {
                     String var23 = StringUtil.substringAfter(var5[var1], '=');

                     try {
                        var22 = this.factory.createAttribute(this.request, var6, cleanString(var23));
                     } catch (NullPointerException var10) {
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var10);
                     } catch (IllegalArgumentException var11) {
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var11);
                     }

                     this.currentFieldAttributes.put(HttpHeaderValues.CHARSET, var22);
                  } else {
                     try {
                        var22 = this.factory.createAttribute(this.request, cleanString(var5[0]), var5[var1]);
                     } catch (NullPointerException var8) {
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var8);
                     } catch (IllegalArgumentException var9) {
                        throw new HttpPostRequestDecoder.ErrorDataDecoderException(var9);
                     }

                     this.currentFieldAttributes.put(var22.getName(), var22);
                  }
               }
            }
         } else {
            if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.DISPOSITION) {
               var3 = HttpHeaderValues.FORM_DATA.contentEqualsIgnoreCase(var5[1]);
            } else if (HttpHeaderValues.ATTACHMENT.contentEqualsIgnoreCase(var5[1]) || HttpHeaderValues.FILE.contentEqualsIgnoreCase(var5[1])) {
               var3 = true;
            }

            if (var3) {
               for(var1 = 2; var1 < var5.length; ++var1) {
                  String[] var21 = var5[var1].split("=", 2);

                  try {
                     var22 = this.getContentDispositionAttribute(var21);
                  } catch (NullPointerException var16) {
                     throw new HttpPostRequestDecoder.ErrorDataDecoderException(var16);
                  } catch (IllegalArgumentException var17) {
                     throw new HttpPostRequestDecoder.ErrorDataDecoderException(var17);
                  }

                  this.currentFieldAttributes.put(var22.getName(), var22);
               }
            }
         }
      }

      var20 = (Attribute)this.currentFieldAttributes.get(HttpHeaderValues.FILENAME);
      if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.DISPOSITION) {
         if (var20 != null) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.FILEUPLOAD;
            return this.decodeMultipart(HttpPostRequestDecoder.MultiPartStatus.FILEUPLOAD);
         } else {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.FIELD;
            return this.decodeMultipart(HttpPostRequestDecoder.MultiPartStatus.FIELD);
         }
      } else if (var20 != null) {
         this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.MIXEDFILEUPLOAD;
         return this.decodeMultipart(HttpPostRequestDecoder.MultiPartStatus.MIXEDFILEUPLOAD);
      } else {
         throw new HttpPostRequestDecoder.ErrorDataDecoderException("Filename not found");
      }
   }

   private Attribute getContentDispositionAttribute(String... var1) {
      String var4 = cleanString(var1[0]);
      String var5 = var1[1];
      String var3;
      String var8;
      if (HttpHeaderValues.FILENAME.contentEquals(var4)) {
         int var2 = var5.length() - 1;
         var3 = var4;
         var8 = var5;
         if (var2 > 0) {
            var3 = var4;
            var8 = var5;
            if (var5.charAt(0) == '"') {
               var3 = var4;
               var8 = var5;
               if (var5.charAt(var2) == '"') {
                  var8 = var5.substring(1, var2);
                  var3 = var4;
               }
            }
         }
      } else if (FILENAME_ENCODED.equals(var4)) {
         try {
            var3 = HttpHeaderValues.FILENAME.toString();
            var1 = var5.split("'", 3);
            var8 = QueryStringDecoder.decodeComponent(var1[2], Charset.forName(var1[0]));
         } catch (ArrayIndexOutOfBoundsException var6) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var6);
         } catch (UnsupportedCharsetException var7) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var7);
         }
      } else {
         var8 = cleanString(var5);
         var3 = var4;
      }

      return this.factory.createAttribute(this.request, var3, var8);
   }

   private static boolean loadDataMultipart(ByteBuf var0, String var1, HttpData var2) {
      if (!var0.hasArray()) {
         return loadDataMultipartStandard(var0, var1, var2);
      } else {
         HttpPostBodyUtil.SeekAheadOptimize var13 = new HttpPostBodyUtil.SeekAheadOptimize(var0);
         int var9 = var0.readerIndex();
         int var10 = var1.length();
         int var4 = var13.pos;
         boolean var12 = false;
         byte var5 = 10;
         int var3 = 0;

         boolean var11;
         while(true) {
            int var6 = var13.pos;
            int var8 = var13.limit;
            byte var7 = 1;
            var11 = var12;
            if (var6 >= var8) {
               break;
            }

            byte[] var14 = var13.bytes;
            var6 = var13.pos++;
            byte var18 = var14[var6];
            if (var5 == 10 && var18 == var1.codePointAt(var3)) {
               var6 = var3 + 1;
               var3 = var6;
               if (var10 == var6) {
                  var11 = true;
                  break;
               }
            } else {
               var8 = var13.pos;
               var4 = var8;
               if (var18 == 10) {
                  byte var17 = var7;
                  if (var5 == 13) {
                     var17 = 2;
                  }

                  var4 = var8 - var17;
                  var3 = 0;
               }

               var5 = var18;
            }
         }

         var3 = var4;
         if (var5 == 13) {
            var3 = var4 - 1;
         }

         var3 = var13.getReadPosition(var3);
         ByteBuf var16 = var0.copy(var9, var3 - var9);

         try {
            var2.addContent(var16, var11);
         } catch (IOException var15) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var15);
         }

         var0.readerIndex(var3);
         return var11;
      }
   }

   private static boolean loadDataMultipartStandard(ByteBuf var0, String var1, HttpData var2) {
      int var6 = var0.readerIndex();
      int var10 = var1.length();
      boolean var12 = false;
      int var4 = var6;
      byte var5 = 10;
      int var3 = 0;

      boolean var11;
      while(true) {
         boolean var13 = var0.isReadable();
         byte var9 = 1;
         var11 = var12;
         if (!var13) {
            break;
         }

         int var7 = var0.readByte();
         if (var5 == 10 && var7 == var1.codePointAt(var3)) {
            var7 = var3 + 1;
            var3 = var7;
            if (var10 == var7) {
               var11 = true;
               break;
            }
         } else {
            int var8 = var0.readerIndex();
            var4 = var8;
            if (var7 == 10) {
               byte var16 = var9;
               if (var5 == 13) {
                  var16 = 2;
               }

               var4 = var8 - var16;
               var3 = 0;
            }

            var5 = (byte)var7;
         }
      }

      var3 = var4;
      if (var5 == 13) {
         var3 = var4 - 1;
      }

      ByteBuf var15 = var0.copy(var6, var3 - var6);

      try {
         var2.addContent(var15, var11);
      } catch (IOException var14) {
         throw new HttpPostRequestDecoder.ErrorDataDecoderException(var14);
      }

      var0.readerIndex(var3);
      return var11;
   }

   private void parseBody() {
      if (this.currentStatus != HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE && this.currentStatus != HttpPostRequestDecoder.MultiPartStatus.EPILOGUE) {
         this.parseBodyMultipart();
      } else {
         if (this.isLastChunk) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.EPILOGUE;
         }

      }
   }

   private void parseBodyMultipart() {
      ByteBuf var1 = this.undecodedChunk;
      if (var1 != null && var1.readableBytes() != 0) {
         for(InterfaceHttpData var2 = this.decodeMultipart(this.currentStatus); var2 != null; var2 = this.decodeMultipart(this.currentStatus)) {
            this.addHttpData(var2);
            if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.PREEPILOGUE || this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.EPILOGUE) {
               break;
            }
         }
      }

   }

   private static String readDelimiter(ByteBuf var0, String var1) {
      if (!var0.hasArray()) {
         return readDelimiterStandard(var0, var1);
      } else {
         HttpPostBodyUtil.SeekAheadOptimize var7 = new HttpPostBodyUtil.SeekAheadOptimize(var0);
         int var3 = var0.readerIndex();
         int var4 = var1.length();

         IndexOutOfBoundsException var10000;
         label190: {
            StringBuilder var6;
            boolean var10001;
            try {
               var6 = new StringBuilder(64);
            } catch (IndexOutOfBoundsException var25) {
               var10000 = var25;
               var10001 = false;
               break label190;
            }

            int var2 = 0;

            HttpPostRequestDecoder.NotEnoughDataDecoderException var30;
            while(true) {
               try {
                  if (var7.pos >= var7.limit) {
                     break;
                  }
               } catch (IndexOutOfBoundsException var29) {
                  var10000 = var29;
                  var10001 = false;
                  break label190;
               }

               if (var2 >= var4) {
                  break;
               }

               int var5;
               byte[] var8;
               try {
                  var8 = var7.bytes;
                  var5 = var7.pos++;
               } catch (IndexOutOfBoundsException var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label190;
               }

               byte var34 = var8[var5];

               label174: {
                  try {
                     if (var34 == var1.charAt(var2)) {
                        break label174;
                     }
                  } catch (IndexOutOfBoundsException var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label190;
                  }

                  try {
                     var0.readerIndex(var3);
                     var30 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                     throw var30;
                  } catch (IndexOutOfBoundsException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break label190;
                  }
               }

               ++var2;

               try {
                  var6.append((char)var34);
               } catch (IndexOutOfBoundsException var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label190;
               }
            }

            label192: {
               byte[] var31;
               try {
                  if (var7.pos >= var7.limit) {
                     break label192;
                  }

                  var31 = var7.bytes;
                  var2 = var7.pos++;
               } catch (IndexOutOfBoundsException var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label190;
               }

               byte var32 = var31[var2];
               if (var32 == 13) {
                  label108: {
                     try {
                        if (var7.pos < var7.limit) {
                           var31 = var7.bytes;
                           var2 = var7.pos++;
                           break label108;
                        }
                     } catch (IndexOutOfBoundsException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label190;
                     }

                     try {
                        var0.readerIndex(var3);
                        var30 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                        throw var30;
                     } catch (IndexOutOfBoundsException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label190;
                     }
                  }

                  if (var31[var2] == 10) {
                     try {
                        var7.setReadPosition(0);
                        return var6.toString();
                     } catch (IndexOutOfBoundsException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label190;
                     }
                  } else {
                     try {
                        var0.readerIndex(var3);
                        var30 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                        throw var30;
                     } catch (IndexOutOfBoundsException var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label190;
                     }
                  }
               }

               if (var32 == 10) {
                  try {
                     var7.setReadPosition(0);
                     return var6.toString();
                  } catch (IndexOutOfBoundsException var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label190;
                  }
               }

               if (var32 == 45) {
                  label158: {
                     try {
                        var6.append('-');
                        if (var7.pos >= var7.limit) {
                           break label158;
                        }

                        var31 = var7.bytes;
                        var2 = var7.pos++;
                     } catch (IndexOutOfBoundsException var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label190;
                     }

                     if (var31[var2] == 45) {
                        label141: {
                           try {
                              var6.append('-');
                              if (var7.pos < var7.limit) {
                                 var31 = var7.bytes;
                                 var2 = var7.pos++;
                                 break label141;
                              }
                           } catch (IndexOutOfBoundsException var22) {
                              var10000 = var22;
                              var10001 = false;
                              break label190;
                           }

                           try {
                              var7.setReadPosition(0);
                              var1 = var6.toString();
                              return var1;
                           } catch (IndexOutOfBoundsException var21) {
                              var10000 = var21;
                              var10001 = false;
                              break label190;
                           }
                        }

                        var32 = var31[var2];
                        if (var32 == 13) {
                           label125: {
                              try {
                                 if (var7.pos < var7.limit) {
                                    var31 = var7.bytes;
                                    var2 = var7.pos++;
                                    break label125;
                                 }
                              } catch (IndexOutOfBoundsException var18) {
                                 var10000 = var18;
                                 var10001 = false;
                                 break label190;
                              }

                              try {
                                 var0.readerIndex(var3);
                                 var30 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                                 throw var30;
                              } catch (IndexOutOfBoundsException var17) {
                                 var10000 = var17;
                                 var10001 = false;
                                 break label190;
                              }
                           }

                           if (var31[var2] == 10) {
                              try {
                                 var7.setReadPosition(0);
                                 return var6.toString();
                              } catch (IndexOutOfBoundsException var15) {
                                 var10000 = var15;
                                 var10001 = false;
                                 break label190;
                              }
                           } else {
                              try {
                                 var0.readerIndex(var3);
                                 var30 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                                 throw var30;
                              } catch (IndexOutOfBoundsException var16) {
                                 var10000 = var16;
                                 var10001 = false;
                                 break label190;
                              }
                           }
                        } else if (var32 == 10) {
                           try {
                              var7.setReadPosition(0);
                              return var6.toString();
                           } catch (IndexOutOfBoundsException var19) {
                              var10000 = var19;
                              var10001 = false;
                              break label190;
                           }
                        } else {
                           try {
                              var7.setReadPosition(1);
                              return var6.toString();
                           } catch (IndexOutOfBoundsException var20) {
                              var10000 = var20;
                              var10001 = false;
                              break label190;
                           }
                        }
                     }
                  }
               }
            }

            var0.readerIndex(var3);
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
         }

         IndexOutOfBoundsException var33 = var10000;
         var0.readerIndex(var3);
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException(var33);
      }
   }

   private static String readDelimiterStandard(ByteBuf var0, String var1) {
      int var3 = var0.readerIndex();

      label145: {
         IndexOutOfBoundsException var10000;
         label149: {
            StringBuilder var6;
            boolean var10001;
            try {
               var6 = new StringBuilder(64);
            } catch (IndexOutOfBoundsException var17) {
               var10000 = var17;
               var10001 = false;
               break label149;
            }

            int var2 = 0;

            int var4;
            try {
               var4 = var1.length();
            } catch (IndexOutOfBoundsException var16) {
               var10000 = var16;
               var10001 = false;
               break label149;
            }

            HttpPostRequestDecoder.NotEnoughDataDecoderException var23;
            while(true) {
               try {
                  if (!var0.isReadable()) {
                     break;
                  }
               } catch (IndexOutOfBoundsException var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label149;
               }

               if (var2 >= var4) {
                  break;
               }

               byte var5;
               label135: {
                  try {
                     var5 = var0.readByte();
                     if (var5 == var1.charAt(var2)) {
                        break label135;
                     }
                  } catch (IndexOutOfBoundsException var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label149;
                  }

                  try {
                     var0.readerIndex(var3);
                     var23 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                     throw var23;
                  } catch (IndexOutOfBoundsException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label149;
                  }
               }

               ++var2;

               try {
                  var6.append((char)var5);
               } catch (IndexOutOfBoundsException var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label149;
               }
            }

            byte var25;
            try {
               if (!var0.isReadable()) {
                  break label145;
               }

               var25 = var0.readByte();
            } catch (IndexOutOfBoundsException var14) {
               var10000 = var14;
               var10001 = false;
               break label149;
            }

            if (var25 == 13) {
               label107: {
                  try {
                     if (var0.readByte() == 10) {
                        return var6.toString();
                     }
                  } catch (IndexOutOfBoundsException var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label107;
                  }

                  try {
                     var0.readerIndex(var3);
                     var23 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                     throw var23;
                  } catch (IndexOutOfBoundsException var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               }
            } else if (var25 == 10) {
               try {
                  return var6.toString();
               } catch (IndexOutOfBoundsException var9) {
                  var10000 = var9;
                  var10001 = false;
               }
            } else {
               label154: {
                  if (var25 != 45) {
                     break label145;
                  }

                  label124: {
                     try {
                        var6.append('-');
                        if (var0.readByte() != 45) {
                           break label145;
                        }

                        var6.append('-');
                        if (var0.isReadable()) {
                           var25 = var0.readByte();
                           break label124;
                        }
                     } catch (IndexOutOfBoundsException var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label154;
                     }

                     try {
                        var1 = var6.toString();
                        return var1;
                     } catch (IndexOutOfBoundsException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label154;
                     }
                  }

                  if (var25 != 13) {
                     if (var25 == 10) {
                        try {
                           return var6.toString();
                        } catch (IndexOutOfBoundsException var11) {
                           var10000 = var11;
                           var10001 = false;
                        }
                     } else {
                        try {
                           var0.readerIndex(var0.readerIndex() - 1);
                           return var6.toString();
                        } catch (IndexOutOfBoundsException var12) {
                           var10000 = var12;
                           var10001 = false;
                        }
                     }
                  } else {
                     label155: {
                        try {
                           if (var0.readByte() == 10) {
                              return var6.toString();
                           }
                        } catch (IndexOutOfBoundsException var19) {
                           var10000 = var19;
                           var10001 = false;
                           break label155;
                        }

                        try {
                           var0.readerIndex(var3);
                           var23 = new HttpPostRequestDecoder.NotEnoughDataDecoderException();
                           throw var23;
                        } catch (IndexOutOfBoundsException var10) {
                           var10000 = var10;
                           var10001 = false;
                        }
                     }
                  }
               }
            }
         }

         IndexOutOfBoundsException var24 = var10000;
         var0.readerIndex(var3);
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException(var24);
      }

      var0.readerIndex(var3);
      throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
   }

   private static String readLine(ByteBuf var0, Charset var1) {
      if (!var0.hasArray()) {
         return readLineStandard(var0, var1);
      } else {
         HttpPostBodyUtil.SeekAheadOptimize var4 = new HttpPostBodyUtil.SeekAheadOptimize(var0);
         int var2 = var0.readerIndex();

         label74: {
            IndexOutOfBoundsException var10000;
            label73: {
               ByteBuf var5;
               boolean var10001;
               try {
                  var5 = Unpooled.buffer(64);
               } catch (IndexOutOfBoundsException var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label73;
               }

               while(true) {
                  int var3;
                  byte[] var6;
                  try {
                     if (var4.pos >= var4.limit) {
                        break label74;
                     }

                     var6 = var4.bytes;
                     var3 = var4.pos++;
                  } catch (IndexOutOfBoundsException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break;
                  }

                  byte var16 = var6[var3];
                  if (var16 == 13) {
                     label81: {
                        try {
                           if (var4.pos >= var4.limit) {
                              break label81;
                           }

                           var6 = var4.bytes;
                           var3 = var4.pos++;
                        } catch (IndexOutOfBoundsException var14) {
                           var10000 = var14;
                           var10001 = false;
                           break;
                        }

                        if (var6[var3] == 10) {
                           try {
                              var4.setReadPosition(0);
                              return var5.toString(var1);
                           } catch (IndexOutOfBoundsException var7) {
                              var10000 = var7;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           --var4.pos;
                           var5.writeByte(13);
                           continue;
                        } catch (IndexOutOfBoundsException var12) {
                           var10000 = var12;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var5.writeByte(var16);
                     } catch (IndexOutOfBoundsException var11) {
                        var10000 = var11;
                        var10001 = false;
                        break;
                     }
                  } else {
                     if (var16 == 10) {
                        try {
                           var4.setReadPosition(0);
                           return var5.toString(var1);
                        } catch (IndexOutOfBoundsException var8) {
                           var10000 = var8;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var5.writeByte(var16);
                     } catch (IndexOutOfBoundsException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break;
                     }
                  }
               }
            }

            IndexOutOfBoundsException var15 = var10000;
            var0.readerIndex(var2);
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException(var15);
         }

         var0.readerIndex(var2);
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   private static String readLineStandard(ByteBuf var0, Charset var1) {
      int var2 = var0.readerIndex();

      IndexOutOfBoundsException var10000;
      label60: {
         ByteBuf var4;
         boolean var10001;
         try {
            var4 = Unpooled.buffer(64);
         } catch (IndexOutOfBoundsException var8) {
            var10000 = var8;
            var10001 = false;
            break label60;
         }

         while(true) {
            byte var3;
            label57: {
               try {
                  if (var0.isReadable()) {
                     var3 = var0.readByte();
                     break label57;
                  }
               } catch (IndexOutOfBoundsException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break;
               }

               var0.readerIndex(var2);
               throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
            }

            if (var3 != 13) {
               if (var3 == 10) {
                  try {
                     return var4.toString(var1);
                  } catch (IndexOutOfBoundsException var5) {
                     var10000 = var5;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var4.writeByte(var3);
               } catch (IndexOutOfBoundsException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break;
               }
            } else {
               try {
                  if (var0.getByte(var0.readerIndex()) == 10) {
                     var0.readByte();
                     return var4.toString(var1);
                  }
               } catch (IndexOutOfBoundsException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break;
               }

               try {
                  var4.writeByte(13);
               } catch (IndexOutOfBoundsException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      IndexOutOfBoundsException var11 = var10000;
      var0.readerIndex(var2);
      throw new HttpPostRequestDecoder.NotEnoughDataDecoderException(var11);
   }

   private void setMultipart(String var1) {
      String[] var2 = HttpPostRequestDecoder.getMultipartDataBoundary(var1);
      if (var2 != null) {
         this.multipartDataBoundary = var2[0];
         if (var2.length > 1 && var2[1] != null) {
            this.charset = Charset.forName(var2[1]);
         }
      } else {
         this.multipartDataBoundary = null;
      }

      this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER;
   }

   private static void skipControlCharacters(ByteBuf var0) {
      if (!var0.hasArray()) {
         try {
            skipControlCharactersStandard(var0);
         } catch (IndexOutOfBoundsException var4) {
            throw new HttpPostRequestDecoder.NotEnoughDataDecoderException(var4);
         }
      } else {
         HttpPostBodyUtil.SeekAheadOptimize var3 = new HttpPostBodyUtil.SeekAheadOptimize(var0);

         char var1;
         do {
            if (var3.pos >= var3.limit) {
               throw new HttpPostRequestDecoder.NotEnoughDataDecoderException("Access out of bounds");
            }

            byte[] var5 = var3.bytes;
            int var2 = var3.pos++;
            var1 = (char)(var5[var2] & 255);
         } while(Character.isISOControl(var1) || Character.isWhitespace(var1));

         var3.setReadPosition(1);
      }
   }

   private static void skipControlCharactersStandard(ByteBuf var0) {
      char var1;
      do {
         var1 = (char)var0.readUnsignedByte();
      } while(Character.isISOControl(var1) || Character.isWhitespace(var1));

      var0.readerIndex(var0.readerIndex() - 1);
   }

   private boolean skipOneLine() {
      if (!this.undecodedChunk.isReadable()) {
         return false;
      } else {
         byte var1 = this.undecodedChunk.readByte();
         ByteBuf var2;
         if (var1 == 13) {
            if (!this.undecodedChunk.isReadable()) {
               var2 = this.undecodedChunk;
               var2.readerIndex(var2.readerIndex() - 1);
               return false;
            } else if (this.undecodedChunk.readByte() == 10) {
               return true;
            } else {
               var2 = this.undecodedChunk;
               var2.readerIndex(var2.readerIndex() - 2);
               return false;
            }
         } else if (var1 == 10) {
            return true;
         } else {
            var2 = this.undecodedChunk;
            var2.readerIndex(var2.readerIndex() - 1);
            return false;
         }
      }
   }

   private static String[] splitMultipartHeader(String var0) {
      ArrayList var7 = new ArrayList(1);
      byte var5 = 0;
      int var6 = HttpPostBodyUtil.findNonWhitespace(var0, 0);

      int var2;
      for(var2 = var6; var2 < var0.length(); ++var2) {
         char var1 = var0.charAt(var2);
         if (var1 == ':' || Character.isWhitespace(var1)) {
            break;
         }
      }

      int var3 = var2;

      int var4;
      while(true) {
         var4 = var3;
         if (var3 >= var0.length()) {
            break;
         }

         if (var0.charAt(var3) == ':') {
            var4 = var3 + 1;
            break;
         }

         ++var3;
      }

      var4 = HttpPostBodyUtil.findNonWhitespace(var0, var4);
      var3 = HttpPostBodyUtil.findEndOfString(var0);
      var7.add(var0.substring(var6, var2));
      if (var4 >= var3) {
         var0 = "";
      } else {
         var0 = var0.substring(var4, var3);
      }

      String[] var8;
      if (var0.indexOf(59) >= 0) {
         var8 = splitMultipartHeaderValues(var0);
      } else {
         var8 = var0.split(",");
      }

      var3 = var8.length;

      for(var2 = 0; var2 < var3; ++var2) {
         var7.add(var8[var2].trim());
      }

      var8 = new String[var7.size()];

      for(var2 = var5; var2 < var7.size(); ++var2) {
         var8[var2] = (String)var7.get(var2);
      }

      return var8;
   }

   private static String[] splitMultipartHeaderValues(String var0) {
      ArrayList var9 = InternalThreadLocalMap.get().arrayList(1);
      int var4 = 0;
      int var5 = 0;
      boolean var7 = false;

      boolean var2;
      for(boolean var3 = false; var4 < var0.length(); var3 = var2) {
         char var8 = var0.charAt(var4);
         boolean var1;
         int var6;
         if (var7) {
            if (var3) {
               var2 = false;
               var6 = var5;
               var1 = var7;
            } else if (var8 == '\\') {
               var2 = true;
               var6 = var5;
               var1 = var7;
            } else {
               var6 = var5;
               var1 = var7;
               var2 = var3;
               if (var8 == '"') {
                  var1 = false;
                  var6 = var5;
                  var2 = var3;
               }
            }
         } else if (var8 == '"') {
            var1 = true;
            var6 = var5;
            var2 = var3;
         } else {
            var6 = var5;
            var1 = var7;
            var2 = var3;
            if (var8 == ';') {
               var9.add(var0.substring(var5, var4));
               var6 = var4 + 1;
               var2 = var3;
               var1 = var7;
            }
         }

         ++var4;
         var5 = var6;
         var7 = var1;
      }

      var9.add(var0.substring(var5));
      return (String[])var9.toArray(new String[var9.size()]);
   }

   protected void addHttpData(InterfaceHttpData var1) {
      if (var1 != null) {
         List var3 = (List)this.bodyMapHttpData.get(var1.getName());
         Object var2 = var3;
         if (var3 == null) {
            var2 = new ArrayList(1);
            this.bodyMapHttpData.put(var1.getName(), var2);
         }

         ((List)var2).add(var1);
         this.bodyListHttpData.add(var1);
      }
   }

   public void cleanFiles() {
      this.checkDestroyed();
      this.factory.cleanRequestHttpData(this.request);
   }

   public InterfaceHttpData currentPartialHttpData() {
      FileUpload var1 = this.currentFileUpload;
      return (InterfaceHttpData)(var1 != null ? var1 : this.currentAttribute);
   }

   public void destroy() {
      this.checkDestroyed();
      this.cleanFiles();
      this.destroyed = true;
      ByteBuf var2 = this.undecodedChunk;
      if (var2 != null && var2.refCnt() > 0) {
         this.undecodedChunk.release();
         this.undecodedChunk = null;
      }

      for(int var1 = this.bodyListHttpDataRank; var1 < this.bodyListHttpData.size(); ++var1) {
         ((InterfaceHttpData)this.bodyListHttpData.get(var1)).release();
      }

   }

   public InterfaceHttpData getBodyHttpData(String var1) {
      this.checkDestroyed();
      if (this.isLastChunk) {
         List var2 = (List)this.bodyMapHttpData.get(var1);
         return var2 != null ? (InterfaceHttpData)var2.get(0) : null;
      } else {
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   public List<InterfaceHttpData> getBodyHttpDatas() {
      this.checkDestroyed();
      if (this.isLastChunk) {
         return this.bodyListHttpData;
      } else {
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   public List<InterfaceHttpData> getBodyHttpDatas(String var1) {
      this.checkDestroyed();
      if (this.isLastChunk) {
         return (List)this.bodyMapHttpData.get(var1);
      } else {
         throw new HttpPostRequestDecoder.NotEnoughDataDecoderException();
      }
   }

   public int getDiscardThreshold() {
      return this.discardThreshold;
   }

   protected InterfaceHttpData getFileUpload(String var1) {
      Attribute var10 = (Attribute)this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_TRANSFER_ENCODING);
      Charset var8 = this.charset;
      HttpPostBodyUtil.TransferEncodingMechanism var9 = HttpPostBodyUtil.TransferEncodingMechanism.BIT7;
      Charset var6 = var8;
      HttpPostBodyUtil.TransferEncodingMechanism var7 = var9;
      if (var10 != null) {
         String var28;
         try {
            var28 = var10.getValue().toLowerCase();
         } catch (IOException var16) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var16);
         }

         if (var28.equals(HttpPostBodyUtil.TransferEncodingMechanism.BIT7.value())) {
            var6 = CharsetUtil.US_ASCII;
            var7 = var9;
         } else if (var28.equals(HttpPostBodyUtil.TransferEncodingMechanism.BIT8.value())) {
            var6 = CharsetUtil.ISO_8859_1;
            var7 = HttpPostBodyUtil.TransferEncodingMechanism.BIT8;
         } else {
            if (!var28.equals(HttpPostBodyUtil.TransferEncodingMechanism.BINARY.value())) {
               StringBuilder var27 = new StringBuilder();
               var27.append("TransferEncoding Unknown: ");
               var27.append(var28);
               throw new HttpPostRequestDecoder.ErrorDataDecoderException(var27.toString());
            }

            var7 = HttpPostBodyUtil.TransferEncodingMechanism.BINARY;
            var6 = var8;
         }
      }

      Attribute var29 = (Attribute)this.currentFieldAttributes.get(HttpHeaderValues.CHARSET);
      if (var29 != null) {
         try {
            var6 = Charset.forName(var29.getValue());
         } catch (IOException var14) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var14);
         } catch (UnsupportedCharsetException var15) {
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var15);
         }
      }

      if (this.currentFileUpload == null) {
         label99: {
            var10 = (Attribute)this.currentFieldAttributes.get(HttpHeaderValues.FILENAME);
            Attribute var31 = (Attribute)this.currentFieldAttributes.get(HttpHeaderValues.NAME);
            var29 = (Attribute)this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_TYPE);
            Attribute var11 = (Attribute)this.currentFieldAttributes.get(HttpHeaderNames.CONTENT_LENGTH);
            long var4 = 0L;
            long var2 = var4;
            if (var11 != null) {
               try {
                  var2 = Long.parseLong(var11.getValue());
               } catch (IOException var12) {
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var12);
               } catch (NumberFormatException var13) {
                  var2 = var4;
               }
            }

            NullPointerException var33;
            label90: {
               IllegalArgumentException var32;
               label89: {
                  IOException var10000;
                  label88: {
                     boolean var10001;
                     String var30;
                     if (var29 != null) {
                        try {
                           var30 = var29.getValue();
                        } catch (NullPointerException var20) {
                           var33 = var20;
                           var10001 = false;
                           break label90;
                        } catch (IllegalArgumentException var21) {
                           var32 = var21;
                           var10001 = false;
                           break label89;
                        } catch (IOException var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label88;
                        }
                     } else {
                        var30 = "application/octet-stream";
                     }

                     try {
                        this.currentFileUpload = this.factory.createFileUpload(this.request, cleanString(var31.getValue()), cleanString(var10.getValue()), var30, var7.value(), var6, var2);
                        break label99;
                     } catch (NullPointerException var17) {
                        var33 = var17;
                        var10001 = false;
                        break label90;
                     } catch (IllegalArgumentException var18) {
                        var32 = var18;
                        var10001 = false;
                        break label89;
                     } catch (IOException var19) {
                        var10000 = var19;
                        var10001 = false;
                     }
                  }

                  IOException var23 = var10000;
                  throw new HttpPostRequestDecoder.ErrorDataDecoderException(var23);
               }

               IllegalArgumentException var24 = var32;
               throw new HttpPostRequestDecoder.ErrorDataDecoderException(var24);
            }

            NullPointerException var25 = var33;
            throw new HttpPostRequestDecoder.ErrorDataDecoderException(var25);
         }
      }

      if (!loadDataMultipart(this.undecodedChunk, var1, this.currentFileUpload)) {
         return null;
      } else if (this.currentFileUpload.isCompleted()) {
         if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.FILEUPLOAD) {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.HEADERDELIMITER;
            this.currentFieldAttributes = null;
         } else {
            this.currentStatus = HttpPostRequestDecoder.MultiPartStatus.MIXEDDELIMITER;
            this.cleanMixedAttributes();
         }

         FileUpload var26 = this.currentFileUpload;
         this.currentFileUpload = null;
         return var26;
      } else {
         return null;
      }
   }

   public boolean hasNext() {
      this.checkDestroyed();
      if (this.currentStatus == HttpPostRequestDecoder.MultiPartStatus.EPILOGUE && this.bodyListHttpDataRank >= this.bodyListHttpData.size()) {
         throw new HttpPostRequestDecoder.EndOfDataDecoderException();
      } else {
         boolean var1;
         if (!this.bodyListHttpData.isEmpty() && this.bodyListHttpDataRank < this.bodyListHttpData.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public boolean isMultipart() {
      this.checkDestroyed();
      return true;
   }

   public InterfaceHttpData next() {
      this.checkDestroyed();
      if (this.hasNext()) {
         List var2 = this.bodyListHttpData;
         int var1 = this.bodyListHttpDataRank++;
         return (InterfaceHttpData)var2.get(var1);
      } else {
         return null;
      }
   }

   public HttpPostMultipartRequestDecoder offer(HttpContent var1) {
      this.checkDestroyed();
      ByteBuf var3 = var1.content();
      ByteBuf var2 = this.undecodedChunk;
      if (var2 == null) {
         this.undecodedChunk = var3.copy();
      } else {
         var2.writeBytes(var3);
      }

      if (var1 instanceof LastHttpContent) {
         this.isLastChunk = true;
      }

      this.parseBody();
      ByteBuf var4 = this.undecodedChunk;
      if (var4 != null && var4.writerIndex() > this.discardThreshold) {
         this.undecodedChunk.discardReadBytes();
      }

      return this;
   }

   public void removeHttpDataFromClean(InterfaceHttpData var1) {
      this.checkDestroyed();
      this.factory.removeHttpDataFromClean(this.request, var1);
   }

   public void setDiscardThreshold(int var1) {
      this.discardThreshold = ObjectUtil.checkPositiveOrZero(var1, "discardThreshold");
   }
}
