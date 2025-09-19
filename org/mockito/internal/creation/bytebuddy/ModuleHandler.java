package org.mockito.internal.creation.bytebuddy;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.implementation.StubMethod;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.RandomString;
import org.mockito.Mockito;
import org.mockito.codegen.InjectionBase;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.StringUtil;

abstract class ModuleHandler {
   static ModuleHandler make(ByteBuddy var0, SubclassLoader var1) {
      try {
         ModuleSystemFound var3 = new ModuleSystemFound(var0, var1, (ModuleHandler$ModuleSystemFound-IA)null);
         return var3;
      } catch (Exception var2) {
         return new NoModuleSystemFound((ModuleHandler$NoModuleSystemFound-IA)null);
      }
   }

   abstract void adjustModuleGraph(Class<?> var1, Class<?> var2, boolean var3, boolean var4);

   abstract boolean canRead(Class<?> var1, Class<?> var2);

   abstract Class<?> injectionBase(ClassLoader var1, String var2);

   abstract boolean isExported(Class<?> var1);

   abstract boolean isExported(Class<?> var1, Class<?> var2);

   abstract boolean isOpened(Class<?> var1, Class<?> var2);

   private static class ModuleSystemFound extends ModuleHandler {
      private final Method addExports;
      private final Method addReads;
      private final ByteBuddy byteBuddy;
      private final Method canRead;
      private final Method forName;
      private final Method getModule;
      private final int injectonBaseSuffix;
      private final Method isExported;
      private final Method isExportedUnqualified;
      private final Method isOpen;
      private final SubclassLoader loader;

      private ModuleSystemFound(ByteBuddy var1, SubclassLoader var2) throws Exception {
         this.byteBuddy = var1;
         this.loader = var2;
         int var3;
         if (GraalImageCode.getCurrent().isDefined()) {
            var3 = 0;
         } else {
            var3 = Math.abs(Mockito.class.hashCode());
         }

         this.injectonBaseSuffix = var3;
         Class var4 = Class.forName("java.lang.Module");
         this.getModule = Class.class.getMethod("getModule");
         this.isOpen = var4.getMethod("isOpen", String.class, var4);
         this.isExported = var4.getMethod("isExported", String.class, var4);
         this.isExportedUnqualified = var4.getMethod("isExported", String.class);
         this.canRead = var4.getMethod("canRead", var4);
         this.addExports = var4.getMethod("addExports", String.class, var4);
         this.addReads = var4.getMethod("addReads", var4);
         this.forName = Class.class.getMethod("forName", String.class);
      }

      // $FF: synthetic method
      ModuleSystemFound(ByteBuddy var1, SubclassLoader var2, ModuleHandler$ModuleSystemFound-IA var3) {
         this(var1, var2);
      }

      private static Object invoke(Method var0, Object var1, Object... var2) {
         try {
            var1 = var0.invoke(var1, var2);
            return var1;
         } catch (Exception var3) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Could not invoke ");
            var4.append(var0);
            var4.append(" using reflection");
            throw new MockitoException(StringUtil.join(var4.toString(), "", "Mockito attempted to interact with the Java module system but an unexpected method behavior was encountered"), var3);
         }
      }

