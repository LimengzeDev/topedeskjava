package org.mockito.internal.creation.bytebuddy;

import java.lang.reflect.Modifier;
import java.util.Optional;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.creation.instance.InstantiationException;
import org.mockito.creation.instance.Instantiator;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.util.Platform;
import org.mockito.internal.util.StringUtil;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockMaker;
import org.mockito.plugins.MockMaker$-CC;

public class SubclassByteBuddyMockMaker implements ClassCreatingMockMaker {
   private final BytecodeGenerator cachingMockBytecodeGenerator;

   public SubclassByteBuddyMockMaker() {
      this(new SubclassInjectionLoader());
   }

   public SubclassByteBuddyMockMaker(SubclassLoader var1) {
      this.cachingMockBytecodeGenerator = new TypeCachingBytecodeGenerator(new SubclassBytecodeGenerator(var1), false);
   }

   private static String describeClass(Class<?> var0) {
      String var3;
      if (var0 == null) {
         var3 = "null";
      } else {
         String var1 = var0.getCanonicalName();
         ClassLoader var4 = var0.getClassLoader();
         StringBuilder var2 = new StringBuilder();
         var2.append("'");
         var2.append(var1);
         var2.append("', loaded by classloader : '");
         var2.append(var4);
         var2.append("'");
         var3 = var2.toString();
      }

      return var3;
   }

   private static String describeClass(Object var0) {
      String var1;
      if (var0 == null) {
         var1 = "null";
      } else {
         var1 = describeClass(var0.getClass());
      }

      return var1;
   }

   private static <T> T ensureMockIsAssignableToMockedType(MockCreationSettings<T> var0, T var1) {
      return var0.getTypeToMock().cast(var1);
   }

   private <T> RuntimeException prettifyFailure(MockCreationSettings<T> var1, Exception var2) {
      if (!var1.getTypeToMock().isArray()) {
         StringBuilder var7;
         Class var8;
         if (Modifier.isPrivate(var1.getTypeToMock().getModifiers())) {
            var8 = var1.getTypeToMock();
            var7 = new StringBuilder();
            var7.append("Mockito cannot mock this class: ");
            var7.append(var8);
            var7.append(".");
            throw new MockitoException(StringUtil.join(var7.toString(), "Most likely it is due to mocking a private class that is not visible to Mockito", ""), var2);
         } else {
            var8 = var1.getTypeToMock();
            var7 = new StringBuilder();
            var7.append("Mockito cannot mock this class: ");
            var7.append(var8);
            var7.append(".");
            String var9 = var7.toString();
            String var4 = Platform.warnForVM("IBM J9 VM", "Early IBM virtual machine are known to have issues with Mockito, please upgrade to an up-to-date version.\n", "Hotspot", "");
            String var5 = Platform.describe();
            var7 = new StringBuilder();
            var7.append("Underlying exception : ");
            var7.append(var2);
            throw new MockitoException(StringUtil.join(var9, "", "Mockito can only mock non-private & non-final classes, but the root cause of this error might be different.", "Please check the full stacktrace to understand what the issue is.", "If you're still not sure why you're getting this error, please open an issue on GitHub.", "", var4, var5, "", var7.toString()), var2);
         }
      } else {
         Class var6 = var1.getTypeToMock();
         StringBuilder var3 = new StringBuilder();
         var3.append("Mockito cannot mock arrays: ");
         var3.append(var6);
         var3.append(".");
         throw new MockitoException(StringUtil.join(var3.toString(), ""), var2);
      }
   }

   public void clearAllCaches() {
      this.cachingMockBytecodeGenerator.clearAllCaches();
   }

   // $FF: synthetic method
   public MockMaker.ConstructionMockControl createConstructionMock(Class var1, Function var2, Function var3, MockedConstruction.MockInitializer var4) {
      return MockMaker$-CC.$default$createConstructionMock(this, var1, var2, var3, var4);
   }

