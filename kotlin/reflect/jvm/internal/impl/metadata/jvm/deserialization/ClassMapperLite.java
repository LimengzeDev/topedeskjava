package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class ClassMapperLite {
   public static final ClassMapperLite INSTANCE = new ClassMapperLite();
   private static final String kotlin;
   private static final Map<String, String> map;

   static {
      byte var1 = 0;
      kotlin = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf(new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), (CharSequence)"", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      Map var4 = (Map)(new LinkedHashMap());
      List var5 = CollectionsKt.listOf(new String[]{"Boolean", "Z", "Char", "C", "Byte", "B", "Short", "S", "Int", "I", "Float", "F", "Long", "J", "Double", "D"});
      int var2 = ProgressionUtilKt.getProgressionLastElement(0, var5.size() - 1, 2);
      int var0;
      String var6;
      StringBuilder var7;
      String var13;
      if (var2 >= 0) {
         var0 = 0;

         while(true) {
            var7 = new StringBuilder();
            var6 = kotlin;
            var7.append(var6);
            var7.append('/');
            var7.append((String)var5.get(var0));
            var13 = var7.toString();
            int var3 = var0 + 1;
            var4.put(var13, var5.get(var3));
            var7 = new StringBuilder();
            var7.append(var6);
            var7.append('/');
            var7.append((String)var5.get(var0));
            var7.append("Array");
            var6 = var7.toString();
            var7 = new StringBuilder();
            var7.append('[');
            var7.append((String)var5.get(var3));
            var4.put(var6, var7.toString());
            if (var0 == var2) {
               break;
            }

            var0 += 2;
         }
      }

      StringBuilder var9 = new StringBuilder();
      var9.append(kotlin);
      var9.append("/Unit");
      var4.put(var9.toString(), "V");
      map$lambda-0$add(var4, "Any", "java/lang/Object");
      map$lambda-0$add(var4, "Nothing", "java/lang/Void");
      map$lambda-0$add(var4, "Annotation", "java/lang/annotation/Annotation");
      Iterator var12 = CollectionsKt.listOf(new String[]{"String", "CharSequence", "Throwable", "Cloneable", "Number", "Comparable", "Enum"}).iterator();

      String var10;
      while(var12.hasNext()) {
         var10 = (String)var12.next();
         var7 = new StringBuilder();
         var7.append("java/lang/");
         var7.append(var10);
         map$lambda-0$add(var4, var10, var7.toString());
      }

      Iterator var11 = CollectionsKt.listOf(new String[]{"Iterator", "Collection", "List", "Set", "Map", "ListIterator"}).iterator();

      StringBuilder var8;
      while(var11.hasNext()) {
         var6 = (String)var11.next();
         var7 = new StringBuilder();
         var7.append("collections/");
         var7.append(var6);
         var13 = var7.toString();
         var8 = new StringBuilder();
         var8.append("java/util/");
         var8.append(var6);
         map$lambda-0$add(var4, var13, var8.toString());
         var7 = new StringBuilder();
         var7.append("collections/Mutable");
         var7.append(var6);
         String var15 = var7.toString();
         var7 = new StringBuilder();
         var7.append("java/util/");
         var7.append(var6);
         map$lambda-0$add(var4, var15, var7.toString());
      }

      map$lambda-0$add(var4, "collections/Iterable", "java/lang/Iterable");
      map$lambda-0$add(var4, "collections/MutableIterable", "java/lang/Iterable");
      map$lambda-0$add(var4, "collections/Map.Entry", "java/util/Map$Entry");
      map$lambda-0$add(var4, "collections/MutableMap.MutableEntry", "java/util/Map$Entry");

      for(var0 = var1; var0 < 23; ++var0) {
         var9 = new StringBuilder();
         var9.append("Function");
         var9.append(var0);
         var13 = var9.toString();
         StringBuilder var14 = new StringBuilder();
         var10 = kotlin;
         var14.append(var10);
         var14.append("/jvm/functions/Function");
         var14.append(var0);
         map$lambda-0$add(var4, var13, var14.toString());
         var14 = new StringBuilder();
         var14.append("reflect/KFunction");
         var14.append(var0);
         var13 = var14.toString();
         var14 = new StringBuilder();
         var14.append(var10);
         var14.append("/reflect/KFunction");
         map$lambda-0$add(var4, var13, var14.toString());
      }

      var12 = CollectionsKt.listOf(new String[]{"Char", "Byte", "Short", "Int", "Float", "Long", "Double", "String", "Enum"}).iterator();

      while(var12.hasNext()) {
         var10 = (String)var12.next();
         var7 = new StringBuilder();
         var7.append(var10);
         var7.append(".Companion");
         var13 = var7.toString();
         var8 = new StringBuilder();
         var8.append(kotlin);
         var8.append("/jvm/internal/");
         var8.append(var10);
         var8.append("CompanionObject");
         map$lambda-0$add(var4, var13, var8.toString());
      }

      map = var4;
   }

   private ClassMapperLite() {
   }

   private static final void map$lambda_0$add/* $FF was: map$lambda-0$add*/(Map<String, String> var0, String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(kotlin);
      var3.append('/');
      var3.append(var1);
      var1 = var3.toString();
      var3 = new StringBuilder();
      var3.append('L');
      var3.append(var2);
      var3.append(';');
      var0.put(var1, var3.toString());
   }

   @JvmStatic
   public static final String mapClass(String var0) {
      Intrinsics.checkNotNullParameter(var0, "classId");
      String var2 = (String)map.get(var0);
      String var1 = var2;
      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append('L');
         var3.append(StringsKt.replace$default(var0, '.', '$', false, 4, (Object)null));
         var3.append(';');
         var1 = var3.toString();
      }

      return var1;
   }
}
