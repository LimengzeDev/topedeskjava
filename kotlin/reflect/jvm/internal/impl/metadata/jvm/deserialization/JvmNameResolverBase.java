package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.text.StringsKt;

public class JvmNameResolverBase implements NameResolver {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final List<String> PREDEFINED_STRINGS;
   private static final Map<String, Integer> PREDEFINED_STRINGS_MAP;
   private static final String kotlin;
   private final Set<Integer> localNameIndices;
   private final List<JvmProtoBuf.StringTableTypes.Record> records;
   private final String[] strings;

   static {
      String var0 = CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOf(new Character[]{'k', 'o', 't', 'l', 'i', 'n'}), (CharSequence)"", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      kotlin = var0;
      StringBuilder var1 = new StringBuilder();
      var1.append(var0);
      var1.append("/Any");
      String var47 = var1.toString();
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      var2.append("/Nothing");
      String var50 = var2.toString();
      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append("/Unit");
      String var52 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(var0);
      var4.append("/Throwable");
      String var53 = var4.toString();
      StringBuilder var5 = new StringBuilder();
      var5.append(var0);
      var5.append("/Number");
      String var54 = var5.toString();
      StringBuilder var6 = new StringBuilder();
      var6.append(var0);
      var6.append("/Byte");
      String var55 = var6.toString();
      StringBuilder var7 = new StringBuilder();
      var7.append(var0);
      var7.append("/Double");
      String var56 = var7.toString();
      StringBuilder var8 = new StringBuilder();
      var8.append(var0);
      var8.append("/Float");
      String var57 = var8.toString();
      StringBuilder var9 = new StringBuilder();
      var9.append(var0);
      var9.append("/Int");
      String var58 = var9.toString();
      StringBuilder var10 = new StringBuilder();
      var10.append(var0);
      var10.append("/Long");
      String var59 = var10.toString();
      StringBuilder var11 = new StringBuilder();
      var11.append(var0);
      var11.append("/Short");
      String var60 = var11.toString();
      StringBuilder var12 = new StringBuilder();
      var12.append(var0);
      var12.append("/Boolean");
      String var61 = var12.toString();
      StringBuilder var13 = new StringBuilder();
      var13.append(var0);
      var13.append("/Char");
      String var62 = var13.toString();
      StringBuilder var14 = new StringBuilder();
      var14.append(var0);
      var14.append("/CharSequence");
      String var63 = var14.toString();
      StringBuilder var15 = new StringBuilder();
      var15.append(var0);
      var15.append("/String");
      String var64 = var15.toString();
      StringBuilder var16 = new StringBuilder();
      var16.append(var0);
      var16.append("/Comparable");
      String var65 = var16.toString();
      StringBuilder var17 = new StringBuilder();
      var17.append(var0);
      var17.append("/Enum");
      String var66 = var17.toString();
      StringBuilder var18 = new StringBuilder();
      var18.append(var0);
      var18.append("/Array");
      String var67 = var18.toString();
      StringBuilder var19 = new StringBuilder();
      var19.append(var0);
      var19.append("/ByteArray");
      String var68 = var19.toString();
      StringBuilder var20 = new StringBuilder();
      var20.append(var0);
      var20.append("/DoubleArray");
      String var69 = var20.toString();
      StringBuilder var21 = new StringBuilder();
      var21.append(var0);
      var21.append("/FloatArray");
      String var70 = var21.toString();
      StringBuilder var22 = new StringBuilder();
      var22.append(var0);
      var22.append("/IntArray");
      String var71 = var22.toString();
      StringBuilder var23 = new StringBuilder();
      var23.append(var0);
      var23.append("/LongArray");
      String var72 = var23.toString();
      StringBuilder var24 = new StringBuilder();
      var24.append(var0);
      var24.append("/ShortArray");
      String var73 = var24.toString();
      StringBuilder var25 = new StringBuilder();
      var25.append(var0);
      var25.append("/BooleanArray");
      String var74 = var25.toString();
      StringBuilder var26 = new StringBuilder();
      var26.append(var0);
      var26.append("/CharArray");
      String var75 = var26.toString();
      StringBuilder var27 = new StringBuilder();
      var27.append(var0);
      var27.append("/Cloneable");
      String var76 = var27.toString();
      StringBuilder var28 = new StringBuilder();
      var28.append(var0);
      var28.append("/Annotation");
      String var77 = var28.toString();
      StringBuilder var29 = new StringBuilder();
      var29.append(var0);
      var29.append("/collections/Iterable");
      String var78 = var29.toString();
      StringBuilder var30 = new StringBuilder();
      var30.append(var0);
      var30.append("/collections/MutableIterable");
      String var79 = var30.toString();
      StringBuilder var31 = new StringBuilder();
      var31.append(var0);
      var31.append("/collections/Collection");
      String var80 = var31.toString();
      StringBuilder var32 = new StringBuilder();
      var32.append(var0);
      var32.append("/collections/MutableCollection");
      String var81 = var32.toString();
      StringBuilder var33 = new StringBuilder();
      var33.append(var0);
      var33.append("/collections/List");
      String var82 = var33.toString();
      StringBuilder var34 = new StringBuilder();
      var34.append(var0);
      var34.append("/collections/MutableList");
      String var83 = var34.toString();
      StringBuilder var35 = new StringBuilder();
      var35.append(var0);
      var35.append("/collections/Set");
      String var84 = var35.toString();
      StringBuilder var36 = new StringBuilder();
      var36.append(var0);
      var36.append("/collections/MutableSet");
      String var85 = var36.toString();
      StringBuilder var37 = new StringBuilder();
      var37.append(var0);
      var37.append("/collections/Map");
      String var86 = var37.toString();
      StringBuilder var38 = new StringBuilder();
      var38.append(var0);
      var38.append("/collections/MutableMap");
      String var87 = var38.toString();
      StringBuilder var39 = new StringBuilder();
      var39.append(var0);
      var39.append("/collections/Map.Entry");
      String var88 = var39.toString();
      StringBuilder var40 = new StringBuilder();
      var40.append(var0);
      var40.append("/collections/MutableMap.MutableEntry");
      String var89 = var40.toString();
      StringBuilder var41 = new StringBuilder();
      var41.append(var0);
      var41.append("/collections/Iterator");
      String var90 = var41.toString();
      StringBuilder var42 = new StringBuilder();
      var42.append(var0);
      var42.append("/collections/MutableIterator");
      String var91 = var42.toString();
      StringBuilder var43 = new StringBuilder();
      var43.append(var0);
      var43.append("/collections/ListIterator");
      String var44 = var43.toString();
      var43 = new StringBuilder();
      var43.append(var0);
      var43.append("/collections/MutableListIterator");
      List var45 = CollectionsKt.listOf(new String[]{var47, var50, var52, var53, var54, var55, var56, var57, var58, var59, var60, var61, var62, var63, var64, var65, var66, var67, var68, var69, var70, var71, var72, var73, var74, var75, var76, var77, var78, var79, var80, var81, var82, var83, var84, var85, var86, var87, var88, var89, var90, var91, var44, var43.toString()});
      PREDEFINED_STRINGS = var45;
      Iterable var48 = CollectionsKt.withIndex((Iterable)var45);
      Map var46 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var48, 10)), 16)));
      Iterator var49 = var48.iterator();

      while(var49.hasNext()) {
         IndexedValue var51 = (IndexedValue)var49.next();
         var46.put((String)var51.getValue(), var51.getIndex());
      }

      PREDEFINED_STRINGS_MAP = var46;
   }

   public JvmNameResolverBase(String[] var1, Set<Integer> var2, List<JvmProtoBuf.StringTableTypes.Record> var3) {
      Intrinsics.checkNotNullParameter(var1, "strings");
      Intrinsics.checkNotNullParameter(var2, "localNameIndices");
      Intrinsics.checkNotNullParameter(var3, "records");
      super();
      this.strings = var1;
      this.localNameIndices = var2;
      this.records = var3;
   }

   public String getQualifiedClassName(int var1) {
      return this.getString(var1);
   }

   public String getString(int var1) {
      JvmProtoBuf.StringTableTypes.Record var6 = (JvmProtoBuf.StringTableTypes.Record)this.records.get(var1);
      String var4;
      if (var6.hasString()) {
         var4 = var6.getString();
      } else {
         label53: {
            if (var6.hasPredefinedIndex()) {
               List var10 = PREDEFINED_STRINGS;
               int var2 = var10.size();
               int var3 = var6.getPredefinedIndex();
               boolean var9;
               if (var3 >= 0 && var3 < var2) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               if (var9) {
                  var4 = (String)var10.get(var6.getPredefinedIndex());
                  break label53;
               }
            }

            var4 = this.strings[var1];
         }
      }

      String var5 = var4;
      Integer var7;
      if (var6.getSubstringIndexCount() >= 2) {
         List var11 = var6.getSubstringIndexList();
         Intrinsics.checkNotNullExpressionValue(var11, "substringIndexList");
         var7 = (Integer)var11.get(0);
         Integer var8 = (Integer)var11.get(1);
         Intrinsics.checkNotNullExpressionValue(var7, "begin");
         var5 = var4;
         if (var7 >= 0) {
            var1 = var7;
            Intrinsics.checkNotNullExpressionValue(var8, "end");
            var5 = var4;
            if (var1 <= var8) {
               var5 = var4;
               if (var8 <= var4.length()) {
                  Intrinsics.checkNotNullExpressionValue(var4, "string");
                  var5 = var4.substring(var7, var8);
                  Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String…ing(startIndex, endIndex)");
               }
            }
         }
      }

      var4 = var5;
      if (var6.getReplaceCharCount() >= 2) {
         List var14 = var6.getReplaceCharList();
         Intrinsics.checkNotNullExpressionValue(var14, "replaceCharList");
         Integer var12 = (Integer)var14.get(0);
         var7 = (Integer)var14.get(1);
         Intrinsics.checkNotNullExpressionValue(var5, "string");
         var4 = StringsKt.replace$default(var5, (char)var12, (char)var7, false, 4, (Object)null);
      }

      JvmProtoBuf.StringTableTypes.Record.Operation var13 = var6.getOperation();
      JvmProtoBuf.StringTableTypes.Record.Operation var15 = var13;
      if (var13 == null) {
         var15 = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
      }

      var1 = JvmNameResolverBase.WhenMappings.$EnumSwitchMapping$0[var15.ordinal()];
      if (var1 != 2) {
         if (var1 == 3) {
            var5 = var4;
            if (var4.length() >= 2) {
               Intrinsics.checkNotNullExpressionValue(var4, "string");
               var5 = var4.substring(1, var4.length() - 1);
               Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String…ing(startIndex, endIndex)");
            }

            Intrinsics.checkNotNullExpressionValue(var5, "string");
            var4 = StringsKt.replace$default(var5, '$', '.', false, 4, (Object)null);
         }
      } else {
         Intrinsics.checkNotNullExpressionValue(var4, "string");
         var4 = StringsKt.replace$default(var4, '$', '.', false, 4, (Object)null);
      }

      Intrinsics.checkNotNullExpressionValue(var4, "string");
      return var4;
   }

   public boolean isLocalClassName(int var1) {
      return this.localNameIndices.contains(var1);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[JvmProtoBuf.StringTableTypes.Record.Operation.values().length];
         var0[JvmProtoBuf.StringTableTypes.Record.Operation.NONE.ordinal()] = 1;
         var0[JvmProtoBuf.StringTableTypes.Record.Operation.INTERNAL_TO_CLASS_ID.ordinal()] = 2;
         var0[JvmProtoBuf.StringTableTypes.Record.Operation.DESC_TO_CLASS_ID.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
