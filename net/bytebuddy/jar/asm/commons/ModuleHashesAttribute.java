package net.bytebuddy.jar.asm.commons;

import java.util.ArrayList;
import java.util.List;
import net.bytebuddy.jar.asm.Attribute;
import net.bytebuddy.jar.asm.ByteVector;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassWriter;
import net.bytebuddy.jar.asm.Label;

public final class ModuleHashesAttribute extends Attribute {
   public String algorithm;
   public List<byte[]> hashes;
   public List<String> modules;

   public ModuleHashesAttribute() {
      this((String)null, (List)null, (List)null);
   }

   public ModuleHashesAttribute(String var1, List<String> var2, List<byte[]> var3) {
      super("ModuleHashes");
      this.algorithm = var1;
      this.modules = var2;
      this.hashes = var3;
   }

   protected Attribute read(ClassReader var1, int var2, int var3, char[] var4, int var5, Label[] var6) {
      String var9 = var1.readUTF8(var2, var4);
      var2 += 2;
      int var7 = var1.readUnsignedShort(var2);
      var2 += 2;
      ArrayList var12 = new ArrayList(var7);
      ArrayList var10 = new ArrayList(var7);

      for(var3 = 0; var3 < var7; ++var3) {
         String var11 = var1.readModule(var2, var4);
         var2 += 2;
         var12.add(var11);
         int var8 = var1.readUnsignedShort(var2);
         var2 += 2;
         byte[] var13 = new byte[var8];

         for(var5 = 0; var5 < var8; ++var5) {
            var13[var5] = (byte)var1.readByte(var2);
            ++var2;
         }

         var10.add(var13);
      }

      return new ModuleHashesAttribute(var9, var12, var10);
   }

   protected ByteVector write(ClassWriter var1, byte[] var2, int var3, int var4, int var5) {
      ByteVector var8 = new ByteVector();
      var8.putShort(var1.newUTF8(this.algorithm));
      List var6 = this.modules;
      if (var6 == null) {
         var8.putShort(0);
      } else {
         var4 = var6.size();
         var8.putShort(var4);

         for(var3 = 0; var3 < var4; ++var3) {
            String var9 = (String)this.modules.get(var3);
            byte[] var7 = (byte[])this.hashes.get(var3);
            var8.putShort(var1.newModule(var9)).putShort(var7.length).putByteArray(var7, 0, var7.length);
         }
      }

      return var8;
   }
}
