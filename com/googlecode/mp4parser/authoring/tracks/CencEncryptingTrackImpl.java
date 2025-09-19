package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoTypeReaderVariable;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.authoring.Edit;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.authoring.tracks.h264.H264NalUnitHeader;
import com.googlecode.mp4parser.authoring.tracks.h264.H264TrackImpl;
import com.googlecode.mp4parser.authoring.tracks.h265.H265NalUnitHeader;
import com.googlecode.mp4parser.authoring.tracks.h265.H265TrackImpl;
import com.googlecode.mp4parser.boxes.cenc.CencEncryptingSampleList;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.CencSampleEncryptionInformationGroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.RangeStartMap;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import com.mp4parser.iso14496.part15.HevcConfigurationBox;
import com.mp4parser.iso23001.part7.CencSampleAuxiliaryDataFormat;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.SecretKey;

public class CencEncryptingTrackImpl implements CencEncryptedTrack {
   List<CencSampleAuxiliaryDataFormat> cencSampleAuxiliaryData;
   Object configurationBox;
   UUID defaultKeyId;
   boolean dummyIvs;
   private final String encryptionAlgo;
   RangeStartMap<Integer, SecretKey> indexToKey;
   Map<UUID, SecretKey> keys;
   Map<GroupEntry, long[]> sampleGroups;
   List<Sample> samples;
   Track source;
   SampleDescriptionBox stsd;
   boolean subSampleEncryption;

   public CencEncryptingTrackImpl(Track var1, UUID var2, Map<UUID, SecretKey> var3, Map<CencSampleEncryptionInformationGroupEntry, long[]> var4, String var5, boolean var6) {
      this(var1, var2, var3, var4, var5, var6, false);
   }

