package io.netty.channel;

import io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.nio.channels.WritableByteChannel;

public interface FileRegion extends ReferenceCounted {
   long count();

   long position();

   FileRegion retain();

   FileRegion retain(int var1);

   FileRegion touch();

   FileRegion touch(Object var1);

   long transferTo(WritableByteChannel var1, long var2) throws IOException;

   @Deprecated
   long transfered();

   long transferred();
}
