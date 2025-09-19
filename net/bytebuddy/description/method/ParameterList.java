package net.bytebuddy.description.method;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;

public interface ParameterList<T extends ParameterDescription> extends FilterableList<T, ParameterList<T>> {
   ParameterList<ParameterDescription.InDefinedShape> asDefined();

   ByteCodeElement.Token.TokenList<ParameterDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1);

   TypeList.Generic asTypeList();

   boolean hasExplicitMetaData();

   public abstract static class AbstractBase<S extends ParameterDescription> extends FilterableList.AbstractBase<S, ParameterList<S>> implements ParameterList<S> {
      public ParameterList<ParameterDescription.InDefinedShape> asDefined() {
         ArrayList var1 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            var1.add(((ParameterDescription)var2.next()).asDefined());
         }

         return new Explicit(var1);
      }

      public ByteCodeElement.Token.TokenList<ParameterDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var3 = this.iterator();

         while(var3.hasNext()) {
            var2.add(((ParameterDescription)var3.next()).asToken(var1));
         }

         return new ByteCodeElement.Token.TokenList(var2);
      }

      public TypeList.Generic asTypeList() {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var1 = this.iterator();

         while(var1.hasNext()) {
            var2.add(((ParameterDescription)var1.next()).getType());
         }

         return new TypeList.Generic.Explicit(var2);
      }

      public boolean hasExplicitMetaData() {
         Iterator var2 = this.iterator();

         ParameterDescription var1;
         do {
            if (!var2.hasNext()) {
               return true;
            }

            var1 = (ParameterDescription)var2.next();
         } while(var1.isNamed() && var1.hasModifiers());

         return false;
      }

      protected ParameterList<S> wrap(List<S> var1) {
         return new Explicit(var1);
      }
   }

   public static class Empty<S extends ParameterDescription> extends FilterableList.Empty<S, ParameterList<S>> implements ParameterList<S> {
      public ParameterList<ParameterDescription.InDefinedShape> asDefined() {
         return this;
      }

      public ByteCodeElement.Token.TokenList<ParameterDescription.Token> asTokenList(ElementMatcher<? super TypeDescription> var1) {
         return new ByteCodeElement.Token.TokenList(new ParameterDescription.Token[0]);
      }

      public TypeList.Generic asTypeList() {
         return new TypeList.Generic.Empty();
      }

      public boolean hasExplicitMetaData() {
         return true;
      }
   }

   public static class Explicit<S extends ParameterDescription> extends AbstractBase<S> {
      private final List<? extends S> parameterDescriptions;

      public Explicit(List<? extends S> var1) {
         this.parameterDescriptions = var1;
      }

      public Explicit(S... var1) {
         this(Arrays.asList(var1));
      }

      public S get(int var1) {
         return (ParameterDescription)this.parameterDescriptions.get(var1);
      }

      public int size() {
         return this.parameterDescriptions.size();
      }

      public static class ForTypes extends AbstractBase<ParameterDescription.InDefinedShape> {
         private final MethodDescription.InDefinedShape methodDescription;
         private final List<? extends TypeDefinition> typeDefinitions;

         public ForTypes(MethodDescription.InDefinedShape var1, List<? extends TypeDefinition> var2) {
            this.methodDescription = var1;
            this.typeDefinitions = var2;
         }

         public ForTypes(MethodDescription.InDefinedShape var1, TypeDefinition... var2) {
            this(var1, Arrays.asList(var2));
         }

         public ParameterDescription.InDefinedShape get(int var1) {
            int var3 = this.methodDescription.isStatic() ^ 1;

            for(int var2 = 0; var2 < var1; ++var2) {
               var3 += ((TypeDefinition)this.typeDefinitions.get(var2)).getStackSize().getSize();
            }

            return new ParameterDescription.Latent(this.methodDescription, ((TypeDefinition)this.typeDefinitions.get(var1)).asGenericType(), var1, var3);
         }

         public int size() {
            return this.typeDefinitions.size();
         }
      }
   }

   public abstract static class ForLoadedExecutable<T> extends AbstractBase<ParameterDescription.InDefinedShape> {
      private static final boolean ACCESS_CONTROLLER;
      protected static final Executable EXECUTABLE;
      protected final T executable;
      protected final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource;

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

         EXECUTABLE = (Executable)doPrivileged(JavaDispatcher.of(Executable.class));
      }

      protected ForLoadedExecutable(T var1, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var2) {
         this.executable = var1;
         this.parameterAnnotationSource = var2;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static ParameterList<ParameterDescription.InDefinedShape> of(Constructor<?> var0) {
         return of((Constructor)var0, new ParameterDescription.ForLoadedParameter.ParameterAnnotationSource.ForLoadedConstructor(var0));
      }

      public static ParameterList<ParameterDescription.InDefinedShape> of(Constructor<?> var0, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var1) {
         Object var2;
         if (EXECUTABLE.isInstance(var0)) {
            var2 = new OfConstructor(var0, var1);
         } else {
            var2 = new OfLegacyVmConstructor(var0, var1);
         }

         return (ParameterList)var2;
      }

      public static ParameterList<ParameterDescription.InDefinedShape> of(Method var0) {
         return of((Method)var0, new ParameterDescription.ForLoadedParameter.ParameterAnnotationSource.ForLoadedMethod(var0));
      }

      public static ParameterList<ParameterDescription.InDefinedShape> of(Method var0, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var1) {
         Object var2;
         if (EXECUTABLE.isInstance(var0)) {
            var2 = new OfMethod(var0, var1);
         } else {
            var2 = new OfLegacyVmMethod(var0, var1);
         }

         return (ParameterList)var2;
      }

      public int size() {
         return EXECUTABLE.getParameterCount(this.executable);
      }

      @JavaDispatcher.Proxied("java.lang.reflect.Executable")
      protected interface Executable {
         @JavaDispatcher.Proxied("getParameterCount")
         int getParameterCount(Object var1);

         @JavaDispatcher.Proxied("getParameters")
         Object[] getParameters(Object var1);

         @JavaDispatcher.Instance
         @JavaDispatcher.Proxied("isInstance")
         boolean isInstance(Object var1);
      }

      protected static class OfConstructor extends ForLoadedExecutable<Constructor<?>> {
         protected OfConstructor(Constructor<?> var1, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var2) {
            super(var1, var2);
         }

         public ParameterDescription.InDefinedShape get(int var1) {
            return new ParameterDescription.ForLoadedParameter.OfConstructor((Constructor)this.executable, var1, this.parameterAnnotationSource);
         }
      }

      protected static class OfLegacyVmConstructor extends AbstractBase<ParameterDescription.InDefinedShape> {
         private final Constructor<?> constructor;
         private final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource;
         private final Class<?>[] parameterType;

         protected OfLegacyVmConstructor(Constructor<?> var1, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var2) {
            this.constructor = var1;
            this.parameterType = var1.getParameterTypes();
            this.parameterAnnotationSource = var2;
         }

         public ParameterDescription.InDefinedShape get(int var1) {
            return new ParameterDescription.ForLoadedParameter.OfLegacyVmConstructor(this.constructor, var1, this.parameterType, this.parameterAnnotationSource);
         }

         public int size() {
            return this.parameterType.length;
         }
      }

      protected static class OfLegacyVmMethod extends AbstractBase<ParameterDescription.InDefinedShape> {
         private final Method method;
         private final ParameterDescription.ForLoadedParameter.ParameterAnnotationSource parameterAnnotationSource;
         private final Class<?>[] parameterType;

         protected OfLegacyVmMethod(Method var1, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var2) {
            this.method = var1;
            this.parameterType = var1.getParameterTypes();
            this.parameterAnnotationSource = var2;
         }

         public ParameterDescription.InDefinedShape get(int var1) {
            return new ParameterDescription.ForLoadedParameter.OfLegacyVmMethod(this.method, var1, this.parameterType, this.parameterAnnotationSource);
         }

         public int size() {
            return this.parameterType.length;
         }
      }

      protected static class OfMethod extends ForLoadedExecutable<Method> {
         protected OfMethod(Method var1, ParameterDescription.ForLoadedParameter.ParameterAnnotationSource var2) {
            super(var1, var2);
         }

         public ParameterDescription.InDefinedShape get(int var1) {
            return new ParameterDescription.ForLoadedParameter.OfMethod((Method)this.executable, var1, this.parameterAnnotationSource);
         }
      }
   }

   public static class ForTokens extends AbstractBase<ParameterDescription.InDefinedShape> {
      private final MethodDescription.InDefinedShape declaringMethod;
      private final List<? extends ParameterDescription.Token> tokens;

      public ForTokens(MethodDescription.InDefinedShape var1, List<? extends ParameterDescription.Token> var2) {
         this.declaringMethod = var1;
         this.tokens = var2;
      }

      public ParameterDescription.InDefinedShape get(int var1) {
         int var2 = this.declaringMethod.isStatic() ^ 1;

         for(Iterator var3 = this.tokens.subList(0, var1).iterator(); var3.hasNext(); var2 += ((ParameterDescription.Token)var3.next()).getType().getStackSize().getSize()) {
         }

         return new ParameterDescription.Latent(this.declaringMethod, (ParameterDescription.Token)this.tokens.get(var1), var1, var2);
      }

      public int size() {
         return this.tokens.size();
      }
   }

   public static class TypeSubstituting extends AbstractBase<ParameterDescription.InGenericShape> {
      private final MethodDescription.InGenericShape declaringMethod;
      private final List<? extends ParameterDescription> parameterDescriptions;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(MethodDescription.InGenericShape var1, List<? extends ParameterDescription> var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringMethod = var1;
         this.parameterDescriptions = var2;
         this.visitor = var3;
      }

      public ParameterDescription.InGenericShape get(int var1) {
         return new ParameterDescription.TypeSubstituting(this.declaringMethod, (ParameterDescription)this.parameterDescriptions.get(var1), this.visitor);
      }

      public int size() {
         return this.parameterDescriptions.size();
      }
   }
}
