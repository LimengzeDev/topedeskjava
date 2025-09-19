package org.mockito.internal.util.collections;

import org.mockito.internal.util.MockUtil;

public class HashCodeAndEqualsMockWrapper {
   private final Object mockInstance;

   public HashCodeAndEqualsMockWrapper(Object var1) {
      this.mockInstance = var1;
   }

   public static HashCodeAndEqualsMockWrapper of(Object var0) {
      return new HashCodeAndEqualsMockWrapper(var0);
   }

   private String typeInstanceString() {
      String var2 = this.mockInstance.getClass().getSimpleName();
      int var1 = System.identityHashCode(this.mockInstance);
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("(");
      var3.append(var1);
      var3.append(")");
      return var3.toString();
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof HashCodeAndEqualsMockWrapper)) {
         return false;
      } else {
         HashCodeAndEqualsMockWrapper var3 = (HashCodeAndEqualsMockWrapper)var1;
         if (this.mockInstance != var3.mockInstance) {
            var2 = false;
         }

         return var2;
      }
   }

   public Object get() {
      return this.mockInstance;
   }

   public int hashCode() {
      return System.identityHashCode(this.mockInstance);
   }

   public String toString() {
      Object var1;
      if (MockUtil.isMock(this.mockInstance)) {
         var1 = MockUtil.getMockName(this.mockInstance);
      } else {
         var1 = this.typeInstanceString();
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("HashCodeAndEqualsMockWrapper{mockInstance=");
      var2.append(var1);
      var2.append("}");
      return var2.toString();
   }
}
