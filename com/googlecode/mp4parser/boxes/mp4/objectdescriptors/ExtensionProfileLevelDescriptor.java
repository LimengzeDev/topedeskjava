package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import java.io.IOException;
import java.nio.ByteBuffer;

@Descriptor(
   tags = {19}
)
public class ExtensionProfileLevelDescriptor extends BaseDescriptor {
   byte[] bytes;

   public ExtensionProfileLevelDescriptor() {
      this.tag = 19;
   }

   int getContentSize() {
      throw new RuntimeException("Not Implemented");
   }

   public void parseDetail(ByteBuffer var1) throws IOException {
      if (this.getSize() > 0) {
         byte[] var2 = new byte[this.getSize()];
         this.bytes = var2;
         var1.get(var2);
      }

   }

   public ByteBuffer serialize() {
      throw new RuntimeException("Not Implemented");
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("ExtensionDescriptor");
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
