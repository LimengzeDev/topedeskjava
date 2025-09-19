package org.mockito.internal.util.reflection;

public class FieldInitializationReport {
   private final Object fieldInstance;
   private final boolean wasInitialized;
   private final boolean wasInitializedUsingConstructorArgs;

   public FieldInitializationReport(Object var1, boolean var2, boolean var3) {
      this.fieldInstance = var1;
      this.wasInitialized = var2;
      this.wasInitializedUsingConstructorArgs = var3;
   }

   public Class<?> fieldClass() {
      Object var1 = this.fieldInstance;
      Class var2;
      if (var1 != null) {
         var2 = var1.getClass();
      } else {
         var2 = null;
      }

      return var2;
   }

   public Object fieldInstance() {
      return this.fieldInstance;
   }

   public boolean fieldWasInitialized() {
      return this.wasInitialized;
   }

   public boolean fieldWasInitializedUsingContructorArgs() {
      return this.wasInitializedUsingConstructorArgs;
   }
}
