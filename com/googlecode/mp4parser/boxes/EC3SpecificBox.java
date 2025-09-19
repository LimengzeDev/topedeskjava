package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class EC3SpecificBox extends AbstractBox {
   public static final String TYPE = "dec3";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   int dataRate;
   List<Entry> entries = new LinkedList();
   int numIndSub;

   static {
      ajc$preClinit();
   }

   public EC3SpecificBox() {
      super("dec3");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("EC3SpecificBox.java", EC3SpecificBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getContentSize", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", "long"), 25);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getContent", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"), 65);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", "java.util.List"), 86);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "java.util.List", "entries", "", "void"), 90);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "addEntry", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "com.googlecode.mp4parser.boxes.EC3SpecificBox$Entry", "entry", "", "void"), 94);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDataRate", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", "int"), 98);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDataRate", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "int", "dataRate", "", "void"), 102);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getNumIndSub", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "", "", "", "int"), 106);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setNumIndSub", "com.googlecode.mp4parser.boxes.EC3SpecificBox", "int", "numIndSub", "", "void"), 110);
   }

   public void _parseDetails(ByteBuffer var1) {
      BitReaderBuffer var4 = new BitReaderBuffer(var1);
      this.dataRate = var4.readBits(13);
      this.numIndSub = var4.readBits(3) + 1;

      for(int var2 = 0; var2 < this.numIndSub; ++var2) {
         Entry var3 = new Entry();
         var3.fscod = var4.readBits(2);
         var3.bsid = var4.readBits(5);
         var3.bsmod = var4.readBits(5);
         var3.acmod = var4.readBits(3);
         var3.lfeon = var4.readBits(1);
         var3.reserved = var4.readBits(3);
         var3.num_dep_sub = var4.readBits(4);
         if (var3.num_dep_sub > 0) {
            var3.chan_loc = var4.readBits(9);
         } else {
            var3.reserved2 = var4.readBits(1);
         }

         this.entries.add(var3);
      }

   }

   public void addEntry(Entry var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries.add(var1);
   }

   public void getContent(ByteBuffer var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      BitWriterBuffer var5 = new BitWriterBuffer(var1);
      var5.writeBits(this.dataRate, 13);
      var5.writeBits(this.entries.size() - 1, 3);
      Iterator var4 = this.entries.iterator();

      while(var4.hasNext()) {
         Entry var3 = (Entry)var4.next();
         var5.writeBits(var3.fscod, 2);
         var5.writeBits(var3.bsid, 5);
         var5.writeBits(var3.bsmod, 5);
         var5.writeBits(var3.acmod, 3);
         var5.writeBits(var3.lfeon, 1);
         var5.writeBits(var3.reserved, 3);
         var5.writeBits(var3.num_dep_sub, 4);
         if (var3.num_dep_sub > 0) {
            var5.writeBits(var3.chan_loc, 9);
         } else {
            var5.writeBits(var3.reserved2, 1);
         }
      }

   }

   public long getContentSize() {
      JoinPoint var5 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var5);
      Iterator var6 = this.entries.iterator();

      long var1;
      long var3;
      for(var1 = 2L; var6.hasNext(); var1 += var3) {
         if (((Entry)var6.next()).num_dep_sub > 0) {
            var3 = 4L;
         } else {
            var3 = 3L;
         }
      }

      return var1;
   }

   public int getDataRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.dataRate;
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public int getNumIndSub() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.numIndSub;
   }

   public void setDataRate(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_6, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.dataRate = var1;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public void setNumIndSub(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_8, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.numIndSub = var1;
   }

   public static class Entry {
      public int acmod;
      public int bsid;
      public int bsmod;
      public int chan_loc;
      public int fscod;
      public int lfeon;
      public int num_dep_sub;
      public int reserved;
      public int reserved2;

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{fscod=");
         var1.append(this.fscod);
         var1.append(", bsid=");
         var1.append(this.bsid);
         var1.append(", bsmod=");
         var1.append(this.bsmod);
         var1.append(", acmod=");
         var1.append(this.acmod);
         var1.append(", lfeon=");
         var1.append(this.lfeon);
         var1.append(", reserved=");
         var1.append(this.reserved);
         var1.append(", num_dep_sub=");
         var1.append(this.num_dep_sub);
         var1.append(", chan_loc=");
         var1.append(this.chan_loc);
         var1.append(", reserved2=");
         var1.append(this.reserved2);
         var1.append('}');
         return var1.toString();
      }
   }
}
