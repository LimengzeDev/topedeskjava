package net.bytebuddy.matcher;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface LatentMatcher<T> {
   ElementMatcher<? super T> resolve(TypeDescription var1);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Conjunction<S> implements LatentMatcher<S> {
      private final List<? extends LatentMatcher<? super S>> matchers;

      public Conjunction(List<? extends LatentMatcher<? super S>> var1) {
         this.matchers = var1;
      }

      public Conjunction(LatentMatcher<? super S>... var1) {
         this(Arrays.asList(var1));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.matchers.equals(((Conjunction)var1).matchers);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.matchers.hashCode();
      }

      public ElementMatcher<? super S> resolve(TypeDescription var1) {
         ElementMatcher.Junction var2 = ElementMatchers.any();

         for(Iterator var3 = this.matchers.iterator(); var3.hasNext(); var2 = var2.and(((LatentMatcher)var3.next()).resolve(var1))) {
         }

         return var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Disjunction<S> implements LatentMatcher<S> {
      private final List<? extends LatentMatcher<? super S>> matchers;

      public Disjunction(List<? extends LatentMatcher<? super S>> var1) {
         this.matchers = var1;
      }

      public Disjunction(LatentMatcher<? super S>... var1) {
         this(Arrays.asList(var1));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.matchers.equals(((Disjunction)var1).matchers);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.matchers.hashCode();
      }

      public ElementMatcher<? super S> resolve(TypeDescription var1) {
         ElementMatcher.Junction var2 = ElementMatchers.none();

         for(Iterator var3 = this.matchers.iterator(); var3.hasNext(); var2 = var2.or(((LatentMatcher)var3.next()).resolve(var1))) {
         }

         return var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForFieldToken implements LatentMatcher<FieldDescription> {
      private final FieldDescription.Token token;

      public ForFieldToken(FieldDescription.Token var1) {
         this.token = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.token.equals(((ForFieldToken)var1).token);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.token.hashCode();
      }

      public ElementMatcher<? super FieldDescription> resolve(TypeDescription var1) {
         return new ResolvedMatcher(this.token.asSignatureToken(var1));
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ResolvedMatcher extends ElementMatcher.Junction.ForNonNullValues<FieldDescription> {
         private final FieldDescription.SignatureToken signatureToken;

         protected ResolvedMatcher(FieldDescription.SignatureToken var1) {
            this.signatureToken = var1;
         }

         protected boolean doMatch(FieldDescription var1) {
            return var1.asSignatureToken().equals(this.signatureToken);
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
               return this.signatureToken.equals(((ResolvedMatcher)var1).signatureToken);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.signatureToken.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForMethodToken implements LatentMatcher<MethodDescription> {
      private final MethodDescription.Token token;

      public ForMethodToken(MethodDescription.Token var1) {
         this.token = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.token.equals(((ForMethodToken)var1).token);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.token.hashCode();
      }

      public ElementMatcher<? super MethodDescription> resolve(TypeDescription var1) {
         return new ResolvedMatcher(this.token.asSignatureToken(var1));
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ResolvedMatcher extends ElementMatcher.Junction.ForNonNullValues<MethodDescription> {
         private final MethodDescription.SignatureToken signatureToken;

         protected ResolvedMatcher(MethodDescription.SignatureToken var1) {
            this.signatureToken = var1;
         }

         public boolean doMatch(MethodDescription var1) {
            return var1.asSignatureToken().equals(this.signatureToken);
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
               return this.signatureToken.equals(((ResolvedMatcher)var1).signatureToken);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.signatureToken.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForRecordComponentToken implements LatentMatcher<RecordComponentDescription> {
      private final RecordComponentDescription.Token token;

      public ForRecordComponentToken(RecordComponentDescription.Token var1) {
         this.token = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.token.equals(((ForRecordComponentToken)var1).token);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.token.hashCode();
      }

      public ElementMatcher<? super RecordComponentDescription> resolve(TypeDescription var1) {
         return ElementMatchers.named(this.token.getName());
      }
   }

   public static enum ForSelfDeclaredMethod implements LatentMatcher<MethodDescription> {
      private static final ForSelfDeclaredMethod[] $VALUES;
      DECLARED,
      NOT_DECLARED;

      private final boolean inverted;

      static {
         ForSelfDeclaredMethod var0 = new ForSelfDeclaredMethod("DECLARED", 0, false);
         DECLARED = var0;
         ForSelfDeclaredMethod var1 = new ForSelfDeclaredMethod("NOT_DECLARED", 1, true);
         NOT_DECLARED = var1;
         $VALUES = new ForSelfDeclaredMethod[]{var0, var1};
      }

      private ForSelfDeclaredMethod(boolean var3) {
         this.inverted = var3;
      }

      public ElementMatcher<? super MethodDescription> resolve(TypeDescription var1) {
         ElementMatcher.Junction var2;
         if (this.inverted) {
            var2 = ElementMatchers.not(ElementMatchers.isDeclaredBy(var1));
         } else {
            var2 = ElementMatchers.isDeclaredBy(var1);
         }

         return var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Resolved<S> implements LatentMatcher<S> {
      private final ElementMatcher<? super S> matcher;

      public Resolved(ElementMatcher<? super S> var1) {
         this.matcher = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.matcher.equals(((Resolved)var1).matcher);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.matcher.hashCode();
      }

      public ElementMatcher<? super S> resolve(TypeDescription var1) {
         return this.matcher;
      }
   }
}
