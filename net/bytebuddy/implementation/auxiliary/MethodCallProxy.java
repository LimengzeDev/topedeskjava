package net.bytebuddy.implementation.auxiliary;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class MethodCallProxy implements AuxiliaryType {
   private static final String FIELD_NAME_PREFIX = "argument";
   private final Assigner assigner;
   private final boolean serializableProxy;
   private final Implementation.SpecialMethodInvocation specialMethodInvocation;

   public MethodCallProxy(Implementation.SpecialMethodInvocation var1, boolean var2) {
      this(var1, var2, Assigner.DEFAULT);
   }

   public MethodCallProxy(Implementation.SpecialMethodInvocation var1, boolean var2, Assigner var3) {
      this.specialMethodInvocation = var1;
      this.serializableProxy = var2;
      this.assigner = var3;
   }

   private static LinkedHashMap<String, TypeDescription> extractFields(MethodDescription var0) {
      LinkedHashMap var3 = new LinkedHashMap();
      boolean var2 = var0.isStatic();
      int var1 = 0;
      if (!var2) {
         var3.put(fieldName(0), var0.getDeclaringType().asErasure());
         var1 = 1;
      }

      for(Iterator var5 = var0.getParameters().iterator(); var5.hasNext(); ++var1) {
         ParameterDescription var4 = (ParameterDescription)var5.next();
         var3.put(fieldName(var1), var4.getType().asErasure());
      }

      return var3;
   }

   private static String fieldName(int var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("argument");
      var1.append(var0);
      return var1.toString();
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         boolean var2 = this.serializableProxy;
         MethodCallProxy var3 = (MethodCallProxy)var1;
         if (var2 != var3.serializableProxy) {
            return false;
         } else if (!this.specialMethodInvocation.equals(var3.specialMethodInvocation)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public String getSuffix() {
      StringBuilder var2 = new StringBuilder();
      var2.append(RandomString.hashOf(this.specialMethodInvocation.getMethodDescription().hashCode()));
      String var1;
      if (this.serializableProxy) {
         var1 = "S";
      } else {
         var1 = "0";
      }

      var2.append(var1);
      return var2.toString();
   }

   public int hashCode() {
      return ((this.getClass().hashCode() * 31 + this.specialMethodInvocation.hashCode()) * 31 + this.serializableProxy) * 31 + this.assigner.hashCode();
   }

   public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
      MethodDescription.InDefinedShape var4 = var3.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.DEFAULT);
      LinkedHashMap var9 = extractFields(var4);
      DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var6 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED).with(MethodCallProxy.PrecomputedMethodGraph.INSTANCE).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(var1).modifiers(DEFAULT_TYPE_MODIFIER).implement(Runnable.class, Callable.class).intercept(new MethodCall(var4, this.assigner));
      Class[] var5;
      if (this.serializableProxy) {
         var5 = new Class[]{Serializable.class};
      } else {
         var5 = new Class[0];
      }

      Object var7 = var6.implement(var5).defineConstructor(new ModifierContributor.ForMethod[0]).withParameters(var9.values()).intercept(MethodCallProxy.ConstructorCall.INSTANCE);

      Map.Entry var10;
      for(Iterator var8 = var9.entrySet().iterator(); var8.hasNext(); var7 = ((DynamicType.Builder)var7).defineField((String)var10.getKey(), (TypeDefinition)var10.getValue(), Visibility.PRIVATE)) {
         var10 = (Map.Entry)var8.next();
      }

      return ((DynamicType.Builder)var7).make();
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class AssignableSignatureCall extends StackManipulation.AbstractBase {
      private final boolean serializable;
      private final Implementation.SpecialMethodInvocation specialMethodInvocation;

      public AssignableSignatureCall(Implementation.SpecialMethodInvocation var1, boolean var2) {
         this.specialMethodInvocation = var1;
         this.serializable = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         TypeDescription var3 = var2.register(new MethodCallProxy(this.specialMethodInvocation, this.serializable));
         return (new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var3), Duplication.SINGLE, MethodVariableAccess.allArgumentsOf(this.specialMethodInvocation.getMethodDescription()).prependThisReference(), MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly())})).apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.serializable;
            AssignableSignatureCall var3 = (AssignableSignatureCall)var1;
            if (var2 != var3.serializable) {
               return false;
            } else {
               return this.specialMethodInvocation.equals(var3.specialMethodInvocation);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.specialMethodInvocation.hashCode()) * 31 + this.serializable;
      }
   }

   protected static enum ConstructorCall implements Implementation {
      private static final ConstructorCall[] $VALUES;
      INSTANCE;

      private final MethodDescription objectTypeDefaultConstructor = (MethodDescription)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly();

      static {
         ConstructorCall var0 = new ConstructorCall("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new ConstructorCall[]{var0};
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(var1.getInstrumentedType());
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Appender implements ByteCodeAppender {
         private final TypeDescription instrumentedType;

         private Appender(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         // $FF: synthetic method
         Appender(TypeDescription var1, Object var2) {
            this(var1);
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            FieldList var6 = this.instrumentedType.getDeclaredFields();
            StackManipulation[] var5 = new StackManipulation[var6.size()];
            Iterator var7 = var6.iterator();

            for(int var4 = 0; var7.hasNext(); ++var4) {
               FieldDescription var8 = (FieldDescription)var7.next();
               var5[var4] = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodVariableAccess.load((ParameterDescription)var3.getParameters().get(var4)), FieldAccess.forField(var8).write()});
            }

            return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(MethodCallProxy.ConstructorCall.INSTANCE.objectTypeDefaultConstructor), new StackManipulation.Compound(var5), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((Appender)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class MethodCall implements Implementation {
      private final MethodDescription accessorMethod;
      private final Assigner assigner;

      protected MethodCall(MethodDescription var1, Assigner var2) {
         this.accessorMethod = var1;
         this.assigner = var2;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(this, var1.getInstrumentedType());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            MethodDescription var2 = this.accessorMethod;
            MethodCall var3 = (MethodCall)var1;
            if (!var2.equals(var3.accessorMethod)) {
               return false;
            } else {
               return this.assigner.equals(var3.assigner);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.accessorMethod.hashCode()) * 31 + this.assigner.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final TypeDescription instrumentedType;
         final MethodCall this$0;

         private Appender(MethodCall var1, TypeDescription var2) {
            this.this$0 = var1;
            this.instrumentedType = var2;
         }

         // $FF: synthetic method
         Appender(MethodCall var1, TypeDescription var2, Object var3) {
            this(var1, var2);
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            FieldList var5 = this.instrumentedType.getDeclaredFields();
            ArrayList var4 = new ArrayList(var5.size());
            Iterator var6 = var5.iterator();

            while(var6.hasNext()) {
               FieldDescription var7 = (FieldDescription)var6.next();
               var4.add(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField(var7).read()}));
            }

            return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{new StackManipulation.Compound(var4), MethodInvocation.invoke(this.this$0.accessorMethod), this.this$0.assigner.assign(this.this$0.accessorMethod.getReturnType(), var3.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.of(var3.getReturnType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
               Appender var3 = (Appender)var1;
               if (!var2.equals(var3.instrumentedType)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.this$0.hashCode();
         }
      }
   }

   protected static enum PrecomputedMethodGraph implements MethodGraph.Compiler {
      private static final PrecomputedMethodGraph[] $VALUES;
      INSTANCE;

      private final transient MethodGraph.Linked methodGraph;

      static {
         PrecomputedMethodGraph var0 = new PrecomputedMethodGraph("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new PrecomputedMethodGraph[]{var0};
      }

      private PrecomputedMethodGraph() {
         LinkedHashMap var4 = new LinkedHashMap();
         MethodDescription.Latent var3 = new MethodDescription.Latent(TypeDescription.ForLoadedType.of(Callable.class), "call", 1025, Collections.emptyList(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Collections.emptyList(), Collections.singletonList(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Exception.class)), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED);
         var4.put(var3.asSignatureToken(), new MethodGraph.Node.Simple(var3));
         var3 = new MethodDescription.Latent(TypeDescription.ForLoadedType.of(Runnable.class), "run", 1025, Collections.emptyList(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE), Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED);
         var4.put(var3.asSignatureToken(), new MethodGraph.Node.Simple(var3));
         MethodGraph.Simple var5 = new MethodGraph.Simple(var4);
         this.methodGraph = new MethodGraph.Linked.Delegation(var5, var5, Collections.emptyMap());
      }

      public MethodGraph.Linked compile(TypeDefinition var1) {
         return this.methodGraph;
      }

      public MethodGraph.Linked compile(TypeDefinition var1, TypeDescription var2) {
         return this.methodGraph;
      }

      @Deprecated
      public MethodGraph.Linked compile(TypeDescription var1) {
         return this.methodGraph;
      }

      @Deprecated
      public MethodGraph.Linked compile(TypeDescription var1, TypeDescription var2) {
         return this.methodGraph;
      }
   }
}
