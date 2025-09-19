package com.coremedia.iso.boxes.dece;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TrickPlayBox extends AbstractFullBox {
   public static final String TYPE = "trik";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private List<Entry> entries = new ArrayList();

   static {
      ajc$preClinit();
   }

   public TrickPlayBox() {
      super("trik");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TrickPlayBox.java", TrickPlayBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.dece.TrickPlayBox", "java.util.List", "entries", "", "void"), 32);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.dece.TrickPlayBox", "", "", "", "java.util.List"), 36);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.dece.TrickPlayBox", "", "", "", "java.lang.String"), 103);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);

      while(var1.remaining() > 0) {
         this.entries.add(new Entry(IsoTypeReader.readUInt8(var1)));
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         IsoTypeWriter.writeUInt8(var1, ((Entry)var2.next()).value);
      }

   }

   protected long getContentSize() {
      return (long)(this.entries.size() + 4);
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_0, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("TrickPlayBox");
      var2.append("{entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      private int value;

      public Entry() {
      }

      public Entry(int var1) {
         this.value = var1;
      }

      public int getDependencyLevel() {
         return this.value & 63;
      }

      public int getPicType() {
         return this.value >> 6 & 3;
      }

      public void setDependencyLevel(int var1) {
         this.value |= var1 & 63;
      }

      public void setPicType(int var1) {
         int var2 = this.value & 31;
         this.value = var2;
         this.value = (var1 & 3) << 6 | var2;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Entry");
         var1.append("{picType=");
         var1.append(this.getPicType());
         var1.append(",dependencyLevel=");
         var1.append(this.getDependencyLevel());
         var1.append('}');
         return var1.toString();
      }
   }
}
