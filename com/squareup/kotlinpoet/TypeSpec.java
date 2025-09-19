package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Element;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 m2\u00020\u00012\u00020\u0002:\u0003lmnB#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0002\u0010\bJ\u0014\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020@0\u000fH\u0002J9\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010Y\u001a\b\u0012\u0004\u0012\u000201002\b\b\u0002\u0010Z\u001a\u00020\u0017H\u0000¢\u0006\u0002\b[J\u0013\u0010\\\u001a\u00020\u00172\b\u0010]\u001a\u0004\u0018\u00010LH\u0096\u0002J\b\u0010^\u001a\u00020!H\u0016J\u0018\u0010_\u001a\u00020\u00172\u0006\u0010`\u001a\u00020@2\u0006\u0010a\u001a\u00020bH\u0002J\b\u0010c\u001a\u00020\u001dH\u0002J(\u0010d\u001a\u0004\u0018\u0001He\"\b\b\u0000\u0010e*\u00020L2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002He0gH\u0096\u0001¢\u0006\u0002\u0010hJ(\u0010d\u001a\u0004\u0018\u0001He\"\b\b\u0000\u0010e*\u00020L2\f\u0010f\u001a\b\u0012\u0004\u0012\u0002He0KH\u0096\u0001¢\u0006\u0002\u0010iJ\u001e\u0010j\u001a\u00020\u00042\b\b\u0002\u0010+\u001a\u00020,2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0010H\u0007J\b\u0010k\u001a\u00020\u0010H\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00000\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010%\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010&\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0011\u0010'\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010(\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0011\u0010)\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010+\u001a\u00020,¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020100¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u00104\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u001c\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00103R\u0018\u00109\u001a\b\u0012\u0004\u0012\u00020:0\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u0010\rR\u0013\u0010<\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\n¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\rR\u0011\u0010B\u001a\u00020C¢\u0006\b\n\u0000\u001a\u0004\bD\u0010ER\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001d0\n¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\rR\u001f\u0010H\u001a\u0010\u0012\u0004\u0012\u00020C\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u000f¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010J\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030K\u0012\u0004\u0012\u00020L0\u000f8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bM\u0010\u0012R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00000\n¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\rR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\n¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\r¨\u0006o"},
   d2 = {"Lcom/squareup/kotlinpoet/TypeSpec;", "Lcom/squareup/kotlinpoet/Taggable;", "Lcom/squareup/kotlinpoet/OriginatingElementsHolder;", "builder", "Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "delegateOriginatingElements", "(Lcom/squareup/kotlinpoet/TypeSpec$Builder;Lcom/squareup/kotlinpoet/TagMap;Lcom/squareup/kotlinpoet/OriginatingElementsHolder;)V", "annotationSpecs", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotationSpecs", "()Ljava/util/List;", "enumConstants", "", "", "getEnumConstants", "()Ljava/util/Map;", "funSpecs", "Lcom/squareup/kotlinpoet/FunSpec;", "getFunSpecs", "hasInitializer", "", "getHasInitializer", "()Z", "hasNoBody", "getHasNoBody", "initializerBlock", "Lcom/squareup/kotlinpoet/CodeBlock;", "getInitializerBlock", "()Lcom/squareup/kotlinpoet/CodeBlock;", "initializerIndex", "", "getInitializerIndex", "()I", "isAnnotation", "isAnonymousClass", "isCompanion", "isEnum", "isFunctionalInterface", "kdoc", "getKdoc", "kind", "Lcom/squareup/kotlinpoet/TypeSpec$Kind;", "getKind", "()Lcom/squareup/kotlinpoet/TypeSpec$Kind;", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "()Ljava/util/Set;", "name", "getName", "()Ljava/lang/String;", "nestedTypesSimpleNames", "getNestedTypesSimpleNames$kotlinpoet", "originatingElements", "Ljavax/lang/model/element/Element;", "getOriginatingElements", "primaryConstructor", "getPrimaryConstructor", "()Lcom/squareup/kotlinpoet/FunSpec;", "propertySpecs", "Lcom/squareup/kotlinpoet/PropertySpec;", "getPropertySpecs", "superclass", "Lcom/squareup/kotlinpoet/TypeName;", "getSuperclass", "()Lcom/squareup/kotlinpoet/TypeName;", "superclassConstructorParameters", "getSuperclassConstructorParameters", "superinterfaces", "getSuperinterfaces", "tags", "Lkotlin/reflect/KClass;", "", "getTags", "typeSpecs", "getTypeSpecs", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "constructorProperties", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "enumName", "implicitModifiers", "isNestedExternal", "emit$kotlinpoet", "equals", "other", "hashCode", "isPropertyInitializerConstructorParameter", "property", "parameter", "Lcom/squareup/kotlinpoet/ParameterSpec;", "kdocWithConstructorParameters", "tag", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toString", "Builder", "Companion", "Kind", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TypeSpec implements Taggable, OriginatingElementsHolder {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<AnnotationSpec> annotationSpecs;
   private final OriginatingElementsHolder delegateOriginatingElements;
   private final Map<String, TypeSpec> enumConstants;
   private final List<FunSpec> funSpecs;
   private final CodeBlock initializerBlock;
   private final int initializerIndex;
   private final boolean isAnnotation;
   private final boolean isAnonymousClass;
   private final boolean isCompanion;
   private final boolean isEnum;
   private final boolean isFunctionalInterface;
   private final CodeBlock kdoc;
   private final Kind kind;
   private final Set<KModifier> modifiers;
   private final String name;
   private final Set<String> nestedTypesSimpleNames;
   private final FunSpec primaryConstructor;
   private final List<PropertySpec> propertySpecs;
   private final TypeName superclass;
   private final List<CodeBlock> superclassConstructorParameters;
   private final Map<TypeName, CodeBlock> superinterfaces;
   private final TagMap tagMap;
   private final List<TypeSpec> typeSpecs;
   private final List<TypeVariableName> typeVariables;

   private TypeSpec(Builder var1, TagMap var2, OriginatingElementsHolder var3) {
      this.tagMap = var2;
      this.delegateOriginatingElements = var3;
      this.kind = var1.getKind$kotlinpoet();
      this.name = var1.getName$kotlinpoet();
      this.kdoc = var1.getKdoc$kotlinpoet().build();
      this.annotationSpecs = UtilKt.toImmutableList((Collection)var1.getAnnotationSpecs());
      this.modifiers = UtilKt.toImmutableSet((Collection)var1.getModifiers());
      this.typeVariables = UtilKt.toImmutableList((Collection)var1.getTypeVariables());
      this.primaryConstructor = var1.getPrimaryConstructor$kotlinpoet();
      this.superclass = var1.getSuperclass$kotlinpoet();
      this.superclassConstructorParameters = UtilKt.toImmutableList((Collection)var1.getSuperclassConstructorParameters());
      this.isEnum = var1.isEnum$kotlinpoet();
      this.isAnnotation = var1.isAnnotation$kotlinpoet();
      this.isCompanion = var1.isCompanion$kotlinpoet();
      this.isAnonymousClass = var1.isAnonymousClass$kotlinpoet();
      this.isFunctionalInterface = var1.isFunInterface$kotlinpoet();
      this.superinterfaces = UtilKt.toImmutableMap(var1.getSuperinterfaces());
      this.enumConstants = UtilKt.toImmutableMap(var1.getEnumConstants());
      this.propertySpecs = UtilKt.toImmutableList((Collection)var1.getPropertySpecs());
      this.initializerBlock = var1.getInitializerBlock$kotlinpoet().build();
      this.initializerIndex = var1.getInitializerIndex();
      this.funSpecs = UtilKt.toImmutableList((Collection)var1.getFunSpecs());
      List var4 = UtilKt.toImmutableList((Collection)var1.getTypeSpecs());
      this.typeSpecs = var4;
      Iterable var6 = (Iterable)var4;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
      Iterator var7 = var6.iterator();

      while(var7.hasNext()) {
         var5.add(((TypeSpec)var7.next()).name);
      }

      this.nestedTypesSimpleNames = UtilKt.toImmutableSet((Collection)((List)var5));
   }

   // $FF: synthetic method
   TypeSpec(Builder var1, TagMap var2, OriginatingElementsHolder var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      if ((var4 & 4) != 0) {
         Collection var7 = (Collection)var1.getOriginatingElements();
         Iterable var6 = (Iterable)var1.getTypeSpecs();
         Collection var8 = (Collection)(new ArrayList());
         Iterator var9 = var6.iterator();

         while(var9.hasNext()) {
            CollectionsKt.addAll(var8, (Iterable)((TypeSpec)var9.next()).getOriginatingElements());
         }

         var3 = (OriginatingElementsHolder)OriginatingElementsHolderKt.buildOriginatingElements(CollectionsKt.plus(var7, (Iterable)((List)var8)));
      }

      this(var1, var2, var3);
   }

   @JvmStatic
   public static final Builder annotationBuilder(ClassName var0) {
      return Companion.annotationBuilder(var0);
   }

   @JvmStatic
   public static final Builder annotationBuilder(String var0) {
      return Companion.annotationBuilder(var0);
   }

   @JvmStatic
   public static final Builder anonymousClassBuilder() {
      return Companion.anonymousClassBuilder();
   }

   @JvmStatic
   public static final Builder classBuilder(ClassName var0) {
      return Companion.classBuilder(var0);
   }

   @JvmStatic
   public static final Builder classBuilder(String var0) {
      return Companion.classBuilder(var0);
   }

   @JvmStatic
   public static final Builder companionObjectBuilder() {
      return Companion.companionObjectBuilder();
   }

   @JvmStatic
   public static final Builder companionObjectBuilder(String var0) {
      return Companion.companionObjectBuilder(var0);
   }

   private final Map<String, PropertySpec> constructorProperties() {
      if (this.primaryConstructor == null) {
         return MapsKt.emptyMap();
      } else {
         IntRange var3;
         if (this.getHasInitializer()) {
            var3 = RangesKt.until(0, this.initializerIndex);
         } else {
            var3 = CollectionsKt.getIndices((Collection)this.propertySpecs);
         }

         Map var4 = (Map)(new LinkedHashMap());
         int var1 = var3.getFirst();
         int var2 = var3.getLast();
         if (var1 <= var2) {
            while(true) {
               PropertySpec var6 = (PropertySpec)this.propertySpecs.get(var1);
               if (var6.getGetter() == null && var6.getSetter() == null) {
                  ParameterSpec var5 = this.primaryConstructor.parameter$kotlinpoet(var6.getName());
                  if (var5 != null && Intrinsics.areEqual(var5.getType(), var6.getType()) && this.isPropertyInitializerConstructorParameter(var6, var5)) {
                     var4.put(var6.getName(), var6.fromPrimaryConstructorParameter$kotlinpoet(var5));
                  }
               }

               if (var1 == var2) {
                  break;
               }

               ++var1;
            }
         }

         return var4;
      }
   }

   // $FF: synthetic method
   public static void emit$kotlinpoet$default(TypeSpec var0, CodeWriter var1, String var2, Set var3, boolean var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var3 = SetsKt.emptySet();
      }

      if ((var5 & 8) != 0) {
         var4 = false;
      }

      var0.emit$kotlinpoet(var1, var2, var3, var4);
   }

   private static final void emit$possiblyEmitInitializer(Ref.BooleanRef var0, boolean var1, Ref.BooleanRef var2, CodeWriter var3, TypeSpec var4) {
      if (!var0.element) {
         var0.element = true;
         if (var1) {
            if (!var2.element) {
               CodeWriter.emit$default(var3, "\n", false, 2, (Object)null);
            }

            CodeWriter.emitCode$default(var3, var4.initializerBlock, false, false, 6, (Object)null);
            var2.element = false;
         }

      }
   }

   @JvmStatic
   public static final Builder enumBuilder(ClassName var0) {
      return Companion.enumBuilder(var0);
   }

   @JvmStatic
   public static final Builder enumBuilder(String var0) {
      return Companion.enumBuilder(var0);
   }

   @JvmStatic
   public static final Builder expectClassBuilder(ClassName var0) {
      return Companion.expectClassBuilder(var0);
   }

   @JvmStatic
   public static final Builder expectClassBuilder(String var0) {
      return Companion.expectClassBuilder(var0);
   }

   @JvmStatic
   public static final Builder funInterfaceBuilder(ClassName var0) {
      return Companion.funInterfaceBuilder(var0);
   }

   @JvmStatic
   public static final Builder funInterfaceBuilder(String var0) {
      return Companion.funInterfaceBuilder(var0);
   }

   private final boolean getHasInitializer() {
      boolean var1;
      if (this.initializerIndex != -1 && this.initializerBlock.isNotEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private final boolean getHasNoBody() {
      boolean var1 = ((Collection)this.propertySpecs).isEmpty();
      boolean var2 = true;
      if (var1 ^ true) {
         Map var4 = this.constructorProperties();
         Iterator var3 = this.propertySpecs.iterator();

         while(var3.hasNext()) {
            if (!var4.containsKey(((PropertySpec)var3.next()).getName())) {
               return false;
            }
         }
      }

      if (this.enumConstants.isEmpty() && this.initializerBlock.isEmpty()) {
         label29: {
            FunSpec var5 = this.primaryConstructor;
            if (var5 != null) {
               CodeBlock var6 = var5.getBody();
               if (var6 != null) {
                  var1 = var6.isEmpty();
                  break label29;
               }
            }

            var1 = true;
         }

         if (var1 && this.funSpecs.isEmpty() && this.typeSpecs.isEmpty()) {
            var1 = var2;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   @JvmStatic
   public static final Builder interfaceBuilder(ClassName var0) {
      return Companion.interfaceBuilder(var0);
   }

   @JvmStatic
   public static final Builder interfaceBuilder(String var0) {
      return Companion.interfaceBuilder(var0);
   }

   private final boolean isPropertyInitializerConstructorParameter(PropertySpec var1, ParameterSpec var2) {
      return Intrinsics.areEqual(CodeBlock.Companion.of("%N", var2).toString(), UtilKt.escapeIfNecessary(String.valueOf(var1.getInitializer()), false));
   }

   private final CodeBlock kdocWithConstructorParameters() {
      FunSpec var3 = this.primaryConstructor;
      if (var3 != null && !var3.getParameters().isEmpty()) {
         Map var6 = this.constructorProperties();
         Iterable var11 = (Iterable)this.primaryConstructor.getParameters();
         Collection var5 = (Collection)(new ArrayList());
         Iterator var9 = var11.iterator();

         while(true) {
            boolean var2 = var9.hasNext();
            boolean var1 = true;
            if (!var2) {
               List var14 = (List)var5;
               CodeBlock.Builder var16 = UtilKt.ensureEndsWithNewLine(this.kdoc).toBuilder();
               Iterator var15 = ((Iterable)var14).iterator();

               for(int var10 = 0; var15.hasNext(); ++var10) {
                  Object var17 = var15.next();
                  if (var10 < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  ParameterSpec var18 = (ParameterSpec)var17;
                  if (var10 == 0 && this.kdoc.isNotEmpty()) {
                     var16.add("\n");
                  }

                  var16.add("@param %L %L", var18.getName(), UtilKt.ensureEndsWithNewLine(var18.getKdoc()));
               }

               return var16.build();
            }

            Object var7;
            ParameterSpec var8;
            CodeBlock var13;
            label43: {
               var7 = var9.next();
               var8 = (ParameterSpec)var7;
               PropertySpec var12 = (PropertySpec)var6.get(var8.getName());
               if (var12 != null) {
                  CodeBlock var4 = var12.getKdoc();
                  var13 = var4;
                  if (var4 != null) {
                     break label43;
                  }
               }

               var13 = CodeBlock.Companion.getEMPTY$kotlinpoet();
            }

            if (!var8.getKdoc().isNotEmpty() || !var13.isNotEmpty() || Intrinsics.areEqual(var8.getKdoc(), var13)) {
               var1 = false;
            }

            if (var1) {
               var5.add(var7);
            }
         }
      } else {
         return UtilKt.ensureEndsWithNewLine(this.kdoc);
      }
   }

   @JvmStatic
   public static final Builder objectBuilder(ClassName var0) {
      return Companion.objectBuilder(var0);
   }

   @JvmStatic
   public static final Builder objectBuilder(String var0) {
      return Companion.objectBuilder(var0);
   }

   // $FF: synthetic method
   public static Builder toBuilder$default(TypeSpec var0, Kind var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.kind;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.name;
      }

      return var0.toBuilder(var1, var2);
   }

   @JvmStatic
   public static final Builder valueClassBuilder(String var0) {
      return Companion.valueClassBuilder(var0);
   }

   public final void emit$kotlinpoet(CodeWriter var1, String var2, Set<? extends KModifier> var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      Intrinsics.checkNotNullParameter(var3, "implicitModifiers");
      boolean var8;
      if (!this.modifiers.contains(KModifier.EXTERNAL) && !var4) {
         var8 = false;
      } else {
         var8 = true;
      }

      int var7;
      label42960: {
         label42959: {
            Throwable var10000;
            label43000: {
               var7 = var1.getStatementLine();
               var1.setStatementLine(-1);
               Map var12 = this.constructorProperties();
               CodeBlock var11 = CodeBlocks.joinToCode$default((Collection)this.superclassConstructorParameters, (CharSequence)null, (CharSequence)null, (CharSequence)null, 7, (Object)null);
               FunSpec var5130;
               Iterator var5136;
               boolean var10001;
               Iterator var5160;
               if (var2 != null) {
                  try {
                     var1.emitKdoc(this.kdocWithConstructorParameters());
                     var1.emitAnnotations(this.annotationSpecs, false);
                     var1.emitCode("%N", var2);
                     if (var11.isNotEmpty()) {
                        CodeWriter.emit$default(var1, "(", false, 2, (Object)null);
                        CodeWriter.emitCode$default(var1, var11, false, false, 6, (Object)null);
                        CodeWriter.emit$default(var1, ")", false, 2, (Object)null);
                     }
                  } catch (Throwable var5114) {
                     var10000 = var5114;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     var4 = this.getHasNoBody();
                  } catch (Throwable var5111) {
                     var10000 = var5111;
                     var10001 = false;
                     break label43000;
                  }

                  if (var4) {
                     var1.setStatementLine(var7);
                     return;
                  }

                  try {
                     CodeWriter.emit$default(var1, " {\n", false, 2, (Object)null);
                  } catch (Throwable var5110) {
                     var10000 = var5110;
                     var10001 = false;
                     break label43000;
                  }
               } else {
                  label42999: {
                     List var5131;
                     Iterable var5137;
                     ArrayList var5139;
                     label42972: {
                        try {
                           if (this.isAnonymousClass) {
                              var1.emitCode("object");
                              var4 = Intrinsics.areEqual(this.superclass, TypeNames.ANY);
                              break label42972;
                           }
                        } catch (Throwable var5127) {
                           var10000 = var5127;
                           var10001 = false;
                           break label43000;
                        }

                        Set var10;
                        try {
                           var1.emitKdoc(this.kdocWithConstructorParameters());
                           var1.emitAnnotations(this.annotationSpecs, false);
                           var10 = this.modifiers;
                        } catch (Throwable var5103) {
                           var10000 = var5103;
                           var10001 = false;
                           break label43000;
                        }

                        Set var9;
                        if (var4) {
                           try {
                              var9 = SetsKt.setOf(new KModifier[]{KModifier.PUBLIC, KModifier.EXTERNAL});
                           } catch (Throwable var5102) {
                              var10000 = var5102;
                              var10001 = false;
                              break label43000;
                           }
                        } else {
                           try {
                              var9 = SetsKt.setOf(KModifier.PUBLIC);
                           } catch (Throwable var5101) {
                              var10000 = var5101;
                              var10001 = false;
                              break label43000;
                           }
                        }

                        try {
                           var1.emitModifiers(var10, var9);
                           CodeWriter.emit$default(var1, this.kind.getDeclarationKeyword$kotlinpoet(), false, 2, (Object)null);
                           if (this.name != null) {
                              var1.emitCode(" %N", this);
                           }
                        } catch (Throwable var5122) {
                           var10000 = var5122;
                           var10001 = false;
                           break label43000;
                        }

                        try {
                           var1.emitTypeVariables(this.typeVariables);
                           var5130 = this.primaryConstructor;
                        } catch (Throwable var5100) {
                           var10000 = var5100;
                           var10001 = false;
                           break label43000;
                        }

                        boolean var5;
                        if (var5130 != null) {
                           label42901: {
                              label42900: {
                                 try {
                                    var1.pushType(this);
                                    if (!((Collection)var5130.getAnnotations()).isEmpty()) {
                                       break label42900;
                                    }
                                 } catch (Throwable var5121) {
                                    var10000 = var5121;
                                    var10001 = false;
                                    break label43000;
                                 }

                                 var5 = false;
                                 break label42901;
                              }

                              var5 = true;
                           }

                           boolean var6;
                           label42894: {
                              label42893: {
                                 try {
                                    if (!(((Collection)var5130.getAnnotations()).isEmpty() ^ true) && !(((Collection)var5130.getModifiers()).isEmpty() ^ true)) {
                                       break label42893;
                                    }
                                 } catch (Throwable var5120) {
                                    var10000 = var5120;
                                    var10001 = false;
                                    break label43000;
                                 }

                                 var6 = true;
                                 break label42894;
                              }

                              var6 = false;
                           }

                           try {
                              var4 = ((Collection)var5130.getAnnotations()).isEmpty();
                           } catch (Throwable var5099) {
                              var10000 = var5099;
                              var10001 = false;
                              break label43000;
                           }

                           if (var4 ^ true) {
                              try {
                                 CodeWriter.emit$default(var1, " ", false, 2, (Object)null);
                                 var1.emitAnnotations(var5130.getAnnotations(), true);
                              } catch (Throwable var5098) {
                                 var10000 = var5098;
                                 var10001 = false;
                                 break label43000;
                              }
                           }

                           label42974: {
                              try {
                                 if (!(((Collection)var5130.getModifiers()).isEmpty() ^ true)) {
                                    break label42974;
                                 }
                              } catch (Throwable var5112) {
                                 var10000 = var5112;
                                 var10001 = false;
                                 break label43000;
                              }

                              if (!var5) {
                                 try {
                                    CodeWriter.emit$default(var1, " ", false, 2, (Object)null);
                                 } catch (Throwable var5097) {
                                    var10000 = var5097;
                                    var10001 = false;
                                    break label43000;
                                 }
                              }

                              try {
                                 CodeWriter.emitModifiers$default(var1, var5130.getModifiers(), (Set)null, 2, (Object)null);
                              } catch (Throwable var5096) {
                                 var10000 = var5096;
                                 var10001 = false;
                                 break label43000;
                              }
                           }

                           if (var6) {
                              try {
                                 CodeWriter.emit$default(var1, "constructor", false, 2, (Object)null);
                              } catch (Throwable var5095) {
                                 var10000 = var5095;
                                 var10001 = false;
                                 break label43000;
                              }
                           }

                           try {
                              var5131 = var5130.getParameters();
                              Function1 var5132 = new Function1<ParameterSpec, Unit>(var12, var1) {
                                 final CodeWriter $codeWriter;
                                 final Map<String, PropertySpec> $constructorProperties;

                                 {
                                    this.$constructorProperties = var1;
                                    this.$codeWriter = var2;
                                 }

                                 public final void invoke(ParameterSpec var1) {
                                    Intrinsics.checkNotNullParameter(var1, "param");
                                    PropertySpec var2 = (PropertySpec)this.$constructorProperties.get(var1.getName());
                                    if (var2 != null) {
                                       PropertySpec.emit$kotlinpoet$default(var2, this.$codeWriter, SetsKt.setOf(KModifier.PUBLIC), false, false, true, false, 8, (Object)null);
                                       var1.emitDefaultValue$kotlinpoet(this.$codeWriter);
                                    } else {
                                       ParameterSpec.emit$kotlinpoet$default(var1, this.$codeWriter, false, true, false, 2, (Object)null);
                                    }

                                 }
                              };
                              ParameterSpecKt.emit(var5131, var1, true, (Function1)var5132);
                              var1.popType();
                           } catch (Throwable var5094) {
                              var10000 = var5094;
                              var10001 = false;
                              break label43000;
                           }
                        }

                        Iterable var5133;
                        Collection var5135;
                        try {
                           var5133 = (Iterable)CollectionsKt.listOf(this.superclass);
                           ArrayList var5134 = new ArrayList();
                           var5135 = (Collection)var5134;
                           var5136 = var5133.iterator();
                        } catch (Throwable var5093) {
                           var10000 = var5093;
                           var10001 = false;
                           break label43000;
                        }

                        while(true) {
                           try {
                              if (!var5136.hasNext()) {
                                 break;
                              }

                              Object var13 = var5136.next();
                              if (Intrinsics.areEqual((TypeName)var13, TypeNames.ANY) ^ true) {
                                 var5135.add(var13);
                              }
                           } catch (Throwable var5119) {
                              var10000 = var5119;
                              var10001 = false;
                              break label43000;
                           }
                        }

                        Collection var5149;
                        try {
                           var5137 = (Iterable)((List)var5135);
                           ArrayList var5138 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5137, 10));
                           var5149 = (Collection)var5138;
                           var5136 = var5137.iterator();
                        } catch (Throwable var5092) {
                           var10000 = var5092;
                           var10001 = false;
                           break label43000;
                        }

                        while(true) {
                           try {
                              var4 = var5136.hasNext();
                           } catch (Throwable var5087) {
                              var10000 = var5087;
                              var10001 = false;
                              break label43000;
                           }

                           String var5140 = "%T";
                           if (!var4) {
                              Collection var5157;
                              try {
                                 var5149 = (Collection)((List)var5149);
                                 var5133 = (Iterable)this.superinterfaces.entrySet();
                                 var5139 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5133, 10));
                                 var5157 = (Collection)var5139;
                                 var5136 = var5133.iterator();
                              } catch (Throwable var5086) {
                                 var10000 = var5086;
                                 var10001 = false;
                                 break label43000;
                              }

                              while(true) {
                                 TypeName var5141;
                                 CodeBlock var5159;
                                 try {
                                    if (!var5136.hasNext()) {
                                       break;
                                    }

                                    Map.Entry var15 = (Map.Entry)var5136.next();
                                    var5141 = (TypeName)var15.getKey();
                                    var5159 = (CodeBlock)var15.getValue();
                                 } catch (Throwable var5115) {
                                    var10000 = var5115;
                                    var10001 = false;
                                    break label43000;
                                 }

                                 if (var5159 == null) {
                                    try {
                                       var11 = CodeBlock.Companion.of(var5140, var5141);
                                    } catch (Throwable var5085) {
                                       var10000 = var5085;
                                       var10001 = false;
                                       break label43000;
                                    }
                                 } else {
                                    try {
                                       var11 = CodeBlock.Companion.of("%T by %L", var5141, var5159);
                                    } catch (Throwable var5084) {
                                       var10000 = var5084;
                                       var10001 = false;
                                       break label43000;
                                    }
                                 }

                                 try {
                                    var5157.add(var11);
                                 } catch (Throwable var5083) {
                                    var10000 = var5083;
                                    var10001 = false;
                                    break label43000;
                                 }
                              }

                              try {
                                 var5131 = CollectionsKt.plus(var5149, (Iterable)((List)var5157));
                                 if (((Collection)var5131).isEmpty() ^ true) {
                                    CodeWriter.emitCode$default(var1, CodeBlocks.joinToCode$default((Collection)var5131, (CharSequence)", ", (CharSequence)" : ", (CharSequence)null, 4, (Object)null), false, false, 6, (Object)null);
                                 }
                              } catch (Throwable var5082) {
                                 var10000 = var5082;
                                 var10001 = false;
                                 break label43000;
                              }

                              try {
                                 var1.emitWhereBlock(this.typeVariables);
                                 if (this.getHasNoBody()) {
                                    CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                                    break label42959;
                                 }
                              } catch (Throwable var5113) {
                                 var10000 = var5113;
                                 var10001 = false;
                                 break label43000;
                              }

                              var5140 = "\n";

                              try {
                                 CodeWriter.emit$default(var1, " {\n", false, 2, (Object)null);
                                 break label42999;
                              } catch (Throwable var5081) {
                                 var10000 = var5081;
                                 var10001 = false;
                                 break label43000;
                              }
                           }

                           CodeBlock var5144;
                           label43001: {
                              TypeName var5142;
                              label42870: {
                                 label42869: {
                                    label42980: {
                                       Iterable var14;
                                       try {
                                          var5142 = (TypeName)var5136.next();
                                          if (this.primaryConstructor != null) {
                                             break label42870;
                                          }

                                          var14 = (Iterable)this.funSpecs;
                                          if (var14 instanceof Collection && ((Collection)var14).isEmpty()) {
                                             break label42980;
                                          }
                                       } catch (Throwable var5118) {
                                          var10000 = var5118;
                                          var10001 = false;
                                          break label43000;
                                       }

                                       Iterator var5154;
                                       try {
                                          var5154 = var14.iterator();
                                       } catch (Throwable var5091) {
                                          var10000 = var5091;
                                          var10001 = false;
                                          break label43000;
                                       }

                                       try {
                                          do {
                                             if (!var5154.hasNext()) {
                                                break label42980;
                                             }
                                          } while(!((FunSpec)var5154.next()).isConstructor());
                                       } catch (Throwable var5117) {
                                          var10000 = var5117;
                                          var10001 = false;
                                          break label43000;
                                       }

                                       var5 = false;
                                       break label42869;
                                    }

                                    var5 = true;
                                 }

                                 if (!var5) {
                                    try {
                                       var5144 = CodeBlock.Companion.of("%T", var5142);
                                       break label43001;
                                    } catch (Throwable var5090) {
                                       var10000 = var5090;
                                       var10001 = false;
                                       break label43000;
                                    }
                                 }
                              }

                              if (!var8) {
                                 try {
                                    if (!this.modifiers.contains(KModifier.EXPECT)) {
                                       var5144 = CodeBlock.Companion.of("%T(%L)", var5142, var11);
                                       break label43001;
                                    }
                                 } catch (Throwable var5116) {
                                    var10000 = var5116;
                                    var10001 = false;
                                    break label43000;
                                 }
                              }

                              try {
                                 var5144 = CodeBlock.Companion.of("%T", var5142);
                              } catch (Throwable var5089) {
                                 var10000 = var5089;
                                 var10001 = false;
                                 break label43000;
                              }
                           }

                           try {
                              var5149.add(var5144);
                           } catch (Throwable var5088) {
                              var10000 = var5088;
                              var10001 = false;
                              break label43000;
                           }
                        }
                     }

                     if (!var4) {
                        label43002: {
                           if (!var8) {
                              try {
                                 if (!this.modifiers.contains(KModifier.EXPECT)) {
                                    var5131 = CollectionsKt.listOf(CodeBlock.Companion.of(" %T(%L)", this.superclass, var11));
                                    break label43002;
                                 }
                              } catch (Throwable var5126) {
                                 var10000 = var5126;
                                 var10001 = false;
                                 break label43000;
                              }
                           }

                           try {
                              var5131 = CollectionsKt.listOf(CodeBlock.Companion.of(" %T", this.superclass));
                           } catch (Throwable var5109) {
                              var10000 = var5109;
                              var10001 = false;
                              break label43000;
                           }
                        }
                     } else {
                        try {
                           var5131 = CollectionsKt.emptyList();
                        } catch (Throwable var5108) {
                           var10000 = var5108;
                           var10001 = false;
                           break label43000;
                        }
                     }

                     Collection var5145;
                     label42985: {
                        Collection var5147;
                        label42934: {
                           try {
                              var5145 = (Collection)var5131;
                              if (this.superinterfaces.isEmpty() ^ true) {
                                 var5137 = (Iterable)this.superinterfaces.keySet();
                                 var5139 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5137, 10));
                                 var5147 = (Collection)var5139;
                                 var5160 = var5137.iterator();
                                 break label42934;
                              }
                           } catch (Throwable var5125) {
                              var10000 = var5125;
                              var10001 = false;
                              break label43000;
                           }

                           try {
                              var5131 = CollectionsKt.emptyList();
                              break label42985;
                           } catch (Throwable var5106) {
                              var10000 = var5106;
                              var10001 = false;
                              break label43000;
                           }
                        }

                        while(true) {
                           try {
                              if (!var5160.hasNext()) {
                                 break;
                              }

                              TypeName var5152 = (TypeName)var5160.next();
                              var5147.add(CodeBlock.Companion.of(" %T", var5152));
                           } catch (Throwable var5124) {
                              var10000 = var5124;
                              var10001 = false;
                              break label43000;
                           }
                        }

                        try {
                           var5131 = (List)var5147;
                        } catch (Throwable var5107) {
                           var10000 = var5107;
                           var10001 = false;
                           break label43000;
                        }
                     }

                     try {
                        var5131 = CollectionsKt.plus(var5145, (Iterable)var5131);
                        if (((Collection)var5131).isEmpty() ^ true) {
                           var1.emitCode(" :");
                           CodeWriter.emitCode$default(var1, CodeBlocks.joinToCode$default((Collection)var5131, (CharSequence)",", (CharSequence)null, (CharSequence)null, 6, (Object)null), false, false, 6, (Object)null);
                        }
                     } catch (Throwable var5105) {
                        var10000 = var5105;
                        var10001 = false;
                        break label43000;
                     }

                     try {
                        if (this.getHasNoBody()) {
                           CodeWriter.emit$default(var1, " {\n}", false, 2, (Object)null);
                           break label42960;
                        }
                     } catch (Throwable var5123) {
                        var10000 = var5123;
                        var10001 = false;
                        break label43000;
                     }

                     try {
                        CodeWriter.emit$default(var1, " {\n", false, 2, (Object)null);
                     } catch (Throwable var5104) {
                        var10000 = var5104;
                        var10001 = false;
                        break label43000;
                     }
                  }
               }

               Ref.BooleanRef var5150;
               try {
                  var1.pushType(this);
                  CodeWriter.indent$default(var1, 0, 1, (Object)null);
                  var5150 = new Ref.BooleanRef();
                  var5150.element = true;
                  var5160 = this.enumConstants.entrySet().iterator();
               } catch (Throwable var5079) {
                  var10000 = var5079;
                  var10001 = false;
                  break label43000;
               }

               while(true) {
                  String var5146;
                  TypeSpec var5156;
                  try {
                     if (!var5160.hasNext()) {
                        break;
                     }

                     Map.Entry var5153 = (Map.Entry)var5160.next();
                     var5146 = (String)var5153.getKey();
                     var5156 = (TypeSpec)var5153.getValue();
                     if (!var5150.element) {
                        CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5080) {
                     var10000 = var5080;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     emit$kotlinpoet$default(var5156, var1, var5146, (Set)null, false, 12, (Object)null);
                     CodeWriter.emit$default(var1, ",", false, 2, (Object)null);
                     var5150.element = false;
                  } catch (Throwable var5078) {
                     var10000 = var5078;
                     var10001 = false;
                     break label43000;
                  }
               }

               label42988: {
                  try {
                     if (!this.isEnum) {
                        break label42988;
                     }

                     if (!var5150.element) {
                        CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5077) {
                     var10000 = var5077;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     if (!(((Collection)this.propertySpecs).isEmpty() ^ true) && !(((Collection)this.funSpecs).isEmpty() ^ true) && !(((Collection)this.typeSpecs).isEmpty() ^ true)) {
                        break label42988;
                     }
                  } catch (Throwable var5076) {
                     var10000 = var5076;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     CodeWriter.emit$default(var1, ";\n", false, 2, (Object)null);
                  } catch (Throwable var5075) {
                     var10000 = var5075;
                     var10001 = false;
                     break label43000;
                  }
               }

               Iterator var5158;
               Ref.BooleanRef var5161;
               try {
                  var4 = this.getHasInitializer();
                  var5161 = new Ref.BooleanRef();
                  var5158 = this.propertySpecs.iterator();
               } catch (Throwable var5074) {
                  var10000 = var5074;
                  var10001 = false;
                  break label43000;
               }

               int var5129 = 0;
               Map var5148 = var12;

               while(true) {
                  PropertySpec var5143;
                  try {
                     if (!var5158.hasNext()) {
                        break;
                     }

                     var5143 = (PropertySpec)var5158.next();
                     if (var5129 == this.initializerIndex) {
                        emit$possiblyEmitInitializer(var5161, var4, var5150, var1, this);
                     }
                  } catch (Throwable var5071) {
                     var10000 = var5071;
                     var10001 = false;
                     break label43000;
                  }

                  label42990: {
                     try {
                        if (var5148.containsKey(var5143.getName())) {
                           break label42990;
                        }
                     } catch (Throwable var5073) {
                        var10000 = var5073;
                        var10001 = false;
                        break label43000;
                     }

                     try {
                        if (!var5150.element) {
                           CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                        }
                     } catch (Throwable var5072) {
                        var10000 = var5072;
                        var10001 = false;
                        break label43000;
                     }

                     try {
                        PropertySpec.emit$kotlinpoet$default(var5143, var1, this.kind.implicitPropertyModifiers$kotlinpoet(this.modifiers), false, false, false, false, 60, (Object)null);
                        var5150.element = false;
                     } catch (Throwable var5070) {
                        var10000 = var5070;
                        var10001 = false;
                        break label43000;
                     }
                  }

                  ++var5129;
               }

               try {
                  emit$possiblyEmitInitializer(var5161, var4, var5150, var1, this);
                  var5130 = this.primaryConstructor;
               } catch (Throwable var5069) {
                  var10000 = var5069;
                  var10001 = false;
                  break label43000;
               }

               if (var5130 != null) {
                  try {
                     if (var5130.getBody().isNotEmpty()) {
                        CodeWriter.emit$default(var1, "init {\n", false, 2, (Object)null);
                        CodeWriter.indent$default(var1, 0, 1, (Object)null);
                        CodeWriter.emitCode$default(var1, this.primaryConstructor.getBody(), false, false, 6, (Object)null);
                        CodeWriter.unindent$default(var1, 0, 1, (Object)null);
                        CodeWriter.emit$default(var1, "}\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5068) {
                     var10000 = var5068;
                     var10001 = false;
                     break label43000;
                  }
               }

               try {
                  var5160 = this.funSpecs.iterator();
               } catch (Throwable var5066) {
                  var10000 = var5066;
                  var10001 = false;
                  break label43000;
               }

               while(true) {
                  FunSpec var5151;
                  try {
                     if (!var5160.hasNext()) {
                        break;
                     }

                     var5151 = (FunSpec)var5160.next();
                     if (!var5151.isConstructor()) {
                        continue;
                     }

                     if (!var5150.element) {
                        CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5067) {
                     var10000 = var5067;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     var5151.emit$kotlinpoet(var1, this.name, this.kind.implicitFunctionModifiers$kotlinpoet(SetsKt.plus(this.modifiers, (Iterable)var3)), false);
                     var5150.element = false;
                  } catch (Throwable var5065) {
                     var10000 = var5065;
                     var10001 = false;
                     break label43000;
                  }
               }

               try {
                  var5136 = this.funSpecs.iterator();
               } catch (Throwable var5063) {
                  var10000 = var5063;
                  var10001 = false;
                  break label43000;
               }

               while(true) {
                  try {
                     if (!var5136.hasNext()) {
                        break;
                     }

                     var5130 = (FunSpec)var5136.next();
                     if (var5130.isConstructor()) {
                        continue;
                     }

                     if (!var5150.element) {
                        CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5064) {
                     var10000 = var5064;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     var5130.emit$kotlinpoet(var1, this.name, this.kind.implicitFunctionModifiers$kotlinpoet(SetsKt.plus(this.modifiers, (Iterable)var3)), true);
                     var5150.element = false;
                  } catch (Throwable var5062) {
                     var10000 = var5062;
                     var10001 = false;
                     break label43000;
                  }
               }

               try {
                  var5160 = this.typeSpecs.iterator();
               } catch (Throwable var5060) {
                  var10000 = var5060;
                  var10001 = false;
                  break label43000;
               }

               while(true) {
                  TypeSpec var5155;
                  try {
                     if (!var5160.hasNext()) {
                        break;
                     }

                     var5155 = (TypeSpec)var5160.next();
                     if (!var5150.element) {
                        CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5061) {
                     var10000 = var5061;
                     var10001 = false;
                     break label43000;
                  }

                  try {
                     var5155.emit$kotlinpoet(var1, (String)null, this.kind.implicitTypeModifiers$kotlinpoet(SetsKt.plus(this.modifiers, (Iterable)var3)), var8);
                     var5150.element = false;
                  } catch (Throwable var5059) {
                     var10000 = var5059;
                     var10001 = false;
                     break label43000;
                  }
               }

               try {
                  CodeWriter.unindent$default(var1, 0, 1, (Object)null);
                  var1.popType();
                  CodeWriter.emit$default(var1, "}", false, 2, (Object)null);
               } catch (Throwable var5058) {
                  var10000 = var5058;
                  var10001 = false;
                  break label43000;
               }

               if (var2 == null) {
                  try {
                     if (!this.isAnonymousClass) {
                        CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
                     }
                  } catch (Throwable var5057) {
                     var10000 = var5057;
                     var10001 = false;
                     break label43000;
                  }
               }

               var1.setStatementLine(var7);
               return;
            }

            Throwable var5128 = var10000;
            var1.setStatementLine(var7);
            throw var5128;
         }

         var1.setStatementLine(var7);
         return;
      }

      var1.setStatementLine(var7);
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

   public final List<AnnotationSpec> getAnnotationSpecs() {
      return this.annotationSpecs;
   }

   public final Map<String, TypeSpec> getEnumConstants() {
      return this.enumConstants;
   }

   public final List<FunSpec> getFunSpecs() {
      return this.funSpecs;
   }

   public final CodeBlock getInitializerBlock() {
      return this.initializerBlock;
   }

   public final int getInitializerIndex() {
      return this.initializerIndex;
   }

   public final CodeBlock getKdoc() {
      return this.kdoc;
   }

   public final Kind getKind() {
      return this.kind;
   }

   public final Set<KModifier> getModifiers() {
      return this.modifiers;
   }

   public final String getName() {
      return this.name;
   }

   public final Set<String> getNestedTypesSimpleNames$kotlinpoet() {
      return this.nestedTypesSimpleNames;
   }

   public List<Element> getOriginatingElements() {
      return this.delegateOriginatingElements.getOriginatingElements();
   }

   public final FunSpec getPrimaryConstructor() {
      return this.primaryConstructor;
   }

   public final List<PropertySpec> getPropertySpecs() {
      return this.propertySpecs;
   }

   public final TypeName getSuperclass() {
      return this.superclass;
   }

   public final List<CodeBlock> getSuperclassConstructorParameters() {
      return this.superclassConstructorParameters;
   }

   public final Map<TypeName, CodeBlock> getSuperinterfaces() {
      return this.superinterfaces;
   }

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public final List<TypeSpec> getTypeSpecs() {
      return this.typeSpecs;
   }

   public final List<TypeVariableName> getTypeVariables() {
      return this.typeVariables;
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public final boolean isAnnotation() {
      return this.isAnnotation;
   }

   public final boolean isAnonymousClass() {
      return this.isAnonymousClass;
   }

   public final boolean isCompanion() {
      return this.isCompanion;
   }

   public final boolean isEnum() {
      return this.isEnum;
   }

   public final boolean isFunctionalInterface() {
      return this.isFunctionalInterface;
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
      return toBuilder$default(this, (Kind)null, (String)null, 3, (Object)null);
   }

   public final Builder toBuilder(Kind var1) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      return toBuilder$default(this, var1, (String)null, 2, (Object)null);
   }

   public final Builder toBuilder(Kind var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Builder var3 = new Builder(var1, var2, new KModifier[0]);
      CollectionsKt.addAll((Collection)var3.getModifiers(), (Iterable)this.modifiers);
      var3.getKdoc$kotlinpoet().add(this.kdoc);
      CollectionsKt.addAll((Collection)var3.getAnnotationSpecs(), (Iterable)this.annotationSpecs);
      CollectionsKt.addAll((Collection)var3.getTypeVariables(), (Iterable)this.typeVariables);
      var3.setSuperclass$kotlinpoet(this.superclass);
      CollectionsKt.addAll((Collection)var3.getSuperclassConstructorParameters(), (Iterable)this.superclassConstructorParameters);
      var3.getEnumConstants().putAll(this.enumConstants);
      CollectionsKt.addAll((Collection)var3.getPropertySpecs(), (Iterable)this.propertySpecs);
      CollectionsKt.addAll((Collection)var3.getFunSpecs(), (Iterable)this.funSpecs);
      CollectionsKt.addAll((Collection)var3.getTypeSpecs(), (Iterable)this.typeSpecs);
      var3.getInitializerBlock$kotlinpoet().add(this.initializerBlock);
      var3.setInitializerIndex(this.initializerIndex);
      var3.getSuperinterfaces().putAll(this.superinterfaces);
      var3.setPrimaryConstructor$kotlinpoet(this.primaryConstructor);
      var3.getTags().putAll(this.tagMap.getTags());
      CollectionsKt.addAll((Collection)var3.getOriginatingElements(), (Iterable)this.getOriginatingElements());
      return var3;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         emit$kotlinpoet$default(this, (CodeWriter)var1, (String)null, (Set)null, false, 12, (Object)null);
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
      d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B-\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0002\u0010\nJ\u000e\u0010^\u001a\u00020\u00002\u0006\u0010_\u001a\u00020\rJ\u000e\u0010^\u001a\u00020\u00002\u0006\u0010`\u001a\u00020aJ\u0014\u0010^\u001a\u00020\u00002\n\u0010`\u001a\u0006\u0012\u0002\b\u00030bH\u0007J\u0012\u0010^\u001a\u00020\u00002\n\u0010`\u001a\u0006\u0012\u0002\b\u00030VJ\u0014\u0010c\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0dJ\u001a\u0010e\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010f\u001a\u00020\u0012H\u0007J\u000e\u0010g\u001a\u00020\u00002\u0006\u0010h\u001a\u00020\u0016J\u0014\u0010i\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160dJ\u000e\u0010j\u001a\u00020\u00002\u0006\u0010k\u001a\u00020QJ\u000e\u0010l\u001a\u00020\u00002\u0006\u0010k\u001a\u00020QJ'\u0010l\u001a\u00020\u00002\u0006\u0010m\u001a\u00020\u00062\u0012\u0010n\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0\b\"\u00020W¢\u0006\u0002\u0010oJ\u001f\u0010p\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0002\u0010qJ\u0014\u0010p\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0dJ\u0014\u0010r\u001a\u00020\u00002\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0dJ\u000e\u0010s\u001a\u00020\u00002\u0006\u0010t\u001a\u00020HJ/\u0010s\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010u\u001a\u00020K2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0002\u0010vJ$\u0010s\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010u\u001a\u00020K2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0dJ1\u0010s\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010u\u001a\u00020w2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\tH\u0007¢\u0006\u0002\u0010xJ&\u0010s\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010u\u001a\u00020w2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0dH\u0007J3\u0010s\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010u\u001a\u0006\u0012\u0002\b\u00030V2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t¢\u0006\u0002\u0010yJ(\u0010s\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010u\u001a\u0006\u0012\u0002\b\u00030V2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0dJ\u000e\u0010z\u001a\u00020\u00002\u0006\u0010{\u001a\u00020QJ'\u0010z\u001a\u00020\u00002\u0006\u0010m\u001a\u00020\u00062\u0012\u0010n\u001a\n\u0012\u0006\b\u0001\u0012\u00020W0\b\"\u00020W¢\u0006\u0002\u0010oJ\u0018\u0010|\u001a\u00020\u00002\u0006\u0010}\u001a\u00020K2\b\b\u0002\u0010~\u001a\u00020QJ\u0016\u0010|\u001a\u00020\u00002\u0006\u0010}\u001a\u00020K2\u0006\u0010\u007f\u001a\u00020\u0006J\u001a\u0010|\u001a\u00020\u00002\u0006\u0010}\u001a\u00020w2\b\b\u0002\u0010~\u001a\u00020QH\u0007J\u001c\u0010|\u001a\u00020\u00002\n\u0010}\u001a\u0006\u0012\u0002\b\u00030V2\b\b\u0002\u0010~\u001a\u00020QJ\u001b\u0010|\u001a\u00020\u00002\n\u0010}\u001a\u0006\u0012\u0002\b\u00030V2\u0007\u0010\u0080\u0001\u001a\u00020\u0006J\u0015\u0010\u0081\u0001\u001a\u00020\u00002\f\u0010S\u001a\b\u0012\u0004\u0012\u00020K0dJ\u000f\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010f\u001a\u00020\u0012J\u0010\u0010\u0083\u0001\u001a\u00020\u00002\u0007\u0010\u0084\u0001\u001a\u00020\\J\u0015\u0010\u0085\u0001\u001a\u00020\u00002\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0dJ\u0015\u0010\u0086\u0001\u001a\u00020\u00002\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00120dJ\u0007\u0010\u0087\u0001\u001a\u00020\u0012J\n\u0010\u0088\u0001\u001a\u00030\u0089\u0001H\u0002J\n\u0010\u008a\u0001\u001a\u00030\u0089\u0001H\u0002J\u0010\u0010B\u001a\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010\u0016J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010J\u001a\u00020KJ\u0010\u0010J\u001a\u00020\u00002\u0006\u0010J\u001a\u00020wH\u0007J\u0012\u0010J\u001a\u00020\u00002\n\u0010J\u001a\u0006\u0012\u0002\b\u00030VR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0014\u0010\u0018\u001a\u00020\u0019X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%R\u0014\u0010(\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010%R\u0014\u0010*\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010%R\u0014\u0010,\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010%R\u0014\u0010.\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010%R\u0014\u00100\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010%R\u0014\u00102\u001a\u00020#8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u0010%R\u0014\u00104\u001a\u00020\u0019X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0:¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u000fR\u001c\u0010B\u001a\u0004\u0018\u00010\u0016X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0017\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\f¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u000fR\u001a\u0010J\u001a\u00020KX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0017\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\f¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u000fR\u001f\u0010S\u001a\u0010\u0012\u0004\u0012\u00020K\u0012\u0006\u0012\u0004\u0018\u00010Q0\u0011¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u0014R$\u0010U\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030V\u0012\u0004\u0012\u00020W0\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u0014R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00120\f¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u000fR\u0017\u0010[\u001a\b\u0012\u0004\u0012\u00020\\0\f¢\u0006\b\n\u0000\u001a\u0004\b]\u0010\u000f¨\u0006\u008b\u0001"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "Lcom/squareup/kotlinpoet/OriginatingElementsHolder$Builder;", "kind", "Lcom/squareup/kotlinpoet/TypeSpec$Kind;", "name", "", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "(Lcom/squareup/kotlinpoet/TypeSpec$Kind;Ljava/lang/String;[Lcom/squareup/kotlinpoet/KModifier;)V", "annotationSpecs", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotationSpecs", "()Ljava/util/List;", "enumConstants", "", "Lcom/squareup/kotlinpoet/TypeSpec;", "getEnumConstants", "()Ljava/util/Map;", "funSpecs", "Lcom/squareup/kotlinpoet/FunSpec;", "getFunSpecs", "initializerBlock", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "getInitializerBlock$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "initializerIndex", "", "getInitializerIndex", "()I", "setInitializerIndex", "(I)V", "isAnnotation", "", "isAnnotation$kotlinpoet", "()Z", "isAnonymousClass", "isAnonymousClass$kotlinpoet", "isCompanion", "isCompanion$kotlinpoet", "isEnum", "isEnum$kotlinpoet", "isExternal", "isExternal$kotlinpoet", "isFunInterface", "isFunInterface$kotlinpoet", "isInlineOrValClass", "isInlineOrValClass$kotlinpoet", "isSimpleClass", "isSimpleClass$kotlinpoet", "kdoc", "getKdoc$kotlinpoet", "getKind$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeSpec$Kind;", "setKind$kotlinpoet", "(Lcom/squareup/kotlinpoet/TypeSpec$Kind;)V", "", "getModifiers", "()Ljava/util/Set;", "getName$kotlinpoet", "()Ljava/lang/String;", "originatingElements", "Ljavax/lang/model/element/Element;", "getOriginatingElements", "primaryConstructor", "getPrimaryConstructor$kotlinpoet", "()Lcom/squareup/kotlinpoet/FunSpec;", "setPrimaryConstructor$kotlinpoet", "(Lcom/squareup/kotlinpoet/FunSpec;)V", "propertySpecs", "Lcom/squareup/kotlinpoet/PropertySpec;", "getPropertySpecs", "superclass", "Lcom/squareup/kotlinpoet/TypeName;", "getSuperclass$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeName;", "setSuperclass$kotlinpoet", "(Lcom/squareup/kotlinpoet/TypeName;)V", "superclassConstructorParameters", "Lcom/squareup/kotlinpoet/CodeBlock;", "getSuperclassConstructorParameters", "superinterfaces", "getSuperinterfaces", "tags", "Lkotlin/reflect/KClass;", "", "getTags", "typeSpecs", "getTypeSpecs", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "addAnnotation", "annotationSpec", "annotation", "Lcom/squareup/kotlinpoet/ClassName;", "Ljava/lang/Class;", "addAnnotations", "", "addEnumConstant", "typeSpec", "addFunction", "funSpec", "addFunctions", "addInitializerBlock", "block", "addKdoc", "format", "args", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "addModifiers", "([Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "addProperties", "addProperty", "propertySpec", "type", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "addSuperclassConstructorParameter", "codeBlock", "addSuperinterface", "superinterface", "delegate", "constructorParameter", "constructorParameterName", "addSuperinterfaces", "addType", "addTypeVariable", "typeVariable", "addTypeVariables", "addTypes", "build", "checkCanHaveInitializerBlocks", "", "checkCanHaveSuperclass", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder>, OriginatingElementsHolder.Builder<Builder> {
      private final List<AnnotationSpec> annotationSpecs;
      private final Map<String, TypeSpec> enumConstants;
      private final List<FunSpec> funSpecs;
      private final CodeBlock.Builder initializerBlock;
      private int initializerIndex;
      private final CodeBlock.Builder kdoc;
      private Kind kind;
      private final Set<KModifier> modifiers;
      private final String name;
      private final List<Element> originatingElements;
      private FunSpec primaryConstructor;
      private final List<PropertySpec> propertySpecs;
      private TypeName superclass;
      private final List<CodeBlock> superclassConstructorParameters;
      private final Map<TypeName, CodeBlock> superinterfaces;
      private final Map<KClass<?>, Object> tags;
      private final List<TypeSpec> typeSpecs;
      private final List<TypeVariableName> typeVariables;

      public Builder(Kind var1, String var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "kind");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         super();
         this.kind = var1;
         this.name = var2;
         this.kdoc = CodeBlock.Companion.builder();
         this.superclass = (TypeName)TypeNames.ANY;
         this.initializerBlock = CodeBlock.Companion.builder();
         this.initializerIndex = -1;
         this.tags = (Map)(new LinkedHashMap());
         this.originatingElements = (List)(new ArrayList());
         this.modifiers = SetsKt.mutableSetOf(Arrays.copyOf(var3, var3.length));
         this.superinterfaces = (Map)(new LinkedHashMap());
         this.enumConstants = (Map)(new LinkedHashMap());
         this.annotationSpecs = (List)(new ArrayList());
         this.typeVariables = (List)(new ArrayList());
         this.superclassConstructorParameters = (List)(new ArrayList());
         this.propertySpecs = (List)(new ArrayList());
         this.funSpecs = (List)(new ArrayList());
         this.typeSpecs = (List)(new ArrayList());
      }

      // $FF: synthetic method
      public static Builder addEnumConstant$default(Builder var0, String var1, TypeSpec var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = TypeSpec.Companion.anonymousClassBuilder().build();
         }

         return var0.addEnumConstant(var1, var2);
      }

      // $FF: synthetic method
      public static Builder addSuperinterface$default(Builder var0, TypeName var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.addSuperinterface(var1, var2);
      }

      // $FF: synthetic method
      public static Builder addSuperinterface$default(Builder var0, Type var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.addSuperinterface(var1, var2);
      }

      // $FF: synthetic method
      public static Builder addSuperinterface$default(Builder var0, KClass var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.addSuperinterface(var1, var2);
      }

      private final void checkCanHaveInitializerBlocks() {
         boolean var1;
         if (!this.isSimpleClass$kotlinpoet() && !this.isEnum$kotlinpoet() && this.kind != TypeSpec.Kind.OBJECT) {
            var1 = false;
         } else {
            var1 = true;
         }

         StringBuilder var2;
         if (var1) {
            if (!(this.modifiers.contains(KModifier.EXPECT) ^ true)) {
               var2 = new StringBuilder();
               var2.append("expect ");
               var2.append(this.kind);
               var2.append(" can't have initializer blocks");
               throw new IllegalStateException(var2.toString().toString());
            }
         } else {
            var2 = new StringBuilder();
            var2.append(this.kind);
            var2.append(" can't have initializer blocks");
            throw new IllegalStateException(var2.toString().toString());
         }
      }

      private final void checkCanHaveSuperclass() {
         boolean var1;
         if (!this.isSimpleClass$kotlinpoet() && this.kind != TypeSpec.Kind.OBJECT) {
            var1 = false;
         } else {
            var1 = true;
         }

         if (var1) {
            if (!(this.isInlineOrValClass$kotlinpoet() ^ true)) {
               throw new IllegalStateException("value/inline classes cannot have super classes".toString());
            }
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("only classes can have super classes, not ");
            var2.append(this.kind);
            throw new IllegalStateException(var2.toString().toString());
         }
      }

      public final Builder addAnnotation(AnnotationSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "annotationSpec");
         Builder var2 = (Builder)this;
         ((Collection)this.annotationSpecs).add(var1);
         return this;
      }

      public final Builder addAnnotation(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(AnnotationSpec.Companion.builder(var1).build());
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
         CollectionsKt.addAll((Collection)this.annotationSpecs, var1);
         return this;
      }

      public final Builder addEnumConstant(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return addEnumConstant$default(this, var1, (TypeSpec)null, 2, (Object)null);
      }

      public final Builder addEnumConstant(String var1, TypeSpec var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "typeSpec");
         Builder var4 = (Builder)this;
         boolean var3;
         if (!Intrinsics.areEqual(var1, "name") && !Intrinsics.areEqual(var1, "ordinal")) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.enumConstants.put(var1, var2);
            return this;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("constant with name \"");
            var5.append(var1);
            var5.append("\" conflicts with a supertype member with the same name");
            throw new IllegalArgumentException(var5.toString().toString());
         }
      }

      public final Builder addFunction(FunSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "funSpec");
         Builder var2 = (Builder)this;
         ((Collection)this.funSpecs).add(var1);
         return this;
      }

      public final Builder addFunctions(Iterable<FunSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "funSpecs");
         Builder var2 = (Builder)this;
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addFunction((FunSpec)var3.next());
         }

         return this;
      }

      public final Builder addInitializerBlock(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "block");
         Builder var2 = (Builder)this;
         this.checkCanHaveInitializerBlocks();
         this.initializerIndex = this.propertySpecs.size();
         this.initializerBlock.add("init {\n").indent().add(var1).unindent().add("}\n");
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
         if (this.isAnonymousClass$kotlinpoet() ^ true) {
            CollectionsKt.addAll((Collection)this.modifiers, var1);
            return this;
         } else {
            throw new IllegalStateException("forbidden on anonymous types.".toString());
         }
      }

      public final Builder addModifiers(KModifier... var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var2 = (Builder)this;
         if (this.isAnonymousClass$kotlinpoet() ^ true) {
            CollectionsKt.addAll((Collection)this.modifiers, var1);
            return this;
         } else {
            throw new IllegalStateException("forbidden on anonymous types.".toString());
         }
      }

      public Builder addOriginatingElement(Element var1) {
         return (Builder)OriginatingElementsHolder.Builder.DefaultImpls.addOriginatingElement(this, var1);
      }

      public final Builder addProperties(Iterable<PropertySpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "propertySpecs");
         Builder var2 = (Builder)this;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            var5.add(this.addProperty((PropertySpec)var3.next()));
         }

         List var4 = (List)var5;
         return this;
      }

      public final Builder addProperty(PropertySpec var1) {
         Intrinsics.checkNotNullParameter(var1, "propertySpec");
         Builder var5 = (Builder)this;
         boolean var4 = this.modifiers.contains(KModifier.EXPECT);
         boolean var3 = true;
         boolean var2;
         if (var4) {
            if (var1.getInitializer() == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               throw new IllegalArgumentException("properties in expect classes can't have initializers".toString());
            }

            if (var1.getGetter() == null && var1.getSetter() == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               throw new IllegalArgumentException("properties in expect classes can't have getters and setters".toString());
            }
         }

         if (this.isEnum$kotlinpoet()) {
            if (!Intrinsics.areEqual(var1.getName(), "name") && !Intrinsics.areEqual(var1.getName(), "ordinal")) {
               var2 = var3;
            } else {
               var2 = false;
            }

            if (!var2) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var1.getName());
               var6.append(" is a final supertype member and can't be redeclared or overridden");
               throw new IllegalArgumentException(var6.toString().toString());
            }
         }

         ((Collection)this.propertySpecs).add(var1);
         return this;
      }

      public final Builder addProperty(String var1, TypeName var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addProperty(PropertySpec.Companion.builder(var1, var2, var3).build());
      }

      public final Builder addProperty(String var1, TypeName var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addProperty(PropertySpec.Companion.builder(var1, var2, (KModifier[])Arrays.copyOf(var3, var3.length)).build());
      }

      public final Builder addProperty(String var1, Type var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addProperty(var1, TypeNames.get(var2), var3);
      }

      public final Builder addProperty(String var1, Type var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addProperty(var1, TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      public final Builder addProperty(String var1, KClass<?> var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addProperty(var1, (TypeName)TypeNames.get(var2), var3);
      }

      public final Builder addProperty(String var1, KClass<?> var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addProperty(var1, (TypeName)TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      public final Builder addSuperclassConstructorParameter(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "codeBlock");
         Builder var2 = (Builder)this;
         this.checkCanHaveSuperclass();
         ((Collection)this.superclassConstructorParameters).add(var1);
         return this;
      }

      public final Builder addSuperclassConstructorParameter(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.addSuperclassConstructorParameter(CodeBlock.Companion.of(var1, Arrays.copyOf(var2, var2.length)));
         return this;
      }

      public final Builder addSuperinterface(TypeName var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "superinterface");
         Intrinsics.checkNotNullParameter(var2, "delegate");
         Builder var6 = (Builder)this;
         if (var2.isEmpty()) {
            this.superinterfaces.put(var1, (Object)null);
         } else {
            boolean var5 = this.isSimpleClass$kotlinpoet();
            boolean var4 = false;
            boolean var3;
            if (!var5 && this.kind != TypeSpec.Kind.OBJECT) {
               var3 = false;
            } else {
               var3 = true;
            }

            if (!var3) {
               StringBuilder var7 = new StringBuilder();
               var7.append("delegation only allowed for classes and objects (found ");
               var7.append(this.kind);
               var7.append(" '");
               var7.append(this.name);
               var7.append("')");
               throw new IllegalArgumentException(var7.toString().toString());
            }

            if (!(var1.isNullable() ^ true)) {
               StringBuilder var8 = new StringBuilder();
               var8.append("expected non-nullable type but was '");
               var8.append(TypeName.copy$default(var1, false, (List)null, 2, (Object)null));
               var8.append('\'');
               throw new IllegalArgumentException(var8.toString().toString());
            }

            var3 = var4;
            if (this.superinterfaces.get(var1) == null) {
               var3 = true;
            }

            if (!var3) {
               StringBuilder var9 = new StringBuilder();
               var9.append('\'');
               var9.append(this.name);
               var9.append("' can not delegate to ");
               var9.append(var1);
               var9.append(" by ");
               var9.append(var2);
               var9.append(" with existing declaration by ");
               var9.append(this.superinterfaces.get(var1));
               throw new IllegalArgumentException(var9.toString().toString());
            }

            this.superinterfaces.put(var1, var2);
         }

         return this;
      }

      public final Builder addSuperinterface(TypeName var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "superinterface");
         Intrinsics.checkNotNullParameter(var2, "constructorParameter");
         Builder var3 = (Builder)this;
         FunSpec var5 = this.primaryConstructor;
         if (var5 != null) {
            ParameterSpec var6;
            if (var5 != null) {
               var6 = var5.parameter$kotlinpoet(var2);
            } else {
               var6 = null;
            }

            if (var6 != null) {
               this.addSuperinterface(var1, CodeBlock.Companion.of(var2));
               return this;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("no such constructor parameter '");
               var4.append(var2);
               var4.append("' to delegate to for type '");
               var4.append(this.name);
               var4.append('\'');
               throw new IllegalArgumentException(var4.toString().toString());
            }
         } else {
            throw new IllegalArgumentException("delegating to constructor parameter requires not-null constructor".toString());
         }
      }

      public final Builder addSuperinterface(Type var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "superinterface");
         Intrinsics.checkNotNullParameter(var2, "delegate");
         return this.addSuperinterface(TypeNames.get(var1), var2);
      }

      public final Builder addSuperinterface(KClass<?> var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "superinterface");
         Intrinsics.checkNotNullParameter(var2, "delegate");
         return this.addSuperinterface((TypeName)TypeNames.get(var1), var2);
      }

      public final Builder addSuperinterface(KClass<?> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "superinterface");
         Intrinsics.checkNotNullParameter(var2, "constructorParameterName");
         return this.addSuperinterface((TypeName)TypeNames.get(var1), var2);
      }

      public final Builder addSuperinterfaces(Iterable<? extends TypeName> var1) {
         Intrinsics.checkNotNullParameter(var1, "superinterfaces");
         Builder var2 = (Builder)this;
         Map var3 = this.superinterfaces;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            var5.add(TuplesKt.to((TypeName)var4.next(), (Object)null));
         }

         MapsKt.putAll(var3, (Iterable)((List)var5));
         return this;
      }

      public final Builder addType(TypeSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "typeSpec");
         Builder var2 = (Builder)this;
         ((Collection)this.typeSpecs).add(var1);
         return this;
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

      public final Builder addTypes(Iterable<TypeSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "typeSpecs");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.typeSpecs, var1);
         return this;
      }

      public final TypeSpec build() {
         boolean var4 = this.enumConstants.isEmpty();
         boolean var3 = true;
         StringBuilder var23;
         if (var4 ^ true && !this.isEnum$kotlinpoet()) {
            var23 = new StringBuilder();
            var23.append(this.name);
            var23.append(" is not an enum and cannot have enum constants");
            throw new IllegalStateException(var23.toString().toString());
         } else {
            if (((Collection)this.superclassConstructorParameters).isEmpty() ^ true) {
               this.checkCanHaveSuperclass();
               if (!(this.isExternal$kotlinpoet() ^ true)) {
                  throw new IllegalStateException("delegated constructor call in external class is not allowed".toString());
               }
            }

            boolean var1;
            Iterable var5;
            Iterator var10;
            label288: {
               if (this.isExternal$kotlinpoet()) {
                  label314: {
                     var5 = (Iterable)this.funSpecs;
                     if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
                        var10 = var5.iterator();

                        while(var10.hasNext()) {
                           if (((FunSpec)var10.next()).getDelegateConstructor() != null) {
                              var1 = true;
                           } else {
                              var1 = false;
                           }

                           if (var1) {
                              var1 = true;
                              break label314;
                           }
                        }
                     }

                     var1 = false;
                  }

                  if (var1) {
                     var1 = false;
                     break label288;
                  }
               }

               var1 = true;
            }

            if (!var1) {
               throw new IllegalStateException("delegated constructor call in external class is not allowed".toString());
            } else {
               if (this.isAnonymousClass$kotlinpoet() && ((Collection)this.typeVariables).isEmpty() ^ true) {
                  var1 = false;
               } else {
                  var1 = true;
               }

               if (!var1) {
                  throw new IllegalStateException("typevariables are forbidden on anonymous types".toString());
               } else {
                  if (!this.modifiers.contains(KModifier.ABSTRACT) && !this.modifiers.contains(KModifier.SEALED) && this.kind == TypeSpec.Kind.CLASS && this.isSimpleClass$kotlinpoet()) {
                     var1 = false;
                  } else {
                     var1 = true;
                  }

                  Iterator var6 = this.funSpecs.iterator();

                  FunSpec var11;
                  while(var6.hasNext()) {
                     var11 = (FunSpec)var6.next();
                     boolean var2;
                     if (!var1 && var11.getModifiers().contains(KModifier.ABSTRACT)) {
                        var2 = false;
                     } else {
                        var2 = true;
                     }

                     StringBuilder var12;
                     if (!var2) {
                        var12 = new StringBuilder();
                        var12.append("non-abstract type ");
                        var12.append(this.name);
                        var12.append(" cannot declare abstract function ");
                        var12.append(var11.getName());
                        throw new IllegalArgumentException(var12.toString().toString());
                     }

                     if (this.kind == TypeSpec.Kind.INTERFACE) {
                        UtilKt.requireNoneOf(var11.getModifiers(), KModifier.INTERNAL, KModifier.PROTECTED);
                        UtilKt.requireNoneOrOneOf(var11.getModifiers(), KModifier.ABSTRACT, KModifier.PRIVATE);
                     } else if (this.isAnnotation$kotlinpoet()) {
                        if (!Intrinsics.areEqual(var11.getModifiers(), this.kind.implicitFunctionModifiers$kotlinpoet(this.modifiers))) {
                           var12 = new StringBuilder();
                           var12.append("annotation class ");
                           var12.append(this.name);
                           var12.append('.');
                           var12.append(var11.getName());
                           var12.append(" requires modifiers ");
                           var12.append(this.kind.implicitFunctionModifiers$kotlinpoet(this.modifiers));
                           throw new IllegalArgumentException(var12.toString().toString());
                        }
                     } else if (this.modifiers.contains(KModifier.EXPECT) && !var11.getBody().isEmpty()) {
                        throw new IllegalArgumentException("functions in expect classes can't have bodies".toString());
                     }
                  }

                  if (this.primaryConstructor == null) {
                     label318: {
                        var5 = (Iterable)this.funSpecs;
                        if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
                           var10 = var5.iterator();

                           while(var10.hasNext()) {
                              if (((FunSpec)var10.next()).isConstructor()) {
                                 var1 = false;
                                 break label318;
                              }
                           }
                        }

                        var1 = true;
                     }

                     if (!var1 && !this.superclassConstructorParameters.isEmpty()) {
                        var1 = false;
                     } else {
                        var1 = true;
                     }

                     if (!var1) {
                        throw new IllegalArgumentException("types without a primary constructor cannot specify secondary constructors and superclass constructor parameters".toString());
                     }
                  }

                  Iterator var7;
                  Object var13;
                  if (this.isInlineOrValClass$kotlinpoet()) {
                     var11 = this.primaryConstructor;
                     if (var11 != null) {
                        if (var11.getParameters().size() == 1) {
                           var1 = true;
                        } else {
                           var1 = false;
                        }

                        if (!var1) {
                           throw new IllegalStateException("value/inline classes must have 1 parameter in constructor".toString());
                        }
                     }

                     if (this.propertySpecs.size() > 0) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     if (!var1) {
                        throw new IllegalStateException("value/inline classes must have at least 1 property".toString());
                     }

                     String var18;
                     label221: {
                        var11 = this.primaryConstructor;
                        var7 = null;
                        if (var11 != null) {
                           List var14 = var11.getParameters();
                           if (var14 != null) {
                              ParameterSpec var16 = (ParameterSpec)CollectionsKt.firstOrNull(var14);
                              if (var16 != null) {
                                 var18 = var16.getName();
                                 break label221;
                              }
                           }
                        }

                        var18 = null;
                     }

                     if (var18 != null) {
                        Iterator var8 = ((Iterable)this.propertySpecs).iterator();

                        do {
                           var13 = var7;
                           if (!var8.hasNext()) {
                              break;
                           }

                           var13 = var8.next();
                        } while(!Intrinsics.areEqual(((PropertySpec)var13).getName(), var18));

                        PropertySpec var21 = (PropertySpec)var13;
                        if (var21 == null) {
                           throw new IllegalArgumentException("value/inline classes must have a single read-only (val) property parameter.".toString());
                        }

                        if (!(var21.getMutable() ^ true)) {
                           throw new IllegalStateException("value/inline classes must have a single read-only (val) property parameter.".toString());
                        }
                     }

                     if (!Intrinsics.areEqual(this.superclass, TypeNames.get(Reflection.getOrCreateKotlinClass(Object.class)))) {
                        throw new IllegalStateException("value/inline classes cannot have super classes".toString());
                     }
                  }

                  if (this.isFunInterface$kotlinpoet()) {
                     Iterable var17 = (Iterable)this.funSpecs;
                     Collection var22 = (Collection)(new ArrayList());
                     var7 = var17.iterator();

                     while(var7.hasNext()) {
                        var13 = var7.next();
                        if (((FunSpec)var13).getModifiers().contains(KModifier.ABSTRACT)) {
                           var22.add(var13);
                        }
                     }

                     List var19 = (List)var22;
                     if (var19.size() == 1) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     if (!var1) {
                        var23 = new StringBuilder();
                        var23.append("Functional interfaces must have exactly one abstract function. Contained ");
                        var23.append(var19.size());
                        var23.append(": ");
                        Iterable var15 = (Iterable)var19;
                        Collection var20 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
                        var7 = var15.iterator();

                        while(var7.hasNext()) {
                           var20.add(((FunSpec)var7.next()).getName());
                        }

                        var23.append((List)var20);
                        throw new IllegalStateException(var23.toString().toString());
                     }
                  }

                  var5 = (Iterable)this.typeSpecs;
                  int var9;
                  if (var5 instanceof Collection && ((Collection)var5).isEmpty()) {
                     var9 = 0;
                  } else {
                     var10 = var5.iterator();
                     int var24 = 0;

                     while(true) {
                        var9 = var24;
                        if (!var10.hasNext()) {
                           break;
                        }

                        if (((TypeSpec)var10.next()).isCompanion()) {
                           var9 = var24 + 1;
                           var24 = var9;
                           if (var9 < 0) {
                              CollectionsKt.throwCountOverflow();
                              var24 = var9;
                           }
                        }
                     }
                  }

                  if (var9 != 0) {
                     if (var9 != 1) {
                        throw new IllegalArgumentException("Multiple companion objects are present but only one is allowed.");
                     }

                     var1 = var3;
                     if (!this.isSimpleClass$kotlinpoet()) {
                        var1 = var3;
                        if (this.kind != TypeSpec.Kind.INTERFACE) {
                           var1 = var3;
                           if (!this.isEnum$kotlinpoet()) {
                              if (this.isAnnotation$kotlinpoet()) {
                                 var1 = var3;
                              } else {
                                 var1 = false;
                              }
                           }
                        }
                     }

                     if (!var1) {
                        var23 = new StringBuilder();
                        var23.append(this.kind);
                        var23.append(" types can't have a companion object");
                        throw new IllegalArgumentException(var23.toString().toString());
                     }
                  }

                  return new TypeSpec(this, (TagMap)null, (OriginatingElementsHolder)null, 6, (DefaultConstructorMarker)null);
               }
            }
         }
      }

      public final List<AnnotationSpec> getAnnotationSpecs() {
         return this.annotationSpecs;
      }

      public final Map<String, TypeSpec> getEnumConstants() {
         return this.enumConstants;
      }

      public final List<FunSpec> getFunSpecs() {
         return this.funSpecs;
      }

      public final CodeBlock.Builder getInitializerBlock$kotlinpoet() {
         return this.initializerBlock;
      }

      public final int getInitializerIndex() {
         return this.initializerIndex;
      }

      public final CodeBlock.Builder getKdoc$kotlinpoet() {
         return this.kdoc;
      }

      public final Kind getKind$kotlinpoet() {
         return this.kind;
      }

      public final Set<KModifier> getModifiers() {
         return this.modifiers;
      }

      public final String getName$kotlinpoet() {
         return this.name;
      }

      public List<Element> getOriginatingElements() {
         return this.originatingElements;
      }

      public final FunSpec getPrimaryConstructor$kotlinpoet() {
         return this.primaryConstructor;
      }

      public final List<PropertySpec> getPropertySpecs() {
         return this.propertySpecs;
      }

      public final TypeName getSuperclass$kotlinpoet() {
         return this.superclass;
      }

      public final List<CodeBlock> getSuperclassConstructorParameters() {
         return this.superclassConstructorParameters;
      }

      public final Map<TypeName, CodeBlock> getSuperinterfaces() {
         return this.superinterfaces;
      }

      public Map<KClass<?>, Object> getTags() {
         return this.tags;
      }

      public final List<TypeSpec> getTypeSpecs() {
         return this.typeSpecs;
      }

      public final List<TypeVariableName> getTypeVariables() {
         return this.typeVariables;
      }

      public final boolean isAnnotation$kotlinpoet() {
         boolean var1;
         if (this.kind == TypeSpec.Kind.CLASS && this.modifiers.contains(KModifier.ANNOTATION)) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isAnonymousClass$kotlinpoet() {
         boolean var1;
         if (this.name == null && this.kind == TypeSpec.Kind.CLASS) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isCompanion$kotlinpoet() {
         boolean var1;
         if (this.kind == TypeSpec.Kind.OBJECT && this.modifiers.contains(KModifier.COMPANION)) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isEnum$kotlinpoet() {
         boolean var1;
         if (this.kind == TypeSpec.Kind.CLASS && this.modifiers.contains(KModifier.ENUM)) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isExternal$kotlinpoet() {
         return this.modifiers.contains(KModifier.EXTERNAL);
      }

      public final boolean isFunInterface$kotlinpoet() {
         boolean var1;
         if (this.kind == TypeSpec.Kind.INTERFACE && this.modifiers.contains(KModifier.FUN)) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInlineOrValClass$kotlinpoet() {
         boolean var1;
         if (this.kind != TypeSpec.Kind.CLASS || !this.modifiers.contains(KModifier.INLINE) && !this.modifiers.contains(KModifier.VALUE)) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public final boolean isSimpleClass$kotlinpoet() {
         boolean var1;
         if (this.kind == TypeSpec.Kind.CLASS && !this.isEnum$kotlinpoet() && !this.isAnnotation$kotlinpoet()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final Builder primaryConstructor(FunSpec var1) {
         Builder var4 = (Builder)this;
         Kind var5 = this.kind;
         Kind var7 = TypeSpec.Kind.CLASS;
         boolean var3 = false;
         boolean var2;
         if (var5 == var7) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1 != null) {
               if (!var1.isConstructor()) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("expected a constructor but was ");
                  var8.append(var1.getName());
                  throw new IllegalArgumentException(var8.toString().toString());
               }

               if (this.isInlineOrValClass$kotlinpoet()) {
                  var2 = var3;
                  if (var1.getParameters().size() == 1) {
                     var2 = true;
                  }

                  if (!var2) {
                     throw new IllegalStateException("value/inline classes must have 1 parameter in constructor".toString());
                  }
               }
            }

            this.primaryConstructor = var1;
            return this;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(this.kind);
            var6.append(" can't have a primary constructor");
            throw new IllegalStateException(var6.toString().toString());
         }
      }

      public final void setInitializerIndex(int var1) {
         this.initializerIndex = var1;
      }

      public final void setKind$kotlinpoet(Kind var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.kind = var1;
      }

      public final void setPrimaryConstructor$kotlinpoet(FunSpec var1) {
         this.primaryConstructor = var1;
      }

      public final void setSuperclass$kotlinpoet(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.superclass = var1;
      }

      public final Builder superclass(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "superclass");
         Builder var3 = (Builder)this;
         this.checkCanHaveSuperclass();
         boolean var2;
         if (this.superclass == TypeNames.ANY) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this.superclass = var1;
            return this;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("superclass already set to ");
            var4.append(this.superclass);
            throw new IllegalStateException(var4.toString().toString());
         }
      }

      public final Builder superclass(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "superclass");
         return this.superclass(TypeNames.get(var1));
      }

      public final Builder superclass(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "superclass");
         return this.superclass((TypeName)TypeNames.get(var1));
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0014\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u0012"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeSpec$Companion;", "", "()V", "annotationBuilder", "Lcom/squareup/kotlinpoet/TypeSpec$Builder;", "className", "Lcom/squareup/kotlinpoet/ClassName;", "name", "", "anonymousClassBuilder", "classBuilder", "companionObjectBuilder", "enumBuilder", "expectClassBuilder", "funInterfaceBuilder", "interfaceBuilder", "objectBuilder", "valueClassBuilder", "kotlinpoet"},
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

      // $FF: synthetic method
      public static Builder companionObjectBuilder$default(Companion var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = null;
         }

         return var0.companionObjectBuilder(var1);
      }

      @JvmStatic
      public final Builder annotationBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.annotationBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder annotationBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.CLASS, var1, new KModifier[]{KModifier.ANNOTATION});
      }

      @JvmStatic
      public final Builder anonymousClassBuilder() {
         return new Builder(TypeSpec.Kind.CLASS, (String)null, new KModifier[0]);
      }

      @JvmStatic
      public final Builder classBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.classBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder classBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.CLASS, var1, new KModifier[0]);
      }

      @JvmStatic
      public final Builder companionObjectBuilder() {
         return companionObjectBuilder$default(this, (String)null, 1, (Object)null);
      }

      @JvmStatic
      public final Builder companionObjectBuilder(String var1) {
         return new Builder(TypeSpec.Kind.OBJECT, var1, new KModifier[]{KModifier.COMPANION});
      }

      @JvmStatic
      public final Builder enumBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.enumBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder enumBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.CLASS, var1, new KModifier[]{KModifier.ENUM});
      }

      @JvmStatic
      public final Builder expectClassBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.expectClassBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder expectClassBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.CLASS, var1, new KModifier[]{KModifier.EXPECT});
      }

      @JvmStatic
      public final Builder funInterfaceBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.funInterfaceBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder funInterfaceBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.INTERFACE, var1, new KModifier[]{KModifier.FUN});
      }

      @JvmStatic
      public final Builder interfaceBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.interfaceBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder interfaceBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.INTERFACE, var1, new KModifier[0]);
      }

      @JvmStatic
      public final Builder objectBuilder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "className");
         return this.objectBuilder(var1.getSimpleName());
      }

      @JvmStatic
      public final Builder objectBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.OBJECT, var1, new KModifier[0]);
      }

      @JvmStatic
      public final Builder valueClassBuilder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(TypeSpec.Kind.CLASS, var1, new KModifier[]{KModifier.VALUE});
      }
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B9\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\tJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0002\b\u0012J!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0002\b\u0014J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¢\u0006\u0002\b\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rj\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeSpec$Kind;", "", "declarationKeyword", "", "defaultImplicitPropertyModifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "defaultImplicitFunctionModifiers", "defaultImplicitTypeModifiers", "(Ljava/lang/String;ILjava/lang/String;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;)V", "getDeclarationKeyword$kotlinpoet", "()Ljava/lang/String;", "getDefaultImplicitFunctionModifiers$kotlinpoet", "()Ljava/util/Set;", "getDefaultImplicitPropertyModifiers$kotlinpoet", "getDefaultImplicitTypeModifiers$kotlinpoet", "implicitFunctionModifiers", "modifiers", "implicitFunctionModifiers$kotlinpoet", "implicitPropertyModifiers", "implicitPropertyModifiers$kotlinpoet", "implicitTypeModifiers", "implicitTypeModifiers$kotlinpoet", "CLASS", "OBJECT", "INTERFACE", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum Kind {
      private static final Kind[] $VALUES = $values();
      CLASS("class", SetsKt.setOf(KModifier.PUBLIC), SetsKt.setOf(KModifier.PUBLIC), SetsKt.emptySet()),
      INTERFACE("interface", SetsKt.setOf(new KModifier[]{KModifier.PUBLIC, KModifier.ABSTRACT}), SetsKt.setOf(new KModifier[]{KModifier.PUBLIC, KModifier.ABSTRACT}), SetsKt.emptySet()),
      OBJECT("object", SetsKt.setOf(KModifier.PUBLIC), SetsKt.setOf(KModifier.PUBLIC), SetsKt.emptySet());

      private final String declarationKeyword;
      private final Set<KModifier> defaultImplicitFunctionModifiers;
      private final Set<KModifier> defaultImplicitPropertyModifiers;
      private final Set<KModifier> defaultImplicitTypeModifiers;

      // $FF: synthetic method
      private static final Kind[] $values() {
         return new Kind[]{CLASS, OBJECT, INTERFACE};
      }

      private Kind(String var3, Set var4, Set var5, Set var6) {
         this.declarationKeyword = var3;
         this.defaultImplicitPropertyModifiers = var4;
         this.defaultImplicitFunctionModifiers = var5;
         this.defaultImplicitTypeModifiers = var6;
      }

      // $FF: synthetic method
      public static Set implicitFunctionModifiers$kotlinpoet$default(Kind var0, Set var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = SetsKt.emptySet();
            }

            return var0.implicitFunctionModifiers$kotlinpoet(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: implicitFunctionModifiers");
         }
      }

      // $FF: synthetic method
      public static Set implicitTypeModifiers$kotlinpoet$default(Kind var0, Set var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = SetsKt.emptySet();
            }

            return var0.implicitTypeModifiers$kotlinpoet(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: implicitTypeModifiers");
         }
      }

      public final String getDeclarationKeyword$kotlinpoet() {
         return this.declarationKeyword;
      }

      public final Set<KModifier> getDefaultImplicitFunctionModifiers$kotlinpoet() {
         return this.defaultImplicitFunctionModifiers;
      }

      public final Set<KModifier> getDefaultImplicitPropertyModifiers$kotlinpoet() {
         return this.defaultImplicitPropertyModifiers;
      }

      public final Set<KModifier> getDefaultImplicitTypeModifiers$kotlinpoet() {
         return this.defaultImplicitTypeModifiers;
      }

      public final Set<KModifier> implicitFunctionModifiers$kotlinpoet(Set<? extends KModifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Set var2 = this.defaultImplicitFunctionModifiers;
         if (var1.contains(KModifier.ANNOTATION)) {
            var1 = SetsKt.setOf(KModifier.ABSTRACT);
         } else if (var1.contains(KModifier.EXPECT)) {
            var1 = SetsKt.setOf(KModifier.EXPECT);
         } else if (var1.contains(KModifier.EXTERNAL)) {
            var1 = SetsKt.setOf(KModifier.EXTERNAL);
         } else {
            var1 = SetsKt.emptySet();
         }

         return SetsKt.plus(var2, (Iterable)var1);
      }

      public final Set<KModifier> implicitPropertyModifiers$kotlinpoet(Set<? extends KModifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Set var2 = this.defaultImplicitPropertyModifiers;
         if (var1.contains(KModifier.ANNOTATION)) {
            var1 = SetsKt.emptySet();
         } else if (var1.contains(KModifier.EXPECT)) {
            var1 = SetsKt.setOf(KModifier.EXPECT);
         } else if (var1.contains(KModifier.EXTERNAL)) {
            var1 = SetsKt.setOf(KModifier.EXTERNAL);
         } else {
            var1 = SetsKt.emptySet();
         }

         return SetsKt.plus(var2, (Iterable)var1);
      }

      public final Set<KModifier> implicitTypeModifiers$kotlinpoet(Set<? extends KModifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Set var2 = this.defaultImplicitTypeModifiers;
         if (var1.contains(KModifier.EXPECT)) {
            var1 = SetsKt.setOf(KModifier.EXPECT);
         } else if (var1.contains(KModifier.EXTERNAL)) {
            var1 = SetsKt.setOf(KModifier.EXTERNAL);
         } else {
            var1 = SetsKt.emptySet();
         }

         return SetsKt.plus(var2, (Iterable)var1);
      }
   }
}
