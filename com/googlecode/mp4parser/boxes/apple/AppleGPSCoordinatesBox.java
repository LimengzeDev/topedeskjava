package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AppleGPSCoordinatesBox extends AbstractBox {
   private static final int DEFAULT_LANG = 5575;
   public static final String TYPE = "©xyz";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   String coords;
   int lang = 5575;

   static {
      ajc$preClinit();
   }

   public AppleGPSCoordinatesBox() {
      super("©xyz");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AppleGPSCoordinatesBox.java", AppleGPSCoordinatesBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getValue", "com.googlecode.mp4parser.boxes.apple.AppleGPSCoordinatesBox", "", "", "", "java.lang.String"), 22);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setValue", "com.googlecode.mp4parser.boxes.apple.AppleGPSCoordinatesBox", "java.lang.String", "iso6709String", "", "void"), 26);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.apple.AppleGPSCoordinatesBox", "", "", "", "java.lang.String"), 52);
   }

   protected void _parseDetails(ByteBuffer var1) {
      short var2 = var1.getShort();
      this.lang = var1.getShort();
      byte[] var3 = new byte[var2];
      var1.get(var3);
      this.coords = Utf8.convert(var3);
   }

   protected void getContent(ByteBuffer var1) {
      var1.putShort((short)this.coords.length());
      var1.putShort((short)this.lang);
      var1.put(Utf8.convert(this.coords));
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.coords) + 4);
   }

   public String getValue() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.coords;
   }

   public void setValue(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.lang = 5575;
      this.coords = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("AppleGPSCoordinatesBox[");
      var2.append(this.coords);
      var2.append("]");
      return var2.toString();
   }
}
