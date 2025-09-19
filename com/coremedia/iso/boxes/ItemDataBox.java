package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ItemDataBox extends AbstractBox {
   public static final String TYPE = "idat";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   ByteBuffer data = ByteBuffer.allocate(0);

   static {
      ajc$preClinit();
   }

   public ItemDataBox() {
      super("idat");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ItemDataBox.java", ItemDataBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getData", "com.coremedia.iso.boxes.ItemDataBox", "", "", "", "java.nio.ByteBuffer"), 19);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setData", "com.coremedia.iso.boxes.ItemDataBox", "java.nio.ByteBuffer", "data", "", "void"), 23);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.data = var1.slice();
      var1.position(var1.position() + var1.remaining());
   }

   protected void getContent(ByteBuffer var1) {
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
}
