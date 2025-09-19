package org.mockito.internal.creation;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mockito.MockSettings;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.internal.debugging.VerboseMockInvocationLogger;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.Checks;
import org.mockito.internal.util.MockCreationValidator;
import org.mockito.internal.util.MockNameImpl;
import org.mockito.internal.util.collections.Sets;
import org.mockito.listeners.InvocationListener;
import org.mockito.listeners.StubbingLookupListener;
import org.mockito.listeners.VerificationStartedListener;
import org.mockito.mock.MockCreationSettings;
import org.mockito.mock.MockName;
import org.mockito.mock.SerializableMode;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

public class MockSettingsImpl<T> extends CreationSettings<T> implements MockSettings, MockCreationSettings<T> {
   private static final long serialVersionUID = 4475297236197939569L;
   private Object[] constructorArgs;
   private Object outerClassInstance;
   private boolean useConstructor;

   static <T> void addListeners(T[] var0, List<T> var1, String var2) {
      if (var0 != null) {
         if (var0.length != 0) {
            int var4 = var0.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               Object var5 = var0[var3];
               if (var5 == null) {
                  throw Reporter.methodDoesNotAcceptParameter(var2, "null listeners.");
               }

               var1.add(var5);
            }

         } else {
            throw Reporter.requiresAtLeastOneListener(var2);
         }
      } else {
         throw Reporter.methodDoesNotAcceptParameter(var2, "null vararg array.");
      }
   }

   private boolean invocationListenersContainsType(Class<?> var1) {
      Iterator var2 = this.invocationListeners.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!((InvocationListener)var2.next()).getClass().equals(var1));

      return true;
   }

   private static Set<Class<?>> prepareExtraInterfaces(CreationSettings var0) {
      HashSet var1 = new HashSet(var0.getExtraInterfaces());
      if (var0.isSerializable()) {
         var1.add(Serializable.class);
      }

      return var1;
   }

   private static <T> CreationSettings<T> validatedSettings(Class<T> var0, CreationSettings<T> var1) {
      MockCreationValidator var2 = new MockCreationValidator();
      var2.validateType(var0, var1.getMockMaker());
      var2.validateExtraInterfaces(var0, var1.getExtraInterfaces());
      var2.validateMockedType(var0, var1.getSpiedInstance());
      var2.validateConstructorUse(var1.isUsingConstructor(), var1.getSerializableMode());
      CreationSettings var3 = new CreationSettings(var1);
      var3.setMockName(new MockNameImpl(var1.getName(), var0, false));
      var3.setTypeToMock(var0);
      var3.setExtraInterfaces(prepareExtraInterfaces(var1));
      return var3;
   }

   private static <T> CreationSettings<T> validatedStaticSettings(Class<T> var0, CreationSettings<T> var1) {
      StringBuilder var3;
      if (!var0.isPrimitive()) {
         if (var1.getExtraInterfaces().isEmpty()) {
            if (var1.getSpiedInstance() == null) {
               CreationSettings var2 = new CreationSettings(var1);
               var2.setMockName(new MockNameImpl(var1.getName(), var0, true));
               var2.setTypeToMock(var0);
               return var2;
            } else {
               var3 = new StringBuilder();
               var3.append("Cannot specify spied instance for static mock of ");
               var3.append(var0);
               throw new MockitoException(var3.toString());
            }
         } else {
            var3 = new StringBuilder();
            var3.append("Cannot specify additional interfaces for static mock of ");
            var3.append(var0);
            throw new MockitoException(var3.toString());
         }
      } else {
         var3 = new StringBuilder();
         var3.append("Cannot create static mock of primitive type ");
         var3.append(var0);
         throw new MockitoException(var3.toString());
      }
   }

   public <T2> MockCreationSettings<T2> build(Class<T2> var1) {
      return validatedSettings(var1, this);
   }

   public <T2> MockCreationSettings<T2> buildStatic(Class<T2> var1) {
      return validatedStaticSettings(var1, this);
   }

   public MockSettings defaultAnswer(Answer var1) {
      this.defaultAnswer = var1;
      if (var1 != null) {
         return this;
      } else {
         throw Reporter.defaultAnswerDoesNotAcceptNullParameter();
      }
   }

   public MockSettings extraInterfaces(Class<?>... var1) {
      if (var1 != null && var1.length != 0) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Class var4 = var1[var2];
            if (var4 == null) {
               throw Reporter.extraInterfacesDoesNotAcceptNullParameters();
            }

            if (!var4.isInterface()) {
               throw Reporter.extraInterfacesAcceptsOnlyInterfaces(var4);
            }
         }

         this.extraInterfaces = Sets.newSet(var1);
         return this;
      } else {
         throw Reporter.extraInterfacesRequiresAtLeastOneInterface();
      }
   }

   public MockSettings genericTypeToMock(Type var1) {
      this.genericTypeToMock = var1;
      return this;
   }

   public Object[] getConstructorArgs() {
      if (this.outerClassInstance == null) {
         return this.constructorArgs;
      } else {
         ArrayList var1 = new ArrayList(this.constructorArgs.length + 1);
         var1.add(this.outerClassInstance);
         var1.addAll(Arrays.asList(this.constructorArgs));
         return var1.toArray(new Object[this.constructorArgs.length + 1]);
      }
   }

   public Answer<Object> getDefaultAnswer() {
      return this.defaultAnswer;
   }

   public Set<Class<?>> getExtraInterfaces() {
      return this.extraInterfaces;
   }

   public MockName getMockName() {
      return this.mockName;
   }

   public Object getOuterClassInstance() {
      return this.outerClassInstance;
   }

   public Object getSpiedInstance() {
      return this.spiedInstance;
   }

   public Class<T> getTypeToMock() {
      return this.typeToMock;
   }

   public boolean hasInvocationListeners() {
      return this.getInvocationListeners().isEmpty() ^ true;
   }

   public MockSettings invocationListeners(InvocationListener... var1) {
      addListeners(var1, this.invocationListeners, "invocationListeners");
      return this;
   }

   public boolean isStubOnly() {
      return this.stubOnly;
   }

   public boolean isUsingConstructor() {
      return this.useConstructor;
   }

   public MockSettings lenient() {
      this.strictness = Strictness.LENIENT;
      return this;
   }

   public MockSettings mockMaker(String var1) {
      this.mockMaker = var1;
      return this;
   }

   public MockSettings name(String var1) {
      this.name = var1;
      return this;
   }

   public MockSettings outerInstance(Object var1) {
      this.outerClassInstance = var1;
      return this;
   }

   public MockSettings serializable() {
      return this.serializable(SerializableMode.BASIC);
   }

   public MockSettings serializable(SerializableMode var1) {
      this.serializableMode = var1;
      return this;
   }

   public MockSettings spiedInstance(Object var1) {
      this.spiedInstance = var1;
      return this;
   }

   public MockSettings strictness(Strictness var1) {
      if (var1 != null) {
         this.strictness = var1;
         return this;
      } else {
         throw Reporter.strictnessDoesNotAcceptNullParameter();
      }
   }

   public MockSettingsImpl<T> stubOnly() {
      this.stubOnly = true;
      return this;
   }

   public MockSettings stubbingLookupListeners(StubbingLookupListener... var1) {
      addListeners(var1, this.stubbingLookupListeners, "stubbingLookupListeners");
      return this;
   }

   public MockSettings useConstructor(Object... var1) {
      Checks.checkNotNull(var1, "constructorArgs", "If you need to pass null, please cast it to the right type, e.g.: useConstructor((String) null)");
      this.useConstructor = true;
      this.constructorArgs = var1;
      return this;
   }

   public MockSettings verboseLogging() {
      if (!this.invocationListenersContainsType(VerboseMockInvocationLogger.class)) {
         this.invocationListeners(new VerboseMockInvocationLogger());
      }

      return this;
   }

   public MockSettings verificationStartedListeners(VerificationStartedListener... var1) {
      addListeners(var1, this.verificationStartedListeners, "verificationStartedListeners");
      return this;
   }

   public MockSettings withoutAnnotations() {
      this.stripAnnotations = true;
      return this;
   }
}