   public <T> T createMock(MockCreationSettings<T> var1, MockHandler var2) {
      Class var5 = this.createMockType(var1);
      Instantiator var4 = Plugins.getInstantiatorProvider().getInstantiator(var1);

      ClassCastException var13;
      Object var14;
      label26: {
         try {
            label24: {
               try {
                  var14 = var4.newInstance(var5);
               } catch (ClassCastException var9) {
                  var13 = var9;
                  break label24;
               }

               try {
                  MockAccess var7 = (MockAccess)var14;
                  MockMethodInterceptor var19 = new MockMethodInterceptor(var2, var1);
                  var7.setMockitoInterceptor(var19);
                  Object var15 = ensureMockIsAssignableToMockedType(var1, var14);
                  return var15;
               } catch (ClassCastException var8) {
                  var13 = var8;
                  break label26;
               }
            }
         } catch (InstantiationException var10) {
            String var12 = var5.getSuperclass().getSimpleName();
            StringBuilder var3 = new StringBuilder();
            var3.append("Unable to create mock instance of type '");
            var3.append(var12);
            var3.append("'");
            throw new MockitoException(var3.toString(), var10);
         }

         var14 = null;
      }

      String var11 = describeClass(var1.getTypeToMock());
      StringBuilder var6 = new StringBuilder();
      var6.append("  class to mock : ");
      var6.append(var11);
      var11 = var6.toString();
      String var18 = describeClass(var5);
      var6 = new StringBuilder();
      var6.append("  created class : ");
      var6.append(var18);
      var18 = var6.toString();
      String var16 = describeClass(var14);
      var6 = new StringBuilder();
      var6.append("  proxy instance class : ");
      var6.append(var16);
      var16 = var6.toString();
      String var17 = var4.getClass().getSimpleName();
      var6 = new StringBuilder();
      var6.append("  instance creation by : ");
      var6.append(var17);
      throw new MockitoException(StringUtil.join("ClassCastException occurred while creating the mockito mock :", var11, var18, var16, var6.toString(), "", "You might experience classloading issues, please ask the mockito mailing-list.", ""), var13);
   }

   public <T> Class<? extends T> createMockType(MockCreationSettings<T> var1) {
      try {
         Class var2 = this.cachingMockBytecodeGenerator.mockClass(MockFeatures.withMockFeatures(var1.getTypeToMock(), var1.getExtraInterfaces(), var1.getSerializableMode(), var1.isStripAnnotations(), var1.getDefaultAnswer()));
         return var2;
      } catch (Exception var3) {
         throw this.prettifyFailure(var1, var3);
      }
   }

   // $FF: synthetic method
   public Optional createSpy(MockCreationSettings var1, MockHandler var2, Object var3) {
      return MockMaker$-CC.$default$createSpy(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public MockMaker.StaticMockControl createStaticMock(Class var1, MockCreationSettings var2, MockHandler var3) {
      return MockMaker$-CC.$default$createStaticMock(this, var1, var2, var3);
   }

   public MockHandler getHandler(Object var1) {
      return !(var1 instanceof MockAccess) ? null : ((MockAccess)var1).getMockitoInterceptor().getMockHandler();
   }

   public MockMaker.TypeMockability isTypeMockable(Class<?> var1) {
      return new MockMaker.TypeMockability(this, var1) {
         final SubclassByteBuddyMockMaker this$0;
         final Class val$type;

         {
            this.this$0 = var1;
            this.val$type = var2;
         }

         public boolean mockable() {
            boolean var1;
            if (!this.val$type.isPrimitive() && !Modifier.isFinal(this.val$type.getModifiers()) && !TypeSupport.INSTANCE.isSealed(this.val$type)) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public String nonMockableReason() {
            if (this.mockable()) {
               return "";
            } else if (this.val$type.isPrimitive()) {
               return "primitive type";
            } else if (Modifier.isFinal(this.val$type.getModifiers())) {
               return "final class";
            } else {
               return TypeSupport.INSTANCE.isSealed(this.val$type) ? "sealed class" : StringUtil.join("not handled type");
            }
         }
      };
   }

   public void resetMock(Object var1, MockHandler var2, MockCreationSettings var3) {
      ((MockAccess)var1).setMockitoInterceptor(new MockMethodInterceptor(var2, var3));
   }
}