   public CencEncryptingTrackImpl(Track var1, UUID var2, Map<UUID, SecretKey> var3, Map<CencSampleEncryptionInformationGroupEntry, long[]> var4, String var5, boolean var6, boolean var7) {
      this.keys = new HashMap();
      this.dummyIvs = false;
      this.subSampleEncryption = false;
      this.stsd = null;
      this.source = var1;
      this.keys = var3;
      this.defaultKeyId = var2;
      this.dummyIvs = var6;
      this.encryptionAlgo = var5;
      this.sampleGroups = new HashMap();
      Iterator var14 = var1.getSampleGroups().entrySet().iterator();

      while(true) {
         var5 = null;
         if (!var14.hasNext()) {
            if (var4 != null) {
               var14 = var4.entrySet().iterator();

               while(var14.hasNext()) {
                  Map.Entry var15 = (Map.Entry)var14.next();
                  this.sampleGroups.put((GroupEntry)var15.getKey(), (long[])var15.getValue());
               }
            }

            this.sampleGroups = new HashMap<GroupEntry, long[]>(this, this.sampleGroups) {
               final CencEncryptingTrackImpl this$0;

               {
                  this.this$0 = var1;
               }

               public long[] put(GroupEntry var1, long[] var2) {
                  if (!(var1 instanceof CencSampleEncryptionInformationGroupEntry)) {
                     return (long[])super.put(var1, var2);
                  } else {
                     throw new RuntimeException("Please supply CencSampleEncryptionInformationGroupEntries in the constructor");
                  }
               }
            };
            this.samples = var1.getSamples();
            this.cencSampleAuxiliaryData = new ArrayList();
            BigInteger var34 = new BigInteger("1");
            byte var9 = 8;
            byte[] var32 = new byte[8];
            if (!var6) {
               (new SecureRandom()).nextBytes(var32);
            }

            BigInteger var33 = new BigInteger(1, var32);
            ArrayList var16 = new ArrayList();
            if (var4 != null) {
               var16.addAll(var4.keySet());
            }

            this.indexToKey = new RangeStartMap();
            int var13 = -1;
            int var10 = 0;
            int var11 = -1;

            int var8;
            int var12;
            BigInteger var28;
            for(var28 = var33; var10 < var1.getSamples().size(); var11 = var12) {
               var12 = 0;

               for(var8 = 0; var12 < var16.size(); var9 = 8) {
                  GroupEntry var30 = (GroupEntry)var16.get(var12);
                  if (Arrays.binarySearch((long[])this.getSampleGroups().get(var30), (long)var10) >= 0) {
                     var8 = var12 + 1;
                  }

                  ++var12;
                  var5 = null;
               }

               var12 = var11;
               if (var11 != var8) {
                  if (var8 == 0) {
                     this.indexToKey.put((Comparable)var10, (SecretKey)var3.get(var2));
                  } else {
                     var11 = var8 - 1;
                     if (((CencSampleEncryptionInformationGroupEntry)var16.get(var11)).getKid() != null) {
                        SecretKey var35 = (SecretKey)var3.get(((CencSampleEncryptionInformationGroupEntry)var16.get(var11)).getKid());
                        if (var35 == null) {
                           StringBuilder var17 = new StringBuilder("Key ");
                           var17.append(((CencSampleEncryptionInformationGroupEntry)var16.get(var11)).getKid());
                           var17.append(" was not supplied for decryption");
                           throw new RuntimeException(var17.toString());
                        }

                        this.indexToKey.put((Comparable)var10, var35);
                     } else {
                        this.indexToKey.put((Comparable)var10, var5);
                     }
                  }

                  var12 = var8;
               }

               ++var10;
            }

            Iterator var18 = var1.getSampleDescriptionBox().getSampleEntry().getBoxes().iterator();
            var8 = var13;

            while(var18.hasNext()) {
               Box var20 = (Box)var18.next();
               if (var20 instanceof AvcConfigurationBox) {
                  this.configurationBox = var20;
                  AvcConfigurationBox var25 = (AvcConfigurationBox)var20;
                  this.subSampleEncryption = true;
                  var8 = var25.getLengthSizeMinusOne() + 1;
               }

               if (var20 instanceof HevcConfigurationBox) {
                  this.configurationBox = var20;
                  HevcConfigurationBox var22 = (HevcConfigurationBox)var20;
                  this.subSampleEncryption = true;
                  var8 = var22.getLengthSizeMinusOne() + 1;
               }
            }

            BigInteger var19;
            for(var10 = 0; var10 < this.samples.size(); var28 = var19) {
               Sample var26 = (Sample)this.samples.get(var10);
               CencSampleAuxiliaryDataFormat var24 = new CencSampleAuxiliaryDataFormat();
               this.cencSampleAuxiliaryData.add(var24);
               var19 = var28;
               if (this.indexToKey.get(var10) != null) {
                  byte[] var31 = var28.toByteArray();
                  byte[] var21 = new byte[var9];
                  if (var31.length - var9 > 0) {
                     var11 = var31.length - var9;
                  } else {
                     var11 = 0;
                  }

                  if (8 - var31.length < 0) {
                     var12 = 0;
                  } else {
                     var12 = 8 - var31.length;
                  }

                  if (var31.length > var9) {
                     var13 = 8;
                  } else {
                     var13 = var31.length;
                  }

                  System.arraycopy(var31, var11, var21, var12, var13);
                  var24.iv = var21;
                  ByteBuffer var27 = (ByteBuffer)var26.asByteBuffer().rewind();
                  if (this.subSampleEncryption) {
                     if (var7) {
                        var24.pairs = new CencSampleAuxiliaryDataFormat.Pair[]{var24.createPair(var27.remaining(), 0L)};
                     } else {
                        ArrayList var23 = new ArrayList(5);

                        while(var27.remaining() > 0) {
                           var13 = CastUtils.l2i(IsoTypeReaderVariable.read(var27, var8));
                           var12 = var13 + var8;
                           if (var12 >= 112 && !this.isClearNal(var27.duplicate())) {
                              var11 = var12 % 16 + 96;
                           } else {
                              var11 = var12;
                           }

                           var23.add(var24.createPair(var11, (long)(var12 - var11)));
                           var27.position(var27.position() + var13);
                        }

                        var24.pairs = (CencSampleAuxiliaryDataFormat.Pair[])var23.toArray(new CencSampleAuxiliaryDataFormat.Pair[var23.size()]);
                     }
                  }

                  var19 = var28.add(var34);
               }

               ++var10;
            }

            return;
         }

         Map.Entry var29 = (Map.Entry)var14.next();
         if (!(var29.getKey() instanceof CencSampleEncryptionInformationGroupEntry)) {
            this.sampleGroups.put((GroupEntry)var29.getKey(), (long[])var29.getValue());
         }
      }
   }

