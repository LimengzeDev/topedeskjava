package net.bytebuddy.description.method;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.DeclaredByType;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.description.TypeVariableSource;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.description.type.TypeVariableToken;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import net.bytebuddy.jar.asm.signature.SignatureWriter;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodDescription extends TypeVariableSource, ModifierReviewable.ForMethodDescription, DeclaredByType.WithMandatoryDeclaration, ByteCodeElement.Member, ByteCodeElement.TypeDependant<InDefinedShape, Token> {
   String CONSTRUCTOR_INTERNAL_NAME = "<init>";
   String TYPE_INITIALIZER_INTERNAL_NAME = "<clinit>";
   int TYPE_INITIALIZER_MODIFIER = 8;
   @AlwaysNull
   InDefinedShape UNDEFINED;

   SignatureToken asSignatureToken();

   TypeToken asTypeToken();

   int getActualModifiers();

   int getActualModifiers(boolean var1);

   int getActualModifiers(boolean var1, Visibility var2);

   @MaybeNull
   <T> T getDefaultValue(Class<T> var1);

   @MaybeNull
   AnnotationValue<?, ?> getDefaultValue();

   TypeList.Generic getExceptionTypes();

   ParameterList<?> getParameters();

   @MaybeNull
   TypeDescription.Generic getReceiverType();

   TypeDescription.Generic getReturnType();

   int getStackSize();

   boolean isBridgeCompatible(TypeToken var1);

   boolean isConstantBootstrap();

   boolean isConstantBootstrap(List<? extends TypeDefinition> var1);

   boolean isConstructor();

   boolean isDefaultMethod();

   boolean isDefaultValue();

   boolean isDefaultValue(AnnotationValue<?, ?> var1);

   boolean isInvokableOn(TypeDescription var1);

   boolean isInvokeBootstrap();

   boolean isInvokeBootstrap(List<? extends TypeDefinition> var1);

   boolean isMethod();

   boolean isSpecializableFor(TypeDescription var1);

   boolean isTypeInitializer();

   boolean isVirtual();

   boolean represents(Constructor<?> var1);

   boolean represents(Method var1);

   public abstract static class AbstractBase extends TypeVariableSource.AbstractBase implements MethodDescription {
      private static final int SOURCE_MODIFIERS = 1343;
      private transient int hashCode;

      private static boolean isAnnotationType(TypeDescription var0, AnnotationDescription... var1) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (!var1[var2].getAnnotationType().equals(var0)) {
               return false;
            }
         }

         return true;
      }

      private boolean isBootstrap(TypeDescription var1) {
         TypeList var7 = this.getParameters().asTypeList().asErasures();
         int var2 = var7.size();
         boolean var6 = false;
         boolean var4 = false;
         boolean var5 = false;
         if (var2 == 0) {
            return false;
         } else if (var2 != 1) {
            boolean var3;
            if (var2 == 2) {
               var3 = var4;
               if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().isAssignableTo((TypeDescription)var7.get(0))) {
                  var3 = var4;
                  if (((TypeDescription)var7.get(1)).represents(Object[].class)) {
                     var3 = true;
                  }
               }

               return var3;
            } else if (var2 != 3) {
               var3 = var5;
               if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().isAssignableTo((TypeDescription)var7.get(0))) {
                  if (!((TypeDescription)var7.get(1)).represents(Object.class)) {
                     var3 = var5;
                     if (!((TypeDescription)var7.get(1)).represents(String.class)) {
                        return var3;
                     }
                  }

                  var3 = var5;
                  if (((TypeDescription)var7.get(2)).isAssignableFrom(var1)) {
                     var3 = true;
                  }
               }

               return var3;
            } else {
               var3 = var6;
               if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().isAssignableTo((TypeDescription)var7.get(0))) {
                  if (!((TypeDescription)var7.get(1)).represents(Object.class)) {
                     var3 = var6;
                     if (!((TypeDescription)var7.get(1)).represents(String.class)) {
                        return var3;
                     }
                  }

                  if (!((TypeDescription)var7.get(2)).isArray() || !((TypeDescription)var7.get(2)).getComponentType().isAssignableFrom(var1)) {
                     var3 = var6;
                     if (!((TypeDescription)var7.get(2)).isAssignableFrom(var1)) {
                        return var3;
                     }
                  }

                  var3 = true;
               }

               return var3;
            }
         } else {
            return ((TypeDescription)var7.getOnly()).represents(Object[].class);
         }
      }

      private boolean isBootstrapping(List<? extends TypeDefinition> var1) {
         TypeList var5 = this.getParameters().asTypeList().asErasures();
         int var2 = var5.size();
         boolean var4 = false;
         if (var2 < 4) {
            if (var1.isEmpty()) {
               return true;
            } else if (((TypeDescription)var5.get(var5.size() - 1)).isArray()) {
               Iterator var9 = var1.iterator();

               do {
                  if (!var9.hasNext()) {
                     return true;
                  }
               } while(((TypeDefinition)var9.next()).asErasure().isAssignableTo(((TypeDescription)var5.get(var5.size() - 1)).getComponentType()));

               return false;
            } else {
               return false;
            }
         } else {
            Iterator var10 = ((TypeList)var5.subList(3, var5.size())).iterator();
            Iterator var7 = var1.iterator();

            TypeDescription var6;
            TypeDefinition var8;
            do {
               if (!var7.hasNext()) {
                  if (var10.hasNext()) {
                     boolean var3 = var4;
                     if (((TypeDescription)var10.next()).isArray()) {
                        var3 = var4;
                        if (!var10.hasNext()) {
                           var3 = true;
                        }
                     }

                     return var3;
                  }

                  return true;
               }

               var8 = (TypeDefinition)var7.next();
               if (!var10.hasNext()) {
                  return false;
               }

               var6 = (TypeDescription)var10.next();
               if (!var10.hasNext() && var6.isArray()) {
                  return true;
               }
            } while(var8.asErasure().isAssignableTo(var6));

            return false;
         }
      }

      private static boolean isEnumerationType(TypeDescription var0, EnumerationDescription... var1) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (!var1[var2].getEnumerationType().equals(var0)) {
               return false;
            }
         }

         return true;
      }

      public <T> T accept(TypeVariableSource.Visitor<T> var1) {
         return var1.onMethod((InDefinedShape)this.asDefined());
      }

      public SignatureToken asSignatureToken() {
         return new SignatureToken(this.getInternalName(), this.getReturnType().asErasure(), this.getParameters().asTypeList().asErasures());
      }

      public Token asToken(ElementMatcher<? super TypeDescription> var1) {
         TypeDescription.Generic var10 = this.getReceiverType();
         String var4 = this.getInternalName();
         int var2 = this.getModifiers();
         ByteCodeElement.Token.TokenList var8 = this.getTypeVariables().asTokenList(var1);
         TypeDescription.Generic var9 = (TypeDescription.Generic)this.getReturnType().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1));
         ByteCodeElement.Token.TokenList var3 = this.getParameters().asTokenList(var1);
         TypeList.Generic var7 = this.getExceptionTypes().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1));
         AnnotationList var6 = this.getDeclaredAnnotations();
         AnnotationValue var5 = this.getDefaultValue();
         TypeDescription.Generic var11;
         if (var10 == null) {
            var11 = TypeDescription.Generic.UNDEFINED;
         } else {
            var11 = (TypeDescription.Generic)var10.accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1));
         }

         return new Token(var4, var2, var8, var9, var3, var7, var6, var5, var11);
      }

      public TypeToken asTypeToken() {
         return new TypeToken(this.getReturnType().asErasure(), this.getParameters().asTypeList().asErasures());
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MethodDescription)) {
            return false;
         } else {
            MethodDescription var3 = (MethodDescription)var1;
            if (!this.getInternalName().equals(var3.getInternalName()) || !this.getDeclaringType().equals(var3.getDeclaringType()) || !this.getReturnType().asErasure().equals(var3.getReturnType().asErasure()) || !this.getParameters().asTypeList().asErasures().equals(var3.getParameters().asTypeList().asErasures())) {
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

      public int getActualModifiers(boolean var1) {
         int var2;
         if (var1) {
            var2 = this.getActualModifiers() & -1281;
         } else {
            var2 = this.getActualModifiers() & -257 | 1024;
         }

         return var2;
      }

      public int getActualModifiers(boolean var1, Visibility var2) {
         return ModifierContributor.Resolver.of((Collection)Collections.singleton(this.getVisibility().expandTo(var2))).resolve(this.getActualModifiers(var1));
      }

      public String getActualName() {
         String var1;
         if (this.isMethod()) {
            var1 = this.getName();
         } else {
            var1 = "";
         }

         return var1;
      }

      @MaybeNull
      public <T> T getDefaultValue(Class<T> var1) {
         return var1.cast(this.getDefaultValue());
      }

      public String getDescriptor() {
         StringBuilder var2 = new StringBuilder();
         var2.append('(');
         Iterator var1 = this.getParameters().asTypeList().asErasures().iterator();

         while(var1.hasNext()) {
            var2.append(((TypeDescription)var1.next()).getDescriptor());
         }

         var2.append(')');
         var2.append(this.getReturnType().asErasure().getDescriptor());
         return var2.toString();
      }

      @MaybeNull
      public TypeVariableSource getEnclosingSource() {
         Object var1;
         if (this.isStatic()) {
            var1 = TypeVariableSource.UNDEFINED;
         } else {
            var1 = this.getDeclaringType().asErasure();
         }

         return (TypeVariableSource)var1;
      }

      @MaybeNull
      public String getGenericSignature() {
         SignatureWriter var4;
         Iterator var5;
         boolean var10001;
         try {
            var4 = new SignatureWriter();
            var5 = this.getTypeVariables().iterator();
         } catch (GenericSignatureFormatError var26) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         boolean var1 = false;

         TypeDescription.Generic var3;
         TypeDescription.Generic.Visitor.ForSignatureVisitor var6;
         while(true) {
            Iterator var7;
            try {
               if (!var5.hasNext()) {
                  break;
               }

               var3 = (TypeDescription.Generic)var5.next();
               var4.visitFormalTypeParameter(var3.getSymbol());
               var7 = var3.getUpperBounds().iterator();
            } catch (GenericSignatureFormatError var24) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }

            var1 = true;

            while(true) {
               TypeDescription.Generic var8;
               try {
                  if (!var7.hasNext()) {
                     break;
                  }

                  var8 = (TypeDescription.Generic)var7.next();
                  var6 = new TypeDescription.Generic.Visitor.ForSignatureVisitor;
               } catch (GenericSignatureFormatError var25) {
                  var10001 = false;
                  return NON_GENERIC_SIGNATURE;
               }

               SignatureVisitor var27;
               if (var1) {
                  try {
                     var27 = var4.visitClassBound();
                  } catch (GenericSignatureFormatError var23) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               } else {
                  try {
                     var27 = var4.visitInterfaceBound();
                  } catch (GenericSignatureFormatError var22) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               }

               try {
                  var6.<init>(var27);
                  var8.accept(var6);
               } catch (GenericSignatureFormatError var21) {
                  var10001 = false;
                  return NON_GENERIC_SIGNATURE;
               }

               var1 = false;
            }

            var1 = true;
         }

         Iterator var28;
         try {
            var28 = this.getParameters().asTypeList().iterator();
         } catch (GenericSignatureFormatError var18) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         while(true) {
            TypeDescription.Generic var30;
            try {
               if (!var28.hasNext()) {
                  break;
               }

               var30 = (TypeDescription.Generic)var28.next();
               var6 = new TypeDescription.Generic.Visitor.ForSignatureVisitor(var4.visitParameterType());
               var30.accept(var6);
            } catch (GenericSignatureFormatError var19) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }

            label140: {
               if (!var1) {
                  try {
                     if (var30.getSort().isNonGeneric()) {
                        break label140;
                     }
                  } catch (GenericSignatureFormatError var20) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               }

               var1 = true;
               continue;
            }

            var1 = false;
         }

         try {
            var3 = this.getReturnType();
            TypeDescription.Generic.Visitor.ForSignatureVisitor var31 = new TypeDescription.Generic.Visitor.ForSignatureVisitor(var4.visitReturnType());
            var3.accept(var31);
         } catch (GenericSignatureFormatError var17) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         label124: {
            label123: {
               if (!var1) {
                  try {
                     if (var3.getSort().isNonGeneric()) {
                        break label123;
                     }
                  } catch (GenericSignatureFormatError var16) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               }

               var1 = true;
               break label124;
            }

            var1 = false;
         }

         TypeList.Generic var29;
         try {
            var29 = this.getExceptionTypes();
         } catch (GenericSignatureFormatError var15) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         boolean var2 = var1;

         label111: {
            try {
               if (((TypeList.Generic)var29.filter(ElementMatchers.not(ElementMatchers.ofSort(TypeDefinition.Sort.NON_GENERIC)))).isEmpty()) {
                  break label111;
               }

               var5 = var29.iterator();
            } catch (GenericSignatureFormatError var13) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }

            while(true) {
               var2 = var1;

               try {
                  if (!var5.hasNext()) {
                     break;
                  }

                  var3 = (TypeDescription.Generic)var5.next();
                  var6 = new TypeDescription.Generic.Visitor.ForSignatureVisitor(var4.visitExceptionType());
                  var3.accept(var6);
               } catch (GenericSignatureFormatError var12) {
                  var10001 = false;
                  return NON_GENERIC_SIGNATURE;
               }

               label107: {
                  if (!var1) {
                     try {
                        if (var3.getSort().isNonGeneric()) {
                           break label107;
                        }
                     } catch (GenericSignatureFormatError var14) {
                        var10001 = false;
                        return NON_GENERIC_SIGNATURE;
                     }
                  }

                  var1 = true;
                  continue;
               }

               var1 = false;
            }
         }

         String var32;
         if (var2) {
            try {
               var32 = var4.toString();
            } catch (GenericSignatureFormatError var11) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }
         } else {
            try {
               var32 = NON_GENERIC_SIGNATURE;
            } catch (GenericSignatureFormatError var10) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }
         }

         try {
            return var32;
         } catch (GenericSignatureFormatError var9) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }
      }

      public String getName() {
         String var1;
         if (this.isMethod()) {
            var1 = this.getInternalName();
         } else {
            var1 = this.getDeclaringType().asErasure().getName();
         }

         return var1;
      }

      public int getStackSize() {
         return this.getParameters().asTypeList().getStackSize() + (this.isStatic() ^ 1);
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = (((this.getDeclaringType().hashCode() + 17) * 31 + this.getInternalName().hashCode()) * 31 + this.getReturnType().asErasure().hashCode()) * 31 + this.getParameters().asTypeList().asErasures().hashCode();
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
         if ((this.isVirtual() || this.getDeclaringType().asErasure().isVisibleTo(var1)) && (this.isPublic() || var1.equals(this.getDeclaringType().asErasure()) || !this.isPrivate() && var1.isSamePackage(this.getDeclaringType().asErasure())) || this.isPrivate() && var1.isNestMateOf(this.getDeclaringType().asErasure())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean isBridgeCompatible(TypeToken var1) {
         TypeList var6 = this.getParameters().asTypeList().asErasures();
         List var7 = var1.getParameterTypes();
         int var3 = var6.size();
         int var2 = var7.size();
         boolean var5 = false;
         if (var3 != var2) {
            return false;
         } else {
            for(var2 = 0; var2 < var6.size(); ++var2) {
               if (!((TypeDescription)var6.get(var2)).equals(var7.get(var2)) && (((TypeDescription)var6.get(var2)).isPrimitive() || ((TypeDescription)var7.get(var2)).isPrimitive())) {
                  return false;
               }
            }

            TypeDescription var9 = this.getReturnType().asErasure();
            TypeDescription var8 = var1.getReturnType();
            boolean var4;
            if (!var9.equals(var8)) {
               var4 = var5;
               if (var9.isPrimitive()) {
                  return var4;
               }

               var4 = var5;
               if (var8.isPrimitive()) {
                  return var4;
               }
            }

            var4 = true;
            return var4;
         }
      }

      public boolean isConstantBootstrap() {
         return this.isBootstrap(TypeDescription.ForLoadedType.of(Class.class));
      }

      public boolean isConstantBootstrap(List<? extends TypeDefinition> var1) {
         boolean var2;
         if (this.isConstantBootstrap() && this.isBootstrapping(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean isConstructor() {
         return "<init>".equals(this.getInternalName());
      }

      public boolean isDefaultMethod() {
         boolean var1;
         if (!this.isAbstract() && !this.isBridge() && this.getDeclaringType().isInterface()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isDefaultValue() {
         boolean var1;
         if (!this.isConstructor() && !this.isStatic() && this.getReturnType().asErasure().isAnnotationReturnType() && this.getParameters().isEmpty()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isDefaultValue(AnnotationValue<?, ?> var1) {
         boolean var2 = this.isDefaultValue();
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            TypeDescription var4 = this.getReturnType().asErasure();
            Object var5 = var1.resolve();
            if ((!var4.represents(Boolean.TYPE) || !(var5 instanceof Boolean)) && (!var4.represents(Byte.TYPE) || !(var5 instanceof Byte)) && (!var4.represents(Character.TYPE) || !(var5 instanceof Character)) && (!var4.represents(Short.TYPE) || !(var5 instanceof Short)) && (!var4.represents(Integer.TYPE) || !(var5 instanceof Integer)) && (!var4.represents(Long.TYPE) || !(var5 instanceof Long)) && (!var4.represents(Float.TYPE) || !(var5 instanceof Float)) && (!var4.represents(Double.TYPE) || !(var5 instanceof Double)) && (!var4.represents(String.class) || !(var5 instanceof String)) && (!var4.isAssignableTo(Enum.class) || !(var5 instanceof EnumerationDescription) || !isEnumerationType(var4, (EnumerationDescription)var5)) && (!var4.isAssignableTo(Annotation.class) || !(var5 instanceof AnnotationDescription) || !isAnnotationType(var4, (AnnotationDescription)var5)) && (!var4.represents(Class.class) || !(var5 instanceof TypeDescription)) && (!var4.represents(boolean[].class) || !(var5 instanceof boolean[])) && (!var4.represents(byte[].class) || !(var5 instanceof byte[])) && (!var4.represents(char[].class) || !(var5 instanceof char[])) && (!var4.represents(short[].class) || !(var5 instanceof short[])) && (!var4.represents(int[].class) || !(var5 instanceof int[])) && (!var4.represents(long[].class) || !(var5 instanceof long[])) && (!var4.represents(float[].class) || !(var5 instanceof float[])) && (!var4.represents(double[].class) || !(var5 instanceof double[])) && (!var4.represents(String[].class) || !(var5 instanceof String[])) && (!var4.isAssignableTo(Enum[].class) || !(var5 instanceof EnumerationDescription[]) || !isEnumerationType(var4.getComponentType(), (EnumerationDescription[])var5)) && (!var4.isAssignableTo(Annotation[].class) || !(var5 instanceof AnnotationDescription[]) || !isAnnotationType(var4.getComponentType(), (AnnotationDescription[])var5))) {
               var2 = var3;
               if (!var4.represents(Class[].class)) {
                  return var2;
               }

               var2 = var3;
               if (!(var5 instanceof TypeDescription[])) {
                  return var2;
               }
            }

            var2 = true;
            return var2;
         }
      }

      public boolean isGenerified() {
         return this.getTypeVariables().isEmpty() ^ true;
      }

      public boolean isInferrable() {
         return true;
      }

      public boolean isInvokableOn(TypeDescription var1) {
         boolean var2;
         label29: {
            if (!this.isStatic() && !this.isTypeInitializer() && this.isVisibleTo(var1)) {
               if (this.isVirtual()) {
                  if (this.getDeclaringType().asErasure().isAssignableFrom(var1)) {
                     break label29;
                  }
               } else if (this.getDeclaringType().asErasure().equals(var1)) {
                  break label29;
               }
            }

            var2 = false;
            return var2;
         }

         var2 = true;
         return var2;
      }

      public boolean isInvokeBootstrap() {
         TypeDescription var1 = this.getReturnType().asErasure();
         return (!this.isMethod() || this.isStatic() && (JavaType.CALL_SITE.getTypeStub().isAssignableFrom(var1) || JavaType.CALL_SITE.getTypeStub().isAssignableTo(var1))) && (!this.isConstructor() || JavaType.CALL_SITE.getTypeStub().isAssignableFrom(this.getDeclaringType().asErasure())) ? this.isBootstrap(JavaType.METHOD_TYPE.getTypeStub()) : false;
      }

      public boolean isInvokeBootstrap(List<? extends TypeDefinition> var1) {
         boolean var2;
         if (this.isInvokeBootstrap() && this.isBootstrapping(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean isMethod() {
         boolean var1;
         if (!this.isConstructor() && !this.isTypeInitializer()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isSpecializableFor(TypeDescription var1) {
         boolean var2 = this.isStatic();
         boolean var3 = false;
         if (var2) {
            return false;
         } else if (!this.isPrivate() && !this.isConstructor()) {
            var2 = var3;
            if (!this.isAbstract()) {
               var2 = var3;
               if (this.getDeclaringType().asErasure().isAssignableFrom(var1)) {
                  var2 = true;
               }
            }

            return var2;
         } else {
            return this.getDeclaringType().equals(var1);
         }
      }

      public boolean isTypeInitializer() {
         return "<clinit>".equals(this.getInternalName());
      }

      public boolean isVirtual() {
         boolean var1;
         if (!this.isConstructor() && !this.isPrivate() && !this.isStatic() && !this.isTypeInitializer()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isVisibleTo(TypeDescription var1) {
         boolean var2;
         if ((this.isVirtual() || this.getDeclaringType().asErasure().isVisibleTo(var1)) && (this.isPublic() || var1.equals(this.getDeclaringType().asErasure()) || this.isProtected() && this.getDeclaringType().asErasure().isAssignableFrom(var1) || !this.isPrivate() && var1.isSamePackage(this.getDeclaringType().asErasure()) || this.isPrivate() && var1.isNestMateOf(this.getDeclaringType().asErasure()))) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean represents(Constructor<?> var1) {
         return this.equals(new ForLoadedConstructor(var1));
      }

      public boolean represents(Method var1) {
         return this.equals(new ForLoadedMethod(var1));
      }

      public String toGenericString() {
         StringBuilder var3 = new StringBuilder();
         int var1 = this.getModifiers() & 1343;
         if (var1 != 0) {
            var3.append(Modifier.toString(var1));
            var3.append(' ');
         }

         if (this.isMethod()) {
            var3.append(this.getReturnType().getActualName());
            var3.append(' ');
            var3.append(this.getDeclaringType().asErasure().getActualName());
            var3.append('.');
         }

         var3.append(this.getName());
         var3.append('(');
         Iterator var4 = this.getParameters().asTypeList().iterator();
         boolean var2 = true;

         TypeDescription.Generic var5;
         boolean var6;
         for(var6 = true; var4.hasNext(); var3.append(var5.getActualName())) {
            var5 = (TypeDescription.Generic)var4.next();
            if (!var6) {
               var3.append(',');
            } else {
               var6 = false;
            }
         }

         var3.append(')');
         TypeList.Generic var7 = this.getExceptionTypes();
         if (!var7.isEmpty()) {
            var3.append(" throws ");
            Iterator var9 = var7.iterator();

            TypeDescription.Generic var8;
            for(var6 = var2; var9.hasNext(); var3.append(var8.getActualName())) {
               var8 = (TypeDescription.Generic)var9.next();
               if (!var6) {
                  var3.append(',');
               } else {
                  var6 = false;
               }
            }
         }

         return var3.toString();
      }

      protected String toSafeString() {
         StringBuilder var2 = new StringBuilder();
         int var1 = this.getModifiers() & 1343;
         if (var1 != 0) {
            var2.append(Modifier.toString(var1));
            var2.append(' ');
         }

         if (this.isMethod()) {
            var2.append(this.getReturnType().asErasure().getActualName());
            var2.append(' ');
            var2.append(this.getDeclaringType().asErasure().getActualName());
            var2.append('.');
         }

         var2.append(this.getName());
         var2.append("(?)");
         return var2.toString();
      }

      public String toString() {
         StringBuilder var3 = new StringBuilder();
         int var1 = this.getModifiers() & 1343;
         if (var1 != 0) {
            var3.append(Modifier.toString(var1));
            var3.append(' ');
         }

         if (this.isMethod()) {
            var3.append(this.getReturnType().asErasure().getActualName());
            var3.append(' ');
            var3.append(this.getDeclaringType().asErasure().getActualName());
            var3.append('.');
         }

         var3.append(this.getName());
         var3.append('(');
         Iterator var4 = this.getParameters().asTypeList().asErasures().iterator();
         boolean var2 = true;

         TypeDescription var5;
         boolean var6;
         for(var6 = true; var4.hasNext(); var3.append(var5.getActualName())) {
            var5 = (TypeDescription)var4.next();
            if (!var6) {
               var3.append(',');
            } else {
               var6 = false;
            }
         }

         var3.append(')');
         TypeList var7 = this.getExceptionTypes().asErasures();
         if (!var7.isEmpty()) {
            var3.append(" throws ");
            Iterator var9 = var7.iterator();

            TypeDescription var8;
            for(var6 = var2; var9.hasNext(); var3.append(var8.getActualName())) {
               var8 = (TypeDescription)var9.next();
               if (!var6) {
                  var3.append(',');
               } else {
                  var6 = false;
               }
            }
         }

         return var3.toString();
      }
   }

   public static class ForLoadedConstructor extends InDefinedShape.AbstractBase.ForLoadedExecutable<Constructor<?>> implements ParameterDescription.ForLoadedParameter.ParameterAnnotationSource {
      private transient AnnotationList declaredAnnotations;
      private transient Annotation[][] parameterAnnotations;
      private transient ParameterList parameters;

      public ForLoadedConstructor(Constructor<?> var1) {
         super(var1);
      }

      @CachedReturnPlugin.Enhance("declaredAnnotations")
      public AnnotationList getDeclaredAnnotations() {
         Object var1;
         if (this.declaredAnnotations != null) {
            var1 = null;
         } else {
            var1 = new AnnotationList.ForLoadedAnnotations(((Constructor)this.executable).getDeclaredAnnotations());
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
         return TypeDescription.ForLoadedType.of(((Constructor)this.executable).getDeclaringClass());
      }

      @AlwaysNull
      public AnnotationValue<?, ?> getDefaultValue() {
         return AnnotationValue.UNDEFINED;
      }

      public String getDescriptor() {
         return Type.getConstructorDescriptor((Constructor)this.executable);
      }

      public TypeList.Generic getExceptionTypes() {
         return new TypeList.Generic.OfConstructorExceptionTypes((Constructor)this.executable);
      }

      public String getInternalName() {
         return "<init>";
      }

      public int getModifiers() {
         return ((Constructor)this.executable).getModifiers();
      }

      public String getName() {
         return ((Constructor)this.executable).getName();
      }

      @CachedReturnPlugin.Enhance("parameterAnnotations")
      public Annotation[][] getParameterAnnotations() {
         Annotation[][] var1;
         if (this.parameterAnnotations != null) {
            var1 = null;
         } else {
            var1 = ((Constructor)this.executable).getParameterAnnotations();
         }

         if (var1 == null) {
            var1 = (Annotation[][])this.parameterAnnotations;
         } else {
            this.parameterAnnotations = var1;
         }

         return var1;
      }

      @CachedReturnPlugin.Enhance("parameters")
      public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
         ParameterList var1;
         if (this.parameters != null) {
            var1 = null;
         } else {
            var1 = ParameterList.ForLoadedExecutable.of((Constructor)((Constructor)this.executable), this);
         }

         if (var1 == null) {
            var1 = this.parameters;
            ParameterList var2 = (ParameterList)var1;
         } else {
            this.parameters = var1;
         }

         return var1;
      }

      public TypeDescription.Generic getReturnType() {
         return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
      }

      public TypeList.Generic getTypeVariables() {
         return TypeList.Generic.ForLoadedTypes.OfTypeVariables.of((GenericDeclaration)this.executable);
      }

      public boolean isConstructor() {
         return true;
      }

      public boolean isSynthetic() {
         return ((Constructor)this.executable).isSynthetic();
      }

      public boolean isTypeInitializer() {
         return false;
      }

      public boolean represents(Constructor<?> var1) {
         boolean var2;
         if (!((Constructor)this.executable).equals(var1) && !this.equals(new ForLoadedConstructor(var1))) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean represents(Method var1) {
         return false;
      }
   }

   public static class ForLoadedMethod extends InDefinedShape.AbstractBase.ForLoadedExecutable<Method> implements ParameterDescription.ForLoadedParameter.ParameterAnnotationSource {
      private transient AnnotationList declaredAnnotations;
      private transient Annotation[][] parameterAnnotations;
      private transient ParameterList parameters;

      public ForLoadedMethod(Method var1) {
         super(var1);
      }

      @CachedReturnPlugin.Enhance("declaredAnnotations")
      public AnnotationList getDeclaredAnnotations() {
         Object var1;
         if (this.declaredAnnotations != null) {
            var1 = null;
         } else {
            var1 = new AnnotationList.ForLoadedAnnotations(((Method)this.executable).getDeclaredAnnotations());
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
         return TypeDescription.ForLoadedType.of(((Method)this.executable).getDeclaringClass());
      }

      @MaybeNull
      public AnnotationValue<?, ?> getDefaultValue() {
         Object var1 = ((Method)this.executable).getDefaultValue();
         AnnotationValue var2;
         if (var1 == null) {
            var2 = AnnotationValue.UNDEFINED;
         } else {
            var2 = AnnotationDescription.ForLoadedAnnotation.asValue(var1, ((Method)this.executable).getReturnType());
         }

         return var2;
      }

      public String getDescriptor() {
         return Type.getMethodDescriptor((Method)this.executable);
      }

      public TypeList.Generic getExceptionTypes() {
         return (TypeList.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? new TypeList.Generic.ForLoadedTypes(((Method)this.executable).getExceptionTypes()) : new TypeList.Generic.OfMethodExceptionTypes((Method)this.executable));
      }

      public String getInternalName() {
         return ((Method)this.executable).getName();
      }

      public Method getLoadedMethod() {
         return (Method)this.executable;
      }

      public int getModifiers() {
         return ((Method)this.executable).getModifiers();
      }

      public String getName() {
         return ((Method)this.executable).getName();
      }

      @CachedReturnPlugin.Enhance("parameterAnnotations")
      public Annotation[][] getParameterAnnotations() {
         Annotation[][] var1;
         if (this.parameterAnnotations != null) {
            var1 = null;
         } else {
            var1 = ((Method)this.executable).getParameterAnnotations();
         }

         if (var1 == null) {
            var1 = (Annotation[][])this.parameterAnnotations;
         } else {
            this.parameterAnnotations = var1;
         }

         return var1;
      }

      @CachedReturnPlugin.Enhance("parameters")
      public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
         ParameterList var1;
         if (this.parameters != null) {
            var1 = null;
         } else {
            var1 = ParameterList.ForLoadedExecutable.of((Method)((Method)this.executable), this);
         }

         if (var1 == null) {
            var1 = this.parameters;
            ParameterList var2 = (ParameterList)var1;
         } else {
            this.parameters = var1;
         }

         return var1;
      }

      public TypeDescription.Generic getReturnType() {
         return (TypeDescription.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(((Method)this.executable).getReturnType()) : new TypeDescription.Generic.LazyProjection.ForLoadedReturnType((Method)this.executable));
      }

      public TypeList.Generic getTypeVariables() {
         return (TypeList.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? new TypeList.Generic.Empty() : TypeList.Generic.ForLoadedTypes.OfTypeVariables.of((GenericDeclaration)this.executable));
      }

      public boolean isBridge() {
         return ((Method)this.executable).isBridge();
      }

      public boolean isConstructor() {
         return false;
      }

      public boolean isSynthetic() {
         return ((Method)this.executable).isSynthetic();
      }

      public boolean isTypeInitializer() {
         return false;
      }

      public boolean represents(Constructor<?> var1) {
         return false;
      }

      public boolean represents(Method var1) {
         boolean var2;
         if (!((Method)this.executable).equals(var1) && !this.equals(new ForLoadedMethod(var1))) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   }

   public interface InDefinedShape extends MethodDescription {
      @Nonnull
      TypeDescription getDeclaringType();

      ParameterList<ParameterDescription.InDefinedShape> getParameters();

      public abstract static class AbstractBase extends AbstractBase implements InDefinedShape {
         public InDefinedShape asDefined() {
            return this;
         }

         @MaybeNull
         public TypeDescription.Generic getReceiverType() {
            if (this.isStatic()) {
               return TypeDescription.Generic.UNDEFINED;
            } else if (this.isConstructor()) {
               TypeDescription var1 = this.getDeclaringType();
               TypeDescription var2 = this.getDeclaringType().getEnclosingType();
               if (var2 == null) {
                  return TypeDescription.Generic.OfParameterizedType.ForGenerifiedErasure.of(var1);
               } else {
                  TypeDescription.Generic var3;
                  if (var1.isStatic()) {
                     var3 = var2.asGenericType();
                  } else {
                     var3 = TypeDescription.Generic.OfParameterizedType.ForGenerifiedErasure.of(var2);
                  }

                  return var3;
               }
            } else {
               return TypeDescription.Generic.OfParameterizedType.ForGenerifiedErasure.of(this.getDeclaringType());
            }
         }

         @JavaDispatcher.Proxied("java.lang.reflect.Executable")
         protected interface Executable {
            @JavaDispatcher.Defaults
            @JavaDispatcher.Proxied("getAnnotatedReceiverType")
            @MaybeNull
            AnnotatedElement getAnnotatedReceiverType(Object var1);
         }

         protected abstract static class ForLoadedExecutable<T extends AnnotatedElement> extends AbstractBase {
            private static final boolean ACCESS_CONTROLLER;
            protected static final Executable EXECUTABLE;
            protected final T executable;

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

               EXECUTABLE = (Executable)doPrivileged(JavaDispatcher.of(Executable.class));
            }

            protected ForLoadedExecutable(T var1) {
               this.executable = var1;
            }

            @AccessControllerPlugin.Enhance
            private static <T> T doPrivileged(PrivilegedAction<T> var0) {
               return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
            }

            public TypeDescription.Generic getReceiverType() {
               AnnotatedElement var1 = EXECUTABLE.getAnnotatedReceiverType(this.executable);
               TypeDescription.Generic var2;
               if (var1 == null) {
                  var2 = super.getReceiverType();
               } else {
                  var2 = TypeDefinition.Sort.describeAnnotated(var1);
               }

               return var2;
            }
         }
      }
   }

   public interface InGenericShape extends MethodDescription {
      @Nonnull
      TypeDescription.Generic getDeclaringType();

      ParameterList<ParameterDescription.InGenericShape> getParameters();
   }

   public static class Latent extends InDefinedShape.AbstractBase {
      private final List<? extends AnnotationDescription> declaredAnnotations;
      private final TypeDescription declaringType;
      @MaybeNull
      private final AnnotationValue<?, ?> defaultValue;
      private final List<? extends TypeDescription.Generic> exceptionTypes;
      private final String internalName;
      private final int modifiers;
      private final List<? extends ParameterDescription.Token> parameterTokens;
      @MaybeNull
      private final TypeDescription.Generic receiverType;
      private final TypeDescription.Generic returnType;
      private final List<? extends TypeVariableToken> typeVariables;

      public Latent(TypeDescription var1, String var2, int var3, List<? extends TypeVariableToken> var4, TypeDescription.Generic var5, List<? extends ParameterDescription.Token> var6, List<? extends TypeDescription.Generic> var7, List<? extends AnnotationDescription> var8, @MaybeNull AnnotationValue<?, ?> var9, @MaybeNull TypeDescription.Generic var10) {
         this.declaringType = var1;
         this.internalName = var2;
         this.modifiers = var3;
         this.typeVariables = var4;
         this.returnType = var5;
         this.parameterTokens = var6;
         this.exceptionTypes = var7;
         this.declaredAnnotations = var8;
         this.defaultValue = var9;
         this.receiverType = var10;
      }

      public Latent(TypeDescription var1, Token var2) {
         this(var1, var2.getName(), var2.getModifiers(), var2.getTypeVariableTokens(), var2.getReturnType(), var2.getParameterTokens(), var2.getExceptionTypes(), var2.getAnnotations(), var2.getDefaultValue(), var2.getReceiverType());
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Explicit(this.declaredAnnotations);
      }

      @Nonnull
      public TypeDescription getDeclaringType() {
         return this.declaringType;
      }

      @MaybeNull
      public AnnotationValue<?, ?> getDefaultValue() {
         return this.defaultValue;
      }

      public TypeList.Generic getExceptionTypes() {
         return TypeList.Generic.ForDetachedTypes.attach((MethodDescription)this, this.exceptionTypes);
      }

      public String getInternalName() {
         return this.internalName;
      }

      public int getModifiers() {
         return this.modifiers;
      }

      public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
         return new ParameterList.ForTokens(this, this.parameterTokens);
      }

      @MaybeNull
      public TypeDescription.Generic getReceiverType() {
         TypeDescription.Generic var1 = this.receiverType;
         if (var1 == null) {
            var1 = super.getReceiverType();
         } else {
            var1 = (TypeDescription.Generic)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((MethodDescription)this));
         }

         return var1;
      }

      public TypeDescription.Generic getReturnType() {
         return (TypeDescription.Generic)this.returnType.accept(TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((MethodDescription)this));
      }

      public TypeList.Generic getTypeVariables() {
         return TypeList.Generic.ForDetachedTypes.attachVariables((MethodDescription)this, this.typeVariables);
      }

      public static class TypeInitializer extends InDefinedShape.AbstractBase {
         private final TypeDescription typeDescription;

         public TypeInitializer(TypeDescription var1) {
            this.typeDescription = var1;
         }

         public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.Empty();
         }

         @Nonnull
         public TypeDescription getDeclaringType() {
            return this.typeDescription;
         }

         @AlwaysNull
         public AnnotationValue<?, ?> getDefaultValue() {
            return AnnotationValue.UNDEFINED;
         }

         public TypeList.Generic getExceptionTypes() {
            return new TypeList.Generic.Empty();
         }

         public String getInternalName() {
            return "<clinit>";
         }

         public int getModifiers() {
            return 8;
         }

         public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
            return new ParameterList.Empty();
         }

         public TypeDescription.Generic getReturnType() {
            return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
         }

         public TypeList.Generic getTypeVariables() {
            return new TypeList.Generic.Empty();
         }
      }
   }

   public static class SignatureToken {
      private transient int hashCode;
      private final String name;
      private final List<? extends TypeDescription> parameterTypes;
      private final TypeDescription returnType;

      public SignatureToken(String var1, TypeDescription var2, List<? extends TypeDescription> var3) {
         this.name = var1;
         this.returnType = var2;
         this.parameterTypes = var3;
      }

      public SignatureToken(String var1, TypeDescription var2, TypeDescription... var3) {
         this(var1, var2, Arrays.asList(var3));
      }

      public TypeToken asTypeToken() {
         return new TypeToken(this.returnType, this.parameterTypes);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof SignatureToken)) {
            return false;
         } else {
            SignatureToken var3 = (SignatureToken)var1;
            if (!this.name.equals(var3.name) || !this.returnType.equals(var3.returnType) || !this.parameterTypes.equals(var3.parameterTypes)) {
               var2 = false;
            }

            return var2;
         }
      }

      public String getDescriptor() {
         StringBuilder var2 = new StringBuilder();
         var2.append('(');
         Iterator var1 = this.parameterTypes.iterator();

         while(var1.hasNext()) {
            var2.append(((TypeDescription)var1.next()).getDescriptor());
         }

         var2.append(')');
         var2.append(this.returnType.getDescriptor());
         return var2.toString();
      }

      public String getName() {
         return this.name;
      }

      public List<TypeDescription> getParameterTypes() {
         return this.parameterTypes;
      }

      public TypeDescription getReturnType() {
         return this.returnType;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = (this.name.hashCode() * 31 + this.returnType.hashCode()) * 31 + this.parameterTypes.hashCode();
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public String toString() {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.returnType);
         var4.append(' ');
         var4.append(this.name);
         var4.append('(');
         Iterator var2 = this.parameterTypes.iterator();

         TypeDescription var3;
         for(boolean var1 = true; var2.hasNext(); var4.append(var3)) {
            var3 = (TypeDescription)var2.next();
            if (var1) {
               var1 = false;
            } else {
               var4.append(',');
            }
         }

         var4.append(')');
         return var4.toString();
      }
   }

   public static class Token implements ByteCodeElement.Token<Token> {
      private final List<? extends AnnotationDescription> annotations;
      @MaybeNull
      private final AnnotationValue<?, ?> defaultValue;
      private final List<? extends TypeDescription.Generic> exceptionTypes;
      private transient int hashCode;
      private final int modifiers;
      private final String name;
      private final List<? extends ParameterDescription.Token> parameterTokens;
      @MaybeNull
      private final TypeDescription.Generic receiverType;
      private final TypeDescription.Generic returnType;
      private final List<? extends TypeVariableToken> typeVariableTokens;

      public Token(int var1) {
         this("<init>", var1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE));
      }

      public Token(String var1, int var2, List<? extends TypeVariableToken> var3, TypeDescription.Generic var4, List<? extends ParameterDescription.Token> var5, List<? extends TypeDescription.Generic> var6, List<? extends AnnotationDescription> var7, @MaybeNull AnnotationValue<?, ?> var8, @MaybeNull TypeDescription.Generic var9) {
         this.name = var1;
         this.modifiers = var2;
         this.typeVariableTokens = var3;
         this.returnType = var4;
         this.parameterTokens = var5;
         this.exceptionTypes = var6;
         this.annotations = var7;
         this.defaultValue = var8;
         this.receiverType = var9;
      }

      public Token(String var1, int var2, TypeDescription.Generic var3) {
         this(var1, var2, var3, Collections.emptyList());
      }

      public Token(String var1, int var2, TypeDescription.Generic var3, List<? extends TypeDescription.Generic> var4) {
         this(var1, var2, Collections.emptyList(), var3, new ParameterDescription.TypeList(var4), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED);
      }

      public Token accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1) {
         String var6 = this.name;
         int var2 = this.modifiers;
         ByteCodeElement.TokenList var4 = this.getTypeVariableTokens().accept(var1);
         TypeDescription.Generic var9 = (TypeDescription.Generic)this.returnType.accept(var1);
         ByteCodeElement.TokenList var8 = this.getParameterTokens().accept(var1);
         TypeList.Generic var5 = this.getExceptionTypes().accept(var1);
         List var3 = this.annotations;
         AnnotationValue var7 = this.defaultValue;
         TypeDescription.Generic var10 = this.receiverType;
         TypeDescription.Generic var11;
         if (var10 == null) {
            var11 = TypeDescription.Generic.UNDEFINED;
         } else {
            var11 = (TypeDescription.Generic)var10.accept(var1);
         }

         return new Token(var6, var2, var4, var9, var8, var5, var3, var7, var11);
      }

      public SignatureToken asSignatureToken(TypeDescription var1) {
         TypeDescription.Generic.Visitor.Reducing var4 = new TypeDescription.Generic.Visitor.Reducing(var1, this.typeVariableTokens);
         ArrayList var3 = new ArrayList(this.parameterTokens.size());
         Iterator var2 = this.parameterTokens.iterator();

         while(var2.hasNext()) {
            var3.add(((ParameterDescription.Token)var2.next()).getType().accept(var4));
         }

         return new SignatureToken(this.name, (TypeDescription)this.returnType.accept(var4), var3);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Token var4 = (Token)var1;
            if (this.modifiers == var4.modifiers && this.name.equals(var4.name) && this.typeVariableTokens.equals(var4.typeVariableTokens) && this.returnType.equals(var4.returnType) && this.parameterTokens.equals(var4.parameterTokens) && this.exceptionTypes.equals(var4.exceptionTypes) && this.annotations.equals(var4.annotations)) {
               label37: {
                  AnnotationValue var3 = this.defaultValue;
                  if (var3 != null) {
                     if (!var3.equals(var4.defaultValue)) {
                        break label37;
                     }
                  } else if (var4.defaultValue != null) {
                     break label37;
                  }

                  TypeDescription.Generic var5 = this.receiverType;
                  if (var5 != null) {
                     if (var5.equals(var4.receiverType)) {
                        return var2;
                     }
                  } else if (var4.receiverType == null) {
                     return var2;
                  }
               }
            }

            var2 = false;
            return var2;
         } else {
            return false;
         }
      }

      public AnnotationList getAnnotations() {
         return new AnnotationList.Explicit(this.annotations);
      }

      @MaybeNull
      public AnnotationValue<?, ?> getDefaultValue() {
         return this.defaultValue;
      }

      public TypeList.Generic getExceptionTypes() {
         return new TypeList.Generic.Explicit(this.exceptionTypes);
      }

      public int getModifiers() {
         return this.modifiers;
      }

      public String getName() {
         return this.name;
      }

      public ByteCodeElement.TokenList<ParameterDescription.Token> getParameterTokens() {
         return new ByteCodeElement.TokenList(this.parameterTokens);
      }

      @MaybeNull
      public TypeDescription.Generic getReceiverType() {
         return this.receiverType;
      }

      public TypeDescription.Generic getReturnType() {
         return this.returnType;
      }

      public ByteCodeElement.TokenList<TypeVariableToken> getTypeVariableTokens() {
         return new ByteCodeElement.TokenList(this.typeVariableTokens);
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var3 = this.hashCode;
         int var1 = 0;
         int var2 = 0;
         if (var3 == 0) {
            int var9 = this.name.hashCode();
            int var7 = this.modifiers;
            int var6 = this.typeVariableTokens.hashCode();
            int var8 = this.returnType.hashCode();
            int var5 = this.parameterTokens.hashCode();
            int var4 = this.exceptionTypes.hashCode();
            var3 = this.annotations.hashCode();
            AnnotationValue var10 = this.defaultValue;
            if (var10 != null) {
               var1 = var10.hashCode();
            } else {
               var1 = 0;
            }

            TypeDescription.Generic var11 = this.receiverType;
            if (var11 != null) {
               var2 = var11.hashCode();
            }

            var1 = var2 + (((((((var9 * 31 + var7) * 31 + var6) * 31 + var8) * 31 + var5) * 31 + var4) * 31 + var3) * 31 + var1) * 31;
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
         var1.append("MethodDescription.Token{name='");
         var1.append(this.name);
         var1.append('\'');
         var1.append(", modifiers=");
         var1.append(this.modifiers);
         var1.append(", typeVariableTokens=");
         var1.append(this.typeVariableTokens);
         var1.append(", returnType=");
         var1.append(this.returnType);
         var1.append(", parameterTokens=");
         var1.append(this.parameterTokens);
         var1.append(", exceptionTypes=");
         var1.append(this.exceptionTypes);
         var1.append(", annotations=");
         var1.append(this.annotations);
         var1.append(", defaultValue=");
         var1.append(this.defaultValue);
         var1.append(", receiverType=");
         var1.append(this.receiverType);
         var1.append('}');
         return var1.toString();
      }
   }

   public static class TypeSubstituting extends AbstractBase implements InGenericShape {
      private final TypeDescription.Generic declaringType;
      private final MethodDescription methodDescription;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(TypeDescription.Generic var1, MethodDescription var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringType = var1;
         this.methodDescription = var2;
         this.visitor = var3;
      }

      public InDefinedShape asDefined() {
         return (InDefinedShape)this.methodDescription.asDefined();
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.methodDescription.getDeclaredAnnotations();
      }

      @Nonnull
      public TypeDescription.Generic getDeclaringType() {
         return this.declaringType;
      }

      @MaybeNull
      public AnnotationValue<?, ?> getDefaultValue() {
         return this.methodDescription.getDefaultValue();
      }

      public TypeList.Generic getExceptionTypes() {
         return new TypeList.Generic.ForDetachedTypes(this.methodDescription.getExceptionTypes(), this.visitor);
      }

      public String getInternalName() {
         return this.methodDescription.getInternalName();
      }

      public int getModifiers() {
         return this.methodDescription.getModifiers();
      }

      public ParameterList<ParameterDescription.InGenericShape> getParameters() {
         return new ParameterList.TypeSubstituting(this, this.methodDescription.getParameters(), this.visitor);
      }

      public TypeDescription.Generic getReceiverType() {
         TypeDescription.Generic var1 = this.methodDescription.getReceiverType();
         if (var1 == null) {
            var1 = TypeDescription.Generic.UNDEFINED;
         } else {
            var1 = (TypeDescription.Generic)var1.accept(this.visitor);
         }

         return var1;
      }

      public TypeDescription.Generic getReturnType() {
         return (TypeDescription.Generic)this.methodDescription.getReturnType().accept(this.visitor);
      }

      public TypeList.Generic getTypeVariables() {
         return (TypeList.Generic)this.methodDescription.getTypeVariables().accept(this.visitor).filter(ElementMatchers.ofSort(TypeDefinition.Sort.VARIABLE));
      }

      public boolean isConstructor() {
         return this.methodDescription.isConstructor();
      }

      public boolean isMethod() {
         return this.methodDescription.isMethod();
      }

      public boolean isTypeInitializer() {
         return this.methodDescription.isTypeInitializer();
      }
   }

   public static class TypeToken {
      private transient int hashCode;
      private final List<? extends TypeDescription> parameterTypes;
      private final TypeDescription returnType;

      public TypeToken(TypeDescription var1, List<? extends TypeDescription> var2) {
         this.returnType = var1;
         this.parameterTypes = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof TypeToken)) {
            return false;
         } else {
            TypeToken var3 = (TypeToken)var1;
            if (!this.returnType.equals(var3.returnType) || !this.parameterTypes.equals(var3.parameterTypes)) {
               var2 = false;
            }

            return var2;
         }
      }

      public List<TypeDescription> getParameterTypes() {
         return this.parameterTypes;
      }

      public TypeDescription getReturnType() {
         return this.returnType;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.returnType.hashCode() * 31 + this.parameterTypes.hashCode();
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
         var1.append('(');
         Iterator var2 = this.parameterTypes.iterator();

         while(var2.hasNext()) {
            var1.append(((TypeDescription)var2.next()).getDescriptor());
         }

         var1.append(')');
         var1.append(this.returnType.getDescriptor());
         return var1.toString();
      }
   }
}
