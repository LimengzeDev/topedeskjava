package net.bytebuddy.dynamic.scaffold;

import java.lang.annotation.ElementType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.type.PackageDescription;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.RecordComponentList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.description.type.TypeVariableToken;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface InstrumentedType extends TypeDescription {
   LoadedTypeInitializer getLoadedTypeInitializer();

   TypeInitializer getTypeInitializer();

   TypeDescription validated();

   InstrumentedType withAnnotations(List<? extends AnnotationDescription> var1);

   InstrumentedType withAnonymousClass(boolean var1);

   InstrumentedType withAuxiliaryField(FieldDescription.Token var1, Object var2);

   InstrumentedType withDeclaredTypes(TypeList var1);

   InstrumentedType withDeclaringType(@MaybeNull TypeDescription var1);

   InstrumentedType withEnclosingMethod(MethodDescription.InDefinedShape var1);

   InstrumentedType withEnclosingType(TypeDescription var1);

   InstrumentedType withField(FieldDescription.Token var1);

   InstrumentedType withInitializer(LoadedTypeInitializer var1);

   InstrumentedType withInitializer(ByteCodeAppender var1);

   InstrumentedType withInterfaces(TypeList.Generic var1);

   InstrumentedType withLocalClass(boolean var1);

   InstrumentedType withMethod(MethodDescription.Token var1);

   InstrumentedType withModifiers(int var1);

   InstrumentedType withNestHost(TypeDescription var1);

   InstrumentedType withNestMembers(TypeList var1);

   InstrumentedType withPermittedSubclasses(@MaybeNull TypeList var1);

   InstrumentedType withRecord(boolean var1);

   InstrumentedType withRecordComponent(RecordComponentDescription.Token var1);

   InstrumentedType withTypeVariable(TypeVariableToken var1);

   public static class Default extends TypeDescription.AbstractBase.OfSimpleType implements WithFlexibleName {
      private static final Set<String> KEYWORDS = new HashSet(Arrays.asList("abstract", "continue", "for", "new", "switch", "assert", "default", "goto", "package", "synchronized", "boolean", "do", "if", "private", "this", "break", "double", "implements", "protected", "throw", "byte", "else", "import", "public", "throws", "case", "enum", "instanceof", "return", "transient", "catch", "extends", "int", "short", "try", "char", "final", "interface", "static", "void", "class", "finally", "long", "strictfp", "volatile", "const", "float", "native", "super", "while"));
      private final List<? extends AnnotationDescription> annotationDescriptions;
      private final boolean anonymousClass;
      private final Map<String, Object> auxiliaryFields;
      private final List<? extends TypeDescription> declaredTypes;
      @MaybeNull
      private final TypeDescription declaringType;
      @MaybeNull
      private final MethodDescription.InDefinedShape enclosingMethod;
      @MaybeNull
      private final TypeDescription enclosingType;
      private final List<? extends FieldDescription.Token> fieldTokens;
      private final List<? extends TypeDescription.Generic> interfaceTypes;
      private final LoadedTypeInitializer loadedTypeInitializer;
      private final boolean localClass;
      private final List<? extends MethodDescription.Token> methodTokens;
      private final int modifiers;
      private final String name;
      private final TypeDescription nestHost;
      private final List<? extends TypeDescription> nestMembers;
      @MaybeNull
      private final List<? extends TypeDescription> permittedSubclasses;
      private final boolean record;
      private final List<? extends RecordComponentDescription.Token> recordComponentTokens;
      @MaybeNull
      private final TypeDescription.Generic superClass;
      private final TypeInitializer typeInitializer;
      private final List<? extends TypeVariableToken> typeVariables;

      protected Default(String var1, int var2, @MaybeNull TypeDescription.Generic var3, List<? extends TypeVariableToken> var4, List<? extends TypeDescription.Generic> var5, List<? extends FieldDescription.Token> var6, Map<String, Object> var7, List<? extends MethodDescription.Token> var8, List<? extends RecordComponentDescription.Token> var9, List<? extends AnnotationDescription> var10, TypeInitializer var11, LoadedTypeInitializer var12, @MaybeNull TypeDescription var13, @MaybeNull MethodDescription.InDefinedShape var14, @MaybeNull TypeDescription var15, List<? extends TypeDescription> var16, @MaybeNull List<? extends TypeDescription> var17, boolean var18, boolean var19, boolean var20, TypeDescription var21, List<? extends TypeDescription> var22) {
         this.name = var1;
         this.modifiers = var2;
         this.typeVariables = var4;
         this.superClass = var3;
         this.interfaceTypes = var5;
         this.fieldTokens = var6;
         this.auxiliaryFields = var7;
         this.methodTokens = var8;
         this.recordComponentTokens = var9;
         this.annotationDescriptions = var10;
         this.typeInitializer = var11;
         this.loadedTypeInitializer = var12;
         this.declaringType = var13;
         this.enclosingMethod = var14;
         this.enclosingType = var15;
         this.declaredTypes = var16;
         this.permittedSubclasses = var17;
         this.anonymousClass = var18;
         this.localClass = var19;
         this.record = var20;
         this.nestHost = var21;
         this.nestMembers = var22;
      }

      private static boolean isValidIdentifier(String var0) {
         if (!KEYWORDS.contains(var0) && var0.length() != 0 && Character.isJavaIdentifierStart(var0.charAt(0))) {
            if (var0.equals("package-info")) {
               return true;
            } else {
               for(int var1 = 1; var1 < var0.length(); ++var1) {
                  if (!Character.isJavaIdentifierPart(var0.charAt(var1))) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      }

      private static boolean isValidIdentifier(String[] var0) {
         if (var0.length == 0) {
            return false;
         } else {
            int var2 = var0.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               if (!isValidIdentifier(var0[var1])) {
                  return false;
               }
            }

            return true;
         }
      }

      public static InstrumentedType of(String var0, TypeDescription.Generic var1, int var2) {
         return InstrumentedType.Factory.Default.MODIFIABLE.subclass(var0, var2, var1);
      }

      public static InstrumentedType of(String var0, TypeDescription.Generic var1, ModifierContributor.ForType... var2) {
         return of(var0, var1, ModifierContributor.Resolver.of(var2).resolve());
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Explicit(this.annotationDescriptions);
      }

      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         return new FieldList.ForTokens(this, this.fieldTokens);
      }

      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         return new MethodList.ForTokens(this, this.methodTokens);
      }

      public TypeList getDeclaredTypes() {
         return new TypeList.Explicit(this.declaredTypes);
      }

      @MaybeNull
      public TypeDescription getDeclaringType() {
         return this.declaringType;
      }

      @MaybeNull
      public MethodDescription.InDefinedShape getEnclosingMethod() {
         return this.enclosingMethod;
      }

      @MaybeNull
      public TypeDescription getEnclosingType() {
         return this.enclosingType;
      }

      public TypeList.Generic getInterfaces() {
         return new TypeList.Generic.ForDetachedTypes.WithResolvedErasure(this.interfaceTypes, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((TypeDescription)this));
      }

      public LoadedTypeInitializer getLoadedTypeInitializer() {
         return this.loadedTypeInitializer;
      }

      public int getModifiers() {
         return this.modifiers;
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription getNestHost() {
         Object var1;
         if (this.nestHost.represents(TargetType.class)) {
            var1 = this;
         } else {
            var1 = this.nestHost;
         }

         return (TypeDescription)var1;
      }

      public TypeList getNestMembers() {
         Object var1;
         if (this.nestHost.represents(TargetType.class)) {
            var1 = new TypeList.Explicit(CompoundList.of((Object)this, (List)this.nestMembers));
         } else {
            var1 = this.nestHost.getNestMembers();
         }

         return (TypeList)var1;
      }

      @MaybeNull
      public PackageDescription getPackage() {
         int var1 = this.name.lastIndexOf(46);
         Object var2;
         if (var1 == -1) {
            var2 = PackageDescription.DEFAULT;
         } else {
            var2 = new PackageDescription.Simple(this.name.substring(0, var1));
         }

         return (PackageDescription)var2;
      }

      public TypeList getPermittedSubtypes() {
         Object var1;
         if (this.permittedSubclasses == null) {
            var1 = new TypeList.Empty();
         } else {
            var1 = new TypeList.Explicit(this.permittedSubclasses);
         }

         return (TypeList)var1;
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         return new RecordComponentList.ForTokens(this, this.recordComponentTokens);
      }

      @MaybeNull
      public TypeDescription.Generic getSuperClass() {
         Object var1;
         if (this.superClass == null) {
            var1 = TypeDescription.Generic.UNDEFINED;
         } else {
            var1 = new TypeDescription.Generic.LazyProjection.WithResolvedErasure(this.superClass, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((TypeDescription)this));
         }

         return (TypeDescription.Generic)var1;
      }

      public TypeInitializer getTypeInitializer() {
         return this.typeInitializer;
      }

      public TypeList.Generic getTypeVariables() {
         return TypeList.Generic.ForDetachedTypes.attachVariables((TypeDescription)this, this.typeVariables);
      }

      public boolean isAnonymousType() {
         return this.anonymousClass;
      }

      public boolean isLocalType() {
         return this.localClass;
      }

      public boolean isRecord() {
         boolean var1;
         if (this.record && this.superClass != null && this.getSuperClass().asErasure().equals(JavaType.RECORD.getTypeStub())) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isSealed() {
         boolean var1;
         if (this.permittedSubclasses != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public TypeDescription validated() {
         StringBuilder var22;
         if (!isValidIdentifier(this.getName().split("\\."))) {
            var22 = new StringBuilder();
            var22.append("Illegal type name: ");
            var22.append(this.getName());
            var22.append(" for ");
            var22.append(this);
            throw new IllegalStateException(var22.toString());
         } else if ((this.getModifiers() & -161312) != 0) {
            var22 = new StringBuilder();
            var22.append("Illegal modifiers ");
            var22.append(this.getModifiers());
            var22.append(" for ");
            var22.append(this);
            throw new IllegalStateException(var22.toString());
         } else if (this.isPackageType() && this.getModifiers() != 5632) {
            var22 = new StringBuilder();
            var22.append("Illegal modifiers ");
            var22.append(this.getModifiers());
            var22.append(" for package ");
            var22.append(this);
            throw new IllegalStateException(var22.toString());
         } else {
            TypeDescription.Generic var3 = this.getSuperClass();
            StringBuilder var21;
            if (var3 != null) {
               if (!(Boolean)var3.accept(TypeDescription.Generic.Visitor.Validator.SUPER_CLASS)) {
                  var21 = new StringBuilder();
                  var21.append("Illegal super class ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }

               if (!(Boolean)var3.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                  var21 = new StringBuilder();
                  var21.append("Illegal type annotations on super class ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }

               if (!var3.asErasure().isVisibleTo(this)) {
                  var21 = new StringBuilder();
                  var21.append("Invisible super type ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }
            }

            HashSet var4 = new HashSet();
            Iterator var5 = this.getInterfaces().iterator();

            while(var5.hasNext()) {
               var3 = (TypeDescription.Generic)var5.next();
               if (!(Boolean)var3.accept(TypeDescription.Generic.Visitor.Validator.INTERFACE)) {
                  var21 = new StringBuilder();
                  var21.append("Illegal interface ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }

               if (!(Boolean)var3.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                  var21 = new StringBuilder();
                  var21.append("Illegal type annotations on interface ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }

               if (!var4.add(var3.asErasure())) {
                  var21 = new StringBuilder();
                  var21.append("Already implemented interface ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }

               if (!var3.asErasure().isVisibleTo(this)) {
                  var21 = new StringBuilder();
                  var21.append("Invisible interface type ");
                  var21.append(var3);
                  var21.append(" for ");
                  var21.append(this);
                  throw new IllegalStateException(var21.toString());
               }
            }

            TypeList.Generic var19 = this.getTypeVariables();
            if (!var19.isEmpty() && this.isAssignableTo(Throwable.class)) {
               var22 = new StringBuilder();
               var22.append("Cannot define throwable ");
               var22.append(this);
               var22.append(" to be generic");
               throw new IllegalStateException(var22.toString());
            } else {
               HashSet var6 = new HashSet();
               Iterator var20 = var19.iterator();

               while(true) {
                  boolean var2 = var20.hasNext();
                  String var9 = "Illegal interface bound ";
                  String var24 = "Illegal type variable name '";
                  String var23 = "Duplicate type variable symbol '";
                  String var7 = "' for ";
                  boolean var1;
                  Iterator var8;
                  if (!var2) {
                     TypeDescription var13 = this.getEnclosingType();
                     if (var13 == null || !var13.isArray() && !var13.isPrimitive()) {
                        MethodDescription.InDefinedShape var27 = this.getEnclosingMethod();
                        if (var27 != null && var27.isTypeInitializer()) {
                           var22 = new StringBuilder();
                           var22.append("Cannot enclose type declaration in class initializer ");
                           var22.append(var27);
                           throw new IllegalStateException(var22.toString());
                        }

                        TypeDescription var29 = this.getDeclaringType();
                        if (var29 != null) {
                           if (var29.isPrimitive() || var29.isArray()) {
                              var21 = new StringBuilder();
                              var21.append("Cannot define array type or primitive type ");
                              var21.append(var29);
                              var21.append(" as declaring type for ");
                              var21.append(this);
                              throw new IllegalStateException(var21.toString());
                           }
                        } else if (var13 == null && var27 == null && (this.isLocalType() || this.isAnonymousType())) {
                           var22 = new StringBuilder();
                           var22.append("Cannot define an anonymous or local class without a declaring type for ");
                           var22.append(this);
                           throw new IllegalStateException(var22.toString());
                        }

                        var6 = new HashSet();
                        var20 = this.getDeclaredTypes().iterator();

                        TypeDescription var33;
                        do {
                           if (!var20.hasNext()) {
                              var29 = this.getNestHost();
                              HashSet var34;
                              if (var29.equals(this)) {
                                 var34 = new HashSet();
                                 var20 = this.getNestMembers().iterator();

                                 while(var20.hasNext()) {
                                    TypeDescription var28 = (TypeDescription)var20.next();
                                    if (var28.isArray() || var28.isPrimitive()) {
                                       var22 = new StringBuilder();
                                       var22.append("Cannot define array type or primitive type ");
                                       var22.append(var28);
                                       var22.append(" + as nest member of ");
                                       var22.append(this);
                                       throw new IllegalStateException(var22.toString());
                                    }

                                    if (!var28.isSamePackage(this)) {
                                       var22 = new StringBuilder();
                                       var22.append("Cannot define nest member ");
                                       var22.append(var28);
                                       var22.append(" + within different package then ");
                                       var22.append(this);
                                       throw new IllegalStateException(var22.toString());
                                    }

                                    if (!var34.add(var28)) {
                                       var22 = new StringBuilder();
                                       var22.append("Duplicate definition of nest member ");
                                       var22.append(var28);
                                       throw new IllegalStateException(var22.toString());
                                    }
                                 }
                              } else {
                                 if (var29.isArray() || var29.isPrimitive()) {
                                    var21 = new StringBuilder();
                                    var21.append("Cannot define array type or primitive type ");
                                    var21.append(var29);
                                    var21.append(" + as nest host for ");
                                    var21.append(this);
                                    throw new IllegalStateException(var21.toString());
                                 }

                                 if (!var29.isSamePackage(this)) {
                                    var21 = new StringBuilder();
                                    var21.append("Cannot define nest host ");
                                    var21.append(var29);
                                    var21.append(" + within different package then ");
                                    var21.append(this);
                                    throw new IllegalStateException(var21.toString());
                                 }
                              }

                              Iterator var31 = this.getPermittedSubtypes().iterator();

                              do {
                                 if (!var31.hasNext()) {
                                    var34 = new HashSet();
                                    var31 = this.getDeclaredAnnotations().iterator();
                                    String var42 = var23;
                                    var5 = var31;

                                    AnnotationDescription var32;
                                    do {
                                       var2 = var5.hasNext();
                                       String var11 = " on ";
                                       if (!var2) {
                                          var6 = new HashSet();
                                          var5 = this.getDeclaredFields().iterator();

                                          while(true) {
                                             var2 = var5.hasNext();
                                             String var15 = "Illegal type annotations on ";
                                             TypeDescription.Generic var37;
                                             if (!var2) {
                                                var34 = new HashSet();
                                                Iterator var52 = this.getDeclaredMethods().iterator();
                                                String var40 = var24;
                                                String var46 = var42;
                                                var23 = var15;
                                                String var35 = var9;
                                                var42 = var11;
                                                Iterator var44 = var52;

                                                String var53;
                                                for(var4 = var34; var44.hasNext(); var46 = var53) {
                                                   MethodDescription.InDefinedShape var54 = (MethodDescription.InDefinedShape)var44.next();
                                                   if (!var4.add(var54.asSignatureToken())) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Duplicate method signature for ");
                                                      var22.append(var54);
                                                      throw new IllegalStateException(var22.toString());
                                                   }

                                                   if ((var54.getModifiers() & -7680) != 0) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Illegal modifiers ");
                                                      var22.append(var54.getModifiers());
                                                      var22.append(" for ");
                                                      var22.append(var54);
                                                      throw new IllegalStateException(var22.toString());
                                                   }

                                                   if (this.isInterface() && !var54.isPublic() && !var54.isPrivate()) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Methods declared by an interface must be public or private ");
                                                      var22.append(var54);
                                                      throw new IllegalStateException(var22.toString());
                                                   }

                                                   Object var43 = new HashSet();
                                                   var52 = var54.getTypeVariables().iterator();

                                                   while(var52.hasNext()) {
                                                      TypeDescription.Generic var16 = (TypeDescription.Generic)var52.next();
                                                      var9 = var16.getSymbol();
                                                      if (!((Set)var43).add(var9)) {
                                                         var22 = new StringBuilder();
                                                         var22.append(var46);
                                                         var22.append(var16);
                                                         var22.append(var7);
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!isValidIdentifier(var9)) {
                                                         var22 = new StringBuilder();
                                                         var22.append(var40);
                                                         var22.append(var16);
                                                         var22.append(var7);
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.ofFormalTypeVariable(var16)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal type annotation on '");
                                                         var22.append(var16);
                                                         var22.append(var7);
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      HashSet var18 = new HashSet();
                                                      Iterator var17 = var16.getUpperBounds().iterator();
                                                      var1 = false;

                                                      while(true) {
                                                         if (var17.hasNext()) {
                                                            var43 = (TypeDescription.Generic)var17.next();
                                                            if (!(Boolean)((TypeDescription.Generic)var43).accept(TypeDescription.Generic.Visitor.Validator.TYPE_VARIABLE)) {
                                                               var22 = new StringBuilder();
                                                               var22.append("Illegal type variable bound ");
                                                               var22.append(var43);
                                                               var22.append(" of ");
                                                               var22.append(var16);
                                                               var22.append(" for ");
                                                               var22.append(var54);
                                                               throw new IllegalStateException(var22.toString());
                                                            }

                                                            if ((Boolean)((TypeDescription.Generic)var43).accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                                                               if (!var18.add(var43)) {
                                                                  var22 = new StringBuilder();
                                                                  var22.append("Duplicate bound ");
                                                                  var22.append(var43);
                                                                  var22.append(" of ");
                                                                  var22.append(var16);
                                                                  var22.append(" for ");
                                                                  var22.append(var54);
                                                                  throw new IllegalStateException(var22.toString());
                                                               }

                                                               if (!var1 || !((TypeDescription.Generic)var43).getSort().isTypeVariable() && ((TypeDescription.Generic)var43).isInterface()) {
                                                                  var1 = true;
                                                                  continue;
                                                               }

                                                               var22 = new StringBuilder();
                                                               var22.append(var35);
                                                               var22.append(var43);
                                                               var22.append(" of ");
                                                               var22.append(var16);
                                                               var22.append(" for ");
                                                               var22.append(var54);
                                                               throw new IllegalStateException(var22.toString());
                                                            }

                                                            var22 = new StringBuilder();
                                                            var22.append("Illegal type annotations on bound ");
                                                            var22.append(var43);
                                                            var22.append(" of ");
                                                            var22.append(var16);
                                                            var22.append(" for ");
                                                            var22.append(this);
                                                            throw new IllegalStateException(var22.toString());
                                                         }

                                                         if (!var1) {
                                                            var22 = new StringBuilder();
                                                            var22.append("Type variable ");
                                                            var22.append(var16);
                                                            var22.append(" for ");
                                                            var22.append(var54);
                                                            var22.append(" does not define at least one bound");
                                                            throw new IllegalStateException(var22.toString());
                                                         }

                                                         var43 = var43;
                                                         var42 = var42;
                                                         break;
                                                      }
                                                   }

                                                   var37 = var54.getReturnType();
                                                   if (var54.isTypeInitializer()) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Illegal explicit declaration of a type initializer by ");
                                                      var22.append(this);
                                                      throw new IllegalStateException(var22.toString());
                                                   }

                                                   if (var54.isConstructor()) {
                                                      if (!var37.represents(Void.TYPE)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("A constructor must return void ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!var37.getDeclaredAnnotations().isEmpty()) {
                                                         var22 = new StringBuilder();
                                                         var22.append("The void non-type must not be annotated for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }
                                                   } else {
                                                      if (!isValidIdentifier(var54.getInternalName())) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal method name ");
                                                         var22.append(var37);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!(Boolean)var37.accept(TypeDescription.Generic.Visitor.Validator.METHOD_RETURN)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal return type ");
                                                         var22.append(var37);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!(Boolean)var37.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal type annotations on return type ");
                                                         var22.append(var37);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!var54.isSynthetic() && !var54.getReturnType().asErasure().isVisibleTo(this)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Invisible return type ");
                                                         var22.append(var54.getReturnType());
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }
                                                   }

                                                   var53 = var46;
                                                   HashSet var38 = new HashSet();
                                                   var8 = var54.getParameters().iterator();

                                                   while(var8.hasNext()) {
                                                      ParameterDescription.InDefinedShape var55 = (ParameterDescription.InDefinedShape)var8.next();
                                                      TypeDescription.Generic var47 = var55.getType();
                                                      if (!(Boolean)var47.accept(TypeDescription.Generic.Visitor.Validator.METHOD_PARAMETER)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal parameter type of ");
                                                         var22.append(var55);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!(Boolean)var47.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal type annotations on parameter ");
                                                         var22.append(var55);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!var54.isSynthetic() && !var47.asErasure().isVisibleTo(this)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Invisible parameter type of ");
                                                         var22.append(var55);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (var55.isNamed()) {
                                                         var46 = var55.getName();
                                                         if (!var38.add(var46)) {
                                                            var22 = new StringBuilder();
                                                            var22.append("Duplicate parameter name of ");
                                                            var22.append(var55);
                                                            var22.append(" for ");
                                                            var22.append(var54);
                                                            throw new IllegalStateException(var22.toString());
                                                         }

                                                         if (!isValidIdentifier(var46)) {
                                                            var22 = new StringBuilder();
                                                            var22.append("Illegal parameter name of ");
                                                            var22.append(var55);
                                                            var22.append(" for ");
                                                            var22.append(var54);
                                                            throw new IllegalStateException(var22.toString());
                                                         }
                                                      }

                                                      if (var55.hasModifiers() && (var55.getModifiers() & -36881) != 0) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal modifiers of ");
                                                         var22.append(var55);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      HashSet var57 = new HashSet();
                                                      Iterator var49 = var55.getDeclaredAnnotations().iterator();

                                                      while(var49.hasNext()) {
                                                         AnnotationDescription var58 = (AnnotationDescription)var49.next();
                                                         if (!var58.isSupportedOn(ElementType.PARAMETER)) {
                                                            var21 = new StringBuilder();
                                                            var21.append("Cannot add ");
                                                            var21.append(var58);
                                                            var21.append(var42);
                                                            var21.append(var55);
                                                            throw new IllegalStateException(var21.toString());
                                                         }

                                                         if (!var57.add(var58.getAnnotationType())) {
                                                            var22 = new StringBuilder();
                                                            var22.append("Duplicate annotation ");
                                                            var22.append(var58);
                                                            var22.append(" of ");
                                                            var22.append(var55);
                                                            var22.append(" for ");
                                                            var22.append(var54);
                                                            throw new IllegalStateException(var22.toString());
                                                         }
                                                      }
                                                   }

                                                   Iterator var39 = var54.getExceptionTypes().iterator();

                                                   while(var39.hasNext()) {
                                                      var37 = (TypeDescription.Generic)var39.next();
                                                      if (!(Boolean)var37.accept(TypeDescription.Generic.Visitor.Validator.EXCEPTION)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Illegal exception type ");
                                                         var22.append(var37);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!(Boolean)var37.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                                                         var22 = new StringBuilder();
                                                         var22.append(var23);
                                                         var22.append(var37);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }

                                                      if (!var54.isSynthetic() && !var37.asErasure().isVisibleTo(this)) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Invisible exception type ");
                                                         var22.append(var37);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }
                                                   }

                                                   HashSet var50 = new HashSet();
                                                   var8 = var54.getDeclaredAnnotations().iterator();

                                                   while(var8.hasNext()) {
                                                      AnnotationDescription var56 = (AnnotationDescription)var8.next();
                                                      ElementType var41;
                                                      if (var54.isMethod()) {
                                                         var41 = ElementType.METHOD;
                                                      } else {
                                                         var41 = ElementType.CONSTRUCTOR;
                                                      }

                                                      if (!var56.isSupportedOn(var41)) {
                                                         var21 = new StringBuilder();
                                                         var21.append("Cannot add ");
                                                         var21.append(var56);
                                                         var21.append(var42);
                                                         var21.append(var54);
                                                         throw new IllegalStateException(var21.toString());
                                                      }

                                                      if (!var50.add(var56.getAnnotationType())) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Duplicate annotation ");
                                                         var22.append(var56);
                                                         var22.append(" for ");
                                                         var22.append(var54);
                                                         throw new IllegalStateException(var22.toString());
                                                      }
                                                   }

                                                   AnnotationValue var48 = var54.getDefaultValue();
                                                   if (var48 != null && !var54.isDefaultValue(var48)) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Illegal default value ");
                                                      var22.append(var48);
                                                      var22.append("for ");
                                                      var22.append(var54);
                                                      throw new IllegalStateException(var22.toString());
                                                   }

                                                   TypeDescription.Generic var45 = var54.getReceiverType();
                                                   if (var45 != null && !(Boolean)var45.accept(TypeDescription.Generic.Visitor.Validator.RECEIVER)) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Illegal receiver type ");
                                                      var22.append(var45);
                                                      var22.append(" for ");
                                                      var22.append(var54);
                                                      throw new IllegalStateException(var22.toString());
                                                   }

                                                   if (var54.isStatic()) {
                                                      if (var45 != null) {
                                                         var22 = new StringBuilder();
                                                         var22.append("Static method ");
                                                         var22.append(var54);
                                                         var22.append(" defines a non-null receiver ");
                                                         var22.append(var45);
                                                         throw new IllegalStateException(var22.toString());
                                                      }
                                                   } else if (var54.isConstructor()) {
                                                      if (var45 != null) {
                                                         TypeDescription var51 = var45.asErasure();
                                                         if (var13 == null) {
                                                            var43 = this;
                                                         } else {
                                                            var43 = var13;
                                                         }

                                                         if (var51.equals(var43)) {
                                                            continue;
                                                         }
                                                      }

                                                      var22 = new StringBuilder();
                                                      var22.append("Constructor ");
                                                      var22.append(var54);
                                                      var22.append(" defines an illegal receiver ");
                                                      var22.append(var45);
                                                      throw new IllegalStateException(var22.toString());
                                                   } else if (var45 == null || !this.equals(var45.asErasure())) {
                                                      var22 = new StringBuilder();
                                                      var22.append("Method ");
                                                      var22.append(var54);
                                                      var22.append(" defines an illegal receiver ");
                                                      var22.append(var45);
                                                      throw new IllegalStateException(var22.toString());
                                                   }
                                                }

                                                return this;
                                             }

                                             FieldDescription.InDefinedShape var10 = (FieldDescription.InDefinedShape)var5.next();
                                             String var36 = var10.getName();
                                             if (!var6.add(var10.asSignatureToken())) {
                                                var22 = new StringBuilder();
                                                var22.append("Duplicate field definition for ");
                                                var22.append(var10);
                                                throw new IllegalStateException(var22.toString());
                                             }

                                             if (!isValidIdentifier(var36)) {
                                                var22 = new StringBuilder();
                                                var22.append("Illegal field name for ");
                                                var22.append(var10);
                                                throw new IllegalStateException(var22.toString());
                                             }

                                             if ((var10.getModifiers() & -151776) != 0) {
                                                var22 = new StringBuilder();
                                                var22.append("Illegal field modifiers ");
                                                var22.append(var10.getModifiers());
                                                var22.append(" for ");
                                                var22.append(var10);
                                                throw new IllegalStateException(var22.toString());
                                             }

                                             var37 = var10.getType();
                                             if (!(Boolean)var37.accept(TypeDescription.Generic.Visitor.Validator.FIELD)) {
                                                var22 = new StringBuilder();
                                                var22.append("Illegal field type ");
                                                var22.append(var37);
                                                var22.append(" for ");
                                                var22.append(var10);
                                                throw new IllegalStateException(var22.toString());
                                             }

                                             if (!(Boolean)var37.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                                                var22 = new StringBuilder();
                                                var22.append("Illegal type annotations on ");
                                                var22.append(var37);
                                                var22.append(" for ");
                                                var22.append(this);
                                                throw new IllegalStateException(var22.toString());
                                             }

                                             if (!var10.isSynthetic() && !var37.asErasure().isVisibleTo(this)) {
                                                var22 = new StringBuilder();
                                                var22.append("Invisible field type ");
                                                var22.append(var10.getType());
                                                var22.append(" for ");
                                                var22.append(var10);
                                                throw new IllegalStateException(var22.toString());
                                             }

                                             HashSet var14 = new HashSet();
                                             var8 = var10.getDeclaredAnnotations().iterator();

                                             while(var8.hasNext()) {
                                                AnnotationDescription var12 = (AnnotationDescription)var8.next();
                                                if (!var12.isSupportedOn(ElementType.FIELD)) {
                                                   var22 = new StringBuilder();
                                                   var22.append("Cannot add ");
                                                   var22.append(var12);
                                                   var22.append(" on ");
                                                   var22.append(var10);
                                                   throw new IllegalStateException(var22.toString());
                                                }

                                                if (!var14.add(var12.getAnnotationType())) {
                                                   var22 = new StringBuilder();
                                                   var22.append("Duplicate annotation ");
                                                   var22.append(var12);
                                                   var22.append(" for ");
                                                   var22.append(var10);
                                                   throw new IllegalStateException(var22.toString());
                                                }
                                             }
                                          }
                                       }

                                       var32 = (AnnotationDescription)var5.next();
                                       if (!var32.isSupportedOn(ElementType.TYPE) && (!this.isAnnotation() || !var32.isSupportedOn(ElementType.ANNOTATION_TYPE)) && (!this.isPackageType() || !var32.isSupportedOn(ElementType.PACKAGE))) {
                                          var22 = new StringBuilder();
                                          var22.append("Cannot add ");
                                          var22.append(var32);
                                          var22.append(" on ");
                                          var22.append(this);
                                          throw new IllegalStateException(var22.toString());
                                       }
                                    } while(var34.add(var32.getAnnotationType()));

                                    var22 = new StringBuilder();
                                    var22.append("Duplicate annotation ");
                                    var22.append(var32);
                                    var22.append(" for ");
                                    var22.append(this);
                                    throw new IllegalStateException(var22.toString());
                                 }

                                 var29 = (TypeDescription)var31.next();
                              } while(var29.isAssignableTo((TypeDescription)this) && !var29.equals(this));

                              var21 = new StringBuilder();
                              var21.append("Cannot assign permitted subclass ");
                              var21.append(var29);
                              var21.append(" to ");
                              var21.append(this);
                              throw new IllegalStateException(var21.toString());
                           }

                           var33 = (TypeDescription)var20.next();
                           if (var33.isArray() || var33.isPrimitive()) {
                              var22 = new StringBuilder();
                              var22.append("Cannot define array type or primitive type ");
                              var22.append(var33);
                              var22.append(" + as declared type for ");
                              var22.append(this);
                              throw new IllegalStateException(var22.toString());
                           }
                        } while(var6.add(var33));

                        var22 = new StringBuilder();
                        var22.append("Duplicate definition of declared type ");
                        var22.append(var33);
                        throw new IllegalStateException(var22.toString());
                     }

                     var22 = new StringBuilder();
                     var22.append("Cannot define array type or primitive type ");
                     var22.append(var13);
                     var22.append(" + as enclosing type for ");
                     var22.append(this);
                     throw new IllegalStateException(var22.toString());
                  }

                  TypeDescription.Generic var25 = (TypeDescription.Generic)var20.next();
                  var23 = var25.getSymbol();
                  if (!var6.add(var23)) {
                     var22 = new StringBuilder();
                     var22.append("Duplicate type variable symbol '");
                     var22.append(var25);
                     var22.append("' for ");
                     var22.append(this);
                     throw new IllegalStateException(var22.toString());
                  }

                  if (!isValidIdentifier(var23)) {
                     var22 = new StringBuilder();
                     var22.append("Illegal type variable name '");
                     var22.append(var25);
                     var22.append("' for ");
                     var22.append(this);
                     throw new IllegalStateException(var22.toString());
                  }

                  if (!TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.ofFormalTypeVariable(var25)) {
                     var22 = new StringBuilder();
                     var22.append("Illegal type annotation on '");
                     var22.append(var25);
                     var22.append("' for ");
                     var22.append(this);
                     throw new IllegalStateException(var22.toString());
                  }

                  HashSet var30 = new HashSet();
                  var8 = var25.getUpperBounds().iterator();
                  var1 = false;

                  while(true) {
                     if (var8.hasNext()) {
                        TypeDescription.Generic var26 = (TypeDescription.Generic)var8.next();
                        if (!(Boolean)var26.accept(TypeDescription.Generic.Visitor.Validator.TYPE_VARIABLE)) {
                           var22 = new StringBuilder();
                           var22.append("Illegal type variable bound ");
                           var22.append(var26);
                           var22.append(" of ");
                           var22.append(var25);
                           var22.append(" for ");
                           var22.append(this);
                           throw new IllegalStateException(var22.toString());
                        }

                        if ((Boolean)var26.accept(TypeDescription.Generic.Visitor.Validator.ForTypeAnnotations.INSTANCE)) {
                           if (!var30.add(var26)) {
                              var22 = new StringBuilder();
                              var22.append("Duplicate bound ");
                              var22.append(var26);
                              var22.append(" of ");
                              var22.append(var25);
                              var22.append(" for ");
                              var22.append(this);
                              throw new IllegalStateException(var22.toString());
                           }

                           if (!var1 || !var26.getSort().isTypeVariable() && var26.isInterface()) {
                              var1 = true;
                              continue;
                           }

                           var22 = new StringBuilder();
                           var22.append("Illegal interface bound ");
                           var22.append(var26);
                           var22.append(" of ");
                           var22.append(var25);
                           var22.append(" for ");
                           var22.append(this);
                           throw new IllegalStateException(var22.toString());
                        }

                        var22 = new StringBuilder();
                        var22.append("Illegal type annotations on type variable ");
                        var22.append(var26);
                        var22.append(" for ");
                        var22.append(this);
                        throw new IllegalStateException(var22.toString());
                     }

                     if (!var1) {
                        var22 = new StringBuilder();
                        var22.append("Type variable ");
                        var22.append(var25);
                        var22.append(" for ");
                        var22.append(this);
                        var22.append(" does not define at least one bound");
                        throw new IllegalStateException(var22.toString());
                     }
                     break;
                  }
               }
            }
         }
      }

      public WithFlexibleName withAnnotations(List<? extends AnnotationDescription> var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, CompoundList.of(this.annotationDescriptions, var1), this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withAnonymousClass(boolean var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, var1, false, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withAuxiliaryField(FieldDescription.Token var1, Object var2) {
         HashMap var4 = new HashMap(this.auxiliaryFields);
         Object var3 = var4.put(var1.getName(), var2);
         if (var3 != null) {
            if (var3 == var2) {
               return this;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Field ");
               var5.append(var1.getName());
               var5.append(" for ");
               var5.append(this);
               var5.append(" already mapped to ");
               var5.append(var3);
               var5.append(" and not ");
               var5.append(var2);
               throw new IllegalStateException(var5.toString());
            }
         } else {
            return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, CompoundList.of((List)this.fieldTokens, (Object)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(this))), var4, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, new LoadedTypeInitializer.Compound(new LoadedTypeInitializer[]{this.loadedTypeInitializer, new LoadedTypeInitializer.ForStaticField(var1.getName(), var2)}), this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
         }
      }

      public WithFlexibleName withDeclaredTypes(TypeList var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, CompoundList.of((List)this.declaredTypes, (List)var1), this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withDeclaringType(@MaybeNull TypeDescription var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, var1, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withEnclosingMethod(MethodDescription.InDefinedShape var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, var1, var1.getDeclaringType(), this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withEnclosingType(@MaybeNull TypeDescription var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, MethodDescription.UNDEFINED, var1, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withField(FieldDescription.Token var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, CompoundList.of((List)this.fieldTokens, (Object)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(this))), this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withInitializer(LoadedTypeInitializer var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, new LoadedTypeInitializer.Compound(new LoadedTypeInitializer[]{this.loadedTypeInitializer, var1}), this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withInitializer(ByteCodeAppender var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer.expandWith(var1), this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withInterfaces(TypeList.Generic var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, CompoundList.of((List)this.interfaceTypes, (List)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(this))), this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withLocalClass(boolean var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, false, var1, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withMethod(MethodDescription.Token var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, CompoundList.of((List)this.methodTokens, (Object)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(this))), this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withModifiers(int var1) {
         return new Default(this.name, var1, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withName(String var1) {
         return new Default(var1, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withNestHost(TypeDescription var1) {
         String var17 = this.name;
         int var2 = this.modifiers;
         TypeDescription.Generic var13 = this.superClass;
         List var19 = this.typeVariables;
         List var11 = this.interfaceTypes;
         List var21 = this.fieldTokens;
         Map var22 = this.auxiliaryFields;
         List var15 = this.methodTokens;
         List var7 = this.recordComponentTokens;
         List var20 = this.annotationDescriptions;
         TypeInitializer var16 = this.typeInitializer;
         LoadedTypeInitializer var8 = this.loadedTypeInitializer;
         TypeDescription var9 = this.declaringType;
         MethodDescription.InDefinedShape var10 = this.enclosingMethod;
         TypeDescription var14 = this.enclosingType;
         List var12 = this.declaredTypes;
         List var18 = this.permittedSubclasses;
         boolean var5 = this.anonymousClass;
         boolean var3 = this.localClass;
         boolean var4 = this.record;
         TypeDescription var6 = var1;
         if (var1.equals(this)) {
            var6 = TargetType.DESCRIPTION;
         }

         return new Default(var17, var2, var13, var19, var11, var21, var22, var15, var7, var20, var16, var8, var9, var10, var14, var12, var18, var5, var3, var4, var6, Collections.emptyList());
      }

      public WithFlexibleName withNestMembers(TypeList var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, TargetType.DESCRIPTION, CompoundList.of((List)this.nestMembers, (List)var1));
      }

      public WithFlexibleName withPermittedSubclasses(@MaybeNull TypeList var1) {
         String var14 = this.name;
         int var2 = this.modifiers;
         TypeDescription.Generic var12 = this.superClass;
         List var5 = this.typeVariables;
         List var13 = this.interfaceTypes;
         List var8 = this.fieldTokens;
         Map var15 = this.auxiliaryFields;
         List var9 = this.methodTokens;
         List var10 = this.recordComponentTokens;
         List var16 = this.annotationDescriptions;
         TypeInitializer var4 = this.typeInitializer;
         LoadedTypeInitializer var18 = this.loadedTypeInitializer;
         TypeDescription var6 = this.declaringType;
         MethodDescription.InDefinedShape var17 = this.enclosingMethod;
         TypeDescription var11 = this.enclosingType;
         List var7 = this.declaredTypes;
         Object var3 = var1;
         if (var1 != null) {
            List var19 = this.permittedSubclasses;
            if (var19 == null) {
               var3 = var1;
            } else {
               var3 = CompoundList.of((List)var19, (List)var1);
            }
         }

         return new Default(var14, var2, var12, var5, var13, var8, var15, var9, var10, var16, var4, var18, var6, var17, var11, var7, (List)var3, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withRecord(boolean var1) {
         String var5 = this.name;
         int var2 = this.modifiers;
         TypeDescription.Generic var8 = this.superClass;
         List var6 = this.typeVariables;
         List var9 = this.interfaceTypes;
         List var10 = this.fieldTokens;
         Map var4 = this.auxiliaryFields;
         List var7 = this.methodTokens;
         List var3;
         if (var1) {
            var3 = this.recordComponentTokens;
         } else {
            var3 = Collections.emptyList();
         }

         return new Default(var5, var2, var8, var6, var9, var10, var4, var7, var3, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, var1, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withRecordComponent(RecordComponentDescription.Token var1) {
         return new Default(this.name, this.modifiers, this.superClass, this.typeVariables, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, CompoundList.of((List)this.recordComponentTokens, (Object)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(this))), this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, true, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withTypeVariable(TypeVariableToken var1) {
         return new Default(this.name, this.modifiers, this.superClass, CompoundList.of((List)this.typeVariables, (Object)var1.accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(this))), this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }

      public WithFlexibleName withTypeVariables(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2) {
         ArrayList var6 = new ArrayList(this.typeVariables.size());
         Iterator var5 = this.typeVariables.iterator();

         for(int var3 = 0; var5.hasNext(); ++var3) {
            TypeVariableToken var4 = (TypeVariableToken)var5.next();
            if (var1.matches(this.getTypeVariables().get(var3))) {
               var4 = (TypeVariableToken)var2.transform(this, var4);
            }

            var6.add(var4);
         }

         return new Default(this.name, this.modifiers, this.superClass, var6, this.interfaceTypes, this.fieldTokens, this.auxiliaryFields, this.methodTokens, this.recordComponentTokens, this.annotationDescriptions, this.typeInitializer, this.loadedTypeInitializer, this.declaringType, this.enclosingMethod, this.enclosingType, this.declaredTypes, this.permittedSubclasses, this.anonymousClass, this.localClass, this.record, this.nestHost, this.nestMembers);
      }
   }

   public interface Factory {
      WithFlexibleName represent(TypeDescription var1);

      WithFlexibleName subclass(String var1, int var2, TypeDescription.Generic var3);

      public static enum Default implements Factory {
         private static final Default[] $VALUES;
         FROZEN,
         MODIFIABLE;

         static {
            Default var1 = new Default("MODIFIABLE", 0) {
               public WithFlexibleName represent(TypeDescription var1) {
                  String var20 = var1.getName();
                  int var2 = var1.getModifiers();
                  TypeDescription.Generic var19 = var1.getSuperClass();
                  ByteCodeElement.Token.TokenList var18 = var1.getTypeVariables().asTokenList(ElementMatchers.is((Object)var1));
                  TypeList.Generic var8 = var1.getInterfaces().accept(TypeDescription.Generic.Visitor.Substitutor.ForDetachment.of(var1));
                  ByteCodeElement.Token.TokenList var21 = var1.getDeclaredFields().asTokenList(ElementMatchers.is((Object)var1));
                  Map var13 = Collections.emptyMap();
                  ByteCodeElement.Token.TokenList var12 = var1.getDeclaredMethods().asTokenList(ElementMatchers.is((Object)var1));
                  ByteCodeElement.Token.TokenList var22 = var1.getRecordComponents().asTokenList(ElementMatchers.is((Object)var1));
                  AnnotationList var15 = var1.getDeclaredAnnotations();
                  TypeInitializer.None var11 = TypeInitializer.None.INSTANCE;
                  LoadedTypeInitializer.NoOp var14 = LoadedTypeInitializer.NoOp.INSTANCE;
                  TypeDescription var10 = var1.getDeclaringType();
                  MethodDescription.InDefinedShape var16 = var1.getEnclosingMethod();
                  TypeDescription var9 = var1.getEnclosingType();
                  TypeList var17 = var1.getDeclaredTypes();
                  TypeList var6;
                  if (var1.isSealed()) {
                     var6 = var1.getPermittedSubtypes();
                  } else {
                     var6 = TypeList.UNDEFINED;
                  }

                  boolean var5 = var1.isAnonymousType();
                  boolean var3 = var1.isLocalType();
                  boolean var4 = var1.isRecord();
                  TypeDescription var7;
                  if (var1.isNestHost()) {
                     var7 = TargetType.DESCRIPTION;
                  } else {
                     var7 = var1.getNestHost();
                  }

                  Object var23;
                  if (var1.isNestHost()) {
                     var23 = var1.getNestMembers().filter(ElementMatchers.not(ElementMatchers.is((Object)var1)));
                  } else {
                     var23 = Collections.emptyList();
                  }

                  return new Default(var20, var2, var19, var18, var8, var21, var13, var12, var22, var15, var11, var14, var10, var16, var9, var17, var6, var5, var3, var4, var7, (List)var23);
               }
            };
            MODIFIABLE = var1;
            Default var0 = new Default("FROZEN", 1) {
               public WithFlexibleName represent(TypeDescription var1) {
                  return new Frozen(var1, LoadedTypeInitializer.NoOp.INSTANCE);
               }
            };
            FROZEN = var0;
            $VALUES = new Default[]{var1, var0};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }

         public WithFlexibleName subclass(String var1, int var2, TypeDescription.Generic var3) {
            return new Default(var1, var2, var3, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), Collections.emptyMap(), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), TypeInitializer.None.INSTANCE, LoadedTypeInitializer.NoOp.INSTANCE, TypeDescription.UNDEFINED, MethodDescription.UNDEFINED, TypeDescription.UNDEFINED, Collections.emptyList(), TypeList.UNDEFINED, false, false, false, TargetType.DESCRIPTION, Collections.emptyList());
         }
      }
   }

   public static class Frozen extends TypeDescription.AbstractBase.OfSimpleType implements WithFlexibleName {
      private final LoadedTypeInitializer loadedTypeInitializer;
      private final TypeDescription typeDescription;

      protected Frozen(TypeDescription var1, LoadedTypeInitializer var2) {
         this.typeDescription = var1;
         this.loadedTypeInitializer = var2;
      }

      public int getActualModifiers(boolean var1) {
         return this.typeDescription.getActualModifiers(var1);
      }

      @MaybeNull
      public ClassFileVersion getClassFileVersion() {
         return this.typeDescription.getClassFileVersion();
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.typeDescription.getDeclaredAnnotations();
      }

      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         return this.typeDescription.getDeclaredFields();
      }

      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         return this.typeDescription.getDeclaredMethods();
      }

      public TypeList getDeclaredTypes() {
         return this.typeDescription.getDeclaredTypes();
      }

      @MaybeNull
      public TypeDescription getDeclaringType() {
         return this.typeDescription.getDeclaringType();
      }

      @MaybeNull
      public MethodDescription.InDefinedShape getEnclosingMethod() {
         return this.typeDescription.getEnclosingMethod();
      }

      @MaybeNull
      public TypeDescription getEnclosingType() {
         return this.typeDescription.getEnclosingType();
      }

      @MaybeNull
      public String getGenericSignature() {
         return this.typeDescription.getGenericSignature();
      }

      public TypeList.Generic getInterfaces() {
         return this.typeDescription.getInterfaces();
      }

      public LoadedTypeInitializer getLoadedTypeInitializer() {
         return this.loadedTypeInitializer;
      }

      public int getModifiers() {
         return this.typeDescription.getModifiers();
      }

      public String getName() {
         return this.typeDescription.getName();
      }

      public TypeDescription getNestHost() {
         return this.typeDescription.getNestHost();
      }

      public TypeList getNestMembers() {
         return this.typeDescription.getNestMembers();
      }

      @MaybeNull
      public PackageDescription getPackage() {
         return this.typeDescription.getPackage();
      }

      public TypeList getPermittedSubtypes() {
         return this.typeDescription.getPermittedSubtypes();
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         return this.typeDescription.getRecordComponents();
      }

      @MaybeNull
      public TypeDescription.Generic getSuperClass() {
         return this.typeDescription.getSuperClass();
      }

      public TypeInitializer getTypeInitializer() {
         return TypeInitializer.None.INSTANCE;
      }

      public TypeList.Generic getTypeVariables() {
         return this.typeDescription.getTypeVariables();
      }

      public boolean isAnonymousType() {
         return this.typeDescription.isAnonymousType();
      }

      public boolean isLocalType() {
         return this.typeDescription.isLocalType();
      }

      public boolean isRecord() {
         return this.typeDescription.isRecord();
      }

      public boolean isSealed() {
         return this.typeDescription.isSealed();
      }

      public TypeDescription validated() {
         return this.typeDescription;
      }

      public WithFlexibleName withAnnotations(List<? extends AnnotationDescription> var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add annotation to frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withAnonymousClass(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define anonymous class state for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withAuxiliaryField(FieldDescription.Token var1, Object var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot define auxiliary field for frozen type: ");
         var3.append(this.typeDescription);
         throw new IllegalStateException(var3.toString());
      }

      public WithFlexibleName withDeclaredTypes(TypeList var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add declared types to frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withDeclaringType(@MaybeNull TypeDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add declaring type to frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withEnclosingMethod(MethodDescription.InDefinedShape var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot set enclosing method of frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withEnclosingType(@MaybeNull TypeDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot set enclosing type of frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withField(FieldDescription.Token var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define field for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withInitializer(LoadedTypeInitializer var1) {
         return new Frozen(this.typeDescription, new LoadedTypeInitializer.Compound(new LoadedTypeInitializer[]{this.loadedTypeInitializer, var1}));
      }

      public WithFlexibleName withInitializer(ByteCodeAppender var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add initializer to frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withInterfaces(TypeList.Generic var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add interfaces for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withLocalClass(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define local class state for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withMethod(MethodDescription.Token var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define method for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withModifiers(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot change modifiers for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withName(String var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot change name of frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withNestHost(TypeDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot set nest host of frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withNestMembers(TypeList var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add nest members to frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withPermittedSubclasses(@MaybeNull TypeList var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot add permitted subclasses to frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withRecord(boolean var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define record state for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withRecordComponent(RecordComponentDescription.Token var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define record component for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withTypeVariable(TypeVariableToken var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot define type variable for frozen type: ");
         var2.append(this.typeDescription);
         throw new IllegalStateException(var2.toString());
      }

      public WithFlexibleName withTypeVariables(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot add type variables of frozen type: ");
         var3.append(this.typeDescription);
         throw new IllegalStateException(var3.toString());
      }
   }

   public interface Prepareable {
      InstrumentedType prepare(InstrumentedType var1);

      public static enum NoOp implements Prepareable {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }
      }
   }

   public interface WithFlexibleName extends InstrumentedType {
      WithFlexibleName withAnnotations(List<? extends AnnotationDescription> var1);

      WithFlexibleName withAnonymousClass(boolean var1);

      WithFlexibleName withAuxiliaryField(FieldDescription.Token var1, Object var2);

      WithFlexibleName withDeclaredTypes(TypeList var1);

      WithFlexibleName withDeclaringType(@MaybeNull TypeDescription var1);

      WithFlexibleName withEnclosingMethod(MethodDescription.InDefinedShape var1);

      WithFlexibleName withEnclosingType(@MaybeNull TypeDescription var1);

      WithFlexibleName withField(FieldDescription.Token var1);

      WithFlexibleName withInitializer(LoadedTypeInitializer var1);

      WithFlexibleName withInitializer(ByteCodeAppender var1);

      WithFlexibleName withInterfaces(TypeList.Generic var1);

      WithFlexibleName withLocalClass(boolean var1);

      WithFlexibleName withMethod(MethodDescription.Token var1);

      WithFlexibleName withModifiers(int var1);

      WithFlexibleName withName(String var1);

      WithFlexibleName withNestHost(TypeDescription var1);

      WithFlexibleName withNestMembers(TypeList var1);

      WithFlexibleName withPermittedSubclasses(@MaybeNull TypeList var1);

      WithFlexibleName withRecord(boolean var1);

      WithFlexibleName withRecordComponent(RecordComponentDescription.Token var1);

      WithFlexibleName withTypeVariable(TypeVariableToken var1);

      WithFlexibleName withTypeVariables(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2);
   }
}
