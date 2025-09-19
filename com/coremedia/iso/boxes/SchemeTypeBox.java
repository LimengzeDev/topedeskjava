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

public class SchemeTypeBox extends AbstractFullBox {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE = "schm";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   String schemeType = "    ";
   String schemeUri = null;
   long schemeVersion;

   static {
      ajc$preClinit();
   }

   public SchemeTypeBox() {
      super("schm");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SchemeTypeBox.java", SchemeTypeBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSchemeType", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "java.lang.String"), 44);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSchemeVersion", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "long"), 48);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSchemeUri", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "java.lang.String"), 52);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSchemeType", "com.coremedia.iso.boxes.SchemeTypeBox", "java.lang.String", "schemeType", "", "void"), 56);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSchemeVersion", "com.coremedia.iso.boxes.SchemeTypeBox", "int", "schemeVersion", "", "void"), 61);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSchemeUri", "com.coremedia.iso.boxes.SchemeTypeBox", "java.lang.String", "schemeUri", "", "void"), 65);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.SchemeTypeBox", "", "", "", "java.lang.String"), 93);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.schemeType = IsoTypeReader.read4cc(var1);
      this.schemeVersion = IsoTypeReader.readUInt32(var1);
      if ((this.getFlags() & 1) == 1) {
         this.schemeUri = IsoTypeReader.readString(var1);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(IsoFile.fourCCtoBytes(this.schemeType));
      IsoTypeWriter.writeUInt32(var1, this.schemeVersion);
      if ((this.getFlags() & 1) == 1) {
         var1.put(Utf8.convert(this.schemeUri));
      }

   }

   protected long getContentSize() {
      int var1;
      if ((this.getFlags() & 1) == 1) {
         var1 = Utf8.utf8StringLengthInBytes(this.schemeUri) + 1;
      } else {
         var1 = 0;
      }

      return (long)(var1 + 12);
   }

   public String getSchemeType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.schemeType;
   }

   public String getSchemeUri() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.schemeUri;
   }

   public long getSchemeVersion() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.schemeVersion;
   }

   public void setSchemeType(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.schemeType = var1;
   }

   public void setSchemeUri(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.schemeUri = var1;
   }

   public void setSchemeVersion(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.schemeVersion = (long)var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("Schema Type Box[");
      var2.append("schemeUri=");
      var2.append(this.schemeUri);
      var2.append("; ");
      var2.append("schemeType=");
      var2.append(this.schemeType);
      var2.append("; ");
      var2.append("schemeVersion=");
      var2.append(this.schemeVersion);
      var2.append("; ");
      var2.append("]");
      return var2.toString();
   }
}
