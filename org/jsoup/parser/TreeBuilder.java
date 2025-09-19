package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

abstract class TreeBuilder {
   protected String baseUri;
   protected Token currentToken;
   protected Document doc;
   private Token.EndTag end = new Token.EndTag();
   protected ParseErrorList errors;
   CharacterReader reader;
   protected ParseSettings settings;
   protected ArrayList<Element> stack;
   private Token.StartTag start = new Token.StartTag();
   Tokeniser tokeniser;

   protected Element currentElement() {
      int var1 = this.stack.size();
      Element var2;
      if (var1 > 0) {
         var2 = (Element)this.stack.get(var1 - 1);
      } else {
         var2 = null;
      }

      return var2;
   }

   abstract ParseSettings defaultSettings();

   protected void initialiseParse(Reader var1, String var2, ParseErrorList var3, ParseSettings var4) {
      Validate.notNull(var1, "String input must not be null");
      Validate.notNull(var2, "BaseURI must not be null");
      this.doc = new Document(var2);
      this.settings = var4;
      this.reader = new CharacterReader(var1);
      this.errors = var3;
      this.currentToken = null;
      this.tokeniser = new Tokeniser(this.reader, var3);
      this.stack = new ArrayList(32);
      this.baseUri = var2;
   }

   Document parse(Reader var1, String var2, ParseErrorList var3, ParseSettings var4) {
      this.initialiseParse(var1, var2, var3, var4);
      this.runParser();
      return this.doc;
   }

   protected abstract boolean process(Token var1);

   protected boolean processEndTag(String var1) {
      Token var2 = this.currentToken;
      Token.EndTag var3 = this.end;
      return var2 == var3 ? this.process((new Token.EndTag()).name(var1)) : this.process(var3.reset().name(var1));
   }

   protected boolean processStartTag(String var1) {
      Token var2 = this.currentToken;
      Token.StartTag var3 = this.start;
      return var2 == var3 ? this.process((new Token.StartTag()).name(var1)) : this.process(var3.reset().name(var1));
   }

   public boolean processStartTag(String var1, Attributes var2) {
      Token var4 = this.currentToken;
      Token.StartTag var3 = this.start;
      if (var4 == var3) {
         return this.process((new Token.StartTag()).nameAttr(var1, var2));
      } else {
         var3.reset();
         this.start.nameAttr(var1, var2);
         return this.process(this.start);
      }
   }

   protected void runParser() {
      Token var1;
      do {
         var1 = this.tokeniser.read();
         this.process(var1);
         var1.reset();
      } while(var1.type != Token.TokenType.EOF);

   }
}
