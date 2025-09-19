package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class DataEntryUrnBox extends AbstractFullBox {
   public static final String TYPE = "urn ";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private String location;
   private String name;

   static {
      ajc$preClinit();
   }

   public DataEntryUrnBox() {
      super("urn ");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("DataEntryUrnBox.java", DataEntryUrnBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getName", "com.coremedia.iso.boxes.DataEntryUrnBox", "", "", "", "java.lang.String"), 40);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLocation", "com.coremedia.iso.boxes.DataEntryUrnBox", "", "", "", "java.lang.String"), 44);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.DataEntryUrnBox", "", "", "", "java.lang.String"), 67);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.name = IsoTypeReader.readString(var1);
      this.location = IsoTypeReader.readString(var1);
   }

   protected void getContent(ByteBuffer var1) {
      var1.put(Utf8.convert(this.name));
      var1.put((byte)0);
      var1.put(Utf8.convert(this.location));
      var1.put((byte)0);
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.name) + 1 + Utf8.utf8StringLengthInBytes(this.location) + 1);
   }

   public String getLocation() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.location;
   }

   public String getName() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.name;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("DataEntryUrlBox[name=");
      var2.append(this.getName());
      var2.append(";location=");
      var2.append(this.getLocation());
      var2.append("]");
      return var2.toString();
   }
}
