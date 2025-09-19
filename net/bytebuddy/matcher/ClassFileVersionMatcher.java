package net.bytebuddy.matcher;

import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ClassFileVersionMatcher<T extends TypeDescription> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final boolean atMost;
   private final ClassFileVersion classFileVersion;

   public ClassFileVersionMatcher(ClassFileVersion var1, boolean var2) {
      this.classFileVersion = var1;
      this.atMost = var2;
   }

   protected boolean doMatch(T var1) {
      boolean var2;
      label25: {
         ClassFileVersion var3 = var1.getClassFileVersion();
         if (var3 != null) {
            if (this.atMost) {
               if (var3.isAtMost(this.classFileVersion)) {
                  break label25;
               }
            } else if (var3.isAtLeast(this.classFileVersion)) {
               break label25;
            }
         }

         var2 = false;
         return var2;
      }

      var2 = true;
      return var2;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         boolean var2 = this.atMost;
         ClassFileVersionMatcher var3 = (ClassFileVersionMatcher)var1;
         if (var2 != var3.atMost) {
            return false;
         } else {
            return this.classFileVersion.equals(var3.classFileVersion);
         }
      }
   }

   public int hashCode() {
      return (super.hashCode() * 31 + this.classFileVersion.hashCode()) * 31 + this.atMost;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("hasClassFileVersion(at ");
      String var1;
      if (this.atMost) {
         var1 = "most";
      } else {
         var1 = "least";
      }

      var2.append(var1);
      var2.append(" ");
      var2.append(this.classFileVersion);
      var2.append(")");
      return var2.toString();
   }
}
