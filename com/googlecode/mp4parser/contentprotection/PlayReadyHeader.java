package com.googlecode.mp4parser.contentprotection;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class PlayReadyHeader extends ProtectionSpecificHeader {
   public static UUID PROTECTION_SYSTEM_ID = UUID.fromString("9A04F079-9840-4286-AB92-E65BE0885F95");
   private long length;
   private List<PlayReadyRecord> records;

   static {
      ProtectionSpecificHeader.uuidRegistry.put(PROTECTION_SYSTEM_ID, PlayReadyHeader.class);
   }

   public ByteBuffer getData() {
      Iterator var2 = this.records.iterator();

      int var1;
      for(var1 = 6; var2.hasNext(); var1 = var1 + 4 + ((PlayReadyRecord)var2.next()).getValue().rewind().limit()) {
      }

      ByteBuffer var4 = ByteBuffer.allocate(var1);
      IsoTypeWriter.writeUInt32BE(var4, (long)var1);
      IsoTypeWriter.writeUInt16BE(var4, this.records.size());
      var2 = this.records.iterator();

      while(var2.hasNext()) {
         PlayReadyRecord var3 = (PlayReadyRecord)var2.next();
         IsoTypeWriter.writeUInt16BE(var4, var3.type);
         IsoTypeWriter.writeUInt16BE(var4, var3.getValue().limit());
         var4.put(var3.getValue());
      }

      return var4;
   }

   public List<PlayReadyRecord> getRecords() {
      return Collections.unmodifiableList(this.records);
   }

   public UUID getSystemId() {
      return PROTECTION_SYSTEM_ID;
   }

   public void parse(ByteBuffer var1) {
      this.length = IsoTypeReader.readUInt32BE(var1);
      this.records = PlayReadyHeader.PlayReadyRecord.createFor(var1, IsoTypeReader.readUInt16BE(var1));
   }

   public void setRecords(List<PlayReadyRecord> var1) {
      this.records = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlayReadyHeader");
      var1.append("{length=");
      var1.append(this.length);
      var1.append(", recordCount=");
      var1.append(this.records.size());
      var1.append(", records=");
      var1.append(this.records);
      var1.append('}');
      return var1.toString();
   }

   public abstract static class PlayReadyRecord {
      int type;

      public PlayReadyRecord(int var1) {
         this.type = var1;
      }

      public static List<PlayReadyRecord> createFor(ByteBuffer var0, int var1) {
         ArrayList var6 = new ArrayList(var1);

         for(int var2 = 0; var2 < var1; ++var2) {
            int var3 = IsoTypeReader.readUInt16BE(var0);
            int var4 = IsoTypeReader.readUInt16BE(var0);
            Object var5;
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     var5 = new DefaulPlayReadyRecord(var3);
                  } else {
                     var5 = new EmeddedLicenseStore();
                  }
               } else {
                  var5 = new DefaulPlayReadyRecord(2);
               }
            } else {
               var5 = new RMHeader();
            }

            ((PlayReadyRecord)var5).parse((ByteBuffer)var0.slice().limit(var4));
            var0.position(var0.position() + var4);
            var6.add(var5);
         }

         return var6;
      }

      public abstract ByteBuffer getValue();

      public abstract void parse(ByteBuffer var1);

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("PlayReadyRecord");
         var1.append("{type=");
         var1.append(this.type);
         var1.append(", length=");
         var1.append(this.getValue().limit());
         var1.append('}');
         return var1.toString();
      }

      public static class DefaulPlayReadyRecord extends PlayReadyRecord {
         ByteBuffer value;

         public DefaulPlayReadyRecord(int var1) {
            super(var1);
         }

         public ByteBuffer getValue() {
            return this.value;
         }

         public void parse(ByteBuffer var1) {
            this.value = var1.duplicate();
         }
      }

      public static class EmeddedLicenseStore extends PlayReadyRecord {
         ByteBuffer value;

         public EmeddedLicenseStore() {
            super(3);
         }

         public ByteBuffer getValue() {
            return this.value;
         }

         public void parse(ByteBuffer var1) {
            this.value = var1.duplicate();
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("EmeddedLicenseStore");
            var1.append("{length=");
            var1.append(this.getValue().limit());
            var1.append('}');
            return var1.toString();
         }
      }

      public static class RMHeader extends PlayReadyRecord {
         String header;

         public RMHeader() {
            super(1);
         }

         public String getHeader() {
            return this.header;
         }

         public ByteBuffer getValue() {
            byte[] var1;
            try {
               var1 = this.header.getBytes("UTF-16LE");
            } catch (UnsupportedEncodingException var2) {
               throw new RuntimeException(var2);
            }

            return ByteBuffer.wrap(var1);
         }

         public void parse(ByteBuffer var1) {
            try {
               byte[] var2 = new byte[var1.slice().limit()];
               var1.get(var2);
               String var4 = new String(var2, "UTF-16LE");
               this.header = var4;
            } catch (UnsupportedEncodingException var3) {
               throw new RuntimeException(var3);
            }
         }

         public void setHeader(String var1) {
            this.header = var1;
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("RMHeader");
            var1.append("{length=");
            var1.append(this.getValue().limit());
            var1.append(", header='");
            var1.append(this.header);
            var1.append('\'');
            var1.append('}');
            return var1.toString();
         }
      }
   }
}
