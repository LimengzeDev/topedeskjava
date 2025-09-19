package com.google.protobuf;

import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

final class MessageLiteToString {
   private static final String BUILDER_LIST_SUFFIX = "OrBuilderList";
   private static final String BYTES_SUFFIX = "Bytes";
   private static final String LIST_SUFFIX = "List";
   private static final String MAP_SUFFIX = "Map";

   private static final String camelCaseToSnakeCase(String var0) {
      StringBuilder var3 = new StringBuilder();

      for(int var2 = 0; var2 < var0.length(); ++var2) {
         char var1 = var0.charAt(var2);
         if (Character.isUpperCase(var1)) {
            var3.append("_");
         }

         var3.append(Character.toLowerCase(var1));
      }

      return var3.toString();
   }

   private static boolean isDefaultValue(Object var0) {
      boolean var6 = var0 instanceof Boolean;
      boolean var1 = true;
      boolean var5 = true;
      boolean var2 = true;
      boolean var4 = true;
      boolean var3 = true;
      if (var6) {
         return (Boolean)var0 ^ true;
      } else if (var0 instanceof Integer) {
         if ((Integer)var0 == 0) {
            var1 = var3;
         } else {
            var1 = false;
         }

         return var1;
      } else if (var0 instanceof Float) {
         if ((Float)var0 != 0.0F) {
            var1 = false;
         }

         return var1;
      } else if (var0 instanceof Double) {
         if ((Double)var0 == 0.0) {
            var1 = var5;
         } else {
            var1 = false;
         }

         return var1;
      } else if (var0 instanceof String) {
         return var0.equals("");
      } else if (var0 instanceof ByteString) {
         return var0.equals(ByteString.EMPTY);
      } else if (var0 instanceof MessageLite) {
         if (var0 == ((MessageLite)var0).getDefaultInstanceForType()) {
            var1 = var2;
         } else {
            var1 = false;
         }

         return var1;
      } else if (var0 instanceof java.lang.Enum) {
         if (((java.lang.Enum)var0).ordinal() == 0) {
            var1 = var4;
         } else {
            var1 = false;
         }

         return var1;
      } else {
         return false;
      }
   }

   static final void printField(StringBuilder var0, int var1, String var2, Object var3) {
      Iterator var8;
      if (var3 instanceof List) {
         var8 = ((List)var3).iterator();

         while(var8.hasNext()) {
            printField(var0, var1, var2, var8.next());
         }

      } else if (var3 instanceof Map) {
         var8 = ((Map)var3).entrySet().iterator();

         while(var8.hasNext()) {
            printField(var0, var1, var2, (Map.Entry)var8.next());
         }

      } else {
         var0.append('\n');
         byte var5 = 0;
         byte var6 = 0;

         int var4;
         for(var4 = 0; var4 < var1; ++var4) {
            var0.append(' ');
         }

         var0.append(var2);
         if (var3 instanceof String) {
            var0.append(": \"");
            var0.append(TextFormatEscaper.escapeText((String)var3));
            var0.append('"');
         } else if (var3 instanceof ByteString) {
            var0.append(": \"");
            var0.append(TextFormatEscaper.escapeBytes((ByteString)var3));
            var0.append('"');
         } else if (var3 instanceof GeneratedMessageLite) {
            var0.append(" {");
            reflectivePrintWithIndent((GeneratedMessageLite)var3, var0, var1 + 2);
            var0.append("\n");

            for(var4 = var6; var4 < var1; ++var4) {
               var0.append(' ');
            }

            var0.append("}");
         } else if (var3 instanceof Map.Entry) {
            var0.append(" {");
            Map.Entry var7 = (Map.Entry)var3;
            var4 = var1 + 2;
            printField(var0, var4, "key", var7.getKey());
            printField(var0, var4, "value", var7.getValue());
            var0.append("\n");

            for(var4 = var5; var4 < var1; ++var4) {
               var0.append(' ');
            }

            var0.append("}");
         } else {
            var0.append(": ");
            var0.append(var3.toString());
         }

      }
   }

