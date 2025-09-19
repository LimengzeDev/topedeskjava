package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ProgressiveDownloadInformationBox extends AbstractFullBox {
   public static final String TYPE = "pdin";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   List<Entry> entries = Collections.emptyList();

   static {
      ajc$preClinit();
   }

   public ProgressiveDownloadInformationBox() {
      super("pdin");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ProgressiveDownloadInformationBox.java", ProgressiveDownloadInformationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.ProgressiveDownloadInformationBox", "", "", "", "java.util.List"), 38);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.ProgressiveDownloadInformationBox", "java.util.List", "entries", "", "void"), 42);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.ProgressiveDownloadInformationBox", "", "", "", "java.lang.String"), 112);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.entries = new LinkedList();

      while(var1.remaining() >= 8) {
         Entry var2 = new Entry(IsoTypeReader.readUInt32(var1), IsoTypeReader.readUInt32(var1));
         this.entries.add(var2);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         IsoTypeWriter.writeUInt32(var1, var3.getRate());
         IsoTypeWriter.writeUInt32(var1, var3.getInitialDelay());
      }

   }

   protected long getContentSize() {
      return (long)(this.entries.size() * 8 + 4);
   }

   public List<Entry> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public void setEntries(List<Entry> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("ProgressiveDownloadInfoBox{entries=");
      var2.append(this.entries);
      var2.append('}');
      return var2.toString();
   }

   public static class Entry {
      long initialDelay;
      long rate;

      public Entry(long var1, long var3) {
         this.rate = var1;
         this.initialDelay = var3;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Entry var2 = (Entry)var1;
            if (this.initialDelay != var2.initialDelay) {
               return false;
            } else {
               return this.rate == var2.rate;
            }
         } else {
            return false;
         }
      }

      public long getInitialDelay() {
         return this.initialDelay;
      }

      public long getRate() {
         return this.rate;
      }

      public int hashCode() {
         long var2 = this.rate;
         int var1 = (int)(var2 ^ var2 >>> 32);
         var2 = this.initialDelay;
         return var1 * 31 + (int)(var2 ^ var2 >>> 32);
      }

      public void setInitialDelay(long var1) {
         this.initialDelay = var1;
      }

      public void setRate(long var1) {
         this.rate = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{rate=");
         var1.append(this.rate);
         var1.append(", initialDelay=");
         var1.append(this.initialDelay);
         var1.append('}');
         return var1.toString();
      }
   }
}
