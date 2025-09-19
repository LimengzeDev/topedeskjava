package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;

public class Elements extends ArrayList<Element> {
   public Elements() {
   }

   public Elements(int var1) {
      super(var1);
   }

   public Elements(Collection<Element> var1) {
      super(var1);
   }

   public Elements(List<Element> var1) {
      super(var1);
   }

   public Elements(Element... var1) {
      super(Arrays.asList(var1));
   }

   private Elements siblings(String var1, boolean var2, boolean var3) {
      Elements var5 = new Elements();
      Evaluator var4;
      if (var1 != null) {
         var4 = QueryParser.parse(var1);
      } else {
         var4 = null;
      }

      Iterator var6 = this.iterator();

      while(var6.hasNext()) {
         Element var7 = (Element)var6.next();

         while(true) {
            if (var2) {
               var7 = var7.nextElementSibling();
            } else {
               var7 = var7.previousElementSibling();
            }

            if (var7 == null) {
               break;
            }

            if (var4 == null) {
               var5.add(var7);
            } else if (var7.is(var4)) {
               var5.add(var7);
            }

            if (!var3) {
               break;
            }
         }
      }

      return var5;
   }

   public Elements addClass(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).addClass(var1);
      }

      return this;
   }

   public Elements after(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).after(var1);
      }

      return this;
   }

   public Elements append(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).append(var1);
      }

      return this;
   }

   public String attr(String var1) {
      Iterator var3 = this.iterator();

      Element var2;
      do {
         if (!var3.hasNext()) {
            return "";
         }

         var2 = (Element)var3.next();
      } while(!var2.hasAttr(var1));

      return var2.attr(var1);
   }

   public Elements attr(String var1, String var2) {
      Iterator var3 = this.iterator();

      while(var3.hasNext()) {
         ((Element)var3.next()).attr(var1, var2);
      }

      return this;
   }

   public Elements before(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).before(var1);
      }

      return this;
   }

   public Elements clone() {
      Elements var1 = new Elements(this.size());
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         var1.add(((Element)var2.next()).clone());
      }

      return var1;
   }

   public List<String> eachAttr(String var1) {
      ArrayList var3 = new ArrayList(this.size());
      Iterator var4 = this.iterator();

      while(var4.hasNext()) {
         Element var2 = (Element)var4.next();
         if (var2.hasAttr(var1)) {
            var3.add(var2.attr(var1));
         }
      }

      return var3;
   }

   public List<String> eachText() {
      ArrayList var1 = new ArrayList(this.size());
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         Element var3 = (Element)var2.next();
         if (var3.hasText()) {
            var1.add(var3.text());
         }
      }

      return var1;
   }

   public Elements empty() {
      Iterator var1 = this.iterator();

      while(var1.hasNext()) {
         ((Element)var1.next()).empty();
      }

      return this;
   }

   public Elements eq(int var1) {
      Elements var2;
      if (this.size() > var1) {
         var2 = new Elements(new Element[]{(Element)this.get(var1)});
      } else {
         var2 = new Elements();
      }

      return var2;
   }

   public Elements filter(NodeFilter var1) {
      NodeTraversor.filter(var1, this);
      return this;
   }

   public Element first() {
      Element var1;
      if (this.isEmpty()) {
         var1 = null;
      } else {
         var1 = (Element)this.get(0);
      }

      return var1;
   }

   public List<FormElement> forms() {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.iterator();

      while(var3.hasNext()) {
         Element var1 = (Element)var3.next();
         if (var1 instanceof FormElement) {
            var2.add((FormElement)var1);
         }
      }

      return var2;
   }

   public boolean hasAttr(String var1) {
      Iterator var2 = this.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!((Element)var2.next()).hasAttr(var1));

      return true;
   }

   public boolean hasClass(String var1) {
      Iterator var2 = this.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!((Element)var2.next()).hasClass(var1));

      return true;
   }

   public boolean hasText() {
      Iterator var1 = this.iterator();

      do {
         if (!var1.hasNext()) {
            return false;
         }
      } while(!((Element)var1.next()).hasText());

      return true;
   }

   public String html() {
      StringBuilder var1 = new StringBuilder();

      Element var2;
      for(Iterator var3 = this.iterator(); var3.hasNext(); var1.append(var2.html())) {
         var2 = (Element)var3.next();
         if (var1.length() != 0) {
            var1.append("\n");
         }
      }

      return var1.toString();
   }

   public Elements html(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).html(var1);
      }

      return this;
   }

   public boolean is(String var1) {
      Evaluator var2 = QueryParser.parse(var1);
      Iterator var3 = this.iterator();

      do {
         if (!var3.hasNext()) {
            return false;
         }
      } while(!((Element)var3.next()).is(var2));

      return true;
   }

   public Element last() {
      Element var1;
      if (this.isEmpty()) {
         var1 = null;
      } else {
         var1 = (Element)this.get(this.size() - 1);
      }

      return var1;
   }

   public Elements next() {
      return this.siblings((String)null, true, false);
   }

   public Elements next(String var1) {
      return this.siblings(var1, true, false);
   }

   public Elements nextAll() {
      return this.siblings((String)null, true, true);
   }

   public Elements nextAll(String var1) {
      return this.siblings(var1, true, true);
   }

   public Elements not(String var1) {
      return Selector.filterOut(this, Selector.select((String)var1, (Iterable)this));
   }

   public String outerHtml() {
      StringBuilder var2 = new StringBuilder();

      Element var3;
      for(Iterator var1 = this.iterator(); var1.hasNext(); var2.append(var3.outerHtml())) {
         var3 = (Element)var1.next();
         if (var2.length() != 0) {
            var2.append("\n");
         }
      }

      return var2.toString();
   }

   public Elements parents() {
      LinkedHashSet var1 = new LinkedHashSet();
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         var1.addAll(((Element)var2.next()).parents());
      }

      return new Elements(var1);
   }

   public Elements prepend(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).prepend(var1);
      }

      return this;
   }

   public Elements prev() {
      return this.siblings((String)null, false, false);
   }

   public Elements prev(String var1) {
      return this.siblings(var1, false, false);
   }

   public Elements prevAll() {
      return this.siblings((String)null, false, true);
   }

   public Elements prevAll(String var1) {
      return this.siblings(var1, false, true);
   }

   public Elements remove() {
      Iterator var1 = this.iterator();

      while(var1.hasNext()) {
         ((Element)var1.next()).remove();
      }

      return this;
   }

   public Elements removeAttr(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).removeAttr(var1);
      }

      return this;
   }

   public Elements removeClass(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).removeClass(var1);
      }

      return this;
   }

   public Elements select(String var1) {
      return Selector.select((String)var1, (Iterable)this);
   }

   public Elements tagName(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).tagName(var1);
      }

      return this;
   }

   public String text() {
      StringBuilder var2 = new StringBuilder();

      Element var3;
      for(Iterator var1 = this.iterator(); var1.hasNext(); var2.append(var3.text())) {
         var3 = (Element)var1.next();
         if (var2.length() != 0) {
            var2.append(" ");
         }
      }

      return var2.toString();
   }

   public String toString() {
      return this.outerHtml();
   }

   public Elements toggleClass(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).toggleClass(var1);
      }

      return this;
   }

   public Elements traverse(NodeVisitor var1) {
      NodeTraversor.traverse(var1, this);
      return this;
   }

   public Elements unwrap() {
      Iterator var1 = this.iterator();

      while(var1.hasNext()) {
         ((Element)var1.next()).unwrap();
      }

      return this;
   }

   public String val() {
      return this.size() > 0 ? this.first().val() : "";
   }

   public Elements val(String var1) {
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).val(var1);
      }

      return this;
   }

   public Elements wrap(String var1) {
      Validate.notEmpty(var1);
      Iterator var2 = this.iterator();

      while(var2.hasNext()) {
         ((Element)var2.next()).wrap(var1);
      }

      return this;
   }
}
