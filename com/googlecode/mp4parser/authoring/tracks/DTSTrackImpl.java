package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.DTSSpecificBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class DTSTrackImpl extends AbstractTrack {
   private static final int BUFFER = 67108864;
   int bcCoreBitRate = 0;
   int bcCoreChannelMask = 0;
   int bcCoreMaxSampleRate = 0;
   int bitrate;
   int channelCount;
   int channelMask = 0;
   int codecDelayAtMaxFs = 0;
   int coreBitRate = 0;
   int coreChannelMask = 0;
   int coreFramePayloadInBytes = 0;
   int coreMaxSampleRate = 0;
   boolean coreSubStreamPresent = false;
   private int dataOffset = 0;
   private DataSource dataSource;
   DTSSpecificBox ddts = new DTSSpecificBox();
   int extAvgBitrate = 0;
   int extFramePayloadInBytes = 0;
   int extPeakBitrate = 0;
   int extSmoothBuffSize = 0;
   boolean extensionSubStreamPresent = false;
   int frameSize = 0;
   boolean isVBR = false;
   private String lang = "eng";
   int lbrCodingPresent = 0;
   int lsbTrimPercent = 0;
   int maxSampleRate = 0;
   int numExtSubStreams = 0;
   int numFramesTotal = 0;
   int numSamplesOrigAudioAtMaxFs = 0;
   SampleDescriptionBox sampleDescriptionBox;
   private long[] sampleDurations;
   int sampleSize;
   int samplerate;
   private List<Sample> samples;
   int samplesPerFrame;
   int samplesPerFrameAtMaxFs = 0;
   TrackMetaData trackMetaData = new TrackMetaData();
   String type = "none";

   public DTSTrackImpl(DataSource var1) throws IOException {
      super(var1.toString());
      this.dataSource = var1;
      this.parse();
   }

   public DTSTrackImpl(DataSource var1, String var2) throws IOException {
      super(var1.toString());
      this.lang = var2;
      this.dataSource = var1;
      this.parse();
   }

   private List<Sample> generateSamples(DataSource var1, int var2, long var3, int var5) throws IOException {
      LookAhead var8 = new LookAhead(this, var1, (long)var2, var3, var5);
      ArrayList var7 = new ArrayList();

      while(true) {
         ByteBuffer var6 = var8.findNextStart();
         if (var6 == null) {
            System.err.println("all samples found");
            return var7;
         }

         var7.add(new Sample(this, var6) {
            final DTSTrackImpl this$0;
            private final ByteBuffer val$finalSample;

            {
               this.this$0 = var1;
               this.val$finalSample = var2;
            }

            public ByteBuffer asByteBuffer() {
               return this.val$finalSample;
            }

            public long getSize() {
               return (long)this.val$finalSample.rewind().remaining();
            }

            public void writeTo(WritableByteChannel var1) throws IOException {
               var1.write((ByteBuffer)this.val$finalSample.rewind());
            }
         });
      }
   }

   private int getBitRate(int var1) throws IOException {
      short var2;
      switch (var1) {
         case 0:
            var2 = 32;
            break;
         case 1:
            var2 = 56;
            break;
         case 2:
            var2 = 64;
            break;
         case 3:
            var2 = 96;
            break;
         case 4:
            var2 = 112;
            break;
         case 5:
            var2 = 128;
            break;
         case 6:
            var2 = 192;
            break;
         case 7:
            var2 = 224;
            break;
         case 8:
            var2 = 256;
            break;
         case 9:
            var2 = 320;
            break;
         case 10:
            var2 = 384;
            break;
         case 11:
            var2 = 448;
            break;
         case 12:
            var2 = 512;
            break;
         case 13:
            var2 = 576;
            break;
         case 14:
            var2 = 640;
            break;
         case 15:
            var2 = 768;
            break;
         case 16:
            var2 = 960;
            break;
         case 17:
            var2 = 1024;
            break;
         case 18:
            var2 = 1152;
            break;
         case 19:
            var2 = 1280;
            break;
         case 20:
            var2 = 1344;
            break;
         case 21:
            var2 = 1408;
            break;
         case 22:
            var2 = 1411;
            break;
         case 23:
            var2 = 1472;
            break;
         case 24:
            var2 = 1536;
            break;
         case 25:
            var2 = -1;
            break;
         default:
            throw new IOException("Unknown bitrate value");
      }

      return var2;
   }

   private int getSampleRate(int var1) throws IOException {
      char var2;
      switch (var1) {
         case 1:
            var2 = 8000;
            break;
         case 2:
            var2 = 16000;
            break;
         case 3:
            var2 = 32000;
            break;
         case 4:
         case 5:
         case 9:
         case 10:
         default:
            throw new IOException("Unknown Sample Rate");
         case 6:
            var2 = 11025;
            break;
         case 7:
            var2 = 22050;
            break;
         case 8:
            var2 = '걄';
            break;
         case 11:
            var2 = 12000;
            break;
         case 12:
            var2 = 24000;
            break;
         case 13:
            var2 = '뮀';
      }

      return var2;
   }

   private void parse() throws IOException {
      if (this.readVariables()) {
         this.sampleDescriptionBox = new SampleDescriptionBox();
         AudioSampleEntry var1 = new AudioSampleEntry(this.type);
         var1.setChannelCount(this.channelCount);
         var1.setSampleRate((long)this.samplerate);
         var1.setDataReferenceIndex(1);
         var1.setSampleSize(16);
         var1.addBox(this.ddts);
         this.sampleDescriptionBox.addBox(var1);
         this.trackMetaData.setCreationTime(new Date());
         this.trackMetaData.setModificationTime(new Date());
         this.trackMetaData.setLanguage(this.lang);
         this.trackMetaData.setTimescale((long)this.samplerate);
      } else {
         throw new IOException();
      }
   }

   private boolean parseAuprhdr(int var1, ByteBuffer var2) {
      var2.get();
      short var5 = var2.getShort();
      this.maxSampleRate = var2.get() << 16 | var2.getShort() & '\uffff';
      this.numFramesTotal = var2.getInt();
      this.samplesPerFrameAtMaxFs = var2.getShort();
      this.numSamplesOrigAudioAtMaxFs = var2.get() << 32 | var2.getInt() & '\uffff';
      this.channelMask = var2.getShort();
      this.codecDelayAtMaxFs = var2.getShort();
      int var4;
      if ((var5 & 3) == 3) {
         this.bcCoreMaxSampleRate = var2.get() << 16 | var2.getShort() & '\uffff';
         this.bcCoreBitRate = var2.getShort();
         this.bcCoreChannelMask = var2.getShort();
         var4 = 28;
      } else {
         var4 = 21;
      }

      int var3 = var4;
      if ((var5 & 4) > 0) {
         this.lsbTrimPercent = var2.get();
         var3 = var4 + 1;
      }

      var4 = var3;
      if ((var5 & 8) > 0) {
         this.lbrCodingPresent = 1;
         var4 = var3;
      }

      while(var4 < var1) {
         var2.get();
         ++var4;
      }

      return true;
   }

   private boolean parseCoressmd(int var1, ByteBuffer var2) {
      this.coreMaxSampleRate = var2.get() << 16 | var2.getShort() & '\uffff';
      this.coreBitRate = var2.getShort();
      this.coreChannelMask = var2.getShort();
      this.coreFramePayloadInBytes = var2.getInt();

      for(int var3 = 11; var3 < var1; ++var3) {
         var2.get();
      }

      return true;
   }

   private void parseDtshdhdr(int var1, ByteBuffer var2) {
      var2.getInt();
      var2.get();
      var2.getInt();
      var2.get();
      short var4 = var2.getShort();
      var2.get();
      int var3 = var2.get();
      this.numExtSubStreams = var3;
      if ((var4 & 1) == 1) {
         this.isVBR = true;
      }

      if ((var4 & 8) == 8) {
         this.coreSubStreamPresent = true;
      }

      if ((var4 & 16) == 16) {
         this.extensionSubStreamPresent = true;
         this.numExtSubStreams = var3 + 1;
      } else {
         this.numExtSubStreams = 0;
      }

      for(var3 = 14; var3 < var1; ++var3) {
         var2.get();
      }

   }

   private boolean parseExtssmd(int var1, ByteBuffer var2) {
      this.extAvgBitrate = var2.get() << 16 | var2.getShort() & '\uffff';
      int var3;
      if (this.isVBR) {
         this.extPeakBitrate = var2.get() << 16 | var2.getShort() & '\uffff';
         this.extSmoothBuffSize = var2.getShort();
         var3 = 8;
      } else {
         this.extFramePayloadInBytes = var2.getInt();
         var3 = 7;
      }

      while(var3 < var1) {
         var2.get();
         ++var3;
      }

      return true;
   }

   private boolean readVariables() throws IOException {
      ByteBuffer var19 = this.dataSource.map(0L, 25000L);
      int var1 = var19.getInt();
      int var2 = var19.getInt();
      if (var1 == 1146377032 && var2 == 1145586770) {
         int var4;
         int var5;
         while((var1 != 1398035021 || var2 != 1145132097) && var19.remaining() > 100) {
            var5 = (int)var19.getLong();
            if (var1 == 1146377032 && var2 == 1145586770) {
               this.parseDtshdhdr(var5, var19);
            } else if (var1 == 1129271877 && var2 == 1397968196) {
               if (!this.parseCoressmd(var5, var19)) {
                  return false;
               }
            } else {
               var4 = 0;
               if (var1 == 1096110162 && var2 == 759710802) {
                  if (!this.parseAuprhdr(var5, var19)) {
                     return false;
                  }
               } else {
                  label544: {
                     int var3 = var4;
                     if (var1 == 1163416659) {
                        var3 = var4;
                        if (var2 == 1398754628) {
                           if (!this.parseExtssmd(var5, var19)) {
                              return false;
                           }
                           break label544;
                        }
                     }

                     while(var3 < var5) {
                        var19.get();
                        ++var3;
                     }
                  }
               }
            }

            var1 = var19.getInt();
            var2 = var19.getInt();
         }

         long var17 = var19.getLong();
         this.dataOffset = var19.position();
         boolean var21 = false;
         int var8 = -1;
         int var7 = -1;
         byte var14 = -1;
         boolean var11 = false;
         boolean var13 = false;
         int var12 = 0;
         boolean var10 = false;
         boolean var9 = false;
         boolean var23 = false;
         var5 = 0;
         boolean var6 = false;
         boolean var22 = false;

         while(true) {
            while(true) {
               while(!var21) {
                  boolean var24 = var6;
                  int var15 = var19.position();
                  int var16 = var19.getInt();
                  BitReaderBuffer var20;
                  if (var16 == 2147385345) {
                     if (var8 != 1) {
                        var20 = new BitReaderBuffer(var19);
                        var5 = var20.readBits(1);
                        var4 = var20.readBits(5);
                        var8 = var20.readBits(1);
                        if (var5 != 1 || var4 != 31 || var8 != 0) {
                           return false;
                        }

                        this.samplesPerFrame = (var20.readBits(7) + 1) * 32;
                        var4 = var20.readBits(14);
                        this.frameSize += var4 + 1;
                        var7 = var20.readBits(6);
                        this.samplerate = this.getSampleRate(var20.readBits(4));
                        this.bitrate = this.getBitRate(var20.readBits(5));
                        if (var20.readBits(1) != 0) {
                           return false;
                        }

                        var20.readBits(1);
                        var20.readBits(1);
                        var20.readBits(1);
                        var20.readBits(1);
                        var5 = var20.readBits(3);
                        var12 = var20.readBits(1);
                        var20.readBits(1);
                        var20.readBits(2);
                        var20.readBits(1);
                        if (var8 == 1) {
                           var20.readBits(16);
                        }

                        var20.readBits(1);
                        var16 = var20.readBits(4);
                        var20.readBits(2);
                        var8 = var20.readBits(3);
                        if (var8 != 0 && var8 != 1) {
                           if (var8 != 2 && var8 != 3) {
                              if (var8 != 5 && var8 != 6) {
                                 return false;
                              }

                              this.sampleSize = 24;
                           } else {
                              this.sampleSize = 20;
                           }
                        } else {
                           this.sampleSize = 16;
                        }

                        var20.readBits(1);
                        var20.readBits(1);
                        if (var16 != 6) {
                           if (var16 != 7) {
                              var20.readBits(4);
                           } else {
                              var20.readBits(4);
                           }
                        } else {
                           var20.readBits(4);
                        }

                        var19.position(var15 + var4 + 1);
                        var8 = 1;
                     } else {
                        var21 = true;
                     }
                  } else {
                     if (var16 != 1683496997) {
                        StringBuilder var32 = new StringBuilder("No DTS_SYNCWORD_* found at ");
                        var32.append(var19.position());
                        throw new IOException(var32.toString());
                     }

                     var14 = (byte)var8;
                     if (var8 == -1) {
                        this.samplesPerFrame = this.samplesPerFrameAtMaxFs;
                        var14 = 0;
                     }

                     var20 = new BitReaderBuffer(var19);
                     var20.readBits(8);
                     var20.readBits(2);
                     byte var27;
                     if (var20.readBits(1) == 0) {
                        var8 = 8;
                        var27 = 16;
                     } else {
                        var8 = 12;
                        var27 = 20;
                     }

                     var16 = var20.readBits(var8);
                     var8 = var20.readBits(var27) + 1;
                     var19.position(var15 + var16 + 1);
                     var16 = var19.getInt();
                     if (var16 == 1515870810) {
                        if (var13) {
                           var21 = true;
                        }

                        var13 = true;
                        var6 = var23;
                        var23 = var24;
                     } else if (var16 == 1191201283) {
                        if (var23) {
                           var21 = true;
                        }

                        var6 = true;
                        var23 = var24;
                     } else {
                        var6 = var23;
                        if (var16 == 496366178) {
                           if (var24) {
                              var21 = true;
                           }

                           var23 = true;
                        } else if (var16 == 1700671838) {
                           if (var22) {
                              var21 = true;
                           }

                           var23 = var24;
                           var22 = true;
                        } else {
                           var23 = var24;
                           if (var16 == 176167201) {
                              if (var10) {
                                 var21 = true;
                              }

                              var10 = true;
                           } else if (var16 == 1101174087) {
                              if (var11) {
                                 var21 = true;
                              }

                              var11 = true;
                           } else if (var16 == 45126241) {
                              if (var9) {
                                 var21 = true;
                              }

                              var9 = true;
                           }
                        }
                     }

                     if (!var21) {
                        this.frameSize += var8;
                     }

                     var19.position(var15 + var8);
                     var24 = var6;
                     var6 = var23;
                     byte var28 = 1;
                     var8 = var14;
                     var14 = var28;
                     var23 = var24;
                  }
               }

               var1 = this.samplesPerFrame;
               byte var26;
               if (var1 != 512) {
                  if (var1 != 1024) {
                     if (var1 != 2048) {
                        if (var1 != 4096) {
                           var26 = -1;
                        } else {
                           var26 = 3;
                        }
                     } else {
                        var26 = 2;
                     }
                  } else {
                     var26 = 1;
                  }
               } else {
                  var26 = 0;
               }

               if (var26 == -1) {
                  return false;
               }

               int var29 = var7;
               if (var7 != 0) {
                  var29 = var7;
                  if (var7 != 2) {
                     var29 = var7;
                     switch (var7) {
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                           break;
                        default:
                           var29 = 31;
                     }
                  }
               }

               byte var25;
               if (var8 == 0) {
                  label456: {
                     label455: {
                        if (var11) {
                           if (!var9) {
                              this.type = "dtsl";
                              var25 = 17;
                              break label456;
                           }

                           this.type = "dtsh";
                        } else {
                           if (var10) {
                              this.type = "dtse";
                              var25 = 18;
                              break label456;
                           }

                           if (!var9) {
                              break label455;
                           }

                           this.type = "dtsh";
                           if (!var23 && !var11) {
                              var25 = 19;
                              break label456;
                           }

                           if (var23 && !var11) {
                              var25 = 20;
                              break label456;
                           }

                           if (var23 || !var11) {
                              break label455;
                           }
                        }

                        var25 = 21;
                        break label456;
                     }

                     var25 = 0;
                  }

                  this.samplerate = this.maxSampleRate;
                  this.sampleSize = 24;
               } else {
                  label436: {
                     if (var14 < 1) {
                        if (var12 <= 0) {
                           this.type = "dtsc";
                           var25 = 1;
                           break label436;
                        }

                        if (var5 == 0) {
                           this.type = "dtsc";
                           var25 = 2;
                           break label436;
                        }

                        if (var5 == 2) {
                           this.type = "dtsc";
                           var25 = 4;
                           break label436;
                        }

                        if (var5 == 6) {
                           this.type = "dtsh";
                           var25 = 3;
                           break label436;
                        }

                        this.type = "dtsh";
                     } else {
                        this.type = "dtsh";
                        if (var12 == 0) {
                           if (!var9 && var23 && !var6 && !var22 && !var11 && !var10) {
                              var25 = 5;
                              break label436;
                           }

                           if (!var9 && !var23 && !var6 && var22 && !var11 && !var10) {
                              var25 = 6;
                              break label436;
                           }

                           if (!var9 && var23 && !var6 && var22 && !var11 && !var10) {
                              var25 = 9;
                              break label436;
                           }

                           if (!var9 && !var23 && var6 && !var22 && !var11 && !var10) {
                              var25 = 10;
                              break label436;
                           }

                           if (!var9 && var23 && var6 && !var22 && !var11 && !var10) {
                              var25 = 13;
                              break label436;
                           }

                           if (!var9 && !var23 && !var6 && !var22 && var11 && !var10) {
                              var25 = 14;
                              break label436;
                           }
                        } else {
                           if (var5 == 0 && !var9 && !var23 && !var6 && var22 && !var11 && !var10) {
                              var25 = 7;
                              break label436;
                           }

                           if (var5 == 6 && !var9 && !var23 && !var6 && var22 && !var11 && !var10) {
                              var25 = 8;
                              break label436;
                           }

                           if (var5 == 0 && !var9 && !var23 && var6 && !var22 && !var11 && !var10) {
                              var25 = 11;
                              break label436;
                           }

                           if (var5 == 6 && !var9 && !var23 && var6 && !var22 && !var11 && !var10) {
                              var25 = 12;
                              break label436;
                           }

                           if (var5 == 0 && !var9 && !var23 && !var6 && !var22 && var11 && !var10) {
                              var25 = 15;
                              break label436;
                           }

                           if (var5 == 2 && !var9 && !var23 && !var6 && !var22 && var11 && !var10) {
                              var25 = 16;
                              break label436;
                           }
                        }
                     }

                     var25 = 0;
                  }
               }

               this.ddts.setDTSSamplingFrequency((long)this.maxSampleRate);
               if (this.isVBR) {
                  this.ddts.setMaxBitRate((long)((this.coreBitRate + this.extPeakBitrate) * 1000));
               } else {
                  this.ddts.setMaxBitRate((long)((this.coreBitRate + this.extAvgBitrate) * 1000));
               }

               this.ddts.setAvgBitRate((long)((this.coreBitRate + this.extAvgBitrate) * 1000));
               this.ddts.setPcmSampleDepth(this.sampleSize);
               this.ddts.setFrameDuration(var26);
               this.ddts.setStreamConstruction(var25);
               var1 = this.coreChannelMask;
               if ((var1 & 8) <= 0 && (var1 & 4096) <= 0) {
                  this.ddts.setCoreLFEPresent(0);
               } else {
                  this.ddts.setCoreLFEPresent(1);
               }

               this.ddts.setCoreLayout(var29);
               this.ddts.setCoreSize(this.coreFramePayloadInBytes);
               this.ddts.setStereoDownmix(0);
               this.ddts.setRepresentationType(4);
               this.ddts.setChannelLayout(this.channelMask);
               if (this.coreMaxSampleRate > 0 && this.extAvgBitrate > 0) {
                  this.ddts.setMultiAssetFlag(1);
               } else {
                  this.ddts.setMultiAssetFlag(0);
               }

               this.ddts.setLBRDurationMod(this.lbrCodingPresent);
               this.ddts.setReservedBoxPresent(0);
               this.channelCount = 0;

               for(var1 = 0; var1 < 16; ++var1) {
                  if ((this.channelMask >> var1 & 1) == 1) {
                     if (var1 != 0 && var1 != 12 && var1 != 14 && var1 != 3 && var1 != 4 && var1 != 7 && var1 != 8) {
                        this.channelCount += 2;
                     } else {
                        ++this.channelCount;
                     }
                  }
               }

               List var30 = this.generateSamples(this.dataSource, this.dataOffset, var17, var8);
               this.samples = var30;
               long[] var31 = new long[var30.size()];
               this.sampleDurations = var31;
               Arrays.fill(var31, (long)this.samplesPerFrame);
               return true;
            }
         }
      } else {
         throw new IOException("data does not start with 'DTSHDHDR' as required for a DTS-HD file");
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
      return this.sampleDurations;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public long[] getSyncSamples() {
      return null;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   class LookAhead {
      ByteBuffer buffer;
      long bufferStartPos;
      private final int corePresent;
      long dataEnd;
      DataSource dataSource;
      int inBufferPos;
      long start;
      final DTSTrackImpl this$0;

      LookAhead(DTSTrackImpl var1, DataSource var2, long var3, long var5, int var7) throws IOException {
         this.this$0 = var1;
         this.inBufferPos = 0;
         this.dataSource = var2;
         this.bufferStartPos = var3;
         this.dataEnd = var5 + var3;
         this.corePresent = var7;
         this.fillBuffer();
      }

      private void discardByte() {
         ++this.inBufferPos;
      }

      private void discardNext4AndMarkStart() {
         long var2 = this.bufferStartPos;
         int var1 = this.inBufferPos;
         this.start = var2 + (long)var1;
         this.inBufferPos = var1 + 4;
      }

      private void discardQWord() {
         this.inBufferPos += 4;
      }

      private void fillBuffer() throws IOException {
         System.err.println("Fill Buffer");
         DataSource var3 = this.dataSource;
         long var1 = this.bufferStartPos;
         this.buffer = var3.map(var1, Math.min(this.dataEnd - var1, 67108864L));
      }

      private ByteBuffer getSample() {
         long var1 = this.start;
         long var3 = this.bufferStartPos;
         if (var1 >= var3) {
            this.buffer.position((int)(var1 - var3));
            ByteBuffer var5 = this.buffer.slice();
            var5.limit((int)((long)this.inBufferPos - (this.start - this.bufferStartPos)));
            ByteBuffer var6 = (ByteBuffer)var5;
            return var5;
         } else {
            throw new RuntimeException("damn! NAL exceeds buffer");
         }
      }

      private boolean nextFourEquals(byte var1, byte var2, byte var3, byte var4) throws IOException {
         int var6 = this.buffer.limit();
         int var5 = this.inBufferPos;
         if (var6 - var5 >= 4) {
            return this.buffer.get(var5) == var1 && this.buffer.get(this.inBufferPos + 1) == var2 && this.buffer.get(this.inBufferPos + 2) == var3 && this.buffer.get(this.inBufferPos + 3) == var4;
         } else if (this.bufferStartPos + (long)var5 + 4L < this.dataSource.size()) {
            return false;
         } else {
            throw new EOFException();
         }
      }

      private boolean nextFourEquals0x64582025() throws IOException {
         return this.nextFourEquals((byte)100, (byte)88, (byte)32, (byte)37);
      }

      private boolean nextFourEquals0x64582025orEof() throws IOException {
         return this.nextFourEqualsOrEof((byte)100, (byte)88, (byte)32, (byte)37);
      }

      private boolean nextFourEquals0x7FFE8001() throws IOException {
         return this.nextFourEquals((byte)127, (byte)-2, (byte)-128, (byte)1);
      }

      private boolean nextFourEquals0x7FFE8001orEof() throws IOException {
         return this.nextFourEqualsOrEof((byte)127, (byte)-2, (byte)-128, (byte)1);
      }

      private boolean nextFourEqualsOrEof(byte var1, byte var2, byte var3, byte var4) throws IOException {
         int var5 = this.buffer.limit();
         int var6 = this.inBufferPos;
         if (var5 - var6 >= 4) {
            if ((this.bufferStartPos + (long)var6) % 1048576L == 0L) {
               PrintStream var14 = System.err;
               StringBuilder var13 = new StringBuilder();
               var13.append((this.bufferStartPos + (long)this.inBufferPos) / 1024L / 1024L);
               var14.println(var13.toString());
            }

            return this.buffer.get(this.inBufferPos) == var1 && this.buffer.get(this.inBufferPos + 1) == var2 && this.buffer.get(this.inBufferPos + 2) == var3 && this.buffer.get(this.inBufferPos + 3) == var4;
         } else {
            long var9 = this.bufferStartPos;
            long var7 = (long)var6;
            long var11 = this.dataEnd;
            if (var7 + var9 + 4L > var11) {
               return var9 + (long)var6 == var11;
            } else {
               this.bufferStartPos = this.start;
               this.inBufferPos = 0;
               this.fillBuffer();
               return this.nextFourEquals0x7FFE8001();
            }
         }
      }

      public ByteBuffer findNextStart() throws IOException {
         boolean var10001;
         while(true) {
            label81: {
               try {
                  if (this.corePresent == 1) {
                     if (!this.nextFourEquals0x7FFE8001()) {
                        break label81;
                     }
                     break;
                  }
               } catch (EOFException var9) {
                  var10001 = false;
                  return null;
               }

               try {
                  if (this.nextFourEquals0x64582025()) {
                     break;
                  }
               } catch (EOFException var8) {
                  var10001 = false;
                  return null;
               }
            }

            try {
               this.discardByte();
            } catch (EOFException var7) {
               var10001 = false;
               return null;
            }
         }

         try {
            this.discardNext4AndMarkStart();
         } catch (EOFException var4) {
            var10001 = false;
            return null;
         }

         while(true) {
            label80: {
               try {
                  if (this.corePresent == 1) {
                     if (!this.nextFourEquals0x7FFE8001orEof()) {
                        break label80;
                     }
                     break;
                  }
               } catch (EOFException var6) {
                  var10001 = false;
                  return null;
               }

               try {
                  if (this.nextFourEquals0x64582025orEof()) {
                     break;
                  }
               } catch (EOFException var5) {
                  var10001 = false;
                  return null;
               }
            }

            try {
               this.discardQWord();
            } catch (EOFException var3) {
               var10001 = false;
               return null;
            }
         }

         try {
            return this.getSample();
         } catch (EOFException var2) {
            var10001 = false;
            return null;
         }
      }
   }
}
