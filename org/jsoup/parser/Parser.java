package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

public class Parser {
   private static final int DEFAULT_MAX_ERRORS = 0;
   private ParseErrorList errors;
   private int maxErrors = 0;
   private ParseSettings settings;
   private TreeBuilder treeBuilder;

   public Parser(TreeBuilder var1) {
      this.treeBuilder = var1;
      this.settings = var1.defaultSettings();
   }

   public static Parser htmlParser() {
      return new Parser(new HtmlTreeBuilder());
   }

   public static Document parse(String var0, String var1) {
      HtmlTreeBuilder var2 = new HtmlTreeBuilder();
      return var2.parse(new StringReader(var0), var1, ParseErrorList.noTracking(), var2.defaultSettings());
   }

   public static Document parseBodyFragment(String var0, String var1) {
      Document var4 = Document.createShell(var1);
      Element var5 = var4.body();
      List var6 = parseFragment(var0, var5, var1);
      Node[] var7 = (Node[])var6.toArray(new Node[var6.size()]);

      int var2;
      for(var2 = var7.length - 1; var2 > 0; --var2) {
         var7[var2].remove();
      }

      int var3 = var7.length;

      for(var2 = 0; var2 < var3; ++var2) {
         var5.appendChild(var7[var2]);
      }

      return var4;
   }

   public static Document parseBodyFragmentRelaxed(String var0, String var1) {
      return parse(var0, var1);
   }

   public static List<Node> parseFragment(String var0, Element var1, String var2) {
      HtmlTreeBuilder var3 = new HtmlTreeBuilder();
      return var3.parseFragment(var0, var1, var2, ParseErrorList.noTracking(), var3.defaultSettings());
   }

   public static List<Node> parseFragment(String var0, Element var1, String var2, ParseErrorList var3) {
      HtmlTreeBuilder var4 = new HtmlTreeBuilder();
      return var4.parseFragment(var0, var1, var2, var3, var4.defaultSettings());
   }

   public static List<Node> parseXmlFragment(String var0, String var1) {
      XmlTreeBuilder var2 = new XmlTreeBuilder();
      return var2.parseFragment(var0, var1, ParseErrorList.noTracking(), var2.defaultSettings());
   }

   public static String unescapeEntities(String var0, boolean var1) {
      return (new Tokeniser(new CharacterReader(var0), ParseErrorList.noTracking())).unescapeEntities(var1);
   }

   public static Parser xmlParser() {
      return new Parser(new XmlTreeBuilder());
   }

   public List<ParseError> getErrors() {
      return this.errors;
   }

   public TreeBuilder getTreeBuilder() {
      return this.treeBuilder;
   }

   public boolean isTrackErrors() {
      boolean var1;
      if (this.maxErrors > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Document parseInput(Reader var1, String var2) {
      ParseErrorList var3;
      if (this.isTrackErrors()) {
         var3 = ParseErrorList.tracking(this.maxErrors);
      } else {
         var3 = ParseErrorList.noTracking();
      }

      this.errors = var3;
      return this.treeBuilder.parse(var1, var2, var3, this.settings);
   }

   public Document parseInput(String var1, String var2) {
      ParseErrorList var3;
      if (this.isTrackErrors()) {
         var3 = ParseErrorList.tracking(this.maxErrors);
      } else {
         var3 = ParseErrorList.noTracking();
      }

      this.errors = var3;
      return this.treeBuilder.parse(new StringReader(var1), var2, this.errors, this.settings);
   }

   public Parser setTrackErrors(int var1) {
      this.maxErrors = var1;
      return this;
   }

   public Parser setTreeBuilder(TreeBuilder var1) {
      this.treeBuilder = var1;
      return this;
   }

   public ParseSettings settings() {
      return this.settings;
   }

   public Parser settings(ParseSettings var1) {
      this.settings = var1;
      return this;
   }
}
