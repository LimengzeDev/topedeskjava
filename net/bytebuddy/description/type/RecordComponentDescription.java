package net.bytebuddy.description.type;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nonnull;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.DeclaredByType;
import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import net.bytebuddy.jar.asm.signature.SignatureWriter;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface RecordComponentDescription extends DeclaredByType.WithMandatoryDeclaration, NamedElement.WithDescriptor, AnnotationSource, ByteCodeElement.TypeDependant<InDefinedShape, Token> {
   Token asToken(ElementMatcher<? super TypeDescription> var1);

   MethodDescription getAccessor();

   TypeDescription.Generic getType();

   public abstract static class AbstractBase implements RecordComponentDescription {
      public Token asToken(ElementMatcher<? super TypeDescription> var1) {
         return new Token(this.getActualName(), (TypeDescription.Generic)this.getType().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1)), this.getDeclaredAnnotations());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof RecordComponentDescription)) {
            return false;
         } else {
            RecordComponentDescription var2 = (RecordComponentDescription)var1;
            return this.getActualName().equals(var2.getActualName());
         }
      }

      public String getDescriptor() {
         return this.getType().asErasure().getDescriptor();
      }

      @MaybeNull
      public String getGenericSignature() {
         TypeDescription.Generic var1 = this.getType();

         try {
            String var5;
            if (var1.getSort().isNonGeneric()) {
               var5 = NON_GENERIC_SIGNATURE;
            } else {
               SignatureWriter var3 = new SignatureWriter();
               TypeDescription.Generic.Visitor.ForSignatureVisitor var2 = new TypeDescription.Generic.Visitor.ForSignatureVisitor(var3);
               var5 = ((SignatureVisitor)var1.accept(var2)).toString();
            }

            return var5;
         } catch (GenericSignatureFormatError var4) {
            return NON_GENERIC_SIGNATURE;
         }
      }

      public int hashCode() {
         return this.getActualName().hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getType().getTypeName());
         var1.append(" ");
         var1.append(this.getActualName());
         return var1.toString();
      }
   }

   public static class ForLoadedRecordComponent extends InDefinedShape.AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      protected static final RecordComponent RECORD_COMPONENT;
      private final AnnotatedElement recordComponent;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         RECORD_COMPONENT = (RecordComponent)doPrivileged(JavaDispatcher.of(RecordComponent.class));
      }

      protected ForLoadedRecordComponent(AnnotatedElement var1) {
         this.recordComponent = var1;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static RecordComponentDescription of(Object var0) {
         if (RECORD_COMPONENT.isInstance(var0)) {
            return new ForLoadedRecordComponent((AnnotatedElement)var0);
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not a record component: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public MethodDescription.InDefinedShape getAccessor() {
         return new MethodDescription.ForLoadedMethod(RECORD_COMPONENT.getAccessor(this.recordComponent));
      }

      public String getActualName() {
         return RECORD_COMPONENT.getName(this.recordComponent);
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.ForLoadedAnnotations(this.recordComponent.getDeclaredAnnotations());
      }

      @Nonnull
      public TypeDescription getDeclaringType() {
         return TypeDescription.ForLoadedType.of(RECORD_COMPONENT.getDeclaringRecord(this.recordComponent));
      }

      @MaybeNull
      public String getGenericSignature() {
         return RECORD_COMPONENT.getGenericSignature(this.recordComponent);
      }

      public TypeDescription.Generic getType() {
         return new TypeDescription.Generic.LazyProjection.OfRecordComponent(this.recordComponent);
      }

      @JavaDispatcher.Proxied("java.lang.reflect.RecordComponent")
      protected interface RecordComponent {
         @JavaDispatcher.Proxied("getAccessor")
         Method getAccessor(Object var1);

         @JavaDispatcher.Proxied("getAnnotatedType")
         AnnotatedElement getAnnotatedType(Object var1);

         @JavaDispatcher.Proxied("getDeclaringRecord")
         Class<?> getDeclaringRecord(Object var1);

         @JavaDispatcher.Proxied("getGenericSignature")
         @MaybeNull
         String getGenericSignature(Object var1);

         @JavaDispatcher.Proxied("getGenericType")
         Type getGenericType(Object var1);

         @JavaDispatcher.Proxied("getName")
         String getName(Object var1);

         @JavaDispatcher.Proxied("getType")
         Class<?> getType(Object var1);

         @JavaDispatcher.Instance
         @JavaDispatcher.Proxied("isInstance")
         boolean isInstance(Object var1);
      }
   }

   public interface InDefinedShape extends RecordComponentDescription {
      MethodDescription.InDefinedShape getAccessor();

      @Nonnull
      TypeDescription getDeclaringType();

      public abstract static class AbstractBase extends AbstractBase implements InDefinedShape {
         public InDefinedShape asDefined() {
            return this;
         }

         public MethodDescription.InDefinedShape getAccessor() {
            return (MethodDescription.InDefinedShape)((MethodList)this.getDeclaringType().getDeclaredMethods().filter(ElementMatchers.named(this.getActualName()))).getOnly();
         }
      }
   }

   public interface InGenericShape extends RecordComponentDescription {
      MethodDescription.InGenericShape getAccessor();
   }

   public static class Latent extends InDefinedShape.AbstractBase {
      private final List<? extends AnnotationDescription> annotations;
      private final TypeDescription declaringType;
      private final String name;
      private final TypeDescription.Generic type;

      public Latent(TypeDescription var1, String var2, TypeDescription.Generic var3, List<? extends AnnotationDescription> var4) {
         this.declaringType = var1;
         this.name = var2;
         this.type = var3;
         this.annotations = var4;
      }

      public Latent(TypeDescription var1, Token var2) {
         this(var1, var2.getName(), var2.getType(), var2.getAnnotations());
      }

      public String getActualName() {
         return this.name;
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Explicit(this.annotations);
      }

      @Nonnull
      public TypeDescription getDeclaringType() {
         return this.declaringType;
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)this.type.accept(TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((RecordComponentDescription)this));
      }
   }

   public static class Token implements ByteCodeElement.Token<Token> {
      private final List<? extends AnnotationDescription> annotations;
      private transient int hashCode;
      private final String name;
      private final TypeDescription.Generic type;

      public Token(String var1, TypeDescription.Generic var2) {
         this(var1, var2, Collections.emptyList());
      }

      public Token(String var1, TypeDescription.Generic var2, List<? extends AnnotationDescription> var3) {
         this.name = var1;
         this.type = var2;
         this.annotations = var3;
      }

      public Token accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1) {
         return new Token(this.name, (TypeDescription.Generic)this.type.accept(var1), this.annotations);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Token var3 = (Token)var1;
            if (!this.name.equals(var3.name) || !this.type.equals(var3.type) || !this.annotations.equals(var3.annotations)) {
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
            var1 = (this.name.hashCode() * 31 + this.type.hashCode()) * 31 + this.annotations.hashCode();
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
      private final RecordComponentDescription recordComponentDescription;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(TypeDescription.Generic var1, RecordComponentDescription var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringType = var1;
         this.recordComponentDescription = var2;
         this.visitor = var3;
      }

      public InDefinedShape asDefined() {
         return (InDefinedShape)this.recordComponentDescription.asDefined();
      }

      public MethodDescription.InGenericShape getAccessor() {
         return (MethodDescription.InGenericShape)((MethodList)this.declaringType.getDeclaredMethods().filter(ElementMatchers.named(this.getActualName()))).getOnly();
      }

      public String getActualName() {
         return this.recordComponentDescription.getActualName();
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.recordComponentDescription.getDeclaredAnnotations();
      }

      @Nonnull
      public TypeDefinition getDeclaringType() {
         return this.declaringType;
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)this.recordComponentDescription.getType().accept(this.visitor);
      }
   }
}
