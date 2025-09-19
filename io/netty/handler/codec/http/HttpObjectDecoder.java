package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.AppendableCharSequence;
import java.util.List;

public abstract class HttpObjectDecoder extends ByteToMessageDecoder {
   static final boolean $assertionsDisabled = false;
   private static final String EMPTY_VALUE = "";
   private long chunkSize;
   private final boolean chunkedSupported;
   private long contentLength;
   private State currentState;
   private final HeaderParser headerParser;
   private final LineParser lineParser;
   private final int maxChunkSize;
   private HttpMessage message;
   private CharSequence name;
   private volatile boolean resetRequested;
   private LastHttpContent trailer;
   protected final boolean validateHeaders;
   private CharSequence value;

   protected HttpObjectDecoder() {
      this(4096, 8192, 8192, true);
   }

   protected HttpObjectDecoder(int var1, int var2, int var3, boolean var4) {
      this(var1, var2, var3, var4, true);
   }

   protected HttpObjectDecoder(int var1, int var2, int var3, boolean var4, boolean var5) {
      this(var1, var2, var3, var4, var5, 128);
   }

   protected HttpObjectDecoder(int var1, int var2, int var3, boolean var4, boolean var5, int var6) {
      this.contentLength = Long.MIN_VALUE;
      this.currentState = HttpObjectDecoder.State.SKIP_CONTROL_CHARS;
      StringBuilder var7;
      if (var1 > 0) {
         if (var2 > 0) {
            if (var3 > 0) {
               AppendableCharSequence var8 = new AppendableCharSequence(var6);
               this.lineParser = new LineParser(var8, var1);
               this.headerParser = new HeaderParser(var8, var2);
               this.maxChunkSize = var3;
               this.chunkedSupported = var4;
               this.validateHeaders = var5;
            } else {
               var7 = new StringBuilder();
               var7.append("maxChunkSize must be a positive integer: ");
               var7.append(var3);
               throw new IllegalArgumentException(var7.toString());
            }
         } else {
            var7 = new StringBuilder();
            var7.append("maxHeaderSize must be a positive integer: ");
            var7.append(var2);
            throw new IllegalArgumentException(var7.toString());
         }
      } else {
         var7 = new StringBuilder();
         var7.append("maxInitialLineLength must be a positive integer: ");
         var7.append(var1);
         throw new IllegalArgumentException(var7.toString());
      }
   }

   private long contentLength() {
      if (this.contentLength == Long.MIN_VALUE) {
         this.contentLength = HttpUtil.getContentLength(this.message, -1L);
      }

      return this.contentLength;
   }

   private static int findEndOfString(AppendableCharSequence var0) {
      for(int var1 = var0.length() - 1; var1 > 0; --var1) {
         if (!Character.isWhitespace(var0.charAtUnsafe(var1))) {
            return var1 + 1;
         }
      }

      return 0;
   }

   private static int findNonWhitespace(AppendableCharSequence var0, int var1) {
      while(var1 < var0.length()) {
         if (!Character.isWhitespace(var0.charAtUnsafe(var1))) {
            return var1;
         }

         ++var1;
      }

      return var0.length();
   }

   private static int findWhitespace(AppendableCharSequence var0, int var1) {
      while(var1 < var0.length()) {
         if (Character.isWhitespace(var0.charAtUnsafe(var1))) {
            return var1;
         }

         ++var1;
      }

      return var0.length();
   }

   private static int getChunkSize(String var0) {
      String var3 = var0.trim();
      int var2 = 0;

      while(true) {
         var0 = var3;
         if (var2 >= var3.length()) {
            break;
         }

         char var1 = var3.charAt(var2);
         if (var1 == ';' || Character.isWhitespace(var1) || Character.isISOControl(var1)) {
            var0 = var3.substring(0, var2);
            break;
         }

         ++var2;
      }

      return Integer.parseInt(var0, 16);
   }

