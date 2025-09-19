package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class KeywordsBox extends AbstractFullBox {
   public static final String TYPE = "kywd";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private String[] keywords;
   private String language;

   static {
      ajc$preClinit();
   }

   public KeywordsBox() {
      super("kywd");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("KeywordsBox.java", KeywordsBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "java.lang.String"), 40);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getKeywords", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "[Ljava.lang.String;"), 44);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguage", "com.coremedia.iso.boxes.KeywordsBox", "java.lang.String", "language", "", "void"), 48);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setKeywords", "com.coremedia.iso.boxes.KeywordsBox", "[Ljava.lang.String;", "keywords", "", "void"), 52);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.KeywordsBox", "", "", "", "java.lang.String"), 87);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.language = IsoTypeReader.readIso639(var1);
      int var3 = IsoTypeReader.readUInt8(var1);
      this.keywords = new String[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         IsoTypeReader.readUInt8(var1);
         this.keywords[var2] = IsoTypeReader.readString(var1);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeIso639(var1, this.language);
      IsoTypeWriter.writeUInt8(var1, this.keywords.length);
      String[] var4 = this.keywords;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var5 = var4[var2];
         IsoTypeWriter.writeUInt8(var1, Utf8.utf8StringLengthInBytes(var5) + 1);
         var1.put(Utf8.convert(var5));
      }

   }

   protected long getContentSize() {
      String[] var5 = this.keywords;
      int var2 = var5.length;
      long var3 = 7L;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3 += (long)(Utf8.utf8StringLengthInBytes(var5[var1]) + 1 + 1);
      }

      return var3;
   }

   public String[] getKeywords() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.keywords;
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public void setKeywords(String[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.keywords = var1;
   }

   public void setLanguage(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.language = var1;
   }

   public String toString() {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var2);
      StringBuffer var3 = new StringBuffer();
      var3.append("KeywordsBox[language=");
      var3.append(this.getLanguage());

      for(int var1 = 0; var1 < this.keywords.length; ++var1) {
         var3.append(";keyword");
         var3.append(var1);
         var3.append("=");
         var3.append(this.keywords[var1]);
      }

      var3.append("]");
      return var3.toString();
   }
}
