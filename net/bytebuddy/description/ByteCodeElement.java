package net.bytebuddy.description;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;

public interface ByteCodeElement extends NamedElement.WithRuntimeName, NamedElement.WithDescriptor, ModifierReviewable.OfByteCodeElement, DeclaredByType, AnnotationSource {
   boolean isAccessibleTo(TypeDescription var1);

   boolean isVisibleTo(TypeDescription var1);

   public interface Member extends DeclaredByType.WithMandatoryDeclaration, ByteCodeElement, NamedElement.WithGenericName {
   }

   public interface Token<T extends Token<T>> {
      T accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1);

      public static class TokenList<S extends Token<S>> extends FilterableList.AbstractBase<S, TokenList<S>> {
         private final List<? extends S> tokens;

         public TokenList(List<? extends S> var1) {
            this.tokens = var1;
         }

         public TokenList(S... var1) {
            this(Arrays.asList(var1));
         }

         public TokenList<S> accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1) {
            ArrayList var2 = new ArrayList(this.tokens.size());
            Iterator var3 = this.tokens.iterator();

            while(var3.hasNext()) {
               var2.add(((Token)var3.next()).accept(var1));
            }

            return new TokenList(var2);
         }

         public S get(int var1) {
            return (Token)this.tokens.get(var1);
         }

         public int size() {
            return this.tokens.size();
         }

         protected TokenList<S> wrap(List<S> var1) {
            return new TokenList(var1);
         }
      }
   }

   public interface TypeDependant<T extends TypeDependant<?, S>, S extends Token<S>> {
      T asDefined();

      S asToken(ElementMatcher<? super TypeDescription> var1);
   }
}
