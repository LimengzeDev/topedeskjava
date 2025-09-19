package net.bytebuddy.asm;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.constant.FieldConstant;
import net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.constant.SerializedConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.visitor.LocalVariableAwareMethodVisitor;

@HashCodeAndEqualsPlugin.Enhance
public class MemberSubstitution implements AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper {
   protected static final int THIS_REFERENCE = 0;
   private final MethodGraph.Compiler methodGraphCompiler;
   private final Replacement.Factory replacementFactory;
   private final boolean strict;
   private final TypePoolResolver typePoolResolver;

   protected MemberSubstitution(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4) {
      this.methodGraphCompiler = var1;
      this.typePoolResolver = var2;
      this.strict = var3;
      this.replacementFactory = var4;
   }

   protected MemberSubstitution(boolean var1) {
      this(MethodGraph.Compiler.DEFAULT, MemberSubstitution.TypePoolResolver.OfImplicitPool.INSTANCE, var1, MemberSubstitution.Replacement.NoOp.INSTANCE);
   }

   public static MemberSubstitution relaxed() {
      return new MemberSubstitution(false);
   }

   public static MemberSubstitution strict() {
      return new MemberSubstitution(true);
   }

   public WithoutSpecification constructor(ElementMatcher<? super MethodDescription> var1) {
      return this.invokable(ElementMatchers.isConstructor().and(var1));
   }

