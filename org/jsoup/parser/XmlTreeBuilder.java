package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.Jsoup;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;

public class XmlTreeBuilder extends TreeBuilder {
   private void insertNode(Node var1) {
      this.currentElement().appendChild(var1);
   }

   private void popStackToClose(Token.EndTag var1) {
      String var3 = this.settings.normalizeTag(var1.tagName);
      int var2 = this.stack.size() - 1;

      Element var4;
      while(true) {
         if (var2 < 0) {
            var4 = null;
            break;
         }

         var4 = (Element)this.stack.get(var2);
         if (var4.nodeName().equals(var3)) {
            break;
         }

         --var2;
      }

      if (var4 != null) {
         for(var2 = this.stack.size() - 1; var2 >= 0; --var2) {
            Element var5 = (Element)this.stack.get(var2);
            this.stack.remove(var2);
            if (var5 == var4) {
               break;
            }
         }

      }
   }

   ParseSettings defaultSettings() {
      return ParseSettings.preserveCase;
   }

   protected void initialiseParse(Reader var1, String var2, ParseErrorList var3, ParseSettings var4) {
      super.initialiseParse(var1, var2, var3, var4);
      this.stack.add(this.doc);
      this.doc.outputSettings().syntax(Document.OutputSettings.Syntax.xml);
   }

   Element insert(Token.StartTag var1) {
      Tag var2 = Tag.valueOf(var1.name(), this.settings);
      Element var3 = new Element(var2, this.baseUri, this.settings.normalizeAttributes(var1.attributes));
      this.insertNode(var3);
      if (var1.isSelfClosing()) {
         if (!var2.isKnownTag()) {
            var2.setSelfClosing();
         }
      } else {
         this.stack.add(var3);
      }

      return var3;
   }

   void insert(Token.Character var1) {
      String var2 = var1.getData();
      Object var3;
      if (var1.isCData()) {
         var3 = new CDataNode(var2);
      } else {
         var3 = new TextNode(var2);
      }

      this.insertNode((Node)var3);
   }

   void insert(Token.Comment var1) {
      Comment var3 = new Comment(var1.getData());
      Object var2 = var3;
      if (var1.bogus) {
         String var5 = var3.getData();
         var2 = var3;
         if (var5.length() > 1) {
            label15: {
               if (!var5.startsWith("!")) {
                  var2 = var3;
                  if (!var5.startsWith("?")) {
                     break label15;
                  }
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("<");
               var6.append(var5.substring(1, var5.length() - 1));
               var6.append(">");
               Document var4 = Jsoup.parse(var6.toString(), this.baseUri, Parser.xmlParser());
               var2 = var3;
               if (var4.childNodeSize() > 0) {
                  Element var7 = var4.child(0);
                  var2 = new XmlDeclaration(this.settings.normalizeTag(var7.tagName()), var5.startsWith("!"));
                  ((Node)var2).attributes().addAll(var7.attributes());
               }
            }
         }
      }

      this.insertNode((Node)var2);
   }

   void insert(Token.Doctype var1) {
      DocumentType var2 = new DocumentType(this.settings.normalizeTag(var1.getName()), var1.getPublicIdentifier(), var1.getSystemIdentifier());
      var2.setPubSysKey(var1.getPubSysKey());
      this.insertNode(var2);
   }

   Document parse(Reader var1, String var2) {
      return this.parse(var1, var2, ParseErrorList.noTracking(), ParseSettings.preserveCase);
   }

   Document parse(String var1, String var2) {
      return this.parse(new StringReader(var1), var2, ParseErrorList.noTracking(), ParseSettings.preserveCase);
   }

   List<Node> parseFragment(String var1, String var2, ParseErrorList var3, ParseSettings var4) {
      this.initialiseParse(new StringReader(var1), var2, var3, var4);
      this.runParser();
      return this.doc.childNodes();
   }

   protected boolean process(Token var1) {
      switch (null.$SwitchMap$org$jsoup$parser$Token$TokenType[var1.type.ordinal()]) {
         case 1:
            this.insert(var1.asStartTag());
            break;
         case 2:
            this.popStackToClose(var1.asEndTag());
            break;
         case 3:
            this.insert(var1.asComment());
            break;
         case 4:
            this.insert(var1.asCharacter());
            break;
         case 5:
            this.insert(var1.asDoctype());
         case 6:
            break;
         default:
            StringBuilder var2 = new StringBuilder();
            var2.append("Unexpected token type: ");
            var2.append(var1.type);
            Validate.fail(var2.toString());
      }

      return true;
   }
}
