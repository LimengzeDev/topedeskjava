package net.bytebuddy.implementation;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.SetAccessibleAction;

public interface LoadedTypeInitializer {
   boolean isAlive();

   void onLoad(Class<?> var1);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements LoadedTypeInitializer, Serializable {
      private static final long serialVersionUID = 1L;
      private final List<LoadedTypeInitializer> loadedTypeInitializers;

      public Compound(List<? extends LoadedTypeInitializer> var1) {
         this.loadedTypeInitializers = new ArrayList();
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            LoadedTypeInitializer var2 = (LoadedTypeInitializer)var3.next();
            if (var2 instanceof Compound) {
               this.loadedTypeInitializers.addAll(((Compound)var2).loadedTypeInitializers);
            } else if (!(var2 instanceof NoOp)) {
               this.loadedTypeInitializers.add(var2);
            }
         }

      }

      public Compound(LoadedTypeInitializer... var1) {
         this(Arrays.asList(var1));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.loadedTypeInitializers.equals(((Compound)var1).loadedTypeInitializers);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.loadedTypeInitializers.hashCode();
      }

      public boolean isAlive() {
         Iterator var1 = this.loadedTypeInitializers.iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((LoadedTypeInitializer)var1.next()).isAlive());

         return true;
      }

      public void onLoad(Class<?> var1) {
         Iterator var2 = this.loadedTypeInitializers.iterator();

         while(var2.hasNext()) {
            ((LoadedTypeInitializer)var2.next()).onLoad(var1);
         }

      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForStaticField implements LoadedTypeInitializer, Serializable {
      private static final boolean ACCESS_CONTROLLER;
      private static final long serialVersionUID = 1L;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
      @MaybeNull
      private final transient Object accessControlContext;
      private final String fieldName;
      private final Object value;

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

      }

      public ForStaticField(String var1, Object var2) {
         this.fieldName = var1;
         this.value = var2;
         this.accessControlContext = getContext();
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0, @MaybeNull Object var1) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0, (AccessControlContext)var1) : var0.run();
      }

      @AccessControllerPlugin.Enhance
      @MaybeNull
      private static Object getContext() {
         return ACCESS_CONTROLLER ? AccessController.getContext() : null;
      }

      private Object readResolve() {
         return new ForStaticField(this.fieldName, this.value);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            String var2 = this.fieldName;
            ForStaticField var3 = (ForStaticField)var1;
            if (!var2.equals(var3.fieldName)) {
               return false;
            } else {
               return this.value.equals(var3.value);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.value.hashCode();
      }

      public boolean isAlive() {
         return true;
      }

      public void onLoad(Class<?> var1) {
         try {
            Field var6 = var1.getDeclaredField(this.fieldName);
            if (!Modifier.isPublic(var6.getModifiers()) || !Modifier.isPublic(var6.getDeclaringClass().getModifiers()) || JavaModule.isSupported() && !JavaModule.ofType(var1).isExported(TypeDescription.ForLoadedType.of(var1).getPackage(), JavaModule.ofType(ForStaticField.class))) {
               SetAccessibleAction var7 = new SetAccessibleAction(var6);
               doPrivileged(var7, this.accessControlContext);
            }

            var6.set((Object)null, this.value);
         } catch (IllegalAccessException var4) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Cannot access ");
            var3.append(this.fieldName);
            var3.append(" from ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString(), var4);
         } catch (NoSuchFieldException var5) {
            StringBuilder var2 = new StringBuilder();
            var2.append("There is no field ");
            var2.append(this.fieldName);
            var2.append(" defined on ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString(), var5);
         }
      }
   }

   public static enum NoOp implements LoadedTypeInitializer {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public boolean isAlive() {
         return false;
      }

      public void onLoad(Class<?> var1) {
      }
   }
}
