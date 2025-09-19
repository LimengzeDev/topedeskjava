package org.mockito.internal.util;

import java.io.Serializable;
import org.mockito.mock.MockName;

public class MockNameImpl implements MockName, Serializable {
   private static final long serialVersionUID = 8014974700844306925L;
   private boolean defaultName;
   private final String mockName;

   public MockNameImpl(String var1) {
      this.mockName = var1;
   }

   public MockNameImpl(String var1, Class<?> var2, boolean var3) {
      if (var1 == null) {
         if (var3) {
            var1 = toClassName(var2);
         } else {
            var1 = toInstanceName(var2);
         }

         this.mockName = var1;
         this.defaultName = true;
      } else {
         this.mockName = var1;
      }

   }

   private static String toClassName(Class<?> var0) {
      String var2 = var0.getSimpleName();
      String var1 = var2;
      if (var2.length() == 0) {
         String var3 = var0.getSuperclass().getSimpleName();
         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append("$");
         var1 = var5.toString();
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append(".class");
      return var4.toString();
   }

   private static String toInstanceName(Class<?> var0) {
      String var2 = var0.getSimpleName();
      String var1 = var2;
      if (var2.length() == 0) {
         var1 = var0.getSuperclass().getSimpleName();
      }

      String var3 = var1.substring(0, 1).toLowerCase();
      var1 = var1.substring(1);
      StringBuilder var4 = new StringBuilder();
      var4.append(var3);
      var4.append(var1);
      return var4.toString();
   }

   public boolean isDefault() {
      return this.defaultName;
   }

   public String toString() {
      return this.mockName;
   }
}
