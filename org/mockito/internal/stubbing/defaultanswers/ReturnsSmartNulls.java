package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.mockito.Mockito;
import org.mockito.internal.creation.MockSettingsImpl;
import org.mockito.internal.creation.bytebuddy.MockAccess;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.ObjectMethodsGuru;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.invocation.Location;
import org.mockito.mock.MockCreationSettings;
import org.mockito.stubbing.Answer;

public class ReturnsSmartNulls implements Answer<Object>, Serializable {
   private static final long serialVersionUID = 7618312406617949441L;
   private final Answer<Object> delegate = new ReturnsMoreEmptyValues();

   public Object answer(InvocationOnMock var1) throws Throwable {
      Object var2 = this.delegate.answer(var1);
      return var2 != null ? var2 : RetrieveGenericsForDefaultAnswers.returnTypeForMockWithCorrectGenerics(var1, new RetrieveGenericsForDefaultAnswers.AnswerCallback(this, var1) {
         final ReturnsSmartNulls this$0;
         final InvocationOnMock val$invocation;

         {
            this.this$0 = var1;
            this.val$invocation = var2;
         }

         public Object apply(Class<?> var1) {
            if (var1 == null) {
               return null;
            } else {
               MockCreationSettings var3 = MockUtil.getMockSettings(this.val$invocation.getMock());
               ThrowsSmartNullPointer var2 = new ThrowsSmartNullPointer(this.val$invocation, LocationFactory.create());
               return Mockito.mock(var1, (new MockSettingsImpl()).defaultAnswer(var2).mockMaker(var3.getMockMaker()));
            }
         }
      });
   }

   private static class ThrowsSmartNullPointer implements Answer {
      private final Location location;
      private final InvocationOnMock unstubbedInvocation;

      ThrowsSmartNullPointer(InvocationOnMock var1, Location var2) {
         this.unstubbedInvocation = var1;
         this.location = var2;
      }

      private static boolean isMethodOf(Class<?> var0, Object var1, Method var2) {
         if (!var0.isInstance(var1)) {
            return false;
         } else {
            Method[] var6 = var0.getDeclaredMethods();
            int var4 = var6.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               Method var5 = var6[var3];
               if (var5.getName().equalsIgnoreCase(var2.getName()) && Arrays.equals(var5.getParameterTypes(), var2.getParameterTypes())) {
                  return true;
               }
            }

            return false;
         }
      }

      public Object answer(InvocationOnMock var1) throws Throwable {
         if (ObjectMethodsGuru.isToStringMethod(var1.getMethod())) {
            var1 = this.unstubbedInvocation;
            StringBuilder var2 = new StringBuilder();
            var2.append("SmartNull returned by this un-stubbed method call on a mock:\n");
            var2.append(var1);
            return var2.toString();
         } else if (isMethodOf(MockAccess.class, var1.getMock(), var1.getMethod())) {
            return var1.callRealMethod();
         } else {
            throw Reporter.smartNullPointerException(this.unstubbedInvocation.toString(), this.location);
         }
      }
   }
}
