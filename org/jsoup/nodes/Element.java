package org.jsoup.nodes;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.select.Collector;
import org.jsoup.select.Elements;
import org.jsoup.select.Evaluator;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
import org.jsoup.select.QueryParser;
import org.jsoup.select.Selector;

public class Element extends Node {
   private static final List<Node> EMPTY_NODES = Collections.emptyList();
   private static final Pattern classSplit = Pattern.compile("\\s+");
   private Attributes attributes;
   private String baseUri;
   List<Node> childNodes;
   private WeakReference<List<Element>> shadowChildrenRef;
   private Tag tag;

   public Element(String var1) {
      this(Tag.valueOf(var1), "", new Attributes());
   }

   public Element(Tag var1, String var2) {
      this(var1, var2, (Attributes)null);
   }

   public Element(Tag var1, String var2, Attributes var3) {
      Validate.notNull(var1);
      Validate.notNull(var2);
      this.childNodes = EMPTY_NODES;
      this.baseUri = var2;
      this.attributes = var3;
      this.tag = var1;
   }

   private static void accumulateParents(Element var0, Elements var1) {
      var0 = var0.parent();
      if (var0 != null && !var0.tagName().equals("#root")) {
         var1.add(var0);
         accumulateParents(var0, var1);
      }

   }

   private static void appendNormalisedText(StringBuilder var0, TextNode var1) {
      String var2 = var1.getWholeText();
      if (!preserveWhitespace(var1.parentNode) && !(var1 instanceof CDataNode)) {
         StringUtil.appendNormalisedWhitespace(var0, var2, TextNode.lastCharIsWhitespace(var0));
      } else {
         var0.append(var2);
      }

   }

   private static void appendWhitespaceIfBr(Element var0, StringBuilder var1) {
      if (var0.tag.getName().equals("br") && !TextNode.lastCharIsWhitespace(var1)) {
         var1.append(" ");
      }

   }

   private List<Element> childElementsList() {
      WeakReference var3 = this.shadowChildrenRef;
      Object var5;
      if (var3 != null) {
         List var4 = (List)var3.get();
         var5 = var4;
         if (var4 != null) {
            return (List)var5;
         }
      }

      int var2 = this.childNodes.size();
      var5 = new ArrayList(var2);

      for(int var1 = 0; var1 < var2; ++var1) {
         Node var6 = (Node)this.childNodes.get(var1);
         if (var6 instanceof Element) {
            ((List)var5).add((Element)var6);
         }
      }

      this.shadowChildrenRef = new WeakReference(var5);
      return (List)var5;
   }

   private void html(StringBuilder var1) {
      Iterator var2 = this.childNodes.iterator();

      while(var2.hasNext()) {
         ((Node)var2.next()).outerHtml(var1);
      }

   }

   private static <E extends Element> int indexInList(Element var0, List<E> var1) {
      for(int var2 = 0; var2 < var1.size(); ++var2) {
         if (var1.get(var2) == var0) {
            return var2;
         }
      }

      return 0;
   }

   private void ownText(StringBuilder var1) {
      Iterator var2 = this.childNodes.iterator();

      while(var2.hasNext()) {
         Node var3 = (Node)var2.next();
         if (var3 instanceof TextNode) {
            appendNormalisedText(var1, (TextNode)var3);
         } else if (var3 instanceof Element) {
            appendWhitespaceIfBr((Element)var3, var1);
         }
      }

   }

   static boolean preserveWhitespace(Node var0) {
      if (var0 != null && var0 instanceof Element) {
         Element var3 = (Element)var0;
         int var1 = 0;

         Element var2;
         do {
            if (var3.tag.preserveWhitespace()) {
               return true;
            }

            var2 = var3.parent();
            ++var1;
            if (var1 >= 6) {
               break;
            }

            var3 = var2;
         } while(var2 != null);
      }

      return false;
   }

   public Element addClass(String var1) {
      Validate.notNull(var1);
      Set var2 = this.classNames();
      var2.add(var1);
      this.classNames(var2);
      return this;
   }

   public Element after(String var1) {
      return (Element)super.after(var1);
   }

   public Element after(Node var1) {
      return (Element)super.after(var1);
   }

