package com.squareup.javapoet;

import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.lang.model.element.Element;
import javax.lang.model.type.TypeMirror;

public final class CodeBlock {
   private static final Pattern LOWERCASE = Pattern.compile("[a-z]+[\\w_]*");
   private static final Pattern NAMED_ARGUMENT = Pattern.compile("\\$(?<argumentName>[\\w_]+):(?<typeChar>[\\w]).*");
   final List<Object> args;
   final List<String> formatParts;

   private CodeBlock(Builder var1) {
      this.formatParts = Util.immutableList(var1.formatParts);
      this.args = Util.immutableList(var1.args);
   }

   // $FF: synthetic method
   CodeBlock(Builder var1, Object var2) {
      this(var1);
   }

   public static Builder builder() {
      return new Builder();
   }

   public static CodeBlock of(String var0, Object... var1) {
      return (new Builder()).add(var0, var1).build();
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() != var1.getClass() ? false : this.toString().equals(var1.toString());
      }
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public boolean isEmpty() {
      return this.formatParts.isEmpty();
   }

   public Builder toBuilder() {
      Builder var1 = new Builder();
      var1.formatParts.addAll(this.formatParts);
      var1.args.addAll(this.args);
      return var1;
   }

   public String toString() {
      StringWriter var1 = new StringWriter();

      try {
         CodeWriter var2 = new CodeWriter(var1);
         var2.emit(this);
         String var4 = var1.toString();
         return var4;
      } catch (IOException var3) {
         throw new AssertionError();
      }
   }

   public static final class Builder {
      final List<Object> args;
      final List<String> formatParts;

