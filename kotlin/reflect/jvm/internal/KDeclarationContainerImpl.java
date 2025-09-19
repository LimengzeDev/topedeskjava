package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\n\b \u0018\u0000 <2\u00020\u0001:\u0003<=>B\u0005¢\u0006\u0002\u0010\u0002J*\u0010\f\u001a\u00020\r2\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0014\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0011J\u0014\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0013J\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0011J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\u0006\u0010\u0019\u001a\u00020\"H&J\u0012\u0010#\u001a\u0004\u0018\u00010 2\u0006\u0010$\u001a\u00020%H&J\"\u0010&\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030'0\u00042\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0004J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\u00042\u0006\u0010\u0019\u001a\u00020\"H&J\u001a\u0010-\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0.2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010/\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J$\u00100\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u00101\u001a\u00020%2\u0006\u00102\u001a\u00020%H\u0002JE\u00103\u001a\u0004\u0018\u00010\u0018*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t052\n\u00106\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u00107\u001a\u00020\u0013H\u0002¢\u0006\u0002\u00108J(\u00109\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0015*\u0006\u0012\u0002\b\u00030\t2\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0.H\u0002J=\u0010:\u001a\u0004\u0018\u00010\u0018*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0010\u00104\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t052\n\u00106\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0002\u0010;R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006?"},
   d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "()V", "constructorDescriptors", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "getConstructorDescriptors", "()Ljava/util/Collection;", "methodOwner", "Ljava/lang/Class;", "getMethodOwner", "()Ljava/lang/Class;", "addParametersAndMasks", "", "result", "", "desc", "", "isConstructor", "", "findConstructorBySignature", "Ljava/lang/reflect/Constructor;", "findDefaultConstructor", "findDefaultMethod", "Ljava/lang/reflect/Method;", "name", "isMember", "findFunctionDescriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "signature", "findMethodBySignature", "findPropertyDescriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "getFunctions", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "getLocalProperty", "index", "", "getMembers", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "scope", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "belonginess", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "getProperties", "loadParameterTypes", "", "loadReturnType", "parseType", "begin", "end", "lookupMethod", "parameterTypes", "", "returnType", "isStaticDefault", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "tryGetConstructor", "tryGetMethod", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "Companion", "Data", "MemberBelonginess", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Class<?> DEFAULT_CONSTRUCTOR_MARKER = Class.forName("kotlin.jvm.internal.DefaultConstructorMarker");
   private static final Regex LOCAL_PROPERTY_SIGNATURE = new Regex("<v#(\\d+)>");

   private final void addParametersAndMasks(List<Class<?>> var1, String var2, boolean var3) {
      List var6 = this.loadParameterTypes(var2);
      var1.addAll((Collection)var6);
      int var5 = (var6.size() + 32 - 1) / 32;

      Class var7;
      for(int var4 = 0; var4 < var5; ++var4) {
         var7 = Integer.TYPE;
         Intrinsics.checkNotNullExpressionValue(var7, "TYPE");
         var1.add(var7);
      }

      if (var3) {
         var7 = DEFAULT_CONSTRUCTOR_MARKER;
         var1.remove(var7);
         Intrinsics.checkNotNullExpressionValue(var7, "DEFAULT_CONSTRUCTOR_MARKER");
         var1.add(var7);
      } else {
         var1.add(Object.class);
      }

   }

   private final List<Class<?>> loadParameterTypes(String var1) {
      ArrayList var5 = new ArrayList();

      int var4;
      for(int var3 = 1; var1.charAt(var3) != ')'; var3 = var4) {
         for(var4 = var3; var1.charAt(var4) == '['; ++var4) {
         }

         char var2 = var1.charAt(var4);
         if (StringsKt.contains$default((CharSequence)"VZCBSIFJD", var2, false, 2, (Object)null)) {
            ++var4;
         } else {
            if (var2 != 'L') {
               StringBuilder var6 = new StringBuilder();
               var6.append("Unknown type prefix in the method signature: ");
               var6.append(var1);
               throw new KotlinReflectionInternalError(var6.toString());
            }

            var4 = StringsKt.indexOf$default((CharSequence)var1, ';', var3, false, 4, (Object)null) + 1;
         }

         var5.add(this.parseType(var1, var3, var4));
      }

      return (List)var5;
   }

   private final Class<?> loadReturnType(String var1) {
      return this.parseType(var1, StringsKt.indexOf$default((CharSequence)var1, ')', 0, false, 6, (Object)null) + 1, var1.length());
   }

   private final Method lookupMethod(Class<?> var1, String var2, Class<?>[] var3, Class<?> var4, boolean var5) {
      if (var5) {
         var3[0] = var1;
      }

      Method var8 = this.tryGetMethod(var1, var2, var3, var4);
      if (var8 != null) {
         return var8;
      } else {
         Class var12 = var1.getSuperclass();
         if (var12 != null) {
            var8 = this.lookupMethod(var12, var2, var3, var4, var5);
            if (var8 != null) {
               return var8;
            }
         }

         Class[] var11 = var1.getInterfaces();
         Intrinsics.checkNotNullExpressionValue(var11, "interfaces");
         int var7 = var11.length;

         for(int var6 = 0; var6 < var7; ++var6) {
            var12 = var11[var6];
            Intrinsics.checkNotNullExpressionValue(var12, "superInterface");
            Method var9 = this.lookupMethod(var12, var2, var3, var4, var5);
            if (var9 != null) {
               return var9;
            }

            if (var5) {
               ClassLoader var10 = ReflectClassUtilKt.getSafeClassLoader(var12);
               StringBuilder var13 = new StringBuilder();
               var13.append(var12.getName());
               var13.append("$DefaultImpls");
               Class var14 = ReflectJavaClassFinderKt.tryLoadClass(var10, var13.toString());
               if (var14 != null) {
                  var3[0] = var12;
                  var8 = this.tryGetMethod(var14, var2, var3, var4);
                  if (var8 != null) {
                     return var8;
                  }
               }
            }
         }

         return null;
      }
   }

   private final Class<?> parseType(String var1, int var2, int var3) {
      char var4 = var1.charAt(var2);
      Class var6;
      if (var4 == 'L') {
         ClassLoader var5 = ReflectClassUtilKt.getSafeClassLoader(this.getJClass());
         var1 = var1.substring(var2 + 1, var3 - 1);
         Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         var6 = var5.loadClass(StringsKt.replace$default(var1, '/', '.', false, 4, (Object)null));
         Intrinsics.checkNotNullExpressionValue(var6, "jClass.safeClassLoader.l…d - 1).replace('/', '.'))");
      } else if (var4 == '[') {
         var6 = UtilKt.createArrayType(this.parseType(var1, var2 + 1, var3));
      } else if (var4 == 'V') {
         var6 = Void.TYPE;
         Intrinsics.checkNotNullExpressionValue(var6, "TYPE");
      } else if (var4 == 'Z') {
         var6 = Boolean.TYPE;
      } else if (var4 == 'C') {
         var6 = Character.TYPE;
      } else if (var4 == 'B') {
         var6 = Byte.TYPE;
      } else if (var4 == 'S') {
         var6 = Short.TYPE;
      } else if (var4 == 'I') {
         var6 = Integer.TYPE;
      } else if (var4 == 'F') {
         var6 = Float.TYPE;
      } else if (var4 == 'J') {
         var6 = Long.TYPE;
      } else {
         if (var4 != 'D') {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unknown type prefix in the method signature: ");
            var7.append(var1);
            throw new KotlinReflectionInternalError(var7.toString());
         }

         var6 = Double.TYPE;
      }

      return var6;
   }

   private final Constructor<?> tryGetConstructor(Class<?> var1, List<? extends Class<?>> var2) {
      Constructor var4;
      try {
         Object[] var6 = ((Collection)var2).toArray(new Class[0]);
         Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         Class[] var7 = (Class[])var6;
         var4 = var1.getDeclaredConstructor((Class[])Arrays.copyOf(var7, var7.length));
      } catch (NoSuchMethodException var3) {
         var4 = null;
         Constructor var5 = (Constructor)null;
      }

      return var4;
   }

   private final Method tryGetMethod(Class<?> var1, String var2, Class<?>[] var3, Class<?> var4) {
      Object var8 = null;

      Method var9;
      Method var17;
      label80: {
         label70: {
            boolean var10001;
            try {
               var9 = var1.getDeclaredMethod(var2, (Class[])Arrays.copyOf(var3, var3.length));
               if (Intrinsics.areEqual(var9.getReturnType(), var4)) {
                  break label80;
               }
            } catch (NoSuchMethodException var14) {
               var10001 = false;
               break label70;
            }

            int var7;
            Object[] var10;
            try {
               Method[] var15 = var1.getDeclaredMethods();
               Intrinsics.checkNotNullExpressionValue(var15, "declaredMethods");
               var10 = (Object[])var15;
               var7 = var10.length;
            } catch (NoSuchMethodException var13) {
               var10001 = false;
               break label70;
            }

            int var5 = 0;

            Object var16;
            while(true) {
               if (var5 >= var7) {
                  var16 = null;
                  break;
               }

               var16 = var10[var5];

               boolean var6;
               label49: {
                  label48: {
                     try {
                        var9 = (Method)var16;
                        if (Intrinsics.areEqual(var9.getName(), var2) && Intrinsics.areEqual(var9.getReturnType(), var4) && Arrays.equals(var9.getParameterTypes(), var3)) {
                           break label48;
                        }
                     } catch (NoSuchMethodException var12) {
                        var10001 = false;
                        break label70;
                     }

                     var6 = false;
                     break label49;
                  }

                  var6 = true;
               }

               if (var6) {
                  break;
               }

               ++var5;
            }

            try {
               var17 = (Method)var16;
               return var17;
            } catch (NoSuchMethodException var11) {
               var10001 = false;
            }
         }

         var17 = (Method)null;
         var17 = (Method)var8;
         return var17;
      }

      var17 = var9;
      return var17;
   }

   public final Constructor<?> findConstructorBySignature(String var1) {
      Intrinsics.checkNotNullParameter(var1, "desc");
      return this.tryGetConstructor(this.getJClass(), this.loadParameterTypes(var1));
   }

   public final Constructor<?> findDefaultConstructor(String var1) {
      Intrinsics.checkNotNullParameter(var1, "desc");
      Class var3 = this.getJClass();
      List var2 = (List)(new ArrayList());
      this.addParametersAndMasks(var2, var1, true);
      Unit var4 = Unit.INSTANCE;
      return this.tryGetConstructor(var3, var2);
   }

   public final Method findDefaultMethod(String var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "desc");
      if (Intrinsics.areEqual(var1, "<init>")) {
         return null;
      } else {
         ArrayList var5 = new ArrayList();
         if (var3) {
            var5.add(this.getJClass());
         }

         this.addParametersAndMasks((List)var5, var2, false);
         Class var4 = this.getMethodOwner();
         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append("$default");
         var1 = var6.toString();
         Object[] var7 = ((Collection)var5).toArray(new Class[0]);
         Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return this.lookupMethod(var4, var1, (Class[])var7, this.loadReturnType(var2), var3);
      }
   }

   public final FunctionDescriptor findFunctionDescriptor(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "signature");
      Collection var5;
      if (Intrinsics.areEqual(var1, "<init>")) {
         var5 = (Collection)CollectionsKt.toList((Iterable)this.getConstructorDescriptors());
      } else {
         Name var11 = Name.identifier(var1);
         Intrinsics.checkNotNullExpressionValue(var11, "identifier(name)");
         var5 = this.getFunctions(var11);
      }

      Iterable var12 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList());
      Iterator var9 = var12.iterator();

      while(var9.hasNext()) {
         Object var8 = var9.next();
         FunctionDescriptor var7 = (FunctionDescriptor)var8;
         if (Intrinsics.areEqual(RuntimeTypeMapper.INSTANCE.mapSignature(var7).asString(), var2)) {
            var6.add(var8);
         }
      }

      List var13 = (List)var6;
      int var4 = var13.size();
      boolean var3 = true;
      if (var4 != 1) {
         String var14 = CollectionsKt.joinToString$default(var12, (CharSequence)"\n", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null);
         StringBuilder var15 = new StringBuilder();
         var15.append("Function '");
         var15.append(var1);
         var15.append("' (JVM signature: ");
         var15.append(var2);
         var15.append(") not resolved in ");
         var15.append(this);
         var15.append(':');
         if (((CharSequence)var14).length() != 0) {
            var3 = false;
         }

         if (var3) {
            var1 = " no members found";
         } else {
            StringBuilder var10 = new StringBuilder();
            var10.append('\n');
            var10.append(var14);
            var1 = var10.toString();
         }

         var15.append(var1);
         throw new KotlinReflectionInternalError(var15.toString());
      } else {
         return (FunctionDescriptor)CollectionsKt.single(var13);
      }
   }

   public final Method findMethodBySignature(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "desc");
      if (Intrinsics.areEqual(var1, "<init>")) {
         return null;
      } else {
         Object[] var3 = ((Collection)this.loadParameterTypes(var2)).toArray(new Class[0]);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         Class[] var7 = (Class[])var3;
         Class var4 = this.loadReturnType(var2);
         Method var6 = this.lookupMethod(this.getMethodOwner(), var1, var7, var4, false);
         if (var6 != null) {
            return var6;
         } else {
            if (this.getMethodOwner().isInterface()) {
               Method var5 = this.lookupMethod(Object.class, var1, var7, var4, false);
               if (var5 != null) {
                  return var5;
               }
            }

            return null;
         }
      }
   }

   public final PropertyDescriptor findPropertyDescriptor(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "signature");
      MatchResult var4 = LOCAL_PROPERTY_SIGNATURE.matchEntire((CharSequence)var2);
      boolean var3 = true;
      if (var4 != null) {
         var1 = (String)var4.getDestructured().getMatch().getGroupValues().get(1);
         PropertyDescriptor var11 = this.getLocalProperty(Integer.parseInt(var1));
         if (var11 != null) {
            return var11;
         } else {
            StringBuilder var12 = new StringBuilder();
            var12.append("Local property #");
            var12.append(var1);
            var12.append(" not found in ");
            var12.append(this.getJClass());
            throw new KotlinReflectionInternalError(var12.toString());
         }
      } else {
         Name var13 = Name.identifier(var1);
         Intrinsics.checkNotNullExpressionValue(var13, "identifier(name)");
         Iterable var5 = (Iterable)this.getProperties(var13);
         Collection var14 = (Collection)(new ArrayList());
         Iterator var7 = var5.iterator();

         Object var16;
         while(var7.hasNext()) {
            var16 = var7.next();
            PropertyDescriptor var6 = (PropertyDescriptor)var16;
            if (Intrinsics.areEqual(RuntimeTypeMapper.INSTANCE.mapPropertySignature(var6).asString(), var2)) {
               var14.add(var16);
            }
         }

         List var15 = (List)var14;
         StringBuilder var17;
         if (!var15.isEmpty()) {
            if (var15.size() != 1) {
               Iterable var18 = (Iterable)var15;
               Map var21 = (Map)(new LinkedHashMap());

               Object var19;
               Object var22;
               for(Iterator var9 = var18.iterator(); var9.hasNext(); ((List)var19).add(var22)) {
                  var22 = var9.next();
                  DescriptorVisibility var8 = ((PropertyDescriptor)var22).getVisibility();
                  var16 = var21.get(var8);
                  var19 = var16;
                  if (var16 == null) {
                     var19 = (List)(new ArrayList());
                     var21.put(var8, var19);
                  }
               }

               var14 = MapsKt.toSortedMap(var21, (Comparator)null.INSTANCE).values();
               Intrinsics.checkNotNullExpressionValue(var14, "properties\n             …\n                }.values");
               var15 = (List)CollectionsKt.last((Iterable)var14);
               if (var15.size() == 1) {
                  Intrinsics.checkNotNullExpressionValue(var15, "mostVisibleProperties");
                  return (PropertyDescriptor)CollectionsKt.first(var15);
               } else {
                  var13 = Name.identifier(var1);
                  Intrinsics.checkNotNullExpressionValue(var13, "identifier(name)");
                  String var20 = CollectionsKt.joinToString$default((Iterable)this.getProperties(var13), (CharSequence)"\n", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null);
                  var17 = new StringBuilder();
                  var17.append("Property '");
                  var17.append(var1);
                  var17.append("' (JVM signature: ");
                  var17.append(var2);
                  var17.append(") not resolved in ");
                  var17.append(this);
                  var17.append(':');
                  if (((CharSequence)var20).length() != 0) {
                     var3 = false;
                  }

                  if (var3) {
                     var1 = " no members found";
                  } else {
                     StringBuilder var10 = new StringBuilder();
                     var10.append('\n');
                     var10.append(var20);
                     var1 = var10.toString();
                  }

                  var17.append(var1);
                  throw new KotlinReflectionInternalError(var17.toString());
               }
            } else {
               return (PropertyDescriptor)CollectionsKt.single(var15);
            }
         } else {
            var17 = new StringBuilder();
            var17.append("Property '");
            var17.append(var1);
            var17.append("' (JVM signature: ");
            var17.append(var2);
            var17.append(") not resolved in ");
            var17.append(this);
            throw new KotlinReflectionInternalError(var17.toString());
         }
      }
   }

   public abstract Collection<ConstructorDescriptor> getConstructorDescriptors();

   public abstract Collection<FunctionDescriptor> getFunctions(Name var1);

   public abstract PropertyDescriptor getLocalProperty(int var1);

   protected final Collection<KCallableImpl<?>> getMembers(MemberScope var1, MemberBelonginess var2) {
      Intrinsics.checkNotNullParameter(var1, "scope");
      Intrinsics.checkNotNullParameter(var2, "belonginess");
      CreateKCallableVisitor var3 = new CreateKCallableVisitor(this) {
         public KCallableImpl<?> visitConstructorDescriptor(ConstructorDescriptor var1, Unit var2) {
            Intrinsics.checkNotNullParameter(var1, "descriptor");
            Intrinsics.checkNotNullParameter(var2, "data");
            StringBuilder var3 = new StringBuilder();
            var3.append("No constructors should appear here: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }
      };
      Iterable var7 = (Iterable)ResolutionScope.DefaultImpls.getContributedDescriptors$default((ResolutionScope)var1, (DescriptorKindFilter)null, (Function1)null, 3, (Object)null);
      Collection var4 = (Collection)(new ArrayList());
      Iterator var5 = var7.iterator();

      while(var5.hasNext()) {
         KCallableImpl var9;
         label20: {
            DeclarationDescriptor var8 = (DeclarationDescriptor)var5.next();
            if (var8 instanceof CallableMemberDescriptor) {
               CallableMemberDescriptor var6 = (CallableMemberDescriptor)var8;
               if (!Intrinsics.areEqual(var6.getVisibility(), DescriptorVisibilities.INVISIBLE_FAKE) && var2.accept(var6)) {
                  var9 = (KCallableImpl)var8.accept((DeclarationDescriptorVisitor)var3, Unit.INSTANCE);
                  break label20;
               }
            }

            var9 = null;
         }

         if (var9 != null) {
            var4.add(var9);
         }
      }

      return (Collection)CollectionsKt.toList((Iterable)((List)var4));
   }

   protected Class<?> getMethodOwner() {
      Class var2 = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass());
      Class var1 = var2;
      if (var2 == null) {
         var1 = this.getJClass();
      }

      return var1;
   }

   public abstract Collection<PropertyDescriptor> getProperties(Name var1);

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u0012\u0012\u0002\b\u0003 \u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"},
      d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "()V", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "LOCAL_PROPERTY_SIGNATURE", "Lkotlin/text/Regex;", "getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection", "()Lkotlin/text/Regex;", "kotlin-reflection"},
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

      public final Regex getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection() {
         return KDeclarationContainerImpl.LOCAL_PROPERTY_SIGNATURE;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b¦\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData$delegate", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public abstract class Data {
      static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;")))};
      private final ReflectProperties.LazySoftVal moduleData$delegate;
      final KDeclarationContainerImpl this$0;

      public Data(KDeclarationContainerImpl var1) {
         this.this$0 = var1;
         this.moduleData$delegate = ReflectProperties.lazySoft((Function0)(new Function0<RuntimeModuleData>(var1) {
            final KDeclarationContainerImpl this$0;

            {
               this.this$0 = var1;
            }

            public final RuntimeModuleData invoke() {
               return ModuleByClassLoaderKt.getOrCreateModule(this.this$0.getJClass());
            }
         }));
      }

      public final RuntimeModuleData getModuleData() {
         Object var1 = this.moduleData$delegate.getValue(this, $$delegatedProperties[0]);
         Intrinsics.checkNotNullExpressionValue(var1, "<get-moduleData>(...)");
         return (RuntimeModuleData)var1;
      }
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0084\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"},
      d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "(Ljava/lang/String;I)V", "accept", "", "member", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "DECLARED", "INHERITED", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   protected static enum MemberBelonginess {
      private static final MemberBelonginess[] $VALUES = $values();
      DECLARED,
      INHERITED;

      // $FF: synthetic method
      private static final MemberBelonginess[] $values() {
         return new MemberBelonginess[]{DECLARED, INHERITED};
      }

      public final boolean accept(CallableMemberDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "member");
         boolean var4 = var1.getKind().isReal();
         MemberBelonginess var5 = DECLARED;
         boolean var3 = true;
         boolean var2;
         if (this == var5) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var4 == var2) {
            var2 = var3;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
