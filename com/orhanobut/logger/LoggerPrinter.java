package com.orhanobut.logger;

import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class LoggerPrinter implements Printer {
   private static final int JSON_INDENT = 2;
   private final ThreadLocal<String> localTag = new ThreadLocal();
   private final List<LogAdapter> logAdapters = new ArrayList();

   private String createMessage(String var1, Object... var2) {
      String var3 = var1;
      if (var2 != null) {
         if (var2.length == 0) {
            var3 = var1;
         } else {
            var3 = String.format(var1, var2);
         }
      }

      return var3;
   }

   private String getTag() {
      String var1 = (String)this.localTag.get();
      if (var1 != null) {
         this.localTag.remove();
         return var1;
      } else {
         return null;
      }
   }

   private void log(int var1, Throwable var2, String var3, Object... var4) {
      synchronized(this){}

      try {
         Utils.checkNotNull(var3);
         this.log(var1, this.getTag(), this.createMessage(var3, var4), var2);
      } finally {
         ;
      }

   }

   public void addAdapter(LogAdapter var1) {
      this.logAdapters.add(Utils.checkNotNull(var1));
   }

   public void clearLogAdapters() {
      this.logAdapters.clear();
   }

   public void d(Object var1) {
      this.log(3, (Throwable)null, Utils.toString(var1), (Object[])());
   }

   public void d(String var1, Object... var2) {
      this.log(3, (Throwable)null, var1, (Object[])var2);
   }

   public void e(String var1, Object... var2) {
      this.e((Throwable)null, var1, var2);
   }

   public void e(Throwable var1, String var2, Object... var3) {
      this.log(6, (Throwable)var1, var2, (Object[])var3);
   }

   public void i(String var1, Object... var2) {
      this.log(4, (Throwable)null, var1, (Object[])var2);
   }

   public void json(String var1) {
      if (Utils.isEmpty(var1)) {
         this.d("Empty/Null json content");
      } else {
         try {
            var1 = var1.trim();
            if (var1.startsWith("{")) {
               JSONObject var4 = new JSONObject(var1);
               this.d(var4.toString(2));
               return;
            }

            if (var1.startsWith("[")) {
               JSONArray var2 = new JSONArray(var1);
               this.d(var2.toString(2));
               return;
            }

            this.e("Invalid Json");
         } catch (JSONException var3) {
            this.e("Invalid Json");
         }

      }
   }

   public void log(int var1, String var2, String var3, Throwable var4) {
      Throwable var10000;
      label354: {
         synchronized(this){}
         String var5 = var3;
         boolean var10001;
         if (var4 != null) {
            var5 = var3;
            if (var3 != null) {
               try {
                  StringBuilder var39 = new StringBuilder();
                  var39.append(var3);
                  var39.append(" : ");
                  var39.append(Utils.getStackTraceString(var4));
                  var5 = var39.toString();
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label354;
               }
            }
         }

         var3 = var5;
         if (var4 != null) {
            var3 = var5;
            if (var5 == null) {
               try {
                  var3 = Utils.getStackTraceString(var4);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label354;
               }
            }
         }

         String var37 = var3;

         label339: {
            try {
               if (!Utils.isEmpty(var3)) {
                  break label339;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label354;
            }

            var37 = "Empty/NULL log message";
         }

         Iterator var40;
         try {
            var40 = this.logAdapters.iterator();
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label354;
         }

         while(true) {
            try {
               LogAdapter var38;
               do {
                  if (!var40.hasNext()) {
                     return;
                  }

                  var38 = (LogAdapter)var40.next();
               } while(!var38.isLoggable(var1, var2));

               var38.log(var1, var2, var37);
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var36 = var10000;
      throw var36;
   }

   public Printer t(String var1) {
      if (var1 != null) {
         this.localTag.set(var1);
      }

      return this;
   }

   public void v(String var1, Object... var2) {
      this.log(2, (Throwable)null, var1, (Object[])var2);
   }

   public void w(String var1, Object... var2) {
      this.log(5, (Throwable)null, var1, (Object[])var2);
   }

   public void wtf(String var1, Object... var2) {
      this.log(7, (Throwable)null, var1, (Object[])var2);
   }

   public void xml(String var1) {
      if (Utils.isEmpty(var1)) {
         this.d("Empty/Null xml content");
      } else {
         try {
            StringReader var3 = new StringReader(var1);
            StreamSource var2 = new StreamSource(var3);
            StringWriter var6 = new StringWriter();
            StreamResult var5 = new StreamResult(var6);
            Transformer var7 = TransformerFactory.newInstance().newTransformer();
            var7.setOutputProperty("indent", "yes");
            var7.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            var7.transform(var2, var5);
            this.d(var5.getWriter().toString().replaceFirst(">", ">\n"));
         } catch (TransformerException var4) {
            this.e("Invalid xml");
         }

      }
   }
}