   public WithoutSpecification element(ElementMatcher<? super ByteCodeElement.Member> var1) {
      return new WithoutSpecification.ForMatchedByteCodeElement(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, var1);
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         boolean var2 = this.strict;
         MemberSubstitution var3 = (MemberSubstitution)var1;
         if (var2 != var3.strict) {
            return false;
         } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
            return false;
         } else if (!this.typePoolResolver.equals(var3.typePoolResolver)) {
            return false;
         } else {
            return this.replacementFactory.equals(var3.replacementFactory);
         }
      }
   }

   public WithoutSpecification.ForMatchedField field(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new WithoutSpecification.ForMatchedField(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, var1);
   }

   public int hashCode() {
      return (((this.getClass().hashCode() * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.strict) * 31 + this.typePoolResolver.hashCode()) * 31 + this.replacementFactory.hashCode();
   }

   public WithoutSpecification invokable(ElementMatcher<? super MethodDescription> var1) {
      return new WithoutSpecification.ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, var1);
   }

   public WithoutSpecification.ForMatchedMethod method(ElementMatcher<? super MethodDescription> var1) {
      return new WithoutSpecification.ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, var1);
   }

   public AsmVisitorWrapper.ForDeclaredMethods on(ElementMatcher<? super MethodDescription> var1) {
      return (new AsmVisitorWrapper.ForDeclaredMethods()).invokable(var1, this);
   }

   public MemberSubstitution with(TypePoolResolver var1) {
      return new MemberSubstitution(this.methodGraphCompiler, var1, this.strict, this.replacementFactory);
   }

   public MemberSubstitution with(MethodGraph.Compiler var1) {
      return new MemberSubstitution(var1, this.typePoolResolver, this.strict, this.replacementFactory);
   }

   public MethodVisitor wrap(TypeDescription var1, MethodDescription var2, MethodVisitor var3, Implementation.Context var4, TypePool var5, int var6, int var7) {
      var5 = this.typePoolResolver.resolve(var1, var2, var5);
      return new SubstitutingMethodVisitor(var3, var1, var2, this.methodGraphCompiler, this.strict, this.replacementFactory.make(var1, var2, var5), var4, var5, var4.getClassFileVersion().isAtLeast(ClassFileVersion.JAVA_V11));
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface AllArguments {
      boolean includeSelf() default false;

      boolean nullIfEmpty() default false;

      Source source() default MemberSubstitution.Source.SUBSTITUTED_ELEMENT;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR})
   public @interface Argument {
      boolean optional() default false;

      Source source() default MemberSubstitution.Source.SUBSTITUTED_ELEMENT;

      Assigner.Typing typing() default Assigner.Typing.STATIC;

      int value();
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR})
   public @interface Current {
      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface FieldGetterHandle {
      Class<?> declaringType() default void.class;

      String value() default "";
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface FieldSetterHandle {
      Class<?> declaringType() default void.class;

      String value() default "";
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR})
   public @interface FieldValue {
      Class<?> declaringType() default void.class;

      Assigner.Typing typing() default Assigner.Typing.STATIC;

      String value() default "";
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface Origin {
      Source source() default MemberSubstitution.Source.SUBSTITUTED_ELEMENT;
   }

   protected interface Replacement {
      Binding bind(TypeDescription var1, MethodDescription var2, FieldDescription.InDefinedShape var3, boolean var4);

      Binding bind(TypeDescription var1, MethodDescription var2, TypeDescription var3, MethodDescription var4, InvocationType var5);

      public interface Binding {
         boolean isBound();

         StackManipulation make(TypeList.Generic var1, TypeDescription.Generic var2, JavaConstant.MethodHandle var3, StackManipulation var4, int var5);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Resolved implements Binding {
            private final ByteCodeElement.Member original;
            private final TypeDescription receiver;
            private final Substitution substitution;

            protected Resolved(TypeDescription var1, ByteCodeElement.Member var2, Substitution var3) {
               this.receiver = var1;
               this.original = var2;
               this.substitution = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.receiver;
                  Resolved var3 = (Resolved)var1;
                  if (!var2.equals(var3.receiver)) {
                     return false;
                  } else if (!this.original.equals(var3.original)) {
                     return false;
                  } else {
                     return this.substitution.equals(var3.substitution);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.receiver.hashCode()) * 31 + this.original.hashCode()) * 31 + this.substitution.hashCode();
            }

            public boolean isBound() {
               return true;
            }

            public StackManipulation make(TypeList.Generic var1, TypeDescription.Generic var2, JavaConstant.MethodHandle var3, StackManipulation var4, int var5) {
               return this.substitution.resolve(this.receiver, this.original, var1, var2, var3, var4, var5);
            }
         }

         public static enum Unresolved implements Binding {
            private static final Unresolved[] $VALUES;
            INSTANCE;

            static {
               Unresolved var0 = new Unresolved("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Unresolved[]{var0};
            }

            public boolean isBound() {
               return false;
            }

            public StackManipulation make(TypeList.Generic var1, TypeDescription.Generic var2, JavaConstant.MethodHandle var3, StackManipulation var4, int var5) {
               throw new IllegalStateException("Cannot resolve unresolved binding");
            }
         }
      }

      public interface Factory {
         Replacement make(TypeDescription var1, MethodDescription var2, TypePool var3);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Compound implements Factory {
            private final List<Factory> factories;

            protected Compound(List<? extends Factory> var1) {
               this.factories = new ArrayList();
               Iterator var2 = var1.iterator();

               while(var2.hasNext()) {
                  Factory var3 = (Factory)var2.next();
                  if (var3 instanceof Compound) {
                     this.factories.addAll(((Compound)var3).factories);
                  } else if (!(var3 instanceof NoOp)) {
                     this.factories.add(var3);
                  }
               }

            }

            protected Compound(Factory... var1) {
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
                  return this.factories.equals(((Compound)var1).factories);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.factories.hashCode();
            }

            public Replacement make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               ArrayList var4 = new ArrayList();
               Iterator var5 = this.factories.iterator();

               while(var5.hasNext()) {
                  var4.add(((Factory)var5.next()).make(var1, var2, var3));
               }

               return new ForFirstBinding(var4);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForElementMatchers implements Replacement {
         private final ElementMatcher<? super FieldDescription.InDefinedShape> fieldMatcher;
         private final boolean includeSuperCalls;
         private final boolean includeVirtualCalls;
         private final boolean matchFieldRead;
         private final boolean matchFieldWrite;
         private final ElementMatcher<? super MethodDescription> methodMatcher;
         private final Substitution substitution;

         protected ForElementMatchers(ElementMatcher<? super FieldDescription.InDefinedShape> var1, ElementMatcher<? super MethodDescription> var2, boolean var3, boolean var4, boolean var5, boolean var6, Substitution var7) {
            this.fieldMatcher = var1;
            this.methodMatcher = var2;
            this.matchFieldRead = var3;
            this.matchFieldWrite = var4;
            this.includeVirtualCalls = var5;
            this.includeSuperCalls = var6;
            this.substitution = var7;
         }

         public Binding bind(TypeDescription var1, MethodDescription var2, FieldDescription.InDefinedShape var3, boolean var4) {
            Object var5;
            label18: {
               if (var4) {
                  if (!this.matchFieldWrite) {
                     break label18;
                  }
               } else if (!this.matchFieldRead) {
                  break label18;
               }

               if (this.fieldMatcher.matches(var3)) {
                  var5 = new Binding.Resolved(var3.getDeclaringType(), var3, this.substitution);
                  return (Binding)var5;
               }
            }

            var5 = MemberSubstitution.Replacement.Binding.Unresolved.INSTANCE;
            return (Binding)var5;
         }

         public Binding bind(TypeDescription var1, MethodDescription var2, TypeDescription var3, MethodDescription var4, InvocationType var5) {
            Object var6;
            if (var5.matches(this.includeVirtualCalls, this.includeSuperCalls) && this.methodMatcher.matches(var4)) {
               var6 = new Binding.Resolved(var3, var4, this.substitution);
            } else {
               var6 = MemberSubstitution.Replacement.Binding.Unresolved.INSTANCE;
            }

            return (Binding)var6;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.matchFieldRead;
               ForElementMatchers var3 = (ForElementMatchers)var1;
               if (var2 != var3.matchFieldRead) {
                  return false;
               } else if (this.matchFieldWrite != var3.matchFieldWrite) {
                  return false;
               } else if (this.includeVirtualCalls != var3.includeVirtualCalls) {
                  return false;
               } else if (this.includeSuperCalls != var3.includeSuperCalls) {
                  return false;
               } else if (!this.fieldMatcher.equals(var3.fieldMatcher)) {
                  return false;
               } else if (!this.methodMatcher.equals(var3.methodMatcher)) {
                  return false;
               } else {
                  return this.substitution.equals(var3.substitution);
               }
            }
         }

         public int hashCode() {
            return ((((((this.getClass().hashCode() * 31 + this.fieldMatcher.hashCode()) * 31 + this.methodMatcher.hashCode()) * 31 + this.matchFieldRead) * 31 + this.matchFieldWrite) * 31 + this.includeVirtualCalls) * 31 + this.includeSuperCalls) * 31 + this.substitution.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final ElementMatcher<? super FieldDescription.InDefinedShape> fieldMatcher;
            private final boolean includeSuperCalls;
            private final boolean includeVirtualCalls;
            private final boolean matchFieldRead;
            private final boolean matchFieldWrite;
            private final ElementMatcher<? super MethodDescription> methodMatcher;
            private final Substitution.Factory substitutionFactory;

            protected Factory(ElementMatcher<? super FieldDescription.InDefinedShape> var1, ElementMatcher<? super MethodDescription> var2, boolean var3, boolean var4, boolean var5, boolean var6, Substitution.Factory var7) {
               this.fieldMatcher = var1;
               this.methodMatcher = var2;
               this.matchFieldRead = var3;
               this.matchFieldWrite = var4;
               this.includeVirtualCalls = var5;
               this.includeSuperCalls = var6;
               this.substitutionFactory = var7;
            }

            protected static Factory of(ElementMatcher<? super ByteCodeElement.Member> var0, Substitution.Factory var1) {
               return new Factory(var0, var0, true, true, true, true, var1);
            }

            protected static Factory ofField(ElementMatcher<? super FieldDescription.InDefinedShape> var0, boolean var1, boolean var2, Substitution.Factory var3) {
               return new Factory(var0, ElementMatchers.none(), var1, var2, false, false, var3);
            }

            protected static Factory ofMethod(ElementMatcher<? super MethodDescription> var0, boolean var1, boolean var2, Substitution.Factory var3) {
               return new Factory(ElementMatchers.none(), var0, false, false, var1, var2, var3);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  boolean var2 = this.matchFieldRead;
                  Factory var3 = (Factory)var1;
                  if (var2 != var3.matchFieldRead) {
                     return false;
                  } else if (this.matchFieldWrite != var3.matchFieldWrite) {
                     return false;
                  } else if (this.includeVirtualCalls != var3.includeVirtualCalls) {
                     return false;
                  } else if (this.includeSuperCalls != var3.includeSuperCalls) {
                     return false;
                  } else if (!this.fieldMatcher.equals(var3.fieldMatcher)) {
                     return false;
                  } else if (!this.methodMatcher.equals(var3.methodMatcher)) {
                     return false;
                  } else {
                     return this.substitutionFactory.equals(var3.substitutionFactory);
                  }
               }
            }

            public int hashCode() {
               return ((((((this.getClass().hashCode() * 31 + this.fieldMatcher.hashCode()) * 31 + this.methodMatcher.hashCode()) * 31 + this.matchFieldRead) * 31 + this.matchFieldWrite) * 31 + this.includeVirtualCalls) * 31 + this.includeSuperCalls) * 31 + this.substitutionFactory.hashCode();
            }

            public Replacement make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               return new ForElementMatchers(this.fieldMatcher, this.methodMatcher, this.matchFieldRead, this.matchFieldWrite, this.includeVirtualCalls, this.includeSuperCalls, this.substitutionFactory.make(var1, var2, var3));
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForFirstBinding implements Replacement {
         private final List<? extends Replacement> replacements;

         protected ForFirstBinding(List<? extends Replacement> var1) {
            this.replacements = var1;
         }

         public Binding bind(TypeDescription var1, MethodDescription var2, FieldDescription.InDefinedShape var3, boolean var4) {
            Iterator var5 = this.replacements.iterator();

            Binding var6;
            do {
               if (!var5.hasNext()) {
                  return MemberSubstitution.Replacement.Binding.Unresolved.INSTANCE;
               }

               var6 = ((Replacement)var5.next()).bind(var1, var2, var3, var4);
            } while(!var6.isBound());

            return var6;
         }

         public Binding bind(TypeDescription var1, MethodDescription var2, TypeDescription var3, MethodDescription var4, InvocationType var5) {
            Iterator var6 = this.replacements.iterator();

            Binding var7;
            do {
               if (!var6.hasNext()) {
                  return MemberSubstitution.Replacement.Binding.Unresolved.INSTANCE;
               }

               var7 = ((Replacement)var6.next()).bind(var1, var2, var3, var4, var5);
            } while(!var7.isBound());

            return var7;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.replacements.equals(((ForFirstBinding)var1).replacements);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.replacements.hashCode();
         }
      }

      public static enum InvocationType {
         private static final InvocationType[] $VALUES;
         OTHER,
         SUPER,
         VIRTUAL;

         static {
            InvocationType var1 = new InvocationType("VIRTUAL", 0);
            VIRTUAL = var1;
            InvocationType var2 = new InvocationType("SUPER", 1);
            SUPER = var2;
            InvocationType var0 = new InvocationType("OTHER", 2);
            OTHER = var0;
            $VALUES = new InvocationType[]{var1, var2, var0};
         }

         protected static InvocationType of(int var0, MethodDescription var1) {
            if (var0 != 182) {
               if (var0 == 183) {
                  InvocationType var2;
                  if (var1.isVirtual()) {
                     var2 = SUPER;
                  } else {
                     var2 = OTHER;
                  }

                  return var2;
               }

               if (var0 != 185) {
                  return OTHER;
               }
            }

            return VIRTUAL;
         }

         protected boolean matches(boolean var1, boolean var2) {
            int var3 = null.$SwitchMap$net$bytebuddy$asm$MemberSubstitution$Replacement$InvocationType[this.ordinal()];
            if (var3 != 1) {
               return var3 != 2 ? true : var2;
            } else {
               return var1;
            }
         }
      }

      public static enum NoOp implements Replacement, Factory {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public Binding bind(TypeDescription var1, MethodDescription var2, FieldDescription.InDefinedShape var3, boolean var4) {
            return MemberSubstitution.Replacement.Binding.Unresolved.INSTANCE;
         }

         public Binding bind(TypeDescription var1, MethodDescription var2, TypeDescription var3, MethodDescription var4, InvocationType var5) {
            return MemberSubstitution.Replacement.Binding.Unresolved.INSTANCE;
         }

         public Replacement make(TypeDescription var1, MethodDescription var2, TypePool var3) {
            return this;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface SelfCallHandle {
      boolean bound() default true;

      Source source() default MemberSubstitution.Source.SUBSTITUTED_ELEMENT;
   }

   public static enum Source {
      private static final Source[] $VALUES;
      ENCLOSING_METHOD,
      SUBSTITUTED_ELEMENT;

      static {
         Source var0 = new Source("SUBSTITUTED_ELEMENT", 0) {
            @MaybeNull
            protected Value argument(int var1, TypeList.Generic var2, Map<Integer, Integer> var3, ByteCodeElement.Member var4, MethodDescription var5) {
               Value var6;
               if (var1 < var2.size() - (var4.isStatic() ^ 1)) {
                  var6 = new Value((TypeDescription.Generic)var2.get((var4.isStatic() ^ 1) + var1), (Integer)var3.get(var1 + (var4.isStatic() ^ 1)));
               } else {
                  var6 = null;
               }

               return var6;
            }

            protected List<Value> arguments(boolean var1, TypeList.Generic var2, Map<Integer, Integer> var3, ByteCodeElement.Member var4, MethodDescription var5) {
               int var8 = var2.size();
               byte var7 = 0;
               int var6;
               if (!var1 && !var4.isStatic()) {
                  var6 = 1;
               } else {
                  var6 = 0;
               }

               ArrayList var9 = new ArrayList(var8 - var6);
               var6 = var7;
               if (!var4.isStatic()) {
                  if (var1) {
                     var6 = var7;
                  } else {
                     var6 = 1;
                  }
               }

               while(var6 < var2.size()) {
                  var9.add(new Value((TypeDescription.Generic)var2.get(var6), (Integer)var3.get(var6)));
                  ++var6;
               }

               return var9;
            }

            protected ByteCodeElement.Member element(ByteCodeElement.Member var1, MethodDescription var2) {
               return var1;
            }

            protected JavaConstant.MethodHandle handle(JavaConstant.MethodHandle var1, MethodDescription var2) {
               return var1;
            }

            protected boolean isRepresentable(Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort var1, ByteCodeElement.Member var2, MethodDescription var3) {
               return var1.isRepresentable(var2);
            }

            protected StackManipulation resolve(Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, MethodDescription var5) {
               return var1.resolve(var2, var3.asErasures(), var4.asErasure());
            }

            @MaybeNull
            protected Value self(TypeList.Generic var1, Map<Integer, Integer> var2, ByteCodeElement.Member var3, MethodDescription var4) {
               Value var5;
               if (var3.isStatic()) {
                  var5 = null;
               } else {
                  var5 = new Value((TypeDescription.Generic)var1.get(0), (Integer)var2.get(0));
               }

               return var5;
            }
         };
         SUBSTITUTED_ELEMENT = var0;
         Source var1 = new Source("ENCLOSING_METHOD", 1) {
            @MaybeNull
            protected Value argument(int var1, TypeList.Generic var2, Map<Integer, Integer> var3, ByteCodeElement.Member var4, MethodDescription var5) {
               if (var1 < var5.getParameters().size()) {
                  ParameterDescription var6 = (ParameterDescription)var5.getParameters().get(var1);
                  return new Value(var6.getType(), var6.getOffset());
               } else {
                  return null;
               }
            }

            protected List<Value> arguments(boolean var1, TypeList.Generic var2, Map<Integer, Integer> var3, ByteCodeElement.Member var4, MethodDescription var5) {
               ArrayList var6;
               if (var1 && !var5.isStatic()) {
                  var6 = new ArrayList(var5.getParameters().size() + 1);
                  var6.add(new Value(var5.getDeclaringType().asGenericType(), 0));
               } else {
                  var6 = new ArrayList(var5.getParameters().size());
               }

               Iterator var7 = var5.getParameters().iterator();

               while(var7.hasNext()) {
                  ParameterDescription var8 = (ParameterDescription)var7.next();
                  var6.add(new Value(var8.getType(), var8.getOffset()));
               }

               return var6;
            }

            protected ByteCodeElement.Member element(ByteCodeElement.Member var1, MethodDescription var2) {
               return var2;
            }

            protected JavaConstant.MethodHandle handle(JavaConstant.MethodHandle var1, MethodDescription var2) {
               return JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)var2.asDefined());
            }

            protected boolean isRepresentable(Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort var1, ByteCodeElement.Member var2, MethodDescription var3) {
               return var1.isRepresentable(var3);
            }

            protected StackManipulation resolve(Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, MethodDescription var5) {
               Object var6;
               if (!var5.isStatic() && !var5.isConstructor()) {
                  var6 = CompoundList.of((Object)var5.getDeclaringType().asErasure(), (List)var5.getParameters().asTypeList().asErasures());
               } else {
                  var6 = var5.getParameters().asTypeList().asErasures();
               }

               TypeDescription var7;
               if (var5.isConstructor()) {
                  var7 = var5.getDeclaringType().asErasure();
               } else {
                  var7 = var5.getReturnType().asErasure();
               }

               return var1.resolve(var5, (List)var6, var7);
            }

            @MaybeNull
            protected Value self(TypeList.Generic var1, Map<Integer, Integer> var2, ByteCodeElement.Member var3, MethodDescription var4) {
               Value var5;
               if (var4.isStatic()) {
                  var5 = null;
               } else {
                  var5 = new Value(var4.getDeclaringType().asGenericType(), 0);
               }

               return var5;
            }
         };
         ENCLOSING_METHOD = var1;
         $VALUES = new Source[]{var0, var1};
      }

      private Source() {
      }

      // $FF: synthetic method
      Source(Object var3) {
         this();
      }

      @MaybeNull
      protected abstract Value argument(int var1, TypeList.Generic var2, Map<Integer, Integer> var3, ByteCodeElement.Member var4, MethodDescription var5);

      protected abstract List<Value> arguments(boolean var1, TypeList.Generic var2, Map<Integer, Integer> var3, ByteCodeElement.Member var4, MethodDescription var5);

      protected abstract ByteCodeElement.Member element(ByteCodeElement.Member var1, MethodDescription var2);

      protected abstract JavaConstant.MethodHandle handle(JavaConstant.MethodHandle var1, MethodDescription var2);

      protected abstract boolean isRepresentable(Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort var1, ByteCodeElement.Member var2, MethodDescription var3);

      protected abstract StackManipulation resolve(Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, MethodDescription var5);

      @MaybeNull
      protected abstract Value self(TypeList.Generic var1, Map<Integer, Integer> var2, ByteCodeElement.Member var3, MethodDescription var4);

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Value {
         private final int offset;
         private final TypeDescription.Generic typeDescription;

         protected Value(TypeDescription.Generic var1, int var2) {
            this.typeDescription = var1;
            this.offset = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.offset;
               Value var3 = (Value)var1;
               if (var2 != var3.offset) {
                  return false;
               } else {
                  return this.typeDescription.equals(var3.typeDescription);
               }
            }
         }

         protected int getOffset() {
            return this.offset;
         }

         protected TypeDescription.Generic getTypeDescription() {
            return this.typeDescription;
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.offset;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface StubValue {
      Source source() default MemberSubstitution.Source.SUBSTITUTED_ELEMENT;
   }

   protected static class SubstitutingMethodVisitor extends LocalVariableAwareMethodVisitor {
      private final Implementation.Context implementationContext;
      private final MethodDescription instrumentedMethod;
      private final TypeDescription instrumentedType;
      private int localVariableExtension;
      private final MethodGraph.Compiler methodGraphCompiler;
      private final Replacement replacement;
      private int stackSizeBuffer;
      private final boolean strict;
      private final TypePool typePool;
      private final boolean virtualPrivateCalls;

      protected SubstitutingMethodVisitor(MethodVisitor var1, TypeDescription var2, MethodDescription var3, MethodGraph.Compiler var4, boolean var5, Replacement var6, Implementation.Context var7, TypePool var8, boolean var9) {
         super(var1, var3);
         this.instrumentedType = var2;
         this.instrumentedMethod = var3;
         this.methodGraphCompiler = var4;
         this.strict = var5;
         this.replacement = var6;
         this.implementationContext = var7;
         this.typePool = var8;
         this.virtualPrivateCalls = var9;
         this.stackSizeBuffer = 0;
         this.localVariableExtension = 0;
      }

      public void visitFieldInsn(int var1, String var2, String var3, String var4) {
         TypePool.Resolution var7 = this.typePool.describe(var2.replace('/', '.'));
         if (var7.isResolved()) {
            FieldList var8 = var7.resolve().getDeclaredFields();
            ElementMatcher.Junction var24;
            if (this.strict) {
               var24 = ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4));
            } else {
               var24 = ElementMatchers.failSafe(ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4)));
            }

            FieldList var25 = (FieldList)var8.filter(var24);
            if (!var25.isEmpty()) {
               Replacement var10 = this.replacement;
               TypeDescription var9 = this.instrumentedType;
               MethodDescription var11 = this.instrumentedMethod;
               FieldDescription.InDefinedShape var26 = (FieldDescription.InDefinedShape)var25.getOnly();
               boolean var5 = false;
               boolean var6;
               if (var1 != 181 && var1 != 179) {
                  var6 = false;
               } else {
                  var6 = true;
               }

               Replacement.Binding var27 = var10.bind(var9, var11, var26, var6);
               if (var27.isBound()) {
                  boolean var12;
                  Object var16;
                  TypeDescription.Generic var19;
                  label51: {
                     TypeDescription.Generic var13;
                     TypeList.Generic.Explicit var14;
                     label50: {
                        Object var15;
                        switch (var1) {
                           case 178:
                              var15 = new TypeList.Generic.Empty();
                              var13 = ((FieldDescription.InDefinedShape)var25.getOnly()).getType();
                              break;
                           case 179:
                              var14 = new TypeList.Generic.Explicit(new TypeDefinition[]{((FieldDescription.InDefinedShape)var25.getOnly()).getType()});
                              var13 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
                              break label50;
                           case 180:
                              var15 = new TypeList.Generic.Explicit(new TypeDefinition[]{((FieldDescription.InDefinedShape)var25.getOnly()).getDeclaringType()});
                              var13 = ((FieldDescription.InDefinedShape)var25.getOnly()).getType();
                              break;
                           case 181:
                              var14 = new TypeList.Generic.Explicit(new TypeDefinition[]{((FieldDescription.InDefinedShape)var25.getOnly()).getDeclaringType(), ((FieldDescription.InDefinedShape)var25.getOnly()).getType()});
                              var13 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE);
                              break label50;
                           default:
                              StringBuilder var21 = new StringBuilder();
                              var21.append("Unexpected opcode: ");
                              var21.append(var1);
                              throw new IllegalStateException(var21.toString());
                        }

                        Object var18 = var15;
                        var12 = true;
                        var19 = var13;
                        var16 = var18;
                        break label51;
                     }

                     TypeList.Generic.Explicit var17 = var14;
                     var19 = var13;
                     var12 = var5;
                     var16 = var17;
                  }

                  int var22 = this.stackSizeBuffer;
                  JavaConstant.MethodHandle var20;
                  if (var12) {
                     var20 = JavaConstant.MethodHandle.ofGetter((FieldDescription.InDefinedShape)var25.getOnly());
                  } else {
                     var20 = JavaConstant.MethodHandle.ofSetter((FieldDescription.InDefinedShape)var25.getOnly());
                  }

                  StackManipulation var28;
                  if (var12) {
                     var28 = FieldAccess.forField((FieldDescription.InDefinedShape)var25.getOnly()).read();
                  } else {
                     var28 = FieldAccess.forField((FieldDescription.InDefinedShape)var25.getOnly()).write();
                  }

                  this.stackSizeBuffer = Math.max(var22, var27.make((TypeList.Generic)var16, var19, var20, var28, this.getFreeOffset()).apply(new LocalVariableTracingMethodVisitor(this, this.mv), this.implementationContext).getMaximalSize());
                  return;
               }
            } else if (this.strict) {
               StringBuilder var29 = new StringBuilder();
               var29.append("Could not resolve ");
               var29.append(var2.replace('/', '.'));
               var29.append(".");
               var29.append(var3);
               var29.append(var4);
               var29.append(" using ");
               var29.append(this.typePool);
               throw new IllegalStateException(var29.toString());
            }
         } else if (this.strict) {
            StringBuilder var23 = new StringBuilder();
            var23.append("Could not resolve ");
            var23.append(var2.replace('/', '.'));
            var23.append(" using ");
            var23.append(this.typePool);
            throw new IllegalStateException(var23.toString());
         }

         super.visitFieldInsn(var1, var2, var3, var4);
      }

      public void visitMaxs(int var1, int var2) {
         super.visitMaxs(var1 + this.stackSizeBuffer, Math.max(this.localVariableExtension, var2));
      }

      public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
         TypePool.Resolution var8 = this.typePool.describe(var2.replace('/', '.'));
         if (var8.isResolved()) {
            ElementMatcher.Junction var6;
            MethodList var7;
            MethodList var15;
            if (var1 == 183 && var3.equals("<init>")) {
               var7 = var8.resolve().getDeclaredMethods();
               if (this.strict) {
                  var6 = ElementMatchers.isConstructor().and(ElementMatchers.hasDescriptor(var4));
               } else {
                  var6 = ElementMatchers.failSafe(ElementMatchers.isConstructor().and(ElementMatchers.hasDescriptor(var4)));
               }

               var15 = (MethodList)var7.filter(var6);
            } else if (var1 != 184 && var1 != 183) {
               if (this.virtualPrivateCalls) {
                  var7 = var8.resolve().getDeclaredMethods();
                  if (this.strict) {
                     var6 = ElementMatchers.isPrivate().and(ElementMatchers.not(ElementMatchers.isStatic())).and(ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4)));
                  } else {
                     var6 = ElementMatchers.failSafe(ElementMatchers.isPrivate().and(ElementMatchers.not(ElementMatchers.isStatic())).and(ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4))));
                  }

                  var7 = (MethodList)var7.filter(var6);
                  var15 = var7;
                  if (var7.isEmpty()) {
                     var7 = this.methodGraphCompiler.compile((TypeDefinition)var8.resolve(), this.instrumentedType).listNodes().asMethodList();
                     if (this.strict) {
                        var6 = ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4));
                     } else {
                        var6 = ElementMatchers.failSafe(ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4)));
                     }

                     var15 = (MethodList)var7.filter(var6);
                  }
               } else {
                  var7 = this.methodGraphCompiler.compile((TypeDefinition)var8.resolve(), this.instrumentedType).listNodes().asMethodList();
                  if (this.strict) {
                     var6 = ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4));
                  } else {
                     var6 = ElementMatchers.failSafe(ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4)));
                  }

                  var15 = (MethodList)var7.filter(var6);
               }
            } else {
               var7 = var8.resolve().getDeclaredMethods();
               if (this.strict) {
                  var6 = ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4));
               } else {
                  var6 = ElementMatchers.failSafe(ElementMatchers.named(var3).and(ElementMatchers.hasDescriptor(var4)));
               }

               var15 = (MethodList)var7.filter(var6);
            }

            if (!var15.isEmpty()) {
               Replacement.Binding var9 = this.replacement.bind(this.instrumentedType, this.instrumentedMethod, var8.resolve(), (MethodDescription)var15.getOnly(), MemberSubstitution.Replacement.InvocationType.of(var1, (MethodDescription)var15.getOnly()));
               if (var9.isBound()) {
                  Object var10;
                  if (!((MethodDescription)var15.getOnly()).isStatic() && !((MethodDescription)var15.getOnly()).isConstructor()) {
                     var10 = new TypeList.Generic.Explicit(CompoundList.of((Object)var8.resolve(), (List)((MethodDescription)var15.getOnly()).getParameters().asTypeList()));
                  } else {
                     var10 = ((MethodDescription)var15.getOnly()).getParameters().asTypeList();
                  }

                  TypeDescription.Generic var11;
                  if (((MethodDescription)var15.getOnly()).isConstructor()) {
                     var11 = ((MethodDescription)var15.getOnly()).getDeclaringType().asGenericType();
                  } else {
                     var11 = ((MethodDescription)var15.getOnly()).getReturnType();
                  }

                  JavaConstant.MethodHandle var14;
                  if (var1 == 183 && ((MethodDescription)var15.getOnly()).isMethod() && !((MethodDescription)var15.getOnly()).isPrivate()) {
                     var14 = JavaConstant.MethodHandle.ofSpecial((MethodDescription.InDefinedShape)((MethodDescription)var15.getOnly()).asDefined(), var8.resolve());
                  } else {
                     var14 = JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)((MethodDescription)var15.getOnly()).asDefined());
                  }

                  Object var16;
                  if (var1 == 183 && ((MethodDescription)var15.getOnly()).isMethod() && !((MethodDescription)var15.getOnly()).isPrivate()) {
                     var16 = MethodInvocation.invoke((MethodDescription)var15.getOnly()).special(var8.resolve());
                  } else {
                     var16 = MethodInvocation.invoke((MethodDescription)var15.getOnly());
                  }

                  StackManipulation.Size var12 = var9.make((TypeList.Generic)var10, var11, var14, (StackManipulation)var16, this.getFreeOffset()).apply(new LocalVariableTracingMethodVisitor(this, this.mv), this.implementationContext);
                  if (((MethodDescription)var15.getOnly()).isConstructor()) {
                     var1 = Math.max(this.stackSizeBuffer, var12.getMaximalSize() + 2);
                     this.stackSizeBuffer = var1;
                     this.stackSizeBuffer = Math.max(var1, (new StackManipulation.Compound(new StackManipulation[]{Duplication.SINGLE.flipOver(TypeDescription.ForLoadedType.of(Object.class)), Removal.SINGLE, Removal.SINGLE, Duplication.SINGLE.flipOver(TypeDescription.ForLoadedType.of(Object.class)), Removal.SINGLE, Removal.SINGLE})).apply(this.mv, this.implementationContext).getMaximalSize() + StackSize.SINGLE.getSize());
                  } else {
                     this.stackSizeBuffer = Math.max(this.stackSizeBuffer, var12.getMaximalSize());
                  }

                  return;
               }
            } else if (this.strict) {
               StringBuilder var17 = new StringBuilder();
               var17.append("Could not resolve ");
               var17.append(var2.replace('/', '.'));
               var17.append(".");
               var17.append(var3);
               var17.append(var4);
               var17.append(" using ");
               var17.append(this.typePool);
               throw new IllegalStateException(var17.toString());
            }
         } else if (this.strict) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Could not resolve ");
            var13.append(var2.replace('/', '.'));
            var13.append(" using ");
            var13.append(this.typePool);
            throw new IllegalStateException(var13.toString());
         }

         super.visitMethodInsn(var1, var2, var3, var4, var5);
      }

      private class LocalVariableTracingMethodVisitor extends MethodVisitor {
         final SubstitutingMethodVisitor this$0;

         private LocalVariableTracingMethodVisitor(SubstitutingMethodVisitor var1, MethodVisitor var2) {
            super(OpenedClassReader.ASM_API, var2);
            this.this$0 = var1;
         }

         // $FF: synthetic method
         LocalVariableTracingMethodVisitor(SubstitutingMethodVisitor var1, MethodVisitor var2, Object var3) {
            this(var1, var2);
         }

         public void visitVarInsn(int var1, int var2) {
            SubstitutingMethodVisitor var3;
            switch (var1) {
               case 54:
               case 56:
               case 58:
                  var3 = this.this$0;
                  var3.localVariableExtension = Math.max(var3.localVariableExtension, var2 + 1);
                  break;
               case 55:
               case 57:
                  var3 = this.this$0;
                  var3.localVariableExtension = Math.max(var3.localVariableExtension, var2 + 2);
            }

            super.visitVarInsn(var1, var2);
         }
      }
   }

   public interface Substitution {
      StackManipulation resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, int var7);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Chain implements Substitution {
         private final Assigner assigner;
         private final List<Step> steps;
         private final Assigner.Typing typing;

         protected Chain(Assigner var1, Assigner.Typing var2, List<Step> var3) {
            this.assigner = var1;
            this.typing = var2;
            this.steps = var3;
         }

         public static Factory with(Assigner var0, Assigner.Typing var1) {
            return new Factory(var0, var1, Collections.emptyList());
         }

         public static Factory withDefaultAssigner() {
            return with(Assigner.DEFAULT, Assigner.Typing.STATIC);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Assigner.Typing var2 = this.typing;
               Chain var3 = (Chain)var1;
               if (!var2.equals(var3.typing)) {
                  return false;
               } else if (!this.assigner.equals(var3.assigner)) {
                  return false;
               } else {
                  return this.steps.equals(var3.steps);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.steps.hashCode();
         }

         public StackManipulation resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, int var7) {
            int var9 = var3.size();
            int var10 = this.steps.size();
            int var8 = 2;
            if (var4.represents(Void.TYPE)) {
               var8 = 0;
            }

            ArrayList var12 = new ArrayList(var9 + 1 + var10 * 2 + var8);
            HashMap var13 = new HashMap();

            for(var8 = var3.size() - 1; var8 >= 0; --var8) {
               var12.add(MethodVariableAccess.of((TypeDefinition)var3.get(var8)).storeAt(var7));
               var13.put(var8, var7);
               var7 += ((TypeDescription.Generic)var3.get(var8)).getStackSize().getSize();
            }

            var12.add(DefaultValue.of(var4));
            Iterator var14 = this.steps.iterator();

            TypeDescription.Generic var11;
            Step.Resolution var17;
            for(var11 = var4; var14.hasNext(); var11 = var17.getResultType()) {
               var17 = ((Step)var14.next()).resolve(var1, var2, var3, var4, var5, var6, var11, var13, var7);
               var12.add(var17.getStackManipulation());
            }

            StackManipulation var15 = this.assigner.assign(var11, var4, this.typing);
            if (var15.isValid()) {
               var12.add(var15);
               return new StackManipulation.Compound(var12);
            } else {
               StringBuilder var16 = new StringBuilder();
               var16.append("Failed to assign ");
               var16.append(var11);
               var16.append(" to ");
               var16.append(var4);
               throw new IllegalStateException(var16.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Factory implements Factory {
            private final Assigner assigner;
            private final List<Step.Factory> steps;
            private final Assigner.Typing typing;

            protected Factory(Assigner var1, Assigner.Typing var2, List<Step.Factory> var3) {
               this.assigner = var1;
               this.typing = var2;
               this.steps = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Assigner.Typing var2 = this.typing;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.typing)) {
                     return false;
                  } else if (!this.assigner.equals(var3.assigner)) {
                     return false;
                  } else {
                     return this.steps.equals(var3.steps);
                  }
               }
            }

            public Factory executing(List<? extends Step.Factory> var1) {
               return new Factory(this.assigner, this.typing, CompoundList.of(this.steps, var1));
            }

            public Factory executing(Step.Factory... var1) {
               return this.executing(Arrays.asList(var1));
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.steps.hashCode();
            }

            public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               if (this.steps.isEmpty()) {
                  return MemberSubstitution.Substitution.Stubbing.INSTANCE;
               } else {
                  ArrayList var5 = new ArrayList(this.steps.size());
                  Iterator var4 = this.steps.iterator();

                  while(var4.hasNext()) {
                     var5.add(((Step.Factory)var4.next()).make(this.assigner, this.typing, var1, var2));
                  }

                  return new Chain(this.assigner, this.typing, var5);
               }
            }
         }

         public interface Step {
            Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9);

            public interface Factory {
               Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4);
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForArgumentLoading implements Step, Factory {
               private final int index;

               protected ForArgumentLoading(int var1) {
                  this.index = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.index == ((ForArgumentLoading)var1).index;
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.index;
               }

               public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                  return this;
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  if (this.index < var3.size()) {
                     return new Simple(new StackManipulation.Compound(new StackManipulation[]{Removal.of(var7), MethodVariableAccess.of((TypeDefinition)var3.get(this.index)).loadFrom((Integer)var8.get(this.index))}), (TypeDescription.Generic)var3.get(this.index));
                  } else {
                     StringBuilder var10 = new StringBuilder();
                     var10.append(var2);
                     var10.append(" has not ");
                     var10.append(this.index);
                     var10.append(" arguments");
                     throw new IllegalStateException(var10.toString());
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForArgumentSubstitution implements Step {
               private final Assigner assigner;
               private final int index;
               private final StackManipulation substitution;
               private final TypeDescription.Generic typeDescription;
               private final Assigner.Typing typing;

               protected ForArgumentSubstitution(StackManipulation var1, TypeDescription.Generic var2, int var3, Assigner var4, Assigner.Typing var5) {
                  this.substitution = var1;
                  this.typeDescription = var2;
                  this.index = var3;
                  this.assigner = var4;
                  this.typing = var5;
               }

               public static Factory of(Object var0, int var1) {
                  if (var1 >= 0) {
                     ConstantValue var3 = ConstantValue.Simple.wrap(var0);
                     return new Factory(var3.toStackManipulation(), var3.getTypeDescription().asGenericType(), var1);
                  } else {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Index cannot be negative: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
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
                     int var2 = this.index;
                     ForArgumentSubstitution var3 = (ForArgumentSubstitution)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else if (!this.typing.equals(var3.typing)) {
                        return false;
                     } else if (!this.substitution.equals(var3.substitution)) {
                        return false;
                     } else if (!this.typeDescription.equals(var3.typeDescription)) {
                        return false;
                     } else {
                        return this.assigner.equals(var3.assigner);
                     }
                  }
               }

               public int hashCode() {
                  return ((((this.getClass().hashCode() * 31 + this.substitution.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.index) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  StringBuilder var10;
                  if (this.index < var3.size()) {
                     StackManipulation var11 = this.assigner.assign(this.typeDescription, (TypeDescription.Generic)var3.get(this.index), this.typing);
                     if (var11.isValid()) {
                        return new Simple(new StackManipulation.Compound(new StackManipulation[]{this.substitution, var11, MethodVariableAccess.of((TypeDefinition)var3.get(this.index)).storeAt((Integer)var8.get(this.index))}), var7);
                     } else {
                        var10 = new StringBuilder();
                        var10.append("Cannot assign ");
                        var10.append(this.typeDescription);
                        var10.append(" to ");
                        var10.append(var3.get(this.index));
                        throw new IllegalStateException(var10.toString());
                     }
                  } else {
                     var10 = new StringBuilder();
                     var10.append(var2);
                     var10.append(" has not ");
                     var10.append(this.index);
                     var10.append(" arguments");
                     throw new IllegalStateException(var10.toString());
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Factory implements Factory {
                  private final int index;
                  private final StackManipulation stackManipulation;
                  private final TypeDescription.Generic typeDescription;

                  public Factory(StackManipulation var1, Type var2, int var3) {
                     this(var1, TypeDefinition.Sort.describe(var2), var3);
                  }

                  public Factory(StackManipulation var1, TypeDescription.Generic var2, int var3) {
                     this.stackManipulation = var1;
                     this.typeDescription = var2;
                     this.index = var3;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        int var2 = this.index;
                        Factory var3 = (Factory)var1;
                        if (var2 != var3.index) {
                           return false;
                        } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                           return false;
                        } else {
                           return this.typeDescription.equals(var3.typeDescription);
                        }
                     }
                  }

                  public int hashCode() {
                     return ((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.index;
                  }

                  public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                     return new ForArgumentSubstitution(this.stackManipulation, this.typeDescription, this.index, var1, var2);
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForAssignment implements Step {
               private final Assigner assigner;
               @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
               @MaybeNull
               private final TypeDescription.Generic result;

               protected ForAssignment(@MaybeNull TypeDescription.Generic var1, Assigner var2) {
                  this.result = var1;
                  this.assigner = var2;
               }

               public static Factory castTo(Type var0) {
                  return new Factory(TypeDefinition.Sort.describe(var0));
               }

               public static Factory castTo(TypeDescription.Generic var0) {
                  return new Factory(var0);
               }

               public static Factory castToSubstitutionResult() {
                  return new Factory((TypeDescription.Generic)null);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription.Generic var2 = this.result;
                     ForAssignment var3 = (ForAssignment)var1;
                     TypeDescription.Generic var4 = var3.result;
                     if (var4 != null) {
                        if (var2 != null) {
                           if (!var2.equals(var4)) {
                              return false;
                           }

                           return this.assigner.equals(var3.assigner);
                        }
                     } else if (var2 == null) {
                        return this.assigner.equals(var3.assigner);
                     }

                     return false;
                  }
               }

               public int hashCode() {
                  int var2 = this.getClass().hashCode() * 31;
                  TypeDescription.Generic var3 = this.result;
                  int var1 = var2;
                  if (var3 != null) {
                     var1 = var2 + var3.hashCode();
                  }

                  return var1 * 31 + this.assigner.hashCode();
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  Assigner var14 = this.assigner;
                  TypeDescription.Generic var11 = this.result;
                  TypeDescription.Generic var10 = var11;
                  if (var11 == null) {
                     var10 = var4;
                  }

                  StackManipulation var12 = var14.assign(var7, var10, Assigner.Typing.DYNAMIC);
                  if (!var12.isValid()) {
                     StringBuilder var13 = new StringBuilder();
                     var13.append("Failed to assign ");
                     var13.append(var7);
                     var13.append(" to ");
                     var10 = this.result;
                     if (var10 == null) {
                        var10 = var4;
                     }

                     var13.append(var10);
                     throw new IllegalStateException(var13.toString());
                  } else {
                     var10 = this.result;
                     if (var10 != null) {
                        var4 = var10;
                     }

                     return new Simple(var12, var4);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class Factory implements Factory {
                  @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                  @MaybeNull
                  private final TypeDescription.Generic result;

                  protected Factory(@MaybeNull TypeDescription.Generic var1) {
                     this.result = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        TypeDescription.Generic var2 = this.result;
                        TypeDescription.Generic var3 = ((Factory)var1).result;
                        if (var3 != null) {
                           if (var2 == null) {
                              return false;
                           }

                           if (!var2.equals(var3)) {
                              return false;
                           }
                        } else if (var2 != null) {
                           return false;
                        }

                        return true;
                     }
                  }

                  public int hashCode() {
                     int var2 = this.getClass().hashCode() * 31;
                     TypeDescription.Generic var3 = this.result;
                     int var1 = var2;
                     if (var3 != null) {
                        var1 = var2 + var3.hashCode();
                     }

                     return var1;
                  }

                  public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                     return new ForAssignment(this.result, var1);
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForDelegation implements Step {
               private final Dispatcher.Resolved dispatcher;
               private final List<OffsetMapping.Resolved> offsetMappings;
               private final TypeDescription.Generic returned;

               protected ForDelegation(TypeDescription.Generic var1, Dispatcher.Resolved var2, List<OffsetMapping.Resolved> var3) {
                  this.returned = var1;
                  this.dispatcher = var2;
                  this.offsetMappings = var3;
               }

               public static Factory to(Constructor<?> var0) {
                  return to((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var0)));
               }

               public static Factory to(Method var0) {
                  return to((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)));
               }

               public static Factory to(MethodDescription.InDefinedShape var0) {
                  if (!var0.isTypeInitializer()) {
                     return to(var0, MemberSubstitution.Substitution.Chain.Step.ForDelegation.Dispatcher.ForRegularInvocation.Factory.INSTANCE, Collections.emptyList());
                  } else {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot delegate to a type initializer: ");
                     var1.append(var0);
                     throw new IllegalArgumentException(var1.toString());
                  }
               }

               private static Factory to(MethodDescription.InDefinedShape var0, Dispatcher.Factory var1, List<? extends OffsetMapping.Factory<?>> var2) {
                  if (!var0.isTypeInitializer()) {
                     return new Factory(var0, var1.make(var0), CompoundList.of(Arrays.asList(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForArgument.Factory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForThisReference.Factory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForAllArguments.Factory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForSelfCallHandle.Factory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.Unresolved.Factory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForFieldHandle.Unresolved.GetterFactory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForFieldHandle.Unresolved.SetterFactory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Factory.INSTANCE, MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForStubValue.Factory.INSTANCE, new OffsetMapping.ForStackManipulation.OfDefaultValue(Unused.class), MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForCurrent.Factory.INSTANCE), var2));
                  } else {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Cannot delegate to type initializer: ");
                     var3.append(var0);
                     throw new IllegalArgumentException(var3.toString());
                  }
               }

               public static WithCustomMapping withCustomMapping() {
                  return new WithCustomMapping(MemberSubstitution.Substitution.Chain.Step.ForDelegation.Dispatcher.ForRegularInvocation.Factory.INSTANCE, Collections.emptyMap());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription.Generic var2 = this.returned;
                     ForDelegation var3 = (ForDelegation)var1;
                     if (!var2.equals(var3.returned)) {
                        return false;
                     } else if (!this.dispatcher.equals(var3.dispatcher)) {
                        return false;
                     } else {
                        return this.offsetMappings.equals(var3.offsetMappings);
                     }
                  }
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.returned.hashCode()) * 31 + this.dispatcher.hashCode()) * 31 + this.offsetMappings.hashCode();
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  ArrayList var10 = new ArrayList(this.offsetMappings.size() + 3);
                  Object var11;
                  if (var7.represents(Void.TYPE)) {
                     var11 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var11 = MethodVariableAccess.of(var7).storeAt(var9);
                  }

                  var10.add(var11);
                  var10.add(this.dispatcher.initialize());
                  Iterator var12 = this.offsetMappings.iterator();

                  while(var12.hasNext()) {
                     var10.add(((OffsetMapping.Resolved)var12.next()).apply(var1, var2, var3, var4, var7, var5, var8, var9));
                  }

                  var10.add(this.dispatcher.apply(var1, var2, var5));
                  return new Simple(new StackManipulation.Compound(var10), this.returned);
               }

               public interface BootstrapArgumentResolver {
                  Resolved resolve(TypeDescription var1, MethodDescription var2);

                  public interface Factory {
                     BootstrapArgumentResolver make(MethodDescription.InDefinedShape var1);
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForDefaultValues implements BootstrapArgumentResolver {
                     private final MethodDescription.InDefinedShape delegate;

                     protected ForDefaultValues(MethodDescription.InDefinedShape var1) {
                        this.delegate = var1;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.delegate.equals(((ForDefaultValues)var1).delegate);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                     }

                     public Resolved resolve(TypeDescription var1, MethodDescription var2) {
                        return new Resolved(this.delegate, var1, var2);
                     }

                     public static enum Factory implements Factory {
                        private static final Factory[] $VALUES;
                        INSTANCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                        }

                        public BootstrapArgumentResolver make(MethodDescription.InDefinedShape var1) {
                           return new ForDefaultValues(var1);
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final MethodDescription.InDefinedShape delegate;
                        private final MethodDescription instrumentedMethod;
                        private final TypeDescription instrumentedType;

                        protected Resolved(MethodDescription.InDefinedShape var1, TypeDescription var2, MethodDescription var3) {
                           this.delegate = var1;
                           this.instrumentedType = var2;
                           this.instrumentedMethod = var3;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              MethodDescription.InDefinedShape var2 = this.delegate;
                              Resolved var3 = (Resolved)var1;
                              if (!var2.equals(var3.delegate)) {
                                 return false;
                              } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }

                        public List<JavaConstant> make(TypeDescription var1, ByteCodeElement.Member var2, JavaConstant.MethodHandle var3) {
                           return this.instrumentedMethod.isTypeInitializer() ? Arrays.asList(JavaConstant.Simple.ofLoaded(this.delegate.getDeclaringType().getName()), JavaConstant.Simple.of(var1), JavaConstant.Simple.ofLoaded(var2.getInternalName()), var3, JavaConstant.Simple.of(this.instrumentedType), JavaConstant.Simple.ofLoaded(this.instrumentedMethod.getInternalName())) : Arrays.asList(JavaConstant.Simple.ofLoaded(this.delegate.getDeclaringType().getName()), JavaConstant.Simple.of(var1), JavaConstant.Simple.ofLoaded(var2.getInternalName()), var3, JavaConstant.Simple.of(this.instrumentedType), JavaConstant.Simple.ofLoaded(this.instrumentedMethod.getInternalName()), JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)this.instrumentedMethod.asDefined()));
                        }
                     }
                  }

                  public interface Resolved {
                     List<JavaConstant> make(TypeDescription var1, ByteCodeElement.Member var2, JavaConstant.MethodHandle var3);
                  }
               }

               protected interface Dispatcher {
                  Resolved resolve(TypeDescription var1, MethodDescription var2);

                  public interface Factory {
                     Dispatcher make(MethodDescription.InDefinedShape var1);
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForDynamicInvocation implements Dispatcher {
                     private final MethodDescription.InDefinedShape bootstrapMethod;
                     private final MethodDescription.InDefinedShape delegate;
                     private final BootstrapArgumentResolver resolver;

                     protected ForDynamicInvocation(MethodDescription.InDefinedShape var1, MethodDescription.InDefinedShape var2, BootstrapArgumentResolver var3) {
                        this.bootstrapMethod = var1;
                        this.delegate = var2;
                        this.resolver = var3;
                     }

                     protected static Factory of(MethodDescription.InDefinedShape var0, BootstrapArgumentResolver.Factory var1) {
                        if (var0.isInvokeBootstrap()) {
                           return new Factory(var0, var1);
                        } else {
                           StringBuilder var2 = new StringBuilder();
                           var2.append("Not a bootstrap method: ");
                           var2.append(var0);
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
                           MethodDescription.InDefinedShape var2 = this.bootstrapMethod;
                           ForDynamicInvocation var3 = (ForDynamicInvocation)var1;
                           if (!var2.equals(var3.bootstrapMethod)) {
                              return false;
                           } else if (!this.delegate.equals(var3.delegate)) {
                              return false;
                           } else {
                              return this.resolver.equals(var3.resolver);
                           }
                        }
                     }

                     public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.delegate.hashCode()) * 31 + this.resolver.hashCode();
                     }

                     public Resolved resolve(TypeDescription var1, MethodDescription var2) {
                        return new Resolved(this.bootstrapMethod, this.delegate, this.resolver.resolve(var1, var2));
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Factory implements Factory {
                        private final MethodDescription.InDefinedShape bootstrapMethod;
                        private final BootstrapArgumentResolver.Factory resolverFactory;

                        protected Factory(MethodDescription.InDefinedShape var1, BootstrapArgumentResolver.Factory var2) {
                           this.bootstrapMethod = var1;
                           this.resolverFactory = var2;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              MethodDescription.InDefinedShape var2 = this.bootstrapMethod;
                              Factory var3 = (Factory)var1;
                              if (!var2.equals(var3.bootstrapMethod)) {
                                 return false;
                              } else {
                                 return this.resolverFactory.equals(var3.resolverFactory);
                              }
                           }
                        }

                        public int hashCode() {
                           return (this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.resolverFactory.hashCode();
                        }

                        public Dispatcher make(MethodDescription.InDefinedShape var1) {
                           return new ForDynamicInvocation(this.bootstrapMethod, var1, this.resolverFactory.make(var1));
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final MethodDescription.InDefinedShape bootstrapMethod;
                        private final MethodDescription.InDefinedShape delegate;
                        private final BootstrapArgumentResolver.Resolved resolver;

                        protected Resolved(MethodDescription.InDefinedShape var1, MethodDescription.InDefinedShape var2, BootstrapArgumentResolver.Resolved var3) {
                           this.bootstrapMethod = var1;
                           this.delegate = var2;
                           this.resolver = var3;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, JavaConstant.MethodHandle var3) {
                           List var5 = this.resolver.make(var1, var2, var3);
                           if (this.bootstrapMethod.isInvokeBootstrap(TypeList.Explicit.of(var5))) {
                              return MethodInvocation.invoke(this.bootstrapMethod).dynamic(this.delegate.getInternalName(), this.delegate.getReturnType().asErasure(), this.delegate.getParameters().asTypeList().asErasures(), var5);
                           } else {
                              StringBuilder var4 = new StringBuilder();
                              var4.append(this.bootstrapMethod);
                              var4.append(" is not accepting advice bootstrap arguments: ");
                              var4.append(var5);
                              throw new IllegalArgumentException(var4.toString());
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
                              MethodDescription.InDefinedShape var2 = this.bootstrapMethod;
                              Resolved var3 = (Resolved)var1;
                              if (!var2.equals(var3.bootstrapMethod)) {
                                 return false;
                              } else if (!this.delegate.equals(var3.delegate)) {
                                 return false;
                              } else {
                                 return this.resolver.equals(var3.resolver);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.bootstrapMethod.hashCode()) * 31 + this.delegate.hashCode()) * 31 + this.resolver.hashCode();
                        }

                        public StackManipulation initialize() {
                           return StackManipulation.Trivial.INSTANCE;
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForRegularInvocation implements Dispatcher, Resolved {
                     private final MethodDescription delegate;

                     protected ForRegularInvocation(MethodDescription var1) {
                        this.delegate = var1;
                     }

                     public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, JavaConstant.MethodHandle var3) {
                        return MethodInvocation.invoke(this.delegate);
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.delegate.equals(((ForRegularInvocation)var1).delegate);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.delegate.hashCode();
                     }

                     public StackManipulation initialize() {
                        Object var1;
                        if (this.delegate.isConstructor()) {
                           var1 = new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(this.delegate.getDeclaringType().asErasure()), Duplication.SINGLE});
                        } else {
                           var1 = StackManipulation.Trivial.INSTANCE;
                        }

                        return (StackManipulation)var1;
                     }

                     public Resolved resolve(TypeDescription var1, MethodDescription var2) {
                        return this;
                     }

                     protected static enum Factory implements Factory {
                        private static final Factory[] $VALUES;
                        INSTANCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                        }

                        public Dispatcher make(MethodDescription.InDefinedShape var1) {
                           return new ForRegularInvocation(var1);
                        }
                     }
                  }

                  public interface Resolved {
                     StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, JavaConstant.MethodHandle var3);

                     StackManipulation initialize();
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class Factory implements Factory {
                  private final MethodDescription.InDefinedShape delegate;
                  private final Dispatcher dispatcher;
                  private final List<OffsetMapping> offsetMappings;

                  protected Factory(MethodDescription.InDefinedShape var1, Dispatcher var2, List<? extends OffsetMapping.Factory<?>> var3) {
                     HashMap var8 = new HashMap();
                     Iterator var9 = var3.iterator();

                     while(var9.hasNext()) {
                        OffsetMapping.Factory var7 = (OffsetMapping.Factory)var9.next();
                        var8.put(TypeDescription.ForLoadedType.of(var7.getAnnotationType()), var7);
                     }

                     this.offsetMappings = new ArrayList(var3.size());
                     boolean var6 = var1.isMethod();
                     byte var5 = 0;
                     int var4 = var5;
                     OffsetMapping var14;
                     AnnotationDescription var15;
                     OffsetMapping var16;
                     Object var17;
                     if (var6) {
                        var4 = var5;
                        if (!var1.isStatic()) {
                           var9 = var1.getDeclaredAnnotations().iterator();
                           var14 = null;

                           while(var9.hasNext()) {
                              var15 = (AnnotationDescription)var9.next();
                              OffsetMapping.Factory var10 = (OffsetMapping.Factory)var8.get(var15.getAnnotationType());
                              if (var10 != null) {
                                 var16 = var10.make(var1, var15.prepare(var10.getAnnotationType()));
                                 if (var14 != null) {
                                    StringBuilder var13 = new StringBuilder();
                                    var13.append(var1);
                                    var13.append(" is bound to both ");
                                    var13.append(var16);
                                    var13.append(" and ");
                                    var13.append(var14);
                                    throw new IllegalStateException(var13.toString());
                                 }

                                 var14 = var16;
                              }
                           }

                           List var18 = this.offsetMappings;
                           var17 = var14;
                           if (var14 == null) {
                              var17 = new OffsetMapping.ForThisReference(var1.getDeclaringType().asGenericType(), (Assigner.Typing)null, MemberSubstitution.Source.SUBSTITUTED_ELEMENT, false);
                           }

                           var18.add(var17);
                           var4 = var5;
                        }
                     }

                     while(var4 < var1.getParameters().size()) {
                        ParameterDescription.InDefinedShape var19 = (ParameterDescription.InDefinedShape)var1.getParameters().get(var4);
                        Iterator var20 = var19.getDeclaredAnnotations().iterator();
                        var14 = null;

                        while(var20.hasNext()) {
                           var15 = (AnnotationDescription)var20.next();
                           OffsetMapping.Factory var11 = (OffsetMapping.Factory)var8.get(var15.getAnnotationType());
                           if (var11 != null) {
                              var16 = var11.make(var19, var15.prepare(var11.getAnnotationType()));
                              if (var14 != null) {
                                 StringBuilder var12 = new StringBuilder();
                                 var12.append(var19);
                                 var12.append(" is bound to both ");
                                 var12.append(var16);
                                 var12.append(" and ");
                                 var12.append(var14);
                                 throw new IllegalStateException(var12.toString());
                              }

                              var14 = var16;
                           }
                        }

                        List var21 = this.offsetMappings;
                        var17 = var14;
                        if (var14 == null) {
                           var17 = new OffsetMapping.ForArgument(var19.getType(), var4, (Assigner.Typing)null, MemberSubstitution.Source.SUBSTITUTED_ELEMENT, false);
                        }

                        var21.add(var17);
                        ++var4;
                     }

                     this.delegate = var1;
                     this.dispatcher = var2;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        MethodDescription.InDefinedShape var2 = this.delegate;
                        Factory var3 = (Factory)var1;
                        if (!var2.equals(var3.delegate)) {
                           return false;
                        } else if (!this.dispatcher.equals(var3.dispatcher)) {
                           return false;
                        } else {
                           return this.offsetMappings.equals(var3.offsetMappings);
                        }
                     }
                  }

                  public int hashCode() {
                     return ((this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.dispatcher.hashCode()) * 31 + this.offsetMappings.hashCode();
                  }

                  public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                     ArrayList var5 = new ArrayList(this.offsetMappings.size());
                     Iterator var6 = this.offsetMappings.iterator();

                     while(var6.hasNext()) {
                        var5.add(((OffsetMapping)var6.next()).resolve(var1, var2, var3, var4));
                     }

                     return new ForDelegation(this.delegate.getReturnType(), this.dispatcher.resolve(var3, var4), var5);
                  }
               }

               public interface OffsetMapping {
                  Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4);

                  public interface Factory<T extends Annotation> {
                     Class<T> getAnnotationType();

                     OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2);

                     OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2);

                     public abstract static class AbstractBase<S extends Annotation> implements Factory<S> {
                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<S> var2) {
                           return this.make(var1.getDeclaringType().asGenericType(), var2);
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<S> var2) {
                           return this.make(var1.getType(), var2);
                        }

                        protected abstract OffsetMapping make(TypeDescription.Generic var1, AnnotationDescription.Loadable<S> var2);
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class Simple<S extends Annotation> extends AbstractBase<S> {
                        private final Class<S> annotationType;
                        private final OffsetMapping offsetMapping;

                        public Simple(Class<S> var1, OffsetMapping var2) {
                           this.annotationType = var1;
                           this.offsetMapping = var2;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Class var2 = this.annotationType;
                              Simple var3 = (Simple)var1;
                              if (!var2.equals(var3.annotationType)) {
                                 return false;
                              } else {
                                 return this.offsetMapping.equals(var3.offsetMapping);
                              }
                           }
                        }

                        public Class<S> getAnnotationType() {
                           return this.annotationType;
                        }

                        public int hashCode() {
                           return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.offsetMapping.hashCode();
                        }

                        protected OffsetMapping make(TypeDescription.Generic var1, AnnotationDescription.Loadable<S> var2) {
                           return this.offsetMapping;
                        }
                     }

                     public abstract static class WithParameterSupportOnly<S extends Annotation> implements Factory<S> {
                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<S> var2) {
                           throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForAllArguments implements OffsetMapping {
                     private final boolean includeSelf;
                     private final boolean nullIfEmpty;
                     private final Source source;
                     private final TypeDescription.Generic targetComponentType;
                     @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                     @MaybeNull
                     private final Assigner.Typing typing;

                     public ForAllArguments(TypeDescription.Generic var1, @MaybeNull Assigner.Typing var2, Source var3, boolean var4, boolean var5) {
                        this.targetComponentType = var1;
                        this.typing = var2;
                        this.source = var3;
                        this.includeSelf = var4;
                        this.nullIfEmpty = var5;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           boolean var2 = this.includeSelf;
                           ForAllArguments var5 = (ForAllArguments)var1;
                           if (var2 != var5.includeSelf) {
                              return false;
                           } else if (this.nullIfEmpty != var5.nullIfEmpty) {
                              return false;
                           } else {
                              Assigner.Typing var4 = this.typing;
                              Assigner.Typing var3 = var5.typing;
                              if (var3 != null) {
                                 if (var4 == null) {
                                    return false;
                                 }

                                 if (!var4.equals(var3)) {
                                    return false;
                                 }
                              } else if (var4 != null) {
                                 return false;
                              }

                              if (!this.source.equals(var5.source)) {
                                 return false;
                              } else if (!this.targetComponentType.equals(var5.targetComponentType)) {
                                 return false;
                              } else {
                                 return true;
                              }
                           }
                        }
                     }

                     public int hashCode() {
                        int var2 = (this.getClass().hashCode() * 31 + this.targetComponentType.hashCode()) * 31;
                        Assigner.Typing var3 = this.typing;
                        int var1 = var2;
                        if (var3 != null) {
                           var1 = var2 + var3.hashCode();
                        }

                        return ((var1 * 31 + this.source.hashCode()) * 31 + this.includeSelf) * 31 + this.nullIfEmpty;
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        TypeDescription.Generic var5 = this.targetComponentType;
                        Assigner.Typing var6 = this.typing;
                        if (var6 != null) {
                           var2 = var6;
                        }

                        return new Resolved(var5, var2, this.source, this.includeSelf, this.nullIfEmpty, var1, var4);
                     }

                     protected static enum Factory implements Factory<AllArguments> {
                        private static final Factory[] $VALUES;
                        private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_INCLUDE_SELF;
                        private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_NULL_IF_EMPTY;
                        private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_SOURCE;
                        private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_TYPING;
                        INSTANCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           MethodList var1 = TypeDescription.ForLoadedType.of(AllArguments.class).getDeclaredMethods();
                           ALL_ARGUMENTS_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
                           ALL_ARGUMENTS_SOURCE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("source"))).getOnly();
                           ALL_ARGUMENTS_INCLUDE_SELF = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("includeSelf"))).getOnly();
                           ALL_ARGUMENTS_NULL_IF_EMPTY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfEmpty"))).getOnly();
                        }

                        public Class<AllArguments> getAnnotationType() {
                           return AllArguments.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<AllArguments> var2) {
                           throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<AllArguments> var2) {
                           if (var1.getType().isArray()) {
                              return new ForAllArguments(var1.getType().getComponentType(), (Assigner.Typing)((EnumerationDescription)var2.getValue(ALL_ARGUMENTS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Source)((EnumerationDescription)var2.getValue(ALL_ARGUMENTS_SOURCE).resolve(EnumerationDescription.class)).load(Source.class), (Boolean)var2.getValue(ALL_ARGUMENTS_INCLUDE_SELF).resolve(Boolean.class), (Boolean)var2.getValue(ALL_ARGUMENTS_NULL_IF_EMPTY).resolve(Boolean.class));
                           } else {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Expected array as parameter type for ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final Assigner assigner;
                        private final boolean includeSelf;
                        private final MethodDescription instrumentedMethod;
                        private final boolean nullIfEmpty;
                        private final Source source;
                        private final TypeDescription.Generic targetComponentType;
                        private final Assigner.Typing typing;

                        protected Resolved(TypeDescription.Generic var1, Assigner.Typing var2, Source var3, boolean var4, boolean var5, Assigner var6, MethodDescription var7) {
                           this.targetComponentType = var1;
                           this.typing = var2;
                           this.source = var3;
                           this.includeSelf = var4;
                           this.nullIfEmpty = var5;
                           this.assigner = var6;
                           this.instrumentedMethod = var7;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           List var11 = this.source.arguments(this.includeSelf, var3, var7, var2, this.instrumentedMethod);
                           if (this.nullIfEmpty && var11.isEmpty()) {
                              return NullConstant.INSTANCE;
                           } else {
                              ArrayList var9 = new ArrayList();
                              Iterator var13 = var11.iterator();

                              while(var13.hasNext()) {
                                 Source.Value var12 = (Source.Value)var13.next();
                                 StackManipulation var14 = this.assigner.assign(var12.getTypeDescription(), this.targetComponentType, this.typing);
                                 if (!var14.isValid()) {
                                    StringBuilder var10 = new StringBuilder();
                                    var10.append("Cannot assign ");
                                    var10.append(var12.getTypeDescription());
                                    var10.append(" to ");
                                    var10.append(this.targetComponentType);
                                    throw new IllegalStateException(var10.toString());
                                 }

                                 var9.add(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var12.getTypeDescription()).loadFrom(var12.getOffset()), var14}));
                              }

                              return ArrayFactory.forType(this.targetComponentType).withValues(var9);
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
                              boolean var2 = this.includeSelf;
                              Resolved var3 = (Resolved)var1;
                              if (var2 != var3.includeSelf) {
                                 return false;
                              } else if (this.nullIfEmpty != var3.nullIfEmpty) {
                                 return false;
                              } else if (!this.typing.equals(var3.typing)) {
                                 return false;
                              } else if (!this.source.equals(var3.source)) {
                                 return false;
                              } else if (!this.targetComponentType.equals(var3.targetComponentType)) {
                                 return false;
                              } else if (!this.assigner.equals(var3.assigner)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((((((this.getClass().hashCode() * 31 + this.targetComponentType.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.source.hashCode()) * 31 + this.includeSelf) * 31 + this.nullIfEmpty) * 31 + this.assigner.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForArgument implements OffsetMapping {
                     private final int index;
                     private final boolean optional;
                     private final Source source;
                     private final TypeDescription.Generic targetType;
                     @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                     @MaybeNull
                     private final Assigner.Typing typing;

                     public ForArgument(TypeDescription.Generic var1, int var2, @MaybeNull Assigner.Typing var3, Source var4, boolean var5) {
                        this.targetType = var1;
                        this.index = var2;
                        this.typing = var3;
                        this.source = var4;
                        this.optional = var5;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           int var2 = this.index;
                           ForArgument var5 = (ForArgument)var1;
                           if (var2 != var5.index) {
                              return false;
                           } else if (this.optional != var5.optional) {
                              return false;
                           } else {
                              Assigner.Typing var3 = this.typing;
                              Assigner.Typing var4 = var5.typing;
                              if (var4 != null) {
                                 if (var3 == null) {
                                    return false;
                                 }

                                 if (!var3.equals(var4)) {
                                    return false;
                                 }
                              } else if (var3 != null) {
                                 return false;
                              }

                              if (!this.source.equals(var5.source)) {
                                 return false;
                              } else if (!this.targetType.equals(var5.targetType)) {
                                 return false;
                              } else {
                                 return true;
                              }
                           }
                        }
                     }

                     public int hashCode() {
                        int var2 = ((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.index) * 31;
                        Assigner.Typing var3 = this.typing;
                        int var1 = var2;
                        if (var3 != null) {
                           var1 = var2 + var3.hashCode();
                        }

                        return (var1 * 31 + this.source.hashCode()) * 31 + this.optional;
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        TypeDescription.Generic var6 = this.targetType;
                        int var5 = this.index;
                        Assigner.Typing var7 = this.typing;
                        if (var7 != null) {
                           var2 = var7;
                        }

                        return new Resolved(var6, var5, var2, this.source, this.optional, var1, var4);
                     }

                     protected static enum Factory implements Factory<Argument> {
                        private static final Factory[] $VALUES;
                        private static final MethodDescription.InDefinedShape ARGUMENT_OPTIONAL;
                        private static final MethodDescription.InDefinedShape ARGUMENT_SOURCE;
                        private static final MethodDescription.InDefinedShape ARGUMENT_TYPING;
                        private static final MethodDescription.InDefinedShape ARGUMENT_VALUE;
                        INSTANCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           MethodList var1 = TypeDescription.ForLoadedType.of(Argument.class).getDeclaredMethods();
                           ARGUMENT_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                           ARGUMENT_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
                           ARGUMENT_SOURCE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("source"))).getOnly();
                           ARGUMENT_OPTIONAL = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("optional"))).getOnly();
                        }

                        public Class<Argument> getAnnotationType() {
                           return Argument.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<Argument> var2) {
                           return new ForArgument(var1.getDeclaringType().asGenericType(), (Integer)var2.getValue(ARGUMENT_VALUE).resolve(Integer.class), (Assigner.Typing)((EnumerationDescription)var2.getValue(ARGUMENT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Source)((EnumerationDescription)var2.getValue(ARGUMENT_SOURCE).resolve(EnumerationDescription.class)).load(Source.class), (Boolean)var2.getValue(ARGUMENT_OPTIONAL).resolve(Boolean.class));
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Argument> var2) {
                           int var3 = (Integer)var2.getValue(ARGUMENT_VALUE).resolve(Integer.class);
                           if (var3 >= 0) {
                              return new ForArgument(var1.getType(), var3, (Assigner.Typing)((EnumerationDescription)var2.getValue(ARGUMENT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Source)((EnumerationDescription)var2.getValue(ARGUMENT_SOURCE).resolve(EnumerationDescription.class)).load(Source.class), (Boolean)var2.getValue(ARGUMENT_OPTIONAL).resolve(Boolean.class));
                           } else {
                              StringBuilder var4 = new StringBuilder();
                              var4.append("Cannot assign negative parameter index ");
                              var4.append(var3);
                              var4.append(" for ");
                              var4.append(var1);
                              throw new IllegalStateException(var4.toString());
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final Assigner assigner;
                        private final int index;
                        private final MethodDescription instrumentedMethod;
                        private final boolean optional;
                        private final Source source;
                        private final TypeDescription.Generic targetType;
                        private final Assigner.Typing typing;

                        protected Resolved(TypeDescription.Generic var1, int var2, Assigner.Typing var3, Source var4, boolean var5, Assigner var6, MethodDescription var7) {
                           this.targetType = var1;
                           this.index = var2;
                           this.typing = var3;
                           this.source = var4;
                           this.optional = var5;
                           this.assigner = var6;
                           this.instrumentedMethod = var7;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           Source.Value var9 = this.source.argument(this.index, var3, var7, var2, this.instrumentedMethod);
                           if (var9 != null) {
                              StackManipulation var11 = this.assigner.assign(var9.getTypeDescription(), this.targetType, this.typing);
                              if (var11.isValid()) {
                                 return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var9.getTypeDescription()).loadFrom(var9.getOffset()), var11});
                              } else {
                                 StringBuilder var12 = new StringBuilder();
                                 var12.append("Cannot assign ");
                                 var12.append(var9.getTypeDescription());
                                 var12.append(" to ");
                                 var12.append(this.targetType);
                                 throw new IllegalStateException(var12.toString());
                              }
                           } else if (this.optional) {
                              return DefaultValue.of(this.targetType);
                           } else {
                              StringBuilder var10 = new StringBuilder();
                              var10.append("No argument with index ");
                              var10.append(this.index);
                              var10.append(" available for ");
                              var10.append(var2);
                              throw new IllegalStateException(var10.toString());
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
                              int var2 = this.index;
                              Resolved var3 = (Resolved)var1;
                              if (var2 != var3.index) {
                                 return false;
                              } else if (this.optional != var3.optional) {
                                 return false;
                              } else if (!this.typing.equals(var3.typing)) {
                                 return false;
                              } else if (!this.source.equals(var3.source)) {
                                 return false;
                              } else if (!this.targetType.equals(var3.targetType)) {
                                 return false;
                              } else if (!this.assigner.equals(var3.assigner)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((((((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.index) * 31 + this.typing.hashCode()) * 31 + this.source.hashCode()) * 31 + this.optional) * 31 + this.assigner.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForCurrent implements OffsetMapping {
                     private final TypeDescription.Generic targetType;
                     @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                     @MaybeNull
                     private final Assigner.Typing typing;

                     public ForCurrent(TypeDescription.Generic var1, @MaybeNull Assigner.Typing var2) {
                        this.targetType = var1;
                        this.typing = var2;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           Assigner.Typing var2 = this.typing;
                           ForCurrent var4 = (ForCurrent)var1;
                           Assigner.Typing var3 = var4.typing;
                           if (var3 != null) {
                              if (var2 != null) {
                                 if (!var2.equals(var3)) {
                                    return false;
                                 }

                                 return this.targetType.equals(var4.targetType);
                              }
                           } else if (var2 == null) {
                              return this.targetType.equals(var4.targetType);
                           }

                           return false;
                        }
                     }

                     public int hashCode() {
                        int var2 = (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31;
                        Assigner.Typing var3 = this.typing;
                        int var1 = var2;
                        if (var3 != null) {
                           var1 = var2 + var3.hashCode();
                        }

                        return var1;
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        TypeDescription.Generic var6 = this.targetType;
                        Assigner.Typing var5 = this.typing;
                        if (var5 != null) {
                           var2 = var5;
                        }

                        return new Resolved(var6, var1, var2);
                     }

                     protected static enum Factory implements Factory<Current> {
                        private static final Factory[] $VALUES;
                        private static final MethodDescription.InDefinedShape CURRENT_TYPING;
                        INSTANCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           CURRENT_TYPING = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Current.class).getDeclaredMethods().filter(ElementMatchers.named("typing"))).getOnly();
                        }

                        public Class<Current> getAnnotationType() {
                           return Current.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<Current> var2) {
                           return new ForCurrent(var1.getDeclaringType().asGenericType(), (Assigner.Typing)((EnumerationDescription)var2.getValue(CURRENT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class));
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Current> var2) {
                           return new ForCurrent(var1.getType(), (Assigner.Typing)((EnumerationDescription)var2.getValue(CURRENT_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class));
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final Assigner assigner;
                        private final TypeDescription.Generic targetType;
                        private final Assigner.Typing typing;

                        public Resolved(TypeDescription.Generic var1, Assigner var2, Assigner.Typing var3) {
                           this.targetType = var1;
                           this.assigner = var2;
                           this.typing = var3;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           StackManipulation var9 = this.assigner.assign(var5, this.targetType, this.typing);
                           if (var9.isValid()) {
                              return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var5).loadFrom(var8), var9});
                           } else {
                              StringBuilder var10 = new StringBuilder();
                              var10.append("Cannot assign ");
                              var10.append(var5);
                              var10.append(" to ");
                              var10.append(this.targetType);
                              throw new IllegalStateException(var10.toString());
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
                              Assigner.Typing var2 = this.typing;
                              Resolved var3 = (Resolved)var1;
                              if (!var2.equals(var3.typing)) {
                                 return false;
                              } else if (!this.targetType.equals(var3.targetType)) {
                                 return false;
                              } else {
                                 return this.assigner.equals(var3.assigner);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public abstract static class ForField implements OffsetMapping {
                     private static final MethodDescription.InDefinedShape FIELD_VALUE_DECLARING_TYPE;
                     private static final MethodDescription.InDefinedShape FIELD_VALUE_TYPING;
                     private static final MethodDescription.InDefinedShape FIELD_VALUE_VALUE;
                     private final TypeDescription.Generic target;
                     @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                     @MaybeNull
                     private final Assigner.Typing typing;

                     static {
                        MethodList var0 = TypeDescription.ForLoadedType.of(FieldValue.class).getDeclaredMethods();
                        FIELD_VALUE_VALUE = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("value"))).getOnly();
                        FIELD_VALUE_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("declaringType"))).getOnly();
                        FIELD_VALUE_TYPING = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("typing"))).getOnly();
                     }

                     protected ForField(TypeDescription.Generic var1, @MaybeNull Assigner.Typing var2) {
                        this.target = var1;
                        this.typing = var2;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           Assigner.Typing var2 = this.typing;
                           ForField var3 = (ForField)var1;
                           Assigner.Typing var4 = var3.typing;
                           if (var4 != null) {
                              if (var2 != null) {
                                 if (!var2.equals(var4)) {
                                    return false;
                                 }

                                 return this.target.equals(var3.target);
                              }
                           } else if (var2 == null) {
                              return this.target.equals(var3.target);
                           }

                           return false;
                        }
                     }

                     public int hashCode() {
                        int var2 = (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31;
                        Assigner.Typing var3 = this.typing;
                        int var1 = var2;
                        if (var3 != null) {
                           var1 = var2 + var3.hashCode();
                        }

                        return var1;
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        FieldDescription var5 = this.resolve(var3, var4);
                        StringBuilder var7;
                        if (!var5.isStatic() && var4.isStatic()) {
                           var7 = new StringBuilder();
                           var7.append("Cannot access non-static field ");
                           var7.append(var5);
                           var7.append(" from static method ");
                           var7.append(var4);
                           throw new IllegalStateException(var7.toString());
                        } else {
                           TypeDescription.Generic var6 = var5.getType();
                           TypeDescription.Generic var11 = this.target;
                           Assigner.Typing var10 = this.typing;
                           if (var10 != null) {
                              var2 = var10;
                           }

                           StackManipulation var9 = var1.assign(var6, var11, var2);
                           if (var9.isValid()) {
                              Object var8;
                              if (var5.isStatic()) {
                                 var8 = StackManipulation.Trivial.INSTANCE;
                              } else {
                                 var8 = MethodVariableAccess.loadThis();
                              }

                              return new Resolved.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var8, FieldAccess.forField(var5).read(), var9}));
                           } else {
                              var7 = new StringBuilder();
                              var7.append("Cannot assign ");
                              var7.append(var5);
                              var7.append(" to ");
                              var7.append(this.target);
                              throw new IllegalStateException(var7.toString());
                           }
                        }
                     }

                     protected abstract FieldDescription resolve(TypeDescription var1, MethodDescription var2);

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class Resolved extends ForField {
                        private final FieldDescription fieldDescription;

                        public Resolved(TypeDescription.Generic var1, Assigner.Typing var2, FieldDescription var3) {
                           super(var1, var2);
                           this.fieldDescription = var3;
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
                              return this.fieldDescription.equals(((Resolved)var1).fieldDescription);
                           }
                        }

                        public int hashCode() {
                           return super.hashCode() * 31 + this.fieldDescription.hashCode();
                        }

                        protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
                           StringBuilder var3;
                           if (!this.fieldDescription.isStatic() && !this.fieldDescription.getDeclaringType().asErasure().isAssignableFrom(var1)) {
                              var3 = new StringBuilder();
                              var3.append(this.fieldDescription);
                              var3.append(" is no member of ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           } else if (this.fieldDescription.isVisibleTo(var1)) {
                              return this.fieldDescription;
                           } else {
                              var3 = new StringBuilder();
                              var3.append("Cannot access ");
                              var3.append(this.fieldDescription);
                              var3.append(" from ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           }
                        }

                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Factory<T extends Annotation> extends Factory.AbstractBase<T> {
                           private final Class<T> annotationType;
                           private final FieldDescription fieldDescription;
                           private final Assigner.Typing typing;

                           public Factory(Class<T> var1, FieldDescription var2) {
                              this(var1, var2, Assigner.Typing.STATIC);
                           }

                           public Factory(Class<T> var1, FieldDescription var2, Assigner.Typing var3) {
                              this.annotationType = var1;
                              this.fieldDescription = var2;
                              this.typing = var3;
                           }

                           public boolean equals(@MaybeNull Object var1) {
                              if (this == var1) {
                                 return true;
                              } else if (var1 == null) {
                                 return false;
                              } else if (this.getClass() != var1.getClass()) {
                                 return false;
                              } else {
                                 Assigner.Typing var2 = this.typing;
                                 Factory var3 = (Factory)var1;
                                 if (!var2.equals(var3.typing)) {
                                    return false;
                                 } else if (!this.annotationType.equals(var3.annotationType)) {
                                    return false;
                                 } else {
                                    return this.fieldDescription.equals(var3.fieldDescription);
                                 }
                              }
                           }

                           public Class<T> getAnnotationType() {
                              return this.annotationType;
                           }

                           public int hashCode() {
                              return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + this.typing.hashCode();
                           }

                           protected OffsetMapping make(TypeDescription.Generic var1, AnnotationDescription.Loadable<T> var2) {
                              return new Resolved(var1, this.typing, this.fieldDescription);
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public abstract static class Unresolved extends ForField {
                        protected static final String BEAN_PROPERTY = "";
                        private final String name;

                        protected Unresolved(TypeDescription.Generic var1, Assigner.Typing var2, String var3) {
                           super(var1, var2);
                           this.name = var3;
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
                              return this.name.equals(((Unresolved)var1).name);
                           }
                        }

                        protected abstract FieldLocator fieldLocator(TypeDescription var1);

                        public int hashCode() {
                           return super.hashCode() * 31 + this.name.hashCode();
                        }

                        protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
                           FieldLocator var3 = this.fieldLocator(var1);
                           FieldLocator.Resolution var4;
                           if (this.name.equals("")) {
                              var4 = FieldLocator.Resolution.Simple.ofBeanAccessor(var3, var2);
                           } else {
                              var4 = var3.locate(this.name);
                           }

                           if (var4.isResolved()) {
                              return var4.getField();
                           } else {
                              StringBuilder var5 = new StringBuilder();
                              var5.append("Cannot locate field named ");
                              var5.append(this.name);
                              var5.append(" for ");
                              var5.append(var1);
                              throw new IllegalStateException(var5.toString());
                           }
                        }

                        protected static enum Factory implements Factory<FieldValue> {
                           private static final Factory[] $VALUES;
                           INSTANCE;

                           static {
                              Factory var0 = new Factory("INSTANCE", 0);
                              INSTANCE = var0;
                              $VALUES = new Factory[]{var0};
                           }

                           public Class<FieldValue> getAnnotationType() {
                              return FieldValue.class;
                           }

                           public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldValue> var2) {
                              TypeDescription var3 = (TypeDescription)var2.getValue(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.FIELD_VALUE_DECLARING_TYPE).resolve(TypeDescription.class);
                              Object var4;
                              if (var3.represents(Void.TYPE)) {
                                 var4 = new WithImplicitType(var1.getDeclaringType().asGenericType(), var2);
                              } else {
                                 var4 = new WithExplicitType(var1.getDeclaringType().asGenericType(), var2, var3);
                              }

                              return (OffsetMapping)var4;
                           }

                           public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldValue> var2) {
                              TypeDescription var3 = (TypeDescription)var2.getValue(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.FIELD_VALUE_DECLARING_TYPE).resolve(TypeDescription.class);
                              Object var4;
                              if (var3.represents(Void.TYPE)) {
                                 var4 = new WithImplicitType(var1.getType(), var2);
                              } else {
                                 var4 = new WithExplicitType(var1.getType(), var2, var3);
                              }

                              return (OffsetMapping)var4;
                           }
                        }

                        @HashCodeAndEqualsPlugin.Enhance
                        public static class WithExplicitType extends Unresolved {
                           private final TypeDescription declaringType;

                           protected WithExplicitType(TypeDescription.Generic var1, AnnotationDescription.Loadable<FieldValue> var2, TypeDescription var3) {
                              this(var1, (Assigner.Typing)((EnumerationDescription)var2.getValue(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.FIELD_VALUE_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (String)var2.getValue(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.FIELD_VALUE_VALUE).resolve(String.class), var3);
                           }

                           public WithExplicitType(TypeDescription.Generic var1, Assigner.Typing var2, String var3, TypeDescription var4) {
                              super(var1, var2, var3);
                              this.declaringType = var4;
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
                                 return this.declaringType.equals(((WithExplicitType)var1).declaringType);
                              }
                           }

                           protected FieldLocator fieldLocator(TypeDescription var1) {
                              if (!this.declaringType.represents(TargetType.class) && !var1.isAssignableTo(this.declaringType)) {
                                 StringBuilder var2 = new StringBuilder();
                                 var2.append(this.declaringType);
                                 var2.append(" is no super type of ");
                                 var2.append(var1);
                                 throw new IllegalStateException(var2.toString());
                              } else {
                                 return new FieldLocator.ForExactType(TargetType.resolve(this.declaringType, var1));
                              }
                           }

                           public int hashCode() {
                              return super.hashCode() * 31 + this.declaringType.hashCode();
                           }
                        }

                        public static class WithImplicitType extends Unresolved {
                           protected WithImplicitType(TypeDescription.Generic var1, AnnotationDescription.Loadable<FieldValue> var2) {
                              this(var1, (Assigner.Typing)((EnumerationDescription)var2.getValue(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.FIELD_VALUE_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (String)var2.getValue(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForField.FIELD_VALUE_VALUE).resolve(String.class));
                           }

                           public WithImplicitType(TypeDescription.Generic var1, Assigner.Typing var2, String var3) {
                              super(var1, var2, var3);
                           }

                           protected FieldLocator fieldLocator(TypeDescription var1) {
                              return new FieldLocator.ForClassHierarchy(var1);
                           }
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public abstract static class ForFieldHandle implements OffsetMapping {
                     private final Access access;

                     protected ForFieldHandle(Access var1) {
                        this.access = var1;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.access.equals(((ForFieldHandle)var1).access);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.access.hashCode();
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        FieldDescription var5 = this.resolve(var3, var4);
                        if (!var5.isStatic() && var4.isStatic()) {
                           StringBuilder var6 = new StringBuilder();
                           var6.append("Cannot access non-static field ");
                           var6.append(var5);
                           var6.append(" from static method ");
                           var6.append(var4);
                           throw new IllegalStateException(var6.toString());
                        } else {
                           return var5.isStatic() ? new Resolved.ForStackManipulation(this.access.resolve((FieldDescription.InDefinedShape)var5.asDefined()).toStackManipulation()) : new Resolved.ForStackManipulation(new StackManipulation.Compound(new StackManipulation[]{this.access.resolve((FieldDescription.InDefinedShape)var5.asDefined()).toStackManipulation(), MethodVariableAccess.REFERENCE.loadFrom(0), MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)})))))}));
                        }
                     }

                     protected abstract FieldDescription resolve(TypeDescription var1, MethodDescription var2);

                     public static enum Access {
                        private static final Access[] $VALUES;
                        GETTER,
                        SETTER;

                        static {
                           Access var0 = new Access("GETTER", 0) {
                              protected JavaConstant.MethodHandle resolve(FieldDescription.InDefinedShape var1) {
                                 return JavaConstant.MethodHandle.ofGetter(var1);
                              }
                           };
                           GETTER = var0;
                           Access var1 = new Access("SETTER", 1) {
                              protected JavaConstant.MethodHandle resolve(FieldDescription.InDefinedShape var1) {
                                 return JavaConstant.MethodHandle.ofSetter(var1);
                              }
                           };
                           SETTER = var1;
                           $VALUES = new Access[]{var0, var1};
                        }

                        private Access() {
                        }

                        // $FF: synthetic method
                        Access(Object var3) {
                           this();
                        }

                        protected abstract JavaConstant.MethodHandle resolve(FieldDescription.InDefinedShape var1);
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class Resolved extends ForFieldHandle {
                        private final FieldDescription fieldDescription;

                        public Resolved(Access var1, FieldDescription var2) {
                           super(var1);
                           this.fieldDescription = var2;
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
                              return this.fieldDescription.equals(((Resolved)var1).fieldDescription);
                           }
                        }

                        public int hashCode() {
                           return super.hashCode() * 31 + this.fieldDescription.hashCode();
                        }

                        protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
                           StringBuilder var3;
                           if (!this.fieldDescription.isStatic() && !this.fieldDescription.getDeclaringType().asErasure().isAssignableFrom(var1)) {
                              var3 = new StringBuilder();
                              var3.append(this.fieldDescription);
                              var3.append(" is no member of ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           } else if (this.fieldDescription.isVisibleTo(var1)) {
                              return this.fieldDescription;
                           } else {
                              var3 = new StringBuilder();
                              var3.append("Cannot access ");
                              var3.append(this.fieldDescription);
                              var3.append(" from ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           }
                        }

                        @HashCodeAndEqualsPlugin.Enhance
                        public static class Factory<T extends Annotation> implements Factory<T> {
                           private final Access access;
                           private final Class<T> annotationType;
                           private final FieldDescription fieldDescription;

                           public Factory(Class<T> var1, FieldDescription var2, Access var3) {
                              this.annotationType = var1;
                              this.fieldDescription = var2;
                              this.access = var3;
                           }

                           public boolean equals(@MaybeNull Object var1) {
                              if (this == var1) {
                                 return true;
                              } else if (var1 == null) {
                                 return false;
                              } else if (this.getClass() != var1.getClass()) {
                                 return false;
                              } else {
                                 Access var2 = this.access;
                                 Factory var3 = (Factory)var1;
                                 if (!var2.equals(var3.access)) {
                                    return false;
                                 } else if (!this.annotationType.equals(var3.annotationType)) {
                                    return false;
                                 } else {
                                    return this.fieldDescription.equals(var3.fieldDescription);
                                 }
                              }
                           }

                           public Class<T> getAnnotationType() {
                              return this.annotationType;
                           }

                           public int hashCode() {
                              return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.fieldDescription.hashCode()) * 31 + this.access.hashCode();
                           }

                           public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2) {
                              throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                           }

                           public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2) {
                              if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                 return new Resolved(this.access, this.fieldDescription);
                              } else {
                                 StringBuilder var3 = new StringBuilder();
                                 var3.append("Cannot assign method handle to ");
                                 var3.append(var1);
                                 throw new IllegalStateException(var3.toString());
                              }
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public abstract static class Unresolved extends ForFieldHandle {
                        protected static final String BEAN_PROPERTY = "";
                        private final String name;

                        public Unresolved(Access var1, String var2) {
                           super(var1);
                           this.name = var2;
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
                              return this.name.equals(((Unresolved)var1).name);
                           }
                        }

                        protected abstract FieldLocator fieldLocator(TypeDescription var1);

                        public int hashCode() {
                           return super.hashCode() * 31 + this.name.hashCode();
                        }

                        protected FieldDescription resolve(TypeDescription var1, MethodDescription var2) {
                           FieldLocator var3 = this.fieldLocator(var1);
                           FieldLocator.Resolution var4;
                           if (this.name.equals("")) {
                              var4 = FieldLocator.Resolution.Simple.ofBeanAccessor(var3, var2);
                           } else {
                              var4 = var3.locate(this.name);
                           }

                           if (var4.isResolved()) {
                              return var4.getField();
                           } else {
                              StringBuilder var5 = new StringBuilder();
                              var5.append("Cannot locate field named ");
                              var5.append(this.name);
                              var5.append(" for ");
                              var5.append(var1);
                              throw new IllegalStateException(var5.toString());
                           }
                        }

                        protected static enum GetterFactory implements Factory<FieldGetterHandle> {
                           private static final GetterFactory[] $VALUES;
                           private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_DECLARING_TYPE;
                           private static final MethodDescription.InDefinedShape FIELD_GETTER_HANDLE_VALUE;
                           INSTANCE;

                           static {
                              GetterFactory var0 = new GetterFactory("INSTANCE", 0);
                              INSTANCE = var0;
                              $VALUES = new GetterFactory[]{var0};
                              MethodList var1 = TypeDescription.ForLoadedType.of(FieldGetterHandle.class).getDeclaredMethods();
                              FIELD_GETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                              FIELD_GETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
                           }

                           public Class<FieldGetterHandle> getAnnotationType() {
                              return FieldGetterHandle.class;
                           }

                           public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldGetterHandle> var2) {
                              throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                           }

                           public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldGetterHandle> var2) {
                              if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                 TypeDescription var3 = (TypeDescription)var2.getValue(FIELD_GETTER_HANDLE_DECLARING_TYPE).resolve(TypeDescription.class);
                                 Object var4;
                                 if (var3.represents(Void.TYPE)) {
                                    var4 = new WithImplicitType(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForFieldHandle.Access.GETTER, (String)var2.getValue(FIELD_GETTER_HANDLE_VALUE).resolve(String.class));
                                 } else {
                                    var4 = new WithExplicitType(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForFieldHandle.Access.GETTER, (String)var2.getValue(FIELD_GETTER_HANDLE_VALUE).resolve(String.class), var3);
                                 }

                                 return (OffsetMapping)var4;
                              } else {
                                 StringBuilder var5 = new StringBuilder();
                                 var5.append("Cannot assign method handle to ");
                                 var5.append(var1);
                                 throw new IllegalStateException(var5.toString());
                              }
                           }
                        }

                        protected static enum SetterFactory implements Factory<FieldSetterHandle> {
                           private static final SetterFactory[] $VALUES;
                           private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_DECLARING_TYPE;
                           private static final MethodDescription.InDefinedShape FIELD_SETTER_HANDLE_VALUE;
                           INSTANCE;

                           static {
                              SetterFactory var0 = new SetterFactory("INSTANCE", 0);
                              INSTANCE = var0;
                              $VALUES = new SetterFactory[]{var0};
                              MethodList var1 = TypeDescription.ForLoadedType.of(FieldSetterHandle.class).getDeclaredMethods();
                              FIELD_SETTER_HANDLE_VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
                              FIELD_SETTER_HANDLE_DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
                           }

                           public Class<FieldSetterHandle> getAnnotationType() {
                              return FieldSetterHandle.class;
                           }

                           public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldSetterHandle> var2) {
                              throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                           }

                           public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<FieldSetterHandle> var2) {
                              if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                                 TypeDescription var3 = (TypeDescription)var2.getValue(FIELD_SETTER_HANDLE_DECLARING_TYPE).resolve(TypeDescription.class);
                                 Object var4;
                                 if (var3.represents(Void.TYPE)) {
                                    var4 = new WithImplicitType(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForFieldHandle.Access.SETTER, (String)var2.getValue(FIELD_SETTER_HANDLE_VALUE).resolve(String.class));
                                 } else {
                                    var4 = new WithExplicitType(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForFieldHandle.Access.SETTER, (String)var2.getValue(FIELD_SETTER_HANDLE_VALUE).resolve(String.class), var3);
                                 }

                                 return (OffsetMapping)var4;
                              } else {
                                 StringBuilder var5 = new StringBuilder();
                                 var5.append("Cannot assign method handle to ");
                                 var5.append(var1);
                                 throw new IllegalStateException(var5.toString());
                              }
                           }
                        }

                        @HashCodeAndEqualsPlugin.Enhance
                        public static class WithExplicitType extends Unresolved {
                           private final TypeDescription declaringType;

                           public WithExplicitType(Access var1, String var2, TypeDescription var3) {
                              super(var1, var2);
                              this.declaringType = var3;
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
                                 return this.declaringType.equals(((WithExplicitType)var1).declaringType);
                              }
                           }

                           protected FieldLocator fieldLocator(TypeDescription var1) {
                              if (!this.declaringType.represents(TargetType.class) && !var1.isAssignableTo(this.declaringType)) {
                                 StringBuilder var2 = new StringBuilder();
                                 var2.append(this.declaringType);
                                 var2.append(" is no super type of ");
                                 var2.append(var1);
                                 throw new IllegalStateException(var2.toString());
                              } else {
                                 return new FieldLocator.ForExactType(TargetType.resolve(this.declaringType, var1));
                              }
                           }

                           public int hashCode() {
                              return super.hashCode() * 31 + this.declaringType.hashCode();
                           }
                        }

                        public static class WithImplicitType extends Unresolved {
                           public WithImplicitType(Access var1, String var2) {
                              super(var1, var2);
                           }

                           protected FieldLocator fieldLocator(TypeDescription var1) {
                              return new FieldLocator.ForClassHierarchy(var1);
                           }
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForOrigin implements OffsetMapping {
                     private final Sort sort;
                     private final Source source;

                     protected ForOrigin(Sort var1, Source var2) {
                        this.sort = var1;
                        this.source = var2;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           Sort var2 = this.sort;
                           ForOrigin var3 = (ForOrigin)var1;
                           if (!var2.equals(var3.sort)) {
                              return false;
                           } else {
                              return this.source.equals(var3.source);
                           }
                        }
                     }

                     public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.sort.hashCode()) * 31 + this.source.hashCode();
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        return new Resolved(this.sort, this.source, var4);
                     }

                     protected static enum Factory implements Factory<Origin> {
                        private static final Factory[] $VALUES;
                        INSTANCE;

                        private static final MethodDescription.InDefinedShape ORIGIN_TYPE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           ORIGIN_TYPE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Origin.class).getDeclaredMethods().filter(ElementMatchers.named("source"))).getOnly();
                        }

                        public Class<Origin> getAnnotationType() {
                           return Origin.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<Origin> var2) {
                           throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<Origin> var2) {
                           Sort var3;
                           if (var1.getType().asErasure().represents(Class.class)) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.TYPE;
                           } else if (var1.getType().asErasure().represents(Method.class)) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.METHOD;
                           } else if (var1.getType().asErasure().represents(Constructor.class)) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.CONSTRUCTOR;
                           } else if (var1.getType().asErasure().represents(Field.class)) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.FIELD;
                           } else if (JavaType.EXECUTABLE.getTypeStub().equals(var1.getType().asErasure())) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.EXECUTABLE;
                           } else if (JavaType.METHOD_HANDLE.getTypeStub().equals(var1.getType().asErasure())) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.METHOD_HANDLE;
                           } else if (JavaType.METHOD_TYPE.getTypeStub().equals(var1.getType().asErasure())) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.METHOD_TYPE;
                           } else if (JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().equals(var1.getType().asErasure())) {
                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.LOOKUP;
                           } else {
                              if (!var1.getType().asErasure().isAssignableFrom(String.class)) {
                                 StringBuilder var4 = new StringBuilder();
                                 var4.append("Non-supported type ");
                                 var4.append(var1.getType());
                                 var4.append(" for @Origin annotation");
                                 throw new IllegalStateException(var4.toString());
                              }

                              var3 = MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForOrigin.Sort.STRING;
                           }

                           return new ForOrigin(var3, (Source)((EnumerationDescription)var2.getValue(ORIGIN_TYPE).resolve(EnumerationDescription.class)).load(Source.class));
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final MethodDescription instrumentedMethod;
                        private final Sort sort;
                        private final Source source;

                        protected Resolved(Sort var1, Source var2, MethodDescription var3) {
                           this.sort = var1;
                           this.source = var2;
                           this.instrumentedMethod = var3;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           if (this.source.isRepresentable(this.sort, var2, this.instrumentedMethod)) {
                              return this.source.resolve(this.sort, var2, var3, var4, this.instrumentedMethod);
                           } else {
                              StringBuilder var9 = new StringBuilder();
                              var9.append("Cannot represent ");
                              var9.append(this.sort);
                              var9.append(" for ");
                              var9.append(this.source);
                              var9.append(" in ");
                              var9.append(this.instrumentedMethod);
                              throw new IllegalStateException(var9.toString());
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
                              Sort var2 = this.sort;
                              Resolved var3 = (Resolved)var1;
                              if (!var2.equals(var3.sort)) {
                                 return false;
                              } else if (!this.source.equals(var3.source)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.sort.hashCode()) * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }

                     protected static enum Sort {
                        private static final Sort[] $VALUES;
                        CONSTRUCTOR,
                        EXECUTABLE,
                        FIELD,
                        LOOKUP,
                        METHOD,
                        METHOD_HANDLE,
                        METHOD_TYPE,
                        STRING,
                        TYPE;

                        static {
                           Sort var5 = new Sort("METHOD", 0) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 boolean var2;
                                 if (var1 instanceof MethodDescription && ((MethodDescription)var1).isMethod()) {
                                    var2 = true;
                                 } else {
                                    var2 = false;
                                 }

                                 return var2;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return MethodConstant.of((MethodDescription.InDefinedShape)((MethodDescription)var1).asDefined());
                              }
                           };
                           METHOD = var5;
                           Sort var0 = new Sort("CONSTRUCTOR", 1) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 boolean var2;
                                 if (var1 instanceof MethodDescription && ((MethodDescription)var1).isConstructor()) {
                                    var2 = true;
                                 } else {
                                    var2 = false;
                                 }

                                 return var2;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return MethodConstant.of((MethodDescription.InDefinedShape)((MethodDescription)var1).asDefined());
                              }
                           };
                           CONSTRUCTOR = var0;
                           Sort var8 = new Sort("FIELD", 2) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return var1 instanceof FieldDescription;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return new FieldConstant((FieldDescription.InDefinedShape)((FieldDescription)var1).asDefined());
                              }
                           };
                           FIELD = var8;
                           Sort var1 = new Sort("EXECUTABLE", 3) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return var1 instanceof MethodDescription;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return MethodConstant.of((MethodDescription.InDefinedShape)((MethodDescription)var1).asDefined());
                              }
                           };
                           EXECUTABLE = var1;
                           Sort var6 = new Sort("TYPE", 4) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return true;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return ClassConstant.of(var1.getDeclaringType().asErasure());
                              }
                           };
                           TYPE = var6;
                           Sort var4 = new Sort("LOOKUP", 5) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return true;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return MethodInvocation.lookup();
                              }
                           };
                           LOOKUP = var4;
                           Sort var2 = new Sort("METHOD_HANDLE", 6) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return true;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 JavaConstant.MethodHandle var4;
                                 if (var1 instanceof MethodDescription) {
                                    var4 = JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)((MethodDescription)var1).asDefined());
                                 } else {
                                    if (!(var1 instanceof FieldDescription)) {
                                       StringBuilder var5 = new StringBuilder();
                                       var5.append("Unexpected byte code element: ");
                                       var5.append(var1);
                                       throw new IllegalStateException(var5.toString());
                                    }

                                    if (var3.represents(Void.TYPE)) {
                                       var4 = JavaConstant.MethodHandle.ofSetter((FieldDescription.InDefinedShape)((FieldDescription)var1).asDefined());
                                    } else {
                                       var4 = JavaConstant.MethodHandle.ofGetter((FieldDescription.InDefinedShape)((FieldDescription)var1).asDefined());
                                    }
                                 }

                                 return var4.toStackManipulation();
                              }
                           };
                           METHOD_HANDLE = var2;
                           Sort var3 = new Sort("METHOD_TYPE", 7) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return true;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return JavaConstant.MethodType.of(var3, var2).toStackManipulation();
                              }
                           };
                           METHOD_TYPE = var3;
                           Sort var7 = new Sort("STRING", 8) {
                              protected boolean isRepresentable(ByteCodeElement.Member var1) {
                                 return true;
                              }

                              protected StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3) {
                                 return new TextConstant(var1.toString());
                              }
                           };
                           STRING = var7;
                           $VALUES = new Sort[]{var5, var0, var8, var1, var6, var4, var2, var3, var7};
                        }

                        private Sort() {
                        }

                        // $FF: synthetic method
                        Sort(Object var3) {
                           this();
                        }

                        protected abstract boolean isRepresentable(ByteCodeElement.Member var1);

                        protected abstract StackManipulation resolve(ByteCodeElement.Member var1, List<TypeDescription> var2, TypeDescription var3);
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForSelfCallHandle implements OffsetMapping {
                     private final boolean bound;
                     private final Source source;

                     public ForSelfCallHandle(Source var1, boolean var2) {
                        this.source = var1;
                        this.bound = var2;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           boolean var2 = this.bound;
                           ForSelfCallHandle var3 = (ForSelfCallHandle)var1;
                           if (var2 != var3.bound) {
                              return false;
                           } else {
                              return this.source.equals(var3.source);
                           }
                        }
                     }

                     public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.bound;
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        Object var5;
                        if (this.bound) {
                           var5 = new Bound(this.source, var4);
                        } else {
                           var5 = new Unbound(this.source, var4);
                        }

                        return (Resolved)var5;
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Bound implements Resolved {
                        private final MethodDescription instrumentedMethod;
                        private final Source source;

                        protected Bound(Source var1, MethodDescription var2) {
                           this.source = var1;
                           this.instrumentedMethod = var2;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           Source.Value var10 = this.source.self(var3, var7, var2, this.instrumentedMethod);
                           List var13 = this.source.arguments(false, var3, var7, var2, this.instrumentedMethod);
                           int var9 = var13.size();
                           byte var15;
                           if (var10 == null) {
                              var15 = 0;
                           } else {
                              var15 = 2;
                           }

                           ArrayList var12 = new ArrayList(var9 + var15 + 1 + (var13.isEmpty() ^ 1));
                           var12.add(this.source.handle(var6, this.instrumentedMethod).toStackManipulation());
                           if (var10 != null) {
                              var12.add(MethodVariableAccess.of(var10.getTypeDescription()).loadFrom(var10.getOffset()));
                              var12.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)}))))));
                           }

                           if (!var13.isEmpty()) {
                              Iterator var11 = var13.iterator();

                              while(var11.hasNext()) {
                                 Source.Value var14 = (Source.Value)var11.next();
                                 var12.add(MethodVariableAccess.of(var14.getTypeDescription()).loadFrom(var14.getOffset()));
                              }

                              var12.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class)}))))));
                           }

                           return new StackManipulation.Compound(var12);
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Source var2 = this.source;
                              Bound var3 = (Bound)var1;
                              if (!var2.equals(var3.source)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }

                     protected static enum Factory implements Factory<SelfCallHandle> {
                        private static final Factory[] $VALUES;
                        private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_BOUND;
                        private static final MethodDescription.InDefinedShape ALL_ARGUMENTS_SOURCE;
                        INSTANCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           MethodList var1 = TypeDescription.ForLoadedType.of(SelfCallHandle.class).getDeclaredMethods();
                           ALL_ARGUMENTS_SOURCE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("source"))).getOnly();
                           ALL_ARGUMENTS_BOUND = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("bound"))).getOnly();
                        }

                        public Class<SelfCallHandle> getAnnotationType() {
                           return SelfCallHandle.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<SelfCallHandle> var2) {
                           throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<SelfCallHandle> var2) {
                           if (var1.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
                              return new ForSelfCallHandle((Source)((EnumerationDescription)var2.getValue(ALL_ARGUMENTS_SOURCE).resolve(EnumerationDescription.class)).load(Source.class), (Boolean)var2.getValue(ALL_ARGUMENTS_BOUND).resolve(Boolean.class));
                           } else {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Cannot assign method handle to ");
                              var3.append(var1);
                              throw new IllegalStateException(var3.toString());
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Unbound implements Resolved {
                        private final MethodDescription instrumentedMethod;
                        private final Source source;

                        protected Unbound(Source var1, MethodDescription var2) {
                           this.source = var1;
                           this.instrumentedMethod = var2;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           return this.source.handle(var6, this.instrumentedMethod).toStackManipulation();
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Source var2 = this.source;
                              Unbound var3 = (Unbound)var1;
                              if (!var2.equals(var3.source)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForStackManipulation implements OffsetMapping {
                     private final StackManipulation stackManipulation;
                     private final TypeDescription.Generic targetType;
                     private final TypeDescription.Generic typeDescription;

                     public ForStackManipulation(StackManipulation var1, TypeDescription.Generic var2, TypeDescription.Generic var3) {
                        this.targetType = var3;
                        this.stackManipulation = var1;
                        this.typeDescription = var2;
                     }

                     public static <S extends Annotation> Factory<S> of(Class<S> var0, @MaybeNull Object var1) {
                        Object var2;
                        if (var1 == null) {
                           var2 = new OfDefaultValue(var0);
                        } else {
                           var2 = new Factory(var0, ConstantValue.Simple.wrap(var1));
                        }

                        return (Factory)var2;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           StackManipulation var2 = this.stackManipulation;
                           ForStackManipulation var3 = (ForStackManipulation)var1;
                           if (!var2.equals(var3.stackManipulation)) {
                              return false;
                           } else if (!this.typeDescription.equals(var3.typeDescription)) {
                              return false;
                           } else {
                              return this.targetType.equals(var3.targetType);
                           }
                        }
                     }

                     public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.targetType.hashCode();
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        return new Resolved(var1, var2, this.stackManipulation, this.typeDescription, this.targetType);
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class Factory<T extends Annotation> extends Factory.AbstractBase<T> {
                        private final Class<T> annotationType;
                        private final StackManipulation stackManipulation;
                        private final TypeDescription.Generic typeDescription;

                        public Factory(Class<T> var1, StackManipulation var2, TypeDescription.Generic var3) {
                           this.annotationType = var1;
                           this.stackManipulation = var2;
                           this.typeDescription = var3;
                        }

                        public Factory(Class<T> var1, ConstantValue var2) {
                           this(var1, var2.toStackManipulation(), var2.getTypeDescription().asGenericType());
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Class var2 = this.annotationType;
                              Factory var3 = (Factory)var1;
                              if (!var2.equals(var3.annotationType)) {
                                 return false;
                              } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                                 return false;
                              } else {
                                 return this.typeDescription.equals(var3.typeDescription);
                              }
                           }
                        }

                        public Class<T> getAnnotationType() {
                           return this.annotationType;
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
                        }

                        protected OffsetMapping make(TypeDescription.Generic var1, AnnotationDescription.Loadable<T> var2) {
                           return new ForStackManipulation(this.stackManipulation, this.typeDescription, var1);
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class OfAnnotationProperty<T extends Annotation> extends Factory.WithParameterSupportOnly<T> {
                        private final Class<T> annotationType;
                        private final MethodDescription.InDefinedShape property;

                        protected OfAnnotationProperty(Class<T> var1, MethodDescription.InDefinedShape var2) {
                           this.annotationType = var1;
                           this.property = var2;
                        }

                        public static <S extends Annotation> Factory<S> of(Class<S> var0, String var1) {
                           if (var0.isAnnotation()) {
                              try {
                                 MethodDescription.ForLoadedMethod var6 = new MethodDescription.ForLoadedMethod(var0.getMethod(var1));
                                 OfAnnotationProperty var7 = new OfAnnotationProperty(var0, var6);
                                 return var7;
                              } catch (NoSuchMethodException var4) {
                                 StringBuilder var2 = new StringBuilder();
                                 var2.append("Cannot find a property ");
                                 var2.append(var1);
                                 var2.append(" on ");
                                 var2.append(var0);
                                 throw new IllegalArgumentException(var2.toString(), var4);
                              }
                           } else {
                              StringBuilder var5 = new StringBuilder();
                              var5.append("Not an annotation type: ");
                              var5.append(var0);
                              throw new IllegalArgumentException(var5.toString());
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
                              Class var2 = this.annotationType;
                              OfAnnotationProperty var3 = (OfAnnotationProperty)var1;
                              if (!var2.equals(var3.annotationType)) {
                                 return false;
                              } else {
                                 return this.property.equals(var3.property);
                              }
                           }
                        }

                        public Class<T> getAnnotationType() {
                           return this.annotationType;
                        }

                        public int hashCode() {
                           return (this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.property.hashCode();
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2) {
                           ConstantValue var4 = ConstantValue.Simple.wrapOrNull(var2.getValue(this.property).resolve());
                           if (var4 != null) {
                              return new ForStackManipulation(var4.toStackManipulation(), var4.getTypeDescription().asGenericType(), var1.getType());
                           } else {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Not a constant value property: ");
                              var3.append(this.property);
                              throw new IllegalStateException(var3.toString());
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class OfDefaultValue<T extends Annotation> implements Factory<T> {
                        private final Class<T> annotationType;

                        public OfDefaultValue(Class<T> var1) {
                           this.annotationType = var1;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              return this.annotationType.equals(((OfDefaultValue)var1).annotationType);
                           }
                        }

                        public Class<T> getAnnotationType() {
                           return this.annotationType;
                        }

                        public int hashCode() {
                           return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2) {
                           throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<T> var2) {
                           return new ForStackManipulation(DefaultValue.of(var1.getType()), var1.getType(), var1.getType());
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class OfDynamicInvocation<T extends Annotation> extends Factory.AbstractBase<T> {
                        private final Class<T> annotationType;
                        private final List<? extends JavaConstant> arguments;
                        private final MethodDescription.InDefinedShape bootstrapMethod;

                        public OfDynamicInvocation(Class<T> var1, MethodDescription.InDefinedShape var2, List<? extends JavaConstant> var3) {
                           this.annotationType = var1;
                           this.bootstrapMethod = var2;
                           this.arguments = var3;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Class var2 = this.annotationType;
                              OfDynamicInvocation var3 = (OfDynamicInvocation)var1;
                              if (!var2.equals(var3.annotationType)) {
                                 return false;
                              } else if (!this.bootstrapMethod.equals(var3.bootstrapMethod)) {
                                 return false;
                              } else {
                                 return this.arguments.equals(var3.arguments);
                              }
                           }
                        }

                        public Class<T> getAnnotationType() {
                           return this.annotationType;
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.bootstrapMethod.hashCode()) * 31 + this.arguments.hashCode();
                        }

                        protected OffsetMapping make(TypeDescription.Generic var1, AnnotationDescription.Loadable<T> var2) {
                           StringBuilder var3;
                           if (var1.isInterface()) {
                              if (var1.getInterfaces().isEmpty()) {
                                 if (var1.isPublic()) {
                                    MethodList var4 = (MethodList)var1.getDeclaredMethods().filter(ElementMatchers.isAbstract());
                                    if (var4.size() == 1) {
                                       return new ForStackManipulation(MethodInvocation.invoke(this.bootstrapMethod).dynamic(((MethodDescription)var4.getOnly()).getInternalName(), var1.asErasure(), Collections.emptyList(), this.arguments), var1, var1);
                                    } else {
                                       var3 = new StringBuilder();
                                       var3.append(var1);
                                       var3.append(" must declare exactly one abstract method");
                                       throw new IllegalArgumentException(var3.toString());
                                    }
                                 } else {
                                    var3 = new StringBuilder();
                                    var3.append(var1);
                                    var3.append(" is mot public");
                                    throw new IllegalArgumentException(var3.toString());
                                 }
                              } else {
                                 var3 = new StringBuilder();
                                 var3.append(var1);
                                 var3.append(" must not extend other interfaces");
                                 throw new IllegalArgumentException(var3.toString());
                              }
                           } else {
                              var3 = new StringBuilder();
                              var3.append(var1);
                              var3.append(" is not an interface");
                              throw new IllegalArgumentException(var3.toString());
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class OfSerializedConstant<T extends Annotation> extends Factory.AbstractBase<T> {
                        private final Class<T> annotationType;
                        private final StackManipulation deserialization;
                        private final TypeDescription.Generic typeDescription;

                        protected OfSerializedConstant(Class<T> var1, StackManipulation var2, TypeDescription.Generic var3) {
                           this.annotationType = var1;
                           this.deserialization = var2;
                           this.typeDescription = var3;
                        }

                        public static <S extends Annotation, U extends Serializable> Factory<S> of(Class<S> var0, U var1, Class<? super U> var2) {
                           if (var2.isInstance(var1)) {
                              return new OfSerializedConstant(var0, SerializedConstant.of(var1), TypeDescription.ForLoadedType.of(var2).asGenericType());
                           } else {
                              StringBuilder var3 = new StringBuilder();
                              var3.append(var1);
                              var3.append(" is no instance of ");
                              var3.append(var2);
                              throw new IllegalArgumentException(var3.toString());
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
                              Class var2 = this.annotationType;
                              OfSerializedConstant var3 = (OfSerializedConstant)var1;
                              if (!var2.equals(var3.annotationType)) {
                                 return false;
                              } else if (!this.deserialization.equals(var3.deserialization)) {
                                 return false;
                              } else {
                                 return this.typeDescription.equals(var3.typeDescription);
                              }
                           }
                        }

                        public Class<T> getAnnotationType() {
                           return this.annotationType;
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.annotationType.hashCode()) * 31 + this.deserialization.hashCode()) * 31 + this.typeDescription.hashCode();
                        }

                        protected OffsetMapping make(TypeDescription.Generic var1, AnnotationDescription.Loadable<T> var2) {
                           return new ForStackManipulation(this.deserialization, this.typeDescription, var1);
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final Assigner assigner;
                        private final StackManipulation stackManipulation;
                        private final TypeDescription.Generic targetType;
                        private final TypeDescription.Generic typeDescription;
                        private final Assigner.Typing typing;

                        protected Resolved(Assigner var1, Assigner.Typing var2, StackManipulation var3, TypeDescription.Generic var4, TypeDescription.Generic var5) {
                           this.assigner = var1;
                           this.typing = var2;
                           this.stackManipulation = var3;
                           this.typeDescription = var4;
                           this.targetType = var5;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           StackManipulation var9 = this.assigner.assign(this.typeDescription, this.targetType, this.typing);
                           if (var9.isValid()) {
                              return new StackManipulation.Compound(new StackManipulation[]{this.stackManipulation, var9});
                           } else {
                              StringBuilder var10 = new StringBuilder();
                              var10.append("Cannot assign ");
                              var10.append(this.typeDescription);
                              var10.append(" to ");
                              var10.append(this.targetType);
                              throw new IllegalStateException(var10.toString());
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
                              Assigner.Typing var2 = this.typing;
                              Resolved var3 = (Resolved)var1;
                              if (!var2.equals(var3.typing)) {
                                 return false;
                              } else if (!this.assigner.equals(var3.assigner)) {
                                 return false;
                              } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                                 return false;
                              } else if (!this.typeDescription.equals(var3.typeDescription)) {
                                 return false;
                              } else {
                                 return this.targetType.equals(var3.targetType);
                              }
                           }
                        }

                        public int hashCode() {
                           return ((((this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode()) * 31 + this.targetType.hashCode();
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForStubValue implements OffsetMapping {
                     private final Source source;

                     protected ForStubValue(Source var1) {
                        this.source = var1;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.source.equals(((ForStubValue)var1).source);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.source.hashCode();
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        return new Resolved(this.source, var4);
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static enum Factory implements Factory<StubValue> {
                        private static final Factory[] $VALUES;
                        INSTANCE;

                        private static final MethodDescription.InDefinedShape STUB_VALUE_SOURCE;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           STUB_VALUE_SOURCE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(StubValue.class).getDeclaredMethods().filter(ElementMatchers.named("source"))).getOnly();
                        }

                        public Class<StubValue> getAnnotationType() {
                           return StubValue.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<StubValue> var2) {
                           throw new UnsupportedOperationException("This factory does not support binding a method receiver");
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<StubValue> var2) {
                           if (var1.getType().represents(Object.class)) {
                              return new ForStubValue((Source)((EnumerationDescription)var2.getValue(STUB_VALUE_SOURCE).resolve(EnumerationDescription.class)).load(Source.class));
                           } else {
                              StringBuilder var3 = new StringBuilder();
                              var3.append("Expected ");
                              var3.append(var1);
                              var3.append(" to declare an Object type");
                              throw new IllegalStateException(var3.toString());
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final MethodDescription instrumentedMethod;
                        private final Source source;

                        protected Resolved(Source var1, MethodDescription var2) {
                           this.source = var1;
                           this.instrumentedMethod = var2;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           return DefaultValue.of(this.source.handle(var6, this.instrumentedMethod).getReturnType());
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Source var2 = this.source;
                              Resolved var3 = (Resolved)var1;
                              if (!var2.equals(var3.source)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return (this.getClass().hashCode() * 31 + this.source.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class ForThisReference implements OffsetMapping {
                     private final boolean optional;
                     private final Source source;
                     private final TypeDescription.Generic targetType;
                     @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                     @MaybeNull
                     private final Assigner.Typing typing;

                     public ForThisReference(TypeDescription.Generic var1, @MaybeNull Assigner.Typing var2, Source var3, boolean var4) {
                        this.targetType = var1;
                        this.typing = var2;
                        this.source = var3;
                        this.optional = var4;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           boolean var2 = this.optional;
                           ForThisReference var5 = (ForThisReference)var1;
                           if (var2 != var5.optional) {
                              return false;
                           } else {
                              label35: {
                                 Assigner.Typing var3 = this.typing;
                                 Assigner.Typing var4 = var5.typing;
                                 if (var4 != null) {
                                    if (var3 != null) {
                                       if (!var3.equals(var4)) {
                                          return false;
                                       }
                                       break label35;
                                    }
                                 } else if (var3 == null) {
                                    break label35;
                                 }

                                 return false;
                              }

                              if (!this.source.equals(var5.source)) {
                                 return false;
                              } else {
                                 return this.targetType.equals(var5.targetType);
                              }
                           }
                        }
                     }

                     public int hashCode() {
                        int var2 = (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31;
                        Assigner.Typing var3 = this.typing;
                        int var1 = var2;
                        if (var3 != null) {
                           var1 = var2 + var3.hashCode();
                        }

                        return (var1 * 31 + this.source.hashCode()) * 31 + this.optional;
                     }

                     public Resolved resolve(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        TypeDescription.Generic var5 = this.targetType;
                        Assigner.Typing var6 = this.typing;
                        if (var6 != null) {
                           var2 = var6;
                        }

                        return new Resolved(var5, var2, this.source, this.optional, var1, var4);
                     }

                     protected static enum Factory implements Factory<This> {
                        private static final Factory[] $VALUES;
                        INSTANCE;

                        private static final MethodDescription.InDefinedShape THIS_OPTIONAL;
                        private static final MethodDescription.InDefinedShape THIS_SOURCE;
                        private static final MethodDescription.InDefinedShape THIS_TYPING;

                        static {
                           Factory var0 = new Factory("INSTANCE", 0);
                           INSTANCE = var0;
                           $VALUES = new Factory[]{var0};
                           MethodList var1 = TypeDescription.ForLoadedType.of(This.class).getDeclaredMethods();
                           THIS_TYPING = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("typing"))).getOnly();
                           THIS_SOURCE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("source"))).getOnly();
                           THIS_OPTIONAL = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("optional"))).getOnly();
                        }

                        public Class<This> getAnnotationType() {
                           return This.class;
                        }

                        public OffsetMapping make(MethodDescription.InDefinedShape var1, AnnotationDescription.Loadable<This> var2) {
                           return new ForThisReference(var1.getDeclaringType().asGenericType(), (Assigner.Typing)((EnumerationDescription)var2.getValue(THIS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Source)((EnumerationDescription)var2.getValue(THIS_SOURCE).resolve(EnumerationDescription.class)).load(Source.class), (Boolean)var2.getValue(THIS_OPTIONAL).resolve(Boolean.class));
                        }

                        public OffsetMapping make(ParameterDescription.InDefinedShape var1, AnnotationDescription.Loadable<This> var2) {
                           return new ForThisReference(var1.getType(), (Assigner.Typing)((EnumerationDescription)var2.getValue(THIS_TYPING).resolve(EnumerationDescription.class)).load(Assigner.Typing.class), (Source)((EnumerationDescription)var2.getValue(THIS_SOURCE).resolve(EnumerationDescription.class)).load(Source.class), (Boolean)var2.getValue(THIS_OPTIONAL).resolve(Boolean.class));
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Resolved implements Resolved {
                        private final Assigner assigner;
                        private final MethodDescription instrumentedMethod;
                        private final boolean optional;
                        private final Source source;
                        private final TypeDescription.Generic targetType;
                        private final Assigner.Typing typing;

                        protected Resolved(TypeDescription.Generic var1, Assigner.Typing var2, Source var3, boolean var4, Assigner var5, MethodDescription var6) {
                           this.targetType = var1;
                           this.typing = var2;
                           this.source = var3;
                           this.optional = var4;
                           this.assigner = var5;
                           this.instrumentedMethod = var6;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           Source.Value var9 = this.source.self(var3, var7, var2, this.instrumentedMethod);
                           if (var9 != null) {
                              StackManipulation var11 = this.assigner.assign(var9.getTypeDescription(), this.targetType, this.typing);
                              if (var11.isValid()) {
                                 return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var9.getTypeDescription()).loadFrom(var9.getOffset()), var11});
                              } else {
                                 StringBuilder var12 = new StringBuilder();
                                 var12.append("Cannot assign ");
                                 var12.append(var9.getTypeDescription());
                                 var12.append(" to ");
                                 var12.append(this.targetType);
                                 throw new IllegalStateException(var12.toString());
                              }
                           } else if (this.optional) {
                              return DefaultValue.of(this.targetType);
                           } else {
                              StringBuilder var10 = new StringBuilder();
                              var10.append("No this reference available for ");
                              var10.append(var2);
                              throw new IllegalStateException(var10.toString());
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
                              boolean var2 = this.optional;
                              Resolved var3 = (Resolved)var1;
                              if (var2 != var3.optional) {
                                 return false;
                              } else if (!this.typing.equals(var3.typing)) {
                                 return false;
                              } else if (!this.source.equals(var3.source)) {
                                 return false;
                              } else if (!this.targetType.equals(var3.targetType)) {
                                 return false;
                              } else if (!this.assigner.equals(var3.assigner)) {
                                 return false;
                              } else {
                                 return this.instrumentedMethod.equals(var3.instrumentedMethod);
                              }
                           }
                        }

                        public int hashCode() {
                           return (((((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.typing.hashCode()) * 31 + this.source.hashCode()) * 31 + this.optional) * 31 + this.assigner.hashCode()) * 31 + this.instrumentedMethod.hashCode();
                        }
                     }
                  }

                  public interface Resolved {
                     StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8);

                     @HashCodeAndEqualsPlugin.Enhance
                     public static class ForStackManipulation implements Resolved {
                        private final StackManipulation stackManipulation;

                        public ForStackManipulation(StackManipulation var1) {
                           this.stackManipulation = var1;
                        }

                        public StackManipulation apply(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, TypeDescription.Generic var5, JavaConstant.MethodHandle var6, Map<Integer, Integer> var7, int var8) {
                           return this.stackManipulation;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              return this.stackManipulation.equals(((ForStackManipulation)var1).stackManipulation);
                           }
                        }

                        public int hashCode() {
                           return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
                        }
                     }
                  }
               }

               public static class WithCustomMapping {
                  private final Dispatcher.Factory dispatcherFactory;
                  private final Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> offsetMappings;

                  protected WithCustomMapping(Dispatcher.Factory var1, Map<Class<? extends Annotation>, OffsetMapping.Factory<?>> var2) {
                     this.dispatcherFactory = var1;
                     this.offsetMappings = var2;
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Class<?> var2) {
                     return this.bind(var1, TypeDescription.ForLoadedType.of(var2));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Enum<?> var2) {
                     return this.bind(var1, (EnumerationDescription)(new EnumerationDescription.ForLoadedEnumeration(var2)));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, @MaybeNull Object var2) {
                     return this.bind(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForStackManipulation.of(var1, var2));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, Field var2) {
                     return this.bind(var1, (FieldDescription)(new FieldDescription.ForLoadedField(var2)));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, OffsetMapping var2) {
                     return this.bind(new OffsetMapping.Factory.Simple(var1, var2));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, EnumerationDescription var2) {
                     return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, ConstantValue.Simple.wrap(var2)));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, FieldDescription var2) {
                     return this.bind(new OffsetMapping.ForField.Resolved.Factory(var1, var2));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, TypeDescription var2) {
                     return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, ConstantValue.Simple.wrap(var2)));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, StackManipulation var2, Type var3) {
                     return this.bind(var1, var2, TypeDefinition.Sort.describe(var3));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, StackManipulation var2, TypeDescription.Generic var3) {
                     return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, var2, var3));
                  }

                  public <T extends Annotation> WithCustomMapping bind(Class<T> var1, ConstantValue var2) {
                     return this.bind(new OffsetMapping.ForStackManipulation.Factory(var1, var2.toStackManipulation(), var2.getTypeDescription().asGenericType()));
                  }

                  public WithCustomMapping bind(OffsetMapping.Factory<?> var1) {
                     LinkedHashMap var2 = new LinkedHashMap(this.offsetMappings);
                     StringBuilder var3;
                     if (var1.getAnnotationType().isAnnotation()) {
                        if (var2.put(var1.getAnnotationType(), var1) == null) {
                           return new WithCustomMapping(this.dispatcherFactory, var2);
                        } else {
                           var3 = new StringBuilder();
                           var3.append("Annotation type already mapped: ");
                           var3.append(var1.getAnnotationType());
                           throw new IllegalArgumentException(var3.toString());
                        }
                     } else {
                        var3 = new StringBuilder();
                        var3.append("Not an annotation type: ");
                        var3.append(var1.getAnnotationType());
                        throw new IllegalArgumentException(var3.toString());
                     }
                  }

                  public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Constructor<?> var2, List<?> var3) {
                     return this.bindDynamic(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var2)), (List)var3);
                  }

                  public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Constructor<?> var2, Object... var3) {
                     return this.bindDynamic(var1, var2, Arrays.asList(var3));
                  }

                  public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Method var2, List<?> var3) {
                     return this.bindDynamic(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var2)), (List)var3);
                  }

                  public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, Method var2, Object... var3) {
                     return this.bindDynamic(var1, var2, Arrays.asList(var3));
                  }

                  public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, MethodDescription.InDefinedShape var2, List<?> var3) {
                     var3 = JavaConstant.Simple.wrap(var3);
                     if (var2.isInvokeBootstrap(TypeList.Explicit.of(var3))) {
                        return this.bind(new OffsetMapping.ForStackManipulation.OfDynamicInvocation(var1, var2, var3));
                     } else {
                        StringBuilder var4 = new StringBuilder();
                        var4.append("Not a valid bootstrap method ");
                        var4.append(var2);
                        var4.append(" for ");
                        var4.append(var3);
                        throw new IllegalArgumentException(var4.toString());
                     }
                  }

                  public <T extends Annotation> WithCustomMapping bindDynamic(Class<T> var1, MethodDescription.InDefinedShape var2, Object... var3) {
                     return this.bindDynamic(var1, var2, Arrays.asList(var3));
                  }

                  public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Constructor<?> var2, Class<?> var3) {
                     return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3));
                  }

                  public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Constructor<?> var2, Class<?> var3, MethodGraph.Compiler var4) {
                     return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3), var4);
                  }

                  public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Method var2, Class<?> var3) {
                     return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3));
                  }

                  public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, Method var2, Class<?> var3, MethodGraph.Compiler var4) {
                     return this.bindLambda(var1, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var2)), (TypeDescription)TypeDescription.ForLoadedType.of(var3), var4);
                  }

                  public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, MethodDescription.InDefinedShape var2, TypeDescription var3) {
                     return this.bindLambda(var1, var2, var3, MethodGraph.Compiler.DEFAULT);
                  }

                  public <T extends Annotation> WithCustomMapping bindLambda(Class<T> var1, MethodDescription.InDefinedShape var2, TypeDescription var3, MethodGraph.Compiler var4) {
                     StringBuilder var5;
                     if (var3.isInterface()) {
                        MethodList var6 = (MethodList)var4.compile((TypeDefinition)var3).listNodes().asMethodList().filter(ElementMatchers.isAbstract());
                        if (var6.size() == 1) {
                           return this.bindDynamic(var1, (MethodDescription.InDefinedShape)(new MethodDescription.Latent(new TypeDescription.Latent("java.lang.invoke.LambdaMetafactory", 1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDescription.Generic[0]), "metafactory", 9, Collections.emptyList(), JavaType.CALL_SITE.getTypeStub().asGenericType(), Arrays.asList(new ParameterDescription.Token(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType()), new ParameterDescription.Token(TypeDescription.ForLoadedType.of(String.class).asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_HANDLE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType())), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED)), (Object[])(JavaConstant.MethodType.ofSignature((MethodDescription)var6.asDefined().getOnly()), JavaConstant.MethodHandle.of(var2), JavaConstant.MethodType.ofSignature((MethodDescription)var6.asDefined().getOnly())));
                        } else {
                           var5 = new StringBuilder();
                           var5.append(var3);
                           var5.append(" does not define exactly one abstract method: ");
                           var5.append(var6);
                           throw new IllegalArgumentException(var5.toString());
                        }
                     } else {
                        var5 = new StringBuilder();
                        var5.append(var3);
                        var5.append(" is not an interface type");
                        throw new IllegalArgumentException(var5.toString());
                     }
                  }

                  public <T extends Annotation> WithCustomMapping bindProperty(Class<T> var1, String var2) {
                     return this.bind(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForStackManipulation.OfAnnotationProperty.of(var1, var2));
                  }

                  public <T extends Annotation> WithCustomMapping bindSerialized(Class<T> var1, Serializable var2) {
                     return this.bindSerialized(var1, var2, var2.getClass());
                  }

                  public <T extends Annotation, S extends Serializable> WithCustomMapping bindSerialized(Class<T> var1, S var2, Class<? super S> var3) {
                     return this.bind(MemberSubstitution.Substitution.Chain.Step.ForDelegation.OffsetMapping.ForStackManipulation.OfSerializedConstant.of(var1, var2, var3));
                  }

                  public WithCustomMapping bootstrap(Constructor<?> var1) {
                     return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)));
                  }

                  public WithCustomMapping bootstrap(Constructor<?> var1, BootstrapArgumentResolver.Factory var2) {
                     return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)), var2);
                  }

                  public WithCustomMapping bootstrap(Method var1) {
                     return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)));
                  }

                  public WithCustomMapping bootstrap(Method var1, BootstrapArgumentResolver.Factory var2) {
                     return this.bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)), var2);
                  }

                  public WithCustomMapping bootstrap(MethodDescription.InDefinedShape var1) {
                     return this.bootstrap((MethodDescription.InDefinedShape)var1, MemberSubstitution.Substitution.Chain.Step.ForDelegation.BootstrapArgumentResolver.ForDefaultValues.Factory.INSTANCE);
                  }

                  public WithCustomMapping bootstrap(MethodDescription.InDefinedShape var1, BootstrapArgumentResolver.Factory var2) {
                     return new WithCustomMapping(MemberSubstitution.Substitution.Chain.Step.ForDelegation.Dispatcher.ForDynamicInvocation.of(var1, var2), this.offsetMappings);
                  }

                  public Factory to(Constructor<?> var1) {
                     return this.to((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)));
                  }

                  public Factory to(Method var1) {
                     return this.to((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)));
                  }

                  public Factory to(MethodDescription.InDefinedShape var1) {
                     return MemberSubstitution.Substitution.Chain.Step.ForDelegation.to(var1, this.dispatcherFactory, new ArrayList(this.offsetMappings.values()));
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public abstract static class ForField implements Step {
               protected final Assigner assigner;
               protected final FieldDescription fieldDescription;
               protected final Assigner.Typing typing;

               protected ForField(FieldDescription var1, Assigner var2, Assigner.Typing var3) {
                  this.fieldDescription = var1;
                  this.assigner = var2;
                  this.typing = var3;
               }

               protected abstract Resolution doResolve(ByteCodeElement.Member var1, TypeList.Generic var2, Map<Integer, Integer> var3, StackManipulation var4);

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Assigner.Typing var2 = this.typing;
                     ForField var3 = (ForField)var1;
                     if (!var2.equals(var3.typing)) {
                        return false;
                     } else if (!this.fieldDescription.equals(var3.fieldDescription)) {
                        return false;
                     } else {
                        return this.assigner.equals(var3.assigner);
                     }
                  }
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  ArrayList var12 = new ArrayList(2);
                  if (this.fieldDescription.isStatic()) {
                     var12.add(Removal.of(var7));
                  } else {
                     StackManipulation var10 = this.assigner.assign(var7, this.fieldDescription.getDeclaringType().asGenericType(), this.typing);
                     if (!var10.isValid()) {
                        StringBuilder var11 = new StringBuilder();
                        var11.append("Cannot assign ");
                        var11.append(var7);
                        var11.append(" to ");
                        var11.append(this.fieldDescription.getDeclaringType());
                        throw new IllegalStateException(var11.toString());
                     }

                     var12.add(var10);
                  }

                  return this.doResolve(var2, var3, var8, new StackManipulation.Compound(var12));
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Read extends ForField {
                  protected Read(FieldDescription var1, Assigner var2, Assigner.Typing var3) {
                     super(var1, var2, var3);
                  }

                  protected Resolution doResolve(ByteCodeElement.Member var1, TypeList.Generic var2, Map<Integer, Integer> var3, StackManipulation var4) {
                     return new Simple(new StackManipulation.Compound(new StackManipulation[]{var4, FieldAccess.forField(this.fieldDescription).read()}), this.fieldDescription.getType());
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (!super.equals(var1)) {
                        return false;
                     } else if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else {
                        return this.getClass() == var1.getClass();
                     }
                  }

                  public int hashCode() {
                     return super.hashCode();
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Factory implements Factory {
                     private final FieldDescription fieldDescription;

                     public Factory(Field var1) {
                        this((FieldDescription)(new FieldDescription.ForLoadedField(var1)));
                     }

                     public Factory(FieldDescription var1) {
                        this.fieldDescription = var1;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.fieldDescription.equals(((Factory)var1).fieldDescription);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
                     }

                     public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        return new Read(this.fieldDescription, var1, var2);
                     }
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Write extends ForField {
                  private final int index;

                  protected Write(FieldDescription var1, Assigner var2, Assigner.Typing var3, int var4) {
                     super(var1, var2, var3);
                     this.index = var4;
                  }

                  protected Resolution doResolve(ByteCodeElement.Member var1, TypeList.Generic var2, Map<Integer, Integer> var3, StackManipulation var4) {
                     int var5;
                     if ((var1.getModifiers() & 8) != 0 || var1 instanceof MethodDescription && ((MethodDescription)var1).isConstructor()) {
                        var5 = this.index;
                     } else {
                        var5 = this.index + 1;
                     }

                     if (var5 < var2.size()) {
                        StackManipulation var6 = this.assigner.assign((TypeDescription.Generic)var2.get(var5), this.fieldDescription.getType(), this.typing);
                        if (var6.isValid()) {
                           return new Simple(new StackManipulation.Compound(new StackManipulation[]{var4, MethodVariableAccess.of((TypeDefinition)var2.get(var5)).loadFrom((Integer)var3.get(var5)), var6, FieldAccess.forField(this.fieldDescription).write()}), TypeDefinition.Sort.describe(Void.TYPE));
                        } else {
                           StringBuilder var7 = new StringBuilder();
                           var7.append("Cannot write ");
                           var7.append(var2.get(var5));
                           var7.append(" to ");
                           var7.append(this.fieldDescription);
                           throw new IllegalStateException(var7.toString());
                        }
                     } else {
                        StringBuilder var8 = new StringBuilder();
                        var8.append(var1);
                        var8.append(" does not define an argument with index ");
                        var8.append(var5);
                        throw new IllegalStateException(var8.toString());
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
                        return this.index == ((Write)var1).index;
                     }
                  }

                  public int hashCode() {
                     return super.hashCode() * 31 + this.index;
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Factory implements Factory {
                     private final FieldDescription fieldDescription;
                     private final int index;

                     public Factory(Field var1, int var2) {
                        this((FieldDescription)(new FieldDescription.ForLoadedField(var1)), var2);
                     }

                     public Factory(FieldDescription var1, int var2) {
                        this.fieldDescription = var1;
                        this.index = var2;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           int var2 = this.index;
                           Factory var3 = (Factory)var1;
                           if (var2 != var3.index) {
                              return false;
                           } else {
                              return this.fieldDescription.equals(var3.fieldDescription);
                           }
                        }
                     }

                     public int hashCode() {
                        return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.index;
                     }

                     public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                        return new Write(this.fieldDescription, var1, var2, this.index);
                     }
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForInvocation implements Step {
               private final Assigner assigner;
               private final MethodDescription methodDescription;
               private final Map<Integer, Integer> substitutions;
               private final Assigner.Typing typing;

               protected ForInvocation(MethodDescription var1, Map<Integer, Integer> var2, Assigner var3, Assigner.Typing var4) {
                  this.methodDescription = var1;
                  this.substitutions = var2;
                  this.assigner = var3;
                  this.typing = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     Assigner.Typing var2 = this.typing;
                     ForInvocation var3 = (ForInvocation)var1;
                     if (!var2.equals(var3.typing)) {
                        return false;
                     } else if (!this.methodDescription.equals(var3.methodDescription)) {
                        return false;
                     } else if (!this.substitutions.equals(var3.substitutions)) {
                        return false;
                     } else {
                        return this.assigner.equals(var3.assigner);
                     }
                  }
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.substitutions.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  ArrayList var12 = new ArrayList(var3.size() * 2 + 3);
                  StringBuilder var13;
                  StackManipulation var14;
                  if (this.methodDescription.isStatic()) {
                     var12.add(Removal.of(var7));
                  } else if (this.methodDescription.isConstructor()) {
                     var12.add(Removal.of(var7));
                     var12.add(TypeCreation.of(this.methodDescription.getDeclaringType().asErasure()));
                  } else {
                     var14 = this.assigner.assign(var7, this.methodDescription.getDeclaringType().asGenericType(), this.typing);
                     if (!var14.isValid()) {
                        var13 = new StringBuilder();
                        var13.append("Cannot assign ");
                        var13.append(var7);
                        var13.append(" to ");
                        var13.append(this.methodDescription.getDeclaringType());
                        throw new IllegalStateException(var13.toString());
                     }

                     var12.add(var14);
                  }

                  var9 = var2.getModifiers();
                  int var10 = 0;
                  byte var15;
                  if ((var9 & 8) != 0 || var2 instanceof MethodDescription && ((MethodDescription)var2).isConstructor()) {
                     var15 = 0;
                  } else {
                     var15 = 1;
                  }

                  while(var10 < this.methodDescription.getParameters().size()) {
                     int var11;
                     if (this.substitutions.containsKey(var10 + var15)) {
                        var11 = (Integer)this.substitutions.get(var10 + var15);
                     } else {
                        var11 = var10 + var15;
                     }

                     if (var11 >= var3.size()) {
                        var13 = new StringBuilder();
                        var13.append(var2);
                        var13.append(" does not support an index ");
                        var13.append(var11);
                        throw new IllegalStateException(var13.toString());
                     }

                     var12.add(MethodVariableAccess.of((TypeDefinition)var3.get(var11)).loadFrom((Integer)var8.get(var11)));
                     var14 = this.assigner.assign((TypeDescription.Generic)var3.get(var11), ((ParameterDescription)this.methodDescription.getParameters().get(var10)).getType(), this.typing);
                     if (!var14.isValid()) {
                        var13 = new StringBuilder();
                        var13.append("Cannot assign parameter with ");
                        var13.append(var10);
                        var13.append(" of type ");
                        var13.append(var3.get(var11));
                        var13.append(" to ");
                        var13.append(this.methodDescription);
                        throw new IllegalStateException(var13.toString());
                     }

                     var12.add(var14);
                     ++var10;
                  }

                  var12.add(MethodInvocation.invoke(this.methodDescription));
                  return new Simple(new StackManipulation.Compound(var12), this.methodDescription.getReturnType());
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Factory implements Factory {
                  private final MethodDescription methodDescription;
                  private final Map<Integer, Integer> substitutions;

                  public Factory(Constructor<?> var1) {
                     this((MethodDescription)(new MethodDescription.ForLoadedConstructor(var1)));
                  }

                  public Factory(Method var1) {
                     this((MethodDescription)(new MethodDescription.ForLoadedMethod(var1)));
                  }

                  public Factory(MethodDescription var1) {
                     this(var1, Collections.emptyMap());
                  }

                  public Factory(MethodDescription var1, Map<Integer, Integer> var2) {
                     this.methodDescription = var1;
                     this.substitutions = var2;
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
                        Factory var3 = (Factory)var1;
                        if (!var2.equals(var3.methodDescription)) {
                           return false;
                        } else {
                           return this.substitutions.equals(var3.substitutions);
                        }
                     }
                  }

                  public int hashCode() {
                     return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.substitutions.hashCode();
                  }

                  public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                     return new ForInvocation(this.methodDescription, this.substitutions, var1, var2);
                  }
               }
            }

            public static enum OfOriginalExpression implements Step, Factory {
               private static final OfOriginalExpression[] $VALUES;
               INSTANCE;

               static {
                  OfOriginalExpression var0 = new OfOriginalExpression("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new OfOriginalExpression[]{var0};
               }

               public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                  return this;
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  boolean var10 = var2 instanceof MethodDescription;
                  ArrayList var11;
                  if (var10 && ((MethodDescription)var2).isConstructor()) {
                     var11 = new ArrayList(var3.size() + 4);
                     var11.add(Removal.of(var7));
                     var11.add(TypeCreation.of(var2.getDeclaringType().asErasure()));
                     var11.add(Duplication.SINGLE);
                  } else {
                     var11 = new ArrayList(var3.size() + 4);
                     var11.add(Removal.of(var7));
                  }

                  for(var9 = 0; var9 < var3.size(); ++var9) {
                     var11.add(MethodVariableAccess.of((TypeDefinition)var3.get(var9)).loadFrom((Integer)var8.get(var9)));
                  }

                  if (var10) {
                     var11.add(var6);
                     StackManipulation.Compound var14 = new StackManipulation.Compound(var11);
                     MethodDescription var15 = (MethodDescription)var2;
                     TypeDescription.Generic var16;
                     if (var15.isConstructor()) {
                        var16 = var2.getDeclaringType().asGenericType();
                     } else {
                        var16 = var15.getReturnType();
                     }

                     return new Simple(var14, var16);
                  } else if (var2 instanceof FieldDescription) {
                     if (var2.isStatic()) {
                        if (var3.isEmpty()) {
                           var11.add(var6);
                           return new Simple(new StackManipulation.Compound(var11), ((FieldDescription)var2).getType());
                        } else {
                           var11.add(var6);
                           return new Simple(new StackManipulation.Compound(var11), TypeDefinition.Sort.describe(Void.TYPE));
                        }
                     } else if (var3.size() == 1) {
                        FieldDescription var13 = (FieldDescription)var2;
                        var11.add(FieldAccess.forField(var13).read());
                        return new Simple(new StackManipulation.Compound(var11), var13.getType());
                     } else {
                        var11.add(FieldAccess.forField((FieldDescription)var2).write());
                        return new Simple(new StackManipulation.Compound(var11), TypeDefinition.Sort.describe(Void.TYPE));
                     }
                  } else {
                     StringBuilder var12 = new StringBuilder();
                     var12.append("Unexpected target type: ");
                     var12.append(var2);
                     throw new IllegalArgumentException(var12.toString());
                  }
               }
            }

            public interface Resolution {
               TypeDescription.Generic getResultType();

               StackManipulation getStackManipulation();
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple implements Step, Resolution, Factory {
               private final TypeDescription.Generic resultType;
               private final StackManipulation stackManipulation;

               public Simple(StackManipulation var1, Type var2) {
                  this(var1, TypeDefinition.Sort.describe(var2));
               }

               public Simple(StackManipulation var1, TypeDescription.Generic var2) {
                  this.stackManipulation = var1;
                  this.resultType = var2;
               }

               public static Factory of(Object var0) {
                  ConstantValue var1 = ConstantValue.Simple.wrap(var0);
                  return new Simple(var1.toStackManipulation(), var1.getTypeDescription().asGenericType());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     StackManipulation var2 = this.stackManipulation;
                     Simple var3 = (Simple)var1;
                     if (!var2.equals(var3.stackManipulation)) {
                        return false;
                     } else {
                        return this.resultType.equals(var3.resultType);
                     }
                  }
               }

               public TypeDescription.Generic getResultType() {
                  return this.resultType;
               }

               public StackManipulation getStackManipulation() {
                  return this.stackManipulation;
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.resultType.hashCode();
               }

               public Step make(Assigner var1, Assigner.Typing var2, TypeDescription var3, MethodDescription var4) {
                  return this;
               }

               public Resolution resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, TypeDescription.Generic var7, Map<Integer, Integer> var8, int var9) {
                  Simple var10;
                  if (var1.represents(Void.TYPE)) {
                     var10 = this;
                  } else {
                     var10 = new Simple(new StackManipulation.Compound(new StackManipulation[]{Removal.of(var7), this.stackManipulation}), this.resultType);
                  }

                  return var10;
               }
            }
         }
      }

      public interface Factory {
         Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForFieldAccess implements Substitution {
         private final FieldResolver fieldResolver;
         private final TypeDescription instrumentedType;

         public ForFieldAccess(TypeDescription var1, FieldResolver var2) {
            this.instrumentedType = var1;
            this.fieldResolver = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.instrumentedType;
               ForFieldAccess var3 = (ForFieldAccess)var1;
               if (!var2.equals(var3.instrumentedType)) {
                  return false;
               } else {
                  return this.fieldResolver.equals(var3.fieldResolver);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.fieldResolver.hashCode();
         }

         public StackManipulation resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, int var7) {
            FieldDescription var9 = this.fieldResolver.resolve(var1, var2, var3, var4);
            StringBuilder var10;
            if (var9.isAccessibleTo(this.instrumentedType)) {
               if (var4.represents(Void.TYPE)) {
                  int var8 = var3.size();
                  byte var11;
                  if (var9.isStatic()) {
                     var11 = 1;
                  } else {
                     var11 = 2;
                  }

                  if (var8 == var11) {
                     if (!var9.isStatic() && !((TypeDescription.Generic)var3.get(0)).asErasure().isAssignableTo(var9.getDeclaringType().asErasure())) {
                        var10 = new StringBuilder();
                        var10.append("Cannot set ");
                        var10.append(var9);
                        var10.append(" on ");
                        var10.append(var3.get(0));
                        throw new IllegalStateException(var10.toString());
                     } else if (((TypeDescription.Generic)var3.get(var9.isStatic() ^ 1)).asErasure().isAssignableTo(var9.getType().asErasure())) {
                        return FieldAccess.forField(var9).write();
                     } else {
                        var10 = new StringBuilder();
                        var10.append("Cannot set ");
                        var10.append(var9);
                        var10.append(" to ");
                        var10.append(var3.get(var9.isStatic() ^ 1));
                        throw new IllegalStateException(var10.toString());
                     }
                  } else {
                     var10 = new StringBuilder();
                     var10.append("Cannot set ");
                     var10.append(var9);
                     var10.append(" with ");
                     var10.append(var3);
                     throw new IllegalStateException(var10.toString());
                  }
               } else if (var3.size() == (1 ^ var9.isStatic())) {
                  if (!var9.isStatic() && !((TypeDescription.Generic)var3.get(0)).asErasure().isAssignableTo(var9.getDeclaringType().asErasure())) {
                     var10 = new StringBuilder();
                     var10.append("Cannot get ");
                     var10.append(var9);
                     var10.append(" on ");
                     var10.append(var3.get(0));
                     throw new IllegalStateException(var10.toString());
                  } else if (var9.getType().asErasure().isAssignableTo(var4.asErasure())) {
                     return FieldAccess.forField(var9).read();
                  } else {
                     var10 = new StringBuilder();
                     var10.append("Cannot get ");
                     var10.append(var9);
                     var10.append(" as ");
                     var10.append(var4);
                     throw new IllegalStateException(var10.toString());
                  }
               } else {
                  var10 = new StringBuilder();
                  var10.append("Cannot set ");
                  var10.append(var9);
                  var10.append(" with ");
                  var10.append(var3);
                  throw new IllegalStateException(var10.toString());
               }
            } else {
               var10 = new StringBuilder();
               var10.append(this.instrumentedType);
               var10.append(" cannot access ");
               var10.append(var9);
               throw new IllegalStateException(var10.toString());
            }
         }

         public interface FieldResolver {
            FieldDescription resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForElementMatcher implements FieldResolver {
               private final TypeDescription instrumentedType;
               private final ElementMatcher<? super FieldDescription> matcher;

               protected ForElementMatcher(TypeDescription var1, ElementMatcher<? super FieldDescription> var2) {
                  this.instrumentedType = var1;
                  this.matcher = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.instrumentedType;
                     ForElementMatcher var3 = (ForElementMatcher)var1;
                     if (!var2.equals(var3.instrumentedType)) {
                        return false;
                     } else {
                        return this.matcher.equals(var3.matcher);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.matcher.hashCode();
               }

               public FieldDescription resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4) {
                  StringBuilder var5;
                  if (var3.isEmpty()) {
                     var5 = new StringBuilder();
                     var5.append("Cannot substitute parameterless instruction with ");
                     var5.append(var2);
                     throw new IllegalStateException(var5.toString());
                  } else if (!((TypeDescription.Generic)var3.get(0)).isPrimitive() && !((TypeDescription.Generic)var3.get(0)).isArray()) {
                     Object var6 = (TypeDefinition)((TypeDescription.Generic)var3.get(0)).accept(new TypeDescription.Generic.Visitor.Substitutor.ForReplacement(this.instrumentedType));

                     do {
                        FieldList var8 = (FieldList)((TypeDefinition)var6).getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic()).and(ElementMatchers.isVisibleTo(this.instrumentedType)).and(this.matcher));
                        if (var8.size() == 1) {
                           return (FieldDescription)var8.getOnly();
                        }

                        if (var8.size() > 1) {
                           var5 = new StringBuilder();
                           var5.append("Ambiguous field location of ");
                           var5.append(var8);
                           throw new IllegalStateException(var5.toString());
                        }

                        var6 = ((TypeDefinition)var6).getSuperClass();
                     } while(var6 != null);

                     StringBuilder var7 = new StringBuilder();
                     var7.append("Cannot locate field matching ");
                     var7.append(this.matcher);
                     var7.append(" on ");
                     var7.append(var1);
                     throw new IllegalStateException(var7.toString());
                  } else {
                     var5 = new StringBuilder();
                     var5.append("Cannot access field on primitive or array type for ");
                     var5.append(var2);
                     throw new IllegalStateException(var5.toString());
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple implements FieldResolver {
               private final FieldDescription fieldDescription;

               public Simple(FieldDescription var1) {
                  this.fieldDescription = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.fieldDescription.equals(((Simple)var1).fieldDescription);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
               }

               public FieldDescription resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4) {
                  return this.fieldDescription;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfGivenField implements Factory {
            private final FieldDescription fieldDescription;

            public OfGivenField(FieldDescription var1) {
               this.fieldDescription = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldDescription.equals(((OfGivenField)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }

            public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               return new ForFieldAccess(var1, new FieldResolver.Simple(this.fieldDescription));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfMatchedField implements Factory {
            private final ElementMatcher<? super FieldDescription> matcher;

            public OfMatchedField(ElementMatcher<? super FieldDescription> var1) {
               this.matcher = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matcher.equals(((OfMatchedField)var1).matcher);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matcher.hashCode();
            }

            public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               return new ForFieldAccess(var1, new FieldResolver.ForElementMatcher(var1, this.matcher));
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodInvocation implements Substitution {
         private final TypeDescription instrumentedType;
         private final MethodResolver methodResolver;

         public ForMethodInvocation(TypeDescription var1, MethodResolver var2) {
            this.instrumentedType = var1;
            this.methodResolver = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.instrumentedType;
               ForMethodInvocation var3 = (ForMethodInvocation)var1;
               if (!var2.equals(var3.instrumentedType)) {
                  return false;
               } else {
                  return this.methodResolver.equals(var3.methodResolver);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodResolver.hashCode();
         }

         public StackManipulation resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, int var7) {
            MethodDescription var11 = this.methodResolver.resolve(var1, var2, var3, var4);
            StringBuilder var9;
            if (var11.isAccessibleTo(this.instrumentedType)) {
               Object var10;
               if (var11.isStatic()) {
                  var10 = var11.getParameters().asTypeList();
               } else {
                  var10 = new TypeList.Generic.Explicit(CompoundList.of((Object)var11.getDeclaringType(), (List)var11.getParameters().asTypeList()));
               }

               if (var11.getReturnType().asErasure().isAssignableTo(var4.asErasure())) {
                  if (((TypeList.Generic)var10).size() == var3.size()) {
                     for(var7 = 0; var7 < ((TypeList.Generic)var10).size(); ++var7) {
                        if (!((TypeDescription.Generic)var3.get(var7)).asErasure().isAssignableTo(((TypeDescription.Generic)((TypeList.Generic)var10).get(var7)).asErasure())) {
                           var9 = new StringBuilder();
                           var9.append("Cannot invoke ");
                           var9.append(var11);
                           var9.append(" on parameter ");
                           var9.append(var7);
                           var9.append(" of type ");
                           var9.append(var3.get(var7));
                           throw new IllegalStateException(var9.toString());
                        }
                     }

                     boolean var8 = var11.isVirtual();
                     MethodInvocation.WithImplicitInvocationTargetType var13 = MethodInvocation.invoke(var11);
                     Object var12 = var13;
                     if (var8) {
                        var12 = var13.virtual(((TypeDescription.Generic)((TypeList.Generic)var10).get(0)).asErasure());
                     }

                     return (StackManipulation)var12;
                  } else {
                     var9 = new StringBuilder();
                     var9.append("Cannot invoke ");
                     var9.append(var11);
                     var9.append(" on ");
                     var9.append(var3.size());
                     var9.append(" parameters");
                     throw new IllegalStateException(var9.toString());
                  }
               } else {
                  var9 = new StringBuilder();
                  var9.append("Cannot assign return value of ");
                  var9.append(var11);
                  var9.append(" to ");
                  var9.append(var4);
                  throw new IllegalStateException(var9.toString());
               }
            } else {
               var9 = new StringBuilder();
               var9.append(this.instrumentedType);
               var9.append(" cannot access ");
               var9.append(var11);
               throw new IllegalStateException(var9.toString());
            }
         }

         public interface MethodResolver {
            MethodDescription resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4);

            @HashCodeAndEqualsPlugin.Enhance
            public static class Matching implements MethodResolver {
               private final TypeDescription instrumentedType;
               private final ElementMatcher<? super MethodDescription> matcher;
               private final MethodGraph.Compiler methodGraphCompiler;

               public Matching(TypeDescription var1, MethodGraph.Compiler var2, ElementMatcher<? super MethodDescription> var3) {
                  this.instrumentedType = var1;
                  this.methodGraphCompiler = var2;
                  this.matcher = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.instrumentedType;
                     Matching var3 = (Matching)var1;
                     if (!var2.equals(var3.instrumentedType)) {
                        return false;
                     } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
                        return false;
                     } else {
                        return this.matcher.equals(var3.matcher);
                     }
                  }
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.matcher.hashCode();
               }

               public MethodDescription resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4) {
                  StringBuilder var5;
                  if (!var3.isEmpty()) {
                     if (!((TypeDescription.Generic)var3.get(0)).isPrimitive() && !((TypeDescription.Generic)var3.get(0)).isArray()) {
                        TypeDefinition var6 = (TypeDefinition)((TypeDescription.Generic)var3.get(0)).accept(new TypeDescription.Generic.Visitor.Substitutor.ForReplacement(this.instrumentedType));
                        List var7 = CompoundList.of((List)this.methodGraphCompiler.compile(var6, this.instrumentedType).listNodes().asMethodList().filter(this.matcher), (List)var6.getDeclaredMethods().filter(ElementMatchers.isPrivate().and(ElementMatchers.isVisibleTo(this.instrumentedType)).and(this.matcher)));
                        if (var7.size() == 1) {
                           return (MethodDescription)var7.get(0);
                        } else {
                           var5 = new StringBuilder();
                           var5.append("Not exactly one method that matches ");
                           var5.append(this.matcher);
                           var5.append(": ");
                           var5.append(var7);
                           throw new IllegalStateException(var5.toString());
                        }
                     } else {
                        var5 = new StringBuilder();
                        var5.append("Cannot invoke method on primitive or array type for ");
                        var5.append(var2);
                        throw new IllegalStateException(var5.toString());
                     }
                  } else {
                     var5 = new StringBuilder();
                     var5.append("Cannot substitute parameterless instruction with ");
                     var5.append(var2);
                     throw new IllegalStateException(var5.toString());
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple implements MethodResolver {
               private final MethodDescription methodDescription;

               public Simple(MethodDescription var1) {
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
                     return this.methodDescription.equals(((Simple)var1).methodDescription);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
               }

               public MethodDescription resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4) {
                  return this.methodDescription;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfGivenMethod implements Factory {
            private final MethodDescription methodDescription;

            public OfGivenMethod(MethodDescription var1) {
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
                  return this.methodDescription.equals(((OfGivenMethod)var1).methodDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
            }

            public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               return new ForMethodInvocation(var1, new MethodResolver.Simple(this.methodDescription));
            }
         }

         static enum OfInstrumentedMethod implements Factory {
            private static final OfInstrumentedMethod[] $VALUES;
            INSTANCE;

            static {
               OfInstrumentedMethod var0 = new OfInstrumentedMethod("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new OfInstrumentedMethod[]{var0};
            }

            public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               return new ForMethodInvocation(var1, new MethodResolver.Simple(var2));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfMatchedMethod implements Factory {
            private final ElementMatcher<? super MethodDescription> matcher;
            private final MethodGraph.Compiler methodGraphCompiler;

            public OfMatchedMethod(ElementMatcher<? super MethodDescription> var1, MethodGraph.Compiler var2) {
               this.matcher = var1;
               this.methodGraphCompiler = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  ElementMatcher var2 = this.matcher;
                  OfMatchedMethod var3 = (OfMatchedMethod)var1;
                  if (!var2.equals(var3.matcher)) {
                     return false;
                  } else {
                     return this.methodGraphCompiler.equals(var3.methodGraphCompiler);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.methodGraphCompiler.hashCode();
            }

            public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
               return new ForMethodInvocation(var1, new MethodResolver.Matching(var1, this.methodGraphCompiler, this.matcher));
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForValue implements Substitution, Factory {
         private final StackManipulation stackManipulation;
         private final TypeDescription.Generic typeDescription;

         public ForValue(StackManipulation var1, TypeDescription.Generic var2) {
            this.stackManipulation = var1;
            this.typeDescription = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               StackManipulation var2 = this.stackManipulation;
               ForValue var3 = (ForValue)var1;
               if (!var2.equals(var3.stackManipulation)) {
                  return false;
               } else {
                  return this.typeDescription.equals(var3.typeDescription);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
         }

         public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
            return this;
         }

         public StackManipulation resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, int var7) {
            ArrayList var8 = new ArrayList(var3.size());

            for(var7 = var3.size() - 1; var7 >= 0; --var7) {
               var8.add(Removal.of((TypeDefinition)var3.get(var7)));
            }

            if (this.typeDescription.asErasure().isAssignableTo(var4.asErasure())) {
               return new StackManipulation.Compound(CompoundList.of((List)var8, (Object)this.stackManipulation));
            } else {
               StringBuilder var9 = new StringBuilder();
               var9.append("Cannot assign ");
               var9.append(this.typeDescription);
               var9.append(" to ");
               var9.append(var4);
               throw new IllegalStateException(var9.toString());
            }
         }
      }

      public static enum Stubbing implements Substitution, Factory {
         private static final Stubbing[] $VALUES;
         INSTANCE;

         static {
            Stubbing var0 = new Stubbing("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Stubbing[]{var0};
         }

         public Substitution make(TypeDescription var1, MethodDescription var2, TypePool var3) {
            return this;
         }

         public StackManipulation resolve(TypeDescription var1, ByteCodeElement.Member var2, TypeList.Generic var3, TypeDescription.Generic var4, JavaConstant.MethodHandle var5, StackManipulation var6, int var7) {
            ArrayList var8 = new ArrayList(var3.size());

            for(var7 = var3.size() - 1; var7 >= 0; --var7) {
               var8.add(Removal.of((TypeDefinition)var3.get(var7)));
            }

            return new StackManipulation.Compound(CompoundList.of((List)var8, (Object)DefaultValue.of(var4.asErasure())));
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER, ElementType.METHOD, ElementType.CONSTRUCTOR})
   public @interface This {
      boolean optional() default false;

      Source source() default MemberSubstitution.Source.SUBSTITUTED_ELEMENT;

      Assigner.Typing typing() default Assigner.Typing.STATIC;
   }

   public interface TypePoolResolver {
      TypePool resolve(TypeDescription var1, MethodDescription var2, TypePool var3);

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForClassFileLocator implements TypePoolResolver {
         private final ClassFileLocator classFileLocator;
         private final TypePool.Default.ReaderMode readerMode;

         public ForClassFileLocator(ClassFileLocator var1) {
            this(var1, TypePool.Default.ReaderMode.FAST);
         }

         public ForClassFileLocator(ClassFileLocator var1, TypePool.Default.ReaderMode var2) {
            this.classFileLocator = var1;
            this.readerMode = var2;
         }

         public static TypePoolResolver of(@MaybeNull ClassLoader var0) {
            return new ForClassFileLocator(ClassFileLocator.ForClassLoader.of(var0));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypePool.Default.ReaderMode var2 = this.readerMode;
               ForClassFileLocator var3 = (ForClassFileLocator)var1;
               if (!var2.equals(var3.readerMode)) {
                  return false;
               } else {
                  return this.classFileLocator.equals(var3.classFileLocator);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.classFileLocator.hashCode()) * 31 + this.readerMode.hashCode();
         }

         public TypePool resolve(TypeDescription var1, MethodDescription var2, TypePool var3) {
            return new TypePool.Default(new TypePool.CacheProvider.Simple(), this.classFileLocator, this.readerMode, var3);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForExplicitPool implements TypePoolResolver {
         private final TypePool typePool;

         public ForExplicitPool(TypePool var1) {
            this.typePool = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.typePool.equals(((ForExplicitPool)var1).typePool);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typePool.hashCode();
         }

         public TypePool resolve(TypeDescription var1, MethodDescription var2, TypePool var3) {
            return this.typePool;
         }
      }

      public static enum OfImplicitPool implements TypePoolResolver {
         private static final OfImplicitPool[] $VALUES;
         INSTANCE;

         static {
            OfImplicitPool var0 = new OfImplicitPool("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new OfImplicitPool[]{var0};
         }

         public TypePool resolve(TypeDescription var1, MethodDescription var2, TypePool var3) {
            return var3;
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.PARAMETER})
   public @interface Unused {
   }

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class WithoutSpecification {
      protected final MethodGraph.Compiler methodGraphCompiler;
      protected final Replacement.Factory replacementFactory;
      protected final boolean strict;
      protected final TypePoolResolver typePoolResolver;

      protected WithoutSpecification(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4) {
         this.methodGraphCompiler = var1;
         this.typePoolResolver = var2;
         this.strict = var3;
         this.replacementFactory = var4;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.strict;
            WithoutSpecification var3 = (WithoutSpecification)var1;
            if (var2 != var3.strict) {
               return false;
            } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
               return false;
            } else if (!this.typePoolResolver.equals(var3.typePoolResolver)) {
               return false;
            } else {
               return this.replacementFactory.equals(var3.replacementFactory);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typePoolResolver.hashCode()) * 31 + this.strict) * 31 + this.replacementFactory.hashCode();
      }

      public MemberSubstitution replaceWith(Field var1) {
         return this.replaceWith((FieldDescription)(new FieldDescription.ForLoadedField(var1)));
      }

      public MemberSubstitution replaceWith(Method var1) {
         return this.replaceWith((MethodDescription)(new MethodDescription.ForLoadedMethod(var1)));
      }

      public abstract MemberSubstitution replaceWith(Substitution.Factory var1);

      public MemberSubstitution replaceWith(FieldDescription var1) {
         return this.replaceWith((Substitution.Factory)(new Substitution.ForFieldAccess.OfGivenField(var1)));
      }

      public MemberSubstitution replaceWith(MethodDescription var1) {
         if (var1.isMethod()) {
            return this.replaceWith((Substitution.Factory)(new Substitution.ForMethodInvocation.OfGivenMethod(var1)));
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Cannot use ");
            var2.append(var1);
            var2.append(" as a replacement");
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public MemberSubstitution replaceWithChain(List<? extends Substitution.Chain.Step.Factory> var1) {
         return this.replaceWith((Substitution.Factory)MemberSubstitution.Substitution.Chain.withDefaultAssigner().executing(var1));
      }

      public MemberSubstitution replaceWithChain(Substitution.Chain.Step.Factory... var1) {
         return this.replaceWithChain(Arrays.asList(var1));
      }

      public MemberSubstitution replaceWithConstant(Object var1) {
         ConstantValue var2 = ConstantValue.Simple.wrap(var1);
         return this.replaceWith((Substitution.Factory)(new Substitution.ForValue(var2.toStackManipulation(), var2.getTypeDescription().asGenericType())));
      }

      public MemberSubstitution replaceWithField(ElementMatcher<? super FieldDescription> var1) {
         return this.replaceWith((Substitution.Factory)(new Substitution.ForFieldAccess.OfMatchedField(var1)));
      }

      public MemberSubstitution replaceWithInstrumentedMethod() {
         return this.replaceWith((Substitution.Factory)MemberSubstitution.Substitution.ForMethodInvocation.OfInstrumentedMethod.INSTANCE);
      }

      public MemberSubstitution replaceWithMethod(ElementMatcher<? super MethodDescription> var1) {
         return this.replaceWithMethod(var1, this.methodGraphCompiler);
      }

      public MemberSubstitution replaceWithMethod(ElementMatcher<? super MethodDescription> var1, MethodGraph.Compiler var2) {
         return this.replaceWith((Substitution.Factory)(new Substitution.ForMethodInvocation.OfMatchedMethod(var1, var2)));
      }

      public MemberSubstitution stub() {
         return this.replaceWith((Substitution.Factory)MemberSubstitution.Substitution.Stubbing.INSTANCE);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ForMatchedByteCodeElement extends WithoutSpecification {
         private final ElementMatcher<? super ByteCodeElement.Member> matcher;

         protected ForMatchedByteCodeElement(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4, ElementMatcher<? super ByteCodeElement.Member> var5) {
            super(var1, var2, var3, var4);
            this.matcher = var5;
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
               return this.matcher.equals(((ForMatchedByteCodeElement)var1).matcher);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.matcher.hashCode();
         }

         public MemberSubstitution replaceWith(Substitution.Factory var1) {
            return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, new Replacement.Factory.Compound(new Replacement.Factory[]{this.replacementFactory, MemberSubstitution.Replacement.ForElementMatchers.Factory.of(this.matcher, var1)}));
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMatchedField extends WithoutSpecification {
         private final boolean matchRead;
         private final boolean matchWrite;
         private final ElementMatcher<? super FieldDescription.InDefinedShape> matcher;

         protected ForMatchedField(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4, ElementMatcher<? super FieldDescription.InDefinedShape> var5) {
            this(var1, var2, var3, var4, var5, true, true);
         }

         protected ForMatchedField(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4, ElementMatcher<? super FieldDescription.InDefinedShape> var5, boolean var6, boolean var7) {
            super(var1, var2, var3, var4);
            this.matcher = var5;
            this.matchRead = var6;
            this.matchWrite = var7;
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
               boolean var2 = this.matchRead;
               ForMatchedField var3 = (ForMatchedField)var1;
               if (var2 != var3.matchRead) {
                  return false;
               } else if (this.matchWrite != var3.matchWrite) {
                  return false;
               } else {
                  return this.matcher.equals(var3.matcher);
               }
            }
         }

         public int hashCode() {
            return ((super.hashCode() * 31 + this.matcher.hashCode()) * 31 + this.matchRead) * 31 + this.matchWrite;
         }

         public WithoutSpecification onRead() {
            return new ForMatchedField(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, this.matcher, true, false);
         }

         public WithoutSpecification onWrite() {
            return new ForMatchedField(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, this.matcher, false, true);
         }

         public MemberSubstitution replaceWith(Substitution.Factory var1) {
            return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, new Replacement.Factory.Compound(new Replacement.Factory[]{this.replacementFactory, MemberSubstitution.Replacement.ForElementMatchers.Factory.ofField(this.matcher, this.matchRead, this.matchWrite, var1)}));
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMatchedMethod extends WithoutSpecification {
         private final boolean includeSuperCalls;
         private final boolean includeVirtualCalls;
         private final ElementMatcher<? super MethodDescription> matcher;

         protected ForMatchedMethod(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4, ElementMatcher<? super MethodDescription> var5) {
            this(var1, var2, var3, var4, var5, true, true);
         }

         protected ForMatchedMethod(MethodGraph.Compiler var1, TypePoolResolver var2, boolean var3, Replacement.Factory var4, ElementMatcher<? super MethodDescription> var5, boolean var6, boolean var7) {
            super(var1, var2, var3, var4);
            this.matcher = var5;
            this.includeVirtualCalls = var6;
            this.includeSuperCalls = var7;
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
               boolean var2 = this.includeVirtualCalls;
               ForMatchedMethod var3 = (ForMatchedMethod)var1;
               if (var2 != var3.includeVirtualCalls) {
                  return false;
               } else if (this.includeSuperCalls != var3.includeSuperCalls) {
                  return false;
               } else {
                  return this.matcher.equals(var3.matcher);
               }
            }
         }

         public int hashCode() {
            return ((super.hashCode() * 31 + this.matcher.hashCode()) * 31 + this.includeVirtualCalls) * 31 + this.includeSuperCalls;
         }

         public WithoutSpecification onSuperCall() {
            return new ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, ElementMatchers.isVirtual().and(this.matcher), false, true);
         }

         public WithoutSpecification onVirtualCall() {
            return new ForMatchedMethod(this.methodGraphCompiler, this.typePoolResolver, this.strict, this.replacementFactory, ElementMatchers.isVirtual().and(this.matcher), true, false);
         }

         public MemberSubstitution replaceWith(Substitution.Factory var1) {
            return new MemberSubstitution(this.methodGraphCompiler, this.typePoolResolver, this.strict, new Replacement.Factory.Compound(new Replacement.Factory[]{this.replacementFactory, MemberSubstitution.Replacement.ForElementMatchers.Factory.ofMethod(this.matcher, this.includeVirtualCalls, this.includeSuperCalls, var1)}));
         }
      }
   }
}
