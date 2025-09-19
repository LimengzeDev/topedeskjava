package com.googlecode.mp4parser.authoring.tracks.ttml;

import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.SubSampleInformationBox;
import com.googlecode.mp4parser.authoring.AbstractTrack;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.TrackMetaData;
import com.mp4parser.iso14496.part30.XMLSubtitleSampleEntry;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

public class TtmlTrackImpl extends AbstractTrack {
   SampleDescriptionBox sampleDescriptionBox = new SampleDescriptionBox();
   private long[] sampleDurations;
   List<Sample> samples = new ArrayList();
   SubSampleInformationBox subSampleInformationBox = new SubSampleInformationBox();
   TrackMetaData trackMetaData = new TrackMetaData();
   XMLSubtitleSampleEntry xmlSubtitleSampleEntry = new XMLSubtitleSampleEntry();

   public TtmlTrackImpl(String var1, List<Document> var2) throws IOException, ParserConfigurationException, SAXException, XPathExpressionException, URISyntaxException {
      super(var1);
      this.extractLanguage(var2);
      HashSet var9 = new HashSet();
      this.sampleDurations = new long[var2.size()];
      XPathFactory.newInstance().newXPath().setNamespaceContext(TtmlHelpers.NAMESPACE_CONTEXT);

      for(int var3 = 0; var3 < var2.size(); ++var3) {
         Document var7 = (Document)var2.get(var3);
         SubSampleInformationBox.SubSampleEntry var5 = new SubSampleInformationBox.SubSampleEntry();
         this.subSampleInformationBox.getEntries().add(var5);
         var5.setSampleDelta(1L);
         this.sampleDurations[var3] = this.extractDuration(var7);
         List var6 = extractImages(var7);
         var9.addAll(this.extractMimeTypes(var7));
         ByteArrayOutputStream var4 = new ByteArrayOutputStream();
         TtmlHelpers.pretty(var7, var4, 4);
         SubSampleInformationBox.SubSampleEntry.SubsampleEntry var12 = new SubSampleInformationBox.SubSampleEntry.SubsampleEntry();
         var12.setSubsampleSize((long)var4.size());
         var5.getSubsampleEntries().add(var12);
         Iterator var11 = var6.iterator();

         while(var11.hasNext()) {
            byte[] var8 = (byte[])var11.next();
            var4.write(var8);
            var12 = new SubSampleInformationBox.SubSampleEntry.SubsampleEntry();
            var12.setSubsampleSize((long)var8.length);
            var5.getSubsampleEntries().add(var12);
         }

         byte[] var10 = var4.toByteArray();
         this.samples.add(new Sample(this, var10) {
            final TtmlTrackImpl this$0;
            private final byte[] val$finalSample;

            {
               this.this$0 = var1;
               this.val$finalSample = var2;
            }

            public ByteBuffer asByteBuffer() {
               return ByteBuffer.wrap(this.val$finalSample);
            }

            public long getSize() {
               return (long)this.val$finalSample.length;
            }

            public void writeTo(WritableByteChannel var1) throws IOException {
               var1.write(ByteBuffer.wrap(this.val$finalSample));
            }
         });
      }

      this.xmlSubtitleSampleEntry.setNamespace(join(",", TtmlHelpers.getAllNamespaces((Document)var2.get(0))));
      this.xmlSubtitleSampleEntry.setSchemaLocation("");
      this.xmlSubtitleSampleEntry.setAuxiliaryMimeTypes(join(",", (String[])(new ArrayList(var9)).toArray(new String[var9.size()])));
      this.sampleDescriptionBox.addBox(this.xmlSubtitleSampleEntry);
      this.trackMetaData.setTimescale(30000L);
      this.trackMetaData.setLayer(65535);
   }

   protected static List<byte[]> extractImages(Document var0) throws XPathExpressionException, URISyntaxException, IOException {
      NodeList var9 = (NodeList)XPathFactory.newInstance().newXPath().compile("//*/@backgroundImage").evaluate(var0, XPathConstants.NODESET);
      LinkedHashMap var6 = new LinkedHashMap();
      int var2 = 1;

      int var3;
      for(int var1 = 0; var1 < var9.getLength(); var2 = var3) {
         Node var8 = var9.item(var1);
         String var7 = var8.getNodeValue();
         String var10 = var7.substring(var7.lastIndexOf("."));
         String var5 = (String)var6.get(var7);
         var3 = var2;
         String var4 = var5;
         if (var5 == null) {
            StringBuilder var11 = new StringBuilder("urn:mp4parser:");
            var11.append(var2);
            var11.append(var10);
            var4 = var11.toString();
            var6.put(var4, var7);
            var3 = var2 + 1;
         }

         var8.setNodeValue(var4);
         ++var1;
      }

      ArrayList var12 = new ArrayList();
      if (!var6.isEmpty()) {
         Iterator var14 = var6.entrySet().iterator();

         while(var14.hasNext()) {
            Map.Entry var13 = (Map.Entry)var14.next();
            var12.add(streamToByteArray((new URI(var0.getDocumentURI())).resolve((String)var13.getValue()).toURL().openStream()));
         }
      }

      return var12;
   }

   public static String getLanguage(Document var0) {
      return var0.getDocumentElement().getAttribute("xml:lang");
   }

   private static String join(String var0, String[] var1) {
      StringBuilder var5 = new StringBuilder();
      int var4 = var1.length;
      byte var3 = 0;

      int var2;
      for(var2 = 0; var2 < var4; ++var2) {
         var5.append(var1[var2]);
         var5.append(var0);
      }

      var2 = var3;
      if (var5.length() > 0) {
         var2 = var5.length() - 1;
      }

      var5.setLength(var2);
      return var5.toString();
   }

