package net.bytebuddy.utility.privilege;

import java.lang.reflect.AccessibleObject;
import java.security.PrivilegedAction;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class SetAccessibleAction<T extends AccessibleObject> implements PrivilegedAction<T> {
   private final T accessibleObject;

   public SetAccessibleAction(T var1) {
      this.accessibleObject = var1;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.accessibleObject.equals(((SetAccessibleAction)var1).accessibleObject);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.accessibleObject.hashCode();
   }

   public T run() {
      this.accessibleObject.setAccessible(true);
      return this.accessibleObject;
   }
}
