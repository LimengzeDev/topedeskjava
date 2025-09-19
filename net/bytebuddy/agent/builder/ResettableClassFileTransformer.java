package net.bytebuddy.agent.builder;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ResettableClassFileTransformer extends ClassFileTransformer {
   Iterator<AgentBuilder.Transformer> iterator(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.BatchAllocator var3);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.BatchAllocator var3, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var4);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.BatchAllocator var3, AgentBuilder.RedefinitionStrategy.Listener var4);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var3);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var3, AgentBuilder.RedefinitionStrategy.BatchAllocator var4, AgentBuilder.RedefinitionStrategy.Listener var5);

   boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var3, AgentBuilder.RedefinitionStrategy.Listener var4);

   boolean reset(Instrumentation var1, ResettableClassFileTransformer var2, AgentBuilder.RedefinitionStrategy var3, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var4, AgentBuilder.RedefinitionStrategy.BatchAllocator var5, AgentBuilder.RedefinitionStrategy.Listener var6);

   public abstract static class AbstractBase implements ResettableClassFileTransformer {
      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2) {
         return this.reset(var1, var2, (AgentBuilder.RedefinitionStrategy.BatchAllocator)AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE);
      }

      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.BatchAllocator var3) {
         return this.reset(var1, var2, (AgentBuilder.RedefinitionStrategy.BatchAllocator)var3, (AgentBuilder.RedefinitionStrategy.Listener)AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE);
      }

      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.BatchAllocator var3, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var4) {
         return this.reset(var1, var2, var4, var3, AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE);
      }

      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.BatchAllocator var3, AgentBuilder.RedefinitionStrategy.Listener var4) {
         return this.reset(var1, var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy.SinglePass.INSTANCE, var3, var4);
      }

      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var3) {
         return this.reset(var1, var2, (AgentBuilder.RedefinitionStrategy.DiscoveryStrategy)var3, (AgentBuilder.RedefinitionStrategy.Listener)AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE);
      }

      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var3, AgentBuilder.RedefinitionStrategy.BatchAllocator var4, AgentBuilder.RedefinitionStrategy.Listener var5) {
         return this.reset(var1, this, var2, var3, var4, var5);
      }

      public boolean reset(Instrumentation var1, AgentBuilder.RedefinitionStrategy var2, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var3, AgentBuilder.RedefinitionStrategy.Listener var4) {
         return this.reset(var1, var2, var3, AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE, var4);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class WithDelegation extends AbstractBase {
      protected final ResettableClassFileTransformer classFileTransformer;

      protected WithDelegation(ResettableClassFileTransformer var1) {
         this.classFileTransformer = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.classFileTransformer.equals(((WithDelegation)var1).classFileTransformer);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
      }

      public Iterator<AgentBuilder.Transformer> iterator(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
         return this.classFileTransformer.iterator(var1, var2, var3, var4, var5);
      }

      public boolean reset(Instrumentation var1, ResettableClassFileTransformer var2, AgentBuilder.RedefinitionStrategy var3, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy var4, AgentBuilder.RedefinitionStrategy.BatchAllocator var5, AgentBuilder.RedefinitionStrategy.Listener var6) {
         return this.classFileTransformer.reset(var1, var2, var3, var4, var5, var6);
      }
   }
}
