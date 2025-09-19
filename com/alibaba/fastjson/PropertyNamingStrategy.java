package com.alibaba.fastjson;

public enum PropertyNamingStrategy {
   private static final PropertyNamingStrategy[] $VALUES;
   CamelCase,
   KebabCase,
   PascalCase,
   SnakeCase;

   static {
      PropertyNamingStrategy var3 = new PropertyNamingStrategy("CamelCase", 0);
      CamelCase = var3;
      PropertyNamingStrategy var2 = new PropertyNamingStrategy("PascalCase", 1);
      PascalCase = var2;
      PropertyNamingStrategy var0 = new PropertyNamingStrategy("SnakeCase", 2);
      SnakeCase = var0;
      PropertyNamingStrategy var1 = new PropertyNamingStrategy("KebabCase", 3);
      KebabCase = var1;
      $VALUES = new PropertyNamingStrategy[]{var3, var2, var0, var1};
   }

   public String translate(String var1) {
      int var5 = null.$SwitchMap$com$alibaba$fastjson$PropertyNamingStrategy[this.ordinal()];
      int var3 = 0;
      byte var4 = 0;
      char var2;
      StringBuilder var6;
      if (var5 != 1) {
         if (var5 != 2) {
            char[] var7;
            char var8;
            if (var5 != 3) {
               if (var5 != 4) {
                  return var1;
               } else {
                  var8 = var1.charAt(0);
                  if (var8 >= 'A' && var8 <= 'Z') {
                     var7 = var1.toCharArray();
                     var7[0] = (char)(var7[0] + 32);
                     return new String(var7);
                  } else {
                     return var1;
                  }
               }
            } else {
               var8 = var1.charAt(0);
               if (var8 >= 'a' && var8 <= 'z') {
                  var7 = var1.toCharArray();
                  var7[0] = (char)(var7[0] - 32);
                  return new String(var7);
               } else {
                  return var1;
               }
            }
         } else {
            var6 = new StringBuilder();

            for(var3 = var4; var3 < var1.length(); ++var3) {
               var2 = var1.charAt(var3);
               if (var2 >= 'A' && var2 <= 'Z') {
                  var2 = (char)(var2 + 32);
                  if (var3 > 0) {
                     var6.append('-');
                  }

                  var6.append(var2);
               } else {
                  var6.append(var2);
               }
            }

            return var6.toString();
         }
      } else {
         for(var6 = new StringBuilder(); var3 < var1.length(); ++var3) {
            var2 = var1.charAt(var3);
            if (var2 >= 'A' && var2 <= 'Z') {
               var2 = (char)(var2 + 32);
               if (var3 > 0) {
                  var6.append('_');
               }

               var6.append(var2);
            } else {
               var6.append(var2);
            }
         }

         return var6.toString();
      }
   }
}
