package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.OriginalFormatBox;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SchemeTypeBox;
import com.coremedia.iso.boxes.sampleentry.AudioSampleEntry;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.MemoryDataSourceImpl;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.googlecode.mp4parser.boxes.cenc.CencDecryptingSampleList;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.CencSampleEncryptionInformationGroupEntry;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import com.googlecode.mp4parser.util.Path;
import com.googlecode.mp4parser.util.RangeStartMap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.SecretKey;

public class CencDecryptingTrackImpl extends AbstractTrack {
   RangeStartMap<Integer, SecretKey> indexToKey;
   Track original;
   CencDecryptingSampleList samples;

   public CencDecryptingTrackImpl(CencEncryptedTrack var1, Map<UUID, SecretKey> var2) {
      StringBuilder var7 = new StringBuilder("dec(");
      var7.append(var1.getName());
      var7.append(")");
      super(var7.toString());
      this.indexToKey = new RangeStartMap();
      this.original = var1;
      SchemeTypeBox var8 = (SchemeTypeBox)Path.getPath((AbstractContainerBox)var1.getSampleDescriptionBox(), "enc./sinf/schm");
      if (!"cenc".equals(var8.getSchemeType()) && !"cbc1".equals(var8.getSchemeType())) {
         throw new RuntimeException("You can only use the CencDecryptingTrackImpl with CENC (cenc or cbc1) encrypted tracks");
      } else {
         ArrayList var12 = new ArrayList();
         Iterator var10 = var1.getSampleGroups().entrySet().iterator();

         while(var10.hasNext()) {
            Map.Entry var9 = (Map.Entry)var10.next();
            if (var9.getKey() instanceof CencSampleEncryptionInformationGroupEntry) {
               var12.add((CencSampleEncryptionInformationGroupEntry)var9.getKey());
            } else {
               this.getSampleGroups().put((GroupEntry)var9.getKey(), (long[])var9.getValue());
            }
         }

         int var5 = -1;

         int var6;
         for(int var4 = 0; var4 < var1.getSamples().size(); var5 = var6) {
            var6 = 0;

            int var3;
            for(var3 = 0; var6 < var12.size(); ++var6) {
               GroupEntry var13 = (GroupEntry)var12.get(var6);
               if (Arrays.binarySearch((long[])var1.getSampleGroups().get(var13), (long)var4) >= 0) {
                  var3 = var6 + 1;
               }
            }

            var6 = var5;
            if (var5 != var3) {
               if (var3 == 0) {
                  this.indexToKey.put((Comparable)var4, (SecretKey)var2.get(var1.getDefaultKeyId()));
               } else {
                  var5 = var3 - 1;
                  if (((CencSampleEncryptionInformationGroupEntry)var12.get(var5)).isEncrypted()) {
                     SecretKey var14 = (SecretKey)var2.get(((CencSampleEncryptionInformationGroupEntry)var12.get(var5)).getKid());
                     if (var14 == null) {
                        StringBuilder var11 = new StringBuilder("Key ");
                        var11.append(((CencSampleEncryptionInformationGroupEntry)var12.get(var5)).getKid());
                        var11.append(" was not supplied for decryption");
                        throw new RuntimeException(var11.toString());
                     }

                     this.indexToKey.put((Comparable)var4, var14);
                  } else {
                     this.indexToKey.put((Comparable)var4, (Object)null);
                  }
               }

               var6 = var3;
            }

            ++var4;
         }

         this.samples = new CencDecryptingSampleList(this.indexToKey, var1.getSamples(), var1.getSampleEncryptionEntries(), var8.getSchemeType());
      }
   }

   public CencDecryptingTrackImpl(CencEncryptedTrack var1, SecretKey var2) {
      this(var1, Collections.singletonMap(var1.getDefaultKeyId(), var2));
   }

   public void close() throws IOException {
      this.original.close();
   }

   public String getHandler() {
      return this.original.getHandler();
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      OriginalFormatBox var2 = (OriginalFormatBox)Path.getPath((AbstractContainerBox)this.original.getSampleDescriptionBox(), "enc./sinf/frma");
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();

      SampleDescriptionBox var6;
      try {
         this.original.getSampleDescriptionBox().getBox(Channels.newChannel(var3));
         MemoryDataSourceImpl var1 = new MemoryDataSourceImpl(var3.toByteArray());
         IsoFile var4 = new IsoFile(var1);
         var6 = (SampleDescriptionBox)var4.getBoxes().get(0);
      } catch (IOException var5) {
         throw new RuntimeException("Dumping stsd to memory failed");
      }

      if (var6.getSampleEntry() instanceof AudioSampleEntry) {
         ((AudioSampleEntry)var6.getSampleEntry()).setType(var2.getDataFormat());
      } else {
         if (!(var6.getSampleEntry() instanceof VisualSampleEntry)) {
            StringBuilder var8 = new StringBuilder("I don't know ");
            var8.append(var6.getSampleEntry().getType());
            throw new RuntimeException(var8.toString());
         }

         ((VisualSampleEntry)var6.getSampleEntry()).setType(var2.getDataFormat());
      }

      LinkedList var10 = new LinkedList();
      Iterator var9 = var6.getSampleEntry().getBoxes().iterator();

      while(var9.hasNext()) {
         Box var7 = (Box)var9.next();
         if (!var7.getType().equals("sinf")) {
            var10.add(var7);
         }
      }

      var6.getSampleEntry().setBoxes(var10);
      return var6;
   }

   public long[] getSampleDurations() {
      return this.original.getSampleDurations();
   }

   public List<Sample> getSamples() {
      return this.samples;
   }

   public long[] getSyncSamples() {
      return this.original.getSyncSamples();
   }

   public TrackMetaData getTrackMetaData() {
      return this.original.getTrackMetaData();
   }
}
