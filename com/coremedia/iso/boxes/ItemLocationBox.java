package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class ItemLocationBox extends AbstractFullBox {
   public static final String TYPE = "iloc";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   public int baseOffsetSize = 8;
   public int indexSize = 0;
   public List<Item> items = new LinkedList();
   public int lengthSize = 8;
   public int offsetSize = 8;

   static {
      ajc$preClinit();
   }

   public ItemLocationBox() {
      super("iloc");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("ItemLocationBox.java", ItemLocationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", "int"), 119);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", "int", "offsetSize", "", "void"), 123);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "createItem", "com.coremedia.iso.boxes.ItemLocationBox", "int:int:int:long:java.util.List", "itemId:constructionMethod:dataReferenceIndex:baseOffset:extents", "", "com.coremedia.iso.boxes.ItemLocationBox$Item"), 160);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "createExtent", "com.coremedia.iso.boxes.ItemLocationBox", "long:long:long", "extentOffset:extentLength:extentIndex", "", "com.coremedia.iso.boxes.ItemLocationBox$Extent"), 285);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLengthSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", "int"), 127);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLengthSize", "com.coremedia.iso.boxes.ItemLocationBox", "int", "lengthSize", "", "void"), 131);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBaseOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", "int"), 135);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBaseOffsetSize", "com.coremedia.iso.boxes.ItemLocationBox", "int", "baseOffsetSize", "", "void"), 139);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getIndexSize", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", "int"), 143);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setIndexSize", "com.coremedia.iso.boxes.ItemLocationBox", "int", "indexSize", "", "void"), 147);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getItems", "com.coremedia.iso.boxes.ItemLocationBox", "", "", "", "java.util.List"), 151);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setItems", "com.coremedia.iso.boxes.ItemLocationBox", "java.util.List", "items", "", "void"), 155);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      int var2 = IsoTypeReader.readUInt8(var1);
      this.offsetSize = var2 >>> 4;
      this.lengthSize = var2 & 15;
      var2 = IsoTypeReader.readUInt8(var1);
      this.baseOffsetSize = var2 >>> 4;
      if (this.getVersion() == 1) {
         this.indexSize = var2 & 15;
      }

      int var3 = IsoTypeReader.readUInt16(var1);

      for(var2 = 0; var2 < var3; ++var2) {
         this.items.add(new Item(this, var1));
      }

   }

   public Extent createExtent(long var1, long var3, long var5) {
      JoinPoint var7 = Factory.makeJP(ajc$tjp_11, this, this, new Object[]{Conversions.longObject(var1), Conversions.longObject(var3), Conversions.longObject(var5)});
      RequiresParseDetailAspect.aspectOf().before(var7);
      return new Extent(this, var1, var3, var5);
   }

   Extent createExtent(ByteBuffer var1) {
      return new Extent(this, var1);
   }

   public Item createItem(int var1, int var2, int var3, long var4, List<Extent> var6) {
      JoinPoint var7 = Factory.makeJP(ajc$tjp_10, this, this, new Object[]{Conversions.intObject(var1), Conversions.intObject(var2), Conversions.intObject(var3), Conversions.longObject(var4), var6});
      RequiresParseDetailAspect.aspectOf().before(var7);
      return new Item(this, var1, var2, var3, var4, var6);
   }

   Item createItem(ByteBuffer var1) {
      return new Item(this, var1);
   }

   public int getBaseOffsetSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.baseOffsetSize;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt8(var1, this.offsetSize << 4 | this.lengthSize);
      if (this.getVersion() == 1) {
         IsoTypeWriter.writeUInt8(var1, this.baseOffsetSize << 4 | this.indexSize);
      } else {
         IsoTypeWriter.writeUInt8(var1, this.baseOffsetSize << 4);
      }

      IsoTypeWriter.writeUInt16(var1, this.items.size());
      Iterator var2 = this.items.iterator();

      while(var2.hasNext()) {
         ((Item)var2.next()).getContent(var1);
      }

   }

   protected long getContentSize() {
      Iterator var3 = this.items.iterator();

      long var1;
      for(var1 = 8L; var3.hasNext(); var1 += (long)((Item)var3.next()).getSize()) {
      }

      return var1;
   }

   public int getIndexSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.indexSize;
   }

   public List<Item> getItems() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.items;
   }

   public int getLengthSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.lengthSize;
   }

   public int getOffsetSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.offsetSize;
   }

   public void setBaseOffsetSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.baseOffsetSize = var1;
   }

   public void setIndexSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.indexSize = var1;
   }

   public void setItems(List<Item> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_9, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.items = var1;
   }

   public void setLengthSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.lengthSize = var1;
   }

   public void setOffsetSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.offsetSize = var1;
   }

   public class Extent {
      public long extentIndex;
      public long extentLength;
      public long extentOffset;
      final ItemLocationBox this$0;

      public Extent(ItemLocationBox var1, long var2, long var4, long var6) {
         this.this$0 = var1;
         this.extentOffset = var2;
         this.extentLength = var4;
         this.extentIndex = var6;
      }

      public Extent(ItemLocationBox var1, ByteBuffer var2) {
         this.this$0 = var1;
         if (var1.getVersion() == 1 && var1.indexSize > 0) {
            this.extentIndex = IsoTypeReaderVariable.read(var2, var1.indexSize);
         }

         this.extentOffset = IsoTypeReaderVariable.read(var2, var1.offsetSize);
         this.extentLength = IsoTypeReaderVariable.read(var2, var1.lengthSize);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Extent var2 = (Extent)var1;
            if (this.extentIndex != var2.extentIndex) {
               return false;
            } else if (this.extentLength != var2.extentLength) {
               return false;
            } else {
               return this.extentOffset == var2.extentOffset;
            }
         } else {
            return false;
         }
      }

      public void getContent(ByteBuffer var1) {
         if (this.this$0.getVersion() == 1 && this.this$0.indexSize > 0) {
            IsoTypeWriterVariable.write(this.extentIndex, var1, this.this$0.indexSize);
         }

         IsoTypeWriterVariable.write(this.extentOffset, var1, this.this$0.offsetSize);
         IsoTypeWriterVariable.write(this.extentLength, var1, this.this$0.lengthSize);
      }

      public int getSize() {
         int var1;
         if (this.this$0.indexSize > 0) {
            var1 = this.this$0.indexSize;
         } else {
            var1 = 0;
         }

         return var1 + this.this$0.offsetSize + this.this$0.lengthSize;
      }

      public int hashCode() {
         long var3 = this.extentOffset;
         int var1 = (int)(var3 ^ var3 >>> 32);
         var3 = this.extentLength;
         int var2 = (int)(var3 ^ var3 >>> 32);
         var3 = this.extentIndex;
         return (var1 * 31 + var2) * 31 + (int)(var3 ^ var3 >>> 32);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Extent");
         var1.append("{extentOffset=");
         var1.append(this.extentOffset);
         var1.append(", extentLength=");
         var1.append(this.extentLength);
         var1.append(", extentIndex=");
         var1.append(this.extentIndex);
         var1.append('}');
         return var1.toString();
      }
   }

   public class Item {
      public long baseOffset;
      public int constructionMethod;
      public int dataReferenceIndex;
      public List<Extent> extents;
      public int itemId;
      final ItemLocationBox this$0;

      public Item(ItemLocationBox var1, int var2, int var3, int var4, long var5, List var7) {
         this.this$0 = var1;
         this.extents = new LinkedList();
         this.itemId = var2;
         this.constructionMethod = var3;
         this.dataReferenceIndex = var4;
         this.baseOffset = var5;
         this.extents = var7;
      }

      public Item(ItemLocationBox var1, ByteBuffer var2) {
         this.this$0 = var1;
         this.extents = new LinkedList();
         this.itemId = IsoTypeReader.readUInt16(var2);
         if (var1.getVersion() == 1) {
            this.constructionMethod = IsoTypeReader.readUInt16(var2) & 15;
         }

         this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
         if (var1.baseOffsetSize > 0) {
            this.baseOffset = IsoTypeReaderVariable.read(var2, var1.baseOffsetSize);
         } else {
            this.baseOffset = 0L;
         }

         int var4 = IsoTypeReader.readUInt16(var2);

         for(int var3 = 0; var3 < var4; ++var3) {
            this.extents.add(var1.new Extent(var1, var2));
         }

      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Item var2 = (Item)var1;
            if (this.baseOffset != var2.baseOffset) {
               return false;
            } else if (this.constructionMethod != var2.constructionMethod) {
               return false;
            } else if (this.dataReferenceIndex != var2.dataReferenceIndex) {
               return false;
            } else if (this.itemId != var2.itemId) {
               return false;
            } else {
               List var3 = this.extents;
               List var4 = var2.extents;
               if (var3 != null) {
                  if (!var3.equals(var4)) {
                     return false;
                  }
               } else if (var4 != null) {
                  return false;
               }

               return true;
            }
         } else {
            return false;
         }
      }

      public void getContent(ByteBuffer var1) {
         IsoTypeWriter.writeUInt16(var1, this.itemId);
         if (this.this$0.getVersion() == 1) {
            IsoTypeWriter.writeUInt16(var1, this.constructionMethod);
         }

         IsoTypeWriter.writeUInt16(var1, this.dataReferenceIndex);
         if (this.this$0.baseOffsetSize > 0) {
            IsoTypeWriterVariable.write(this.baseOffset, var1, this.this$0.baseOffsetSize);
         }

         IsoTypeWriter.writeUInt16(var1, this.extents.size());
         Iterator var2 = this.extents.iterator();

         while(var2.hasNext()) {
            ((Extent)var2.next()).getContent(var1);
         }

      }

      public int getSize() {
         int var1;
         if (this.this$0.getVersion() == 1) {
            var1 = 4;
         } else {
            var1 = 2;
         }

         var1 = var1 + 2 + this.this$0.baseOffsetSize + 2;

         for(Iterator var2 = this.extents.iterator(); var2.hasNext(); var1 += ((Extent)var2.next()).getSize()) {
         }

         return var1;
      }

      public int hashCode() {
         int var2 = this.itemId;
         int var5 = this.constructionMethod;
         int var4 = this.dataReferenceIndex;
         long var6 = this.baseOffset;
         int var3 = (int)(var6 ^ var6 >>> 32);
         List var8 = this.extents;
         int var1;
         if (var8 != null) {
            var1 = var8.hashCode();
         } else {
            var1 = 0;
         }

         return (((var2 * 31 + var5) * 31 + var4) * 31 + var3) * 31 + var1;
      }

      public void setBaseOffset(long var1) {
         this.baseOffset = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Item{baseOffset=");
         var1.append(this.baseOffset);
         var1.append(", itemId=");
         var1.append(this.itemId);
         var1.append(", constructionMethod=");
         var1.append(this.constructionMethod);
         var1.append(", dataReferenceIndex=");
         var1.append(this.dataReferenceIndex);
         var1.append(", extents=");
         var1.append(this.extents);
         var1.append('}');
         return var1.toString();
      }
   }
}
