package net.bytebuddy.utility;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.DoubleConstant;
import net.bytebuddy.implementation.bytecode.constant.FloatConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.JavaConstantValue;
import net.bytebuddy.implementation.bytecode.constant.LongConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface JavaConstant extends ConstantValue {
   <T> T accept(Visitor<T> var1);

   Object toDescription();

   public static class Dynamic implements JavaConstant {
      public static final String DEFAULT_NAME = "_";
      private final List<JavaConstant> arguments;
      private final MethodHandle bootstrap;
      private final String name;
      private final TypeDescription typeDescription;

      protected Dynamic(String var1, TypeDescription var2, MethodHandle var3, List<JavaConstant> var4) {
         this.name = var1;
         this.typeDescription = var2;
         this.bootstrap = var3;
         this.arguments = var4;
      }

      public static Dynamic bootstrap(String var0, Constructor<?> var1, List<?> var2) {
         return bootstrap(var0, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)), (List)var2);
      }

      public static Dynamic bootstrap(String var0, Constructor<?> var1, Object... var2) {
         return bootstrap(var0, var1, Arrays.asList(var2));
      }

      public static Dynamic bootstrap(String var0, Method var1, List<?> var2) {
         return bootstrap(var0, (MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)), (List)var2);
      }

      public static Dynamic bootstrap(String var0, Method var1, Object... var2) {
         return bootstrap(var0, var1, Arrays.asList(var2));
      }

      public static Dynamic bootstrap(String var0, MethodDescription.InDefinedShape var1, List<?> var2) {
         if (var0.length() != 0 && !var0.contains(".")) {
            ArrayList var4 = new ArrayList(var2.size());
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               var4.add(JavaConstant.Simple.wrap(var3.next()));
            }

            if (var1.isConstantBootstrap(TypeList.Explicit.of(var4))) {
               TypeDescription var7;
               if (var1.isConstructor()) {
                  var7 = var1.getDeclaringType();
               } else {
                  var7 = var1.getReturnType().asErasure();
               }

               MethodHandle.HandleType var8;
               if (var1.isConstructor()) {
                  var8 = JavaConstant.MethodHandle.HandleType.INVOKE_SPECIAL_CONSTRUCTOR;
               } else {
                  var8 = JavaConstant.MethodHandle.HandleType.INVOKE_STATIC;
               }

               return new Dynamic(var0, var7, new MethodHandle(var8, var1.getDeclaringType(), var1.getInternalName(), var1.getReturnType().asErasure(), var1.getParameters().asTypeList().asErasures()), var4);
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Not a valid bootstrap method ");
               var5.append(var1);
               var5.append(" for ");
               var5.append(var2);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("Not a valid field name: ");
            var6.append(var0);
            throw new IllegalArgumentException(var6.toString());
         }
      }

      public static Dynamic bootstrap(String var0, MethodDescription.InDefinedShape var1, Object... var2) {
         return bootstrap(var0, var1, Arrays.asList(var2));
      }

      public static JavaConstant ofArrayVarHandle(Class<?> var0) {
         return ofArrayVarHandle(TypeDescription.ForLoadedType.of(var0));
      }

      public static JavaConstant ofArrayVarHandle(TypeDescription var0) {
         if (var0.isArray()) {
            return new Dynamic("_", JavaType.VAR_HANDLE.getTypeStub(), new MethodHandle(JavaConstant.MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "arrayVarHandle", JavaType.VAR_HANDLE.getTypeStub(), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.singletonList(JavaConstant.Simple.of(var0)));
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not an array type: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public static JavaConstant ofEnumeration(Enum<?> var0) {
         return ofEnumeration((EnumerationDescription)(new EnumerationDescription.ForLoadedEnumeration(var0)));
      }

      public static JavaConstant ofEnumeration(EnumerationDescription var0) {
         return new Dynamic(var0.getValue(), var0.getEnumerationType(), new MethodHandle(JavaConstant.MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "enumConstant", TypeDescription.ForLoadedType.of(Enum.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.emptyList());
      }

      public static Dynamic ofField(Field var0) {
         return ofField((FieldDescription.InDefinedShape)(new FieldDescription.ForLoadedField(var0)));
      }

      public static Dynamic ofField(FieldDescription.InDefinedShape var0) {
         if (var0.isStatic() && var0.isFinal()) {
            boolean var1;
            if (var0.getType().isPrimitive()) {
               var1 = var0.getType().asErasure().asBoxed().equals(var0.getType().asErasure());
            } else {
               var1 = var0.getDeclaringType().equals(var0.getType().asErasure());
            }

            String var3 = var0.getInternalName();
            TypeDescription var4 = var0.getType().asErasure();
            MethodHandle.HandleType var6 = JavaConstant.MethodHandle.HandleType.INVOKE_STATIC;
            TypeDescription var5 = JavaType.CONSTANT_BOOTSTRAPS.getTypeStub();
            TypeDescription var7 = TypeDescription.ForLoadedType.of(Object.class);
            List var9;
            if (var1) {
               var9 = Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class));
            } else {
               var9 = Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class));
            }

            MethodHandle var10 = new MethodHandle(var6, var5, "getStaticFinal", var7, var9);
            List var8;
            if (var1) {
               var8 = Collections.emptyList();
            } else {
               var8 = Collections.singletonList(JavaConstant.Simple.of(var0.getDeclaringType()));
            }

            return new Dynamic(var3, var4, var10, var8);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Field must be static and final: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public static Dynamic ofInvocation(Constructor<?> var0, List<?> var1) {
         return ofInvocation((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var0)), (List)var1);
      }

      public static Dynamic ofInvocation(Constructor<?> var0, Object... var1) {
         return ofInvocation(var0, Arrays.asList(var1));
      }

      public static Dynamic ofInvocation(Method var0, List<?> var1) {
         return ofInvocation((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)), (List)var1);
      }

      public static Dynamic ofInvocation(Method var0, Object... var1) {
         return ofInvocation(var0, Arrays.asList(var1));
      }

      public static Dynamic ofInvocation(MethodDescription.InDefinedShape var0, List<?> var1) {
         if (!var0.isConstructor() && var0.getReturnType().represents(Void.TYPE)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Bootstrap method is no constructor or non-void static factory: ");
            var9.append(var0);
            throw new IllegalArgumentException(var9.toString());
         } else {
            StringBuilder var11;
            label84: {
               byte var2;
               int var3;
               if (var0.isVarArgs()) {
                  var3 = var0.getParameters().size();
                  if (!var0.isStatic() && !var0.isConstructor()) {
                     var2 = 1;
                  } else {
                     var2 = 0;
                  }

                  if (var3 + var2 > var1.size() + 1) {
                     break label84;
                  }
               } else {
                  var3 = var0.getParameters().size();
                  if (!var0.isStatic() && !var0.isConstructor()) {
                     var2 = 1;
                  } else {
                     var2 = 0;
                  }

                  if (var3 + var2 != var1.size()) {
                     break label84;
                  }
               }

               Object var4;
               if (!var0.isStatic() && !var0.isConstructor()) {
                  var4 = CompoundList.of((Object)var0.getDeclaringType(), (List)var0.getParameters().asTypeList().asErasures());
               } else {
                  var4 = var0.getParameters().asTypeList().asErasures();
               }

               Iterator var10;
               if (var0.isVarArgs()) {
                  var10 = CompoundList.of(((List)var4).subList(0, ((List)var4).size() - 1), Collections.nCopies(var1.size() - ((List)var4).size() + 1, ((TypeDescription)((List)var4).get(((List)var4).size() - 1)).getComponentType())).iterator();
               } else {
                  var10 = ((List)var4).iterator();
               }

               ArrayList var5 = new ArrayList(var1.size() + 1);
               var5.add(JavaConstant.MethodHandle.of(var0));
               Iterator var7 = var1.iterator();

               while(var7.hasNext()) {
                  JavaConstant var6 = JavaConstant.Simple.wrap(var7.next());
                  if (!var6.getTypeDescription().isAssignableTo((TypeDescription)var10.next())) {
                     var11 = new StringBuilder();
                     var11.append("Cannot assign ");
                     var11.append(var1);
                     var11.append(" to ");
                     var11.append(var0);
                     throw new IllegalArgumentException(var11.toString());
                  }

                  var5.add(var6);
               }

               TypeDescription var8;
               if (var0.isConstructor()) {
                  var8 = var0.getDeclaringType();
               } else {
                  var8 = var0.getReturnType().asErasure();
               }

               return new Dynamic("_", var8, new MethodHandle(JavaConstant.MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "invoke", TypeDescription.ForLoadedType.of(Object.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), JavaType.METHOD_HANDLE.getTypeStub(), TypeDescription.ArrayProjection.of(TypeDescription.ForLoadedType.of(Object.class)))), var5);
            }

            var11 = new StringBuilder();
            var11.append("Cannot assign ");
            var11.append(var1);
            var11.append(" to ");
            var11.append(var0);
            throw new IllegalArgumentException(var11.toString());
         }
      }

      public static Dynamic ofInvocation(MethodDescription.InDefinedShape var0, Object... var1) {
         return ofInvocation(var0, Arrays.asList(var1));
      }

      public static Dynamic ofNullConstant() {
         return new Dynamic("_", TypeDescription.ForLoadedType.of(Object.class), new MethodHandle(JavaConstant.MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "nullConstant", TypeDescription.ForLoadedType.of(Object.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.emptyList());
      }

      public static JavaConstant ofPrimitiveType(Class<?> var0) {
         return ofPrimitiveType(TypeDescription.ForLoadedType.of(var0));
      }

      public static JavaConstant ofPrimitiveType(TypeDescription var0) {
         if (var0.isPrimitive()) {
            return new Dynamic(var0.getDescriptor(), TypeDescription.ForLoadedType.of(Class.class), new MethodHandle(JavaConstant.MethodHandle.HandleType.INVOKE_STATIC, JavaType.CONSTANT_BOOTSTRAPS.getTypeStub(), "primitiveClass", TypeDescription.ForLoadedType.of(Class.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class))), Collections.emptyList());
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not a primitive type: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public static JavaConstant ofVarHandle(Field var0) {
         return ofVarHandle((FieldDescription.InDefinedShape)(new FieldDescription.ForLoadedField(var0)));
      }

      public static JavaConstant ofVarHandle(FieldDescription.InDefinedShape var0) {
         String var3 = var0.getInternalName();
         TypeDescription var2 = JavaType.VAR_HANDLE.getTypeStub();
         MethodHandle.HandleType var5 = JavaConstant.MethodHandle.HandleType.INVOKE_STATIC;
         TypeDescription var4 = JavaType.CONSTANT_BOOTSTRAPS.getTypeStub();
         String var1;
         if (var0.isStatic()) {
            var1 = "staticFieldVarHandle";
         } else {
            var1 = "fieldVarHandle";
         }

         return new Dynamic(var3, var2, new MethodHandle(var5, var4, var1, JavaType.VAR_HANDLE.getTypeStub(), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub(), TypeDescription.ForLoadedType.of(String.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class), TypeDescription.ForLoadedType.of(Class.class))), Arrays.asList(JavaConstant.Simple.of(var0.getDeclaringType()), JavaConstant.Simple.of(var0.getType().asErasure())));
      }

      public <T> T accept(Visitor<T> var1) {
         return var1.onDynamic(this);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Dynamic var2 = (Dynamic)var1;
            if (!this.name.equals(var2.name)) {
               return false;
            } else if (!this.typeDescription.equals(var2.typeDescription)) {
               return false;
            } else {
               return !this.bootstrap.equals(var2.bootstrap) ? false : this.arguments.equals(var2.arguments);
            }
         } else {
            return false;
         }
      }

      public List<JavaConstant> getArguments() {
         return this.arguments;
      }

      public MethodHandle getBootstrap() {
         return this.bootstrap;
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription getTypeDescription() {
         return this.typeDescription;
      }

      public int hashCode() {
         return ((this.name.hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.bootstrap.hashCode()) * 31 + this.arguments.hashCode();
      }

      public Object toDescription() {
         Object[] var2 = JavaConstant.Simple.CONSTANT_DESC.toArray(this.arguments.size());

         for(int var1 = 0; var1 < var2.length; ++var1) {
            var2[var1] = ((JavaConstant)this.arguments.get(var1)).toDescription();
         }

         return JavaConstant.Simple.DYNAMIC_CONSTANT_DESC.ofCanonical(JavaConstant.Simple.METHOD_HANDLE_DESC.of(JavaConstant.Simple.DIRECT_METHOD_HANDLE_DESC_KIND.valueOf(this.bootstrap.getHandleType().getIdentifier(), this.bootstrap.getOwnerType().isInterface()), JavaConstant.Simple.CLASS_DESC.ofDescriptor(this.bootstrap.getOwnerType().getDescriptor()), this.bootstrap.getName(), this.bootstrap.getDescriptor()), this.getName(), JavaConstant.Simple.CLASS_DESC.ofDescriptor(this.typeDescription.getDescriptor()), var2);
      }

      public StackManipulation toStackManipulation() {
         return new JavaConstantValue(this);
      }

      public String toString() {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.bootstrap.getOwnerType().getSimpleName());
         var3.append("::");
         var3.append(this.bootstrap.getName());
         var3.append('(');
         String var2;
         if (this.name.equals("_")) {
            var2 = "";
         } else {
            var2 = this.name;
         }

         var3.append(var2);
         var3.append('/');
         boolean var1 = true;

         JavaConstant var4;
         for(Iterator var5 = this.arguments.iterator(); var5.hasNext(); var3.append(var4.toString())) {
            var4 = (JavaConstant)var5.next();
            if (var1) {
               var1 = false;
            } else {
               var3.append(',');
            }
         }

         var3.append(')');
         var3.append(this.typeDescription.getSimpleName());
         return var3.toString();
      }

      public JavaConstant withType(Class<?> var1) {
         return this.withType(TypeDescription.ForLoadedType.of(var1));
      }

      public JavaConstant withType(TypeDescription var1) {
         if (var1.represents(Void.TYPE)) {
            throw new IllegalArgumentException("Constant value cannot represent void");
         } else {
            if (this.getBootstrap().getName().equals("<init>")) {
               if (this.getTypeDescription().isAssignableTo(var1)) {
                  return new Dynamic(this.getName(), var1, this.getBootstrap(), this.getArguments());
               }
            } else if (var1.asBoxed().isInHierarchyWith(this.getTypeDescription().asBoxed())) {
               return new Dynamic(this.getName(), var1, this.getBootstrap(), this.getArguments());
            }

            StringBuilder var2 = new StringBuilder();
            var2.append(var1);
            var2.append(" is not compatible with bootstrapped type ");
            var2.append(this.getTypeDescription());
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }

   public static class MethodHandle implements JavaConstant {
      private static final boolean ACCESS_CONTROLLER;
      protected static final MethodHandles METHOD_HANDLES;
      protected static final MethodHandles.Lookup METHOD_HANDLES_LOOKUP;
      protected static final MethodHandleInfo METHOD_HANDLE_INFO;
      protected static final MethodType METHOD_TYPE;
      private final HandleType handleType;
      private final String name;
      private final TypeDescription ownerType;
      private final List<? extends TypeDescription> parameterTypes;
      private final TypeDescription returnType;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         METHOD_HANDLE_INFO = (MethodHandleInfo)doPrivileged(JavaDispatcher.of(MethodHandleInfo.class));
         METHOD_TYPE = (MethodType)doPrivileged(JavaDispatcher.of(MethodType.class));
         METHOD_HANDLES = (MethodHandles)doPrivileged(JavaDispatcher.of(MethodHandles.class));
         METHOD_HANDLES_LOOKUP = (MethodHandles.Lookup)doPrivileged(JavaDispatcher.of(MethodHandles.Lookup.class));
      }

      protected MethodHandle(HandleType var1, TypeDescription var2, String var3, TypeDescription var4, List<? extends TypeDescription> var5) {
         this.handleType = var1;
         this.ownerType = var2;
         this.name = var3;
         this.returnType = var4;
         this.parameterTypes = var5;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static Class<?> lookupType(Object var0) {
         return METHOD_HANDLES_LOOKUP.lookupClass(var0);
      }

      public static MethodHandle of(Constructor<?> var0) {
         return of((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var0)));
      }

      public static MethodHandle of(Method var0) {
         return of((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)));
      }

      public static MethodHandle of(MethodDescription.InDefinedShape var0) {
         return new MethodHandle(JavaConstant.MethodHandle.HandleType.of(var0), var0.getDeclaringType().asErasure(), var0.getInternalName(), var0.getReturnType().asErasure(), var0.getParameters().asTypeList().asErasures());
      }

      public static MethodHandle ofGetter(Field var0) {
         return ofGetter((FieldDescription.InDefinedShape)(new FieldDescription.ForLoadedField(var0)));
      }

      public static MethodHandle ofGetter(FieldDescription.InDefinedShape var0) {
         return new MethodHandle(JavaConstant.MethodHandle.HandleType.ofGetter(var0), var0.getDeclaringType().asErasure(), var0.getInternalName(), var0.getType().asErasure(), Collections.emptyList());
      }

      public static MethodHandle ofLoaded(Object var0) {
         return ofLoaded(var0, METHOD_HANDLES.publicLookup());
      }

      public static MethodHandle ofLoaded(Object var0, Object var1) {
         if (JavaType.METHOD_HANDLE.isInstance(var0)) {
            if (JavaType.METHOD_HANDLES_LOOKUP.isInstance(var1)) {
               if (ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V8).isAtMost(ClassFileVersion.JAVA_V7)) {
                  var0 = METHOD_HANDLE_INFO.revealDirect(var0);
               } else {
                  var0 = METHOD_HANDLES_LOOKUP.revealDirect(var1, var0);
               }

               MethodHandleInfo var4 = METHOD_HANDLE_INFO;
               Object var3 = var4.getMethodType(var0);
               HandleType var2 = JavaConstant.MethodHandle.HandleType.of(var4.getReferenceKind(var0));
               TypeDescription var7 = TypeDescription.ForLoadedType.of(var4.getDeclaringClass(var0));
               String var8 = var4.getName(var0);
               MethodType var9 = METHOD_TYPE;
               return new MethodHandle(var2, var7, var8, TypeDescription.ForLoadedType.of(var9.returnType(var3)), new TypeList.ForLoadedTypes(var9.parameterArray(var3)));
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Expected method handle lookup object: ");
               var5.append(var1);
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("Expected method handle object: ");
            var6.append(var0);
            throw new IllegalArgumentException(var6.toString());
         }
      }

      public static MethodHandle ofSetter(Field var0) {
         return ofSetter((FieldDescription.InDefinedShape)(new FieldDescription.ForLoadedField(var0)));
      }

      public static MethodHandle ofSetter(FieldDescription.InDefinedShape var0) {
         return new MethodHandle(JavaConstant.MethodHandle.HandleType.ofSetter(var0), var0.getDeclaringType().asErasure(), var0.getInternalName(), TypeDescription.ForLoadedType.of(Void.TYPE), Collections.singletonList(var0.getType().asErasure()));
      }

      public static MethodHandle ofSpecial(Method var0, Class<?> var1) {
         return ofSpecial((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)), (TypeDescription)TypeDescription.ForLoadedType.of(var1));
      }

      public static MethodHandle ofSpecial(MethodDescription.InDefinedShape var0, TypeDescription var1) {
         if (var0.isSpecializableFor(var1)) {
            return new MethodHandle(JavaConstant.MethodHandle.HandleType.ofSpecial(var0), var1, var0.getInternalName(), var0.getReturnType().asErasure(), var0.getParameters().asTypeList().asErasures());
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Cannot specialize ");
            var2.append(var0);
            var2.append(" for ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public <T> T accept(Visitor<T> var1) {
         return var1.onMethodHandle(this);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MethodHandle)) {
            return false;
         } else {
            MethodHandle var3 = (MethodHandle)var1;
            if (this.handleType != var3.handleType || !this.name.equals(var3.name) || !this.ownerType.equals(var3.ownerType) || !this.parameterTypes.equals(var3.parameterTypes) || !this.returnType.equals(var3.returnType)) {
               var2 = false;
            }

            return var2;
         }
      }

      public String getDescriptor() {
         int var1 = null.$SwitchMap$net$bytebuddy$utility$JavaConstant$MethodHandle$HandleType[this.handleType.ordinal()];
         if (var1 != 1 && var1 != 2) {
            if (var1 != 3 && var1 != 4) {
               StringBuilder var3 = new StringBuilder();
               var3.append('(');
               Iterator var2 = this.parameterTypes.iterator();

               while(var2.hasNext()) {
                  var3.append(((TypeDescription)var2.next()).getDescriptor());
               }

               var3.append(')');
               var3.append(this.returnType.getDescriptor());
               return var3.toString();
            } else {
               return ((TypeDescription)this.parameterTypes.get(0)).getDescriptor();
            }
         } else {
            return this.returnType.getDescriptor();
         }
      }

      public HandleType getHandleType() {
         return this.handleType;
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription getOwnerType() {
         return this.ownerType;
      }

      public TypeList getParameterTypes() {
         return new TypeList.Explicit(this.parameterTypes);
      }

      public TypeDescription getReturnType() {
         return this.returnType;
      }

      public TypeDescription getTypeDescription() {
         return JavaType.METHOD_HANDLE.getTypeStub();
      }

      public int hashCode() {
         return (((this.handleType.hashCode() * 31 + this.ownerType.hashCode()) * 31 + this.name.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.parameterTypes.hashCode();
      }

      public Object toDescription() {
         return JavaConstant.Simple.METHOD_HANDLE_DESC.of(JavaConstant.Simple.DIRECT_METHOD_HANDLE_DESC_KIND.valueOf(this.handleType.getIdentifier(), this.ownerType.isInterface()), JavaConstant.Simple.CLASS_DESC.ofDescriptor(this.ownerType.getDescriptor()), this.name, this.getDescriptor());
      }

      public StackManipulation toStackManipulation() {
         return new JavaConstantValue(this);
      }

      public String toString() {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.handleType.name());
         String var2;
         if (this.ownerType.isInterface() && !this.handleType.isField() && this.handleType != JavaConstant.MethodHandle.HandleType.INVOKE_INTERFACE) {
            var2 = "@interface";
         } else {
            var2 = "";
         }

         var3.append(var2);
         var3.append('/');
         var3.append(this.ownerType.getSimpleName());
         var3.append("::");
         var3.append(this.name);
         var3.append('(');
         boolean var1 = true;

         TypeDescription var4;
         for(Iterator var5 = this.parameterTypes.iterator(); var5.hasNext(); var3.append(var4.getSimpleName())) {
            var4 = (TypeDescription)var5.next();
            if (var1) {
               var1 = false;
            } else {
               var3.append(',');
            }
         }

         var3.append(')');
         var3.append(this.returnType.getSimpleName());
         return var3.toString();
      }

      public static enum HandleType {
         private static final HandleType[] $VALUES;
         GET_FIELD,
         GET_STATIC_FIELD,
         INVOKE_INTERFACE,
         INVOKE_SPECIAL,
         INVOKE_SPECIAL_CONSTRUCTOR,
         INVOKE_STATIC,
         INVOKE_VIRTUAL,
         PUT_FIELD,
         PUT_STATIC_FIELD;

         private final boolean field;
         private final int identifier;

         static {
            HandleType var6 = new HandleType("INVOKE_VIRTUAL", 0, 5, false);
            INVOKE_VIRTUAL = var6;
            HandleType var5 = new HandleType("INVOKE_STATIC", 1, 6, false);
            INVOKE_STATIC = var5;
            HandleType var1 = new HandleType("INVOKE_SPECIAL", 2, 7, false);
            INVOKE_SPECIAL = var1;
            HandleType var0 = new HandleType("INVOKE_INTERFACE", 3, 9, false);
            INVOKE_INTERFACE = var0;
            HandleType var4 = new HandleType("INVOKE_SPECIAL_CONSTRUCTOR", 4, 8, false);
            INVOKE_SPECIAL_CONSTRUCTOR = var4;
            HandleType var8 = new HandleType("PUT_FIELD", 5, 3, true);
            PUT_FIELD = var8;
            HandleType var3 = new HandleType("GET_FIELD", 6, 1, true);
            GET_FIELD = var3;
            HandleType var7 = new HandleType("PUT_STATIC_FIELD", 7, 4, true);
            PUT_STATIC_FIELD = var7;
            HandleType var2 = new HandleType("GET_STATIC_FIELD", 8, 2, true);
            GET_STATIC_FIELD = var2;
            $VALUES = new HandleType[]{var6, var5, var1, var0, var4, var8, var3, var7, var2};
         }

         private HandleType(int var3, boolean var4) {
            this.identifier = var3;
            this.field = var4;
         }

         protected static HandleType of(int var0) {
            HandleType[] var3 = values();
            int var2 = var3.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               HandleType var4 = var3[var1];
               if (var4.getIdentifier() == var0) {
                  return var4;
               }
            }

            StringBuilder var5 = new StringBuilder();
            var5.append("Unknown handle type: ");
            var5.append(var0);
            throw new IllegalArgumentException(var5.toString());
         }

         protected static HandleType of(MethodDescription.InDefinedShape var0) {
            if (!var0.isTypeInitializer()) {
               if (var0.isStatic()) {
                  return INVOKE_STATIC;
               } else if (var0.isConstructor()) {
                  return INVOKE_SPECIAL_CONSTRUCTOR;
               } else if (var0.isPrivate()) {
                  return INVOKE_SPECIAL;
               } else {
                  return var0.getDeclaringType().isInterface() ? INVOKE_INTERFACE : INVOKE_VIRTUAL;
               }
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Cannot create handle of type initializer ");
               var1.append(var0);
               throw new IllegalArgumentException(var1.toString());
            }
         }

         protected static HandleType ofGetter(FieldDescription.InDefinedShape var0) {
            HandleType var1;
            if (var0.isStatic()) {
               var1 = GET_STATIC_FIELD;
            } else {
               var1 = GET_FIELD;
            }

            return var1;
         }

         protected static HandleType ofSetter(FieldDescription.InDefinedShape var0) {
            HandleType var1;
            if (var0.isStatic()) {
               var1 = PUT_STATIC_FIELD;
            } else {
               var1 = PUT_FIELD;
            }

            return var1;
         }

         protected static HandleType ofSpecial(MethodDescription.InDefinedShape var0) {
            if (!var0.isStatic() && !var0.isAbstract()) {
               HandleType var2;
               if (var0.isConstructor()) {
                  var2 = INVOKE_SPECIAL_CONSTRUCTOR;
               } else {
                  var2 = INVOKE_SPECIAL;
               }

               return var2;
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Cannot invoke ");
               var1.append(var0);
               var1.append(" via invokespecial");
               throw new IllegalArgumentException(var1.toString());
            }
         }

         public int getIdentifier() {
            return this.identifier;
         }

         public boolean isField() {
            return this.field;
         }
      }

      @JavaDispatcher.Proxied("java.lang.invoke.MethodHandleInfo")
      protected interface MethodHandleInfo {
         @JavaDispatcher.Proxied("getDeclaringClass")
         Class<?> getDeclaringClass(Object var1);

         @JavaDispatcher.Proxied("getMethodType")
         Object getMethodType(Object var1);

         @JavaDispatcher.Proxied("getName")
         String getName(Object var1);

         @JavaDispatcher.Proxied("getReferenceKind")
         int getReferenceKind(Object var1);

         @JavaDispatcher.IsConstructor
         @JavaDispatcher.Proxied("revealDirect")
         Object revealDirect(@JavaDispatcher.Proxied("java.lang.invoke.MethodHandle") Object var1);
      }

      @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles")
      protected interface MethodHandles {
         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("publicLookup")
         Object publicLookup();

         @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles$Lookup")
         public interface Lookup {
            @JavaDispatcher.Proxied("lookupClass")
            Class<?> lookupClass(Object var1);

            @JavaDispatcher.Proxied("revealDirect")
            Object revealDirect(Object var1, @JavaDispatcher.Proxied("java.lang.invoke.MethodHandle") Object var2);
         }
      }

      @JavaDispatcher.Proxied("java.lang.invoke.MethodType")
      protected interface MethodType {
         @JavaDispatcher.Proxied("parameterArray")
         Class<?>[] parameterArray(Object var1);

         @JavaDispatcher.Proxied("returnType")
         Class<?> returnType(Object var1);
      }
   }

   public static class MethodType implements JavaConstant {
      private static final boolean ACCESS_CONTROLLER;
      private static final Dispatcher DISPATCHER;
      private final List<? extends TypeDescription> parameterTypes;
      private final TypeDescription returnType;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
      }

      protected MethodType(TypeDescription var1, List<? extends TypeDescription> var2) {
         this.returnType = var1;
         this.parameterTypes = var2;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static MethodType of(Class<?> var0, Class<?>... var1) {
         return of((TypeDescription)TypeDescription.ForLoadedType.of(var0), (List)(new TypeList.ForLoadedTypes(var1)));
      }

      public static MethodType of(Constructor<?> var0) {
         return of((MethodDescription)(new MethodDescription.ForLoadedConstructor(var0)));
      }

      public static MethodType of(Method var0) {
         return of((MethodDescription)(new MethodDescription.ForLoadedMethod(var0)));
      }

      public static MethodType of(MethodDescription var0) {
         Object var1;
         if (var0.isConstructor()) {
            var1 = var0.getDeclaringType();
         } else {
            var1 = var0.getReturnType();
         }

         TypeDescription var3 = ((TypeDefinition)var1).asErasure();
         Object var2;
         if (!var0.isStatic() && !var0.isConstructor()) {
            var2 = CompoundList.of((Object)var0.getDeclaringType().asErasure(), (List)var0.getParameters().asTypeList().asErasures());
         } else {
            var2 = var0.getParameters().asTypeList().asErasures();
         }

         return new MethodType(var3, (List)var2);
      }

      public static MethodType of(TypeDescription var0, List<? extends TypeDescription> var1) {
         return new MethodType(var0, var1);
      }

      public static MethodType of(TypeDescription var0, TypeDescription... var1) {
         return new MethodType(var0, Arrays.asList(var1));
      }

      public static MethodType ofConstant(Class<?> var0) {
         return ofConstant(TypeDescription.ForLoadedType.of(var0));
      }

      public static MethodType ofConstant(Object var0) {
         return ofConstant(var0.getClass());
      }

      public static MethodType ofConstant(TypeDescription var0) {
         return new MethodType(var0, Collections.emptyList());
      }

      public static MethodType ofGetter(Field var0) {
         return ofGetter((FieldDescription)(new FieldDescription.ForLoadedField(var0)));
      }

      public static MethodType ofGetter(FieldDescription var0) {
         TypeDescription var1 = var0.getType().asErasure();
         List var2;
         if (var0.isStatic()) {
            var2 = Collections.emptyList();
         } else {
            var2 = Collections.singletonList(var0.getDeclaringType().asErasure());
         }

         return new MethodType(var1, var2);
      }

      public static MethodType ofLoaded(Object var0) {
         if (JavaType.METHOD_TYPE.isInstance(var0)) {
            Dispatcher var2 = DISPATCHER;
            return of(var2.returnType(var0), var2.parameterArray(var0));
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Expected method type object: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public static MethodType ofSetter(Field var0) {
         return ofSetter((FieldDescription)(new FieldDescription.ForLoadedField(var0)));
      }

      public static MethodType ofSetter(FieldDescription var0) {
         TypeDescription var1 = TypeDescription.ForLoadedType.of(Void.TYPE);
         List var2;
         if (var0.isStatic()) {
            var2 = Collections.singletonList(var0.getType().asErasure());
         } else {
            var2 = Arrays.asList(var0.getDeclaringType().asErasure(), var0.getType().asErasure());
         }

         return new MethodType(var1, var2);
      }

      public static MethodType ofSignature(Constructor<?> var0) {
         return ofSignature((MethodDescription)(new MethodDescription.ForLoadedConstructor(var0)));
      }

      public static MethodType ofSignature(Method var0) {
         return ofSignature((MethodDescription)(new MethodDescription.ForLoadedMethod(var0)));
      }

      public static MethodType ofSignature(MethodDescription var0) {
         return new MethodType(var0.getReturnType().asErasure(), var0.getParameters().asTypeList().asErasures());
      }

      public <T> T accept(Visitor<T> var1) {
         return var1.onMethodType(this);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MethodType)) {
            return false;
         } else {
            MethodType var3 = (MethodType)var1;
            if (!this.parameterTypes.equals(var3.parameterTypes) || !this.returnType.equals(var3.returnType)) {
               var2 = false;
            }

            return var2;
         }
      }

      public String getDescriptor() {
         StringBuilder var1 = new StringBuilder("(");
         Iterator var2 = this.parameterTypes.iterator();

         while(var2.hasNext()) {
            var1.append(((TypeDescription)var2.next()).getDescriptor());
         }

         var1.append(')');
         var1.append(this.returnType.getDescriptor());
         return var1.toString();
      }

      public TypeList getParameterTypes() {
         return new TypeList.Explicit(this.parameterTypes);
      }

      public TypeDescription getReturnType() {
         return this.returnType;
      }

      public TypeDescription getTypeDescription() {
         return JavaType.METHOD_TYPE.getTypeStub();
      }

      public int hashCode() {
         return this.returnType.hashCode() * 31 + this.parameterTypes.hashCode();
      }

      public Object toDescription() {
         Object[] var2 = JavaConstant.Simple.CLASS_DESC.toArray(this.parameterTypes.size());

         for(int var1 = 0; var1 < this.parameterTypes.size(); ++var1) {
            var2[var1] = JavaConstant.Simple.CLASS_DESC.ofDescriptor(((TypeDescription)this.parameterTypes.get(var1)).getDescriptor());
         }

         return JavaConstant.Simple.METHOD_TYPE_DESC.of(JavaConstant.Simple.CLASS_DESC.ofDescriptor(this.returnType.getDescriptor()), var2);
      }

      public StackManipulation toStackManipulation() {
         return new JavaConstantValue(this);
      }

      public String toString() {
         StringBuilder var4 = new StringBuilder();
         var4.append('(');
         Iterator var3 = this.parameterTypes.iterator();

         TypeDescription var2;
         for(boolean var1 = true; var3.hasNext(); var4.append(var2.getSimpleName())) {
            var2 = (TypeDescription)var3.next();
            if (var1) {
               var1 = false;
            } else {
               var4.append(',');
            }
         }

         var4.append(')');
         var4.append(this.returnType.getSimpleName());
         return var4.toString();
      }

      @JavaDispatcher.Proxied("java.lang.invoke.MethodType")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("parameterArray")
         Class<?>[] parameterArray(Object var1);

         @JavaDispatcher.Proxied("returnType")
         Class<?> returnType(Object var1);
      }
   }

   public abstract static class Simple<T> implements JavaConstant {
      private static final boolean ACCESS_CONTROLLER;
      protected static final Dispatcher.OfClassDesc CLASS_DESC;
      protected static final Dispatcher CONSTANT_DESC;
      protected static final Dispatcher.OfDirectMethodHandleDesc DIRECT_METHOD_HANDLE_DESC;
      protected static final Dispatcher.OfDirectMethodHandleDesc.ForKind DIRECT_METHOD_HANDLE_DESC_KIND;
      protected static final Dispatcher.OfDynamicConstantDesc DYNAMIC_CONSTANT_DESC;
      protected static final Dispatcher.OfMethodHandleDesc METHOD_HANDLE_DESC;
      protected static final Dispatcher.OfMethodTypeDesc METHOD_TYPE_DESC;
      private final TypeDescription typeDescription;
      protected final T value;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         CONSTANT_DESC = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
         CLASS_DESC = (Dispatcher.OfClassDesc)doPrivileged(JavaDispatcher.of(Dispatcher.OfClassDesc.class));
         METHOD_TYPE_DESC = (Dispatcher.OfMethodTypeDesc)doPrivileged(JavaDispatcher.of(Dispatcher.OfMethodTypeDesc.class));
         METHOD_HANDLE_DESC = (Dispatcher.OfMethodHandleDesc)doPrivileged(JavaDispatcher.of(Dispatcher.OfMethodHandleDesc.class));
         DIRECT_METHOD_HANDLE_DESC = (Dispatcher.OfDirectMethodHandleDesc)doPrivileged(JavaDispatcher.of(Dispatcher.OfDirectMethodHandleDesc.class));
         DIRECT_METHOD_HANDLE_DESC_KIND = (Dispatcher.OfDirectMethodHandleDesc.ForKind)doPrivileged(JavaDispatcher.of(Dispatcher.OfDirectMethodHandleDesc.ForKind.class));
         DYNAMIC_CONSTANT_DESC = (Dispatcher.OfDynamicConstantDesc)doPrivileged(JavaDispatcher.of(Dispatcher.OfDynamicConstantDesc.class));
      }

      protected Simple(T var1, TypeDescription var2) {
         this.value = var1;
         this.typeDescription = var2;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static JavaConstant of(TypeDescription var0) {
         if (!var0.isPrimitive()) {
            return new OfTypeDescription(var0);
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("A primitive type cannot be represented as a type constant: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public static JavaConstant ofDescription(Object var0, @MaybeNull ClassLoader var1) {
         return ofDescription(var0, ClassFileLocator.ForClassLoader.of(var1));
      }

      public static JavaConstant ofDescription(Object var0, ClassFileLocator var1) {
         return ofDescription(var0, TypePool.Default.WithLazyResolution.of(var1));
      }

      public static JavaConstant ofDescription(Object var0, TypePool var1) {
         if (var0 instanceof Integer) {
            return new OfTrivialValue.ForInteger((Integer)var0);
         } else if (var0 instanceof Long) {
            return new OfTrivialValue.ForLong((Long)var0);
         } else if (var0 instanceof Float) {
            return new OfTrivialValue.ForFloat((Float)var0);
         } else if (var0 instanceof Double) {
            return new OfTrivialValue.ForDouble((Double)var0);
         } else if (var0 instanceof String) {
            return new OfTrivialValue.ForString((String)var0);
         } else {
            Dispatcher.OfClassDesc var6 = CLASS_DESC;
            String var15;
            Type var18;
            if (var6.isInstance(var0)) {
               var18 = Type.getType(var6.descriptorString(var0));
               if (var18.getSort() == 9) {
                  var15 = var18.getInternalName().replace('/', '.');
               } else {
                  var15 = var18.getClassName();
               }

               return JavaConstant.Simple.OfTypeDescription.of(var1.describe(var15).resolve());
            } else {
               Dispatcher.OfMethodTypeDesc var7 = METHOD_TYPE_DESC;
               boolean var5 = var7.isInstance(var0);
               int var2 = 0;
               int var3 = 0;
               int var4 = 0;
               Type var20;
               String var21;
               ArrayList var23;
               Object[] var25;
               Object var31;
               if (var5) {
                  var25 = var7.parameterArray(var0);
                  var23 = new ArrayList(var25.length);
                  var3 = var25.length;

                  for(var2 = var4; var2 < var3; ++var2) {
                     var31 = var25[var2];
                     var20 = Type.getType(CLASS_DESC.descriptorString(var31));
                     if (var20.getSort() == 9) {
                        var21 = var20.getInternalName().replace('/', '.');
                     } else {
                        var21 = var20.getClassName();
                     }

                     var23.add(var1.describe(var21).resolve());
                  }

                  var18 = Type.getType(CLASS_DESC.descriptorString(METHOD_TYPE_DESC.returnType(var0)));
                  if (var18.getSort() == 9) {
                     var15 = var18.getInternalName().replace('/', '.');
                  } else {
                     var15 = var18.getClassName();
                  }

                  return JavaConstant.MethodType.of((TypeDescription)var1.describe(var15).resolve(), (List)var23);
               } else {
                  Dispatcher.OfDirectMethodHandleDesc var19 = DIRECT_METHOD_HANDLE_DESC;
                  if (var19.isInstance(var0)) {
                     var25 = var7.parameterArray(METHOD_HANDLE_DESC.invocationType(var0));
                     var23 = new ArrayList(var25.length);

                     for(var3 = var25.length; var2 < var3; ++var2) {
                        var31 = var25[var2];
                        var20 = Type.getType(CLASS_DESC.descriptorString(var31));
                        if (var20.getSort() == 9) {
                           var21 = var20.getInternalName().replace('/', '.');
                        } else {
                           var21 = var20.getClassName();
                        }

                        var23.add(var1.describe(var21).resolve());
                     }

                     Dispatcher.OfClassDesc var26 = CLASS_DESC;
                     Type var32 = Type.getType(var26.descriptorString(METHOD_TYPE_DESC.returnType(METHOD_HANDLE_DESC.invocationType(var0))));
                     Dispatcher.OfDirectMethodHandleDesc var34 = DIRECT_METHOD_HANDLE_DESC;
                     MethodHandle.HandleType var35 = JavaConstant.MethodHandle.HandleType.of(var34.refKind(var0));
                     TypeDescription var27 = var1.describe(Type.getType(var26.descriptorString(var34.owner(var0))).getClassName()).resolve();
                     String var29 = var34.methodName(var0);
                     TypeDescription var17;
                     if (var34.refKind(var0) == 8) {
                        var17 = TypeDescription.ForLoadedType.of(Void.TYPE);
                     } else {
                        if (var32.getSort() == 9) {
                           var15 = var32.getInternalName().replace('/', '.');
                        } else {
                           var15 = var32.getClassName();
                        }

                        var17 = var1.describe(var15).resolve();
                     }

                     return new MethodHandle(var35, var27, var29, var17, var23);
                  } else {
                     Dispatcher.OfDynamicConstantDesc var22 = DYNAMIC_CONSTANT_DESC;
                     if (!var22.isInstance(var0)) {
                        StringBuilder var16 = new StringBuilder();
                        var16.append("Not a resolvable constant description or not expressible as a constant pool value: ");
                        var16.append(var0);
                        throw new IllegalArgumentException(var16.toString());
                     } else {
                        Type var8 = Type.getMethodType(var19.lookupDescriptor(var22.bootstrapMethod(var0)));
                        var23 = new ArrayList(var8.getArgumentTypes().length);
                        Type[] var9 = var8.getArgumentTypes();
                        var4 = var9.length;

                        for(var2 = 0; var2 < var4; ++var2) {
                           var20 = var9[var2];
                           if (var20.getSort() == 9) {
                              var21 = var20.getInternalName().replace('/', '.');
                           } else {
                              var21 = var20.getClassName();
                           }

                           var23.add(var1.describe(var21).resolve());
                        }

                        Object[] var24 = DYNAMIC_CONSTANT_DESC.bootstrapArgs(var0);
                        ArrayList var28 = new ArrayList(var24.length);
                        var4 = var24.length;

                        for(var2 = var3; var2 < var4; ++var2) {
                           var28.add(ofDescription(var24[var2], var1));
                        }

                        Dispatcher.OfClassDesc var13 = CLASS_DESC;
                        Dispatcher.OfDynamicConstantDesc var11 = DYNAMIC_CONSTANT_DESC;
                        var20 = Type.getType(var13.descriptorString(var11.constantType(var0)));
                        String var10 = var11.constantName(var0);
                        if (var20.getSort() == 9) {
                           var21 = var20.getInternalName().replace('/', '.');
                        } else {
                           var21 = var20.getClassName();
                        }

                        TypeDescription var30 = var1.describe(var21).resolve();
                        Dispatcher.OfDirectMethodHandleDesc var14 = DIRECT_METHOD_HANDLE_DESC;
                        MethodHandle.HandleType var12 = JavaConstant.MethodHandle.HandleType.of(var14.refKind(var11.bootstrapMethod(var0)));
                        TypeDescription var36 = var1.describe(Type.getType(var13.descriptorString(var14.owner(var11.bootstrapMethod(var0)))).getClassName()).resolve();
                        String var33 = var14.methodName(var11.bootstrapMethod(var0));
                        if (var8.getReturnType().getSort() == 9) {
                           var15 = var8.getReturnType().getInternalName().replace('/', '.');
                        } else {
                           var15 = var8.getReturnType().getClassName();
                        }

                        return new Dynamic(var10, var30, new MethodHandle(var12, var36, var33, var1.describe(var15).resolve(), var23), var28);
                     }
                  }
               }
            }
         }
      }

      public static JavaConstant ofLoaded(Object var0) {
         JavaConstant var1 = ofLoadedOrNull(var0);
         if (var1 != null) {
            return var1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Not a constant: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      @MaybeNull
      protected static JavaConstant ofLoadedOrNull(Object var0) {
         if (var0 instanceof Integer) {
            return new OfTrivialValue.ForInteger((Integer)var0);
         } else if (var0 instanceof Long) {
            return new OfTrivialValue.ForLong((Long)var0);
         } else if (var0 instanceof Float) {
            return new OfTrivialValue.ForFloat((Float)var0);
         } else if (var0 instanceof Double) {
            return new OfTrivialValue.ForDouble((Double)var0);
         } else if (var0 instanceof String) {
            return new OfTrivialValue.ForString((String)var0);
         } else if (var0 instanceof Class) {
            return of(TypeDescription.ForLoadedType.of((Class)var0));
         } else if (JavaType.METHOD_HANDLE.isInstance(var0)) {
            return JavaConstant.MethodHandle.ofLoaded(var0);
         } else {
            return JavaType.METHOD_TYPE.isInstance(var0) ? JavaConstant.MethodType.ofLoaded(var0) : null;
         }
      }

      public static List<JavaConstant> wrap(List<?> var0) {
         ArrayList var1 = new ArrayList(var0.size());
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            var1.add(wrap(var2.next()));
         }

         return var1;
      }

      public static JavaConstant wrap(Object var0) {
         if (var0 instanceof JavaConstant) {
            return (JavaConstant)var0;
         } else {
            return var0 instanceof TypeDescription ? of((TypeDescription)var0) : ofLoaded(var0);
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else {
            return var1 != null && this.getClass() == var1.getClass() ? this.value.equals(((Simple)var1).value) : false;
         }
      }

      public TypeDescription getTypeDescription() {
         return this.typeDescription;
      }

      public T getValue() {
         return this.value;
      }

      public int hashCode() {
         return this.value.hashCode();
      }

      public String toString() {
         return this.value.toString();
      }

      @JavaDispatcher.Proxied("java.lang.constant.ConstantDesc")
      protected interface Dispatcher {
         @JavaDispatcher.Instance
         @JavaDispatcher.Proxied("isInstance")
         boolean isInstance(Object var1);

         @JavaDispatcher.Container
         @JavaDispatcher.Proxied("toArray")
         Object[] toArray(int var1);

         @JavaDispatcher.Proxied("java.lang.constant.ClassDesc")
         public interface OfClassDesc extends Dispatcher {
            @JavaDispatcher.Proxied("descriptorString")
            String descriptorString(Object var1);

            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("ofDescriptor")
            Object ofDescriptor(String var1);
         }

         @JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc")
         public interface OfDirectMethodHandleDesc extends Dispatcher {
            @JavaDispatcher.Proxied("lookupDescriptor")
            String lookupDescriptor(Object var1);

            @JavaDispatcher.Proxied("methodName")
            String methodName(Object var1);

            @JavaDispatcher.Proxied("owner")
            Object owner(Object var1);

            @JavaDispatcher.Proxied("refKind")
            int refKind(Object var1);

            @JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc$Kind")
            public interface ForKind {
               @JavaDispatcher.IsStatic
               @JavaDispatcher.Proxied("valueOf")
               Object valueOf(int var1, boolean var2);
            }
         }

         @JavaDispatcher.Proxied("java.lang.constant.DynamicConstantDesc")
         public interface OfDynamicConstantDesc extends Dispatcher {
            @JavaDispatcher.Proxied("bootstrapArgs")
            Object[] bootstrapArgs(Object var1);

            @JavaDispatcher.Proxied("bootstrapMethod")
            Object bootstrapMethod(Object var1);

            @JavaDispatcher.Proxied("constantName")
            String constantName(Object var1);

            @JavaDispatcher.Proxied("constantType")
            Object constantType(Object var1);

            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("ofCanonical")
            Object ofCanonical(@JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc") Object var1, String var2, @JavaDispatcher.Proxied("java.lang.constant.ClassDesc") Object var3, @JavaDispatcher.Proxied("java.lang.constant.ConstantDesc") Object[] var4);
         }

         @JavaDispatcher.Proxied("java.lang.constant.MethodHandleDesc")
         public interface OfMethodHandleDesc extends Dispatcher {
            @JavaDispatcher.Proxied("invocationType")
            Object invocationType(Object var1);

            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("of")
            Object of(@JavaDispatcher.Proxied("java.lang.constant.DirectMethodHandleDesc$Kind") Object var1, @JavaDispatcher.Proxied("java.lang.constant.ClassDesc") Object var2, String var3, String var4);
         }

         @JavaDispatcher.Proxied("java.lang.constant.MethodTypeDesc")
         public interface OfMethodTypeDesc extends Dispatcher {
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("of")
            Object of(@JavaDispatcher.Proxied("java.lang.constant.ClassDesc") Object var1, @JavaDispatcher.Proxied("java.lang.constant.ClassDesc") Object[] var2);

            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("ofDescriptor")
            Object ofDescriptor(String var1);

            @JavaDispatcher.Proxied("parameterArray")
            Object[] parameterArray(Object var1);

            @JavaDispatcher.Proxied("returnType")
            Object returnType(Object var1);
         }
      }

      protected abstract static class OfTrivialValue<S> extends Simple<S> {
         protected OfTrivialValue(S var1, TypeDescription var2) {
            super(var1, var2);
         }

         public <T> T accept(Visitor<T> var1) {
            return var1.onValue(this);
         }

         public Object toDescription() {
            return this.value;
         }

         protected static class ForDouble extends OfTrivialValue<Double> {
            public ForDouble(Double var1) {
               super(var1, TypeDescription.ForLoadedType.of(Double.TYPE));
            }

            public StackManipulation toStackManipulation() {
               return DoubleConstant.forValue((Double)this.value);
            }
         }

         protected static class ForFloat extends OfTrivialValue<Float> {
            public ForFloat(Float var1) {
               super(var1, TypeDescription.ForLoadedType.of(Float.TYPE));
            }

            public StackManipulation toStackManipulation() {
               return FloatConstant.forValue((Float)this.value);
            }
         }

         protected static class ForInteger extends OfTrivialValue<Integer> {
            public ForInteger(Integer var1) {
               super(var1, TypeDescription.ForLoadedType.of(Integer.TYPE));
            }

            public StackManipulation toStackManipulation() {
               return IntegerConstant.forValue((Integer)this.value);
            }
         }

         protected static class ForLong extends OfTrivialValue<Long> {
            public ForLong(Long var1) {
               super(var1, TypeDescription.ForLoadedType.of(Long.TYPE));
            }

            public StackManipulation toStackManipulation() {
               return LongConstant.forValue((Long)this.value);
            }
         }

         protected static class ForString extends OfTrivialValue<String> {
            public ForString(String var1) {
               super(var1, TypeDescription.ForLoadedType.of(String.class));
            }

            public StackManipulation toStackManipulation() {
               return new TextConstant((String)this.value);
            }
         }
      }

      protected static class OfTypeDescription extends Simple<TypeDescription> {
         protected OfTypeDescription(TypeDescription var1) {
            super(var1, TypeDescription.ForLoadedType.of(Class.class));
         }

         public <T> T accept(Visitor<T> var1) {
            return var1.onType(this);
         }

         public Object toDescription() {
            return CLASS_DESC.ofDescriptor(((TypeDescription)this.value).getDescriptor());
         }

         public StackManipulation toStackManipulation() {
            return ClassConstant.of((TypeDescription)this.value);
         }
      }
   }

   public interface Visitor<T> {
      T onDynamic(Dynamic var1);

      T onMethodHandle(MethodHandle var1);

      T onMethodType(MethodType var1);

      T onType(Simple<TypeDescription> var1);

      T onValue(Simple<?> var1);

      public static enum NoOp implements Visitor<JavaConstant> {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public JavaConstant onDynamic(Dynamic var1) {
            return var1;
         }

         public JavaConstant onMethodHandle(MethodHandle var1) {
            return var1;
         }

         public JavaConstant onMethodType(MethodType var1) {
            return var1;
         }

         public JavaConstant onType(Simple<TypeDescription> var1) {
            return var1;
         }

         public JavaConstant onValue(Simple<?> var1) {
            return var1;
         }
      }
   }
}
