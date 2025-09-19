package com.googlecode.mp4parser.boxes.mp4.samplegrouping;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.mp4parser.iso14496.part15.StepwiseTemporalLayerEntry;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.mp4parser.iso14496.part15.TemporalLayerSampleGroup;
import com.mp4parser.iso14496.part15.TemporalSubLayerSampleGroup;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SampleGroupDescriptionBox extends AbstractFullBox {
   public static final String TYPE = "sgpd";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private int defaultLength;
   private List<GroupEntry> groupEntries = new LinkedList();
   private String groupingType;

   static {
      ajc$preClinit();
   }

   public SampleGroupDescriptionBox() {
      super("sgpd");
      this.setVersion(1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SampleGroupDescriptionBox.java", SampleGroupDescriptionBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGroupingType", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "java.lang.String"), 57);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGroupingType", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "java.lang.String", "groupingType", "", "void"), 61);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultLength", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "int"), 153);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultLength", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "int", "defaultLength", "", "void"), 157);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGroupEntries", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "java.util.List"), 161);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGroupEntries", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "java.util.List", "groupEntries", "", "void"), 165);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "equals", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "java.lang.Object", "o", "", "boolean"), 170);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "hashCode", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "int"), 191);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.mp4.samplegrouping.SampleGroupDescriptionBox", "", "", "", "java.lang.String"), 199);
   }

   private GroupEntry parseGroupEntry(ByteBuffer var1, String var2) {
      Object var3;
      if ("roll".equals(var2)) {
         var3 = new RollRecoveryEntry();
      } else if ("rash".equals(var2)) {
         var3 = new RateShareEntry();
      } else if ("seig".equals(var2)) {
         var3 = new CencSampleEncryptionInformationGroupEntry();
      } else if ("rap ".equals(var2)) {
         var3 = new VisualRandomAccessEntry();
      } else if ("tele".equals(var2)) {
         var3 = new TemporalLevelEntry();
      } else if ("sync".equals(var2)) {
         var3 = new SyncSampleEntry();
      } else if ("tscl".equals(var2)) {
         var3 = new TemporalLayerSampleGroup();
      } else if ("tsas".equals(var2)) {
         var3 = new TemporalSubLayerSampleGroup();
      } else if ("stsa".equals(var2)) {
         var3 = new StepwiseTemporalLayerEntry();
      } else {
         var3 = new UnknownEntry(var2);
      }

      ((GroupEntry)var3).parse(var1);
      return (GroupEntry)var3;
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      if (this.getVersion() != 1) {
         throw new RuntimeException("SampleGroupDescriptionBox are only supported in version 1");
      } else {
         this.groupingType = IsoTypeReader.read4cc(var1);
         if (this.getVersion() == 1) {
            this.defaultLength = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
         }

         for(long var4 = IsoTypeReader.readUInt32(var1); var4 > 0L; --var4) {
            int var2 = this.defaultLength;
            if (this.getVersion() != 1) {
               throw new RuntimeException("This should be implemented");
            }

            if (this.defaultLength == 0) {
               var2 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
            }

            int var3 = var1.position();
            ByteBuffer var6 = var1.slice();
            var6.limit(var2);
            this.groupEntries.add(this.parseGroupEntry(var6, this.groupingType));
            var1.position(var3 + var2);
         }

      }
   }

   public boolean equals(Object var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_6, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         SampleGroupDescriptionBox var4 = (SampleGroupDescriptionBox)var1;
         if (this.defaultLength != var4.defaultLength) {
            return false;
         } else {
            List var3 = this.groupEntries;
            List var5 = var4.groupEntries;
            if (var3 != null) {
               if (!var3.equals(var5)) {
                  return false;
               }
            } else if (var5 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(IsoFile.fourCCtoBytes(this.groupingType));
      if (this.getVersion() == 1) {
         IsoTypeWriter.writeUInt32(var1, (long)this.defaultLength);
      }

      IsoTypeWriter.writeUInt32(var1, (long)this.groupEntries.size());

      GroupEntry var3;
      for(Iterator var2 = this.groupEntries.iterator(); var2.hasNext(); var1.put(var3.get())) {
         var3 = (GroupEntry)var2.next();
         if (this.getVersion() == 1 && this.defaultLength == 0) {
            IsoTypeWriter.writeUInt32(var1, (long)var3.get().limit());
         }
      }

   }

   protected long getContentSize() {
      long var1;
      if (this.getVersion() == 1) {
         var1 = 12L;
      } else {
         var1 = 8L;
      }

      var1 += 4L;

      long var3;
      GroupEntry var6;
      for(Iterator var5 = this.groupEntries.iterator(); var5.hasNext(); var1 = var3 + (long)var6.size()) {
         var6 = (GroupEntry)var5.next();
         var3 = var1;
         if (this.getVersion() == 1) {
            var3 = var1;
            if (this.defaultLength == 0) {
               var3 = var1 + 4L;
            }
         }
      }

      return var1;
   }

   public int getDefaultLength() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultLength;
   }

   public List<GroupEntry> getGroupEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.groupEntries;
   }

   public String getGroupingType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.groupingType;
   }

   public int hashCode() {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var3);
      int var2 = this.defaultLength;
      int var1 = 0;
      List var4 = this.groupEntries;
      if (var4 != null) {
         var1 = var4.hashCode();
      }

      return (var2 + 0) * 31 + var1;
   }

   public void setDefaultLength(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.defaultLength = var1;
   }

   public void setGroupEntries(List<GroupEntry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.groupEntries = var1;
   }

   public void setGroupingType(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.groupingType = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("SampleGroupDescriptionBox{groupingType='");
      String var3;
      if (this.groupEntries.size() > 0) {
         var3 = ((GroupEntry)this.groupEntries.get(0)).getType();
      } else {
         var3 = "????";
      }

      var2.append(var3);
      var2.append('\'');
      var2.append(", defaultLength=");
      var2.append(this.defaultLength);
      var2.append(", groupEntries=");
      var2.append(this.groupEntries);
      var2.append('}');
      return var2.toString();
   }
}
