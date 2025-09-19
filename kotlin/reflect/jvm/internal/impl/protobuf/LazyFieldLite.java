package kotlin.reflect.jvm.internal.impl.protobuf;

public class LazyFieldLite {
   private ByteString bytes;
   private ExtensionRegistryLite extensionRegistry;
   private volatile boolean isDirty;
   protected volatile MessageLite value;

   protected void ensureInitialized(MessageLite param1) {
      // $FF: Couldn't be decompiled
   }

   public int getSerializedSize() {
      return this.isDirty ? this.value.getSerializedSize() : this.bytes.size();
   }

   public MessageLite getValue(MessageLite var1) {
      this.ensureInitialized(var1);
      return this.value;
   }

   public MessageLite setValue(MessageLite var1) {
      MessageLite var2 = this.value;
      this.value = var1;
      this.bytes = null;
      this.isDirty = true;
      return var2;
   }
}
