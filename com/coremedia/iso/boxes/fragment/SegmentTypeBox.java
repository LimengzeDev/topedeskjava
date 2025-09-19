package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SegmentTypeBox extends AbstractBox {
   public static final String TYPE = "styp";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private List<String> compatibleBrands = Collections.emptyList();
   private String majorBrand;
   private long minorVersion;

   static {
      ajc$preClinit();
   }

   public SegmentTypeBox() {
      super("styp");
   }

   public SegmentTypeBox(String var1, long var2, List<String> var4) {
      super("styp");
      this.majorBrand = var1;
      this.minorVersion = var2;
      this.compatibleBrands = var4;
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SegmentTypeBox.java", SegmentTypeBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMajorBrand", "com.coremedia.iso.boxes.fragment.SegmentTypeBox", "", "", "", "java.lang.String"), 85);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMajorBrand", "com.coremedia.iso.boxes.fragment.SegmentTypeBox", "java.lang.String", "majorBrand", "", "void"), 94);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMinorVersion", "com.coremedia.iso.boxes.fragment.SegmentTypeBox", "long", "minorVersion", "", "void"), 103);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMinorVersion", "com.coremedia.iso.boxes.fragment.SegmentTypeBox", "", "", "", "long"), 113);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getCompatibleBrands", "com.coremedia.iso.boxes.fragment.SegmentTypeBox", "", "", "", "java.util.List"), 122);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setCompatibleBrands", "com.coremedia.iso.boxes.fragment.SegmentTypeBox", "java.util.List", "compatibleBrands", "", "void"), 126);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.majorBrand = IsoTypeReader.read4cc(var1);
      this.minorVersion = IsoTypeReader.readUInt32(var1);
      int var3 = var1.remaining() / 4;
      this.compatibleBrands = new LinkedList();

      for(int var2 = 0; var2 < var3; ++var2) {
         this.compatibleBrands.add(IsoTypeReader.read4cc(var1));
      }

   }

   public List<String> getCompatibleBrands() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.compatibleBrands;
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(IsoFile.fourCCtoBytes(this.majorBrand));
      IsoTypeWriter.writeUInt32(var1, this.minorVersion);
      Iterator var2 = this.compatibleBrands.iterator();

      while(var2.hasNext()) {
         var1.put(IsoFile.fourCCtoBytes((String)var2.next()));
      }

   }

   protected long getContentSize() {
      return (long)(this.compatibleBrands.size() * 4 + 8);
   }

   public String getMajorBrand() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.majorBrand;
   }

   public long getMinorVersion() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.minorVersion;
   }

   public void setCompatibleBrands(List<String> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.compatibleBrands = var1;
   }

   public void setMajorBrand(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.majorBrand = var1;
   }

   public void setMinorVersion(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_2, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.minorVersion = var1;
   }

   @DoNotParseDetail
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SegmentTypeBox[");
      var1.append("majorBrand=");
      var1.append(this.getMajorBrand());
      var1.append(";");
      var1.append("minorVersion=");
      var1.append(this.getMinorVersion());
      Iterator var3 = this.compatibleBrands.iterator();

      while(var3.hasNext()) {
         String var2 = (String)var3.next();
         var1.append(";");
         var1.append("compatibleBrand=");
         var1.append(var2);
      }

      var1.append("]");
      return var1.toString();
   }
}
