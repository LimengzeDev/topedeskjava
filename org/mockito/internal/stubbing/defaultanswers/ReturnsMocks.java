package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import org.mockito.Mockito;
import org.mockito.internal.creation.MockSettingsImpl;
import org.mockito.internal.util.MockUtil;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.Answer;

public class ReturnsMocks implements Answer<Object>, Serializable {
   private static final long serialVersionUID = -6755257986994634579L;
   private final Answer<Object> delegate = new ReturnsMoreEmptyValues();

   public Object answer(InvocationOnMock var1) throws Throwable {
      Object var2 = this.delegate.answer(var1);
      return var2 != null ? var2 : RetrieveGenericsForDefaultAnswers.returnTypeForMockWithCorrectGenerics(var1, new RetrieveGenericsForDefaultAnswers.AnswerCallback(this, var1) {
         final ReturnsMocks this$0;
         final InvocationOnMock val$invocation;

         {
            this.this$0 = var1;
            this.val$invocation = var2;
         }

         public Object apply(Class<?> var1) {
            if (var1 == null) {
               return null;
            } else {
               MockCreationSettings var2 = MockUtil.getMockSettings(this.val$invocation.getMock());
               return Mockito.mock(var1, (new MockSettingsImpl()).defaultAnswer(this.this$0).mockMaker(var2.getMockMaker()));
            }
         }
      });
   }
}
