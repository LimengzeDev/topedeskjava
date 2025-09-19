package com.squareup.javapoet;

import java.io.IOException;
import java.io.StringWriter;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.SimpleAnnotationValueVisitor7;

public final class AnnotationSpec {
   public final Map<String, List<CodeBlock>> members;
   public final TypeName type;

   private AnnotationSpec(Builder var1) {
      this.type = var1.type;
      this.members = Util.immutableMultimap(var1.members);
   }

   // $FF: synthetic method
   AnnotationSpec(Builder var1, Object var2) {
      this(var1);
   }

   public static Builder builder(ClassName var0) {
      Util.checkNotNull(var0, "type == null");
      return new Builder(var0);
   }

   public static Builder builder(Class<?> var0) {
      return builder(ClassName.get(var0));
   }

   private void emitAnnotationValues(CodeWriter var1, String var2, String var3, List<CodeBlock> var4) throws IOException {
      int var6 = var4.size();
      boolean var5 = true;
      if (var6 == 1) {
         var1.indent(2);
         var1.emit((CodeBlock)var4.get(0));
         var1.unindent(2);
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("{");
         var7.append(var2);
         var1.emit(var7.toString());
         var1.indent(2);

         for(Iterator var10 = var4.iterator(); var10.hasNext(); var5 = false) {
            CodeBlock var9 = (CodeBlock)var10.next();
            if (!var5) {
               var1.emit(var3);
            }

            var1.emit(var9);
         }

         var1.unindent(2);
         StringBuilder var8 = new StringBuilder();
         var8.append(var2);
         var8.append("}");
         var1.emit(var8.toString());
      }
   }

   public static AnnotationSpec get(Annotation var0) {
      return get(var0, false);
   }

