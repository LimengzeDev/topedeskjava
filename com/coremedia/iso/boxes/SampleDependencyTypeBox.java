package com.coremedia.iso.boxes;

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

public class SampleDependencyTypeBox extends AbstractFullBox {
   public static final String TYPE = "sdtp";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private List<Entry> entries = new ArrayList();

   static {
      ajc$preClinit();
   }

   public SampleDependencyTypeBox() {
      super("sdtp");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SampleDependencyTypeBox.java", SampleDependencyTypeBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.SampleDependencyTypeBox", "", "", "", "java.util.List"), 139);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.SampleDependencyTypeBox", "java.util.List", "entries", "", "void"), 143);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.SampleDependencyTypeBox", "", "", "", "java.lang.String"), 148);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);

      while(var1.remaining() > 0) {
         this.entries.add(new Entry(IsoTypeReader.readUInt8(var1)));
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         IsoTypeWriter.writeUInt8(var1, ((Entry)var2.next()).value);
      }

   }

   protected long getContentSize() {
      return (long)(this.entries.size() + 4);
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
      StringBuilder var2 = new StringBuilder();
      var2.append("SampleDependencyTypeBox");
      var2.append("{entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      private int value;

      public Entry(int var1) {
         this.value = var1;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            return this.value == var2.value;
         } else {
            return false;
         }
      }

      public int getIsLeading() {
         return this.value >> 6 & 3;
      }

      public int getSampleDependsOn() {
         return this.value >> 4 & 3;
      }

      public int getSampleHasRedundancy() {
         return this.value & 3;
      }

      public int getSampleIsDependentOn() {
         return this.value >> 2 & 3;
      }

      public int hashCode() {
         return this.value;
      }

      public void setIsLeading(int var1) {
         this.value = (var1 & 3) << 6 | this.value & 63;
      }

      public void setSampleDependsOn(int var1) {
         this.value = (var1 & 3) << 4 | this.value & 207;
      }

      public void setSampleHasRedundancy(int var1) {
         this.value = var1 & 3 | this.value & 252;
      }

      public void setSampleIsDependentOn(int var1) {
         this.value = (var1 & 3) << 2 | this.value & 243;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{isLeading=");
         var1.append(this.getIsLeading());
         var1.append(", sampleDependsOn=");
         var1.append(this.getSampleDependsOn());
         var1.append(", sampleIsDependentOn=");
         var1.append(this.getSampleIsDependentOn());
         var1.append(", sampleHasRedundancy=");
         var1.append(this.getSampleHasRedundancy());
         var1.append('}');
         return var1.toString();
      }
   }
}
