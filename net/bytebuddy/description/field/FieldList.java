package net.bytebuddy.description.field;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;

public interface FieldList<T extends FieldDescription> extends FilterableList<T, FieldList<T>> {
   FieldList<FieldDescription.InDefinedShape> asDefined();

   ByteCodeElement.Token.TokenList<FieldDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1);

   public abstract static class AbstractBase<S extends FieldDescription> extends FilterableList.AbstractBase<S, FieldList<S>> implements FieldList<S> {
      public FieldList<FieldDescription.InDefinedShape> asDefined() {
         ArrayList var1 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var1.add(((FieldDescription)var2.next()).asDefined());
         }

         return new Explicit(var1);
      }

      public ByteCodeElement.Token.TokenList<FieldDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var3 = this.iterator();

         while(var3.hasNext()) {
            var2.add(((FieldDescription)var3.next()).asToken(var1));
         }

         return new ByteCodeElement.Token.TokenList(var2);
      }

      protected FieldList<S> wrap(List<S> var1) {
         return new Explicit(var1);
      }
   }

   public static class Empty<S extends FieldDescription> extends FilterableList.Empty<S, FieldList<S>> implements FieldList<S> {
      public FieldList<FieldDescription.InDefinedShape> asDefined() {
         return this;
      }

      public ByteCodeElement.Token.TokenList<FieldDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         return new ByteCodeElement.Token.TokenList(new FieldDescription.Token[0]);
      }
   }

   public static class Explicit<S extends FieldDescription> extends AbstractBase<S> {
      private final List<? extends S> fieldDescriptions;

      public Explicit(List<? extends S> var1) {
         this.fieldDescriptions = var1;
      }

      public Explicit(S... var1) {
         this(Arrays.asList(var1));
      }

      public S get(int var1) {
         return (FieldDescription)this.fieldDescriptions.get(var1);
      }

      public int size() {
         return this.fieldDescriptions.size();
      }
   }

   public static class ForLoadedFields extends AbstractBase<FieldDescription.InDefinedShape> {
      private final List<? extends Field> fields;

      public ForLoadedFields(List<? extends Field> var1) {
         this.fields = var1;
      }

      public ForLoadedFields(Field... var1) {
         this(Arrays.asList(var1));
      }

      public FieldDescription.InDefinedShape get(int var1) {
         return new FieldDescription.ForLoadedField((Field)this.fields.get(var1));
      }

      public int size() {
         return this.fields.size();
      }
   }

   public static class ForTokens extends AbstractBase<FieldDescription.InDefinedShape> {
      private final TypeDescription declaringType;
      private final List<? extends FieldDescription.Token> tokens;

      public ForTokens(TypeDescription var1, List<? extends FieldDescription.Token> var2) {
         this.declaringType = var1;
         this.tokens = var2;
      }

      public ForTokens(TypeDescription var1, FieldDescription.Token... var2) {
         this(var1, Arrays.asList(var2));
      }

      public FieldDescription.InDefinedShape get(int var1) {
         return new FieldDescription.Latent(this.declaringType, (FieldDescription.Token)this.tokens.get(var1));
      }

      public int size() {
         return this.tokens.size();
      }
   }

   public static class TypeSubstituting extends AbstractBase<FieldDescription.InGenericShape> {
      private final TypeDescription.Generic declaringType;
      private final List<? extends FieldDescription> fieldDescriptions;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(TypeDescription.Generic var1, List<? extends FieldDescription> var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringType = var1;
         this.fieldDescriptions = var2;
         this.visitor = var3;
      }

      public FieldDescription.InGenericShape get(int var1) {
         return new FieldDescription.TypeSubstituting(this.declaringType, (FieldDescription)this.fieldDescriptions.get(var1), this.visitor);
      }

      public int size() {
         return this.fieldDescriptions.size();
      }
   }
}
