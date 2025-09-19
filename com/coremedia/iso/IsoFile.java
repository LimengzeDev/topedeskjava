package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.MovieBox;
import com.googlecode.mp4parser.BasicContainer;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.googlecode.mp4parser.util.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;

@DoNotParseDetail
public class IsoFile extends BasicContainer implements Closeable {
   private static Logger LOG = Logger.getLogger(IsoFile.class);

   public IsoFile(DataSource var1) throws IOException {
      this(var1, new PropertyBoxParserImpl(new String[0]));
   }

   public IsoFile(DataSource var1, BoxParser var2) throws IOException {
      this.initContainer(var1, var1.size(), var2);
   }

   public IsoFile(String var1) throws IOException {
      this((DataSource)(new FileDataSourceImpl(new File(var1))));
   }

   public static String bytesToFourCC(byte[] var0) {
      byte[] var1 = new byte[4];
      if (var0 != null) {
         System.arraycopy(var0, 0, var1, 0, Math.min(var0.length, 4));
      }

      try {
         String var3 = new String(var1, "ISO-8859-1");
         return var3;
      } catch (UnsupportedEncodingException var2) {
         throw new Error("Required character encoding is missing", var2);
      }
   }

   public static byte[] fourCCtoBytes(String var0) {
      byte[] var2 = new byte[4];
      if (var0 != null) {
         for(int var1 = 0; var1 < Math.min(4, var0.length()); ++var1) {
            var2[var1] = (byte)var0.charAt(var1);
         }
      }

      return var2;
   }

   public void close() throws IOException {
      this.dataSource.close();
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      this.writeContainer(var1);
   }

   public MovieBox getMovieBox() {
      Iterator var2 = this.getBoxes().iterator();

      while(var2.hasNext()) {
         Box var1 = (Box)var2.next();
         if (var1 instanceof MovieBox) {
            return (MovieBox)var1;
         }
      }

      return null;
   }

   public long getSize() {
      return this.getContainerSize();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("model(");
      var1.append(this.dataSource.toString());
      var1.append(")");
      return var1.toString();
   }
}
