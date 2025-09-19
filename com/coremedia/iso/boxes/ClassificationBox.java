package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ClassificationBox extends AbstractFullBox {
   public static final String TYPE = "clsf";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private String classificationEntity;
   private String classificationInfo;
   private int classificationTableIndex;
   private String language;

   static {
      ajc$preClinit();
   }

   public ClassificationBox() {
      super("clsf");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ClassificationBox.java", ClassificationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 44);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getClassificationEntity", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 48);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getClassificationTableIndex", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "int"), 52);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getClassificationInfo", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 56);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setClassificationEntity", "com.coremedia.iso.boxes.ClassificationBox", "java.lang.String", "classificationEntity", "", "void"), 60);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setClassificationTableIndex", "com.coremedia.iso.boxes.ClassificationBox", "int", "classificationTableIndex", "", "void"), 64);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguage", "com.coremedia.iso.boxes.ClassificationBox", "java.lang.String", "language", "", "void"), 68);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setClassificationInfo", "com.coremedia.iso.boxes.ClassificationBox", "java.lang.String", "classificationInfo", "", "void"), 72);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.ClassificationBox", "", "", "", "java.lang.String"), 101);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      byte[] var2 = new byte[4];
      var1.get(var2);
      this.classificationEntity = IsoFile.bytesToFourCC(var2);
      this.classificationTableIndex = IsoTypeReader.readUInt16(var1);
      this.language = IsoTypeReader.readIso639(var1);
      this.classificationInfo = IsoTypeReader.readString(var1);
   }

   public String getClassificationEntity() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.classificationEntity;
   }

   public String getClassificationInfo() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.classificationInfo;
   }

   public int getClassificationTableIndex() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.classificationTableIndex;
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(IsoFile.fourCCtoBytes(this.classificationEntity));
      IsoTypeWriter.writeUInt16(var1, this.classificationTableIndex);
      IsoTypeWriter.writeIso639(var1, this.language);
      var1.put(Utf8.convert(this.classificationInfo));
      var1.put((byte)0);
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.classificationInfo) + 8 + 1);
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public void setClassificationEntity(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.classificationEntity = var1;
   }

   public void setClassificationInfo(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.classificationInfo = var1;
   }

   public void setClassificationTableIndex(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.classificationTableIndex = var1;
   }

   public void setLanguage(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_6, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.language = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("ClassificationBox[language=");
      var2.append(this.getLanguage());
      var2.append("classificationEntity=");
      var2.append(this.getClassificationEntity());
      var2.append(";classificationTableIndex=");
      var2.append(this.getClassificationTableIndex());
      var2.append(";language=");
      var2.append(this.getLanguage());
      var2.append(";classificationInfo=");
      var2.append(this.getClassificationInfo());
      var2.append("]");
      return var2.toString();
   }
}
