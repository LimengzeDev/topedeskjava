package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class StringMatcher extends ElementMatcher.Junction.ForNonNullValues<String> {
   private final Mode mode;
   private final String value;

   public StringMatcher(String var1, Mode var2) {
      this.value = var1;
      this.mode = var2;
   }

   protected boolean doMatch(String var1) {
      return this.mode.matches(this.value, var1);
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
         Mode var2 = this.mode;
         StringMatcher var3 = (StringMatcher)var1;
         if (!var2.equals(var3.mode)) {
            return false;
         } else {
            return this.value.equals(var3.value);
         }
      }
   }

   public int hashCode() {
      return (super.hashCode() * 31 + this.value.hashCode()) * 31 + this.mode.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.mode.getDescription());
      var1.append('(');
      var1.append(this.value);
      var1.append(')');
      return var1.toString();
   }

   public static enum Mode {
      private static final Mode[] $VALUES;
      CONTAINS,
      CONTAINS_IGNORE_CASE,
      ENDS_WITH,
      ENDS_WITH_IGNORE_CASE,
      EQUALS_FULLY,
      EQUALS_FULLY_IGNORE_CASE,
      MATCHES,
      STARTS_WITH,
      STARTS_WITH_IGNORE_CASE;

      private final String description;

      static {
         Mode var5 = new Mode("EQUALS_FULLY", 0, "equals") {
            protected boolean matches(String var1, String var2) {
               return var2.equals(var1);
            }
         };
         EQUALS_FULLY = var5;
         Mode var4 = new Mode("EQUALS_FULLY_IGNORE_CASE", 1, "equalsIgnoreCase") {
            protected boolean matches(String var1, String var2) {
               return var2.equalsIgnoreCase(var1);
            }
         };
         EQUALS_FULLY_IGNORE_CASE = var4;
         Mode var3 = new Mode("STARTS_WITH", 2, "startsWith") {
            protected boolean matches(String var1, String var2) {
               return var2.startsWith(var1);
            }
         };
         STARTS_WITH = var3;
         Mode var0 = new Mode("STARTS_WITH_IGNORE_CASE", 3, "startsWithIgnoreCase") {
            protected boolean matches(String var1, String var2) {
               return var2.toLowerCase().startsWith(var1.toLowerCase());
            }
         };
         STARTS_WITH_IGNORE_CASE = var0;
         Mode var6 = new Mode("ENDS_WITH", 4, "endsWith") {
            protected boolean matches(String var1, String var2) {
               return var2.endsWith(var1);
            }
         };
         ENDS_WITH = var6;
         Mode var2 = new Mode("ENDS_WITH_IGNORE_CASE", 5, "endsWithIgnoreCase") {
            protected boolean matches(String var1, String var2) {
               return var2.toLowerCase().endsWith(var1.toLowerCase());
            }
         };
         ENDS_WITH_IGNORE_CASE = var2;
         Mode var1 = new Mode("CONTAINS", 6, "contains") {
            protected boolean matches(String var1, String var2) {
               return var2.contains(var1);
            }
         };
         CONTAINS = var1;
         Mode var7 = new Mode("CONTAINS_IGNORE_CASE", 7, "containsIgnoreCase") {
            protected boolean matches(String var1, String var2) {
               return var2.toLowerCase().contains(var1.toLowerCase());
            }
         };
         CONTAINS_IGNORE_CASE = var7;
         Mode var8 = new Mode("MATCHES", 8, "matches") {
            protected boolean matches(String var1, String var2) {
               return var2.matches(var1);
            }
         };
         MATCHES = var8;
         $VALUES = new Mode[]{var5, var4, var3, var0, var6, var2, var1, var7, var8};
      }

      private Mode(String var3) {
         this.description = var3;
      }

      // $FF: synthetic method
      Mode(String var3, Object var4) {
         this(var3);
      }

      protected String getDescription() {
         return this.description;
      }

      protected abstract boolean matches(String var1, String var2);
   }
}
