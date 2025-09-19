package kotlin.reflect.jvm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.KPackageImpl;
import kotlin.reflect.jvm.internal.KPropertyImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;

@Metadata(
   d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010%\u001a\u0004\u0018\u00010&*\u00020'H\u0002\"/\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00038F¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u001b\u0010\b\u001a\u0004\u0018\u00010\t*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u001b\u0010\r\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\"\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u0015\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"-\u0010\u001d\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0003\"\b\b\u0000\u0010\u0002*\u00020\u001e*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001b\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003*\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010!\"\u001b\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n*\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006("},
   d2 = {"javaConstructor", "Ljava/lang/reflect/Constructor;", "T", "Lkotlin/reflect/KFunction;", "getJavaConstructor$annotations", "(Lkotlin/reflect/KFunction;)V", "getJavaConstructor", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Constructor;", "javaField", "Ljava/lang/reflect/Field;", "Lkotlin/reflect/KProperty;", "getJavaField", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Field;", "javaGetter", "Ljava/lang/reflect/Method;", "getJavaGetter", "(Lkotlin/reflect/KProperty;)Ljava/lang/reflect/Method;", "javaMethod", "getJavaMethod", "(Lkotlin/reflect/KFunction;)Ljava/lang/reflect/Method;", "javaSetter", "Lkotlin/reflect/KMutableProperty;", "getJavaSetter", "(Lkotlin/reflect/KMutableProperty;)Ljava/lang/reflect/Method;", "javaType", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KType;", "getJavaType", "(Lkotlin/reflect/KType;)Ljava/lang/reflect/Type;", "kotlinFunction", "", "getKotlinFunction", "(Ljava/lang/reflect/Constructor;)Lkotlin/reflect/KFunction;", "(Ljava/lang/reflect/Method;)Lkotlin/reflect/KFunction;", "kotlinProperty", "getKotlinProperty", "(Ljava/lang/reflect/Field;)Lkotlin/reflect/KProperty;", "getKPackage", "Lkotlin/reflect/KDeclarationContainer;", "Ljava/lang/reflect/Member;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ReflectJvmMapping {
   public static final <T> Constructor<T> getJavaConstructor(KFunction<? extends T> var0) {
      Constructor var1;
      Member var4;
      label16: {
         Intrinsics.checkNotNullParameter(var0, "<this>");
         KCallableImpl var2 = UtilKt.asKCallableImpl(var0);
         var1 = null;
         if (var2 != null) {
            Caller var3 = var2.getCaller();
            if (var3 != null) {
               var4 = var3.getMember();
               break label16;
            }
         }

         var4 = null;
      }

      if (var4 instanceof Constructor) {
         var1 = (Constructor)var4;
      }

      return var1;
   }

   // $FF: synthetic method
   public static void getJavaConstructor$annotations(KFunction var0) {
   }

   public static final Field getJavaField(KProperty<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KPropertyImpl var1 = UtilKt.asKPropertyImpl(var0);
      Field var2;
      if (var1 != null) {
         var2 = var1.getJavaField();
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final Method getJavaGetter(KProperty<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return getJavaMethod((KFunction)var0.getGetter());
   }

   public static final Method getJavaMethod(KFunction<?> var0) {
      Method var1;
      Member var4;
      label16: {
         Intrinsics.checkNotNullParameter(var0, "<this>");
         KCallableImpl var2 = UtilKt.asKCallableImpl(var0);
         var1 = null;
         if (var2 != null) {
            Caller var3 = var2.getCaller();
            if (var3 != null) {
               var4 = var3.getMember();
               break label16;
            }
         }

         var4 = null;
      }

      if (var4 instanceof Method) {
         var1 = (Method)var4;
      }

      return var1;
   }

   public static final Method getJavaSetter(KMutableProperty<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return getJavaMethod((KFunction)var0.getSetter());
   }

   public static final Type getJavaType(KType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Type var2 = ((KTypeImpl)var0).getJavaType();
      Type var1 = var2;
      if (var2 == null) {
         var1 = TypesJVMKt.getJavaType(var0);
      }

      return var1;
   }

   private static final KDeclarationContainer getKPackage(Member var0) {
      Class var3;
      KotlinClassHeader.Kind var8;
      label28: {
         ReflectKotlinClass.Factory var2 = ReflectKotlinClass.Factory;
         var3 = var0.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var3, "declaringClass");
         ReflectKotlinClass var6 = var2.create(var3);
         var3 = null;
         if (var6 != null) {
            KotlinClassHeader var7 = var6.getClassHeader();
            if (var7 != null) {
               var8 = var7.getKind();
               break label28;
            }
         }

         var8 = null;
      }

      int var1;
      if (var8 == null) {
         var1 = -1;
      } else {
         var1 = ReflectJvmMapping.WhenMappings.$EnumSwitchMapping$0[var8.ordinal()];
      }

      KDeclarationContainer var5;
      if (var1 != 1 && var1 != 2 && var1 != 3) {
         var5 = var3;
      } else {
         Class var4 = var0.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var4, "declaringClass");
         var5 = (KDeclarationContainer)(new KPackageImpl(var4, (String)null, 2, (DefaultConstructorMarker)null));
      }

      return var5;
   }

   public static final <T> KFunction<T> getKotlinFunction(Constructor<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Class var1 = var0.getDeclaringClass();
      Intrinsics.checkNotNullExpressionValue(var1, "declaringClass");
      Iterator var2 = ((Iterable)JvmClassMappingKt.getKotlinClass(var1).getConstructors()).iterator();

      Object var3;
      while(true) {
         if (var2.hasNext()) {
            Object var4 = var2.next();
            if (!Intrinsics.areEqual(getJavaConstructor((KFunction)var4), var0)) {
               continue;
            }

            var3 = var4;
            break;
         }

         var3 = null;
         break;
      }

      return (KFunction)var3;
   }

   public static final KFunction<?> getKotlinFunction(Method var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2 = Modifier.isStatic(var0.getModifiers());
      Iterable var4 = null;
      Method var5 = null;
      Class var7;
      Object var9;
      if (var2) {
         KDeclarationContainer var3 = getKPackage((Member)var0);
         if (var3 != null) {
            var4 = (Iterable)var3.getMembers();
            Collection var14 = (Collection)(new ArrayList());
            Iterator var10 = var4.iterator();

            while(var10.hasNext()) {
               Object var13 = var10.next();
               if (var13 instanceof KFunction) {
                  var14.add(var13);
               }
            }

            var10 = ((Iterable)((List)var14)).iterator();

            do {
               var9 = var5;
               if (!var10.hasNext()) {
                  break;
               }

               var9 = var10.next();
            } while(!Intrinsics.areEqual(getJavaMethod((KFunction)var9), var0));

            return (KFunction)var9;
         }

         var7 = var0.getDeclaringClass();
         Intrinsics.checkNotNullExpressionValue(var7, "declaringClass");
         KClass var8 = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(var7));
         if (var8 != null) {
            Iterator var6 = ((Iterable)KClasses.getFunctions(var8)).iterator();

            boolean var1;
            do {
               if (!var6.hasNext()) {
                  var9 = null;
                  break;
               }

               var9 = var6.next();
               var5 = getJavaMethod((KFunction)var9);
               if (var5 != null && Intrinsics.areEqual(var5.getName(), var0.getName()) && Arrays.equals(var5.getParameterTypes(), var0.getParameterTypes()) && Intrinsics.areEqual(var5.getReturnType(), var0.getReturnType())) {
                  var1 = true;
               } else {
                  var1 = false;
               }
            } while(!var1);

            KFunction var11 = (KFunction)var9;
            if (var11 != null) {
               return var11;
            }
         }
      }

      var7 = var0.getDeclaringClass();
      Intrinsics.checkNotNullExpressionValue(var7, "declaringClass");
      Iterator var12 = ((Iterable)KClasses.getFunctions(JvmClassMappingKt.getKotlinClass(var7))).iterator();

      do {
         var9 = var4;
         if (!var12.hasNext()) {
            break;
         }

         var9 = var12.next();
      } while(!Intrinsics.areEqual(getJavaMethod((KFunction)var9), var0));

      return (KFunction)var9;
   }

   public static final KProperty<?> getKotlinProperty(Field var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1 = var0.isSynthetic();
      Iterable var4 = null;
      Iterator var3 = null;
      if (var1) {
         return null;
      } else {
         KDeclarationContainer var2 = getKPackage((Member)var0);
         Object var7;
         if (var2 != null) {
            var4 = (Iterable)var2.getMembers();
            Collection var8 = (Collection)(new ArrayList());
            Iterator var5 = var4.iterator();

            while(var5.hasNext()) {
               Object var9 = var5.next();
               if (var9 instanceof KProperty) {
                  var8.add(var9);
               }
            }

            Iterator var10 = ((Iterable)((List)var8)).iterator();

            do {
               var7 = var3;
               if (!var10.hasNext()) {
                  break;
               }

               var7 = var10.next();
            } while(!Intrinsics.areEqual(getJavaField((KProperty)var7), var0));

            return (KProperty)var7;
         } else {
            Class var6 = var0.getDeclaringClass();
            Intrinsics.checkNotNullExpressionValue(var6, "declaringClass");
            var3 = ((Iterable)KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass(var6))).iterator();

            do {
               var7 = var4;
               if (!var3.hasNext()) {
                  break;
               }

               var7 = var3.next();
            } while(!Intrinsics.areEqual(getJavaField((KProperty)((KProperty1)var7)), var0));

            return (KProperty)var7;
         }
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
         int[] var0 = new int[KotlinClassHeader.Kind.values().length];
         var0[KotlinClassHeader.Kind.FILE_FACADE.ordinal()] = 1;
         var0[KotlinClassHeader.Kind.MULTIFILE_CLASS.ordinal()] = 2;
         var0[KotlinClassHeader.Kind.MULTIFILE_CLASS_PART.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
