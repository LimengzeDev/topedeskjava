package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AlbumBox extends AbstractFullBox {
   public static final String TYPE = "albm";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private String albumTitle;
   private String language;
   private int trackNumber;

   static {
      ajc$preClinit();
   }

   public AlbumBox() {
      super("albm");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AlbumBox.java", AlbumBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "java.lang.String"), 51);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAlbumTitle", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "java.lang.String"), 55);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTrackNumber", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "int"), 59);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguage", "com.coremedia.iso.boxes.AlbumBox", "java.lang.String", "language", "", "void"), 63);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAlbumTitle", "com.coremedia.iso.boxes.AlbumBox", "java.lang.String", "albumTitle", "", "void"), 67);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTrackNumber", "com.coremedia.iso.boxes.AlbumBox", "int", "trackNumber", "", "void"), 71);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.AlbumBox", "", "", "", "java.lang.String"), 103);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.language = IsoTypeReader.readIso639(var1);
      this.albumTitle = IsoTypeReader.readString(var1);
      if (var1.remaining() > 0) {
         this.trackNumber = IsoTypeReader.readUInt8(var1);
      } else {
         this.trackNumber = -1;
      }

   }

   public String getAlbumTitle() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.albumTitle;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeIso639(var1, this.language);
      var1.put(Utf8.convert(this.albumTitle));
      var1.put((byte)0);
      int var2 = this.trackNumber;
      if (var2 != -1) {
         IsoTypeWriter.writeUInt8(var1, var2);
      }

   }

   protected long getContentSize() {
      int var2 = Utf8.utf8StringLengthInBytes(this.albumTitle);
      byte var1 = 1;
      if (this.trackNumber == -1) {
         var1 = 0;
      }

      return (long)(var2 + 6 + 1 + var1);
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public int getTrackNumber() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.trackNumber;
   }

   public void setAlbumTitle(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.albumTitle = var1;
   }

   public void setLanguage(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.language = var1;
   }

   public void setTrackNumber(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.trackNumber = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("AlbumBox[language=");
      var2.append(this.getLanguage());
      var2.append(";");
      var2.append("albumTitle=");
      var2.append(this.getAlbumTitle());
      if (this.trackNumber >= 0) {
         var2.append(";trackNumber=");
         var2.append(this.getTrackNumber());
      }

      var2.append("]");
      return var2.toString();
   }
}
