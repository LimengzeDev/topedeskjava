package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.parser.Parser;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;

public abstract class Node implements Cloneable {
   static final String EmptyString = "";
   Node parentNode;
   int siblingIndex;

   protected Node() {
   }

   private void addSiblingHtml(int var1, String var2) {
      Validate.notNull(var2);
      Validate.notNull(this.parentNode);
      Element var3;
      if (this.parent() instanceof Element) {
         var3 = (Element)this.parent();
      } else {
         var3 = null;
      }

      List var4 = Parser.parseFragment(var2, var3, this.baseUri());
      this.parentNode.addChildren(var1, (Node[])var4.toArray(new Node[var4.size()]));
   }

   private Element getDeepChild(Element var1) {
      Elements var2 = var1.children();
      if (var2.size() > 0) {
         var1 = this.getDeepChild((Element)var2.get(0));
      }

      return var1;
   }

   private void reindexChildren(int var1) {
      for(List var2 = this.ensureChildNodes(); var1 < var2.size(); ++var1) {
         ((Node)var2.get(var1)).setSiblingIndex(var1);
      }

   }

   public String absUrl(String var1) {
      Validate.notEmpty(var1);
      return !this.hasAttr(var1) ? "" : StringUtil.resolve(this.baseUri(), this.attr(var1));
   }

   protected void addChildren(int var1, Node... var2) {
      Validate.noNullElements(var2);
      List var5 = this.ensureChildNodes();
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         this.reparentChild(var2[var3]);
      }

