package org.mockito.internal.invocation;

import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import org.mockito.internal.creation.DelegatingMethod;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.invocation.mockref.MockWeakReference;
import org.mockito.internal.progress.SequenceNumber;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.InvocationFactory;
import org.mockito.invocation.Location;
import org.mockito.mock.MockCreationSettings;

public class DefaultInvocationFactory implements InvocationFactory {
   private static InterceptedInvocation createInvocation(Object var0, Method var1, Object[] var2, RealMethod var3, MockCreationSettings var4) {
      return createInvocation(var0, var1, var2, var3, var4, LocationFactory.create());
   }

   public static InterceptedInvocation createInvocation(Object var0, Method var1, Object[] var2, RealMethod var3, MockCreationSettings var4, Location var5) {
      return new InterceptedInvocation(new MockWeakReference(var0), createMockitoMethod(var1, var4), var2, var3, var5, SequenceNumber.next());
   }

   private Invocation createInvocation(Object var1, MockCreationSettings var2, Method var3, RealMethod var4, Object[] var5) {
      return createInvocation(var1, var3, var5, var4, var2);
   }

   private static MockitoMethod createMockitoMethod(Method var0, MockCreationSettings var1) {
      return (MockitoMethod)(var1.isSerializable() ? new SerializableMethod(var0) : new DelegatingMethod(var0));
   }

   public Invocation createInvocation(Object var1, MockCreationSettings var2, Method var3, Callable var4, Object... var5) {
      return this.createInvocation(var1, (MockCreationSettings)var2, (Method)var3, (RealMethod)(new RealMethod.FromCallable(var4)), (Object[])var5);
   }

   public Invocation createInvocation(Object var1, MockCreationSettings var2, Method var3, InvocationFactory.RealMethodBehavior var4, Object... var5) {
      return this.createInvocation(var1, (MockCreationSettings)var2, (Method)var3, (RealMethod)(new RealMethod.FromBehavior(var4)), (Object[])var5);
   }
}
