package com.google.protobuf;

import java.io.IOException;
import java.util.Objects;

public class LazyFieldLite {
   private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();
   private ByteString delayedBytes;
   private ExtensionRegistryLite extensionRegistry;
   private volatile ByteString memoizedBytes;
   protected volatile MessageLite value;

   public LazyFieldLite() {
   }

   public LazyFieldLite(ExtensionRegistryLite var1, ByteString var2) {
      checkArguments(var1, var2);
      this.extensionRegistry = var1;
      this.delayedBytes = var2;
   }

   private static void checkArguments(ExtensionRegistryLite var0, ByteString var1) {
      Objects.requireNonNull(var0, "found null ExtensionRegistry");
      Objects.requireNonNull(var1, "found null ByteString");
   }

   public static LazyFieldLite fromValue(MessageLite var0) {
      LazyFieldLite var1 = new LazyFieldLite();
      var1.setValue(var0);
      return var1;
   }

   private static MessageLite mergeValueAndBytes(MessageLite var0, ByteString var1, ExtensionRegistryLite var2) {
      MessageLite var4;
      try {
         var4 = var0.toBuilder().mergeFrom(var1, var2).build();
      } catch (InvalidProtocolBufferException var3) {
         return var0;
      }

      var0 = var4;
      return var0;
   }

   public void clear() {
      this.delayedBytes = null;
      this.value = null;
      this.memoizedBytes = null;
   }

   public boolean containsDefaultInstance() {
      boolean var1;
      label26: {
         if (this.memoizedBytes != ByteString.EMPTY) {
            if (this.value != null) {
               break label26;
            }

            ByteString var2 = this.delayedBytes;
            if (var2 != null && var2 != ByteString.EMPTY) {
               break label26;
            }
         }

         var1 = true;
         return var1;
      }

      var1 = false;
      return var1;
   }

   protected void ensureInitialized(MessageLite param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LazyFieldLite)) {
         return false;
      } else {
         LazyFieldLite var2 = (LazyFieldLite)var1;
         MessageLite var4 = this.value;
         MessageLite var3 = var2.value;
         if (var4 == null && var3 == null) {
            return this.toByteString().equals(var2.toByteString());
         } else if (var4 != null && var3 != null) {
            return var4.equals(var3);
         } else {
            return var4 != null ? var4.equals(var2.getValue(var4.getDefaultInstanceForType())) : this.getValue(var3.getDefaultInstanceForType()).equals(var3);
         }
      }
   }

   public int getSerializedSize() {
      if (this.memoizedBytes != null) {
         return this.memoizedBytes.size();
      } else {
         ByteString var1 = this.delayedBytes;
         if (var1 != null) {
            return var1.size();
         } else {
            return this.value != null ? this.value.getSerializedSize() : 0;
         }
      }
   }

   public MessageLite getValue(MessageLite var1) {
      this.ensureInitialized(var1);
      return this.value;
   }

   public int hashCode() {
      return 1;
   }

   public void merge(LazyFieldLite var1) {
      if (!var1.containsDefaultInstance()) {
         if (this.containsDefaultInstance()) {
            this.set(var1);
         } else {
            if (this.extensionRegistry == null) {
               this.extensionRegistry = var1.extensionRegistry;
            }

            ByteString var3 = this.delayedBytes;
            if (var3 != null) {
               ByteString var2 = var1.delayedBytes;
               if (var2 != null) {
                  this.delayedBytes = var3.concat(var2);
                  return;
               }
            }

            if (this.value == null && var1.value != null) {
               this.setValue(mergeValueAndBytes(var1.value, this.delayedBytes, this.extensionRegistry));
            } else if (this.value != null && var1.value == null) {
               this.setValue(mergeValueAndBytes(this.value, var1.delayedBytes, var1.extensionRegistry));
            } else {
               this.setValue(this.value.toBuilder().mergeFrom(var1.value).build());
            }
         }
      }
   }

   public void mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
      if (this.containsDefaultInstance()) {
         this.setByteString(var1.readBytes(), var2);
      } else {
         if (this.extensionRegistry == null) {
            this.extensionRegistry = var2;
         }

         ByteString var3 = this.delayedBytes;
         if (var3 != null) {
            this.setByteString(var3.concat(var1.readBytes()), this.extensionRegistry);
         } else {
            try {
               this.setValue(this.value.toBuilder().mergeFrom(var1, var2).build());
            } catch (InvalidProtocolBufferException var4) {
            }

         }
      }
   }

   public void set(LazyFieldLite var1) {
      this.delayedBytes = var1.delayedBytes;
      this.value = var1.value;
      this.memoizedBytes = var1.memoizedBytes;
      ExtensionRegistryLite var2 = var1.extensionRegistry;
      if (var2 != null) {
         this.extensionRegistry = var2;
      }

   }

   public void setByteString(ByteString var1, ExtensionRegistryLite var2) {
      checkArguments(var2, var1);
      this.delayedBytes = var1;
      this.extensionRegistry = var2;
      this.value = null;
      this.memoizedBytes = null;
   }

   public MessageLite setValue(MessageLite var1) {
      MessageLite var2 = this.value;
      this.delayedBytes = null;
      this.memoizedBytes = null;
      this.value = var1;
      return var2;
   }

   public ByteString toByteString() {
      if (this.memoizedBytes != null) {
         return this.memoizedBytes;
      } else {
         ByteString var1 = this.delayedBytes;
         if (var1 != null) {
            return var1;
         } else {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label327: {
               try {
                  if (this.memoizedBytes != null) {
                     var1 = this.memoizedBytes;
                     return var1;
                  }
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label327;
               }

               label330: {
                  try {
                     if (this.value == null) {
                        this.memoizedBytes = ByteString.EMPTY;
                        break label330;
                     }
                  } catch (Throwable var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label327;
                  }

                  try {
                     this.memoizedBytes = this.value.toByteString();
                  } catch (Throwable var29) {
                     var10000 = var29;
                     var10001 = false;
                     break label327;
                  }
               }

               label307:
               try {
                  var1 = this.memoizedBytes;
                  return var1;
               } catch (Throwable var28) {
                  var10000 = var28;
                  var10001 = false;
                  break label307;
               }
            }

            while(true) {
               Throwable var32 = var10000;

               try {
                  throw var32;
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  continue;
               }
            }
         }
      }
   }

   void writeTo(Writer var1, int var2) throws IOException {
      if (this.memoizedBytes != null) {
         var1.writeBytes(var2, this.memoizedBytes);
      } else {
         ByteString var3 = this.delayedBytes;
         if (var3 != null) {
            var1.writeBytes(var2, var3);
         } else if (this.value != null) {
            var1.writeMessage(var2, this.value);
         } else {
            var1.writeBytes(var2, ByteString.EMPTY);
         }
      }

   }
}
