package com.google.common.xml;

import com.google.common.escape.Escaper;
import com.google.common.escape.Escapers;

public class XmlEscapers {
   private static final char MAX_ASCII_CONTROL_CHAR = '\u001f';
   private static final char MIN_ASCII_CONTROL_CHAR = '\u0000';
   private static final Escaper XML_ATTRIBUTE_ESCAPER;
   private static final Escaper XML_CONTENT_ESCAPER;
   private static final Escaper XML_ESCAPER;

   static {
      Escapers.Builder var1 = Escapers.builder();
      char var0 = 0;
      var1.setSafeRange('\u0000', '�');
      var1.setUnsafeReplacement("�");

      for(; var0 <= 31; ++var0) {
         if (var0 != '\t' && var0 != '\n' && var0 != '\r') {
            var1.addEscape(var0, "�");
         }
      }

      var1.addEscape('&', "&amp;");
      var1.addEscape('<', "&lt;");
      var1.addEscape('>', "&gt;");
      XML_CONTENT_ESCAPER = var1.build();
      var1.addEscape('\'', "&apos;");
      var1.addEscape('"', "&quot;");
      XML_ESCAPER = var1.build();
      var1.addEscape('\t', "&#x9;");
      var1.addEscape('\n', "&#xA;");
      var1.addEscape('\r', "&#xD;");
      XML_ATTRIBUTE_ESCAPER = var1.build();
   }

   private XmlEscapers() {
   }

   public static Escaper xmlAttributeEscaper() {
      return XML_ATTRIBUTE_ESCAPER;
   }

   public static Escaper xmlContentEscaper() {
      return XML_CONTENT_ESCAPER;
   }
}