   public CencEncryptingTrackImpl(Track var1, UUID var2, SecretKey var3, boolean var4) {
      this(var1, var2, Collections.singletonMap(var2, var3), (Map)null, "cenc", var4);
   }

   public void close() throws IOException {
      this.source.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.source.getCompositionTimeEntries();
   }

   public UUID getDefaultKeyId() {
      return this.defaultKeyId;
   }

   public long getDuration() {
      return this.source.getDuration();
   }

   public List<Edit> getEdits() {
      return this.source.getEdits();
   }

   public String getHandler() {
      return this.source.getHandler();
   }

   public String getName() {
      StringBuilder var1 = new StringBuilder("enc(");
      var1.append(this.source.getName());
      var1.append(")");
      return var1.toString();
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.source.getSampleDependencies();
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      // $FF: Couldn't be decompiled
   }

   public long[] getSampleDurations() {
      return this.source.getSampleDurations();
   }

   public List<CencSampleAuxiliaryDataFormat> getSampleEncryptionEntries() {
      return this.cencSampleAuxiliaryData;
   }

   public Map<GroupEntry, long[]> getSampleGroups() {
      return this.sampleGroups;
   }

   public List<Sample> getSamples() {
      return new CencEncryptingSampleList(this.indexToKey, this.source.getSamples(), this.cencSampleAuxiliaryData, this.encryptionAlgo);
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.source.getSubsampleInformationBox();
   }

   public long[] getSyncSamples() {
      return this.source.getSyncSamples();
   }

   public TrackMetaData getTrackMetaData() {
      return this.source.getTrackMetaData();
   }

   public boolean hasSubSampleEncryption() {
      return this.subSampleEncryption;
   }

   public boolean isClearNal(ByteBuffer var1) {
      Object var5 = this.configurationBox;
      boolean var2 = var5 instanceof HevcConfigurationBox;
      boolean var3 = false;
      boolean var4 = false;
      if (!var2) {
         if (var5 instanceof AvcConfigurationBox) {
            H264NalUnitHeader var7 = H264TrackImpl.getNalUnitHeader(var1.slice());
            var2 = var3;
            if (var7.nal_unit_type != 19) {
               var2 = var3;
               if (var7.nal_unit_type != 2) {
                  var2 = var3;
                  if (var7.nal_unit_type != 3) {
                     var2 = var3;
                     if (var7.nal_unit_type != 4) {
                        var2 = var3;
                        if (var7.nal_unit_type != 20) {
                           var2 = var3;
                           if (var7.nal_unit_type != 5) {
                              if (var7.nal_unit_type == 1) {
                                 var2 = var3;
                              } else {
                                 var2 = true;
                              }
                           }
                        }
                     }
                  }
               }
            }

            return var2;
         } else {
            throw new RuntimeException("Subsample encryption is activated but the CencEncryptingTrackImpl can't say if this sample is to be encrypted or not!");
         }
      } else {
         H265NalUnitHeader var6 = H265TrackImpl.getNalUnitHeader(var1.slice());
         if (var6.nalUnitType >= 0) {
            var2 = var4;
            if (var6.nalUnitType <= 9) {
               return var2;
            }
         }

         if (var6.nalUnitType >= 16) {
            var2 = var4;
            if (var6.nalUnitType <= 21) {
               return var2;
            }
         }

         if (var6.nalUnitType >= 16 && var6.nalUnitType <= 21) {
            var2 = var4;
         } else {
            var2 = true;
         }

         return var2;
      }
   }
}
