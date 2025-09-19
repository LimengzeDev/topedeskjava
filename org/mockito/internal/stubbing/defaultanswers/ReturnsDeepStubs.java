package org.mockito.internal.stubbing.defaultanswers;

import java.io.IOException;
import java.io.Serializable;
import org.mockito.MockSettings;
import org.mockito.Mockito;
import org.mockito.internal.MockitoCore;
import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.internal.stubbing.InvocationContainerImpl;
import org.mockito.internal.stubbing.StubbedInvocationMatcher;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.reflection.GenericMetadataSupport;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.mock.MockCreationSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Answer;

public class ReturnsDeepStubs implements Answer<Object>, Serializable {
   private static final long serialVersionUID = -7105341425736035847L;

   private Object deepStub(InvocationOnMock var1, GenericMetadataSupport var2) throws Throwable {
      InvocationContainerImpl var4 = MockUtil.getInvocationContainer(var1.getMock());
      Answer var3 = var4.findStubbedAnswer();
      if (var3 != null) {
         return var3.answer(var1);
      } else {
         StubbedInvocationMatcher var5 = this.recordDeepStubAnswer(this.newDeepStubMock(var2, var1.getMock()), var4);
         var5.markStubUsed(var5.getInvocation());
         return var5.answer(var1);
      }
   }

   private static ReturnsEmptyValues delegate() {
      return ReturnsDeepStubs.LazyHolder.DELEGATE;
   }

   private static MockitoCore mockitoCore() {
      return ReturnsDeepStubs.LazyHolder.MOCKITO_CORE;
   }

   private Object newDeepStubMock(GenericMetadataSupport var1, Object var2) {
      MockCreationSettings var3 = MockUtil.getMockSettings(var2);
      return mockitoCore().mock(var1.rawType(), this.withSettingsUsing(var1, var3));
   }

   private MockSettings propagateSerializationSettings(MockSettings var1, MockCreationSettings var2) {
      return var1.serializable(var2.getSerializableMode());
   }

   private StubbedInvocationMatcher recordDeepStubAnswer(Object var1, InvocationContainerImpl var2) {
      return var2.addAnswer(new DeeplyStubbedAnswer(var1), false, (Strictness)null);
   }

   private ReturnsDeepStubs returnsDeepStubsAnswerUsing(GenericMetadataSupport var1) {
      return new ReturnsDeepStubsSerializationFallback(var1);
   }

   private MockSettings withSettingsUsing(GenericMetadataSupport var1, MockCreationSettings<?> var2) {
      MockSettings var3;
      if (var1.hasRawExtraInterfaces()) {
         var3 = Mockito.withSettings().extraInterfaces(var1.rawExtraInterfaces());
      } else {
         var3 = Mockito.withSettings();
      }

      return this.propagateSerializationSettings(var3, var2).defaultAnswer(this.returnsDeepStubsAnswerUsing(var1)).mockMaker(var2.getMockMaker());
   }

   protected GenericMetadataSupport actualParameterizedType(Object var1) {
      return GenericMetadataSupport.inferFrom(((CreationSettings)MockUtil.getMockHandler(var1).getMockSettings()).getTypeToMock());
   }

   public Object answer(InvocationOnMock var1) throws Throwable {
      GenericMetadataSupport var2 = this.actualParameterizedType(var1.getMock()).resolveGenericReturnType(var1.getMethod());
      MockCreationSettings var3 = MockUtil.getMockSettings(var1.getMock());
      Class var4 = var2.rawType();
      if (!MockUtil.typeMockabilityOf(var4, var3.getMockMaker()).mockable()) {
         return var1.getMethod().getReturnType().equals(var4) ? delegate().answer(var1) : delegate().returnValueFor(var4);
      } else {
         return var4.equals(Object.class) && !var2.hasRawExtraInterfaces() ? null : this.deepStub(var1, var2);
      }
   }

   private static class DeeplyStubbedAnswer implements Answer<Object>, Serializable {
      private final Object mock;

      DeeplyStubbedAnswer(Object var1) {
         this.mock = var1;
      }

      public Object answer(InvocationOnMock var1) throws Throwable {
         return this.mock;
      }
   }

   private static class LazyHolder {
      private static final ReturnsEmptyValues DELEGATE = new ReturnsEmptyValues();
      private static final MockitoCore MOCKITO_CORE = new MockitoCore();
   }

   private static class ReturnsDeepStubsSerializationFallback extends ReturnsDeepStubs implements Serializable {
      private final GenericMetadataSupport returnTypeGenericMetadata;

      public ReturnsDeepStubsSerializationFallback(GenericMetadataSupport var1) {
         this.returnTypeGenericMetadata = var1;
      }

      private Object writeReplace() throws IOException {
         return Mockito.RETURNS_DEEP_STUBS;
      }

      protected GenericMetadataSupport actualParameterizedType(Object var1) {
         return this.returnTypeGenericMetadata;
      }
   }
}
