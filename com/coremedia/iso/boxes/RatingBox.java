package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class RatingBox extends AbstractFullBox {
   public static final String TYPE = "rtng";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private String language;
   private String ratingCriteria;
   private String ratingEntity;
   private String ratingInfo;

   static {
      ajc$preClinit();
   }

   public RatingBox() {
      super("rtng");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("RatingBox.java", RatingBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setRatingEntity", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "ratingEntity", "", "void"), 46);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setRatingCriteria", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "ratingCriteria", "", "void"), 50);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguage", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "language", "", "void"), 54);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setRatingInfo", "com.coremedia.iso.boxes.RatingBox", "java.lang.String", "ratingInfo", "", "void"), 58);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 62);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getRatingEntity", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 73);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getRatingCriteria", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 83);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getRatingInfo", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 87);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.RatingBox", "", "", "", "java.lang.String"), 115);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.ratingEntity = IsoTypeReader.read4cc(var1);
      this.ratingCriteria = IsoTypeReader.read4cc(var1);
      this.language = IsoTypeReader.readIso639(var1);
      this.ratingInfo = IsoTypeReader.readString(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(IsoFile.fourCCtoBytes(this.ratingEntity));
      var1.put(IsoFile.fourCCtoBytes(this.ratingCriteria));
      IsoTypeWriter.writeIso639(var1, this.language);
      var1.put(Utf8.convert(this.ratingInfo));
      var1.put((byte)0);
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.ratingInfo) + 15);
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public String getRatingCriteria() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.ratingCriteria;
   }

   public String getRatingEntity() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.ratingEntity;
   }

   public String getRatingInfo() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.ratingInfo;
   }

   public void setLanguage(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.language = var1;
   }

   public void setRatingCriteria(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.ratingCriteria = var1;
   }

   public void setRatingEntity(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_0, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.ratingEntity = var1;
   }

   public void setRatingInfo(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.ratingInfo = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("RatingBox[language=");
      var2.append(this.getLanguage());
      var2.append("ratingEntity=");
      var2.append(this.getRatingEntity());
      var2.append(";ratingCriteria=");
      var2.append(this.getRatingCriteria());
      var2.append(";language=");
      var2.append(this.getLanguage());
      var2.append(";ratingInfo=");
      var2.append(this.getRatingInfo());
      var2.append("]");
      return var2.toString();
   }
}
