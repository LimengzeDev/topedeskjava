package org.mockito.internal.creation.bytebuddy;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.mockito.exceptions.base.MockitoSerializationIssue;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.StringUtil;
import org.mockito.mock.MockCreationSettings;
import org.mockito.mock.SerializableMode;
import org.mockito.plugins.MemberAccessor;

class ByteBuddyCrossClassLoaderSerializationSupport implements Serializable {
   private static final String MOCKITO_PROXY_MARKER = "ByteBuddyMockitoProxyMarker";
   private static final long serialVersionUID = 7411152578314420778L;
   private boolean instanceLocalCurrentlySerializingFlag = false;
   private final Lock mutex = new ReentrantLock();

   private boolean mockIsCurrentlyBeingReplaced() {
      return this.instanceLocalCurrentlySerializingFlag;
   }

   private void mockReplacementCompleted() {
      this.instanceLocalCurrentlySerializingFlag = false;
   }

   private void mockReplacementStarted() {
      this.instanceLocalCurrentlySerializingFlag = true;
   }

   public Object writeReplace(Object param1) throws ObjectStreamException {
      // $FF: Couldn't be decompiled
   }

   public interface CrossClassLoaderSerializableMock {
      Object writeReplace();
   }

   public static class CrossClassLoaderSerializationProxy implements Serializable {
      private static final long serialVersionUID = -7600267929109286514L;
      private final Set<Class<?>> extraInterfaces;
      private final byte[] serializedMock;
      private final Class<?> typeToMock;

      public CrossClassLoaderSerializationProxy(Object var1) throws IOException {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         MockitoMockObjectOutputStream var3 = new MockitoMockObjectOutputStream(var2);
         var3.writeObject(var1);
         var3.close();
         var2.close();
         MockCreationSettings var4 = MockUtil.getMockSettings(var1);
         this.serializedMock = var2.toByteArray();
         this.typeToMock = var4.getTypeToMock();
         this.extraInterfaces = var4.getExtraInterfaces();
      }

      private Object readResolve() throws ObjectStreamException {
         StringBuilder var2;
         String var3;
         try {
            ByteArrayInputStream var1 = new ByteArrayInputStream(this.serializedMock);
            MockitoMockObjectInputStream var8 = new MockitoMockObjectInputStream(var1, this.typeToMock, this.extraInterfaces);
            Object var9 = var8.readObject();
            var1.close();
            var8.close();
            return var9;
         } catch (IOException var5) {
            var3 = this.typeToMock.getCanonicalName();
            var2 = new StringBuilder();
            var2.append("Mockito mock cannot be deserialized to a mock of '");
            var2.append(var3);
            var2.append("'. The error was :");
            String var7 = var2.toString();
            var3 = var5.getMessage();
            StringBuilder var4 = new StringBuilder();
            var4.append("  ");
            var4.append(var3);
            throw new MockitoSerializationIssue(StringUtil.join(var7, var4.toString(), "If you are unsure what is the reason of this exception, feel free to open an issue on GitHub."), var5);
         } catch (ClassNotFoundException var6) {
            var3 = var6.getMessage();
            var2 = new StringBuilder();
            var2.append("  ");
            var2.append(var3);
            throw new MockitoSerializationIssue(StringUtil.join("A class couldn't be found while deserializing a Mockito mock, you should check your classpath. The error was :", var2.toString(), "If you are still unsure what is the reason of this exception, feel free to open an issue on GitHub."), var6);
         }
      }
   }

   public static class MockitoMockObjectInputStream extends ObjectInputStream {
      private final Set<Class<?>> extraInterfaces;
      private final Class<?> typeToMock;

      public MockitoMockObjectInputStream(InputStream var1, Class<?> var2, Set<Class<?>> var3) throws IOException {
         super(var1);
         this.typeToMock = var2;
         this.extraInterfaces = var3;
         this.enableResolveObject(true);
      }

      private void hackClassNameToMatchNewlyCreatedClass(ObjectStreamClass var1, Class<?> var2) throws ObjectStreamException {
         try {
            MemberAccessor var4 = Plugins.getMemberAccessor();
            Field var3 = var1.getClass().getDeclaredField("name");

            try {
               var4.set(var3, var1, var2.getCanonicalName());
            } catch (IllegalAccessException var5) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Access to ");
               var8.append(var3);
               var8.append(" was denied");
               MockitoSerializationIssue var7 = new MockitoSerializationIssue(var8.toString(), var5);
               throw var7;
            }
         } catch (NoSuchFieldException var6) {
            throw new MockitoSerializationIssue(StringUtil.join("Wow, the class 'ObjectStreamClass' in the JDK don't have the field 'name',", "this is definitely a bug in our code as it means the JDK team changed a few internal things.", "", "Please report an issue with the JDK used, a code sample and a link to download the JDK would be welcome."), var6);
         }
      }

      private boolean notMarkedAsAMockitoMock(Object var1) {
         return "ByteBuddyMockitoProxyMarker".equals(var1) ^ true;
      }

      protected Class<?> resolveClass(ObjectStreamClass var1) throws IOException, ClassNotFoundException {
         if (this.notMarkedAsAMockitoMock(this.readObject())) {
            return super.resolveClass(var1);
         } else {
            try {
               ClassCreatingMockMaker var2 = (ClassCreatingMockMaker)Plugins.getMockMaker();
               CreationSettings var7 = new CreationSettings();
               Class var6 = var2.createMockType(var7.setTypeToMock(this.typeToMock).setExtraInterfaces(this.extraInterfaces).setSerializableMode(SerializableMode.ACROSS_CLASSLOADERS));
               this.hackClassNameToMatchNewlyCreatedClass(var1, var6);
               return var6;
            } catch (ClassCastException var4) {
               Class var3 = Plugins.getMockMaker().getClass();
               StringBuilder var5 = new StringBuilder();
               var5.append("The mock maker in use was: ");
               var5.append(var3);
               throw new MockitoSerializationIssue(StringUtil.join("A Byte Buddy-generated mock cannot be deserialized into a non-Byte Buddy generated mock class", "", var5.toString()), var4);
            }
         }
      }
   }

   private static class MockitoMockObjectOutputStream extends ObjectOutputStream {
      private static final String NOTHING = "";

      public MockitoMockObjectOutputStream(ByteArrayOutputStream var1) throws IOException {
         super(var1);
      }

      private String mockitoProxyClassMarker(Class<?> var1) {
         return CrossClassLoaderSerializableMock.class.isAssignableFrom(var1) ? "ByteBuddyMockitoProxyMarker" : "";
      }

      protected void annotateClass(Class<?> var1) throws IOException {
         this.writeObject(this.mockitoProxyClassMarker(var1));
      }
   }
}
