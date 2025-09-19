package org.jsoup.parser;

import java.util.HashMap;
import java.util.Map;
import org.jsoup.helper.Validate;

public class Tag {
   private static final String[] blockTags;
   private static final String[] emptyTags;
   private static final String[] formListedTags;
   private static final String[] formSubmitTags;
   private static final String[] formatAsInlineTags;
   private static final String[] inlineTags;
   private static final String[] preserveWhitespaceTags;
   private static final Map<String, Tag> tags = new HashMap();
   private boolean canContainInline = true;
   private boolean empty = false;
   private boolean formList = false;
   private boolean formSubmit = false;
   private boolean formatAsBlock = true;
   private boolean isBlock = true;
   private boolean preserveWhitespace = false;
   private boolean selfClosing = false;
   private String tagName;

   static {
      String[] var3 = new String[]{"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math"};
      blockTags = var3;
      inlineTags = new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", "time", "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", "param", "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track", "data", "bdi", "s"};
      emptyTags = new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", "param", "source", "track"};
      formatAsInlineTags = new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
      preserveWhitespaceTags = new String[]{"pre", "plaintext", "title", "textarea"};
      formListedTags = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
      formSubmitTags = new String[]{"input", "keygen", "object", "select", "textarea"};
      int var2 = var3.length;
      byte var1 = 0;

      int var0;
      for(var0 = 0; var0 < var2; ++var0) {
         register(new Tag(var3[var0]));
      }

      String[] var4 = inlineTags;
      var2 = var4.length;

      for(var0 = 0; var0 < var2; ++var0) {
         Tag var5 = new Tag(var4[var0]);
         var5.isBlock = false;
         var5.formatAsBlock = false;
         register(var5);
      }

      var3 = emptyTags;
      var2 = var3.length;

      String var6;
      Tag var7;
      for(var0 = 0; var0 < var2; ++var0) {
         var6 = var3[var0];
         var7 = (Tag)tags.get(var6);
         Validate.notNull(var7);
         var7.canContainInline = false;
         var7.empty = true;
      }

      var3 = formatAsInlineTags;
      var2 = var3.length;

      for(var0 = 0; var0 < var2; ++var0) {
         var6 = var3[var0];
         var7 = (Tag)tags.get(var6);
         Validate.notNull(var7);
         var7.formatAsBlock = false;
      }

      var3 = preserveWhitespaceTags;
      var2 = var3.length;

      for(var0 = 0; var0 < var2; ++var0) {
         var6 = var3[var0];
         var7 = (Tag)tags.get(var6);
         Validate.notNull(var7);
         var7.preserveWhitespace = true;
      }

      var3 = formListedTags;
      var2 = var3.length;

      for(var0 = 0; var0 < var2; ++var0) {
         var6 = var3[var0];
         var7 = (Tag)tags.get(var6);
         Validate.notNull(var7);
         var7.formList = true;
      }

      var3 = formSubmitTags;
      var2 = var3.length;

      for(var0 = var1; var0 < var2; ++var0) {
         var6 = var3[var0];
         var7 = (Tag)tags.get(var6);
         Validate.notNull(var7);
         var7.formSubmit = true;
      }

   }

   private Tag(String var1) {
      this.tagName = var1;
   }

   public static boolean isKnownTag(String var0) {
      return tags.containsKey(var0);
   }

   private static void register(Tag var0) {
      tags.put(var0.tagName, var0);
   }

   public static Tag valueOf(String var0) {
      return valueOf(var0, ParseSettings.preserveCase);
   }

   public static Tag valueOf(String var0, ParseSettings var1) {
      Validate.notNull(var0);
      Map var4 = tags;
      Tag var3 = (Tag)var4.get(var0);
      Tag var2 = var3;
      if (var3 == null) {
         String var6 = var1.normalizeTag(var0);
         Validate.notEmpty(var6);
         Tag var5 = (Tag)var4.get(var6);
         var2 = var5;
         if (var5 == null) {
            var2 = new Tag(var6);
            var2.isBlock = false;
         }
      }

      return var2;
   }

   public boolean canContainBlock() {
      return this.isBlock;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Tag)) {
         return false;
      } else {
         Tag var3 = (Tag)var1;
         if (!this.tagName.equals(var3.tagName)) {
            return false;
         } else if (this.canContainInline != var3.canContainInline) {
            return false;
         } else if (this.empty != var3.empty) {
            return false;
         } else if (this.formatAsBlock != var3.formatAsBlock) {
            return false;
         } else if (this.isBlock != var3.isBlock) {
            return false;
         } else if (this.preserveWhitespace != var3.preserveWhitespace) {
            return false;
         } else if (this.selfClosing != var3.selfClosing) {
            return false;
         } else if (this.formList != var3.formList) {
            return false;
         } else {
            if (this.formSubmit != var3.formSubmit) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   public boolean formatAsBlock() {
      return this.formatAsBlock;
   }

   public String getName() {
      return this.tagName;
   }

   public int hashCode() {
      return (((((((this.tagName.hashCode() * 31 + this.isBlock) * 31 + this.formatAsBlock) * 31 + this.canContainInline) * 31 + this.empty) * 31 + this.selfClosing) * 31 + this.preserveWhitespace) * 31 + this.formList) * 31 + this.formSubmit;
   }

   public boolean isBlock() {
      return this.isBlock;
   }

   public boolean isData() {
      boolean var1;
      if (!this.canContainInline && !this.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isEmpty() {
      return this.empty;
   }

   public boolean isFormListed() {
      return this.formList;
   }

   public boolean isFormSubmittable() {
      return this.formSubmit;
   }

   public boolean isInline() {
      return this.isBlock ^ true;
   }

   public boolean isKnownTag() {
      return tags.containsKey(this.tagName);
   }

   public boolean isSelfClosing() {
      boolean var1;
      if (!this.empty && !this.selfClosing) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean preserveWhitespace() {
      return this.preserveWhitespace;
   }

   Tag setSelfClosing() {
      this.selfClosing = true;
      return this;
   }

   public String toString() {
      return this.tagName;
   }
}
