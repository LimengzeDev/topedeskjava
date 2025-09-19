package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class FreeBox implements Box {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE = "free";
   ByteBuffer data;
   private long offset;
   private Container parent;
   List<Box> replacers = new LinkedList();

   public FreeBox() {
      this.data = ByteBuffer.wrap(new byte[0]);
   }

   public FreeBox(int var1) {
      this.data = ByteBuffer.allocate(var1);
   }

   public void addAndReplace(Box var1) {
      this.data.position(CastUtils.l2i(var1.getSize()));
      this.data = this.data.slice();
      this.replacers.add(var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         FreeBox var2 = (FreeBox)var1;
         if (this.getData() != null) {
            if (!this.getData().equals(var2.getData())) {
               return false;
            }
         } else if (var2.getData() != null) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      Iterator var2 = this.replacers.iterator();

      while(var2.hasNext()) {
         ((Box)var2.next()).getBox(var1);
      }

      ByteBuffer var3 = ByteBuffer.allocate(8);
      IsoTypeWriter.writeUInt32(var3, (long)(this.data.limit() + 8));
      var3.put("free".getBytes());
      var3.rewind();
      var1.write(var3);
      var3.rewind();
      this.data.rewind();
      var1.write(this.data);
      this.data.rewind();
   }

   public ByteBuffer getData() {
      ByteBuffer var1 = this.data;
      return var1 != null ? (ByteBuffer)var1.duplicate().rewind() : null;
   }

   public long getOffset() {
      return this.offset;
   }

   public Container getParent() {
      return this.parent;
   }

   public long getSize() {
      Iterator var3 = this.replacers.iterator();

      long var1;
      for(var1 = 8L; var3.hasNext(); var1 += ((Box)var3.next()).getSize()) {
      }

      return var1 + (long)this.data.limit();
   }

   public String getType() {
      return "free";
   }

   public int hashCode() {
      ByteBuffer var2 = this.data;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      this.offset = var1.position() - (long)var2.remaining();
      if (var3 > 1048576L) {
         this.data = var1.map(var1.position(), var3);
         var1.position(var1.position() + var3);
      } else {
         var2 = ByteBuffer.allocate(CastUtils.l2i(var3));
         this.data = var2;
         var1.read(var2);
      }

   }

   public void setData(ByteBuffer var1) {
      this.data = var1;
   }

   public void setParent(Container var1) {
      this.parent = var1;
   }
}
