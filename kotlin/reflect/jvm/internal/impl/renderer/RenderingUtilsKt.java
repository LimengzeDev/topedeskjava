package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class RenderingUtilsKt {
   public static final String render(FqNameUnsafe var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var1 = var0.pathSegments();
      Intrinsics.checkNotNullExpressionValue(var1, "pathSegments()");
      return renderFqName(var1);
   }

   public static final String render(Name var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var3;
      if (shouldBeEscaped(var0)) {
         StringBuilder var1 = new StringBuilder();
         var3 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var3, "asString()");
         StringBuilder var2 = new StringBuilder();
         var2.append('`');
         var2.append(var3);
         var1.append(var2.toString());
         var1.append('`');
         var3 = var1.toString();
      } else {
         var3 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var3, "asString()");
      }

      return var3;
   }

   public static final String renderFqName(List<Name> var0) {
      Intrinsics.checkNotNullParameter(var0, "pathSegments");
      StringBuilder var1 = new StringBuilder();

      Name var2;
      for(Iterator var3 = var0.iterator(); var3.hasNext(); var1.append(render(var2))) {
         var2 = (Name)var3.next();
         if (var1.length() > 0) {
            var1.append(".");
         }
      }

      String var4 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
      return var4;
   }

   private static final boolean shouldBeEscaped(Name var0) {
      String var6 = var0.asString();
      Intrinsics.checkNotNullExpressionValue(var6, "asString()");
      boolean var5 = KeywordStringsGenerated.KEYWORDS.contains(var6);
      boolean var4 = false;
      if (!var5) {
         CharSequence var7 = (CharSequence)var6;
         int var2 = 0;

         boolean var8;
         while(true) {
            if (var2 >= var7.length()) {
               var8 = false;
               break;
            }

            char var1 = var7.charAt(var2);
            boolean var3;
            if (!Character.isLetterOrDigit(var1) && var1 != '_') {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               var8 = true;
               break;
            }

            ++var2;
         }

         if (!var8) {
            return var4;
         }
      }

      var4 = true;
      return var4;
   }
}
