package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class FqNamesUtilKt {
   public static final <V> V findValueForMostSpecificFqname(FqName var0, Map<FqName, ? extends V> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "values");
      Map var6 = (Map)(new LinkedHashMap());
      Iterator var8 = var1.entrySet().iterator();

      while(true) {
         boolean var5 = var8.hasNext();
         boolean var3 = true;
         Map.Entry var7;
         if (!var5) {
            var5 = var6.isEmpty();
            var7 = null;
            if (var5 ^ true) {
               var1 = var6;
            } else {
               var1 = null;
            }

            if (var1 == null) {
               return null;
            } else {
               Iterator var9 = ((Iterable)var1.entrySet()).iterator();
               Object var12;
               if (!var9.hasNext()) {
                  var12 = null;
               } else {
                  var12 = var9.next();
                  if (var9.hasNext()) {
                     int var13 = tail((FqName)((Map.Entry)var12).getKey(), var0).asString().length();
                     Object var16 = var12;

                     do {
                        Object var17 = var9.next();
                        int var4 = tail((FqName)((Map.Entry)var17).getKey(), var0).asString().length();
                        var12 = var16;
                        int var14 = var13;
                        if (var13 > var4) {
                           var12 = var17;
                           var14 = var4;
                        }

                        var16 = var12;
                        var13 = var14;
                     } while(var9.hasNext());
                  }
               }

               Map.Entry var15 = (Map.Entry)var12;
               Object var10 = var7;
               if (var15 != null) {
                  var10 = var15.getValue();
               }

               return var10;
            }
         }

         var7 = (Map.Entry)var8.next();
         FqName var11 = (FqName)var7.getKey();
         boolean var2 = var3;
         if (!Intrinsics.areEqual(var0, var11)) {
            if (isChildOf(var0, var11)) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         if (var2) {
            var6.put(var7.getKey(), var7.getValue());
         }
      }
   }

   public static final boolean isChildOf(FqName var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "packageName");
      return Intrinsics.areEqual(parentOrNull(var0), var1);
   }

   private static final boolean isSubpackageOf(String var0, String var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (StringsKt.startsWith$default(var0, var1, false, 2, (Object)null)) {
         var2 = var3;
         if (var0.charAt(var1.length()) == '.') {
            var2 = true;
         }
      }

      return var2;
   }

   public static final boolean isSubpackageOf(FqName var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "packageName");
      boolean var3 = Intrinsics.areEqual(var0, var1);
      boolean var2 = true;
      if (!var3 && !var1.isRoot()) {
         String var4 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var4, "this.asString()");
         String var5 = var1.asString();
         Intrinsics.checkNotNullExpressionValue(var5, "packageName.asString()");
         var2 = isSubpackageOf(var4, var5);
      }

      return var2;
   }

   public static final boolean isValidJavaFqName(String var0) {
      boolean var4 = false;
      if (var0 == null) {
         return false;
      } else {
         State var5 = State.BEGINNING;

         for(int var2 = 0; var2 < var0.length(); ++var2) {
            char var1 = var0.charAt(var2);
            int var3 = FqNamesUtilKt.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
            if (var3 != 1 && var3 != 2) {
               if (var3 == 3) {
                  if (var1 == '.') {
                     var5 = State.AFTER_DOT;
                  } else if (!Character.isJavaIdentifierPart(var1)) {
                     return false;
                  }
               }
            } else {
               if (!Character.isJavaIdentifierPart(var1)) {
                  return false;
               }

               var5 = State.MIDDLE;
            }
         }

         if (var5 != State.AFTER_DOT) {
            var4 = true;
         }

         return var4;
      }
   }

   public static final FqName parentOrNull(FqName var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isRoot()) {
         var0 = null;
      } else {
         var0 = var0.parent();
      }

      return var0;
   }

   public static final FqName tail(FqName var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "prefix");
      FqName var2 = var0;
      if (isSubpackageOf(var0, var1)) {
         if (var1.isRoot()) {
            var2 = var0;
         } else if (Intrinsics.areEqual(var0, var1)) {
            var2 = FqName.ROOT;
            Intrinsics.checkNotNullExpressionValue(var2, "ROOT");
         } else {
            String var3 = var0.asString();
            Intrinsics.checkNotNullExpressionValue(var3, "asString()");
            var3 = var3.substring(var1.asString().length() + 1);
            Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).substring(startIndex)");
            var2 = new FqName(var3);
         }
      }

      return var2;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[State.values().length];
         var0[State.BEGINNING.ordinal()] = 1;
         var0[State.AFTER_DOT.ordinal()] = 2;
         var0[State.MIDDLE.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
