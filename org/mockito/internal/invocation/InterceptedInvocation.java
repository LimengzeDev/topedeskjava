package org.mockito.internal.invocation;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.exceptions.VerificationAwareInvocation;
import org.mockito.internal.invocation.mockref.MockReference;
import org.mockito.internal.reporting.PrintSettings;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;
import org.mockito.invocation.StubInfo;

public class InterceptedInvocation implements Invocation, VerificationAwareInvocation {
   public static final RealMethod NO_OP = new RealMethod() {
      public Object invoke() throws Throwable {
         return null;
      }

      public boolean isInvokable() {
         return false;
      }
   };
   private static final long serialVersionUID = 475027563923510472L;
   private final Object[] arguments;
   private boolean isIgnoredForVerification;
   private final Location location;
   private final MockReference<Object> mockRef;
   private final MockitoMethod mockitoMethod;
   private final Object[] rawArguments;
   private final RealMethod realMethod;
   private final int sequenceNumber;
   private StubInfo stubInfo;
   private boolean verified;

   public InterceptedInvocation(MockReference<Object> var1, MockitoMethod var2, Object[] var3, RealMethod var4, Location var5, int var6) {
      this.mockRef = var1;
      this.mockitoMethod = var2;
      this.arguments = ArgumentsProcessor.expandArgs(var2, var3);
      this.rawArguments = var3;
      this.realMethod = var4;
      this.location = var5;
      this.sequenceNumber = var6;
   }

   private boolean equalArguments(Object[] var1) {
      return Arrays.equals(var1, this.arguments);
   }

   public Object callRealMethod() throws Throwable {
      if (this.realMethod.isInvokable()) {
         return this.realMethod.invoke();
      } else {
         throw Reporter.cannotCallAbstractRealMethod();
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof InterceptedInvocation;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         InterceptedInvocation var4 = (InterceptedInvocation)var1;
         var2 = var3;
         if (this.mockRef.get().equals(var4.mockRef.get())) {
            var2 = var3;
            if (this.mockitoMethod.equals(var4.mockitoMethod)) {
               var2 = var3;
               if (this.equalArguments(var4.arguments)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public <T> T getArgument(int var1) {
      return this.arguments[var1];
   }

   public <T> T getArgument(int var1, Class<T> var2) {
      return var2.cast(this.arguments[var1]);
   }

   public Object[] getArguments() {
      return this.arguments;
   }

   public List<ArgumentMatcher> getArgumentsAsMatchers() {
      return ArgumentsProcessor.argumentsToMatchers(this.getArguments());
   }

   public Location getLocation() {
      return this.location;
   }

   public Method getMethod() {
      return this.mockitoMethod.getJavaMethod();
   }

   public Object getMock() {
      return this.mockRef.get();
   }

   @Deprecated
   public MockReference<Object> getMockRef() {
      return this.mockRef;
   }

   @Deprecated
   public MockitoMethod getMockitoMethod() {
      return this.mockitoMethod;
   }

   public Object[] getRawArguments() {
      return this.rawArguments;
   }

   public Class<?> getRawReturnType() {
      return this.mockitoMethod.getReturnType();
   }

   @Deprecated
   public RealMethod getRealMethod() {
      return this.realMethod;
   }

   public int getSequenceNumber() {
      return this.sequenceNumber;
   }

   public int hashCode() {
      return 1;
   }

   public void ignoreForVerification() {
      this.isIgnoredForVerification = true;
   }

   public boolean isIgnoredForVerification() {
      return this.isIgnoredForVerification;
   }

   public boolean isVerified() {
      boolean var1;
      if (!this.verified && !this.isIgnoredForVerification) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void markStubbed(StubInfo var1) {
      this.stubInfo = var1;
   }

   public void markVerified() {
      this.verified = true;
   }

   public StubInfo stubInfo() {
      return this.stubInfo;
   }

   public String toString() {
      return (new PrintSettings()).print(this.getArgumentsAsMatchers(), this);
   }
}
