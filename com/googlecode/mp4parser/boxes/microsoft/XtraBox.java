package com.googlecode.mp4parser.boxes.microsoft;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Date;
import java.util.Iterator;
import java.util.Vector;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class XtraBox extends AbstractBox {
   private static final long FILETIME_EPOCH_DIFF = 11644473600000L;
   private static final long FILETIME_ONE_MILLISECOND = 10000L;
   public static final int MP4_XTRA_BT_FILETIME = 21;
   public static final int MP4_XTRA_BT_GUID = 72;
   public static final int MP4_XTRA_BT_INT64 = 19;
   public static final int MP4_XTRA_BT_UNICODE = 8;
   public static final String TYPE = "Xtra";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   ByteBuffer data;
   private boolean successfulParse = false;
   Vector<XtraTag> tags = new Vector();

   static {
      ajc$preClinit();
   }

   public XtraBox() {
      super("Xtra");
   }

   public XtraBox(String var1) {
      super(var1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("XtraBox.java", XtraBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "", "", "", "java.lang.String"), 88);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAllTagNames", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "", "", "", "[Ljava.lang.String;"), 151);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTagValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:long", "name:value", "", "void"), 289);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFirstStringValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.lang.String"), 166);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFirstDateValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.util.Date"), 183);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFirstLongValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "java.lang.Long"), 200);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getValues", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "[Ljava.lang.Object;"), 216);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "removeTag", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String", "name", "", "void"), 236);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTagValues", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:[Ljava.lang.String;", "name:values", "", "void"), 249);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTagValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:java.lang.String", "name:value", "", "void"), 265);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTagValue", "com.googlecode.mp4parser.boxes.microsoft.XtraBox", "java.lang.String:java.util.Date", "name:date", "", "void"), 276);
   }

   private int detailSize() {
      int var1 = 0;

      int var2;
      for(var2 = 0; var1 < this.tags.size(); ++var1) {
         var2 += ((XtraTag)this.tags.elementAt(var1)).getContentSize();
      }

      return var2;
   }

   private static long filetimeToMillis(long var0) {
      return var0 / 10000L - 11644473600000L;
   }

   private XtraTag getTagByName(String var1) {
      Iterator var3 = this.tags.iterator();

      while(var3.hasNext()) {
         XtraTag var2 = (XtraTag)var3.next();
         if (var2.tagName.equals(var1)) {
            return var2;
         }
      }

      return null;
   }

   private static long millisToFiletime(long var0) {
      return (var0 + 11644473600000L) * 10000L;
   }

   private static String readAsciiString(ByteBuffer var0, int var1) {
      byte[] var2 = new byte[var1];
      var0.get(var2);

      try {
         String var4 = new String(var2, "US-ASCII");
         return var4;
      } catch (UnsupportedEncodingException var3) {
         throw new RuntimeException("Shouldn't happen", var3);
      }
   }

   private static String readUtf16String(ByteBuffer var0, int var1) {
      int var2 = var1 / 2 - 1;
      char[] var3 = new char[var2];

      for(var1 = 0; var1 < var2; ++var1) {
         var3[var1] = var0.getChar();
      }

      var0.getChar();
      return new String(var3);
   }

   private static void writeAsciiString(ByteBuffer var0, String var1) {
      try {
         var0.put(var1.getBytes("US-ASCII"));
      } catch (UnsupportedEncodingException var2) {
         throw new RuntimeException("Shouldn't happen", var2);
      }
   }

   private static void writeUtf16String(ByteBuffer var0, String var1) {
      char[] var3 = var1.toCharArray();

      for(int var2 = 0; var2 < var3.length; ++var2) {
         var0.putChar(var3[var2]);
      }

      var0.putChar('\u0000');
   }

   public void _parseDetails(ByteBuffer param1) {
      // $FF: Couldn't be decompiled
   }

   public String[] getAllTagNames() {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var2);
      String[] var3 = new String[this.tags.size()];

      for(int var1 = 0; var1 < this.tags.size(); ++var1) {
         var3[var1] = ((XtraTag)this.tags.elementAt(var1)).tagName;
      }

      return var3;
   }

   protected void getContent(ByteBuffer var1) {
      if (this.successfulParse) {
         for(int var2 = 0; var2 < this.tags.size(); ++var2) {
            ((XtraTag)this.tags.elementAt(var2)).getContent(var1);
         }
      } else {
         this.data.rewind();
         var1.put(this.data);
      }

   }

   protected long getContentSize() {
      int var1;
      if (this.successfulParse) {
         var1 = this.detailSize();
      } else {
         var1 = this.data.limit();
      }

      return (long)var1;
   }

   public Date getFirstDateValue(String var1) {
      JoinPoint var4 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var4);
      Object[] var5 = this.getValues(var1);
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var6 = var5[var2];
         if (var6 instanceof Date) {
            return (Date)var6;
         }
      }

      return null;
   }

   public Long getFirstLongValue(String var1) {
      JoinPoint var4 = Factory.makeJP(ajc$tjp_4, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var4);
      Object[] var6 = this.getValues(var1);
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var5 = var6[var2];
         if (var5 instanceof Long) {
            return (Long)var5;
         }
      }

      return null;
   }

   public String getFirstStringValue(String var1) {
      JoinPoint var4 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var4);
      Object[] var6 = this.getValues(var1);
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var5 = var6[var2];
         if (var5 instanceof String) {
            return (String)var5;
         }
      }

      return null;
   }

   public Object[] getValues(String var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var3);
      XtraTag var5 = this.getTagByName(var1);
      int var2 = 0;
      Object[] var4;
      if (var5 != null) {
         for(var4 = new Object[var5.values.size()]; var2 < var5.values.size(); ++var2) {
            var4[var2] = ((XtraValue)var5.values.elementAt(var2)).getValueAsObject();
         }
      } else {
         var4 = new Object[0];
      }

      return var4;
   }

   public void removeTag(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_6, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      XtraTag var3 = this.getTagByName(var1);
      if (var3 != null) {
         this.tags.remove(var3);
      }

   }

   public void setTagValue(String var1, long var2) {
      JoinPoint var4 = Factory.makeJP(ajc$tjp_10, this, this, var1, Conversions.longObject(var2));
      RequiresParseDetailAspect.aspectOf().before(var4);
      this.removeTag(var1);
      XtraTag var5 = new XtraTag(var1, (XtraTag)null);
      var5.values.addElement(new XtraValue(var2, (XtraValue)null));
      this.tags.addElement(var5);
   }

   public void setTagValue(String var1, String var2) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_8, this, this, var1, var2);
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.setTagValues(var1, new String[]{var2});
   }

   public void setTagValue(String var1, Date var2) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_9, this, this, var1, var2);
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.removeTag(var1);
      XtraTag var4 = new XtraTag(var1, (XtraTag)null);
      var4.values.addElement(new XtraValue(var2, (XtraValue)null));
      this.tags.addElement(var4);
   }

   public void setTagValues(String var1, String[] var2) {
      JoinPoint var4 = Factory.makeJP(ajc$tjp_7, this, this, var1, var2);
      RequiresParseDetailAspect.aspectOf().before(var4);
      this.removeTag(var1);
      XtraTag var5 = new XtraTag(var1, (XtraTag)null);

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var5.values.addElement(new XtraValue(var2[var3], (XtraValue)null));
      }

      this.tags.addElement(var5);
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      if (!this.isParsed()) {
         this.parseDetails();
      }

      StringBuffer var6 = new StringBuffer();
      var6.append("XtraBox[");
      Iterator var4 = this.tags.iterator();

      while(var4.hasNext()) {
         XtraTag var3 = (XtraTag)var4.next();
         Iterator var5 = var3.values.iterator();

         while(var5.hasNext()) {
            XtraValue var2 = (XtraValue)var5.next();
            var6.append(var3.tagName);
            var6.append("=");
            var6.append(var2.toString());
            var6.append(";");
         }
      }

      var6.append("]");
      return var6.toString();
   }

   private static class XtraTag {
      private int inputSize;
      private String tagName;
      private Vector<XtraValue> values;

      private XtraTag() {
         this.values = new Vector();
      }

      // $FF: synthetic method
      XtraTag(XtraTag var1) {
         this();
      }

      private XtraTag(String var1) {
         this();
         this.tagName = var1;
      }

      // $FF: synthetic method
      XtraTag(String var1, XtraTag var2) {
         this(var1);
      }

      // $FF: synthetic method
      static void access$4(XtraTag var0, ByteBuffer var1) {
         var0.parse(var1);
      }

      private void getContent(ByteBuffer var1) {
         var1.putInt(this.getContentSize());
         var1.putInt(this.tagName.length());
         XtraBox.writeAsciiString(var1, this.tagName);
         var1.putInt(this.values.size());

         for(int var2 = 0; var2 < this.values.size(); ++var2) {
            ((XtraValue)this.values.elementAt(var2)).getContent(var1);
         }

      }

      private int getContentSize() {
         int var2 = this.tagName.length() + 12;

         for(int var1 = 0; var1 < this.values.size(); ++var1) {
            var2 += ((XtraValue)this.values.elementAt(var1)).getContentSize();
         }

         return var2;
      }

      private void parse(ByteBuffer var1) {
         this.inputSize = var1.getInt();
         this.tagName = XtraBox.readAsciiString(var1, var1.getInt());
         int var3 = var1.getInt();

         for(int var2 = 0; var2 < var3; ++var2) {
            XtraValue var4 = new XtraValue((XtraValue)null);
            var4.parse(var1);
            this.values.addElement(var4);
         }

         if (this.inputSize != this.getContentSize()) {
            StringBuilder var5 = new StringBuilder("Improperly handled Xtra tag: Sizes don't match ( ");
            var5.append(this.inputSize);
            var5.append("/");
            var5.append(this.getContentSize());
            var5.append(") on ");
            var5.append(this.tagName);
            throw new RuntimeException(var5.toString());
         }
      }

      public String toString() {
         StringBuffer var2 = new StringBuffer();
         var2.append(this.tagName);
         var2.append(" [");
         var2.append(this.inputSize);
         var2.append("/");
         var2.append(this.values.size());
         var2.append("]:\n");

         for(int var1 = 0; var1 < this.values.size(); ++var1) {
            var2.append("  ");
            var2.append(((XtraValue)this.values.elementAt(var1)).toString());
            var2.append("\n");
         }

         return var2.toString();
      }
   }

   private static class XtraValue {
      public Date fileTimeValue;
      public long longValue;
      public byte[] nonParsedValue;
      public String stringValue;
      public int type;

      private XtraValue() {
      }

      private XtraValue(long var1) {
         this.type = 19;
         this.longValue = var1;
      }

      // $FF: synthetic method
      XtraValue(long var1, XtraValue var3) {
         this(var1);
      }

      // $FF: synthetic method
      XtraValue(XtraValue var1) {
         this();
      }

      private XtraValue(String var1) {
         this.type = 8;
         this.stringValue = var1;
      }

      // $FF: synthetic method
      XtraValue(String var1, XtraValue var2) {
         this(var1);
      }

      private XtraValue(Date var1) {
         this.type = 21;
         this.fileTimeValue = var1;
      }

      // $FF: synthetic method
      XtraValue(Date var1, XtraValue var2) {
         this(var1);
      }

      private void getContent(ByteBuffer var1) {
         label218: {
            Throwable var10000;
            label217: {
               boolean var10001;
               int var2;
               try {
                  var1.putInt(this.getContentSize());
                  var1.putShort((short)this.type);
                  var1.order(ByteOrder.LITTLE_ENDIAN);
                  var2 = this.type;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label217;
               }

               if (var2 != 8) {
                  if (var2 != 19) {
                     if (var2 != 21) {
                        label205:
                        try {
                           var1.put(this.nonParsedValue);
                        } catch (Throwable var29) {
                           var10000 = var29;
                           var10001 = false;
                           break label205;
                        }
                     } else {
                        label207:
                        try {
                           var1.putLong(XtraBox.millisToFiletime(this.fileTimeValue.getTime()));
                        } catch (Throwable var30) {
                           var10000 = var30;
                           var10001 = false;
                           break label207;
                        }
                     }
                  } else {
                     label210:
                     try {
                        var1.putLong(this.longValue);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label210;
                     }
                  }
               } else {
                  label213:
                  try {
                     XtraBox.writeUtf16String(var1, this.stringValue);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label213;
                  }
               }
               break label218;
            }

            Throwable var3 = var10000;
            var1.order(ByteOrder.BIG_ENDIAN);
            throw var3;
         }

         var1.order(ByteOrder.BIG_ENDIAN);
      }

      private int getContentSize() {
         int var1 = this.type;
         if (var1 != 8) {
            if (var1 == 19 || var1 == 21) {
               var1 = 14;
               return var1;
            }

            var1 = this.nonParsedValue.length;
         } else {
            var1 = this.stringValue.length() * 2 + 2;
         }

         var1 += 6;
         return var1;
      }

      private Object getValueAsObject() {
         int var1 = this.type;
         if (var1 != 8) {
            if (var1 != 19) {
               return var1 != 21 ? this.nonParsedValue : this.fileTimeValue;
            } else {
               return new Long(this.longValue);
            }
         } else {
            return this.stringValue;
         }
      }

      private void parse(ByteBuffer var1) {
         int var3 = var1.getInt() - 6;
         this.type = var1.getShort();
         var1.order(ByteOrder.LITTLE_ENDIAN);
         int var2 = this.type;
         if (var2 != 8) {
            if (var2 != 19) {
               if (var2 != 21) {
                  byte[] var4 = new byte[var3];
                  this.nonParsedValue = var4;
                  var1.get(var4);
               } else {
                  this.fileTimeValue = new Date(XtraBox.filetimeToMillis(var1.getLong()));
               }
            } else {
               this.longValue = var1.getLong();
            }
         } else {
            this.stringValue = XtraBox.readUtf16String(var1, var3);
         }

         var1.order(ByteOrder.BIG_ENDIAN);
      }

      public String toString() {
         int var1 = this.type;
         StringBuilder var2;
         if (var1 != 8) {
            if (var1 != 19) {
               if (var1 != 21) {
                  return "[GUID](nonParsed)";
               } else {
                  var2 = new StringBuilder("[filetime]");
                  var2.append(this.fileTimeValue.toString());
                  return var2.toString();
               }
            } else {
               var2 = new StringBuilder("[long]");
               var2.append(String.valueOf(this.longValue));
               return var2.toString();
            }
         } else {
            var2 = new StringBuilder("[string]");
            var2.append(this.stringValue);
            return var2.toString();
         }
      }
   }
}
