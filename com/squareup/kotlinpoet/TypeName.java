package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.Element;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.ArrayType;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ErrorType;
import javax.lang.model.type.NoType;
import javax.lang.model.type.PrimitiveType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVisitor;
import javax.lang.model.util.SimpleTypeVisitor7;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 22\u00020\u0001:\u00012B%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ \u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J<\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u001d\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\b\u0002\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0018\u0012\u0004\u0012\u00020\u00190\u0017H&J\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH ¢\u0006\u0002\b!J\u0015\u0010\"\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0002\b$J\u0015\u0010%\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0002\b&J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010)\u001a\u00020*H\u0016J(\u0010+\u001a\u0004\u0018\u0001H,\"\b\b\u0000\u0010,*\u00020\u00192\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H,0.H\u0096\u0001¢\u0006\u0002\u0010/J(\u0010+\u001a\u0004\u0018\u0001H,\"\b\b\u0000\u0010,*\u00020\u00192\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H,0\u0018H\u0096\u0001¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\rH\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0018\u0012\u0004\u0012\u00020\u00190\u00178VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0082\u0001\u0006345678¨\u00069"},
   d2 = {"Lcom/squareup/kotlinpoet/TypeName;", "Lcom/squareup/kotlinpoet/Taggable;", "isNullable", "", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "(ZLjava/util/List;Lcom/squareup/kotlinpoet/TagMap;)V", "getAnnotations", "()Ljava/util/List;", "cachedString", "", "getCachedString", "()Ljava/lang/String;", "cachedString$delegate", "Lkotlin/Lazy;", "isAnnotated", "()Z", "getTagMap$kotlinpoet", "()Lcom/squareup/kotlinpoet/TagMap;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "copy", "nullable", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "out", "emit$kotlinpoet", "emitAnnotations", "", "emitAnnotations$kotlinpoet", "emitNullable", "emitNullable$kotlinpoet", "equals", "other", "hashCode", "", "tag", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toString", "Companion", "Lcom/squareup/kotlinpoet/ClassName;", "Lcom/squareup/kotlinpoet/Dynamic;", "Lcom/squareup/kotlinpoet/LambdaTypeName;", "Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "Lcom/squareup/kotlinpoet/TypeVariableName;", "Lcom/squareup/kotlinpoet/WildcardTypeName;", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class TypeName implements Taggable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<AnnotationSpec> annotations;
   private final Lazy cachedString$delegate;
   private final boolean isNullable;
   private final TagMap tagMap;

   private TypeName(boolean var1, List<AnnotationSpec> var2, TagMap var3) {
      this.isNullable = var1;
      this.tagMap = var3;
      this.annotations = UtilKt.toImmutableList((Collection)var2);
      this.cachedString$delegate = LazyKt.lazy((Function0)(new Function0<String>(this) {
         final TypeName this$0;

         {
            this.this$0 = var1;
         }

         public final String invoke() {
            TypeName var4 = this.this$0;
            StringBuilder var2 = new StringBuilder();
            Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

            try {
               CodeWriter var12 = (CodeWriter)var1;
               var4.emitAnnotations$kotlinpoet(var12);
               var4.emit$kotlinpoet(var12);
               if (var4.isNullable()) {
                  CodeWriter.emit$default(var12, "?", false, 2, (Object)null);
               }

               Unit var13 = Unit.INSTANCE;
            } catch (Throwable var10) {
               Throwable var3 = var10;

               try {
                  throw var3;
               } finally {
                  CloseableKt.closeFinally(var1, var10);
               }
            }

            CloseableKt.closeFinally(var1, (Throwable)null);
            String var11 = var2.toString();
            Intrinsics.checkNotNullExpressionValue(var11, "stringBuilder.toString()");
            return var11;
         }
      }));
   }

   // $FF: synthetic method
   public TypeName(boolean var1, List var2, TagMap var3, DefaultConstructorMarker var4) {
      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static TypeName copy$default(TypeName var0, boolean var1, List var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var1 = var0.isNullable;
         }

         if ((var3 & 2) != 0) {
            var2 = CollectionsKt.toList((Iterable)var0.annotations);
         }

         return var0.copy(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
      }
   }

   // $FF: synthetic method
   public static TypeName copy$default(TypeName var0, boolean var1, List var2, Map var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 1) != 0) {
            var1 = var0.isNullable;
         }

         if ((var4 & 2) != 0) {
            var2 = CollectionsKt.toList((Iterable)var0.annotations);
         }

         if ((var4 & 4) != 0) {
            var3 = var0.getTags();
         }

         return var0.copy(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
      }
   }

   private final String getCachedString() {
      return (String)this.cachedString$delegate.getValue();
   }

   public final TypeName copy(boolean var1, List<AnnotationSpec> var2) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      return this.copy(var1, var2, this.getTags());
   }

   public abstract TypeName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3);

   public abstract CodeWriter emit$kotlinpoet(CodeWriter var1);

   public final void emitAnnotations$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      Iterator var2 = this.annotations.iterator();

      while(var2.hasNext()) {
         AnnotationSpec.emit$kotlinpoet$default((AnnotationSpec)var2.next(), var1, true, false, 4, (Object)null);
         CodeWriter.emit$default(var1, " ", false, 2, (Object)null);
      }

   }

   public final void emitNullable$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      if (this.isNullable) {
         CodeWriter.emit$default(var1, "?", false, 2, (Object)null);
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

   public final List<AnnotationSpec> getAnnotations() {
      return this.annotations;
   }

   public final TagMap getTagMap$kotlinpoet() {
      return this.tagMap;
   }

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public final boolean isAnnotated() {
      return ((Collection)this.annotations).isEmpty() ^ true;
   }

   public final boolean isNullable() {
      return this.isNullable;
   }

   public <T> T tag(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public <T> T tag(KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public String toString() {
      return this.getCachedString();
   }

   @Metadata(
      d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0002\b\nJ)\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u000eH\u0000¢\u0006\u0002\b\n¨\u0006\u0010"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeName$Companion;", "", "()V", "get", "Lcom/squareup/kotlinpoet/TypeName;", "type", "Ljava/lang/reflect/Type;", "map", "", "Lcom/squareup/kotlinpoet/TypeVariableName;", "get$kotlinpoet", "mirror", "Ljavax/lang/model/type/TypeMirror;", "typeVariables", "", "Ljavax/lang/model/element/TypeParameterElement;", "kotlinpoet"},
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

      public final TypeName get$kotlinpoet(Type var1, Map<Type, TypeVariableName> var2) {
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var2, "map");
         TypeName var5;
         if (var1 instanceof Class) {
            if (var1 == Void.TYPE) {
               var5 = (TypeName)TypeNames.UNIT;
            } else if (var1 == Boolean.TYPE) {
               var5 = (TypeName)TypeNames.BOOLEAN;
            } else if (var1 == Byte.TYPE) {
               var5 = (TypeName)TypeNames.BYTE;
            } else if (var1 == Short.TYPE) {
               var5 = (TypeName)TypeNames.SHORT;
            } else if (var1 == Integer.TYPE) {
               var5 = (TypeName)TypeNames.INT;
            } else if (var1 == Long.TYPE) {
               var5 = (TypeName)TypeNames.LONG;
            } else if (var1 == Character.TYPE) {
               var5 = (TypeName)TypeNames.CHAR;
            } else if (var1 == Float.TYPE) {
               var5 = (TypeName)TypeNames.FLOAT;
            } else if (var1 == Double.TYPE) {
               var5 = (TypeName)TypeNames.DOUBLE;
            } else {
               Class var4 = (Class)var1;
               if (var4.isArray()) {
                  ParameterizedTypeName.Companion var8 = ParameterizedTypeName.Companion;
                  ClassName var3 = TypeNames.ARRAY;
                  var4 = var4.getComponentType();
                  Intrinsics.checkNotNullExpressionValue(var4, "type.componentType");
                  var5 = (TypeName)var8.get(var3, this.get$kotlinpoet((Type)var4, var2));
               } else {
                  var5 = (TypeName)ClassNames.get(var4);
               }
            }
         } else if (var1 instanceof ParameterizedType) {
            var5 = (TypeName)ParameterizedTypeName.Companion.get$kotlinpoet((ParameterizedType)var1, var2);
         } else if (var1 instanceof WildcardType) {
            var5 = WildcardTypeName.Companion.get$kotlinpoet((WildcardType)var1, var2);
         } else if (var1 instanceof TypeVariable) {
            var5 = (TypeName)TypeVariableName.Companion.get$kotlinpoet((TypeVariable)var1, var2);
         } else {
            if (!(var1 instanceof GenericArrayType)) {
               StringBuilder var6 = new StringBuilder();
               var6.append("unexpected type: ");
               var6.append(var1);
               throw new IllegalArgumentException(var6.toString());
            }

            ParameterizedTypeName.Companion var7 = ParameterizedTypeName.Companion;
            ClassName var9 = TypeNames.ARRAY;
            var1 = ((GenericArrayType)var1).getGenericComponentType();
            Intrinsics.checkNotNullExpressionValue(var1, "type.genericComponentType");
            var5 = (TypeName)var7.get(var9, this.get$kotlinpoet(var1, var2));
         }

         return var5;
      }

      public final TypeName get$kotlinpoet(TypeMirror var1, Map<TypeParameterElement, TypeVariableName> var2) {
         Intrinsics.checkNotNullParameter(var1, "mirror");
         Intrinsics.checkNotNullParameter(var2, "typeVariables");
         Object var3 = var1.accept((TypeVisitor)(new SimpleTypeVisitor7<TypeName, Void>(var2) {
            final Map<TypeParameterElement, TypeVariableName> $typeVariables;

            {
               this.$typeVariables = var1;
            }

            protected TypeName defaultAction(TypeMirror var1, Void var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Unexpected type mirror: ");
               Intrinsics.checkNotNull(var1);
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }

            public ParameterizedTypeName visitArray(ArrayType var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               ParameterizedTypeName.Companion var6 = ParameterizedTypeName.Companion;
               ClassName var4 = TypeNames.ARRAY;
               Companion var3 = TypeName.Companion;
               TypeMirror var5 = var1.getComponentType();
               Intrinsics.checkNotNullExpressionValue(var5, "t.componentType");
               return var6.get(var4, var3.get$kotlinpoet(var5, this.$typeVariables));
            }

            public TypeName visitDeclared(DeclaredType var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               Element var10 = var1.asElement();
               Intrinsics.checkNotNull(var10, "null cannot be cast to non-null type javax.lang.model.element.TypeElement");
               ClassName var4 = ClassNames.get((TypeElement)var10);
               TypeMirror var6 = var1.getEnclosingType();
               TypeKind var7 = var6.getKind();
               TypeKind var5 = TypeKind.NONE;
               List var3 = null;
               TypeName var11 = var3;
               if (var7 != var5) {
                  var11 = var3;
                  if (!var1.asElement().getModifiers().contains(Modifier.STATIC)) {
                     var11 = (TypeName)var6.accept((TypeVisitor)this, (Object)null);
                  }
               }

               if (var1.getTypeArguments().isEmpty() && !(var11 instanceof ParameterizedTypeName)) {
                  return (TypeName)var4;
               } else {
                  var3 = (List)(new ArrayList());
                  Iterator var13 = var1.getTypeArguments().iterator();

                  while(var13.hasNext()) {
                     TypeMirror var8 = (TypeMirror)var13.next();
                     Collection var12 = (Collection)var3;
                     Companion var14 = TypeName.Companion;
                     Intrinsics.checkNotNullExpressionValue(var8, "typeArgument");
                     var12.add(var14.get$kotlinpoet(var8, this.$typeVariables));
                  }

                  TypeName var9;
                  if (var11 instanceof ParameterizedTypeName) {
                     var9 = (TypeName)((ParameterizedTypeName)var11).nestedClass(var4.getSimpleName(), var3);
                  } else {
                     var9 = (TypeName)(new ParameterizedTypeName((TypeName)null, var4, var3, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null));
                  }

                  return var9;
               }
            }

            public TypeName visitError(ErrorType var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               return this.visitDeclared((DeclaredType)var1, var2);
            }

            public TypeName visitNoType(NoType var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               if (var1.getKind() == TypeKind.VOID) {
                  return (TypeName)TypeNames.UNIT;
               } else {
                  Object var3 = super.visitUnknown((TypeMirror)var1, var2);
                  Intrinsics.checkNotNullExpressionValue(var3, "super.visitUnknown(t, p)");
                  return (TypeName)var3;
               }
            }

            public TypeName visitPrimitive(PrimitiveType var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               TypeKind var4 = var1.getKind();
               int var3;
               if (var4 == null) {
                  var3 = -1;
               } else {
                  var3 = null.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
               }

               TypeName var5;
               switch (var3) {
                  case 1:
                     var5 = (TypeName)TypeNames.BOOLEAN;
                     break;
                  case 2:
                     var5 = (TypeName)TypeNames.BYTE;
                     break;
                  case 3:
                     var5 = (TypeName)TypeNames.SHORT;
                     break;
                  case 4:
                     var5 = (TypeName)TypeNames.INT;
                     break;
                  case 5:
                     var5 = (TypeName)TypeNames.LONG;
                     break;
                  case 6:
                     var5 = (TypeName)TypeNames.CHAR;
                     break;
                  case 7:
                     var5 = (TypeName)TypeNames.FLOAT;
                     break;
                  case 8:
                     var5 = (TypeName)TypeNames.DOUBLE;
                     break;
                  default:
                     throw new AssertionError();
               }

               return var5;
            }

            public TypeName visitTypeVariable(javax.lang.model.type.TypeVariable var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               return (TypeName)TypeVariableName.Companion.get$kotlinpoet(var1, MapsKt.toMutableMap(this.$typeVariables));
            }

            public TypeName visitWildcard(javax.lang.model.type.WildcardType var1, Void var2) {
               Intrinsics.checkNotNullParameter(var1, "t");
               return WildcardTypeName.Companion.get$kotlinpoet(var1, this.$typeVariables);
            }

            // $FF: synthetic class
            @Metadata(
               k = 3,
               mv = {1, 7, 1},
               xi = 48
            )
            public final class WhenMappings {
               public static final int[] $EnumSwitchMapping$0;

               static {
                  int[] var0 = new int[TypeKind.values().length];
                  var0[TypeKind.BOOLEAN.ordinal()] = 1;
                  var0[TypeKind.BYTE.ordinal()] = 2;
                  var0[TypeKind.SHORT.ordinal()] = 3;
                  var0[TypeKind.INT.ordinal()] = 4;
                  var0[TypeKind.LONG.ordinal()] = 5;
                  var0[TypeKind.CHAR.ordinal()] = 6;
                  var0[TypeKind.FLOAT.ordinal()] = 7;
                  var0[TypeKind.DOUBLE.ordinal()] = 8;
                  $EnumSwitchMapping$0 = var0;
               }
            }
         }), (Object)null);
         Intrinsics.checkNotNullExpressionValue(var3, "typeVariables: Map<TypeP…  },\n        null\n      )");
         return (TypeName)var3;
      }
   }
}
