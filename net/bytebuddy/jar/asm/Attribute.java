package net.bytebuddy.jar.asm;

public class Attribute {
   private byte[] content;
   Attribute nextAttribute;
   public final String type;

   protected Attribute(String var1) {
      this.type = var1;
   }

   static int computeAttributesSize(SymbolTable var0, int var1, int var2) {
      byte var4;
      if ((var1 & 4096) != 0 && var0.getMajorVersion() < 49) {
         var0.addConstantUtf8("Synthetic");
         var4 = 6;
      } else {
         var4 = 0;
      }

      int var3 = var4;
      if (var2 != 0) {
         var0.addConstantUtf8("Signature");
         var3 = var4 + 8;
      }

      var2 = var3;
      if ((var1 & 131072) != 0) {
         var0.addConstantUtf8("Deprecated");
         var2 = var3 + 6;
      }

      return var2;
   }

   static void putAttributes(SymbolTable var0, int var1, int var2, ByteVector var3) {
      if ((var1 & 4096) != 0 && var0.getMajorVersion() < 49) {
         var3.putShort(var0.addConstantUtf8("Synthetic")).putInt(0);
      }

      if (var2 != 0) {
         var3.putShort(var0.addConstantUtf8("Signature")).putInt(2).putShort(var2);
      }

      if ((var1 & 131072) != 0) {
         var3.putShort(var0.addConstantUtf8("Deprecated")).putInt(0);
      }

   }

   final int computeAttributesSize(SymbolTable var1) {
      return this.computeAttributesSize(var1, (byte[])null, 0, -1, -1);
   }

   final int computeAttributesSize(SymbolTable var1, byte[] var2, int var3, int var4, int var5) {
      ClassWriter var8 = var1.classWriter;
      int var6 = 0;

      for(Attribute var7 = this; var7 != null; var7 = var7.nextAttribute) {
         var1.addConstantUtf8(var7.type);
         var6 += var7.write(var8, var2, var3, var4, var5).length + 6;
      }

      return var6;
   }

   final int getAttributeCount() {
      int var1 = 0;

      for(Attribute var2 = this; var2 != null; var2 = var2.nextAttribute) {
         ++var1;
      }

      return var1;
   }

   protected Label[] getLabels() {
      return new Label[0];
   }

   public boolean isCodeAttribute() {
      return false;
   }

   public boolean isUnknown() {
      return true;
   }

   final void putAttributes(SymbolTable var1, ByteVector var2) {
      this.putAttributes(var1, (byte[])null, 0, -1, -1, var2);
   }

   final void putAttributes(SymbolTable var1, byte[] var2, int var3, int var4, int var5, ByteVector var6) {
      ClassWriter var8 = var1.classWriter;

      for(Attribute var7 = this; var7 != null; var7 = var7.nextAttribute) {
         ByteVector var9 = var7.write(var8, var2, var3, var4, var5);
         var6.putShort(var1.addConstantUtf8(var7.type)).putInt(var9.length);
         var6.putByteArray(var9.data, 0, var9.length);
      }

   }

   protected Attribute read(ClassReader var1, int var2, int var3, char[] var4, int var5, Label[] var6) {
      Attribute var7 = new Attribute(this.type);
      var7.content = new byte[var3];
      System.arraycopy(var1.classFileBuffer, var2, var7.content, 0, var3);
      return var7;
   }

   protected ByteVector write(ClassWriter var1, byte[] var2, int var3, int var4, int var5) {
      return new ByteVector(this.content);
   }

   static final class Set {
      private static final int SIZE_INCREMENT = 6;
      private Attribute[] data = new Attribute[6];
      private int size;

      private void add(Attribute var1) {
         int var2 = this.size;
         Attribute[] var4 = this.data;
         Attribute[] var3;
         if (var2 >= var4.length) {
            var3 = new Attribute[var4.length + 6];
            System.arraycopy(var4, 0, var3, 0, var2);
            this.data = var3;
         }

         var3 = this.data;
         var2 = this.size++;
         var3[var2] = var1;
      }

      private boolean contains(Attribute var1) {
         for(int var2 = 0; var2 < this.size; ++var2) {
            if (this.data[var2].type.equals(var1.type)) {
               return true;
            }
         }

         return false;
      }

      void addAttributes(Attribute var1) {
         for(; var1 != null; var1 = var1.nextAttribute) {
            if (!this.contains(var1)) {
               this.add(var1);
            }
         }

      }

      Attribute[] toArray() {
         int var1 = this.size;
         Attribute[] var2 = new Attribute[var1];
         System.arraycopy(this.data, 0, var2, 0, var1);
         return var2;
      }
   }
}
