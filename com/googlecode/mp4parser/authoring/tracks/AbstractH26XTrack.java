package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.boxes.CompositionTimeToSample;
import com.coremedia.iso.boxes.SampleDependencyTypeBox;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.SampleImpl;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class AbstractH26XTrack extends AbstractTrack {
   public static int BUFFER;
   protected List<CompositionTimeToSample.Entry> ctts;
   private DataSource dataSource;
   protected long[] decodingTimes;
   protected List<SampleDependencyTypeBox.Entry> sdtp;
   protected List<Integer> stss;
   protected TrackMetaData trackMetaData;
   boolean tripleZeroIsEndOfSequence;

   public AbstractH26XTrack(DataSource var1) {
      this(var1, true);
   }

   public AbstractH26XTrack(DataSource var1, boolean var2) {
      super(var1.toString());
      this.ctts = new ArrayList();
      this.sdtp = new ArrayList();
      this.stss = new ArrayList();
      this.trackMetaData = new TrackMetaData();
      this.tripleZeroIsEndOfSequence = true;
      this.dataSource = var1;
      this.tripleZeroIsEndOfSequence = var2;
   }

   protected static InputStream cleanBuffer(InputStream var0) {
      return new CleanInputStream(var0);
   }

   protected static byte[] toArray(ByteBuffer var0) {
      ByteBuffer var2 = var0.duplicate();
      int var1 = var2.remaining();
      byte[] var3 = new byte[var1];
      var2.get(var3, 0, var1);
      return var3;
   }

   public void close() throws IOException {
      this.dataSource.close();
   }

   protected Sample createSampleObject(List<? extends ByteBuffer> var1) {
      byte[] var4 = new byte[var1.size() * 4];
      ByteBuffer var6 = ByteBuffer.wrap(var4);
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         var6.putInt(((ByteBuffer)var5.next()).remaining());
      }

      ByteBuffer[] var7 = new ByteBuffer[var1.size() * 2];

      for(int var2 = 0; var2 < var1.size(); ++var2) {
         int var3 = var2 * 2;
         var7[var3] = ByteBuffer.wrap(var4, var2 * 4, 4);
         var7[var3 + 1] = (ByteBuffer)var1.get(var2);
      }

      return new SampleImpl(var7);
   }

   protected ByteBuffer findNextNal(LookAhead var1) throws IOException {
      while(true) {
         boolean var10001;
         label39: {
            try {
               if (!var1.nextThreeEquals001()) {
                  break label39;
               }

               var1.discardNext3AndMarkStart();
            } catch (EOFException var5) {
               var10001 = false;
               break;
            }

            while(true) {
               try {
                  if (var1.nextThreeEquals000or001orEof(this.tripleZeroIsEndOfSequence)) {
                     return var1.getNal();
                  }
               } catch (EOFException var3) {
                  var10001 = false;
                  return null;
               }

               try {
                  var1.discardByte();
               } catch (EOFException var2) {
                  var10001 = false;
                  return null;
               }
            }
         }

         try {
            var1.discardByte();
         } catch (EOFException var4) {
            var10001 = false;
            break;
         }
      }

      return null;
   }

   public List<CompositionTimeToSample.Entry> getCompositionTimeEntries() {
      return this.ctts;
   }

   public List<SampleDependencyTypeBox.Entry> getSampleDependencies() {
      return this.sdtp;
   }

   public long[] getSampleDurations() {
      return this.decodingTimes;
   }

   public long[] getSyncSamples() {
      long[] var2 = new long[this.stss.size()];

      for(int var1 = 0; var1 < this.stss.size(); ++var1) {
         var2[var1] = (long)(Integer)this.stss.get(var1);
      }

      return var2;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   public static class LookAhead {
      ByteBuffer buffer;
      long bufferStartPos = 0L;
      DataSource dataSource;
      int inBufferPos = 0;
      long start;

      public LookAhead(DataSource var1) throws IOException {
         this.dataSource = var1;
         this.fillBuffer();
      }

      public void discardByte() {
         ++this.inBufferPos;
      }

      public void discardNext3AndMarkStart() {
         int var1 = this.inBufferPos + 3;
         this.inBufferPos = var1;
         this.start = this.bufferStartPos + (long)var1;
      }

      public void fillBuffer() throws IOException {
         DataSource var1 = this.dataSource;
         this.buffer = var1.map(this.bufferStartPos, Math.min(var1.size() - this.bufferStartPos, (long)AbstractH26XTrack.BUFFER));
      }

      public ByteBuffer getNal() {
         long var3 = this.start;
         long var1 = this.bufferStartPos;
         if (var3 >= var1) {
            this.buffer.position((int)(var3 - var1));
            ByteBuffer var6 = this.buffer.slice();
            var6.limit((int)((long)this.inBufferPos - (this.start - this.bufferStartPos)));
            ByteBuffer var5 = (ByteBuffer)var6;
            return var6;
         } else {
            throw new RuntimeException("damn! NAL exceeds buffer");
         }
      }

      public boolean nextThreeEquals000or001orEof(boolean var1) throws IOException {
         int var2 = this.buffer.limit();
         int var3 = this.inBufferPos;
         if (var2 - var3 < 3) {
            if (this.bufferStartPos + (long)var3 + 3L > this.dataSource.size()) {
               return this.bufferStartPos + (long)this.inBufferPos == this.dataSource.size();
            } else {
               this.bufferStartPos = this.start;
               this.inBufferPos = 0;
               this.fillBuffer();
               return this.nextThreeEquals000or001orEof(var1);
            }
         } else {
            return this.buffer.get(var3) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && (this.buffer.get(this.inBufferPos + 2) == 0 && var1 || this.buffer.get(this.inBufferPos + 2) == 1);
         }
      }

      public boolean nextThreeEquals001() throws IOException {
         int var1 = this.buffer.limit();
         int var2 = this.inBufferPos;
         if (var1 - var2 >= 3) {
            return this.buffer.get(var2) == 0 && this.buffer.get(this.inBufferPos + 1) == 0 && this.buffer.get(this.inBufferPos + 2) == 1;
         } else if (this.bufferStartPos + (long)var2 + 3L < this.dataSource.size()) {
            return false;
         } else {
            throw new EOFException();
         }
      }
   }
}
