package com.squareup.kotlinpoet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001.B+\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0007\"\u00020\u0004¢\u0006\u0002\u0010\bB\u000f\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0007\"\u00020\u0004¢\u0006\u0002\u0010\nB\u001d\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\u0010\fBI\b\u0000\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b\u0012\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u0004\u0012\u00020\u00150\u0013¢\u0006\u0002\u0010\u0016J\u0011\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0000H\u0096\u0002J\u0006\u0010!\u001a\u00020\"J6\u0010#\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b2\u0016\u0010\u0012\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0016J\u0015\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020%H\u0010¢\u0006\u0002\b'J\b\u0010(\u001a\u0004\u0018\u00010\u0000J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u0006\u0010,\u001a\u00020\u0004J\u0006\u0010-\u001a\u00020\u0000R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006/"},
   d2 = {"Lcom/squareup/kotlinpoet/ClassName;", "Lcom/squareup/kotlinpoet/TypeName;", "", "packageName", "", "simpleName", "simpleNames", "", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", "(Ljava/lang/String;)V", "(Ljava/lang/String;[Ljava/lang/String;)V", "", "(Ljava/lang/String;Ljava/util/List;)V", "names", "nullable", "", "annotations", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "tags", "", "Lkotlin/reflect/KClass;", "", "(Ljava/util/List;ZLjava/util/List;Ljava/util/Map;)V", "canonicalName", "getCanonicalName", "()Ljava/lang/String;", "getPackageName", "getSimpleName", "getSimpleNames", "()Ljava/util/List;", "compareTo", "", "other", "constructorReference", "Lcom/squareup/kotlinpoet/CodeBlock;", "copy", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "out", "emit$kotlinpoet", "enclosingClassName", "nestedClass", "name", "peerClass", "reflectionName", "topLevelClassName", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClassName extends TypeName implements Comparable<ClassName> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String canonicalName;
   private final List<String> names;

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Simple names must not be empty. Did you forget an argument?",
      replaceWith = @ReplaceWith(
   expression = "ClassName(packageName, TODO())",
   imports = {}
)
   )
   public ClassName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      this(var1, CollectionsKt.emptyList());
   }

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = ""
   )
   public ClassName(String var1, String var2, String... var3) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "simpleName");
      Intrinsics.checkNotNullParameter(var3, "simpleNames");
      SpreadBuilder var4 = new SpreadBuilder(3);
      var4.add(var1);
      var4.add(var2);
      var4.addSpread(var3);
      this(CollectionsKt.listOf(var4.toArray(new String[var4.size()])), false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
   }

   public ClassName(String var1, List<String> var2) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "simpleNames");
      boolean var4 = true;
      List var6 = CollectionsKt.mutableListOf(new String[]{var1});
      Collection var5 = (Collection)var2;
      var6.addAll(var5);
      this(var6, false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
      if (!(var5.isEmpty() ^ true)) {
         throw new IllegalArgumentException("simpleNames must not be empty".toString());
      } else {
         Iterable var7 = (Iterable)var2;
         boolean var3;
         if (var7 instanceof Collection && ((Collection)var7).isEmpty()) {
            var3 = var4;
         } else {
            Iterator var8 = var7.iterator();

            while(true) {
               var3 = var4;
               if (!var8.hasNext()) {
                  break;
               }

               if (((CharSequence)((String)var8.next())).length() == 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var3 = false;
                  break;
               }
            }
         }

         if (!var3) {
            StringBuilder var9 = new StringBuilder();
            var9.append("simpleNames must not contain empty items: ");
            var9.append(var2);
            throw new IllegalArgumentException(var9.toString().toString());
         }
      }
   }

   public ClassName(String var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "simpleNames");
      SpreadBuilder var7 = new SpreadBuilder(2);
      var7.add(var1);
      var7.addSpread(var2);
      this(CollectionsKt.listOf(var7.toArray(new String[var7.size()])), false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
      int var3 = var2.length;
      boolean var5 = false;
      boolean var10;
      if (var3 == 0) {
         var10 = true;
      } else {
         var10 = false;
      }

      if (!(var10 ^ true)) {
         throw new IllegalArgumentException("simpleNames must not be empty".toString());
      } else {
         int var6 = var2.length;
         var3 = 0;

         while(true) {
            if (var3 >= var6) {
               var10 = true;
               break;
            }

            boolean var4;
            if (((CharSequence)var2[var3]).length() == 0) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               var10 = var5;
               break;
            }

            ++var3;
         }

         if (!var10) {
            StringBuilder var8 = new StringBuilder();
            var8.append("simpleNames must not contain empty items: ");
            String var9 = Arrays.toString(var2);
            Intrinsics.checkNotNullExpressionValue(var9, "toString(this)");
            var8.append(var9);
            throw new IllegalArgumentException(var8.toString().toString());
         }
      }
   }

   public ClassName(List<String> var1, boolean var2, List<AnnotationSpec> var3, Map<KClass<?>, ? extends Object> var4) {
      Intrinsics.checkNotNullParameter(var1, "names");
      Intrinsics.checkNotNullParameter(var3, "annotations");
      Intrinsics.checkNotNullParameter(var4, "tags");
      super(var2, var3, new TagMap(var4), (DefaultConstructorMarker)null);
      this.names = UtilKt.toImmutableList((Collection)var1);
      boolean var5 = false;
      if (((CharSequence)var1.get(0)).length() == 0) {
         var5 = true;
      }

      String var6;
      if (var5) {
         var6 = CollectionsKt.joinToString$default((Iterable)var1.subList(1, var1.size()), (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      } else {
         var6 = CollectionsKt.joinToString$default((Iterable)var1, (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      }

      this.canonicalName = var6;
   }

   // $FF: synthetic method
   public ClassName(List var1, boolean var2, List var3, Map var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = false;
      }

      if ((var5 & 4) != 0) {
         var3 = CollectionsKt.emptyList();
      }

      if ((var5 & 8) != 0) {
         var4 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4);
   }

   @JvmStatic
   public static final ClassName bestGuess(String var0) {
      return Companion.bestGuess(var0);
   }

   public int compareTo(ClassName var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      return this.canonicalName.compareTo(var1.canonicalName);
   }

   public final CodeBlock constructorReference() {
      ClassName var1 = this.enclosingClassName();
      CodeBlock var2;
      if (var1 != null) {
         var2 = CodeBlock.Companion.of("%T::%N", var1, this.getSimpleName());
      } else {
         var2 = CodeBlock.Companion.of("::%T", this);
      }

      return var2;
   }

   public ClassName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "tags");
      return new ClassName(this.names, var1, var2, var3);
   }

   public CodeWriter emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      return CodeWriter.emit$default(var1, UtilKt.escapeSegmentsIfNecessary$default(var1.lookupName(this), '\u0000', 1, (Object)null), false, 2, (Object)null);
   }

   public final ClassName enclosingClassName() {
      ClassName var2;
      if (this.names.size() != 2) {
         List var1 = this.names;
         var2 = new ClassName(var1.subList(0, var1.size() - 1), false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
      } else {
         var2 = null;
      }

      return var2;
   }

   public final String getCanonicalName() {
      return this.canonicalName;
   }

   public final String getPackageName() {
      return (String)this.names.get(0);
   }

   public final String getSimpleName() {
      List var1 = this.names;
      return (String)var1.get(var1.size() - 1);
   }

   public final List<String> getSimpleNames() {
      List var1 = this.names;
      return var1.subList(1, var1.size());
   }

   public final ClassName nestedClass(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return new ClassName(CollectionsKt.plus((Collection)this.names, var1), false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
   }

   public final ClassName peerClass(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      List var2 = CollectionsKt.toMutableList((Collection)this.names);
      var2.set(var2.size() - 1, var1);
      return new ClassName(var2, false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
   }

   public final String reflectionName() {
      String var2;
      if (this.names.size() == 2) {
         boolean var1;
         if (((CharSequence)this.getPackageName()).length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var2 = (String)this.names.get(1);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(this.getPackageName());
            var5.append('.');
            var5.append((String)this.names.get(1));
            var2 = var5.toString();
         }

         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.topLevelClassName().canonicalName);
         Iterator var4 = this.getSimpleNames().subList(1, this.getSimpleNames().size()).iterator();

         while(var4.hasNext()) {
            var2 = (String)var4.next();
            var3.append('$');
            var3.append(var2);
         }

         var2 = var3.toString();
         Intrinsics.checkNotNullExpressionValue(var2, "StringBuilder().apply(builderAction).toString()");
         return var2;
      }
   }

   public final ClassName topLevelClassName() {
      return new ClassName(this.names.subList(0, 2), false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"},
      d2 = {"Lcom/squareup/kotlinpoet/ClassName$Companion;", "", "()V", "bestGuess", "Lcom/squareup/kotlinpoet/ClassName;", "classNameString", "", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final ClassName bestGuess(String var1) {
         Intrinsics.checkNotNullParameter(var1, "classNameString");
         List var8 = (List)(new ArrayList());
         boolean var3 = false;
         int var2 = 0;

         while(true) {
            int var4 = var1.length();
            boolean var5 = true;
            StringBuilder var6;
            boolean var10;
            if (var2 >= var4 || !Character.isLowerCase(var1.codePointAt(var2))) {
               Collection var7 = (Collection)var8;
               String var11;
               if (var2 != 0) {
                  var11 = var1.substring(0, var2 - 1);
                  Intrinsics.checkNotNullExpressionValue(var11, "this as java.lang.String…ing(startIndex, endIndex)");
               } else {
                  var11 = "";
               }

               var7.add(var11);
               var11 = var1.substring(var2);
               Intrinsics.checkNotNullExpressionValue(var11, "this as java.lang.String).substring(startIndex)");
               Iterator var9 = StringsKt.split$default((CharSequence)var11, new char[]{'.'}, false, 0, 6, (Object)null).iterator();

               while(var9.hasNext()) {
                  var11 = (String)var9.next();
                  if (((CharSequence)var11).length() > 0) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  if (var10 && Character.isUpperCase(var11.codePointAt(0))) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  if (!var10) {
                     var6 = new StringBuilder();
                     var6.append("couldn't make a guess for ");
                     var6.append(var1);
                     throw new IllegalArgumentException(var6.toString().toString());
                  }

                  var7.add(var11);
               }

               var10 = var3;
               if (var8.size() >= 2) {
                  var10 = true;
               }

               if (var10) {
                  return new ClassName(var8, false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
               } else {
                  var6 = new StringBuilder();
                  var6.append("couldn't make a guess for ");
                  var6.append(var1);
                  throw new IllegalArgumentException(var6.toString().toString());
               }
            }

            var4 = StringsKt.indexOf$default((CharSequence)var1, '.', var2, false, 4, (Object)null) + 1;
            if (var4 != 0) {
               var10 = var5;
            } else {
               var10 = false;
            }

            if (!var10) {
               var6 = new StringBuilder();
               var6.append("couldn't make a guess for ");
               var6.append(var1);
               throw new IllegalArgumentException(var6.toString().toString());
            }

            var2 = var4;
         }
      }
   }
}
