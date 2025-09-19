package com.googlecode.mp4parser.boxes.mp4;

import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ESDescriptorBox extends AbstractDescriptorBox {
   public static final String TYPE = "esds";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;

   static {
      ajc$preClinit();
   }

   public ESDescriptorBox() {
      super("esds");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ESDescriptorBox.java", ESDescriptorBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEsDescriptor", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "", "", "", "com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor"), 35);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEsDescriptor", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor", "esDescriptor", "", "void"), 39);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "equals", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "java.lang.Object", "o", "", "boolean"), 44);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "hashCode", "com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox", "", "", "", "int"), 55);
   }

   public boolean equals(Object var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ESDescriptorBox var3 = (ESDescriptorBox)var1;
         if (this.data != null) {
            if (!this.data.equals(var3.data)) {
               return false;
            }
         } else if (var3.data != null) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      ESDescriptor var2 = this.getEsDescriptor();
      if (var2 != null) {
         var1.put((ByteBuffer)var2.serialize().rewind());
      } else {
         var1.put(this.data.duplicate());
      }

   }

   protected long getContentSize() {
      ESDescriptor var2 = this.getEsDescriptor();
      int var1;
      if (var2 != null) {
         var1 = var2.getSize();
      } else {
         var1 = this.data.remaining();
      }

      return (long)(var1 + 4);
   }

   public ESDescriptor getEsDescriptor() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return (ESDescriptor)super.getDescriptor();
   }

   public int hashCode() {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var2);
      int var1;
      if (this.data != null) {
         var1 = this.data.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void setEsDescriptor(ESDescriptor var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      super.setDescriptor(var1);
   }
}
