package org.mockito.internal.creation.bytebuddy;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

class StackWalkerChecker implements Predicate<Class<?>> {
   private final Method stackWalkerGetInstance;
   private final Enum<?> stackWalkerOptionRetainClassReference;
   private final Method stackWalkerStackFrameGetDeclaringClass;
   private final Method stackWalkerWalk;

   StackWalkerChecker() throws Exception {
      Class var2 = Class.forName("java.lang.StackWalker");
      Class var1 = Class.forName("java.lang.StackWalker$Option");
      this.stackWalkerGetInstance = var2.getMethod("getInstance", var1);
      this.stackWalkerWalk = var2.getMethod("walk", Function.class);
      this.stackWalkerStackFrameGetDeclaringClass = Class.forName("java.lang.StackWalker$StackFrame").getMethod("getDeclaringClass");
      this.stackWalkerOptionRetainClassReference = Enum.valueOf(var1, "RETAIN_CLASS_REFERENCE");
   }

   static Predicate<Class<?>> orFallback() {
      try {
         StackWalkerChecker var0 = new StackWalkerChecker();
         return var0;
      } catch (Exception var1) {
         return new StackTraceChecker();
      }
   }

   // $FF: synthetic method
   public Object lambda$test$0$org_mockito_internal_creation_bytebuddy_StackWalkerChecker/* $FF was: lambda$test$0$org-mockito-internal-creation-bytebuddy-StackWalkerChecker*/(Class var1, Object var2) {
      Iterator var3 = ((Stream)var2).iterator();

      while(var3.hasNext()) {
         boolean var10001;
         try {
            var2 = var3.next();
            if (((Class)this.stackWalkerStackFrameGetDeclaringClass.invoke(var2)).getName().startsWith("org.mockito.internal.")) {
               continue;
            }
         } catch (Exception var6) {
            var10001 = false;
            return false;
         }

         Class var7;
         try {
            if (!var3.hasNext()) {
               break;
            }

            var2 = var3.next();
            var7 = (Class)this.stackWalkerStackFrameGetDeclaringClass.invoke(var2);
         } catch (Exception var5) {
            var10001 = false;
            return false;
         }

         if (var1 == var7) {
            break;
         }

         try {
            if (var1.isAssignableFrom(var7)) {
               return true;
            }
            break;
         } catch (Exception var4) {
            var10001 = false;
            return false;
         }
      }

      return false;
   }

   public boolean test(Class<?> var1) {
      try {
         Object var3 = this.stackWalkerGetInstance.invoke((Object)null, this.stackWalkerOptionRetainClassReference);
         Method var4 = this.stackWalkerWalk;
         StackWalkerChecker$$ExternalSyntheticLambda0 var5 = new StackWalkerChecker$$ExternalSyntheticLambda0(this, var1);
         boolean var2 = (Boolean)var4.invoke(var3, var5);
         return var2;
      } catch (Exception var6) {
         return false;
      }
   }
}
