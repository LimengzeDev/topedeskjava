package org.mockito.internal.creation.bytebuddy;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.SynchronizationState;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.dynamic.loading.MultipleParentClassLoader;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.implementation.FieldAccessor;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodDelegation;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.RandomString;
import org.mockito.codegen.InjectionBase;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.StringUtil;
import org.mockito.mock.SerializableMode;

class SubclassBytecodeGenerator implements BytecodeGenerator {
   private static final String CODEGEN_PACKAGE = "org.mockito.codegen.";
   private final ByteBuddy byteBuddy;
   private final Implementation dispatcher;
   private final Implementation equals;
   private final ModuleHandler handler;
   private final Implementation hashCode;
   private final SubclassLoader loader;
   private final ElementMatcher<? super MethodDescription> matcher;
   private final Implementation readReplace;
   private final Implementation writeReplace;

   public SubclassBytecodeGenerator() {
      this(new SubclassInjectionLoader());
   }

   public SubclassBytecodeGenerator(Implementation var1, ElementMatcher<? super MethodDescription> var2) {
      this(new SubclassInjectionLoader(), var1, var2);
   }

   public SubclassBytecodeGenerator(SubclassLoader var1) {
      this(var1, (Implementation)null, ElementMatchers.any());
   }

   protected SubclassBytecodeGenerator(SubclassLoader var1, Implementation var2, ElementMatcher<? super MethodDescription> var3) {
      this.dispatcher = MethodDelegation.to(MockMethodInterceptor.DispatcherDefaultingToRealMethod.class);
      this.hashCode = MethodDelegation.to(MockMethodInterceptor.ForHashCode.class);
      this.equals = MethodDelegation.to(MockMethodInterceptor.ForEquals.class);
      this.writeReplace = MethodDelegation.to(MockMethodInterceptor.ForWriteReplace.class);
      this.loader = var1;
      this.readReplace = var2;
      this.matcher = var3;
      ByteBuddy var4 = (new ByteBuddy()).with(TypeValidation.DISABLED);
      this.byteBuddy = var4;
      this.handler = ModuleHandler.make(var4, var1);
   }