   private static long latestTimestamp(Document var0) {
      XPath var4 = XPathFactory.newInstance().newXPath();
      var4.setNamespaceContext(TtmlHelpers.NAMESPACE_CONTEXT);

      XPathExpressionException var10000;
      label36: {
         boolean var10001;
         NodeList var8;
         try {
            var8 = (NodeList)var4.compile("//*[name()='p']").evaluate(var0, XPathConstants.NODESET);
         } catch (XPathExpressionException var7) {
            var10000 = var7;
            var10001 = false;
            break label36;
         }

         long var2 = 0L;
         int var1 = 0;

         while(true) {
            try {
               if (var1 >= var8.getLength()) {
                  return var2;
               }
            } catch (XPathExpressionException var6) {
               var10000 = var6;
               var10001 = false;
               break;
            }

            try {
               var2 = Math.max(TtmlHelpers.getEndTime(var8.item(var1)), var2);
            } catch (XPathExpressionException var5) {
               var10000 = var5;
               var10001 = false;
               break;
            }

            ++var1;
         }
      }

      XPathExpressionException var9 = var10000;
      throw new RuntimeException(var9);
   }

   private static byte[] streamToByteArray(InputStream var0) throws IOException {
      byte[] var3 = new byte[8096];
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();

      while(true) {
         int var1 = var0.read(var3);
         if (-1 == var1) {
            return var2.toByteArray();
         }

         var2.write(var3, 0, var1);
      }
   }

   public void close() throws IOException {
   }

   long extractDuration(Document var1) {
      return this.lastTimestamp(var1) - this.firstTimestamp(var1);
   }

   protected void extractLanguage(List<Document> var1) {
      Iterator var3 = var1.iterator();
      String var4 = null;

      while(var3.hasNext()) {
         String var2 = getLanguage((Document)var3.next());
         if (var4 == null) {
            this.trackMetaData.setLanguage(Locale.forLanguageTag(var2).getISO3Language());
            var4 = var2;
         } else if (!var4.equals(var2)) {
            throw new RuntimeException("Within one Track all sample documents need to have the same language");
         }
      }

   }

   protected List<String> extractMimeTypes(Document var1) throws XPathExpressionException {
      NodeList var3 = (NodeList)XPathFactory.newInstance().newXPath().compile("//*/@smpte:backgroundImage").evaluate(var1, XPathConstants.NODESET);
      LinkedHashSet var5 = new LinkedHashSet();

      for(int var2 = 0; var2 < var3.getLength(); ++var2) {
         String var4 = var3.item(var2).getNodeValue();
         var4 = var4.substring(var4.lastIndexOf("."));
         if (!var4.contains("jpg") && !var4.contains("jpeg")) {
            if (var4.contains("png")) {
               var5.add("image/png");
            }
         } else {
            var5.add("image/jpeg");
         }
      }

      return new ArrayList(var5);
   }

   protected long firstTimestamp(Document var1) {
      XPath var5 = XPathFactory.newInstance().newXPath();
      var5.setNamespaceContext(TtmlHelpers.NAMESPACE_CONTEXT);

      XPathExpressionException var10000;
      label36: {
         boolean var10001;
         NodeList var9;
         try {
            var9 = (NodeList)var5.compile("//*[@begin]").evaluate(var1, XPathConstants.NODESET);
         } catch (XPathExpressionException var8) {
            var10000 = var8;
            var10001 = false;
            break label36;
         }

         long var3 = Long.MAX_VALUE;
         int var2 = 0;

         while(true) {
            try {
               if (var2 >= var9.getLength()) {
                  return var3;
               }
            } catch (XPathExpressionException var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }

            try {
               var3 = Math.min(TtmlHelpers.getStartTime(var9.item(var2)), var3);
            } catch (XPathExpressionException var6) {
               var10000 = var6;
               var10001 = false;
               break;
            }

            ++var2;
         }
      }

      XPathExpressionException var10 = var10000;
      throw new RuntimeException(var10);
   }

   public String getHandler() {
      return "subt";
   }

   public SampleDescriptionBox getSampleDescriptionBox() {
      return this.sampleDescriptionBox;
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

   public SubSampleInformationBox getSubsampleInformationBox() {
      return this.subSampleInformationBox;
   }

   public TrackMetaData getTrackMetaData() {
      return this.trackMetaData;
   }

   protected long lastTimestamp(Document var1) {
      XPath var5 = XPathFactory.newInstance().newXPath();
      var5.setNamespaceContext(TtmlHelpers.NAMESPACE_CONTEXT);

      XPathExpressionException var10000;
      label36: {
         boolean var10001;
         NodeList var9;
         try {
            var9 = (NodeList)var5.compile("//*[@end]").evaluate(var1, XPathConstants.NODESET);
         } catch (XPathExpressionException var8) {
            var10000 = var8;
            var10001 = false;
            break label36;
         }

         long var3 = 0L;
         int var2 = 0;

         while(true) {
            try {
               if (var2 >= var9.getLength()) {
                  return var3;
               }
            } catch (XPathExpressionException var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }

            try {
               var3 = Math.max(TtmlHelpers.getEndTime(var9.item(var2)), var3);
            } catch (XPathExpressionException var6) {
               var10000 = var6;
               var10001 = false;
               break;
            }

            ++var2;
         }
      }

      XPathExpressionException var10 = var10000;
      throw new RuntimeException(var10);
   }
}