   public Element append(String var1) {
      Validate.notNull(var1);
      List var2 = Parser.parseFragment(var1, this, this.baseUri());
      this.addChildren((Node[])var2.toArray(new Node[var2.size()]));
      return this;
   }

   public Element appendChild(Node var1) {
      Validate.notNull(var1);
      this.reparentChild(var1);
      this.ensureChildNodes();
      this.childNodes.add(var1);
      var1.setSiblingIndex(this.childNodes.size() - 1);
      return this;
   }

   public Element appendElement(String var1) {
      Element var2 = new Element(Tag.valueOf(var1), this.baseUri());
      this.appendChild(var2);
      return var2;
   }

   public Element appendText(String var1) {
      Validate.notNull(var1);
      this.appendChild(new TextNode(var1));
      return this;
   }

   public Element appendTo(Element var1) {
      Validate.notNull(var1);
      var1.appendChild(this);
      return this;
   }

   public Element attr(String var1, String var2) {
      super.attr(var1, var2);
      return this;
   }

   public Element attr(String var1, boolean var2) {
      this.attributes().put(var1, var2);
      return this;
   }

   public Attributes attributes() {
      if (!this.hasAttributes()) {
         this.attributes = new Attributes();
      }

      return this.attributes;
   }

   public String baseUri() {
      return this.baseUri;
   }

   public Element before(String var1) {
      return (Element)super.before(var1);
   }

   public Element before(Node var1) {
      return (Element)super.before(var1);
   }

   public Element child(int var1) {
      return (Element)this.childElementsList().get(var1);
   }

   public int childNodeSize() {
      return this.childNodes.size();
   }

   public Elements children() {
      return new Elements(this.childElementsList());
   }

   public String className() {
      return this.attr("class").trim();
   }

   public Set<String> classNames() {
      LinkedHashSet var1 = new LinkedHashSet(Arrays.asList(classSplit.split(this.className())));
      var1.remove("");
      return var1;
   }

   public Element classNames(Set<String> var1) {
      Validate.notNull(var1);
      if (var1.isEmpty()) {
         this.attributes().remove("class");
      } else {
         this.attributes().put("class", StringUtil.join((Collection)var1, " "));
      }

      return this;
   }

   public Element clone() {
      return (Element)super.clone();
   }

   public String cssSelector() {
      StringBuilder var1;
      if (this.id().length() > 0) {
         var1 = new StringBuilder();
         var1.append("#");
         var1.append(this.id());
         return var1.toString();
      } else {
         var1 = new StringBuilder(this.tagName().replace(':', '|'));
         String var2 = StringUtil.join((Collection)this.classNames(), ".");
         if (var2.length() > 0) {
            var1.append('.');
            var1.append(var2);
         }

         if (this.parent() != null && !(this.parent() instanceof Document)) {
            var1.insert(0, " > ");
            if (this.parent().select(var1.toString()).size() > 1) {
               var1.append(String.format(":nth-child(%d)", this.elementSiblingIndex() + 1));
            }

            StringBuilder var3 = new StringBuilder();
            var3.append(this.parent().cssSelector());
            var3.append(var1.toString());
            return var3.toString();
         } else {
            return var1.toString();
         }
      }
   }

   public String data() {
      StringBuilder var3 = new StringBuilder();
      Iterator var2 = this.childNodes.iterator();

      while(var2.hasNext()) {
         Node var1 = (Node)var2.next();
         if (var1 instanceof DataNode) {
            var3.append(((DataNode)var1).getWholeData());
         } else if (var1 instanceof Comment) {
            var3.append(((Comment)var1).getData());
         } else if (var1 instanceof Element) {
            var3.append(((Element)var1).data());
         } else if (var1 instanceof CDataNode) {
            var3.append(((CDataNode)var1).getWholeText());
         }
      }

      return var3.toString();
   }

   public List<DataNode> dataNodes() {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.childNodes.iterator();

      while(var3.hasNext()) {
         Node var1 = (Node)var3.next();
         if (var1 instanceof DataNode) {
            var2.add((DataNode)var1);
         }
      }

      return Collections.unmodifiableList(var2);
   }

