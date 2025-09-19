package net.bytebuddy.dynamic.scaffold.inline;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.auxiliary.TrivialType;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodRebaseResolver {
   Map<MethodDescription.SignatureToken, Resolution> asTokenMap();

   List<DynamicType> getAuxiliaryTypes();

   Resolution resolve(MethodDescription.InDefinedShape var1);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements MethodRebaseResolver {
      private final List<DynamicType> dynamicTypes;
      private final Map<MethodDescription.InDefinedShape, Resolution> resolutions;

      protected Default(Map<MethodDescription.InDefinedShape, Resolution> var1, List<DynamicType> var2) {
         this.resolutions = var1;
         this.dynamicTypes = var2;
      }

      public static MethodRebaseResolver make(TypeDescription var0, Set<? extends MethodDescription.SignatureToken> var1, ClassFileVersion var2, AuxiliaryType.NamingStrategy var3, MethodNameTransformer var4) {
         HashMap var8 = new HashMap();
         Iterator var9 = var0.getDeclaredMethods().iterator();
         DynamicType var5 = null;

         while(var9.hasNext()) {
            MethodDescription.InDefinedShape var10 = (MethodDescription.InDefinedShape)var9.next();
            if (var1.contains(var10.asSignatureToken())) {
               Resolution var12;
               if (var10.isConstructor()) {
                  DynamicType var6 = var5;
                  if (var5 == null) {
                     var6 = TrivialType.SIGNATURE_RELEVANT.make(var3.name(var0, TrivialType.SIGNATURE_RELEVANT), var2, MethodAccessorFactory.Illegal.INSTANCE);
                  }

                  Resolution var7 = MethodRebaseResolver.Resolution.ForRebasedConstructor.of(var10, var6.getTypeDescription());
                  var5 = var6;
                  var12 = var7;
               } else {
                  var12 = MethodRebaseResolver.Resolution.ForRebasedMethod.of(var0, var10, var4);
               }

               var8.put(var10, var12);
            }
         }

         Default var11;
         if (var5 == null) {
            var11 = new Default(var8, Collections.emptyList());
         } else {
            var11 = new Default(var8, Collections.singletonList(var5));
         }

         return var11;
      }

      public Map<MethodDescription.SignatureToken, Resolution> asTokenMap() {
         HashMap var2 = new HashMap();
         Iterator var3 = this.resolutions.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var1 = (Map.Entry)var3.next();
            var2.put(((MethodDescription.InDefinedShape)var1.getKey()).asSignatureToken(), var1.getValue());
         }

         return var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Map var2 = this.resolutions;
            Default var3 = (Default)var1;
            if (!var2.equals(var3.resolutions)) {
               return false;
            } else {
               return this.dynamicTypes.equals(var3.dynamicTypes);
            }
         }
      }

      public List<DynamicType> getAuxiliaryTypes() {
         return this.dynamicTypes;
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.resolutions.hashCode()) * 31 + this.dynamicTypes.hashCode();
      }

      public Resolution resolve(MethodDescription.InDefinedShape var1) {
         Resolution var3 = (Resolution)this.resolutions.get(var1);
         Object var2 = var3;
         if (var3 == null) {
            var2 = new Resolution.Preserved(var1);
         }

         return (Resolution)var2;
      }
   }

   public static enum Disabled implements MethodRebaseResolver {
      private static final Disabled[] $VALUES;
      INSTANCE;

      static {
         Disabled var0 = new Disabled("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Disabled[]{var0};
      }

      public Map<MethodDescription.SignatureToken, Resolution> asTokenMap() {
         return Collections.emptyMap();
      }

      public List<DynamicType> getAuxiliaryTypes() {
         return Collections.emptyList();
      }

      public Resolution resolve(MethodDescription.InDefinedShape var1) {
         return new Resolution.Preserved(var1);
      }
   }

   public interface Resolution {
      TypeList getAppendedParameters();

      MethodDescription.InDefinedShape getResolvedMethod();

      boolean isRebased();

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForRebasedConstructor implements Resolution {
         private final MethodDescription.InDefinedShape methodDescription;
         private final TypeDescription placeholderType;

         protected ForRebasedConstructor(MethodDescription.InDefinedShape var1, TypeDescription var2) {
            this.methodDescription = var1;
            this.placeholderType = var2;
         }

         public static Resolution of(MethodDescription.InDefinedShape var0, TypeDescription var1) {
            return new ForRebasedConstructor(new RebasedConstructor(var0, var1), var1);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               MethodDescription.InDefinedShape var2 = this.methodDescription;
               ForRebasedConstructor var3 = (ForRebasedConstructor)var1;
               if (!var2.equals(var3.methodDescription)) {
                  return false;
               } else {
                  return this.placeholderType.equals(var3.placeholderType);
               }
            }
         }

         public TypeList getAppendedParameters() {
            return new TypeList.Explicit(new TypeDescription[]{this.placeholderType});
         }

         public MethodDescription.InDefinedShape getResolvedMethod() {
            return this.methodDescription;
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.placeholderType.hashCode();
         }

         public boolean isRebased() {
            return true;
         }

         protected static class RebasedConstructor extends MethodDescription.InDefinedShape.AbstractBase {
            private final MethodDescription.InDefinedShape methodDescription;
            private final TypeDescription placeholderType;

            protected RebasedConstructor(MethodDescription.InDefinedShape var1, TypeDescription var2) {
               this.methodDescription = var1;
               this.placeholderType = var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            @Nonnull
            public TypeDescription getDeclaringType() {
               return this.methodDescription.getDeclaringType();
            }

            @AlwaysNull
            public AnnotationValue<?, ?> getDefaultValue() {
               return AnnotationValue.UNDEFINED;
            }

            public TypeList.Generic getExceptionTypes() {
               return this.methodDescription.getExceptionTypes().asRawTypes();
            }

            public String getInternalName() {
               return "<init>";
            }

            public int getModifiers() {
               return 4098;
            }

            public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
               return new ParameterList.Explicit.ForTypes(this, CompoundList.of((List)this.methodDescription.getParameters().asTypeList().asErasures(), (Object)this.placeholderType));
            }

            public TypeDescription.Generic getReturnType() {
               return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
            }

            public TypeList.Generic getTypeVariables() {
               return new TypeList.Generic.Empty();
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForRebasedMethod implements Resolution {
         private final MethodDescription.InDefinedShape methodDescription;

         protected ForRebasedMethod(MethodDescription.InDefinedShape var1) {
            this.methodDescription = var1;
         }

         public static Resolution of(TypeDescription var0, MethodDescription.InDefinedShape var1, MethodNameTransformer var2) {
            return new ForRebasedMethod(new RebasedMethod(var0, var1, var2));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.methodDescription.equals(((ForRebasedMethod)var1).methodDescription);
            }
         }

         public TypeList getAppendedParameters() {
            return new TypeList.Empty();
         }

         public MethodDescription.InDefinedShape getResolvedMethod() {
            return this.methodDescription;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
         }

         public boolean isRebased() {
            return true;
         }

         protected static class RebasedMethod extends MethodDescription.InDefinedShape.AbstractBase {
            private final TypeDescription instrumentedType;
            private final MethodDescription.InDefinedShape methodDescription;
            private final MethodNameTransformer methodNameTransformer;

            protected RebasedMethod(TypeDescription var1, MethodDescription.InDefinedShape var2, MethodNameTransformer var3) {
               this.instrumentedType = var1;
               this.methodDescription = var2;
               this.methodNameTransformer = var3;
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            @Nonnull
            public TypeDescription getDeclaringType() {
               return this.methodDescription.getDeclaringType();
            }

            @AlwaysNull
            public AnnotationValue<?, ?> getDefaultValue() {
               return AnnotationValue.UNDEFINED;
            }

            public TypeList.Generic getExceptionTypes() {
               return this.methodDescription.getExceptionTypes().asRawTypes();
            }

            public String getInternalName() {
               return this.methodNameTransformer.transform(this.methodDescription);
            }

            public int getModifiers() {
               boolean var4 = this.methodDescription.isStatic();
               short var2 = 0;
               byte var1;
               if (var4) {
                  var1 = 8;
               } else {
                  var1 = 0;
               }

               if (this.methodDescription.isNative()) {
                  var2 = 272;
               }

               byte var3;
               if (this.instrumentedType.isInterface() && !this.methodDescription.isNative()) {
                  var3 = 1;
               } else {
                  var3 = 2;
               }

               return var1 | 4096 | var2 | var3;
            }

            public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
               return new ParameterList.Explicit.ForTypes(this, this.methodDescription.getParameters().asTypeList().asRawTypes());
            }

            public TypeDescription.Generic getReturnType() {
               return this.methodDescription.getReturnType().asRawType();
            }

            public TypeList.Generic getTypeVariables() {
               return new TypeList.Generic.Empty();
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Preserved implements Resolution {
         private final MethodDescription.InDefinedShape methodDescription;

         public Preserved(MethodDescription.InDefinedShape var1) {
            this.methodDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.methodDescription.equals(((Preserved)var1).methodDescription);
            }
         }

         public TypeList getAppendedParameters() {
            StringBuilder var1 = new StringBuilder();
            var1.append("Cannot process additional parameters for non-rebased method: ");
            var1.append(this.methodDescription);
            throw new IllegalStateException(var1.toString());
         }

         public MethodDescription.InDefinedShape getResolvedMethod() {
            return this.methodDescription;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
         }

         public boolean isRebased() {
            return false;
         }
      }
   }
}
