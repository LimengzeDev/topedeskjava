package net.bytebuddy.utility.dispatcher;

import java.io.File;
import java.io.FileOutputStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.Map;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.jar.asm.ClassWriter;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.Invoker;
import net.bytebuddy.utility.MethodComparator;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

@HashCodeAndEqualsPlugin.Enhance
public class JavaDispatcher<T> implements PrivilegedAction<T> {
   private static final boolean ACCESS_CONTROLLER;
   private static final boolean GENERATE;
   public static final String GENERATE_PROPERTY = "net.bytebuddy.generate";
   private static final Invoker INVOKER;
   private static final DynamicClassLoader.Resolver RESOLVER;
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
   @MaybeNull
   private final ClassLoader classLoader;
   private final boolean generate;
   private final Class<T> proxy;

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

      GENERATE = Boolean.parseBoolean((String)doPrivileged(new GetSystemPropertyAction("net.bytebuddy.generate")));
      RESOLVER = (DynamicClassLoader.Resolver)doPrivileged(JavaDispatcher.DynamicClassLoader.Resolver.CreationAction.INSTANCE);
      INVOKER = (Invoker)doPrivileged(new InvokerCreationAction());
   }

   protected JavaDispatcher(Class<T> var1, @MaybeNull ClassLoader var2, boolean var3) {
      this.proxy = var1;
      this.classLoader = var2;
      this.generate = var3;
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static <T> PrivilegedAction<T> of(Class<T> var0) {
      return of(var0, (ClassLoader)null);
   }

   protected static <T> PrivilegedAction<T> of(Class<T> var0, @MaybeNull ClassLoader var1) {
      return of(var0, var1, GENERATE);
   }

   protected static <T> PrivilegedAction<T> of(Class<T> var0, @MaybeNull ClassLoader var1, boolean var2) {
      StringBuilder var3;
      if (var0.isInterface()) {
         if (var0.isAnnotationPresent(Proxied.class)) {
            if (!((Proxied)var0.getAnnotation(Proxied.class)).value().startsWith("java.security.")) {
               return new JavaDispatcher(var0, var1, var2);
            } else {
               var3 = new StringBuilder();
               var3.append("Classes related to Java security cannot be proxied: ");
               var3.append(var0.getName());
               throw new IllegalArgumentException(var3.toString());
            }
         } else {
            var3 = new StringBuilder();
            var3.append("Expected ");
            var3.append(var0.getName());
            var3.append(" to be annotated with ");
            var3.append(Proxied.class.getName());
            throw new IllegalArgumentException(var3.toString());
         }
      } else {
         var3 = new StringBuilder();
         var3.append("Expected an interface instead of ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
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
         boolean var2 = this.generate;
         JavaDispatcher var3 = (JavaDispatcher)var1;
         if (var2 != var3.generate) {
            return false;
         } else if (!this.proxy.equals(var3.proxy)) {
            return false;
         } else {
            ClassLoader var4 = this.classLoader;
            ClassLoader var5 = var3.classLoader;
            if (var5 != null) {
               if (var4 == null) {
                  return false;
               }

               if (!var4.equals(var5)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      }
   }

   public int hashCode() {
      int var2 = (this.getClass().hashCode() * 31 + this.proxy.hashCode()) * 31;
      ClassLoader var3 = this.classLoader;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.hashCode();
      }

      return var1 * 31 + this.generate;
   }

   public T run() {
      // $FF: Couldn't be decompiled
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.METHOD})
   public @interface Container {
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.TYPE, ElementType.METHOD})
   public @interface Defaults {
   }

   @HashCodeAndEqualsPlugin.Enhance
   private static class DirectInvoker implements Invoker {
      private DirectInvoker() {
      }

      // $FF: synthetic method
      DirectInvoker(Object var1) {
         this();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return this.getClass().hashCode();
      }

      public Object invoke(Method var1, @MaybeNull Object var2, @MaybeNull Object[] var3) throws IllegalAccessException, InvocationTargetException {
         return var1.invoke(var2, var3);
      }

      public Object newInstance(Constructor<?> var1, Object[] var2) throws InstantiationException, IllegalAccessException, InvocationTargetException {
         return var1.newInstance(var2);
      }
   }

   protected interface Dispatcher {
      int apply(MethodVisitor var1, Method var2);

      @MaybeNull
      Object invoke(Object[] var1) throws Throwable;

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForConstructor implements Dispatcher {
         private final Constructor<?> constructor;

         protected ForConstructor(Constructor<?> var1) {
            this.constructor = var1;
         }

         public int apply(MethodVisitor var1, Method var2) {
            Class[] var6 = var2.getParameterTypes();
            Class[] var5 = this.constructor.getParameterTypes();
            var1.visitTypeInsn(187, Type.getInternalName(this.constructor.getDeclaringClass()));
            var1.visitInsn(89);
            int var3 = 0;

            int var4;
            for(var4 = 1; var3 < var6.length; ++var3) {
               Type var7 = Type.getType(var6[var3]);
               var1.visitVarInsn(var7.getOpcode(21), var4);
               if (var6[var3] != var5[var3]) {
                  var1.visitTypeInsn(192, Type.getInternalName(var5[var3]));
               }

               var4 += var7.getSize();
            }

            var1.visitMethodInsn(183, Type.getInternalName(this.constructor.getDeclaringClass()), "<init>", Type.getConstructorDescriptor(this.constructor), false);
            var1.visitInsn(176);
            return var4 + 1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.constructor.equals(((ForConstructor)var1).constructor);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.constructor.hashCode();
         }

         public Object invoke(Object[] var1) throws Throwable {
            return JavaDispatcher.INVOKER.newInstance(this.constructor, var1);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForContainerCreation implements Dispatcher {
         private final Class<?> target;

         protected ForContainerCreation(Class<?> var1) {
            this.target = var1;
         }

         public int apply(MethodVisitor var1, Method var2) {
            var1.visitVarInsn(21, 1);
            var1.visitTypeInsn(189, Type.getInternalName(this.target));
            var1.visitInsn(176);
            return 1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.target.equals(((ForContainerCreation)var1).target);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.target.hashCode();
         }

         public Object invoke(Object[] var1) {
            return Array.newInstance(this.target, (Integer)var1[0]);
         }
      }

      public static enum ForDefaultValue implements Dispatcher {
         private static final ForDefaultValue[] $VALUES;
         BOOLEAN,
         BOOLEAN_REVERSE,
         BYTE,
         CHARACTER,
         DOUBLE,
         FLOAT,
         INTEGER,
         LONG,
         REFERENCE,
         SHORT,
         VOID;

         private final int load;
         private final int returned;
         private final int size;
         @MaybeNull
         private final Object value;

         static {
            ForDefaultValue var8 = new ForDefaultValue("VOID", 0, (Object)null, 0, 177, 0);
            VOID = var8;
            ForDefaultValue var10 = new ForDefaultValue("BOOLEAN", 1, false, 3, 172, 1);
            BOOLEAN = var10;
            ForDefaultValue var0 = new ForDefaultValue("BOOLEAN_REVERSE", 2, true, 4, 172, 1);
            BOOLEAN_REVERSE = var0;
            ForDefaultValue var6 = new ForDefaultValue("BYTE", 3, (byte)0, 3, 172, 1);
            BYTE = var6;
            ForDefaultValue var3 = new ForDefaultValue("SHORT", 4, Short.valueOf((short)0), 3, 172, 1);
            SHORT = var3;
            ForDefaultValue var9 = new ForDefaultValue("CHARACTER", 5, '\u0000', 3, 172, 1);
            CHARACTER = var9;
            ForDefaultValue var7 = new ForDefaultValue("INTEGER", 6, 0, 3, 172, 1);
            INTEGER = var7;
            ForDefaultValue var5 = new ForDefaultValue("LONG", 7, 0L, 9, 173, 2);
            LONG = var5;
            ForDefaultValue var2 = new ForDefaultValue("FLOAT", 8, 0.0F, 11, 174, 1);
            FLOAT = var2;
            ForDefaultValue var1 = new ForDefaultValue("DOUBLE", 9, 0.0, 14, 175, 2);
            DOUBLE = var1;
            ForDefaultValue var4 = new ForDefaultValue("REFERENCE", 10, (Object)null, 1, 176, 1);
            REFERENCE = var4;
            $VALUES = new ForDefaultValue[]{var8, var10, var0, var6, var3, var9, var7, var5, var2, var1, var4};
         }

         private ForDefaultValue(@MaybeNull Object var3, int var4, int var5, int var6) {
            this.value = var3;
            this.load = var4;
            this.returned = var5;
            this.size = var6;
         }

         protected static Dispatcher of(Class<?> var0) {
            if (var0 == Void.TYPE) {
               return VOID;
            } else if (var0 == Boolean.TYPE) {
               return BOOLEAN;
            } else if (var0 == Byte.TYPE) {
               return BYTE;
            } else if (var0 == Short.TYPE) {
               return SHORT;
            } else if (var0 == Character.TYPE) {
               return CHARACTER;
            } else if (var0 == Integer.TYPE) {
               return INTEGER;
            } else if (var0 == Long.TYPE) {
               return LONG;
            } else if (var0 == Float.TYPE) {
               return FLOAT;
            } else if (var0 == Double.TYPE) {
               return DOUBLE;
            } else if (var0.isArray()) {
               if (var0.getComponentType() == Boolean.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.BOOLEAN;
               } else if (var0.getComponentType() == Byte.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.BYTE;
               } else if (var0.getComponentType() == Short.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.SHORT;
               } else if (var0.getComponentType() == Character.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.CHARACTER;
               } else if (var0.getComponentType() == Integer.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.INTEGER;
               } else if (var0.getComponentType() == Long.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.LONG;
               } else if (var0.getComponentType() == Float.TYPE) {
                  return JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.FLOAT;
               } else {
                  return (Dispatcher)(var0.getComponentType() == Double.TYPE ? JavaDispatcher.Dispatcher.ForDefaultValue.OfPrimitiveArray.DOUBLE : JavaDispatcher.Dispatcher.ForDefaultValue.OfNonPrimitiveArray.of(var0.getComponentType()));
               }
            } else {
               return REFERENCE;
            }
         }

         public int apply(MethodVisitor var1, Method var2) {
            int var3 = this.load;
            if (var3 != 0) {
               var1.visitInsn(var3);
            }

            var1.visitInsn(this.returned);
            return this.size;
         }

         @MaybeNull
         public Object invoke(Object[] var1) {
            return this.value;
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class OfNonPrimitiveArray implements Dispatcher {
            private final Class<?> componentType;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
            private final Object value;

            protected OfNonPrimitiveArray(Object var1, Class<?> var2) {
               this.value = var1;
               this.componentType = var2;
            }

            protected static Dispatcher of(Class<?> var0) {
               return new OfNonPrimitiveArray(Array.newInstance(var0, 0), var0);
            }

            public int apply(MethodVisitor var1, Method var2) {
               var1.visitInsn(3);
               var1.visitTypeInsn(189, Type.getInternalName(this.componentType));
               var1.visitInsn(176);
               return 1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.componentType.equals(((OfNonPrimitiveArray)var1).componentType);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.componentType.hashCode();
            }

            public Object invoke(Object[] var1) {
               return this.value;
            }
         }

         protected static enum OfPrimitiveArray implements Dispatcher {
            private static final OfPrimitiveArray[] $VALUES;
            BOOLEAN,
            BYTE,
            CHARACTER,
            DOUBLE,
            FLOAT,
            INTEGER,
            LONG,
            SHORT;

            private final int operand;
            private final Object value;

            static {
               OfPrimitiveArray var1 = new OfPrimitiveArray("BOOLEAN", 0, new boolean[0], 4);
               BOOLEAN = var1;
               OfPrimitiveArray var3 = new OfPrimitiveArray("BYTE", 1, new byte[0], 8);
               BYTE = var3;
               OfPrimitiveArray var6 = new OfPrimitiveArray("SHORT", 2, new short[0], 9);
               SHORT = var6;
               OfPrimitiveArray var4 = new OfPrimitiveArray("CHARACTER", 3, new char[0], 5);
               CHARACTER = var4;
               OfPrimitiveArray var0 = new OfPrimitiveArray("INTEGER", 4, new int[0], 10);
               INTEGER = var0;
               OfPrimitiveArray var7 = new OfPrimitiveArray("LONG", 5, new long[0], 11);
               LONG = var7;
               OfPrimitiveArray var2 = new OfPrimitiveArray("FLOAT", 6, new float[0], 6);
               FLOAT = var2;
               OfPrimitiveArray var5 = new OfPrimitiveArray("DOUBLE", 7, new double[0], 7);
               DOUBLE = var5;
               $VALUES = new OfPrimitiveArray[]{var1, var3, var6, var4, var0, var7, var2, var5};
            }

            private OfPrimitiveArray(Object var3, int var4) {
               this.value = var3;
               this.operand = var4;
            }

            public int apply(MethodVisitor var1, Method var2) {
               var1.visitInsn(3);
               var1.visitIntInsn(188, this.operand);
               var1.visitInsn(176);
               return 1;
            }

            public Object invoke(Object[] var1) {
               return this.value;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForInstanceCheck implements Dispatcher {
         private final Class<?> target;

         protected ForInstanceCheck(Class<?> var1) {
            this.target = var1;
         }

         public int apply(MethodVisitor var1, Method var2) {
            var1.visitVarInsn(25, 1);
            var1.visitTypeInsn(193, Type.getInternalName(this.target));
            var1.visitInsn(172);
            return 1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.target.equals(((ForInstanceCheck)var1).target);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.target.hashCode();
         }

         public Object invoke(Object[] var1) {
            return this.target.isInstance(var1[0]);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForNonStaticMethod implements Dispatcher {
         private static final Object[] NO_ARGUMENTS = new Object[0];
         private final Method method;

         protected ForNonStaticMethod(Method var1) {
            this.method = var1;
         }

         public int apply(MethodVisitor var1, Method var2) {
            Class[] var6 = var2.getParameterTypes();
            Class[] var7 = this.method.getParameterTypes();
            int var4 = 0;

            int var3;
            for(var3 = 1; var4 < var6.length; ++var4) {
               Type var5 = Type.getType(var6[var4]);
               var1.visitVarInsn(var5.getOpcode(21), var3);
               Class var8 = var6[var4];
               Class var9;
               if (var4 == 0) {
                  var9 = this.method.getDeclaringClass();
               } else {
                  var9 = var7[var4 - 1];
               }

               if (var8 != var9) {
                  if (var4 == 0) {
                     var9 = this.method.getDeclaringClass();
                  } else {
                     var9 = var7[var4 - 1];
                  }

                  var1.visitTypeInsn(192, Type.getInternalName(var9));
               }

               var3 += var5.getSize();
            }

            short var10;
            if (this.method.getDeclaringClass().isInterface()) {
               var10 = 185;
            } else {
               var10 = 182;
            }

            var1.visitMethodInsn(var10, Type.getInternalName(this.method.getDeclaringClass()), this.method.getName(), Type.getMethodDescriptor(this.method), this.method.getDeclaringClass().isInterface());
            var1.visitInsn(Type.getReturnType(this.method).getOpcode(172));
            return Math.max(var3 - 1, Type.getReturnType(this.method).getSize());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.method.equals(((ForNonStaticMethod)var1).method);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.method.hashCode();
         }

         public Object invoke(Object[] var1) throws Throwable {
            Object[] var3;
            if (var1.length == 1) {
               var3 = NO_ARGUMENTS;
            } else {
               int var2 = var1.length - 1;
               var3 = new Object[var2];
               System.arraycopy(var1, 1, var3, 0, var2);
            }

            return JavaDispatcher.INVOKER.invoke(this.method, var1[0], var3);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForStaticMethod implements Dispatcher {
         private final Method method;

         protected ForStaticMethod(Method var1) {
            this.method = var1;
         }

         public int apply(MethodVisitor var1, Method var2) {
            Class[] var7 = var2.getParameterTypes();
            Class[] var5 = this.method.getParameterTypes();
            int var3 = 0;

            int var4;
            for(var4 = 1; var3 < var7.length; ++var3) {
               Type var6 = Type.getType(var7[var3]);
               var1.visitVarInsn(var6.getOpcode(21), var4);
               if (var7[var3] != var5[var3]) {
                  var1.visitTypeInsn(192, Type.getInternalName(var5[var3]));
               }

               var4 += var6.getSize();
            }

            var1.visitMethodInsn(184, Type.getInternalName(this.method.getDeclaringClass()), this.method.getName(), Type.getMethodDescriptor(this.method), this.method.getDeclaringClass().isInterface());
            var1.visitInsn(Type.getReturnType(this.method).getOpcode(172));
            return Math.max(var4 - 1, Type.getReturnType(this.method).getSize());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.method.equals(((ForStaticMethod)var1).method);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.method.hashCode();
         }

         @MaybeNull
         public Object invoke(Object[] var1) throws Throwable {
            return JavaDispatcher.INVOKER.invoke(this.method, (Object)null, var1);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForUnresolvedMethod implements Dispatcher {
         private final String message;

         protected ForUnresolvedMethod(String var1) {
            this.message = var1;
         }

         public int apply(MethodVisitor var1, Method var2) {
            var1.visitTypeInsn(187, Type.getInternalName(IllegalStateException.class));
            var1.visitInsn(89);
            var1.visitLdcInsn(this.message);
            var1.visitMethodInsn(183, Type.getInternalName(IllegalStateException.class), "<init>", Type.getMethodDescriptor(Type.VOID_TYPE, Type.getType(String.class)), false);
            var1.visitInsn(191);
            return 3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.message.equals(((ForUnresolvedMethod)var1).message);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.message.hashCode();
         }

         public Object invoke(Object[] var1) throws Throwable {
            StringBuilder var2 = new StringBuilder();
            var2.append("Could not invoke proxy: ");
            var2.append(this.message);
            throw new IllegalStateException(var2.toString());
         }
      }
   }

   protected static class DynamicClassLoader extends ClassLoader {
      @MaybeNull
      private static final String DUMP_FOLDER;
      private static final Object[] NO_ARGUMENT = new Object[0];
      private static final Class<?>[] NO_PARAMETER = new Class[0];

      static {
         String var3;
         try {
            GetSystemPropertyAction var0 = new GetSystemPropertyAction("net.bytebuddy.dump");
            var3 = (String)JavaDispatcher.doPrivileged(var0);
         } finally {
            ;
         }

         DUMP_FOLDER = var3;
      }

      protected DynamicClassLoader(Class<?> var1) {
         super(var1.getClassLoader());
         JavaDispatcher.RESOLVER.accept(this, var1);
      }

      protected static Invoker invoker() {
         ClassWriter var4 = new ClassWriter(0);
         int var0 = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).getMinorMajorVersion();
         StringBuilder var5 = new StringBuilder();
         var5.append(Type.getInternalName(Invoker.class));
         var5.append("$Dispatcher");
         var4.visit(var0, 1, var5.toString(), (String)null, Type.getInternalName(Object.class), new String[]{Type.getInternalName(Invoker.class)});
         Method[] var51 = (Method[])GraalImageCode.getCurrent().sorted(Invoker.class.getMethods(), MethodComparator.INSTANCE);
         int var3 = var51.length;

         for(var0 = 0; var0 < var3; ++var0) {
            Method var6 = var51[var0];
            Class[] var7 = var6.getExceptionTypes();
            String[] var8 = new String[var7.length];

            int var1;
            for(var1 = 0; var1 < var7.length; ++var1) {
               var8[var1] = Type.getInternalName(var7[var1]);
            }

            MethodVisitor var9 = var4.visitMethod(1, var6.getName(), Type.getMethodDescriptor(var6), (String)null, var8);
            var9.visitCode();
            Type[] var56 = new Type[var6.getParameterTypes().length - 1];
            var1 = 0;

            int var2;
            for(var2 = 1; var1 < var6.getParameterTypes().length; ++var1) {
               Type var58 = Type.getType(var6.getParameterTypes()[var1]);
               if (var1 > 0) {
                  var56[var1 - 1] = var58;
               }

               var9.visitVarInsn(var58.getOpcode(21), var2);
               var2 += var58.getSize();
            }

            var9.visitMethodInsn(182, Type.getInternalName(var6.getParameterTypes()[0]), var6.getName(), Type.getMethodDescriptor(Type.getReturnType(var6), var56), false);
            var9.visitInsn(Type.getReturnType(var6).getOpcode(172));
            var9.visitMaxs(Math.max(var2 - 1, Type.getReturnType(var6).getSize()), var2);
            var9.visitEnd();
         }

         MethodVisitor var52 = var4.visitMethod(1, "<init>", Type.getMethodDescriptor(Type.VOID_TYPE), (String)null, (String[])null);
         var52.visitCode();
         var52.visitVarInsn(25, 0);
         var52.visitMethodInsn(183, Type.getInternalName(Object.class), "<init>", Type.getMethodDescriptor(Type.VOID_TYPE), false);
         var52.visitInsn(177);
         var52.visitMaxs(1, 1);
         var52.visitEnd();
         var4.visitEnd();
         byte[] var49 = var4.toByteArray();

         label432: {
            boolean var10001;
            String var54;
            try {
               var54 = System.getProperty("net.bytebuddy.dump");
            } catch (Throwable var48) {
               var10001 = false;
               break label432;
            }

            if (var54 != null) {
               label435: {
                  FileOutputStream var53;
                  try {
                     StringBuilder var57 = new StringBuilder();
                     var57.append(Invoker.class.getName());
                     var57.append("$Dispatcher.class");
                     File var59 = new File(var54, var57.toString());
                     var53 = new FileOutputStream(var59);
                  } catch (Throwable var47) {
                     var10001 = false;
                     break label435;
                  }

                  try {
                     var53.write(var49);
                  } finally {
                     label400:
                     try {
                        var53.close();
                     } catch (Throwable var45) {
                        var10001 = false;
                        break label400;
                     }
                  }
               }
            }
         }

         try {
            DynamicClassLoader var55 = new DynamicClassLoader(Invoker.class);
            var5 = new StringBuilder();
            var5.append(Invoker.class.getName());
            var5.append("$Dispatcher");
            Invoker var50 = (Invoker)var55.defineClass(var5.toString(), var49, 0, var49.length, JavaDispatcher.class.getProtectionDomain()).getConstructor(NO_PARAMETER).newInstance(NO_ARGUMENT);
            return var50;
         } catch (UnsupportedOperationException var43) {
            return new DirectInvoker();
         } catch (Exception var44) {
            var5 = new StringBuilder();
            var5.append("Failed to create invoker for ");
            var5.append(Invoker.class.getName());
            throw new IllegalStateException(var5.toString(), var44);
         }
      }

      protected static Object proxy(Class<?> var0, Map<Method, Dispatcher> var1) {
         ClassWriter var5 = new ClassWriter(0);
         int var2 = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).getMinorMajorVersion();
         StringBuilder var6 = new StringBuilder();
         var6.append(Type.getInternalName(var0));
         var6.append("$Proxy");
         var5.visit(var2, 1, var6.toString(), (String)null, Type.getInternalName(Object.class), new String[]{Type.getInternalName(var0)});
         Iterator var45 = var1.entrySet().iterator();

         while(var45.hasNext()) {
            Map.Entry var37 = (Map.Entry)var45.next();
            Class[] var7 = ((Method)var37.getKey()).getExceptionTypes();
            String[] var8 = new String[var7.length];

            for(var2 = 0; var2 < var7.length; ++var2) {
               var8[var2] = Type.getInternalName(var7[var2]);
            }

            MethodVisitor var47 = var5.visitMethod(1, ((Method)var37.getKey()).getName(), Type.getMethodDescriptor((Method)var37.getKey()), (String)null, var8);
            var47.visitCode();
            if ((((Method)var37.getKey()).getModifiers() & 8) == 0) {
               var2 = 1;
            } else {
               var2 = 0;
            }

            Class[] var49 = ((Method)var37.getKey()).getParameterTypes();
            int var4 = var49.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               var2 += Type.getType(var49[var3]).getSize();
            }

            var47.visitMaxs(((Dispatcher)var37.getValue()).apply(var47, (Method)var37.getKey()), var2);
            var47.visitEnd();
         }

         MethodVisitor var38 = var5.visitMethod(1, "<init>", Type.getMethodDescriptor(Type.VOID_TYPE), (String)null, (String[])null);
         var38.visitCode();
         var38.visitVarInsn(25, 0);
         var38.visitMethodInsn(183, Type.getInternalName(Object.class), "<init>", Type.getMethodDescriptor(Type.VOID_TYPE), false);
         var38.visitInsn(177);
         var38.visitMaxs(1, 1);
         var38.visitEnd();
         var5.visitEnd();
         byte[] var39 = var5.toByteArray();
         String var46 = DUMP_FOLDER;
         if (var46 != null) {
            label355: {
               boolean var10001;
               FileOutputStream var42;
               try {
                  StringBuilder var48 = new StringBuilder();
                  var48.append(var0.getName());
                  var48.append("$Proxy.class");
                  File var50 = new File(var46, var48.toString());
                  var42 = new FileOutputStream(var50);
               } catch (Throwable var36) {
                  var10001 = false;
                  break label355;
               }

               try {
                  var42.write(var39);
               } finally {
                  label349:
                  try {
                     var42.close();
                  } catch (Throwable var34) {
                     var10001 = false;
                     break label349;
                  }
               }
            }
         }

         Exception var40;
         label343: {
            DynamicClassLoader var43;
            try {
               var43 = new DynamicClassLoader;
            } catch (Exception var33) {
               var40 = var33;
               break label343;
            }

            try {
               var43.<init>(var0);
               var6 = new StringBuilder();
               var6.append(var0.getName());
               var6.append("$Proxy");
               Object var41 = var43.defineClass(var6.toString(), var39, 0, var39.length, JavaDispatcher.class.getProtectionDomain()).getConstructor(NO_PARAMETER).newInstance(NO_ARGUMENT);
               return var41;
            } catch (Exception var32) {
               var40 = var32;
            }
         }

         StringBuilder var44 = new StringBuilder();
         var44.append("Failed to create proxy for ");
         var44.append(var0.getName());
         throw new IllegalStateException(var44.toString(), var40);
      }

      protected interface Resolver {
         void accept(@MaybeNull ClassLoader var1, Class<?> var2);

         public static enum CreationAction implements PrivilegedAction<Resolver> {
            private static final CreationAction[] $VALUES;
            INSTANCE;

            static {
               CreationAction var0 = new CreationAction("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new CreationAction[]{var0};
            }

            public Resolver run() {
               try {
                  Class var1 = Class.forName("java.lang.Module", false, (ClassLoader)null);
                  ForModuleSystem var3 = new ForModuleSystem(Class.class.getMethod("getModule"), var1.getMethod("isExported", String.class), var1.getMethod("addExports", String.class, var1), ClassLoader.class.getMethod("getUnnamedModule"));
                  return var3;
               } catch (Exception var2) {
                  return JavaDispatcher.DynamicClassLoader.Resolver.NoOp.INSTANCE;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForModuleSystem implements Resolver {
            private final Method addExports;
            private final Method getModule;
            private final Method getUnnamedModule;
            private final Method isExported;

            protected ForModuleSystem(Method var1, Method var2, Method var3, Method var4) {
               this.getModule = var1;
               this.isExported = var2;
               this.addExports = var3;
               this.getUnnamedModule = var4;
            }

            public void accept(@MaybeNull ClassLoader var1, Class<?> var2) {
               Package var3 = var2.getPackage();
               if (var3 != null) {
                  try {
                     Object var5 = this.getModule.invoke(var2);
                     if (!(Boolean)this.isExported.invoke(var5, var3.getName())) {
                        this.addExports.invoke(var5, var3.getName(), this.getUnnamedModule.invoke(var1));
                     }
                  } catch (Exception var4) {
                     throw new IllegalStateException("Failed to adjust module graph for dispatcher", var4);
                  }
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
                  Method var2 = this.getModule;
                  ForModuleSystem var3 = (ForModuleSystem)var1;
                  if (!var2.equals(var3.getModule)) {
                     return false;
                  } else if (!this.isExported.equals(var3.isExported)) {
                     return false;
                  } else if (!this.addExports.equals(var3.addExports)) {
                     return false;
                  } else {
                     return this.getUnnamedModule.equals(var3.getUnnamedModule);
                  }
               }
            }

            public int hashCode() {
               return (((this.getClass().hashCode() * 31 + this.getModule.hashCode()) * 31 + this.isExported.hashCode()) * 31 + this.addExports.hashCode()) * 31 + this.getUnnamedModule.hashCode();
            }
         }

         public static enum NoOp implements Resolver {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public void accept(@MaybeNull ClassLoader var1, Class<?> var2) {
            }
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.METHOD})
   public @interface Instance {
   }

   @HashCodeAndEqualsPlugin.Enhance
   private static class InvokerCreationAction implements PrivilegedAction<Invoker> {
      private InvokerCreationAction() {
      }

      // $FF: synthetic method
      InvokerCreationAction(Object var1) {
         this();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return this.getClass().hashCode();
      }

      public Invoker run() {
         return JavaDispatcher.DynamicClassLoader.invoker();
      }
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.METHOD})
   public @interface IsConstructor {
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.METHOD})
   public @interface IsStatic {
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @Target({ElementType.TYPE, ElementType.METHOD, ElementType.PARAMETER})
   public @interface Proxied {
      String value();
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ProxiedInvocationHandler implements InvocationHandler {
      private static final Object[] NO_ARGUMENTS = new Object[0];
      private final String name;
      private final Map<Method, Dispatcher> targets;

      protected ProxiedInvocationHandler(String var1, Map<Method, Dispatcher> var2) {
         this.name = var1;
         this.targets = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            String var2 = this.name;
            ProxiedInvocationHandler var3 = (ProxiedInvocationHandler)var1;
            if (!var2.equals(var3.name)) {
               return false;
            } else {
               return this.targets.equals(var3.targets);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.targets.hashCode();
      }

      @MaybeNull
      public Object invoke(Object param1, Method param2, @MaybeNull Object[] param3) throws Throwable {
         // $FF: Couldn't be decompiled
      }
   }
}
