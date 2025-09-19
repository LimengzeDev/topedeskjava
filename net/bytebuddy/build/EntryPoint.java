package net.bytebuddy.build;

import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface EntryPoint {
   ByteBuddy byteBuddy(ClassFileVersion var1);

   DynamicType.Builder<?> transform(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4);

   public static enum Default implements EntryPoint {
      private static final Default[] $VALUES;
      DECORATE,
      REBASE,
      REDEFINE,
      REDEFINE_LOCAL;

      static {
         Default var0 = new Default("REBASE", 0) {
            public ByteBuddy byteBuddy(ClassFileVersion var1) {
               return new ByteBuddy(var1);
            }

            public DynamicType.Builder<?> transform(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4) {
               return var2.rebase(var1, var3, var4);
            }
         };
         REBASE = var0;
         Default var1 = new Default("REDEFINE", 1) {
            public ByteBuddy byteBuddy(ClassFileVersion var1) {
               return new ByteBuddy(var1);
            }

            public DynamicType.Builder<?> transform(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4) {
               return var2.redefine(var1, var3);
            }
         };
         REDEFINE = var1;
         Default var2 = new Default("REDEFINE_LOCAL", 2) {
            public ByteBuddy byteBuddy(ClassFileVersion var1) {
               return (new ByteBuddy(var1)).with(Implementation.Context.Disabled.Factory.INSTANCE);
            }

            public DynamicType.Builder<?> transform(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4) {
               return var2.redefine(var1, var3).ignoreAlso((ElementMatcher)ElementMatchers.not(ElementMatchers.isDeclaredBy(var1)));
            }
         };
         REDEFINE_LOCAL = var2;
         Default var3 = new Default("DECORATE", 3) {
            public ByteBuddy byteBuddy(ClassFileVersion var1) {
               return (new ByteBuddy(var1)).with(MethodGraph.Compiler.ForDeclaredMethods.INSTANCE).with(Implementation.Context.Disabled.Factory.INSTANCE);
            }

            public DynamicType.Builder<?> transform(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4) {
               return var2.decorate(var1, var3);
            }
         };
         DECORATE = var3;
         $VALUES = new Default[]{var0, var1, var2, var3};
      }

      private Default() {
      }

      // $FF: synthetic method
      Default(Object var3) {
         this();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Unvalidated implements EntryPoint {
      private final EntryPoint delegate;

      public Unvalidated(EntryPoint var1) {
         this.delegate = var1;
      }

      public ByteBuddy byteBuddy(ClassFileVersion var1) {
         return this.delegate.byteBuddy(var1).with(TypeValidation.DISABLED);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.delegate.equals(((Unvalidated)var1).delegate);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.delegate.hashCode();
      }

      public DynamicType.Builder<?> transform(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4) {
         return this.delegate.transform(var1, var2, var3, var4);
      }
   }
}
