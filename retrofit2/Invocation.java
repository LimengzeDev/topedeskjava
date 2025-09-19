package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Invocation {
   private final List<?> arguments;
   private final Method method;

   Invocation(Method var1, List<?> var2) {
      this.method = var1;
      this.arguments = Collections.unmodifiableList(var2);
   }

   public static Invocation of(Method var0, List<?> var1) {
      Utils.checkNotNull(var0, "method == null");
      Utils.checkNotNull(var1, "arguments == null");
      return new Invocation(var0, new ArrayList(var1));
   }

   public List<?> arguments() {
      return this.arguments;
   }

   public Method method() {
      return this.method;
   }

   public String toString() {
      return String.format("%s.%s() %s", this.method.getDeclaringClass().getName(), this.method.getName(), this.arguments);
   }
}
