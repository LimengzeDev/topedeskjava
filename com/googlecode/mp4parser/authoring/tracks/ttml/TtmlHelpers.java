package com.googlecode.mp4parser.authoring.tracks.ttml;

import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import javax.xml.xpath.XPathExpressionException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

public class TtmlHelpers {
   public static final NamespaceContext NAMESPACE_CONTEXT = new TextTrackNamespaceContext((TextTrackNamespaceContext)null);
   public static final String SMPTE_TT_NAMESPACE = "http://www.smpte-ra.org/schemas/2052-1/2010/smpte-tt";
   public static final String TTML_NAMESPACE = "http://www.w3.org/ns/ttml";
   static byte[] namespacesStyleSheet1 = "<xsl:stylesheet version=\"1.0\" xmlns:xsl=\"http://www.w3.org/1999/XSL/Transform\">\n    <xsl:output method=\"text\"/>\n    <xsl:key name=\"kElemByNSURI\"\n             match=\"*[namespace::*[not(. = ../../namespace::*)]]\"\n              use=\"namespace::*[not(. = ../../namespace::*)]\"/>\n    <xsl:template match=\"/\">\n        <xsl:for-each select=\n            \"//namespace::*[not(. = ../../namespace::*)]\n                           [count(..|key('kElemByNSURI',.)[1])=1]\">\n            <xsl:value-of select=\"concat(.,'&#xA;')\"/>\n        </xsl:for-each>\n    </xsl:template>\n</xsl:stylesheet>".getBytes();

   private static long copyLarge(InputStream var0, File var1) throws IOException {
      byte[] var5 = new byte[16384];
      var1.getParentFile().mkdirs();
      FileOutputStream var13 = new FileOutputStream(var1);
      long var3 = 0L;

      while(true) {
         int var2;
         label81: {
            Throwable var10000;
            label87: {
               boolean var10001;
               try {
                  var2 = var0.read(var5);
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label87;
               }

               if (-1 == var2) {
                  var13.close();
                  return var3;
               }

               label76:
               try {
                  var13.write(var5, 0, var2);
                  break label81;
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label76;
               }
            }

            Throwable var12 = var10000;
            var13.close();
            throw var12;
         }

         var3 += (long)var2;
      }
   }

