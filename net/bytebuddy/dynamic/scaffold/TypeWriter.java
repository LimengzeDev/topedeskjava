package net.bytebuddy.dynamic.scaffold;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedExceptionAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nonnull;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.RecordComponentList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.TypeResolutionStrategy;
import net.bytebuddy.dynamic.scaffold.inline.MethodRebaseResolver;
import net.bytebuddy.dynamic.scaffold.inline.RebaseImplementationTarget;
import net.bytebuddy.dynamic.scaffold.subclass.SubclassImplementationTarget;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.attribute.AnnotationAppender;
import net.bytebuddy.implementation.attribute.AnnotationRetention;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.implementation.attribute.RecordComponentAttributeAppender;
import net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.ClassWriter;
import net.bytebuddy.jar.asm.ConstantDynamic;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.TypePath;
import net.bytebuddy.jar.asm.commons.ClassRemapper;
import net.bytebuddy.jar.asm.commons.Remapper;
import net.bytebuddy.jar.asm.commons.SimpleRemapper;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.nullability.UnknownNull;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import net.bytebuddy.utility.visitor.ContextClassVisitor;
import net.bytebuddy.utility.visitor.MetadataAwareClassVisitor;

public interface TypeWriter<T> {
   String DUMP_PROPERTY = "net.bytebuddy.dump";

   DynamicType.Unloaded<T> make(TypeResolutionStrategy.Resolved var1);

   ContextClassVisitor wrap(ClassVisitor var1, int var2, int var3);

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class Default<S> implements TypeWriter<S> {
      private static final boolean ACCESS_CONTROLLER;
      @MaybeNull
      protected static final String DUMP_FOLDER;
      @AlwaysNull
      private static final String NO_REFERENCE;
      protected final AnnotationRetention annotationRetention;
      protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
      protected final AsmVisitorWrapper asmVisitorWrapper;
      protected final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
      protected final List<? extends DynamicType> auxiliaryTypes;
      protected final ClassFileVersion classFileVersion;
      protected final ClassWriterStrategy classWriterStrategy;
      protected final FieldPool fieldPool;
      protected final FieldList<FieldDescription.InDefinedShape> fields;
      protected final Implementation.Context.Factory implementationContextFactory;
      protected final MethodList<?> instrumentedMethods;
      protected final TypeDescription instrumentedType;
      protected final LoadedTypeInitializer loadedTypeInitializer;
      protected final MethodList<?> methods;
      protected final RecordComponentPool recordComponentPool;
      protected final RecordComponentList<RecordComponentDescription.InDefinedShape> recordComponents;
      protected final TypeAttributeAppender typeAttributeAppender;
      protected final TypeInitializer typeInitializer;
      protected final TypePool typePool;
      protected final TypeValidation typeValidation;

      static {
         boolean var0 = false;
         String var1 = null;

         label26: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label26;
            } catch (ClassNotFoundException var4) {
            } catch (SecurityException var5) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         NO_REFERENCE = null;

         label21: {
            String var6;
            try {
               GetSystemPropertyAction var2 = new GetSystemPropertyAction("net.bytebuddy.dump");
               var6 = (String)doPrivileged((PrivilegedAction)var2);
            } catch (RuntimeException var3) {
               break label21;
            }

            var1 = var6;
         }

         DUMP_FOLDER = var1;
      }

