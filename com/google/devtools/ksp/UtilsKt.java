package com.google.devtools.ksp;

import com.google.devtools.ksp.processing.Resolver;
import com.google.devtools.ksp.symbol.ClassKind;
import com.google.devtools.ksp.symbol.KSAnnotated;
import com.google.devtools.ksp.symbol.KSAnnotation;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSFile;
import com.google.devtools.ksp.symbol.KSFunctionDeclaration;
import com.google.devtools.ksp.symbol.KSName;
import com.google.devtools.ksp.symbol.KSNode;
import com.google.devtools.ksp.symbol.KSPropertyDeclaration;
import com.google.devtools.ksp.symbol.KSPropertyGetter;
import com.google.devtools.ksp.symbol.KSPropertySetter;
import com.google.devtools.ksp.symbol.KSType;
import com.google.devtools.ksp.symbol.KSTypeAlias;
import com.google.devtools.ksp.symbol.KSTypeArgument;
import com.google.devtools.ksp.symbol.KSTypeParameter;
import com.google.devtools.ksp.symbol.KSValueArgument;
import com.google.devtools.ksp.symbol.KSVisitor;
import com.google.devtools.ksp.symbol.Modifier;
import com.google.devtools.ksp.symbol.Origin;
import com.google.devtools.ksp.symbol.Visibility;
import com.google.devtools.ksp.visitor.KSValidateVisitor;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000Î\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0003\u001a\u0018\u0010\u0015\u001a\u00020\u0011*\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0003\u001a\f\u0010\u0018\u001a\u00020\u0019*\u00020\u0011H\u0002\u001a\u001c\u0010\u001a\u001a\u0012\u0012\u0002\b\u0003 \u001b*\b\u0012\u0002\b\u0003\u0018\u00010\u00140\u0014*\u00020\nH\u0003\u001a(\u0010\u001c\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u001b*\b\u0012\u0002\b\u0003\u0018\u00010\u00140\u00140\b*\b\u0012\u0004\u0012\u00020\n0\bH\u0003\u001a\f\u0010\u001d\u001a\u00020\u001e*\u00020\u0011H\u0002\u001a%\u0010\u001f\u001a\u0002H \"\u0004\b\u0000\u0010 *\u00020\u00112\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H 0\u0014H\u0002¢\u0006\u0002\u0010\"\u001a\f\u0010#\u001a\u00020$*\u00020\u0011H\u0002\u001a\f\u0010%\u001a\u00020&*\u00020\u0011H\u0002\u001a\f\u0010'\u001a\u00020(*\u00020\u0011H\u0002\u001a\f\u0010)\u001a\u0004\u0018\u00010**\u00020+\u001a\u0018\u0010,\u001a\u00020-*\u00020\u00122\n\u0010.\u001a\u0006\u0012\u0002\b\u00030\u0014H\u0003\u001a\n\u0010/\u001a\u00020**\u000200\u001a\u0010\u00101\u001a\b\u0012\u0004\u0012\u00020\n02*\u00020*\u001a*\u00103\u001a\b\u0012\u0004\u0012\u0002H 02\"\b\b\u0000\u0010 *\u000204*\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u0002H 07H\u0007\u001a\u0017\u00108\u001a\u0004\u0018\u00010*\"\u0006\b\u0000\u0010 \u0018\u0001*\u000209H\u0086\b\u001a\u0014\u00108\u001a\u0004\u0018\u00010**\u0002092\u0006\u0010:\u001a\u00020\u0001\u001a\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020<02*\u00020*\u001a\u0010\u0010=\u001a\b\u0012\u0004\u0012\u00020<02*\u00020*\u001a\u0010\u0010>\u001a\b\u0012\u0004\u0012\u00020?02*\u00020*\u001a\"\u0010@\u001a\b\u0012\u0004\u0012\u00020<02*\u0002092\u0006\u0010:\u001a\u00020\u00012\b\b\u0002\u0010A\u001a\u00020B\u001a\u0016\u0010C\u001a\u0004\u0018\u00010**\u0002092\u0006\u0010:\u001a\u00020DH\u0007\u001a\u0016\u0010C\u001a\u0004\u0018\u00010**\u0002092\u0006\u0010:\u001a\u00020\u0001H\u0007\u001a\u0016\u0010E\u001a\u0004\u0018\u00010**\u0002092\u0006\u0010:\u001a\u00020DH\u0007\u001a\u0016\u0010E\u001a\u0004\u0018\u00010**\u0002092\u0006\u0010:\u001a\u00020\u0001H\u0007\u001a\u001e\u0010F\u001a\u0004\u0018\u00010?*\u0002092\u0006\u0010:\u001a\u00020\u00012\b\b\u0002\u0010A\u001a\u00020B\u001a\n\u0010G\u001a\u00020H*\u00020+\u001a\n\u0010I\u001a\u00020B*\u00020*\u001a\n\u0010I\u001a\u00020B*\u00020?\u001a$\u0010J\u001a\u00020B\"\b\b\u0000\u0010 *\u000204*\u0002052\f\u00106\u001a\b\u0012\u0004\u0012\u0002H 07H\u0007\u001a\n\u0010K\u001a\u00020B*\u00020<\u001a\n\u0010L\u001a\u00020B*\u00020+\u001a\n\u0010M\u001a\u00020B*\u00020+\u001a\n\u0010N\u001a\u00020B*\u00020+\u001a\n\u0010O\u001a\u00020B*\u00020+\u001a\n\u0010P\u001a\u00020B*\u00020+\u001a\n\u0010Q\u001a\u00020B*\u00020+\u001a\n\u0010R\u001a\u00020B*\u00020+\u001a\u0012\u0010S\u001a\u00020B*\u00020+2\u0006\u0010T\u001a\u00020+\u001a)\u0010U\u001a\u0002H \"\b\b\u0000\u0010 *\u000204*\u00020\u00122\f\u0010V\u001a\b\u0012\u0004\u0012\u0002H 0\u0014H\u0003¢\u0006\u0002\u0010W\u001a9\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110Y*\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110[H\u0002¢\u0006\u0002\u0010\\\u001a(\u0010]\u001a\u00020B*\u00020\u00042\u001c\b\u0002\u0010^\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020B0_\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0017\u0010\r\u001a\u0004\u0018\u00010\n*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006`"},
   d2 = {"ExceptionMessage", "", "containingFile", "Lcom/google/devtools/ksp/symbol/KSFile;", "Lcom/google/devtools/ksp/symbol/KSNode;", "getContainingFile", "(Lcom/google/devtools/ksp/symbol/KSNode;)Lcom/google/devtools/ksp/symbol/KSFile;", "innerArguments", "", "Lcom/google/devtools/ksp/symbol/KSTypeArgument;", "Lcom/google/devtools/ksp/symbol/KSType;", "getInnerArguments", "(Lcom/google/devtools/ksp/symbol/KSType;)Ljava/util/List;", "outerType", "getOuterType", "(Lcom/google/devtools/ksp/symbol/KSType;)Lcom/google/devtools/ksp/symbol/KSType;", "asAnnotation", "", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "annotationInterface", "Ljava/lang/Class;", "asArray", "method", "Ljava/lang/reflect/Method;", "asByte", "", "asClass", "kotlin.jvm.PlatformType", "asClasses", "asDouble", "", "asEnum", "T", "returnType", "(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;", "asFloat", "", "asLong", "", "asShort", "", "closestClassDeclaration", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "createInvocationHandler", "Ljava/lang/reflect/InvocationHandler;", "clazz", "findActualType", "Lcom/google/devtools/ksp/symbol/KSTypeAlias;", "getAllSuperTypes", "Lkotlin/sequences/Sequence;", "getAnnotationsByType", "", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "annotationKClass", "Lkotlin/reflect/KClass;", "getClassDeclarationByName", "Lcom/google/devtools/ksp/processing/Resolver;", "name", "getConstructors", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "getDeclaredFunctions", "getDeclaredProperties", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "getFunctionDeclarationsByName", "includeTopLevel", "", "getJavaClassByName", "Lcom/google/devtools/ksp/symbol/KSName;", "getKotlinClassByName", "getPropertyDeclarationByName", "getVisibility", "Lcom/google/devtools/ksp/symbol/Visibility;", "isAbstract", "isAnnotationPresent", "isConstructor", "isInternal", "isJavaPackagePrivate", "isLocal", "isOpen", "isPrivate", "isProtected", "isPublic", "isVisibleFrom", "other", "toAnnotation", "annotationClass", "(Lcom/google/devtools/ksp/symbol/KSAnnotation;Ljava/lang/Class;)Ljava/lang/annotation/Annotation;", "toArray", "", "valueProvider", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/lang/reflect/Method;Lkotlin/jvm/functions/Function1;)[Ljava/lang/Object;", "validate", "predicate", "Lkotlin/Function2;", "api"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class UtilsKt {
   public static final String ExceptionMessage = "please file a bug at https://github.com/google/ksp/issues/new";

   // $FF: synthetic method
   public static Object $r8$lambda$Hx27g_61Xs8UAmxuaIyVeCPw2n4(KSAnnotation var0, Class var1, ConcurrentHashMap var2, Object var3, Method var4, Object[] var5) {
      return createInvocationHandler$lambda-8(var0, var1, var2, var3, var4, var5);
   }

   private static final Object asAnnotation(KSAnnotation var0, Class<?> var1) {
      ClassLoader var2 = var1.getClassLoader();
      InvocationHandler var3 = createInvocationHandler(var0, var1);
      Object var4 = Proxy.newProxyInstance(var2, new Class[]{var1}, var3);
      Objects.requireNonNull(var4, "null cannot be cast to non-null type java.lang.reflect.Proxy");
      return (Proxy)var4;
   }

   private static final Object asArray(List<?> var0, Method var1) {
      Object var3;
      if (var2 != null) {
         switch (var2) {
            case "double":
               var3 = CollectionsKt.toDoubleArray((Collection)var0);
               return var3;
            case "java.lang.Class":
               var3 = ((Collection)asClasses(var0)).toArray(new Class[0]);
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               return var3;
            case "int":
               var3 = CollectionsKt.toIntArray((Collection)var0);
               return var3;
            case "byte":
               var3 = CollectionsKt.toByteArray((Collection)var0);
               return var3;
            case "char":
               var3 = CollectionsKt.toCharArray((Collection)var0);
               return var3;
            case "long":
               var3 = CollectionsKt.toLongArray((Collection)var0);
               return var3;
            case "boolean":
               var3 = CollectionsKt.toBooleanArray((Collection)var0);
               return var3;
            case "float":
               var3 = CollectionsKt.toFloatArray((Collection)var0);
               return var3;
            case "short":
               var3 = CollectionsKt.toShortArray((Collection)var0);
               return var3;
            case "java.lang.String":
               var3 = ((Collection)var0).toArray(new String[0]);
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               return var3;
         }
      }

      if (var1.getReturnType().getComponentType().isEnum()) {
         var3 = toArray(var0, var1, (Function1)(new Function1<Object, Object>(var1) {
            final Method $method;

            {
               this.$method = var1;
            }

            public final Object invoke(Object var1) {
               Intrinsics.checkNotNullParameter(var1, "result");
               Class var2 = this.$method.getReturnType().getComponentType();
               Intrinsics.checkNotNullExpressionValue(var2, "method.returnType.componentType");
               var1 = UtilsKt.asEnum(var1, var2);
               Intrinsics.checkNotNullExpressionValue(var1, "result.asEnum(method.returnType.componentType)");
               return var1;
            }
         }));
      } else {
         if (!var1.getReturnType().getComponentType().isAnnotation()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Unable to process type ");
            var4.append(var1.getReturnType().getComponentType().getName());
            throw new IllegalStateException(var4.toString());
         }

         var3 = toArray(var0, var1, (Function1)(new Function1<Object, Object>(var1) {
            final Method $method;

            {
               this.$method = var1;
            }

            public final Object invoke(Object var1) {
               Intrinsics.checkNotNullParameter(var1, "result");
               KSAnnotation var3 = (KSAnnotation)var1;
               Class var2 = this.$method.getReturnType().getComponentType();
               Intrinsics.checkNotNullExpressionValue(var2, "method.returnType.componentType");
               return UtilsKt.asAnnotation(var3, var2);
            }
         }));
      }

      return var3;
   }

   private static final byte asByte(Object var0) {
      byte var1;
      if (var0 instanceof Integer) {
         var1 = (byte)((Number)var0).intValue();
      } else {
         var1 = (Byte)var0;
      }

      return var1;
   }

   private static final Class<?> asClass(KSType var0) {
      try {
         KSName var1 = var0.getDeclaration().getQualifiedName();
         Intrinsics.checkNotNull(var1);
         Class var3 = Class.forName(var1.asString());
         return var3;
      } catch (Exception var2) {
         throw new KSTypeNotPresentException(var0, (Throwable)var2);
      }
   }

   private static final List<Class<?>> asClasses(List<? extends KSType> param0) {
      // $FF: Couldn't be decompiled
   }

   private static final double asDouble(Object var0) {
      double var1;
      if (var0 instanceof Integer) {
         var1 = (double)((Number)var0).intValue();
      } else {
         var1 = (Double)var0;
      }

      return var1;
   }

   private static final <T> T asEnum(Object var0, Class<T> var1) {
      Method var3 = var1.getDeclaredMethod("valueOf", String.class);
      String var2;
      if (var0 instanceof KSType) {
         var2 = ((KSType)var0).getDeclaration().getSimpleName().getShortName();
      } else {
         var2 = var0.toString();
      }

      return var3.invoke((Object)null, var2);
   }

   private static final float asFloat(Object var0) {
      float var1;
      if (var0 instanceof Integer) {
         var1 = (float)((Number)var0).intValue();
      } else {
         var1 = (Float)var0;
      }

      return var1;
   }

   private static final long asLong(Object var0) {
      long var1;
      if (var0 instanceof Integer) {
         var1 = (long)((Number)var0).intValue();
      } else {
         var1 = (Long)var0;
      }

      return var1;
   }

   private static final short asShort(Object var0) {
      short var1;
      if (var0 instanceof Integer) {
         var1 = (short)((Number)var0).intValue();
      } else {
         var1 = (Short)var0;
      }

      return var1;
   }

   public static final KSClassDeclaration closestClassDeclaration(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof KSClassDeclaration) {
         return (KSClassDeclaration)var0;
      } else {
         var0 = var0.getParentDeclaration();
         KSClassDeclaration var1;
         if (var0 != null) {
            var1 = closestClassDeclaration(var0);
         } else {
            var1 = null;
         }

         return var1;
      }
   }

   private static final InvocationHandler createInvocationHandler(KSAnnotation var0, Class<?> var1) {
      return new UtilsKt$$ExternalSyntheticLambda0(var0, var1, new ConcurrentHashMap(var0.getArguments().size()));
   }

   private static final Object createInvocationHandler$lambda_8/* $FF was: createInvocationHandler$lambda-8*/(KSAnnotation var0, Class var1, ConcurrentHashMap var2, Object var3, Method var4, Object[] var5) {
      Intrinsics.checkNotNullParameter(var0, "$this_createInvocationHandler");
      Intrinsics.checkNotNullParameter(var1, "$clazz");
      Intrinsics.checkNotNullParameter(var2, "$cache");
      int var7;
      KSName var9;
      String var10;
      Object var12;
      Object var13;
      int var26;
      if (Intrinsics.areEqual(var4.getName(), "toString")) {
         boolean var6;
         label189: {
            Iterable var20 = (Iterable)var0.getArguments();
            if (!(var20 instanceof Collection) || !((Collection)var20).isEmpty()) {
               Iterator var8 = var20.iterator();

               while(var8.hasNext()) {
                  KSName var21 = ((KSValueArgument)var8.next()).getName();
                  String var23;
                  if (var21 != null) {
                     var23 = var21.asString();
                  } else {
                     var23 = null;
                  }

                  if (Intrinsics.areEqual(var23, "toString")) {
                     var6 = false;
                     break label189;
                  }
               }
            }

            var6 = true;
         }

         if (var6) {
            StringBuilder var28 = new StringBuilder();
            var28.append(var1.getCanonicalName());
            Iterable var33 = (Iterable)var0.getArguments();
            Collection var27 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var33, 10)));
            Iterator var25 = var33.iterator();

            while(var25.hasNext()) {
               var9 = ((KSValueArgument)var25.next()).getName();
               if (var9 != null) {
                  var10 = var9.asString();
               } else {
                  var10 = null;
               }

               Method[] var31 = var3.getClass().getMethods();
               Intrinsics.checkNotNullExpressionValue(var31, "proxy.javaClass.methods");
               Object[] var29 = (Object[])var31;
               var7 = var29.length;
               var26 = 0;

               while(true) {
                  if (var26 >= var7) {
                     var13 = null;
                     break;
                  }

                  var13 = var29[var26];
                  if (Intrinsics.areEqual(((Method)var13).getName(), var10)) {
                     break;
                  }

                  ++var26;
               }

               Method var32 = (Method)var13;
               if (var32 != null) {
                  var13 = var32.invoke(var3);
               } else {
                  var13 = null;
               }

               StringBuilder var30 = new StringBuilder();
               var30.append(var10);
               var30.append('=');
               var30.append(var13);
               var27.add(var30.toString());
            }

            var28.append(CollectionsKt.toList((Iterable)((List)var27)));
            var12 = var28.toString();
            return var12;
         }
      }

      Iterator var11 = ((Iterable)var0.getArguments()).iterator();

      KSValueArgument var16;
      do {
         if (!var11.hasNext()) {
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
         }

         var16 = (KSValueArgument)var11.next();
         var9 = var16.getName();
         if (var9 != null) {
            var10 = var9.asString();
         } else {
            var10 = null;
         }
      } while(!Intrinsics.areEqual(var10, var4.getName()));

      var12 = var16.getValue();
      var13 = var12;
      if (var12 == null) {
         var13 = var4.getDefaultValue();
      }

      if (var13 instanceof Proxy) {
         var12 = var13;
      } else {
         ConcurrentMap var14;
         Object var15;
         Function0 var17;
         Pair var18;
         if (var13 instanceof List) {
            var17 = (Function0)(new Function0<Object>(var13, var4) {
               final Method $method;
               final Object $result;

               {
                  this.$result = var1;
                  this.$method = var2;
               }

               public final Object invoke() {
                  Object var1 = this.$result;
                  Intrinsics.checkNotNullExpressionValue(var1, "result");
                  List var2 = (List)var1;
                  Method var3 = this.$method;
                  Intrinsics.checkNotNullExpressionValue(var3, "method");
                  return UtilsKt.asArray(var2, var3);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else if (var4.getReturnType().isEnum()) {
            var17 = (Function0)(new Function0<Object>(var13, var4) {
               final Method $method;
               final Object $result;

               {
                  this.$result = var1;
                  this.$method = var2;
               }

               public final Object invoke() {
                  Object var2 = this.$result;
                  Intrinsics.checkNotNullExpressionValue(var2, "result");
                  Class var1 = this.$method.getReturnType();
                  Intrinsics.checkNotNullExpressionValue(var1, "method.returnType");
                  return UtilsKt.asEnum(var2, var1);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else if (var4.getReturnType().isAnnotation()) {
            var17 = (Function0)(new Function0<Object>(var13, var4) {
               final Method $method;
               final Object $result;

               {
                  this.$result = var1;
                  this.$method = var2;
               }

               public final Object invoke() {
                  Object var1 = this.$result;
                  Objects.requireNonNull(var1, "null cannot be cast to non-null type com.google.devtools.ksp.symbol.KSAnnotation");
                  KSAnnotation var3 = (KSAnnotation)var1;
                  Class var2 = this.$method.getReturnType();
                  Intrinsics.checkNotNullExpressionValue(var2, "method.returnType");
                  return UtilsKt.asAnnotation(var3, var2);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else if (Intrinsics.areEqual(var4.getReturnType().getName(), "java.lang.Class")) {
            var14 = (ConcurrentMap)var2;
            Pair var19 = new Pair(var4.getReturnType(), var13);
            var12 = var14.get(var19);
            if (var12 == null) {
               if (var13 instanceof KSType) {
                  Intrinsics.checkNotNullExpressionValue(var13, "result");
                  var1 = asClass((KSType)var13);
               } else {
                  Method[] var22 = var13.getClass().getMethods();
                  Intrinsics.checkNotNullExpressionValue(var22, "result.javaClass.methods");
                  Object[] var24 = (Object[])var22;
                  var7 = var24.length;
                  var26 = 0;

                  while(true) {
                     if (var26 >= var7) {
                        throw new NoSuchElementException("Array contains no element matching the predicate.");
                     }

                     var4 = (Method)var24[var26];
                     if (Intrinsics.areEqual(var4.getName(), "getCanonicalText")) {
                        var12 = var4.invoke(var13, false);
                        Objects.requireNonNull(var12, "null cannot be cast to non-null type kotlin.String");
                        var1 = Class.forName((String)var12);
                        break;
                     }

                     ++var26;
                  }
               }

               var15 = var14.putIfAbsent(var19, var1);
               var12 = var15;
               if (var15 == null) {
                  var12 = var1;
               }
            }
         } else if (Intrinsics.areEqual(var4.getReturnType().getName(), "byte")) {
            var17 = (Function0)(new Function0<Byte>(var13) {
               final Object $result;

               {
                  this.$result = var1;
               }

               public final Byte invoke() {
                  Object var1 = this.$result;
                  Intrinsics.checkNotNullExpressionValue(var1, "result");
                  return UtilsKt.asByte(var1);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else if (Intrinsics.areEqual(var4.getReturnType().getName(), "short")) {
            var17 = (Function0)(new Function0<Short>(var13) {
               final Object $result;

               {
                  this.$result = var1;
               }

               public final Short invoke() {
                  Object var1 = this.$result;
                  Intrinsics.checkNotNullExpressionValue(var1, "result");
                  return UtilsKt.asShort(var1);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else if (Intrinsics.areEqual(var4.getReturnType().getName(), "long")) {
            var17 = (Function0)(new Function0<Long>(var13) {
               final Object $result;

               {
                  this.$result = var1;
               }

               public final Long invoke() {
                  Object var1 = this.$result;
                  Intrinsics.checkNotNullExpressionValue(var1, "result");
                  return UtilsKt.asLong(var1);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else if (Intrinsics.areEqual(var4.getReturnType().getName(), "float")) {
            var17 = (Function0)(new Function0<Float>(var13) {
               final Object $result;

               {
                  this.$result = var1;
               }

               public final Float invoke() {
                  Object var1 = this.$result;
                  Intrinsics.checkNotNullExpressionValue(var1, "result");
                  return UtilsKt.asFloat(var1);
               }
            });
            var14 = (ConcurrentMap)var2;
            var18 = new Pair(var4.getReturnType(), var13);
            var13 = var14.get(var18);
            var12 = var13;
            if (var13 == null) {
               var13 = var17.invoke();
               var15 = var14.putIfAbsent(var18, var13);
               var12 = var15;
               if (var15 == null) {
                  var12 = var13;
               }
            }
         } else {
            var12 = var13;
            if (Intrinsics.areEqual(var4.getReturnType().getName(), "double")) {
               var17 = (Function0)(new Function0<Double>(var13) {
                  final Object $result;

                  {
                     this.$result = var1;
                  }

                  public final Double invoke() {
                     Object var1 = this.$result;
                     Intrinsics.checkNotNullExpressionValue(var1, "result");
                     return UtilsKt.asDouble(var1);
                  }
               });
               var14 = (ConcurrentMap)var2;
               var18 = new Pair(var4.getReturnType(), var13);
               var13 = var14.get(var18);
               var12 = var13;
               if (var13 == null) {
                  var13 = var17.invoke();
                  var15 = var14.putIfAbsent(var18, var13);
                  var12 = var15;
                  if (var15 == null) {
                     var12 = var13;
                  }
               }
            }
         }
      }

      return var12;
   }

   public static final KSClassDeclaration findActualType(KSTypeAlias var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KSDeclaration var1 = var0.getType().resolve().getDeclaration();
      KSClassDeclaration var2;
      if (var1 instanceof KSTypeAlias) {
         var2 = findActualType((KSTypeAlias)var1);
      } else {
         var2 = (KSClassDeclaration)var1;
      }

      return var2;
   }

   public static final Sequence<KSType> getAllSuperTypes(KSClassDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.distinct(SequencesKt.plus(SequencesKt.map(var0.getSuperTypes(), (Function1)null.INSTANCE), SequencesKt.flatMap(SequencesKt.mapNotNull(var0.getSuperTypes(), (Function1)null.INSTANCE), (Function1)null.INSTANCE)));
   }

   private static final Sequence<KSClassDeclaration> getAllSuperTypes$getTypesUpperBound(KSTypeParameter var0) {
      return SequencesKt.flatMap(var0.getBounds(), (Function1)null.INSTANCE);
   }

   public static final <T extends Annotation> Sequence<T> getAnnotationsByType(KSAnnotated var0, KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "annotationKClass");
      return SequencesKt.map(SequencesKt.filter(var0.getAnnotations(), (Function1)(new Function1<KSAnnotation, Boolean>(var1) {
         final KClass<T> $annotationKClass;

         {
            this.$annotationKClass = var1;
         }

         public final Boolean invoke(KSAnnotation var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            boolean var2;
            if (Intrinsics.areEqual(var1.getShortName().getShortName(), this.$annotationKClass.getSimpleName())) {
               KSName var3 = var1.getAnnotationType().resolve().getDeclaration().getQualifiedName();
               String var4;
               if (var3 != null) {
                  var4 = var3.asString();
               } else {
                  var4 = null;
               }

               if (Intrinsics.areEqual(var4, this.$annotationKClass.getQualifiedName())) {
                  var2 = true;
                  return var2;
               }
            }

            var2 = false;
            return var2;
         }
      })), (Function1)(new Function1<KSAnnotation, T>(var1) {
         final KClass<T> $annotationKClass;

         {
            this.$annotationKClass = var1;
         }

         public final T invoke(KSAnnotation var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return UtilsKt.toAnnotation(var1, JvmClassMappingKt.getJavaClass(this.$annotationKClass));
         }
      }));
   }

   // $FF: synthetic method
   public static final <T> KSClassDeclaration getClassDeclarationByName(Resolver var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      String var2 = Reflection.getOrCreateKotlinClass(Object.class).getQualifiedName();
      KSClassDeclaration var3;
      if (var2 != null) {
         String var1 = (String)var2;
         var3 = var0.getClassDeclarationByName(var0.getKSNameFromString(var2));
         KSClassDeclaration var4 = (KSClassDeclaration)var3;
      } else {
         var3 = null;
      }

      return var3;
   }

   public static final KSClassDeclaration getClassDeclarationByName(Resolver var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      return var0.getClassDeclarationByName(var0.getKSNameFromString(var1));
   }

   public static final Sequence<KSFunctionDeclaration> getConstructors(KSClassDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.filter(getDeclaredFunctions(var0), (Function1)null.INSTANCE);
   }

   public static final KSFile getContainingFile(KSNode var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      for(var0 = var0.getParent(); var0 != null && !(var0 instanceof KSFile); var0 = var0.getParent()) {
      }

      KSFile var1;
      if (var0 instanceof KSFile) {
         var1 = (KSFile)var0;
      } else {
         var1 = null;
      }

      return var1;
   }

   public static final Sequence<KSFunctionDeclaration> getDeclaredFunctions(KSClassDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.filter(var0.getDeclarations(), (Function1)null.INSTANCE);
   }

   public static final Sequence<KSPropertyDeclaration> getDeclaredProperties(KSClassDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.filter(var0.getDeclarations(), (Function1)null.INSTANCE);
   }

   public static final Sequence<KSFunctionDeclaration> getFunctionDeclarationsByName(Resolver var0, String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      return var0.getFunctionDeclarationsByName(var0.getKSNameFromString(var1), var2);
   }

   // $FF: synthetic method
   public static Sequence getFunctionDeclarationsByName$default(Resolver var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return getFunctionDeclarationsByName(var0, var1, var2);
   }

   public static final List<KSTypeArgument> getInnerArguments(KSType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getArguments().subList(0, var0.getDeclaration().getTypeParameters().size());
   }

   public static final KSClassDeclaration getJavaClassByName(Resolver var0, KSName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      KSName var2 = var0.mapKotlinNameToJava(var1);
      if (var2 != null) {
         var1 = var2;
      }

      return var0.getClassDeclarationByName(var1);
   }

   public static final KSClassDeclaration getJavaClassByName(Resolver var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      return getJavaClassByName(var0, var0.getKSNameFromString(var1));
   }

   public static final KSClassDeclaration getKotlinClassByName(Resolver var0, KSName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      KSName var2 = var0.mapJavaNameToKotlin(var1);
      if (var2 != null) {
         var1 = var2;
      }

      return var0.getClassDeclarationByName(var1);
   }

   public static final KSClassDeclaration getKotlinClassByName(Resolver var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      return getKotlinClassByName(var0, var0.getKSNameFromString(var1));
   }

   public static final KSType getOuterType(KSType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!var0.getDeclaration().getModifiers().contains(Modifier.INNER)) {
         return null;
      } else {
         KSDeclaration var1 = var0.getDeclaration().getParentDeclaration();
         KSClassDeclaration var2;
         if (var1 instanceof KSClassDeclaration) {
            var2 = (KSClassDeclaration)var1;
         } else {
            var2 = null;
         }

         return var2 == null ? null : var2.asType(var0.getArguments().subList(var0.getDeclaration().getTypeParameters().size(), var0.getArguments().size()));
      }
   }

   public static final KSPropertyDeclaration getPropertyDeclarationByName(Resolver var0, String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "name");
      return var0.getPropertyDeclarationByName(var0.getKSNameFromString(var1), var2);
   }

   // $FF: synthetic method
   public static KSPropertyDeclaration getPropertyDeclarationByName$default(Resolver var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return getPropertyDeclarationByName(var0, var1, var2);
   }

   public static final Visibility getVisibility(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Visibility var2;
      if (var0.getModifiers().contains(Modifier.PUBLIC)) {
         var2 = Visibility.PUBLIC;
      } else if (var0.getModifiers().contains(Modifier.OVERRIDE)) {
         Visibility var1;
         label37: {
            if (var0 instanceof KSFunctionDeclaration) {
               var0 = ((KSFunctionDeclaration)var0).findOverridee();
               if (var0 != null) {
                  var1 = getVisibility(var0);
                  break label37;
               }
            } else if (var0 instanceof KSPropertyDeclaration) {
               KSPropertyDeclaration var3 = ((KSPropertyDeclaration)var0).findOverridee();
               if (var3 != null) {
                  var1 = getVisibility((KSDeclaration)var3);
                  break label37;
               }
            }

            var1 = null;
         }

         var2 = var1;
         if (var1 == null) {
            var2 = Visibility.PUBLIC;
         }
      } else if (isLocal(var0)) {
         var2 = Visibility.LOCAL;
      } else if (var0.getModifiers().contains(Modifier.PRIVATE)) {
         var2 = Visibility.PRIVATE;
      } else if (!var0.getModifiers().contains(Modifier.PROTECTED) && !var0.getModifiers().contains(Modifier.OVERRIDE)) {
         if (var0.getModifiers().contains(Modifier.INTERNAL)) {
            var2 = Visibility.INTERNAL;
         } else if (var0.getOrigin() != Origin.JAVA && var0.getOrigin() != Origin.JAVA_LIB) {
            var2 = Visibility.PUBLIC;
         } else {
            var2 = Visibility.JAVA_PACKAGE;
         }
      } else {
         var2 = Visibility.PROTECTED;
      }

      return var2;
   }

   public static final boolean isAbstract(KSClassDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getClassKind() != ClassKind.INTERFACE && !var0.getModifiers().contains(Modifier.ABSTRACT)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final boolean isAbstract(KSPropertyDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1 = var0.getModifiers().contains(Modifier.ABSTRACT);
      boolean var2 = true;
      if (var1) {
         return true;
      } else {
         KSDeclaration var3 = var0.getParentDeclaration();
         KSClassDeclaration var6;
         if (var3 instanceof KSClassDeclaration) {
            var6 = (KSClassDeclaration)var3;
         } else {
            var6 = null;
         }

         if (var6 == null) {
            return false;
         } else if (var6.getClassKind() != ClassKind.INTERFACE) {
            return false;
         } else {
            label41: {
               KSPropertyGetter var7 = var0.getGetter();
               if (var7 != null) {
                  Set var8 = var7.getModifiers();
                  if (var8 != null) {
                     var1 = var8.contains(Modifier.ABSTRACT);
                     break label41;
                  }
               }

               var1 = true;
            }

            if (var1) {
               label33: {
                  KSPropertySetter var4 = var0.getSetter();
                  if (var4 != null) {
                     Set var5 = var4.getModifiers();
                     if (var5 != null) {
                        var1 = var5.contains(Modifier.ABSTRACT);
                        break label33;
                     }
                  }

                  var1 = true;
               }

               if (var1) {
                  var1 = var2;
                  return var1;
               }
            }

            var1 = false;
            return var1;
         }
      }
   }

   public static final <T extends Annotation> boolean isAnnotationPresent(KSAnnotated var0, KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "annotationKClass");
      boolean var2;
      if (SequencesKt.firstOrNull(getAnnotationsByType(var0, var1)) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final boolean isConstructor(KSFunctionDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Intrinsics.areEqual(var0.getSimpleName().asString(), "<init>");
   }

   public static final boolean isInternal(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getModifiers().contains(Modifier.INTERNAL);
   }

   public static final boolean isJavaPackagePrivate(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (getVisibility(var0) == Visibility.JAVA_PACKAGE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isLocal(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getParentDeclaration() != null && !(var0.getParentDeclaration() instanceof KSClassDeclaration)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isOpen(KSDeclaration var0) {
      boolean var1;
      label63: {
         Intrinsics.checkNotNullParameter(var0, "<this>");
         if (!isLocal(var0)) {
            var1 = var0 instanceof KSClassDeclaration;
            ClassKind var3 = null;
            KSClassDeclaration var2;
            if (var1) {
               var2 = (KSClassDeclaration)var0;
            } else {
               var2 = null;
            }

            ClassKind var4;
            if (var2 != null) {
               var4 = var2.getClassKind();
            } else {
               var4 = null;
            }

            if (var4 == ClassKind.INTERFACE || var0.getModifiers().contains(Modifier.OVERRIDE) || var0.getModifiers().contains(Modifier.ABSTRACT) || var0.getModifiers().contains(Modifier.OPEN) || var0.getModifiers().contains(Modifier.SEALED)) {
               break label63;
            }

            if (!var1) {
               KSDeclaration var5 = var0.getParentDeclaration();
               if (var5 instanceof KSClassDeclaration) {
                  var2 = (KSClassDeclaration)var5;
               } else {
                  var2 = null;
               }

               if (var2 != null) {
                  var3 = var2.getClassKind();
               }

               if (var3 == ClassKind.INTERFACE) {
                  break label63;
               }
            }

            if (!var0.getModifiers().contains(Modifier.FINAL) && var0.getOrigin() == Origin.JAVA) {
               break label63;
            }
         }

         var1 = false;
         return var1;
      }

      var1 = true;
      return var1;
   }

   public static final boolean isPrivate(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getModifiers().contains(Modifier.PRIVATE);
   }

   public static final boolean isProtected(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (getVisibility(var0) == Visibility.PROTECTED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isPublic(KSDeclaration var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (getVisibility(var0) == Visibility.PUBLIC) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isVisibleFrom(KSDeclaration var0, KSDeclaration var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      boolean var2 = isLocal(var0);
      boolean var4 = false;
      if (var2) {
         var2 = isVisibleFrom$parentDeclarationsForLocal(var0).contains(var1);
      } else if (isPrivate(var0)) {
         var2 = isVisibleFrom$isVisibleInPrivate(var0, var1);
      } else {
         if (!isPublic(var0) && (!isInternal(var0) || var1.getContainingFile() == null || var0.getContainingFile() == null)) {
            if (isJavaPackagePrivate(var0)) {
               var2 = isVisibleFrom$isSamePackage(var0, var1);
               return var2;
            }

            var2 = var4;
            if (!isProtected(var0)) {
               return var2;
            }

            if (!isVisibleFrom$isVisibleInPrivate(var0, var1) && !isVisibleFrom$isSamePackage(var0, var1)) {
               KSClassDeclaration var6 = closestClassDeclaration(var1);
               boolean var3;
               if (var6 != null) {
                  KSClassDeclaration var5 = closestClassDeclaration(var0);
                  Intrinsics.checkNotNull(var5);
                  var3 = var5.asStarProjectedType().isAssignableFrom(var6.asStarProjectedType());
               } else {
                  var3 = false;
               }

               var2 = var4;
               if (!var3) {
                  return var2;
               }
            }
         }

         var2 = true;
      }

      return var2;
   }

   private static final boolean isVisibleFrom$isSamePackage(KSDeclaration var0, KSDeclaration var1) {
      return Intrinsics.areEqual(var0.getPackageName(), var1.getPackageName());
   }

   private static final boolean isVisibleFrom$isVisibleInPrivate(KSDeclaration var0, KSDeclaration var1) {
      boolean var2;
      if (isLocal(var1) && CollectionsKt.contains((Iterable)isVisibleFrom$parentDeclarationsForLocal(var1), var0.getParentDeclaration()) || Intrinsics.areEqual(var0.getParentDeclaration(), var1.getParentDeclaration()) || Intrinsics.areEqual(var0.getParentDeclaration(), var1) || var0.getParentDeclaration() == null && var1.getParentDeclaration() == null && Intrinsics.areEqual(var0.getContainingFile(), var1.getContainingFile())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static final List<KSDeclaration> isVisibleFrom$parentDeclarationsForLocal(KSDeclaration var0) {
      List var1 = (List)(new ArrayList());
      var0 = var0.getParentDeclaration();
      Intrinsics.checkNotNull(var0);

      while(isLocal(var0)) {
         var1.add(var0);
         var0 = var0.getParentDeclaration();
         Intrinsics.checkNotNull(var0);
      }

      var1.add(var0);
      return var1;
   }

   private static final <T extends Annotation> T toAnnotation(KSAnnotation var0, Class<T> var1) {
      ClassLoader var2 = var1.getClassLoader();
      InvocationHandler var3 = createInvocationHandler(var0, var1);
      Object var4 = Proxy.newProxyInstance(var2, new Class[]{var1}, var3);
      Objects.requireNonNull(var4, "null cannot be cast to non-null type T of com.google.devtools.ksp.UtilsKt.toAnnotation");
      return (Annotation)var4;
   }

   private static final Object[] toArray(List<?> var0, Method var1, Function1<Object, ? extends Object> var2) {
      Object var6 = Array.newInstance(var1.getReturnType().getComponentType(), var0.size());
      Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
      Object[] var5 = (Object[])var6;
      int var3 = 0;

      for(int var4 = var0.size(); var3 < var4; ++var3) {
         var6 = var0.get(var3);
         if (var6 != null) {
            var6 = var2.invoke(var6);
         } else {
            var6 = null;
         }

         var5[var3] = var6;
      }

      return var5;
   }

   public static final boolean validate(KSNode var0, Function2<? super KSNode, ? super KSNode, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "predicate");
      return (Boolean)var0.accept((KSVisitor)(new KSValidateVisitor(var1)), (Object)null);
   }

   // $FF: synthetic method
   public static boolean validate$default(KSNode var0, Function2 var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = (Function2)null.INSTANCE;
      }

      return validate(var0, var1);
   }
}
