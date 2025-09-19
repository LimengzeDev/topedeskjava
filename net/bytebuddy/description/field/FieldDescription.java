package net.bytebuddy.description.field;

import java.lang.reflect.Field;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.DeclaredByType;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeVariableToken;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import net.bytebuddy.jar.asm.signature.SignatureWriter;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface FieldDescription extends ByteCodeElement, ModifierReviewable.ForFieldDescription, DeclaredByType.WithMandatoryDeclaration, ByteCodeElement.Member, ByteCodeElement.TypeDependant<InDefinedShape, Token> {
   @AlwaysNull
   Object NO_DEFAULT_VALUE;

   SignatureToken asSignatureToken();

   int getActualModifiers();

   TypeDescription.Generic getType();

   public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements FieldDescription {
      private transient int hashCode;

      public SignatureToken asSignatureToken() {
         return new SignatureToken(this.getInternalName(), this.getType().asErasure());
      }

      public Token asToken(ElementMatcher<? super TypeDescription> var1) {
         return new Token(this.getName(), this.getModifiers(), (TypeDescription.Generic)this.getType().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1)), this.getDeclaredAnnotations());
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof FieldDescription)) {
            return false;
         } else {
            FieldDescription var3 = (FieldDescription)var1;
            if (!this.getName().equals(var3.getName()) || !this.getDeclaringType().equals(var3.getDeclaringType())) {
               var2 = false;
            }

            return var2;
         }
      }

      public int getActualModifiers() {
         int var2 = this.getModifiers();
         int var1;
         if (this.getDeclaredAnnotations().isAnnotationPresent(Deprecated.class)) {
            var1 = 131072;
         } else {
            var1 = 0;
         }

         return var2 | var1;
      }

      public String getActualName() {
         return this.getName();
      }

      public String getDescriptor() {
         return this.getType().asErasure().getDescriptor();
      }

      @MaybeNull
      public String getGenericSignature() {
         TypeDescription.Generic var2 = this.getType();

         try {
            String var1;
            if (var2.getSort().isNonGeneric()) {
               var1 = NON_GENERIC_SIGNATURE;
            } else {
               SignatureWriter var5 = new SignatureWriter();
               TypeDescription.Generic.Visitor.ForSignatureVisitor var3 = new TypeDescription.Generic.Visitor.ForSignatureVisitor(var5);
               var1 = ((SignatureVisitor)var2.accept(var3)).toString();
            }

            return var1;
         } catch (GenericSignatureFormatError var4) {
            return NON_GENERIC_SIGNATURE;
         }
      }

      public String getInternalName() {
         return this.getName();
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.getDeclaringType().hashCode() + (this.getName().hashCode() + 17) * 31;
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public boolean isAccessibleTo(TypeDescription var1) {
         boolean var2;
         if (this.isPublic() || var1.equals(this.getDeclaringType().asErasure()) || !this.isPrivate() && var1.isSamePackage(this.getDeclaringType().asErasure()) || this.isPrivate() && var1.isNestMateOf(this.getDeclaringType().asErasure())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean isVisibleTo(TypeDescription var1) {
         boolean var2;
         if (!this.getDeclaringType().asErasure().isVisibleTo(var1) || !this.isPublic() && !var1.equals(this.getDeclaringType().asErasure()) && (!this.isProtected() || !this.getDeclaringType().asErasure().isAssignableFrom(var1)) && (this.isPrivate() || !var1.isSamePackage(this.getDeclaringType().asErasure())) && (!this.isPrivate() || !var1.isNestMateOf(this.getDeclaringType().asErasure()))) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public String toGenericString() {
         StringBuilder var1 = new StringBuilder();
         if (this.getModifiers() != 0) {
            var1.append(Modifier.toString(this.getModifiers()));
            var1.append(' ');
         }

         var1.append(this.getType().getActualName());
         var1.append(' ');
         var1.append(this.getDeclaringType().asErasure().getActualName());
         var1.append('.');
         var1.append(this.getName());
         return var1.toString();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         if (this.getModifiers() != 0) {
            var1.append(Modifier.toString(this.getModifiers()));
            var1.append(' ');
         }

         var1.append(this.getType().asErasure().getActualName());
         var1.append(' ');
         var1.append(this.getDeclaringType().asErasure().getActualName());
         var1.append('.');
         var1.append(this.getName());
         return var1.toString();
      }
   }

   public static class ForLoadedField extends InDefinedShape.AbstractBase {
      private transient AnnotationList declaredAnnotations;
      private final Field field;

      public ForLoadedField(Field var1) {
         this.field = var1;
      }

      @CachedReturnPlugin.Enhance("declaredAnnotations")
      public AnnotationList getDeclaredAnnotations() {
         Object var1;
         if (this.declaredAnnotations != null) {
            var1 = null;
         } else {
            var1 = new AnnotationList.ForLoadedAnnotations(this.field.getDeclaredAnnotations());
         }

         if (var1 == null) {
            var1 = this.declaredAnnotations;
            AnnotationList var2 = (AnnotationList)var1;
         } else {
            this.declaredAnnotations = (AnnotationList)var1;
         }

         return (AnnotationList)var1;
      }

      @Nonnull
      public TypeDescription getDeclaringType() {
         return TypeDescription.ForLoadedType.of(this.field.getDeclaringClass());
      }

      public int getModifiers() {
         return this.field.getModifiers();
      }

      public String getName() {
         return this.field.getName();
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.field.getType()) : new TypeDescription.Generic.LazyProjection.ForLoadedFieldType(this.field));
      }

      public boolean isSynthetic() {
         return this.field.isSynthetic();
      }
   }

   public interface InDefinedShape extends FieldDescription {
      @Nonnull
      TypeDescription getDeclaringType();

      public abstract static class AbstractBase extends AbstractBase implements InDefinedShape {
         public InDefinedShape asDefined() {
            return this;
         }
      }
   }

   public interface InGenericShape extends FieldDescription {
      @Nonnull
      TypeDescription.Generic getDeclaringType();
   }

   public static class Latent extends InDefinedShape.AbstractBase {
      private final List<? extends AnnotationDescription> declaredAnnotations;
      private final TypeDescription declaringType;
      private final TypeDescription.Generic fieldType;
      private final int modifiers;
      private final String name;

      public Latent(TypeDescription var1, String var2, int var3, TypeDescription.Generic var4, List<? extends AnnotationDescription> var5) {
         this.declaringType = var1;
         this.name = var2;
         this.modifiers = var3;
         this.fieldType = var4;
         this.declaredAnnotations = var5;
      }

      public Latent(TypeDescription var1, Token var2) {
         this(var1, var2.getName(), var2.getModifiers(), var2.getType(), var2.getAnnotations());
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Explicit(this.declaredAnnotations);
      }

      @Nonnull
      public TypeDescription getDeclaringType() {
         return this.declaringType;
      }

      public int getModifiers() {
         return this.modifiers;
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)this.fieldType.accept(TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((FieldDescription)this));
      }
   }

   public static class SignatureToken {
      private transient int hashCode;
      private final String name;
      private final TypeDescription type;

      public SignatureToken(String var1, TypeDescription var2) {
         this.name = var1;
         this.type = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof SignatureToken)) {
            return false;
         } else {
            SignatureToken var3 = (SignatureToken)var1;
            if (!this.name.equals(var3.name) || !this.type.equals(var3.type)) {
               var2 = false;
            }

            return var2;
         }
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription getType() {
         return this.type;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.name.hashCode() * 31 + this.type.hashCode();
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.type);
         var1.append(" ");
         var1.append(this.name);
         return var1.toString();
      }
   }

   public static class Token implements ByteCodeElement.Token<Token> {
      private final List<? extends AnnotationDescription> annotations;
      private transient int hashCode;
      private final int modifiers;
      private final String name;
      private final TypeDescription.Generic type;

      public Token(String var1, int var2, TypeDescription.Generic var3) {
         this(var1, var2, var3, Collections.emptyList());
      }

      public Token(String var1, int var2, TypeDescription.Generic var3, List<? extends AnnotationDescription> var4) {
         this.name = var1;
         this.modifiers = var2;
         this.type = var3;
         this.annotations = var4;
      }

      public Token accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1) {
         return new Token(this.name, this.modifiers, (TypeDescription.Generic)this.type.accept(var1), this.annotations);
      }

      public SignatureToken asSignatureToken(TypeDescription var1) {
         return new SignatureToken(this.name, (TypeDescription)this.type.accept(new TypeDescription.Generic.Visitor.Reducing(var1, new TypeVariableToken[0])));
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Token var3 = (Token)var1;
            if (this.modifiers != var3.modifiers || !this.name.equals(var3.name) || !this.type.equals(var3.type) || !this.annotations.equals(var3.annotations)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public AnnotationList getAnnotations() {
         return new AnnotationList.Explicit(this.annotations);
      }

      public int getModifiers() {
         return this.modifiers;
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription.Generic getType() {
         return this.type;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = ((this.name.hashCode() * 31 + this.modifiers) * 31 + this.type.hashCode()) * 31 + this.annotations.hashCode();
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }
   }

   public static class TypeSubstituting extends AbstractBase implements InGenericShape {
      private final TypeDescription.Generic declaringType;
      private final FieldDescription fieldDescription;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(TypeDescription.Generic var1, FieldDescription var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringType = var1;
         this.fieldDescription = var2;
         this.visitor = var3;
      }

      public InDefinedShape asDefined() {
         return (InDefinedShape)this.fieldDescription.asDefined();
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.fieldDescription.getDeclaredAnnotations();
      }

      @Nonnull
      public TypeDescription.Generic getDeclaringType() {
         return this.declaringType;
      }

      public int getModifiers() {
         return this.fieldDescription.getModifiers();
      }

      public String getName() {
         return this.fieldDescription.getName();
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)this.fieldDescription.getType().accept(this.visitor);
      }
   }
}
