package com.googlecode.mp4parser;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.util.logging.Logger;

public class Version {
   private static final Logger LOG;
   public static final String VERSION;

   static {
      Class var0 = Version.class;
      LOG = Logger.getLogger(var0.getName());
      LineNumberReader var2 = new LineNumberReader(new InputStreamReader(var0.getResourceAsStream("/version.txt")));

      String var3;
      try {
         var3 = var2.readLine();
      } catch (IOException var1) {
         LOG.warning(var1.getMessage());
         var3 = "unknown";
      }

      VERSION = var3;
   }
}
