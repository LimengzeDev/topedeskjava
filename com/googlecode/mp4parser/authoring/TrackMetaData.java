package com.googlecode.mp4parser.authoring;

import com.googlecode.mp4parser.util.Matrix;
import java.util.Date;

public class TrackMetaData implements Cloneable {
   private Date creationTime = new Date();
   private int group;
   private double height;
   private String language = "eng";
   int layer;
   private Matrix matrix;
   private Date modificationTime = new Date();
   private long timescale;
   private long trackId;
   private float volume;
   private double width;

   public TrackMetaData() {
      this.matrix = Matrix.ROTATE_0;
      this.trackId = 1L;
      this.group = 0;
   }

   public Object clone() {
      try {
         Object var1 = super.clone();
         return var1;
      } catch (CloneNotSupportedException var2) {
         return null;
      }
   }

   public Date getCreationTime() {
      return this.creationTime;
   }

   public int getGroup() {
      return this.group;
   }

   public double getHeight() {
      return this.height;
   }

   public String getLanguage() {
      return this.language;
   }

   public int getLayer() {
      return this.layer;
   }

   public Matrix getMatrix() {
      return this.matrix;
   }

   public Date getModificationTime() {
      return this.modificationTime;
   }

   public long getTimescale() {
      return this.timescale;
   }

   public long getTrackId() {
      return this.trackId;
   }

   public float getVolume() {
      return this.volume;
   }

   public double getWidth() {
      return this.width;
   }

   public void setCreationTime(Date var1) {
      this.creationTime = var1;
   }

   public void setGroup(int var1) {
      this.group = var1;
   }

   public void setHeight(double var1) {
      this.height = var1;
   }

   public void setLanguage(String var1) {
      this.language = var1;
   }

   public void setLayer(int var1) {
      this.layer = var1;
   }

   public void setMatrix(Matrix var1) {
      this.matrix = var1;
   }

   public void setModificationTime(Date var1) {
      this.modificationTime = var1;
   }

   public void setTimescale(long var1) {
      this.timescale = var1;
   }

   public void setTrackId(long var1) {
      this.trackId = var1;
   }

   public void setVolume(float var1) {
      this.volume = var1;
   }

   public void setWidth(double var1) {
      this.width = var1;
   }
}
