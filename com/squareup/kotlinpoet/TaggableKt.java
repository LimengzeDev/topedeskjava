package com.squareup.kotlinpoet;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001a(\u0010\u0003\u001a\u00020\u0004\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\u0007\u001a(\u0010\u0003\u001a\u00020\b\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\t\u001a(\u0010\u0003\u001a\u00020\n\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\u000b\u001a(\u0010\u0003\u001a\u00020\f\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\r\u001a(\u0010\u0003\u001a\u00020\u000e\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\u000f\u001a \u0010\u0003\u001a\u0004\u0018\u0001H\u0005\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\u0010H\u0086\b¢\u0006\u0002\u0010\u0011\u001a(\u0010\u0003\u001a\u00020\u0012\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\u0013\u001a(\u0010\u0003\u001a\u00020\u0014\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0006*\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0005H\u0086\b¢\u0006\u0002\u0010\u0015¨\u0006\u0016"},
   d2 = {"buildTagMap", "Lcom/squareup/kotlinpoet/TagMap;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "tag", "Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "T", "", "(Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "Lcom/squareup/kotlinpoet/FileSpec$Builder;", "(Lcom/squareup/kotlinpoet/FileSpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/FileSpec$Builder;", "Lcom/squareup/kotlinpoet/FunSpec$Builder;", "(Lcom/squareup/kotlinpoet/FunSpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "(Lcom/squareup/kotlinpoet/ParameterSpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "(Lcom/squareup/kotlinpoet/PropertySpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable;", "(Lcom/squareup/kotlinpoet/Taggable;)Ljava/lang/Object;", "Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "(Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "(Lcom/squareup/kotlinpoet/TypeSpec$Builder;Ljava/lang/Object;)Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class TaggableKt {
   public static final TagMap buildTagMap(Taggable.Builder<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new TagMap((Map)(new LinkedHashMap(var0.getTags())));
   }

   // $FF: synthetic method
   public static final <T> AnnotationSpec.Builder tag(AnnotationSpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (AnnotationSpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> FileSpec.Builder tag(FileSpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (FileSpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> FunSpec.Builder tag(FunSpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (FunSpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> ParameterSpec.Builder tag(ParameterSpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (ParameterSpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> PropertySpec.Builder tag(PropertySpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (PropertySpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> TypeAliasSpec.Builder tag(TypeAliasSpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (TypeAliasSpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> TypeSpec.Builder tag(TypeSpec.Builder var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return (TypeSpec.Builder)var0.tag(Reflection.getOrCreateKotlinClass(Object.class), var1);
   }

   // $FF: synthetic method
   public static final <T> T tag(Taggable var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return var0.tag(Reflection.getOrCreateKotlinClass(Object.class));
   }
}
