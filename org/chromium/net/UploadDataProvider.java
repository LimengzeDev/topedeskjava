package org.chromium.net;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

public abstract class UploadDataProvider implements Closeable {
   public void close() throws IOException {
   }

   public abstract long getLength() throws IOException;

   public abstract void read(UploadDataSink var1, ByteBuffer var2) throws IOException;

   public abstract void rewind(UploadDataSink var1) throws IOException;
}
