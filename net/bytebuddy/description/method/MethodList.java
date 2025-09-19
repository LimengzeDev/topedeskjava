package net.bytebuddy.description.method;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;
import net.bytebuddy.utility.ConstructorComparator;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.MethodComparator;

public interface MethodList<T extends MethodDescription> extends FilterableList<T, MethodList<T>> {
   MethodList<MethodDescription.InDefinedShape> asDefined();

   List<MethodDescription.SignatureToken> asSignatureTokenList();

   List<MethodDescription.SignatureToken> asSignatureTokenList(ElementMatcher<? super TypeDescription> var1, TypeDescription var2);

   ByteCodeElement.Token.TokenList<MethodDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1);

   public abstract static class AbstractBase<S extends MethodDescription> extends FilterableList.AbstractBase<S, MethodList<S>> implements MethodList<S> {
      public MethodList<MethodDescription.InDefinedShape> asDefined() {
         ArrayList var1 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var1.add(((MethodDescription)var2.next()).asDefined());
         }

         return new Explicit(var1);
      }

      public List<MethodDescription.SignatureToken> asSignatureTokenList() {
         ArrayList var1 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var1.add(((MethodDescription)var2.next()).asSignatureToken());
         }

         return var1;
      }

      public List<MethodDescription.SignatureToken> asSignatureTokenList(ElementMatcher<? super TypeDescription> var1, TypeDescription var2) {
         ArrayList var3 = new ArrayList(this.size());
         Iterator var4 = this.iterator();

         while(var4.hasNext()) {
            var3.add(((MethodDescription.Token)((MethodDescription)var4.next()).asToken(var1)).asSignatureToken(var2));
         }

         return var3;
      }

      public ByteCodeElement.Token.TokenList<MethodDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var3 = this.iterator();

         while(var3.hasNext()) {
            var2.add(((MethodDescription)var3.next()).asToken(var1));
         }

         return new ByteCodeElement.Token.TokenList(var2);
      }

      protected MethodList<S> wrap(List<S> var1) {
         return new Explicit(var1);
      }
   }

   public static class Empty<S extends MethodDescription> extends FilterableList.Empty<S, MethodList<S>> implements MethodList<S> {
      public MethodList<MethodDescription.InDefinedShape> asDefined() {
         return this;
      }

      public List<MethodDescription.SignatureToken> asSignatureTokenList() {
         return Collections.emptyList();
      }

      public List<MethodDescription.SignatureToken> asSignatureTokenList(ElementMatcher<? super TypeDescription> var1, TypeDescription var2) {
         return Collections.emptyList();
      }

      public ByteCodeElement.Token.TokenList<MethodDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         return new ByteCodeElement.Token.TokenList(new MethodDescription.Token[0]);
      }
   }

   public static class Explicit<S extends MethodDescription> extends AbstractBase<S> {
      private final List<? extends S> methodDescriptions;

      public Explicit(List<? extends S> var1) {
         this.methodDescriptions = var1;
      }

      public Explicit(S... var1) {
         this(Arrays.asList(var1));
      }

      public S get(int var1) {
         return (MethodDescription)this.methodDescriptions.get(var1);
      }

      public int size() {
         return this.methodDescriptions.size();
      }
   }

   public static class ForLoadedMethods extends AbstractBase<MethodDescription.InDefinedShape> {
      private final List<? extends Constructor<?>> constructors;
      private final List<? extends Method> methods;

      public ForLoadedMethods(Class<?> var1) {
         this((Constructor[])GraalImageCode.getCurrent().sorted(var1.getDeclaredConstructors(), ConstructorComparator.INSTANCE), (Method[])GraalImageCode.getCurrent().sorted(var1.getDeclaredMethods(), MethodComparator.INSTANCE));
      }

      public ForLoadedMethods(List<? extends Constructor<?>> var1, List<? extends Method> var2) {
         this.constructors = var1;
         this.methods = var2;
      }

      public ForLoadedMethods(Constructor<?>[] var1, Method[] var2) {
         this(Arrays.asList(var1), Arrays.asList(var2));
      }

      public MethodDescription.InDefinedShape get(int var1) {
         Object var2;
         if (var1 < this.constructors.size()) {
            var2 = new MethodDescription.ForLoadedConstructor((Constructor)this.constructors.get(var1));
         } else {
            var2 = new MethodDescription.ForLoadedMethod((Method)this.methods.get(var1 - this.constructors.size()));
         }

         return (MethodDescription.InDefinedShape)var2;
      }

      public int size() {
         return this.constructors.size() + this.methods.size();
      }
   }

   public static class ForTokens extends AbstractBase<MethodDescription.InDefinedShape> {
      private final TypeDescription declaringType;
      private final List<? extends MethodDescription.Token> tokens;

      public ForTokens(TypeDescription var1, List<? extends MethodDescription.Token> var2) {
         this.declaringType = var1;
         this.tokens = var2;
      }

      public ForTokens(TypeDescription var1, MethodDescription.Token... var2) {
         this(var1, Arrays.asList(var2));
      }

      public MethodDescription.InDefinedShape get(int var1) {
         return new MethodDescription.Latent(this.declaringType, (MethodDescription.Token)this.tokens.get(var1));
      }

      public int size() {
         return this.tokens.size();
      }
   }

   public static class TypeSubstituting extends AbstractBase<MethodDescription.InGenericShape> {
      protected final TypeDescription.Generic declaringType;
      protected final List<? extends MethodDescription> methodDescriptions;
      protected final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(TypeDescription.Generic var1, List<? extends MethodDescription> var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringType = var1;
         this.methodDescriptions = var2;
         this.visitor = var3;
      }

      public MethodDescription.InGenericShape get(int var1) {
         return new MethodDescription.TypeSubstituting(this.declaringType, (MethodDescription)this.methodDescriptions.get(var1), this.visitor);
      }

      public int size() {
         return this.methodDescriptions.size();
      }
   }
}
