package org.mockito.internal.matchers.text;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.Map;

public class ValuePrinter {
   private ValuePrinter() {
   }

   private static String descriptionOf(Object var0) {
      String var1;
      try {
         var1 = String.valueOf(var0);
         return var1;
      } catch (RuntimeException var3) {
         var1 = var0.getClass().getName();
         String var2 = Integer.toHexString(var0.hashCode());
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("@");
         var4.append(var2);
         return var4.toString();
      }
   }

   public static String print(Object var0) {
      if (var0 == null) {
         return "null";
      } else {
         StringBuilder var1;
         if (var0 instanceof String) {
            String var2 = var0.toString();
            var1 = new StringBuilder();
            var1.append("\"");
            var1.append(var2);
            var1.append("\"");
            return var1.toString();
         } else if (var0 instanceof Character) {
            return printChar((Character)var0);
         } else if (var0 instanceof Long) {
            var1 = new StringBuilder();
            var1.append(var0);
            var1.append("L");
            return var1.toString();
         } else if (var0 instanceof Double) {
            var1 = new StringBuilder();
            var1.append(var0);
            var1.append("d");
            return var1.toString();
         } else if (var0 instanceof Float) {
            var1 = new StringBuilder();
            var1.append(var0);
            var1.append("f");
            return var1.toString();
         } else if (var0 instanceof Short) {
            var1 = new StringBuilder();
            var1.append("(short) ");
            var1.append(var0);
            return var1.toString();
         } else if (var0 instanceof Byte) {
            return String.format("(byte) 0x%02X", (Byte)var0);
         } else if (var0 instanceof Map) {
            return printMap((Map)var0);
         } else if (var0.getClass().isArray()) {
            return printValues("[", ", ", "]", new Iterator<Object>(var0) {
               private int currentIndex;
               final Object val$value;

               {
                  this.val$value = var1;
                  this.currentIndex = 0;
               }

               public boolean hasNext() {
                  boolean var1;
                  if (this.currentIndex < Array.getLength(this.val$value)) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }

               public Object next() {
                  Object var2 = this.val$value;
                  int var1 = this.currentIndex++;
                  return Array.get(var2, var1);
               }

               public void remove() {
                  throw new UnsupportedOperationException("cannot remove items from an array");
               }
            });
         } else {
            return var0 instanceof FormattedText ? ((FormattedText)var0).getText() : descriptionOf(var0);
         }
      }
   }

   private static String printChar(char var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append('\'');
      if (var0 != '\t') {
         if (var0 != '\n') {
            if (var0 != '\r') {
               if (var0 != '"') {
                  var1.append(var0);
               } else {
                  var1.append("\\\"");
               }
            } else {
               var1.append("\\r");
            }
         } else {
            var1.append("\\n");
         }
      } else {
         var1.append("\\t");
      }

      var1.append('\'');
      return var1.toString();
   }

   private static String printMap(Map<?, ?> var0) {
      StringBuilder var1 = new StringBuilder();
      Iterator var3 = var0.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         var1.append(print(var2.getKey()));
         var1.append(" = ");
         var1.append(print(var2.getValue()));
         if (var3.hasNext()) {
            var1.append(", ");
         }
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("{");
      var4.append(var1);
      var4.append("}");
      return var4.toString();
   }

   public static String printValues(String var0, String var1, String var2, Iterator<?> var3) {
      String var4 = var0;
      if (var0 == null) {
         var4 = "(";
      }

      var0 = var1;
      if (var1 == null) {
         var0 = ",";
      }

      var1 = var2;
      if (var2 == null) {
         var1 = ")";
      }

      StringBuilder var5 = new StringBuilder(var4);

      while(var3.hasNext()) {
         var5.append(print(var3.next()));
         if (var3.hasNext()) {
            var5.append(var0);
         }
      }

      var5.append(var1);
      return var5.toString();
   }
}
