package net.bytebuddy.utility.privilege;

import java.security.PrivilegedAction;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class GetSystemPropertyAction implements PrivilegedAction<String> {
   private final String key;

   public GetSystemPropertyAction(String var1) {
      this.key = var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.key.equals(((GetSystemPropertyAction)var1).key);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.key.hashCode();
   }

   public String run() {
      return System.getProperty(this.key);
   }
}
