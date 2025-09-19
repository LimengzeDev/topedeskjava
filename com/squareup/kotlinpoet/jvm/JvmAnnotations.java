package com.squareup.kotlinpoet.jvm;

import com.squareup.kotlinpoet.AnnotationSpec;
import com.squareup.kotlinpoet.FileSpec;
import com.squareup.kotlinpoet.FunSpec;
import com.squareup.kotlinpoet.PropertySpec;
import com.squareup.kotlinpoet.TypeName;
import com.squareup.kotlinpoet.TypeNames;
import com.squareup.kotlinpoet.TypeSpec;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmDefault;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmMultifileClass;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmRecord;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.JvmWildcard;
import kotlin.jvm.Strictfp;
import kotlin.jvm.Synchronized;
import kotlin.jvm.Throws;
import kotlin.jvm.Transient;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0005H\u0007\u001a\f\u0010\u0004\u001a\u00020\u0006*\u00020\u0006H\u0007\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0006\u001a\n\u0010\b\u001a\u00020\t*\u00020\t\u001a\n\u0010\n\u001a\u00020\u000b*\u00020\u000b\u001a\u0012\u0010\f\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e\u001a\u0012\u0010\f\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e\u001a\n\u0010\u000f\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0010\u001a\u00020\t*\u00020\t\u001a\n\u0010\u0011\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0011\u001a\u00020\u0006*\u00020\u0006\u001a\u0014\u0010\u0012\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u001a\u0014\u0010\u0012\u001a\u00020\u0006*\u00020\u00062\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u001a\u0014\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u001a\u0014\u0010\u0012\u001a\u00020\t*\u00020\t2\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u001a\n\u0010\u0014\u001a\u00020\u0013*\u00020\u0013\u001a\n\u0010\u0015\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0016\u001a\u00020\u0005*\u00020\u0005\u001a#\u0010\u0017\u001a\u00020\u0005*\u00020\u00052\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u0019\"\u00020\u0013¢\u0006\u0002\u0010\u001a\u001a#\u0010\u0017\u001a\u00020\u0005*\u00020\u00052\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u0019\"\u00020\u001b¢\u0006\u0002\u0010\u001c\u001a3\u0010\u0017\u001a\u00020\u0005*\u00020\u00052\"\u0010\u0018\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d0\u0019\"\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d¢\u0006\u0002\u0010\u001f\u001a\u0018\u0010\u0017\u001a\u00020\u0005*\u00020\u00052\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130 \u001a\n\u0010!\u001a\u00020\u0006*\u00020\u0006\u001a\n\u0010\"\u001a\u00020\u0006*\u00020\u0006¨\u0006#"},
   d2 = {"jvmSuppressWildcardsAnnotation", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "suppress", "", "jvmDefault", "Lcom/squareup/kotlinpoet/FunSpec$Builder;", "Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "jvmField", "jvmInline", "Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "jvmMultifileClass", "Lcom/squareup/kotlinpoet/FileSpec$Builder;", "jvmName", "name", "", "jvmOverloads", "jvmRecord", "jvmStatic", "jvmSuppressWildcards", "Lcom/squareup/kotlinpoet/TypeName;", "jvmWildcard", "strictfp", "synchronized", "throws", "exceptionClasses", "", "(Lcom/squareup/kotlinpoet/FunSpec$Builder;[Lcom/squareup/kotlinpoet/TypeName;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "Ljava/lang/reflect/Type;", "(Lcom/squareup/kotlinpoet/FunSpec$Builder;[Ljava/lang/reflect/Type;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "Lkotlin/reflect/KClass;", "", "(Lcom/squareup/kotlinpoet/FunSpec$Builder;[Lkotlin/reflect/KClass;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "", "transient", "volatile", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class JvmAnnotations {
   @Deprecated(
      message = "'JvmDefault' is deprecated. Switch to new -Xjvm-default modes: `all` or `all-compatibility`"
   )
   public static final FunSpec.Builder jvmDefault(FunSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmDefault.class));
   }

   @Deprecated(
      message = "'JvmDefault' is deprecated. Switch to new -Xjvm-default modes: `all` or `all-compatibility`"
   )
   public static final PropertySpec.Builder jvmDefault(PropertySpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmDefault.class));
   }

   public static final PropertySpec.Builder jvmField(PropertySpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmField.class));
   }

   public static final TypeSpec.Builder jvmInline(TypeSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmInline.class));
   }

   public static final FileSpec.Builder jvmMultifileClass(FileSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(JvmMultifileClass.class)).useSiteTarget(AnnotationSpec.UseSiteTarget.FILE).build());
   }

   public static final FileSpec.Builder jvmName(FileSpec.Builder var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      return var0.addAnnotation(AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(JvmName.class)).useSiteTarget(AnnotationSpec.UseSiteTarget.FILE).addMember("%S", var1).build());
   }

   public static final FunSpec.Builder jvmName(FunSpec.Builder var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      if (FunSpec.Companion.isConstructor$kotlinpoet(var0.getName$kotlinpoet()) ^ true) {
         var0.addAnnotation(AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(JvmName.class)).addMember("%S", var1).build());
         return var0;
      } else {
         throw new IllegalStateException("Can't apply @JvmName to a constructor!".toString());
      }
   }

   public static final FunSpec.Builder jvmOverloads(FunSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!(FunSpec.Companion.isAccessor$kotlinpoet(var0.getName$kotlinpoet()) ^ true)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Can't apply @JvmOverloads to a ");
         String var2;
         if (Intrinsics.areEqual(var0.getName$kotlinpoet(), "get()")) {
            var2 = "getter!";
         } else {
            var2 = "setter!";
         }

         var1.append(var2);
         throw new IllegalStateException(var1.toString().toString());
      } else {
         var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmOverloads.class));
         return var0;
      }
   }

   public static final TypeSpec.Builder jvmRecord(TypeSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmRecord.class));
   }

   public static final FunSpec.Builder jvmStatic(FunSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (FunSpec.Companion.isConstructor$kotlinpoet(var0.getName$kotlinpoet()) ^ true) {
         var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmStatic.class));
         return var0;
      } else {
         throw new IllegalStateException("Can't apply @JvmStatic to a constructor!".toString());
      }
   }

   public static final PropertySpec.Builder jvmStatic(PropertySpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(JvmStatic.class));
   }

   public static final FunSpec.Builder jvmSuppressWildcards(FunSpec.Builder var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (FunSpec.Companion.isConstructor$kotlinpoet(var0.getName$kotlinpoet()) ^ true) {
         if (!(FunSpec.Companion.isAccessor$kotlinpoet(var0.getName$kotlinpoet()) ^ true)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Can't apply @JvmSuppressWildcards to a ");
            String var3;
            if (Intrinsics.areEqual(var0.getName$kotlinpoet(), "get()")) {
               var3 = "getter!";
            } else {
               var3 = "setter!";
            }

            var2.append(var3);
            throw new IllegalStateException(var2.toString().toString());
         } else {
            var0.addAnnotation(jvmSuppressWildcardsAnnotation(var1));
            return var0;
         }
      } else {
         throw new IllegalStateException("Can't apply @JvmSuppressWildcards to a constructor!".toString());
      }
   }

   public static final PropertySpec.Builder jvmSuppressWildcards(PropertySpec.Builder var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(jvmSuppressWildcardsAnnotation(var1));
   }

   public static final TypeName jvmSuppressWildcards(TypeName var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeName.copy$default(var0, false, CollectionsKt.plus((Collection)var0.getAnnotations(), jvmSuppressWildcardsAnnotation(var1)), 1, (Object)null);
   }

   public static final TypeSpec.Builder jvmSuppressWildcards(TypeSpec.Builder var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(jvmSuppressWildcardsAnnotation(var1));
   }

   // $FF: synthetic method
   public static FunSpec.Builder jvmSuppressWildcards$default(FunSpec.Builder var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return jvmSuppressWildcards(var0, var1);
   }

   // $FF: synthetic method
   public static PropertySpec.Builder jvmSuppressWildcards$default(PropertySpec.Builder var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return jvmSuppressWildcards(var0, var1);
   }

   // $FF: synthetic method
   public static TypeName jvmSuppressWildcards$default(TypeName var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return jvmSuppressWildcards(var0, var1);
   }

   // $FF: synthetic method
   public static TypeSpec.Builder jvmSuppressWildcards$default(TypeSpec.Builder var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return jvmSuppressWildcards(var0, var1);
   }

   private static final AnnotationSpec jvmSuppressWildcardsAnnotation(boolean var0) {
      AnnotationSpec.Builder var1 = AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(JvmSuppressWildcards.class));
      if (!var0) {
         var1.addMember("suppress = false");
      }

      return var1.build();
   }

   // $FF: synthetic method
   static AnnotationSpec jvmSuppressWildcardsAnnotation$default(boolean var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = true;
      }

      return jvmSuppressWildcardsAnnotation(var0);
   }

   public static final TypeName jvmWildcard(TypeName var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeName.copy$default(var0, false, CollectionsKt.plus((Collection)var0.getAnnotations(), AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(JvmWildcard.class)).build()), 1, (Object)null);
   }

   public static final FunSpec.Builder strictfp(FunSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(Strictfp.class));
   }

   public static final FunSpec.Builder synchronized(FunSpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (FunSpec.Companion.isConstructor$kotlinpoet(var0.getName$kotlinpoet()) ^ true) {
         var0.addAnnotation(Reflection.getOrCreateKotlinClass(Synchronized.class));
         return var0;
      } else {
         throw new IllegalStateException("Can't apply @Synchronized to a constructor!".toString());
      }
   }

   public static final FunSpec.Builder throws(FunSpec.Builder var0, Iterable<? extends TypeName> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "exceptionClasses");
      AnnotationSpec.Builder var2 = AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(Throws.class));
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.addMember("%T::class", (TypeName)var3.next());
      }

      return var0.addAnnotation(var2.build());
   }

   public static final FunSpec.Builder throws(FunSpec.Builder var0, TypeName... var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "exceptionClasses");
      return throws(var0, (Iterable)ArraysKt.toList(var1));
   }

   public static final FunSpec.Builder throws(FunSpec.Builder var0, Type... var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "exceptionClasses");
      Collection var4 = (Collection)(new ArrayList(var1.length));
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(TypeNames.get(var1[var2]));
      }

      return throws(var0, (Iterable)((List)var4));
   }

   public static final FunSpec.Builder throws(FunSpec.Builder var0, KClass<? extends Throwable>... var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "exceptionClasses");
      Collection var4 = (Collection)(new ArrayList(var1.length));
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(TypeNames.get(var1[var2]));
      }

      return throws(var0, (Iterable)((List)var4));
   }

   public static final PropertySpec.Builder transient(PropertySpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(Transient.class));
   }

   public static final PropertySpec.Builder volatile(PropertySpec.Builder var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.addAnnotation(Reflection.getOrCreateKotlinClass(Volatile.class));
   }
}
