package com.squareup.javapoet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Modifier;

final class Util {
   static final Modifier DEFAULT;

   static {
      Modifier var0;
      try {
         var0 = Modifier.valueOf("DEFAULT");
      } catch (IllegalArgumentException var1) {
         var0 = null;
      }

      DEFAULT = var0;
   }

   private Util() {
   }

   static String characterLiteralWithoutSingleQuotes(char var0) {
      if (var0 != '\f') {
         if (var0 != '\r') {
            if (var0 != '"') {
               if (var0 != '\'') {
                  if (var0 != '\\') {
                     switch (var0) {
                        case '\b':
                           return "\\b";
                        case '\t':
                           return "\\t";
                        case '\n':
                           return "\\n";
                        default:
                           String var1;
                           if (Character.isISOControl(var0)) {
                              var1 = String.format("\\u%04x", Integer.valueOf(var0));
                           } else {
                              var1 = Character.toString(var0);
                           }

                           return var1;
                     }
                  } else {
                     return "\\\\";
                  }
               } else {
                  return "\\'";
               }
            } else {
               return "\"";
            }
         } else {
            return "\\r";
         }
      } else {
         return "\\f";
      }
   }

   static void checkArgument(boolean var0, String var1, Object... var2) {
      if (!var0) {
         throw new IllegalArgumentException(String.format(var1, var2));
      }
   }

   static <T> T checkNotNull(T var0, String var1, Object... var2) {
      if (var0 != null) {
         return var0;
      } else {
         throw new NullPointerException(String.format(var1, var2));
      }
   }

   static void checkState(boolean var0, String var1, Object... var2) {
      if (!var0) {
         throw new IllegalStateException(String.format(var1, var2));
      }
   }

   static boolean hasDefaultModifier(Collection<Modifier> var0) {
      Modifier var2 = DEFAULT;
      boolean var1;
      if (var2 != null && var0.contains(var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static <T> List<T> immutableList(Collection<T> var0) {
      return Collections.unmodifiableList(new ArrayList(var0));
   }

   static <K, V> Map<K, V> immutableMap(Map<K, V> var0) {
      return Collections.unmodifiableMap(new LinkedHashMap(var0));
   }

   static <K, V> Map<K, List<V>> immutableMultimap(Map<K, List<V>> var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      Iterator var2 = var0.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         if (!((List)var3.getValue()).isEmpty()) {
            var1.put(var3.getKey(), immutableList((Collection)var3.getValue()));
         }
      }

      return Collections.unmodifiableMap(var1);
   }

   static <T> Set<T> immutableSet(Collection<T> var0) {
      return Collections.unmodifiableSet(new LinkedHashSet(var0));
   }

   static String join(String var0, List<String> var1) {
      if (var1.isEmpty()) {
         return "";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append((String)var1.get(0));

         for(int var2 = 1; var2 < var1.size(); ++var2) {
            var3.append(var0);
            var3.append((String)var1.get(var2));
         }

         return var3.toString();
      }
   }

   static void requireExactlyOneOf(Set<Modifier> var0, Modifier... var1) {
      int var5 = var1.length;
      int var2 = 0;

      int var3;
      int var4;
      for(var3 = 0; var2 < var5; var3 = var4) {
         Modifier var7 = var1[var2];
         if (var7 == null && DEFAULT == null) {
            var4 = var3;
         } else {
            var4 = var3;
            if (var0.contains(var7)) {
               var4 = var3 + 1;
            }
         }

         ++var2;
      }

      boolean var6;
      if (var3 == 1) {
         var6 = true;
      } else {
         var6 = false;
      }

      checkArgument(var6, "modifiers %s must contain one of %s", var0, Arrays.toString(var1));
   }

   static String stringLiteralWithDoubleQuotes(String var0, String var1) {
      StringBuilder var4 = new StringBuilder(var0.length() + 2);
      var4.append('"');

      for(int var3 = 0; var3 < var0.length(); ++var3) {
         char var2 = var0.charAt(var3);
         if (var2 == '\'') {
            var4.append("'");
         } else if (var2 == '"') {
            var4.append("\\\"");
         } else {
            var4.append(characterLiteralWithoutSingleQuotes(var2));
            if (var2 == '\n' && var3 + 1 < var0.length()) {
               var4.append("\"\n");
               var4.append(var1);
               var4.append(var1);
               var4.append("+ \"");
            }
         }
      }

      var4.append('"');
      return var4.toString();
   }

   static <T> Set<T> union(Set<T> var0, Set<T> var1) {
      LinkedHashSet var2 = new LinkedHashSet();
      var2.addAll(var0);
      var2.addAll(var1);
      return var2;
   }
}
