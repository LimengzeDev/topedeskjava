package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

final class Java8ParameterNamesLoader {
   public static final Java8ParameterNamesLoader INSTANCE = new Java8ParameterNamesLoader();
   private static Cache cache;

   private Java8ParameterNamesLoader() {
   }

   public final Cache buildCache(Member var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      Class var2 = var1.getClass();

      Method var4;
      try {
         var4 = var2.getMethod("getParameters");
      } catch (NoSuchMethodException var3) {
         return new Cache((Method)null, (Method)null);
      }

      return new Cache(var4, ReflectClassUtilKt.getSafeClassLoader(var2).loadClass("java.lang.reflect.Parameter").getMethod("getName"));
   }

   public final List<String> loadParameterNames(Member var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      Cache var5 = cache;
      Cache var4 = var5;
      if (var5 == null) {
         label156: {
            synchronized(this){}

            Throwable var10000;
            label151: {
               Java8ParameterNamesLoader var16;
               boolean var10001;
               try {
                  var16 = INSTANCE;
                  var4 = cache;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label151;
               }

               if (var4 != null) {
                  break label156;
               }

               label139:
               try {
                  var4 = var16.buildCache(var1);
                  cache = var4;
                  break label156;
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label139;
               }
            }

            Throwable var13 = var10000;
            throw var13;
         }
      }

      Method var18 = var4.getGetParameters();
      if (var18 == null) {
         return null;
      } else {
         Method var17 = var4.getGetName();
         if (var17 == null) {
            return null;
         } else {
            Object var14 = var18.invoke(var1);
            Intrinsics.checkNotNull(var14, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] var15 = (Object[])var14;
            Collection var6 = (Collection)(new ArrayList(var15.length));
            int var3 = var15.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               Object var19 = var17.invoke(var15[var2]);
               Intrinsics.checkNotNull(var19, "null cannot be cast to non-null type kotlin.String");
               var6.add((String)var19);
            }

            return (List)var6;
         }
      }
   }

   public static final class Cache {
      private final Method getName;
      private final Method getParameters;

      public Cache(Method var1, Method var2) {
         this.getParameters = var1;
         this.getName = var2;
      }

      public final Method getGetName() {
         return this.getName;
      }

      public final Method getGetParameters() {
         return this.getParameters;
      }
   }
}