      void adjustModuleGraph(Class<?> var1, Class<?> var2, boolean var3, boolean var4) {
         if (var3 && !this.isExported(var1, var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var4 && !this.canRead(var1, var2)) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var3 || var4) {
            ClassLoader var9 = var1.getClassLoader();
            StringBuilder var17;
            if (var9 == null) {
               var17 = new StringBuilder();
               var17.append(var1);
               var17.append(" is declared by the bootstrap loader and cannot be adjusted");
               String var14 = var17.toString();
               var17 = new StringBuilder();
               var17.append("Requires package export to ");
               var17.append(var2);
               var17.append(": ");
               var17.append(var3);
               String var21 = var17.toString();
               var17 = new StringBuilder();
               var17.append("Requires adjusted reading of ");
               var17.append(var2);
               var17.append(": ");
               var17.append(var4);
               throw new MockitoException(StringUtil.join("Cannot adjust module graph for modules in the bootstrap loader", "", var14, var21, var17.toString()));
            } else {
               boolean var7 = var3;
               ClassLoader var8 = var9;
               boolean var5;
               if (var9 == var2.getClassLoader()) {
                  var8 = var9;
                  boolean var6 = var4;
                  var4 = var3;
                  var5 = true;
                  var3 = var6;
               } else {
                  var5 = false;
                  var3 = var4;
                  var4 = var7;
               }

               while(!var5 && var8 != null) {
                  var9 = var8.getParent();
                  var8 = var9;
                  if (var9 == var2.getClassLoader()) {
                     var8 = var9;
                     var5 = true;
                     var3 = var3;
                  } else {
                     var5 = false;
                     var3 = var3;
                     var4 = var4;
                  }
               }

               MethodCall var10;
               Object var16;
               if (var5) {
                  var10 = MethodCall.invoke(this.getModule).onMethodCall(MethodCall.invoke(this.forName).with(new Object[]{var2.getName()}));
                  var16 = StubMethod.INSTANCE;
               } else {
                  Class var18;
                  Field var19;
                  try {
                     var18 = this.byteBuddy.subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(String.format("%s$%s%s", "org.mockito.codegen.MockitoTypeCarrier", RandomString.hashOf(var1.getName().hashCode()), RandomString.hashOf(var2.getName().hashCode()))).defineField("mockitoType", (Type)Class.class, (ModifierContributor.ForField[])(Visibility.PUBLIC, Ownership.STATIC)).make().load(var1.getClassLoader(), this.loader.resolveStrategy(var1, var1.getClassLoader(), false)).getLoaded();
                     var19 = var18.getField("mockitoType");
                     var19.set((Object)null, var2);
                  } catch (Exception var13) {
                     var17 = new StringBuilder();
                     var17.append("Could not create a carrier for making the Mockito type visible to ");
                     var17.append(var1);
                     throw new MockitoException(StringUtil.join(var17.toString(), "", "This is required to adjust the module graph to enable mock creation"), var13);
                  }

                  var10 = MethodCall.invoke(this.getModule).onField(var19);
                  var16 = MethodCall.invoke(this.getModule).onMethodCall(MethodCall.invoke(this.forName).with(new Object[]{var18.getName()}));
               }

               MethodCall var11 = MethodCall.invoke(this.getModule).onMethodCall(MethodCall.invoke(this.forName).with(new Object[]{var1.getName()}));
               Object var20 = var16;
               if (var4) {
                  var20 = ((Implementation.Composable)var16).andThen((Implementation.Composable)MethodCall.invoke(this.addExports).onMethodCall(var11).with(var2.getPackage().getName()).withMethodCall(var10));
               }

               var16 = var20;
               if (var3) {
                  var16 = ((Implementation.Composable)var20).andThen((Implementation.Composable)MethodCall.invoke(this.addReads).onMethodCall(var11).withMethodCall(var10));
               }

               try {
                  Class.forName(this.byteBuddy.subclass(Object.class).name(String.format("%s$%s$%s%s", var1.getName(), "MockitoModuleProbe", RandomString.hashOf(var1.getName().hashCode()), RandomString.hashOf(var2.getName().hashCode()))).invokable((ElementMatcher)ElementMatchers.isTypeInitializer()).intercept((Implementation)var16).make().load(var1.getClassLoader(), this.loader.resolveStrategy(var1, var1.getClassLoader(), false)).getLoaded().getName(), true, var1.getClassLoader());
               } catch (Exception var12) {
                  StringBuilder var15 = new StringBuilder();
                  var15.append("Could not force module adjustment of the module of ");
                  var15.append(var1);
                  throw new MockitoException(StringUtil.join(var15.toString(), "", "This is required to adjust the module graph to enable mock creation"), var12);
               }
            }
         }
      }

      boolean canRead(Class<?> var1, Class<?> var2) {
         return (Boolean)invoke(this.canRead, invoke(this.getModule, var1), invoke(this.getModule, var2));
      }

      Class<?> injectionBase(ClassLoader param1, String param2) {
         // $FF: Couldn't be decompiled
      }

      boolean isExported(Class<?> var1) {
         return var1.getPackage() == null ? true : (Boolean)invoke(this.isExportedUnqualified, invoke(this.getModule, var1), var1.getPackage().getName());
      }

      boolean isExported(Class<?> var1, Class<?> var2) {
         return var1.getPackage() == null ? true : (Boolean)invoke(this.isExported, invoke(this.getModule, var1), var1.getPackage().getName(), invoke(this.getModule, var2));
      }

      boolean isOpened(Class<?> var1, Class<?> var2) {
         return var1.getPackage() == null ? true : (Boolean)invoke(this.isOpen, invoke(this.getModule, var1), var1.getPackage().getName(), invoke(this.getModule, var2));
      }
   }

   private static class NoModuleSystemFound extends ModuleHandler {
      private NoModuleSystemFound() {
      }

      // $FF: synthetic method
      NoModuleSystemFound(ModuleHandler$NoModuleSystemFound-IA var1) {
         this();
      }

      void adjustModuleGraph(Class<?> var1, Class<?> var2, boolean var3, boolean var4) {
      }

      boolean canRead(Class<?> var1, Class<?> var2) {
         return true;
      }

      Class<?> injectionBase(ClassLoader var1, String var2) {
         return InjectionBase.class;
      }

      boolean isExported(Class<?> var1) {
         return true;
      }

      boolean isExported(Class<?> var1, Class<?> var2) {
         return true;
      }

      boolean isOpened(Class<?> var1, Class<?> var2) {
         return true;
      }
   }
}
