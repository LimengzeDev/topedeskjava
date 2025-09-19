package net.bytebuddy.dynamic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface Transformer<T> {
   T transform(TypeDescription var1, T var2);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound<S> implements Transformer<S> {
      private final List<Transformer<S>> transformers;

      public Compound(List<? extends Transformer<S>> var1) {
         this.transformers = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            Transformer var3 = (Transformer)var2.next();
            if (var3 instanceof Compound) {
               this.transformers.addAll(((Compound)var3).transformers);
            } else if (!(var3 instanceof NoOp)) {
               this.transformers.add(var3);
            }
         }

      }

      public Compound(Transformer<S>... var1) {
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
            return this.transformers.equals(((Compound)var1).transformers);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.transformers.hashCode();
      }

      public S transform(TypeDescription var1, S var2) {
         for(Iterator var3 = this.transformers.iterator(); var3.hasNext(); var2 = ((Transformer)var3.next()).transform(var1, var2)) {
         }

         return var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForField implements Transformer<FieldDescription> {
      private final Transformer<FieldDescription.Token> transformer;

      public ForField(Transformer<FieldDescription.Token> var1) {
         this.transformer = var1;
      }

      public static Transformer<FieldDescription> withModifiers(List<? extends ModifierContributor.ForField> var0) {
         return new ForField(new FieldModifierTransformer(ModifierContributor.Resolver.of((Collection)var0)));
      }

      public static Transformer<FieldDescription> withModifiers(ModifierContributor.ForField... var0) {
         return withModifiers(Arrays.asList(var0));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.transformer.equals(((ForField)var1).transformer);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.transformer.hashCode();
      }

      public FieldDescription transform(TypeDescription var1, FieldDescription var2) {
         return new TransformedField(var1, var2.getDeclaringType(), (FieldDescription.Token)this.transformer.transform(var1, var2.asToken(ElementMatchers.none())), (FieldDescription.InDefinedShape)var2.asDefined());
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class FieldModifierTransformer implements Transformer<FieldDescription.Token> {
         private final ModifierContributor.Resolver<ModifierContributor.ForField> resolver;

         protected FieldModifierTransformer(ModifierContributor.Resolver<ModifierContributor.ForField> var1) {
            this.resolver = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.resolver.equals(((FieldModifierTransformer)var1).resolver);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.resolver.hashCode();
         }

         public FieldDescription.Token transform(TypeDescription var1, FieldDescription.Token var2) {
            return new FieldDescription.Token(var2.getName(), this.resolver.resolve(var2.getModifiers()), var2.getType(), var2.getAnnotations());
         }
      }

      protected static class TransformedField extends FieldDescription.AbstractBase {
         private final TypeDefinition declaringType;
         private final FieldDescription.InDefinedShape fieldDescription;
         private final TypeDescription instrumentedType;
         private final FieldDescription.Token token;

         protected TransformedField(TypeDescription var1, TypeDefinition var2, FieldDescription.Token var3, FieldDescription.InDefinedShape var4) {
            this.instrumentedType = var1;
            this.declaringType = var2;
            this.token = var3;
            this.fieldDescription = var4;
         }

         public FieldDescription.InDefinedShape asDefined() {
            return this.fieldDescription;
         }

         public AnnotationList getDeclaredAnnotations() {
            return this.token.getAnnotations();
         }

         @Nonnull
         public TypeDefinition getDeclaringType() {
            return this.declaringType;
         }

         public int getModifiers() {
            return this.token.getModifiers();
         }

         public String getName() {
            return this.token.getName();
         }

         public TypeDescription.Generic getType() {
            return (TypeDescription.Generic)this.token.getType().accept(TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(this.instrumentedType));
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForMethod implements Transformer<MethodDescription> {
      private final Transformer<MethodDescription.Token> transformer;

      public ForMethod(Transformer<MethodDescription.Token> var1) {
         this.transformer = var1;
      }

      public static Transformer<MethodDescription> withModifiers(List<? extends ModifierContributor.ForMethod> var0) {
         return new ForMethod(new MethodModifierTransformer(ModifierContributor.Resolver.of((Collection)var0)));
      }

      public static Transformer<MethodDescription> withModifiers(ModifierContributor.ForMethod... var0) {
         return withModifiers(Arrays.asList(var0));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.transformer.equals(((ForMethod)var1).transformer);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.transformer.hashCode();
      }

      public MethodDescription transform(TypeDescription var1, MethodDescription var2) {
         return new TransformedMethod(var1, var2.getDeclaringType(), (MethodDescription.Token)this.transformer.transform(var1, var2.asToken(ElementMatchers.none())), (MethodDescription.InDefinedShape)var2.asDefined());
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class MethodModifierTransformer implements Transformer<MethodDescription.Token> {
         private final ModifierContributor.Resolver<ModifierContributor.ForMethod> resolver;

         protected MethodModifierTransformer(ModifierContributor.Resolver<ModifierContributor.ForMethod> var1) {
            this.resolver = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.resolver.equals(((MethodModifierTransformer)var1).resolver);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.resolver.hashCode();
         }

         public MethodDescription.Token transform(TypeDescription var1, MethodDescription.Token var2) {
            return new MethodDescription.Token(var2.getName(), this.resolver.resolve(var2.getModifiers()), var2.getTypeVariableTokens(), var2.getReturnType(), var2.getParameterTokens(), var2.getExceptionTypes(), var2.getAnnotations(), var2.getDefaultValue(), var2.getReceiverType());
         }
      }

      protected static class TransformedMethod extends MethodDescription.AbstractBase {
         private final TypeDefinition declaringType;
         private final TypeDescription instrumentedType;
         private final MethodDescription.InDefinedShape methodDescription;
         private final MethodDescription.Token token;

         protected TransformedMethod(TypeDescription var1, TypeDefinition var2, MethodDescription.Token var3, MethodDescription.InDefinedShape var4) {
            this.instrumentedType = var1;
            this.declaringType = var2;
            this.token = var3;
            this.methodDescription = var4;
         }

         public MethodDescription.InDefinedShape asDefined() {
            return this.methodDescription;
         }

         public AnnotationList getDeclaredAnnotations() {
            return this.token.getAnnotations();
         }

         @Nonnull
         public TypeDefinition getDeclaringType() {
            return this.declaringType;
         }

         @MaybeNull
         public AnnotationValue<?, ?> getDefaultValue() {
            return this.token.getDefaultValue();
         }

         public TypeList.Generic getExceptionTypes() {
            return new TypeList.Generic.ForDetachedTypes(this.token.getExceptionTypes(), new AttachmentVisitor(this));
         }

         public String getInternalName() {
            return this.token.getName();
         }

         public int getModifiers() {
            return this.token.getModifiers();
         }

         public ParameterList<?> getParameters() {
            return new TransformedParameterList(this);
         }

         public TypeDescription.Generic getReceiverType() {
            TypeDescription.Generic var1 = this.token.getReceiverType();
            if (var1 == null) {
               var1 = TypeDescription.Generic.UNDEFINED;
            } else {
               var1 = (TypeDescription.Generic)var1.accept(new AttachmentVisitor(this));
            }

            return var1;
         }

         public TypeDescription.Generic getReturnType() {
            return (TypeDescription.Generic)this.token.getReturnType().accept(new AttachmentVisitor(this));
         }

         public TypeList.Generic getTypeVariables() {
            return new TypeList.Generic.ForDetachedTypes.OfTypeVariables(this, this.token.getTypeVariableTokens(), new AttachmentVisitor(this));
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class AttachmentVisitor extends TypeDescription.Generic.Visitor.Substitutor.WithoutTypeSubstitution {
            final TransformedMethod this$0;

            protected AttachmentVisitor(TransformedMethod var1) {
               this.this$0 = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.this$0.equals(((AttachmentVisitor)var1).this$0);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.this$0.hashCode();
            }

            public TypeDescription.Generic onTypeVariable(TypeDescription.Generic var1) {
               TypeList.Generic var2 = (TypeList.Generic)this.this$0.getTypeVariables().filter(ElementMatchers.named(var1.getSymbol()));
               TypeDescription.Generic var3;
               if (var2.isEmpty()) {
                  var3 = this.this$0.instrumentedType.findExpectedVariable(var1.getSymbol());
               } else {
                  var3 = (TypeDescription.Generic)var2.getOnly();
               }

               return new TypeDescription.Generic.OfTypeVariable.WithAnnotationOverlay(var3, var1);
            }
         }

         protected class TransformedParameter extends ParameterDescription.AbstractBase {
            private final int index;
            private final ParameterDescription.Token parameterToken;
            final TransformedMethod this$0;

            protected TransformedParameter(TransformedMethod var1, int var2, ParameterDescription.Token var3) {
               this.this$0 = var1;
               this.index = var2;
               this.parameterToken = var3;
            }

            public ParameterDescription.InDefinedShape asDefined() {
               return (ParameterDescription.InDefinedShape)this.this$0.methodDescription.getParameters().get(this.index);
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.parameterToken.getAnnotations();
            }

            public MethodDescription getDeclaringMethod() {
               return this.this$0;
            }

            public int getIndex() {
               return this.index;
            }

            public int getModifiers() {
               Integer var2 = this.parameterToken.getModifiers();
               int var1;
               if (var2 == null) {
                  var1 = super.getModifiers();
               } else {
                  var1 = var2;
               }

               return var1;
            }

            public String getName() {
               String var2 = this.parameterToken.getName();
               String var1 = var2;
               if (var2 == null) {
                  var1 = super.getName();
               }

               return var1;
            }

            public TypeDescription.Generic getType() {
               return (TypeDescription.Generic)this.parameterToken.getType().accept(this.this$0.new AttachmentVisitor(this.this$0));
            }

            public boolean hasModifiers() {
               boolean var1;
               if (this.parameterToken.getModifiers() != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean isNamed() {
               boolean var1;
               if (this.parameterToken.getName() != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }
         }

         protected class TransformedParameterList extends ParameterList.AbstractBase<ParameterDescription> {
            final TransformedMethod this$0;

            protected TransformedParameterList(TransformedMethod var1) {
               this.this$0 = var1;
            }

            public ParameterDescription get(int var1) {
               TransformedMethod var2 = this.this$0;
               return var2.new TransformedParameter(var2, var1, (ParameterDescription.Token)var2.token.getParameterTokens().get(var1));
            }

            public int size() {
               return this.this$0.token.getParameterTokens().size();
            }
         }
      }
   }

   public static enum NoOp implements Transformer<Object> {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public static <T> Transformer<T> make() {
         return INSTANCE;
      }

      public Object transform(TypeDescription var1, Object var2) {
         return var2;
      }
   }
}
