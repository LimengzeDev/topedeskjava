package net.bytebuddy.description.modifier;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ModifierContributor {
   int EMPTY_MASK = 0;

   int getMask();

   int getRange();

   boolean isDefault();

   public interface ForField extends ModifierContributor {
      int MASK = 151775;
   }

   public interface ForMethod extends ModifierContributor {
      int MASK = 7679;
   }

   public interface ForParameter extends ModifierContributor {
      int MASK = 36880;
   }

   public interface ForType extends ModifierContributor {
      int MASK = 161311;
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Resolver<T extends ModifierContributor> {
      private final Collection<? extends T> modifierContributors;

      protected Resolver(Collection<? extends T> var1) {
         this.modifierContributors = var1;
      }

      public static <S extends ModifierContributor> Resolver<S> of(Collection<? extends S> var0) {
         return new Resolver(var0);
      }

      public static Resolver<ForField> of(ForField... var0) {
         return of((Collection)Arrays.asList(var0));
      }

      public static Resolver<ForMethod> of(ForMethod... var0) {
         return of((Collection)Arrays.asList(var0));
      }

      public static Resolver<ForParameter> of(ForParameter... var0) {
         return of((Collection)Arrays.asList(var0));
      }

      public static Resolver<ForType> of(ForType... var0) {
         return of((Collection)Arrays.asList(var0));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.modifierContributors.equals(((Resolver)var1).modifierContributors);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.modifierContributors.hashCode();
      }

      public int resolve() {
         return this.resolve(0);
      }

      public int resolve(int var1) {
         ModifierContributor var3;
         for(Iterator var2 = this.modifierContributors.iterator(); var2.hasNext(); var1 = var1 & ~var3.getRange() | var3.getMask()) {
            var3 = (ModifierContributor)var2.next();
         }

         return var1;
      }
   }
}
