package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.KTypeBase;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;

@Metadata(
   d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0012\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0013\u0010#\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010%H\u0096\u0002J\b\u0010&\u001a\u00020'H\u0016J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\u001bH\u0000¢\u0006\u0002\b*J\b\u0010+\u001a\u00020,H\u0016R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000f\u0010\fR\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0017X\u0082\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006-²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\tX\u008a\u0084\u0002"},
   d2 = {"Lkotlin/reflect/jvm/internal/KTypeImpl;", "Lkotlin/jvm/internal/KTypeBase;", "type", "Lkotlin/reflect/jvm/internal/impl/types/KotlinType;", "computeJavaType", "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "arguments", "Lkotlin/reflect/KTypeProjection;", "getArguments", "arguments$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "classifier", "Lkotlin/reflect/KClassifier;", "getClassifier", "()Lkotlin/reflect/KClassifier;", "classifier$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getComputeJavaType$annotations", "()V", "isMarkedNullable", "", "()Z", "javaType", "getJavaType", "()Ljava/lang/reflect/Type;", "getType", "()Lorg/jetbrains/kotlin/types/KotlinType;", "convert", "equals", "other", "", "hashCode", "", "makeNullableAsSpecified", "nullable", "makeNullableAsSpecified$kotlin_reflection", "toString", "", "kotlin-reflection", "parameterizedTypeArguments"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class KTypeImpl implements KTypeBase {
   static final KProperty<Object>[] $$delegatedProperties;
   private final ReflectProperties.LazySoftVal arguments$delegate;
   private final ReflectProperties.LazySoftVal classifier$delegate;
   private final ReflectProperties.LazySoftVal<Type> computeJavaType;
   private final KotlinType type;

   static {
      Class var0 = KTypeImpl.class;
      $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;"))), (KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(var0), "arguments", "getArguments()Ljava/util/List;")))};
   }

   public KTypeImpl(KotlinType var1, Function0<? extends Type> var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      super();
      this.type = var1;
      boolean var3 = var2 instanceof ReflectProperties.LazySoftVal;
      Object var4 = null;
      ReflectProperties.LazySoftVal var5;
      if (var3) {
         var5 = (ReflectProperties.LazySoftVal)var2;
      } else {
         var5 = null;
      }

      if (var5 == null) {
         var5 = (ReflectProperties.LazySoftVal)var4;
         if (var2 != null) {
            var5 = ReflectProperties.lazySoft(var2);
         }
      }

      this.computeJavaType = var5;
      this.classifier$delegate = ReflectProperties.lazySoft((Function0)(new Function0<KClassifier>(this) {
         final KTypeImpl this$0;

         {
            this.this$0 = var1;
         }

         public final KClassifier invoke() {
            KTypeImpl var1 = this.this$0;
            return var1.convert(var1.getType());
         }
      }));
      this.arguments$delegate = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KTypeProjection>>(this, var2) {
         final Function0<Type> $computeJavaType;
         final KTypeImpl this$0;

         {
            this.this$0 = var1;
            this.$computeJavaType = var2;
         }

         private static final List<Type> invoke$lambda_0/* $FF was: invoke$lambda-0*/(Lazy<? extends List<? extends Type>> var0) {
            return (List)var0.getValue();
         }

         public final List<KTypeProjection> invoke() {
            List var3 = this.this$0.getType().getArguments();
            if (var3.isEmpty()) {
               return CollectionsKt.emptyList();
            } else {
               Lazy var4 = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)(new Function0<List<? extends Type>>(this.this$0) {
                  final KTypeImpl this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final List<Type> invoke() {
                     Type var1 = this.this$0.getJavaType();
                     Intrinsics.checkNotNull(var1);
                     return ReflectClassUtilKt.getParameterizedTypeArguments(var1);
                  }
               }));
               Iterable var11 = (Iterable)var3;
               Function0 var7 = this.$computeJavaType;
               KTypeImpl var5 = this.this$0;
               Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
               int var1 = 0;

               for(Iterator var8 = var11.iterator(); var8.hasNext(); ++var1) {
                  Object var12 = var8.next();
                  if (var1 < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  TypeProjection var9 = (TypeProjection)var12;
                  KTypeProjection var13;
                  if (var9.isStarProjection()) {
                     var13 = KTypeProjection.Companion.getSTAR();
                  } else {
                     KotlinType var10 = var9.getType();
                     Intrinsics.checkNotNullExpressionValue(var10, "typeProjection.type");
                     Function0 var14;
                     if (var7 == null) {
                        var14 = null;
                     } else {
                        var14 = (Function0)(new Function0<Type>(var5, var1, var4) {
                           final int $i;
                           final Lazy<List<Type>> $parameterizedTypeArguments$delegate;
                           final KTypeImpl this$0;

                           {
                              this.this$0 = var1;
                              this.$i = var2;
                              this.$parameterizedTypeArguments$delegate = var3;
                           }

                           public final Type invoke() {
                              Type var1 = this.this$0.getJavaType();
                              if (var1 instanceof Class) {
                                 Class var3 = (Class)var1;
                                 if (var3.isArray()) {
                                    var3 = var3.getComponentType();
                                 } else {
                                    var3 = Object.class;
                                 }

                                 Intrinsics.checkNotNullExpressionValue(var3, "{\n                      …                        }");
                                 var1 = (Type)var3;
                              } else {
                                 StringBuilder var4;
                                 if (var1 instanceof GenericArrayType) {
                                    if (this.$i != 0) {
                                       var4 = new StringBuilder();
                                       var4.append("Array type has been queried for a non-0th argument: ");
                                       var4.append(this.this$0);
                                       throw new KotlinReflectionInternalError(var4.toString());
                                    }

                                    var1 = ((GenericArrayType)var1).getGenericComponentType();
                                    Intrinsics.checkNotNullExpressionValue(var1, "{\n                      …                        }");
                                 } else {
                                    if (!(var1 instanceof ParameterizedType)) {
                                       var4 = new StringBuilder();
                                       var4.append("Non-generic type has been queried for arguments: ");
                                       var4.append(this.this$0);
                                       throw new KotlinReflectionInternalError(var4.toString());
                                    }

                                    var1 = (Type)null.invoke$lambda-0(this.$parameterizedTypeArguments$delegate).get(this.$i);
                                    if (var1 instanceof WildcardType) {
                                       WildcardType var2 = (WildcardType)var1;
                                       Type[] var5 = var2.getLowerBounds();
                                       Intrinsics.checkNotNullExpressionValue(var5, "argument.lowerBounds");
                                       var1 = (Type)ArraysKt.firstOrNull((Object[])var5);
                                       if (var1 == null) {
                                          var5 = var2.getUpperBounds();
                                          Intrinsics.checkNotNullExpressionValue(var5, "argument.upperBounds");
                                          var1 = (Type)ArraysKt.first((Object[])var5);
                                       }
                                    }

                                    Intrinsics.checkNotNullExpressionValue(var1, "{\n                      …                        }");
                                 }
                              }

                              return var1;
                           }
                        });
                     }

                     KTypeImpl var15 = new KTypeImpl(var10, var14);
                     Variance var16 = var9.getProjectionKind();
                     int var2 = null.WhenMappings.$EnumSwitchMapping$0[var16.ordinal()];
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new NoWhenBranchMatchedException();
                           }

                           var13 = KTypeProjection.Companion.covariant((KType)var15);
                        } else {
                           var13 = KTypeProjection.Companion.contravariant((KType)var15);
                        }
                     } else {
                        var13 = KTypeProjection.Companion.invariant((KType)var15);
                     }
                  }

                  var6.add(var13);
               }

               return (List)var6;
            }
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
               int[] var0 = new int[Variance.values().length];
               var0[Variance.INVARIANT.ordinal()] = 1;
               var0[Variance.IN_VARIANCE.ordinal()] = 2;
               var0[Variance.OUT_VARIANCE.ordinal()] = 3;
               $EnumSwitchMapping$0 = var0;
            }
         }
      }));
   }

   // $FF: synthetic method
   public KTypeImpl(KotlinType var1, Function0 var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private final KClassifier convert(KotlinType var1) {
      ClassifierDescriptor var2 = var1.getConstructor().getDeclarationDescriptor();
      StringBuilder var3;
      if (var2 instanceof ClassDescriptor) {
         Class var5 = UtilKt.toJavaClass((ClassDescriptor)var2);
         if (var5 == null) {
            return null;
         } else if (var5.isArray()) {
            TypeProjection var6 = (TypeProjection)CollectionsKt.singleOrNull(var1.getArguments());
            if (var6 != null) {
               var1 = var6.getType();
               if (var1 != null) {
                  KClassifier var7 = this.convert(var1);
                  if (var7 != null) {
                     return (KClassifier)(new KClassImpl(UtilKt.createArrayType(JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(var7)))));
                  }

                  var3 = new StringBuilder();
                  var3.append("Cannot determine classifier for array element type: ");
                  var3.append(this);
                  throw new KotlinReflectionInternalError(var3.toString());
               }
            }

            return (KClassifier)(new KClassImpl(var5));
         } else if (!TypeUtils.isNullableType(var1)) {
            Class var4 = ReflectClassUtilKt.getPrimitiveByWrapper(var5);
            if (var4 == null) {
               var4 = var5;
            }

            return (KClassifier)(new KClassImpl(var4));
         } else {
            return (KClassifier)(new KClassImpl(var5));
         }
      } else if (var2 instanceof TypeParameterDescriptor) {
         return (KClassifier)(new KTypeParameterImpl((KTypeParameterOwnerImpl)null, (TypeParameterDescriptor)var2));
      } else if (!(var2 instanceof TypeAliasDescriptor)) {
         return null;
      } else {
         var3 = new StringBuilder();
         var3.append("An operation is not implemented: ");
         var3.append("Type alias classifiers are not yet supported");
         throw new NotImplementedError(var3.toString());
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof KTypeImpl && Intrinsics.areEqual(this.type, ((KTypeImpl)var1).type)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public List<Annotation> getAnnotations() {
      return UtilKt.computeAnnotations((Annotated)this.type);
   }

   public List<KTypeProjection> getArguments() {
      Object var1 = this.arguments$delegate.getValue(this, $$delegatedProperties[1]);
      Intrinsics.checkNotNullExpressionValue(var1, "<get-arguments>(...)");
      return (List)var1;
   }

   public KClassifier getClassifier() {
      return (KClassifier)this.classifier$delegate.getValue(this, $$delegatedProperties[0]);
   }

   public Type getJavaType() {
      ReflectProperties.LazySoftVal var1 = this.computeJavaType;
      Type var2;
      if (var1 != null) {
         var2 = (Type)var1.invoke();
      } else {
         var2 = null;
      }

      return var2;
   }

   public final KotlinType getType() {
      return this.type;
   }

   public int hashCode() {
      return this.type.hashCode();
   }

   public boolean isMarkedNullable() {
      return this.type.isMarkedNullable();
   }

   public final KTypeImpl makeNullableAsSpecified$kotlin_reflection(boolean var1) {
      if (!FlexibleTypesKt.isFlexible(this.type) && this.isMarkedNullable() == var1) {
         return this;
      } else {
         KotlinType var2 = TypeUtils.makeNullableAsSpecified(this.type, var1);
         Intrinsics.checkNotNullExpressionValue(var2, "makeNullableAsSpecified(type, nullable)");
         return new KTypeImpl(var2, (Function0)this.computeJavaType);
      }
   }

   public String toString() {
      return ReflectionObjectRenderer.INSTANCE.renderType(this.type);
   }
}
