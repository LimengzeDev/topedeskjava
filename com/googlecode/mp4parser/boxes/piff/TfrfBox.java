package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TfrfBox extends AbstractFullBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   public List<Entry> entries = new ArrayList();

   static {
      ajc$preClinit();
   }

   public TfrfBox() {
      super("uuid");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TfrfBox.java", TfrfBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFragmentCount", "com.googlecode.mp4parser.boxes.piff.TfrfBox", "", "", "", "long"), 91);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.googlecode.mp4parser.boxes.piff.TfrfBox", "", "", "", "java.util.List"), 95);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.piff.TfrfBox", "", "", "", "java.lang.String"), 100);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      int var3 = IsoTypeReader.readUInt8(var1);

      for(int var2 = 0; var2 < var3; ++var2) {
         Entry var4 = new Entry(this);
         if (this.getVersion() == 1) {
            var4.fragmentAbsoluteTime = IsoTypeReader.readUInt64(var1);
            var4.fragmentAbsoluteDuration = IsoTypeReader.readUInt64(var1);
         } else {
            var4.fragmentAbsoluteTime = IsoTypeReader.readUInt32(var1);
            var4.fragmentAbsoluteDuration = IsoTypeReader.readUInt32(var1);
         }

         this.entries.add(var4);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt8(var1, this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         if (this.getVersion() == 1) {
            IsoTypeWriter.writeUInt64(var1, var3.fragmentAbsoluteTime);
            IsoTypeWriter.writeUInt64(var1, var3.fragmentAbsoluteDuration);
         } else {
            IsoTypeWriter.writeUInt32(var1, var3.fragmentAbsoluteTime);
            IsoTypeWriter.writeUInt32(var1, var3.fragmentAbsoluteDuration);
         }
      }

   }

   protected long getContentSize() {
      int var2 = this.entries.size();
      byte var1;
      if (this.getVersion() == 1) {
         var1 = 16;
      } else {
         var1 = 8;
      }

      return (long)(var2 * var1 + 5);
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public long getFragmentCount() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (long)this.entries.size();
   }

   public byte[] getUserType() {
      return new byte[]{-44, -128, 126, -14, -54, 57, 70, -107, -114, 84, 38, -53, -98, 70, -89, -97};
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("TfrfBox");
      var2.append("{entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public class Entry {
      long fragmentAbsoluteDuration;
      long fragmentAbsoluteTime;
      final TfrfBox this$0;

      public Entry(TfrfBox var1) {
         this.this$0 = var1;
      }

      public long getFragmentAbsoluteDuration() {
         return this.fragmentAbsoluteDuration;
      }

      public long getFragmentAbsoluteTime() {
         return this.fragmentAbsoluteTime;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Entry");
         var1.append("{fragmentAbsoluteTime=");
         var1.append(this.fragmentAbsoluteTime);
         var1.append(", fragmentAbsoluteDuration=");
         var1.append(this.fragmentAbsoluteDuration);
         var1.append('}');
         return var1.toString();
      }
   }
}
