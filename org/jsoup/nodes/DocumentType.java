package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;

public class DocumentType extends LeafNode {
   private static final String NAME = "name";
   private static final String PUBLIC_ID = "publicId";
   public static final String PUBLIC_KEY = "PUBLIC";
   private static final String PUB_SYS_KEY = "pubSysKey";
   private static final String SYSTEM_ID = "systemId";
   public static final String SYSTEM_KEY = "SYSTEM";

   public DocumentType(String var1, String var2, String var3) {
      Validate.notNull(var1);
      Validate.notNull(var2);
      Validate.notNull(var3);
      this.attr("name", var1);
      this.attr("publicId", var2);
      if (this.has("publicId")) {
         this.attr("pubSysKey", "PUBLIC");
      }

      this.attr("systemId", var3);
   }

   public DocumentType(String var1, String var2, String var3, String var4) {
      this.attr("name", var1);
      this.attr("publicId", var2);
      if (this.has("publicId")) {
         this.attr("pubSysKey", "PUBLIC");
      }

      this.attr("systemId", var3);
   }

   public DocumentType(String var1, String var2, String var3, String var4, String var5) {
      this.attr("name", var1);
      if (var2 != null) {
         this.attr("pubSysKey", var2);
      }

      this.attr("publicId", var3);
      this.attr("systemId", var4);
   }

   private boolean has(String var1) {
      return StringUtil.isBlank(this.attr(var1)) ^ true;
   }

   public String nodeName() {
      return "#doctype";
   }

   void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      if (var3.syntax() == Document.OutputSettings.Syntax.html && !this.has("publicId") && !this.has("systemId")) {
         var1.append("<!doctype");
      } else {
         var1.append("<!DOCTYPE");
      }

      if (this.has("name")) {
         var1.append(" ").append(this.attr("name"));
      }

      if (this.has("pubSysKey")) {
         var1.append(" ").append(this.attr("pubSysKey"));
      }

      if (this.has("publicId")) {
         var1.append(" \"").append(this.attr("publicId")).append('"');
      }

      if (this.has("systemId")) {
         var1.append(" \"").append(this.attr("systemId")).append('"');
      }

      var1.append('>');
   }

   void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) {
   }

   public void setPubSysKey(String var1) {
      if (var1 != null) {
         this.attr("pubSysKey", var1);
      }

   }
}
