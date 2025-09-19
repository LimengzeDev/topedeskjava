package com.googlecode.mp4parser.authoring.tracks.ttml;

import java.util.ArrayList;
import java.util.List;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class TtmlSegmenter {
   public static void changeTime(Node var0, String var1, long var2) {
      if (var0.getAttributes() != null && var0.getAttributes().getNamedItem(var1) != null) {
         String var5 = var0.getAttributes().getNamedItem(var1).getNodeValue();
         var2 += TtmlHelpers.toTime(var5);
         int var4;
         if (var5.contains(".")) {
            var4 = -1;
         } else {
            var4 = (int)(var2 - var2 / 1000L * 1000L) / 44;
         }

         var0.getAttributes().getNamedItem(var1).setNodeValue(TtmlHelpers.toTimeExpression(var2, var4));
      }

   }

   public static Document normalizeTimes(Document var0) throws XPathExpressionException {
      XPath var3 = XPathFactory.newInstance().newXPath();
      var3.setNamespaceContext(TtmlHelpers.NAMESPACE_CONTEXT);
      NodeList var4 = (NodeList)var3.compile("//*[name()='p']").evaluate(var0, XPathConstants.NODESET);
      byte var2 = 0;

      int var1;
      for(var1 = 0; var1 < var4.getLength(); ++var1) {
         pushDown(var4.item(var1));
      }

      for(var1 = var2; var1 < var4.getLength(); ++var1) {
         Node var5 = var4.item(var1);
         removeAfterPushDown(var5, "begin");
         removeAfterPushDown(var5, "end");
      }

      return var0;
   }

   private static void pushDown(Node var0) {
      long var1 = 0L;
      Node var3 = var0;

      while(true) {
         Node var4 = var3.getParentNode();
         if (var4 == null) {
            if (var0.getAttributes() != null && var0.getAttributes().getNamedItem("begin") != null) {
               var0.getAttributes().getNamedItem("begin").setNodeValue(TtmlHelpers.toTimeExpression(TtmlHelpers.toTime(var0.getAttributes().getNamedItem("begin").getNodeValue()) + var1));
            }

            if (var0.getAttributes() != null && var0.getAttributes().getNamedItem("end") != null) {
               var0.getAttributes().getNamedItem("end").setNodeValue(TtmlHelpers.toTimeExpression(var1 + TtmlHelpers.toTime(var0.getAttributes().getNamedItem("end").getNodeValue())));
            }

            return;
         }

         var3 = var4;
         if (var4.getAttributes() != null) {
            var3 = var4;
            if (var4.getAttributes().getNamedItem("begin") != null) {
               var1 += TtmlHelpers.toTime(var4.getAttributes().getNamedItem("begin").getNodeValue());
               var3 = var4;
            }
         }
      }
   }

   private static void removeAfterPushDown(Node var0, String var1) {
      while(true) {
         Node var2 = var0.getParentNode();
         if (var2 == null) {
            return;
         }

         var0 = var2;
         if (var2.getAttributes() != null) {
            var0 = var2;
            if (var2.getAttributes().getNamedItem(var1) != null) {
               var2.getAttributes().removeNamedItem(var1);
               var0 = var2;
            }
         }
      }
   }

   public static List<Document> split(Document var0, int var1) throws XPathExpressionException {
      var1 *= 1000;
      XPath var17 = XPathFactory.newInstance().newXPath();
      XPathExpression var16 = var17.compile("//*[name()='p']");
      ArrayList var18 = new ArrayList();

      boolean var3;
      do {
         long var6 = (long)(var18.size() * var1);
         long var12 = (long)((var18.size() + 1) * var1);
         Document var19 = (Document)var0.cloneNode(true);
         NodeList var20 = (NodeList)var16.evaluate(var19, XPathConstants.NODESET);
         int var2 = 0;

         for(var3 = false; var2 < var20.getLength(); ++var2) {
            Node var21 = var20.item(var2);
            long var4 = TtmlHelpers.getStartTime(var21);
            long var14 = TtmlHelpers.getEndTime(var21);
            if (var4 < var6 && var14 > var6) {
               changeTime(var21, "begin", var6 - var4);
               var4 = var6;
            }

            long var10 = var4;
            long var8 = var14;
            if (var4 >= var6) {
               var10 = var4;
               var8 = var14;
               if (var4 < var12) {
                  var10 = var4;
                  var8 = var14;
                  if (var14 > var12) {
                     changeTime(var21, "end", var12 - var14);
                     var10 = var6;
                     var8 = var12;
                  }
               }
            }

            if (var10 > var12) {
               var3 = true;
            }

            if (var10 >= var6 && var8 <= var12) {
               var4 = -var6;
               changeTime(var21, "begin", var4);
               changeTime(var21, "end", var4);
            } else {
               var21.getParentNode().removeChild(var21);
            }
         }

         trimWhitespace(var19);
         Element var24 = (Element)var17.compile("/*[name()='tt']/*[name()='body'][1]").evaluate(var19, XPathConstants.NODE);
         String var23 = var24.getAttribute("begin");
         String var22 = var24.getAttribute("end");
         if (var23 != null && !"".equals(var23)) {
            changeTime(var24, "begin", var6);
         } else {
            var24.setAttribute("begin", TtmlHelpers.toTimeExpression(var6));
         }

         if (var22 != null && !"".equals(var22)) {
            changeTime(var24, "end", var12);
         } else {
            var24.setAttribute("end", TtmlHelpers.toTimeExpression(var12));
         }

         var18.add(var19);
      } while(var3);

      return var18;
   }

   public static void trimWhitespace(Node var0) {
      NodeList var2 = var0.getChildNodes();

      for(int var1 = 0; var1 < var2.getLength(); ++var1) {
         var0 = var2.item(var1);
         if (var0.getNodeType() == 3) {
            var0.setTextContent(var0.getTextContent().trim());
         }

         trimWhitespace(var0);
      }

   }
}
