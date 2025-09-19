package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class UserDataBox extends AbstractContainerBox {
   public static final String TYPE = "udta";

   public UserDataBox() {
      super("udta");
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      super.getBox(var1);
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      super.parse(var1, var2, var3, var5);
   }
}