      var5.addAll(var1, Arrays.asList(var2));
      this.reindexChildren(var1);
   }

   protected void addChildren(Node... var1) {
      List var5 = this.ensureChildNodes();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Node var4 = var1[var2];
         this.reparentChild(var4);
         var5.add(var4);
         var4.setSiblingIndex(var5.size() - 1);
      }

   }

   public Node after(String var1) {
      this.addSiblingHtml(this.siblingIndex + 1, var1);
      return this;
   }

   public Node after(Node var1) {
      Validate.notNull(var1);
      Validate.notNull(this.parentNode);
      this.parentNode.addChildren(this.siblingIndex + 1, var1);
      return this;
   }

   public String attr(String var1) {
      Validate.notNull(var1);
      if (!this.hasAttributes()) {
         return "";
      } else {
         String var2 = this.attributes().getIgnoreCase(var1);
         if (var2.length() > 0) {
            return var2;
         } else {
            return var1.startsWith("abs:") ? this.absUrl(var1.substring(4)) : "";
         }
      }
   }

   public Node attr(String var1, String var2) {
      this.attributes().putIgnoreCase(var1, var2);
      return this;
   }

   public abstract Attributes attributes();

   public abstract String baseUri();

   public Node before(String var1) {
      this.addSiblingHtml(this.siblingIndex, var1);
      return this;
   }

   public Node before(Node var1) {
      Validate.notNull(var1);
      Validate.notNull(this.parentNode);
      this.parentNode.addChildren(this.siblingIndex, var1);
      return this;
   }

   public Node childNode(int var1) {
      return (Node)this.ensureChildNodes().get(var1);
   }

   public abstract int childNodeSize();

   public List<Node> childNodes() {
      return Collections.unmodifiableList(this.ensureChildNodes());
   }

   protected Node[] childNodesAsArray() {
      return (Node[])this.ensureChildNodes().toArray(new Node[this.childNodeSize()]);
   }

   public List<Node> childNodesCopy() {
      List var2 = this.ensureChildNodes();
      ArrayList var1 = new ArrayList(var2.size());
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         var1.add(((Node)var3.next()).clone());
      }

      return var1;
   }

   public Node clearAttributes() {
      Iterator var1 = this.attributes().iterator();

      while(var1.hasNext()) {
         var1.next();
         var1.remove();
      }

      return this;
   }

   public Node clone() {
      Node var6 = this.doClone((Node)null);
      LinkedList var4 = new LinkedList();
      var4.add(var6);

      while(!var4.isEmpty()) {
         Node var5 = (Node)var4.remove();
         int var2 = var5.childNodeSize();

         for(int var1 = 0; var1 < var2; ++var1) {
            List var3 = var5.ensureChildNodes();
            Node var7 = ((Node)var3.get(var1)).doClone(var5);
            var3.set(var1, var7);
            var4.add(var7);
         }
      }

      return var6;
   }

   protected Node doClone(Node var1) {
      Node var3;
      try {
         var3 = (Node)super.clone();
      } catch (CloneNotSupportedException var4) {
         throw new RuntimeException(var4);
      }

      var3.parentNode = var1;
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = this.siblingIndex;
      }

      var3.siblingIndex = var2;
      return var3;
   }

   protected abstract void doSetBaseUri(String var1);

   protected abstract List<Node> ensureChildNodes();

   public boolean equals(Object var1) {
      boolean var2;
      if (this == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Node filter(NodeFilter var1) {
      Validate.notNull(var1);
      NodeTraversor.filter(var1, this);
      return this;
   }

   Document.OutputSettings getOutputSettings() {
      Document var1 = this.ownerDocument();
      if (var1 == null) {
         var1 = new Document("");
      }

      return var1.outputSettings();
   }

   public boolean hasAttr(String var1) {
      Validate.notNull(var1);
      if (var1.startsWith("abs:")) {
         String var2 = var1.substring(4);
         if (this.attributes().hasKeyIgnoreCase(var2) && !this.absUrl(var2).equals("")) {
            return true;
         }
      }

      return this.attributes().hasKeyIgnoreCase(var1);
   }

   protected abstract boolean hasAttributes();

   public boolean hasParent() {
      boolean var1;
      if (this.parentNode != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasSameValue(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass() ? this.outerHtml().equals(((Node)var1).outerHtml()) : false;
      }
   }

   public <T extends Appendable> T html(T var1) {
      this.outerHtml(var1);
      return var1;
   }

   protected void indent(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      var1.append('\n').append(StringUtil.padding(var2 * var3.indentAmount()));
   }

   public Node nextSibling() {
      Node var2 = this.parentNode;
      if (var2 == null) {
         return null;
      } else {
         List var3 = var2.ensureChildNodes();
         int var1 = this.siblingIndex + 1;
         return var3.size() > var1 ? (Node)var3.get(var1) : null;
      }
   }

   public abstract String nodeName();

   void nodelistChanged() {
   }

   public String outerHtml() {
      StringBuilder var1 = new StringBuilder(128);
      this.outerHtml(var1);
      return var1.toString();
   }

   protected void outerHtml(Appendable var1) {
      NodeTraversor.traverse(new OuterHtmlVisitor(var1, this.getOutputSettings()), (Node)this);
   }

   abstract void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException;

   abstract void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) throws IOException;

   public Document ownerDocument() {
      Node var1 = this.root();
      Document var2;
      if (var1 instanceof Document) {
         var2 = (Document)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public Node parent() {
      return this.parentNode;
   }

   public final Node parentNode() {
      return this.parentNode;
   }

   public Node previousSibling() {
      Node var1 = this.parentNode;
      if (var1 == null) {
         return null;
      } else {
         return this.siblingIndex > 0 ? (Node)var1.ensureChildNodes().get(this.siblingIndex - 1) : null;
      }
   }

   public void remove() {
      Validate.notNull(this.parentNode);
      this.parentNode.removeChild(this);
   }

   public Node removeAttr(String var1) {
      Validate.notNull(var1);
      this.attributes().removeIgnoreCase(var1);
      return this;
   }

   protected void removeChild(Node var1) {
      boolean var3;
      if (var1.parentNode == this) {
         var3 = true;
      } else {
         var3 = false;
      }

      Validate.isTrue(var3);
      int var2 = var1.siblingIndex;
      this.ensureChildNodes().remove(var2);
      this.reindexChildren(var2);
      var1.parentNode = null;
   }

   protected void reparentChild(Node var1) {
      var1.setParentNode(this);
   }

   protected void replaceChild(Node var1, Node var2) {
      boolean var4;
      if (var1.parentNode == this) {
         var4 = true;
      } else {
         var4 = false;
      }

      Validate.isTrue(var4);
      Validate.notNull(var2);
      Node var5 = var2.parentNode;
      if (var5 != null) {
         var5.removeChild(var2);
      }

      int var3 = var1.siblingIndex;
      this.ensureChildNodes().set(var3, var2);
      var2.parentNode = this;
      var2.setSiblingIndex(var3);
      var1.parentNode = null;
   }

   public void replaceWith(Node var1) {
      Validate.notNull(var1);
      Validate.notNull(this.parentNode);
      this.parentNode.replaceChild(this, var1);
   }

   public Node root() {
      Node var1 = this;

      while(true) {
         Node var2 = var1.parentNode;
         if (var2 == null) {
            return var1;
         }

         var1 = var2;
      }
   }

   public void setBaseUri(String var1) {
      Validate.notNull(var1);
      this.traverse(new NodeVisitor(this, var1) {
         final Node this$0;
         final String val$baseUri;

         {
            this.this$0 = var1;
            this.val$baseUri = var2;
         }

         public void head(Node var1, int var2) {
            var1.doSetBaseUri(this.val$baseUri);
         }

         public void tail(Node var1, int var2) {
         }
      });
   }

   protected void setParentNode(Node var1) {
      Validate.notNull(var1);
      Node var2 = this.parentNode;
      if (var2 != null) {
         var2.removeChild(this);
      }

      this.parentNode = var1;
   }

   protected void setSiblingIndex(int var1) {
      this.siblingIndex = var1;
   }

   public Node shallowClone() {
      return this.doClone((Node)null);
   }

   public int siblingIndex() {
      return this.siblingIndex;
   }

   public List<Node> siblingNodes() {
      Node var1 = this.parentNode;
      if (var1 == null) {
         return Collections.emptyList();
      } else {
         List var2 = var1.ensureChildNodes();
         ArrayList var4 = new ArrayList(var2.size() - 1);
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            Node var5 = (Node)var3.next();
            if (var5 != this) {
               var4.add(var5);
            }
         }

         return var4;
      }
   }

   public String toString() {
      return this.outerHtml();
   }

   public Node traverse(NodeVisitor var1) {
      Validate.notNull(var1);
      NodeTraversor.traverse(var1, this);
      return this;
   }

   public Node unwrap() {
      Validate.notNull(this.parentNode);
      List var1 = this.ensureChildNodes();
      Node var2;
      if (var1.size() > 0) {
         var2 = (Node)var1.get(0);
      } else {
         var2 = null;
      }

      this.parentNode.addChildren(this.siblingIndex, this.childNodesAsArray());
      this.remove();
      return var2;
   }

   public Node wrap(String var1) {
      Validate.notEmpty(var1);
      Element var3;
      if (this.parent() instanceof Element) {
         var3 = (Element)this.parent();
      } else {
         var3 = null;
      }

      List var5 = Parser.parseFragment(var1, var3, this.baseUri());
      int var2 = 0;
      Node var6 = (Node)var5.get(0);
      if (var6 != null && var6 instanceof Element) {
         var3 = (Element)var6;
         Element var4 = this.getDeepChild(var3);
         this.parentNode.replaceChild(this, var3);
         var4.addChildren(new Node[]{this});
         if (var5.size() > 0) {
            while(var2 < var5.size()) {
               Node var7 = (Node)var5.get(var2);
               var7.parentNode.removeChild(var7);
               var3.appendChild(var7);
               ++var2;
            }
         }

         return this;
      } else {
         return null;
      }
   }

   private static class OuterHtmlVisitor implements NodeVisitor {
      private Appendable accum;
      private Document.OutputSettings out;

      OuterHtmlVisitor(Appendable var1, Document.OutputSettings var2) {
         this.accum = var1;
         this.out = var2;
         var2.prepareEncoder();
      }

      public void head(Node var1, int var2) {
         try {
            var1.outerHtmlHead(this.accum, var2, this.out);
         } catch (IOException var3) {
            throw new SerializationException(var3);
         }
      }

      public void tail(Node var1, int var2) {
         if (!var1.nodeName().equals("#text")) {
            try {
               var1.outerHtmlTail(this.accum, var2, this.out);
            } catch (IOException var3) {
               throw new SerializationException(var3);
            }
         }

      }
   }
}
