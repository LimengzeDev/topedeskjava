package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class EditListBox extends AbstractFullBox {
   public static final String TYPE = "elst";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private List<Entry> entries = new LinkedList();

   static {
      ajc$preClinit();
   }

   public EditListBox() {
      super("elst");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("EditListBox.java", EditListBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.EditListBox", "", "", "", "java.util.List"), 68);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.EditListBox", "java.util.List", "entries", "", "void"), 72);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.EditListBox", "", "", "", "java.lang.String"), 108);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      int var3 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.entries = new LinkedList();

      for(int var2 = 0; var2 < var3; ++var2) {
         this.entries.add(new Entry(this, var1));
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         ((Entry)var2.next()).getContent(var1);
      }

   }

   protected long getContentSize() {
      int var1;
      if (this.getVersion() == 1) {
         var1 = this.entries.size() * 20;
      } else {
         var1 = this.entries.size() * 12;
      }

      return (long)var1 + 8L;
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("EditListBox{entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      EditListBox editListBox;
      private double mediaRate;
      private long mediaTime;
      private long segmentDuration;

      public Entry(EditListBox var1, long var2, long var4, double var6) {
         this.segmentDuration = var2;
         this.mediaTime = var4;
         this.mediaRate = var6;
         this.editListBox = var1;
      }

      public Entry(EditListBox var1, ByteBuffer var2) {
         if (var1.getVersion() == 1) {
            this.segmentDuration = IsoTypeReader.readUInt64(var2);
            this.mediaTime = var2.getLong();
            this.mediaRate = IsoTypeReader.readFixedPoint1616(var2);
         } else {
            this.segmentDuration = IsoTypeReader.readUInt32(var2);
            this.mediaTime = (long)var2.getInt();
            this.mediaRate = IsoTypeReader.readFixedPoint1616(var2);
         }

         this.editListBox = var1;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.mediaTime != var2.mediaTime) {
               return false;
            } else {
               return this.segmentDuration == var2.segmentDuration;
            }
         } else {
            return false;
         }
      }

      public void getContent(ByteBuffer var1) {
         if (this.editListBox.getVersion() == 1) {
            IsoTypeWriter.writeUInt64(var1, this.segmentDuration);
            var1.putLong(this.mediaTime);
         } else {
            IsoTypeWriter.writeUInt32(var1, (long)CastUtils.l2i(this.segmentDuration));
            var1.putInt(CastUtils.l2i(this.mediaTime));
         }

         IsoTypeWriter.writeFixedPoint1616(var1, this.mediaRate);
      }

      public double getMediaRate() {
         return this.mediaRate;
      }

      public long getMediaTime() {
         return this.mediaTime;
      }

      public long getSegmentDuration() {
         return this.segmentDuration;
      }

      public int hashCode() {
         long var2 = this.segmentDuration;
         int var1 = (int)(var2 ^ var2 >>> 32);
         var2 = this.mediaTime;
         return var1 * 31 + (int)(var2 ^ var2 >>> 32);
      }

      public void setMediaRate(double var1) {
         this.mediaRate = var1;
      }

      public void setMediaTime(long var1) {
         this.mediaTime = var1;
      }

      public void setSegmentDuration(long var1) {
         this.segmentDuration = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{segmentDuration=");
         var1.append(this.segmentDuration);
         var1.append(", mediaTime=");
         var1.append(this.mediaTime);
         var1.append(", mediaRate=");
         var1.append(this.mediaRate);
         var1.append('}');
         return var1.toString();
      }
   }
}
