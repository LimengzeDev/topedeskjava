package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;
import java.util.Objects;
import java.util.zip.Checksum;
import net.jpountz.lz4.LZ4Factory;
import net.jpountz.lz4.LZ4FastDecompressor;
import net.jpountz.xxhash.XXHashFactory;

public class Lz4FrameDecoder extends ByteToMessageDecoder {
   private int blockType;
   private ByteBufChecksum checksum;
   private int compressedLength;
   private int currentChecksum;
   private State currentState;
   private int decompressedLength;
   private LZ4FastDecompressor decompressor;

   public Lz4FrameDecoder() {
      this(false);
   }

   public Lz4FrameDecoder(LZ4Factory var1, Checksum var2) {
      this.currentState = Lz4FrameDecoder.State.INIT_BLOCK;
      Objects.requireNonNull(var1, "factory");
      this.decompressor = var1.fastDecompressor();
      ByteBufChecksum var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = ByteBufChecksum.wrapChecksum(var2);
      }

      this.checksum = var3;
   }

   public Lz4FrameDecoder(LZ4Factory var1, boolean var2) {
      Checksum var3;
      if (var2) {
         var3 = XXHashFactory.fastestInstance().newStreamingHash32(-1756908916).asChecksum();
      } else {
         var3 = null;
      }

      this(var1, var3);
   }

   public Lz4FrameDecoder(boolean var1) {
      this(LZ4Factory.fastestInstance(), var1);
   }

   protected void decode(ChannelHandlerContext param1, ByteBuf param2, List<Object> param3) throws Exception {
      // $FF: Couldn't be decompiled
   }

   public boolean isClosed() {
      boolean var1;
      if (this.currentState == Lz4FrameDecoder.State.FINISHED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static enum State {
      private static final State[] $VALUES;
      CORRUPTED,
      DECOMPRESS_DATA,
      FINISHED,
      INIT_BLOCK;

      static {
         State var0 = new State("INIT_BLOCK", 0);
         INIT_BLOCK = var0;
         State var1 = new State("DECOMPRESS_DATA", 1);
         DECOMPRESS_DATA = var1;
         State var2 = new State("FINISHED", 2);
         FINISHED = var2;
         State var3 = new State("CORRUPTED", 3);
         CORRUPTED = var3;
         $VALUES = new State[]{var0, var1, var2, var3};
      }
   }
}
