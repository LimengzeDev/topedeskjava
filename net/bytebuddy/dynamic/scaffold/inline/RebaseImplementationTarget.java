package net.bytebuddy.dynamic.scaffold.inline;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class RebaseImplementationTarget extends Implementation.Target.AbstractBase {
   private final Map<MethodDescription.SignatureToken, MethodRebaseResolver.Resolution> rebaseableMethods;

   protected RebaseImplementationTarget(TypeDescription var1, MethodGraph.Linked var2, Implementation.Target.AbstractBase.DefaultMethodInvocation var3, Map<MethodDescription.SignatureToken, MethodRebaseResolver.Resolution> var4) {
      super(var1, var2, var3);
      this.rebaseableMethods = var4;
   }

   private Implementation.SpecialMethodInvocation invokeSuper(MethodGraph.Node var1) {
      TypeDescription.Generic var2 = this.instrumentedType.getSuperClass();
      Object var3;
      if (var1.getSort().isResolved() && var2 != null) {
         var3 = Implementation.SpecialMethodInvocation.Simple.of(var1.getRepresentative(), var2.asErasure());
      } else {
         var3 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
      }

      return (Implementation.SpecialMethodInvocation)var3;
   }

   private Implementation.SpecialMethodInvocation invokeSuper(MethodRebaseResolver.Resolution var1) {
      Implementation.SpecialMethodInvocation var2;
      if (var1.isRebased()) {
         var2 = RebaseImplementationTarget.RebasedMethodInvocation.of(var1.getResolvedMethod(), this.instrumentedType, var1.getAppendedParameters());
      } else {
         var2 = Implementation.SpecialMethodInvocation.Simple.of(var1.getResolvedMethod(), this.instrumentedType);
      }

      return var2;
   }

   protected static Implementation.Target of(TypeDescription var0, MethodGraph.Linked var1, ClassFileVersion var2, MethodRebaseResolver var3) {
      return new RebaseImplementationTarget(var0, var1, Implementation.Target.AbstractBase.DefaultMethodInvocation.of(var2), var3.asTokenMap());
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
         return this.rebaseableMethods.equals(((RebaseImplementationTarget)var1).rebaseableMethods);
      }
   }

   public TypeDescription getOriginType() {
      return this.instrumentedType;
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.rebaseableMethods.hashCode();
   }

   public Implementation.SpecialMethodInvocation invokeSuper(MethodDescription.SignatureToken var1) {
      MethodRebaseResolver.Resolution var2 = (MethodRebaseResolver.Resolution)this.rebaseableMethods.get(var1);
      Implementation.SpecialMethodInvocation var3;
      if (var2 == null) {
         var3 = this.invokeSuper(this.methodGraph.getSuperClassGraph().locate(var1));
      } else {
         var3 = this.invokeSuper(var2);
      }

      return var3;
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Factory implements Implementation.Target.Factory {
      private final MethodRebaseResolver methodRebaseResolver;

      public Factory(MethodRebaseResolver var1) {
         this.methodRebaseResolver = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.methodRebaseResolver.equals(((Factory)var1).methodRebaseResolver);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.methodRebaseResolver.hashCode();
      }

      public Implementation.Target make(TypeDescription var1, MethodGraph.Linked var2, ClassFileVersion var3) {
         return RebaseImplementationTarget.of(var1, var2, var3, this.methodRebaseResolver);
      }
   }

   protected static class RebasedMethodInvocation extends Implementation.SpecialMethodInvocation.AbstractBase {
      private final TypeDescription instrumentedType;
      private final MethodDescription.InDefinedShape methodDescription;
      private final TypeList prependedParameters;
      private final StackManipulation stackManipulation;

      protected RebasedMethodInvocation(MethodDescription.InDefinedShape var1, TypeDescription var2, StackManipulation var3, TypeList var4) {
         this.methodDescription = var1;
         this.instrumentedType = var2;
         this.stackManipulation = var3;
         this.prependedParameters = var4;
      }

      protected static Implementation.SpecialMethodInvocation of(MethodDescription.InDefinedShape var0, TypeDescription var1, TypeList var2) {
         Object var3;
         if (var0.isStatic()) {
            var3 = MethodInvocation.invoke(var0);
         } else {
            var3 = MethodInvocation.invoke(var0).special(var1);
         }

         if (!((StackManipulation)var3).isValid()) {
            return Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
         } else {
            ArrayList var5 = new ArrayList(var2.size() + 1);
            Iterator var4 = var2.iterator();

            while(var4.hasNext()) {
               var5.add(DefaultValue.of((TypeDescription)var4.next()));
            }

            var5.add(var3);
            return new RebasedMethodInvocation(var0, var1, new StackManipulation.Compound(var5), var2);
         }
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return this.stackManipulation.apply(var1, var2);
      }

      public MethodDescription getMethodDescription() {
         return this.methodDescription;
      }

      public TypeDescription getTypeDescription() {
         return this.instrumentedType;
      }

      public JavaConstant.MethodHandle toMethodHandle() {
         JavaConstant.MethodHandle var1;
         if (this.methodDescription.isStatic()) {
            var1 = JavaConstant.MethodHandle.of(this.methodDescription);
         } else {
            var1 = JavaConstant.MethodHandle.ofSpecial(this.methodDescription, this.instrumentedType);
         }

         return var1;
      }

      public Implementation.SpecialMethodInvocation withCheckedCompatibilityTo(MethodDescription.TypeToken var1) {
         return (Implementation.SpecialMethodInvocation)(this.methodDescription.asTypeToken().equals(new MethodDescription.TypeToken(var1.getReturnType(), CompoundList.of((List)var1.getParameterTypes(), (List)this.prependedParameters))) ? this : Implementation.SpecialMethodInvocation.Illegal.INSTANCE);
      }
   }
}
