package kotlin.reflect.jvm.internal.calls;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;

@Metadata(
   d1 = {"\u00004\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aI\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\u0010\u000b\u001a$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002\u001a\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0002*\u0004\u0018\u00010\u00022\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0002¨\u0006\u0014²\u0006\u0014\u0010\u0015\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0002X\u008a\u0084\u0002²\u0006\u0014\u0010\u0016\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0002X\u008a\u0084\u0002"},
   d2 = {"createAnnotationInstance", "T", "", "annotationClass", "Ljava/lang/Class;", "values", "", "", "methods", "", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/Map;Ljava/util/List;)Ljava/lang/Object;", "throwIllegalArgumentType", "", "index", "", "name", "expectedJvmType", "transformKotlinToJvm", "expectedType", "kotlin-reflection", "hashCode", "toString"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class AnnotationConstructorCallerKt {
   // $FF: synthetic method
   public static final Void access$throwIllegalArgumentType(int var0, String var1, Class var2) {
      return throwIllegalArgumentType(var0, var1, var2);
   }

   // $FF: synthetic method
   public static final Object access$transformKotlinToJvm(Object var0, Class var1) {
      return transformKotlinToJvm(var0, var1);
   }

   public static final <T> T createAnnotationInstance(Class<T> var0, Map<String, ? extends Object> var1, List<Method> var2) {
      Intrinsics.checkNotNullParameter(var0, "annotationClass");
      Intrinsics.checkNotNullParameter(var1, "values");
      Intrinsics.checkNotNullParameter(var2, "methods");
      Lazy var4 = LazyKt.lazy((Function0)(new Function0<Integer>(var1) {
         final Map<String, Object> $values;

         {
            this.$values = var1;
         }

         public final Integer invoke() {
            Iterator var3 = ((Iterable)this.$values.entrySet()).iterator();

            int var1;
            int var2;
            String var4;
            for(var2 = 0; var3.hasNext(); var2 += var1 ^ var4.hashCode() * 127) {
               Map.Entry var5 = (Map.Entry)var3.next();
               var4 = (String)var5.getKey();
               Object var6 = var5.getValue();
               if (var6 instanceof boolean[]) {
                  var1 = Arrays.hashCode((boolean[])var6);
               } else if (var6 instanceof char[]) {
                  var1 = Arrays.hashCode((char[])var6);
               } else if (var6 instanceof byte[]) {
                  var1 = Arrays.hashCode((byte[])var6);
               } else if (var6 instanceof short[]) {
                  var1 = Arrays.hashCode((short[])var6);
               } else if (var6 instanceof int[]) {
                  var1 = Arrays.hashCode((int[])var6);
               } else if (var6 instanceof float[]) {
                  var1 = Arrays.hashCode((float[])var6);
               } else if (var6 instanceof long[]) {
                  var1 = Arrays.hashCode((long[])var6);
               } else if (var6 instanceof double[]) {
                  var1 = Arrays.hashCode((double[])var6);
               } else if (var6 instanceof Object[]) {
                  var1 = Arrays.hashCode((Object[])var6);
               } else {
                  var1 = var6.hashCode();
               }
            }

            return var2;
         }
      }));
      Lazy var5 = LazyKt.lazy((Function0)(new Function0<String>(var0, var1) {
         final Class<T> $annotationClass;
         final Map<String, Object> $values;

         {
            this.$annotationClass = var1;
            this.$values = var2;
         }

         public final String invoke() {
            Class var3 = this.$annotationClass;
            Map var2 = this.$values;
            StringBuilder var1 = new StringBuilder();
            var1.append('@');
            var1.append(var3.getCanonicalName());
            CollectionsKt.joinTo$default((Iterable)var2.entrySet(), (Appendable)var1, (CharSequence)", ", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null.INSTANCE, 48, (Object)null);
            String var4 = var1.toString();
            Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
            return var4;
         }
      }));
      ClassLoader var3 = var0.getClassLoader();
      InvocationHandler var7 = (InvocationHandler)(new InvocationHandler(var0, var1, var5, var4, var2) {
         final Class<T> $annotationClass;
         final Lazy<Integer> $hashCode$delegate;
         final List<Method> $methods;
         final Lazy<String> $toString$delegate;
         final Map<String, Object> $values;

         {
            this.$annotationClass = var1;
            this.$values = var2;
            this.$toString$delegate = var3;
            this.$hashCode$delegate = var4;
            this.$methods = var5;
         }

         public final Object invoke(Object var1, Method var2, Object[] var3) {
            String var6 = var2.getName();
            if (var6 != null) {
               int var4 = var6.hashCode();
               if (var4 != -1776922004) {
                  if (var4 != 147696667) {
                     if (var4 == 1444986633 && var6.equals("annotationType")) {
                        var1 = this.$annotationClass;
                        return var1;
                     }
                  } else if (var6.equals("hashCode")) {
                     var1 = AnnotationConstructorCallerKt.createAnnotationInstance$lambda-2(this.$hashCode$delegate);
                     return var1;
                  }
               } else if (var6.equals("toString")) {
                  var1 = AnnotationConstructorCallerKt.createAnnotationInstance$lambda-3(this.$toString$delegate);
                  return var1;
               }
            }

            if (Intrinsics.areEqual(var6, "equals")) {
               boolean var10 = true;
               if (var3 == null || var3.length != 1) {
                  var10 = false;
               }

               if (var10) {
                  Class var7 = this.$annotationClass;
                  List var9 = this.$methods;
                  Map var11 = this.$values;
                  Intrinsics.checkNotNullExpressionValue(var3, "args");
                  var1 = AnnotationConstructorCallerKt.createAnnotationInstance$equals(var7, var9, var11, ArraysKt.single(var3));
                  return var1;
               }
            }

            if (!this.$values.containsKey(var6)) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Method is not supported: ");
               var5.append(var2);
               var5.append(" (args: ");
               Object[] var8 = var3;
               if (var3 == null) {
                  var8 = new Object[0];
               }

               var5.append(ArraysKt.toList(var8));
               var5.append(')');
               throw new KotlinReflectionInternalError(var5.toString());
            } else {
               var1 = this.$values.get(var6);
               return var1;
            }
         }
      });
      Object var6 = Proxy.newProxyInstance(var3, new Class[]{var0}, var7);
      Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
      return var6;
   }

   // $FF: synthetic method
   public static Object createAnnotationInstance$default(Class var0, Map var1, List var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         Iterable var6 = (Iterable)var1.keySet();
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            var5.add(var0.getDeclaredMethod((String)var7.next()));
         }

         var2 = (List)var5;
      }

      return createAnnotationInstance(var0, var1, var2);
   }

   private static final <T> boolean createAnnotationInstance$equals(Class<T> var0, List<Method> var1, Map<String, ? extends Object> var2, Object var3) {
      boolean var5 = var3 instanceof Annotation;
      Object var9 = null;
      Annotation var8;
      if (var5) {
         var8 = (Annotation)var3;
      } else {
         var8 = null;
      }

      Class var7 = (Class)var9;
      if (var8 != null) {
         KClass var16 = JvmClassMappingKt.getAnnotationClass(var8);
         var7 = (Class)var9;
         if (var16 != null) {
            var7 = JvmClassMappingKt.getJavaClass(var16);
         }
      }

      var5 = Intrinsics.areEqual(var7, var0);
      boolean var6 = true;
      if (var5) {
         boolean var4;
         label78: {
            Iterable var10 = (Iterable)var1;
            if (!(var10 instanceof Collection) || !((Collection)var10).isEmpty()) {
               Iterator var11 = var10.iterator();

               while(var11.hasNext()) {
                  Method var12 = (Method)var11.next();
                  Object var14 = var2.get(var12.getName());
                  Object var13 = var12.invoke(var3);
                  if (var14 instanceof boolean[]) {
                     boolean[] var15 = (boolean[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.BooleanArray");
                     var5 = Arrays.equals(var15, (boolean[])var13);
                  } else if (var14 instanceof char[]) {
                     char[] var17 = (char[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.CharArray");
                     var5 = Arrays.equals(var17, (char[])var13);
                  } else if (var14 instanceof byte[]) {
                     byte[] var18 = (byte[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.ByteArray");
                     var5 = Arrays.equals(var18, (byte[])var13);
                  } else if (var14 instanceof short[]) {
                     short[] var19 = (short[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.ShortArray");
                     var5 = Arrays.equals(var19, (short[])var13);
                  } else if (var14 instanceof int[]) {
                     int[] var20 = (int[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.IntArray");
                     var5 = Arrays.equals(var20, (int[])var13);
                  } else if (var14 instanceof float[]) {
                     float[] var21 = (float[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.FloatArray");
                     var5 = Arrays.equals(var21, (float[])var13);
                  } else if (var14 instanceof long[]) {
                     long[] var22 = (long[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.LongArray");
                     var5 = Arrays.equals(var22, (long[])var13);
                  } else if (var14 instanceof double[]) {
                     double[] var23 = (double[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.DoubleArray");
                     var5 = Arrays.equals(var23, (double[])var13);
                  } else if (var14 instanceof Object[]) {
                     Object[] var24 = (Object[])var14;
                     Intrinsics.checkNotNull(var13, "null cannot be cast to non-null type kotlin.Array<*>");
                     var5 = Arrays.equals(var24, (Object[])var13);
                  } else {
                     var5 = Intrinsics.areEqual(var14, var13);
                  }

                  if (!var5) {
                     var4 = false;
                     break label78;
                  }
               }
            }

            var4 = true;
         }

         if (var4) {
            var5 = var6;
            return var5;
         }
      }

      var5 = false;
      return var5;
   }

   private static final int createAnnotationInstance$lambda_2/* $FF was: createAnnotationInstance$lambda-2*/(Lazy<Integer> var0) {
      return ((Number)var0.getValue()).intValue();
   }

   private static final String createAnnotationInstance$lambda_3/* $FF was: createAnnotationInstance$lambda-3*/(Lazy<String> var0) {
      return (String)var0.getValue();
   }

   private static final Void throwIllegalArgumentType(int var0, String var1, Class<?> var2) {
      KClass var4;
      if (Intrinsics.areEqual(var2, Class.class)) {
         var4 = Reflection.getOrCreateKotlinClass(KClass.class);
      } else if (var2.isArray() && Intrinsics.areEqual(var2.getComponentType(), Class.class)) {
         var4 = Reflection.getOrCreateKotlinClass(KClass[].class);
      } else {
         var4 = JvmClassMappingKt.getKotlinClass(var2);
      }

      StringBuilder var3;
      String var5;
      if (Intrinsics.areEqual(var4.getQualifiedName(), Reflection.getOrCreateKotlinClass(Object[].class).getQualifiedName())) {
         var3 = new StringBuilder();
         var3.append(var4.getQualifiedName());
         var3.append('<');
         var2 = JvmClassMappingKt.getJavaClass(var4).getComponentType();
         Intrinsics.checkNotNullExpressionValue(var2, "kotlinClass.java.componentType");
         var3.append(JvmClassMappingKt.getKotlinClass(var2).getQualifiedName());
         var3.append('>');
         var5 = var3.toString();
      } else {
         var5 = var4.getQualifiedName();
      }

      var3 = new StringBuilder();
      var3.append("Argument #");
      var3.append(var0);
      var3.append(' ');
      var3.append(var1);
      var3.append(" is not of the required type ");
      var3.append(var5);
      throw new IllegalArgumentException(var3.toString());
   }

   private static final Object transformKotlinToJvm(Object var0, Class<?> var1) {
      boolean var4 = var0 instanceof Class;
      Object var6 = null;
      if (var4) {
         return null;
      } else {
         Object var5;
         if (var0 instanceof KClass) {
            var5 = JvmClassMappingKt.getJavaClass((KClass)var0);
         } else {
            var5 = var0;
            if (var0 instanceof Object[]) {
               var5 = (Object[])var0;
               if (var5 instanceof Class[]) {
                  return null;
               }

               if (var5 instanceof KClass[]) {
                  Intrinsics.checkNotNull(var0, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                  KClass[] var8 = (KClass[])var0;
                  Collection var7 = (Collection)(new ArrayList(var8.length));
                  int var3 = var8.length;

                  for(int var2 = 0; var2 < var3; ++var2) {
                     var7.add(JvmClassMappingKt.getJavaClass(var8[var2]));
                  }

                  var5 = ((Collection)((List)var7)).toArray(new Class[0]);
                  Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               }
            }
         }

         var0 = var6;
         if (var1.isInstance(var5)) {
            var0 = var5;
         }

         return var0;
      }
   }
}
