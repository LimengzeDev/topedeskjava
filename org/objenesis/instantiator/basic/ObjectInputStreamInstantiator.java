package org.objenesis.instantiator.basic;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import org.objenesis.ObjenesisException;
import org.objenesis.instantiator.ObjectInstantiator;
import org.objenesis.instantiator.annotations.Instantiator;
import org.objenesis.instantiator.annotations.Typology;

@Instantiator(Typology.SERIALIZATION)
public class ObjectInputStreamInstantiator<T> implements ObjectInstantiator<T> {
   private final ObjectInputStream inputStream;

   public ObjectInputStreamInstantiator(Class<T> var1) {
      StringBuilder var2;
      if (Serializable.class.isAssignableFrom(var1)) {
         try {
            MockStream var5 = new MockStream(var1);
            ObjectInputStream var3 = new ObjectInputStream(var5);
            this.inputStream = var3;
         } catch (IOException var4) {
            var2 = new StringBuilder();
            var2.append("IOException: ");
            var2.append(var4.getMessage());
            throw new Error(var2.toString());
         }
      } else {
         var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" not serializable");
         throw new ObjenesisException(new NotSerializableException(var2.toString()));
      }
   }

   public T newInstance() {
      try {
         Object var5 = this.inputStream.readObject();
         return var5;
      } catch (ClassNotFoundException var3) {
         StringBuilder var1 = new StringBuilder();
         var1.append("ClassNotFoundException: ");
         var1.append(var3.getMessage());
         throw new Error(var1.toString());
      } catch (Exception var4) {
         throw new ObjenesisException(var4);
      }
   }

   private static class MockStream extends InputStream {
      private static byte[] HEADER;
      private static final int[] NEXT = new int[]{1, 2, 2};
      private static byte[] REPEATING_DATA;
      private final byte[][] buffers;
      private byte[] data;
      private int pointer = 0;
      private int sequence = 0;

      static {
         initialize();
      }

      public MockStream(Class<?> var1) {
         this.data = HEADER;
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         DataOutputStream var2 = new DataOutputStream(var3);

         try {
            var2.writeByte(115);
            var2.writeByte(114);
            var2.writeUTF(var1.getName());
            var2.writeLong(ObjectStreamClass.lookup(var1).getSerialVersionUID());
            var2.writeByte(2);
            var2.writeShort(0);
            var2.writeByte(120);
            var2.writeByte(112);
         } catch (IOException var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("IOException: ");
            var6.append(var4.getMessage());
            throw new Error(var6.toString());
         }

         byte[] var5 = var3.toByteArray();
         this.buffers = new byte[][]{HEADER, var5, REPEATING_DATA};
      }

      private void advanceBuffer() {
         this.pointer = 0;
         int var1 = NEXT[this.sequence];
         this.sequence = var1;
         this.data = this.buffers[var1];
      }

      private static void initialize() {
         try {
            ByteArrayOutputStream var1 = new ByteArrayOutputStream();
            DataOutputStream var3 = new DataOutputStream(var1);
            var3.writeShort(-21267);
            var3.writeShort(5);
            HEADER = var1.toByteArray();
            ByteArrayOutputStream var4 = new ByteArrayOutputStream();
            DataOutputStream var5 = new DataOutputStream(var4);
            var5.writeByte(115);
            var5.writeByte(113);
            var5.writeInt(8257536);
            REPEATING_DATA = var4.toByteArray();
         } catch (IOException var2) {
            StringBuilder var0 = new StringBuilder();
            var0.append("IOException: ");
            var0.append(var2.getMessage());
            throw new Error(var0.toString());
         }
      }

      public int available() {
         return Integer.MAX_VALUE;
      }

      public int read() {
         byte[] var3 = this.data;
         int var2 = this.pointer;
         int var1 = var2 + 1;
         this.pointer = var1;
         byte var4 = var3[var2];
         if (var1 >= var3.length) {
            this.advanceBuffer();
         }

         return var4;
      }

      public int read(byte[] var1, int var2, int var3) {
         int var6 = this.data.length - this.pointer;
         int var5 = var2;
         var2 = var3;

         for(int var4 = var6; var4 <= var2; var4 = this.data.length - this.pointer) {
            System.arraycopy(this.data, this.pointer, var1, var5, var4);
            var5 += var4;
            var2 -= var4;
            this.advanceBuffer();
         }

         if (var2 > 0) {
            System.arraycopy(this.data, this.pointer, var1, var5, var2);
            this.pointer += var2;
         }

         return var3;
      }
   }
}
