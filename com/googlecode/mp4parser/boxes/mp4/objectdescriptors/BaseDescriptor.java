package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.IsoTypeReader;
import java.io.IOException;
import java.nio.ByteBuffer;

@Descriptor(
   tags = {0}
)
public abstract class BaseDescriptor {
   static final boolean $assertionsDisabled = false;
   int sizeBytes;
   int sizeOfInstance;
   int tag;

   abstract int getContentSize();

   public int getSize() {
      return this.getContentSize() + this.getSizeSize() + 1;
   }

   public int getSizeSize() {
      int var2 = this.getContentSize();

      int var1;
      for(var1 = 0; var2 > 0 || var1 < this.sizeBytes; ++var1) {
         var2 >>>= 7;
      }

      return var1;
   }

   public int getTag() {
      return this.tag;
   }

   public final void parse(int var1, ByteBuffer var2) throws IOException {
      this.tag = var1;
      var1 = IsoTypeReader.readUInt8(var2);
      this.sizeOfInstance = var1 & 127;

      int var3;
      for(var3 = 1; var1 >>> 7 == 1; this.sizeOfInstance = this.sizeOfInstance << 7 | var1 & 127) {
         var1 = IsoTypeReader.readUInt8(var2);
         ++var3;
      }

      this.sizeBytes = var3;
      ByteBuffer var4 = var2.slice();
      var4.limit(this.sizeOfInstance);
      this.parseDetail(var4);
      var2.position(var2.position() + this.sizeOfInstance);
   }

   public abstract void parseDetail(ByteBuffer var1) throws IOException;

   public abstract ByteBuffer serialize();

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BaseDescriptor");
      var1.append("{tag=");
      var1.append(this.tag);
      var1.append(", sizeOfInstance=");
      var1.append(this.sizeOfInstance);
      var1.append('}');
      return var1.toString();
   }

   public void writeSize(ByteBuffer var1, int var2) {
      int var4 = var1.position();

      for(int var3 = 0; var2 > 0 || var3 < this.sizeBytes; var2 >>>= 7) {
         ++var3;
         if (var2 > 0) {
            var1.put(this.getSizeSize() + var4 - var3, (byte)(var2 & 127));
         } else {
            var1.put(this.getSizeSize() + var4 - var3, (byte)-128);
         }
      }

      var1.position(var4 + this.getSizeSize());
   }
}
