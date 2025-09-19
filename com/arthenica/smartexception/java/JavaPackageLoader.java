package com.arthenica.smartexception.java;

import com.arthenica.smartexception.AbstractExceptions;
import com.arthenica.smartexception.PackageLoader;

public class JavaPackageLoader implements PackageLoader {
   public Package getPackage(ClassLoader var1, String var2) {
      return Package.getPackage(AbstractExceptions.packageName(var2));
   }
}
