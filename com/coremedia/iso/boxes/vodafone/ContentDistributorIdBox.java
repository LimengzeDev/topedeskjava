package com.coremedia.iso.boxes.vodafone;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ContentDistributorIdBox extends AbstractFullBox {
   public static final String TYPE = "cdis";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private String contentDistributorId;
   private String language;

   static {
      ajc$preClinit();
   }

   public ContentDistributorIdBox() {
      super("cdis");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ContentDistributorIdBox.java", ContentDistributorIdBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.vodafone.ContentDistributorIdBox", "", "", "", "java.lang.String"), 40);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getContentDistributorId", "com.coremedia.iso.boxes.vodafone.ContentDistributorIdBox", "", "", "", "java.lang.String"), 44);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.vodafone.ContentDistributorIdBox", "", "", "", "java.lang.String"), 68);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.language = IsoTypeReader.readIso639(var1);
      this.contentDistributorId = IsoTypeReader.readString(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeIso639(var1, this.language);
      var1.put(Utf8.convert(this.contentDistributorId));
      var1.put((byte)0);
   }

   public String getContentDistributorId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.contentDistributorId;
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.contentDistributorId) + 2 + 5);
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("ContentDistributorIdBox[language=");
      var2.append(this.getLanguage());
      var2.append(";contentDistributorId=");
      var2.append(this.getContentDistributorId());
      var2.append("]");
      return var2.toString();
   }
}
