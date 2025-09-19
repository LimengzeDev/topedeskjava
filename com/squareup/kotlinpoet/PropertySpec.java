package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Element;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0002XYB#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0002\u0010\bJK\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010D\u001a\u00020\u00142\b\b\u0002\u0010E\u001a\u00020\u00142\b\b\u0002\u0010F\u001a\u00020\u00142\b\b\u0002\u0010G\u001a\u00020\u0014H\u0000¢\u0006\u0002\bHJ\u0013\u0010I\u001a\u00020\u00142\b\u0010J\u001a\u0004\u0018\u000107H\u0096\u0002J\u0015\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020MH\u0000¢\u0006\u0002\bNJ\b\u0010O\u001a\u00020PH\u0016J(\u0010Q\u001a\u0004\u0018\u0001HR\"\b\b\u0000\u0010R*\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u0002HR0SH\u0096\u0001¢\u0006\u0002\u0010TJ(\u0010Q\u001a\u0004\u0018\u0001HR\"\b\b\u0000\u0010R*\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u0002HR06H\u0096\u0001¢\u0006\u0002\u0010UJ\u001c\u0010V\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020)2\b\b\u0002\u0010:\u001a\u00020\u000fH\u0007J\b\u0010W\u001a\u00020)H\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\rR\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0016R\u0011\u0010(\u001a\u00020)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010\rR\u0013\u0010/\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u00102\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001aR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u00104\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000306\u0012\u0004\u0012\u000207058VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b8\u00109R\u0011\u0010:\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b;\u00101R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\n¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\r¨\u0006Z"},
   d2 = {"Lcom/squareup/kotlinpoet/PropertySpec;", "Lcom/squareup/kotlinpoet/Taggable;", "Lcom/squareup/kotlinpoet/OriginatingElementsHolder;", "builder", "Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "delegateOriginatingElementsHolder", "(Lcom/squareup/kotlinpoet/PropertySpec$Builder;Lcom/squareup/kotlinpoet/TagMap;Lcom/squareup/kotlinpoet/OriginatingElementsHolder;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "contextReceiverTypes", "Lcom/squareup/kotlinpoet/TypeName;", "getContextReceiverTypes$annotations", "()V", "getContextReceiverTypes", "delegated", "", "getDelegated", "()Z", "getter", "Lcom/squareup/kotlinpoet/FunSpec;", "getGetter", "()Lcom/squareup/kotlinpoet/FunSpec;", "initializer", "Lcom/squareup/kotlinpoet/CodeBlock;", "getInitializer", "()Lcom/squareup/kotlinpoet/CodeBlock;", "kdoc", "getKdoc", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "()Ljava/util/Set;", "mutable", "getMutable", "name", "", "getName", "()Ljava/lang/String;", "originatingElements", "Ljavax/lang/model/element/Element;", "getOriginatingElements", "receiverType", "getReceiverType", "()Lcom/squareup/kotlinpoet/TypeName;", "setter", "getSetter", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "type", "getType", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "implicitModifiers", "withInitializer", "emitKdoc", "inline", "inlineAnnotations", "emit$kotlinpoet", "equals", "other", "fromPrimaryConstructorParameter", "parameter", "Lcom/squareup/kotlinpoet/ParameterSpec;", "fromPrimaryConstructorParameter$kotlinpoet", "hashCode", "", "tag", "T", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toString", "Builder", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PropertySpec implements Taggable, OriginatingElementsHolder {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<AnnotationSpec> annotations;
   private final List<TypeName> contextReceiverTypes;
   private final OriginatingElementsHolder delegateOriginatingElementsHolder;
   private final boolean delegated;
   private final FunSpec getter;
   private final CodeBlock initializer;
   private final CodeBlock kdoc;
   private final Set<KModifier> modifiers;
   private final boolean mutable;
   private final String name;
   private final TypeName receiverType;
   private final FunSpec setter;
   private final TagMap tagMap;
   private final TypeName type;
   private final List<TypeVariableName> typeVariables;

   private PropertySpec(Builder var1, TagMap var2, OriginatingElementsHolder var3) {
      boolean var4;
      boolean var5;
      label83: {
         super();
         this.tagMap = var2;
         this.delegateOriginatingElementsHolder = var3;
         this.mutable = var1.getMutable$kotlinpoet();
         this.name = var1.getName$kotlinpoet();
         this.type = var1.getType$kotlinpoet();
         this.kdoc = var1.getKdoc$kotlinpoet().build();
         this.annotations = UtilKt.toImmutableList((Collection)var1.getAnnotations());
         this.modifiers = UtilKt.toImmutableSet((Collection)var1.getModifiers());
         List var10 = UtilKt.toImmutableList((Collection)var1.getTypeVariables());
         this.typeVariables = var10;
         this.initializer = var1.getInitializer$kotlinpoet();
         this.delegated = var1.getDelegated$kotlinpoet();
         this.getter = var1.getGetter$kotlinpoet();
         this.setter = var1.getSetter$kotlinpoet();
         this.receiverType = var1.getReceiverType$kotlinpoet();
         this.contextReceiverTypes = UtilKt.toImmutableList((Collection)var1.getContextReceiverTypes$kotlinpoet());
         Iterable var7 = (Iterable)var10;
         boolean var6 = var7 instanceof Collection;
         var5 = false;
         if (!var6 || !((Collection)var7).isEmpty()) {
            Iterator var8 = var7.iterator();

            while(var8.hasNext()) {
               if (((TypeVariableName)var8.next()).isReified()) {
                  var4 = false;
                  break label83;
               }
            }
         }

         var4 = true;
      }

      label63: {
         label62: {
            if (!var4) {
               FunSpec var9 = this.getter;
               if (var9 == null && this.setter == null || var9 != null && !var9.getModifiers().contains(KModifier.INLINE)) {
                  break label62;
               }

               var9 = this.setter;
               if (var9 != null && !var9.getModifiers().contains(KModifier.INLINE)) {
                  break label62;
               }
            }

            var4 = true;
            break label63;
         }

         var4 = false;
      }

      if (!var4) {
         throw new IllegalArgumentException("only type parameters of properties with inline getters and/or setters can be reified!".toString());
      } else {
         label48: {
            if (!this.mutable) {
               var4 = var5;
               if (this.setter != null) {
                  break label48;
               }
            }

            var4 = true;
         }

         if (var4) {
            if (((Collection)this.contextReceiverTypes).isEmpty() ^ true) {
               if (this.getter == null) {
                  throw new IllegalArgumentException("properties with context receivers require a get()".toString());
               }

               if (this.mutable && this.setter == null) {
                  throw new IllegalArgumentException("mutable properties with context receivers require a set()".toString());
               }
            }

         } else {
            throw new IllegalArgumentException("only a mutable property can have a setter".toString());
         }
      }
   }

   // $FF: synthetic method
   PropertySpec(Builder var1, TagMap var2, OriginatingElementsHolder var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      if ((var4 & 4) != 0) {
         var3 = (OriginatingElementsHolder)OriginatingElementsHolderKt.buildOriginatingElements((OriginatingElementsHolder.Builder)var1);
      }

      this(var1, var2, var3);
   }

   @JvmStatic
   public static final Builder builder(String var0, TypeName var1, Iterable<? extends KModifier> var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, TypeName var1, KModifier... var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, Type var1, Iterable<? extends KModifier> var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, Type var1, KModifier... var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, KClass<?> var1, Iterable<? extends KModifier> var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, KClass<?> var1, KModifier... var2) {
      return Companion.builder(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void emit$kotlinpoet$default(PropertySpec var0, CodeWriter var1, Set var2, boolean var3, boolean var4, boolean var5, boolean var6, int var7, Object var8) {
      boolean var9;
      if ((var7 & 4) != 0) {
         var9 = true;
      } else {
         var9 = var3;
      }

      if ((var7 & 8) != 0) {
         var4 = true;
      }

      if ((var7 & 16) != 0) {
         var3 = false;
      } else {
         var3 = var5;
      }

      if ((var7 & 32) != 0) {
         var5 = var3;
      } else {
         var5 = var6;
      }

      var0.emit$kotlinpoet(var1, var2, var9, var4, var3, var5);
   }

   // $FF: synthetic method
   public static void getContextReceiverTypes$annotations() {
   }

   // $FF: synthetic method
   public static Builder toBuilder$default(PropertySpec var0, String var1, TypeName var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.type;
      }

      return var0.toBuilder(var1, var2);
   }

   public final void emit$kotlinpoet(CodeWriter var1, Set<? extends KModifier> var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      boolean var8;
      FunSpec var9;
      Set var13;
      label103: {
         Intrinsics.checkNotNullParameter(var1, "codeWriter");
         Intrinsics.checkNotNullParameter(var2, "implicitModifiers");
         var9 = this.getter;
         if (var9 != null) {
            var13 = var9.getModifiers();
            if (var13 != null) {
               var8 = var13.contains(KModifier.INLINE);
               break label103;
            }
         }

         var8 = false;
      }

      boolean var7;
      label98: {
         label110: {
            if (var8) {
               if (!this.mutable) {
                  break label110;
               }

               label94: {
                  var9 = this.setter;
                  if (var9 != null) {
                     var13 = var9.getModifiers();
                     if (var13 != null) {
                        var8 = var13.contains(KModifier.INLINE);
                        break label94;
                     }
                  }

                  var8 = false;
               }

               if (var8) {
                  break label110;
               }
            }

            var7 = false;
            break label98;
         }

         var7 = true;
      }

      Set var10 = this.modifiers;
      var13 = var10;
      if (var7) {
         var13 = SetsKt.plus(var10, KModifier.INLINE);
      }

      if (var4) {
         var1.emitKdoc(UtilKt.ensureEndsWithNewLine(this.kdoc));
      }

      var1.emitContextReceivers(this.contextReceiverTypes, "\n");
      var1.emitAnnotations(this.annotations, var6);
      var1.emitModifiers(var13, var2);
      String var15;
      if (this.mutable) {
         var15 = "var·";
      } else {
         var15 = "val·";
      }

      var1.emitCode(var15);
      if (((Collection)this.typeVariables).isEmpty() ^ true) {
         var1.emitTypeVariables(this.typeVariables);
         CodeWriter.emit$default(var1, " ", false, 2, (Object)null);
      }

      TypeName var16 = this.receiverType;
      if (var16 != null) {
         if (var16 instanceof LambdaTypeName) {
            var1.emitCode("(%T).", var16);
         } else {
            var1.emitCode("%T.", var16);
         }
      }

      var1.emitCode("%N: %T", this, this.type);
      if (var3 && this.initializer != null) {
         if (this.delegated) {
            CodeWriter.emit$default(var1, " by ", false, 2, (Object)null);
         } else {
            var1.emitCode(" = ");
         }

         if (this.initializer.hasStatements$kotlinpoet()) {
            var15 = "%L";
         } else {
            var15 = "«%L»";
         }

         CodeWriter.emitCode$default(var1, CodeBlock.Companion.of(var15, this.initializer), this.modifiers.contains(KModifier.CONST), false, 4, (Object)null);
      }

      var1.emitWhereBlock(this.typeVariables);
      if (!var5) {
         CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
      }

      EnumSet var17 = EnumSet.noneOf(KModifier.class);
      Iterator var14 = var2.iterator();

      while(var14.hasNext()) {
         KModifier var11 = (KModifier)var14.next();
         if (!KModifierKt.getVISIBILITY_MODIFIERS().contains(var11)) {
            var17.add(var11);
         }
      }

      if (var7) {
         var17.add(KModifier.INLINE);
      }

      FunSpec var12;
      if (this.getter != null) {
         var1.emitCode("⇥");
         var12 = this.getter;
         Intrinsics.checkNotNullExpressionValue(var17, "implicitAccessorModifiers");
         var12.emit$kotlinpoet(var1, (String)null, (Set)var17, false);
         var1.emitCode("⇤");
      }

      if (this.setter != null) {
         var1.emitCode("⇥");
         var12 = this.setter;
         Intrinsics.checkNotNullExpressionValue(var17, "implicitAccessorModifiers");
         var12.emit$kotlinpoet(var1, (String)null, (Set)var17, false);
         var1.emitCode("⇤");
      }

   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.getClass(), var1.getClass()) ? false : Intrinsics.areEqual(this.toString(), var1.toString());
      }
   }

   public final PropertySpec fromPrimaryConstructorParameter$kotlinpoet(ParameterSpec var1) {
      Intrinsics.checkNotNullParameter(var1, "parameter");
      Builder var2 = toBuilder$default(this, (String)null, (TypeName)null, 3, (Object)null).addAnnotations((Iterable)var1.getAnnotations());
      var2.setPrimaryConstructorParameter$kotlinpoet(true);
      CollectionsKt.addAll((Collection)var2.getModifiers(), (Iterable)var1.getModifiers());
      if (var2.getKdoc$kotlinpoet().isEmpty()) {
         var2.addKdoc(var1.getKdoc());
      }

      return var2.build();
   }

   public final List<AnnotationSpec> getAnnotations() {
      return this.annotations;
   }

   public final List<TypeName> getContextReceiverTypes() {
      return this.contextReceiverTypes;
   }

   public final boolean getDelegated() {
      return this.delegated;
   }

   public final FunSpec getGetter() {
      return this.getter;
   }

   public final CodeBlock getInitializer() {
      return this.initializer;
   }

   public final CodeBlock getKdoc() {
      return this.kdoc;
   }

   public final Set<KModifier> getModifiers() {
      return this.modifiers;
   }

   public final boolean getMutable() {
      return this.mutable;
   }

   public final String getName() {
      return this.name;
   }

   public List<Element> getOriginatingElements() {
      return this.delegateOriginatingElementsHolder.getOriginatingElements();
   }

   public final TypeName getReceiverType() {
      return this.receiverType;
   }

   public final FunSpec getSetter() {
      return this.setter;
   }

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public final TypeName getType() {
      return this.type;
   }

   public final List<TypeVariableName> getTypeVariables() {
      return this.typeVariables;
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public <T> T tag(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public <T> T tag(KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public final Builder toBuilder() {
      return toBuilder$default(this, (String)null, (TypeName)null, 3, (Object)null);
   }

   public final Builder toBuilder(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return toBuilder$default(this, var1, (TypeName)null, 2, (Object)null);
   }

   public final Builder toBuilder(String var1, TypeName var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      Builder var3 = new Builder(var1, var2);
      var3.setMutable$kotlinpoet(this.mutable);
      var3.getKdoc$kotlinpoet().add(this.kdoc);
      CollectionsKt.addAll((Collection)var3.getAnnotations(), (Iterable)this.annotations);
      CollectionsKt.addAll((Collection)var3.getModifiers(), (Iterable)this.modifiers);
      CollectionsKt.addAll((Collection)var3.getTypeVariables(), (Iterable)this.typeVariables);
      var3.setInitializer$kotlinpoet(this.initializer);
      var3.setDelegated$kotlinpoet(this.delegated);
      var3.setSetter$kotlinpoet(this.setter);
      var3.setGetter$kotlinpoet(this.getter);
      var3.setReceiverType$kotlinpoet(this.receiverType);
      var3.getTags().putAll(this.tagMap.getTags());
      CollectionsKt.addAll((Collection)var3.getOriginatingElements(), (Iterable)this.getOriginatingElements());
      return var3;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         emit$kotlinpoet$default(this, (CodeWriter)var1, SetsKt.emptySet(), false, false, false, false, 60, (Object)null);
         Unit var11 = Unit.INSTANCE;
      } catch (Throwable var9) {
         Throwable var3 = var9;

         try {
            throw var3;
         } finally {
            CloseableKt.closeFinally(var1, var9);
         }
      }

      CloseableKt.closeFinally(var1, (Throwable)null);
      String var10 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var10, "stringBuilder.toString()");
      return var10;
   }

   @Metadata(
      d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0017\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\nJ\u000e\u0010E\u001a\u00020\u00002\u0006\u0010G\u001a\u00020HJ\u0014\u0010E\u001a\u00020\u00002\n\u0010G\u001a\u0006\u0012\u0002\b\u00030IH\u0007J\u0012\u0010E\u001a\u00020\u00002\n\u0010G\u001a\u0006\u0012\u0002\b\u00030=J\u0014\u0010J\u001a\u00020\u00002\f\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0LJ\u000e\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u001cJ'\u0010M\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u00042\u0012\u0010P\u001a\n\u0012\u0006\b\u0001\u0012\u00020>0Q\"\u00020>¢\u0006\u0002\u0010RJ\u001f\u0010S\u001a\u00020\u00002\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020)0Q\"\u00020)¢\u0006\u0002\u0010TJ\u0014\u0010S\u001a\u00020\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0LJ\u000e\u0010U\u001a\u00020\u00002\u0006\u0010V\u001a\u00020CJ\u0014\u0010W\u001a\u00020\u00002\f\u0010B\u001a\b\u0012\u0004\u0012\u00020C0LJ\u0006\u0010X\u001a\u00020YJ!\u0010Z\u001a\u00020\u00002\u0012\u00103\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060Q\"\u00020\u0006H\u0007¢\u0006\u0002\u0010[J\u0016\u0010Z\u001a\u00020\u00002\f\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00060LH\u0007J\u000e\u0010]\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\u001cJ+\u0010]\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u00042\u0016\u0010P\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010>0Q\"\u0004\u0018\u00010>¢\u0006\u0002\u0010RJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010^\u001a\u0004\u0018\u00010\u001cJ+\u0010\u001b\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u00042\u0016\u0010P\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010>0Q\"\u0004\u0018\u00010>¢\u0006\u0002\u0010RJ\u0010\u0010+\u001a\u00020\u00002\b\b\u0002\u0010+\u001a\u00020\u0010J\u0010\u0010_\u001a\u00020\u00002\b\u00103\u001a\u0004\u0018\u00010\u0006J\u0010\u0010_\u001a\u00020\u00002\u0006\u00103\u001a\u00020`H\u0007J\u0012\u0010_\u001a\u00020\u00002\n\u00103\u001a\u0006\u0012\u0002\b\u00030=J\u0010\u00108\u001a\u00020\u00002\b\u00108\u001a\u0004\u0018\u00010\u0016R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u000f\u001a\u00020\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\u0014\u0010$\u001a\u00020%X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\fR\u001a\u0010+\u001a\u00020\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0012\"\u0004\b-\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\fR\u001c\u00103\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001c\u00108\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0018\"\u0004\b:\u0010\u001aR$\u0010;\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030=\u0012\u0004\u0012\u00020>0<X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u00105R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\t¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\f¨\u0006a"},
      d2 = {"Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "Lcom/squareup/kotlinpoet/OriginatingElementsHolder$Builder;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "contextReceiverTypes", "getContextReceiverTypes$kotlinpoet", "delegated", "", "getDelegated$kotlinpoet", "()Z", "setDelegated$kotlinpoet", "(Z)V", "getter", "Lcom/squareup/kotlinpoet/FunSpec;", "getGetter$kotlinpoet", "()Lcom/squareup/kotlinpoet/FunSpec;", "setGetter$kotlinpoet", "(Lcom/squareup/kotlinpoet/FunSpec;)V", "initializer", "Lcom/squareup/kotlinpoet/CodeBlock;", "getInitializer$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock;", "setInitializer$kotlinpoet", "(Lcom/squareup/kotlinpoet/CodeBlock;)V", "isPrimaryConstructorParameter", "isPrimaryConstructorParameter$kotlinpoet", "setPrimaryConstructorParameter$kotlinpoet", "kdoc", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "getKdoc$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "modifiers", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "mutable", "getMutable$kotlinpoet", "setMutable$kotlinpoet", "getName$kotlinpoet", "()Ljava/lang/String;", "originatingElements", "Ljavax/lang/model/element/Element;", "getOriginatingElements", "receiverType", "getReceiverType$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeName;", "setReceiverType$kotlinpoet", "(Lcom/squareup/kotlinpoet/TypeName;)V", "setter", "getSetter$kotlinpoet", "setSetter$kotlinpoet", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "getType$kotlinpoet", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "addAnnotation", "annotationSpec", "annotation", "Lcom/squareup/kotlinpoet/ClassName;", "Ljava/lang/Class;", "addAnnotations", "annotationSpecs", "", "addKdoc", "block", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "addModifiers", "([Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "addTypeVariable", "typeVariable", "addTypeVariables", "build", "Lcom/squareup/kotlinpoet/PropertySpec;", "contextReceivers", "([Lcom/squareup/kotlinpoet/TypeName;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "receiverTypes", "delegate", "codeBlock", "receiver", "Ljava/lang/reflect/Type;", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder>, OriginatingElementsHolder.Builder<Builder> {
      private final List<AnnotationSpec> annotations;
      private final List<TypeName> contextReceiverTypes;
      private boolean delegated;
      private FunSpec getter;
      private CodeBlock initializer;
      private boolean isPrimaryConstructorParameter;
      private final CodeBlock.Builder kdoc;
      private final List<KModifier> modifiers;
      private boolean mutable;
      private final String name;
      private final List<Element> originatingElements;
      private TypeName receiverType;
      private FunSpec setter;
      private final Map<KClass<?>, Object> tags;
      private final TypeName type;
      private final List<TypeVariableName> typeVariables;

      public Builder(String var1, TypeName var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         super();
         this.name = var1;
         this.type = var2;
         this.kdoc = CodeBlock.Companion.builder();
         this.contextReceiverTypes = (List)(new ArrayList());
         this.annotations = (List)(new ArrayList());
         this.modifiers = (List)(new ArrayList());
         this.typeVariables = (List)(new ArrayList());
         this.tags = (Map)(new LinkedHashMap());
         this.originatingElements = (List)(new ArrayList());
      }

      // $FF: synthetic method
      public static Builder mutable$default(Builder var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = true;
         }

         return var0.mutable(var1);
      }

      public final Builder addAnnotation(AnnotationSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "annotationSpec");
         Builder var2 = (Builder)this;
         ((Collection)this.annotations).add(var1);
         return this;
      }

      public final Builder addAnnotation(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         Builder var2 = (Builder)this;
         ((Collection)this.annotations).add(AnnotationSpec.Companion.builder(var1).build());
         return this;
      }

      public final Builder addAnnotation(Class<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(ClassNames.get(var1));
      }

      public final Builder addAnnotation(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(ClassNames.get(var1));
      }

      public final Builder addAnnotations(Iterable<AnnotationSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotationSpecs");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.annotations, var1);
         return this;
      }

      public final Builder addKdoc(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "block");
         Builder var2 = (Builder)this;
         this.kdoc.add(var1);
         return this;
      }

      public final Builder addKdoc(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.kdoc.add(var1, Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder addModifiers(Iterable<? extends KModifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.modifiers, var1);
         return this;
      }

      public final Builder addModifiers(KModifier... var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.modifiers, var1);
         return this;
      }

      public Builder addOriginatingElement(Element var1) {
         return (Builder)OriginatingElementsHolder.Builder.DefaultImpls.addOriginatingElement(this, var1);
      }

      public final Builder addTypeVariable(TypeVariableName var1) {
         Intrinsics.checkNotNullParameter(var1, "typeVariable");
         Builder var2 = (Builder)this;
         ((Collection)this.typeVariables).add(var1);
         return this;
      }

      public final Builder addTypeVariables(Iterable<TypeVariableName> var1) {
         Intrinsics.checkNotNullParameter(var1, "typeVariables");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.typeVariables, var1);
         return this;
      }

      public final PropertySpec build() {
         if (!this.modifiers.contains(KModifier.INLINE)) {
            Iterator var2 = this.modifiers.iterator();

            while(var2.hasNext()) {
               KModifier var1 = (KModifier)var2.next();
               if (!this.isPrimaryConstructorParameter) {
                  var1.checkTarget$kotlinpoet(KModifier.Target.PROPERTY);
               }
            }

            return new PropertySpec(this, (TagMap)null, (OriginatingElementsHolder)null, 6, (DefaultConstructorMarker)null);
         } else {
            throw new IllegalArgumentException("KotlinPoet doesn't allow setting the inline modifier on properties. You should mark either the getter, the setter, or both inline.");
         }
      }

      public final Builder contextReceivers(Iterable<? extends TypeName> var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverTypes");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.contextReceiverTypes, var1);
         return this;
      }

      public final Builder contextReceivers(TypeName... var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return this.contextReceivers((Iterable)ArraysKt.toList(var1));
      }

      public final Builder delegate(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "codeBlock");
         Builder var2 = (Builder)this;
         this.initializer = var1;
         this.delegated = true;
         return this;
      }

      public final Builder delegate(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         return this.delegate(CodeBlock.Companion.of(var1, Arrays.copyOf(var2, var2.length)));
      }

      public final List<AnnotationSpec> getAnnotations() {
         return this.annotations;
      }

      public final List<TypeName> getContextReceiverTypes$kotlinpoet() {
         return this.contextReceiverTypes;
      }

      public final boolean getDelegated$kotlinpoet() {
         return this.delegated;
      }

      public final FunSpec getGetter$kotlinpoet() {
         return this.getter;
      }

      public final CodeBlock getInitializer$kotlinpoet() {
         return this.initializer;
      }

      public final CodeBlock.Builder getKdoc$kotlinpoet() {
         return this.kdoc;
      }

      public final List<KModifier> getModifiers() {
         return this.modifiers;
      }

      public final boolean getMutable$kotlinpoet() {
         return this.mutable;
      }

      public final String getName$kotlinpoet() {
         return this.name;
      }

      public List<Element> getOriginatingElements() {
         return this.originatingElements;
      }

      public final TypeName getReceiverType$kotlinpoet() {
         return this.receiverType;
      }

      public final FunSpec getSetter$kotlinpoet() {
         return this.setter;
      }

      public Map<KClass<?>, Object> getTags() {
         return this.tags;
      }

      public final TypeName getType$kotlinpoet() {
         return this.type;
      }

      public final List<TypeVariableName> getTypeVariables() {
         return this.typeVariables;
      }

      public final Builder getter(FunSpec var1) {
         Builder var3 = (Builder)this;
         boolean var2;
         if (var1 != null && !Intrinsics.areEqual(var1.getName(), "get()")) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (var2) {
            this.getter = var1;
            return this;
         } else {
            StringBuilder var4 = new StringBuilder();
            Intrinsics.checkNotNull(var1);
            var4.append(var1.getName());
            var4.append(" is not a getter");
            throw new IllegalArgumentException(var4.toString().toString());
         }
      }

      public final Builder initializer(CodeBlock var1) {
         Builder var2 = (Builder)this;
         this.initializer = var1;
         this.delegated = false;
         return this;
      }

      public final Builder initializer(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         return this.initializer(CodeBlock.Companion.of(var1, Arrays.copyOf(var2, var2.length)));
      }

      public final boolean isPrimaryConstructorParameter$kotlinpoet() {
         return this.isPrimaryConstructorParameter;
      }

      public final Builder mutable(boolean var1) {
         Builder var2 = (Builder)this;
         this.mutable = var1;
         return this;
      }

      public final Builder receiver(TypeName var1) {
         Builder var2 = (Builder)this;
         this.receiverType = var1;
         return this;
      }

      public final Builder receiver(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return this.receiver(TypeNames.get(var1));
      }

      public final Builder receiver(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return this.receiver((TypeName)TypeNames.get(var1));
      }

      public final void setDelegated$kotlinpoet(boolean var1) {
         this.delegated = var1;
      }

      public final void setGetter$kotlinpoet(FunSpec var1) {
         this.getter = var1;
      }

      public final void setInitializer$kotlinpoet(CodeBlock var1) {
         this.initializer = var1;
      }

      public final void setMutable$kotlinpoet(boolean var1) {
         this.mutable = var1;
      }

      public final void setPrimaryConstructorParameter$kotlinpoet(boolean var1) {
         this.isPrimaryConstructorParameter = var1;
      }

      public final void setReceiverType$kotlinpoet(TypeName var1) {
         this.receiverType = var1;
      }

      public final void setSetter$kotlinpoet(FunSpec var1) {
         this.setter = var1;
      }

      public final Builder setter(FunSpec var1) {
         Builder var3 = (Builder)this;
         boolean var2;
         if (var1 != null && !Intrinsics.areEqual(var1.getName(), "set()")) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (var2) {
            this.setter = var1;
            return this;
         } else {
            StringBuilder var4 = new StringBuilder();
            Intrinsics.checkNotNull(var1);
            var4.append(var1.getName());
            var4.append(" is not a setter");
            throw new IllegalArgumentException(var4.toString().toString());
         }
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }
   }

   @Metadata(
      d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0002\u0010\fJ&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007J1\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000e2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0002\u0010\u000fJ&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007J5\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00102\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0002\u0010\u0011J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007¨\u0006\u0012"},
      d2 = {"Lcom/squareup/kotlinpoet/PropertySpec$Companion;", "", "()V", "builder", "Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/PropertySpec$Builder;", "kotlinpoet"},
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
      public final Builder builder(String var1, TypeName var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return (new Builder(var1, var2)).addModifiers(var3);
      }

      @JvmStatic
      public final Builder builder(String var1, TypeName var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return (new Builder(var1, var2)).addModifiers((KModifier[])Arrays.copyOf(var3, var3.length));
      }

      @JvmStatic
      public final Builder builder(String var1, Type var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, TypeNames.get(var2), var3);
      }

      @JvmStatic
      public final Builder builder(String var1, Type var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      @JvmStatic
      public final Builder builder(String var1, KClass<?> var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, (TypeName)TypeNames.get(var2), var3);
      }

      @JvmStatic
      public final Builder builder(String var1, KClass<?> var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, (TypeName)TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }
   }
}
