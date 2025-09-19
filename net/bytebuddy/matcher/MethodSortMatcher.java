package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class MethodSortMatcher<T extends MethodDescription> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final Sort sort;

   public MethodSortMatcher(Sort var1) {
      this.sort = var1;
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> of(Sort var0) {
      return var0.getMatcher();
   }

   protected boolean doMatch(T var1) {
      return this.sort.isSort(var1);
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
         return this.sort.equals(((MethodSortMatcher)var1).sort);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.sort.hashCode();
   }

   public String toString() {
      return this.sort.getDescription();
   }

   public static enum Sort {
      private static final Sort[] $VALUES;
      CONSTRUCTOR,
      DEFAULT_METHOD,
      METHOD,
      TYPE_INITIALIZER,
      VIRTUAL;

      private final String description;
      private final MethodSortMatcher<?> matcher;

      static {
         Sort var0 = new Sort("METHOD", 0, "isMethod()") {
            protected boolean isSort(MethodDescription var1) {
               return var1.isMethod();
            }
         };
         METHOD = var0;
         Sort var1 = new Sort("CONSTRUCTOR", 1, "isConstructor()") {
            protected boolean isSort(MethodDescription var1) {
               return var1.isConstructor();
            }
         };
         CONSTRUCTOR = var1;
         Sort var3 = new Sort("TYPE_INITIALIZER", 2, "isTypeInitializer()") {
            protected boolean isSort(MethodDescription var1) {
               return var1.isTypeInitializer();
            }
         };
         TYPE_INITIALIZER = var3;
         Sort var2 = new Sort("VIRTUAL", 3, "isVirtual()") {
            protected boolean isSort(MethodDescription var1) {
               return var1.isVirtual();
            }
         };
         VIRTUAL = var2;
         Sort var4 = new Sort("DEFAULT_METHOD", 4, "isDefaultMethod()") {
            protected boolean isSort(MethodDescription var1) {
               return var1.isDefaultMethod();
            }
         };
         DEFAULT_METHOD = var4;
         $VALUES = new Sort[]{var0, var1, var3, var2, var4};
      }

      private Sort(String var3) {
         this.description = var3;
         this.matcher = new MethodSortMatcher(this);
      }

      // $FF: synthetic method
      Sort(String var3, Object var4) {
         this(var3);
      }

      protected String getDescription() {
         return this.description;
      }

      protected MethodSortMatcher<?> getMatcher() {
         return this.matcher;
      }

      protected abstract boolean isSort(MethodDescription var1);
   }
}
