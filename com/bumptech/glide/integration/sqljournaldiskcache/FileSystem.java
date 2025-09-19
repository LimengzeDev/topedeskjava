package com.bumptech.glide.integration.sqljournaldiskcache;

import java.io.File;
import java.io.IOException;

interface FileSystem {
   boolean createNewFile(File var1) throws IOException;

   boolean delete(File var1);

   boolean deleteAll(File var1);

   boolean exists(File var1);

   long getDirectorySize(File var1);

   long length(File var1);

   boolean rename(File var1, File var2);

   boolean setLastModified(File var1, long var2);
}
