package net.bytebuddy.jar.asm.signature;

public class SignatureReader {
   private final String signatureValue;

   public SignatureReader(String var1) {
      this.signatureValue = var1;
   }

   private static int parseType(String var0, int var1, SignatureVisitor var2) {
      int var5 = var1 + 1;
      char var3 = var0.charAt(var1);
      if (var3 != 'F') {
         if (var3 == 'L') {
            int var7 = var5;
            boolean var4 = false;
            boolean var6 = false;
            var1 = var5;

            while(true) {
               while(true) {
                  label66:
                  while(true) {
                     var5 = var1 + 1;
                     char var9 = var0.charAt(var1);
                     String var8;
                     if (var9 != '.' && var9 != ';') {
                        if (var9 == '<') {
                           var8 = var0.substring(var7, var5 - 1);
                           if (var6) {
                              var2.visitInnerClassType(var8);
                           } else {
                              var2.visitClassType(var8);
                           }

                           var1 = var5;

                           while(true) {
                              while(true) {
                                 while(true) {
                                    var3 = var0.charAt(var1);
                                    if (var3 == '>') {
                                       var4 = true;
                                       continue label66;
                                    }

                                    if (var3 != '*') {
                                       if (var3 != '+' && var3 != '-') {
                                          var1 = parseType(var0, var1, var2.visitTypeArgument('='));
                                       } else {
                                          var1 = parseType(var0, var1 + 1, var2.visitTypeArgument(var3));
                                       }
                                    } else {
                                       ++var1;
                                       var2.visitTypeArgument();
                                    }
                                 }
                              }
                           }
                        } else {
                           var1 = var5;
                        }
                     } else {
                        if (!var4) {
                           var8 = var0.substring(var7, var5 - 1);
                           if (var6) {
                              var2.visitInnerClassType(var8);
                           } else {
                              var2.visitClassType(var8);
                           }
                        }

                        if (var9 == ';') {
                           var2.visitEnd();
                           return var5;
                        }

                        var1 = var5;
                        var7 = var5;
                        var4 = false;
                        var6 = true;
                     }
                  }
               }
            }
         }

         if (var3 != 'V' && var3 != 'I' && var3 != 'J' && var3 != 'S') {
            if (var3 == 'T') {
               var1 = var0.indexOf(59, var5);
               var2.visitTypeVariable(var0.substring(var5, var1));
               return var1 + 1;
            }

            if (var3 != 'Z') {
               if (var3 == '[') {
                  return parseType(var0, var5, var2.visitArrayType());
               }

               switch (var3) {
                  case 'B':
                  case 'C':
                  case 'D':
                     break;
                  default:
                     throw new IllegalArgumentException();
               }
            }
         }
      }

      var2.visitBaseType(var3);
      return var5;
   }

   public void accept(SignatureVisitor var1) {
      String var6 = this.signatureValue;
      int var4 = var6.length();
      int var3 = 0;
      int var2;
      if (var6.charAt(0) == '<') {
         var2 = 2;

         char var5;
         do {
            label48: {
               var3 = var6.indexOf(58, var2);
               var1.visitFormalTypeParameter(var6.substring(var2 - 1, var3));
               ++var3;
               var5 = var6.charAt(var3);
               if (var5 != 'L' && var5 != '[') {
                  var2 = var3;
                  if (var5 != 'T') {
                     break label48;
                  }
               }

               var2 = parseType(var6, var3, var1.visitClassBound());
            }

            while(true) {
               var3 = var2 + 1;
               var5 = var6.charAt(var2);
               if (var5 != ':') {
                  var2 = var3;
                  break;
               }

               var2 = parseType(var6, var3, var1.visitInterfaceBound());
            }
         } while(var5 != '>');
      }

      if (var6.charAt(var3) == '(') {
         for(var2 = var3 + 1; var6.charAt(var2) != ')'; var2 = parseType(var6, var2, var1.visitParameterType())) {
         }

         for(var2 = parseType(var6, var2 + 1, var1.visitReturnType()); var2 < var4; var2 = parseType(var6, var2 + 1, var1.visitExceptionType())) {
         }
      } else {
         for(var2 = parseType(var6, var3, var1.visitSuperclass()); var2 < var4; var2 = parseType(var6, var2, var1.visitInterface())) {
         }
      }

   }

   public void acceptType(SignatureVisitor var1) {
      parseType(this.signatureValue, 0, var1);
   }
}
