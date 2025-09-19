package net.bytebuddy.implementation;

import java.lang.reflect.InvocationHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public abstract class InvocationHandlerAdapter implements Implementation.Composable {
   private static final boolean CACHED = true;
   private static final boolean DROPPING = false;
   private static final TypeDescription.Generic INVOCATION_HANDLER_TYPE = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(InvocationHandler.class);
   private static final boolean PRIVILEGED = true;
   private static final boolean RETURNING = true;
   private static final boolean UNCACHED = false;
   private static final boolean UNPRIVILEGED = false;
   protected final Assigner assigner;
   protected final boolean cached;
   protected final String fieldName;
   protected final boolean privileged;
   protected final boolean returning;

   protected InvocationHandlerAdapter(String var1, boolean var2, boolean var3, boolean var4, Assigner var5) {
      this.fieldName = var1;
      this.cached = var2;
      this.privileged = var3;
      this.returning = var4;
      this.assigner = var5;
   }

   private List<StackManipulation> argumentValuesOf(MethodDescription var1) {
      TypeList.Generic var3 = var1.getParameters().asTypeList();
      ArrayList var5 = new ArrayList(var3.size());
      Iterator var6 = var3.iterator();

      TypeDescription.Generic var4;
      for(int var2 = 1; var6.hasNext(); var2 += var4.getStackSize().getSize()) {
         var4 = (TypeDescription.Generic)var6.next();
         var5.add(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var4).loadFrom(var2), this.assigner.assign(var4, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Assigner.Typing.STATIC)}));
      }

      return var5;
   }

   public static InvocationHandlerAdapter of(InvocationHandler var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("invocationHandler$");
      var1.append(RandomString.hashOf(var0));
      return of(var0, var1.toString());
   }

   public static InvocationHandlerAdapter of(InvocationHandler var0, String var1) {
      return new ForInstance(var1, true, false, true, Assigner.DEFAULT, var0);
   }

   public static InvocationHandlerAdapter toField(String var0) {
      return toField(var0, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
   }

   public static InvocationHandlerAdapter toField(String var0, FieldLocator.Factory var1) {
      return new ForField(var0, true, false, true, Assigner.DEFAULT, var1);
   }

   protected ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3, StackManipulation var4, FieldDescription var5) {
      if (!var3.isStatic() && !var3.isConstructor()) {
         MethodConstant.CanCache var6;
         if (this.privileged) {
            var6 = MethodConstant.ofPrivileged((MethodDescription.InDefinedShape)var3.asDefined());
         } else {
            var6 = MethodConstant.of((MethodDescription.InDefinedShape)var3.asDefined());
         }

         StackManipulation var9 = FieldAccess.forField(var5).read();
         StackManipulation var8 = MethodVariableAccess.loadThis();
         Object var12 = var6;
         if (this.cached) {
            var12 = var6.cached();
         }

         Object var13;
         if (var3.getParameters().isEmpty()) {
            var13 = NullConstant.INSTANCE;
         } else {
            var13 = ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withValues(this.argumentValuesOf(var3));
         }

         MethodInvocation.WithImplicitInvocationTargetType var10 = MethodInvocation.invoke((MethodDescription)((MethodList)INVOCATION_HANDLER_TYPE.getDeclaredMethods().filter(ElementMatchers.isAbstract())).getOnly());
         Object var7;
         if (this.returning) {
            var7 = new StackManipulation.Compound(new StackManipulation[]{this.assigner.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), var3.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.of(var3.getReturnType())});
         } else {
            var7 = Removal.SINGLE;
         }

         return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{var4, var9, var8, (StackManipulation)var12, (StackManipulation)var13, var10, (StackManipulation)var7})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
      } else {
         StringBuilder var11 = new StringBuilder();
         var11.append("It is not possible to apply an invocation handler onto the static method or constructor ");
         var11.append(var3);
         throw new IllegalStateException(var11.toString());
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
         boolean var2 = this.cached;
         InvocationHandlerAdapter var3 = (InvocationHandlerAdapter)var1;
         if (var2 != var3.cached) {
            return false;
         } else if (this.privileged != var3.privileged) {
            return false;
         } else if (this.returning != var3.returning) {
            return false;
         } else if (!this.fieldName.equals(var3.fieldName)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public int hashCode() {
      return ((((this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.cached) * 31 + this.privileged) * 31 + this.returning) * 31 + this.assigner.hashCode();
   }

   public abstract Implementation withAssigner(Assigner var1);

   public abstract AssignerConfigurable withPrivilegedLookup();

   public abstract WithoutPrivilegeConfiguration withoutMethodCache();

   public interface AssignerConfigurable extends Implementation.Composable {
      Implementation.Composable withAssigner(Assigner var1);
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForField extends InvocationHandlerAdapter implements WithoutPrivilegeConfiguration {
      private final FieldLocator.Factory fieldLocatorFactory;

      protected ForField(String var1, boolean var2, boolean var3, boolean var4, Assigner var5, FieldLocator.Factory var6) {
         super(var1, var2, var3, var4, var5);
         this.fieldLocatorFactory = var6;
      }

      public Implementation.Composable andThen(Implementation.Composable var1) {
         return new Implementation.Compound.Composable(new ForField(this.fieldName, this.cached, this.privileged, false, this.assigner, this.fieldLocatorFactory), var1);
      }

      public Implementation andThen(Implementation var1) {
         return new Implementation.Compound(new Implementation[]{new ForField(this.fieldName, this.cached, this.privileged, false, this.assigner, this.fieldLocatorFactory), var1});
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         FieldLocator.Resolution var2 = this.fieldLocatorFactory.make(var1.getInstrumentedType()).locate(this.fieldName);
         if (var2.isResolved()) {
            if (var2.getField().getType().asErasure().isAssignableTo(InvocationHandler.class)) {
               return new Appender(this, var2.getField());
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Field ");
               var3.append(var2.getField());
               var3.append(" does not declare a type that is assignable to invocation handler");
               throw new IllegalStateException(var3.toString());
            }
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Could not find a field named '");
            var4.append(this.fieldName);
            var4.append("' for ");
            var4.append(var1.getInstrumentedType());
            throw new IllegalStateException(var4.toString());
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
            return this.fieldLocatorFactory.equals(((ForField)var1).fieldLocatorFactory);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.fieldLocatorFactory.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public Implementation.Composable withAssigner(Assigner var1) {
         return new ForField(this.fieldName, this.cached, this.privileged, this.returning, var1, this.fieldLocatorFactory);
      }

      public AssignerConfigurable withPrivilegedLookup() {
         return new ForField(this.fieldName, this.cached, true, this.returning, this.assigner, this.fieldLocatorFactory);
      }

      public WithoutPrivilegeConfiguration withoutMethodCache() {
         return new ForField(this.fieldName, false, this.privileged, this.returning, this.assigner, this.fieldLocatorFactory);
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final FieldDescription fieldDescription;
         final ForField this$0;

         protected Appender(ForField var1, FieldDescription var2) {
            this.this$0 = var1;
            this.fieldDescription = var2;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            ForField var5 = this.this$0;
            Object var4;
            if (this.fieldDescription.isStatic()) {
               var4 = StackManipulation.Trivial.INSTANCE;
            } else {
               var4 = MethodVariableAccess.loadThis();
            }

            return var5.apply(var1, var2, var3, (StackManipulation)var4, this.fieldDescription);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               FieldDescription var2 = this.fieldDescription;
               Appender var3 = (Appender)var1;
               if (!var2.equals(var3.fieldDescription)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.this$0.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForInstance extends InvocationHandlerAdapter implements WithoutPrivilegeConfiguration {
      private static final String PREFIX = "invocationHandler";
      protected final InvocationHandler invocationHandler;

      protected ForInstance(String var1, boolean var2, boolean var3, boolean var4, Assigner var5, InvocationHandler var6) {
         super(var1, var2, var3, var4, var5);
         this.invocationHandler = var6;
      }

      public Implementation.Composable andThen(Implementation.Composable var1) {
         return new Implementation.Compound.Composable(new ForInstance(this.fieldName, this.cached, this.privileged, false, this.assigner, this.invocationHandler), var1);
      }

      public Implementation andThen(Implementation var1) {
         return new Implementation.Compound(new Implementation[]{new ForInstance(this.fieldName, this.cached, this.privileged, false, this.assigner, this.invocationHandler), var1});
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(this, var1.getInstrumentedType());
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
            return this.invocationHandler.equals(((ForInstance)var1).invocationHandler);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.invocationHandler.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         if (((FieldList)var1.getDeclaredFields().filter(ElementMatchers.named(this.fieldName).and(ElementMatchers.fieldType(InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE.asErasure())))).isEmpty()) {
            return var1.withField(new FieldDescription.Token(this.fieldName, 4169, InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE)).withInitializer((LoadedTypeInitializer)(new LoadedTypeInitializer.ForStaticField(this.fieldName, this.invocationHandler)));
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Field with name ");
            var2.append(this.fieldName);
            var2.append(" and type ");
            var2.append(InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE.asErasure());
            var2.append(" already declared by ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString());
         }
      }

      public Implementation.Composable withAssigner(Assigner var1) {
         return new ForInstance(this.fieldName, this.cached, this.privileged, this.returning, var1, this.invocationHandler);
      }

      public AssignerConfigurable withPrivilegedLookup() {
         return new ForInstance(this.fieldName, this.cached, true, this.returning, this.assigner, this.invocationHandler);
      }

      public WithoutPrivilegeConfiguration withoutMethodCache() {
         return new ForInstance(this.fieldName, false, this.privileged, this.returning, this.assigner, this.invocationHandler);
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final TypeDescription instrumentedType;
         final ForInstance this$0;

         protected Appender(ForInstance var1, TypeDescription var2) {
            this.this$0 = var1;
            this.instrumentedType = var2;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            return this.this$0.apply(var1, var2, var3, StackManipulation.Trivial.INSTANCE, (FieldDescription)((FieldList)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named(this.this$0.fieldName).and(ElementMatchers.genericFieldType(InvocationHandlerAdapter.INVOCATION_HANDLER_TYPE)))).getOnly());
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

   public interface WithoutPrivilegeConfiguration extends AssignerConfigurable {
      AssignerConfigurable withPrivilegedLookup();
   }
}
