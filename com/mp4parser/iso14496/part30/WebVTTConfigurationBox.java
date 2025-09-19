package com.mp4parser.iso14496.part30;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class WebVTTConfigurationBox extends AbstractBox {
   public static final String TYPE = "vttC";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   String config = "";

   static {
      ajc$preClinit();
   }

   public WebVTTConfigurationBox() {
      super("vttC");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("WebVTTConfigurationBox.java", WebVTTConfigurationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getConfig", "com.mp4parser.iso14496.part30.WebVTTConfigurationBox", "", "", "", "java.lang.String"), 36);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setConfig", "com.mp4parser.iso14496.part30.WebVTTConfigurationBox", "java.lang.String", "config", "", "void"), 40);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.config = IsoTypeReader.readString(var1, var1.remaining());
   }

   public String getConfig() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.config;
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(Utf8.convert(this.config));
   }

   protected long getContentSize() {
      return (long)Utf8.utf8StringLengthInBytes(this.config);
   }

   public void setConfig(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.config = var1;
   }
}
