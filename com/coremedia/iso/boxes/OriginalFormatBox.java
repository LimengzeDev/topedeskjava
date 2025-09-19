package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class OriginalFormatBox extends AbstractBox {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE = "frma";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private String dataFormat = "    ";

   static {
      ajc$preClinit();
   }

   public OriginalFormatBox() {
      super("frma");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("OriginalFormatBox.java", OriginalFormatBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDataFormat", "com.coremedia.iso.boxes.OriginalFormatBox", "", "", "", "java.lang.String"), 42);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDataFormat", "com.coremedia.iso.boxes.OriginalFormatBox", "java.lang.String", "dataFormat", "", "void"), 47);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.OriginalFormatBox", "", "", "", "java.lang.String"), 67);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.dataFormat = IsoTypeReader.read4cc(var1);
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(IsoFile.fourCCtoBytes(this.dataFormat));
   }

   protected long getContentSize() {
      return 4L;
   }

   public String getDataFormat() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.dataFormat;
   }

   public void setDataFormat(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.dataFormat = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("OriginalFormatBox[dataFormat=");
      var2.append(this.getDataFormat());
      var2.append("]");
      return var2.toString();
   }
}
