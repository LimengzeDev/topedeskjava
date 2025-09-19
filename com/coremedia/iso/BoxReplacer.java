package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.util.Path;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class BoxReplacer {
   static final boolean $assertionsDisabled = false;

   public static void replace(Map<String, Box> var0, File var1) throws IOException {
      IsoFile var4 = new IsoFile(new FileDataSourceImpl((new RandomAccessFile(var1, "r")).getChannel()));
      HashMap var2 = new HashMap();
      HashMap var3 = new HashMap();
      Iterator var6 = var0.entrySet().iterator();

      Box var7;
      while(var6.hasNext()) {
         Map.Entry var5 = (Map.Entry)var6.next();
         var7 = Path.getPath(var4, (String)var5.getKey());
         var2.put(Path.createPath(var7), (Box)var5.getValue());
         var3.put(Path.createPath(var7), var7.getOffset());
      }

      var4.close();
      FileChannel var8 = (new RandomAccessFile(var1, "rw")).getChannel();
      Iterator var9 = var2.keySet().iterator();

      while(var9.hasNext()) {
         String var10 = (String)var9.next();
         var7 = (Box)var2.get(var10);
         var8.position((Long)var3.get(var10));
         var7.getBox(var8);
      }

      var8.close();
   }
}
