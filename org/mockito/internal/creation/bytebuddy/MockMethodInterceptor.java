package org.mockito.internal.creation.bytebuddy;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;
import net.bytebuddy.implementation.bind.annotation.AllArguments;
import net.bytebuddy.implementation.bind.annotation.Argument;
import net.bytebuddy.implementation.bind.annotation.BindingPriority;
import net.bytebuddy.implementation.bind.annotation.FieldValue;
import net.bytebuddy.implementation.bind.annotation.Origin;
import net.bytebuddy.implementation.bind.annotation.RuntimeType;
import net.bytebuddy.implementation.bind.annotation.StubValue;
import net.bytebuddy.implementation.bind.annotation.SuperCall;
import net.bytebuddy.implementation.bind.annotation.This;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.invocation.DefaultInvocationFactory;
import org.mockito.internal.invocation.RealMethod;
import org.mockito.invocation.Location;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;

public class MockMethodInterceptor implements Serializable {
   private static final long serialVersionUID = 7152947254057253027L;
   final MockHandler handler;
   private final MockCreationSettings mockCreationSettings;
   private final ByteBuddyCrossClassLoaderSerializationSupport serializationSupport;
   private transient ThreadLocal<Object> weakReferenceHatch = new ThreadLocal();

   public MockMethodInterceptor(MockHandler var1, MockCreationSettings var2) {
      this.handler = var1;
      this.mockCreationSettings = var2;
      this.serializationSupport = new ByteBuddyCrossClassLoaderSerializationSupport();
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.weakReferenceHatch = new ThreadLocal();
   }

   Object doIntercept(Object var1, Method var2, Object[] var3, RealMethod var4) throws Throwable {
      return this.doIntercept(var1, var2, var3, var4, LocationFactory.create());
   }

   Object doIntercept(Object var1, Method var2, Object[] var3, RealMethod var4, Location var5) throws Throwable {
      this.weakReferenceHatch.set(var1);

      try {
         var1 = this.handler.handle(DefaultInvocationFactory.createInvocation(var1, var2, var3, var4, this.mockCreationSettings, var5));
      } finally {
         this.weakReferenceHatch.remove();
      }

      return var1;
   }

   public MockHandler getMockHandler() {
      return this.handler;
   }

   public ByteBuddyCrossClassLoaderSerializationSupport getSerializationSupport() {
      return this.serializationSupport;
   }

   public static class DispatcherDefaultingToRealMethod {
      @RuntimeType
      public static Object interceptAbstract(@This Object var0, @FieldValue("mockitoInterceptor") MockMethodInterceptor var1, @StubValue Object var2, @Origin Method var3, @AllArguments Object[] var4) throws Throwable {
         return var1 == null ? var2 : var1.doIntercept(var0, var3, var4, RealMethod.IsIllegal.INSTANCE);
      }

      @BindingPriority(2)
      @RuntimeType
      public static Object interceptSuperCallable(@This Object var0, @FieldValue("mockitoInterceptor") MockMethodInterceptor var1, @Origin Method var2, @AllArguments Object[] var3, @SuperCall(serializableProxy = true) Callable<?> var4) throws Throwable {
         return var1 == null ? var4.call() : var1.doIntercept(var0, var2, var3, new RealMethod.FromCallable(var4));
      }
   }

   public static class ForEquals {
      public static boolean doIdentityEquals(@This Object var0, @Argument(0) Object var1) {
         boolean var2;
         if (var0 == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static final class ForHashCode {
      private ForHashCode() {
      }

      public static int doIdentityHashCode(@This Object var0) {
         return System.identityHashCode(var0);
      }
   }

   public static final class ForWriteReplace {
      private ForWriteReplace() {
      }

      public static Object doWriteReplace(@This MockAccess var0) throws ObjectStreamException {
         return var0.getMockitoInterceptor().getSerializationSupport().writeReplace(var0);
      }
   }
}
