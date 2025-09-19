package com.squareup.javapoet;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import javax.lang.model.SourceVersion;

public final class NameAllocator implements Cloneable {
   private final Set<String> allocatedNames;
   private final Map<Object, String> tagToName;

   public NameAllocator() {
      this(new LinkedHashSet(), new LinkedHashMap());
   }

   private NameAllocator(LinkedHashSet<String> var1, LinkedHashMap<Object, String> var2) {
      this.allocatedNames = var1;
      this.tagToName = var2;
   }

   public static String toJavaIdentifier(String var0) {
      StringBuilder var4 = new StringBuilder();

      int var3;
      for(int var1 = 0; var1 < var0.length(); var1 += Character.charCount(var3)) {
         var3 = var0.codePointAt(var1);
         if (var1 == 0 && !Character.isJavaIdentifierStart(var3) && Character.isJavaIdentifierPart(var3)) {
            var4.append("_");
         }

         int var2;
         if (Character.isJavaIdentifierPart(var3)) {
            var2 = var3;
         } else {
            var2 = 95;
         }

         var4.appendCodePoint(var2);
      }

      return var4.toString();
   }

   public NameAllocator clone() {
      return new NameAllocator(new LinkedHashSet(this.allocatedNames), new LinkedHashMap(this.tagToName));
   }

   public String get(Object var1) {
      String var2 = (String)this.tagToName.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("unknown tag: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public String newName(String var1) {
      return this.newName(var1, UUID.randomUUID().toString());
   }

   public String newName(String var1, Object var2) {
      Util.checkNotNull(var1, "suggestion");
      Util.checkNotNull(var2, "tag");

      StringBuilder var3;
      for(var1 = toJavaIdentifier(var1); SourceVersion.isKeyword(var1) || !this.allocatedNames.add(var1); var1 = var3.toString()) {
         var3 = new StringBuilder();
         var3.append(var1);
         var3.append("_");
      }

      String var5 = (String)this.tagToName.put(var2, var1);
      if (var5 == null) {
         return var1;
      } else {
         this.tagToName.put(var2, var5);
         StringBuilder var4 = new StringBuilder();
         var4.append("tag ");
         var4.append(var2);
         var4.append(" cannot be used for both '");
         var4.append(var5);
         var4.append("' and '");
         var4.append(var1);
         var4.append("'");
         throw new IllegalArgumentException(var4.toString());
      }
   }
}
