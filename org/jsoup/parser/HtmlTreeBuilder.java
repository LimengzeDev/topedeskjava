package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.Elements;

public class HtmlTreeBuilder extends TreeBuilder {
   static final boolean $assertionsDisabled = false;
   public static final int MaxScopeSearchDepth = 100;
   static final String[] TagSearchButton = new String[]{"button"};
   static final String[] TagSearchEndTags = new String[]{"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
   static final String[] TagSearchList = new String[]{"ol", "ul"};
   static final String[] TagSearchSelectScope = new String[]{"optgroup", "option"};
   static final String[] TagSearchSpecial = new String[]{"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
   static final String[] TagSearchTableScope = new String[]{"html", "table"};
   static final String[] TagsSearchInScope = new String[]{"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
   private boolean baseUriSetFromDoc;
   private Element contextElement;
   private Token.EndTag emptyEnd;
   private FormElement formElement;
   private ArrayList<Element> formattingElements;
   private boolean fosterInserts;
   private boolean fragmentParsing;
   private boolean framesetOk;
   private Element headElement;
   private HtmlTreeBuilderState originalState;
   private List<String> pendingTableCharacters;
   private String[] specificScopeTarget = new String[]{null};
   private HtmlTreeBuilderState state;

   private void clearStackToContext(String... var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         Element var3 = (Element)this.stack.get(var2);
         if (StringUtil.in(var3.nodeName(), var1) || var3.nodeName().equals("html")) {
            break;
         }

         this.stack.remove(var2);
      }

   }

   private boolean inSpecificScope(String var1, String[] var2, String[] var3) {
      String[] var4 = this.specificScopeTarget;
      var4[0] = var1;
      return this.inSpecificScope(var4, var2, var3);
   }

   private boolean inSpecificScope(String[] var1, String[] var2, String[] var3) {
      int var5 = this.stack.size() - 1;
      int var4;
      if (var5 > 100) {
         var4 = var5 - 100;
      } else {
         var4 = 0;
      }

      while(var5 >= var4) {
         String var6 = ((Element)this.stack.get(var5)).nodeName();
         if (StringUtil.inSorted(var6, var1)) {
            return true;
         }

         if (StringUtil.inSorted(var6, var2)) {
            return false;
         }

         if (var3 != null && StringUtil.inSorted(var6, var3)) {
            return false;
         }

         --var5;
      }

      return false;
   }

   private void insertNode(Node var1) {
      if (this.stack.size() == 0) {
         this.doc.appendChild(var1);
      } else if (this.isFosterInserts()) {
         this.insertInFosterParent(var1);
      } else {
         this.currentElement().appendChild(var1);
      }

      if (var1 instanceof Element) {
         Element var2 = (Element)var1;
         if (var2.tag().isFormListed()) {
            FormElement var3 = this.formElement;
            if (var3 != null) {
               var3.addElement(var2);
            }
         }
      }

   }

   private boolean isElementInQueue(ArrayList<Element> var1, Element var2) {
      for(int var3 = var1.size() - 1; var3 >= 0; --var3) {
         if ((Element)var1.get(var3) == var2) {
            return true;
         }
      }

      return false;
   }

   private boolean isSameFormattingElement(Element var1, Element var2) {
      boolean var3;
      if (var1.nodeName().equals(var2.nodeName()) && var1.attributes().equals(var2.attributes())) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private void replaceInQueue(ArrayList<Element> var1, Element var2, Element var3) {
      int var4 = var1.lastIndexOf(var2);
      boolean var5;
      if (var4 != -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      Validate.isTrue(var5);
      var1.set(var4, var3);
   }

   Element aboveOnStack(Element var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         if ((Element)this.stack.get(var2) == var1) {
            return (Element)this.stack.get(var2 - 1);
         }
      }

      return null;
   }

   void clearFormattingElementsToLastMarker() {
      while(!this.formattingElements.isEmpty() && this.removeLastFormattingElement() != null) {
      }

   }

   void clearStackToTableBodyContext() {
      this.clearStackToContext("tbody", "tfoot", "thead", "template");
   }

   void clearStackToTableContext() {
      this.clearStackToContext("table");
   }

   void clearStackToTableRowContext() {
      this.clearStackToContext("tr", "template");
   }

   ParseSettings defaultSettings() {
      return ParseSettings.htmlDefault;
   }

   void error(HtmlTreeBuilderState var1) {
      if (this.errors.canAddError()) {
         this.errors.add(new ParseError(this.reader.pos(), "Unexpected token [%s] when in state [%s]", new Object[]{this.currentToken.tokenType(), var1}));
      }

   }

   void framesetOk(boolean var1) {
      this.framesetOk = var1;
   }

   boolean framesetOk() {
      return this.framesetOk;
   }

   void generateImpliedEndTags() {
      this.generateImpliedEndTags((String)null);
   }

   void generateImpliedEndTags(String var1) {
      while(var1 != null && !this.currentElement().nodeName().equals(var1) && StringUtil.inSorted(this.currentElement().nodeName(), TagSearchEndTags)) {
         this.pop();
      }

   }

   Element getActiveFormattingElement(String var1) {
      for(int var2 = this.formattingElements.size() - 1; var2 >= 0; --var2) {
         Element var3 = (Element)this.formattingElements.get(var2);
         if (var3 == null) {
            break;
         }

         if (var3.nodeName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   String getBaseUri() {
      return this.baseUri;
   }

   Document getDocument() {
      return this.doc;
   }

   FormElement getFormElement() {
      return this.formElement;
   }

   Element getFromStack(String var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         Element var3 = (Element)this.stack.get(var2);
         if (var3.nodeName().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   Element getHeadElement() {
      return this.headElement;
   }

   List<String> getPendingTableCharacters() {
      return this.pendingTableCharacters;
   }

   ArrayList<Element> getStack() {
      return this.stack;
   }

   boolean inButtonScope(String var1) {
      return this.inScope(var1, TagSearchButton);
   }

   boolean inListItemScope(String var1) {
      return this.inScope(var1, TagSearchList);
   }

   boolean inScope(String var1) {
      return this.inScope(var1, (String[])null);
   }

   boolean inScope(String var1, String[] var2) {
      return this.inSpecificScope(var1, TagsSearchInScope, var2);
   }

   boolean inScope(String[] var1) {
      return this.inSpecificScope((String[])var1, TagsSearchInScope, (String[])null);
   }

   boolean inSelectScope(String var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         String var3 = ((Element)this.stack.get(var2)).nodeName();
         if (var3.equals(var1)) {
            return true;
         }

         if (!StringUtil.inSorted(var3, TagSearchSelectScope)) {
            return false;
         }
      }

      Validate.fail("Should not be reachable");
      return false;
   }

   boolean inTableScope(String var1) {
      return this.inSpecificScope((String)var1, TagSearchTableScope, (String[])null);
   }

   protected void initialiseParse(Reader var1, String var2, ParseErrorList var3, ParseSettings var4) {
      super.initialiseParse(var1, var2, var3, var4);
      this.state = HtmlTreeBuilderState.Initial;
      this.originalState = null;
      this.baseUriSetFromDoc = false;
      this.headElement = null;
      this.formElement = null;
      this.contextElement = null;
      this.formattingElements = new ArrayList();
      this.pendingTableCharacters = new ArrayList();
      this.emptyEnd = new Token.EndTag();
      this.framesetOk = true;
      this.fosterInserts = false;
      this.fragmentParsing = false;
   }

   Element insert(Token.StartTag var1) {
      Element var2;
      if (var1.isSelfClosing()) {
         var2 = this.insertEmpty(var1);
         this.stack.add(var2);
         this.tokeniser.transition(TokeniserState.Data);
         this.tokeniser.emit((Token)this.emptyEnd.reset().name(var2.tagName()));
         return var2;
      } else {
         var2 = new Element(Tag.valueOf(var1.name(), this.settings), this.baseUri, this.settings.normalizeAttributes(var1.attributes));
         this.insert(var2);
         return var2;
      }
   }

   void insert(Element var1) {
      this.insertNode(var1);
      this.stack.add(var1);
   }

   void insert(Token.Character var1) {
      String var2 = this.currentElement().tagName();
      String var3 = var1.getData();
      Object var4;
      if (var1.isCData()) {
         var4 = new CDataNode(var3);
      } else if (!var2.equals("script") && !var2.equals("style")) {
         var4 = new TextNode(var3);
      } else {
         var4 = new DataNode(var3);
      }

      this.currentElement().appendChild((Node)var4);
   }

   void insert(Token.Comment var1) {
      this.insertNode(new Comment(var1.getData()));
   }

   Element insertEmpty(Token.StartTag var1) {
      Tag var3 = Tag.valueOf(var1.name(), this.settings);
      Element var2 = new Element(var3, this.baseUri, var1.attributes);
      this.insertNode(var2);
      if (var1.isSelfClosing()) {
         if (var3.isKnownTag()) {
            if (!var3.isEmpty()) {
               this.tokeniser.error("Tag cannot be self closing; not a void tag");
            }
         } else {
            var3.setSelfClosing();
         }
      }

      return var2;
   }

   FormElement insertForm(Token.StartTag var1, boolean var2) {
      FormElement var3 = new FormElement(Tag.valueOf(var1.name(), this.settings), this.baseUri, var1.attributes);
      this.setFormElement(var3);
      this.insertNode(var3);
      if (var2) {
         this.stack.add(var3);
      }

      return var3;
   }

   void insertInFosterParent(Node var1) {
      Element var4 = this.getFromStack("table");
      boolean var2 = false;
      Element var3;
      if (var4 != null) {
         if (var4.parent() != null) {
            var3 = var4.parent();
            var2 = true;
         } else {
            var3 = this.aboveOnStack(var4);
         }
      } else {
         var3 = (Element)this.stack.get(0);
      }

      if (var2) {
         Validate.notNull(var4);
         var4.before(var1);
      } else {
         var3.appendChild(var1);
      }

   }

   void insertMarkerToFormattingElements() {
      this.formattingElements.add((Object)null);
   }

   void insertOnStackAfter(Element var1, Element var2) {
      int var3 = this.stack.lastIndexOf(var1);
      boolean var4;
      if (var3 != -1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Validate.isTrue(var4);
      this.stack.add(var3 + 1, var2);
   }

   Element insertStartTag(String var1) {
      Element var2 = new Element(Tag.valueOf(var1, this.settings), this.baseUri);
      this.insert(var2);
      return var2;
   }

   boolean isFosterInserts() {
      return this.fosterInserts;
   }

   boolean isFragmentParsing() {
      return this.fragmentParsing;
   }

   boolean isInActiveFormattingElements(Element var1) {
      return this.isElementInQueue(this.formattingElements, var1);
   }

   boolean isSpecial(Element var1) {
      return StringUtil.inSorted(var1.nodeName(), TagSearchSpecial);
   }

   Element lastFormattingElement() {
      Element var2;
      if (this.formattingElements.size() > 0) {
         ArrayList var1 = this.formattingElements;
         var2 = (Element)var1.get(var1.size() - 1);
      } else {
         var2 = null;
      }

      return var2;
   }

   void markInsertionMode() {
      this.originalState = this.state;
   }

   void maybeSetBaseUri(Element var1) {
      if (!this.baseUriSetFromDoc) {
         String var2 = var1.absUrl("href");
         if (var2.length() != 0) {
            this.baseUri = var2;
            this.baseUriSetFromDoc = true;
            this.doc.setBaseUri(var2);
         }

      }
   }

   void newPendingTableCharacters() {
      this.pendingTableCharacters = new ArrayList();
   }

   boolean onStack(Element var1) {
      return this.isElementInQueue(this.stack, var1);
   }

   HtmlTreeBuilderState originalState() {
      return this.originalState;
   }

   List<Node> parseFragment(String var1, Element var2, String var3, ParseErrorList var4, ParseSettings var5) {
      this.state = HtmlTreeBuilderState.Initial;
      this.initialiseParse(new StringReader(var1), var3, var4, var5);
      this.contextElement = var2;
      this.fragmentParsing = true;
      Element var7;
      if (var2 != null) {
         if (var2.ownerDocument() != null) {
            this.doc.quirksMode(var2.ownerDocument().quirksMode());
         }

         var1 = var2.tagName();
         if (StringUtil.in(var1, "title", "textarea")) {
            this.tokeniser.transition(TokeniserState.Rcdata);
         } else if (StringUtil.in(var1, "iframe", "noembed", "noframes", "style", "xmp")) {
            this.tokeniser.transition(TokeniserState.Rawtext);
         } else if (var1.equals("script")) {
            this.tokeniser.transition(TokeniserState.ScriptData);
         } else if (var1.equals("noscript")) {
            this.tokeniser.transition(TokeniserState.Data);
         } else if (var1.equals("plaintext")) {
            this.tokeniser.transition(TokeniserState.Data);
         } else {
            this.tokeniser.transition(TokeniserState.Data);
         }

         Element var8 = new Element(Tag.valueOf("html", var5), var3);
         this.doc.appendChild(var8);
         this.stack.add(var8);
         this.resetInsertionMode();
         Elements var6 = var2.parents();
         var6.add(0, var2);
         Iterator var9 = var6.iterator();

         while(true) {
            var7 = var8;
            if (!var9.hasNext()) {
               break;
            }

            var7 = (Element)var9.next();
            if (var7 instanceof FormElement) {
               this.formElement = (FormElement)var7;
               var7 = var8;
               break;
            }
         }
      } else {
         var7 = null;
      }

      this.runParser();
      return var2 != null ? var7.childNodes() : this.doc.childNodes();
   }

   Element pop() {
      int var1 = this.stack.size();
      return (Element)this.stack.remove(var1 - 1);
   }

   void popStackToBefore(String var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0 && !((Element)this.stack.get(var2)).nodeName().equals(var1); --var2) {
         this.stack.remove(var2);
      }

   }

   void popStackToClose(String var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         Element var3 = (Element)this.stack.get(var2);
         this.stack.remove(var2);
         if (var3.nodeName().equals(var1)) {
            break;
         }
      }

   }

   void popStackToClose(String... var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         Element var3 = (Element)this.stack.get(var2);
         this.stack.remove(var2);
         if (StringUtil.inSorted(var3.nodeName(), var1)) {
            break;
         }
      }

   }

   protected boolean process(Token var1) {
      this.currentToken = var1;
      return this.state.process(var1, this);
   }

   boolean process(Token var1, HtmlTreeBuilderState var2) {
      this.currentToken = var1;
      return var2.process(var1, this);
   }

   void push(Element var1) {
      this.stack.add(var1);
   }

   void pushActiveFormattingElements(Element var1) {
      int var3 = this.formattingElements.size() - 1;

      int var4;
      for(int var2 = 0; var3 >= 0; var2 = var4) {
         Element var5 = (Element)this.formattingElements.get(var3);
         if (var5 == null) {
            break;
         }

         var4 = var2;
         if (this.isSameFormattingElement(var1, var5)) {
            var4 = var2 + 1;
         }

         if (var4 == 3) {
            this.formattingElements.remove(var3);
            break;
         }

         --var3;
      }

      this.formattingElements.add(var1);
   }

   void reconstructFormattingElements() {
      Element var5 = this.lastFormattingElement();
      if (var5 != null && !this.onStack(var5)) {
         int var1 = this.formattingElements.size();
         boolean var3 = true;
         int var4 = var1 - 1;
         var1 = var4;

         while(true) {
            int var2;
            Element var6;
            ArrayList var7;
            if (var1 != 0) {
               var7 = this.formattingElements;
               var2 = var1 - 1;
               var6 = (Element)var7.get(var2);
               var5 = var6;
               var1 = var2;
               if (var6 != null) {
                  var5 = var6;
                  var1 = var2;
                  if (!this.onStack(var6)) {
                     continue;
                  }

                  var1 = var2;
                  var5 = var6;
               }

               var3 = false;
            }

            while(true) {
               var2 = var1;
               if (!var3) {
                  var7 = this.formattingElements;
                  var2 = var1 + 1;
                  var5 = (Element)var7.get(var2);
               }

               Validate.notNull(var5);
               var6 = this.insertStartTag(var5.nodeName());
               var6.attributes().addAll(var5.attributes());
               this.formattingElements.set(var2, var6);
               var1 = var2;
               if (var2 == var4) {
                  return;
               }

               var3 = false;
            }
         }
      }
   }

   void removeFromActiveFormattingElements(Element var1) {
      for(int var2 = this.formattingElements.size() - 1; var2 >= 0; --var2) {
         if ((Element)this.formattingElements.get(var2) == var1) {
            this.formattingElements.remove(var2);
            break;
         }
      }

   }

   boolean removeFromStack(Element var1) {
      for(int var2 = this.stack.size() - 1; var2 >= 0; --var2) {
         if ((Element)this.stack.get(var2) == var1) {
            this.stack.remove(var2);
            return true;
         }
      }

      return false;
   }

   Element removeLastFormattingElement() {
      int var1 = this.formattingElements.size();
      return var1 > 0 ? (Element)this.formattingElements.remove(var1 - 1) : null;
   }

   void replaceActiveFormattingElement(Element var1, Element var2) {
      this.replaceInQueue(this.formattingElements, var1, var2);
   }

   void replaceOnStack(Element var1, Element var2) {
      this.replaceInQueue(this.stack, var1, var2);
   }

   void resetInsertionMode() {
      int var1 = this.stack.size() - 1;
      boolean var2 = false;

      while(var1 >= 0) {
         Element var3 = (Element)this.stack.get(var1);
         if (var1 == 0) {
            var3 = this.contextElement;
            var2 = true;
         }

         String var4 = var3.nodeName();
         if ("select".equals(var4)) {
            this.transition(HtmlTreeBuilderState.InSelect);
            break;
         }

         if (!"td".equals(var4) && (!"th".equals(var4) || var2)) {
            if ("tr".equals(var4)) {
               this.transition(HtmlTreeBuilderState.InRow);
               break;
            }

            if (!"tbody".equals(var4) && !"thead".equals(var4) && !"tfoot".equals(var4)) {
               if ("caption".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.InCaption);
                  break;
               }

               if ("colgroup".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.InColumnGroup);
                  break;
               }

               if ("table".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.InTable);
                  break;
               }

               if ("head".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.InBody);
                  break;
               }

               if ("body".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.InBody);
                  break;
               }

               if ("frameset".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.InFrameset);
                  break;
               }

               if ("html".equals(var4)) {
                  this.transition(HtmlTreeBuilderState.BeforeHead);
                  break;
               }

               if (var2) {
                  this.transition(HtmlTreeBuilderState.InBody);
                  break;
               }

               --var1;
               continue;
            }

            this.transition(HtmlTreeBuilderState.InTableBody);
            break;
         }

         this.transition(HtmlTreeBuilderState.InCell);
         break;
      }

   }

   void setFormElement(FormElement var1) {
      this.formElement = var1;
   }

   void setFosterInserts(boolean var1) {
      this.fosterInserts = var1;
   }

   void setHeadElement(Element var1) {
      this.headElement = var1;
   }

   void setPendingTableCharacters(List<String> var1) {
      this.pendingTableCharacters = var1;
   }

   HtmlTreeBuilderState state() {
      return this.state;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TreeBuilder{currentToken=");
      var1.append(this.currentToken);
      var1.append(", state=");
      var1.append(this.state);
      var1.append(", currentElement=");
      var1.append(this.currentElement());
      var1.append('}');
      return var1.toString();
   }

   void transition(HtmlTreeBuilderState var1) {
      this.state = var1;
   }
}
