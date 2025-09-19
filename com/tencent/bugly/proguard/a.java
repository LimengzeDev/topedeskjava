package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public final class a {
   public static String a(ArrayList<String> var0) {
      StringBuffer var5 = new StringBuffer();
      int var1 = 0;

      while(true) {
         int var2 = var0.size();
         String var4 = "map";
         String var3;
         if (var1 >= var2) {
            Collections.reverse(var0);

            for(var1 = 0; var1 < var0.size(); ++var1) {
               var3 = (String)var0.get(var1);
               StringBuilder var7;
               if (var3.equals("list")) {
                  var2 = var1 - 1;
                  var7 = new StringBuilder("<");
                  var7.append((String)var0.get(var2));
                  var0.set(var2, var7.toString());
                  var7 = new StringBuilder();
                  var7.append((String)var0.get(0));
                  var7.append(">");
                  var0.set(0, var7.toString());
               } else if (var3.equals("map")) {
                  var2 = var1 - 1;
                  var7 = new StringBuilder("<");
                  var7.append((String)var0.get(var2));
                  var7.append(",");
                  var0.set(var2, var7.toString());
                  var7 = new StringBuilder();
                  var7.append((String)var0.get(0));
                  var7.append(">");
                  var0.set(0, var7.toString());
               } else if (var3.equals("Array")) {
                  var2 = var1 - 1;
                  var7 = new StringBuilder("<");
                  var7.append((String)var0.get(var2));
                  var0.set(var2, var7.toString());
                  var7 = new StringBuilder();
                  var7.append((String)var0.get(0));
                  var7.append(">");
                  var0.set(0, var7.toString());
               }
            }

            Collections.reverse(var0);
            Iterator var6 = var0.iterator();

            while(var6.hasNext()) {
               var5.append((String)var6.next());
            }

            return var5.toString();
         }

         var3 = (String)var0.get(var1);
         if (!var3.equals("java.lang.Integer") && !var3.equals("int")) {
            if (!var3.equals("java.lang.Boolean") && !var3.equals("boolean")) {
               if (!var3.equals("java.lang.Byte") && !var3.equals("byte")) {
                  if (!var3.equals("java.lang.Double") && !var3.equals("double")) {
                     if (!var3.equals("java.lang.Float") && !var3.equals("float")) {
                        if (!var3.equals("java.lang.Long") && !var3.equals("long")) {
                           if (!var3.equals("java.lang.Short") && !var3.equals("short")) {
                              if (var3.equals("java.lang.Character")) {
                                 throw new IllegalArgumentException("can not support java.lang.Character");
                              }

                              if (var3.equals("java.lang.String")) {
                                 var3 = "string";
                              } else if (var3.equals("java.util.List")) {
                                 var3 = "list";
                              } else if (var3.equals("java.util.Map")) {
                                 var3 = var4;
                              }
                           } else {
                              var3 = "short";
                           }
                        } else {
                           var3 = "int64";
                        }
                     } else {
                        var3 = "float";
                     }
                  } else {
                     var3 = "double";
                  }
               } else {
                  var3 = "char";
               }
            } else {
               var3 = "bool";
            }
         } else {
            var3 = "int32";
         }

         var0.set(var1, var3);
         ++var1;
      }
   }
}
