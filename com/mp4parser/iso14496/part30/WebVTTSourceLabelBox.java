package com.mp4parser.iso14496.part30;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class WebVTTSourceLabelBox extends AbstractBox {
   public static final String TYPE = "vlab";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   String sourceLabel = "";

   static {
      ajc$preClinit();
   }

   public WebVTTSourceLabelBox() {
      super("vlab");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("WebVTTSourceLabelBox.java", WebVTTSourceLabelBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSourceLabel", "com.mp4parser.iso14496.part30.WebVTTSourceLabelBox", "", "", "", "java.lang.String"), 37);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSourceLabel", "com.mp4parser.iso14496.part30.WebVTTSourceLabelBox", "java.lang.String", "sourceLabel", "", "void"), 41);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.sourceLabel = IsoTypeReader.readString(var1, var1.remaining());
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(Utf8.convert(this.sourceLabel));
   }

   protected long getContentSize() {
      return (long)Utf8.utf8StringLengthInBytes(this.sourceLabel);
   }

   public String getSourceLabel() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.sourceLabel;
   }

   public void setSourceLabel(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.sourceLabel = var1;
   }
}
