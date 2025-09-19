package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public interface Box {
   void getBox(WritableByteChannel var1) throws IOException;

   long getOffset();

   Container getParent();

   long getSize();

   String getType();

   void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException;

   void setParent(Container var1);
}
