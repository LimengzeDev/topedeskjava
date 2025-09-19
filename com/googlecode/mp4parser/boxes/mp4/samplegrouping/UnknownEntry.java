package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.Hex;
import java.nio.ByteBuffer;

public class UnknownEntry extends GroupEntry {
   private ByteBuffer content;
   private String type;

   public UnknownEntry(String var1) {
      this.type = var1;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         UnknownEntry var2 = (UnknownEntry)var1;
         ByteBuffer var3 = this.content;
         ByteBuffer var4 = var2.content;
         if (var3 != null) {
            if (!var3.equals(var4)) {
               return false;
            }
         } else if (var4 != null) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      return this.content.duplicate();
   }

   public ByteBuffer getContent() {
      return this.content;
   }

   public String getType() {
      return this.type;
   }

   public int hashCode() {
      ByteBuffer var2 = this.content;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void parse(ByteBuffer var1) {
      this.content = (ByteBuffer)var1.duplicate().rewind();
   }

   public void setContent(ByteBuffer var1) {
      this.content = (ByteBuffer)var1.duplicate().rewind();
   }

   public String toString() {
      ByteBuffer var2 = this.content.duplicate();
      var2.rewind();
      byte[] var1 = new byte[var2.limit()];
      var2.get(var1);
      StringBuilder var3 = new StringBuilder("UnknownEntry{content=");
      var3.append(Hex.encodeHex(var1));
      var3.append('}');
      return var3.toString();
   }
}
