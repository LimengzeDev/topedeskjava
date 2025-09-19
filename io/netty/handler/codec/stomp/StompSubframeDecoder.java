package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.handler.codec.DecoderResult;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.internal.AppendableCharSequence;
import java.util.List;
import java.util.Locale;

public class StompSubframeDecoder extends ReplayingDecoder<State> {
   private static final int DEFAULT_CHUNK_SIZE = 8132;
   private static final int DEFAULT_MAX_LINE_LENGTH = 1024;
   private int alreadyReadChunkSize;
   private long contentLength;
   private LastStompContentSubframe lastContent;
   private final int maxChunkSize;
   private final int maxLineLength;
   private final boolean validateHeaders;

   public StompSubframeDecoder() {
      this(1024, 8132);
   }

   public StompSubframeDecoder(int var1, int var2) {
      this(var1, var2, false);
   }

   public StompSubframeDecoder(int var1, int var2, boolean var3) {
      super(StompSubframeDecoder.State.SKIP_CONTROL_CHARACTERS);
      this.contentLength = -1L;
      StringBuilder var4;
      if (var1 > 0) {
         if (var2 > 0) {
            this.maxChunkSize = var2;
            this.maxLineLength = var1;
            this.validateHeaders = var3;
         } else {
            var4 = new StringBuilder();
            var4.append("maxChunkSize must be a positive integer: ");
            var4.append(var2);
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("maxLineLength must be a positive integer: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public StompSubframeDecoder(boolean var1) {
      this(1024, 8132, var1);
   }

   private static long getContentLength(StompHeaders var0, long var1) {
      var1 = var0.getLong(StompHeaders.CONTENT_LENGTH, var1);
      if (var1 >= 0L) {
         return var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(StompHeaders.CONTENT_LENGTH);
         var3.append(" must be non-negative");
         throw new DecoderException(var3.toString());
      }
   }

   private void invalidHeader(String var1, String var2) {
      String var3 = var2;
      if (var1 != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append(":");
         var5.append(var2);
         var3 = var5.toString();
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("a header value or name contains a prohibited character ':', ");
      var4.append(var3);
      throw new IllegalArgumentException(var4.toString());
   }

   private void invalidLineLength() {
      StringBuilder var1 = new StringBuilder();
      var1.append("An STOMP line is larger than ");
      var1.append(this.maxLineLength);
      var1.append(" bytes.");
      throw new TooLongFrameException(var1.toString());
   }

   private StompCommand readCommand(ByteBuf var1) {
      String var3 = this.readLine(var1, 16);

      StompCommand var6;
      try {
         var6 = StompCommand.valueOf(var3);
      } catch (IllegalArgumentException var5) {
         var6 = null;
      }

      StompCommand var2 = var6;
      if (var6 == null) {
         String var7 = var3.toUpperCase(Locale.US);

         try {
            var2 = StompCommand.valueOf(var7);
         } catch (IllegalArgumentException var4) {
            var2 = var6;
         }
      }

      if (var2 != null) {
         return var2;
      } else {
         throw new DecoderException("failed to read command from channel");
      }
   }

   private boolean readHeader(StompHeaders var1, AppendableCharSequence var2, ByteBuf var3) {
      var2.reset();
      String var8 = null;
      int var5 = 0;
      boolean var4 = false;

      while(true) {
         while(true) {
            byte var7 = var3.readByte();
            if (var7 == 58 && var8 == null) {
               var8 = var2.toString();
               var2.reset();
               var4 = true;
            } else if (var7 != 13) {
               if (var7 == 10) {
                  if (var8 == null && var5 == 0) {
                     return false;
                  }

                  if (var4) {
                     var1.add(var8, var2.toString());
                  } else if (this.validateHeaders) {
                     this.invalidHeader(var8, var2.toString());
                  }

                  return true;
               }

               if (var5 >= this.maxLineLength) {
                  this.invalidLineLength();
               }

               boolean var6 = var4;
               if (var7 == 58) {
                  var6 = var4;
                  if (var8 != null) {
                     var6 = false;
                  }
               }

               ++var5;
               var2.append((char)var7);
               var4 = var6;
            }
         }
      }
   }

   private State readHeaders(ByteBuf var1, StompHeaders var2) {
      AppendableCharSequence var5 = new AppendableCharSequence(128);

      while(this.readHeader(var2, var5, var1)) {
      }

      if (var2.contains(StompHeaders.CONTENT_LENGTH)) {
         long var3 = getContentLength(var2, 0L);
         this.contentLength = var3;
         if (var3 == 0L) {
            return StompSubframeDecoder.State.FINALIZE_FRAME_READ;
         }
      }

      return StompSubframeDecoder.State.READ_CONTENT;
   }

   private String readLine(ByteBuf var1, int var2) {
      AppendableCharSequence var4 = new AppendableCharSequence(var2);
      var2 = 0;

      while(true) {
         while(true) {
            byte var3 = var1.readByte();
            if (var3 != 13) {
               if (var3 == 10) {
                  return var4.toString();
               }

               if (var2 >= this.maxLineLength) {
                  this.invalidLineLength();
               }

               ++var2;
               var4.append((char)var3);
            }
         }
      }
   }

   private void resetDecoder() {
      this.checkpoint(StompSubframeDecoder.State.SKIP_CONTROL_CHARACTERS);
      this.contentLength = -1L;
      this.alreadyReadChunkSize = 0;
      this.lastContent = null;
   }

   private static void skipControlCharacters(ByteBuf var0) {
      byte var1;
      do {
         var1 = var0.readByte();
      } while(var1 == 13 || var1 == 10);

      var0.readerIndex(var0.readerIndex() - 1);
   }

   private static void skipNullCharacter(ByteBuf var0) {
      byte var1 = var0.readByte();
      if (var1 != 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append("unexpected byte in buffer ");
         var2.append(var1);
         var2.append(" while expecting NULL byte");
         throw new IllegalStateException(var2.toString());
      }
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      int var4;
      Exception var10000;
      boolean var10001;
      label193: {
         var4 = null.$SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[((State)this.state()).ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 == 3) {
                  var2.skipBytes(this.actualReadableBytes());
                  return;
               }
               break label193;
            }
         } else {
            skipControlCharacters(var2);
            this.checkpoint(StompSubframeDecoder.State.READ_HEADERS);
         }

         StompCommand var9 = StompCommand.UNKNOWN;
         Object var11 = null;

         DefaultStompHeadersSubframe var32;
         Exception var33;
         label188: {
            StompCommand var10;
            DefaultStompHeadersSubframe var12;
            label187: {
               label194: {
                  try {
                     var10 = this.readCommand(var2);
                  } catch (Exception var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label194;
                  }

                  var9 = var10;

                  try {
                     var12 = new DefaultStompHeadersSubframe;
                  } catch (Exception var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label194;
                  }

                  var9 = var10;

                  try {
                     var12.<init>(var10);
                     break label187;
                  } catch (Exception var29) {
                     var10000 = var29;
                     var10001 = false;
                  }
               }

               var33 = var10000;
               var32 = (DefaultStompHeadersSubframe)var11;
               break label188;
            }

            try {
               this.checkpoint(this.readHeaders(var2, var12.headers()));
               var3.add(var12);
               break label193;
            } catch (Exception var28) {
               var33 = var28;
               var32 = var12;
               var9 = var10;
            }
         }

         DefaultStompHeadersSubframe var38 = var32;
         if (var32 == null) {
            var38 = new DefaultStompHeadersSubframe(var9);
         }

         var38.setDecoderResult(DecoderResult.failure(var33));
         var3.add(var38);
         this.checkpoint(StompSubframeDecoder.State.BAD_FRAME);
         return;
      }

      label200: {
         try {
            var4 = null.$SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State[((State)this.state()).ordinal()];
         } catch (Exception var27) {
            var10000 = var27;
            var10001 = false;
            break label200;
         }

         if (var4 != 4) {
            if (var4 != 5) {
               return;
            }
         } else {
            int var6;
            try {
               var6 = var2.readableBytes();
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label200;
            }

            if (var6 == 0) {
               return;
            }

            int var5;
            try {
               var5 = this.maxChunkSize;
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label200;
            }

            var4 = var6;
            if (var6 > var5) {
               var4 = var5;
            }

            long var7;
            try {
               var7 = this.contentLength;
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label200;
            }

            ByteBuf var34;
            DefaultStompContentSubframe var36;
            DefaultLastStompContentSubframe var39;
            if (var7 >= 0L) {
               label201: {
                  try {
                     var6 = (int)(var7 - (long)this.alreadyReadChunkSize);
                  } catch (Exception var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label200;
                  }

                  var5 = var4;
                  if (var4 > var6) {
                     var5 = var6;
                  }

                  try {
                     var34 = ByteBufUtil.readBytes(var1.alloc(), var2, var5);
                     var4 = this.alreadyReadChunkSize + var5;
                     this.alreadyReadChunkSize = var4;
                     if ((long)var4 >= this.contentLength) {
                        var39 = new DefaultLastStompContentSubframe(var34);
                        this.lastContent = var39;
                        this.checkpoint(StompSubframeDecoder.State.FINALIZE_FRAME_READ);
                        break label201;
                     }
                  } catch (Exception var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label200;
                  }

                  try {
                     var36 = new DefaultStompContentSubframe(var34);
                     var3.add(var36);
                     return;
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label200;
                  }
               }
            } else {
               label202: {
                  try {
                     var5 = ByteBufUtil.indexOf(var2, var2.readerIndex(), var2.writerIndex(), (byte)0);
                     if (var5 == var2.readerIndex()) {
                        this.checkpoint(StompSubframeDecoder.State.FINALIZE_FRAME_READ);
                        break label202;
                     }
                  } catch (Exception var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label200;
                  }

                  if (var5 > 0) {
                     try {
                        var4 = var5 - var2.readerIndex();
                     } catch (Exception var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label200;
                     }
                  } else {
                     try {
                        var4 = var2.writerIndex() - var2.readerIndex();
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label200;
                     }
                  }

                  try {
                     var34 = ByteBufUtil.readBytes(var1.alloc(), var2, var4);
                     this.alreadyReadChunkSize += var4;
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label200;
                  }

                  if (var5 <= 0) {
                     try {
                        var36 = new DefaultStompContentSubframe(var34);
                        var3.add(var36);
                        return;
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label200;
                     }
                  }

                  try {
                     var39 = new DefaultLastStompContentSubframe(var34);
                     this.lastContent = var39;
                     this.checkpoint(StompSubframeDecoder.State.FINALIZE_FRAME_READ);
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label200;
                  }
               }
            }
         }

         try {
            skipNullCharacter(var2);
            if (this.lastContent == null) {
               this.lastContent = LastStompContentSubframe.EMPTY_LAST_CONTENT;
            }
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label200;
         }

         try {
            var3.add(this.lastContent);
            this.resetDecoder();
            return;
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
         }
      }

      Exception var35 = var10000;
      DefaultLastStompContentSubframe var37 = new DefaultLastStompContentSubframe(Unpooled.EMPTY_BUFFER);
      var37.setDecoderResult(DecoderResult.failure(var35));
      var3.add(var37);
      this.checkpoint(StompSubframeDecoder.State.BAD_FRAME);
   }

   static enum State {
      private static final State[] $VALUES;
      BAD_FRAME,
      FINALIZE_FRAME_READ,
      INVALID_CHUNK,
      READ_CONTENT,
      READ_HEADERS,
      SKIP_CONTROL_CHARACTERS;

      static {
         State var5 = new State("SKIP_CONTROL_CHARACTERS", 0);
         SKIP_CONTROL_CHARACTERS = var5;
         State var4 = new State("READ_HEADERS", 1);
         READ_HEADERS = var4;
         State var3 = new State("READ_CONTENT", 2);
         READ_CONTENT = var3;
         State var0 = new State("FINALIZE_FRAME_READ", 3);
         FINALIZE_FRAME_READ = var0;
         State var1 = new State("BAD_FRAME", 4);
         BAD_FRAME = var1;
         State var2 = new State("INVALID_CHUNK", 5);
         INVALID_CHUNK = var2;
         $VALUES = new State[]{var5, var4, var3, var0, var1, var2};
      }
   }
}
