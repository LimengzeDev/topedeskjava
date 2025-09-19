package org.eclipse.paho.client.mqttv3.persist;

import java.io.File;
import java.io.FileFilter;

public class PersistanceFileFilter implements FileFilter {
   private final String fileExtension;

   public PersistanceFileFilter(String var1) {
      this.fileExtension = var1;
   }

   public boolean accept(File var1) {
      return var1.getName().endsWith(this.fileExtension);
   }
}
