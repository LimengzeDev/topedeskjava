package org.mockito;

import java.io.Serializable;
import java.lang.reflect.Type;
import org.mockito.listeners.InvocationListener;
import org.mockito.listeners.StubbingLookupListener;
import org.mockito.listeners.VerificationStartedListener;
import org.mockito.mock.MockCreationSettings;
import org.mockito.mock.SerializableMode;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

@NotExtensible
public interface MockSettings extends Serializable {
   <T> MockCreationSettings<T> build(Class<T> var1);

   <T> MockCreationSettings<T> buildStatic(Class<T> var1);

   MockSettings defaultAnswer(Answer var1);

   MockSettings extraInterfaces(Class<?>... var1);

   MockSettings genericTypeToMock(Type var1);

   MockSettings invocationListeners(InvocationListener... var1);

   @Deprecated
   MockSettings lenient();

   MockSettings mockMaker(String var1);

   MockSettings name(String var1);

   MockSettings outerInstance(Object var1);

   MockSettings serializable();

   MockSettings serializable(SerializableMode var1);

   MockSettings spiedInstance(Object var1);

   MockSettings strictness(Strictness var1);

   MockSettings stubOnly();

   MockSettings stubbingLookupListeners(StubbingLookupListener... var1);

   MockSettings useConstructor(Object... var1);

   MockSettings verboseLogging();

   MockSettings verificationStartedListeners(VerificationStartedListener... var1);

   MockSettings withoutAnnotations();
}