   private HttpContent invalidChunk(ByteBuf var1, Exception var2) {
      this.currentState = HttpObjectDecoder.State.BAD_MESSAGE;
      var1.skipBytes(var1.readableBytes());
      DefaultLastHttpContent var3 = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER);
      var3.setDecoderResult(DecoderResult.failure(var2));
      this.message = null;
      this.trailer = null;
      return var3;
   }

   private HttpMessage invalidMessage(ByteBuf var1, Exception var2) {
      this.currentState = HttpObjectDecoder.State.BAD_MESSAGE;
      var1.skipBytes(var1.readableBytes());
      HttpMessage var3 = this.message;
      if (var3 != null) {
         var3.setDecoderResult(DecoderResult.failure(var2));
      } else {
         var3 = this.createInvalidMessage();
         this.message = var3;
         var3.setDecoderResult(DecoderResult.failure(var2));
      }

      var3 = this.message;
      this.message = null;
      return var3;
   }

   private State readHeaders(ByteBuf var1) {
      HttpMessage var5 = this.message;
      HttpHeaders var6 = var5.headers();
      AppendableCharSequence var3 = this.headerParser.parse(var1);
      if (var3 == null) {
         return null;
      } else {
         AppendableCharSequence var12;
         if (var3.length() > 0) {
            do {
               char var2 = var3.charAt(0);
               CharSequence var4 = this.name;
               if (var4 != null && (var2 == ' ' || var2 == '\t')) {
                  String var11 = var3.toString().trim();
                  String var10 = String.valueOf(this.value);
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var10);
                  var7.append(' ');
                  var7.append(var11);
                  this.value = var7.toString();
               } else {
                  if (var4 != null) {
                     var6.add((CharSequence)var4, (Object)this.value);
                  }

                  this.splitHeader(var3);
               }

               var12 = this.headerParser.parse(var1);
               if (var12 == null) {
                  return null;
               }

               var3 = var12;
            } while(var12.length() > 0);
         }

         CharSequence var8 = this.name;
         if (var8 != null) {
            var6.add((CharSequence)var8, (Object)this.value);
         }

         this.name = null;
         this.value = null;
         State var9;
         if (this.isContentAlwaysEmpty(var5)) {
            HttpUtil.setTransferEncodingChunked(var5, false);
            var9 = HttpObjectDecoder.State.SKIP_CONTROL_CHARS;
         } else if (HttpUtil.isTransferEncodingChunked(var5)) {
            var9 = HttpObjectDecoder.State.READ_CHUNK_SIZE;
         } else if (this.contentLength() >= 0L) {
            var9 = HttpObjectDecoder.State.READ_FIXED_LENGTH_CONTENT;
         } else {
            var9 = HttpObjectDecoder.State.READ_VARIABLE_LENGTH_CONTENT;
         }

         return var9;
      }
   }

   private LastHttpContent readTrailingHeaders(ByteBuf var1) {
      AppendableCharSequence var5 = this.headerParser.parse(var1);
      if (var5 == null) {
         return null;
      } else if (var5.length() <= 0) {
         return LastHttpContent.EMPTY_LAST_CONTENT;
      } else {
         LastHttpContent var4 = this.trailer;
         Object var3 = var4;
         if (var4 == null) {
            var3 = new DefaultLastHttpContent(Unpooled.EMPTY_BUFFER, this.validateHeaders);
            this.trailer = (LastHttpContent)var3;
         }

         CharSequence var9 = null;

         AppendableCharSequence var12;
         do {
            int var2 = var5.charAt(0);
            CharSequence var6;
            if (var9 == null || var2 != 32 && var2 != 9) {
               this.splitHeader(var5);
               var9 = this.name;
               if (!HttpHeaderNames.CONTENT_LENGTH.contentEqualsIgnoreCase(var9) && !HttpHeaderNames.TRANSFER_ENCODING.contentEqualsIgnoreCase(var9) && !HttpHeaderNames.TRAILER.contentEqualsIgnoreCase(var9)) {
                  ((LastHttpContent)var3).trailingHeaders().add((CharSequence)var9, (Object)this.value);
               }

               var6 = this.name;
               this.name = null;
               this.value = null;
            } else {
               List var7 = ((LastHttpContent)var3).trailingHeaders().getAll(var9);
               var6 = var9;
               if (!var7.isEmpty()) {
                  var2 = var7.size() - 1;
                  String var11 = var5.toString().trim();
                  String var8 = (String)var7.get(var2);
                  StringBuilder var10 = new StringBuilder();
                  var10.append(var8);
                  var10.append(var11);
                  var7.set(var2, var10.toString());
                  var6 = var9;
               }
            }

            var12 = this.headerParser.parse(var1);
            if (var12 == null) {
               return null;
            }

            var5 = var12;
            var9 = var6;
         } while(var12.length() > 0);

         this.trailer = null;
         return (LastHttpContent)var3;
      }
   }

   private void resetNow() {
      HttpMessage var1 = this.message;
      this.message = null;
      this.name = null;
      this.value = null;
      this.contentLength = Long.MIN_VALUE;
      this.lineParser.reset();
      this.headerParser.reset();
      this.trailer = null;
      if (!this.isDecodingRequest()) {
         HttpResponse var2 = (HttpResponse)var1;
         if (var2 != null && this.isSwitchingToNonHttp1Protocol(var2)) {
            this.currentState = HttpObjectDecoder.State.UPGRADED;
            return;
         }
      }

      this.resetRequested = false;
      this.currentState = HttpObjectDecoder.State.SKIP_CONTROL_CHARS;
   }

   private static boolean skipControlCharacters(ByteBuf var0) {
      int var3 = var0.writerIndex();
      int var1 = var0.readerIndex();

      boolean var4;
      while(true) {
         if (var3 <= var1) {
            var4 = false;
            break;
         }

         int var2 = var1 + 1;
         short var5 = var0.getUnsignedByte(var1);
         if (!Character.isISOControl(var5) && !Character.isWhitespace(var5)) {
            var1 = var2 - 1;
            var4 = true;
            break;
         }

         var1 = var2;
      }

      var0.readerIndex(var1);
      return var4;
   }

   private void splitHeader(AppendableCharSequence var1) {
      int var7 = var1.length();
      int var6 = findNonWhitespace(var1, 0);

      int var3;
      for(var3 = var6; var3 < var7; ++var3) {
         char var2 = var1.charAt(var3);
         if (var2 == ':' || Character.isWhitespace(var2)) {
            break;
         }
      }

      int var4 = var3;

      int var5;
      while(true) {
         var5 = var4;
         if (var4 >= var7) {
            break;
         }

         if (var1.charAt(var4) == ':') {
            var5 = var4 + 1;
            break;
         }

         ++var4;
      }

      this.name = var1.subStringUnsafe(var6, var3);
      var3 = findNonWhitespace(var1, var5);
      if (var3 == var7) {
         this.value = "";
      } else {
         this.value = var1.subStringUnsafe(var3, findEndOfString(var1));
      }

   }

   private static String[] splitInitialLine(AppendableCharSequence var0) {
      int var1 = findNonWhitespace(var0, 0);
      int var3 = findWhitespace(var0, var1);
      int var2 = findNonWhitespace(var0, var3);
      int var4 = findWhitespace(var0, var2);
      int var6 = findNonWhitespace(var0, var4);
      int var5 = findEndOfString(var0);
      String var8 = var0.subStringUnsafe(var1, var3);
      String var7 = var0.subStringUnsafe(var2, var4);
      String var9;
      if (var6 < var5) {
         var9 = var0.subStringUnsafe(var6, var5);
      } else {
         var9 = "";
      }

      return new String[]{var8, var7, var9};
   }

   protected abstract HttpMessage createInvalidMessage();

   protected abstract HttpMessage createMessage(String[] var1) throws Exception;

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      if (this.resetRequested) {
         this.resetNow();
      }

      int var4;
      long var7;
      Exception var10000;
      boolean var10001;
      Exception var30;
      label244: {
         label268: {
            label241: {
               AppendableCharSequence var32;
               switch (null.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()]) {
                  case 1:
                     if (!skipControlCharacters(var2)) {
                        return;
                     }

                     this.currentState = HttpObjectDecoder.State.READ_INITIAL;
                  case 3:
                     label252: {
                        try {
                           var32 = this.lineParser.parse(var2);
                        } catch (Exception var27) {
                           var10000 = var27;
                           var10001 = false;
                           break label252;
                        }

                        if (var32 == null) {
                           return;
                        }

                        String[] var34;
                        try {
                           var34 = splitInitialLine(var32);
                           if (var34.length < 3) {
                              this.currentState = HttpObjectDecoder.State.SKIP_CONTROL_CHARS;
                              return;
                           }
                        } catch (Exception var28) {
                           var10000 = var28;
                           var10001 = false;
                           break label252;
                        }

                        try {
                           this.message = this.createMessage(var34);
                           this.currentState = HttpObjectDecoder.State.READ_HEADER;
                           break label244;
                        } catch (Exception var23) {
                           var10000 = var23;
                           var10001 = false;
                        }
                     }

                     var30 = var10000;
                     var3.add(this.invalidMessage(var2, var30));
                     break;
                  case 2:
                     try {
                        var32 = this.lineParser.parse(var2);
                     } catch (Exception var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label268;
                     }

                     if (var32 == null) {
                        return;
                     }

                     try {
                        var4 = getChunkSize(var32.toString());
                        this.chunkSize = (long)var4;
                     } catch (Exception var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label268;
                     }

                     if (var4 == 0) {
                        try {
                           this.currentState = HttpObjectDecoder.State.READ_CHUNK_FOOTER;
                           return;
                        } catch (Exception var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label268;
                        }
                     }

                     try {
                        this.currentState = HttpObjectDecoder.State.READ_CHUNKED_CONTENT;
                     } catch (Exception var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label268;
                     }
                  case 7:
                     var4 = Math.min(Math.min((int)this.chunkSize, this.maxChunkSize), var2.readableBytes());
                     if (var4 == 0) {
                        return;
                     }

                     DefaultHttpContent var33 = new DefaultHttpContent(var2.readRetainedSlice(var4));
                     this.chunkSize -= (long)var4;
                     var3.add(var33);
                     if (this.chunkSize != 0L) {
                        return;
                     }

                     this.currentState = HttpObjectDecoder.State.READ_CHUNK_DELIMITER;
                     break label241;
                  case 4:
                     break label244;
                  case 5:
                     var4 = Math.min(var2.readableBytes(), this.maxChunkSize);
                     if (var4 > 0) {
                        var3.add(new DefaultHttpContent(var2.readRetainedSlice(var4)));
                     }

                     return;
                  case 6:
                     var4 = var2.readableBytes();
                     if (var4 == 0) {
                        return;
                     }

                     var4 = Math.min(var4, this.maxChunkSize);
                     var7 = (long)var4;
                     long var9 = this.chunkSize;
                     if (var7 > var9) {
                        var4 = (int)var9;
                     }

                     ByteBuf var31 = var2.readRetainedSlice(var4);
                     var7 = this.chunkSize - (long)var4;
                     this.chunkSize = var7;
                     if (var7 == 0L) {
                        var3.add(new DefaultLastHttpContent(var31, this.validateHeaders));
                        this.resetNow();
                     } else {
                        var3.add(new DefaultHttpContent(var31));
                     }

                     return;
                  case 8:
                     break label241;
                  case 9:
                     label260: {
                        LastHttpContent var29;
                        try {
                           var29 = this.readTrailingHeaders(var2);
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label260;
                        }

                        if (var29 == null) {
                           return;
                        }

                        try {
                           var3.add(var29);
                           this.resetNow();
                           return;
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                        }
                     }

                     var30 = var10000;
                     var3.add(this.invalidChunk(var2, var30));
                     return;
                  case 10:
                     var2.skipBytes(var2.readableBytes());
                     break;
                  case 11:
                     var4 = var2.readableBytes();
                     if (var4 > 0) {
                        var3.add(var2.readBytes(var4));
                     }
               }

               return;
            }

            int var6 = var2.writerIndex();
            var4 = var2.readerIndex();

            int var5;
            while(true) {
               var5 = var4;
               if (var6 <= var4) {
                  break;
               }

               var5 = var4 + 1;
               if (var2.getByte(var4) == 10) {
                  this.currentState = HttpObjectDecoder.State.READ_CHUNK_SIZE;
                  break;
               }

               var4 = var5;
            }

            var2.readerIndex(var5);
            return;
         }

         var30 = var10000;
         var3.add(this.invalidChunk(var2, var30));
         return;
      }

      label256: {
         State var35;
         try {
            var35 = this.readHeaders(var2);
         } catch (Exception var20) {
            var10000 = var20;
            var10001 = false;
            break label256;
         }

         if (var35 == null) {
            return;
         }

         try {
            this.currentState = var35;
            var4 = null.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[var35.ordinal()];
         } catch (Exception var19) {
            var10000 = var19;
            var10001 = false;
            break label256;
         }

         if (var4 != 1) {
            if (var4 != 2) {
               label264: {
                  try {
                     var7 = this.contentLength();
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label264;
                  }

                  if (var7 != 0L) {
                     label262: {
                        if (var7 == -1L) {
                           try {
                              if (this.isDecodingRequest()) {
                                 break label262;
                              }
                           } catch (Exception var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label264;
                           }
                        }

                        try {
                           var3.add(this.message);
                           if (var35 == HttpObjectDecoder.State.READ_FIXED_LENGTH_CONTENT) {
                              this.chunkSize = var7;
                           }

                           return;
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label264;
                        }
                     }
                  }

                  try {
                     var3.add(this.message);
                     var3.add(LastHttpContent.EMPTY_LAST_CONTENT);
                     this.resetNow();
                     return;
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                  }
               }
            } else {
               label263: {
                  try {
                     if (this.chunkedSupported) {
                        var3.add(this.message);
                        return;
                     }
                  } catch (Exception var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label263;
                  }

                  try {
                     IllegalArgumentException var36 = new IllegalArgumentException("Chunked messages not supported");
                     throw var36;
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                  }
               }
            }
         } else {
            try {
               var3.add(this.message);
               var3.add(LastHttpContent.EMPTY_LAST_CONTENT);
               this.resetNow();
               return;
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
            }
         }
      }

      var30 = var10000;
      var3.add(this.invalidMessage(var2, var30));
   }

   protected void decodeLast(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      super.decodeLast(var1, var2, var3);
      if (this.resetRequested) {
         this.resetNow();
      }

      HttpMessage var8 = this.message;
      if (var8 != null) {
         boolean var7 = HttpUtil.isTransferEncodingChunked(var8);
         if (this.currentState == HttpObjectDecoder.State.READ_VARIABLE_LENGTH_CONTENT && !var2.isReadable() && !var7) {
            var3.add(LastHttpContent.EMPTY_LAST_CONTENT);
            this.resetNow();
            return;
         }

         if (this.currentState == HttpObjectDecoder.State.READ_HEADER) {
            var3.add(this.invalidMessage(Unpooled.EMPTY_BUFFER, new PrematureChannelClosureException("Connection closed before received headers")));
            this.resetNow();
            return;
         }

         boolean var6 = this.isDecodingRequest();
         boolean var5 = true;
         boolean var4 = var5;
         if (!var6) {
            if (var7) {
               var4 = var5;
            } else if (this.contentLength() > 0L) {
               var4 = var5;
            } else {
               var4 = false;
            }
         }

         if (!var4) {
            var3.add(LastHttpContent.EMPTY_LAST_CONTENT);
         }

         this.resetNow();
      }

   }

   protected boolean isContentAlwaysEmpty(HttpMessage var1) {
      boolean var4 = var1 instanceof HttpResponse;
      boolean var3 = false;
      if (var4) {
         HttpResponse var5 = (HttpResponse)var1;
         int var2 = var5.status().code();
         if (var2 >= 100 && var2 < 200) {
            if (var2 != 101 || var5.headers().contains((CharSequence)HttpHeaderNames.SEC_WEBSOCKET_ACCEPT) || !var5.headers().contains((CharSequence)HttpHeaderNames.UPGRADE, (CharSequence)HttpHeaderValues.WEBSOCKET, true)) {
               var3 = true;
            }

            return var3;
         }

         if (var2 == 204 || var2 == 304) {
            return true;
         }
      }

      return false;
   }

   protected abstract boolean isDecodingRequest();

   protected boolean isSwitchingToNonHttp1Protocol(HttpResponse var1) {
      int var3 = var1.status().code();
      int var2 = HttpResponseStatus.SWITCHING_PROTOCOLS.code();
      boolean var5 = false;
      if (var3 != var2) {
         return false;
      } else {
         String var6 = var1.headers().get((CharSequence)HttpHeaderNames.UPGRADE);
         boolean var4;
         if (var6 != null) {
            var4 = var5;
            if (var6.contains(HttpVersion.HTTP_1_0.text())) {
               return var4;
            }

            var4 = var5;
            if (var6.contains(HttpVersion.HTTP_1_1.text())) {
               return var4;
            }
         }

         var4 = true;
         return var4;
      }
   }

   public void reset() {
      this.resetRequested = true;
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpExpectationFailedEvent) {
         int var3 = null.$SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[this.currentState.ordinal()];
         if (var3 == 2 || var3 == 5 || var3 == 6) {
            this.reset();
         }
      }

      super.userEventTriggered(var1, var2);
   }

   private static class HeaderParser implements ByteProcessor {
      private final int maxLength;
      private final AppendableCharSequence seq;
      private int size;

      HeaderParser(AppendableCharSequence var1, int var2) {
         this.seq = var1;
         this.maxLength = var2;
      }

      protected TooLongFrameException newException(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("HTTP header is larger than ");
         var2.append(var1);
         var2.append(" bytes.");
         return new TooLongFrameException(var2.toString());
      }

      public AppendableCharSequence parse(ByteBuf var1) {
         int var2 = this.size;
         this.seq.reset();
         int var3 = var1.forEachByte(this);
         if (var3 == -1) {
            this.size = var2;
            return null;
         } else {
            var1.readerIndex(var3 + 1);
            return this.seq;
         }
      }

      public boolean process(byte var1) throws Exception {
         char var2 = (char)(var1 & 255);
         if (var2 == '\r') {
            return true;
         } else if (var2 == '\n') {
            return false;
         } else {
            var1 = this.size + 1;
            this.size = var1;
            int var3 = this.maxLength;
            if (var1 <= var3) {
               this.seq.append(var2);
               return true;
            } else {
               throw this.newException(var3);
            }
         }
      }

      public void reset() {
         this.size = 0;
      }
   }

   private static final class LineParser extends HeaderParser {
      LineParser(AppendableCharSequence var1, int var2) {
         super(var1, var2);
      }

      protected TooLongFrameException newException(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("An HTTP line is larger than ");
         var2.append(var1);
         var2.append(" bytes.");
         return new TooLongFrameException(var2.toString());
      }

      public AppendableCharSequence parse(ByteBuf var1) {
         this.reset();
         return super.parse(var1);
      }
   }

   private static enum State {
      private static final State[] $VALUES;
      BAD_MESSAGE,
      READ_CHUNKED_CONTENT,
      READ_CHUNK_DELIMITER,
      READ_CHUNK_FOOTER,
      READ_CHUNK_SIZE,
      READ_FIXED_LENGTH_CONTENT,
      READ_HEADER,
      READ_INITIAL,
      READ_VARIABLE_LENGTH_CONTENT,
      SKIP_CONTROL_CHARS,
      UPGRADED;

      static {
         State var1 = new State("SKIP_CONTROL_CHARS", 0);
         SKIP_CONTROL_CHARS = var1;
         State var2 = new State("READ_INITIAL", 1);
         READ_INITIAL = var2;
         State var5 = new State("READ_HEADER", 2);
         READ_HEADER = var5;
         State var3 = new State("READ_VARIABLE_LENGTH_CONTENT", 3);
         READ_VARIABLE_LENGTH_CONTENT = var3;
         State var10 = new State("READ_FIXED_LENGTH_CONTENT", 4);
         READ_FIXED_LENGTH_CONTENT = var10;
         State var6 = new State("READ_CHUNK_SIZE", 5);
         READ_CHUNK_SIZE = var6;
         State var4 = new State("READ_CHUNKED_CONTENT", 6);
         READ_CHUNKED_CONTENT = var4;
         State var0 = new State("READ_CHUNK_DELIMITER", 7);
         READ_CHUNK_DELIMITER = var0;
         State var8 = new State("READ_CHUNK_FOOTER", 8);
         READ_CHUNK_FOOTER = var8;
         State var9 = new State("BAD_MESSAGE", 9);
         BAD_MESSAGE = var9;
         State var7 = new State("UPGRADED", 10);
         UPGRADED = var7;
         $VALUES = new State[]{var1, var2, var5, var3, var10, var6, var4, var0, var8, var9, var7};
      }
   }
}
