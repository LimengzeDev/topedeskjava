package com.googlecode.mp4parser.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class BaseLocationBox extends AbstractFullBox {
   public static final String TYPE = "bloc";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   String baseLocation = "";
   String purchaseLocation = "";

   static {
      ajc$preClinit();
   }

   public BaseLocationBox() {
      super("bloc");
   }

   public BaseLocationBox(String var1, String var2) {
      super("bloc");
      this.baseLocation = var1;
      this.purchaseLocation = var2;
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("BaseLocationBox.java", BaseLocationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBaseLocation", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "java.lang.String"), 44);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBaseLocation", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "java.lang.String", "baseLocation", "", "void"), 48);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getPurchaseLocation", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "java.lang.String"), 52);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setPurchaseLocation", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "java.lang.String", "purchaseLocation", "", "void"), 56);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "equals", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "java.lang.Object", "o", "", "boolean"), 86);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "hashCode", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "int"), 100);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.dece.BaseLocationBox", "", "", "", "java.lang.String"), 107);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      String var2 = IsoTypeReader.readString(var1);
      this.baseLocation = var2;
      var1.get(new byte[256 - Utf8.utf8StringLengthInBytes(var2) - 1]);
      var2 = IsoTypeReader.readString(var1);
      this.purchaseLocation = var2;
      var1.get(new byte[256 - Utf8.utf8StringLengthInBytes(var2) - 1]);
      var1.get(new byte[512]);
   }

   public boolean equals(Object var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         BaseLocationBox var3 = (BaseLocationBox)var1;
         String var5 = this.baseLocation;
         if (var5 != null) {
            if (!var5.equals(var3.baseLocation)) {
               return false;
            }
         } else if (var3.baseLocation != null) {
            return false;
         }

         var5 = this.purchaseLocation;
         String var4 = var3.purchaseLocation;
         if (var5 != null) {
            if (var5.equals(var4)) {
               return true;
            }
         } else if (var4 == null) {
            return true;
         }

         return false;
      } else {
         return false;
      }
   }

   public String getBaseLocation() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.baseLocation;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.put(Utf8.convert(this.baseLocation));
      var1.put(new byte[256 - Utf8.utf8StringLengthInBytes(this.baseLocation)]);
      var1.put(Utf8.convert(this.purchaseLocation));
      var1.put(new byte[256 - Utf8.utf8StringLengthInBytes(this.purchaseLocation)]);
      var1.put(new byte[512]);
   }

   protected long getContentSize() {
      return 1028L;
   }

   public String getPurchaseLocation() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.purchaseLocation;
   }

   public int hashCode() {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var3);
      String var4 = this.baseLocation;
      int var2 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.purchaseLocation;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 * 31 + var2;
   }

   public void setBaseLocation(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.baseLocation = var1;
   }

   public void setPurchaseLocation(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.purchaseLocation = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("BaseLocationBox{baseLocation='");
      var2.append(this.baseLocation);
      var2.append('\'');
      var2.append(", purchaseLocation='");
      var2.append(this.purchaseLocation);
      var2.append('\'');
      var2.append('}');
      return var2.toString();
   }
}
