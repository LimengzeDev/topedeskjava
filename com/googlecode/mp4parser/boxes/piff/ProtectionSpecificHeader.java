package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.Hex;
import com.googlecode.mp4parser.contentprotection.GenericHeader;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public abstract class ProtectionSpecificHeader {
   protected static Map<UUID, Class<? extends ProtectionSpecificHeader>> uuidRegistry = new HashMap();

   public static ProtectionSpecificHeader createFor(UUID var0, ByteBuffer var1) {
      Class var5 = (Class)uuidRegistry.get(var0);
      ProtectionSpecificHeader var6;
      if (var5 != null) {
         try {
            var6 = (ProtectionSpecificHeader)var5.newInstance();
         } catch (InstantiationException var3) {
            throw new RuntimeException(var3);
         } catch (IllegalAccessException var4) {
            throw new RuntimeException(var4);
         }
      } else {
         var6 = null;
      }

      Object var2 = var6;
      if (var6 == null) {
         var2 = new GenericHeader();
      }

      ((ProtectionSpecificHeader)var2).parse(var1);
      return (ProtectionSpecificHeader)var2;
   }

   public boolean equals(Object var1) {
      throw new RuntimeException("somebody called equals on me but that's not supposed to happen.");
   }

   public abstract ByteBuffer getData();

   public abstract UUID getSystemId();

   public abstract void parse(ByteBuffer var1);

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("ProtectionSpecificHeader");
      var2.append("{data=");
      ByteBuffer var3 = this.getData().duplicate();
      var3.rewind();
      byte[] var1 = new byte[var3.limit()];
      var3.get(var1);
      var2.append(Hex.encodeHex(var1));
      var2.append('}');
      return var2.toString();
   }
}
