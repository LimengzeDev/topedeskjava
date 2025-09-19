package net.bytebuddy.utility;

import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum JavaType {
   private static final JavaType[] $VALUES;
   ACCESS_CONTROL_CONTEXT,
   CALL_SITE,
   CLASS_DESCRIPTION,
   CONSTABLE,
   CONSTANT_BOOTSTRAPS,
   CONSTANT_DESCRIPTION,
   DIRECT_METHOD_HANDLE_DESCRIPTION,
   DYNAMIC_CONSTANT_DESCRIPTION,
   EXECUTABLE,
   METHOD_HANDLE,
   METHOD_HANDLES,
   METHOD_HANDLES_LOOKUP,
   METHOD_HANDLE_DESCRIPTION,
   METHOD_TYPE,
   METHOD_TYPE_DESCRIPTION,
   MODULE,
   OBJECT_METHODS,
   PARAMETER,
   RECORD,
   TYPE_DESCRIPTOR,
   TYPE_DESCRIPTOR_OF_FIELD,
   TYPE_DESCRIPTOR_OF_METHOD,
   VAR_HANDLE;

   private transient Boolean available;
   private transient Class loaded;
   private final TypeDescription typeDescription;

   static {
      JavaType var0 = new JavaType("CONSTABLE", 0, "java.lang.constant.Constable", 1537, TypeDescription.UNDEFINED, new TypeDefinition[0]);
      CONSTABLE = var0;
      JavaType var18 = new JavaType("TYPE_DESCRIPTOR", 1, "java.lang.invoke.TypeDescriptor", 1537, TypeDescription.UNDEFINED, new TypeDefinition[0]);
      TYPE_DESCRIPTOR = var18;
      JavaType var11 = new JavaType("TYPE_DESCRIPTOR_OF_FIELD", 2, "java.lang.invoke.TypeDescriptor$OfField", 1537, TypeDescription.UNDEFINED, new TypeDefinition[]{var18.getTypeStub()});
      TYPE_DESCRIPTOR_OF_FIELD = var11;
      JavaType var14 = new JavaType("TYPE_DESCRIPTOR_OF_METHOD", 3, "java.lang.invoke.TypeDescriptor$OfMethod", 1537, TypeDescription.UNDEFINED, new TypeDefinition[]{var18.getTypeStub()});
      TYPE_DESCRIPTOR_OF_METHOD = var14;
      JavaType var2 = new JavaType("CONSTANT_DESCRIPTION", 4, "java.lang.constant.ConstantDesc", 1537, TypeDescription.UNDEFINED, new TypeDefinition[0]);
      CONSTANT_DESCRIPTION = var2;
      JavaType var5 = new JavaType("DYNAMIC_CONSTANT_DESCRIPTION", 5, "java.lang.constant.DynamicConstantDesc", 1025, TypeDescription.ForLoadedType.of(Object.class), new TypeDefinition[]{var2.getTypeStub()});
      DYNAMIC_CONSTANT_DESCRIPTION = var5;
      JavaType var7 = new JavaType("CLASS_DESCRIPTION", 6, "java.lang.constant.ClassDesc", 1537, TypeDescription.UNDEFINED, new TypeDefinition[]{var2.getTypeStub(), var11.getTypeStub()});
      CLASS_DESCRIPTION = var7;
      JavaType var8 = new JavaType("METHOD_TYPE_DESCRIPTION", 7, "java.lang.constant.MethodTypeDesc", 1537, TypeDescription.UNDEFINED, new TypeDefinition[]{var2.getTypeStub(), var14.getTypeStub()});
      METHOD_TYPE_DESCRIPTION = var8;
      JavaType var12 = new JavaType("METHOD_HANDLE_DESCRIPTION", 8, "java.lang.constant.MethodHandleDesc", 1537, TypeDescription.UNDEFINED, new TypeDefinition[]{var2.getTypeStub()});
      METHOD_HANDLE_DESCRIPTION = var12;
      JavaType var20 = new JavaType("DIRECT_METHOD_HANDLE_DESCRIPTION", 9, "java.lang.constant.DirectMethodHandleDesc", 1537, TypeDescription.UNDEFINED, new TypeDefinition[]{var12.getTypeStub()});
      DIRECT_METHOD_HANDLE_DESCRIPTION = var20;
      JavaType var4 = new JavaType("METHOD_HANDLE", 10, "java.lang.invoke.MethodHandle", 1025, TypeDescription.ForLoadedType.of(Object.class), new TypeDefinition[]{var0.getTypeStub()});
      METHOD_HANDLE = var4;
      JavaType var3 = new JavaType("METHOD_HANDLES", 11, "java.lang.invoke.MethodHandles", 1, Object.class, new Type[0]);
      METHOD_HANDLES = var3;
      JavaType var21 = new JavaType("METHOD_TYPE", 12, "java.lang.invoke.MethodType", 17, TypeDescription.ForLoadedType.of(Object.class), new TypeDefinition[]{var0.getTypeStub(), var14.getTypeStub(), TypeDescription.ForLoadedType.of(Serializable.class)});
      METHOD_TYPE = var21;
      JavaType var15 = new JavaType("METHOD_HANDLES_LOOKUP", 13, "java.lang.invoke.MethodHandles$Lookup", 25, Object.class, new Type[0]);
      METHOD_HANDLES_LOOKUP = var15;
      JavaType var22 = new JavaType("CALL_SITE", 14, "java.lang.invoke.CallSite", 1025, Object.class, new Type[0]);
      CALL_SITE = var22;
      JavaType var16 = new JavaType("VAR_HANDLE", 15, "java.lang.invoke.VarHandle", 1025, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDefinition[]{var0.getTypeStub()});
      VAR_HANDLE = var16;
      JavaType var19 = new JavaType("PARAMETER", 16, "java.lang.reflect.Parameter", 17, Object.class, new Type[]{AnnotatedElement.class});
      PARAMETER = var19;
      JavaType var1 = new JavaType("EXECUTABLE", 17, "java.lang.reflect.Executable", 1025, AccessibleObject.class, new Type[]{Member.class, GenericDeclaration.class});
      EXECUTABLE = var1;
      JavaType var17 = new JavaType("MODULE", 18, "java.lang.Module", 17, Object.class, new Type[]{AnnotatedElement.class});
      MODULE = var17;
      JavaType var13 = new JavaType("CONSTANT_BOOTSTRAPS", 19, "java.lang.invoke.ConstantBootstraps", 17, Object.class, new Type[0]);
      CONSTANT_BOOTSTRAPS = var13;
      JavaType var6 = new JavaType("RECORD", 20, "java.lang.Record", 1025, Object.class, new Type[0]);
      RECORD = var6;
      JavaType var10 = new JavaType("OBJECT_METHODS", 21, "java.lang.runtime.ObjectMethods", 1, Object.class, new Type[0]);
      OBJECT_METHODS = var10;
      JavaType var9 = new JavaType("ACCESS_CONTROL_CONTEXT", 22, "java.security.AccessControlContext", 17, TypeDescription.UNDEFINED, new TypeDefinition[0]);
      ACCESS_CONTROL_CONTEXT = var9;
      $VALUES = new JavaType[]{var0, var18, var11, var14, var2, var5, var7, var8, var12, var20, var4, var3, var21, var15, var22, var16, var19, var1, var17, var13, var6, var10, var9};
   }

   private JavaType(String var3, int var4, @MaybeNull Type var5, Type... var6) {
      TypeDescription.Generic var7;
      if (var5 == null) {
         var7 = TypeDescription.Generic.UNDEFINED;
      } else {
         var7 = TypeDefinition.Sort.describe(var5);
      }

      this(var3, var4, (TypeDescription.Generic)var7, (TypeList.Generic)(new TypeList.Generic.ForLoadedTypes(var6)));
   }

   private JavaType(String var3, int var4, @MaybeNull TypeDefinition var5, TypeDefinition... var6) {
      TypeDescription.Generic var7;
      if (var5 == null) {
         var7 = TypeDescription.Generic.UNDEFINED;
      } else {
         var7 = var5.asGenericType();
      }

      this(var3, var4, (TypeDescription.Generic)var7, (TypeList.Generic)(new TypeList.Generic.Explicit(var6)));
   }

   private JavaType(String var3, int var4, @MaybeNull TypeDescription.Generic var5, TypeList.Generic var6) {
      this.typeDescription = new LatentTypeWithSimpleName(var3, var4, var5, var6);
   }

   @CachedReturnPlugin.Enhance("available")
   private Boolean doIsAvailable() {
      Boolean var1;
      if (this.available != null) {
         var1 = null;
      } else {
         try {
            this.load();
            var1 = true;
         } catch (ClassNotFoundException var3) {
            var1 = false;
         }
      }

      if (var1 == null) {
         var1 = this.available;
         Boolean var2 = (Boolean)var1;
      } else {
         this.available = var1;
      }

      return var1;
   }

   public TypeDescription getTypeStub() {
      return this.typeDescription;
   }

   public boolean isAvailable() {
      return this.doIsAvailable();
   }

   public boolean isInstance(Object var1) {
      if (!this.isAvailable()) {
         return false;
      } else {
         try {
            boolean var2 = this.load().isInstance(var1);
            return var2;
         } catch (ClassNotFoundException var3) {
            return false;
         }
      }
   }

   @CachedReturnPlugin.Enhance("loaded")
   public Class<?> load() throws ClassNotFoundException {
      Class var1;
      if (this.loaded != null) {
         var1 = null;
      } else {
         var1 = Class.forName(this.typeDescription.getName(), false, ClassLoadingStrategy.BOOTSTRAP_LOADER);
      }

      if (var1 == null) {
         var1 = this.loaded;
         Class var2 = (Class)var1;
      } else {
         this.loaded = var1;
      }

      return var1;
   }

   public TypeDescription loadAsDescription() throws ClassNotFoundException {
      return TypeDescription.ForLoadedType.of(this.load());
   }

   protected static class LatentTypeWithSimpleName extends TypeDescription.Latent {
      protected LatentTypeWithSimpleName(String var1, int var2, @MaybeNull TypeDescription.Generic var3, List<? extends TypeDescription.Generic> var4) {
         super(var1, var2, var3, var4);
      }

      public String getSimpleName() {
         String var2 = this.getName();
         int var1 = Math.max(var2.lastIndexOf(36), var2.lastIndexOf(46));
         if (var1 != -1) {
            var2 = var2.substring(var1 + 1);
         }

         return var2;
      }
   }
}
