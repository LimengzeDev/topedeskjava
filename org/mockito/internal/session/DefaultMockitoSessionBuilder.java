package org.mockito.internal.session;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mockito.MockitoSession;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.framework.DefaultMockitoSession;
import org.mockito.plugins.MockitoLogger;
import org.mockito.quality.Strictness;
import org.mockito.session.MockitoSessionBuilder;
import org.mockito.session.MockitoSessionLogger;

public class DefaultMockitoSessionBuilder implements MockitoSessionBuilder {
   private MockitoSessionLogger logger;
   private String name;
   private Strictness strictness;
   private final List<Object> testClassInstances = new ArrayList();

   public MockitoSessionBuilder initMocks(Object var1) {
      if (var1 != null) {
         this.testClassInstances.add(var1);
      }

      return this;
   }

   public MockitoSessionBuilder initMocks(Object... var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            this.initMocks(var1[var2]);
         }
      }

      return this;
   }

   public MockitoSessionBuilder logger(MockitoSessionLogger var1) {
      this.logger = var1;
      return this;
   }

   public MockitoSessionBuilder name(String var1) {
      this.name = var1;
      return this;
   }

   public MockitoSession startMocking() {
      String var1;
      Object var2;
      if (this.testClassInstances.isEmpty()) {
         List var3 = Collections.emptyList();
         String var4 = this.name;
         var2 = var3;
         var1 = var4;
         if (var4 == null) {
            var1 = "<Unnamed Session>";
            var2 = var3;
         }
      } else {
         var2 = new ArrayList(this.testClassInstances);
         List var5 = this.testClassInstances;
         Object var6 = var5.get(var5.size() - 1);
         var1 = this.name;
         if (var1 == null) {
            var1 = var6.getClass().getName();
         }
      }

      Strictness var8 = this.strictness;
      Strictness var7 = var8;
      if (var8 == null) {
         var7 = Strictness.STRICT_STUBS;
      }

      MockitoSessionLogger var9 = this.logger;
      Object var10;
      if (var9 == null) {
         var10 = Plugins.getMockitoLogger();
      } else {
         var10 = new MockitoLoggerAdapter(var9);
      }

      return new DefaultMockitoSession((List)var2, var1, var7, (MockitoLogger)var10);
   }

   public MockitoSessionBuilder strictness(Strictness var1) {
      this.strictness = var1;
      return this;
   }
}
