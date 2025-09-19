package net.bytebuddy.utility;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.AnnotatedElement;
import java.security.AccessController;
import java.security.PrivilegedAction;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.description.type.PackageDescription;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public class JavaModule implements NamedElement.WithOptionalName, AnnotationSource {
   private static final boolean ACCESS_CONTROLLER;
   protected static final Module MODULE;
   protected static final Resolver RESOLVER;
   @AlwaysNull
   public static final JavaModule UNSUPPORTED;
   private final AnnotatedElement module;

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

      UNSUPPORTED = null;
      RESOLVER = (Resolver)doPrivileged(JavaDispatcher.of(Resolver.class));
      MODULE = (Module)doPrivileged(JavaDispatcher.of(Module.class));
   }

   protected JavaModule(AnnotatedElement var1) {
      this.module = var1;
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static boolean isSupported() {
      return ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V9);
   }

   public static JavaModule of(Object var0) {
      if (MODULE.isInstance(var0)) {
         return new JavaModule((AnnotatedElement)var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Not a Java module: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   @MaybeNull
   public static JavaModule ofType(Class<?> var0) {
      Object var1 = RESOLVER.getModule(var0);
      JavaModule var2;
      if (var1 == null) {
         var2 = UNSUPPORTED;
      } else {
         var2 = new JavaModule((AnnotatedElement)var1);
      }

      return var2;
   }

   public boolean canRead(JavaModule var1) {
      return MODULE.canRead(this.module, var1.unwrap());
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof JavaModule)) {
         return false;
      } else {
         JavaModule var2 = (JavaModule)var1;
         return this.module.equals(var2.module);
      }
   }

   public String getActualName() {
      return MODULE.getName(this.module);
   }

   @MaybeNull
   public ClassLoader getClassLoader() {
      return MODULE.getClassLoader(this.module);
   }

   public AnnotationList getDeclaredAnnotations() {
      return new AnnotationList.ForLoadedAnnotations(this.module.getDeclaredAnnotations());
   }

   @MaybeNull
   public InputStream getResourceAsStream(String var1) throws IOException {
      return MODULE.getResourceAsStream(this.module, var1);
   }

   public int hashCode() {
      return this.module.hashCode();
   }

   public boolean isExported(@MaybeNull PackageDescription var1, JavaModule var2) {
      boolean var3;
      if (var1 != null && !var1.isDefault() && !MODULE.isExported(this.module, var1.getName(), var2.unwrap())) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public boolean isNamed() {
      return MODULE.isNamed(this.module);
   }

   public boolean isOpened(@MaybeNull PackageDescription var1, JavaModule var2) {
      boolean var3;
      if (var1 != null && !var1.isDefault() && !MODULE.isOpen(this.module, var1.getName(), var2.unwrap())) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public String toString() {
      return this.module.toString();
   }

   public Object unwrap() {
      return this.module;
   }

   @JavaDispatcher.Proxied("java.lang.Module")
   protected interface Module {
      @JavaDispatcher.Proxied("canRead")
      boolean canRead(Object var1, @JavaDispatcher.Proxied("java.lang.Module") Object var2);

      @JavaDispatcher.Proxied("getClassLoader")
      @MaybeNull
      ClassLoader getClassLoader(Object var1);

      @JavaDispatcher.Proxied("getName")
      String getName(Object var1);

      @JavaDispatcher.Proxied("getResourceAsStream")
      @MaybeNull
      InputStream getResourceAsStream(Object var1, String var2) throws IOException;

      @JavaDispatcher.Proxied("isExported")
      boolean isExported(Object var1, String var2, @JavaDispatcher.Proxied("java.lang.Module") Object var3);

      @JavaDispatcher.Instance
      @JavaDispatcher.Proxied("isInstance")
      boolean isInstance(Object var1);

      @JavaDispatcher.Proxied("isNamed")
      boolean isNamed(Object var1);

      @JavaDispatcher.Proxied("isOpen")
      boolean isOpen(Object var1, String var2, @JavaDispatcher.Proxied("java.lang.Module") Object var3);
   }

   @JavaDispatcher.Proxied("java.lang.Class")
   protected interface Resolver {
      @JavaDispatcher.Defaults
      @JavaDispatcher.Proxied("getModule")
      @MaybeNull
      Object getModule(Class<?> var1);
   }
}
