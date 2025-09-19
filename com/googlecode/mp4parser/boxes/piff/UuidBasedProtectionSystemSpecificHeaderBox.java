package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.UUIDConverter;
import java.nio.ByteBuffer;
import java.util.UUID;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class UuidBasedProtectionSystemSpecificHeaderBox extends AbstractFullBox {
   public static byte[] USER_TYPE;
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   ProtectionSpecificHeader protectionSpecificHeader;
   UUID systemId;

   static {
      ajc$preClinit();
      USER_TYPE = new byte[]{-48, -118, 79, 24, 16, -13, 74, -126, -74, -56, 50, -40, -85, -95, -125, -45};
   }

   public UuidBasedProtectionSystemSpecificHeaderBox() {
      super("uuid", USER_TYPE);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("UuidBasedProtectionSystemSpecificHeaderBox.java", UuidBasedProtectionSystemSpecificHeaderBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSystemId", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "", "", "", "java.util.UUID"), 67);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSystemId", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "java.util.UUID", "systemId", "", "void"), 71);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSystemIdString", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "", "", "", "java.lang.String"), 75);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProtectionSpecificHeader", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "", "", "", "com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader"), 79);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProtectionSpecificHeaderString", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "", "", "", "java.lang.String"), 83);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setProtectionSpecificHeader", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "com.googlecode.mp4parser.boxes.piff.ProtectionSpecificHeader", "protectionSpecificHeader", "", "void"), 87);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.piff.UuidBasedProtectionSystemSpecificHeaderBox", "", "", "", "java.lang.String"), 92);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      byte[] var2 = new byte[16];
      var1.get(var2);
      this.systemId = UUIDConverter.convert(var2);
      CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.protectionSpecificHeader = ProtectionSpecificHeader.createFor(this.systemId, var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt64(var1, this.systemId.getMostSignificantBits());
      IsoTypeWriter.writeUInt64(var1, this.systemId.getLeastSignificantBits());
      ByteBuffer var2 = this.protectionSpecificHeader.getData();
      var2.rewind();
      IsoTypeWriter.writeUInt32(var1, (long)var2.limit());
      var1.put(var2);
   }

   protected long getContentSize() {
      return (long)(this.protectionSpecificHeader.getData().limit() + 24);
   }

   public ProtectionSpecificHeader getProtectionSpecificHeader() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.protectionSpecificHeader;
   }

   public String getProtectionSpecificHeaderString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.protectionSpecificHeader.toString();
   }

   public UUID getSystemId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.systemId;
   }

   public String getSystemIdString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.systemId.toString();
   }

   public byte[] getUserType() {
      return USER_TYPE;
   }

   public void setProtectionSpecificHeader(ProtectionSpecificHeader var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.protectionSpecificHeader = var1;
   }

   public void setSystemId(UUID var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.systemId = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("UuidBasedProtectionSystemSpecificHeaderBox");
      var2.append("{systemId=");
      var2.append(this.systemId.toString());
      var2.append(", dataSize=");
      var2.append(this.protectionSpecificHeader.getData().limit());
      var2.append('}');
      return var2.toString();
   }
}
