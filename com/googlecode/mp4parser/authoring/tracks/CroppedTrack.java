package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.coremedia.iso.boxes.TimeToSampleBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class CroppedTrack extends AbstractTrack {
   static final boolean $assertionsDisabled = false;
   private int fromSample;
   Track origTrack;
   private int toSample;

   public CroppedTrack(Track var1, long var2, long var4) {
      StringBuilder var6 = new StringBuilder("crop(");
      var6.append(var1.getName());
      var6.append(")");
      super(var6.toString());
      this.origTrack = var1;
      this.fromSample = (int)var2;
      this.toSample = (int)var4;
   }

   static List<CompositionTimeToSample.Entry> getCompositionTimeEntries(List<CompositionTimeToSample.Entry> var0, long var1, long var3) {
      if (var0 != null && !var0.isEmpty()) {
         long var6 = 0L;
         ListIterator var8 = var0.listIterator();
         ArrayList var9 = new ArrayList();

         while(true) {
            CompositionTimeToSample.Entry var10 = (CompositionTimeToSample.Entry)var8.next();
            if ((long)var10.getCount() + var6 > var1) {
               if ((long)var10.getCount() + var6 >= var3) {
                  var9.add(new CompositionTimeToSample.Entry((int)(var3 - var1), var10.getOffset()));
                  return var9;
               } else {
                  var9.add(new CompositionTimeToSample.Entry((int)((long)var10.getCount() + var6 - var1), var10.getOffset()));
                  int var5 = var10.getCount();

                  while(true) {
                     var6 += (long)var5;
                     if (!var8.hasNext()) {
                        break;
                     }

                     var10 = (CompositionTimeToSample.Entry)var8.next();
                     if ((long)var10.getCount() + var6 >= var3) {
                        break;
                     }

                     var9.add(var10);
                     var5 = var10.getCount();
                  }

                  var9.add(new CompositionTimeToSample.Entry((int)(var3 - var6), var10.getOffset()));
                  return var9;
               }
            }

            var6 += (long)var10.getCount();
         }
      } else {
         return null;
      }
   }

   static List<TimeToSampleBox.Entry> getDecodingTimeEntries(List<TimeToSampleBox.Entry> var0, long var1, long var3) {
      if (var0 != null && !var0.isEmpty()) {
         long var5 = 0L;
         ListIterator var7 = var0.listIterator();
         LinkedList var8 = new LinkedList();

         while(true) {
            TimeToSampleBox.Entry var9 = (TimeToSampleBox.Entry)var7.next();
            if (var9.getCount() + var5 > var1) {
               if (var9.getCount() + var5 >= var3) {
                  var8.add(new TimeToSampleBox.Entry(var3 - var1, var9.getDelta()));
                  return var8;
               } else {
                  var8.add(new TimeToSampleBox.Entry(var9.getCount() + var5 - var1, var9.getDelta()));
                  var1 = var9.getCount();

                  while(true) {
                     var5 += var1;
                     if (!var7.hasNext()) {
                        break;
                     }

                     var9 = (TimeToSampleBox.Entry)var7.next();
                     if (var9.getCount() + var5 >= var3) {
                        break;
                     }

                     var8.add(var9);
                     var1 = var9.getCount();
                  }

                  var8.add(new TimeToSampleBox.Entry(var3 - var5, var9.getDelta()));
                  return var8;
               }
            }

            var5 += var9.getCount();
         }
      } else {
         return null;
      }
   }

   public void close() throws IOException {
      this.origTrack.close();
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return getCompositionTimeEntries(this.origTrack.getCompositionTimeEntries(), (long)this.fromSample, (long)this.toSample);
   }

   public String getHandler() {
      return this.origTrack.getHandler();
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.origTrack.getSampleDependencies() != null && !this.origTrack.getSampleDependencies().isEmpty() ? this.origTrack.getSampleDependencies().subList(this.fromSample, this.toSample) : null;
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.origTrack.getSampleDescriptionBox();
   }

   public long[] getSampleDurations() {
      synchronized(this){}

      long[] var2;
      try {
         int var1 = this.toSample - this.fromSample;
         var2 = new long[var1];
         System.arraycopy(this.origTrack.getSampleDurations(), this.fromSample, var2, 0, var1);
      } finally {
         ;
      }

      return var2;
   }

   public List<Sample> getSamples() {
      return this.origTrack.getSamples().subList(this.fromSample, this.toSample);
   }

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.origTrack.getSubsampleInformationBox();
   }

   public long[] getSyncSamples() {
      synchronized(this){}

      Throwable var10000;
      label478: {
         int var4;
         long[] var5;
         boolean var10001;
         try {
            if (this.origTrack.getSyncSamples() == null) {
               return null;
            }

            var5 = this.origTrack.getSyncSamples();
            var4 = var5.length;
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label478;
         }

         byte var3 = 0;
         int var1 = 0;

         int var2;
         while(true) {
            var2 = var4;

            label462: {
               try {
                  if (var1 >= var5.length) {
                     break;
                  }

                  if (var5[var1] >= (long)this.fromSample) {
                     break label462;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label478;
               }

               ++var1;
               continue;
            }

            var2 = var4;
            break;
         }

         for(; var2 > 0; --var2) {
            try {
               if ((long)this.toSample >= var5[var2 - 1]) {
                  break;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label478;
            }
         }

         var2 -= var1;

         try {
            var5 = new long[var2];
            System.arraycopy(this.origTrack.getSyncSamples(), var1, var5, 0, var2);
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label478;
         }

         var1 = var3;

         while(true) {
            if (var1 >= var2) {
               return var5;
            }

            try {
               var5[var1] -= (long)this.fromSample;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break;
            }

            ++var1;
         }
      }

      Throwable var36 = var10000;
      throw var36;
   }

   public TrackMetaData getTrackMetaData() {
      return this.origTrack.getTrackMetaData();
   }
}
