package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.util.Matrix;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Movie {
   Matrix matrix;
   List<Track> tracks;

   public Movie() {
      this.matrix = Matrix.ROTATE_0;
      this.tracks = new LinkedList();
   }

   public Movie(List<Track> var1) {
      this.matrix = Matrix.ROTATE_0;
      this.tracks = new LinkedList();
      this.tracks = var1;
   }

   public static long gcd(long var0, long var2) {
      return var2 == 0L ? var0 : gcd(var2, var0 % var2);
   }

   public void addTrack(Track var1) {
      if (this.getTrackByTrackId(var1.getTrackMetaData().getTrackId()) != null) {
         var1.getTrackMetaData().setTrackId(this.getNextTrackId());
      }

      this.tracks.add(var1);
   }

   public Matrix getMatrix() {
      return this.matrix;
   }

   public long getNextTrackId() {
      Iterator var3 = this.tracks.iterator();
      long var1 = 0L;

      while(var3.hasNext()) {
         Track var4 = (Track)var3.next();
         if (var1 < var4.getTrackMetaData().getTrackId()) {
            var1 = var4.getTrackMetaData().getTrackId();
         }
      }

      return var1 + 1L;
   }

   public long getTimescale() {
      long var1 = ((Track)this.getTracks().iterator().next()).getTrackMetaData().getTimescale();

      for(Iterator var3 = this.getTracks().iterator(); var3.hasNext(); var1 = gcd(((Track)var3.next()).getTrackMetaData().getTimescale(), var1)) {
      }

      return var1;
   }

   public Track getTrackByTrackId(long var1) {
      Iterator var3 = this.tracks.iterator();

      while(var3.hasNext()) {
         Track var4 = (Track)var3.next();
         if (var4.getTrackMetaData().getTrackId() == var1) {
            return var4;
         }
      }

      return null;
   }

   public List<Track> getTracks() {
      return this.tracks;
   }

   public void setMatrix(Matrix var1) {
      this.matrix = var1;
   }

   public void setTracks(List<Track> var1) {
      this.tracks = var1;
   }

   public String toString() {
      Iterator var2 = this.tracks.iterator();

      String var1;
      StringBuilder var4;
      for(var1 = "Movie{ "; var2.hasNext(); var1 = var4.toString()) {
         Track var3 = (Track)var2.next();
         var4 = new StringBuilder(String.valueOf(var1));
         var4.append("track_");
         var4.append(var3.getTrackMetaData().getTrackId());
         var4.append(" (");
         var4.append(var3.getHandler());
         var4.append(") ");
      }

      var4 = new StringBuilder(String.valueOf(var1));
      var4.append('}');
      return var4.toString();
   }
}
