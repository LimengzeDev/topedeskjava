package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

@Descriptor(
   tags = {5}
)
public class DecoderSpecificInfo extends BaseDescriptor {
   byte[] bytes;

   public DecoderSpecificInfo() {
      this.tag = 5;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         DecoderSpecificInfo var2 = (DecoderSpecificInfo)var1;
         return Arrays.equals(this.bytes, var2.bytes);
      } else {
         return false;
      }
   }

   int getContentSize() {
      return this.bytes.length;
   }

   public int hashCode() {
      byte[] var2 = this.bytes;
      int var1;
      if (var2 != null) {
         var1 = Arrays.hashCode(var2);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void parseDetail(ByteBuffer var1) throws IOException {
      byte[] var2 = new byte[var1.remaining()];
      this.bytes = var2;
      var1.get(var2);
   }

   public ByteBuffer serialize() {
      ByteBuffer var1 = ByteBuffer.allocate(this.getSize());
      IsoTypeWriter.writeUInt8(var1, this.tag);
      this.writeSize(var1, this.getContentSize());
      var1.put(this.bytes);
      return (ByteBuffer)var1.rewind();
   }

   public void setData(byte[] var1) {
      this.bytes = var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("DecoderSpecificInfo");
      var2.append("{bytes=");
      byte[] var1 = this.bytes;
      String var3;
      if (var1 == null) {
         var3 = "null";
      } else {
         var3 = Hex.encodeHex(var1);
      }

      var2.append(var3);
      var2.append('}');
      return var2.toString();
   }
}
