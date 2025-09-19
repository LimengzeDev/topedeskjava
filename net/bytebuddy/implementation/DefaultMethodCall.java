package net.bytebuddy.implementation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class DefaultMethodCall implements Implementation {
   private final List<TypeDescription> prioritizedInterfaces;

   protected DefaultMethodCall(List<TypeDescription> var1) {
      this.prioritizedInterfaces = var1;
   }

   private List<TypeDescription> filterRelevant(TypeDescription var1) {
      ArrayList var2 = new ArrayList(this.prioritizedInterfaces.size());
      HashSet var3 = new HashSet(var1.getInterfaces().asErasures());
      Iterator var5 = this.prioritizedInterfaces.iterator();

      while(var5.hasNext()) {
         TypeDescription var4 = (TypeDescription)var5.next();
         if (var3.remove(var4)) {
            var2.add(var4);
         }
      }

      return var2;
   }

   public static Implementation prioritize(Iterable<? extends Class<?>> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add((Class)var2.next());
      }

      return prioritize((Collection)(new TypeList.ForLoadedTypes(var1)));
   }

   public static Implementation prioritize(Collection<? extends TypeDescription> var0) {
      return new DefaultMethodCall(new ArrayList(var0));
   }

   public static Implementation prioritize(Class<?>... var0) {
      return prioritize((Collection)(new TypeList.ForLoadedTypes(var0)));
   }

   public static Implementation prioritize(TypeDescription... var0) {
      return prioritize((Collection)Arrays.asList(var0));
   }

   public static Implementation unambiguousOnly() {
      return new DefaultMethodCall(Collections.emptyList());
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      return new Appender(var1, this.filterRelevant(var1.getInstrumentedType()));
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.prioritizedInterfaces.equals(((DefaultMethodCall)var1).prioritizedInterfaces);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.prioritizedInterfaces.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final Implementation.Target implementationTarget;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
      private final Set<TypeDescription> nonPrioritizedInterfaces;
      private final List<TypeDescription> prioritizedInterfaces;

      protected Appender(Implementation.Target var1, List<TypeDescription> var2) {
         this.implementationTarget = var1;
         this.prioritizedInterfaces = var2;
         HashSet var3 = new HashSet(var1.getInstrumentedType().getInterfaces().asErasures());
         this.nonPrioritizedInterfaces = var3;
         var3.removeAll(var2);
      }

      private StackManipulation locateDefault(MethodDescription var1) {
         MethodDescription.SignatureToken var4 = var1.asSignatureToken();
         Object var2 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
         Iterator var5 = this.prioritizedInterfaces.iterator();

         Implementation.SpecialMethodInvocation var3;
         do {
            if (!var5.hasNext()) {
               for(var5 = this.nonPrioritizedInterfaces.iterator(); var5.hasNext(); var2 = var3) {
                  TypeDescription var7 = (TypeDescription)var5.next();
                  var3 = this.implementationTarget.invokeDefault(var4, var7).withCheckedCompatibilityTo(var1.asTypeToken());
                  if (((Implementation.SpecialMethodInvocation)var2).isValid() && var3.isValid()) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append(var1);
                     var8.append(" has an ambiguous default method with ");
                     var8.append(var3.getMethodDescription());
                     var8.append(" and ");
                     var8.append(((Implementation.SpecialMethodInvocation)var2).getMethodDescription());
                     throw new IllegalStateException(var8.toString());
                  }
               }

               return (StackManipulation)var2;
            }

            TypeDescription var6 = (TypeDescription)var5.next();
            var3 = this.implementationTarget.invokeDefault(var4, var6).withCheckedCompatibilityTo(var1.asTypeToken());
            var2 = var3;
         } while(!var3.isValid());

         return var3;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         StackManipulation var4 = this.locateDefault(var3);
         if (var4.isValid()) {
            return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.allArgumentsOf(var3).prependThisReference(), var4, MethodReturn.of(var3.getReturnType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot invoke default method on ");
            var5.append(var3);
            throw new IllegalStateException(var5.toString());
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
            Implementation.Target var2 = this.implementationTarget;
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.implementationTarget)) {
               return false;
            } else {
               return this.prioritizedInterfaces.equals(var3.prioritizedInterfaces);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.prioritizedInterfaces.hashCode();
      }
   }
}
