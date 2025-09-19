package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.coremedia.iso.boxes.sampleentry.SampleEntry;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.mp4.AbstractDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.ESDescriptorBox;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BaseDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.DecoderConfigDescriptor;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.ESDescriptor;
import com.googlecode.mp4parser.util.Logger;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class AppendTrack extends AbstractTrack {
   private static Logger LOG = Logger.getLogger(AppendTrack.class);
   long[] decodingTimes;
   List<Sample> lists;
   SampleDescriptionBox stsd;
   Track[] tracks;

   public AppendTrack(Track... var1) throws IOException {
      super(appendTracknames(var1));
      this.tracks = var1;
      int var3 = var1.length;

      int var2;
      Track var5;
      for(var2 = 0; var2 < var3; ++var2) {
         var5 = var1[var2];
         SampleDescriptionBox var6 = this.stsd;
         if (var6 == null) {
            var6 = new SampleDescriptionBox();
            this.stsd = var6;
            var6.addBox((Box)var5.getSampleDescriptionBox().getBoxes(SampleEntry.class).get(0));
         } else {
            this.stsd = this.mergeStsds(var6, var5.getSampleDescriptionBox());
         }
      }

      this.lists = new ArrayList();
      var3 = var1.length;

      for(var2 = 0; var2 < var3; ++var2) {
         var5 = var1[var2];
         this.lists.addAll(var5.getSamples());
      }

      int var4 = var1.length;
      var3 = 0;

      for(var2 = 0; var3 < var4; ++var3) {
         var2 += var1[var3].getSampleDurations().length;
      }

      this.decodingTimes = new long[var2];
      var4 = var1.length;
      var2 = 0;

      for(var3 = 0; var2 < var4; ++var2) {
         long[] var7 = var1[var2].getSampleDurations();
         System.arraycopy(var7, 0, this.decodingTimes, var3, var7.length);
         var3 += var7.length;
      }

   }

   public static String appendTracknames(Track... var0) {
      int var2 = var0.length;
      String var3 = "";

      for(int var1 = 0; var1 < var2; ++var1) {
         Track var4 = var0[var1];
         StringBuilder var5 = new StringBuilder(String.valueOf(var3));
         var5.append(var4.getName());
         var5.append(" + ");
         var3 = var5.toString();
      }

      return var3.substring(0, var3.length() - 3);
   }

   private AudioSampleEntry mergeAudioSampleEntries(AudioSampleEntry var1, AudioSampleEntry var2) {
      AudioSampleEntry var3 = new AudioSampleEntry(var2.getType());
      if (var1.getBytesPerFrame() != var2.getBytesPerFrame()) {
         LOG.logError("BytesPerFrame differ");
         return null;
      } else {
         var3.setBytesPerFrame(var1.getBytesPerFrame());
         if (var1.getBytesPerPacket() == var2.getBytesPerPacket()) {
            var3.setBytesPerPacket(var1.getBytesPerPacket());
            if (var1.getBytesPerSample() == var2.getBytesPerSample()) {
               var3.setBytesPerSample(var1.getBytesPerSample());
               if (var1.getChannelCount() == var2.getChannelCount()) {
                  var3.setChannelCount(var1.getChannelCount());
                  if (var1.getPacketSize() == var2.getPacketSize()) {
                     var3.setPacketSize(var1.getPacketSize());
                     if (var1.getCompressionId() == var2.getCompressionId()) {
                        var3.setCompressionId(var1.getCompressionId());
                        if (var1.getSampleRate() == var2.getSampleRate()) {
                           var3.setSampleRate(var1.getSampleRate());
                           if (var1.getSampleSize() == var2.getSampleSize()) {
                              var3.setSampleSize(var1.getSampleSize());
                              if (var1.getSamplesPerPacket() == var2.getSamplesPerPacket()) {
                                 var3.setSamplesPerPacket(var1.getSamplesPerPacket());
                                 if (var1.getSoundVersion() == var2.getSoundVersion()) {
                                    var3.setSoundVersion(var1.getSoundVersion());
                                    if (Arrays.equals(var1.getSoundVersion2Data(), var2.getSoundVersion2Data())) {
                                       var3.setSoundVersion2Data(var1.getSoundVersion2Data());
                                       if (var1.getBoxes().size() == var2.getBoxes().size()) {
                                          Iterator var9 = var1.getBoxes().iterator();
                                          Iterator var4 = var2.getBoxes().iterator();

                                          while(var9.hasNext()) {
                                             Box var10 = (Box)var9.next();
                                             Box var5 = (Box)var4.next();
                                             ByteArrayOutputStream var7 = new ByteArrayOutputStream();
                                             ByteArrayOutputStream var6 = new ByteArrayOutputStream();

                                             try {
                                                var10.getBox(Channels.newChannel(var7));
                                                var5.getBox(Channels.newChannel(var6));
                                             } catch (IOException var8) {
                                                LOG.logWarn(var8.getMessage());
                                                return null;
                                             }

                                             if (Arrays.equals(var7.toByteArray(), var6.toByteArray())) {
                                                var3.addBox(var10);
                                             } else if ("esds".equals(var10.getType()) && "esds".equals(var5.getType())) {
                                                ESDescriptorBox var12 = (ESDescriptorBox)var10;
                                                ESDescriptorBox var11 = (ESDescriptorBox)var5;
                                                var12.setDescriptor(this.mergeDescriptors(var12.getEsDescriptor(), var11.getEsDescriptor()));
                                                var3.addBox(var10);
                                             }
                                          }
                                       }

                                       return var3;
                                    }
                                 }
                              }
                           }
                        }
                     }

                     return null;
                  }

                  LOG.logError("ChannelCount differ");
               }

               return null;
            }

            LOG.logError("BytesPerSample differ");
         }

         return null;
      }
   }

   private ESDescriptor mergeDescriptors(BaseDescriptor var1, BaseDescriptor var2) {
      if (var1 instanceof ESDescriptor && var2 instanceof ESDescriptor) {
         ESDescriptor var5 = (ESDescriptor)var1;
         ESDescriptor var6 = (ESDescriptor)var2;
         if (var5.getURLFlag() != var6.getURLFlag()) {
            return null;
         } else {
            var5.getURLLength();
            var6.getURLLength();
            if (var5.getDependsOnEsId() != var6.getDependsOnEsId()) {
               return null;
            } else if (var5.getEsId() != var6.getEsId()) {
               return null;
            } else if (var5.getoCREsId() != var6.getoCREsId()) {
               return null;
            } else if (var5.getoCRstreamFlag() != var6.getoCRstreamFlag()) {
               return null;
            } else if (var5.getRemoteODFlag() != var6.getRemoteODFlag()) {
               return null;
            } else if (var5.getStreamDependenceFlag() != var6.getStreamDependenceFlag()) {
               return null;
            } else {
               var5.getStreamPriority();
               var6.getStreamPriority();
               if (var5.getURLString() != null) {
                  var5.getURLString().equals(var6.getURLString());
               } else {
                  var6.getURLString();
               }

               label123: {
                  if (var5.getDecoderConfigDescriptor() != null) {
                     if (var5.getDecoderConfigDescriptor().equals(var6.getDecoderConfigDescriptor())) {
                        break label123;
                     }
                  } else if (var6.getDecoderConfigDescriptor() == null) {
                     break label123;
                  }

                  DecoderConfigDescriptor var3 = var5.getDecoderConfigDescriptor();
                  DecoderConfigDescriptor var4 = var6.getDecoderConfigDescriptor();
                  if (var3.getAudioSpecificInfo() != null && var4.getAudioSpecificInfo() != null && !var3.getAudioSpecificInfo().equals(var4.getAudioSpecificInfo())) {
                     return null;
                  }

                  if (var3.getAvgBitRate() != var4.getAvgBitRate()) {
                     var3.setAvgBitRate((var3.getAvgBitRate() + var4.getAvgBitRate()) / 2L);
                  }

                  var3.getBufferSizeDB();
                  var4.getBufferSizeDB();
                  if (var3.getDecoderSpecificInfo() != null) {
                     if (!var3.getDecoderSpecificInfo().equals(var4.getDecoderSpecificInfo())) {
                        return null;
                     }
                  } else if (var4.getDecoderSpecificInfo() != null) {
                     return null;
                  }

                  if (var3.getMaxBitRate() != var4.getMaxBitRate()) {
                     var3.setMaxBitRate(Math.max(var3.getMaxBitRate(), var4.getMaxBitRate()));
                  }

                  if (!var3.getProfileLevelIndicationDescriptors().equals(var4.getProfileLevelIndicationDescriptors())) {
                     return null;
                  }

                  if (var3.getObjectTypeIndication() != var4.getObjectTypeIndication()) {
                     return null;
                  }

                  if (var3.getStreamType() != var4.getStreamType()) {
                     return null;
                  }

                  if (var3.getUpStream() != var4.getUpStream()) {
                     return null;
                  }
               }

               if (var5.getOtherDescriptors() != null) {
                  if (!var5.getOtherDescriptors().equals(var6.getOtherDescriptors())) {
                     return null;
                  }
               } else if (var6.getOtherDescriptors() != null) {
                  return null;
               }

               if (var5.getSlConfigDescriptor() != null) {
                  if (!var5.getSlConfigDescriptor().equals(var6.getSlConfigDescriptor())) {
                     return null;
                  }
               } else if (var6.getSlConfigDescriptor() != null) {
                  return null;
               }

               return var5;
            }
         }
      } else {
         LOG.logError("I can only merge ESDescriptors");
         return null;
      }
   }

   private SampleEntry mergeSampleEntry(SampleEntry var1, SampleEntry var2) {
      if (!var1.getType().equals(var2.getType())) {
         return null;
      } else if (var1 instanceof VisualSampleEntry && var2 instanceof VisualSampleEntry) {
         return this.mergeVisualSampleEntry((VisualSampleEntry)var1, (VisualSampleEntry)var2);
      } else {
         return var1 instanceof AudioSampleEntry && var2 instanceof AudioSampleEntry ? this.mergeAudioSampleEntries((AudioSampleEntry)var1, (AudioSampleEntry)var2) : null;
      }
   }

   private SampleDescriptionBox mergeStsds(SampleDescriptionBox var1, SampleDescriptionBox var2) throws IOException {
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();

      try {
         var1.getBox(Channels.newChannel(var4));
         var2.getBox(Channels.newChannel(var3));
      } catch (IOException var5) {
         LOG.logError(var5.getMessage());
         return null;
      }

      byte[] var8 = var4.toByteArray();
      if (!Arrays.equals(var3.toByteArray(), var8)) {
         SampleEntry var6 = this.mergeSampleEntry((SampleEntry)var1.getBoxes(SampleEntry.class).get(0), (SampleEntry)var2.getBoxes(SampleEntry.class).get(0));
         if (var6 == null) {
            StringBuilder var7 = new StringBuilder("Cannot merge ");
            var7.append(var1.getBoxes(SampleEntry.class).get(0));
            var7.append(" and ");
            var7.append(var2.getBoxes(SampleEntry.class).get(0));
            throw new IOException(var7.toString());
         }

         var1.setBoxes(Collections.singletonList(var6));
      }

      return var1;
   }

   private VisualSampleEntry mergeVisualSampleEntry(VisualSampleEntry var1, VisualSampleEntry var2) {
      VisualSampleEntry var3 = new VisualSampleEntry();
      if (var1.getHorizresolution() != var2.getHorizresolution()) {
         LOG.logError("Horizontal Resolution differs");
         return null;
      } else {
         var3.setHorizresolution(var1.getHorizresolution());
         var3.setCompressorname(var1.getCompressorname());
         if (var1.getDepth() == var2.getDepth()) {
            var3.setDepth(var1.getDepth());
            if (var1.getFrameCount() != var2.getFrameCount()) {
               LOG.logError("frame count differs");
               return null;
            } else {
               var3.setFrameCount(var1.getFrameCount());
               if (var1.getHeight() == var2.getHeight()) {
                  var3.setHeight(var1.getHeight());
                  if (var1.getWidth() != var2.getWidth()) {
                     LOG.logError("width differs");
                     return null;
                  } else {
                     var3.setWidth(var1.getWidth());
                     if (var1.getVertresolution() == var2.getVertresolution()) {
                        var3.setVertresolution(var1.getVertresolution());
                        if (var1.getHorizresolution() != var2.getHorizresolution()) {
                           LOG.logError("horizontal resolution differs");
                           return null;
                        } else {
                           var3.setHorizresolution(var1.getHorizresolution());
                           if (var1.getBoxes().size() == var2.getBoxes().size()) {
                              Iterator var9 = var1.getBoxes().iterator();
                              Iterator var4 = var2.getBoxes().iterator();

                              while(var9.hasNext()) {
                                 Box var5 = (Box)var9.next();
                                 Box var10 = (Box)var4.next();
                                 ByteArrayOutputStream var7 = new ByteArrayOutputStream();
                                 ByteArrayOutputStream var6 = new ByteArrayOutputStream();

                                 try {
                                    var5.getBox(Channels.newChannel(var7));
                                    var10.getBox(Channels.newChannel(var6));
                                 } catch (IOException var8) {
                                    LOG.logWarn(var8.getMessage());
                                    return null;
                                 }

                                 if (Arrays.equals(var7.toByteArray(), var6.toByteArray())) {
                                    var3.addBox(var5);
                                 } else if (var5 instanceof AbstractDescriptorBox && var10 instanceof AbstractDescriptorBox) {
                                    AbstractDescriptorBox var11 = (AbstractDescriptorBox)var5;
                                    var11.setDescriptor(this.mergeDescriptors(var11.getDescriptor(), ((AbstractDescriptorBox)var10).getDescriptor()));
                                    var3.addBox(var5);
                                 }
                              }
                           }

                           return var3;
                        }
                     } else {
                        LOG.logError("vert resolution differs");
                        return null;
                     }
                  }
               } else {
                  LOG.logError("height differs");
                  return null;
               }
            }
         } else {
            LOG.logError("Depth differs");
            return null;
         }
      }
   }

   public void close() throws IOException {
      Track[] var3 = this.tracks;
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1].close();
      }

   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      if (this.tracks[0].getCompositionTimeEntries() != null && !this.tracks[0].getCompositionTimeEntries().isEmpty()) {
         LinkedList var5 = new LinkedList();
         Track[] var4 = this.tracks;
         int var2 = var4.length;

         int var1;
         for(var1 = 0; var1 < var2; ++var1) {
            var5.add(CompositionTimeToSample.blowupCompositionTimes(var4[var1].getCompositionTimeEntries()));
         }

         LinkedList var8 = new LinkedList();
         Iterator var9 = var5.iterator();

         while(var9.hasNext()) {
            int[] var6 = (int[])var9.next();
            var2 = var6.length;

            for(var1 = 0; var1 < var2; ++var1) {
               int var3 = var6[var1];
               if (!var8.isEmpty() && ((CompositionTimeToSample.Entry)var8.getLast()).getOffset() == var3) {
                  CompositionTimeToSample.Entry var7 = (CompositionTimeToSample.Entry)var8.getLast();
                  var7.setCount(var7.getCount() + 1);
               } else {
                  var8.add(new CompositionTimeToSample.Entry(1, var3));
               }
            }
         }

         return var8;
      } else {
         return null;
      }
   }

   public String getHandler() {
      return this.tracks[0].getHandler();
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      Track[] var3 = this.tracks;
      int var1 = 0;
      if (var3[0].getSampleDependencies() != null && !this.tracks[0].getSampleDependencies().isEmpty()) {
         LinkedList var5 = new LinkedList();
         Track[] var4 = this.tracks;

         for(int var2 = var4.length; var1 < var2; ++var1) {
            var5.addAll(var4[var1].getSampleDependencies());
         }

         return var5;
      } else {
         return null;
      }
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.stsd;
   }

   public long[] getSampleDurations() {
      synchronized(this){}

      long[] var1;
      try {
         var1 = this.decodingTimes;
      } finally {
         ;
      }

      return var1;
   }

   public List<Sample> getSamples() {
      return this.lists;
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.tracks[0].getSubsampleInformationBox();
   }

   public long[] getSyncSamples() {
      if (this.tracks[0].getSyncSamples() != null && this.tracks[0].getSyncSamples().length > 0) {
         Track[] var8 = this.tracks;
         int var4 = var8.length;
         int var1 = 0;

         int var2;
         int var3;
         for(var2 = 0; var1 < var4; ++var1) {
            Track var9 = var8[var1];
            if (var9.getSyncSamples() != null) {
               var3 = var9.getSyncSamples().length;
            } else {
               var3 = 0;
            }

            var2 += var3;
         }

         long[] var12 = new long[var2];
         long var6 = 0L;
         Track[] var13 = this.tracks;
         var4 = var13.length;
         var2 = 0;

         for(var1 = 0; var2 < var4; var1 = var3) {
            Track var10 = var13[var2];
            var3 = var1;
            if (var10.getSyncSamples() != null) {
               long[] var11 = var10.getSyncSamples();
               int var5 = var11.length;

               for(var3 = 0; var3 < var5; ++var1) {
                  var12[var1] = var11[var3] + var6;
                  ++var3;
               }

               var3 = var1;
            }

            var6 += (long)var10.getSamples().size();
            ++var2;
         }

         return var12;
      } else {
         return null;
      }
   }

   public TrackMetaData getTrackMetaData() {
      return this.tracks[0].getTrackMetaData();
   }
}
