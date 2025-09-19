package com.squareup.kotlinpoet;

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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\\\n\u0000\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\b\u0004\u001a\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0000\u001a/\u0010\u0017\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u001c\"\u00020\u001aH\u0000¢\u0006\u0002\u0010\u001d\u001a/\u0010\u001e\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00052\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u001c\"\u00020\u001aH\u0000¢\u0006\u0002\u0010\u001d\u001a$\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010#\u001a\u00020\nH\u0000\u001a\f\u0010$\u001a\u00020\n*\u00020\u0007H\u0002\u001a1\u0010%\u001a\u00020\n\"\u0004\b\u0000\u0010&*\b\u0012\u0004\u0012\u0002H&0'2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u0002H&0\u001c\"\u0002H&H\u0000¢\u0006\u0002\u0010)\u001a\f\u0010*\u001a\u00020+*\u00020+H\u0000\u001a\f\u0010,\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\f\u0010-\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\f\u0010.\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\u0016\u0010/\u001a\u00020\u0007*\u00020\u00072\b\b\u0002\u00100\u001a\u00020\nH\u0000\u001a\f\u00101\u001a\u00020\u0007*\u00020\u0007H\u0002\u001a\u0016\u00102\u001a\u00020\u0007*\u00020\u00072\b\b\u0002\u00103\u001a\u00020\u0001H\u0000\u001a\f\u00104\u001a\u00020\u0018*\u00020\u0007H\u0002\u001aW\u00105\u001a\u00020\n\"\u0004\b\u0000\u0010&*\u0002H&2\u0006\u00106\u001a\u0002H&2\u0006\u00107\u001a\u0002H&2\n\b\u0002\u00108\u001a\u0004\u0018\u0001H&2\n\b\u0002\u00109\u001a\u0004\u0018\u0001H&2\n\b\u0002\u0010:\u001a\u0004\u0018\u0001H&2\n\b\u0002\u0010;\u001a\u0004\u0018\u0001H&H\u0000¢\u0006\u0002\u0010<\u001a+\u0010=\u001a\b\u0012\u0004\u0012\u0002H&0\u0005\"\u0010\b\u0000\u0010&\u0018\u0001*\b\u0012\u0004\u0012\u0002H&0>*\b\u0012\u0004\u0012\u0002H&0'H\u0080\b\u001a\u001e\u0010?\u001a\b\u0012\u0004\u0012\u0002H&0@\"\u0004\b\u0000\u0010&*\b\u0012\u0004\u0012\u0002H&0'H\u0000\u001a0\u0010A\u001a\u000e\u0012\u0004\u0012\u0002HC\u0012\u0004\u0012\u0002HD0B\"\u0004\b\u0000\u0010C\"\u0004\b\u0001\u0010D*\u000e\u0012\u0004\u0012\u0002HC\u0012\u0004\u0012\u0002HD0BH\u0000\u001a\u001e\u0010E\u001a\b\u0012\u0004\u0012\u0002H&0\u0005\"\u0004\b\u0000\u0010&*\b\u0012\u0004\u0012\u0002H&0'H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\t\u001a\u00020\n*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\r\u001a\u00020\n*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\f\"\u0018\u0010\u000f\u001a\u00020\n*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f\"\u0018\u0010\u0010\u001a\u00020\n*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0012\u001a\u00020\n*\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\f¨\u0006F"},
   d2 = {"ALLOWED_CHARACTER", "", "IDENTIFIER_REGEX", "Lkotlin/text/Regex;", "ILLEGAL_CHARACTERS_TO_ESCAPE", "", "KEYWORDS", "", "UNDERSCORE_CHARACTER", "allCharactersAreUnderscore", "", "getAllCharactersAreUnderscore", "(Ljava/lang/String;)Z", "hasAllowedCharacters", "getHasAllowedCharacters", "isIdentifier", "isIsoControl", "(C)Z", "isKeyword", "characterLiteralWithoutSingleQuotes", "c", "escapeCharacterLiterals", "s", "requireNoneOf", "", "modifiers", "Lcom/squareup/kotlinpoet/KModifier;", "forbidden", "", "(Ljava/util/Set;[Lcom/squareup/kotlinpoet/KModifier;)V", "requireNoneOrOneOf", "mutuallyExclusive", "stringLiteralWithQuotes", "value", "escapeDollarSign", "isConstantContext", "alreadyEscaped", "containsAnyOf", "T", "", "t", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "ensureEndsWithNewLine", "Lcom/squareup/kotlinpoet/CodeBlock;", "escapeIfAllCharactersAreUnderscore", "escapeIfHasAllowedCharacters", "escapeIfKeyword", "escapeIfNecessary", "validate", "escapeIfNotJavaIdentifier", "escapeSegmentsIfNecessary", "delimiter", "failIfEscapeInvalid", "isOneOf", "t1", "t2", "t3", "t4", "t5", "t6", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "toEnumSet", "", "toImmutableList", "", "toImmutableMap", "", "K", "V", "toImmutableSet", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class UtilKt {
   private static final char ALLOWED_CHARACTER = '$';
   private static final Regex IDENTIFIER_REGEX = new Regex("((\\p{gc=Lu}+|\\p{gc=Ll}+|\\p{gc=Lt}+|\\p{gc=Lm}+|\\p{gc=Lo}+|\\p{gc=Nl}+)+\\d*\\p{gc=Lu}*\\p{gc=Ll}*\\p{gc=Lt}*\\p{gc=Lm}*\\p{gc=Lo}*\\p{gc=Nl}*)|(`[^\n\r`]+`)");
   private static final Set<Character> ILLEGAL_CHARACTERS_TO_ESCAPE = SetsKt.setOf(new Character[]{'.', ';', '[', ']', '/', '<', '>', ':', '\\'});
   private static final Set<String> KEYWORDS = SetsKt.setOf(new String[]{"as", "break", "class", "continue", "do", "else", "false", "for", "fun", "if", "in", "interface", "is", "null", "object", "package", "return", "super", "this", "throw", "true", "try", "typealias", "typeof", "val", "var", "when", "while", "by", "catch", "constructor", "delegate", "dynamic", "field", "file", "finally", "get", "import", "init", "param", "property", "receiver", "set", "setparam", "where", "actual", "abstract", "annotation", "companion", "const", "crossinline", "data", "enum", "expect", "external", "final", "infix", "inline", "inner", "internal", "lateinit", "noinline", "open", "operator", "out", "override", "private", "protected", "public", "reified", "sealed", "suspend", "tailrec", "value", "vararg", "header", "impl", "yield"});
   private static final char UNDERSCORE_CHARACTER = '_';

   private static final boolean alreadyEscaped(String var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (StringsKt.startsWith$default(var0, "`", false, 2, (Object)null)) {
         var1 = var2;
         if (StringsKt.endsWith$default(var0, "`", false, 2, (Object)null)) {
            var1 = true;
         }
      }

      return var1;
   }

   public static final String characterLiteralWithoutSingleQuotes(char var0) {
      String var1;
      if (var0 == '\b') {
         var1 = "\\b";
      } else if (var0 == '\t') {
         var1 = "\\t";
      } else if (var0 == '\n') {
         var1 = "\\n";
      } else if (var0 == '\r') {
         var1 = "\\r";
      } else if (var0 == '"') {
         var1 = "\"";
      } else if (var0 == '\'') {
         var1 = "\\'";
      } else if (var0 == '\\') {
         var1 = "\\\\";
      } else if (isIsoControl(var0)) {
         StringCompanionObject var2 = StringCompanionObject.INSTANCE;
         var1 = String.format("\\u%04x", Arrays.copyOf(new Object[]{Integer.valueOf(var0)}, 1));
         Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
      } else {
         var1 = String.valueOf(var0);
      }

      return var1;
   }

   public static final <T> boolean containsAnyOf(Collection<? extends T> var0, T... var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "t");
      int var3 = var1.length;
      boolean var5 = false;
      int var2 = 0;

      boolean var4;
      while(true) {
         var4 = var5;
         if (var2 >= var3) {
            break;
         }

         if (var0.contains(var1[var2])) {
            var4 = true;
            break;
         }

         ++var2;
      }

      return var4;
   }

   public static final CodeBlock ensureEndsWithNewLine(CodeBlock var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!var0.isEmpty()) {
         CodeBlock.Builder var2 = var0.toBuilder();
         String var5 = (String)CollectionsKt.last(var0.trim$kotlinpoet().getFormatParts$kotlinpoet());
         if (CodeBlock.Companion.isPlaceholder$kotlinpoet(var5) && ((Collection)var2.getArgs$kotlinpoet()).isEmpty() ^ true) {
            Object var3 = CollectionsKt.last(var2.getArgs$kotlinpoet());
            if (var3 instanceof String) {
               List var4 = var2.getArgs$kotlinpoet();
               int var1 = var2.getArgs$kotlinpoet().size();
               StringBuilder var6 = new StringBuilder();
               var6.append(StringsKt.trimEnd((String)var3, new char[]{'\n'}));
               var6.append('\n');
               var4.set(var1 - 1, var6.toString());
            }
         } else {
            var2.getFormatParts$kotlinpoet().set(var2.getFormatParts$kotlinpoet().lastIndexOf(var5), StringsKt.trimEnd(var5, new char[]{'\n'}));
            ((Collection)var2.getFormatParts$kotlinpoet()).add("\n");
         }

         var0 = var2.build();
      }

      return var0;
   }

   public static final String escapeCharacterLiterals(String var0) {
      Intrinsics.checkNotNullParameter(var0, "s");
      StringBuilder var3 = new StringBuilder();
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.append(characterLiteralWithoutSingleQuotes(var0.charAt(var1)));
      }

      var0 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var0, "StringBuilder().apply(builderAction).toString()");
      return var0;
   }

   private static final String escapeIfAllCharactersAreUnderscore(String var0) {
      String var1 = var0;
      if (getAllCharactersAreUnderscore(var0)) {
         var1 = var0;
         if (!alreadyEscaped(var0)) {
            StringBuilder var2 = new StringBuilder();
            var2.append('`');
            var2.append(var0);
            var2.append('`');
            var1 = var2.toString();
         }
      }

      return var1;
   }

   private static final String escapeIfHasAllowedCharacters(String var0) {
      String var1 = var0;
      if (getHasAllowedCharacters(var0)) {
         var1 = var0;
         if (!alreadyEscaped(var0)) {
            StringBuilder var2 = new StringBuilder();
            var2.append('`');
            var2.append(var0);
            var2.append('`');
            var1 = var2.toString();
         }
      }

      return var1;
   }

   private static final String escapeIfKeyword(String var0) {
      String var1 = var0;
      if (isKeyword(var0)) {
         var1 = var0;
         if (!alreadyEscaped(var0)) {
            StringBuilder var2 = new StringBuilder();
            var2.append('`');
            var2.append(var0);
            var2.append('`');
            var1 = var2.toString();
         }
      }

      return var1;
   }

   public static final String escapeIfNecessary(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = escapeIfAllCharactersAreUnderscore(escapeIfHasAllowedCharacters(escapeIfKeyword(escapeIfNotJavaIdentifier(var0))));
      if (var1) {
         failIfEscapeInvalid(var0);
      }

      return var0;
   }

   // $FF: synthetic method
   public static String escapeIfNecessary$default(String var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return escapeIfNecessary(var0, var1);
   }

   private static final String escapeIfNotJavaIdentifier(String var0) {
      String var5;
      if (Character.isJavaIdentifierStart(StringsKt.first((CharSequence)var0))) {
         boolean var2 = true;
         CharSequence var3 = (CharSequence)StringsKt.drop(var0, 1);
         int var1 = 0;

         boolean var4;
         while(true) {
            if (var1 >= var3.length()) {
               var4 = false;
               break;
            }

            if (Character.isJavaIdentifierPart(var3.charAt(var1)) ^ true) {
               var4 = var2;
               break;
            }

            ++var1;
         }

         var5 = var0;
         if (!var4) {
            return var5;
         }
      }

      var5 = var0;
      if (!alreadyEscaped(var0)) {
         StringBuilder var6 = new StringBuilder();
         var6.append('`');
         var6.append(var0);
         var6.append('`');
         var5 = StringsKt.replace$default(var6.toString(), ' ', '·', false, 4, (Object)null);
      }

      return var5;
   }

   public static final String escapeSegmentsIfNecessary(String var0, char var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var3 = (Iterable)StringsKt.split$default((CharSequence)var0, new char[]{var1}, false, 0, 6, (Object)null);
      Collection var5 = (Collection)(new ArrayList());
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         Object var4 = var6.next();
         boolean var2;
         if (((CharSequence)((String)var4)).length() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var5.add(var4);
         }
      }

      return CollectionsKt.joinToString$default((Iterable)((List)var5), (CharSequence)String.valueOf(var1), (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null);
   }

   // $FF: synthetic method
   public static String escapeSegmentsIfNecessary$default(String var0, char var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = '.';
      }

      return escapeSegmentsIfNecessary(var0, var1);
   }

   private static final void failIfEscapeInvalid(String var0) {
      CharSequence var5 = (CharSequence)var0;
      boolean var4 = false;
      int var3 = 0;

      boolean var2;
      while(true) {
         var2 = var4;
         if (var3 >= var5.length()) {
            break;
         }

         char var1 = var5.charAt(var3);
         if (ILLEGAL_CHARACTERS_TO_ESCAPE.contains(var1)) {
            var2 = true;
            break;
         }

         ++var3;
      }

      if (!(var2 ^ true)) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Can't escape identifier ");
         var6.append(var0);
         var6.append(" because it contains illegal characters: ");
         var6.append(CollectionsKt.joinToString$default((Iterable)CollectionsKt.intersect((Iterable)ILLEGAL_CHARACTERS_TO_ESCAPE, (Iterable)StringsKt.toSet(var5)), (CharSequence)"", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null));
         throw new IllegalArgumentException(var6.toString().toString());
      }
   }

   public static final boolean getAllCharactersAreUnderscore(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CharSequence var5 = (CharSequence)var0;
      boolean var4 = false;
      int var1 = 0;

      while(true) {
         int var3 = var5.length();
         boolean var2 = true;
         if (var1 >= var3) {
            var4 = true;
            break;
         }

         if (var5.charAt(var1) != '_') {
            var2 = false;
         }

         if (!var2) {
            break;
         }

         ++var1;
      }

      return var4;
   }

   public static final boolean getHasAllowedCharacters(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CharSequence var5 = (CharSequence)var0;
      boolean var4 = false;
      int var1 = 0;

      boolean var3;
      while(true) {
         var3 = var4;
         if (var1 >= var5.length()) {
            break;
         }

         boolean var2;
         if (var5.charAt(var1) == '$') {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var3 = true;
            break;
         }

         ++var1;
      }

      return var3;
   }

   public static final boolean isIdentifier(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return IDENTIFIER_REGEX.matches((CharSequence)var0);
   }

   private static final boolean isIsoControl(char var0) {
      boolean var3 = true;
      boolean var1;
      if (var0 >= 0 && var0 < ' ') {
         var1 = true;
      } else {
         var1 = false;
      }

      boolean var2 = var3;
      if (!var1) {
         boolean var4;
         if (127 <= var0 && var0 < 160) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   public static final boolean isKeyword(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return KEYWORDS.contains(var0);
   }

   public static final <T> boolean isOneOf(T var0, T var1, T var2, T var3, T var4, T var5, T var6) {
      boolean var7;
      if (!Intrinsics.areEqual(var0, var1) && !Intrinsics.areEqual(var0, var2) && !Intrinsics.areEqual(var0, var3) && !Intrinsics.areEqual(var0, var4) && !Intrinsics.areEqual(var0, var5) && !Intrinsics.areEqual(var0, var6)) {
         var7 = false;
      } else {
         var7 = true;
      }

      return var7;
   }

   // $FF: synthetic method
   public static boolean isOneOf$default(Object var0, Object var1, Object var2, Object var3, Object var4, Object var5, Object var6, int var7, Object var8) {
      if ((var7 & 4) != 0) {
         var3 = null;
      }

      if ((var7 & 8) != 0) {
         var4 = null;
      }

      if ((var7 & 16) != 0) {
         var5 = null;
      }

      if ((var7 & 32) != 0) {
         var6 = null;
      }

      return isOneOf(var0, var1, var2, var3, var4, var5, var6);
   }

   public static final void requireNoneOf(Set<? extends KModifier> var0, KModifier... var1) {
      Intrinsics.checkNotNullParameter(var0, "modifiers");
      Intrinsics.checkNotNullParameter(var1, "forbidden");
      int var4 = var1.length;
      boolean var3 = false;
      int var2 = 0;

      boolean var7;
      while(true) {
         if (var2 >= var4) {
            var7 = true;
            break;
         }

         if (var0.contains(var1[var2])) {
            var7 = var3;
            break;
         }

         ++var2;
      }

      if (!var7) {
         StringBuilder var5 = new StringBuilder();
         var5.append("modifiers ");
         var5.append(var0);
         var5.append(" must contain none of ");
         String var6 = Arrays.toString(var1);
         Intrinsics.checkNotNullExpressionValue(var6, "toString(this)");
         var5.append(var6);
         throw new IllegalArgumentException(var5.toString().toString());
      }
   }

   public static final void requireNoneOrOneOf(Set<? extends KModifier> var0, KModifier... var1) {
      Intrinsics.checkNotNullParameter(var0, "modifiers");
      Intrinsics.checkNotNullParameter(var1, "mutuallyExclusive");
      int var6 = var1.length;
      boolean var5 = false;
      int var4 = 0;

      int var2;
      int var3;
      for(var2 = 0; var4 < var6; var2 = var3) {
         var3 = var2;
         if (var0.contains(var1[var4])) {
            var3 = var2 + 1;
         }

         ++var4;
      }

      boolean var9 = var5;
      if (var2 <= 1) {
         var9 = true;
      }

      if (!var9) {
         StringBuilder var7 = new StringBuilder();
         var7.append("modifiers ");
         var7.append(var0);
         var7.append(" must contain none or only one of ");
         String var8 = Arrays.toString(var1);
         Intrinsics.checkNotNullExpressionValue(var8, "toString(this)");
         var7.append(var8);
         throw new IllegalArgumentException(var7.toString().toString());
      }
   }

   public static final String stringLiteralWithQuotes(String var0, boolean var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "value");
      char var3;
      int var4;
      StringBuilder var6;
      if (!var2 && StringsKt.contains$default((CharSequence)var0, '\n', false, 2, (Object)null)) {
         var6 = new StringBuilder(var0.length() + 32);
         var6.append("\"\"\"\n|");

         for(var4 = 0; var4 < var0.length(); ++var4) {
            var3 = var0.charAt(var4);
            if (StringsKt.regionMatches$default(var0, var4, "\"\"\"", 0, 3, false, 16, (Object)null)) {
               var6.append("\"\"${'\"'}");
               var4 += 2;
            } else if (var3 == '\n') {
               var6.append("\n|");
            } else if (var3 == '$' && var1) {
               var6.append("${'$'}");
            } else {
               var6.append(var3);
            }
         }

         if (!StringsKt.endsWith$default(var0, "\n", false, 2, (Object)null)) {
            var6.append("\n");
         }

         var6.append("\"\"\".trimMargin()");
         var0 = var6.toString();
         Intrinsics.checkNotNullExpressionValue(var0, "result.toString()");
         return var0;
      } else {
         var6 = new StringBuilder(var0.length() + 32);
         if (var1) {
            var6.append('"');
         } else {
            var6.append("\"\"\"");
         }

         int var5 = var0.length();

         for(var4 = 0; var4 < var5; ++var4) {
            var3 = var0.charAt(var4);
            if (var3 == '\'') {
               var6.append("'");
            } else if (var3 == '"' && var1) {
               var6.append("\\\"");
            } else if (var3 == '$' && var1) {
               var6.append("${'$'}");
            } else {
               var6.append(characterLiteralWithoutSingleQuotes(var3));
            }
         }

         if (var1) {
            var6.append('"');
         } else {
            var6.append("\"\"\"");
         }

         var0 = var6.toString();
         Intrinsics.checkNotNullExpressionValue(var0, "result.toString()");
         return var0;
      }
   }

   // $FF: synthetic method
   public static String stringLiteralWithQuotes$default(String var0, boolean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var1 = true;
      }

      if ((var3 & 4) != 0) {
         var2 = false;
      }

      return stringLiteralWithQuotes(var0, var1, var2);
   }

   // $FF: synthetic method
   public static final <T extends Enum<T>> Set<T> toEnumSet(Collection<? extends T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(5, "T");
      return (Set)((Collection)((Set)(new LinkedHashSet())));
   }

   public static final <T> List<T> toImmutableList(Collection<? extends T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var1 = Collections.unmodifiableList((List)(new ArrayList(var0)));
      Intrinsics.checkNotNullExpressionValue(var1, "unmodifiableList(ArrayList(this))");
      return var1;
   }

   public static final <K, V> Map<K, V> toImmutableMap(Map<K, ? extends V> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = Collections.unmodifiableMap((Map)(new LinkedHashMap(var0)));
      Intrinsics.checkNotNullExpressionValue(var0, "unmodifiableMap(LinkedHashMap(this))");
      return var0;
   }

   public static final <T> Set<T> toImmutableSet(Collection<? extends T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Set var1 = Collections.unmodifiableSet((Set)(new LinkedHashSet(var0)));
      Intrinsics.checkNotNullExpressionValue(var1, "unmodifiableSet(LinkedHashSet(this))");
      return var1;
   }
}
