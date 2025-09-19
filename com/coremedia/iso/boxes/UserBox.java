package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class UserBox extends AbstractBox {
   public static final String TYPE = "uuid";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   byte[] data;

   static {
      ajc$preClinit();
   }

   public UserBox(byte[] var1) {
      super("uuid", var1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("UserBox.java", UserBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.UserBox", "", "", "", "java.lang.String"), 40);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getData", "com.coremedia.iso.boxes.UserBox", "", "", "", "[B"), 47);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setData", "com.coremedia.iso.boxes.UserBox", "[B", "data", "", "void"), 51);
   }

   public void _parseDetails(ByteBuffer var1) {
      byte[] var2 = new byte[var1.remaining()];
      this.data = var2;
      var1.get(var2);
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(this.data);
   }

   protected long getContentSize() {
      return (long)this.data.length;
   }

   public byte[] getData() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.data;
   }

   public void setData(byte[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.data = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("UserBox[type=");
      var2.append(this.getType());
      var2.append(";userType=");
      var2.append(new String(this.getUserType()));
      var2.append(";contentLength=");
      var2.append(this.data.length);
      var2.append("]");
      return var2.toString();
   }
}