   public Map<String, String> dataset() {
      return this.attributes().dataset();
   }

   protected Element doClone(Node var1) {
      Element var2 = (Element)super.doClone(var1);
      Attributes var3 = this.attributes;
      if (var3 != null) {
         var3 = var3.clone();
      } else {
         var3 = null;
      }

      var2.attributes = var3;
      var2.baseUri = this.baseUri;
      NodeList var4 = new NodeList(var2, this.childNodes.size());
      var2.childNodes = var4;
      var4.addAll(this.childNodes);
      return var2;
   }

   protected void doSetBaseUri(String var1) {
      this.baseUri = var1;
   }

   public int elementSiblingIndex() {
      return this.parent() == null ? 0 : indexInList(this, this.parent().childElementsList());
   }

   public Element empty() {
      this.childNodes.clear();
      return this;
   }

   protected List<Node> ensureChildNodes() {
      if (this.childNodes == EMPTY_NODES) {
         this.childNodes = new NodeList(this, 4);
      }

      return this.childNodes;
   }

   public Element firstElementSibling() {
      List var1 = this.parent().childElementsList();
      Element var2;
      if (var1.size() > 1) {
         var2 = (Element)var1.get(0);
      } else {
         var2 = null;
      }

      return var2;
   }

   public Elements getAllElements() {
      return Collector.collect(new Evaluator.AllElements(), this);
   }

   public Element getElementById(String var1) {
      Validate.notEmpty(var1);
      Elements var2 = Collector.collect(new Evaluator.Id(var1), this);
      return var2.size() > 0 ? (Element)var2.get(0) : null;
   }

   public Elements getElementsByAttribute(String var1) {
      Validate.notEmpty(var1);
      return Collector.collect(new Evaluator.Attribute(var1.trim()), this);
   }

   public Elements getElementsByAttributeStarting(String var1) {
      Validate.notEmpty(var1);
      return Collector.collect(new Evaluator.AttributeStarting(var1.trim()), this);
   }

   public Elements getElementsByAttributeValue(String var1, String var2) {
      return Collector.collect(new Evaluator.AttributeWithValue(var1, var2), this);
   }

   public Elements getElementsByAttributeValueContaining(String var1, String var2) {
      return Collector.collect(new Evaluator.AttributeWithValueContaining(var1, var2), this);
   }

   public Elements getElementsByAttributeValueEnding(String var1, String var2) {
      return Collector.collect(new Evaluator.AttributeWithValueEnding(var1, var2), this);
   }

