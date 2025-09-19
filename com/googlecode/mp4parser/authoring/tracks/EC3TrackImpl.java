package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class EC3TrackImpl extends AbstractTrack {
   private static final long MAX_FRAMES_PER_MMAP = 20L;
   private List<BitStreamInfo> bitStreamInfos = new LinkedList();
   private int bitrate;
   private final DataSource dataSource;
   private long[] decodingTimes;
   private int frameSize;
   SampleDescriptionBox sampleDescriptionBox;
   private List<Sample> samples;
   TrackMetaData trackMetaData = new TrackMetaData();

   public EC3TrackImpl(DataSource var1) throws IOException {
      super(var1.toString());
      this.dataSource = var1;
      boolean var2 = false;

      while(!var2) {
         BitStreamInfo var7 = this.readVariables();
         if (var7 == null) {
            throw new IOException();
         }

         Iterator var8 = this.bitStreamInfos.iterator();
         boolean var3 = var2;

         while(var8.hasNext()) {
            BitStreamInfo var6 = (BitStreamInfo)var8.next();
            if (var7.strmtyp != 1 && var6.substreamid == var7.substreamid) {
               var3 = true;
            }
         }

         var2 = var3;
         if (!var3) {
            this.bitStreamInfos.add(var7);
            var2 = var3;
         }
      }

      if (this.bitStreamInfos.size() != 0) {
         int var15 = ((BitStreamInfo)this.bitStreamInfos.get(0)).samplerate;
         this.sampleDescriptionBox = new SampleDescriptionBox();
         AudioSampleEntry var9 = new AudioSampleEntry("ec-3");
         var9.setChannelCount(2);
         long var4 = (long)var15;
         var9.setSampleRate(var4);
         var9.setDataReferenceIndex(1);
         var9.setSampleSize(16);
         EC3SpecificBox var18 = new EC3SpecificBox();
         int[] var19 = new int[this.bitStreamInfos.size()];
         int[] var17 = new int[this.bitStreamInfos.size()];
         Iterator var10 = this.bitStreamInfos.iterator();

         while(var10.hasNext()) {
            BitStreamInfo var11 = (BitStreamInfo)var10.next();
            if (var11.strmtyp == 1) {
               var15 = var11.substreamid;
               int var10002 = var19[var15]++;
               var15 = var11.substreamid;
               int var16 = var11.chanmap;
               var17[var15] = var11.chanmap >> 5 & 255 | var16 >> 6 & 256;
            }
         }

         BitStreamInfo var20;
         for(Iterator var21 = this.bitStreamInfos.iterator(); var21.hasNext(); this.frameSize += var20.frameSize) {
            var20 = (BitStreamInfo)var21.next();
            if (var20.strmtyp != 1) {
               EC3SpecificBox.Entry var12 = new EC3SpecificBox.Entry();
               var12.fscod = var20.fscod;
               var12.bsid = var20.bsid;
               var12.bsmod = var20.bsmod;
               var12.acmod = var20.acmod;
               var12.lfeon = var20.lfeon;
               var12.reserved = 0;
               var12.num_dep_sub = var19[var20.substreamid];
               var12.chan_loc = var17[var20.substreamid];
               var12.reserved2 = 0;
               var18.addEntry(var12);
            }

            this.bitrate += var20.bitrate;
         }

         var18.setDataRate(this.bitrate / 1000);
         var9.addBox(var18);
         this.sampleDescriptionBox.addBox(var9);
         this.trackMetaData.setCreationTime(new Date());
         this.trackMetaData.setModificationTime(new Date());
         this.trackMetaData.setTimescale(var4);
         this.trackMetaData.setVolume(1.0F);
         var1.position(0L);
         List var13 = this.readSamples();
         this.samples = var13;
         long[] var14 = new long[var13.size()];
         this.decodingTimes = var14;
         Arrays.fill(var14, 1536L);
      } else {
         throw new IOException();
      }
   }

   private List<Sample> readSamples() throws IOException {
      int var2 = CastUtils.l2i((this.dataSource.size() - this.dataSource.position()) / (long)this.frameSize);
      ArrayList var3 = new ArrayList(var2);

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.add(new Sample(this, this.frameSize * var1) {
            final EC3TrackImpl this$0;
            private final int val$start;

            {
               this.this$0 = var1;
               this.val$start = var2;
            }

            public ByteBuffer asByteBuffer() {
               try {
                  ByteBuffer var1 = this.this$0.dataSource.map((long)this.val$start, (long)this.this$0.frameSize);
                  return var1;
               } catch (IOException var2) {
                  throw new RuntimeException(var2);
               }
            }

            public long getSize() {
               return (long)this.this$0.frameSize;
            }

            public void writeTo(WritableByteChannel var1) throws IOException {
               this.this$0.dataSource.transferTo((long)this.val$start, (long)this.this$0.frameSize, var1);
            }
         });
      }

      return var3;
   }

   private BitStreamInfo readVariables() throws IOException {
      long var6 = this.dataSource.position();
      ByteBuffer var8 = ByteBuffer.allocate(200);
      this.dataSource.read(var8);
      var8.rewind();
      BitReaderBuffer var10 = new BitReaderBuffer(var8);
      if (var10.readBits(16) != 2935) {
         return null;
      } else {
         BitStreamInfo var9 = new BitStreamInfo();
         var9.strmtyp = var10.readBits(2);
         var9.substreamid = var10.readBits(3);
         var9.frameSize = (var10.readBits(11) + 1) * 2;
         var9.fscod = var10.readBits(2);
         int var2 = -1;
         int var3;
         if (var9.fscod == 3) {
            var2 = var10.readBits(2);
            var3 = 3;
         } else {
            var3 = var10.readBits(2);
         }

         int var1;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     var1 = 0;
                  } else {
                     var1 = 6;
                  }
               } else {
                  var1 = 3;
               }
            } else {
               var1 = 2;
            }
         } else {
            var1 = 1;
         }

         var9.frameSize *= 6 / var1;
         var9.acmod = var10.readBits(3);
         var9.lfeon = var10.readBits(1);
         var9.bsid = var10.readBits(5);
         var10.readBits(5);
         if (1 == var10.readBits(1)) {
            var10.readBits(8);
         }

         if (var9.acmod == 0) {
            var10.readBits(5);
            if (1 == var10.readBits(1)) {
               var10.readBits(8);
            }
         }

         if (1 == var9.strmtyp && 1 == var10.readBits(1)) {
            var9.chanmap = var10.readBits(16);
         }

         if (1 == var10.readBits(1)) {
            if (var9.acmod > 2) {
               var10.readBits(2);
            }

            if (1 == (var9.acmod & 1) && var9.acmod > 2) {
               var10.readBits(3);
               var10.readBits(3);
            }

            if ((var9.acmod & 4) > 0) {
               var10.readBits(3);
               var10.readBits(3);
            }

            if (1 == var9.lfeon && 1 == var10.readBits(1)) {
               var10.readBits(5);
            }

            if (var9.strmtyp == 0) {
               if (1 == var10.readBits(1)) {
                  var10.readBits(6);
               }

               if (var9.acmod == 0 && 1 == var10.readBits(1)) {
                  var10.readBits(6);
               }

               if (1 == var10.readBits(1)) {
                  var10.readBits(6);
               }

               int var4 = var10.readBits(2);
               if (1 == var4) {
                  var10.readBits(5);
               } else if (2 == var4) {
                  var10.readBits(12);
               } else if (3 == var4) {
                  int var5 = var10.readBits(5);
                  if (1 == var10.readBits(1)) {
                     var10.readBits(5);
                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        var10.readBits(4);
                     }

                     if (1 == var10.readBits(1)) {
                        if (1 == var10.readBits(1)) {
                           var10.readBits(4);
                        }

                        if (1 == var10.readBits(1)) {
                           var10.readBits(4);
                        }
                     }
                  }

                  if (1 == var10.readBits(1)) {
                     var10.readBits(5);
                     if (1 == var10.readBits(1)) {
                        var10.readBits(7);
                        if (1 == var10.readBits(1)) {
                           var10.readBits(8);
                        }
                     }
                  }

                  for(var4 = 0; var4 < var5 + 2; ++var4) {
                     var10.readBits(8);
                  }

                  var10.byteSync();
               }

               if (var9.acmod < 2) {
                  if (1 == var10.readBits(1)) {
                     var10.readBits(14);
                  }

                  if (var9.acmod == 0 && 1 == var10.readBits(1)) {
                     var10.readBits(14);
                  }

                  if (1 == var10.readBits(1)) {
                     if (var3 == 0) {
                        var10.readBits(5);
                     } else {
                        for(var3 = 0; var3 < var1; ++var3) {
                           if (1 == var10.readBits(1)) {
                              var10.readBits(5);
                           }
                        }
                     }
                  }
               }
            }
         }

         if (1 == var10.readBits(1)) {
            var9.bsmod = var10.readBits(3);
         }

         var1 = var9.fscod;
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 == 3) {
                     if (var2 != 0) {
                        if (var2 != 1) {
                           if (var2 != 2) {
                              if (var2 == 3) {
                                 var9.samplerate = 0;
                              }
                           } else {
                              var9.samplerate = 16000;
                           }
                        } else {
                           var9.samplerate = 22050;
                        }
                     } else {
                        var9.samplerate = 24000;
                     }
                  }
               } else {
                  var9.samplerate = 32000;
               }
            } else {
               var9.samplerate = 44100;
            }
         } else {
            var9.samplerate = 48000;
         }

         if (var9.samplerate == 0) {
            return null;
         } else {
            var9.bitrate = (int)((double)var9.samplerate / 1536.0 * (double)var9.frameSize * 8.0);
            this.dataSource.position(var6 + (long)var9.frameSize);
            return var9;
         }
      }
   }

   public void close() throws IOException {
      this.dataSource.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return null;
   }

   public String getHandler() {
      return "soun";
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return null;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
   }

   public long[] getSampleDurations() {
      return this.decodingTimes;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return null;
   }

   public long[] getSyncSamples() {
      return null;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("EC3TrackImpl{bitrate=");
      var1.append(this.bitrate);
      var1.append(", bitStreamInfos=");
      var1.append(this.bitStreamInfos);
      var1.append('}');
      return var1.toString();
   }

   public static class BitStreamInfo extends EC3SpecificBox.Entry {
      public int bitrate;
      public int chanmap;
      public int frameSize;
      public int samplerate;
      public int strmtyp;
      public int substreamid;

      public String toString() {
         StringBuilder var1 = new StringBuilder("BitStreamInfo{frameSize=");
         var1.append(this.frameSize);
         var1.append(", substreamid=");
         var1.append(this.substreamid);
         var1.append(", bitrate=");
         var1.append(this.bitrate);
         var1.append(", samplerate=");
         var1.append(this.samplerate);
         var1.append(", strmtyp=");
         var1.append(this.strmtyp);
         var1.append(", chanmap=");
         var1.append(this.chanmap);
         var1.append('}');
         return var1.toString();
      }
   }
}
