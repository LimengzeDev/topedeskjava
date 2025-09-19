package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.JsonDeserializer;
import io.sentry.JsonObjectReader;
import io.sentry.JsonObjectWriter;
import io.sentry.JsonSerializable;
import io.sentry.JsonUnknown;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class SentryStackFrame implements JsonUnknown, JsonSerializable {
   private Boolean _native;
   private String _package;
   private String absPath;
   private Integer colno;
   private String contextLine;
   private String filename;
   private List<Integer> framesOmitted;
   private String function;
   private String imageAddr;
   private Boolean inApp;
   private String instructionAddr;
   private Integer lineno;
   private String module;
   private String platform;
   private List<String> postContext;
   private List<String> preContext;
   private String rawFunction;
   private String symbolAddr;
   private Map<String, Object> unknown;
   private Map<String, String> vars;

   public String getAbsPath() {
      return this.absPath;
   }

   public Integer getColno() {
      return this.colno;
   }

   public String getContextLine() {
      return this.contextLine;
   }

   public String getFilename() {
      return this.filename;
   }

   public List<Integer> getFramesOmitted() {
      return this.framesOmitted;
   }

   public String getFunction() {
      return this.function;
   }

   public String getImageAddr() {
      return this.imageAddr;
   }

   public String getInstructionAddr() {
      return this.instructionAddr;
   }

   public Integer getLineno() {
      return this.lineno;
   }

   public String getModule() {
      return this.module;
   }

   public String getPackage() {
      return this._package;
   }

   public String getPlatform() {
      return this.platform;
   }

   public List<String> getPostContext() {
      return this.postContext;
   }

   public List<String> getPreContext() {
      return this.preContext;
   }

   public String getRawFunction() {
      return this.rawFunction;
   }

   public String getSymbolAddr() {
      return this.symbolAddr;
   }

   public Map<String, Object> getUnknown() {
      return this.unknown;
   }

   public Map<String, String> getVars() {
      return this.vars;
   }

   public Boolean isInApp() {
      return this.inApp;
   }

   public Boolean isNative() {
      return this._native;
   }

   public void serialize(JsonObjectWriter var1, ILogger var2) throws IOException {
      var1.beginObject();
      if (this.filename != null) {
         var1.name("filename").value(this.filename);
      }

      if (this.function != null) {
         var1.name("function").value(this.function);
      }

      if (this.module != null) {
         var1.name("module").value(this.module);
      }

      if (this.lineno != null) {
         var1.name("lineno").value(this.lineno);
      }

      if (this.colno != null) {
         var1.name("colno").value(this.colno);
      }

      if (this.absPath != null) {
         var1.name("abs_path").value(this.absPath);
      }

      if (this.contextLine != null) {
         var1.name("context_line").value(this.contextLine);
      }

      if (this.inApp != null) {
         var1.name("in_app").value(this.inApp);
      }

      if (this._package != null) {
         var1.name("package").value(this._package);
      }

      if (this._native != null) {
         var1.name("native").value(this._native);
      }

      if (this.platform != null) {
         var1.name("platform").value(this.platform);
      }

      if (this.imageAddr != null) {
         var1.name("image_addr").value(this.imageAddr);
      }

      if (this.symbolAddr != null) {
         var1.name("symbol_addr").value(this.symbolAddr);
      }

      if (this.instructionAddr != null) {
         var1.name("instruction_addr").value(this.instructionAddr);
      }

      if (this.rawFunction != null) {
         var1.name("raw_function").value(this.rawFunction);
      }

      Map var3 = this.unknown;
      if (var3 != null) {
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            String var6 = (String)var4.next();
            Object var5 = this.unknown.get(var6);
            var1.name(var6);
            var1.value(var2, var5);
         }
      }

      var1.endObject();
   }

   public void setAbsPath(String var1) {
      this.absPath = var1;
   }

   public void setColno(Integer var1) {
      this.colno = var1;
   }

   public void setContextLine(String var1) {
      this.contextLine = var1;
   }

   public void setFilename(String var1) {
      this.filename = var1;
   }

   public void setFramesOmitted(List<Integer> var1) {
      this.framesOmitted = var1;
   }

   public void setFunction(String var1) {
      this.function = var1;
   }

   public void setImageAddr(String var1) {
      this.imageAddr = var1;
   }

   public void setInApp(Boolean var1) {
      this.inApp = var1;
   }

   public void setInstructionAddr(String var1) {
      this.instructionAddr = var1;
   }

   public void setLineno(Integer var1) {
      this.lineno = var1;
   }

   public void setModule(String var1) {
      this.module = var1;
   }

   public void setNative(Boolean var1) {
      this._native = var1;
   }

   public void setPackage(String var1) {
      this._package = var1;
   }

   public void setPlatform(String var1) {
      this.platform = var1;
   }

   public void setPostContext(List<String> var1) {
      this.postContext = var1;
   }

   public void setPreContext(List<String> var1) {
      this.preContext = var1;
   }

   public void setRawFunction(String var1) {
      this.rawFunction = var1;
   }

   public void setSymbolAddr(String var1) {
      this.symbolAddr = var1;
   }

   public void setUnknown(Map<String, Object> var1) {
      this.unknown = var1;
   }

   public void setVars(Map<String, String> var1) {
      this.vars = var1;
   }

   public static final class Deserializer implements JsonDeserializer<SentryStackFrame> {
      public SentryStackFrame deserialize(JsonObjectReader var1, ILogger var2) throws Exception {
         SentryStackFrame var6 = new SentryStackFrame();
         var1.beginObject();
         ConcurrentHashMap var4 = null;

         while(var1.peek() == JsonToken.NAME) {
            String var7 = var1.nextName();
            var7.hashCode();
            switch (var7) {
               case "image_addr":
                  var6.imageAddr = var1.nextStringOrNull();
                  break;
               case "in_app":
                  var6.inApp = var1.nextBooleanOrNull();
                  break;
               case "raw_function":
                  var6.rawFunction = var1.nextStringOrNull();
                  break;
               case "lineno":
                  var6.lineno = var1.nextIntegerOrNull();
                  break;
               case "module":
                  var6.module = var1.nextStringOrNull();
                  break;
               case "native":
                  var6._native = var1.nextBooleanOrNull();
                  break;
               case "package":
                  var6._package = var1.nextStringOrNull();
                  break;
               case "filename":
                  var6.filename = var1.nextStringOrNull();
                  break;
               case "symbol_addr":
                  var6.symbolAddr = var1.nextStringOrNull();
                  break;
               case "colno":
                  var6.colno = var1.nextIntegerOrNull();
                  break;
               case "instruction_addr":
                  var6.instructionAddr = var1.nextStringOrNull();
                  break;
               case "context_line":
                  var6.contextLine = var1.nextStringOrNull();
                  break;
               case "function":
                  var6.function = var1.nextStringOrNull();
                  break;
               case "abs_path":
                  var6.absPath = var1.nextStringOrNull();
                  break;
               case "platform":
                  var6.platform = var1.nextStringOrNull();
                  break;
               default:
                  ConcurrentHashMap var5 = var4;
                  if (var4 == null) {
                     var5 = new ConcurrentHashMap();
                  }

                  var1.nextUnknown(var2, var5, var7);
                  var4 = var5;
            }
         }

         var6.setUnknown(var4);
         var1.endObject();
         return var6;
      }
   }

   public static final class JsonKeys {
      public static final String ABS_PATH = "abs_path";
      public static final String COLNO = "colno";
      public static final String CONTEXT_LINE = "context_line";
      public static final String FILENAME = "filename";
      public static final String FUNCTION = "function";
      public static final String IMAGE_ADDR = "image_addr";
      public static final String INSTRUCTION_ADDR = "instruction_addr";
      public static final String IN_APP = "in_app";
      public static final String LINENO = "lineno";
      public static final String MODULE = "module";
      public static final String NATIVE = "native";
      public static final String PACKAGE = "package";
      public static final String PLATFORM = "platform";
      public static final String RAW_FUNCTION = "raw_function";
      public static final String SYMBOL_ADDR = "symbol_addr";
   }
}
