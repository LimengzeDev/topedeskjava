package com.googlecode.mp4parser.authoring.tracks.webvtt;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes.CuePayloadBox;
import com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes.CueSettingsBox;
import com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes.VTTCueBox;
import com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes.VTTEmptyCueBox;
import com.googlecode.mp4parser.util.ByteBufferByteChannel;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Mp4Arrays;
import com.mp4parser.iso14496.part30.WebVTTConfigurationBox;
import com.mp4parser.iso14496.part30.WebVTTSampleEntry;
import com.mp4parser.iso14496.part30.WebVTTSourceLabelBox;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WebVttTrack extends AbstractTrack {
   private static final Sample EMPTY_SAMPLE = new Sample() {
      ByteBuffer vtte;

      {
         VTTEmptyCueBox var1 = new VTTEmptyCueBox();
         this.vtte = ByteBuffer.allocate(CastUtils.l2i(var1.getSize()));

         try {
            ByteBufferByteChannel var2 = new ByteBufferByteChannel(this.vtte);
            var1.getBox(var2);
         } catch (IOException var3) {
            throw new RuntimeException(var3);
         }

         this.vtte.rewind();
      }

      public ByteBuffer asByteBuffer() {
         return this.vtte.duplicate();
      }

      public long getSize() {
         return (long)this.vtte.remaining();
      }

      public void writeTo(WritableByteChannel var1) throws IOException {
         var1.write(this.vtte.duplicate());
      }
   };
   private static final Pattern WEBVTT_CUE_IDENTIFIER = Pattern.compile("^(?!.*(-->)).*$");
   private static final String WEBVTT_CUE_IDENTIFIER_STRING = "^(?!.*(-->)).*$";
   private static final Pattern WEBVTT_CUE_SETTING = Pattern.compile("\\S*:\\S*");
   private static final String WEBVTT_CUE_SETTING_STRING = "\\S*:\\S*";
   private static final Pattern WEBVTT_FILE_HEADER = Pattern.compile("^\ufeff?WEBVTT((\\u0020|\t).*)?$");
   private static final String WEBVTT_FILE_HEADER_STRING = "^\ufeff?WEBVTT((\\u0020|\t).*)?$";
   private static final Pattern WEBVTT_METADATA_HEADER = Pattern.compile("\\S*[:=]\\S*");
   private static final String WEBVTT_METADATA_HEADER_STRING = "\\S*[:=]\\S*";
   private static final Pattern WEBVTT_TIMESTAMP = Pattern.compile("(\\d+:)?[0-5]\\d:[0-5]\\d\\.\\d{3}");
   private static final String WEBVTT_TIMESTAMP_STRING = "(\\d+:)?[0-5]\\d:[0-5]\\d\\.\\d{3}";
   long[] sampleDurations = new long[0];
   WebVTTSampleEntry sampleEntry;
   List<Sample> samples = new ArrayList();
   SampleDescriptionBox stsd;
   TrackMetaData trackMetaData = new TrackMetaData();

   public WebVttTrack(InputStream var1, String var2, Locale var3) throws IOException {
      super(var2);
      this.trackMetaData.setTimescale(1000L);
      this.trackMetaData.setLanguage(var3.getISO3Language());
      this.stsd = new SampleDescriptionBox();
      WebVTTSampleEntry var13 = new WebVTTSampleEntry();
      this.sampleEntry = var13;
      this.stsd.addBox(var13);
      WebVTTConfigurationBox var14 = new WebVTTConfigurationBox();
      this.sampleEntry.addBox(var14);
      this.sampleEntry.addBox(new WebVTTSourceLabelBox());
      BufferedReader var16 = new BufferedReader(new InputStreamReader(var1, "UTF-8"));
      String var12 = var16.readLine();
      StringBuilder var15;
      if (var12 != null && WEBVTT_FILE_HEADER.matcher(var12).matches()) {
         StringBuilder var10 = new StringBuilder(String.valueOf(var14.getConfig()));
         var10.append("\n");
         var10.append(var12);
         var14.setConfig(var10.toString());

         while(true) {
            var12 = var16.readLine();
            if (var12 == null) {
               throw new IOException("Expected an empty line after webvtt header");
            }

            if (var12.isEmpty()) {
               long var4 = 0L;

               while(true) {
                  do {
                     var2 = var16.readLine();
                     if (var2 == null) {
                        return;
                     }
                  } while("".equals(var2.trim()));

                  var12 = var2;
                  if (WEBVTT_CUE_IDENTIFIER.matcher(var2).find()) {
                     var12 = var16.readLine();
                  }

                  Matcher var17 = WEBVTT_TIMESTAMP.matcher(var12);
                  if (!var17.find()) {
                     var15 = new StringBuilder("Expected cue start time: ");
                     var15.append(var12);
                     throw new IOException(var15.toString());
                  }

                  long var8 = parseTimestampUs(var17.group());
                  if (!var17.find()) {
                     var15 = new StringBuilder("Expected cue end time: ");
                     var15.append(var12);
                     throw new IOException(var15.toString());
                  }

                  var2 = var17.group();
                  long var6 = parseTimestampUs(var2);
                  var12 = var12.substring(var12.indexOf(var2) + var2.length());
                  var17 = WEBVTT_CUE_SETTING.matcher(var12);

                  for(var12 = null; var17.find(); var12 = var17.group()) {
                  }

                  var15 = new StringBuilder();

                  while(true) {
                     String var19 = var16.readLine();
                     if (var19 == null || var19.isEmpty()) {
                        if (var8 != var4) {
                           this.sampleDurations = Mp4Arrays.copyOfAndAppend(this.sampleDurations, var8 - var4);
                           this.samples.add(EMPTY_SAMPLE);
                        }

                        this.sampleDurations = Mp4Arrays.copyOfAndAppend(this.sampleDurations, var6 - var8);
                        VTTCueBox var20 = new VTTCueBox();
                        if (var12 != null) {
                           CueSettingsBox var11 = new CueSettingsBox();
                           var11.setContent(var12);
                           var20.setCueSettingsBox(var11);
                        }

                        CuePayloadBox var18 = new CuePayloadBox();
                        var18.setContent(var15.toString());
                        var20.setCuePayloadBox(var18);
                        this.samples.add(new BoxBearingSample(Collections.singletonList(var20)));
                        var4 = var6;
                        break;
                     }

                     if (var15.length() > 0) {
                        var15.append("\n");
                     }

                     var15.append(var19.trim());
                  }
               }
            }

            if (!WEBVTT_METADATA_HEADER.matcher(var12).find()) {
               var15 = new StringBuilder("Expected WebVTT metadata header. Got ");
               var15.append(var12);
               throw new IOException(var15.toString());
            }

            var10 = new StringBuilder(String.valueOf(var14.getConfig()));
            var10.append("\n");
            var10.append(var12);
            var14.setConfig(var10.toString());
         }
      } else {
         var15 = new StringBuilder("Expected WEBVTT. Got ");
         var15.append(var12);
         throw new IOException(var15.toString());
      }
   }

   private static long parseTimestampUs(String var0) throws NumberFormatException {
      if (!var0.matches("(\\d+:)?[0-5]\\d:[0-5]\\d\\.\\d{3}")) {
         throw new NumberFormatException("has invalid format");
      } else {
         String[] var6 = var0.split("\\.", 2);
         long var3 = 0L;
         int var1 = 0;
         String[] var5 = var6[0].split(":");

         for(int var2 = var5.length; var1 < var2; ++var1) {
            var3 = var3 * 60L + Long.parseLong(var5[var1]);
         }

         return var3 * 1000L + Long.parseLong(var6[1]);
      }
   }

   public void close() throws IOException {
   }

   public String getHandler() {
      return "text";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.stsd;
   }

   public long[] getSampleDurations() {
      int var2 = this.sampleDurations.length;
      long[] var3 = new long[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = this.sampleDurations[var1] * this.trackMetaData.getTimescale() / 1000L;
      }

      return var3;
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   private static class BoxBearingSample implements Sample {
      List<Box> boxes;

      public BoxBearingSample(List<Box> var1) {
         this.boxes = var1;
      }

      public ByteBuffer asByteBuffer() {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();

         try {
            this.writeTo(Channels.newChannel(var1));
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }

         return ByteBuffer.wrap(var1.toByteArray());
      }

      public long getSize() {
         Iterator var3 = this.boxes.iterator();

         long var1;
         for(var1 = 0L; var3.hasNext(); var1 += ((Box)var3.next()).getSize()) {
         }

         return var1;
      }

      public void writeTo(WritableByteChannel var1) throws IOException {
         Iterator var2 = this.boxes.iterator();

         while(var2.hasNext()) {
            ((Box)var2.next()).getBox(var1);
         }

      }
   }
}
