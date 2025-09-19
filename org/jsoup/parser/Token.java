package org.jsoup.parser;

import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Attributes;

abstract class Token {
   TokenType type;

   private Token() {
   }

   // $FF: synthetic method
   Token(Object var1) {
      this();
   }

   static void reset(StringBuilder var0) {
      if (var0 != null) {
         var0.delete(0, var0.length());
      }

   }

   final Character asCharacter() {
      return (Character)this;
   }

   final Comment asComment() {
      return (Comment)this;
   }

   final Doctype asDoctype() {
      return (Doctype)this;
   }

   final EndTag asEndTag() {
      return (EndTag)this;
   }

   final StartTag asStartTag() {
      return (StartTag)this;
   }

   final boolean isCData() {
      return this instanceof CData;
   }

   final boolean isCharacter() {
      boolean var1;
      if (this.type == Token.TokenType.Character) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isComment() {
      boolean var1;
      if (this.type == Token.TokenType.Comment) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isDoctype() {
      boolean var1;
      if (this.type == Token.TokenType.Doctype) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isEOF() {
      boolean var1;
      if (this.type == Token.TokenType.EOF) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isEndTag() {
      boolean var1;
      if (this.type == Token.TokenType.EndTag) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean isStartTag() {
      boolean var1;
      if (this.type == Token.TokenType.StartTag) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   abstract Token reset();

   String tokenType() {
      return this.getClass().getSimpleName();
   }

   static final class CData extends Character {
      CData(String var1) {
         this.data(var1);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("<![CDATA[");
         var1.append(this.getData());
         var1.append("]]>");
         return var1.toString();
      }
   }

   static class Character extends Token {
      private String data;

      Character() {
         super(null);
         this.type = Token.TokenType.Character;
      }

      Character data(String var1) {
         this.data = var1;
         return this;
      }

      String getData() {
         return this.data;
      }

      Token reset() {
         this.data = null;
         return this;
      }

      public String toString() {
         return this.getData();
      }
   }

   static final class Comment extends Token {
      boolean bogus = false;
      final StringBuilder data = new StringBuilder();

      Comment() {
         super(null);
         this.type = Token.TokenType.Comment;
      }

      String getData() {
         return this.data.toString();
      }

      Token reset() {
         reset(this.data);
         this.bogus = false;
         return this;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("<!--");
         var1.append(this.getData());
         var1.append("-->");
         return var1.toString();
      }
   }

   static final class Doctype extends Token {
      boolean forceQuirks = false;
      final StringBuilder name = new StringBuilder();
      String pubSysKey = null;
      final StringBuilder publicIdentifier = new StringBuilder();
      final StringBuilder systemIdentifier = new StringBuilder();

      Doctype() {
         super(null);
         this.type = Token.TokenType.Doctype;
      }

      String getName() {
         return this.name.toString();
      }

      String getPubSysKey() {
         return this.pubSysKey;
      }

      String getPublicIdentifier() {
         return this.publicIdentifier.toString();
      }

      public String getSystemIdentifier() {
         return this.systemIdentifier.toString();
      }

      public boolean isForceQuirks() {
         return this.forceQuirks;
      }

      Token reset() {
         reset(this.name);
         this.pubSysKey = null;
         reset(this.publicIdentifier);
         reset(this.systemIdentifier);
         this.forceQuirks = false;
         return this;
      }
   }

   static final class EOF extends Token {
      EOF() {
         super(null);
         this.type = Token.TokenType.EOF;
      }

      Token reset() {
         return this;
      }
   }

   static final class EndTag extends Tag {
      EndTag() {
         this.type = Token.TokenType.EndTag;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("</");
         var1.append(this.name());
         var1.append(">");
         return var1.toString();
      }
   }

   static final class StartTag extends Tag {
      StartTag() {
         this.attributes = new Attributes();
         this.type = Token.TokenType.StartTag;
      }

      StartTag nameAttr(String var1, Attributes var2) {
         this.tagName = var1;
         this.attributes = var2;
         this.normalName = Normalizer.lowerCase(this.tagName);
         return this;
      }

      Tag reset() {
         super.reset();
         this.attributes = new Attributes();
         return this;
      }

      public String toString() {
         StringBuilder var1;
         if (this.attributes != null && this.attributes.size() > 0) {
            var1 = new StringBuilder();
            var1.append("<");
            var1.append(this.name());
            var1.append(" ");
            var1.append(this.attributes.toString());
            var1.append(">");
            return var1.toString();
         } else {
            var1 = new StringBuilder();
            var1.append("<");
            var1.append(this.name());
            var1.append(">");
            return var1.toString();
         }
      }
   }

   abstract static class Tag extends Token {
      Attributes attributes;
      private boolean hasEmptyAttributeValue = false;
      private boolean hasPendingAttributeValue = false;
      protected String normalName;
      private String pendingAttributeName;
      private StringBuilder pendingAttributeValue = new StringBuilder();
      private String pendingAttributeValueS;
      boolean selfClosing = false;
      protected String tagName;

      Tag() {
         super(null);
      }

      private void ensureAttributeValue() {
         this.hasPendingAttributeValue = true;
         String var1 = this.pendingAttributeValueS;
         if (var1 != null) {
            this.pendingAttributeValue.append(var1);
            this.pendingAttributeValueS = null;
         }

      }

      final void appendAttributeName(char var1) {
         this.appendAttributeName(String.valueOf(var1));
      }

      final void appendAttributeName(String var1) {
         String var2 = this.pendingAttributeName;
         if (var2 != null) {
            var1 = var2.concat(var1);
         }

         this.pendingAttributeName = var1;
      }

      final void appendAttributeValue(char var1) {
         this.ensureAttributeValue();
         this.pendingAttributeValue.append(var1);
      }

      final void appendAttributeValue(String var1) {
         this.ensureAttributeValue();
         if (this.pendingAttributeValue.length() == 0) {
            this.pendingAttributeValueS = var1;
         } else {
            this.pendingAttributeValue.append(var1);
         }

      }

      final void appendAttributeValue(char[] var1) {
         this.ensureAttributeValue();
         this.pendingAttributeValue.append(var1);
      }

      final void appendAttributeValue(int[] var1) {
         this.ensureAttributeValue();
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            int var4 = var1[var2];
            this.pendingAttributeValue.appendCodePoint(var4);
         }

      }

      final void appendTagName(char var1) {
         this.appendTagName(String.valueOf(var1));
      }

      final void appendTagName(String var1) {
         String var2 = this.tagName;
         if (var2 != null) {
            var1 = var2.concat(var1);
         }

         this.tagName = var1;
         this.normalName = Normalizer.lowerCase(var1);
      }

      final void finaliseTag() {
         if (this.pendingAttributeName != null) {
            this.newAttribute();
         }

      }

      final Attributes getAttributes() {
         return this.attributes;
      }

      final boolean isSelfClosing() {
         return this.selfClosing;
      }

      final String name() {
         String var2 = this.tagName;
         boolean var1;
         if (var2 != null && var2.length() != 0) {
            var1 = false;
         } else {
            var1 = true;
         }

         Validate.isFalse(var1);
         return this.tagName;
      }

      final Tag name(String var1) {
         this.tagName = var1;
         this.normalName = Normalizer.lowerCase(var1);
         return this;
      }

      final void newAttribute() {
         if (this.attributes == null) {
            this.attributes = new Attributes();
         }

         String var1 = this.pendingAttributeName;
         if (var1 != null) {
            var1 = var1.trim();
            this.pendingAttributeName = var1;
            if (var1.length() > 0) {
               if (this.hasPendingAttributeValue) {
                  if (this.pendingAttributeValue.length() > 0) {
                     var1 = this.pendingAttributeValue.toString();
                  } else {
                     var1 = this.pendingAttributeValueS;
                  }
               } else if (this.hasEmptyAttributeValue) {
                  var1 = "";
               } else {
                  var1 = null;
               }

               this.attributes.put(this.pendingAttributeName, var1);
            }
         }

         this.pendingAttributeName = null;
         this.hasEmptyAttributeValue = false;
         this.hasPendingAttributeValue = false;
         reset(this.pendingAttributeValue);
         this.pendingAttributeValueS = null;
      }

      final String normalName() {
         return this.normalName;
      }

      Tag reset() {
         this.tagName = null;
         this.normalName = null;
         this.pendingAttributeName = null;
         reset(this.pendingAttributeValue);
         this.pendingAttributeValueS = null;
         this.hasEmptyAttributeValue = false;
         this.hasPendingAttributeValue = false;
         this.selfClosing = false;
         this.attributes = null;
         return this;
      }

      final void setEmptyAttributeValue() {
         this.hasEmptyAttributeValue = true;
      }
   }

   public static enum TokenType {
      private static final TokenType[] $VALUES;
      Character,
      Comment,
      Doctype,
      EOF,
      EndTag,
      StartTag;

      static {
         TokenType var3 = new TokenType("Doctype", 0);
         Doctype = var3;
         TokenType var0 = new TokenType("StartTag", 1);
         StartTag = var0;
         TokenType var1 = new TokenType("EndTag", 2);
         EndTag = var1;
         TokenType var5 = new TokenType("Comment", 3);
         Comment = var5;
         TokenType var4 = new TokenType("Character", 4);
         Character = var4;
         TokenType var2 = new TokenType("EOF", 5);
         EOF = var2;
         $VALUES = new TokenType[]{var3, var0, var1, var5, var4, var2};
      }
   }
}
