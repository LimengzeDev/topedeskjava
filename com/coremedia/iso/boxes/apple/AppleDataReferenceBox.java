package com.coremedia.iso.boxes.apple;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AppleDataReferenceBox extends AbstractFullBox {
   public static final String TYPE = "rdrf";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private String dataReference;
   private int dataReferenceSize;
   private String dataReferenceType;

   static {
      ajc$preClinit();
   }

   public AppleDataReferenceBox() {
      super("rdrf");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AppleDataReferenceBox.java", AppleDataReferenceBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDataReferenceSize", "com.coremedia.iso.boxes.apple.AppleDataReferenceBox", "", "", "", "long"), 63);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDataReferenceType", "com.coremedia.iso.boxes.apple.AppleDataReferenceBox", "", "", "", "java.lang.String"), 67);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDataReference", "com.coremedia.iso.boxes.apple.AppleDataReferenceBox", "", "", "", "java.lang.String"), 71);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.dataReferenceType = IsoTypeReader.read4cc(var1);
      int var2 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.dataReferenceSize = var2;
      this.dataReference = IsoTypeReader.readString(var1, var2);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(IsoFile.fourCCtoBytes(this.dataReferenceType));
      IsoTypeWriter.writeUInt32(var1, (long)this.dataReferenceSize);
      var1.put(Utf8.convert(this.dataReference));
   }

   protected long getContentSize() {
      return (long)(this.dataReferenceSize + 12);
   }

   public String getDataReference() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.dataReference;
   }

   public long getDataReferenceSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (long)this.dataReferenceSize;
   }

   public String getDataReferenceType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.dataReferenceType;
   }
}
