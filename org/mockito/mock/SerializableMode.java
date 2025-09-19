package org.mockito.mock;

public enum SerializableMode {
   private static final SerializableMode[] $VALUES;
   ACROSS_CLASSLOADERS,
   BASIC,
   NONE;

   static {
      SerializableMode var2 = new SerializableMode("NONE", 0);
      NONE = var2;
      SerializableMode var0 = new SerializableMode("BASIC", 1);
      BASIC = var0;
      SerializableMode var1 = new SerializableMode("ACROSS_CLASSLOADERS", 2);
      ACROSS_CLASSLOADERS = var1;
      $VALUES = new SerializableMode[]{var2, var0, var1};
   }
}
