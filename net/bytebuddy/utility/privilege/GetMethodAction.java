package net.bytebuddy.utility.privilege;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;
import java.util.Arrays;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class GetMethodAction implements PrivilegedAction<Method> {
   private final String name;
   private final Class<?>[] parameter;
   private final String type;

   public GetMethodAction(String var1, String var2, Class<?>... var3) {
      this.type = var1;
      this.name = var2;
      this.parameter = var3;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         String var2 = this.type;
         GetMethodAction var3 = (GetMethodAction)var1;
         if (!var2.equals(var3.type)) {
            return false;
         } else if (!this.name.equals(var3.name)) {
            return false;
         } else {
            return Arrays.equals(this.parameter, var3.parameter);
         }
      }
   }

   public int hashCode() {
      return ((this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.name.hashCode()) * 31 + Arrays.hashCode(this.parameter);
   }

   @MaybeNull
   public Method run() {
      try {
         Method var1 = Class.forName(this.type).getMethod(this.name, this.parameter);
         return var1;
      } catch (Exception var2) {
         return null;
      }
   }
}
