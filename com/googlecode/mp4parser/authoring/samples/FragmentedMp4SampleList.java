package com.googlecode.mp4parser.authoring.samples;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.TrackBox;
import com.coremedia.iso.boxes.fragment.MovieFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackExtendsBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentBox;
import com.coremedia.iso.boxes.fragment.TrackFragmentHeaderBox;
import com.coremedia.iso.boxes.fragment.TrackRunBox;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class FragmentedMp4SampleList extends AbstractList<Sample> {
   private List<TrackFragmentBox> allTrafs;
   private int[] firstSamples;
   IsoFile[] fragments;
   private SoftReference<Sample>[] sampleCache;
   private int size_ = -1;
   Container topLevel;
   TrackBox trackBox = null;
   TrackExtendsBox trex = null;
   private Map<TrackRunBox, SoftReference<ByteBuffer>> trunDataCache = new HashMap();

   public FragmentedMp4SampleList(long var1, Container var3, IsoFile... var4) {
      this.topLevel = var3;
      this.fragments = var4;
      Iterator var5 = Path.getPaths(var3, "moov[0]/trak").iterator();

      while(var5.hasNext()) {
         TrackBox var8 = (TrackBox)var5.next();
         if (var8.getTrackHeaderBox().getTrackId() == var1) {
            this.trackBox = var8;
         }
      }

      if (this.trackBox != null) {
         Iterator var9 = Path.getPaths(var3, "moov[0]/mvex[0]/trex").iterator();

         while(var9.hasNext()) {
            TrackExtendsBox var7 = (TrackExtendsBox)var9.next();
            if (var7.getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
               this.trex = var7;
            }
         }

         this.sampleCache = new SoftReference[this.size()];
         this.initAllFragments();
      } else {
         StringBuilder var6 = new StringBuilder("This MP4 does not contain track ");
         var6.append(var1);
         throw new RuntimeException(var6.toString());
      }
   }

   private int getTrafSize(TrackFragmentBox var1) {
      List var6 = var1.getBoxes();
      int var2 = 0;

      int var3;
      int var4;
      for(var3 = 0; var2 < var6.size(); var3 = var4) {
         Box var5 = (Box)var6.get(var2);
         var4 = var3;
         if (var5 instanceof TrackRunBox) {
            var4 = var3 + CastUtils.l2i(((TrackRunBox)var5).getSampleCount());
         }

         ++var2;
      }

      return var3;
   }

   private List<TrackFragmentBox> initAllFragments() {
      List var4 = this.allTrafs;
      if (var4 != null) {
         return var4;
      } else {
         ArrayList var10 = new ArrayList();
         Iterator var7 = this.topLevel.getBoxes(MovieFragmentBox.class).iterator();

         Iterator var6;
         while(var7.hasNext()) {
            var6 = ((MovieFragmentBox)var7.next()).getBoxes(TrackFragmentBox.class).iterator();

            while(var6.hasNext()) {
               TrackFragmentBox var5 = (TrackFragmentBox)var6.next();
               if (var5.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                  var10.add(var5);
               }
            }
         }

         IsoFile[] var8 = this.fragments;
         int var2 = 0;
         int var1;
         if (var8 != null) {
            int var3 = var8.length;

            for(var1 = 0; var1 < var3; ++var1) {
               var6 = var8[var1].getBoxes(MovieFragmentBox.class).iterator();

               while(var6.hasNext()) {
                  Iterator var11 = ((MovieFragmentBox)var6.next()).getBoxes(TrackFragmentBox.class).iterator();

                  while(var11.hasNext()) {
                     TrackFragmentBox var12 = (TrackFragmentBox)var11.next();
                     if (var12.getTrackFragmentHeaderBox().getTrackId() == this.trackBox.getTrackHeaderBox().getTrackId()) {
                        var10.add(var12);
                     }
                  }
               }
            }
         }

         this.allTrafs = var10;
         this.firstSamples = new int[var10.size()];
         byte var9 = 1;
         var1 = var2;

         for(var2 = var9; var1 < this.allTrafs.size(); ++var1) {
            this.firstSamples[var1] = var2;
            var2 += this.getTrafSize((TrackFragmentBox)this.allTrafs.get(var1));
         }

         return var10;
      }
   }

   public Sample get(int var1) {
      SoftReference[] var15 = this.sampleCache;
      Sample var21;
      if (var15[var1] != null) {
         var21 = (Sample)var15[var1].get();
         if (var21 != null) {
            return var21;
         }
      }

      int var3 = var1 + 1;

      int var2;
      for(var2 = this.firstSamples.length - 1; var3 - this.firstSamples[var2] < 0; --var2) {
      }

      TrackFragmentBox var22 = (TrackFragmentBox)this.allTrafs.get(var2);
      int var5 = this.firstSamples[var2];
      MovieFragmentBox var16 = (MovieFragmentBox)var22.getParent();
      Iterator var17 = var22.getBoxes().iterator();
      var2 = 0;

      while(var17.hasNext()) {
         Box var18 = (Box)var17.next();
         if (var18 instanceof TrackRunBox) {
            TrackRunBox var30 = (TrackRunBox)var18;
            int var6 = var30.getEntries().size();
            int var4 = var3 - var5 - var2;
            if (var6 > var4) {
               List var28 = var30.getEntries();
               TrackFragmentHeaderBox var19 = var22.getTrackFragmentHeaderBox();
               boolean var13 = var30.isSampleSizePresent();
               boolean var14 = var19.hasDefaultSampleSize();
               long var9 = 0L;
               long var7;
               if (!var13) {
                  if (var14) {
                     var7 = var19.getDefaultSampleSize();
                  } else {
                     TrackExtendsBox var23 = this.trex;
                     if (var23 == null) {
                        throw new RuntimeException("File doesn't contain trex box but track fragments aren't fully self contained. Cannot determine sample size.");
                     }

                     var7 = var23.getDefaultSampleSize();
                  }
               } else {
                  var7 = 0L;
               }

               SoftReference var24 = (SoftReference)this.trunDataCache.get(var30);
               ByteBuffer var26;
               if (var24 != null) {
                  var26 = (ByteBuffer)var24.get();
               } else {
                  var26 = null;
               }

               if (var26 == null) {
                  Object var29 = var16;
                  if (var19.hasBaseDataOffset()) {
                     var9 = 0L + var19.getBaseDataOffset();
                     var29 = var16.getParent();
                  }

                  long var11 = var9;
                  if (var30.isDataOffsetPresent()) {
                     var11 = var9 + (long)var30.getDataOffset();
                  }

                  Iterator var25 = var28.iterator();
                  var2 = 0;

                  while(var25.hasNext()) {
                     TrackRunBox.Entry var31 = (TrackRunBox.Entry)var25.next();
                     if (var13) {
                        var2 = (int)((long)var2 + var31.getSampleSize());
                     } else {
                        var2 = (int)((long)var2 + var7);
                     }
                  }

                  var9 = (long)var2;

                  try {
                     var26 = ((Container)var29).getByteBuffer(var11, var9);
                     Map var27 = this.trunDataCache;
                     SoftReference var32 = new SoftReference(var26);
                     var27.put(var30, var32);
                  } catch (IOException var20) {
                     throw new RuntimeException(var20);
                  }
               }

               var2 = 0;

               for(var3 = 0; var2 < var4; ++var2) {
                  if (var13) {
                     var9 = (long)var3 + ((TrackRunBox.Entry)var28.get(var2)).getSampleSize();
                  } else {
                     var9 = (long)var3 + var7;
                  }

                  var3 = (int)var9;
               }

               if (var13) {
                  var7 = ((TrackRunBox.Entry)var28.get(var4)).getSampleSize();
               }

               var21 = new Sample(this, var7, var26, var3) {
                  final FragmentedMp4SampleList this$0;
                  private final int val$finalOffset;
                  private final ByteBuffer val$finalTrunData;
                  private final long val$sampleSize;

                  {
                     this.this$0 = var1;
                     this.val$sampleSize = var2;
                     this.val$finalTrunData = var4;
                     this.val$finalOffset = var5;
                  }

                  public ByteBuffer asByteBuffer() {
                     return (ByteBuffer)((ByteBuffer)this.val$finalTrunData.position(this.val$finalOffset)).slice().limit(CastUtils.l2i(this.val$sampleSize));
                  }

                  public long getSize() {
                     return this.val$sampleSize;
                  }

                  public void writeTo(WritableByteChannel var1) throws IOException {
                     var1.write(this.asByteBuffer());
                  }
               };
               this.sampleCache[var1] = new SoftReference(var21);
               return var21;
            }

            var2 += var30.getEntries().size();
         }
      }

      throw new RuntimeException("Couldn't find sample in the traf I was looking");
   }

   public int size() {
      int var1 = this.size_;
      if (var1 != -1) {
         return var1;
      } else {
         Iterator var4 = this.topLevel.getBoxes(MovieFragmentBox.class).iterator();
         var1 = 0;

         Iterator var5;
         label72:
         while(var4.hasNext()) {
            var5 = ((MovieFragmentBox)var4.next()).getBoxes(TrackFragmentBox.class).iterator();

            while(true) {
               TrackFragmentBox var6;
               do {
                  if (!var5.hasNext()) {
                     continue label72;
                  }

                  var6 = (TrackFragmentBox)var5.next();
               } while(var6.getTrackFragmentHeaderBox().getTrackId() != this.trackBox.getTrackHeaderBox().getTrackId());

               TrackRunBox var7;
               for(Iterator var9 = var6.getBoxes(TrackRunBox.class).iterator(); var9.hasNext(); var1 = (int)((long)var1 + var7.getSampleCount())) {
                  var7 = (TrackRunBox)var9.next();
               }
            }
         }

         IsoFile[] var10 = this.fragments;
         int var3 = var10.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4 = var10[var2].getBoxes(MovieFragmentBox.class).iterator();

            label51:
            while(var4.hasNext()) {
               var5 = ((MovieFragmentBox)var4.next()).getBoxes(TrackFragmentBox.class).iterator();

               while(true) {
                  TrackFragmentBox var11;
                  do {
                     if (!var5.hasNext()) {
                        continue label51;
                     }

                     var11 = (TrackFragmentBox)var5.next();
                  } while(var11.getTrackFragmentHeaderBox().getTrackId() != this.trackBox.getTrackHeaderBox().getTrackId());

                  TrackRunBox var8;
                  for(Iterator var12 = var11.getBoxes(TrackRunBox.class).iterator(); var12.hasNext(); var1 = (int)((long)var1 + var8.getSampleCount())) {
                     var8 = (TrackRunBox)var12.next();
                  }
               }
            }
         }

         this.size_ = var1;
         return var1;
      }
   }
}