      private Builder() {
         this.formatParts = new ArrayList();
         this.args = new ArrayList();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private void addArgument(String var1, char var2, Object var3) {
         if (var2 != 'L') {
            if (var2 != 'N') {
               if (var2 != 'S') {
                  if (var2 != 'T') {
                     throw new IllegalArgumentException(String.format("invalid format string: '%s'", var1));
                  }

                  this.args.add(this.argToType(var3));
               } else {
                  this.args.add(this.argToString(var3));
               }
            } else {
               this.args.add(this.argToName(var3));
            }
         } else {
            this.args.add(this.argToLiteral(var3));
         }

      }

      private Object argToLiteral(Object var1) {
         return var1;
      }

      private String argToName(Object var1) {
         if (var1 instanceof CharSequence) {
            return var1.toString();
         } else if (var1 instanceof ParameterSpec) {
            return ((ParameterSpec)var1).name;
         } else if (var1 instanceof FieldSpec) {
            return ((FieldSpec)var1).name;
         } else if (var1 instanceof MethodSpec) {
            return ((MethodSpec)var1).name;
         } else if (var1 instanceof TypeSpec) {
            return ((TypeSpec)var1).name;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("expected name but was ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      private String argToString(Object var1) {
         String var2;
         if (var1 != null) {
            var2 = String.valueOf(var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      private TypeName argToType(Object var1) {
         if (var1 instanceof TypeName) {
            return (TypeName)var1;
         } else if (var1 instanceof TypeMirror) {
            return TypeName.get((TypeMirror)var1);
         } else if (var1 instanceof Element) {
            return TypeName.get(((Element)var1).asType());
         } else if (var1 instanceof Type) {
            return TypeName.get((Type)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("expected type but was ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      private boolean isNoArgPlaceholder(char var1) {
         boolean var2;
         if (var1 != '$' && var1 != '>' && var1 != '<' && var1 != '[' && var1 != ']' && var1 != 'W') {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public Builder add(CodeBlock var1) {
         this.formatParts.addAll(var1.formatParts);
         this.args.addAll(var1.args);
         return this;
      }

      public Builder add(String var1, Object... var2) {
         int[] var14 = new int[var2.length];
         int var5 = 0;
         boolean var8 = false;
         int var4 = 0;
         boolean var6 = false;

         while(true) {
            while(true) {
               int var7 = var1.length();
               boolean var13 = true;
               boolean var12;
               if (var5 >= var7) {
                  if (var8) {
                     if (var4 >= var2.length) {
                        var12 = true;
                     } else {
                        var12 = false;
                     }

                     Util.checkArgument(var12, "unused arguments: expected %s, received %s", var4, var2.length);
                  }

                  if (var6) {
                     ArrayList var20 = new ArrayList();

                     for(var4 = 0; var4 < var2.length; ++var4) {
                        if (var14[var4] == 0) {
                           StringBuilder var17 = new StringBuilder();
                           var17.append("$");
                           var17.append(var4 + 1);
                           var20.add(var17.toString());
                        }
                     }

                     if (var20.size() == 1) {
                        var1 = "";
                     } else {
                        var1 = "s";
                     }

                     Util.checkArgument(var20.isEmpty(), "unused argument%s: %s", var1, Util.join(", ", var20));
                  }

                  return this;
               }

               int var9;
               if (var1.charAt(var5) != '$') {
                  var9 = var1.indexOf(36, var5 + 1);
                  var7 = var9;
                  if (var9 == -1) {
                     var7 = var1.length();
                  }

                  this.formatParts.add(var1.substring(var5, var7));
                  var5 = var7;
               } else {
                  var9 = var5 + 1;
                  var7 = var9;

                  while(true) {
                     if (var7 < var1.length()) {
                        var12 = true;
                     } else {
                        var12 = false;
                     }

                     Util.checkArgument(var12, "dangling format characters in '%s'", var1);
                     var5 = var7 + 1;
                     char var3 = var1.charAt(var7);
                     if (var3 < '0' || var3 > '9') {
                        int var11 = var5 - 1;
                        if (this.isNoArgPlaceholder(var3)) {
                           if (var9 == var11) {
                              var12 = var13;
                           } else {
                              var12 = false;
                           }

                           Util.checkArgument(var12, "$$, $>, $<, $[, $], and $W may not have an index");
                           List var19 = this.formatParts;
                           StringBuilder var21 = new StringBuilder();
                           var21.append("$");
                           var21.append(var3);
                           var19.add(var21.toString());
                        } else {
                           if (var9 < var11) {
                              int var10 = Integer.parseInt(var1.substring(var9, var11)) - 1;
                              if (var2.length > 0) {
                                 int var18 = var10 % var2.length;
                                 int var10002 = var14[var18]++;
                              }

                              var6 = true;
                              var7 = var4;
                              var4 = var10;
                           } else {
                              var7 = var4 + 1;
                              var8 = true;
                           }

                           if (var4 >= 0 && var4 < var2.length) {
                              var12 = true;
                           } else {
                              var12 = false;
                           }

                           Util.checkArgument(var12, "index %d for '%s' not in range (received %s arguments)", var4 + 1, var1.substring(var9 - 1, var11 + 1), var2.length);
                           if (var6 && var8) {
                              var12 = false;
                           } else {
                              var12 = true;
                           }

                           Util.checkArgument(var12, "cannot mix indexed and positional parameters");
                           this.addArgument(var1, var3, var2[var4]);
                           List var16 = this.formatParts;
                           StringBuilder var15 = new StringBuilder();
                           var15.append("$");
                           var15.append(var3);
                           var16.add(var15.toString());
                           var4 = var7;
                        }
                        break;
                     }

                     var7 = var5;
                  }
               }
            }
         }
      }

      public Builder addNamed(String var1, Map<String, ?> var2) {
         Iterator var8 = var2.keySet().iterator();

         String var9;
         while(var8.hasNext()) {
            var9 = (String)var8.next();
            Util.checkArgument(CodeBlock.LOWERCASE.matcher(var9).matches(), "argument '%s' must start with a lowercase character", var9);
         }

         int var4 = 0;

         while(var4 < var1.length()) {
            int var6 = var1.indexOf("$", var4);
            if (var6 == -1) {
               this.formatParts.add(var1.substring(var4, var1.length()));
               break;
            }

            int var5 = var4;
            if (var4 != var6) {
               this.formatParts.add(var1.substring(var4, var6));
               var5 = var6;
            }

            Matcher var11 = null;
            var4 = var1.indexOf(58, var5);
            if (var4 != -1) {
               var4 = Math.min(var4 + 2, var1.length());
               var11 = CodeBlock.NAMED_ARGUMENT.matcher(var1.substring(var5, var4));
            }

            if (var11 != null && var11.lookingAt()) {
               var9 = var11.group("argumentName");
               Util.checkArgument(var2.containsKey(var9), "Missing named argument for $%s", var9);
               char var3 = var11.group("typeChar").charAt(0);
               this.addArgument(var1, var3, var2.get(var9));
               List var10 = this.formatParts;
               StringBuilder var13 = new StringBuilder();
               var13.append("$");
               var13.append(var3);
               var10.add(var13.toString());
               var4 = var5 + var11.regionEnd();
            } else {
               boolean var7;
               if (var5 < var1.length() - 1) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               Util.checkArgument(var7, "dangling $ at end");
               var4 = var5 + 1;
               Util.checkArgument(this.isNoArgPlaceholder(var1.charAt(var4)), "unknown format $%s at %s in '%s'", var1.charAt(var4), var4, var1);
               List var12 = this.formatParts;
               var4 = var5 + 2;
               var12.add(var1.substring(var5, var4));
            }
         }

         return this;
      }

      public Builder addStatement(String var1, Object... var2) {
         this.add("$[");
         this.add(var1, var2);
         this.add(";\n$]");
         return this;
      }

      public Builder beginControlFlow(String var1, Object... var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(" {\n");
         this.add(var3.toString(), var2);
         this.indent();
         return this;
      }

      public CodeBlock build() {
         return new CodeBlock(this);
      }

      public Builder endControlFlow() {
         this.unindent();
         this.add("}\n");
         return this;
      }

      public Builder endControlFlow(String var1, Object... var2) {
         this.unindent();
         StringBuilder var3 = new StringBuilder();
         var3.append("} ");
         var3.append(var1);
         var3.append(";\n");
         this.add(var3.toString(), var2);
         return this;
      }

      public Builder indent() {
         this.formatParts.add("$>");
         return this;
      }

      public Builder nextControlFlow(String var1, Object... var2) {
         this.unindent();
         StringBuilder var3 = new StringBuilder();
         var3.append("} ");
         var3.append(var1);
         var3.append(" {\n");
         this.add(var3.toString(), var2);
         this.indent();
         return this;
      }

      public Builder unindent() {
         this.formatParts.add("$<");
         return this;
      }
   }
}
