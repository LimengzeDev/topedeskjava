package org.jsoup.nodes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;

public class Attribute implements Map.Entry<String, String>, Cloneable {
   private static final String[] booleanAttributes = new String[]{"allowfullscreen", "async", "autofocus", "checked", "compact", "declare", "default", "defer", "disabled", "formnovalidate", "hidden", "inert", "ismap", "itemscope", "multiple", "muted", "nohref", "noresize", "noshade", "novalidate", "nowrap", "open", "readonly", "required", "reversed", "seamless", "selected", "sortable", "truespeed", "typemustmatch"};
   private String key;
   Attributes parent;
   private String val;

   public Attribute(String var1, String var2) {
      this(var1, var2, (Attributes)null);
   }

   public Attribute(String var1, String var2, Attributes var3) {
      Validate.notNull(var1);
      this.key = var1.trim();
      Validate.notEmpty(var1);
      this.val = var2;
      this.parent = var3;
   }

   public static Attribute createFromEncoded(String var0, String var1) {
      return new Attribute(var0, Entities.unescape(var1, true), (Attributes)null);
   }

   protected static void html(String var0, String var1, Appendable var2, Document.OutputSettings var3) throws IOException {
      var2.append(var0);
      if (!shouldCollapseAttribute(var0, var1, var3)) {
         var2.append("=\"");
         Entities.escape(var2, Attributes.checkNotNull(var1), var3, true, false, false);
         var2.append('"');
      }

   }

   protected static boolean isBooleanAttribute(String var0) {
      boolean var1;
      if (Arrays.binarySearch(booleanAttributes, var0) >= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected static boolean isDataAttribute(String var0) {
      boolean var1;
      if (var0.startsWith("data-") && var0.length() > 5) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected static boolean shouldCollapseAttribute(String var0, String var1, Document.OutputSettings var2) {
      boolean var3;
      if (var2.syntax() != Document.OutputSettings.Syntax.html || var1 != null && (!"".equals(var1) && !var1.equalsIgnoreCase(var0) || !isBooleanAttribute(var0))) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public Attribute clone() {
      try {
         Attribute var1 = (Attribute)super.clone();
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         String var3;
         Attribute var4;
         label30: {
            var4 = (Attribute)var1;
            var3 = this.key;
            if (var3 != null) {
               if (var3.equals(var4.key)) {
                  break label30;
               }
            } else if (var4.key == null) {
               break label30;
            }

            return false;
         }

         var3 = this.val;
         String var5 = var4.val;
         if (var3 != null) {
            var2 = var3.equals(var5);
         } else if (var5 != null) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public String getKey() {
      return this.key;
   }

   public String getValue() {
      return this.val;
   }

   public int hashCode() {
      String var3 = this.key;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.val;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String html() {
      StringBuilder var1 = new StringBuilder();

      try {
         Document var2 = new Document("");
         this.html(var1, var2.outputSettings());
      } catch (IOException var3) {
         throw new SerializationException(var3);
      }

      return var1.toString();
   }

   protected void html(Appendable var1, Document.OutputSettings var2) throws IOException {
      html(this.key, this.val, var1, var2);
   }

   protected boolean isBooleanAttribute() {
      boolean var1;
      if (Arrays.binarySearch(booleanAttributes, this.key) < 0 && this.val != null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected boolean isDataAttribute() {
      return isDataAttribute(this.key);
   }

   public void setKey(String var1) {
      Validate.notNull(var1);
      String var3 = var1.trim();
      Validate.notEmpty(var3);
      Attributes var4 = this.parent;
      if (var4 != null) {
         int var2 = var4.indexOfKey(this.key);
         if (var2 != -1) {
            this.parent.keys[var2] = var3;
         }
      }

      this.key = var3;
   }

   public String setValue(String var1) {
      String var4 = this.parent.get(this.key);
      Attributes var3 = this.parent;
      if (var3 != null) {
         int var2 = var3.indexOfKey(this.key);
         if (var2 != -1) {
            this.parent.vals[var2] = var1;
         }
      }

      this.val = var1;
      return var4;
   }

   protected final boolean shouldCollapseAttribute(Document.OutputSettings var1) {
      return shouldCollapseAttribute(this.key, this.val, var1);
   }

   public String toString() {
      return this.html();
   }
}
