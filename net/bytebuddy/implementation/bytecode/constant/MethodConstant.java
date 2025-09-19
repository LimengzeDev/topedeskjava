package net.bytebuddy.implementation.bytecode.constant;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.auxiliary.PrivilegedMemberLookupAction;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

public abstract class MethodConstant extends StackManipulation.AbstractBase {
   @MaybeNull
   protected static final MethodDescription.InDefinedShape DO_PRIVILEGED = doPrivileged();
   protected final MethodDescription.InDefinedShape methodDescription;

   protected MethodConstant(MethodDescription.InDefinedShape var1) {
      this.methodDescription = var1;
   }

   @MaybeNull
   private static MethodDescription.InDefinedShape doPrivileged() {
      MethodDescription.ForLoadedMethod var1 = null;

      MethodDescription.ForLoadedMethod var2;
      label23: {
         boolean var0;
         try {
            var2 = new MethodDescription.ForLoadedMethod(Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class));

            try {
               var0 = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            } catch (SecurityException var3) {
               break label23;
            }
         } catch (Exception var4) {
            return var1;
         }

         if (!var0) {
            return var1;
         }
      }

      var1 = var2;
      return var1;
   }

   public static CanCache of(MethodDescription.InDefinedShape var0) {
      if (var0.isTypeInitializer()) {
         return MethodConstant.CanCacheIllegal.INSTANCE;
      } else {
         return (CanCache)(var0.isConstructor() ? new ForConstructor(var0) : new ForMethod(var0));
      }
   }

   public static CanCache ofPrivileged(MethodDescription.InDefinedShape var0) {
      if (DO_PRIVILEGED == null) {
         return of(var0);
      } else if (var0.isTypeInitializer()) {
         return MethodConstant.CanCacheIllegal.INSTANCE;
      } else {
         return var0.isConstructor() ? (new ForConstructor(var0)).withPrivilegedLookup() : (new ForMethod(var0)).withPrivilegedLookup();
      }
   }

   protected static List<StackManipulation> typeConstantsFor(List<TypeDescription> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(ClassConstant.of((TypeDescription)var2.next()));
      }

      return var1;
   }

   protected abstract MethodDescription.InDefinedShape accessorMethod();

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      return (new StackManipulation.Compound(new StackManipulation[]{ClassConstant.of(this.methodDescription.getDeclaringType()), this.methodName(), ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class)).withValues(typeConstantsFor(this.methodDescription.getParameters().asTypeList().asErasures())), MethodInvocation.invoke(this.accessorMethod())})).apply(var1, var2);
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         MethodConstant var2 = (MethodConstant)var1;
         return this.methodDescription.equals(var2.methodDescription);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return this.methodDescription.hashCode();
   }

   protected abstract StackManipulation methodName();

   protected CanCache withPrivilegedLookup() {
      return new PrivilegedLookup(this.methodDescription, this.methodName());
   }

   protected static class CachedConstructor implements StackManipulation {
      private static final TypeDescription CONSTRUCTOR_TYPE = TypeDescription.ForLoadedType.of(Constructor.class);
      private final StackManipulation constructorConstant;

      protected CachedConstructor(StackManipulation var1) {
         this.constructorConstant = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return FieldAccess.forField(var2.cache(this.constructorConstant, CONSTRUCTOR_TYPE)).read().apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            CachedConstructor var2 = (CachedConstructor)var1;
            return this.constructorConstant.equals(var2.constructorConstant);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.constructorConstant.hashCode();
      }

      public boolean isValid() {
         return this.constructorConstant.isValid();
      }
   }

   protected static class CachedMethod implements StackManipulation {
      private static final TypeDescription METHOD_TYPE = TypeDescription.ForLoadedType.of(Method.class);
      private final StackManipulation methodConstant;

      protected CachedMethod(StackManipulation var1) {
         this.methodConstant = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return FieldAccess.forField(var2.cache(this.methodConstant, METHOD_TYPE)).read().apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            CachedMethod var2 = (CachedMethod)var1;
            return this.methodConstant.equals(var2.methodConstant);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.methodConstant.hashCode();
      }

      public boolean isValid() {
         return this.methodConstant.isValid();
      }
   }

   public interface CanCache extends StackManipulation {
      StackManipulation cached();
   }

   protected static enum CanCacheIllegal implements CanCache {
      private static final CanCacheIllegal[] $VALUES;
      INSTANCE;

      static {
         CanCacheIllegal var0 = new CanCacheIllegal("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new CanCacheIllegal[]{var0};
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return StackManipulation.Illegal.INSTANCE.apply(var1, var2);
      }

      public StackManipulation cached() {
         return StackManipulation.Illegal.INSTANCE;
      }

      public boolean isValid() {
         return false;
      }
   }

   protected static class ForConstructor extends MethodConstant implements CanCache {
      private static final MethodDescription.InDefinedShape GET_CONSTRUCTOR;
      private static final MethodDescription.InDefinedShape GET_DECLARED_CONSTRUCTOR;

      static {
         try {
            MethodDescription.ForLoadedMethod var0 = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getConstructor", Class[].class));
            GET_CONSTRUCTOR = var0;
            var0 = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getDeclaredConstructor", Class[].class));
            GET_DECLARED_CONSTRUCTOR = var0;
         } catch (NoSuchMethodException var1) {
            throw new IllegalStateException("Could not locate Class::getDeclaredConstructor", var1);
         }
      }

      protected ForConstructor(MethodDescription.InDefinedShape var1) {
         super(var1);
      }

      protected MethodDescription.InDefinedShape accessorMethod() {
         MethodDescription.InDefinedShape var1;
         if (this.methodDescription.isPublic()) {
            var1 = GET_CONSTRUCTOR;
         } else {
            var1 = GET_DECLARED_CONSTRUCTOR;
         }

         return var1;
      }

      public StackManipulation cached() {
         return new CachedConstructor(this);
      }

      protected StackManipulation methodName() {
         return StackManipulation.Trivial.INSTANCE;
      }
   }

   protected static class ForMethod extends MethodConstant implements CanCache {
      private static final MethodDescription.InDefinedShape GET_DECLARED_METHOD;
      private static final MethodDescription.InDefinedShape GET_METHOD;

      static {
         try {
            MethodDescription.ForLoadedMethod var0 = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getMethod", String.class, Class[].class));
            GET_METHOD = var0;
            var0 = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getDeclaredMethod", String.class, Class[].class));
            GET_DECLARED_METHOD = var0;
         } catch (NoSuchMethodException var1) {
            throw new IllegalStateException("Could not locate method lookup", var1);
         }
      }

      protected ForMethod(MethodDescription.InDefinedShape var1) {
         super(var1);
      }

      protected MethodDescription.InDefinedShape accessorMethod() {
         MethodDescription.InDefinedShape var1;
         if (this.methodDescription.isPublic()) {
            var1 = GET_METHOD;
         } else {
            var1 = GET_DECLARED_METHOD;
         }

         return var1;
      }

      public StackManipulation cached() {
         return new CachedMethod(this);
      }

      protected StackManipulation methodName() {
         return new TextConstant(this.methodDescription.getInternalName());
      }
   }

   protected static class PrivilegedLookup implements StackManipulation, CanCache {
      private final MethodDescription.InDefinedShape methodDescription;
      private final StackManipulation methodName;

      protected PrivilegedLookup(MethodDescription.InDefinedShape var1, StackManipulation var2) {
         this.methodDescription = var1;
         this.methodName = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         if (MethodConstant.DO_PRIVILEGED != null) {
            TypeDescription var3 = var2.register(PrivilegedMemberLookupAction.of(this.methodDescription));
            StackManipulation var4 = TypeCreation.of(var3);
            Duplication var7 = Duplication.SINGLE;
            StackManipulation var5 = ClassConstant.of(this.methodDescription.getDeclaringType());
            StackManipulation var8 = this.methodName;
            StackManipulation var6 = ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class)).withValues(MethodConstant.typeConstantsFor(this.methodDescription.getParameters().asTypeList().asErasures()));
            MethodInvocation.WithImplicitInvocationTargetType var10 = MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly());
            MethodInvocation.WithImplicitInvocationTargetType var9 = MethodInvocation.invoke(MethodConstant.DO_PRIVILEGED);
            Class var11;
            if (this.methodDescription.isConstructor()) {
               var11 = Constructor.class;
            } else {
               var11 = Method.class;
            }

            return (new StackManipulation.Compound(new StackManipulation[]{var4, var7, var5, var8, var6, var10, var9, TypeCasting.to(TypeDescription.ForLoadedType.of(var11))})).apply(var1, var2);
         } else {
            throw new IllegalStateException("Privileged method invocation is not supported on the current VM");
         }
      }

      public StackManipulation cached() {
         Object var1;
         if (this.methodDescription.isConstructor()) {
            var1 = new CachedConstructor(this);
         } else {
            var1 = new CachedMethod(this);
         }

         return (StackManipulation)var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            PrivilegedLookup var2 = (PrivilegedLookup)var1;
            return this.methodDescription.equals(var2.methodDescription);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.methodDescription.hashCode();
      }

      public boolean isValid() {
         return this.methodName.isValid();
      }
   }
}