      protected Default(TypeDescription var1, ClassFileVersion var2, FieldPool var3, RecordComponentPool var4, List<? extends DynamicType> var5, FieldList<FieldDescription.InDefinedShape> var6, MethodList<?> var7, MethodList<?> var8, RecordComponentList<RecordComponentDescription.InDefinedShape> var9, LoadedTypeInitializer var10, TypeInitializer var11, TypeAttributeAppender var12, AsmVisitorWrapper var13, AnnotationValueFilter.Factory var14, AnnotationRetention var15, AuxiliaryType.NamingStrategy var16, Implementation.Context.Factory var17, TypeValidation var18, ClassWriterStrategy var19, TypePool var20) {
         this.instrumentedType = var1;
         this.classFileVersion = var2;
         this.fieldPool = var3;
         this.recordComponentPool = var4;
         this.auxiliaryTypes = var5;
         this.fields = var6;
         this.methods = var7;
         this.instrumentedMethods = var8;
         this.recordComponents = var9;
         this.loadedTypeInitializer = var10;
         this.typeInitializer = var11;
         this.typeAttributeAppender = var12;
         this.asmVisitorWrapper = var13;
         this.auxiliaryTypeNamingStrategy = var16;
         this.annotationValueFilterFactory = var14;
         this.annotationRetention = var15;
         this.implementationContextFactory = var17;
         this.typeValidation = var18;
         this.classWriterStrategy = var19;
         this.typePool = var20;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedExceptionAction<T> var0) throws Exception {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static <U> TypeWriter<U> forCreation(MethodRegistry.Compiled var0, List<? extends DynamicType> var1, FieldPool var2, RecordComponentPool var3, TypeAttributeAppender var4, AsmVisitorWrapper var5, ClassFileVersion var6, AnnotationValueFilter.Factory var7, AnnotationRetention var8, AuxiliaryType.NamingStrategy var9, Implementation.Context.Factory var10, TypeValidation var11, ClassWriterStrategy var12, TypePool var13) {
         return new ForCreation(var0.getInstrumentedType(), var6, var2, var0, var3, var1, var0.getInstrumentedType().getDeclaredFields(), var0.getMethods(), var0.getInstrumentedMethods(), var0.getInstrumentedType().getRecordComponents(), var0.getLoadedTypeInitializer(), var0.getTypeInitializer(), var4, var5, var7, var8, var9, var10, var11, var12, var13);
      }

      public static <U> TypeWriter<U> forDecoration(TypeDescription var0, ClassFileVersion var1, List<? extends DynamicType> var2, List<? extends MethodDescription> var3, TypeAttributeAppender var4, AsmVisitorWrapper var5, AnnotationValueFilter.Factory var6, AnnotationRetention var7, AuxiliaryType.NamingStrategy var8, Implementation.Context.Factory var9, TypeValidation var10, ClassWriterStrategy var11, TypePool var12, ClassFileLocator var13) {
         return new ForInlining.WithDecorationOnly(var0, var1, var2, new MethodList.Explicit(var3), var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
      }

      public static <U> TypeWriter<U> forRebasing(MethodRegistry.Prepared var0, List<? extends DynamicType> var1, FieldPool var2, RecordComponentPool var3, TypeAttributeAppender var4, AsmVisitorWrapper var5, ClassFileVersion var6, AnnotationValueFilter.Factory var7, AnnotationRetention var8, AuxiliaryType.NamingStrategy var9, Implementation.Context.Factory var10, TypeValidation var11, ClassWriterStrategy var12, TypePool var13, TypeDescription var14, ClassFileLocator var15, MethodRebaseResolver var16) {
         return new ForInlining.WithFullProcessing(var0.getInstrumentedType(), var6, var2, var3, CompoundList.of(var1, var16.getAuxiliaryTypes()), var0.getInstrumentedType().getDeclaredFields(), var0.getMethods(), var0.getInstrumentedMethods(), var0.getInstrumentedType().getRecordComponents(), var0.getLoadedTypeInitializer(), var0.getTypeInitializer(), var4, var5, var7, var8, var9, var10, var11, var12, var13, var14, var15, var0, new RebaseImplementationTarget.Factory(var16), var16);
      }

      public static <U> TypeWriter<U> forRedefinition(MethodRegistry.Prepared var0, List<? extends DynamicType> var1, FieldPool var2, RecordComponentPool var3, TypeAttributeAppender var4, AsmVisitorWrapper var5, ClassFileVersion var6, AnnotationValueFilter.Factory var7, AnnotationRetention var8, AuxiliaryType.NamingStrategy var9, Implementation.Context.Factory var10, TypeValidation var11, ClassWriterStrategy var12, TypePool var13, TypeDescription var14, ClassFileLocator var15) {
         return new ForInlining.WithFullProcessing(var0.getInstrumentedType(), var6, var2, var3, var1, var0.getInstrumentedType().getDeclaredFields(), var0.getMethods(), var0.getInstrumentedMethods(), var0.getInstrumentedType().getRecordComponents(), var0.getLoadedTypeInitializer(), var0.getTypeInitializer(), var4, var5, var7, var8, var9, var10, var11, var12, var13, var14, var15, var0, SubclassImplementationTarget.Factory.LEVEL_TYPE, MethodRebaseResolver.Disabled.INSTANCE);
      }

      protected abstract Default<S>.UnresolvedType create(TypeInitializer var1, ClassDumpAction.Dispatcher var2);

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            AnnotationRetention var2 = this.annotationRetention;
            Default var3 = (Default)var1;
            if (!var2.equals(var3.annotationRetention)) {
               return false;
            } else if (!this.typeValidation.equals(var3.typeValidation)) {
               return false;
            } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
               return false;
            } else if (!this.classFileVersion.equals(var3.classFileVersion)) {
               return false;
            } else if (!this.fieldPool.equals(var3.fieldPool)) {
               return false;
            } else if (!this.recordComponentPool.equals(var3.recordComponentPool)) {
               return false;
            } else if (!this.auxiliaryTypes.equals(var3.auxiliaryTypes)) {
               return false;
            } else if (!this.fields.equals(var3.fields)) {
               return false;
            } else if (!this.methods.equals(var3.methods)) {
               return false;
            } else if (!this.instrumentedMethods.equals(var3.instrumentedMethods)) {
               return false;
            } else if (!this.recordComponents.equals(var3.recordComponents)) {
               return false;
            } else if (!this.loadedTypeInitializer.equals(var3.loadedTypeInitializer)) {
               return false;
            } else if (!this.typeInitializer.equals(var3.typeInitializer)) {
               return false;
            } else if (!this.typeAttributeAppender.equals(var3.typeAttributeAppender)) {
               return false;
            } else if (!this.asmVisitorWrapper.equals(var3.asmVisitorWrapper)) {
               return false;
            } else if (!this.annotationValueFilterFactory.equals(var3.annotationValueFilterFactory)) {
               return false;
            } else if (!this.auxiliaryTypeNamingStrategy.equals(var3.auxiliaryTypeNamingStrategy)) {
               return false;
            } else if (!this.implementationContextFactory.equals(var3.implementationContextFactory)) {
               return false;
            } else if (!this.classWriterStrategy.equals(var3.classWriterStrategy)) {
               return false;
            } else {
               return this.typePool.equals(var3.typePool);
            }
         }
      }

      public int hashCode() {
         return (((((((((((((((((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.fieldPool.hashCode()) * 31 + this.recordComponentPool.hashCode()) * 31 + this.auxiliaryTypes.hashCode()) * 31 + this.fields.hashCode()) * 31 + this.methods.hashCode()) * 31 + this.instrumentedMethods.hashCode()) * 31 + this.recordComponents.hashCode()) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.typeInitializer.hashCode()) * 31 + this.typeAttributeAppender.hashCode()) * 31 + this.asmVisitorWrapper.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.classWriterStrategy.hashCode()) * 31 + this.typePool.hashCode();
      }

      public DynamicType.Unloaded<S> make(TypeResolutionStrategy.Resolved var1) {
         String var2 = DUMP_FOLDER;
         Object var4;
         if (var2 == null) {
            var4 = TypeWriter.Default.ClassDumpAction.Dispatcher.Disabled.INSTANCE;
         } else {
            var4 = new ClassDumpAction.Dispatcher.Enabled(var2, System.currentTimeMillis());
         }

         UnresolvedType var3 = this.create(var1.injectedInto(this.typeInitializer), (ClassDumpAction.Dispatcher)var4);
         ((ClassDumpAction.Dispatcher)var4).dump(this.instrumentedType, false, var3.getBinaryRepresentation());
         return var3.toDynamicType(var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ClassDumpAction implements PrivilegedExceptionAction<Void> {
         @AlwaysNull
         private static final Void NOTHING;
         private final byte[] binaryRepresentation;
         private final TypeDescription instrumentedType;
         private final boolean original;
         private final long suffix;
         private final String target;

         protected ClassDumpAction(String var1, TypeDescription var2, boolean var3, long var4, byte[] var6) {
            this.target = var1;
            this.instrumentedType = var2;
            this.original = var3;
            this.suffix = var4;
            this.binaryRepresentation = var6;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.original;
               ClassDumpAction var3 = (ClassDumpAction)var1;
               if (var2 != var3.original) {
                  return false;
               } else if (this.suffix != var3.suffix) {
                  return false;
               } else if (!this.target.equals(var3.target)) {
                  return false;
               } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                  return false;
               } else {
                  return Arrays.equals(this.binaryRepresentation, var3.binaryRepresentation);
               }
            }
         }

         public int hashCode() {
            int var2 = this.getClass().hashCode();
            int var3 = this.target.hashCode();
            int var1 = this.instrumentedType.hashCode();
            byte var4 = this.original;
            long var5 = this.suffix;
            return ((((var2 * 31 + var3) * 31 + var1) * 31 + var4) * 31 + (int)(var5 ^ var5 >>> 32)) * 31 + Arrays.hashCode(this.binaryRepresentation);
         }

         public Void run() throws Exception {
            String var2 = this.target;
            StringBuilder var3 = new StringBuilder();
            var3.append(this.instrumentedType.getName());
            String var1;
            if (this.original) {
               var1 = "-original.";
            } else {
               var1 = ".";
            }

            var3.append(var1);
            var3.append(this.suffix);
            var3.append(".class");
            FileOutputStream var6 = new FileOutputStream(new File(var2, var3.toString()));

            Void var7;
            try {
               var6.write(this.binaryRepresentation);
               var7 = NOTHING;
            } finally {
               var6.close();
            }

            return var7;
         }

         protected interface Dispatcher {
            void dump(TypeDescription var1, boolean var2, byte[] var3);

            public static enum Disabled implements Dispatcher {
               private static final Disabled[] $VALUES;
               INSTANCE;

               static {
                  Disabled var0 = new Disabled("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Disabled[]{var0};
               }

               public void dump(TypeDescription var1, boolean var2, byte[] var3) {
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Enabled implements Dispatcher {
               private final String folder;
               private final long timestamp;

               protected Enabled(String var1, long var2) {
                  this.folder = var1;
                  this.timestamp = var2;
               }

               public void dump(TypeDescription var1, boolean var2, byte[] var3) {
                  try {
                     ClassDumpAction var4 = new ClassDumpAction(this.folder, var1, var2, this.timestamp, var3);
                     TypeWriter.Default.doPrivileged((PrivilegedExceptionAction)var4);
                  } catch (Exception var5) {
                     var5.printStackTrace();
                  }

               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     long var2 = this.timestamp;
                     Enabled var4 = (Enabled)var1;
                     if (var2 != var4.timestamp) {
                        return false;
                     } else {
                        return this.folder.equals(var4.folder);
                     }
                  }
               }

               public int hashCode() {
                  int var1 = this.getClass().hashCode();
                  int var2 = this.folder.hashCode();
                  long var3 = this.timestamp;
                  return (var1 * 31 + var2) * 31 + (int)(var3 ^ var3 >>> 32);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForCreation<U> extends Default<U> {
         private final MethodPool methodPool;

         protected ForCreation(TypeDescription var1, ClassFileVersion var2, FieldPool var3, MethodPool var4, RecordComponentPool var5, List<? extends DynamicType> var6, FieldList<FieldDescription.InDefinedShape> var7, MethodList<?> var8, MethodList<?> var9, RecordComponentList<RecordComponentDescription.InDefinedShape> var10, LoadedTypeInitializer var11, TypeInitializer var12, TypeAttributeAppender var13, AsmVisitorWrapper var14, AnnotationValueFilter.Factory var15, AnnotationRetention var16, AuxiliaryType.NamingStrategy var17, Implementation.Context.Factory var18, TypeValidation var19, ClassWriterStrategy var20, TypePool var21) {
            super(var1, var2, var3, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21);
            this.methodPool = var4;
         }

         protected Default<U>.UnresolvedType create(TypeInitializer var1, ClassDumpAction.Dispatcher var2) {
            int var4 = this.asmVisitorWrapper.mergeWriter(0);
            int var3 = this.asmVisitorWrapper.mergeReader(0);
            ClassWriter var5 = this.classWriterStrategy.resolve(var4, this.typePool);
            Implementation.Context.Factory var10 = this.implementationContextFactory;
            TypeDescription var6 = this.instrumentedType;
            AuxiliaryType.NamingStrategy var7 = this.auxiliaryTypeNamingStrategy;
            ClassFileVersion var9 = this.classFileVersion;
            ClassFileVersion var8 = this.classFileVersion;
            Implementation.Context.FrameGeneration var12;
            if ((var4 & 2) == 0 && this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6)) {
               if ((var3 & 8) == 0) {
                  var12 = Implementation.Context.FrameGeneration.GENERATE;
               } else {
                  var12 = Implementation.Context.FrameGeneration.EXPAND;
               }
            } else {
               var12 = Implementation.Context.FrameGeneration.DISABLED;
            }

            Implementation.Context.ExtractableView var22 = var10.make(var6, var7, var1, var9, var8, var12);
            ClassVisitor var21 = this.asmVisitorWrapper.wrap(this.instrumentedType, TypeWriter.Default.ValidatingClassVisitor.of(var5, this.typeValidation), var22, this.typePool, this.fields, this.methods, var4, var3);
            var4 = this.classFileVersion.getMinorMajorVersion();
            var3 = this.instrumentedType.getActualModifiers(this.instrumentedType.isInterface() ^ true);
            String var23 = this.instrumentedType.getInternalName();
            String var15 = this.instrumentedType.getGenericSignature();
            TypeDescription var11;
            if (this.instrumentedType.getSuperClass() == null) {
               var11 = TypeDescription.ForLoadedType.of(Object.class);
            } else {
               var11 = this.instrumentedType.getSuperClass().asErasure();
            }

            var21.visit(var4, var3, var23, var15, var11.getInternalName(), this.instrumentedType.getInterfaces().asErasures().toInternalNames());
            if (!this.instrumentedType.isNestHost()) {
               var21.visitNestHost(this.instrumentedType.getNestHost().getInternalName());
            }

            MethodDescription.InDefinedShape var13 = this.instrumentedType.getEnclosingMethod();
            if (var13 != null) {
               var21.visitOuterClass(var13.getDeclaringType().getInternalName(), var13.getInternalName(), var13.getDescriptor());
            } else if (this.instrumentedType.isLocalType() || this.instrumentedType.isAnonymousType()) {
               var21.visitOuterClass(this.instrumentedType.getEnclosingType().getInternalName(), TypeWriter.Default.NO_REFERENCE, TypeWriter.Default.NO_REFERENCE);
            }

            this.typeAttributeAppender.apply(var21, this.instrumentedType, this.annotationValueFilterFactory.on(this.instrumentedType));
            Iterator var14;
            if (this.instrumentedType.isNestHost()) {
               var14 = ((TypeList)this.instrumentedType.getNestMembers().filter(ElementMatchers.not(ElementMatchers.is((Object)this.instrumentedType)))).iterator();

               while(var14.hasNext()) {
                  var21.visitNestMember(((TypeDescription)var14.next()).getInternalName());
               }
            }

            var14 = this.instrumentedType.getPermittedSubtypes().iterator();

            while(var14.hasNext()) {
               var21.visitPermittedSubclass(((TypeDescription)var14.next()).getInternalName());
            }

            var11 = this.instrumentedType.getDeclaringType();
            if (var11 != null) {
               var21.visitInnerClass(this.instrumentedType.getInternalName(), var11.getInternalName(), this.instrumentedType.getSimpleName(), this.instrumentedType.getModifiers());
            } else if (this.instrumentedType.isLocalType()) {
               var21.visitInnerClass(this.instrumentedType.getInternalName(), TypeWriter.Default.NO_REFERENCE, this.instrumentedType.getSimpleName(), this.instrumentedType.getModifiers());
            } else if (this.instrumentedType.isAnonymousType()) {
               var21.visitInnerClass(this.instrumentedType.getInternalName(), TypeWriter.Default.NO_REFERENCE, TypeWriter.Default.NO_REFERENCE, this.instrumentedType.getModifiers());
            }

            String var16;
            TypeDescription var25;
            String var26;
            for(Iterator var24 = this.instrumentedType.getDeclaredTypes().iterator(); var24.hasNext(); var21.visitInnerClass(var26, var16, var15, var25.getModifiers())) {
               var25 = (TypeDescription)var24.next();
               var26 = var25.getInternalName();
               if (var25.isMemberType()) {
                  var16 = this.instrumentedType.getInternalName();
               } else {
                  var16 = TypeWriter.Default.NO_REFERENCE;
               }

               if (var25.isAnonymousType()) {
                  var15 = TypeWriter.Default.NO_REFERENCE;
               } else {
                  var15 = var25.getSimpleName();
               }
            }

            Iterator var18 = this.recordComponents.iterator();

            while(var18.hasNext()) {
               RecordComponentDescription var17 = (RecordComponentDescription)var18.next();
               this.recordComponentPool.target(var17).apply(var21, this.annotationValueFilterFactory);
            }

            var18 = this.fields.iterator();

            while(var18.hasNext()) {
               FieldDescription var19 = (FieldDescription)var18.next();
               this.fieldPool.target(var19).apply(var21, this.annotationValueFilterFactory);
            }

            var18 = this.instrumentedMethods.iterator();

            while(var18.hasNext()) {
               MethodDescription var20 = (MethodDescription)var18.next();
               this.methodPool.target(var20).apply(var21, var22, this.annotationValueFilterFactory);
            }

            var22.drain(new TypeInitializer.Drain.Default(this.instrumentedType, this.methodPool, this.annotationValueFilterFactory), var21, this.annotationValueFilterFactory);
            var21.visitEnd();
            return new UnresolvedType(this, var5.toByteArray(), var22.getAuxiliaryTypes());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.methodPool.equals(((ForCreation)var1).methodPool);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.methodPool.hashCode();
         }

         public ContextClassVisitor wrap(ClassVisitor var1, int var2, int var3) {
            Implementation.Context.Factory var8 = this.implementationContextFactory;
            TypeDescription var9 = this.instrumentedType;
            AuxiliaryType.NamingStrategy var5 = this.auxiliaryTypeNamingStrategy;
            TypeInitializer var6 = this.typeInitializer;
            ClassFileVersion var10 = this.classFileVersion;
            ClassFileVersion var7 = this.classFileVersion;
            Implementation.Context.FrameGeneration var4;
            if ((var2 & 2) == 0 && this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V6)) {
               if ((var3 & 8) == 0) {
                  var4 = Implementation.Context.FrameGeneration.GENERATE;
               } else {
                  var4 = Implementation.Context.FrameGeneration.EXPAND;
               }
            } else {
               var4 = Implementation.Context.FrameGeneration.DISABLED;
            }

            Implementation.Context.ExtractableView var11 = var8.make(var9, var5, var6, var10, var7, var4);
            return new ImplementationContextClassVisitor(this, new CreationClassVisitor(this, this.asmVisitorWrapper.wrap(this.instrumentedType, TypeWriter.Default.ValidatingClassVisitor.of(var1, this.typeValidation), var11, this.typePool, this.fields, this.methods, this.asmVisitorWrapper.mergeWriter(var2), this.asmVisitorWrapper.mergeReader(var3)), var11), var11);
         }

         protected class CreationClassVisitor extends MetadataAwareClassVisitor {
            private final Set<String> declaredTypes;
            private final Implementation.Context.ExtractableView implementationContext;
            final ForCreation this$0;
            private final Set<SignatureKey> visitedFields;
            private final Set<SignatureKey> visitedMethods;

            protected CreationClassVisitor(ForCreation var1, ClassVisitor var2, Implementation.Context.ExtractableView var3) {
               super(OpenedClassReader.ASM_API, var2);
               this.this$0 = var1;
               this.declaredTypes = new HashSet();
               this.visitedFields = new HashSet();
               this.visitedMethods = new HashSet();
               this.implementationContext = var3;
            }

            protected void onAfterAttributes() {
               this.this$0.typeAttributeAppender.apply(this.cv, this.this$0.instrumentedType, this.this$0.annotationValueFilterFactory.on(this.this$0.instrumentedType));
            }

            protected void onVisitEnd() {
               Iterator var3 = this.this$0.instrumentedType.getDeclaredTypes().iterator();

               while(var3.hasNext()) {
                  TypeDescription var4 = (TypeDescription)var3.next();
                  if (!this.declaredTypes.contains(var4.getInternalName())) {
                     ClassVisitor var5 = this.cv;
                     String var6 = var4.getInternalName();
                     String var1;
                     if (var4.isMemberType()) {
                        var1 = this.this$0.instrumentedType.getInternalName();
                     } else {
                        var1 = TypeWriter.Default.NO_REFERENCE;
                     }

                     String var2;
                     if (var4.isAnonymousType()) {
                        var2 = TypeWriter.Default.NO_REFERENCE;
                     } else {
                        var2 = var4.getSimpleName();
                     }

                     var5.visitInnerClass(var6, var1, var2, var4.getModifiers());
                  }
               }

               Iterator var9 = this.this$0.fields.iterator();

               while(var9.hasNext()) {
                  FieldDescription var7 = (FieldDescription)var9.next();
                  if (!this.visitedFields.contains(new SignatureKey(var7.getName(), var7.getDescriptor()))) {
                     this.this$0.fieldPool.target(var7).apply(this.cv, this.this$0.annotationValueFilterFactory);
                  }
               }

               var9 = this.this$0.instrumentedMethods.iterator();

               while(var9.hasNext()) {
                  MethodDescription var8 = (MethodDescription)var9.next();
                  if (!this.visitedMethods.contains(new SignatureKey(var8.getInternalName(), var8.getDescriptor()))) {
                     this.this$0.methodPool.target(var8).apply(this.cv, this.implementationContext, this.this$0.annotationValueFilterFactory);
                  }
               }

               this.implementationContext.drain(new TypeInitializer.Drain.Default(this.this$0.instrumentedType, this.this$0.methodPool, this.this$0.annotationValueFilterFactory), this.cv, this.this$0.annotationValueFilterFactory);
               super.onVisitEnd();
            }

            protected FieldVisitor onVisitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
               this.visitedFields.add(new SignatureKey(var2, var3));
               return super.onVisitField(var1, var2, var3, var4, var5);
            }

            protected void onVisitInnerClass(String var1, @MaybeNull String var2, @MaybeNull String var3, int var4) {
               this.declaredTypes.add(var1);
               super.onVisitInnerClass(var1, var2, var3, var4);
            }

            protected MethodVisitor onVisitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
               this.visitedMethods.add(new SignatureKey(var2, var3));
               return super.onVisitMethod(var1, var2, var3, var4, var5);
            }
         }

         protected class ImplementationContextClassVisitor extends ContextClassVisitor {
            private final Implementation.Context.ExtractableView implementationContext;
            final ForCreation this$0;

            protected ImplementationContextClassVisitor(ForCreation var1, ClassVisitor var2, Implementation.Context.ExtractableView var3) {
               super(var2);
               this.this$0 = var1;
               this.implementationContext = var3;
            }

            public List<DynamicType> getAuxiliaryTypes() {
               return CompoundList.of(this.this$0.auxiliaryTypes, this.implementationContext.getAuxiliaryTypes());
            }

            public LoadedTypeInitializer getLoadedTypeInitializer() {
               return this.this$0.loadedTypeInitializer;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class ForInlining<U> extends Default<U> {
         @AlwaysNull
         private static final AnnotationVisitor IGNORE_ANNOTATION;
         @AlwaysNull
         private static final FieldVisitor IGNORE_FIELD;
         @AlwaysNull
         private static final MethodVisitor IGNORE_METHOD;
         @AlwaysNull
         private static final RecordComponentVisitor IGNORE_RECORD_COMPONENT;
         protected final ClassFileLocator classFileLocator;
         protected final TypeDescription originalType;

         protected ForInlining(TypeDescription var1, ClassFileVersion var2, FieldPool var3, RecordComponentPool var4, List<? extends DynamicType> var5, FieldList<FieldDescription.InDefinedShape> var6, MethodList<?> var7, MethodList<?> var8, RecordComponentList<RecordComponentDescription.InDefinedShape> var9, LoadedTypeInitializer var10, TypeInitializer var11, TypeAttributeAppender var12, AsmVisitorWrapper var13, AnnotationValueFilter.Factory var14, AnnotationRetention var15, AuxiliaryType.NamingStrategy var16, Implementation.Context.Factory var17, TypeValidation var18, ClassWriterStrategy var19, TypePool var20, TypeDescription var21, ClassFileLocator var22) {
            super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20);
            this.originalType = var21;
            this.classFileLocator = var22;
         }

         protected Default<U>.UnresolvedType create(TypeInitializer var1, ClassDumpAction.Dispatcher var2) {
            try {
               int var3 = this.asmVisitorWrapper.mergeWriter(0);
               int var4 = this.asmVisitorWrapper.mergeReader(0);
               byte[] var5 = this.classFileLocator.locate(this.originalType.getName()).resolve();
               var2.dump(this.instrumentedType, true, var5);
               ClassReader var9 = OpenedClassReader.of(var5);
               ClassWriter var10 = this.classWriterStrategy.resolve(var3, this.typePool, var9);
               ContextRegistry var6 = new ContextRegistry();
               var9.accept(this.writeTo(TypeWriter.Default.ValidatingClassVisitor.of(var10, this.typeValidation), var1, var6, var3, var4), var4);
               UnresolvedType var8 = new UnresolvedType(this, var10.toByteArray(), var6.getAuxiliaryTypes());
               return var8;
            } catch (IOException var7) {
               throw new RuntimeException("The class file could not be written", var7);
            }
         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.originalType;
               ForInlining var3 = (ForInlining)var1;
               if (!var2.equals(var3.originalType)) {
                  return false;
               } else {
                  return this.classFileLocator.equals(var3.classFileLocator);
               }
            }
         }

         public int hashCode() {
            return (super.hashCode() * 31 + this.originalType.hashCode()) * 31 + this.classFileLocator.hashCode();
         }

         public ContextClassVisitor wrap(ClassVisitor var1, int var2, int var3) {
            ContextRegistry var4 = new ContextRegistry();
            return new RegistryContextClassVisitor(this, this.writeTo(TypeWriter.Default.ValidatingClassVisitor.of(var1, this.typeValidation), this.typeInitializer, var4, this.asmVisitorWrapper.mergeWriter(var2), this.asmVisitorWrapper.mergeReader(var3)), var4);
         }

         protected abstract ClassVisitor writeTo(ClassVisitor var1, TypeInitializer var2, ContextRegistry var3, int var4, int var5);

         protected static class ContextRegistry {
            @UnknownNull
            private Implementation.Context.ExtractableView implementationContext;

            public List<DynamicType> getAuxiliaryTypes() {
               return this.implementationContext.getAuxiliaryTypes();
            }

            public void setImplementationContext(Implementation.Context.ExtractableView var1) {
               this.implementationContext = var1;
            }
         }

         protected class RegistryContextClassVisitor extends ContextClassVisitor {
            private final ContextRegistry contextRegistry;
            final ForInlining this$0;

            protected RegistryContextClassVisitor(ForInlining var1, ClassVisitor var2, ContextRegistry var3) {
               super(var2);
               this.this$0 = var1;
               this.contextRegistry = var3;
            }

            public List<DynamicType> getAuxiliaryTypes() {
               return CompoundList.of(this.this$0.auxiliaryTypes, this.contextRegistry.getAuxiliaryTypes());
            }

            public LoadedTypeInitializer getLoadedTypeInitializer() {
               return this.this$0.loadedTypeInitializer;
            }
         }

         protected static class WithDecorationOnly<V> extends ForInlining<V> {
            protected WithDecorationOnly(TypeDescription var1, ClassFileVersion var2, List<? extends DynamicType> var3, MethodList<?> var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, AnnotationValueFilter.Factory var7, AnnotationRetention var8, AuxiliaryType.NamingStrategy var9, Implementation.Context.Factory var10, TypeValidation var11, ClassWriterStrategy var12, TypePool var13, ClassFileLocator var14) {
               super(var1, var2, TypeWriter.FieldPool.Disabled.INSTANCE, TypeWriter.RecordComponentPool.Disabled.INSTANCE, var3, new LazyFieldList(var1), var4, new MethodList.Empty(), new RecordComponentList.Empty(), LoadedTypeInitializer.NoOp.INSTANCE, TypeInitializer.None.INSTANCE, var5, var6, var7, var8, var9, var10, var11, var12, var13, var1, var14);
            }

            protected ClassVisitor writeTo(ClassVisitor var1, TypeInitializer var2, ContextRegistry var3, int var4, int var5) {
               if (!var2.isDefined()) {
                  return new DecorationClassVisitor(this, var1, var3, var4, var5);
               } else {
                  throw new UnsupportedOperationException("Cannot apply a type initializer for a decoration");
               }
            }

            protected class DecorationClassVisitor extends MetadataAwareClassVisitor implements TypeInitializer.Drain {
               private final ContextRegistry contextRegistry;
               @UnknownNull
               private Implementation.Context.ExtractableView implementationContext;
               private final int readerFlags;
               final WithDecorationOnly this$0;
               private final int writerFlags;

               protected DecorationClassVisitor(WithDecorationOnly var1, ClassVisitor var2, ContextRegistry var3, int var4, int var5) {
                  super(OpenedClassReader.ASM_API, var2);
                  this.this$0 = var1;
                  this.contextRegistry = var3;
                  this.writerFlags = var4;
                  this.readerFlags = var5;
               }

               public void apply(ClassVisitor var1, TypeInitializer var2, Implementation.Context var3) {
               }

               protected void onAfterAttributes() {
                  this.this$0.typeAttributeAppender.apply(this.cv, this.this$0.instrumentedType, this.this$0.annotationValueFilterFactory.on(this.this$0.instrumentedType));
               }

               @MaybeNull
               protected AnnotationVisitor onVisitAnnotation(String var1, boolean var2) {
                  AnnotationVisitor var3;
                  if (this.this$0.annotationRetention.isEnabled()) {
                     var3 = this.cv.visitAnnotation(var1, var2);
                  } else {
                     var3 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                  }

                  return var3;
               }

               protected void onVisitEnd() {
                  this.implementationContext.drain(this, this.cv, this.this$0.annotationValueFilterFactory);
                  this.cv.visitEnd();
               }

               @MaybeNull
               protected AnnotationVisitor onVisitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
                  AnnotationVisitor var5;
                  if (this.this$0.annotationRetention.isEnabled()) {
                     var5 = this.cv.visitTypeAnnotation(var1, var2, var3, var4);
                  } else {
                     var5 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                  }

                  return var5;
               }

               public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
                  ClassFileVersion var11 = ClassFileVersion.ofMinorMajor(var1);
                  Implementation.Context.Factory var8 = this.this$0.implementationContextFactory;
                  TypeDescription var13 = this.this$0.instrumentedType;
                  AuxiliaryType.NamingStrategy var12 = this.this$0.auxiliaryTypeNamingStrategy;
                  TypeInitializer var9 = this.this$0.typeInitializer;
                  ClassFileVersion var10 = this.this$0.classFileVersion;
                  Implementation.Context.FrameGeneration var7;
                  if ((this.writerFlags & 2) == 0 && var11.isAtLeast(ClassFileVersion.JAVA_V6)) {
                     if ((this.readerFlags & 8) == 0) {
                        var7 = Implementation.Context.FrameGeneration.GENERATE;
                     } else {
                        var7 = Implementation.Context.FrameGeneration.EXPAND;
                     }
                  } else {
                     var7 = Implementation.Context.FrameGeneration.DISABLED;
                  }

                  Implementation.Context.ExtractableView var14 = var8.make(var13, var12, var9, var11, var10, var7);
                  this.implementationContext = var14;
                  this.contextRegistry.setImplementationContext(var14);
                  this.cv = this.this$0.asmVisitorWrapper.wrap(this.this$0.instrumentedType, this.cv, this.implementationContext, this.this$0.typePool, this.this$0.fields, this.this$0.methods, this.writerFlags, this.readerFlags);
                  this.cv.visit(var1, var2, var3, var4, var5, var6);
               }
            }

            protected static class LazyFieldList extends FieldList.AbstractBase<FieldDescription.InDefinedShape> {
               private final TypeDescription instrumentedType;

               protected LazyFieldList(TypeDescription var1) {
                  this.instrumentedType = var1;
               }

               public FieldDescription.InDefinedShape get(int var1) {
                  return (FieldDescription.InDefinedShape)this.instrumentedType.getDeclaredFields().get(var1);
               }

               public int size() {
                  return this.instrumentedType.getDeclaredFields().size();
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class WithFullProcessing<V> extends ForInlining<V> {
            private static final Object[] EMPTY = new Object[0];
            private final Implementation.Target.Factory implementationTargetFactory;
            private final MethodRebaseResolver methodRebaseResolver;
            private final MethodRegistry.Prepared methodRegistry;

            protected WithFullProcessing(TypeDescription var1, ClassFileVersion var2, FieldPool var3, RecordComponentPool var4, List<? extends DynamicType> var5, FieldList<FieldDescription.InDefinedShape> var6, MethodList<?> var7, MethodList<?> var8, RecordComponentList<RecordComponentDescription.InDefinedShape> var9, LoadedTypeInitializer var10, TypeInitializer var11, TypeAttributeAppender var12, AsmVisitorWrapper var13, AnnotationValueFilter.Factory var14, AnnotationRetention var15, AuxiliaryType.NamingStrategy var16, Implementation.Context.Factory var17, TypeValidation var18, ClassWriterStrategy var19, TypePool var20, TypeDescription var21, ClassFileLocator var22, MethodRegistry.Prepared var23, Implementation.Target.Factory var24, MethodRebaseResolver var25) {
               super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22);
               this.methodRegistry = var23;
               this.implementationTargetFactory = var24;
               this.methodRebaseResolver = var25;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodRegistry.Prepared var2 = this.methodRegistry;
                  WithFullProcessing var3 = (WithFullProcessing)var1;
                  if (!var2.equals(var3.methodRegistry)) {
                     return false;
                  } else if (!this.implementationTargetFactory.equals(var3.implementationTargetFactory)) {
                     return false;
                  } else {
                     return this.methodRebaseResolver.equals(var3.methodRebaseResolver);
                  }
               }
            }

            public int hashCode() {
               return ((super.hashCode() * 31 + this.methodRegistry.hashCode()) * 31 + this.implementationTargetFactory.hashCode()) * 31 + this.methodRebaseResolver.hashCode();
            }

            protected ClassVisitor writeTo(ClassVisitor var1, TypeInitializer var2, ContextRegistry var3, int var4, int var5) {
               Object var6 = new RedefinitionClassVisitor(this, var1, var2, var3, var4, var5);
               if (!this.originalType.getName().equals(this.instrumentedType.getName())) {
                  var6 = new OpenedClassRemapper((ClassVisitor)var6, new SimpleRemapper(this.originalType.getInternalName(), this.instrumentedType.getInternalName()));
               }

               return (ClassVisitor)var6;
            }

            protected interface InitializationHandler {
               void complete(ClassVisitor var1, Implementation.Context.ExtractableView var2);

               public abstract static class Appending extends MethodVisitor implements InitializationHandler, TypeInitializer.Drain {
                  protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
                  protected final FrameWriter frameWriter;
                  protected final TypeDescription instrumentedType;
                  protected int localVariableLength;
                  protected final MethodPool.Record record;
                  protected int stackSize;

                  protected Appending(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                     super(OpenedClassReader.ASM_API, var1);
                     this.instrumentedType = var2;
                     this.record = var3;
                     this.annotationValueFilterFactory = var4;
                     if (!var5) {
                        this.frameWriter = TypeWriter.Default.ForInlining.WithFullProcessing.InitializationHandler.Appending.FrameWriter.NoOp.INSTANCE;
                     } else if (var6) {
                        this.frameWriter = TypeWriter.Default.ForInlining.WithFullProcessing.InitializationHandler.Appending.FrameWriter.Expanding.INSTANCE;
                     } else {
                        this.frameWriter = new FrameWriter.Active();
                     }

                  }

                  protected static InitializationHandler of(boolean var0, MethodVisitor var1, TypeDescription var2, MethodPool var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                     Object var7;
                     if (var0) {
                        var7 = withDrain(var1, var2, var3, var4, var5, var6);
                     } else {
                        var7 = withoutDrain(var1, var2, var3, var4, var5, var6);
                     }

                     return (InitializationHandler)var7;
                  }

                  private static WithDrain withDrain(MethodVisitor var0, TypeDescription var1, MethodPool var2, AnnotationValueFilter.Factory var3, boolean var4, boolean var5) {
                     MethodPool.Record var7 = var2.target(new MethodDescription.Latent.TypeInitializer(var1));
                     Object var6;
                     if (var7.getSort().isImplemented()) {
                        var6 = new WithDrain.WithActiveRecord(var0, var1, var7, var3, var4, var5);
                     } else {
                        var6 = new WithDrain.WithoutActiveRecord(var0, var1, var7, var3, var4, var5);
                     }

                     return (WithDrain)var6;
                  }

                  private static WithoutDrain withoutDrain(MethodVisitor var0, TypeDescription var1, MethodPool var2, AnnotationValueFilter.Factory var3, boolean var4, boolean var5) {
                     MethodPool.Record var7 = var2.target(new MethodDescription.Latent.TypeInitializer(var1));
                     Object var6;
                     if (var7.getSort().isImplemented()) {
                        var6 = new WithoutDrain.WithActiveRecord(var0, var1, var7, var3, var4, var5);
                     } else {
                        var6 = new WithoutDrain.WithoutActiveRecord(var0, var1, var7, var3);
                     }

                     return (WithoutDrain)var6;
                  }

                  public void apply(ClassVisitor var1, TypeInitializer var2, Implementation.Context var3) {
                     ByteCodeAppender.Size var4 = var2.apply(this.mv, var3, new MethodDescription.Latent.TypeInitializer(this.instrumentedType));
                     this.stackSize = Math.max(this.stackSize, var4.getOperandStackSize());
                     this.localVariableLength = Math.max(this.localVariableLength, var4.getLocalVariableSize());
                     this.onComplete(var3);
                  }

                  public void complete(ClassVisitor var1, Implementation.Context.ExtractableView var2) {
                     var2.drain(this, var1, this.annotationValueFilterFactory);
                     this.mv.visitMaxs(this.stackSize, this.localVariableLength);
                     this.mv.visitEnd();
                  }

                  protected abstract void onComplete(Implementation.Context var1);

                  protected abstract void onStart();

                  public void visitCode() {
                     this.record.applyAttributes(this.mv, this.annotationValueFilterFactory);
                     super.visitCode();
                     this.onStart();
                  }

                  public abstract void visitEnd();

                  public void visitFrame(int var1, int var2, @MaybeNull Object[] var3, int var4, @MaybeNull Object[] var5) {
                     super.visitFrame(var1, var2, var3, var4, var5);
                     this.frameWriter.onFrame(var1, var2);
                  }

                  public void visitMaxs(int var1, int var2) {
                     this.stackSize = var1;
                     this.localVariableLength = var2;
                  }

                  protected interface FrameWriter {
                     Object[] EMPTY = new Object[0];

                     void emitFrame(MethodVisitor var1);

                     void onFrame(int var1, int var2);

                     public static class Active implements FrameWriter {
                        private int currentLocalVariableLength;

                        public void emitFrame(MethodVisitor var1) {
                           int var2 = this.currentLocalVariableLength;
                           if (var2 == 0) {
                              var1.visitFrame(3, EMPTY.length, EMPTY, EMPTY.length, EMPTY);
                           } else if (var2 > 3) {
                              var1.visitFrame(0, EMPTY.length, EMPTY, EMPTY.length, EMPTY);
                           } else {
                              var1.visitFrame(2, var2, EMPTY, EMPTY.length, EMPTY);
                           }

                           var1.visitInsn(0);
                           this.currentLocalVariableLength = 0;
                        }

                        public void onFrame(int var1, int var2) {
                           if (var1 != -1 && var1 != 0) {
                              if (var1 != 1) {
                                 if (var1 != 2) {
                                    if (var1 != 3 && var1 != 4) {
                                       StringBuilder var3 = new StringBuilder();
                                       var3.append("Unexpected frame type: ");
                                       var3.append(var1);
                                       throw new IllegalStateException(var3.toString());
                                    }
                                 } else {
                                    this.currentLocalVariableLength -= var2;
                                 }
                              } else {
                                 this.currentLocalVariableLength += var2;
                              }
                           } else {
                              this.currentLocalVariableLength = var2;
                           }

                        }
                     }

                     public static enum Expanding implements FrameWriter {
                        private static final Expanding[] $VALUES;
                        INSTANCE;

                        static {
                           Expanding var0 = new Expanding("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Expanding[]{var0};
                        }

                        public void emitFrame(MethodVisitor var1) {
                           var1.visitFrame(-1, EMPTY.length, EMPTY, EMPTY.length, EMPTY);
                           var1.visitInsn(0);
                        }

                        public void onFrame(int var1, int var2) {
                        }
                     }

                     public static enum NoOp implements FrameWriter {
                        private static final NoOp[] $VALUES;
                        INSTANCE;

                        static {
                           NoOp var0 = new NoOp("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new NoOp[]{var0};
                        }

                        public void emitFrame(MethodVisitor var1) {
                        }

                        public void onFrame(int var1, int var2) {
                        }
                     }
                  }

                  protected abstract static class WithDrain extends Appending {
                     protected final Label appended = new Label();
                     protected final Label original = new Label();

                     protected WithDrain(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                        super(var1, var2, var3, var4, var5, var6);
                     }

                     protected abstract void onAfterComplete(Implementation.Context var1);

                     protected void onComplete(Implementation.Context var1) {
                        this.mv.visitJumpInsn(167, this.original);
                        this.onAfterComplete(var1);
                     }

                     protected void onStart() {
                        this.mv.visitJumpInsn(167, this.appended);
                        this.mv.visitLabel(this.original);
                        this.frameWriter.emitFrame(this.mv);
                     }

                     public void visitEnd() {
                        this.mv.visitLabel(this.appended);
                        this.frameWriter.emitFrame(this.mv);
                     }

                     protected static class WithActiveRecord extends WithDrain {
                        private final Label label = new Label();

                        protected WithActiveRecord(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                           super(var1, var2, var3, var4, var5, var6);
                        }

                        protected void onAfterComplete(Implementation.Context var1) {
                           this.mv.visitLabel(this.label);
                           this.frameWriter.emitFrame(this.mv);
                           ByteCodeAppender.Size var2 = this.record.applyCode(this.mv, var1);
                           this.stackSize = Math.max(this.stackSize, var2.getOperandStackSize());
                           this.localVariableLength = Math.max(this.localVariableLength, var2.getLocalVariableSize());
                        }

                        public void visitInsn(int var1) {
                           if (var1 == 177) {
                              this.mv.visitJumpInsn(167, this.label);
                           } else {
                              super.visitInsn(var1);
                           }

                        }
                     }

                     protected static class WithoutActiveRecord extends WithDrain {
                        protected WithoutActiveRecord(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                           super(var1, var2, var3, var4, var5, var6);
                        }

                        protected void onAfterComplete(Implementation.Context var1) {
                        }
                     }
                  }

                  protected abstract static class WithoutDrain extends Appending {
                     protected WithoutDrain(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                        super(var1, var2, var3, var4, var5, var6);
                     }

                     protected void onStart() {
                     }

                     public void visitEnd() {
                     }

                     protected static class WithActiveRecord extends WithoutDrain {
                        private final Label label = new Label();

                        protected WithActiveRecord(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4, boolean var5, boolean var6) {
                           super(var1, var2, var3, var4, var5, var6);
                        }

                        protected void onComplete(Implementation.Context var1) {
                           this.mv.visitLabel(this.label);
                           this.frameWriter.emitFrame(this.mv);
                           ByteCodeAppender.Size var2 = this.record.applyCode(this.mv, var1);
                           this.stackSize = Math.max(this.stackSize, var2.getOperandStackSize());
                           this.localVariableLength = Math.max(this.localVariableLength, var2.getLocalVariableSize());
                        }

                        public void visitInsn(int var1) {
                           if (var1 == 177) {
                              this.mv.visitJumpInsn(167, this.label);
                           } else {
                              super.visitInsn(var1);
                           }

                        }
                     }

                     protected static class WithoutActiveRecord extends WithoutDrain {
                        protected WithoutActiveRecord(MethodVisitor var1, TypeDescription var2, MethodPool.Record var3, AnnotationValueFilter.Factory var4) {
                           super(var1, var2, var3, var4, false, false);
                        }

                        protected void onComplete(Implementation.Context var1) {
                        }
                     }
                  }
               }

               public static class Creating extends TypeInitializer.Drain.Default implements InitializationHandler {
                  protected Creating(TypeDescription var1, MethodPool var2, AnnotationValueFilter.Factory var3) {
                     super(var1, var2, var3);
                  }

                  public void complete(ClassVisitor var1, Implementation.Context.ExtractableView var2) {
                     var2.drain(this, var1, this.annotationValueFilterFactory);
                  }
               }
            }

            protected static class OpenedClassRemapper extends ClassRemapper {
               protected OpenedClassRemapper(ClassVisitor var1, Remapper var2) {
                  super(OpenedClassReader.ASM_API, var1, var2);
               }
            }

            protected class RedefinitionClassVisitor extends MetadataAwareClassVisitor {
               private final ContextRegistry contextRegistry;
               private final LinkedHashMap<SignatureKey, FieldDescription> declarableFields;
               private final LinkedHashMap<SignatureKey, MethodDescription> declarableMethods;
               private final LinkedHashMap<String, RecordComponentDescription> declarableRecordComponents;
               private final LinkedHashMap<String, TypeDescription> declaredTypes;
               @UnknownNull
               private Implementation.Context.ExtractableView implementationContext;
               @UnknownNull
               private InitializationHandler initializationHandler;
               @UnknownNull
               private MethodPool methodPool;
               private final Set<String> nestMembers;
               @MaybeNull
               private final Set<String> permittedSubclasses;
               private final int readerFlags;
               private boolean retainDeprecationModifiers;
               final WithFullProcessing this$0;
               private final TypeInitializer typeInitializer;
               private final int writerFlags;

               protected RedefinitionClassVisitor(WithFullProcessing var1, ClassVisitor var2, TypeInitializer var3, ContextRegistry var4, int var5, int var6) {
                  super(OpenedClassReader.ASM_API, var2);
                  this.this$0 = var1;
                  this.typeInitializer = var3;
                  this.contextRegistry = var4;
                  this.writerFlags = var5;
                  this.readerFlags = var6;
                  this.declarableFields = new LinkedHashMap((int)Math.ceil((double)var1.fields.size() / 0.75));
                  Iterator var11 = var1.fields.iterator();

                  while(var11.hasNext()) {
                     FieldDescription var8 = (FieldDescription)var11.next();
                     this.declarableFields.put(new SignatureKey(var8.getInternalName(), var8.getDescriptor()), var8);
                  }

                  this.declarableMethods = new LinkedHashMap((int)Math.ceil((double)var1.instrumentedMethods.size() / 0.75));
                  var11 = var1.instrumentedMethods.iterator();

                  while(var11.hasNext()) {
                     MethodDescription var9 = (MethodDescription)var11.next();
                     this.declarableMethods.put(new SignatureKey(var9.getInternalName(), var9.getDescriptor()), var9);
                  }

                  this.declarableRecordComponents = new LinkedHashMap((int)Math.ceil((double)var1.recordComponents.size() / 0.75));
                  var11 = var1.recordComponents.iterator();

                  while(var11.hasNext()) {
                     RecordComponentDescription var10 = (RecordComponentDescription)var11.next();
                     this.declarableRecordComponents.put(var10.getActualName(), var10);
                  }

                  Iterator var12;
                  TypeDescription var13;
                  if (var1.instrumentedType.isNestHost()) {
                     this.nestMembers = new LinkedHashSet((int)Math.ceil((double)var1.instrumentedType.getNestMembers().size() / 0.75));
                     var12 = ((TypeList)var1.instrumentedType.getNestMembers().filter(ElementMatchers.not(ElementMatchers.is((Object)var1.instrumentedType)))).iterator();

                     while(var12.hasNext()) {
                        var13 = (TypeDescription)var12.next();
                        this.nestMembers.add(var13.getInternalName());
                     }
                  } else {
                     this.nestMembers = Collections.emptySet();
                  }

                  this.declaredTypes = new LinkedHashMap((int)Math.ceil((double)var1.instrumentedType.getDeclaredTypes().size() / 0.75));
                  var12 = var1.instrumentedType.getDeclaredTypes().iterator();

                  while(var12.hasNext()) {
                     var13 = (TypeDescription)var12.next();
                     this.declaredTypes.put(var13.getInternalName(), var13);
                  }

                  if (var1.instrumentedType.isSealed()) {
                     this.permittedSubclasses = new LinkedHashSet((int)Math.ceil((double)var1.instrumentedType.getPermittedSubtypes().size() / 0.75));
                     var12 = var1.instrumentedType.getPermittedSubtypes().iterator();

                     while(var12.hasNext()) {
                        TypeDescription var7 = (TypeDescription)var12.next();
                        this.permittedSubclasses.add(var7.getInternalName());
                     }
                  } else {
                     this.permittedSubclasses = null;
                  }

               }

               private int resolveDeprecationModifiers(int var1) {
                  boolean var3 = this.retainDeprecationModifiers;
                  int var2 = 131072;
                  if (var3 && (var1 & 131072) != 0) {
                     var1 = var2;
                  } else {
                     var1 = 0;
                  }

                  return var1;
               }

               protected void onAfterAttributes() {
                  this.this$0.typeAttributeAppender.apply(this.cv, this.this$0.instrumentedType, this.this$0.annotationValueFilterFactory.on(this.this$0.instrumentedType));
               }

               protected void onNestHost() {
                  if (!this.this$0.instrumentedType.isNestHost()) {
                     this.cv.visitNestHost(this.this$0.instrumentedType.getNestHost().getInternalName());
                  }

               }

               protected void onOuterType() {
                  MethodDescription.InDefinedShape var1 = this.this$0.instrumentedType.getEnclosingMethod();
                  if (var1 != null) {
                     this.cv.visitOuterClass(var1.getDeclaringType().getInternalName(), var1.getInternalName(), var1.getDescriptor());
                  } else if (this.this$0.instrumentedType.isLocalType() || this.this$0.instrumentedType.isAnonymousType()) {
                     this.cv.visitOuterClass(this.this$0.instrumentedType.getEnclosingType().getInternalName(), TypeWriter.Default.NO_REFERENCE, TypeWriter.Default.NO_REFERENCE);
                  }

               }

               @MaybeNull
               protected AnnotationVisitor onVisitAnnotation(String var1, boolean var2) {
                  AnnotationVisitor var3;
                  if (this.this$0.annotationRetention.isEnabled()) {
                     var3 = this.cv.visitAnnotation(var1, var2);
                  } else {
                     var3 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                  }

                  return var3;
               }

               protected void onVisitEnd() {
                  Iterator var2 = this.nestMembers.iterator();

                  String var1;
                  while(var2.hasNext()) {
                     var1 = (String)var2.next();
                     this.cv.visitNestMember(var1);
                  }

                  Set var7 = this.permittedSubclasses;
                  if (var7 != null) {
                     var2 = var7.iterator();

                     while(var2.hasNext()) {
                        var1 = (String)var2.next();
                        this.cv.visitPermittedSubclass(var1);
                     }
                  }

                  TypeDescription var8 = this.this$0.instrumentedType.getDeclaringType();
                  if (var8 != null) {
                     this.cv.visitInnerClass(this.this$0.instrumentedType.getInternalName(), var8.getInternalName(), this.this$0.instrumentedType.getSimpleName(), this.this$0.instrumentedType.getModifiers());
                  } else if (this.this$0.instrumentedType.isLocalType()) {
                     this.cv.visitInnerClass(this.this$0.instrumentedType.getInternalName(), TypeWriter.Default.NO_REFERENCE, this.this$0.instrumentedType.getSimpleName(), this.this$0.instrumentedType.getModifiers());
                  } else if (this.this$0.instrumentedType.isAnonymousType()) {
                     this.cv.visitInnerClass(this.this$0.instrumentedType.getInternalName(), TypeWriter.Default.NO_REFERENCE, TypeWriter.Default.NO_REFERENCE, this.this$0.instrumentedType.getModifiers());
                  }

                  TypeDescription var3;
                  String var4;
                  ClassVisitor var6;
                  String var9;
                  for(Iterator var5 = this.declaredTypes.values().iterator(); var5.hasNext(); var6.visitInnerClass(var4, var1, var9, var3.getModifiers())) {
                     var3 = (TypeDescription)var5.next();
                     var6 = this.cv;
                     var4 = var3.getInternalName();
                     if (var3.isMemberType()) {
                        var1 = this.this$0.instrumentedType.getInternalName();
                     } else {
                        var1 = TypeWriter.Default.NO_REFERENCE;
                     }

                     if (var3.isAnonymousType()) {
                        var9 = TypeWriter.Default.NO_REFERENCE;
                     } else {
                        var9 = var3.getSimpleName();
                     }
                  }

                  Iterator var10 = this.declarableRecordComponents.values().iterator();

                  while(var10.hasNext()) {
                     RecordComponentDescription var11 = (RecordComponentDescription)var10.next();
                     this.this$0.recordComponentPool.target(var11).apply(this.cv, this.this$0.annotationValueFilterFactory);
                  }

                  var10 = this.declarableFields.values().iterator();

                  while(var10.hasNext()) {
                     FieldDescription var12 = (FieldDescription)var10.next();
                     this.this$0.fieldPool.target(var12).apply(this.cv, this.this$0.annotationValueFilterFactory);
                  }

                  var10 = this.declarableMethods.values().iterator();

                  while(var10.hasNext()) {
                     MethodDescription var13 = (MethodDescription)var10.next();
                     this.methodPool.target(var13).apply(this.cv, this.implementationContext, this.this$0.annotationValueFilterFactory);
                  }

                  this.initializationHandler.complete(this.cv, this.implementationContext);
                  this.cv.visitEnd();
               }

               @MaybeNull
               protected FieldVisitor onVisitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
                  FieldDescription var6 = (FieldDescription)this.declarableFields.remove(new SignatureKey(var2, var3));
                  if (var6 != null) {
                     FieldPool.Record var7 = this.this$0.fieldPool.target(var6);
                     if (!var7.isImplicit()) {
                        return this.redefine(var7, var5, var1, var4);
                     }
                  }

                  return this.cv.visitField(var1, var2, var3, var4, var5);
               }

               protected void onVisitInnerClass(String var1, @MaybeNull String var2, @MaybeNull String var3, int var4) {
                  if (!var1.equals(this.this$0.instrumentedType.getInternalName())) {
                     TypeDescription var5 = (TypeDescription)this.declaredTypes.remove(var1);
                     if (var5 == null) {
                        this.cv.visitInnerClass(var1, var2, var3, var4);
                     } else {
                        ClassVisitor var6 = this.cv;
                        if (var5.isMemberType() || var2 != null && var3 == null && var5.isAnonymousType()) {
                           var2 = this.this$0.instrumentedType.getInternalName();
                        } else {
                           var2 = TypeWriter.Default.NO_REFERENCE;
                        }

                        if (var5.isAnonymousType()) {
                           var3 = TypeWriter.Default.NO_REFERENCE;
                        } else {
                           var3 = var5.getSimpleName();
                        }

                        var6.visitInnerClass(var1, var2, var3, var5.getModifiers());
                     }
                  }

               }

               @MaybeNull
               protected MethodVisitor onVisitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
                  boolean var7 = var2.equals("<clinit>");
                  boolean var6 = true;
                  MethodVisitor var10;
                  if (!var7) {
                     MethodDescription var9 = (MethodDescription)this.declarableMethods.remove(new SignatureKey(var2, var3));
                     if (var9 == null) {
                        var10 = this.cv.visitMethod(var1, var2, var3, var4, var5);
                     } else {
                        if ((var1 & 1024) == 0) {
                           var6 = false;
                        }

                        var10 = this.redefine(var9, var6, var1, var4);
                     }

                     return var10;
                  } else {
                     MethodVisitor var13 = this.cv.visitMethod(var1, var2, var3, var4, var5);
                     if (var13 == null) {
                        var10 = TypeWriter.Default.ForInlining.IGNORE_METHOD;
                     } else {
                        boolean var8 = this.implementationContext.isEnabled();
                        TypeDescription var14 = this.this$0.instrumentedType;
                        MethodPool var11 = this.methodPool;
                        AnnotationValueFilter.Factory var15 = this.this$0.annotationValueFilterFactory;
                        if ((this.writerFlags & 2) == 0 && this.implementationContext.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V6)) {
                           var6 = true;
                        } else {
                           var6 = false;
                        }

                        if ((this.readerFlags & 8) != 0) {
                           var7 = true;
                        } else {
                           var7 = false;
                        }

                        InitializationHandler var12 = TypeWriter.Default.ForInlining.WithFullProcessing.InitializationHandler.Appending.of(var8, var13, var14, var11, var15, var6, var7);
                        this.initializationHandler = var12;
                        var10 = (MethodVisitor)var12;
                        var13 = (MethodVisitor)var10;
                     }

                     return var10;
                  }
               }

               protected void onVisitNestHost(String var1) {
                  this.onNestHost();
               }

               protected void onVisitNestMember(String var1) {
                  if (this.this$0.instrumentedType.isNestHost() && this.nestMembers.remove(var1)) {
                     this.cv.visitNestMember(var1);
                  }

               }

               protected void onVisitOuterClass(String var1, @MaybeNull String var2, @MaybeNull String var3) {
                  boolean var6 = false;

                  try {
                     var6 = true;
                     this.onOuterType();
                     var6 = false;
                  } finally {
                     if (var6) {
                        this.cv.visitOuterClass(var1, var2, var3);
                        return;
                     }
                  }

               }

               protected void onVisitPermittedSubclass(String var1) {
                  Set var2 = this.permittedSubclasses;
                  if (var2 != null && var2.remove(var1)) {
                     this.cv.visitPermittedSubclass(var1);
                  }

               }

               @MaybeNull
               protected RecordComponentVisitor onVisitRecordComponent(String var1, String var2, @MaybeNull String var3) {
                  RecordComponentDescription var4 = (RecordComponentDescription)this.declarableRecordComponents.remove(var1);
                  if (var4 != null) {
                     RecordComponentPool.Record var5 = this.this$0.recordComponentPool.target(var4);
                     if (!var5.isImplicit()) {
                        return this.redefine(var5, var3);
                     }
                  }

                  return this.cv.visitRecordComponent(var1, var2, var3);
               }

               @MaybeNull
               protected AnnotationVisitor onVisitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
                  AnnotationVisitor var5;
                  if (this.this$0.annotationRetention.isEnabled()) {
                     var5 = this.cv.visitTypeAnnotation(var1, var2, var3, var4);
                  } else {
                     var5 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                  }

                  return var5;
               }

               @MaybeNull
               protected FieldVisitor redefine(FieldPool.Record var1, @MaybeNull Object var2, int var3, @MaybeNull String var4) {
                  FieldDescription var9 = var1.getField();
                  ClassVisitor var8 = this.cv;
                  int var5 = var9.getActualModifiers();
                  var3 = this.resolveDeprecationModifiers(var3);
                  String var7 = var9.getInternalName();
                  String var6 = var9.getDescriptor();
                  if (!TypeDescription.AbstractBase.RAW_TYPES) {
                     var4 = var9.getGenericSignature();
                  }

                  FieldVisitor var11 = var8.visitField(var5 | var3, var7, var6, var4, var1.resolveDefault(var2));
                  Object var10;
                  if (var11 == null) {
                     var10 = TypeWriter.Default.ForInlining.IGNORE_FIELD;
                  } else {
                     var10 = new AttributeObtainingFieldVisitor(this, var11, var1);
                  }

                  return (FieldVisitor)var10;
               }

               @MaybeNull
               protected MethodVisitor redefine(MethodDescription var1, boolean var2, int var3, @MaybeNull String var4) {
                  MethodPool.Record var8 = this.methodPool.target(var1);
                  int var5;
                  if (!var8.getSort().isDefined()) {
                     ClassVisitor var16 = this.cv;
                     var5 = var1.getActualModifiers();
                     var3 = this.resolveDeprecationModifiers(var3);
                     String var17 = var1.getInternalName();
                     String var18 = var1.getDescriptor();
                     if (!TypeDescription.AbstractBase.RAW_TYPES) {
                        var4 = var1.getGenericSignature();
                     }

                     return var16.visitMethod(var5 | var3, var17, var18, var4, var1.getExceptionTypes().asErasures().toInternalNames());
                  } else {
                     MethodDescription var9 = var8.getMethod();
                     ClassVisitor var12 = this.cv;
                     var5 = ModifierContributor.Resolver.of((Collection)Collections.singleton(var8.getVisibility())).resolve(var9.getActualModifiers(var8.getSort().isImplemented()));
                     int var6 = this.resolveDeprecationModifiers(var3);
                     String var11 = var9.getInternalName();
                     String var10 = var9.getDescriptor();
                     String var7;
                     if (TypeDescription.AbstractBase.RAW_TYPES) {
                        var7 = var4;
                     } else {
                        var7 = var9.getGenericSignature();
                     }

                     MethodVisitor var15 = var12.visitMethod(var5 | var6, var11, var10, var7, var9.getExceptionTypes().asErasures().toInternalNames());
                     if (var15 == null) {
                        return TypeWriter.Default.ForInlining.IGNORE_METHOD;
                     } else if (var2) {
                        return new AttributeObtainingMethodVisitor(this, var15, var8);
                     } else if (var1.isNative()) {
                        MethodRebaseResolver.Resolution var19 = this.this$0.methodRebaseResolver.resolve((MethodDescription.InDefinedShape)var9.asDefined());
                        if (var19.isRebased()) {
                           var5 = var19.getResolvedMethod().getActualModifiers();
                           var3 = this.resolveDeprecationModifiers(var3);
                           String var13 = var19.getResolvedMethod().getInternalName();
                           var10 = var19.getResolvedMethod().getDescriptor();
                           if (!TypeDescription.AbstractBase.RAW_TYPES) {
                              var4 = var9.getGenericSignature();
                           }

                           MethodVisitor var14 = super.visitMethod(var5 | var3, var13, var10, var4, var19.getResolvedMethod().getExceptionTypes().asErasures().toInternalNames());
                           if (var14 != null) {
                              var14.visitEnd();
                           }
                        }

                        return new AttributeObtainingMethodVisitor(this, var15, var8);
                     } else {
                        return new CodePreservingMethodVisitor(this, var15, var8, this.this$0.methodRebaseResolver.resolve((MethodDescription.InDefinedShape)var9.asDefined()));
                     }
                  }
               }

               @MaybeNull
               protected RecordComponentVisitor redefine(RecordComponentPool.Record var1, @MaybeNull String var2) {
                  RecordComponentDescription var6 = var1.getRecordComponent();
                  ClassVisitor var5 = this.cv;
                  String var3 = var6.getActualName();
                  String var4 = var6.getDescriptor();
                  if (!TypeDescription.AbstractBase.RAW_TYPES) {
                     var2 = var6.getGenericSignature();
                  }

                  RecordComponentVisitor var8 = var5.visitRecordComponent(var3, var4, var2);
                  Object var7;
                  if (var8 == null) {
                     var7 = TypeWriter.Default.ForInlining.IGNORE_RECORD_COMPONENT;
                  } else {
                     var7 = new AttributeObtainingRecordComponentVisitor(this, var8, var1);
                  }

                  return (RecordComponentVisitor)var7;
               }

               public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
                  ClassFileVersion var13 = ClassFileVersion.ofMinorMajor(var1);
                  this.methodPool = this.this$0.methodRegistry.compile(this.this$0.implementationTargetFactory, var13);
                  this.initializationHandler = new InitializationHandler.Creating(this.this$0.instrumentedType, this.methodPool, this.this$0.annotationValueFilterFactory);
                  Implementation.Context.Factory var15 = this.this$0.implementationContextFactory;
                  TypeDescription var20 = this.this$0.instrumentedType;
                  AuxiliaryType.NamingStrategy var14 = this.this$0.auxiliaryTypeNamingStrategy;
                  TypeInitializer var18 = this.typeInitializer;
                  ClassFileVersion var12 = this.this$0.classFileVersion;
                  Implementation.Context.FrameGeneration var16;
                  if ((this.writerFlags & 2) == 0 && var13.isAtLeast(ClassFileVersion.JAVA_V6)) {
                     if ((this.readerFlags & 8) == 0) {
                        var16 = Implementation.Context.FrameGeneration.GENERATE;
                     } else {
                        var16 = Implementation.Context.FrameGeneration.EXPAND;
                     }
                  } else {
                     var16 = Implementation.Context.FrameGeneration.DISABLED;
                  }

                  this.implementationContext = var15.make(var20, var14, var18, var13, var12, var16);
                  this.retainDeprecationModifiers = var13.isLessThan(ClassFileVersion.JAVA_V5);
                  this.contextRegistry.setImplementationContext(this.implementationContext);
                  this.cv = this.this$0.asmVisitorWrapper.wrap(this.this$0.instrumentedType, this.cv, this.implementationContext, this.this$0.typePool, this.this$0.fields, this.this$0.methods, this.writerFlags, this.readerFlags);
                  ClassVisitor var19 = this.cv;
                  TypeDescription var17 = this.this$0.instrumentedType;
                  byte var8 = 0;
                  boolean var11;
                  if ((var2 & 32) != 0 && !this.this$0.instrumentedType.isInterface()) {
                     var11 = true;
                  } else {
                     var11 = false;
                  }

                  int var9 = var17.getActualModifiers(var11);
                  int var10 = this.resolveDeprecationModifiers(var2);
                  byte var7 = var8;
                  if ((var2 & 16) != 0) {
                     var7 = var8;
                     if (this.this$0.instrumentedType.isAnonymousType()) {
                        var7 = 16;
                     }
                  }

                  String var21 = this.this$0.instrumentedType.getInternalName();
                  if (!TypeDescription.AbstractBase.RAW_TYPES) {
                     var4 = this.this$0.instrumentedType.getGenericSignature();
                  }

                  if (this.this$0.instrumentedType.getSuperClass() == null) {
                     if (this.this$0.instrumentedType.isInterface()) {
                        var3 = TypeDescription.ForLoadedType.of(Object.class).getInternalName();
                     } else {
                        var3 = TypeWriter.Default.NO_REFERENCE;
                     }
                  } else {
                     var3 = this.this$0.instrumentedType.getSuperClass().asErasure().getInternalName();
                  }

                  var19.visit(var1, var9 | var10 | var7, var21, var4, var3, this.this$0.instrumentedType.getInterfaces().asErasures().toInternalNames());
               }

               protected class AttributeObtainingFieldVisitor extends FieldVisitor {
                  private final FieldPool.Record record;
                  final RedefinitionClassVisitor this$1;

                  protected AttributeObtainingFieldVisitor(RedefinitionClassVisitor var1, FieldVisitor var2, FieldPool.Record var3) {
                     super(OpenedClassReader.ASM_API, var2);
                     this.this$1 = var1;
                     this.record = var3;
                  }

                  @MaybeNull
                  public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
                     AnnotationVisitor var3;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var3 = super.visitAnnotation(var1, var2);
                     } else {
                        var3 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var3;
                  }

                  public void visitEnd() {
                     this.record.apply(this.fv, this.this$1.this$0.annotationValueFilterFactory);
                     super.visitEnd();
                  }

                  @MaybeNull
                  public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
                     AnnotationVisitor var5;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var5 = super.visitTypeAnnotation(var1, var2, var3, var4);
                     } else {
                        var5 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var5;
                  }
               }

               protected class AttributeObtainingMethodVisitor extends MethodVisitor {
                  private final MethodVisitor actualMethodVisitor;
                  private final MethodPool.Record record;
                  final RedefinitionClassVisitor this$1;

                  protected AttributeObtainingMethodVisitor(RedefinitionClassVisitor var1, MethodVisitor var2, MethodPool.Record var3) {
                     super(OpenedClassReader.ASM_API, var2);
                     this.this$1 = var1;
                     this.actualMethodVisitor = var2;
                     this.record = var3;
                     var3.applyHead(var2);
                  }

                  public void visitAnnotableParameterCount(int var1, boolean var2) {
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        super.visitAnnotableParameterCount(var1, var2);
                     }

                  }

                  @MaybeNull
                  public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
                     AnnotationVisitor var3;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var3 = super.visitAnnotation(var1, var2);
                     } else {
                        var3 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var3;
                  }

                  @MaybeNull
                  public AnnotationVisitor visitAnnotationDefault() {
                     return TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                  }

                  public void visitCode() {
                     this.mv = TypeWriter.Default.ForInlining.IGNORE_METHOD;
                  }

                  public void visitEnd() {
                     this.record.applyBody(this.actualMethodVisitor, this.this$1.implementationContext, this.this$1.this$0.annotationValueFilterFactory);
                     this.actualMethodVisitor.visitEnd();
                  }

                  @MaybeNull
                  public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
                     AnnotationVisitor var4;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var4 = super.visitParameterAnnotation(var1, var2, var3);
                     } else {
                        var4 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var4;
                  }

                  @MaybeNull
                  public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
                     AnnotationVisitor var5;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var5 = super.visitTypeAnnotation(var1, var2, var3, var4);
                     } else {
                        var5 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var5;
                  }
               }

               protected class AttributeObtainingRecordComponentVisitor extends RecordComponentVisitor {
                  private final RecordComponentPool.Record record;
                  final RedefinitionClassVisitor this$1;

                  protected AttributeObtainingRecordComponentVisitor(RedefinitionClassVisitor var1, RecordComponentVisitor var2, RecordComponentPool.Record var3) {
                     super(OpenedClassReader.ASM_API, var2);
                     this.this$1 = var1;
                     this.record = var3;
                  }

                  public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
                     AnnotationVisitor var3;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var3 = super.visitAnnotation(var1, var2);
                     } else {
                        var3 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var3;
                  }

                  public void visitEnd() {
                     this.record.apply(this.getDelegate(), this.this$1.this$0.annotationValueFilterFactory);
                     super.visitEnd();
                  }

                  public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
                     AnnotationVisitor var5;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var5 = super.visitTypeAnnotation(var1, var2, var3, var4);
                     } else {
                        var5 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var5;
                  }
               }

               protected class CodePreservingMethodVisitor extends MethodVisitor {
                  private final MethodVisitor actualMethodVisitor;
                  private final MethodPool.Record record;
                  private final MethodRebaseResolver.Resolution resolution;
                  final RedefinitionClassVisitor this$1;

                  protected CodePreservingMethodVisitor(RedefinitionClassVisitor var1, MethodVisitor var2, MethodPool.Record var3, MethodRebaseResolver.Resolution var4) {
                     super(OpenedClassReader.ASM_API, var2);
                     this.this$1 = var1;
                     this.actualMethodVisitor = var2;
                     this.record = var3;
                     this.resolution = var4;
                     var3.applyHead(var2);
                  }

                  public void visitAnnotableParameterCount(int var1, boolean var2) {
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        super.visitAnnotableParameterCount(var1, var2);
                     }

                  }

                  @MaybeNull
                  public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
                     AnnotationVisitor var3;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var3 = super.visitAnnotation(var1, var2);
                     } else {
                        var3 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var3;
                  }

                  @MaybeNull
                  public AnnotationVisitor visitAnnotationDefault() {
                     return TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                  }

                  public void visitCode() {
                     this.record.applyBody(this.actualMethodVisitor, this.this$1.implementationContext, this.this$1.this$0.annotationValueFilterFactory);
                     this.actualMethodVisitor.visitEnd();
                     if (this.resolution.isRebased()) {
                        this.mv = this.this$1.cv.visitMethod(this.resolution.getResolvedMethod().getActualModifiers(), this.resolution.getResolvedMethod().getInternalName(), this.resolution.getResolvedMethod().getDescriptor(), this.resolution.getResolvedMethod().getGenericSignature(), this.resolution.getResolvedMethod().getExceptionTypes().asErasures().toInternalNames());
                        super.visitCode();
                        if (!this.resolution.getAppendedParameters().isEmpty() && this.this$1.implementationContext.getFrameGeneration().isActive()) {
                           if (this.this$1.implementationContext.getFrameGeneration() == Implementation.Context.FrameGeneration.GENERATE && this.resolution.getAppendedParameters().size() < 4) {
                              super.visitFrame(2, this.resolution.getAppendedParameters().size(), TypeWriter.Default.ForInlining.WithFullProcessing.EMPTY, TypeWriter.Default.ForInlining.WithFullProcessing.EMPTY.length, TypeWriter.Default.ForInlining.WithFullProcessing.EMPTY);
                           } else {
                              int var2 = this.resolution.getResolvedMethod().getParameters().size();
                              int var3 = this.resolution.getAppendedParameters().size();
                              int var1 = 1;
                              var2 = var2 - var3 + 1;
                              Object[] var5 = new Object[var2];
                              var5[0] = Opcodes.UNINITIALIZED_THIS;

                              while(true) {
                                 if (var1 >= var2) {
                                    byte var6;
                                    if ((this.this$1.readerFlags & 8) == 0) {
                                       var6 = 0;
                                    } else {
                                       var6 = -1;
                                    }

                                    super.visitFrame(var6, var2, var5, TypeWriter.Default.ForInlining.WithFullProcessing.EMPTY.length, TypeWriter.Default.ForInlining.WithFullProcessing.EMPTY);
                                    break;
                                 }

                                 TypeDescription.Generic var4 = ((ParameterDescription.InDefinedShape)this.resolution.getResolvedMethod().getParameters().get(var1 - 1)).getType();
                                 if (!var4.represents(Boolean.TYPE) && !var4.represents(Byte.TYPE) && !var4.represents(Short.TYPE) && !var4.represents(Character.TYPE) && !var4.represents(Integer.TYPE)) {
                                    if (var4.represents(Long.TYPE)) {
                                       var5[var1] = Opcodes.LONG;
                                    } else if (var4.represents(Float.TYPE)) {
                                       var5[var1] = Opcodes.FLOAT;
                                    } else if (var4.represents(Double.TYPE)) {
                                       var5[var1] = Opcodes.DOUBLE;
                                    } else {
                                       var5[var1] = var4.asErasure().getInternalName();
                                    }
                                 } else {
                                    var5[var1] = Opcodes.INTEGER;
                                 }

                                 ++var1;
                              }
                           }

                           super.visitInsn(0);
                        }
                     } else {
                        this.mv = TypeWriter.Default.ForInlining.IGNORE_METHOD;
                        super.visitCode();
                     }

                  }

                  public void visitMaxs(int var1, int var2) {
                     super.visitMaxs(var1, Math.max(var2, this.resolution.getResolvedMethod().getStackSize()));
                  }

                  @MaybeNull
                  public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
                     AnnotationVisitor var4;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var4 = super.visitParameterAnnotation(var1, var2, var3);
                     } else {
                        var4 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var4;
                  }

                  @MaybeNull
                  public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
                     AnnotationVisitor var5;
                     if (this.this$1.this$0.annotationRetention.isEnabled()) {
                        var5 = super.visitTypeAnnotation(var1, var2, var3, var4);
                     } else {
                        var5 = TypeWriter.Default.ForInlining.IGNORE_ANNOTATION;
                     }

                     return var5;
                  }
               }
            }
         }
      }

      protected static class SignatureKey {
         private final String descriptor;
         private final String internalName;

         public SignatureKey(String var1, String var2) {
            this.internalName = var1;
            this.descriptor = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               SignatureKey var3 = (SignatureKey)var1;
               if (!this.internalName.equals(var3.internalName) || !this.descriptor.equals(var3.descriptor)) {
                  var2 = false;
               }

               return var2;
            } else {
               return false;
            }
         }

         public int hashCode() {
            return this.internalName.hashCode() + 17 + this.descriptor.hashCode() * 31;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class UnresolvedType {
         private final List<? extends DynamicType> auxiliaryTypes;
         private final byte[] binaryRepresentation;
         final Default this$0;

         protected UnresolvedType(Default var1, byte[] var2, List var3) {
            this.this$0 = var1;
            this.binaryRepresentation = var2;
            this.auxiliaryTypes = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               byte[] var2 = this.binaryRepresentation;
               UnresolvedType var3 = (UnresolvedType)var1;
               if (!Arrays.equals(var2, var3.binaryRepresentation)) {
                  return false;
               } else if (!this.auxiliaryTypes.equals(var3.auxiliaryTypes)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         protected byte[] getBinaryRepresentation() {
            return this.binaryRepresentation;
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.auxiliaryTypes.hashCode()) * 31 + this.this$0.hashCode();
         }

         protected DynamicType.Unloaded<S> toDynamicType(TypeResolutionStrategy.Resolved var1) {
            return new DynamicType.Unloaded(this.this$0.instrumentedType, this.binaryRepresentation, this.this$0.loadedTypeInitializer, CompoundList.of(this.this$0.auxiliaryTypes, this.auxiliaryTypes), var1);
         }
      }

      protected static class ValidatingClassVisitor extends ClassVisitor {
         @AlwaysNull
         private static final FieldVisitor IGNORE_FIELD;
         @AlwaysNull
         private static final MethodVisitor IGNORE_METHOD;
         private static final String NO_PARAMETERS = "()";
         private static final String RETURNS_VOID = "V";
         private static final String STRING_DESCRIPTOR = "Ljava/lang/String;";
         @UnknownNull
         private Constraint constraint;

         protected ValidatingClassVisitor(ClassVisitor var1) {
            super(OpenedClassReader.ASM_API, var1);
         }

         protected static ClassVisitor of(ClassVisitor var0, TypeValidation var1) {
            Object var2 = var0;
            if (var1.isEnabled()) {
               var2 = new ValidatingClassVisitor(var0);
            }

            return (ClassVisitor)var2;
         }

         public void visit(int var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String[] var6) {
            ClassFileVersion var10 = ClassFileVersion.ofMinorMajor(var1);
            ArrayList var11 = new ArrayList();
            var11.add(new Constraint.ForClassFileVersion(var10));
            if (var3.endsWith("/package-info")) {
               var11.add(TypeWriter.Default.ValidatingClassVisitor.Constraint.ForPackageType.INSTANCE);
            } else if ((var2 & 8192) != 0) {
               if (!var10.isAtLeast(ClassFileVersion.JAVA_V5)) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("Cannot define an annotation type for class file version ");
                  var12.append(var10);
                  throw new IllegalStateException(var12.toString());
               }

               Constraint.ForAnnotation var13;
               if (var10.isAtLeast(ClassFileVersion.JAVA_V8)) {
                  var13 = TypeWriter.Default.ValidatingClassVisitor.Constraint.ForAnnotation.JAVA_8;
               } else {
                  var13 = TypeWriter.Default.ValidatingClassVisitor.Constraint.ForAnnotation.CLASSIC;
               }

               var11.add(var13);
            } else if ((var2 & 512) != 0) {
               Constraint.ForInterface var14;
               if (var10.isAtLeast(ClassFileVersion.JAVA_V8)) {
                  var14 = TypeWriter.Default.ValidatingClassVisitor.Constraint.ForInterface.JAVA_8;
               } else {
                  var14 = TypeWriter.Default.ValidatingClassVisitor.Constraint.ForInterface.CLASSIC;
               }

               var11.add(var14);
            } else if ((var2 & 1024) != 0) {
               var11.add(TypeWriter.Default.ValidatingClassVisitor.Constraint.ForClass.ABSTRACT);
            } else {
               var11.add(TypeWriter.Default.ValidatingClassVisitor.Constraint.ForClass.MANIFEST);
            }

            boolean var9 = true;
            boolean var7;
            if ((65536 & var2) != 0) {
               var11.add(TypeWriter.Default.ValidatingClassVisitor.Constraint.ForRecord.INSTANCE);
               var7 = true;
            } else {
               var7 = false;
            }

            Constraint.Compound var15 = new Constraint.Compound(var11);
            this.constraint = var15;
            boolean var8;
            if (var6 != null) {
               var8 = true;
            } else {
               var8 = false;
            }

            if (var4 == null) {
               var9 = false;
            }

            var15.assertType(var2, var8, var9);
            if (var7) {
               this.constraint.assertRecord();
            }

            super.visit(var1, var2, var3, var4, var5, var6);
         }

         @MaybeNull
         public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
            this.constraint.assertAnnotation();
            return super.visitAnnotation(var1, var2);
         }

         @MaybeNull
         public FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
            if (var5 != null) {
               int var6 = var3.charAt(0);
               Class var12;
               StringBuilder var15;
               if (var6 != 70) {
                  label85: {
                     if (var6 != 83 && var6 != 90 && var6 != 73) {
                        if (var6 == 74) {
                           var12 = Long.class;
                           break label85;
                        }

                        switch (var6) {
                           case 66:
                           case 67:
                              break;
                           case 68:
                              var12 = Double.class;
                              break label85;
                           default:
                              if (!var3.equals("Ljava/lang/String;")) {
                                 var15 = new StringBuilder();
                                 var15.append("Cannot define a default value for type of field ");
                                 var15.append(var2);
                                 throw new IllegalStateException(var15.toString());
                              }

                              var12 = String.class;
                              break label85;
                        }
                     }

                     var12 = Integer.class;
                  }
               } else {
                  var12 = Float.class;
               }

               if (!var12.isInstance(var5)) {
                  var15 = new StringBuilder();
                  var15.append("Field ");
                  var15.append(var2);
                  var15.append(" defines an incompatible default value ");
                  var15.append(var5);
                  throw new IllegalStateException(var15.toString());
               }

               if (var12 == Integer.class) {
                  var6 = var3.charAt(0);
                  int var7;
                  if (var6 != 66) {
                     if (var6 != 67) {
                        if (var6 != 83) {
                           if (var6 != 90) {
                              var6 = Integer.MIN_VALUE;
                              var7 = Integer.MAX_VALUE;
                           } else {
                              var6 = 0;
                              var7 = 1;
                           }
                        } else {
                           var6 = -32768;
                           var7 = 32767;
                        }
                     } else {
                        var7 = 65535;
                        var6 = 0;
                     }
                  } else {
                     var6 = -128;
                     var7 = 127;
                  }

                  Integer var16 = (Integer)var5;
                  if (var16 < var6 || var16 > var7) {
                     var15 = new StringBuilder();
                     var15.append("Field ");
                     var15.append(var2);
                     var15.append(" defines an incompatible default value ");
                     var15.append(var5);
                     throw new IllegalStateException(var15.toString());
                  }
               }
            }

            Constraint var17 = this.constraint;
            boolean var8;
            if ((var1 & 1) != 0) {
               var8 = true;
            } else {
               var8 = false;
            }

            boolean var9;
            if ((var1 & 8) != 0) {
               var9 = true;
            } else {
               var9 = false;
            }

            boolean var10;
            if ((var1 & 16) != 0) {
               var10 = true;
            } else {
               var10 = false;
            }

            boolean var11;
            if (var4 != null) {
               var11 = true;
            } else {
               var11 = false;
            }

            var17.assertField(var2, var8, var9, var10, var11);
            FieldVisitor var13 = super.visitField(var1, var2, var3, var4, var5);
            Object var14;
            if (var13 == null) {
               var14 = IGNORE_FIELD;
            } else {
               var14 = new ValidatingFieldVisitor(this, var13);
            }

            return (FieldVisitor)var14;
         }

         @MaybeNull
         public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
            Constraint var14 = this.constraint;
            boolean var6;
            if ((var1 & 1024) != 0) {
               var6 = true;
            } else {
               var6 = false;
            }

            boolean var7;
            if ((var1 & 1) != 0) {
               var7 = true;
            } else {
               var7 = false;
            }

            boolean var8;
            if ((var1 & 2) != 0) {
               var8 = true;
            } else {
               var8 = false;
            }

            boolean var9;
            if ((var1 & 8) != 0) {
               var9 = true;
            } else {
               var9 = false;
            }

            boolean var10;
            if (!var2.equals("<init>") && !var2.equals("<clinit>") && (var1 & 10) == 0) {
               var10 = true;
            } else {
               var10 = false;
            }

            boolean var13 = var2.equals("<init>");
            boolean var11;
            if (var3.startsWith("()") && !var3.endsWith("V")) {
               var11 = false;
            } else {
               var11 = true;
            }

            boolean var12;
            if (var4 != null) {
               var12 = true;
            } else {
               var12 = false;
            }

            var14.assertMethod(var2, var6, var7, var8, var9, var10, var13, var11, var12);
            MethodVisitor var16 = super.visitMethod(var1, var2, var3, var4, var5);
            Object var15;
            if (var16 == null) {
               var15 = IGNORE_METHOD;
            } else {
               var15 = new ValidatingMethodVisitor(this, var16, var2);
            }

            return (MethodVisitor)var15;
         }

         public void visitNestHost(String var1) {
            this.constraint.assertNestMate();
            super.visitNestHost(var1);
         }

         public void visitNestMember(String var1) {
            this.constraint.assertNestMate();
            super.visitNestMember(var1);
         }

         public void visitPermittedSubclass(String var1) {
            this.constraint.assertPermittedSubclass();
            super.visitPermittedSubclass(var1);
         }

         @MaybeNull
         public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
            this.constraint.assertTypeAnnotation();
            return super.visitTypeAnnotation(var1, var2, var3, var4);
         }

         protected interface Constraint {
            void assertAnnotation();

            void assertDefaultMethodCall();

            void assertDefaultValue(String var1);

            void assertDynamicValueInConstantPool();

            void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5);

            void assertHandleInConstantPool();

            void assertInvokeDynamic();

            void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9);

            void assertMethodTypeInConstantPool();

            void assertNestMate();

            void assertPermittedSubclass();

            void assertRecord();

            void assertSubRoutine();

            void assertType(int var1, boolean var2, boolean var3);

            void assertTypeAnnotation();

            void assertTypeInConstantPool();

            @HashCodeAndEqualsPlugin.Enhance
            public static class Compound implements Constraint {
               private final List<Constraint> constraints = new ArrayList();

               public Compound(List<? extends Constraint> var1) {
                  Iterator var3 = var1.iterator();

                  while(var3.hasNext()) {
                     Constraint var2 = (Constraint)var3.next();
                     if (var2 instanceof Compound) {
                        this.constraints.addAll(((Compound)var2).constraints);
                     } else {
                        this.constraints.add(var2);
                     }
                  }

               }

               public void assertAnnotation() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertAnnotation();
                  }

               }

               public void assertDefaultMethodCall() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertDefaultMethodCall();
                  }

               }

               public void assertDefaultValue(String var1) {
                  Iterator var2 = this.constraints.iterator();

                  while(var2.hasNext()) {
                     ((Constraint)var2.next()).assertDefaultValue(var1);
                  }

               }

               public void assertDynamicValueInConstantPool() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertDynamicValueInConstantPool();
                  }

               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
                  Iterator var6 = this.constraints.iterator();

                  while(var6.hasNext()) {
                     ((Constraint)var6.next()).assertField(var1, var2, var3, var4, var5);
                  }

               }

               public void assertHandleInConstantPool() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertHandleInConstantPool();
                  }

               }

               public void assertInvokeDynamic() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertInvokeDynamic();
                  }

               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
                  Iterator var10 = this.constraints.iterator();

                  while(var10.hasNext()) {
                     ((Constraint)var10.next()).assertMethod(var1, var2, var3, var4, var5, var6, var7, var8, var9);
                  }

               }

               public void assertMethodTypeInConstantPool() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertMethodTypeInConstantPool();
                  }

               }

               public void assertNestMate() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertNestMate();
                  }

               }

               public void assertPermittedSubclass() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertPermittedSubclass();
                  }

               }

               public void assertRecord() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertRecord();
                  }

               }

               public void assertSubRoutine() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertSubRoutine();
                  }

               }

               public void assertType(int var1, boolean var2, boolean var3) {
                  Iterator var4 = this.constraints.iterator();

                  while(var4.hasNext()) {
                     ((Constraint)var4.next()).assertType(var1, var2, var3);
                  }

               }

               public void assertTypeAnnotation() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertTypeAnnotation();
                  }

               }

               public void assertTypeInConstantPool() {
                  Iterator var1 = this.constraints.iterator();

                  while(var1.hasNext()) {
                     ((Constraint)var1.next()).assertTypeInConstantPool();
                  }

               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.constraints.equals(((Compound)var1).constraints);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.constraints.hashCode();
               }
            }

            public static enum ForAnnotation implements Constraint {
               private static final ForAnnotation[] $VALUES;
               CLASSIC,
               JAVA_8;

               private final boolean classic;

               static {
                  ForAnnotation var0 = new ForAnnotation("CLASSIC", 0, true);
                  CLASSIC = var0;
                  ForAnnotation var1 = new ForAnnotation("JAVA_8", 1, false);
                  JAVA_8 = var1;
                  $VALUES = new ForAnnotation[]{var0, var1};
               }

               private ForAnnotation(boolean var3) {
                  this.classic = var3;
               }

               public void assertAnnotation() {
               }

               public void assertDefaultMethodCall() {
               }

               public void assertDefaultValue(String var1) {
               }

               public void assertDynamicValueInConstantPool() {
               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
                  if (!var3 || !var2 || !var4) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Cannot only define public, static, final field '");
                     var6.append(var1);
                     var6.append("' for interface type");
                     throw new IllegalStateException(var6.toString());
                  }
               }

               public void assertHandleInConstantPool() {
               }

               public void assertInvokeDynamic() {
               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
                  if (!var1.equals("<clinit>")) {
                     if (var7) {
                        throw new IllegalStateException("Cannot define constructor for interface type");
                     }

                     StringBuilder var10;
                     if (this.classic && !var6) {
                        var10 = new StringBuilder();
                        var10.append("Cannot define non-virtual method '");
                        var10.append(var1);
                        var10.append("' for a pre-Java 8 annotation type");
                        throw new IllegalStateException(var10.toString());
                     }

                     if (!var5 && var8) {
                        var10 = new StringBuilder();
                        var10.append("Cannot define method '");
                        var10.append(var1);
                        var10.append("' with the given signature as an annotation type method");
                        throw new IllegalStateException(var10.toString());
                     }
                  }

               }

               public void assertMethodTypeInConstantPool() {
               }

               public void assertNestMate() {
               }

               public void assertPermittedSubclass() {
               }

               public void assertRecord() {
               }

               public void assertSubRoutine() {
               }

               public void assertType(int var1, boolean var2, boolean var3) {
                  if ((var1 & 512) == 0) {
                     throw new IllegalStateException("Cannot define annotation type without interface modifier");
                  }
               }

               public void assertTypeAnnotation() {
               }

               public void assertTypeInConstantPool() {
               }
            }

            public static enum ForClass implements Constraint {
               private static final ForClass[] $VALUES;
               ABSTRACT,
               MANIFEST;

               private final boolean manifestType;

               static {
                  ForClass var0 = new ForClass("MANIFEST", 0, true);
                  MANIFEST = var0;
                  ForClass var1 = new ForClass("ABSTRACT", 1, false);
                  ABSTRACT = var1;
                  $VALUES = new ForClass[]{var0, var1};
               }

               private ForClass(boolean var3) {
                  this.manifestType = var3;
               }

               public void assertAnnotation() {
               }

               public void assertDefaultMethodCall() {
               }

               public void assertDefaultValue(String var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot define default value for '");
                  var2.append(var1);
                  var2.append("' for non-annotation type");
                  throw new IllegalStateException(var2.toString());
               }

               public void assertDynamicValueInConstantPool() {
               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
               }

               public void assertHandleInConstantPool() {
               }

               public void assertInvokeDynamic() {
               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
                  if (var2 && this.manifestType) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("Cannot define abstract method '");
                     var10.append(var1);
                     var10.append("' for non-abstract class");
                     throw new IllegalStateException(var10.toString());
                  }
               }

               public void assertMethodTypeInConstantPool() {
               }

               public void assertNestMate() {
               }

               public void assertPermittedSubclass() {
               }

               public void assertRecord() {
               }

               public void assertSubRoutine() {
               }

               public void assertType(int var1, boolean var2, boolean var3) {
               }

               public void assertTypeAnnotation() {
               }

               public void assertTypeInConstantPool() {
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForClassFileVersion implements Constraint {
               private final ClassFileVersion classFileVersion;

               protected ForClassFileVersion(ClassFileVersion var1) {
                  this.classFileVersion = var1;
               }

               public void assertAnnotation() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V5)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write annotations for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertDefaultMethodCall() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V8)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot invoke default method for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertDefaultValue(String var1) {
               }

               public void assertDynamicValueInConstantPool() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V11)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write dynamic constant for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
                  if (var5 && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V4)) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Cannot define generic field '");
                     var6.append(var1);
                     var6.append("' for class file version ");
                     var6.append(this.classFileVersion);
                     throw new IllegalStateException(var6.toString());
                  }
               }

               public void assertHandleInConstantPool() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V7)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write method handle to constant pool for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertInvokeDynamic() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V7)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write invoke dynamic instruction for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
                  StringBuilder var10;
                  if (var9 && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V4)) {
                     var10 = new StringBuilder();
                     var10.append("Cannot define generic method '");
                     var10.append(var1);
                     var10.append("' for class file version ");
                     var10.append(this.classFileVersion);
                     throw new IllegalStateException(var10.toString());
                  } else if (!var6 && var2) {
                     var10 = new StringBuilder();
                     var10.append("Cannot define static or non-virtual method '");
                     var10.append(var1);
                     var10.append("' to be abstract");
                     throw new IllegalStateException(var10.toString());
                  }
               }

               public void assertMethodTypeInConstantPool() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V7)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write method type to constant pool for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertNestMate() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V11)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot define nest mate for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertPermittedSubclass() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V17)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot define permitted subclasses for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertRecord() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V14)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot define record for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertSubRoutine() {
                  if (this.classFileVersion.isGreaterThan(ClassFileVersion.JAVA_V5)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write subroutine for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertType(int var1, boolean var2, boolean var3) {
                  StringBuilder var4;
                  if ((var1 & 8192) != 0 && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V5)) {
                     var4 = new StringBuilder();
                     var4.append("Cannot define annotation type for class file version ");
                     var4.append(this.classFileVersion);
                     throw new IllegalStateException(var4.toString());
                  } else if (var3 && !this.classFileVersion.isAtLeast(ClassFileVersion.JAVA_V4)) {
                     var4 = new StringBuilder();
                     var4.append("Cannot define a generic type for class file version ");
                     var4.append(this.classFileVersion);
                     throw new IllegalStateException(var4.toString());
                  }
               }

               public void assertTypeAnnotation() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V5)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write type annotations for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public void assertTypeInConstantPool() {
                  if (this.classFileVersion.isLessThan(ClassFileVersion.JAVA_V5)) {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot write type to constant pool for class file version ");
                     var1.append(this.classFileVersion);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.classFileVersion.equals(((ForClassFileVersion)var1).classFileVersion);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.classFileVersion.hashCode();
               }
            }

            public static enum ForInterface implements Constraint {
               private static final ForInterface[] $VALUES;
               CLASSIC,
               JAVA_8;

               private final boolean classic;

               static {
                  ForInterface var0 = new ForInterface("CLASSIC", 0, true);
                  CLASSIC = var0;
                  ForInterface var1 = new ForInterface("JAVA_8", 1, false);
                  JAVA_8 = var1;
                  $VALUES = new ForInterface[]{var0, var1};
               }

               private ForInterface(boolean var3) {
                  this.classic = var3;
               }

               public void assertAnnotation() {
               }

               public void assertDefaultMethodCall() {
               }

               public void assertDefaultValue(String var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot define default value for '");
                  var2.append(var1);
                  var2.append("' for non-annotation type");
                  throw new IllegalStateException(var2.toString());
               }

               public void assertDynamicValueInConstantPool() {
               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
                  if (!var3 || !var2 || !var4) {
                     StringBuilder var6 = new StringBuilder();
                     var6.append("Cannot only define public, static, final field '");
                     var6.append(var1);
                     var6.append("' for interface type");
                     throw new IllegalStateException(var6.toString());
                  }
               }

               public void assertHandleInConstantPool() {
               }

               public void assertInvokeDynamic() {
               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
                  if (!var1.equals("<clinit>")) {
                     if (var7) {
                        throw new IllegalStateException("Cannot define constructor for interface type");
                     }

                     var4 = this.classic;
                     StringBuilder var10;
                     if (var4 && !var3) {
                        var10 = new StringBuilder();
                        var10.append("Cannot define non-public method '");
                        var10.append(var1);
                        var10.append("' for interface type");
                        throw new IllegalStateException(var10.toString());
                     }

                     if (var4 && !var6) {
                        var10 = new StringBuilder();
                        var10.append("Cannot define non-virtual method '");
                        var10.append(var1);
                        var10.append("' for a pre-Java 8 interface type");
                        throw new IllegalStateException(var10.toString());
                     }

                     if (var4 && !var2) {
                        var10 = new StringBuilder();
                        var10.append("Cannot define default method '");
                        var10.append(var1);
                        var10.append("' for pre-Java 8 interface type");
                        throw new IllegalStateException(var10.toString());
                     }
                  }

               }

               public void assertMethodTypeInConstantPool() {
               }

               public void assertNestMate() {
               }

               public void assertPermittedSubclass() {
               }

               public void assertRecord() {
               }

               public void assertSubRoutine() {
               }

               public void assertType(int var1, boolean var2, boolean var3) {
               }

               public void assertTypeAnnotation() {
               }

               public void assertTypeInConstantPool() {
               }
            }

            public static enum ForPackageType implements Constraint {
               private static final ForPackageType[] $VALUES;
               INSTANCE;

               static {
                  ForPackageType var0 = new ForPackageType("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForPackageType[]{var0};
               }

               public void assertAnnotation() {
               }

               public void assertDefaultMethodCall() {
               }

               public void assertDefaultValue(String var1) {
               }

               public void assertDynamicValueInConstantPool() {
               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
                  throw new IllegalStateException("Cannot define a field for a package description type");
               }

               public void assertHandleInConstantPool() {
               }

               public void assertInvokeDynamic() {
               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
                  throw new IllegalStateException("Cannot define a method for a package description type");
               }

               public void assertMethodTypeInConstantPool() {
               }

               public void assertNestMate() {
               }

               public void assertPermittedSubclass() {
               }

               public void assertRecord() {
               }

               public void assertSubRoutine() {
               }

               public void assertType(int var1, boolean var2, boolean var3) {
                  if (var1 == 5632) {
                     if (var2) {
                        throw new IllegalStateException("Cannot implement interface for package type");
                     }
                  } else {
                     throw new IllegalStateException("A package description type must define 5632 as modifier");
                  }
               }

               public void assertTypeAnnotation() {
               }

               public void assertTypeInConstantPool() {
               }
            }

            public static enum ForRecord implements Constraint {
               private static final ForRecord[] $VALUES;
               INSTANCE;

               static {
                  ForRecord var0 = new ForRecord("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForRecord[]{var0};
               }

               public void assertAnnotation() {
               }

               public void assertDefaultMethodCall() {
               }

               public void assertDefaultValue(String var1) {
               }

               public void assertDynamicValueInConstantPool() {
               }

               public void assertField(String var1, boolean var2, boolean var3, boolean var4, boolean var5) {
               }

               public void assertHandleInConstantPool() {
               }

               public void assertInvokeDynamic() {
               }

               public void assertMethod(String var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
               }

               public void assertMethodTypeInConstantPool() {
               }

               public void assertNestMate() {
               }

               public void assertPermittedSubclass() {
               }

               public void assertRecord() {
               }

               public void assertSubRoutine() {
               }

               public void assertType(int var1, boolean var2, boolean var3) {
                  if ((var1 & 1024) != 0) {
                     throw new IllegalStateException("Cannot define a record class as abstract");
                  }
               }

               public void assertTypeAnnotation() {
               }

               public void assertTypeInConstantPool() {
               }
            }
         }

         protected class ValidatingFieldVisitor extends FieldVisitor {
            final ValidatingClassVisitor this$0;

            protected ValidatingFieldVisitor(ValidatingClassVisitor var1, FieldVisitor var2) {
               super(OpenedClassReader.ASM_API, var2);
               this.this$0 = var1;
            }

            public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
               this.this$0.constraint.assertAnnotation();
               return super.visitAnnotation(var1, var2);
            }
         }

         protected class ValidatingMethodVisitor extends MethodVisitor {
            private final String name;
            final ValidatingClassVisitor this$0;

            protected ValidatingMethodVisitor(ValidatingClassVisitor var1, MethodVisitor var2, String var3) {
               super(OpenedClassReader.ASM_API, var2);
               this.this$0 = var1;
               this.name = var3;
            }

            @MaybeNull
            public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
               this.this$0.constraint.assertAnnotation();
               return super.visitAnnotation(var1, var2);
            }

            @MaybeNull
            public AnnotationVisitor visitAnnotationDefault() {
               this.this$0.constraint.assertDefaultValue(this.name);
               return super.visitAnnotationDefault();
            }

            public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
               this.this$0.constraint.assertInvokeDynamic();
               int var6 = var4.length;

               for(int var5 = 0; var5 < var6; ++var5) {
                  if (var4[var5] instanceof ConstantDynamic) {
                     this.this$0.constraint.assertDynamicValueInConstantPool();
                  }
               }

               super.visitInvokeDynamicInsn(var1, var2, var3, var4);
            }

            public void visitJumpInsn(int var1, Label var2) {
               if (var1 == 168) {
                  this.this$0.constraint.assertSubRoutine();
               }

               super.visitJumpInsn(var1, var2);
            }

            public void visitLdcInsn(Object var1) {
               if (var1 instanceof Type) {
                  switch (((Type)var1).getSort()) {
                     case 9:
                     case 10:
                        this.this$0.constraint.assertTypeInConstantPool();
                        break;
                     case 11:
                        this.this$0.constraint.assertMethodTypeInConstantPool();
                  }
               } else if (var1 instanceof Handle) {
                  this.this$0.constraint.assertHandleInConstantPool();
               } else if (var1 instanceof ConstantDynamic) {
                  this.this$0.constraint.assertDynamicValueInConstantPool();
               }

               super.visitLdcInsn(var1);
            }

            public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
               if (var5 && var1 == 183) {
                  this.this$0.constraint.assertDefaultMethodCall();
               }

               super.visitMethodInsn(var1, var2, var3, var4, var5);
            }
         }
      }
   }

   public interface FieldPool {
      Record target(FieldDescription var1);

      public static enum Disabled implements FieldPool {
         private static final Disabled[] $VALUES;
         INSTANCE;

         static {
            Disabled var0 = new Disabled("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Disabled[]{var0};
         }

         public Record target(FieldDescription var1) {
            throw new IllegalStateException("Cannot look up field from disabled pool");
         }
      }

      public interface Record {
         void apply(ClassVisitor var1, AnnotationValueFilter.Factory var2);

         void apply(FieldVisitor var1, AnnotationValueFilter.Factory var2);

         FieldDescription getField();

         FieldAttributeAppender getFieldAppender();

         boolean isImplicit();

         @MaybeNull
         Object resolveDefault(@MaybeNull Object var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForExplicitField implements Record {
            private final FieldAttributeAppender attributeAppender;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Object defaultValue;
            private final FieldDescription fieldDescription;

            public ForExplicitField(FieldAttributeAppender var1, @MaybeNull Object var2, FieldDescription var3) {
               this.attributeAppender = var1;
               this.defaultValue = var2;
               this.fieldDescription = var3;
            }

            public void apply(ClassVisitor var1, AnnotationValueFilter.Factory var2) {
               FieldVisitor var3 = var1.visitField(this.fieldDescription.getActualModifiers(), this.fieldDescription.getInternalName(), this.fieldDescription.getDescriptor(), this.fieldDescription.getGenericSignature(), this.resolveDefault(FieldDescription.NO_DEFAULT_VALUE));
               if (var3 != null) {
                  FieldAttributeAppender var5 = this.attributeAppender;
                  FieldDescription var4 = this.fieldDescription;
                  var5.apply(var3, var4, var2.on(var4));
                  var3.visitEnd();
               }

            }

            public void apply(FieldVisitor var1, AnnotationValueFilter.Factory var2) {
               FieldAttributeAppender var4 = this.attributeAppender;
               FieldDescription var3 = this.fieldDescription;
               var4.apply(var1, var3, var2.on(var3));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  FieldAttributeAppender var2 = this.attributeAppender;
                  ForExplicitField var4 = (ForExplicitField)var1;
                  if (!var2.equals(var4.attributeAppender)) {
                     return false;
                  } else {
                     Object var5 = this.defaultValue;
                     Object var3 = var4.defaultValue;
                     if (var3 != null) {
                        if (var5 != null) {
                           if (!var5.equals(var3)) {
                              return false;
                           }

                           return this.fieldDescription.equals(var4.fieldDescription);
                        }
                     } else if (var5 == null) {
                        return this.fieldDescription.equals(var4.fieldDescription);
                     }

                     return false;
                  }
               }
            }

            public FieldDescription getField() {
               return this.fieldDescription;
            }

            public FieldAttributeAppender getFieldAppender() {
               return this.attributeAppender;
            }

            public int hashCode() {
               int var2 = (this.getClass().hashCode() * 31 + this.attributeAppender.hashCode()) * 31;
               Object var3 = this.defaultValue;
               int var1 = var2;
               if (var3 != null) {
                  var1 = var2 + var3.hashCode();
               }

               return var1 * 31 + this.fieldDescription.hashCode();
            }

            public boolean isImplicit() {
               return false;
            }

            @MaybeNull
            public Object resolveDefault(@MaybeNull Object var1) {
               Object var2 = this.defaultValue;
               if (var2 != null) {
                  var1 = var2;
               }

               return var1;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForImplicitField implements Record {
            private final FieldDescription fieldDescription;

            public ForImplicitField(FieldDescription var1) {
               this.fieldDescription = var1;
            }

            public void apply(ClassVisitor var1, AnnotationValueFilter.Factory var2) {
               FieldVisitor var5 = var1.visitField(this.fieldDescription.getActualModifiers(), this.fieldDescription.getInternalName(), this.fieldDescription.getDescriptor(), this.fieldDescription.getGenericSignature(), FieldDescription.NO_DEFAULT_VALUE);
               if (var5 != null) {
                  FieldAttributeAppender.ForInstrumentedField var3 = FieldAttributeAppender.ForInstrumentedField.INSTANCE;
                  FieldDescription var4 = this.fieldDescription;
                  var3.apply(var5, var4, var2.on(var4));
                  var5.visitEnd();
               }

            }

            public void apply(FieldVisitor var1, AnnotationValueFilter.Factory var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("An implicit field record is not intended for partial application: ");
               var3.append(this);
               throw new IllegalStateException(var3.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldDescription.equals(((ForImplicitField)var1).fieldDescription);
               }
            }

            public FieldDescription getField() {
               return this.fieldDescription;
            }

            public FieldAttributeAppender getFieldAppender() {
               StringBuilder var1 = new StringBuilder();
               var1.append("An implicit field record does not expose a field appender: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }

            public boolean isImplicit() {
               return true;
            }

            public Object resolveDefault(@MaybeNull Object var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("An implicit field record does not expose a default value: ");
               var2.append(this);
               throw new IllegalStateException(var2.toString());
            }
         }
      }
   }

   public interface MethodPool {
      Record target(MethodDescription var1);

      public interface Record {
         void apply(ClassVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3);

         void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2);

         void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3);

         ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2);

         void applyHead(MethodVisitor var1);

         MethodDescription getMethod();

         Sort getSort();

         Visibility getVisibility();

         Record prepend(ByteCodeAppender var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class AccessBridgeWrapper implements Record {
            private final MethodAttributeAppender attributeAppender;
            private final MethodDescription bridgeTarget;
            private final Set<MethodDescription.TypeToken> bridgeTypes;
            private final Record delegate;
            private final TypeDescription instrumentedType;

            protected AccessBridgeWrapper(Record var1, TypeDescription var2, MethodDescription var3, Set<MethodDescription.TypeToken> var4, MethodAttributeAppender var5) {
               this.delegate = var1;
               this.instrumentedType = var2;
               this.bridgeTarget = var3;
               this.bridgeTypes = var4;
               this.attributeAppender = var5;
            }

            public static Record of(Record var0, TypeDescription var1, MethodDescription var2, Set<MethodDescription.TypeToken> var3, MethodAttributeAppender var4) {
               HashSet var5 = new HashSet();
               Iterator var7 = var3.iterator();

               while(var7.hasNext()) {
                  MethodDescription.TypeToken var6 = (MethodDescription.TypeToken)var7.next();
                  if (var2.isBridgeCompatible(var6)) {
                     var5.add(var6);
                  }
               }

               Object var8 = var0;
               if (!var5.isEmpty()) {
                  if (var1.isInterface() && !var0.getSort().isImplemented()) {
                     var8 = var0;
                  } else {
                     var8 = new AccessBridgeWrapper(var0, var1, var2, var5, var4);
                  }
               }

               return (Record)var8;
            }

            public void apply(ClassVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
               this.delegate.apply(var1, var2, var3);
               Iterator var5 = this.bridgeTypes.iterator();

               while(var5.hasNext()) {
                  MethodDescription.TypeToken var4 = (MethodDescription.TypeToken)var5.next();
                  AccessorBridge var9 = new AccessorBridge(this.bridgeTarget, var4, this.instrumentedType);
                  BridgeTarget var10 = new BridgeTarget(this.bridgeTarget, this.instrumentedType);
                  MethodVisitor var6 = var1.visitMethod(var9.getActualModifiers(true, this.getVisibility()), var9.getInternalName(), var9.getDescriptor(), MethodDescription.NON_GENERIC_SIGNATURE, var9.getExceptionTypes().asErasures().toInternalNames());
                  if (var6 != null) {
                     this.attributeAppender.apply(var6, var9, var3.on(this.instrumentedType));
                     var6.visitCode();
                     StackManipulation var7 = MethodVariableAccess.allArgumentsOf(var9).asBridgeOf(var10).prependThisReference();
                     StackManipulation var8 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var10).virtual(this.instrumentedType);
                     Object var11;
                     if (var10.getReturnType().asErasure().isAssignableTo(var9.getReturnType().asErasure())) {
                        var11 = StackManipulation.Trivial.INSTANCE;
                     } else {
                        var11 = TypeCasting.to(var9.getReturnType().asErasure());
                     }

                     ByteCodeAppender.Size var12 = (new ByteCodeAppender.Simple(new StackManipulation[]{var7, var8, (StackManipulation)var11, MethodReturn.of(var9.getReturnType())})).apply(var6, var2, var9);
                     var6.visitMaxs(var12.getOperandStackSize(), var12.getLocalVariableSize());
                     var6.visitEnd();
                  }
               }

            }

            public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
               this.delegate.applyAttributes(var1, var2);
            }

            public void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
               this.delegate.applyBody(var1, var2, var3);
            }

            public ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2) {
               return this.delegate.applyCode(var1, var2);
            }

            public void applyHead(MethodVisitor var1) {
               this.delegate.applyHead(var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Record var2 = this.delegate;
                  AccessBridgeWrapper var3 = (AccessBridgeWrapper)var1;
                  if (!var2.equals(var3.delegate)) {
                     return false;
                  } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                     return false;
                  } else if (!this.bridgeTarget.equals(var3.bridgeTarget)) {
                     return false;
                  } else if (!this.bridgeTypes.equals(var3.bridgeTypes)) {
                     return false;
                  } else {
                     return this.attributeAppender.equals(var3.attributeAppender);
                  }
               }
            }

            public MethodDescription getMethod() {
               return this.bridgeTarget;
            }

            public Sort getSort() {
               return this.delegate.getSort();
            }

            public Visibility getVisibility() {
               return this.delegate.getVisibility();
            }

            public int hashCode() {
               return ((((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.bridgeTarget.hashCode()) * 31 + this.bridgeTypes.hashCode()) * 31 + this.attributeAppender.hashCode();
            }

            public Record prepend(ByteCodeAppender var1) {
               return new AccessBridgeWrapper(this.delegate.prepend(var1), this.instrumentedType, this.bridgeTarget, this.bridgeTypes, this.attributeAppender);
            }

            protected static class AccessorBridge extends MethodDescription.InDefinedShape.AbstractBase {
               private final MethodDescription bridgeTarget;
               private final MethodDescription.TypeToken bridgeType;
               private final TypeDescription instrumentedType;

               protected AccessorBridge(MethodDescription var1, MethodDescription.TypeToken var2, TypeDescription var3) {
                  this.bridgeTarget = var1;
                  this.bridgeType = var2;
                  this.instrumentedType = var3;
               }

               public AnnotationList getDeclaredAnnotations() {
                  return new AnnotationList.Empty();
               }

               @Nonnull
               public TypeDescription getDeclaringType() {
                  return this.instrumentedType;
               }

               @MaybeNull
               public AnnotationValue<?, ?> getDefaultValue() {
                  return AnnotationValue.UNDEFINED;
               }

               public TypeList.Generic getExceptionTypes() {
                  return this.bridgeTarget.getExceptionTypes().accept(TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
               }

               public String getInternalName() {
                  return this.bridgeTarget.getInternalName();
               }

               public int getModifiers() {
                  return (this.bridgeTarget.getModifiers() | 64 | 4096) & -1281;
               }

               public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                  return new ParameterList.Explicit.ForTypes(this, this.bridgeType.getParameterTypes());
               }

               public TypeDescription.Generic getReturnType() {
                  return this.bridgeType.getReturnType().asGenericType();
               }

               public TypeList.Generic getTypeVariables() {
                  return new TypeList.Generic.Empty();
               }
            }

            protected static class BridgeTarget extends MethodDescription.InDefinedShape.AbstractBase {
               private final MethodDescription bridgeTarget;
               private final TypeDescription instrumentedType;

               protected BridgeTarget(MethodDescription var1, TypeDescription var2) {
                  this.bridgeTarget = var1;
                  this.instrumentedType = var2;
               }

               public AnnotationList getDeclaredAnnotations() {
                  return this.bridgeTarget.getDeclaredAnnotations();
               }

               @Nonnull
               public TypeDescription getDeclaringType() {
                  return this.instrumentedType;
               }

               @MaybeNull
               public AnnotationValue<?, ?> getDefaultValue() {
                  return this.bridgeTarget.getDefaultValue();
               }

               public TypeList.Generic getExceptionTypes() {
                  return this.bridgeTarget.getExceptionTypes();
               }

               public String getInternalName() {
                  return this.bridgeTarget.getInternalName();
               }

               public int getModifiers() {
                  return this.bridgeTarget.getModifiers();
               }

               public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                  return new ParameterList.ForTokens(this, this.bridgeTarget.getParameters().asTokenList(ElementMatchers.is((Object)this.instrumentedType)));
               }

               public TypeDescription.Generic getReturnType() {
                  return this.bridgeTarget.getReturnType();
               }

               public TypeList.Generic getTypeVariables() {
                  return this.bridgeTarget.getTypeVariables();
               }
            }
         }

         public abstract static class ForDefinedMethod implements Record {
            public void apply(ClassVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
               MethodVisitor var6 = var1.visitMethod(this.getMethod().getActualModifiers(this.getSort().isImplemented(), this.getVisibility()), this.getMethod().getInternalName(), this.getMethod().getDescriptor(), this.getMethod().getGenericSignature(), this.getMethod().getExceptionTypes().asErasures().toInternalNames());
               if (var6 != null) {
                  ParameterList var4 = this.getMethod().getParameters();
                  if (var4.hasExplicitMetaData()) {
                     Iterator var7 = var4.iterator();

                     while(var7.hasNext()) {
                        ParameterDescription var5 = (ParameterDescription)var7.next();
                        var6.visitParameter(var5.getName(), var5.getModifiers());
                     }
                  }

                  this.applyHead(var6);
                  this.applyBody(var6, var2, var3);
                  var6.visitEnd();
               }

            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class OfVisibilityBridge extends ForDefinedMethod implements ByteCodeAppender {
               private final MethodAttributeAppender attributeAppender;
               private final MethodDescription bridgeTarget;
               private final TypeDescription bridgeType;
               private final MethodDescription visibilityBridge;

               protected OfVisibilityBridge(MethodDescription var1, MethodDescription var2, TypeDescription var3, MethodAttributeAppender var4) {
                  this.visibilityBridge = var1;
                  this.bridgeTarget = var2;
                  this.bridgeType = var3;
                  this.attributeAppender = var4;
               }

               public static Record of(TypeDescription var0, MethodDescription var1, MethodAttributeAppender var2) {
                  boolean var3 = var1.isDefaultMethod();
                  TypeDescription var4 = null;
                  TypeDescription var5 = null;
                  if (var3) {
                     TypeDescription var7 = var1.getDeclaringType().asErasure();
                     Iterator var6 = ((TypeList)var0.getInterfaces().asErasures().filter(ElementMatchers.isSubTypeOf(var7))).iterator();

                     label26:
                     while(true) {
                        do {
                           var4 = var5;
                           if (!var6.hasNext()) {
                              break label26;
                           }

                           var4 = (TypeDescription)var6.next();
                        } while(var5 != null && !var7.isAssignableTo(var5.asErasure()));

                        var5 = var4;
                     }
                  }

                  Object var9 = var4;
                  if (var4 == null) {
                     TypeDescription.Generic var8 = var0.getSuperClass();
                     var9 = var8;
                     if (var8 == null) {
                        var9 = TypeDescription.ForLoadedType.of(Object.class);
                     }
                  }

                  return new OfVisibilityBridge(new VisibilityBridge(var0, var1), var1, ((TypeDefinition)var9).asErasure(), var2);
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  return (new ByteCodeAppender.Simple(new StackManipulation[]{MethodVariableAccess.allArgumentsOf(var3).prependThisReference(), MethodInvocation.invoke(this.bridgeTarget).special(this.bridgeType), MethodReturn.of(var3.getReturnType())})).apply(var1, var2, var3);
               }

               public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
                  MethodAttributeAppender var3 = this.attributeAppender;
                  MethodDescription var4 = this.visibilityBridge;
                  var3.apply(var1, var4, var2.on(var4));
               }

               public void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
                  this.applyAttributes(var1, var3);
                  var1.visitCode();
                  ByteCodeAppender.Size var4 = this.applyCode(var1, var2);
                  var1.visitMaxs(var4.getOperandStackSize(), var4.getLocalVariableSize());
               }

               public ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2) {
                  return this.apply(var1, var2, this.visibilityBridge);
               }

               public void applyHead(MethodVisitor var1) {
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription var2 = this.visibilityBridge;
                     OfVisibilityBridge var3 = (OfVisibilityBridge)var1;
                     if (!var2.equals(var3.visibilityBridge)) {
                        return false;
                     } else if (!this.bridgeTarget.equals(var3.bridgeTarget)) {
                        return false;
                     } else if (!this.bridgeType.equals(var3.bridgeType)) {
                        return false;
                     } else {
                        return this.attributeAppender.equals(var3.attributeAppender);
                     }
                  }
               }

               public MethodDescription getMethod() {
                  return this.visibilityBridge;
               }

               public Sort getSort() {
                  return TypeWriter.MethodPool.Record.Sort.IMPLEMENTED;
               }

               public Visibility getVisibility() {
                  return this.bridgeTarget.getVisibility();
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.visibilityBridge.hashCode()) * 31 + this.bridgeTarget.hashCode()) * 31 + this.bridgeType.hashCode()) * 31 + this.attributeAppender.hashCode();
               }

               public Record prepend(ByteCodeAppender var1) {
                  return new WithBody(this.visibilityBridge, new ByteCodeAppender.Compound(new ByteCodeAppender[]{this, var1}), this.attributeAppender, this.bridgeTarget.getVisibility());
               }

               protected static class VisibilityBridge extends MethodDescription.InDefinedShape.AbstractBase {
                  private final MethodDescription bridgeTarget;
                  private final TypeDescription instrumentedType;

                  protected VisibilityBridge(TypeDescription var1, MethodDescription var2) {
                     this.instrumentedType = var1;
                     this.bridgeTarget = var2;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return this.bridgeTarget.getDeclaredAnnotations();
                  }

                  @Nonnull
                  public TypeDescription getDeclaringType() {
                     return this.instrumentedType;
                  }

                  @MaybeNull
                  public AnnotationValue<?, ?> getDefaultValue() {
                     return AnnotationValue.UNDEFINED;
                  }

                  public TypeList.Generic getExceptionTypes() {
                     return this.bridgeTarget.getExceptionTypes().asRawTypes();
                  }

                  public String getInternalName() {
                     return this.bridgeTarget.getName();
                  }

                  public int getModifiers() {
                     return (this.bridgeTarget.getModifiers() | 4096 | 64) & -257;
                  }

                  public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
                     return new ParameterList.Explicit.ForTypes(this, this.bridgeTarget.getParameters().asTypeList().asRawTypes());
                  }

                  public TypeDescription.Generic getReturnType() {
                     return this.bridgeTarget.getReturnType().asRawType();
                  }

                  public TypeList.Generic getTypeVariables() {
                     return new TypeList.Generic.Empty();
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithAnnotationDefaultValue extends ForDefinedMethod {
               private final AnnotationValue<?, ?> annotationValue;
               private final MethodAttributeAppender methodAttributeAppender;
               private final MethodDescription methodDescription;

               public WithAnnotationDefaultValue(MethodDescription var1, AnnotationValue<?, ?> var2, MethodAttributeAppender var3) {
                  this.methodDescription = var1;
                  this.annotationValue = var2;
                  this.methodAttributeAppender = var3;
               }

               public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot apply attributes for default value on ");
                  var3.append(this.methodDescription);
                  throw new IllegalStateException(var3.toString());
               }

               public void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
                  MethodAttributeAppender var5 = this.methodAttributeAppender;
                  MethodDescription var4 = this.methodDescription;
                  var5.apply(var1, var4, var3.on(var4));
               }

               public ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot apply code for default value on ");
                  var3.append(this.methodDescription);
                  throw new IllegalStateException(var3.toString());
               }

               public void applyHead(MethodVisitor var1) {
                  if (this.methodDescription.isDefaultValue(this.annotationValue)) {
                     AnnotationVisitor var3 = var1.visitAnnotationDefault();
                     AnnotationAppender.Default.apply(var3, this.methodDescription.getReturnType().asErasure(), AnnotationAppender.NO_NAME, this.annotationValue.resolve());
                     var3.visitEnd();
                  } else {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Cannot set ");
                     var2.append(this.annotationValue);
                     var2.append(" as default for ");
                     var2.append(this.methodDescription);
                     throw new IllegalStateException(var2.toString());
                  }
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription var2 = this.methodDescription;
                     WithAnnotationDefaultValue var3 = (WithAnnotationDefaultValue)var1;
                     if (!var2.equals(var3.methodDescription)) {
                        return false;
                     } else if (!this.annotationValue.equals(var3.annotationValue)) {
                        return false;
                     } else {
                        return this.methodAttributeAppender.equals(var3.methodAttributeAppender);
                     }
                  }
               }

               public MethodDescription getMethod() {
                  return this.methodDescription;
               }

               public Sort getSort() {
                  return TypeWriter.MethodPool.Record.Sort.DEFINED;
               }

               public Visibility getVisibility() {
                  return this.methodDescription.getVisibility();
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.annotationValue.hashCode()) * 31 + this.methodAttributeAppender.hashCode();
               }

               public Record prepend(ByteCodeAppender var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot prepend code for default value on ");
                  var2.append(this.methodDescription);
                  throw new IllegalStateException(var2.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithBody extends ForDefinedMethod {
               private final ByteCodeAppender byteCodeAppender;
               private final MethodAttributeAppender methodAttributeAppender;
               private final MethodDescription methodDescription;
               private final Visibility visibility;

               public WithBody(MethodDescription var1, ByteCodeAppender var2) {
                  this(var1, var2, MethodAttributeAppender.NoOp.INSTANCE, var1.getVisibility());
               }

               public WithBody(MethodDescription var1, ByteCodeAppender var2, MethodAttributeAppender var3, Visibility var4) {
                  this.methodDescription = var1;
                  this.byteCodeAppender = var2;
                  this.methodAttributeAppender = var3;
                  this.visibility = var4;
               }

               public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
                  MethodAttributeAppender var4 = this.methodAttributeAppender;
                  MethodDescription var3 = this.methodDescription;
                  var4.apply(var1, var3, var2.on(var3));
               }

               public void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
                  this.applyAttributes(var1, var3);
                  var1.visitCode();
                  ByteCodeAppender.Size var4 = this.applyCode(var1, var2);
                  var1.visitMaxs(var4.getOperandStackSize(), var4.getLocalVariableSize());
               }

               public ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2) {
                  return this.byteCodeAppender.apply(var1, var2, this.methodDescription);
               }

               public void applyHead(MethodVisitor var1) {
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Visibility var2 = this.visibility;
                     WithBody var3 = (WithBody)var1;
                     if (!var2.equals(var3.visibility)) {
                        return false;
                     } else if (!this.methodDescription.equals(var3.methodDescription)) {
                        return false;
                     } else if (!this.byteCodeAppender.equals(var3.byteCodeAppender)) {
                        return false;
                     } else {
                        return this.methodAttributeAppender.equals(var3.methodAttributeAppender);
                     }
                  }
               }

               public MethodDescription getMethod() {
                  return this.methodDescription;
               }

               public Sort getSort() {
                  return TypeWriter.MethodPool.Record.Sort.IMPLEMENTED;
               }

               public Visibility getVisibility() {
                  return this.visibility;
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.byteCodeAppender.hashCode()) * 31 + this.methodAttributeAppender.hashCode()) * 31 + this.visibility.hashCode();
               }

               public Record prepend(ByteCodeAppender var1) {
                  return new WithBody(this.methodDescription, new ByteCodeAppender.Compound(new ByteCodeAppender[]{var1, this.byteCodeAppender}), this.methodAttributeAppender, this.visibility);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithoutBody extends ForDefinedMethod {
               private final MethodAttributeAppender methodAttributeAppender;
               private final MethodDescription methodDescription;
               private final Visibility visibility;

               public WithoutBody(MethodDescription var1, MethodAttributeAppender var2, Visibility var3) {
                  this.methodDescription = var1;
                  this.methodAttributeAppender = var2;
                  this.visibility = var3;
               }

               public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
                  MethodAttributeAppender var3 = this.methodAttributeAppender;
                  MethodDescription var4 = this.methodDescription;
                  var3.apply(var1, var4, var2.on(var4));
               }

               public void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
                  this.applyAttributes(var1, var3);
               }

               public ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot apply code for abstract method on ");
                  var3.append(this.methodDescription);
                  throw new IllegalStateException(var3.toString());
               }

               public void applyHead(MethodVisitor var1) {
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Visibility var2 = this.visibility;
                     WithoutBody var3 = (WithoutBody)var1;
                     if (!var2.equals(var3.visibility)) {
                        return false;
                     } else if (!this.methodDescription.equals(var3.methodDescription)) {
                        return false;
                     } else {
                        return this.methodAttributeAppender.equals(var3.methodAttributeAppender);
                     }
                  }
               }

               public MethodDescription getMethod() {
                  return this.methodDescription;
               }

               public Sort getSort() {
                  return TypeWriter.MethodPool.Record.Sort.DEFINED;
               }

               public Visibility getVisibility() {
                  return this.visibility;
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.methodAttributeAppender.hashCode()) * 31 + this.visibility.hashCode();
               }

               public Record prepend(ByteCodeAppender var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot prepend code for abstract method on ");
                  var2.append(this.methodDescription);
                  throw new IllegalStateException(var2.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForNonImplementedMethod implements Record {
            private final MethodDescription methodDescription;

            public ForNonImplementedMethod(MethodDescription var1) {
               this.methodDescription = var1;
            }

            public void apply(ClassVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
            }

            public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
            }

            public void applyBody(MethodVisitor var1, Implementation.Context var2, AnnotationValueFilter.Factory var3) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Cannot apply body for non-implemented method on ");
               var4.append(this.methodDescription);
               throw new IllegalStateException(var4.toString());
            }

            public ByteCodeAppender.Size applyCode(MethodVisitor var1, Implementation.Context var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot apply code for non-implemented method on ");
               var3.append(this.methodDescription);
               throw new IllegalStateException(var3.toString());
            }

            public void applyHead(MethodVisitor var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot apply head for non-implemented method on ");
               var2.append(this.methodDescription);
               throw new IllegalStateException(var2.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.methodDescription.equals(((ForNonImplementedMethod)var1).methodDescription);
               }
            }

            public MethodDescription getMethod() {
               return this.methodDescription;
            }

            public Sort getSort() {
               return TypeWriter.MethodPool.Record.Sort.SKIPPED;
            }

            public Visibility getVisibility() {
               return this.methodDescription.getVisibility();
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
            }

            public Record prepend(ByteCodeAppender var1) {
               return new ForDefinedMethod.WithBody(this.methodDescription, new ByteCodeAppender.Compound(new ByteCodeAppender[]{var1, new ByteCodeAppender.Simple(new StackManipulation[]{DefaultValue.of(this.methodDescription.getReturnType()), MethodReturn.of(this.methodDescription.getReturnType())})}));
            }
         }

         public static enum Sort {
            private static final Sort[] $VALUES;
            DEFINED,
            IMPLEMENTED,
            SKIPPED;

            private final boolean define;
            private final boolean implement;

            static {
               Sort var2 = new Sort("SKIPPED", 0, false, false);
               SKIPPED = var2;
               Sort var0 = new Sort("DEFINED", 1, true, false);
               DEFINED = var0;
               Sort var1 = new Sort("IMPLEMENTED", 2, true, true);
               IMPLEMENTED = var1;
               $VALUES = new Sort[]{var2, var0, var1};
            }

            private Sort(boolean var3, boolean var4) {
               this.define = var3;
               this.implement = var4;
            }

            public boolean isDefined() {
               return this.define;
            }

            public boolean isImplemented() {
               return this.implement;
            }
         }
      }
   }

   public interface RecordComponentPool {
      Record target(RecordComponentDescription var1);

      public static enum Disabled implements RecordComponentPool {
         private static final Disabled[] $VALUES;
         INSTANCE;

         static {
            Disabled var0 = new Disabled("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Disabled[]{var0};
         }

         public Record target(RecordComponentDescription var1) {
            throw new IllegalStateException("Cannot look up record component from disabled pool");
         }
      }

      public interface Record {
         void apply(ClassVisitor var1, AnnotationValueFilter.Factory var2);

         void apply(RecordComponentVisitor var1, AnnotationValueFilter.Factory var2);

         RecordComponentDescription getRecordComponent();

         RecordComponentAttributeAppender getRecordComponentAppender();

         boolean isImplicit();

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForExplicitRecordComponent implements Record {
            private final RecordComponentAttributeAppender attributeAppender;
            private final RecordComponentDescription recordComponentDescription;

            public ForExplicitRecordComponent(RecordComponentAttributeAppender var1, RecordComponentDescription var2) {
               this.attributeAppender = var1;
               this.recordComponentDescription = var2;
            }

            public void apply(ClassVisitor var1, AnnotationValueFilter.Factory var2) {
               RecordComponentVisitor var3 = var1.visitRecordComponent(this.recordComponentDescription.getActualName(), this.recordComponentDescription.getDescriptor(), this.recordComponentDescription.getGenericSignature());
               if (var3 != null) {
                  RecordComponentAttributeAppender var4 = this.attributeAppender;
                  RecordComponentDescription var5 = this.recordComponentDescription;
                  var4.apply(var3, var5, var2.on(var5));
                  var3.visitEnd();
               }

            }

            public void apply(RecordComponentVisitor var1, AnnotationValueFilter.Factory var2) {
               RecordComponentAttributeAppender var3 = this.attributeAppender;
               RecordComponentDescription var4 = this.recordComponentDescription;
               var3.apply(var1, var4, var2.on(var4));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  RecordComponentAttributeAppender var2 = this.attributeAppender;
                  ForExplicitRecordComponent var3 = (ForExplicitRecordComponent)var1;
                  if (!var2.equals(var3.attributeAppender)) {
                     return false;
                  } else {
                     return this.recordComponentDescription.equals(var3.recordComponentDescription);
                  }
               }
            }

            public RecordComponentDescription getRecordComponent() {
               return this.recordComponentDescription;
            }

            public RecordComponentAttributeAppender getRecordComponentAppender() {
               return this.attributeAppender;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.attributeAppender.hashCode()) * 31 + this.recordComponentDescription.hashCode();
            }

            public boolean isImplicit() {
               return false;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForImplicitRecordComponent implements Record {
            private final RecordComponentDescription recordComponentDescription;

            public ForImplicitRecordComponent(RecordComponentDescription var1) {
               this.recordComponentDescription = var1;
            }

            public void apply(ClassVisitor var1, AnnotationValueFilter.Factory var2) {
               RecordComponentVisitor var5 = var1.visitRecordComponent(this.recordComponentDescription.getActualName(), this.recordComponentDescription.getDescriptor(), this.recordComponentDescription.getGenericSignature());
               if (var5 != null) {
                  RecordComponentAttributeAppender.ForInstrumentedRecordComponent var3 = RecordComponentAttributeAppender.ForInstrumentedRecordComponent.INSTANCE;
                  RecordComponentDescription var4 = this.recordComponentDescription;
                  var3.apply(var5, var4, var2.on(var4));
                  var5.visitEnd();
               }

            }

            public void apply(RecordComponentVisitor var1, AnnotationValueFilter.Factory var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("An implicit field record is not intended for partial application: ");
               var3.append(this);
               throw new IllegalStateException(var3.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.recordComponentDescription.equals(((ForImplicitRecordComponent)var1).recordComponentDescription);
               }
            }

            public RecordComponentDescription getRecordComponent() {
               return this.recordComponentDescription;
            }

            public RecordComponentAttributeAppender getRecordComponentAppender() {
               StringBuilder var1 = new StringBuilder();
               var1.append("An implicit field record does not expose a field appender: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.recordComponentDescription.hashCode();
            }

            public boolean isImplicit() {
               return true;
            }
         }
      }
   }
}
