package net.bytebuddy.implementation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nonnull;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.TypeInitializer;
import net.bytebuddy.dynamic.scaffold.TypeWriter;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface Implementation extends InstrumentedType.Prepareable {
   ByteCodeAppender appender(Target var1);

   public interface Composable extends Implementation {
      Composable andThen(Composable var1);

      Implementation andThen(Implementation var1);
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements Implementation {
      private final List<Implementation> implementations;

      public Compound(List<? extends Implementation> var1) {
         this.implementations = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            Implementation var3 = (Implementation)var2.next();
            if (var3 instanceof Composable) {
               var1 = this.implementations;
               Composable var4 = (Composable)var3;
               var1.addAll(var4.implementations);
               this.implementations.add(var4.composable);
            } else if (var3 instanceof Compound) {
               this.implementations.addAll(((Compound)var3).implementations);
            } else {
               this.implementations.add(var3);
            }
         }

      }

      public Compound(Implementation... var1) {
         this(Arrays.asList(var1));
      }

      public ByteCodeAppender appender(Target var1) {
         ByteCodeAppender[] var4 = new ByteCodeAppender[this.implementations.size()];
         Iterator var3 = this.implementations.iterator();

         for(int var2 = 0; var3.hasNext(); ++var2) {
            var4[var2] = ((Implementation)var3.next()).appender(var1);
         }

         return new ByteCodeAppender.Compound(var4);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.implementations.equals(((Compound)var1).implementations);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.implementations.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         for(Iterator var2 = this.implementations.iterator(); var2.hasNext(); var1 = ((Implementation)var2.next()).prepare(var1)) {
         }

         return var1;
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Composable implements Composable {
         private final Composable composable;
         private final List<Implementation> implementations;

         public Composable(List<? extends Implementation> var1, Composable var2) {
            this.implementations = new ArrayList();
            Iterator var5 = var1.iterator();

            while(var5.hasNext()) {
               Implementation var4 = (Implementation)var5.next();
               if (var4 instanceof Composable) {
                  List var3 = this.implementations;
                  Composable var7 = (Composable)var4;
                  var3.addAll(var7.implementations);
                  this.implementations.add(var7.composable);
               } else if (var4 instanceof Compound) {
                  this.implementations.addAll(((Compound)var4).implementations);
               } else {
                  this.implementations.add(var4);
               }
            }

            if (var2 instanceof Composable) {
               var1 = this.implementations;
               Composable var6 = (Composable)var2;
               var1.addAll(var6.implementations);
               this.composable = var6.composable;
            } else {
               this.composable = var2;
            }

         }

         public Composable(Implementation var1, Composable var2) {
            this(Collections.singletonList(var1), var2);
         }

         public Composable andThen(Composable var1) {
            return new Composable(this.implementations, this.composable.andThen(var1));
         }

         public Implementation andThen(Implementation var1) {
            return new Compound(CompoundList.of((List)this.implementations, (Object)this.composable.andThen(var1)));
         }

         public ByteCodeAppender appender(Target var1) {
            ByteCodeAppender[] var4 = new ByteCodeAppender[this.implementations.size() + 1];
            Iterator var3 = this.implementations.iterator();

            int var2;
            for(var2 = 0; var3.hasNext(); ++var2) {
               var4[var2] = ((Implementation)var3.next()).appender(var1);
            }

            var4[var2] = this.composable.appender(var1);
            return new ByteCodeAppender.Compound(var4);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Composable var2 = this.composable;
               Composable var3 = (Composable)var1;
               if (!var2.equals(var3.composable)) {
                  return false;
               } else {
                  return this.implementations.equals(var3.implementations);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.composable.hashCode()) * 31 + this.implementations.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            for(Iterator var2 = this.implementations.iterator(); var2.hasNext(); var1 = ((Implementation)var2.next()).prepare(var1)) {
            }

            return this.composable.prepare(var1);
         }
      }
   }

   public interface Context extends MethodAccessorFactory {
      FieldDescription.InDefinedShape cache(StackManipulation var1, TypeDescription var2);

      ClassFileVersion getClassFileVersion();

      FrameGeneration getFrameGeneration();

      TypeDescription getInstrumentedType();

      TypeDescription register(AuxiliaryType var1);

      public static class Default extends ExtractableView.AbstractBase {
         public static final String ACCESSOR_METHOD_SUFFIX = "accessor";
         public static final String FIELD_CACHE_PREFIX = "cachedValue";
         private final ClassFileVersion auxiliaryClassFileVersion;
         private final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
         private final Map<AuxiliaryType, DynamicType> auxiliaryTypes;
         private boolean fieldCacheCanAppendEntries;
         private final Map<SpecialMethodInvocation, DelegationRecord> registeredAccessorMethods;
         private final Map<FieldCacheEntry, FieldDescription.InDefinedShape> registeredFieldCacheEntries;
         private final Set<FieldDescription.InDefinedShape> registeredFieldCacheFields;
         private final Map<FieldDescription, DelegationRecord> registeredGetters;
         private final Map<FieldDescription, DelegationRecord> registeredSetters;
         private final String suffix;
         private final TypeInitializer typeInitializer;

         protected Default(TypeDescription var1, ClassFileVersion var2, AuxiliaryType.NamingStrategy var3, TypeInitializer var4, ClassFileVersion var5, FrameGeneration var6, String var7) {
            super(var1, var2, var6);
            this.auxiliaryTypeNamingStrategy = var3;
            this.typeInitializer = var4;
            this.auxiliaryClassFileVersion = var5;
            this.suffix = var7;
            this.registeredAccessorMethods = new HashMap();
            this.registeredGetters = new HashMap();
            this.registeredSetters = new HashMap();
            this.auxiliaryTypes = new HashMap();
            this.registeredFieldCacheEntries = new HashMap();
            this.registeredFieldCacheFields = new HashSet();
            this.fieldCacheCanAppendEntries = true;
         }

         public FieldDescription.InDefinedShape cache(StackManipulation var1, TypeDescription var2) {
            FieldCacheEntry var4 = new FieldCacheEntry(var1, var2);
            FieldDescription.InDefinedShape var5 = (FieldDescription.InDefinedShape)this.registeredFieldCacheEntries.get(var4);
            if (var5 != null) {
               return var5;
            } else if (!this.fieldCacheCanAppendEntries) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cached values cannot be registered after defining the type initializer for ");
               var7.append(this.instrumentedType);
               throw new IllegalStateException(var7.toString());
            } else {
               int var3 = var1.hashCode();

               while(true) {
                  CacheValueField var6 = new CacheValueField(this.instrumentedType, var2.asGenericType(), this.suffix, var3);
                  if (this.registeredFieldCacheFields.add(var6)) {
                     this.registeredFieldCacheEntries.put(var4, var6);
                     return var6;
                  }

                  ++var3;
               }
            }
         }

         public void drain(TypeInitializer.Drain var1, ClassVisitor var2, AnnotationValueFilter.Factory var3) {
            this.fieldCacheCanAppendEntries = false;
            TypeInitializer var4 = this.typeInitializer;
            Iterator var5 = this.registeredFieldCacheEntries.entrySet().iterator();

            while(var5.hasNext()) {
               Map.Entry var7 = (Map.Entry)var5.next();
               FieldVisitor var6 = var2.visitField(((FieldDescription.InDefinedShape)var7.getValue()).getModifiers(), ((FieldDescription.InDefinedShape)var7.getValue()).getInternalName(), ((FieldDescription.InDefinedShape)var7.getValue()).getDescriptor(), ((FieldDescription.InDefinedShape)var7.getValue()).getGenericSignature(), FieldDescription.NO_DEFAULT_VALUE);
               if (var6 != null) {
                  var6.visitEnd();
                  var4 = var4.expandWith(((FieldCacheEntry)var7.getKey()).storeIn((FieldDescription)var7.getValue()));
               }
            }

            var1.apply(var2, var4, this);
            Iterator var8 = this.registeredAccessorMethods.values().iterator();

            while(var8.hasNext()) {
               ((TypeWriter.MethodPool.Record)var8.next()).apply(var2, this, var3);
            }

            var8 = this.registeredGetters.values().iterator();

            while(var8.hasNext()) {
               ((TypeWriter.MethodPool.Record)var8.next()).apply(var2, this, var3);
            }

            var8 = this.registeredSetters.values().iterator();

            while(var8.hasNext()) {
               ((TypeWriter.MethodPool.Record)var8.next()).apply(var2, this, var3);
            }

         }

         public List<DynamicType> getAuxiliaryTypes() {
            return new ArrayList(this.auxiliaryTypes.values());
         }

         public boolean isEnabled() {
            return true;
         }

         public TypeDescription register(AuxiliaryType var1) {
            DynamicType var3 = (DynamicType)this.auxiliaryTypes.get(var1);
            DynamicType var2 = var3;
            if (var3 == null) {
               var2 = var1.make(this.auxiliaryTypeNamingStrategy.name(this.instrumentedType, var1), this.auxiliaryClassFileVersion, this);
               this.auxiliaryTypes.put(var1, var2);
            }

            return var2.getTypeDescription();
         }

         public MethodDescription.InDefinedShape registerAccessorFor(SpecialMethodInvocation var1, MethodAccessorFactory.AccessType var2) {
            DelegationRecord var3 = (DelegationRecord)this.registeredAccessorMethods.get(var1);
            Object var4;
            if (var3 == null) {
               var4 = new AccessorMethodDelegation(this.instrumentedType, this.suffix, var2, var1);
            } else {
               var4 = var3.with(var2);
            }

            this.registeredAccessorMethods.put(var1, var4);
            return ((DelegationRecord)var4).getMethod();
         }

         public MethodDescription.InDefinedShape registerGetterFor(FieldDescription var1, MethodAccessorFactory.AccessType var2) {
            DelegationRecord var3 = (DelegationRecord)this.registeredGetters.get(var1);
            Object var4;
            if (var3 == null) {
               var4 = new FieldGetterDelegation(this.instrumentedType, this.suffix, var2, var1);
            } else {
               var4 = var3.with(var2);
            }

            this.registeredGetters.put(var1, var4);
            return ((DelegationRecord)var4).getMethod();
         }

         public MethodDescription.InDefinedShape registerSetterFor(FieldDescription var1, MethodAccessorFactory.AccessType var2) {
            DelegationRecord var3 = (DelegationRecord)this.registeredSetters.get(var1);
            Object var4;
            if (var3 == null) {
               var4 = new FieldSetterDelegation(this.instrumentedType, this.suffix, var2, var1);
            } else {
               var4 = var3.with(var2);
            }

            this.registeredSetters.put(var1, var4);
            return ((DelegationRecord)var4).getMethod();
         }

         protected abstract static class AbstractPropertyAccessorMethod extends MethodDescription.InDefinedShape.AbstractBase {
            protected abstract int getBaseModifiers();

            public int getModifiers() {
               int var2 = this.getBaseModifiers();
               byte var1;
               if (this.getDeclaringType().isInterface()) {
                  var1 = 1;
               } else {
                  var1 = 16;
               }

               return var2 | 4096 | var1;
            }
         }

         protected static class AccessorMethod extends AbstractPropertyAccessorMethod {
            private final TypeDescription instrumentedType;
            private final MethodDescription methodDescription;
            private final String name;

            protected AccessorMethod(TypeDescription var1, MethodDescription var2, TypeDescription var3, String var4) {
               this.instrumentedType = var1;
               this.methodDescription = var2;
               StringBuilder var5 = new StringBuilder();
               var5.append(var2.getInternalName());
               var5.append("$");
               var5.append("accessor");
               var5.append("$");
               var5.append(var4);
               String var7;
               if (var3.isInterface()) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("$");
                  var6.append(RandomString.hashOf(var3.hashCode()));
                  var7 = var6.toString();
               } else {
                  var7 = "";
               }

               var5.append(var7);
               this.name = var5.toString();
            }

            protected int getBaseModifiers() {
               byte var1;
               if (this.methodDescription.isStatic()) {
                  var1 = 8;
               } else {
                  var1 = 0;
               }

               return var1;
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
               return this.methodDescription.getExceptionTypes().asRawTypes();
            }

            public String getInternalName() {
               return this.name;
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

         @HashCodeAndEqualsPlugin.Enhance
         protected static class AccessorMethodDelegation extends DelegationRecord {
            private final StackManipulation accessorMethodInvocation;

            private AccessorMethodDelegation(MethodDescription.InDefinedShape var1, Visibility var2, StackManipulation var3) {
               super(var1, var2);
               this.accessorMethodInvocation = var3;
            }

            protected AccessorMethodDelegation(TypeDescription var1, String var2, MethodAccessorFactory.AccessType var3, SpecialMethodInvocation var4) {
               this(new AccessorMethod(var1, var4.getMethodDescription(), var4.getTypeDescription(), var2), var3.getVisibility(), var4);
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Context var2, MethodDescription var3) {
               return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.allArgumentsOf(var3).prependThisReference(), this.accessorMethodInvocation, MethodReturn.of(var3.getReturnType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
                  return this.accessorMethodInvocation.equals(((AccessorMethodDelegation)var1).accessorMethodInvocation);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.accessorMethodInvocation.hashCode();
            }

            protected DelegationRecord with(MethodAccessorFactory.AccessType var1) {
               return new AccessorMethodDelegation(this.methodDescription, this.visibility.expandTo(var1.getVisibility()), this.accessorMethodInvocation);
            }
         }

         protected static class CacheValueField extends FieldDescription.InDefinedShape.AbstractBase {
            private final TypeDescription.Generic fieldType;
            private final TypeDescription instrumentedType;
            private final String name;

            protected CacheValueField(TypeDescription var1, TypeDescription.Generic var2, String var3, int var4) {
               this.instrumentedType = var1;
               this.fieldType = var2;
               StringBuilder var5 = new StringBuilder();
               var5.append("cachedValue$");
               var5.append(var3);
               var5.append("$");
               var5.append(RandomString.hashOf(var4));
               this.name = var5.toString();
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            @Nonnull
            public TypeDescription getDeclaringType() {
               return this.instrumentedType;
            }

            public int getModifiers() {
               byte var1;
               if (this.instrumentedType.isInterface()) {
                  var1 = 1;
               } else {
                  var1 = 2;
               }

               return var1 | 4120;
            }

            public String getName() {
               return this.name;
            }

            public TypeDescription.Generic getType() {
               return this.fieldType;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected abstract static class DelegationRecord extends TypeWriter.MethodPool.Record.ForDefinedMethod implements ByteCodeAppender {
            protected final MethodDescription.InDefinedShape methodDescription;
            protected final Visibility visibility;

            protected DelegationRecord(MethodDescription.InDefinedShape var1, Visibility var2) {
               this.methodDescription = var1;
               this.visibility = var2;
            }

            public void applyAttributes(MethodVisitor var1, AnnotationValueFilter.Factory var2) {
            }

            public void applyBody(MethodVisitor var1, Context var2, AnnotationValueFilter.Factory var3) {
               var1.visitCode();
               ByteCodeAppender.Size var4 = this.applyCode(var1, var2);
               var1.visitMaxs(var4.getOperandStackSize(), var4.getLocalVariableSize());
            }

            public ByteCodeAppender.Size applyCode(MethodVisitor var1, Context var2) {
               return this.apply(var1, var2, this.getMethod());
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
                  DelegationRecord var3 = (DelegationRecord)var1;
                  if (!var2.equals(var3.visibility)) {
                     return false;
                  } else {
                     return this.methodDescription.equals(var3.methodDescription);
                  }
               }
            }

            public MethodDescription.InDefinedShape getMethod() {
               return this.methodDescription;
            }

            public TypeWriter.MethodPool.Record.Sort getSort() {
               return TypeWriter.MethodPool.Record.Sort.IMPLEMENTED;
            }

            public Visibility getVisibility() {
               return this.visibility;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode();
            }

            public TypeWriter.MethodPool.Record prepend(ByteCodeAppender var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot prepend code to a delegation for ");
               var2.append(this.methodDescription);
               throw new UnsupportedOperationException(var2.toString());
            }

            protected abstract DelegationRecord with(MethodAccessorFactory.AccessType var1);
         }

         public static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            @Deprecated
            public ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5) {
               FrameGeneration var6;
               if (var4.isAtLeast(ClassFileVersion.JAVA_V6)) {
                  var6 = Implementation.Context.FrameGeneration.GENERATE;
               } else {
                  var6 = Implementation.Context.FrameGeneration.DISABLED;
               }

               return this.make(var1, var2, var3, var4, var5, var6);
            }

            public ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5, FrameGeneration var6) {
               return new Default(var1, var4, var2, var3, var5, var6, RandomString.make());
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithFixedSuffix implements Factory {
               private final String suffix;

               public WithFixedSuffix(String var1) {
                  this.suffix = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.suffix.equals(((WithFixedSuffix)var1).suffix);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.suffix.hashCode();
               }

               @Deprecated
               public ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5) {
                  FrameGeneration var6;
                  if (var4.isAtLeast(ClassFileVersion.JAVA_V6)) {
                     var6 = Implementation.Context.FrameGeneration.GENERATE;
                  } else {
                     var6 = Implementation.Context.FrameGeneration.DISABLED;
                  }

                  return this.make(var1, var2, var3, var4, var5, var6);
               }

               public ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5, FrameGeneration var6) {
                  return new Default(var1, var4, var2, var3, var5, var6, this.suffix);
               }
            }
         }

         protected static class FieldCacheEntry implements StackManipulation {
            private final TypeDescription fieldType;
            private final StackManipulation fieldValue;

            protected FieldCacheEntry(StackManipulation var1, TypeDescription var2) {
               this.fieldValue = var1;
               this.fieldType = var2;
            }

            public StackManipulation.Size apply(MethodVisitor var1, Context var2) {
               return this.fieldValue.apply(var1, var2);
            }

            public boolean equals(@MaybeNull Object var1) {
               boolean var2 = true;
               if (this == var1) {
                  return true;
               } else if (var1 != null && this.getClass() == var1.getClass()) {
                  FieldCacheEntry var3 = (FieldCacheEntry)var1;
                  if (!this.fieldValue.equals(var3.fieldValue) || !this.fieldType.equals(var3.fieldType)) {
                     var2 = false;
                  }

                  return var2;
               } else {
                  return false;
               }
            }

            protected TypeDescription getFieldType() {
               return this.fieldType;
            }

            public int hashCode() {
               return this.fieldValue.hashCode() * 31 + this.fieldType.hashCode();
            }

            public boolean isValid() {
               return this.fieldValue.isValid();
            }

            protected ByteCodeAppender storeIn(FieldDescription var1) {
               return new ByteCodeAppender.Simple(new StackManipulation[]{this, FieldAccess.forField(var1).write()});
            }
         }

         protected static class FieldGetter extends AbstractPropertyAccessorMethod {
            private final FieldDescription fieldDescription;
            private final TypeDescription instrumentedType;
            private final String name;

            protected FieldGetter(TypeDescription var1, FieldDescription var2, String var3) {
               this.instrumentedType = var1;
               this.fieldDescription = var2;
               StringBuilder var4 = new StringBuilder();
               var4.append(var2.getName());
               var4.append("$");
               var4.append("accessor");
               var4.append("$");
               var4.append(var3);
               this.name = var4.toString();
            }

            protected int getBaseModifiers() {
               byte var1;
               if (this.fieldDescription.isStatic()) {
                  var1 = 8;
               } else {
                  var1 = 0;
               }

               return var1;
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
               return new TypeList.Generic.Empty();
            }

            public String getInternalName() {
               return this.name;
            }

            public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
               return new ParameterList.Empty();
            }

            public TypeDescription.Generic getReturnType() {
               return this.fieldDescription.getType().asRawType();
            }

            public TypeList.Generic getTypeVariables() {
               return new TypeList.Generic.Empty();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class FieldGetterDelegation extends DelegationRecord {
            private final FieldDescription fieldDescription;

            private FieldGetterDelegation(MethodDescription.InDefinedShape var1, Visibility var2, FieldDescription var3) {
               super(var1, var2);
               this.fieldDescription = var3;
            }

            protected FieldGetterDelegation(TypeDescription var1, String var2, MethodAccessorFactory.AccessType var3, FieldDescription var4) {
               this(new FieldGetter(var1, var4, var2), var3.getVisibility(), var4);
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Context var2, MethodDescription var3) {
               Object var4;
               if (this.fieldDescription.isStatic()) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = MethodVariableAccess.loadThis();
               }

               return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, FieldAccess.forField(this.fieldDescription).read(), MethodReturn.of(this.fieldDescription.getType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
                  return this.fieldDescription.equals(((FieldGetterDelegation)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.fieldDescription.hashCode();
            }

            protected DelegationRecord with(MethodAccessorFactory.AccessType var1) {
               return new FieldGetterDelegation(this.methodDescription, this.visibility.expandTo(var1.getVisibility()), this.fieldDescription);
            }
         }

         protected static class FieldSetter extends AbstractPropertyAccessorMethod {
            private final FieldDescription fieldDescription;
            private final TypeDescription instrumentedType;
            private final String name;

            protected FieldSetter(TypeDescription var1, FieldDescription var2, String var3) {
               this.instrumentedType = var1;
               this.fieldDescription = var2;
               StringBuilder var4 = new StringBuilder();
               var4.append(var2.getName());
               var4.append("$");
               var4.append("accessor");
               var4.append("$");
               var4.append(var3);
               this.name = var4.toString();
            }

            protected int getBaseModifiers() {
               byte var1;
               if (this.fieldDescription.isStatic()) {
                  var1 = 8;
               } else {
                  var1 = 0;
               }

               return var1;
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
               return new TypeList.Generic.Empty();
            }

            public String getInternalName() {
               return this.name;
            }

            public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
               return new ParameterList.Explicit.ForTypes(this, Collections.singletonList(this.fieldDescription.getType().asRawType()));
            }

            public TypeDescription.Generic getReturnType() {
               return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
            }

            public TypeList.Generic getTypeVariables() {
               return new TypeList.Generic.Empty();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class FieldSetterDelegation extends DelegationRecord {
            private final FieldDescription fieldDescription;

            private FieldSetterDelegation(MethodDescription.InDefinedShape var1, Visibility var2, FieldDescription var3) {
               super(var1, var2);
               this.fieldDescription = var3;
            }

            protected FieldSetterDelegation(TypeDescription var1, String var2, MethodAccessorFactory.AccessType var3, FieldDescription var4) {
               this(new FieldSetter(var1, var4, var2), var3.getVisibility(), var4);
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Context var2, MethodDescription var3) {
               return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.allArgumentsOf(var3).prependThisReference(), FieldAccess.forField(this.fieldDescription).write(), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
                  return this.fieldDescription.equals(((FieldSetterDelegation)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.fieldDescription.hashCode();
            }

            protected DelegationRecord with(MethodAccessorFactory.AccessType var1) {
               return new FieldSetterDelegation(this.methodDescription, this.visibility.expandTo(var1.getVisibility()), this.fieldDescription);
            }
         }
      }

      public static class Disabled extends ExtractableView.AbstractBase {
         protected Disabled(TypeDescription var1, ClassFileVersion var2, FrameGeneration var3) {
            super(var1, var2, var3);
         }

         public FieldDescription.InDefinedShape cache(StackManipulation var1, TypeDescription var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Field values caching was disabled: ");
            var3.append(var2);
            throw new IllegalStateException(var3.toString());
         }

         public void drain(TypeInitializer.Drain var1, ClassVisitor var2, AnnotationValueFilter.Factory var3) {
            var1.apply(var2, TypeInitializer.None.INSTANCE, this);
         }

         public List<DynamicType> getAuxiliaryTypes() {
            return Collections.emptyList();
         }

         public boolean isEnabled() {
            return false;
         }

         public TypeDescription register(AuxiliaryType var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Registration of auxiliary types was disabled: ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString());
         }

         public MethodDescription.InDefinedShape registerAccessorFor(SpecialMethodInvocation var1, MethodAccessorFactory.AccessType var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Registration of method accessors was disabled: ");
            var3.append(var1.getMethodDescription());
            throw new IllegalStateException(var3.toString());
         }

         public MethodDescription.InDefinedShape registerGetterFor(FieldDescription var1, MethodAccessorFactory.AccessType var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Registration of field accessor was disabled: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }

         public MethodDescription.InDefinedShape registerSetterFor(FieldDescription var1, MethodAccessorFactory.AccessType var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Registration of field accessor was disabled: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }

         public static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            @Deprecated
            public ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5) {
               FrameGeneration var6;
               if (var4.isAtLeast(ClassFileVersion.JAVA_V6)) {
                  var6 = Implementation.Context.FrameGeneration.GENERATE;
               } else {
                  var6 = Implementation.Context.FrameGeneration.DISABLED;
               }

               return this.make(var1, var2, var3, var4, var5, var6);
            }

            public ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5, FrameGeneration var6) {
               if (!var3.isDefined()) {
                  return new Disabled(var1, var4, var6);
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Cannot define type initializer which was explicitly disabled: ");
                  var7.append(var3);
                  throw new IllegalStateException(var7.toString());
               }
            }
         }
      }

      public interface ExtractableView extends Context {
         void drain(TypeInitializer.Drain var1, ClassVisitor var2, AnnotationValueFilter.Factory var3);

         List<DynamicType> getAuxiliaryTypes();

         boolean isEnabled();

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class AbstractBase implements ExtractableView {
            protected final ClassFileVersion classFileVersion;
            protected final FrameGeneration frameGeneration;
            protected final TypeDescription instrumentedType;

            protected AbstractBase(TypeDescription var1, ClassFileVersion var2, FrameGeneration var3) {
               this.instrumentedType = var1;
               this.classFileVersion = var2;
               this.frameGeneration = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  FrameGeneration var2 = this.frameGeneration;
                  AbstractBase var3 = (AbstractBase)var1;
                  if (!var2.equals(var3.frameGeneration)) {
                     return false;
                  } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                     return false;
                  } else {
                     return this.classFileVersion.equals(var3.classFileVersion);
                  }
               }
            }

            public ClassFileVersion getClassFileVersion() {
               return this.classFileVersion;
            }

            public FrameGeneration getFrameGeneration() {
               return this.frameGeneration;
            }

            public TypeDescription getInstrumentedType() {
               return this.instrumentedType;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.frameGeneration.hashCode();
            }
         }
      }

      public interface Factory {
         @Deprecated
         ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5);

         ExtractableView make(TypeDescription var1, AuxiliaryType.NamingStrategy var2, TypeInitializer var3, ClassFileVersion var4, ClassFileVersion var5, FrameGeneration var6);
      }

      public static enum FrameGeneration {
         private static final FrameGeneration[] $VALUES;
         DISABLED;

         private static final Object[] EMPTY;
         EXPAND,
         GENERATE;

         private final boolean active;

         static {
            FrameGeneration var2 = new FrameGeneration("GENERATE", 0, true) {
               public void generate(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6, int var7, @MaybeNull Object[] var8) {
                  var1.visitFrame(var2, var5, var6, var3, var4);
               }
            };
            GENERATE = var2;
            FrameGeneration var1 = new FrameGeneration("EXPAND", 1, true) {
               public void generate(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6, int var7, @MaybeNull Object[] var8) {
                  var1.visitFrame(-1, var7, var8, var3, var4);
               }
            };
            EXPAND = var1;
            FrameGeneration var0 = new FrameGeneration("DISABLED", 2, false) {
               public void generate(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6, int var7, @MaybeNull Object[] var8) {
               }
            };
            DISABLED = var0;
            $VALUES = new FrameGeneration[]{var2, var1, var0};
            EMPTY = new Object[0];
         }

         private FrameGeneration(boolean var3) {
            this.active = var3;
         }

         // $FF: synthetic method
         FrameGeneration(boolean var3, Object var4) {
            this(var3);
         }

         private static Object toStackMapFrame(TypeDefinition var0) {
            if (!var0.represents(Boolean.TYPE) && !var0.represents(Byte.TYPE) && !var0.represents(Short.TYPE) && !var0.represents(Character.TYPE) && !var0.represents(Integer.TYPE)) {
               if (var0.represents(Long.TYPE)) {
                  return Opcodes.LONG;
               } else if (var0.represents(Float.TYPE)) {
                  return Opcodes.FLOAT;
               } else {
                  return var0.represents(Double.TYPE) ? Opcodes.DOUBLE : var0.asErasure().getInternalName();
               }
            } else {
               return Opcodes.INTEGER;
            }
         }

         private static Object[] toStackMapFrames(List<? extends TypeDefinition> var0) {
            Object[] var2;
            if (var0.isEmpty()) {
               var2 = EMPTY;
            } else {
               var2 = new Object[var0.size()];
            }

            for(int var1 = 0; var1 < var0.size(); ++var1) {
               var2[var1] = toStackMapFrame((TypeDefinition)var0.get(var1));
            }

            return var2;
         }

         public void append(MethodVisitor var1, List<? extends TypeDefinition> var2, List<? extends TypeDefinition> var3) {
            Object[] var4 = EMPTY;
            this.generate(var1, 1, var4.length, var4, var2.size(), toStackMapFrames(var2), var3.size() + var2.size(), toStackMapFrames(CompoundList.of(var3, var2)));
         }

         public void chop(MethodVisitor var1, int var2, List<? extends TypeDefinition> var3) {
            Object[] var4 = EMPTY;
            this.generate(var1, 2, var4.length, var4, var2, var4, var3.size(), toStackMapFrames(var3));
         }

         public void full(MethodVisitor var1, List<? extends TypeDefinition> var2, List<? extends TypeDefinition> var3) {
            this.generate(var1, 0, var2.size(), toStackMapFrames(var2), var3.size(), toStackMapFrames(var3), var3.size(), toStackMapFrames(var3));
         }

         protected abstract void generate(MethodVisitor var1, int var2, int var3, @MaybeNull Object[] var4, int var5, @MaybeNull Object[] var6, int var7, @MaybeNull Object[] var8);

         public boolean isActive() {
            return this.active;
         }

         public void same(MethodVisitor var1, List<? extends TypeDefinition> var2) {
            Object[] var3 = EMPTY;
            this.generate(var1, 3, var3.length, var3, var3.length, var3, var2.size(), toStackMapFrames(var2));
         }

         public void same1(MethodVisitor var1, TypeDefinition var2, List<? extends TypeDefinition> var3) {
            Object var6 = toStackMapFrame(var2);
            Object[] var7 = EMPTY;
            int var4 = var7.length;
            int var5 = var3.size();
            Object[] var8 = toStackMapFrames(var3);
            this.generate(var1, 4, 1, new Object[]{var6}, var4, var7, var5, var8);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple implements Implementation {
      private static final int NO_ADDITIONAL_VARIABLES = 0;
      private final ByteCodeAppender byteCodeAppender;

      public Simple(ByteCodeAppender... var1) {
         this.byteCodeAppender = new ByteCodeAppender.Compound(var1);
      }

      public Simple(StackManipulation... var1) {
         this.byteCodeAppender = new ByteCodeAppender.Simple(var1);
      }

      public static Implementation of(Dispatcher var0) {
         return of(var0, 0);
      }

      public static Implementation of(Dispatcher var0, int var1) {
         return of(var0, InstrumentedType.Prepareable.NoOp.INSTANCE, var1);
      }

      public static Implementation of(Dispatcher var0, InstrumentedType.Prepareable var1) {
         return of(var0, var1, 0);
      }

      public static Implementation of(Dispatcher var0, InstrumentedType.Prepareable var1, int var2) {
         if (var2 >= 0) {
            return new ForDispatcher(var0, var1, var2);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Additional variable length cannot be negative: ");
            var3.append(var2);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public ByteCodeAppender appender(Target var1) {
         return this.byteCodeAppender;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.byteCodeAppender.equals(((Simple)var1).byteCodeAppender);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.byteCodeAppender.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public interface Dispatcher {
         StackManipulation apply(Target var1, MethodDescription var2);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ForDispatcher implements Implementation {
         private final int additionalVariableLength;
         private final Dispatcher dispatcher;
         private final InstrumentedType.Prepareable prepareable;

         protected ForDispatcher(Dispatcher var1, InstrumentedType.Prepareable var2, int var3) {
            this.dispatcher = var1;
            this.prepareable = var2;
            this.additionalVariableLength = var3;
         }

         public ByteCodeAppender appender(Target var1) {
            return new Appender(this, var1);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.additionalVariableLength;
               ForDispatcher var3 = (ForDispatcher)var1;
               if (var2 != var3.additionalVariableLength) {
                  return false;
               } else if (!this.dispatcher.equals(var3.dispatcher)) {
                  return false;
               } else {
                  return this.prepareable.equals(var3.prepareable);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.dispatcher.hashCode()) * 31 + this.prepareable.hashCode()) * 31 + this.additionalVariableLength;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return this.prepareable.prepare(var1);
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class Appender implements ByteCodeAppender {
            private final Target implementationTarget;
            final ForDispatcher this$0;

            protected Appender(ForDispatcher var1, Target var2) {
               this.this$0 = var1;
               this.implementationTarget = var2;
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Context var2, MethodDescription var3) {
               return new ByteCodeAppender.Size(this.this$0.dispatcher.apply(this.implementationTarget, var3).apply(var1, var2).getMaximalSize(), var3.getStackSize() + this.this$0.additionalVariableLength);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Target var2 = this.implementationTarget;
                  Appender var3 = (Appender)var1;
                  if (!var2.equals(var3.implementationTarget)) {
                     return false;
                  } else {
                     return this.this$0.equals(var3.this$0);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.this$0.hashCode();
            }
         }
      }
   }

   public interface SpecialMethodInvocation extends StackManipulation {
      MethodDescription getMethodDescription();

      TypeDescription getTypeDescription();

      JavaConstant.MethodHandle toMethodHandle();

      SpecialMethodInvocation withCheckedCompatibilityTo(MethodDescription.TypeToken var1);

      public abstract static class AbstractBase extends StackManipulation.AbstractBase implements SpecialMethodInvocation {
         private transient int hashCode;

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof SpecialMethodInvocation)) {
               return false;
            } else {
               SpecialMethodInvocation var3 = (SpecialMethodInvocation)var1;
               if (!this.getMethodDescription().asSignatureToken().equals(var3.getMethodDescription().asSignatureToken()) || !this.getTypeDescription().equals(var3.getTypeDescription())) {
                  var2 = false;
               }

               return var2;
            }
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               var1 = this.getMethodDescription().asSignatureToken().hashCode() * 31 + this.getTypeDescription().hashCode();
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }
      }

      public static enum Illegal implements SpecialMethodInvocation {
         private static final Illegal[] $VALUES;
         INSTANCE;

         static {
            Illegal var0 = new Illegal("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Illegal[]{var0};
         }

         public StackManipulation.Size apply(MethodVisitor var1, Context var2) {
            throw new IllegalStateException("Cannot implement an undefined method");
         }

         public MethodDescription getMethodDescription() {
            throw new IllegalStateException("An illegal special method invocation must not be applied");
         }

         public TypeDescription getTypeDescription() {
            throw new IllegalStateException("An illegal special method invocation must not be applied");
         }

         public boolean isValid() {
            return false;
         }

         public JavaConstant.MethodHandle toMethodHandle() {
            throw new IllegalStateException("An illegal special method invocation must not be applied");
         }

         public SpecialMethodInvocation withCheckedCompatibilityTo(MethodDescription.TypeToken var1) {
            return this;
         }
      }

      public static class Simple extends AbstractBase {
         private final MethodDescription methodDescription;
         private final StackManipulation stackManipulation;
         private final TypeDescription typeDescription;

         protected Simple(MethodDescription var1, TypeDescription var2, StackManipulation var3) {
            this.methodDescription = var1;
            this.typeDescription = var2;
            this.stackManipulation = var3;
         }

         public static SpecialMethodInvocation of(MethodDescription var0, TypeDescription var1) {
            StackManipulation var2 = MethodInvocation.invoke(var0).special(var1);
            Object var3;
            if (var2.isValid()) {
               var3 = new Simple(var0, var1, var2);
            } else {
               var3 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
            }

            return (SpecialMethodInvocation)var3;
         }

         public StackManipulation.Size apply(MethodVisitor var1, Context var2) {
            return this.stackManipulation.apply(var1, var2);
         }

         public MethodDescription getMethodDescription() {
            return this.methodDescription;
         }

         public TypeDescription getTypeDescription() {
            return this.typeDescription;
         }

         public JavaConstant.MethodHandle toMethodHandle() {
            return JavaConstant.MethodHandle.ofSpecial((MethodDescription.InDefinedShape)this.methodDescription.asDefined(), this.typeDescription);
         }

         public SpecialMethodInvocation withCheckedCompatibilityTo(MethodDescription.TypeToken var1) {
            return (SpecialMethodInvocation)(this.methodDescription.asTypeToken().equals(var1) ? this : Implementation.SpecialMethodInvocation.Illegal.INSTANCE);
         }
      }
   }

   public interface Target {
      TypeDescription getInstrumentedType();

      TypeDefinition getOriginType();

      SpecialMethodInvocation invokeDefault(MethodDescription.SignatureToken var1);

      SpecialMethodInvocation invokeDefault(MethodDescription.SignatureToken var1, TypeDescription var2);

      SpecialMethodInvocation invokeDominant(MethodDescription.SignatureToken var1);

      SpecialMethodInvocation invokeSuper(MethodDescription.SignatureToken var1);

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class AbstractBase implements Target {
         protected final DefaultMethodInvocation defaultMethodInvocation;
         protected final TypeDescription instrumentedType;
         protected final MethodGraph.Linked methodGraph;

         protected AbstractBase(TypeDescription var1, MethodGraph.Linked var2, DefaultMethodInvocation var3) {
            this.instrumentedType = var1;
            this.methodGraph = var2;
            this.defaultMethodInvocation = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               DefaultMethodInvocation var2 = this.defaultMethodInvocation;
               AbstractBase var3 = (AbstractBase)var1;
               if (!var2.equals(var3.defaultMethodInvocation)) {
                  return false;
               } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                  return false;
               } else {
                  return this.methodGraph.equals(var3.methodGraph);
               }
            }
         }

         public TypeDescription getInstrumentedType() {
            return this.instrumentedType;
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodGraph.hashCode()) * 31 + this.defaultMethodInvocation.hashCode();
         }

         public SpecialMethodInvocation invokeDefault(MethodDescription.SignatureToken var1) {
            Object var2 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
            Iterator var4 = this.instrumentedType.getInterfaces().asErasures().iterator();

            while(var4.hasNext()) {
               SpecialMethodInvocation var3 = this.invokeDefault(var1, (TypeDescription)var4.next()).withCheckedCompatibilityTo(var1.asTypeToken());
               if (var3.isValid()) {
                  if (((SpecialMethodInvocation)var2).isValid()) {
                     return Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
                  }

                  var2 = var3;
               }
            }

            return (SpecialMethodInvocation)var2;
         }

         public SpecialMethodInvocation invokeDefault(MethodDescription.SignatureToken var1, TypeDescription var2) {
            return this.defaultMethodInvocation.apply(this.methodGraph.getInterfaceGraph(var2).locate(var1), var2);
         }

         public SpecialMethodInvocation invokeDominant(MethodDescription.SignatureToken var1) {
            SpecialMethodInvocation var2 = this.invokeSuper(var1);
            SpecialMethodInvocation var3;
            if (var2.isValid()) {
               var3 = var2;
            } else {
               var3 = this.invokeDefault(var1);
            }

            return var3;
         }

         protected static enum DefaultMethodInvocation {
            private static final DefaultMethodInvocation[] $VALUES;
            DISABLED,
            ENABLED;

            static {
               DefaultMethodInvocation var1 = new DefaultMethodInvocation("ENABLED", 0) {
                  protected SpecialMethodInvocation apply(MethodGraph.Node var1, TypeDescription var2) {
                     Object var3;
                     if (var1.getSort().isUnique()) {
                        var3 = Implementation.SpecialMethodInvocation.Simple.of(var1.getRepresentative(), var2);
                     } else {
                        var3 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
                     }

                     return (SpecialMethodInvocation)var3;
                  }
               };
               ENABLED = var1;
               DefaultMethodInvocation var0 = new DefaultMethodInvocation("DISABLED", 1) {
                  protected SpecialMethodInvocation apply(MethodGraph.Node var1, TypeDescription var2) {
                     return Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
                  }
               };
               DISABLED = var0;
               $VALUES = new DefaultMethodInvocation[]{var1, var0};
            }

            private DefaultMethodInvocation() {
            }

            // $FF: synthetic method
            DefaultMethodInvocation(Object var3) {
               this();
            }

            public static DefaultMethodInvocation of(ClassFileVersion var0) {
               DefaultMethodInvocation var1;
               if (var0.isAtLeast(ClassFileVersion.JAVA_V8)) {
                  var1 = ENABLED;
               } else {
                  var1 = DISABLED;
               }

               return var1;
            }

            protected abstract SpecialMethodInvocation apply(MethodGraph.Node var1, TypeDescription var2);
         }
      }

      public interface Factory {
         Target make(TypeDescription var1, MethodGraph.Linked var2, ClassFileVersion var3);
      }
   }
}