   public static void deepCopyDocument(Document param0, File param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public static String[] getAllNamespaces(Document var0) {
      TransformerFactory var1 = TransformerFactory.newInstance();

      try {
         ByteArrayInputStream var3 = new ByteArrayInputStream(namespacesStyleSheet1);
         StreamSource var2 = new StreamSource(var3);
         Transformer var10 = var1.newTransformer(var2);
         StringWriter var9 = new StringWriter();
         DOMSource var12 = new DOMSource(var0);
         StreamResult var6 = new StreamResult(var9);
         var10.transform(var12, var6);
         LinkedHashSet var7 = new LinkedHashSet(Arrays.asList(var9.getBuffer().toString().split("\n")));
         ArrayList var11 = new ArrayList(var7);
         String[] var8 = (String[])var11.toArray(new String[var11.size()]);
         return var8;
      } catch (TransformerConfigurationException var4) {
         throw new RuntimeException(var4);
      } catch (TransformerException var5) {
         throw new RuntimeException(var5);
      }
   }

   public static long getEndTime(Node var0) {
      long var1 = 0L;
      Node var5 = var0;

      while(true) {
         Node var6 = var5.getParentNode();
         if (var6 == null) {
            long var3 = var1;
            if (var0.getAttributes() != null) {
               var3 = var1;
               if (var0.getAttributes().getNamedItem("end") != null) {
                  var3 = var1 + toTime(var0.getAttributes().getNamedItem("end").getNodeValue());
               }
            }

            return var3;
         }

         var5 = var6;
         if (var6.getAttributes() != null) {
            var5 = var6;
            if (var6.getAttributes().getNamedItem("begin") != null) {
               var1 += toTime(var6.getAttributes().getNamedItem("begin").getNodeValue());
               var5 = var6;
            }
         }
      }
   }

   public static long getStartTime(Node var0) {
      long var1 = 0L;
      Node var5 = var0;

      while(true) {
         Node var6 = var5.getParentNode();
         if (var6 == null) {
            long var3 = var1;
            if (var0.getAttributes() != null) {
               var3 = var1;
               if (var0.getAttributes().getNamedItem("begin") != null) {
                  var3 = var1 + toTime(var0.getAttributes().getNamedItem("begin").getNodeValue());
               }
            }

            return var3;
         }

         var5 = var6;
         if (var6.getAttributes() != null) {
            var5 = var6;
            if (var6.getAttributes().getNamedItem("begin") != null) {
               var1 += toTime(var6.getAttributes().getNamedItem("begin").getNodeValue());
               var5 = var6;
            }
         }
      }
   }

   public static void main(String[] var0) throws URISyntaxException, ParserConfigurationException, IOException, SAXException, XPathExpressionException, TransformerException {
      DocumentBuilderFactory var2 = DocumentBuilderFactory.newInstance();
      var2.setNamespaceAware(true);
      TtmlTrackImpl var1 = new TtmlTrackImpl("a.xml", TtmlSegmenter.split(var2.newDocumentBuilder().parse("C:\\dev\\mp4parser\\a.xml"), 60));
      Movie var3 = new Movie();
      var3.addTrack(var1);
      (new DefaultMp4Builder()).build(var3).writeContainer((new FileOutputStream("output.mp4")).getChannel());
   }

   public static void pretty(Document var0, OutputStream var1, int var2) throws IOException {
      TransformerFactory var3 = TransformerFactory.newInstance();

      Transformer var8;
      try {
         var8 = var3.newTransformer();
      } catch (TransformerConfigurationException var5) {
         throw new RuntimeException(var5);
      }

      var8.setOutputProperty("encoding", "UTF-8");
      if (var2 > 0) {
         var8.setOutputProperty("indent", "yes");
         var8.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", Integer.toString(var2));
      }

      StreamResult var7 = new StreamResult(var1);
      DOMSource var6 = new DOMSource(var0);

      try {
         var8.transform(var6, var7);
      } catch (TransformerException var4) {
         throw new IOException(var4);
      }
   }

   public static long toTime(String var0) {
      Matcher var6 = Pattern.compile("(-?)([0-9][0-9]):([0-9][0-9]):([0-9][0-9])([\\.:][0-9][0-9]?[0-9]?)?").matcher(var0);
      StringBuilder var11;
      if (var6.matches()) {
         byte var3 = 1;
         String var7 = var6.group(1);
         String var8 = var6.group(2);
         String var10 = var6.group(3);
         String var9 = var6.group(4);
         String var12 = var6.group(5);
         var0 = var12;
         if (var12 == null) {
            var0 = ".000";
         }

         var0 = var0.replace(":", ".");
         long var4 = Long.parseLong(var8) * 60L * 60L * 1000L + Long.parseLong(var10) * 60L * 1000L + Long.parseLong(var9) * 1000L;
         double var1;
         if (var0.contains(":")) {
            var1 = (double)var4;
            var11 = new StringBuilder("0");
            var11.append(var0.replace(":", "."));
            var4 = (long)(var1 + Double.parseDouble(var11.toString()) * 40.0 * 1000.0);
         } else {
            var1 = (double)var4;
            var11 = new StringBuilder("0");
            var11.append(var0);
            var4 = (long)(var1 + Double.parseDouble(var11.toString()) * 1000.0);
         }

         if ("-".equals(var7)) {
            var3 = -1;
         }

         return var4 * (long)var3;
      } else {
         var11 = new StringBuilder("Cannot match '");
         var11.append(var0);
         var11.append("' to time expression");
         throw new RuntimeException(var11.toString());
      }
   }

   public static String toTimeExpression(long var0) {
      return toTimeExpression(var0, -1);
   }

   public static String toTimeExpression(long var0, int var2) {
      String var9;
      if (var0 >= 0L) {
         var9 = "";
      } else {
         var9 = "-";
      }

      long var3 = Math.abs(var0);
      var0 = var3 / 1000L / 60L / 60L;
      long var5 = var3 - var0 * 1000L * 60L * 60L;
      var3 = var5 / 1000L / 60L;
      var5 -= var3 * 1000L * 60L;
      long var7 = var5 / 1000L;
      return var2 >= 0 ? String.format("%s%02d:%02d:%02d:%d", var9, var0, var3, var7, var2) : String.format("%s%02d:%02d:%02d.%03d", var9, var0, var3, var7, var5 - 1000L * var7);
   }

   private static class TextTrackNamespaceContext implements NamespaceContext {
      private TextTrackNamespaceContext() {
      }

      // $FF: synthetic method
      TextTrackNamespaceContext(TextTrackNamespaceContext var1) {
         this();
      }

      public String getNamespaceURI(String var1) {
         if (var1.equals("ttml")) {
            return "http://www.w3.org/ns/ttml";
         } else {
            return var1.equals("smpte") ? "http://www.smpte-ra.org/schemas/2052-1/2010/smpte-tt" : null;
         }
      }

      public String getPrefix(String var1) {
         if (var1.equals("http://www.w3.org/ns/ttml")) {
            return "ttml";
         } else {
            return var1.equals("http://www.smpte-ra.org/schemas/2052-1/2010/smpte-tt") ? "smpte" : null;
         }
      }

      public Iterator getPrefixes(String var1) {
         return Arrays.asList("ttml", "smpte").iterator();
      }
   }
}
