package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TimeToSampleBox extends AbstractFullBox {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE = "stts";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   static Map<List<Entry>, SoftReference<long[]>> cache;
   List<Entry> entries = Collections.emptyList();

   static {
      ajc$preClinit();
      cache = new WeakHashMap();
   }

   public TimeToSampleBox() {
      super("stts");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TimeToSampleBox.java", TimeToSampleBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "", "java.util.List"), 79);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.coremedia.iso.boxes.TimeToSampleBox", "java.util.List", "entries", "", "void"), 83);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.TimeToSampleBox", "", "", "", "java.lang.String"), 87);
   }

   public static long[] blowupTimeToSamples(List<Entry> var0) {
      Class var7 = TimeToSampleBox.class;
      synchronized(var7){}

      Throwable var10000;
      label867: {
         SoftReference var8;
         boolean var10001;
         try {
            var8 = (SoftReference)cache.get(var0);
         } catch (Throwable var100) {
            var10000 = var100;
            var10001 = false;
            break label867;
         }

         long[] var102;
         if (var8 != null) {
            try {
               var102 = (long[])var8.get();
            } catch (Throwable var99) {
               var10000 = var99;
               var10001 = false;
               break label867;
            }

            if (var102 != null) {
               return var102;
            }
         }

         long var3 = 0L;

         Iterator var103;
         try {
            var103 = var0.iterator();
         } catch (Throwable var97) {
            var10000 = var97;
            var10001 = false;
            break label867;
         }

         Iterator var9;
         while(true) {
            try {
               if (!var103.hasNext()) {
                  var102 = new long[(int)var3];
                  var9 = var0.iterator();
                  break;
               }
            } catch (Throwable var98) {
               var10000 = var98;
               var10001 = false;
               break label867;
            }

            long var5;
            try {
               var5 = ((Entry)var103.next()).getCount();
            } catch (Throwable var96) {
               var10000 = var96;
               var10001 = false;
               break label867;
            }

            var3 += var5;
         }

         int var2 = 0;

         label839:
         while(true) {
            try {
               if (!var9.hasNext()) {
                  Map var105 = cache;
                  SoftReference var104 = new SoftReference(var102);
                  var105.put(var0, var104);
                  return var102;
               }
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break;
            }

            Entry var10;
            try {
               var10 = (Entry)var9.next();
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break;
            }

            int var1 = 0;

            while(true) {
               try {
                  if ((long)var1 >= var10.getCount()) {
                     break;
                  }
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label839;
               }

               try {
                  var102[var2] = var10.getDelta();
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label839;
               }

               ++var1;
               ++var2;
            }
         }
      }

      Throwable var101 = var10000;
      throw var101;
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      int var3 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.entries = new ArrayList(var3);

      for(int var2 = 0; var2 < var3; ++var2) {
         this.entries.add(new Entry(IsoTypeReader.readUInt32(var1), IsoTypeReader.readUInt32(var1)));
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, (long)this.entries.size());
      Iterator var2 = this.entries.iterator();

      while(var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         IsoTypeWriter.writeUInt32(var1, var3.getCount());
         IsoTypeWriter.writeUInt32(var1, var3.getDelta());
      }

   }

   protected long getContentSize() {
      return (long)(this.entries.size() * 8 + 8);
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
      StringBuilder var2 = new StringBuilder("TimeToSampleBox[entryCount=");
      var2.append(this.entries.size());
      var2.append("]");
      return var2.toString();
   }

   public static class Entry {
      long count;
      long delta;

      public Entry(long var1, long var3) {
         this.count = var1;
         this.delta = var3;
      }

      public long getCount() {
         return this.count;
      }

      public long getDelta() {
         return this.delta;
      }

      public void setCount(long var1) {
         this.count = var1;
      }

      public void setDelta(long var1) {
         this.delta = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Entry{count=");
         var1.append(this.count);
         var1.append(", delta=");
         var1.append(this.delta);
         var1.append('}');
         return var1.toString();
      }
   }
}
