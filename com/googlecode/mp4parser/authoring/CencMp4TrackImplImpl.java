package com.googlecode.mp4parser.authoring;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.ChunkOffsetBox;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.MovieBox;
import com.coremedia.iso.boxes.SchemeTypeBox;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieExtendsBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.authoring.tracks.CencEncryptedTrack;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox;
import com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import com.mp4parser.iso23001.part7.TrackEncryptionBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class CencMp4TrackImplImpl extends Mp4TrackImpl implements CencEncryptedTrack {
   static final boolean $assertionsDisabled = false;
   private UUID defaultKeyId;
   private List<CencSampleAuxiliaryDataFormat> sampleEncryptionEntries;

   public CencMp4TrackImplImpl(String var1, TrackBox var2, IsoFile... var3) throws IOException {
      super(var1, var2, var3);
      SchemeTypeBox var24 = (SchemeTypeBox)Path.getPath((AbstractContainerBox)var2, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
      this.sampleEncryptionEntries = new ArrayList();
      long var9 = var2.getTrackHeaderBox().getTrackId();
      int var4;
      int var5;
      int var6;
      long var11;
      if (var2.getParent().getBoxes(MovieExtendsBox.class).size() > 0) {
         Iterator var21 = ((Box)var2.getParent()).getParent().getBoxes(MovieFragmentBox.class).iterator();

         label120:
         while(var21.hasNext()) {
            Object var25 = (MovieFragmentBox)var21.next();
            Iterator var17 = ((MovieFragmentBox)var25).getBoxes(TrackFragmentBox.class).iterator();

            while(true) {
               TrackFragmentBox var28;
               do {
                  if (!var17.hasNext()) {
                     continue label120;
                  }

                  var28 = (TrackFragmentBox)var17.next();
               } while(var28.getTrackFragmentHeaderBox().getTrackId() != var9);

               TrackEncryptionBox var22 = (TrackEncryptionBox)Path.getPath((AbstractContainerBox)var2, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]");
               this.defaultKeyId = var22.getDefault_KID();
               Object var18;
               if (var28.getTrackFragmentHeaderBox().hasBaseDataOffset()) {
                  var18 = ((Box)var2.getParent()).getParent();
                  var11 = var28.getTrackFragmentHeaderBox().getBaseDataOffset();
               } else {
                  var18 = var25;
                  var11 = 0L;
               }

               FindSaioSaizPair var20 = (new FindSaioSaizPair(this, var28)).invoke();
               SampleAuxiliaryInformationOffsetsBox var19 = var20.getSaio();
               SampleAuxiliaryInformationSizesBox var23 = var20.getSaiz();
               long[] var39 = var19.getOffsets();
               List var37 = var28.getBoxes(TrackRunBox.class);
               var5 = 0;

               for(var4 = 0; var5 < var39.length; var17 = var17) {
                  int var8 = ((TrackRunBox)var37.get(var5)).getEntries().size();
                  long var15 = var39[var5];
                  var6 = var4;
                  long var13 = 0L;
                  var25 = var17;

                  while(true) {
                     int var7 = var4 + var8;
                     if (var6 >= var7) {
                        ByteBuffer var34 = ((Container)var18).getByteBuffer(var11 + var15, var13);
                        var6 = var4;

                        for(var4 = var7; var6 < var4; ++var6) {
                           short var33 = var23.getSize(var6);
                           this.sampleEncryptionEntries.add(this.parseCencAuxDataFormat(var22.getDefaultIvSize(), var34, (long)var33));
                        }

                        ++var5;
                        break;
                     }

                     var13 += (long)var23.getSize(var6);
                     ++var6;
                  }
               }

               var25 = var25;
            }
         }
      } else {
         TrackEncryptionBox var35 = (TrackEncryptionBox)Path.getPath((AbstractContainerBox)var2, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schi[0]/tenc[0]");
         this.defaultKeyId = var35.getDefault_KID();
         ChunkOffsetBox var29 = (ChunkOffsetBox)Path.getPath((AbstractContainerBox)var2, "mdia[0]/minf[0]/stbl[0]/stco[0]");
         ChunkOffsetBox var27 = var29;
         if (var29 == null) {
            var27 = (ChunkOffsetBox)Path.getPath((AbstractContainerBox)var2, "mdia[0]/minf[0]/stbl[0]/co64[0]");
         }

         long[] var31 = var2.getSampleTableBox().getSampleToChunkBox().blowup(var27.getChunkOffsets().length);
         FindSaioSaizPair var30 = (new FindSaioSaizPair(this, (Container)Path.getPath((AbstractContainerBox)var2, "mdia[0]/minf[0]/stbl[0]"))).invoke();
         SampleAuxiliaryInformationOffsetsBox var36 = var30.saio;
         SampleAuxiliaryInformationSizesBox var32 = var30.saiz;
         Container var38 = ((MovieBox)var2.getParent()).getParent();
         ByteBuffer var26;
         if (var36.getOffsets().length == 1) {
            var9 = var36.getOffsets()[0];
            if (var32.getDefaultSampleInfoSize() > 0) {
               var4 = var32.getSampleCount() * var32.getDefaultSampleInfoSize() + 0;
            } else {
               var4 = 0;

               for(var5 = 0; var5 < var32.getSampleCount(); ++var5) {
                  var4 += var32.getSampleInfoSizes()[var5];
               }
            }

            var26 = var38.getByteBuffer(var9, (long)var4);

            for(var4 = 0; var4 < var32.getSampleCount(); ++var4) {
               this.sampleEncryptionEntries.add(this.parseCencAuxDataFormat(var35.getDefaultIvSize(), var26, (long)var32.getSize(var4)));
            }
         } else {
            if (var36.getOffsets().length != var31.length) {
               throw new RuntimeException("Number of saio offsets must be either 1 or number of chunks");
            }

            var5 = 0;

            for(var4 = 0; var5 < var31.length; ++var5) {
               var11 = var36.getOffsets()[var5];
               if (var32.getDefaultSampleInfoSize() > 0) {
                  var9 = (long)var32.getSampleCount() * var31[var5] + 0L;
               } else {
                  var9 = 0L;

                  for(var6 = 0; (long)var6 < var31[var5]; ++var6) {
                     var9 += (long)var32.getSize(var4 + var6);
                  }
               }

               var26 = var38.getByteBuffer(var11, var9);

               for(var6 = 0; (long)var6 < var31[var5]; ++var6) {
                  var9 = (long)var32.getSize(var4 + var6);
                  this.sampleEncryptionEntries.add(this.parseCencAuxDataFormat(var35.getDefaultIvSize(), var26, var9));
               }

               var4 = (int)((long)var4 + var31[var5]);
            }
         }
      }

   }

   private CencSampleAuxiliaryDataFormat parseCencAuxDataFormat(int var1, ByteBuffer var2, long var3) {
      CencSampleAuxiliaryDataFormat var5 = new CencSampleAuxiliaryDataFormat();
      if (var3 > 0L) {
         var5.iv = new byte[var1];
         var2.get(var5.iv);
         if (var3 > (long)var1) {
            var5.pairs = new CencSampleAuxiliaryDataFormat.Pair[IsoTypeReader.readUInt16(var2)];

            for(var1 = 0; var1 < var5.pairs.length; ++var1) {
               var5.pairs[var1] = var5.createPair(IsoTypeReader.readUInt16(var2), IsoTypeReader.readUInt32(var2));
            }
         }
      }

      return var5;
   }

   public UUID getDefaultKeyId() {
      return this.defaultKeyId;
   }

   public String getName() {
      StringBuilder var1 = new StringBuilder("enc(");
      var1.append(super.getName());
      var1.append(")");
      return var1.toString();
   }

   public List<CencSampleAuxiliaryDataFormat> getSampleEncryptionEntries() {
      return this.sampleEncryptionEntries;
   }

   public boolean hasSubSampleEncryption() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("CencMp4TrackImpl{handler='");
      var1.append(this.getHandler());
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   private class FindSaioSaizPair {
      static final boolean $assertionsDisabled = false;
      private Container container;
      private SampleAuxiliaryInformationOffsetsBox saio;
      private SampleAuxiliaryInformationSizesBox saiz;
      final CencMp4TrackImplImpl this$0;

      public FindSaioSaizPair(CencMp4TrackImplImpl var1, Container var2) {
         this.this$0 = var1;
         this.container = var2;
      }

      public SampleAuxiliaryInformationOffsetsBox getSaio() {
         return this.saio;
      }

      public SampleAuxiliaryInformationSizesBox getSaiz() {
         return this.saiz;
      }

      public FindSaioSaizPair invoke() {
         List var2 = this.container.getBoxes(SampleAuxiliaryInformationSizesBox.class);
         List var3 = this.container.getBoxes(SampleAuxiliaryInformationOffsetsBox.class);
         this.saiz = null;
         this.saio = null;

         for(int var1 = 0; var1 < var2.size(); ++var1) {
            if ((this.saiz != null || ((SampleAuxiliaryInformationSizesBox)var2.get(var1)).getAuxInfoType() != null) && !"cenc".equals(((SampleAuxiliaryInformationSizesBox)var2.get(var1)).getAuxInfoType())) {
               SampleAuxiliaryInformationSizesBox var4 = this.saiz;
               if (var4 == null || var4.getAuxInfoType() != null || !"cenc".equals(((SampleAuxiliaryInformationSizesBox)var2.get(var1)).getAuxInfoType())) {
                  throw new RuntimeException("Are there two cenc labeled saiz?");
               }

               this.saiz = (SampleAuxiliaryInformationSizesBox)var2.get(var1);
            } else {
               this.saiz = (SampleAuxiliaryInformationSizesBox)var2.get(var1);
            }

            if ((this.saio != null || ((SampleAuxiliaryInformationOffsetsBox)var3.get(var1)).getAuxInfoType() != null) && !"cenc".equals(((SampleAuxiliaryInformationOffsetsBox)var3.get(var1)).getAuxInfoType())) {
               SampleAuxiliaryInformationOffsetsBox var5 = this.saio;
               if (var5 == null || var5.getAuxInfoType() != null || !"cenc".equals(((SampleAuxiliaryInformationOffsetsBox)var3.get(var1)).getAuxInfoType())) {
                  throw new RuntimeException("Are there two cenc labeled saio?");
               }

               this.saio = (SampleAuxiliaryInformationOffsetsBox)var3.get(var1);
            } else {
               this.saio = (SampleAuxiliaryInformationOffsetsBox)var3.get(var1);
            }
         }

         return this;
      }
   }
}