   public static AnnotationSpec get(Annotation var0, boolean var1) {
      Builder var5 = builder(var0.annotationType());

      Exception var10000;
      label82: {
         int var4;
         Method[] var6;
         boolean var10001;
         try {
            var6 = var0.annotationType().getDeclaredMethods();
            Comparator var7 = new Comparator<Method>() {
               public int compare(Method var1, Method var2) {
                  return var1.getName().compareTo(var2.getName());
               }
            };
            Arrays.sort(var6, var7);
            var4 = var6.length;
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label82;
         }

         int var2 = 0;

         label73:
         while(true) {
            if (var2 >= var4) {
               return var5.build();
            }

            Method var8 = var6[var2];

            Object var18;
            try {
               var18 = var8.invoke(var0);
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break;
            }

            label84: {
               if (!var1) {
                  try {
                     if (Objects.deepEquals(var18, var8.getDefaultValue())) {
                        break label84;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break;
                  }
               }

               label85: {
                  try {
                     if (!var18.getClass().isArray()) {
                        break label85;
                     }
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break;
                  }

                  int var3 = 0;

                  while(true) {
                     try {
                        if (var3 >= Array.getLength(var18)) {
                           break label84;
                        }

                        var5.addMemberForValue(var8.getName(), Array.get(var18, var3));
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label73;
                     }

                     ++var3;
                  }
               }

               try {
                  if (var18 instanceof Annotation) {
                     var5.addMember(var8.getName(), "$L", get((Annotation)var18));
                     break label84;
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }

               try {
                  var5.addMemberForValue(var8.getName(), var18);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break;
               }
            }

            ++var2;
         }
      }

      Exception var17 = var10000;
      StringBuilder var16 = new StringBuilder();
      var16.append("Reflecting ");
      var16.append(var0);
      var16.append(" failed!");
      throw new RuntimeException(var16.toString(), var17);
   }

   public static AnnotationSpec get(AnnotationMirror var0) {
      Builder var3 = builder(ClassName.get((TypeElement)var0.getAnnotationType().asElement()));
      Visitor var4 = new Visitor(var3);
      Iterator var2 = var0.getElementValues().keySet().iterator();

      while(var2.hasNext()) {
         ExecutableElement var5 = (ExecutableElement)var2.next();
         String var1 = var5.getSimpleName().toString();
         ((AnnotationValue)var0.getElementValues().get(var5)).accept(var4, var1);
      }

      return var3.build();
   }

   void emit(CodeWriter var1, boolean var2) throws IOException {
      String var3;
      if (var2) {
         var3 = "";
      } else {
         var3 = "\n";
      }

      String var4;
      if (var2) {
         var4 = ", ";
      } else {
         var4 = ",\n";
      }

      if (this.members.isEmpty()) {
         var1.emit("@$T", this.type);
      } else if (this.members.size() == 1 && this.members.containsKey("value")) {
         var1.emit("@$T(", this.type);
         this.emitAnnotationValues(var1, var3, var4, (List)this.members.get("value"));
         var1.emit(")");
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("@$T(");
         var5.append(var3);
         var1.emit(var5.toString(), this.type);
         var1.indent(2);
         Iterator var8 = this.members.entrySet().iterator();

         while(var8.hasNext()) {
            Map.Entry var6 = (Map.Entry)var8.next();
            var1.emit("$L = ", var6.getKey());
            this.emitAnnotationValues(var1, var3, var4, (List)var6.getValue());
            if (var8.hasNext()) {
               var1.emit(var4);
            }
         }

         var1.unindent(2);
         StringBuilder var7 = new StringBuilder();
         var7.append(var3);
         var7.append(")");
         var1.emit(var7.toString());
      }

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

   public Builder toBuilder() {
      Builder var2 = new Builder(this.type);
      Iterator var1 = this.members.entrySet().iterator();

      while(var1.hasNext()) {
         Map.Entry var3 = (Map.Entry)var1.next();
         var2.members.put(var3.getKey(), new ArrayList((Collection)var3.getValue()));
      }

      return var2;
   }

   public String toString() {
      StringWriter var2 = new StringWriter();

      try {
         CodeWriter var1 = new CodeWriter(var2);
         var1.emit("$L", this);
         String var4 = var2.toString();
         return var4;
      } catch (IOException var3) {
         throw new AssertionError();
      }
   }

   public static final class Builder {
      private final Map<String, List<CodeBlock>> members;
      private final TypeName type;

      private Builder(TypeName var1) {
         this.members = new LinkedHashMap();
         this.type = var1;
      }

      // $FF: synthetic method
      Builder(TypeName var1, Object var2) {
         this(var1);
      }

      public Builder addMember(String var1, CodeBlock var2) {
         List var4 = (List)this.members.get(var1);
         Object var3 = var4;
         if (var4 == null) {
            var3 = new ArrayList();
            this.members.put(var1, var3);
         }

         ((List)var3).add(var2);
         return this;
      }

      public Builder addMember(String var1, String var2, Object... var3) {
         return this.addMember(var1, CodeBlock.of(var2, var3));
      }

      Builder addMemberForValue(String var1, Object var2) {
         Util.checkNotNull(var1, "memberName == null");
         Util.checkNotNull(var2, "value == null, constant non-null value expected for %s", var1);
         if (var2 instanceof Class) {
            return this.addMember(var1, "$T.class", var2);
         } else if (var2 instanceof Enum) {
            return this.addMember(var1, "$T.$L", var2.getClass(), ((Enum)var2).name());
         } else if (var2 instanceof String) {
            return this.addMember(var1, "$S", var2);
         } else if (var2 instanceof Float) {
            return this.addMember(var1, "$Lf", var2);
         } else {
            return var2 instanceof Character ? this.addMember(var1, "'$L'", Util.characterLiteralWithoutSingleQuotes((Character)var2)) : this.addMember(var1, "$L", var2);
         }
      }

      public AnnotationSpec build() {
         return new AnnotationSpec(this);
      }
   }

   private static class Visitor extends SimpleAnnotationValueVisitor7<Builder, String> {
      final Builder builder;

      Visitor(Builder var1) {
         super(var1);
         this.builder = var1;
      }

      protected Builder defaultAction(Object var1, String var2) {
         return this.builder.addMemberForValue(var2, var1);
      }

      public Builder visitAnnotation(AnnotationMirror var1, String var2) {
         return this.builder.addMember(var2, "$L", AnnotationSpec.get(var1));
      }

      public Builder visitArray(List<? extends AnnotationValue> var1, String var2) {
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            ((AnnotationValue)var3.next()).accept(this, var2);
         }

         return this.builder;
      }

      public Builder visitEnumConstant(VariableElement var1, String var2) {
         return this.builder.addMember(var2, "$T.$L", var1.asType(), var1.getSimpleName());
      }

      public Builder visitType(TypeMirror var1, String var2) {
         return this.builder.addMember(var2, "$T.class", var1);
      }
   }
}