   public Elements getElementsByAttributeValueMatching(String var1, String var2) {
      Pattern var5;
      try {
         var5 = Pattern.compile(var2);
      } catch (PatternSyntaxException var4) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Pattern syntax error: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString(), var4);
      }

      return this.getElementsByAttributeValueMatching(var1, var5);
   }

   public Elements getElementsByAttributeValueMatching(String var1, Pattern var2) {
      return Collector.collect(new Evaluator.AttributeWithValueMatching(var1, var2), this);
   }

   public Elements getElementsByAttributeValueNot(String var1, String var2) {
      return Collector.collect(new Evaluator.AttributeWithValueNot(var1, var2), this);
   }

   public Elements getElementsByAttributeValueStarting(String var1, String var2) {
      return Collector.collect(new Evaluator.AttributeWithValueStarting(var1, var2), this);
   }

   public Elements getElementsByClass(String var1) {
      Validate.notEmpty(var1);
      return Collector.collect(new Evaluator.Class(var1), this);
   }

   public Elements getElementsByIndexEquals(int var1) {
      return Collector.collect(new Evaluator.IndexEquals(var1), this);
   }

   public Elements getElementsByIndexGreaterThan(int var1) {
      return Collector.collect(new Evaluator.IndexGreaterThan(var1), this);
   }

   public Elements getElementsByIndexLessThan(int var1) {
      return Collector.collect(new Evaluator.IndexLessThan(var1), this);
   }

   public Elements getElementsByTag(String var1) {
      Validate.notEmpty(var1);
      return Collector.collect(new Evaluator.Tag(Normalizer.normalize(var1)), this);
   }

   public Elements getElementsContainingOwnText(String var1) {
      return Collector.collect(new Evaluator.ContainsOwnText(var1), this);
   }

   public Elements getElementsContainingText(String var1) {
      return Collector.collect(new Evaluator.ContainsText(var1), this);
   }

   public Elements getElementsMatchingOwnText(String var1) {
      Pattern var5;
      try {
         var5 = Pattern.compile(var1);
      } catch (PatternSyntaxException var4) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Pattern syntax error: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString(), var4);
      }

      return this.getElementsMatchingOwnText(var5);
   }

   public Elements getElementsMatchingOwnText(Pattern var1) {
      return Collector.collect(new Evaluator.MatchesOwn(var1), this);
   }

   public Elements getElementsMatchingText(String var1) {
      Pattern var5;
      try {
         var5 = Pattern.compile(var1);
      } catch (PatternSyntaxException var4) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Pattern syntax error: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString(), var4);
      }

      return this.getElementsMatchingText(var5);
   }

   public Elements getElementsMatchingText(Pattern var1) {
      return Collector.collect(new Evaluator.Matches(var1), this);
   }

   protected boolean hasAttributes() {
      boolean var1;
      if (this.attributes != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasClass(String var1) {
      String var9 = this.attributes().getIgnoreCase("class");
      int var7 = var9.length();
      int var8 = var1.length();
      if (var7 != 0 && var7 >= var8) {
         if (var7 == var8) {
            return var1.equalsIgnoreCase(var9);
         }

         boolean var6 = false;
         int var4 = 0;

         int var5;
         for(int var2 = 0; var2 < var7; var4 = var5) {
            boolean var3;
            if (Character.isWhitespace(var9.charAt(var2))) {
               var3 = var6;
               var5 = var4;
               if (var6) {
                  if (var2 - var4 == var8 && var9.regionMatches(true, var4, var1, 0, var8)) {
                     return true;
                  }

                  var3 = false;
                  var5 = var4;
               }
            } else {
               var3 = var6;
               var5 = var4;
               if (!var6) {
                  var5 = var2;
                  var3 = true;
               }
            }

            ++var2;
            var6 = var3;
         }

         if (var6 && var7 - var4 == var8) {
            return var9.regionMatches(true, var4, var1, 0, var8);
         }
      }

      return false;
   }

   public boolean hasText() {
      Iterator var1 = this.childNodes.iterator();

      while(var1.hasNext()) {
         Node var2 = (Node)var1.next();
         if (var2 instanceof TextNode) {
            if (!((TextNode)var2).isBlank()) {
               return true;
            }
         } else if (var2 instanceof Element && ((Element)var2).hasText()) {
            return true;
         }
      }

      return false;
   }

   public <T extends Appendable> T html(T var1) {
      Iterator var2 = this.childNodes.iterator();

      while(var2.hasNext()) {
         ((Node)var2.next()).outerHtml(var1);
      }

      return var1;
   }

   public String html() {
      StringBuilder var2 = StringUtil.stringBuilder();
      this.html(var2);
      boolean var1 = this.getOutputSettings().prettyPrint();
      String var3 = var2.toString();
      String var4 = var3;
      if (var1) {
         var4 = var3.trim();
      }

      return var4;
   }

   public Element html(String var1) {
      this.empty();
      this.append(var1);
      return this;
   }

   public String id() {
      return this.attributes().getIgnoreCase("id");
   }

   public Element insertChildren(int var1, Collection<? extends Node> var2) {
      Validate.notNull(var2, "Children collection to be inserted must not be null.");
      int var4 = this.childNodeSize();
      int var3 = var1;
      if (var1 < 0) {
         var3 = var1 + var4 + 1;
      }

      boolean var5;
      if (var3 >= 0 && var3 <= var4) {
         var5 = true;
      } else {
         var5 = false;
      }

      Validate.isTrue(var5, "Insert position out of bounds.");
      ArrayList var6 = new ArrayList(var2);
      this.addChildren(var3, (Node[])var6.toArray(new Node[var6.size()]));
      return this;
   }

   public Element insertChildren(int var1, Node... var2) {
      Validate.notNull(var2, "Children collection to be inserted must not be null.");
      int var4 = this.childNodeSize();
      int var3 = var1;
      if (var1 < 0) {
         var3 = var1 + var4 + 1;
      }

      boolean var5;
      if (var3 >= 0 && var3 <= var4) {
         var5 = true;
      } else {
         var5 = false;
      }

      Validate.isTrue(var5, "Insert position out of bounds.");
      this.addChildren(var3, var2);
      return this;
   }

   public boolean is(String var1) {
      return this.is(QueryParser.parse(var1));
   }

   public boolean is(Evaluator var1) {
      return var1.matches((Element)this.root(), this);
   }

   public boolean isBlock() {
      return this.tag.isBlock();
   }

   public Element lastElementSibling() {
      List var1 = this.parent().childElementsList();
      Element var2;
      if (var1.size() > 1) {
         var2 = (Element)var1.get(var1.size() - 1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public Element nextElementSibling() {
      if (this.parentNode == null) {
         return null;
      } else {
         List var1 = this.parent().childElementsList();
         Integer var2 = indexInList(this, var1);
         Validate.notNull(var2);
         return var1.size() > var2 + 1 ? (Element)var1.get(var2 + 1) : null;
      }
   }

   public String nodeName() {
      return this.tag.getName();
   }

   void nodelistChanged() {
      super.nodelistChanged();
      this.shadowChildrenRef = null;
   }

   void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      if (var3.prettyPrint() && (this.tag.formatAsBlock() || this.parent() != null && this.parent().tag().formatAsBlock() || var3.outline())) {
         if (var1 instanceof StringBuilder) {
            if (((StringBuilder)var1).length() > 0) {
               this.indent(var1, var2, var3);
            }
         } else {
            this.indent(var1, var2, var3);
         }
      }

      var1.append('<').append(this.tagName());
      Attributes var4 = this.attributes;
      if (var4 != null) {
         var4.html(var1, var3);
      }

      if (this.childNodes.isEmpty() && this.tag.isSelfClosing()) {
         if (var3.syntax() == Document.OutputSettings.Syntax.html && this.tag.isEmpty()) {
            var1.append('>');
         } else {
            var1.append(" />");
         }
      } else {
         var1.append('>');
      }

   }

   void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      if (!this.childNodes.isEmpty() || !this.tag.isSelfClosing()) {
         if (var3.prettyPrint() && !this.childNodes.isEmpty() && (this.tag.formatAsBlock() || var3.outline() && (this.childNodes.size() > 1 || this.childNodes.size() == 1 && !(this.childNodes.get(0) instanceof TextNode)))) {
            this.indent(var1, var2, var3);
         }

         var1.append("</").append(this.tagName()).append('>');
      }

   }

   public String ownText() {
      StringBuilder var1 = new StringBuilder();
      this.ownText(var1);
      return var1.toString().trim();
   }

   public final Element parent() {
      return (Element)this.parentNode;
   }

   public Elements parents() {
      Elements var1 = new Elements();
      accumulateParents(this, var1);
      return var1;
   }

   public Element prepend(String var1) {
      Validate.notNull(var1);
      List var2 = Parser.parseFragment(var1, this, this.baseUri());
      this.addChildren(0, (Node[])var2.toArray(new Node[var2.size()]));
      return this;
   }

   public Element prependChild(Node var1) {
      Validate.notNull(var1);
      this.addChildren(0, new Node[]{var1});
      return this;
   }

   public Element prependElement(String var1) {
      Element var2 = new Element(Tag.valueOf(var1), this.baseUri());
      this.prependChild(var2);
      return var2;
   }

   public Element prependText(String var1) {
      Validate.notNull(var1);
      this.prependChild(new TextNode(var1));
      return this;
   }

   public Element previousElementSibling() {
      if (this.parentNode == null) {
         return null;
      } else {
         List var1 = this.parent().childElementsList();
         Integer var2 = indexInList(this, var1);
         Validate.notNull(var2);
         return var2 > 0 ? (Element)var1.get(var2 - 1) : null;
      }
   }

   public Element removeClass(String var1) {
      Validate.notNull(var1);
      Set var2 = this.classNames();
      var2.remove(var1);
      this.classNames(var2);
      return this;
   }

   public Elements select(String var1) {
      return Selector.select(var1, this);
   }

   public Element selectFirst(String var1) {
      return Selector.selectFirst(var1, this);
   }

   public Element shallowClone() {
      return new Element(this.tag, this.baseUri, this.attributes);
   }

   public Elements siblingElements() {
      if (this.parentNode == null) {
         return new Elements(0);
      } else {
         List var2 = this.parent().childElementsList();
         Elements var1 = new Elements(var2.size() - 1);
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            Element var4 = (Element)var3.next();
            if (var4 != this) {
               var1.add(var4);
            }
         }

         return var1;
      }
   }

   public Tag tag() {
      return this.tag;
   }

   public String tagName() {
      return this.tag.getName();
   }

   public Element tagName(String var1) {
      Validate.notEmpty(var1, "Tag name must not be empty.");
      this.tag = Tag.valueOf(var1, ParseSettings.preserveCase);
      return this;
   }

   public String text() {
      StringBuilder var1 = new StringBuilder();
      NodeTraversor.traverse(new NodeVisitor(this, var1) {
         final Element this$0;
         final StringBuilder val$accum;

         {
            this.this$0 = var1;
            this.val$accum = var2;
         }

         public void head(Node var1, int var2) {
            if (var1 instanceof TextNode) {
               TextNode var3 = (TextNode)var1;
               Element.appendNormalisedText(this.val$accum, var3);
            } else if (var1 instanceof Element) {
               Element var4 = (Element)var1;
               if (this.val$accum.length() > 0 && (var4.isBlock() || var4.tag.getName().equals("br")) && !TextNode.lastCharIsWhitespace(this.val$accum)) {
                  this.val$accum.append(' ');
               }
            }

         }

         public void tail(Node var1, int var2) {
            if (var1 instanceof Element && ((Element)var1).isBlock() && var1.nextSibling() instanceof TextNode && !TextNode.lastCharIsWhitespace(this.val$accum)) {
               this.val$accum.append(' ');
            }

         }
      }, (Node)this);
      return var1.toString().trim();
   }

   public Element text(String var1) {
      Validate.notNull(var1);
      this.empty();
      this.appendChild(new TextNode(var1));
      return this;
   }

   public List<TextNode> textNodes() {
      ArrayList var2 = new ArrayList();
      Iterator var1 = this.childNodes.iterator();

      while(var1.hasNext()) {
         Node var3 = (Node)var1.next();
         if (var3 instanceof TextNode) {
            var2.add((TextNode)var3);
         }
      }

      return Collections.unmodifiableList(var2);
   }

   public String toString() {
      return this.outerHtml();
   }

   public Element toggleClass(String var1) {
      Validate.notNull(var1);
      Set var2 = this.classNames();
      if (var2.contains(var1)) {
         var2.remove(var1);
      } else {
         var2.add(var1);
      }

      this.classNames(var2);
      return this;
   }

   public String val() {
      return this.tagName().equals("textarea") ? this.text() : this.attr("value");
   }

   public Element val(String var1) {
      if (this.tagName().equals("textarea")) {
         this.text(var1);
      } else {
         this.attr("value", var1);
      }

      return this;
   }

   public String wholeText() {
      StringBuilder var1 = new StringBuilder();
      NodeTraversor.traverse(new NodeVisitor(this, var1) {
         final Element this$0;
         final StringBuilder val$accum;

         {
            this.this$0 = var1;
            this.val$accum = var2;
         }

         public void head(Node var1, int var2) {
            if (var1 instanceof TextNode) {
               TextNode var3 = (TextNode)var1;
               this.val$accum.append(var3.getWholeText());
            }

         }

         public void tail(Node var1, int var2) {
         }
      }, (Node)this);
      return var1.toString();
   }

   public Element wrap(String var1) {
      return (Element)super.wrap(var1);
   }

   private static final class NodeList extends ChangeNotifyingArrayList<Node> {
      private final Element owner;

      NodeList(Element var1, int var2) {
         super(var2);
         this.owner = var1;
      }

      public void onContentsChanged() {
         this.owner.nodelistChanged();
      }
   }
}
