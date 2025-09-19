package io.netty.handler.codec.serialization;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.StreamCorruptedException;

class CompactObjectInputStream extends ObjectInputStream {
   private final ClassResolver classResolver;

   CompactObjectInputStream(InputStream var1, ClassResolver var2) throws IOException {
      super(var1);
      this.classResolver = var2;
   }

   protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
      int var1 = this.read();
      if (var1 >= 0) {
         if (var1 != 0) {
            if (var1 == 1) {
               String var3 = this.readUTF();
               return ObjectStreamClass.lookupAny(this.classResolver.resolve(var3));
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unexpected class descriptor type: ");
               var2.append(var1);
               throw new StreamCorruptedException(var2.toString());
            }
         } else {
            return super.readClassDescriptor();
         }
      } else {
         throw new EOFException();
      }
   }

   protected void readStreamHeader() throws IOException {
      int var1 = this.readByte() & 255;
      if (var1 != 5) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unsupported version: ");
         var2.append(var1);
         throw new StreamCorruptedException(var2.toString());
      }
   }

   protected Class<?> resolveClass(ObjectStreamClass var1) throws IOException, ClassNotFoundException {
      Class var2;
      Class var4;
      try {
         var2 = this.classResolver.resolve(var1.getName());
      } catch (ClassNotFoundException var3) {
         var4 = super.resolveClass(var1);
         return var4;
      }

      var4 = var2;
      return var4;
   }
}
