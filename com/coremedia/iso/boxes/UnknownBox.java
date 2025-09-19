package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class UnknownBox extends AbstractBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   ByteBuffer data;

   static {
      ajc$preClinit();
   }

   public UnknownBox(String var1) {
      super(var1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("UnknownBox.java", UnknownBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getData", "com.coremedia.iso.boxes.UnknownBox", "", "", "", "java.nio.ByteBuffer"), 52);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setData", "com.coremedia.iso.boxes.UnknownBox", "java.nio.ByteBuffer", "data", "", "void"), 56);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.UnknownBox", "", "", "", "java.lang.String"), 61);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.data = var1;
      var1.position(var1.position() + var1.remaining());
   }

   protected void getContent(ByteBuffer var1) {
      this.data.rewind();
      var1.put(this.data);
   }

   protected long getContentSize() {
      return (long)this.data.limit();
   }

   public ByteBuffer getData() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.data;
   }

   public void setData(ByteBuffer var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.data = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder(String.valueOf(this.getClass().getName()));
      var2.append("[");
      var2.append(this.getType());
      var2.append("]@");
      var2.append(Integer.toHexString(this.hashCode()));
      return var2.toString();
   }
}
