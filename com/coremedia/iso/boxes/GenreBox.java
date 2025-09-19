package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class GenreBox extends AbstractFullBox {
   public static final String TYPE = "gnre";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private String genre;
   private String language;

   static {
      ajc$preClinit();
   }

   public GenreBox() {
      super("gnre");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("GenreBox.java", GenreBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.GenreBox", "", "", "", "java.lang.String"), 42);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGenre", "com.coremedia.iso.boxes.GenreBox", "", "", "", "java.lang.String"), 46);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguage", "com.coremedia.iso.boxes.GenreBox", "java.lang.String", "language", "", "void"), 50);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGenre", "com.coremedia.iso.boxes.GenreBox", "java.lang.String", "genre", "", "void"), 54);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.GenreBox", "", "", "", "java.lang.String"), 77);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.language = IsoTypeReader.readIso639(var1);
      this.genre = IsoTypeReader.readString(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeIso639(var1, this.language);
      var1.put(Utf8.convert(this.genre));
      var1.put((byte)0);
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.genre) + 7);
   }

   public String getGenre() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.genre;
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public void setGenre(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.genre = var1;
   }

   public void setLanguage(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.language = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("GenreBox[language=");
      var2.append(this.getLanguage());
      var2.append(";genre=");
      var2.append(this.getGenre());
      var2.append("]");
      return var2.toString();
   }
}
