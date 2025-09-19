package kotlin.reflect.full;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J \u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"},
   d2 = {"Lkotlin/reflect/full/Java8RepeatableContainerLoader;", "", "()V", "cache", "Lkotlin/reflect/full/Java8RepeatableContainerLoader$Cache;", "getCache", "()Lkotlin/reflect/full/Java8RepeatableContainerLoader$Cache;", "setCache", "(Lkotlin/reflect/full/Java8RepeatableContainerLoader$Cache;)V", "buildCache", "loadRepeatableContainer", "Ljava/lang/Class;", "", "klass", "Cache", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
final class Java8RepeatableContainerLoader {
   public static final Java8RepeatableContainerLoader INSTANCE = new Java8RepeatableContainerLoader();
   private static Cache cache;

   private Java8RepeatableContainerLoader() {
   }

   private final Cache buildCache() {
      Class var1;
      try {
         var1 = Class.forName("java.lang.annotation.Repeatable");
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>");
      } catch (ClassNotFoundException var2) {
         return new Cache((Class)null, (Method)null);
      }

      return new Cache(var1, var1.getMethod("value"));
   }

   public final Class<? extends Annotation> loadRepeatableContainer(Class<? extends Annotation> var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Cache var3 = cache;
      Cache var2 = var3;
      if (var3 == null) {
         label141: {
            synchronized(this){}

            Throwable var10000;
            label136: {
               Java8RepeatableContainerLoader var13;
               boolean var10001;
               try {
                  var13 = INSTANCE;
                  var2 = cache;
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label136;
               }

               if (var2 != null) {
                  break label141;
               }

               label124:
               try {
                  var2 = var13.buildCache();
                  cache = var2;
                  break label141;
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label124;
               }
            }

            Throwable var10 = var10000;
            throw var10;
         }
      }

      Class var15 = var2.getRepeatableClass();
      if (var15 == null) {
         return null;
      } else {
         Annotation var11 = var1.getAnnotation(var15);
         if (var11 == null) {
            return null;
         } else {
            Method var14 = var2.getValueMethod();
            if (var14 == null) {
               return null;
            } else {
               Object var12 = var14.invoke(var11);
               Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type java.lang.Class<out kotlin.Annotation>");
               return (Class)var12;
            }
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R\u001b\u0010\u0002\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"},
      d2 = {"Lkotlin/reflect/full/Java8RepeatableContainerLoader$Cache;", "", "repeatableClass", "Ljava/lang/Class;", "", "valueMethod", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/lang/reflect/Method;)V", "getRepeatableClass", "()Ljava/lang/Class;", "getValueMethod", "()Ljava/lang/reflect/Method;", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Cache {
      private final Class<? extends Annotation> repeatableClass;
      private final Method valueMethod;

      public Cache(Class<? extends Annotation> var1, Method var2) {
         this.repeatableClass = var1;
         this.valueMethod = var2;
      }

      public final Class<? extends Annotation> getRepeatableClass() {
         return this.repeatableClass;
      }

      public final Method getValueMethod() {
         return this.valueMethod;
      }
   }
}
