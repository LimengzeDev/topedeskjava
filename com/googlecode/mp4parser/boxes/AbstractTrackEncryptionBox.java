package com.googlecode.mp4parser.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.UUID;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public abstract class AbstractTrackEncryptionBox extends AbstractFullBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   int defaultAlgorithmId;
   int defaultIvSize;
   byte[] default_KID;

   static {
      ajc$preClinit();
   }

   protected AbstractTrackEncryptionBox(String var1) {
      super(var1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AbstractTrackEncryptionBox.java", AbstractTrackEncryptionBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultAlgorithmId", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", "int"), 24);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultAlgorithmId", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "int", "defaultAlgorithmId", "", "void"), 28);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultIvSize", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", "int"), 32);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultIvSize", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "int", "defaultIvSize", "", "void"), 36);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefault_KID", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", "java.util.UUID"), 40);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefault_KID", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "java.util.UUID", "uuid", "", "void"), 46);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "equals", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "java.lang.Object", "o", "", "boolean"), 76);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "hashCode", "com.googlecode.mp4parser.boxes.AbstractTrackEncryptionBox", "", "", "", "int"), 90);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.defaultAlgorithmId = IsoTypeReader.readUInt24(var1);
      this.defaultIvSize = IsoTypeReader.readUInt8(var1);
      byte[] var2 = new byte[16];
      this.default_KID = var2;
      var1.get(var2);
   }

   public boolean equals(Object var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_6, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         AbstractTrackEncryptionBox var3 = (AbstractTrackEncryptionBox)var1;
         if (this.defaultAlgorithmId != var3.defaultAlgorithmId) {
            return false;
         } else if (this.defaultIvSize != var3.defaultIvSize) {
            return false;
         } else {
            return Arrays.equals(this.default_KID, var3.default_KID);
         }
      } else {
         return false;
      }
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt24(var1, this.defaultAlgorithmId);
      IsoTypeWriter.writeUInt8(var1, this.defaultIvSize);
      var1.put(this.default_KID);
   }

   protected long getContentSize() {
      return 24L;
   }

   public int getDefaultAlgorithmId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultAlgorithmId;
   }

   public int getDefaultIvSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultIvSize;
   }

   public UUID getDefault_KID() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      ByteBuffer var2 = ByteBuffer.wrap(this.default_KID);
      var2.order(ByteOrder.BIG_ENDIAN);
      return new UUID(var2.getLong(), var2.getLong());
   }

   public int hashCode() {
      JoinPoint var4 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var4);
      int var2 = this.defaultAlgorithmId;
      int var3 = this.defaultIvSize;
      byte[] var5 = this.default_KID;
      int var1;
      if (var5 != null) {
         var1 = Arrays.hashCode(var5);
      } else {
         var1 = 0;
      }

      return (var2 * 31 + var3) * 31 + var1;
   }

   public void setDefaultAlgorithmId(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.defaultAlgorithmId = var1;
   }

   public void setDefaultIvSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.defaultIvSize = var1;
   }

   public void setDefault_KID(UUID var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      ByteBuffer var3 = ByteBuffer.wrap(new byte[16]);
      var3.putLong(var1.getMostSignificantBits());
      var3.putLong(var1.getLeastSignificantBits());
      this.default_KID = var3.array();
   }
}
