package org.jsoup.helper;

import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
import org.w3c.dom.Document;
import org.w3c.dom.Text;

public class W3CDom {
   protected DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

   public String asString(Document var1) {
      try {
         DOMSource var2 = new DOMSource(var1);
         StringWriter var3 = new StringWriter();
         StreamResult var5 = new StreamResult(var3);
         TransformerFactory.newInstance().newTransformer().transform(var2, var5);
         String var6 = var3.toString();
         return var6;
      } catch (TransformerException var4) {
         throw new IllegalStateException(var4);
      }
   }

   public void convert(org.jsoup.nodes.Document var1, Document var2) {
      if (!StringUtil.isBlank(var1.location())) {
         var2.setDocumentURI(var1.location());
      }

      Element var3 = var1.child(0);
      NodeTraversor.traverse(new W3CBuilder(var2), (Node)var3);
   }

   public Document fromJsoup(org.jsoup.nodes.Document var1) {
      Validate.notNull(var1);

      try {
         this.factory.setNamespaceAware(true);
         Document var2 = this.factory.newDocumentBuilder().newDocument();
         this.convert(var1, var2);
         return var2;
      } catch (ParserConfigurationException var3) {
         throw new IllegalStateException(var3);
      }
   }

   protected static class W3CBuilder implements NodeVisitor {
      private static final String xmlnsKey = "xmlns";
      private static final String xmlnsPrefix = "xmlns:";
      private org.w3c.dom.Element dest;
      private final Document doc;
      private final Stack<HashMap<String, String>> namespacesStack;

      public W3CBuilder(Document var1) {
         Stack var2 = new Stack();
         this.namespacesStack = var2;
         this.doc = var1;
         var2.push(new HashMap());
      }

      private void copyAttributes(Node var1, org.w3c.dom.Element var2) {
         Iterator var3 = var1.attributes().iterator();

         while(var3.hasNext()) {
            Attribute var4 = (Attribute)var3.next();
            String var5 = var4.getKey().replaceAll("[^-a-zA-Z0-9_:.]", "");
            if (var5.matches("[a-zA-Z_:][-a-zA-Z0-9_:.]*")) {
               var2.setAttribute(var5, var4.getValue());
            }
         }

      }

      private String updateNamespaces(Element var1) {
         Iterator var5 = var1.attributes().iterator();

         while(true) {
            String var4;
            Attribute var6;
            while(true) {
               boolean var3 = var5.hasNext();
               var4 = "";
               if (!var3) {
                  int var2 = var1.tagName().indexOf(":");
                  if (var2 > 0) {
                     var4 = var1.tagName().substring(0, var2);
                  }

                  return var4;
               }

               var6 = (Attribute)var5.next();
               String var7 = var6.getKey();
               if (var7.equals("xmlns")) {
                  break;
               }

               if (var7.startsWith("xmlns:")) {
                  var4 = var7.substring(6);
                  break;
               }
            }

            ((HashMap)this.namespacesStack.peek()).put(var4, var6.getValue());
         }
      }

      public void head(Node var1, int var2) {
         this.namespacesStack.push(new HashMap((Map)this.namespacesStack.peek()));
         if (var1 instanceof Element) {
            Element var4 = (Element)var1;
            String var3 = this.updateNamespaces(var4);
            var3 = (String)((HashMap)this.namespacesStack.peek()).get(var3);
            org.w3c.dom.Element var11 = this.doc.createElementNS(var3, var4.tagName());
            this.copyAttributes(var4, var11);
            org.w3c.dom.Element var5 = this.dest;
            if (var5 == null) {
               this.doc.appendChild(var11);
            } else {
               var5.appendChild(var11);
            }

            this.dest = var11;
         } else {
            Text var7;
            if (var1 instanceof TextNode) {
               TextNode var6 = (TextNode)var1;
               var7 = this.doc.createTextNode(var6.getWholeText());
               this.dest.appendChild(var7);
            } else if (var1 instanceof Comment) {
               Comment var8 = (Comment)var1;
               org.w3c.dom.Comment var9 = this.doc.createComment(var8.getData());
               this.dest.appendChild(var9);
            } else if (var1 instanceof DataNode) {
               DataNode var10 = (DataNode)var1;
               var7 = this.doc.createTextNode(var10.getWholeData());
               this.dest.appendChild(var7);
            }
         }

      }

      public void tail(Node var1, int var2) {
         if (var1 instanceof Element && this.dest.getParentNode() instanceof org.w3c.dom.Element) {
            this.dest = (org.w3c.dom.Element)this.dest.getParentNode();
         }

         this.namespacesStack.pop();
      }
   }
}
