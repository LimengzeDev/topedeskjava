package com.mp4parser.streaming;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;

public abstract class WriteOnlyBox implements Box {
   private Container parent;
   private final String type;

   public WriteOnlyBox(String var1) {
      this.type = var1;
   }

   public long getOffset() {
      throw new RuntimeException("It's a´write only box");
   }

   public Container getParent() {
      return this.parent;
   }

   public String getType() {
      return this.type;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      throw new RuntimeException("It's a´write only box");
   }

   public void setParent(Container var1) {
      this.parent = var1;
   }
}
