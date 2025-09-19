package org.eclipse.paho.client.mqttv3.persist;

import java.io.File;
import java.io.FilenameFilter;

public class PersistanceFileNameFilter implements FilenameFilter {
   private final String fileExtension;

   public PersistanceFileNameFilter(String var1) {
      this.fileExtension = var1;
   }

   public boolean accept(File var1, String var2) {
      return var2.endsWith(this.fileExtension);
   }
}
