package kotlin.reflect.jvm;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.Caller;

@Metadata(
   d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\",\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0002\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
   d2 = {"value", "", "isAccessible", "Lkotlin/reflect/KCallable;", "(Lkotlin/reflect/KCallable;)Z", "setAccessible", "(Lkotlin/reflect/KCallable;Z)V", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KCallablesJvm {
   public static final boolean isAccessible(KCallable<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1 = var0 instanceof KMutableProperty;
      boolean var3 = false;
      boolean var2;
      Field var4;
      Method var6;
      Method var12;
      if (var1) {
         KProperty var5 = (KProperty)var0;
         var4 = ReflectJvmMapping.getJavaField(var5);
         if (var4 != null) {
            var2 = var4.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         var12 = ReflectJvmMapping.getJavaGetter(var5);
         if (var12 != null) {
            var2 = var12.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         var6 = ReflectJvmMapping.getJavaSetter((KMutableProperty)var0);
         if (var6 != null) {
            var2 = var6.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }
      } else if (var0 instanceof KProperty) {
         KProperty var13 = (KProperty)var0;
         Field var7 = ReflectJvmMapping.getJavaField(var13);
         if (var7 != null) {
            var2 = var7.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         var6 = ReflectJvmMapping.getJavaGetter(var13);
         if (var6 != null) {
            var2 = var6.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }
      } else if (var0 instanceof KProperty.Getter) {
         var4 = ReflectJvmMapping.getJavaField(((KProperty.Getter)var0).getProperty());
         if (var4 != null) {
            var2 = var4.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         var6 = ReflectJvmMapping.getJavaMethod((KFunction)var0);
         if (var6 != null) {
            var2 = var6.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }
      } else if (var0 instanceof KMutableProperty.Setter) {
         var4 = ReflectJvmMapping.getJavaField(((KMutableProperty.Setter)var0).getProperty());
         if (var4 != null) {
            var2 = var4.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         var6 = ReflectJvmMapping.getJavaMethod((KFunction)var0);
         if (var6 != null) {
            var2 = var6.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }
      } else {
         if (!(var0 instanceof KFunction)) {
            StringBuilder var16 = new StringBuilder();
            var16.append("Unknown callable: ");
            var16.append(var0);
            var16.append(" (");
            var16.append(var0.getClass());
            var16.append(')');
            throw new UnsupportedOperationException(var16.toString());
         }

         KFunction var14 = (KFunction)var0;
         var12 = ReflectJvmMapping.getJavaMethod(var14);
         if (var12 != null) {
            var2 = var12.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         Member var10;
         AccessibleObject var15;
         label121: {
            KCallableImpl var8 = UtilKt.asKCallableImpl(var0);
            var15 = null;
            if (var8 != null) {
               Caller var9 = var8.getDefaultCaller();
               if (var9 != null) {
                  var10 = var9.getMember();
                  break label121;
               }
            }

            var10 = null;
         }

         if (var10 instanceof AccessibleObject) {
            var15 = (AccessibleObject)var10;
         }

         if (var15 != null) {
            var2 = var15.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }

         Constructor var11 = ReflectJvmMapping.getJavaConstructor(var14);
         if (var11 != null) {
            var2 = var11.isAccessible();
         } else {
            var2 = true;
         }

         var1 = var3;
         if (!var2) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   public static final void setAccessible(KCallable<?> var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Field var2;
      Method var4;
      Method var7;
      if (var0 instanceof KMutableProperty) {
         KProperty var3 = (KProperty)var0;
         var2 = ReflectJvmMapping.getJavaField(var3);
         if (var2 != null) {
            var2.setAccessible(var1);
         }

         var7 = ReflectJvmMapping.getJavaGetter(var3);
         if (var7 != null) {
            var7.setAccessible(var1);
         }

         var4 = ReflectJvmMapping.getJavaSetter((KMutableProperty)var0);
         if (var4 != null) {
            var4.setAccessible(var1);
         }
      } else if (var0 instanceof KProperty) {
         KProperty var5 = (KProperty)var0;
         var2 = ReflectJvmMapping.getJavaField(var5);
         if (var2 != null) {
            var2.setAccessible(var1);
         }

         var4 = ReflectJvmMapping.getJavaGetter(var5);
         if (var4 != null) {
            var4.setAccessible(var1);
         }
      } else if (var0 instanceof KProperty.Getter) {
         var2 = ReflectJvmMapping.getJavaField(((KProperty.Getter)var0).getProperty());
         if (var2 != null) {
            var2.setAccessible(var1);
         }

         var4 = ReflectJvmMapping.getJavaMethod((KFunction)var0);
         if (var4 != null) {
            var4.setAccessible(var1);
         }
      } else if (var0 instanceof KMutableProperty.Setter) {
         var2 = ReflectJvmMapping.getJavaField(((KMutableProperty.Setter)var0).getProperty());
         if (var2 != null) {
            var2.setAccessible(var1);
         }

         var4 = ReflectJvmMapping.getJavaMethod((KFunction)var0);
         if (var4 != null) {
            var4.setAccessible(var1);
         }
      } else {
         if (!(var0 instanceof KFunction)) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Unknown callable: ");
            var13.append(var0);
            var13.append(" (");
            var13.append(var0.getClass());
            var13.append(')');
            throw new UnsupportedOperationException(var13.toString());
         }

         KFunction var10 = (KFunction)var0;
         var7 = ReflectJvmMapping.getJavaMethod(var10);
         if (var7 != null) {
            var7.setAccessible(var1);
         }

         Member var9;
         AccessibleObject var12;
         label76: {
            KCallableImpl var6 = UtilKt.asKCallableImpl(var0);
            var12 = null;
            if (var6 != null) {
               Caller var8 = var6.getDefaultCaller();
               if (var8 != null) {
                  var9 = var8.getMember();
                  break label76;
               }
            }

            var9 = null;
         }

         if (var9 instanceof AccessibleObject) {
            var12 = (AccessibleObject)var9;
         }

         if (var12 != null) {
            var12.setAccessible(true);
         }

         Constructor var11 = ReflectJvmMapping.getJavaConstructor(var10);
         if (var11 != null) {
            var11.setAccessible(var1);
         }
      }

   }
}