   private static void assertVisibility(Class<?> var0) {
      if (!Modifier.isPublic(var0.getModifiers())) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot create mock for ");
         var1.append(var0);
         throw new MockitoException(StringUtil.join(var1.toString(), "", "The type is not public and its mock class is loaded by a different class loader.", "This can have multiple reasons:", " - You are mocking a class with additional interfaces of another class loader", " - Mockito is loaded by a different class loader than the mocked type (e.g. with OSGi)", " - The thread's context class loader is different than the mock's class loader"));
      }
   }

   private static boolean hasNonPublicTypeReference(Class<?> var0) {
      Method[] var6 = var0.getMethods();
      int var3 = var6.length;

      for(int var1 = 0; var1 < var3; ++var1) {
         Method var5 = var6[var1];
         if (!Modifier.isPublic(var5.getReturnType().getModifiers())) {
            return true;
         }

         Class[] var7 = var5.getParameterTypes();
         int var4 = var7.length;

         for(int var2 = 0; var2 < var4; ++var2) {
            if (!Modifier.isPublic(var7[var2].getModifiers())) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isComingFromJDK(Class<?> var1) {
      boolean var2;
      if ((var1.getPackage() == null || !"Java Runtime Environment".equalsIgnoreCase(var1.getPackage().getImplementationTitle())) && !var1.getName().startsWith("java.") && !var1.getName().startsWith("javax.")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean needsSamePackageClassLoader(MockFeatures<?> var0) {
      if (Modifier.isPublic(var0.mockedType.getModifiers()) && var0.mockedType.isInterface()) {
         if (hasNonPublicTypeReference(var0.mockedType)) {
            return true;
         } else {
            Iterator var2 = var0.interfaces.iterator();

            Class var1;
            do {
               if (!var2.hasNext()) {
                  return false;
               }

               var1 = (Class)var2.next();
               if (!Modifier.isPublic(var1.getModifiers())) {
                  return true;
               }
            } while(!hasNonPublicTypeReference(var1));

            return true;
         }
      } else {
         return true;
      }
   }

   private static Collection<? extends Type> sortedSerializable(Collection<Class<?>> var0, Class<?> var1) {
      TreeSet var2 = new TreeSet(Comparator.comparing(SubclassBytecodeGenerator$$ExternalSyntheticLambda0.INSTANCE));
      var2.addAll(var0);
      if (var1 != Void.TYPE) {
         var2.add(var1);
      }

      var2.add(Serializable.class);
      return var2;
   }

   private static CharSequence suffix(MockFeatures<?> var0) {
      StringBuilder var1 = new StringBuilder();
      TreeSet var3 = new TreeSet();
      var3.add(var0.mockedType.getName());
      Iterator var2 = var0.interfaces.iterator();

      while(var2.hasNext()) {
         var3.add(((Class)var2.next()).getName());
      }

      var1.append(RandomString.hashOf(var3.hashCode()));
      var1.append(RandomString.hashOf(var0.serializableMode.name().hashCode()));
      String var4;
      if (var0.stripAnnotations) {
         var4 = "S";
      } else {
         var4 = "N";
      }

      var1.append(var4);
      return var1;
   }

   // $FF: synthetic method
   public void clearAllCaches() {
      BytecodeGenerator$-CC.$default$clearAllCaches(this);
   }

   public <T> Class<? extends T> mockClass(MockFeatures<T> var1) {
      boolean var2;
      ClassLoader var6;
      MultipleParentClassLoader.Builder var7;
      label162: {
         var7 = (new MultipleParentClassLoader.Builder()).appendMostSpecific(var1.mockedType).appendMostSpecific((Collection)var1.interfaces).appendMostSpecific(MockAccess.class, MockMethodInterceptor.DispatcherDefaultingToRealMethod.class).appendMostSpecific(MockMethodInterceptor.class, MockMethodInterceptor.ForHashCode.class, MockMethodInterceptor.ForEquals.class);
         var6 = Thread.currentThread().getContextClassLoader();
         if (needsSamePackageClassLoader(var1)) {
            ClassLoader var8 = var7.build();

            for(ClassLoader var5 = var6; var5 != null; var5 = var5.getParent()) {
               if (var5 == var8) {
                  var2 = false;
                  break label162;
               }
            }
         }

         var2 = true;
      }

      MultipleParentClassLoader.Builder var10 = var7;
      if (var2) {
         var10 = var7.appendMostSpecific(var6);
      }

      ClassLoader var14 = var10.build();
      boolean var3;
      if (var14 == var1.mockedType.getClassLoader() && var1.serializableMode != SerializableMode.ACROSS_CLASSLOADERS && !this.isComingFromJDK(var1.mockedType) && (this.loader.isDisrespectingOpenness() || this.handler.isOpened(var1.mockedType, MockAccess.class)) && !GraalImageCode.getCurrent().isDefined()) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var12;
      if (var3 || this.loader instanceof MultipleParentClassLoader && !this.isComingFromJDK(var1.mockedType)) {
         var12 = var1.mockedType.getName();
      } else {
         var12 = InjectionBase.class.getPackage().getName();
         String var11 = var1.mockedType.getSimpleName();
         StringBuilder var18 = new StringBuilder();
         var18.append(var12);
         var18.append(".");
         var18.append(var11);
         var12 = var18.toString();
      }

      Object var13;
      if (GraalImageCode.getCurrent().isDefined()) {
         var13 = suffix(var1);
      } else {
         var13 = RandomString.make();
      }

      String var19 = String.format("%s$%s$%s", var12, "MockitoMock", var13);
      Class var15;
      Iterator var17;
      Class var20;
      if (var3) {
         this.handler.adjustModuleGraph(var1.mockedType, MockAccess.class, false, true);
         var17 = var1.interfaces.iterator();

         while(var17.hasNext()) {
            var15 = (Class)var17.next();
            this.handler.adjustModuleGraph(var15, var1.mockedType, true, false);
            this.handler.adjustModuleGraph(var1.mockedType, var15, false, true);
         }
      } else {
         boolean var4 = this.handler.isExported(var1.mockedType);

         for(Iterator var16 = var1.interfaces.iterator(); var4 && var16.hasNext(); var4 = this.handler.isExported((Class)var16.next())) {
         }

         if (var4) {
            assertVisibility(var1.mockedType);
            var17 = var1.interfaces.iterator();

            while(var17.hasNext()) {
               assertVisibility((Class)var17.next());
            }
         } else {
            var15 = this.handler.injectionBase(var14, var12);
            assertVisibility(var1.mockedType);
            this.handler.adjustModuleGraph(var1.mockedType, var15, true, false);
            Iterator var9 = var1.interfaces.iterator();

            while(var9.hasNext()) {
               var20 = (Class)var9.next();
               assertVisibility(var20);
               this.handler.adjustModuleGraph(var20, var15, true, false);
            }
         }
      }

      if (GraalImageCode.getCurrent().isDefined() && var1.mockedType.isInterface()) {
         var15 = Object.class;
      } else {
         var15 = var1.mockedType;
      }

      Annotation[] var21;
      if (var1.stripAnnotations) {
         var21 = new Annotation[0];
      } else if (var1.mockedType.isInterface() && !var1.interfaces.isEmpty()) {
         var21 = new Annotation[0];
      } else {
         var21 = var1.mockedType.getAnnotations();
      }

      DynamicType.Builder var23 = this.byteBuddy.subclass(var15).name(var19).ignoreAlso(BytecodeGenerator$-CC.isGroovyMethod(false)).annotateType(var21);
      Object var26;
      if (GraalImageCode.getCurrent().isDefined()) {
         Set var22 = var1.interfaces;
         if (GraalImageCode.getCurrent().isDefined() && var1.mockedType.isInterface()) {
            var20 = var1.mockedType;
         } else {
            var20 = Void.TYPE;
         }

         var26 = sortedSerializable(var22, var20);
      } else {
         var26 = var1.interfaces;
      }

      DynamicType.Builder.MethodDefinition var24 = var23.implement((List)(new ArrayList((Collection)var26))).method(this.matcher).intercept(this.dispatcher).transform(Transformer.ForMethod.withModifiers(SynchronizationState.PLAIN));
      if (var1.stripAnnotations) {
         var26 = MethodAttributeAppender.NoOp.INSTANCE;
      } else {
         var26 = MethodAttributeAppender.ForInstrumentedMethod.INCLUDING_RECEIVER;
      }

      DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var25 = var24.attribute((MethodAttributeAppender.Factory)var26).serialVersionUid(42L).defineField("mockitoInterceptor", MockMethodInterceptor.class, new ModifierContributor.ForField[]{Visibility.PRIVATE}).implement(new Type[]{MockAccess.class}).intercept(FieldAccessor.ofBeanProperty()).method(ElementMatchers.isHashCode()).intercept(this.hashCode).method(ElementMatchers.isEquals()).intercept(this.equals);
      DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var27 = var25;
      if (var1.serializableMode == SerializableMode.ACROSS_CLASSLOADERS) {
         var27 = var25.implement(ByteBuddyCrossClassLoaderSerializationSupport.CrossClassLoaderSerializableMock.class).intercept(this.writeReplace);
      }

      var25 = var27;
      if (this.readReplace != null) {
         var25 = var27.defineMethod("readObject", (Type)Void.TYPE, (ModifierContributor.ForMethod[])(Visibility.PRIVATE)).withParameters(ObjectInputStream.class).throwing(ClassNotFoundException.class, IOException.class).intercept(this.readReplace);
      }

      if (!var19.startsWith("org.mockito.codegen.")) {
         var26 = var25;
         if (!(var14 instanceof MultipleParentClassLoader)) {
            return ((DynamicType.Builder)var26).make().load(var14, this.loader.resolveStrategy(var1.mockedType, var14, var3)).getLoaded();
         }
      }

      var26 = var25.ignoreAlso((ElementMatcher)ElementMatchers.isPackagePrivate().or(ElementMatchers.returns((ElementMatcher)ElementMatchers.isPackagePrivate())).or(ElementMatchers.hasParameters(ElementMatchers.whereAny(ElementMatchers.hasType(ElementMatchers.isPackagePrivate())))));
      return ((DynamicType.Builder)var26).make().load(var14, this.loader.resolveStrategy(var1.mockedType, var14, var3)).getLoaded();
   }

   public void mockClassConstruction(Class<?> var1) {
      throw new MockitoException("The subclass byte code generator cannot create construction mocks");
   }

   public void mockClassStatic(Class<?> var1) {
      throw new MockitoException("The subclass byte code generator cannot create static mocks");
   }
}
