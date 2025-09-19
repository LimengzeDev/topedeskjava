package net.bytebuddy.dynamic;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.dynamic.scaffold.TypeInitializer;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface TypeResolutionStrategy {
   Resolved resolve();

   @HashCodeAndEqualsPlugin.Enhance
   public static class Active implements TypeResolutionStrategy {
      private final NexusAccessor nexusAccessor;

      public Active() {
         this(new NexusAccessor());
      }

      public Active(NexusAccessor var1) {
         this.nexusAccessor = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.nexusAccessor.equals(((Active)var1).nexusAccessor);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode();
      }

      public Resolved resolve() {
         return new Resolved(this.nexusAccessor, (new Random()).nextInt());
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Resolved implements Resolved {
         private final int identification;
         private final NexusAccessor nexusAccessor;

         protected Resolved(NexusAccessor var1, int var2) {
            this.nexusAccessor = var1;
            this.identification = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.identification;
               Resolved var3 = (Resolved)var1;
               if (var2 != var3.identification) {
                  return false;
               } else {
                  return this.nexusAccessor.equals(var3.nexusAccessor);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode()) * 31 + this.identification;
         }

         public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(DynamicType var1, @MaybeNull S var2, ClassLoadingStrategy<? super S> var3) {
            HashMap var5 = new HashMap(var1.getLoadedTypeInitializers());
            TypeDescription var4 = var1.getTypeDescription();
            Map var6 = var3.load(var2, var1.getAllTypes());
            this.nexusAccessor.register(var4.getName(), ((Class)var6.get(var4)).getClassLoader(), this.identification, (LoadedTypeInitializer)var5.remove(var4));
            Iterator var8 = var5.entrySet().iterator();

            while(var8.hasNext()) {
               Map.Entry var7 = (Map.Entry)var8.next();
               ((LoadedTypeInitializer)var7.getValue()).onLoad((Class)var6.get(var7.getKey()));
            }

            return var6;
         }

         public TypeInitializer injectedInto(TypeInitializer var1) {
            return var1.expandWith(new NexusAccessor.InitializationAppender(this.identification));
         }
      }
   }

   public static enum Disabled implements TypeResolutionStrategy, Resolved {
      private static final Disabled[] $VALUES;
      INSTANCE;

      static {
         Disabled var0 = new Disabled("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Disabled[]{var0};
      }

      public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(DynamicType var1, @MaybeNull S var2, ClassLoadingStrategy<? super S> var3) {
         throw new IllegalStateException("Cannot initialize a dynamic type for a disabled type resolution strategy");
      }

      public TypeInitializer injectedInto(TypeInitializer var1) {
         return var1;
      }

      public Resolved resolve() {
         return this;
      }
   }

   public static enum Lazy implements TypeResolutionStrategy, Resolved {
      private static final Lazy[] $VALUES;
      INSTANCE;

      static {
         Lazy var0 = new Lazy("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Lazy[]{var0};
      }

      public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(DynamicType var1, @MaybeNull S var2, ClassLoadingStrategy<? super S> var3) {
         return var3.load(var2, var1.getAllTypes());
      }

      public TypeInitializer injectedInto(TypeInitializer var1) {
         return var1;
      }

      public Resolved resolve() {
         return this;
      }
   }

   public static enum Passive implements TypeResolutionStrategy, Resolved {
      private static final Passive[] $VALUES;
      INSTANCE;

      static {
         Passive var0 = new Passive("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Passive[]{var0};
      }

      public <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(DynamicType var1, @MaybeNull S var2, ClassLoadingStrategy<? super S> var3) {
         Map var5 = var3.load(var2, var1.getAllTypes());
         Iterator var6 = var1.getLoadedTypeInitializers().entrySet().iterator();

         while(var6.hasNext()) {
            Map.Entry var4 = (Map.Entry)var6.next();
            ((LoadedTypeInitializer)var4.getValue()).onLoad((Class)var5.get(var4.getKey()));
         }

         return new HashMap(var5);
      }

      public TypeInitializer injectedInto(TypeInitializer var1) {
         return var1;
      }

      public Resolved resolve() {
         return this;
      }
   }

   public interface Resolved {
      <S extends ClassLoader> Map<TypeDescription, Class<?>> initialize(DynamicType var1, @MaybeNull S var2, ClassLoadingStrategy<? super S> var3);

      TypeInitializer injectedInto(TypeInitializer var1);
   }
}
