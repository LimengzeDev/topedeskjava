package net.bytebuddy.dynamic.scaffold.subclass;

import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class SubclassImplementationTarget extends Implementation.Target.AbstractBase {
   protected final OriginTypeResolver originTypeResolver;

   protected SubclassImplementationTarget(TypeDescription var1, MethodGraph.Linked var2, Implementation.Target.AbstractBase.DefaultMethodInvocation var3, OriginTypeResolver var4) {
      super(var1, var2, var3);
      this.originTypeResolver = var4;
   }

   private Implementation.SpecialMethodInvocation invokeConstructor(MethodDescription.SignatureToken var1) {
      TypeDescription.Generic var2 = this.instrumentedType.getSuperClass();
      Object var3;
      if (var2 == null) {
         var3 = new MethodList.Empty();
      } else {
         var3 = (MethodList)var2.getDeclaredMethods().filter(ElementMatchers.hasSignature(var1).and(ElementMatchers.isVisibleTo(this.instrumentedType)));
      }

      if (((MethodList)var3).size() == 1) {
         var3 = Implementation.SpecialMethodInvocation.Simple.of((MethodDescription)((MethodList)var3).getOnly(), var2.asErasure());
      } else {
         var3 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
      }

      return (Implementation.SpecialMethodInvocation)var3;
   }

   private Implementation.SpecialMethodInvocation invokeMethod(MethodDescription.SignatureToken var1) {
      MethodGraph.Node var2 = this.methodGraph.getSuperClassGraph().locate(var1);
      Object var3;
      if (var2.getSort().isUnique()) {
         var3 = Implementation.SpecialMethodInvocation.Simple.of(var2.getRepresentative(), this.instrumentedType.getSuperClass().asErasure());
      } else {
         var3 = Implementation.SpecialMethodInvocation.Illegal.INSTANCE;
      }

      return (Implementation.SpecialMethodInvocation)var3;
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
         return this.originTypeResolver.equals(((SubclassImplementationTarget)var1).originTypeResolver);
      }
   }

   public TypeDefinition getOriginType() {
      return this.originTypeResolver.identify(this.instrumentedType);
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.originTypeResolver.hashCode();
   }

   public Implementation.SpecialMethodInvocation invokeSuper(MethodDescription.SignatureToken var1) {
      Implementation.SpecialMethodInvocation var2;
      if (var1.getName().equals("<init>")) {
         var2 = this.invokeConstructor(var1);
      } else {
         var2 = this.invokeMethod(var1);
      }

      return var2;
   }

   public static enum Factory implements Implementation.Target.Factory {
      private static final Factory[] $VALUES;
      LEVEL_TYPE,
      SUPER_CLASS;

      private final OriginTypeResolver originTypeResolver;

      static {
         Factory var0 = new Factory("SUPER_CLASS", 0, SubclassImplementationTarget.OriginTypeResolver.SUPER_CLASS);
         SUPER_CLASS = var0;
         Factory var1 = new Factory("LEVEL_TYPE", 1, SubclassImplementationTarget.OriginTypeResolver.LEVEL_TYPE);
         LEVEL_TYPE = var1;
         $VALUES = new Factory[]{var0, var1};
      }

      private Factory(OriginTypeResolver var3) {
         this.originTypeResolver = var3;
      }

      public Implementation.Target make(TypeDescription var1, MethodGraph.Linked var2, ClassFileVersion var3) {
         return new SubclassImplementationTarget(var1, var2, Implementation.Target.AbstractBase.DefaultMethodInvocation.of(var3), this.originTypeResolver);
      }
   }

   public static enum OriginTypeResolver {
      private static final OriginTypeResolver[] $VALUES;
      LEVEL_TYPE,
      SUPER_CLASS;

      static {
         OriginTypeResolver var1 = new OriginTypeResolver("SUPER_CLASS", 0) {
            protected TypeDefinition identify(TypeDescription var1) {
               return var1.getSuperClass();
            }
         };
         SUPER_CLASS = var1;
         OriginTypeResolver var0 = new OriginTypeResolver("LEVEL_TYPE", 1) {
            protected TypeDefinition identify(TypeDescription var1) {
               return var1;
            }
         };
         LEVEL_TYPE = var0;
         $VALUES = new OriginTypeResolver[]{var1, var0};
      }

      private OriginTypeResolver() {
      }

      // $FF: synthetic method
      OriginTypeResolver(Object var3) {
         this();
      }

      protected abstract TypeDefinition identify(TypeDescription var1);
   }
}