   private static void reflectivePrintWithIndent(MessageLite var0, StringBuilder var1, int var2) {
      HashMap var9 = new HashMap();
      HashMap var10 = new HashMap();
      TreeSet var8 = new TreeSet();
      java.lang.reflect.Method[] var7 = var0.getClass().getDeclaredMethods();
      int var4 = var7.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         java.lang.reflect.Method var11 = var7[var3];
         var10.put(var11.getName(), var11);
         if (var11.getParameterTypes().length == 0) {
            var9.put(var11.getName(), var11);
            if (var11.getName().startsWith("get")) {
               var8.add(var11.getName());
            }
         }
      }

      Iterator var23 = var8.iterator();

      while(var23.hasNext()) {
         String var16 = (String)var23.next();
         String var15;
         if (var16.startsWith("get")) {
            var15 = var16.substring(3);
         } else {
            var15 = var16;
         }

         boolean var6 = var15.endsWith("List");
         boolean var5 = true;
         StringBuilder var12;
         java.lang.reflect.Method var24;
         if (var6 && !var15.endsWith("OrBuilderList") && !var15.equals("List")) {
            var12 = new StringBuilder();
            var12.append(var15.substring(0, 1).toLowerCase());
            var12.append(var15.substring(1, var15.length() - 4));
            String var13 = var12.toString();
            var24 = (java.lang.reflect.Method)var9.get(var16);
            if (var24 != null && var24.getReturnType().equals(List.class)) {
               printField(var1, var2, camelCaseToSnakeCase(var13), GeneratedMessageLite.invokeOrDie(var24, var0));
               continue;
            }
         }

         if (var15.endsWith("Map") && !var15.equals("Map")) {
            var12 = new StringBuilder();
            var12.append(var15.substring(0, 1).toLowerCase());
            var12.append(var15.substring(1, var15.length() - 3));
            String var25 = var12.toString();
            java.lang.reflect.Method var19 = (java.lang.reflect.Method)var9.get(var16);
            if (var19 != null && var19.getReturnType().equals(Map.class) && !var19.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(var19.getModifiers())) {
               printField(var1, var2, camelCaseToSnakeCase(var25), GeneratedMessageLite.invokeOrDie(var19, var0));
               continue;
            }
         }

         StringBuilder var20 = new StringBuilder();
         var20.append("set");
         var20.append(var15);
         if ((java.lang.reflect.Method)var10.get(var20.toString()) != null) {
            if (var15.endsWith("Bytes")) {
               var20 = new StringBuilder();
               var20.append("get");
               var20.append(var15.substring(0, var15.length() - 5));
               if (var9.containsKey(var20.toString())) {
                  continue;
               }
            }

            var20 = new StringBuilder();
            var20.append(var15.substring(0, 1).toLowerCase());
            var20.append(var15.substring(1));
            var16 = var20.toString();
            var12 = new StringBuilder();
            var12.append("get");
            var12.append(var15);
            var24 = (java.lang.reflect.Method)var9.get(var12.toString());
            StringBuilder var26 = new StringBuilder();
            var26.append("has");
            var26.append(var15);
            java.lang.reflect.Method var17 = (java.lang.reflect.Method)var9.get(var26.toString());
            if (var24 != null) {
               Object var27 = GeneratedMessageLite.invokeOrDie(var24, var0);
               if (var17 == null) {
                  if (isDefaultValue(var27)) {
                     var5 = false;
                  }
               } else {
                  var5 = (Boolean)GeneratedMessageLite.invokeOrDie(var17, var0);
               }

               if (var5) {
                  printField(var1, var2, camelCaseToSnakeCase(var16), var27);
               }
            }
         }
      }

      if (var0 instanceof GeneratedMessageLite.ExtendableMessage) {
         Iterator var18 = ((GeneratedMessageLite.ExtendableMessage)var0).extensions.iterator();

         while(var18.hasNext()) {
            Map.Entry var22 = (Map.Entry)var18.next();
            StringBuilder var21 = new StringBuilder();
            var21.append("[");
            var21.append(((GeneratedMessageLite.ExtensionDescriptor)var22.getKey()).getNumber());
            var21.append("]");
            printField(var1, var2, var21.toString(), var22.getValue());
         }
      }

      GeneratedMessageLite var14 = (GeneratedMessageLite)var0;
      if (var14.unknownFields != null) {
         var14.unknownFields.printWithIndent(var1, var2);
      }

   }

   static String toString(MessageLite var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("# ");
      var2.append(var1);
      reflectivePrintWithIndent(var0, var2, 0);
      return var2.toString();
   }
}
