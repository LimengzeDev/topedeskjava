package com.airbnb.lottie.network;

public enum FileExtension {
   private static final FileExtension[] $VALUES;
   JSON,
   ZIP;

   public final String extension;

   static {
      FileExtension var1 = new FileExtension("JSON", 0, ".json");
      JSON = var1;
      FileExtension var0 = new FileExtension("ZIP", 1, ".zip");
      ZIP = var0;
      $VALUES = new FileExtension[]{var1, var0};
   }

   private FileExtension(String var3) {
      this.extension = var3;
   }

   public String tempExtension() {
      StringBuilder var1 = new StringBuilder();
      var1.append(".temp");
      var1.append(this.extension);
      return var1.toString();
   }

   public String toString() {
      return this.extension;
   }
}
