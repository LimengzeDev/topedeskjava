package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.Validate;

abstract class LeafNode extends Node {
   private static final List<Node> EmptyNodes = Collections.emptyList();
   Object value;

   private void ensureAttributes() {
      if (!this.hasAttributes()) {
         Object var2 = this.value;
         Attributes var1 = new Attributes();
         this.value = var1;
         if (var2 != null) {
            var1.put(this.nodeName(), (String)var2);
         }
      }

   }

   public String absUrl(String var1) {
      this.ensureAttributes();
      return super.absUrl(var1);
   }

   public String attr(String var1) {
      Validate.notNull(var1);
      if (!this.hasAttributes()) {
         if (var1.equals(this.nodeName())) {
            var1 = (String)this.value;
         } else {
            var1 = "";
         }

         return var1;
      } else {
         return super.attr(var1);
      }
   }

   public Node attr(String var1, String var2) {
      if (!this.hasAttributes() && var1.equals(this.nodeName())) {
         this.value = var2;
      } else {
         this.ensureAttributes();
         super.attr(var1, var2);
      }

      return this;
   }

   public final Attributes attributes() {
      this.ensureAttributes();
      return (Attributes)this.value;
   }

   public String baseUri() {
      String var1;
      if (this.hasParent()) {
         var1 = this.parent().baseUri();
      } else {
         var1 = "";
      }

      return var1;
   }

   public int childNodeSize() {
      return 0;
   }

   String coreValue() {
      return this.attr(this.nodeName());
   }

   void coreValue(String var1) {
      this.attr(this.nodeName(), var1);
   }

   protected void doSetBaseUri(String var1) {
   }

   protected List<Node> ensureChildNodes() {
      return EmptyNodes;
   }

   public boolean hasAttr(String var1) {
      this.ensureAttributes();
      return super.hasAttr(var1);
   }

   protected final boolean hasAttributes() {
      return this.value instanceof Attributes;
   }

   public Node removeAttr(String var1) {
      this.ensureAttributes();
      return super.removeAttr(var1);
   }
}
