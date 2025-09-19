package com.squareup.kotlinpoet;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.type.TypeMirror;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

@Metadata(
   d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u00104\u001a\u000205\"\u0006\b\u0000\u00106\u0018\u0001H\u0086\b\u001a\u0011\u00107\u001a\u000205*\u000208H\u0007¢\u0006\u0002\b9\u001a\u0011\u00107\u001a\u000205*\u00020:H\u0007¢\u0006\u0002\b9\u001a\u0015\u00107\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030;H\u0007¢\u0006\u0002\b9\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0003\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0007\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\b\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\t\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\n\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\f\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\r\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000e\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0011\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0012\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0013\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0014\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0015\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0016\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0017\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0018\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0019\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001a\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001b\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001c\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001d\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001e\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u001f\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010 \u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010!\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\"\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010#\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010$\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010%\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010&\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010'\u001a\u00020(8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010)\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010*\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010+\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010,\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010-\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010.\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010/\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u00100\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u00101\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u00102\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u00103\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006<"},
   d2 = {"ANNOTATION", "Lcom/squareup/kotlinpoet/ClassName;", "ANY", "ARRAY", "BOOLEAN", "BOOLEAN_ARRAY", "BYTE", "BYTE_ARRAY", "CHAR", "CHAR_ARRAY", "CHAR_SEQUENCE", "COLLECTION", "COMPARABLE", "DOUBLE", "DOUBLE_ARRAY", "DYNAMIC", "Lcom/squareup/kotlinpoet/Dynamic;", "ENUM", "FLOAT", "FLOAT_ARRAY", "INT", "INT_ARRAY", "ITERABLE", "LIST", "LONG", "LONG_ARRAY", "MAP", "MAP_ENTRY", "MUTABLE_COLLECTION", "MUTABLE_ITERABLE", "MUTABLE_LIST", "MUTABLE_MAP", "MUTABLE_MAP_ENTRY", "MUTABLE_SET", "NOTHING", "NUMBER", "SET", "SHORT", "SHORT_ARRAY", "STAR", "Lcom/squareup/kotlinpoet/WildcardTypeName;", "STRING", "THROWABLE", "UNIT", "U_BYTE", "U_BYTE_ARRAY", "U_INT", "U_INT_ARRAY", "U_LONG", "U_LONG_ARRAY", "U_SHORT", "U_SHORT_ARRAY", "typeNameOf", "Lcom/squareup/kotlinpoet/TypeName;", "T", "asTypeName", "Ljava/lang/reflect/Type;", "get", "Ljavax/lang/model/type/TypeMirror;", "Lkotlin/reflect/KClass;", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class TypeNames {
   public static final ClassName ANNOTATION;
   public static final ClassName ANY;
   public static final ClassName ARRAY;
   public static final ClassName BOOLEAN;
   public static final ClassName BOOLEAN_ARRAY;
   public static final ClassName BYTE;
   public static final ClassName BYTE_ARRAY;
   public static final ClassName CHAR;
   public static final ClassName CHAR_ARRAY;
   public static final ClassName CHAR_SEQUENCE;
   public static final ClassName COLLECTION;
   public static final ClassName COMPARABLE;
   public static final ClassName DOUBLE;
   public static final ClassName DOUBLE_ARRAY;
   public static final Dynamic DYNAMIC;
   public static final ClassName ENUM;
   public static final ClassName FLOAT;
   public static final ClassName FLOAT_ARRAY;
   public static final ClassName INT;
   public static final ClassName INT_ARRAY;
   public static final ClassName ITERABLE;
   public static final ClassName LIST;
   public static final ClassName LONG;
   public static final ClassName LONG_ARRAY;
   public static final ClassName MAP;
   public static final ClassName MAP_ENTRY;
   public static final ClassName MUTABLE_COLLECTION;
   public static final ClassName MUTABLE_ITERABLE;
   public static final ClassName MUTABLE_LIST;
   public static final ClassName MUTABLE_MAP;
   public static final ClassName MUTABLE_MAP_ENTRY;
   public static final ClassName MUTABLE_SET;
   public static final ClassName NOTHING;
   public static final ClassName NUMBER;
   public static final ClassName SET;
   public static final ClassName SHORT;
   public static final ClassName SHORT_ARRAY;
   public static final WildcardTypeName STAR;
   public static final ClassName STRING;
   public static final ClassName THROWABLE;
   public static final ClassName UNIT;
   public static final ClassName U_BYTE;
   public static final ClassName U_BYTE_ARRAY;
   public static final ClassName U_INT;
   public static final ClassName U_INT_ARRAY;
   public static final ClassName U_LONG;
   public static final ClassName U_LONG_ARRAY;
   public static final ClassName U_SHORT;
   public static final ClassName U_SHORT_ARRAY;

   static {
      ClassName var0 = new ClassName("kotlin", new String[]{"Any"});
      ANY = var0;
      ARRAY = new ClassName("kotlin", new String[]{"Array"});
      UNIT = new ClassName("kotlin", new String[]{"Unit"});
      BOOLEAN = new ClassName("kotlin", new String[]{"Boolean"});
      BYTE = new ClassName("kotlin", new String[]{"Byte"});
      SHORT = new ClassName("kotlin", new String[]{"Short"});
      INT = new ClassName("kotlin", new String[]{"Int"});
      LONG = new ClassName("kotlin", new String[]{"Long"});
      CHAR = new ClassName("kotlin", new String[]{"Char"});
      FLOAT = new ClassName("kotlin", new String[]{"Float"});
      DOUBLE = new ClassName("kotlin", new String[]{"Double"});
      STRING = new ClassName("kotlin", new String[]{"String"});
      CHAR_SEQUENCE = new ClassName("kotlin", new String[]{"CharSequence"});
      COMPARABLE = new ClassName("kotlin", new String[]{"Comparable"});
      THROWABLE = new ClassName("kotlin", new String[]{"Throwable"});
      ANNOTATION = new ClassName("kotlin", new String[]{"Annotation"});
      NOTHING = new ClassName("kotlin", new String[]{"Nothing"});
      NUMBER = new ClassName("kotlin", new String[]{"Number"});
      ITERABLE = new ClassName("kotlin.collections", new String[]{"Iterable"});
      COLLECTION = new ClassName("kotlin.collections", new String[]{"Collection"});
      LIST = new ClassName("kotlin.collections", new String[]{"List"});
      SET = new ClassName("kotlin.collections", new String[]{"Set"});
      ClassName var1 = new ClassName("kotlin.collections", new String[]{"Map"});
      MAP = var1;
      MAP_ENTRY = var1.nestedClass("Entry");
      MUTABLE_ITERABLE = new ClassName("kotlin.collections", new String[]{"MutableIterable"});
      MUTABLE_COLLECTION = new ClassName("kotlin.collections", new String[]{"MutableCollection"});
      MUTABLE_LIST = new ClassName("kotlin.collections", new String[]{"MutableList"});
      MUTABLE_SET = new ClassName("kotlin.collections", new String[]{"MutableSet"});
      var1 = new ClassName("kotlin.collections", new String[]{"MutableMap"});
      MUTABLE_MAP = var1;
      MUTABLE_MAP_ENTRY = var1.nestedClass("Entry");
      BOOLEAN_ARRAY = new ClassName("kotlin", new String[]{"BooleanArray"});
      BYTE_ARRAY = new ClassName("kotlin", new String[]{"ByteArray"});
      CHAR_ARRAY = new ClassName("kotlin", new String[]{"CharArray"});
      SHORT_ARRAY = new ClassName("kotlin", new String[]{"ShortArray"});
      INT_ARRAY = new ClassName("kotlin", new String[]{"IntArray"});
      LONG_ARRAY = new ClassName("kotlin", new String[]{"LongArray"});
      FLOAT_ARRAY = new ClassName("kotlin", new String[]{"FloatArray"});
      DOUBLE_ARRAY = new ClassName("kotlin", new String[]{"DoubleArray"});
      ENUM = new ClassName("kotlin", new String[]{"Enum"});
      U_BYTE = new ClassName("kotlin", new String[]{"UByte"});
      U_SHORT = new ClassName("kotlin", new String[]{"UShort"});
      U_INT = new ClassName("kotlin", new String[]{"UInt"});
      U_LONG = new ClassName("kotlin", new String[]{"ULong"});
      U_BYTE_ARRAY = new ClassName("kotlin", new String[]{"UByteArray"});
      U_SHORT_ARRAY = new ClassName("kotlin", new String[]{"UShortArray"});
      U_INT_ARRAY = new ClassName("kotlin", new String[]{"UIntArray"});
      U_LONG_ARRAY = new ClassName("kotlin", new String[]{"ULongArray"});
      STAR = WildcardTypeName.Companion.producerOf(TypeName.copy$default((TypeName)var0, true, (List)null, 2, (Object)null));
      DYNAMIC = Dynamic.INSTANCE;
   }

   public static final ClassName get(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return ClassNames.get(var0);
   }

   public static final TypeName get(Type var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeName.Companion.get$kotlinpoet(var0, (Map)(new LinkedHashMap()));
   }

   public static final TypeName get(TypeMirror var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeName.Companion.get$kotlinpoet(var0, (Map)(new LinkedHashMap()));
   }

   // $FF: synthetic method
   public static final <T> TypeName typeNameOf() {
      Intrinsics.reifiedOperationMarker(6, "T");
      return ParameterizedTypeNames.asTypeName((KType)null);
   }
}
