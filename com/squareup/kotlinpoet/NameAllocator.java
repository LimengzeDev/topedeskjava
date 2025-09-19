package com.squareup.kotlinpoet;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B)\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020\u0000J\u0011\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0001H\u0086\u0002J\u001a\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/squareup/kotlinpoet/NameAllocator;", "", "()V", "allocatedNames", "", "", "tagToName", "", "(Ljava/util/Set;Ljava/util/Map;)V", "copy", "get", "tag", "newName", "suggestion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NameAllocator {
   private final Set<String> allocatedNames;
   private final Map<Object, String> tagToName;

   public NameAllocator() {
      this((Set)(new LinkedHashSet()), (Map)(new LinkedHashMap()));
   }

   private NameAllocator(Set<String> var1, Map<Object, String> var2) {
      this.allocatedNames = var1;
      this.tagToName = var2;
   }

   // $FF: synthetic method
   public static String newName$default(NameAllocator var0, String var1, Object var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = UUID.randomUUID().toString();
         Intrinsics.checkNotNullExpressionValue(var2, "randomUUID().toString()");
      }

      return var0.newName(var1, var2);
   }

   public final NameAllocator copy() {
      return new NameAllocator(CollectionsKt.toMutableSet((Iterable)this.allocatedNames), MapsKt.toMutableMap(this.tagToName));
   }

   public final String get(Object var1) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Object var2 = this.tagToName.get(var1);
      if (var2 != null) {
         return (String)var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("unknown tag: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   public final String newName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "suggestion");
      return newName$default(this, var1, (Object)null, 2, (Object)null);
   }

   public final String newName(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "suggestion");
      Intrinsics.checkNotNullParameter(var2, "tag");

      StringBuilder var3;
      for(var1 = NameAllocatorKt.access$toJavaIdentifier(var1); UtilKt.isKeyword(var1) || !this.allocatedNames.add(var1); var1 = var3.toString()) {
         var3 = new StringBuilder();
         var3.append(var1);
         var3.append('_');
      }

      String var4 = (String)this.tagToName.put(var2, var1);
      if (var4 == null) {
         return var1;
      } else {
         this.tagToName.put(var2, var4);
         var3 = new StringBuilder();
         var3.append("tag ");
         var3.append(var2);
         var3.append(" cannot be used for both '");
         var3.append(var4);
         var3.append("' and '");
         var3.append(var1);
         var3.append('\'');
         throw new IllegalArgumentException(var3.toString());
      }
   }
}
