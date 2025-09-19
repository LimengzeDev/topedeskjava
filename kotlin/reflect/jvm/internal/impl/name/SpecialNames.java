package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

public final class SpecialNames {
   public static final Name ANONYMOUS;
   public static final Name DEFAULT_NAME_FOR_COMPANION_OBJECT;
   public static final Name DESTRUCT;
   public static final Name IMPLICIT_SET_PARAMETER;
   public static final Name INIT;
   public static final SpecialNames INSTANCE = new SpecialNames();
   public static final Name ITERATOR;
   public static final Name LOCAL;
   public static final Name NO_NAME_PROVIDED;
   public static final Name ROOT_PACKAGE;
   public static final Name SAFE_IDENTIFIER_FOR_NO_NAME;
   public static final Name THIS;
   public static final Name UNARY;
   public static final Name UNDERSCORE_FOR_UNUSED_VAR;

   static {
      Name var0 = Name.special("<no name provided>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<no name provided>\")");
      NO_NAME_PROVIDED = var0;
      var0 = Name.special("<root package>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<root package>\")");
      ROOT_PACKAGE = var0;
      var0 = Name.identifier("Companion");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"Companion\")");
      DEFAULT_NAME_FOR_COMPANION_OBJECT = var0;
      var0 = Name.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"no_name_in_P…_4cd0_b7f5_b46aa3cd5d40\")");
      SAFE_IDENTIFIER_FOR_NO_NAME = var0;
      var0 = Name.special("<anonymous>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(ANONYMOUS_STRING)");
      ANONYMOUS = var0;
      var0 = Name.special("<unary>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<unary>\")");
      UNARY = var0;
      var0 = Name.special("<this>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<this>\")");
      THIS = var0;
      var0 = Name.special("<init>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<init>\")");
      INIT = var0;
      var0 = Name.special("<iterator>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<iterator>\")");
      ITERATOR = var0;
      var0 = Name.special("<destruct>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<destruct>\")");
      DESTRUCT = var0;
      var0 = Name.special("<local>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<local>\")");
      LOCAL = var0;
      var0 = Name.special("<unused var>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<unused var>\")");
      UNDERSCORE_FOR_UNUSED_VAR = var0;
      var0 = Name.special("<set-?>");
      Intrinsics.checkNotNullExpressionValue(var0, "special(\"<set-?>\")");
      IMPLICIT_SET_PARAMETER = var0;
   }

   private SpecialNames() {
   }

   @JvmStatic
   public static final Name safeIdentifier(Name var0) {
      if (var0 == null || var0.isSpecial()) {
         var0 = SAFE_IDENTIFIER_FOR_NO_NAME;
      }

      return var0;
   }

   public final boolean isSafeIdentifier(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      String var4 = var1.asString();
      Intrinsics.checkNotNullExpressionValue(var4, "name.asString()");
      int var2 = ((CharSequence)var4).length();
      boolean var3 = true;
      boolean var5;
      if (var2 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!var5 || var1.isSpecial()) {
         var3 = false;
      }

      return var3;
   }
}
