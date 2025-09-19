package retrofit2;

import java.lang.annotation.Annotation;

final class SkipCallbackExecutorImpl implements SkipCallbackExecutor {
   private static final SkipCallbackExecutor INSTANCE = new SkipCallbackExecutorImpl();

   static Annotation[] ensurePresent(Annotation[] var0) {
      if (Utils.isAnnotationPresent(var0, SkipCallbackExecutor.class)) {
         return var0;
      } else {
         Annotation[] var1 = new Annotation[var0.length + 1];
         var1[0] = INSTANCE;
         System.arraycopy(var0, 0, var1, 1, var0.length);
         return var1;
      }
   }

   public Class<? extends Annotation> annotationType() {
      return SkipCallbackExecutor.class;
   }

   public boolean equals(Object var1) {
      return var1 instanceof SkipCallbackExecutor;
   }

   public int hashCode() {
      return 0;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("@");
      var1.append(SkipCallbackExecutor.class.getName());
      var1.append("()");
      return var1.toString();
   }
}
