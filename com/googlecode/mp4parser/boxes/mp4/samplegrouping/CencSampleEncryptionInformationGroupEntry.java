package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.util.UUIDConverter;
import java.nio.ByteBuffer;
import java.util.UUID;

public class CencSampleEncryptionInformationGroupEntry extends GroupEntry {
   public static final String TYPE = "seig";
   private boolean isEncrypted;
   private byte ivSize;
   private UUID kid;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         CencSampleEncryptionInformationGroupEntry var2 = (CencSampleEncryptionInformationGroupEntry)var1;
         if (this.isEncrypted != var2.isEncrypted) {
            return false;
         } else if (this.ivSize != var2.ivSize) {
            return false;
         } else {
            UUID var3 = this.kid;
            UUID var4 = var2.kid;
            if (var3 != null) {
               if (!var3.equals(var4)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      ByteBuffer var1 = ByteBuffer.allocate(20);
      IsoTypeWriter.writeUInt24(var1, this.isEncrypted);
      if (this.isEncrypted) {
         IsoTypeWriter.writeUInt8(var1, this.ivSize);
         var1.put(UUIDConverter.convert(this.kid));
      } else {
         var1.put(new byte[17]);
      }

      var1.rewind();
      return var1;
   }

   public byte getIvSize() {
      return this.ivSize;
   }

   public UUID getKid() {
      return this.kid;
   }

   public String getType() {
      return "seig";
   }

   public int hashCode() {
      byte var1;
      if (this.isEncrypted) {
         var1 = 7;
      } else {
         var1 = 19;
      }

      byte var3 = this.ivSize;
      UUID var4 = this.kid;
      int var2;
      if (var4 != null) {
         var2 = var4.hashCode();
      } else {
         var2 = 0;
      }

      return (var1 * 31 + var3) * 31 + var2;
   }

   public boolean isEncrypted() {
      return this.isEncrypted;
   }

   public void parse(ByteBuffer var1) {
      int var2 = IsoTypeReader.readUInt24(var1);
      boolean var3 = true;
      if (var2 != 1) {
         var3 = false;
      }

      this.isEncrypted = var3;
      this.ivSize = (byte)IsoTypeReader.readUInt8(var1);
      byte[] var4 = new byte[16];
      var1.get(var4);
      this.kid = UUIDConverter.convert(var4);
   }

   public void setEncrypted(boolean var1) {
      this.isEncrypted = var1;
   }

   public void setIvSize(int var1) {
      this.ivSize = (byte)var1;
   }

   public void setKid(UUID var1) {
      this.kid = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("CencSampleEncryptionInformationGroupEntry{isEncrypted=");
      var1.append(this.isEncrypted);
      var1.append(", ivSize=");
      var1.append(this.ivSize);
      var1.append(", kid=");
      var1.append(this.kid);
      var1.append('}');
      return var1.toString();
   }
}
