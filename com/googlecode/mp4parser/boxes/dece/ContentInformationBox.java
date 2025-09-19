package com.googlecode.mp4parser.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ContentInformationBox extends AbstractFullBox {
   public static final String TYPE = "cinf";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_13;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   Map<String, String> brandEntries = new LinkedHashMap();
   String codecs;
   Map<String, String> idEntries = new LinkedHashMap();
   String languages;
   String mimeSubtypeName;
   String profileLevelIdc;
   String protection;

   static {
      ajc$preClinit();
   }

   public ContentInformationBox() {
      super("cinf");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ContentInformationBox.java", ContentInformationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMimeSubtypeName", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"), 144);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMimeSubtypeName", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "mimeSubtypeName", "", "void"), 148);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBrandEntries", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.util.Map"), 184);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBrandEntries", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.util.Map", "brandEntries", "", "void"), 188);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getIdEntries", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.util.Map"), 192);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setIdEntries", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.util.Map", "idEntries", "", "void"), 196);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProfileLevelIdc", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"), 152);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setProfileLevelIdc", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "profileLevelIdc", "", "void"), 156);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getCodecs", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"), 160);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setCodecs", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "codecs", "", "void"), 164);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProtection", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"), 168);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setProtection", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "protection", "", "void"), 172);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguages", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "", "", "", "java.lang.String"), 176);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguages", "com.googlecode.mp4parser.boxes.dece.ContentInformationBox", "java.lang.String", "languages", "", "void"), 180);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.mimeSubtypeName = IsoTypeReader.readString(var1);
      this.profileLevelIdc = IsoTypeReader.readString(var1);
      this.codecs = IsoTypeReader.readString(var1);
      this.protection = IsoTypeReader.readString(var1);
      this.languages = IsoTypeReader.readString(var1);

      int var2;
      for(var2 = IsoTypeReader.readUInt8(var1); var2 > 0; --var2) {
         this.brandEntries.put(IsoTypeReader.readString(var1), IsoTypeReader.readString(var1));
      }

      for(var2 = IsoTypeReader.readUInt8(var1); var2 > 0; --var2) {
         this.idEntries.put(IsoTypeReader.readString(var1), IsoTypeReader.readString(var1));
      }

   }

   public Map<String, String> getBrandEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.brandEntries;
   }

   public String getCodecs() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.codecs;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeZeroTermUtf8String(var1, this.mimeSubtypeName);
      IsoTypeWriter.writeZeroTermUtf8String(var1, this.profileLevelIdc);
      IsoTypeWriter.writeZeroTermUtf8String(var1, this.codecs);
      IsoTypeWriter.writeZeroTermUtf8String(var1, this.protection);
      IsoTypeWriter.writeZeroTermUtf8String(var1, this.languages);
      IsoTypeWriter.writeUInt8(var1, this.brandEntries.size());
      Iterator var2 = this.brandEntries.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         IsoTypeWriter.writeZeroTermUtf8String(var1, (String)var3.getKey());
         IsoTypeWriter.writeZeroTermUtf8String(var1, (String)var3.getValue());
      }

      IsoTypeWriter.writeUInt8(var1, this.idEntries.size());
      Iterator var5 = this.idEntries.entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var4 = (Map.Entry)var5.next();
         IsoTypeWriter.writeZeroTermUtf8String(var1, (String)var4.getKey());
         IsoTypeWriter.writeZeroTermUtf8String(var1, (String)var4.getValue());
      }

   }

   protected long getContentSize() {
      long var1 = (long)(Utf8.utf8StringLengthInBytes(this.mimeSubtypeName) + 1) + 4L + (long)(Utf8.utf8StringLengthInBytes(this.profileLevelIdc) + 1) + (long)(Utf8.utf8StringLengthInBytes(this.codecs) + 1) + (long)(Utf8.utf8StringLengthInBytes(this.protection) + 1) + (long)(Utf8.utf8StringLengthInBytes(this.languages) + 1) + 1L;

      Map.Entry var3;
      Iterator var4;
      for(var4 = this.brandEntries.entrySet().iterator(); var4.hasNext(); var1 = var1 + (long)(Utf8.utf8StringLengthInBytes((String)var3.getKey()) + 1) + (long)(Utf8.utf8StringLengthInBytes((String)var3.getValue()) + 1)) {
         var3 = (Map.Entry)var4.next();
      }

      ++var1;

      for(var4 = this.idEntries.entrySet().iterator(); var4.hasNext(); var1 = var1 + (long)(Utf8.utf8StringLengthInBytes((String)var3.getKey()) + 1) + (long)(Utf8.utf8StringLengthInBytes((String)var3.getValue()) + 1)) {
         var3 = (Map.Entry)var4.next();
      }

      return var1;
   }

   public Map<String, String> getIdEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.idEntries;
   }

   public String getLanguages() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.languages;
   }

   public String getMimeSubtypeName() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.mimeSubtypeName;
   }

   public String getProfileLevelIdc() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.profileLevelIdc;
   }

   public String getProtection() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.protection;
   }

   public void setBrandEntries(Map<String, String> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.brandEntries = var1;
   }

   public void setCodecs(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.codecs = var1;
   }

   public void setIdEntries(Map<String, String> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_13, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.idEntries = var1;
   }

   public void setLanguages(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_9, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.languages = var1;
   }

   public void setMimeSubtypeName(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.mimeSubtypeName = var1;
   }

   public void setProfileLevelIdc(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.profileLevelIdc = var1;
   }

   public void setProtection(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.protection = var1;
   }

   public static class BrandEntry {
      String iso_brand;
      String version;

      public BrandEntry(String var1, String var2) {
         this.iso_brand = var1;
         this.version = var2;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            BrandEntry var3 = (BrandEntry)var1;
            String var2 = this.iso_brand;
            if (var2 != null) {
               if (!var2.equals(var3.iso_brand)) {
                  return false;
               }
            } else if (var3.iso_brand != null) {
               return false;
            }

            var2 = this.version;
            String var4 = var3.version;
            if (var2 != null) {
               if (var2.equals(var4)) {
                  return true;
               }
            } else if (var4 == null) {
               return true;
            }

            return false;
         } else {
            return false;
         }
      }

      public int hashCode() {
         String var3 = this.iso_brand;
         int var2 = 0;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         var3 = this.version;
         if (var3 != null) {
            var2 = var3.hashCode();
         }

         return var1 * 31 + var2;
      }
   }
}
