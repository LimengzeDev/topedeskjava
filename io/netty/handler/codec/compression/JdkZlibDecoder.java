package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import java.util.Objects;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

public class JdkZlibDecoder extends ZlibDecoder {
   private static final int FCOMMENT = 16;
   private static final int FEXTRA = 4;
   private static final int FHCRC = 2;
   private static final int FNAME = 8;
   private static final int FRESERVED = 224;
   private final ByteBufChecksum crc;
   private boolean decideZlibOrNone;
   private final boolean decompressConcatenated;
   private final byte[] dictionary;
   private volatile boolean finished;
   private int flags;
   private GzipState gzipState;
   private Inflater inflater;
   private int xlen;

   public JdkZlibDecoder() {
      this(ZlibWrapper.ZLIB, (byte[])null, false);
   }

   public JdkZlibDecoder(ZlibWrapper var1) {
      this(var1, (byte[])null, false);
   }

   public JdkZlibDecoder(ZlibWrapper var1, boolean var2) {
      this(var1, (byte[])null, var2);
   }

   private JdkZlibDecoder(ZlibWrapper var1, byte[] var2, boolean var3) {
      this.gzipState = JdkZlibDecoder.GzipState.HEADER_START;
      this.flags = -1;
      this.xlen = -1;
      Objects.requireNonNull(var1, "wrapper");
      this.decompressConcatenated = var3;
      int var4 = null.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[var1.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 != 3) {
               if (var4 != 4) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Only GZIP or ZLIB is supported, but you used ");
                  var5.append(var1);
                  throw new IllegalArgumentException(var5.toString());
               }

               this.decideZlibOrNone = true;
               this.crc = null;
            } else {
               this.inflater = new Inflater();
               this.crc = null;
            }
         } else {
            this.inflater = new Inflater(true);
            this.crc = null;
         }
      } else {
         this.inflater = new Inflater(true);
         this.crc = ByteBufChecksum.wrapChecksum(new CRC32());
      }

      this.dictionary = var2;
   }

   public JdkZlibDecoder(boolean var1) {
      this(ZlibWrapper.GZIP, (byte[])null, var1);
   }

   public JdkZlibDecoder(byte[] var1) {
      this(ZlibWrapper.ZLIB, var1, false);
   }

   private static boolean looksLikeZlib(short var0) {
      boolean var1;
      if ((var0 & 30720) == 30720 && var0 % 31 == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean readGZIPFooter(ByteBuf var1) {
      int var3 = var1.readableBytes();
      int var2 = 0;
      if (var3 < 8) {
         return false;
      } else {
         this.verifyCrc(var1);

         for(var3 = 0; var2 < 4; ++var2) {
            var3 |= var1.readUnsignedByte() << var2 * 8;
         }

         var2 = this.inflater.getTotalOut();
         if (var3 == var2) {
            return true;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Number of bytes mismatch. Expected: ");
            var4.append(var3);
            var4.append(", Got: ");
            var4.append(var2);
            throw new DecompressionException(var4.toString());
         }
      }
   }

   private boolean readGZIPHeader(ByteBuf var1) {
      short var2;
      short var3;
      switch (this.gzipState) {
         case HEADER_START:
            if (var1.readableBytes() < 10) {
               return false;
            }

            var2 = var1.readByte();
            var3 = var1.readByte();
            if (var2 != 31) {
               throw new DecompressionException("Input is not in the GZIP format");
            }

            this.crc.update(var2);
            this.crc.update(var3);
            var2 = var1.readUnsignedByte();
            if (var2 != 8) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Unsupported compression method ");
               var4.append(var2);
               var4.append(" in the GZIP header");
               throw new DecompressionException(var4.toString());
            }

            this.crc.update(var2);
            var2 = var1.readUnsignedByte();
            this.flags = var2;
            this.crc.update(var2);
            if ((this.flags & 224) != 0) {
               throw new DecompressionException("Reserved flags are set in the GZIP header");
            }

            this.crc.update(var1, var1.readerIndex(), 4);
            var1.skipBytes(4);
            this.crc.update(var1.readUnsignedByte());
            this.crc.update(var1.readUnsignedByte());
            this.gzipState = JdkZlibDecoder.GzipState.FLG_READ;
         case FLG_READ:
            if ((this.flags & 4) != 0) {
               if (var1.readableBytes() < 2) {
                  return false;
               }

               var3 = var1.readUnsignedByte();
               var2 = var1.readUnsignedByte();
               this.crc.update(var3);
               this.crc.update(var2);
               this.xlen |= var3 << 8 | var2;
            }

            this.gzipState = JdkZlibDecoder.GzipState.XLEN_READ;
         case XLEN_READ:
            if (this.xlen != -1) {
               if (var1.readableBytes() < this.xlen) {
                  return false;
               }

               this.crc.update(var1, var1.readerIndex(), this.xlen);
               var1.skipBytes(this.xlen);
            }

            this.gzipState = JdkZlibDecoder.GzipState.SKIP_FNAME;
         case SKIP_FNAME:
            if ((this.flags & 8) != 0) {
               if (!var1.isReadable()) {
                  return false;
               }

               do {
                  var2 = var1.readUnsignedByte();
                  this.crc.update(var2);
               } while(var2 != 0 && var1.isReadable());
            }

            this.gzipState = JdkZlibDecoder.GzipState.SKIP_COMMENT;
         case SKIP_COMMENT:
            if ((this.flags & 16) != 0) {
               if (!var1.isReadable()) {
                  return false;
               }

               do {
                  var2 = var1.readUnsignedByte();
                  this.crc.update(var2);
               } while(var2 != 0 && var1.isReadable());
            }

            this.gzipState = JdkZlibDecoder.GzipState.PROCESS_FHCRC;
         case PROCESS_FHCRC:
            break;
         case HEADER_END:
            return true;
         default:
            throw new IllegalStateException();
      }

      if ((this.flags & 2) != 0) {
         if (var1.readableBytes() < 4) {
            return false;
         }

         this.verifyCrc(var1);
      }

      this.crc.reset();
      this.gzipState = JdkZlibDecoder.GzipState.HEADER_END;
      return true;
   }

   private void verifyCrc(ByteBuf var1) {
      long var3 = 0L;

      for(int var2 = 0; var2 < 4; ++var2) {
         var3 |= (long)var1.readUnsignedByte() << var2 * 8;
      }

      long var5 = this.crc.getValue();
      if (var3 != var5) {
         StringBuilder var7 = new StringBuilder();
         var7.append("CRC value mismatch. Expected: ");
         var7.append(var3);
         var7.append(", Got: ");
         var7.append(var5);
         throw new DecompressionException(var7.toString());
      }
   }

   protected void decode(ChannelHandlerContext param1, ByteBuf param2, List<Object> param3) throws Exception {
      // $FF: Couldn't be decompiled
   }

   protected void handlerRemoved0(ChannelHandlerContext var1) throws Exception {
      super.handlerRemoved0(var1);
      Inflater var2 = this.inflater;
      if (var2 != null) {
         var2.end();
      }

   }

   public boolean isClosed() {
      return this.finished;
   }

   private static enum GzipState {
      private static final GzipState[] $VALUES;
      FLG_READ,
      FOOTER_START,
      HEADER_END,
      HEADER_START,
      PROCESS_FHCRC,
      SKIP_COMMENT,
      SKIP_FNAME,
      XLEN_READ;

      static {
         GzipState var1 = new GzipState("HEADER_START", 0);
         HEADER_START = var1;
         GzipState var3 = new GzipState("HEADER_END", 1);
         HEADER_END = var3;
         GzipState var0 = new GzipState("FLG_READ", 2);
         FLG_READ = var0;
         GzipState var7 = new GzipState("XLEN_READ", 3);
         XLEN_READ = var7;
         GzipState var6 = new GzipState("SKIP_FNAME", 4);
         SKIP_FNAME = var6;
         GzipState var4 = new GzipState("SKIP_COMMENT", 5);
         SKIP_COMMENT = var4;
         GzipState var5 = new GzipState("PROCESS_FHCRC", 6);
         PROCESS_FHCRC = var5;
         GzipState var2 = new GzipState("FOOTER_START", 7);
         FOOTER_START = var2;
         $VALUES = new GzipState[]{var1, var3, var0, var7, var6, var4, var5, var2};
      }
   }
}
