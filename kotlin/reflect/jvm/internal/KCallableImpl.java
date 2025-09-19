package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.KParameter.Kind;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

@Metadata(
   d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J%\u00106\u001a\u00028\u00002\u0016\u00107\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010908\"\u0004\u0018\u000109H\u0016¢\u0006\u0002\u0010:J#\u0010;\u001a\u00028\u00002\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u0001090<H\u0002¢\u0006\u0002\u0010=J#\u0010>\u001a\u00028\u00002\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u0001090<H\u0016¢\u0006\u0002\u0010=J3\u0010?\u001a\u00028\u00002\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u0001090<2\f\u0010@\u001a\b\u0012\u0002\b\u0003\u0018\u00010AH\u0000¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u0002092\u0006\u0010E\u001a\u00020,H\u0002J\n\u0010F\u001a\u0004\u0018\u00010GH\u0002R(\u0010\u0005\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b \t*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f \t*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u000e0\u000e0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u000f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0010 \t*\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0018\u001a\u00020\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0017R\u0012\u0010\u001e\u001a\u00020\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010$R\u0014\u0010%\u001a\u00020#8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b%\u0010$R\u0012\u0010&\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0014\u0010'\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010$R\u0014\u0010(\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0013R\u0014\u0010+\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u001a\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0013R\u0016\u00102\u001a\u0004\u0018\u0001038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006H"},
   d2 = {"Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "()V", "_annotations", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", "_parameters", "Ljava/util/ArrayList;", "Lkotlin/reflect/KParameter;", "_returnType", "Lkotlin/reflect/jvm/internal/KTypeImpl;", "_typeParameters", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "annotations", "getAnnotations", "()Ljava/util/List;", "caller", "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", "container", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "getDefaultCaller", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "isAbstract", "", "()Z", "isAnnotationConstructor", "isBound", "isFinal", "isOpen", "parameters", "getParameters", "returnType", "Lkotlin/reflect/KType;", "getReturnType", "()Lkotlin/reflect/KType;", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", "call", "args", "", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "callAnnotationConstructor", "", "(Ljava/util/Map;)Ljava/lang/Object;", "callBy", "callDefaultMethod", "continuationArgument", "Lkotlin/coroutines/Continuation;", "callDefaultMethod$kotlin_reflection", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultEmptyArray", "type", "extractContinuationArgument", "Ljava/lang/reflect/Type;", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl {
   private final ReflectProperties.LazySoftVal<List<Annotation>> _annotations;
   private final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _parameters;
   private final ReflectProperties.LazySoftVal<KTypeImpl> _returnType;
   private final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> _typeParameters;

   public KCallableImpl() {
      ReflectProperties.LazySoftVal var1 = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends Annotation>>(this) {
         final KCallableImpl<R> this$0;

         {
            this.this$0 = var1;
         }

         public final List<Annotation> invoke() {
            return UtilKt.computeAnnotations((Annotated)this.this$0.getDescriptor());
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var1, "lazySoft { descriptor.computeAnnotations() }");
      this._annotations = var1;
      var1 = ReflectProperties.lazySoft((Function0)(new Function0<ArrayList<KParameter>>(this) {
         final KCallableImpl<R> this$0;

         {
            this.this$0 = var1;
         }

         public final ArrayList<KParameter> invoke() {
            CallableMemberDescriptor var7 = this.this$0.getDescriptor();
            ArrayList var6 = new ArrayList();
            boolean var5 = this.this$0.isBound();
            byte var3 = 0;
            int var1;
            int var2;
            if (!var5) {
               ReceiverParameterDescriptor var8 = UtilKt.getInstanceReceiverParameter((CallableDescriptor)var7);
               if (var8 != null) {
                  var6.add(new KParameterImpl(this.this$0, 0, Kind.INSTANCE, (Function0)(new Function0<ParameterDescriptor>(var8) {
                     final ReceiverParameterDescriptor $instanceReceiver;

                     {
                        this.$instanceReceiver = var1;
                     }

                     public final ParameterDescriptor invoke() {
                        return (ParameterDescriptor)this.$instanceReceiver;
                     }
                  })));
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               var8 = var7.getExtensionReceiverParameter();
               var1 = var2;
               if (var8 != null) {
                  var6.add(new KParameterImpl(this.this$0, var2, Kind.EXTENSION_RECEIVER, (Function0)(new Function0<ParameterDescriptor>(var8) {
                     final ReceiverParameterDescriptor $extensionReceiver;

                     {
                        this.$extensionReceiver = var1;
                     }

                     public final ParameterDescriptor invoke() {
                        return (ParameterDescriptor)this.$extensionReceiver;
                     }
                  })));
                  var1 = var2 + 1;
               }
            } else {
               var1 = 0;
            }

            int var4 = var7.getValueParameters().size();

            for(var2 = var3; var2 < var4; ++var1) {
               var6.add(new KParameterImpl(this.this$0, var1, Kind.VALUE, (Function0)(new Function0<ParameterDescriptor>(var7, var2) {
                  final CallableMemberDescriptor $descriptor;
                  final int $i;

                  {
                     this.$descriptor = var1;
                     this.$i = var2;
                  }

                  public final ParameterDescriptor invoke() {
                     Object var1 = this.$descriptor.getValueParameters().get(this.$i);
                     Intrinsics.checkNotNullExpressionValue(var1, "descriptor.valueParameters[i]");
                     return (ParameterDescriptor)var1;
                  }
               })));
               ++var2;
            }

            if (this.this$0.isAnnotationConstructor() && var7 instanceof JavaCallableMemberDescriptor) {
               List var9 = (List)var6;
               if (var9.size() > 1) {
                  CollectionsKt.sortWith(var9, (Comparator)(new Comparator() {
                     public final int compare(T var1, T var2) {
                        return ComparisonsKt.compareValues((Comparable)((KParameter)var1).getName(), (Comparable)((KParameter)var2).getName());
                     }
                  }));
               }
            }

            var6.trimToSize();
            return var6;
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var1, "lazySoft {\n        val d…ze()\n        result\n    }");
      this._parameters = var1;
      var1 = ReflectProperties.lazySoft((Function0)(new Function0<KTypeImpl>(this) {
         final KCallableImpl<R> this$0;

         {
            this.this$0 = var1;
         }

         public final KTypeImpl invoke() {
            KotlinType var1 = this.this$0.getDescriptor().getReturnType();
            Intrinsics.checkNotNull(var1);
            return new KTypeImpl(var1, (Function0)(new Function0<Type>(this.this$0) {
               final KCallableImpl<R> this$0;

               {
                  this.this$0 = var1;
               }

               public final Type invoke() {
                  Type var2 = this.this$0.extractContinuationArgument();
                  Type var1 = var2;
                  if (var2 == null) {
                     var1 = this.this$0.getCaller().getReturnType();
                  }

                  return var1;
               }
            }));
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var1, "lazySoft {\n        KType…eturnType\n        }\n    }");
      this._returnType = var1;
      var1 = ReflectProperties.lazySoft((Function0)(new Function0<List<? extends KTypeParameterImpl>>(this) {
         final KCallableImpl<R> this$0;

         {
            this.this$0 = var1;
         }

         public final List<KTypeParameterImpl> invoke() {
            List var1 = this.this$0.getDescriptor().getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(var1, "descriptor.typeParameters");
            Iterable var3 = (Iterable)var1;
            KCallableImpl var2 = this.this$0;
            Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
            Iterator var7 = var3.iterator();

            while(var7.hasNext()) {
               TypeParameterDescriptor var5 = (TypeParameterDescriptor)var7.next();
               KTypeParameterOwnerImpl var4 = (KTypeParameterOwnerImpl)var2;
               Intrinsics.checkNotNullExpressionValue(var5, "descriptor");
               var6.add(new KTypeParameterImpl(var4, var5));
            }

            return (List)var6;
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var1, "lazySoft {\n        descr…this, descriptor) }\n    }");
      this._typeParameters = var1;
   }

   private final R callAnnotationConstructor(Map<KParameter, ? extends Object> var1) {
      Iterable var2 = (Iterable)this.getParameters();
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));

      StringBuilder var7;
      Object var9;
      for(Iterator var4 = var2.iterator(); var4.hasNext(); var3.add(var9)) {
         KParameter var5 = (KParameter)var4.next();
         if (var1.containsKey(var5)) {
            var9 = var1.get(var5);
            if (var9 == null) {
               var7 = new StringBuilder();
               var7.append("Annotation argument value cannot be null (");
               var7.append(var5);
               var7.append(')');
               throw new IllegalArgumentException(var7.toString());
            }
         } else if (var5.isOptional()) {
            var9 = null;
         } else {
            if (!var5.isVararg()) {
               var7 = new StringBuilder();
               var7.append("No argument provided for a required parameter: ");
               var7.append(var5);
               throw new IllegalArgumentException(var7.toString());
            }

            var9 = this.defaultEmptyArray(var5.getType());
         }
      }

      List var11 = (List)var3;
      Caller var8 = this.getDefaultCaller();
      if (var8 != null) {
         try {
            Object[] var12 = ((Collection)var11).toArray(new Object[0]);
            Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            Object var10 = var8.call(var12);
            return var10;
         } catch (IllegalAccessException var6) {
            throw new IllegalCallableAccessException(var6);
         }
      } else {
         var7 = new StringBuilder();
         var7.append("This callable does not support a default call: ");
         var7.append(this.getDescriptor());
         throw new KotlinReflectionInternalError(var7.toString());
      }
   }

   private final Object defaultEmptyArray(KType var1) {
      Class var3 = JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(var1));
      if (var3.isArray()) {
         Object var4 = Array.newInstance(var3.getComponentType(), 0);
         Intrinsics.checkNotNullExpressionValue(var4, "type.jvmErasure.java.run…\"\n            )\n        }");
         return var4;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot instantiate the default empty array of type ");
         var2.append(var3.getSimpleName());
         var2.append(", because it is not an array type");
         throw new KotlinReflectionInternalError(var2.toString());
      }
   }

   private final Type extractContinuationArgument() {
      CallableMemberDescriptor var3 = this.getDescriptor();
      boolean var2 = var3 instanceof FunctionDescriptor;
      Object var6 = null;
      FunctionDescriptor var7;
      if (var2) {
         var7 = (FunctionDescriptor)var3;
      } else {
         var7 = null;
      }

      boolean var1 = true;
      if (var7 == null || !var7.isSuspend()) {
         var1 = false;
      }

      Type var8 = (Type)var6;
      if (var1) {
         Object var9 = CollectionsKt.lastOrNull(this.getCaller().getParameterTypes());
         ParameterizedType var4;
         if (var9 instanceof ParameterizedType) {
            var4 = (ParameterizedType)var9;
         } else {
            var4 = null;
         }

         Type var5;
         if (var4 != null) {
            var5 = var4.getRawType();
         } else {
            var5 = null;
         }

         var8 = (Type)var6;
         if (Intrinsics.areEqual(var5, Continuation.class)) {
            Type[] var11 = var4.getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(var11, "continuationType.actualTypeArguments");
            var9 = ArraysKt.single((Object[])var11);
            WildcardType var10;
            if (var9 instanceof WildcardType) {
               var10 = (WildcardType)var9;
            } else {
               var10 = null;
            }

            var8 = (Type)var6;
            if (var10 != null) {
               Type[] var12 = var10.getLowerBounds();
               var8 = (Type)var6;
               if (var12 != null) {
                  var8 = (Type)ArraysKt.first(var12);
               }
            }
         }
      }

      return var8;
   }

   public R call(Object... var1) {
      Intrinsics.checkNotNullParameter(var1, "args");

      try {
         Object var3 = this.getCaller().call(var1);
         return var3;
      } catch (IllegalAccessException var2) {
         throw new IllegalCallableAccessException(var2);
      }
   }

   public R callBy(Map<KParameter, ? extends Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "args");
      Object var2;
      if (this.isAnnotationConstructor()) {
         var2 = this.callAnnotationConstructor(var1);
      } else {
         var2 = this.callDefaultMethod$kotlin_reflection(var1, (Continuation)null);
      }

      return var2;
   }

   public final R callDefaultMethod$kotlin_reflection(Map<KParameter, ? extends Object> var1, Continuation<?> var2) {
      Intrinsics.checkNotNullParameter(var1, "args");
      List var9 = this.getParameters();
      ArrayList var10 = new ArrayList(var9.size());
      ArrayList var11 = new ArrayList(1);
      Iterator var13 = var9.iterator();
      int var5 = 0;
      boolean var7 = false;
      int var3 = 0;

      while(true) {
         boolean var8 = var13.hasNext();
         Object var20 = null;
         StringBuilder var15;
         if (!var8) {
            if (var2 != null) {
               var10.add(var2);
            }

            if (!var7) {
               Object[] var19 = ((Collection)var10).toArray(new Object[0]);
               Intrinsics.checkNotNull(var19, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               return this.call(Arrays.copyOf(var19, var19.length));
            }

            var11.add(var3);
            Caller var16 = this.getDefaultCaller();
            if (var16 != null) {
               var10.addAll((Collection)var11);
               var10.add((Object)null);

               try {
                  Object[] var17 = ((Collection)var10).toArray(new Object[0]);
                  Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                  Object var18 = var16.call(var17);
                  return var18;
               } catch (IllegalAccessException var14) {
                  throw new IllegalCallableAccessException(var14);
               }
            }

            var15 = new StringBuilder();
            var15.append("This callable does not support a default call: ");
            var15.append(this.getDescriptor());
            throw new KotlinReflectionInternalError(var15.toString());
         }

         KParameter var12 = (KParameter)var13.next();
         int var4 = var3;
         if (var5 != 0) {
            var4 = var3;
            if (var5 % 32 == 0) {
               var11.add(var3);
               var4 = 0;
            }
         }

         boolean var6;
         if (var1.containsKey(var12)) {
            var10.add(var1.get(var12));
            var6 = var7;
         } else if (var12.isOptional()) {
            if (!UtilKt.isInlineClassType(var12.getType())) {
               var20 = UtilKt.defaultPrimitiveValue(ReflectJvmMapping.getJavaType(var12.getType()));
            }

            var10.add(var20);
            var4 |= 1 << var5 % 32;
            var6 = true;
         } else {
            if (!var12.isVararg()) {
               var15 = new StringBuilder();
               var15.append("No argument provided for a required parameter: ");
               var15.append(var12);
               throw new IllegalArgumentException(var15.toString());
            }

            var10.add(this.defaultEmptyArray(var12.getType()));
            var6 = var7;
         }

         var7 = var6;
         var3 = var4;
         if (var12.getKind() == Kind.VALUE) {
            ++var5;
            var7 = var6;
            var3 = var4;
         }
      }
   }

   public List<Annotation> getAnnotations() {
      Object var1 = this._annotations.invoke();
      Intrinsics.checkNotNullExpressionValue(var1, "_annotations()");
      return (List)var1;
   }

   public abstract Caller<?> getCaller();

   public abstract KDeclarationContainerImpl getContainer();

   public abstract Caller<?> getDefaultCaller();

   public abstract CallableMemberDescriptor getDescriptor();

   public List<KParameter> getParameters() {
      Object var1 = this._parameters.invoke();
      Intrinsics.checkNotNullExpressionValue(var1, "_parameters()");
      return (List)var1;
   }

   public KType getReturnType() {
      Object var1 = this._returnType.invoke();
      Intrinsics.checkNotNullExpressionValue(var1, "_returnType()");
      return (KType)var1;
   }

   public List<KTypeParameter> getTypeParameters() {
      Object var1 = this._typeParameters.invoke();
      Intrinsics.checkNotNullExpressionValue(var1, "_typeParameters()");
      return (List)var1;
   }

   public KVisibility getVisibility() {
      DescriptorVisibility var1 = this.getDescriptor().getVisibility();
      Intrinsics.checkNotNullExpressionValue(var1, "descriptor.visibility");
      return UtilKt.toKVisibility(var1);
   }

   public boolean isAbstract() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.ABSTRACT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected final boolean isAnnotationConstructor() {
      boolean var1;
      if (Intrinsics.areEqual(this.getName(), "<init>") && this.getContainer().getJClass().isAnnotation()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public abstract boolean isBound();

   public boolean isFinal() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.FINAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOpen() {
      boolean var1;
      if (this.getDescriptor().getModality() == Modality.OPEN) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
