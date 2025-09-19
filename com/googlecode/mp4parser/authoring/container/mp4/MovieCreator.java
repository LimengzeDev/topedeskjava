package com.googlecode.mp4parser.authoring.container.mp4;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.SchemeTypeBox;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.CencMp4TrackImplImpl;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Mp4TrackImpl;
import com.googlecode.mp4parser.util.Path;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;

public class MovieCreator {
   public static Movie build(DataSource var0) throws IOException {
      IsoFile var1 = new IsoFile(var0);
      Movie var2 = new Movie();
      Iterator var3 = var1.getMovieBox().getBoxes(TrackBox.class).iterator();

      while(true) {
         while(var3.hasNext()) {
            TrackBox var4 = (TrackBox)var3.next();
            SchemeTypeBox var5 = (SchemeTypeBox)Path.getPath((AbstractContainerBox)var4, "mdia[0]/minf[0]/stbl[0]/stsd[0]/enc.[0]/sinf[0]/schm[0]");
            StringBuilder var6;
            if (var5 != null && (var5.getSchemeType().equals("cenc") || var5.getSchemeType().equals("cbc1"))) {
               var6 = new StringBuilder(String.valueOf(var0.toString()));
               var6.append("[");
               var6.append(var4.getTrackHeaderBox().getTrackId());
               var6.append("]");
               var2.addTrack(new CencMp4TrackImplImpl(var6.toString(), var4, new IsoFile[0]));
            } else {
               var6 = new StringBuilder(String.valueOf(var0.toString()));
               var6.append("[");
               var6.append(var4.getTrackHeaderBox().getTrackId());
               var6.append("]");
               var2.addTrack(new Mp4TrackImpl(var6.toString(), var4, new IsoFile[0]));
            }
         }

         var2.setMatrix(var1.getMovieBox().getMovieHeaderBox().getMatrix());
         return var2;
      }
   }

   public static Movie build(String var0) throws IOException {
      return build((DataSource)(new FileDataSourceImpl(new File(var0))));
   }
}
