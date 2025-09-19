package com.google.thirdparty.publicsuffix;

public enum PublicSuffixType {
   private static final PublicSuffixType[] $VALUES;
   PRIVATE,
   REGISTRY;

   private final char innerNodeCode;
   private final char leafNodeCode;

   static {
      PublicSuffixType var0 = new PublicSuffixType("PRIVATE", 0, ':', ',');
      PRIVATE = var0;
      PublicSuffixType var1 = new PublicSuffixType("REGISTRY", 1, '!', '?');
      REGISTRY = var1;
      $VALUES = new PublicSuffixType[]{var0, var1};
   }

   private PublicSuffixType(char var3, char var4) {
      this.innerNodeCode = var3;
      this.leafNodeCode = var4;
   }

   static PublicSuffixType fromCode(char var0) {
      PublicSuffixType[] var3 = values();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         PublicSuffixType var4 = var3[var1];
         if (var4.getInnerNodeCode() == var0 || var4.getLeafNodeCode() == var0) {
            return var4;
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("No enum corresponding to given code: ");
      var5.append(var0);
      throw new IllegalArgumentException(var5.toString());
   }

   static PublicSuffixType fromIsPrivate(boolean var0) {
      PublicSuffixType var1;
      if (var0) {
         var1 = PRIVATE;
      } else {
         var1 = REGISTRY;
      }

      return var1;
   }

   char getInnerNodeCode() {
      return this.innerNodeCode;
   }

   char getLeafNodeCode() {
      return this.leafNodeCode;
   }
}
