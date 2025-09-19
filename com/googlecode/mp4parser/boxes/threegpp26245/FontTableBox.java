package com.googlecode.mp4parser.boxes.threegpp26245;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class FontTableBox extends AbstractBox {
   public static final String TYPE = "ftab";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   List<FontRecord> entries = new LinkedList();

   static {
      ajc$preClinit();
   }

   public FontTableBox() {
      super("ftab");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("FontTableBox.java", FontTableBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox", "", "", "", "java.util.List"), 52);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.googlecode.mp4parser.boxes.threegpp26245.FontTableBox", "java.util.List", "entries", "", "void"), 56);
   }

   public void _parseDetails(ByteBuffer var1) {
      int var3 = IsoTypeReader.readUInt16(var1);

      for(int var2 = 0; var2 < var3; ++var2) {
         FontRecord var4 = new FontRecord();
         var4.parse(var1);
         this.entries.add(var4);
      }

   }

   protected void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt16(var1, this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         ((FontRecord)var2.next()).getContent(var1);
      }

   }

   protected long getContentSize() {
      Iterator var2 = this.entries.iterator();

      int var1;
      for(var1 = 2; var2.hasNext(); var1 += ((FontRecord)var2.next()).getSize()) {
      }

      return (long)var1;
   }

   public List<FontRecord> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public void setEntries(List<FontRecord> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public static class FontRecord {
      int fontId;
      String fontname;

      public FontRecord() {
      }

      public FontRecord(int var1, String var2) {
         this.fontId = var1;
         this.fontname = var2;
      }

      public void getContent(ByteBuffer var1) {
         IsoTypeWriter.writeUInt16(var1, this.fontId);
         IsoTypeWriter.writeUInt8(var1, this.fontname.length());
         var1.put(Utf8.convert(this.fontname));
      }

      public int getSize() {
         return Utf8.utf8StringLengthInBytes(this.fontname) + 3;
      }

      public void parse(ByteBuffer var1) {
         this.fontId = IsoTypeReader.readUInt16(var1);
         this.fontname = IsoTypeReader.readString(var1, IsoTypeReader.readUInt8(var1));
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("FontRecord{fontId=");
         var1.append(this.fontId);
         var1.append(", fontname='");
         var1.append(this.fontname);
         var1.append('\'');
         var1.append('}');
         return var1.toString();
      }
   }
}
