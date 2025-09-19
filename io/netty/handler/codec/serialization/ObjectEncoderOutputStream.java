package io.netty.handler.codec.serialization;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import io.netty.buffer.Unpooled;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.OutputStream;
import java.util.Objects;

public class ObjectEncoderOutputStream extends OutputStream implements ObjectOutput {
   private final int estimatedLength;
   private final DataOutputStream out;

   public ObjectEncoderOutputStream(OutputStream var1) {
      this(var1, 512);
   }

   public ObjectEncoderOutputStream(OutputStream var1, int var2) {
      Objects.requireNonNull(var1, "out");
      if (var2 >= 0) {
         if (var1 instanceof DataOutputStream) {
            this.out = (DataOutputStream)var1;
         } else {
            this.out = new DataOutputStream(var1);
         }

         this.estimatedLength = var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("estimatedLength: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public void close() throws IOException {
      this.out.close();
   }

   public void flush() throws IOException {
      this.out.flush();
   }

   public final int size() {
      return this.out.size();
   }

   public void write(int var1) throws IOException {
      this.out.write(var1);
   }

   public void write(byte[] var1) throws IOException {
      this.out.write(var1);
   }

   public void write(byte[] var1, int var2, int var3) throws IOException {
      this.out.write(var1, var2, var3);
   }

   public final void writeBoolean(boolean var1) throws IOException {
      this.out.writeBoolean(var1);
   }

   public final void writeByte(int var1) throws IOException {
      this.out.writeByte(var1);
   }

   public final void writeBytes(String var1) throws IOException {
      this.out.writeBytes(var1);
   }

   public final void writeChar(int var1) throws IOException {
      this.out.writeChar(var1);
   }

   public final void writeChars(String var1) throws IOException {
      this.out.writeChars(var1);
   }

   public final void writeDouble(double var1) throws IOException {
      this.out.writeDouble(var1);
   }

   public final void writeFloat(float var1) throws IOException {
      this.out.writeFloat(var1);
   }

   public final void writeInt(int var1) throws IOException {
      this.out.writeInt(var1);
   }

   public final void writeLong(long var1) throws IOException {
      this.out.writeLong(var1);
   }

   public void writeObject(Object var1) throws IOException {
      ByteBuf var3 = Unpooled.buffer(this.estimatedLength);

      label145: {
         Throwable var10000;
         label144: {
            boolean var10001;
            CompactObjectOutputStream var4;
            try {
               ByteBufOutputStream var5 = new ByteBufOutputStream(var3);
               var4 = new CompactObjectOutputStream(var5);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label144;
            }

            try {
               var4.writeObject(var1);
               var4.flush();
               break label145;
            } finally {
               label138:
               try {
                  var4.close();
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label138;
               }
            }
         }

         Throwable var24 = var10000;
         var3.release();
         throw var24;
      }

      int var2 = var3.readableBytes();
      this.writeInt(var2);
      var3.getBytes(0, (OutputStream)this, var2);
      var3.release();
   }

   public final void writeShort(int var1) throws IOException {
      this.out.writeShort(var1);
   }

   public final void writeUTF(String var1) throws IOException {
      this.out.writeUTF(var1);
   }
}
