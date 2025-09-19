package net.bytebuddy.description.type;

import java.lang.reflect.AnnotatedElement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;

public interface RecordComponentList<T extends RecordComponentDescription> extends FilterableList<T, RecordComponentList<T>> {
   RecordComponentList<RecordComponentDescription.InDefinedShape> asDefined();

   ByteCodeElement.Token.TokenList<RecordComponentDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1);

   TypeList.Generic asTypeList();

   public abstract static class AbstractBase<S extends RecordComponentDescription> extends FilterableList.AbstractBase<S, RecordComponentList<S>> implements RecordComponentList<S> {
      public RecordComponentList<RecordComponentDescription.InDefinedShape> asDefined() {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var1 = this.iterator();

         while(var1.hasNext()) {
            var2.add(((RecordComponentDescription)var1.next()).asDefined());
         }

         return new Explicit(var2);
      }

      public ByteCodeElement.Token.TokenList<RecordComponentDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         ArrayList var3 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var3.add(((RecordComponentDescription)var2.next()).asToken(var1));
         }

         return new ByteCodeElement.Token.TokenList(var3);
      }

      public TypeList.Generic asTypeList() {
         ArrayList var1 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var1.add(((RecordComponentDescription)var2.next()).getType());
         }

         return new TypeList.Generic.Explicit(var1);
      }

      protected RecordComponentList<S> wrap(List<S> var1) {
         return new Explicit(var1);
      }
   }

   public static class Empty<S extends RecordComponentDescription> extends FilterableList.Empty<S, RecordComponentList<S>> implements RecordComponentList<S> {
      public RecordComponentList<RecordComponentDescription.InDefinedShape> asDefined() {
         return new Empty();
      }

      public ByteCodeElement.Token.TokenList<RecordComponentDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         return new ByteCodeElement.Token.TokenList(new RecordComponentDescription.Token[0]);
      }

      public TypeList.Generic asTypeList() {
         return new TypeList.Generic.Empty();
      }
   }

   public static class Explicit<S extends RecordComponentDescription> extends AbstractBase<S> {
      private final List<? extends S> recordComponents;

      public Explicit(List<? extends S> var1) {
         this.recordComponents = var1;
      }

      public Explicit(S... var1) {
         this(Arrays.asList(var1));
      }

      public S get(int var1) {
         return (RecordComponentDescription)this.recordComponents.get(var1);
      }

      public int size() {
         return this.recordComponents.size();
      }
   }

   public static class ForLoadedRecordComponents extends AbstractBase<RecordComponentDescription.InDefinedShape> {
      private final List<?> recordComponents;

      protected ForLoadedRecordComponents(List<?> var1) {
         this.recordComponents = var1;
      }

      protected ForLoadedRecordComponents(Object... var1) {
         this(Arrays.asList(var1));
      }

      public RecordComponentDescription.InDefinedShape get(int var1) {
         return new RecordComponentDescription.ForLoadedRecordComponent((AnnotatedElement)this.recordComponents.get(var1));
      }

      public int size() {
         return this.recordComponents.size();
      }
   }

   public static class ForTokens extends AbstractBase<RecordComponentDescription.InDefinedShape> {
      private final List<? extends RecordComponentDescription.Token> tokens;
      private final TypeDescription typeDescription;

      public ForTokens(TypeDescription var1, List<? extends RecordComponentDescription.Token> var2) {
         this.typeDescription = var1;
         this.tokens = var2;
      }

      public ForTokens(TypeDescription var1, RecordComponentDescription.Token... var2) {
         this(var1, Arrays.asList(var2));
      }

      public RecordComponentDescription.InDefinedShape get(int var1) {
         return new RecordComponentDescription.Latent(this.typeDescription, (RecordComponentDescription.Token)this.tokens.get(var1));
      }

      public int size() {
         return this.tokens.size();
      }
   }

   public static class TypeSubstituting extends AbstractBase<RecordComponentDescription.InGenericShape> {
      private final TypeDescription.Generic declaringType;
      private final List<? extends RecordComponentDescription> recordComponentDescriptions;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(TypeDescription.Generic var1, List<? extends RecordComponentDescription> var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringType = var1;
         this.recordComponentDescriptions = var2;
         this.visitor = var3;
      }

      public RecordComponentDescription.InGenericShape get(int var1) {
         return new RecordComponentDescription.TypeSubstituting(this.declaringType, (RecordComponentDescription)this.recordComponentDescriptions.get(var1), this.visitor);
      }

      public int size() {
         return this.recordComponentDescriptions.size();
      }
   }
}
