package com.getkeepsafe.relinker;

import java.util.Arrays;

public class MissingLibraryException extends RuntimeException {
   public MissingLibraryException(String var1, String[] var2, String[] var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("Could not find '");
      var4.append(var1);
      var4.append("'. Looked for: ");
      var4.append(Arrays.toString(var2));
      var4.append(", but only found: ");
      var4.append(Arrays.toString(var3));
      var4.append(".");
      super(var4.toString());
   }
}
