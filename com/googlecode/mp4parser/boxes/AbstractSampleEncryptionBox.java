package com.googlecode.mp4parser.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public abstract class AbstractSampleEncryptionBox extends AbstractFullBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   protected int algorithmId = -1;
   List<CencSampleAuxiliaryDataFormat> entries = Collections.emptyList();
   protected int ivSize = -1;
   protected byte[] kid = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

   static {
      ajc$preClinit();
   }

   protected AbstractSampleEncryptionBox(String var1) {
      super(var1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AbstractSampleEncryptionBox.java", AbstractSampleEncryptionBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getOffsetToFirstIV", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", "int"), 29);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntries", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", "java.util.List"), 89);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEntries", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "java.util.List", "entries", "", "void"), 93);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "equals", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "java.lang.Object", "o", "", "boolean"), 173);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "hashCode", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", "int"), 200);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEntrySizes", "com.googlecode.mp4parser.boxes.AbstractSampleEncryptionBox", "", "", "", "java.util.List"), 208);
   }

   private int getNonEmptyEntriesNum() {
      Iterator var2 = this.entries.iterator();
      int var1 = 0;

      while(var2.hasNext()) {
         if (((CencSampleAuxiliaryDataFormat)var2.next()).getSize() > 0) {
            ++var1;
         }
      }

      return var1;
   }

   private List<CencSampleAuxiliaryDataFormat> parseEntries(ByteBuffer var1, long var2, int var4) {
      ArrayList var6;
      for(var6 = new ArrayList(); var2 > 0L; --var2) {
         boolean var10001;
         CencSampleAuxiliaryDataFormat var7;
         label54: {
            try {
               var7 = new CencSampleAuxiliaryDataFormat();
               var7.iv = new byte[var4];
               var1.get(var7.iv);
               if ((this.getFlags() & 2) <= 0) {
                  break label54;
               }

               var7.pairs = new CencSampleAuxiliaryDataFormat.Pair[IsoTypeReader.readUInt16(var1)];
            } catch (BufferUnderflowException var10) {
               var10001 = false;
               return null;
            }

            int var5 = 0;

            while(true) {
               label42:
               try {
                  if (var5 < var7.pairs.length) {
                     break label42;
                  }
                  break;
               } catch (BufferUnderflowException var11) {
                  var10001 = false;
                  return null;
               }

               try {
                  var7.pairs[var5] = var7.createPair(IsoTypeReader.readUInt16(var1), IsoTypeReader.readUInt32(var1));
               } catch (BufferUnderflowException var9) {
                  var10001 = false;
                  return null;
               }

               ++var5;
            }
         }

         try {
            var6.add(var7);
         } catch (BufferUnderflowException var8) {
            var10001 = false;
            return null;
         }
      }

      return var6;
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      if ((this.getFlags() & 1) > 0) {
         this.algorithmId = IsoTypeReader.readUInt24(var1);
         this.ivSize = IsoTypeReader.readUInt8(var1);
         byte[] var4 = new byte[16];
         this.kid = var4;
         var1.get(var4);
      }

      long var2 = IsoTypeReader.readUInt32(var1);
      ByteBuffer var7 = var1.duplicate();
      ByteBuffer var6 = var1.duplicate();
      List var5 = this.parseEntries(var7, var2, 8);
      this.entries = var5;
      if (var5 == null) {
         this.entries = this.parseEntries(var6, var2, 16);
         var1.position(var1.position() + var1.remaining() - var6.remaining());
      } else {
         var1.position(var1.position() + var1.remaining() - var7.remaining());
      }

      if (this.entries == null) {
         throw new RuntimeException("Cannot parse SampleEncryptionBox");
      }
   }

   public boolean equals(Object var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         AbstractSampleEncryptionBox var4 = (AbstractSampleEncryptionBox)var1;
         if (this.algorithmId != var4.algorithmId) {
            return false;
         } else if (this.ivSize != var4.ivSize) {
            return false;
         } else {
            List var3 = this.entries;
            if (var3 != null) {
               if (var3.equals(var4.entries)) {
                  return Arrays.equals(this.kid, var4.kid);
               }
            } else if (var4.entries == null) {
               return Arrays.equals(this.kid, var4.kid);
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      super.getBox(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      if (this.isOverrideTrackEncryptionBoxParameters()) {
         IsoTypeWriter.writeUInt24(var1, this.algorithmId);
         IsoTypeWriter.writeUInt8(var1, this.ivSize);
         var1.put(this.kid);
      }

      IsoTypeWriter.writeUInt32(var1, (long)this.getNonEmptyEntriesNum());
      Iterator var4 = this.entries.iterator();

      while(true) {
         CencSampleAuxiliaryDataFormat var5;
         do {
            do {
               if (!var4.hasNext()) {
                  return;
               }

               var5 = (CencSampleAuxiliaryDataFormat)var4.next();
            } while(var5.getSize() <= 0);

            if (var5.iv.length != 8 && var5.iv.length != 16) {
               throw new RuntimeException("IV must be either 8 or 16 bytes");
            }

            var1.put(var5.iv);
         } while(!this.isSubSampleEncryption());

         IsoTypeWriter.writeUInt16(var1, var5.pairs.length);
         CencSampleAuxiliaryDataFormat.Pair[] var6 = var5.pairs;
         int var3 = var6.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            CencSampleAuxiliaryDataFormat.Pair var7 = var6[var2];
            IsoTypeWriter.writeUInt16(var1, var7.clear());
            IsoTypeWriter.writeUInt32(var1, var7.encrypted());
         }
      }
   }

   protected long getContentSize() {
      long var1;
      if (this.isOverrideTrackEncryptionBoxParameters()) {
         var1 = 8L + (long)this.kid.length;
      } else {
         var1 = 4L;
      }

      var1 += 4L;

      for(Iterator var3 = this.entries.iterator(); var3.hasNext(); var1 += (long)((CencSampleAuxiliaryDataFormat)var3.next()).getSize()) {
      }

      return var1;
   }

   public List<CencSampleAuxiliaryDataFormat> getEntries() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.entries;
   }

   public List<Short> getEntrySizes() {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var3);
      ArrayList var4 = new ArrayList(this.entries.size());

      short var1;
      for(Iterator var6 = this.entries.iterator(); var6.hasNext(); var4.add(var1)) {
         CencSampleAuxiliaryDataFormat var5 = (CencSampleAuxiliaryDataFormat)var6.next();
         short var2 = (short)var5.iv.length;
         var1 = var2;
         if (this.isSubSampleEncryption()) {
            var1 = (short)((short)(var2 + 2) + var5.pairs.length * 6);
         }
      }

      return var4;
   }

   public int getOffsetToFirstIV() {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var3);
      byte var1;
      if (this.getSize() > 4294967296L) {
         var1 = 16;
      } else {
         var1 = 8;
      }

      int var2;
      if (this.isOverrideTrackEncryptionBoxParameters()) {
         var2 = this.kid.length + 4;
      } else {
         var2 = 0;
      }

      return var1 + var2 + 4;
   }

   public int hashCode() {
      JoinPoint var5 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var5);
      int var3 = this.algorithmId;
      int var4 = this.ivSize;
      byte[] var6 = this.kid;
      int var2 = 0;
      int var1;
      if (var6 != null) {
         var1 = Arrays.hashCode(var6);
      } else {
         var1 = 0;
      }

      List var7 = this.entries;
      if (var7 != null) {
         var2 = var7.hashCode();
      }

      return ((var3 * 31 + var4) * 31 + var1) * 31 + var2;
   }

   @DoNotParseDetail
   protected boolean isOverrideTrackEncryptionBoxParameters() {
      return (this.getFlags() & 1) > 0;
   }

   @DoNotParseDetail
   public boolean isSubSampleEncryption() {
      return (this.getFlags() & 2) > 0;
   }

   public void setEntries(List<CencSampleAuxiliaryDataFormat> var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.entries = var1;
   }

   @DoNotParseDetail
   public void setSubSampleEncryption(boolean var1) {
      if (var1) {
         this.setFlags(this.getFlags() | 2);
      } else {
         this.setFlags(this.getFlags() & 16777213);
      }

   }
}
