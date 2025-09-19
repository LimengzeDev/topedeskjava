package net.bytebuddy.dynamic.scaffold.inline;

import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class InliningImplementationMatcher implements LatentMatcher<MethodDescription> {
   private final LatentMatcher<? super MethodDescription> ignoredMethods;
   private final ElementMatcher<? super MethodDescription> predefinedMethodSignatures;

   protected InliningImplementationMatcher(LatentMatcher<? super MethodDescription> var1, ElementMatcher<? super MethodDescription> var2) {
      this.ignoredMethods = var1;
      this.predefinedMethodSignatures = var2;
   }

   protected static LatentMatcher<MethodDescription> of(LatentMatcher<? super MethodDescription> var0, TypeDescription var1) {
      ElementMatcher.Junction var2 = ElementMatchers.none();
      Iterator var3 = var1.getDeclaredMethods().iterator();

      MethodDescription var4;
      ElementMatcher.Junction var5;
      for(var5 = var2; var3.hasNext(); var5 = var5.or(var2.and(ElementMatchers.returns(var4.getReturnType().asErasure())).and(ElementMatchers.takesArguments((Iterable)var4.getParameters().asTypeList().asErasures())))) {
         var4 = (MethodDescription)var3.next();
         if (var4.isConstructor()) {
            var2 = ElementMatchers.isConstructor();
         } else {
            var2 = ElementMatchers.named(var4.getName());
         }
      }

      return new InliningImplementationMatcher(var0, var5);
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         LatentMatcher var2 = this.ignoredMethods;
         InliningImplementationMatcher var3 = (InliningImplementationMatcher)var1;
         if (!var2.equals(var3.ignoredMethods)) {
            return false;
         } else {
            return this.predefinedMethodSignatures.equals(var3.predefinedMethodSignatures);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.ignoredMethods.hashCode()) * 31 + this.predefinedMethodSignatures.hashCode();
   }

   public ElementMatcher<? super MethodDescription> resolve(TypeDescription var1) {
      return ElementMatchers.not(this.ignoredMethods.resolve(var1)).and(ElementMatchers.isVirtual().and(ElementMatchers.not(ElementMatchers.isFinal())).or(ElementMatchers.isDeclaredBy(var1))).or(ElementMatchers.isDeclaredBy(var1).and(ElementMatchers.not(this.predefinedMethodSignatures)));
   }
}
