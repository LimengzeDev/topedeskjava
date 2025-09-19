package org.mockito.internal.creation.settings;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.mockito.listeners.InvocationListener;
import org.mockito.listeners.StubbingLookupListener;
import org.mockito.listeners.VerificationStartedListener;
import org.mockito.mock.MockCreationSettings;
import org.mockito.mock.MockName;
import org.mockito.mock.SerializableMode;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

public class CreationSettings<T> implements MockCreationSettings<T>, Serializable {
   private static final long serialVersionUID = -6789800638070123629L;
   private Object[] constructorArgs;
   protected Answer<Object> defaultAnswer;
   protected Set<Class<?>> extraInterfaces = new LinkedHashSet();
   protected Type genericTypeToMock;
   protected List<InvocationListener> invocationListeners;
   protected String mockMaker;
   protected MockName mockName;
   protected String name;
   private Object outerClassInstance;
   protected SerializableMode serializableMode;
   protected Object spiedInstance;
   protected Strictness strictness;
   protected boolean stripAnnotations;
   protected boolean stubOnly;
   protected List<StubbingLookupListener> stubbingLookupListeners;
   protected Class<T> typeToMock;
   private boolean useConstructor;
   protected List<VerificationStartedListener> verificationStartedListeners;

   public CreationSettings() {
      this.serializableMode = SerializableMode.NONE;
      this.invocationListeners = new ArrayList();
      this.stubbingLookupListeners = new CopyOnWriteArrayList();
      this.verificationStartedListeners = new LinkedList();
      this.strictness = null;
   }

   public CreationSettings(CreationSettings var1) {
      this.serializableMode = SerializableMode.NONE;
      this.invocationListeners = new ArrayList();
      this.stubbingLookupListeners = new CopyOnWriteArrayList();
      this.verificationStartedListeners = new LinkedList();
      this.strictness = null;
      this.typeToMock = var1.typeToMock;
      this.genericTypeToMock = var1.genericTypeToMock;
      this.extraInterfaces = var1.extraInterfaces;
      this.name = var1.name;
      this.spiedInstance = var1.spiedInstance;
      this.defaultAnswer = var1.defaultAnswer;
      this.mockName = var1.mockName;
      this.serializableMode = var1.serializableMode;
      this.invocationListeners = var1.invocationListeners;
      this.stubbingLookupListeners = var1.stubbingLookupListeners;
      this.verificationStartedListeners = var1.verificationStartedListeners;
      this.stubOnly = var1.stubOnly;
      this.useConstructor = var1.isUsingConstructor();
      this.outerClassInstance = var1.getOuterClassInstance();
      this.constructorArgs = var1.getConstructorArgs();
      this.strictness = var1.strictness;
      this.stripAnnotations = var1.stripAnnotations;
      this.mockMaker = var1.mockMaker;
   }

   public Object[] getConstructorArgs() {
      return this.constructorArgs;
   }

   public Answer<Object> getDefaultAnswer() {
      return this.defaultAnswer;
   }

   public Set<Class<?>> getExtraInterfaces() {
      return this.extraInterfaces;
   }

   public Type getGenericTypeToMock() {
      return this.genericTypeToMock;
   }

   public List<InvocationListener> getInvocationListeners() {
      return this.invocationListeners;
   }

   public String getMockMaker() {
      return this.mockMaker;
   }

   public MockName getMockName() {
      return this.mockName;
   }

   public String getName() {
      return this.name;
   }

   public Object getOuterClassInstance() {
      return this.outerClassInstance;
   }

   public SerializableMode getSerializableMode() {
      return this.serializableMode;
   }

   public Object getSpiedInstance() {
      return this.spiedInstance;
   }

   public Strictness getStrictness() {
      return this.strictness;
   }

   public List<StubbingLookupListener> getStubbingLookupListeners() {
      return this.stubbingLookupListeners;
   }

   public Class<T> getTypeToMock() {
      return this.typeToMock;
   }

   public List<VerificationStartedListener> getVerificationStartedListeners() {
      return this.verificationStartedListeners;
   }

   public boolean isLenient() {
      boolean var1;
      if (this.strictness == Strictness.LENIENT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSerializable() {
      boolean var1;
      if (this.serializableMode != SerializableMode.NONE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStripAnnotations() {
      return this.stripAnnotations;
   }

   public boolean isStubOnly() {
      return this.stubOnly;
   }

   public boolean isUsingConstructor() {
      return this.useConstructor;
   }

   public CreationSettings<T> setExtraInterfaces(Set<Class<?>> var1) {
      this.extraInterfaces = var1;
      return this;
   }

   public CreationSettings<T> setGenericTypeToMock(Type var1) {
      this.genericTypeToMock = var1;
      return this;
   }

   public CreationSettings<T> setMockName(MockName var1) {
      this.mockName = var1;
      return this;
   }

   public CreationSettings<T> setSerializableMode(SerializableMode var1) {
      this.serializableMode = var1;
      return this;
   }

   public CreationSettings<T> setTypeToMock(Class<T> var1) {
      this.typeToMock = var1;
      return this;
   }
}
