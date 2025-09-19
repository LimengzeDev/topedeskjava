package com.google.gson;

public enum LongSerializationPolicy {
   private static final LongSerializationPolicy[] $VALUES;
   DEFAULT,
   STRING;

   static {
      LongSerializationPolicy var1 = new LongSerializationPolicy("DEFAULT", 0) {
         public JsonElement serialize(Long var1) {
            return new JsonPrimitive(var1);
         }
      };
      DEFAULT = var1;
      LongSerializationPolicy var0 = new LongSerializationPolicy("STRING", 1) {
         public JsonElement serialize(Long var1) {
            return new JsonPrimitive(String.valueOf(var1));
         }
      };
      STRING = var0;
      $VALUES = new LongSerializationPolicy[]{var1, var0};
   }

   private LongSerializationPolicy() {
   }

   // $FF: synthetic method
   LongSerializationPolicy(Object var3) {
      this();
   }

   public abstract JsonElement serialize(Long var1);
}
