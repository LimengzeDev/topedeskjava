package org.jsoup.select;

import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.PseudoTextElement;
import org.jsoup.nodes.TextNode;
import org.jsoup.nodes.XmlDeclaration;

public abstract class Evaluator {
   protected Evaluator() {
   }

   public abstract boolean matches(Element var1, Element var2);

   public static final class AllElements extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         return true;
      }

      public String toString() {
         return "*";
      }
   }

   public static final class Attribute extends Evaluator {
      private String key;

      public Attribute(String var1) {
         this.key = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return var2.hasAttr(this.key);
      }

      public String toString() {
         return String.format("[%s]", this.key);
      }
   }

   public abstract static class AttributeKeyPair extends Evaluator {
      String key;
      String value;

      public AttributeKeyPair(String var1, String var2) {
         label22: {
            super();
            Validate.notEmpty(var1);
            Validate.notEmpty(var2);
            this.key = Normalizer.normalize(var1);
            if (!var2.startsWith("\"") || !var2.endsWith("\"")) {
               var1 = var2;
               if (!var2.startsWith("'")) {
                  break label22;
               }

               var1 = var2;
               if (!var2.endsWith("'")) {
                  break label22;
               }
            }

            var1 = var2.substring(1, var2.length() - 1);
         }

         this.value = Normalizer.normalize(var1);
      }
   }

   public static final class AttributeStarting extends Evaluator {
      private String keyPrefix;

      public AttributeStarting(String var1) {
         Validate.notEmpty(var1);
         this.keyPrefix = Normalizer.lowerCase(var1);
      }

      public boolean matches(Element var1, Element var2) {
         Iterator var3 = var2.attributes().asList().iterator();

         do {
            if (!var3.hasNext()) {
               return false;
            }
         } while(!Normalizer.lowerCase(((org.jsoup.nodes.Attribute)var3.next()).getKey()).startsWith(this.keyPrefix));

         return true;
      }

      public String toString() {
         return String.format("[^%s]", this.keyPrefix);
      }
   }

   public static final class AttributeWithValue extends AttributeKeyPair {
      public AttributeWithValue(String var1, String var2) {
         super(var1, var2);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.hasAttr(this.key) && this.value.equalsIgnoreCase(var2.attr(this.key).trim())) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format("[%s=%s]", this.key, this.value);
      }
   }

   public static final class AttributeWithValueContaining extends AttributeKeyPair {
      public AttributeWithValueContaining(String var1, String var2) {
         super(var1, var2);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.hasAttr(this.key) && Normalizer.lowerCase(var2.attr(this.key)).contains(this.value)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format("[%s*=%s]", this.key, this.value);
      }
   }

   public static final class AttributeWithValueEnding extends AttributeKeyPair {
      public AttributeWithValueEnding(String var1, String var2) {
         super(var1, var2);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.hasAttr(this.key) && Normalizer.lowerCase(var2.attr(this.key)).endsWith(this.value)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format("[%s$=%s]", this.key, this.value);
      }
   }

   public static final class AttributeWithValueMatching extends Evaluator {
      String key;
      Pattern pattern;

      public AttributeWithValueMatching(String var1, Pattern var2) {
         this.key = Normalizer.normalize(var1);
         this.pattern = var2;
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.hasAttr(this.key) && this.pattern.matcher(var2.attr(this.key)).find()) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format("[%s~=%s]", this.key, this.pattern.toString());
      }
   }

   public static final class AttributeWithValueNot extends AttributeKeyPair {
      public AttributeWithValueNot(String var1, String var2) {
         super(var1, var2);
      }

      public boolean matches(Element var1, Element var2) {
         return this.value.equalsIgnoreCase(var2.attr(this.key)) ^ true;
      }

      public String toString() {
         return String.format("[%s!=%s]", this.key, this.value);
      }
   }

   public static final class AttributeWithValueStarting extends AttributeKeyPair {
      public AttributeWithValueStarting(String var1, String var2) {
         super(var1, var2);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.hasAttr(this.key) && Normalizer.lowerCase(var2.attr(this.key)).startsWith(this.value)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format("[%s^=%s]", this.key, this.value);
      }
   }

   public static final class Class extends Evaluator {
      private String className;

      public Class(String var1) {
         this.className = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return var2.hasClass(this.className);
      }

      public String toString() {
         return String.format(".%s", this.className);
      }
   }

   public static final class ContainsData extends Evaluator {
      private String searchText;

      public ContainsData(String var1) {
         this.searchText = Normalizer.lowerCase(var1);
      }

      public boolean matches(Element var1, Element var2) {
         return Normalizer.lowerCase(var2.data()).contains(this.searchText);
      }

      public String toString() {
         return String.format(":containsData(%s)", this.searchText);
      }
   }

   public static final class ContainsOwnText extends Evaluator {
      private String searchText;

      public ContainsOwnText(String var1) {
         this.searchText = Normalizer.lowerCase(var1);
      }

      public boolean matches(Element var1, Element var2) {
         return Normalizer.lowerCase(var2.ownText()).contains(this.searchText);
      }

      public String toString() {
         return String.format(":containsOwn(%s)", this.searchText);
      }
   }

   public static final class ContainsText extends Evaluator {
      private String searchText;

      public ContainsText(String var1) {
         this.searchText = Normalizer.lowerCase(var1);
      }

      public boolean matches(Element var1, Element var2) {
         return Normalizer.lowerCase(var2.text()).contains(this.searchText);
      }

      public String toString() {
         return String.format(":contains(%s)", this.searchText);
      }
   }

   public abstract static class CssNthEvaluator extends Evaluator {
      protected final int a;
      protected final int b;

      public CssNthEvaluator(int var1) {
         this(0, var1);
      }

      public CssNthEvaluator(int var1, int var2) {
         this.a = var1;
         this.b = var2;
      }

      protected abstract int calculatePosition(Element var1, Element var2);

      protected abstract String getPseudoClass();

      public boolean matches(Element var1, Element var2) {
         Element var9 = var2.parent();
         boolean var8 = false;
         boolean var7 = false;
         boolean var6 = var8;
         if (var9 != null) {
            if (var9 instanceof Document) {
               var6 = var8;
            } else {
               int var3 = this.calculatePosition(var1, var2);
               int var5 = this.a;
               if (var5 == 0) {
                  var6 = var7;
                  if (var3 == this.b) {
                     var6 = true;
                  }

                  return var6;
               }

               int var4 = this.b;
               var6 = var8;
               if ((var3 - var4) * var5 >= 0) {
                  var6 = var8;
                  if ((var3 - var4) % var5 == 0) {
                     var6 = true;
                  }
               }
            }
         }

         return var6;
      }

      public String toString() {
         if (this.a == 0) {
            return String.format(":%s(%d)", this.getPseudoClass(), this.b);
         } else {
            return this.b == 0 ? String.format(":%s(%dn)", this.getPseudoClass(), this.a) : String.format(":%s(%dn%+d)", this.getPseudoClass(), this.a, this.b);
         }
      }
   }

   public static final class Id extends Evaluator {
      private String id;

      public Id(String var1) {
         this.id = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return this.id.equals(var2.id());
      }

      public String toString() {
         return String.format("#%s", this.id);
      }
   }

   public static final class IndexEquals extends IndexEvaluator {
      public IndexEquals(int var1) {
         super(var1);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.elementSiblingIndex() == this.index) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format(":eq(%d)", this.index);
      }
   }

   public abstract static class IndexEvaluator extends Evaluator {
      int index;

      public IndexEvaluator(int var1) {
         this.index = var1;
      }
   }

   public static final class IndexGreaterThan extends IndexEvaluator {
      public IndexGreaterThan(int var1) {
         super(var1);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var2.elementSiblingIndex() > this.index) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format(":gt(%d)", this.index);
      }
   }

   public static final class IndexLessThan extends IndexEvaluator {
      public IndexLessThan(int var1) {
         super(var1);
      }

      public boolean matches(Element var1, Element var2) {
         boolean var3;
         if (var1 != var2 && var2.elementSiblingIndex() < this.index) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return String.format(":lt(%d)", this.index);
      }
   }

   public static final class IsEmpty extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         Iterator var3 = var2.childNodes().iterator();

         Node var4;
         do {
            if (!var3.hasNext()) {
               return true;
            }

            var4 = (Node)var3.next();
         } while(var4 instanceof Comment || var4 instanceof XmlDeclaration || var4 instanceof DocumentType);

         return false;
      }

      public String toString() {
         return ":empty";
      }
   }

   public static final class IsFirstChild extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         var1 = var2.parent();
         boolean var3;
         if (var1 != null && !(var1 instanceof Document) && var2.elementSiblingIndex() == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return ":first-child";
      }
   }

   public static final class IsFirstOfType extends IsNthOfType {
      public IsFirstOfType() {
         super(0, 1);
      }

      public String toString() {
         return ":first-of-type";
      }
   }

   public static final class IsLastChild extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         var1 = var2.parent();
         boolean var3 = true;
         if (var1 == null || var1 instanceof Document || var2.elementSiblingIndex() != var1.children().size() - 1) {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return ":last-child";
      }
   }

   public static final class IsLastOfType extends IsNthLastOfType {
      public IsLastOfType() {
         super(0, 1);
      }

      public String toString() {
         return ":last-of-type";
      }
   }

   public static final class IsNthChild extends CssNthEvaluator {
      public IsNthChild(int var1, int var2) {
         super(var1, var2);
      }

      protected int calculatePosition(Element var1, Element var2) {
         return var2.elementSiblingIndex() + 1;
      }

      protected String getPseudoClass() {
         return "nth-child";
      }
   }

   public static final class IsNthLastChild extends CssNthEvaluator {
      public IsNthLastChild(int var1, int var2) {
         super(var1, var2);
      }

      protected int calculatePosition(Element var1, Element var2) {
         return var2.parent().children().size() - var2.elementSiblingIndex();
      }

      protected String getPseudoClass() {
         return "nth-last-child";
      }
   }

   public static class IsNthLastOfType extends CssNthEvaluator {
      public IsNthLastOfType(int var1, int var2) {
         super(var1, var2);
      }

      protected int calculatePosition(Element var1, Element var2) {
         Elements var6 = var2.parent().children();
         int var5 = var2.elementSiblingIndex();

         int var3;
         int var4;
         for(var4 = 0; var5 < var6.size(); var4 = var3) {
            var3 = var4;
            if (((Element)var6.get(var5)).tag().equals(var2.tag())) {
               var3 = var4 + 1;
            }

            ++var5;
         }

         return var4;
      }

      protected String getPseudoClass() {
         return "nth-last-of-type";
      }
   }

   public static class IsNthOfType extends CssNthEvaluator {
      public IsNthOfType(int var1, int var2) {
         super(var1, var2);
      }

      protected int calculatePosition(Element var1, Element var2) {
         Iterator var6 = var2.parent().children().iterator();
         int var3 = 0;

         int var4;
         Element var5;
         do {
            var4 = var3;
            if (!var6.hasNext()) {
               break;
            }

            var5 = (Element)var6.next();
            var4 = var3;
            if (var5.tag().equals(var2.tag())) {
               var4 = var3 + 1;
            }

            var3 = var4;
         } while(var5 != var2);

         return var4;
      }

      protected String getPseudoClass() {
         return "nth-of-type";
      }
   }

   public static final class IsOnlyChild extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         var1 = var2.parent();
         boolean var3;
         if (var1 != null && !(var1 instanceof Document) && var2.siblingElements().size() == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         return ":only-child";
      }
   }

   public static final class IsOnlyOfType extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         var1 = var2.parent();
         boolean var5 = false;
         boolean var4 = var5;
         if (var1 != null) {
            if (var1 instanceof Document) {
               var4 = var5;
            } else {
               Iterator var6 = var1.children().iterator();
               int var3 = 0;

               while(var6.hasNext()) {
                  if (((Element)var6.next()).tag().equals(var2.tag())) {
                     ++var3;
                  }
               }

               var4 = var5;
               if (var3 == 1) {
                  var4 = true;
               }
            }
         }

         return var4;
      }

      public String toString() {
         return ":only-of-type";
      }
   }

   public static final class IsRoot extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         boolean var4 = var1 instanceof Document;
         boolean var3 = false;
         Element var5 = var1;
         if (var4) {
            var5 = var1.child(0);
         }

         if (var2 == var5) {
            var3 = true;
         }

         return var3;
      }

      public String toString() {
         return ":root";
      }
   }

   public static final class MatchText extends Evaluator {
      public boolean matches(Element var1, Element var2) {
         if (var2 instanceof PseudoTextElement) {
            return true;
         } else {
            Iterator var4 = var2.textNodes().iterator();

            while(var4.hasNext()) {
               TextNode var5 = (TextNode)var4.next();
               PseudoTextElement var3 = new PseudoTextElement(org.jsoup.parser.Tag.valueOf(var2.tagName()), var2.baseUri(), var2.attributes());
               var5.replaceWith(var3);
               var3.appendChild(var5);
            }

            return false;
         }
      }

      public String toString() {
         return ":matchText";
      }
   }

   public static final class Matches extends Evaluator {
      private Pattern pattern;

      public Matches(Pattern var1) {
         this.pattern = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return this.pattern.matcher(var2.text()).find();
      }

      public String toString() {
         return String.format(":matches(%s)", this.pattern);
      }
   }

   public static final class MatchesOwn extends Evaluator {
      private Pattern pattern;

      public MatchesOwn(Pattern var1) {
         this.pattern = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return this.pattern.matcher(var2.ownText()).find();
      }

      public String toString() {
         return String.format(":matchesOwn(%s)", this.pattern);
      }
   }

   public static final class Tag extends Evaluator {
      private String tagName;

      public Tag(String var1) {
         this.tagName = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return var2.tagName().equalsIgnoreCase(this.tagName);
      }

      public String toString() {
         return String.format("%s", this.tagName);
      }
   }

   public static final class TagEndsWith extends Evaluator {
      private String tagName;

      public TagEndsWith(String var1) {
         this.tagName = var1;
      }

      public boolean matches(Element var1, Element var2) {
         return var2.tagName().endsWith(this.tagName);
      }

      public String toString() {
         return String.format("%s", this.tagName);
      }
   }
}
