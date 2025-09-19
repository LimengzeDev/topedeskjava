package com.squareup.javapoet;

import java.io.IOException;
import java.io.StringWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Element;
import javax.lang.model.element.Modifier;

public final class TypeSpec {
   static final boolean $assertionsDisabled = false;
   public final List<AnnotationSpec> annotations;
   public final CodeBlock anonymousTypeArguments;
   public final Map<String, TypeSpec> enumConstants;
   public final List<FieldSpec> fieldSpecs;
   public final CodeBlock initializerBlock;
   public final CodeBlock javadoc;
   public final Kind kind;
   public final List<MethodSpec> methodSpecs;
   public final Set<Modifier> modifiers;
   public final String name;
   public final List<Element> originatingElements;
   public final CodeBlock staticBlock;
   public final TypeName superclass;
   public final List<TypeName> superinterfaces;
   public final List<TypeSpec> typeSpecs;
   public final List<TypeVariableName> typeVariables;

   private TypeSpec(Builder var1) {
      this.kind = var1.kind;
      this.name = var1.name;
      this.anonymousTypeArguments = var1.anonymousTypeArguments;
      this.javadoc = var1.javadoc.build();
      this.annotations = Util.immutableList(var1.annotations);
      this.modifiers = Util.immutableSet(var1.modifiers);
      this.typeVariables = Util.immutableList(var1.typeVariables);
      this.superclass = var1.superclass;
      this.superinterfaces = Util.immutableList(var1.superinterfaces);
      this.enumConstants = Util.immutableMap(var1.enumConstants);
      this.fieldSpecs = Util.immutableList(var1.fieldSpecs);
      this.staticBlock = var1.staticBlock.build();
      this.initializerBlock = var1.initializerBlock.build();
      this.methodSpecs = Util.immutableList(var1.methodSpecs);
      this.typeSpecs = Util.immutableList(var1.typeSpecs);
      ArrayList var2 = new ArrayList();
      var2.addAll(var1.originatingElements);
      Iterator var3 = var1.typeSpecs.iterator();

      while(var3.hasNext()) {
         var2.addAll(((TypeSpec)var3.next()).originatingElements);
      }

      this.originatingElements = Util.immutableList(var2);
   }

   // $FF: synthetic method
   TypeSpec(Builder var1, Object var2) {
      this(var1);
   }

   private TypeSpec(TypeSpec var1) {
      this.kind = var1.kind;
      this.name = var1.name;
      this.anonymousTypeArguments = null;
      this.javadoc = var1.javadoc;
      this.annotations = Collections.emptyList();
      this.modifiers = Collections.emptySet();
      this.typeVariables = Collections.emptyList();
      this.superclass = null;
      this.superinterfaces = Collections.emptyList();
      this.enumConstants = Collections.emptyMap();
      this.fieldSpecs = Collections.emptyList();
      this.staticBlock = var1.staticBlock;
      this.initializerBlock = var1.initializerBlock;
      this.methodSpecs = Collections.emptyList();
      this.typeSpecs = Collections.emptyList();
      this.originatingElements = Collections.emptyList();
   }

   public static Builder annotationBuilder(ClassName var0) {
      return annotationBuilder(((ClassName)Util.checkNotNull(var0, "className == null")).simpleName());
   }

   public static Builder annotationBuilder(String var0) {
      return new Builder(TypeSpec.Kind.ANNOTATION, (String)Util.checkNotNull(var0, "name == null"), (CodeBlock)null);
   }

   public static Builder anonymousClassBuilder(CodeBlock var0) {
      return new Builder(TypeSpec.Kind.CLASS, (String)null, var0);
   }

   public static Builder anonymousClassBuilder(String var0, Object... var1) {
      return anonymousClassBuilder(CodeBlock.builder().add(var0, var1).build());
   }

   public static Builder classBuilder(ClassName var0) {
      return classBuilder(((ClassName)Util.checkNotNull(var0, "className == null")).simpleName());
   }

   public static Builder classBuilder(String var0) {
      return new Builder(TypeSpec.Kind.CLASS, (String)Util.checkNotNull(var0, "name == null"), (CodeBlock)null);
   }

   public static Builder enumBuilder(ClassName var0) {
      return enumBuilder(((ClassName)Util.checkNotNull(var0, "className == null")).simpleName());
   }

   public static Builder enumBuilder(String var0) {
      return new Builder(TypeSpec.Kind.ENUM, (String)Util.checkNotNull(var0, "name == null"), (CodeBlock)null);
   }

   public static Builder interfaceBuilder(ClassName var0) {
      return interfaceBuilder(((ClassName)Util.checkNotNull(var0, "className == null")).simpleName());
   }

   public static Builder interfaceBuilder(String var0) {
      return new Builder(TypeSpec.Kind.INTERFACE, (String)Util.checkNotNull(var0, "name == null"), (CodeBlock)null);
   }

   void emit(CodeWriter var1, String var2, Set<Modifier> var3) throws IOException {
      int var6;
      label27971: {
         Throwable var10000;
         label27973: {
            var6 = var1.statementLine;
            var1.statementLine = -1;
            boolean var5 = true;
            boolean var4;
            boolean var7;
            boolean var10001;
            Iterator var3561;
            if (var2 != null) {
               try {
                  var1.emitJavadoc(this.javadoc);
                  var1.emitAnnotations(this.annotations, false);
                  var1.emit("$L", var2);
                  if (!this.anonymousTypeArguments.formatParts.isEmpty()) {
                     var1.emit("(");
                     var1.emit(this.anonymousTypeArguments);
                     var1.emit(")");
                  }
               } catch (Throwable var3542) {
                  var10000 = var3542;
                  var10001 = false;
                  break label27973;
               }

               label27930: {
                  try {
                     if (!this.fieldSpecs.isEmpty() || !this.methodSpecs.isEmpty()) {
                        break label27930;
                     }

                     var7 = this.typeSpecs.isEmpty();
                  } catch (Throwable var3545) {
                     var10000 = var3545;
                     var10001 = false;
                     break label27973;
                  }

                  if (var7) {
                     var1.statementLine = var6;
                     return;
                  }
               }

               try {
                  var1.emit(" {\n");
               } catch (Throwable var3541) {
                  var10000 = var3541;
                  var10001 = false;
                  break label27973;
               }
            } else {
               label27997: {
                  TypeName var3551;
                  label27977: {
                     label27998: {
                        try {
                           if (this.anonymousTypeArguments == null) {
                              break label27977;
                           }

                           if (!this.superinterfaces.isEmpty()) {
                              var3551 = (TypeName)this.superinterfaces.get(0);
                              break label27998;
                           }
                        } catch (Throwable var3549) {
                           var10000 = var3549;
                           var10001 = false;
                           break label27973;
                        }

                        try {
                           var3551 = this.superclass;
                        } catch (Throwable var3540) {
                           var10000 = var3540;
                           var10001 = false;
                           break label27973;
                        }
                     }

                     try {
                        var1.emit("new $T(", var3551);
                        var1.emit(this.anonymousTypeArguments);
                        var1.emit(") {\n");
                        break label27997;
                     } catch (Throwable var3539) {
                        var10000 = var3539;
                        var10001 = false;
                        break label27973;
                     }
                  }

                  Kind var3552;
                  Kind var3557;
                  try {
                     TypeSpec var8 = new TypeSpec(this);
                     var1.pushType(var8);
                     var1.emitJavadoc(this.javadoc);
                     var1.emitAnnotations(this.annotations, false);
                     var1.emitModifiers(this.modifiers, Util.union(var3, this.kind.asMemberModifiers));
                     var3557 = this.kind;
                     var3552 = TypeSpec.Kind.ANNOTATION;
                  } catch (Throwable var3538) {
                     var10000 = var3538;
                     var10001 = false;
                     break label27973;
                  }

                  if (var3557 == var3552) {
                     try {
                        var1.emit("$L $L", "@interface", this.name);
                     } catch (Throwable var3537) {
                        var10000 = var3537;
                        var10001 = false;
                        break label27973;
                     }
                  } else {
                     try {
                        var1.emit("$L $L", this.kind.name().toLowerCase(Locale.US), this.name);
                     } catch (Throwable var3536) {
                        var10000 = var3536;
                        var10001 = false;
                        break label27973;
                     }
                  }

                  List var3553;
                  List var3558;
                  label27979: {
                     try {
                        var1.emitTypeVariables(this.typeVariables);
                        if (this.kind == TypeSpec.Kind.INTERFACE) {
                           var3558 = this.superinterfaces;
                           var3553 = Collections.emptyList();
                           break label27979;
                        }
                     } catch (Throwable var3544) {
                        var10000 = var3544;
                        var10001 = false;
                        break label27973;
                     }

                     label27999: {
                        try {
                           if (this.superclass.equals(ClassName.OBJECT)) {
                              var3553 = Collections.emptyList();
                              break label27999;
                           }
                        } catch (Throwable var3543) {
                           var10000 = var3543;
                           var10001 = false;
                           break label27973;
                        }

                        try {
                           var3553 = Collections.singletonList(this.superclass);
                        } catch (Throwable var3535) {
                           var10000 = var3535;
                           var10001 = false;
                           break label27973;
                        }
                     }

                     List var9;
                     try {
                        var9 = this.superinterfaces;
                     } catch (Throwable var3534) {
                        var10000 = var3534;
                        var10001 = false;
                        break label27973;
                     }

                     var3558 = var3553;
                     var3553 = var9;
                  }

                  try {
                     var7 = var3558.isEmpty();
                  } catch (Throwable var3533) {
                     var10000 = var3533;
                     var10001 = false;
                     break label27973;
                  }

                  if (!var7) {
                     try {
                        var1.emit(" extends");
                        var3561 = var3558.iterator();
                     } catch (Throwable var3532) {
                        var10000 = var3532;
                        var10001 = false;
                        break label27973;
                     }

                     var4 = true;

                     while(true) {
                        TypeName var3560;
                        try {
                           if (!var3561.hasNext()) {
                              break;
                           }

                           var3560 = (TypeName)var3561.next();
                        } catch (Throwable var3548) {
                           var10000 = var3548;
                           var10001 = false;
                           break label27973;
                        }

                        if (!var4) {
                           try {
                              var1.emit(",");
                           } catch (Throwable var3531) {
                              var10000 = var3531;
                              var10001 = false;
                              break label27973;
                           }
                        }

                        try {
                           var1.emit(" $T", var3560);
                        } catch (Throwable var3530) {
                           var10000 = var3530;
                           var10001 = false;
                           break label27973;
                        }

                        var4 = false;
                     }
                  }

                  label27982: {
                     try {
                        if (var3553.isEmpty()) {
                           break label27982;
                        }

                        var1.emit(" implements");
                        var3561 = var3553.iterator();
                     } catch (Throwable var3547) {
                        var10000 = var3547;
                        var10001 = false;
                        break label27973;
                     }

                     var4 = true;

                     while(true) {
                        try {
                           if (!var3561.hasNext()) {
                              break;
                           }

                           var3551 = (TypeName)var3561.next();
                        } catch (Throwable var3546) {
                           var10000 = var3546;
                           var10001 = false;
                           break label27973;
                        }

                        if (!var4) {
                           try {
                              var1.emit(",");
                           } catch (Throwable var3529) {
                              var10000 = var3529;
                              var10001 = false;
                              break label27973;
                           }
                        }

                        try {
                           var1.emit(" $T", var3551);
                        } catch (Throwable var3528) {
                           var10000 = var3528;
                           var10001 = false;
                           break label27973;
                        }

                        var4 = false;
                     }
                  }

                  try {
                     var1.popType();
                     var1.emit(" {\n");
                  } catch (Throwable var3527) {
                     var10000 = var3527;
                     var10001 = false;
                     break label27973;
                  }
               }
            }

            try {
               var1.pushType(this);
               var1.indent();
               var3561 = this.enumConstants.entrySet().iterator();
            } catch (Throwable var3524) {
               var10000 = var3524;
               var10001 = false;
               break label27973;
            }

            label27872:
            while(true) {
               try {
                  var7 = var3561.hasNext();
               } catch (Throwable var3519) {
                  var10000 = var3519;
                  var10001 = false;
                  break;
               }

               if (!var7) {
                  Iterator var3555;
                  try {
                     var3555 = this.fieldSpecs.iterator();
                  } catch (Throwable var3517) {
                     var10000 = var3517;
                     var10001 = false;
                     break;
                  }

                  label27836:
                  while(true) {
                     FieldSpec var3562;
                     while(true) {
                        try {
                           if (!var3555.hasNext()) {
                              break label27836;
                           }

                           var3562 = (FieldSpec)var3555.next();
                           if (var3562.hasModifier(Modifier.STATIC)) {
                              break;
                           }
                        } catch (Throwable var3518) {
                           var10000 = var3518;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     if (!var5) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3516) {
                           var10000 = var3516;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     try {
                        var3562.emit(var1, this.kind.implicitFieldModifiers);
                     } catch (Throwable var3515) {
                        var10000 = var3515;
                        var10001 = false;
                        break label27872;
                     }

                     var5 = false;
                  }

                  var4 = var5;

                  label27988: {
                     try {
                        if (this.staticBlock.isEmpty()) {
                           break label27988;
                        }
                     } catch (Throwable var3514) {
                        var10000 = var3514;
                        var10001 = false;
                        break;
                     }

                     if (!var5) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3513) {
                           var10000 = var3513;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var1.emit(this.staticBlock);
                     } catch (Throwable var3512) {
                        var10000 = var3512;
                        var10001 = false;
                        break;
                     }

                     var4 = false;
                  }

                  try {
                     var3561 = this.fieldSpecs.iterator();
                  } catch (Throwable var3510) {
                     var10000 = var3510;
                     var10001 = false;
                     break;
                  }

                  label27805:
                  while(true) {
                     FieldSpec var3556;
                     while(true) {
                        try {
                           if (!var3561.hasNext()) {
                              break label27805;
                           }

                           var3556 = (FieldSpec)var3561.next();
                           if (!var3556.hasModifier(Modifier.STATIC)) {
                              break;
                           }
                        } catch (Throwable var3511) {
                           var10000 = var3511;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     if (!var4) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3509) {
                           var10000 = var3509;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     try {
                        var3556.emit(var1, this.kind.implicitFieldModifiers);
                     } catch (Throwable var3508) {
                        var10000 = var3508;
                        var10001 = false;
                        break label27872;
                     }

                     var4 = false;
                  }

                  var5 = var4;

                  label27990: {
                     try {
                        if (this.initializerBlock.isEmpty()) {
                           break label27990;
                        }
                     } catch (Throwable var3507) {
                        var10000 = var3507;
                        var10001 = false;
                        break;
                     }

                     if (!var4) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3506) {
                           var10000 = var3506;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        var1.emit(this.initializerBlock);
                     } catch (Throwable var3505) {
                        var10000 = var3505;
                        var10001 = false;
                        break;
                     }

                     var5 = false;
                  }

                  try {
                     var3555 = this.methodSpecs.iterator();
                  } catch (Throwable var3503) {
                     var10000 = var3503;
                     var10001 = false;
                     break;
                  }

                  MethodSpec var3563;
                  label27774:
                  while(true) {
                     while(true) {
                        try {
                           if (!var3555.hasNext()) {
                              break label27774;
                           }

                           var3563 = (MethodSpec)var3555.next();
                           if (var3563.isConstructor()) {
                              break;
                           }
                        } catch (Throwable var3504) {
                           var10000 = var3504;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     if (!var5) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3502) {
                           var10000 = var3502;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     try {
                        var3563.emit(var1, this.name, this.kind.implicitMethodModifiers);
                     } catch (Throwable var3501) {
                        var10000 = var3501;
                        var10001 = false;
                        break label27872;
                     }

                     var5 = false;
                  }

                  try {
                     var3555 = this.methodSpecs.iterator();
                  } catch (Throwable var3499) {
                     var10000 = var3499;
                     var10001 = false;
                     break;
                  }

                  label27755:
                  while(true) {
                     while(true) {
                        try {
                           if (!var3555.hasNext()) {
                              break label27755;
                           }

                           var3563 = (MethodSpec)var3555.next();
                           if (!var3563.isConstructor()) {
                              break;
                           }
                        } catch (Throwable var3500) {
                           var10000 = var3500;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     if (!var5) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3498) {
                           var10000 = var3498;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     try {
                        var3563.emit(var1, this.name, this.kind.implicitMethodModifiers);
                     } catch (Throwable var3497) {
                        var10000 = var3497;
                        var10001 = false;
                        break label27872;
                     }

                     var5 = false;
                  }

                  try {
                     var3561 = this.typeSpecs.iterator();
                  } catch (Throwable var3495) {
                     var10000 = var3495;
                     var10001 = false;
                     break;
                  }

                  while(true) {
                     TypeSpec var3559;
                     try {
                        if (!var3561.hasNext()) {
                           break;
                        }

                        var3559 = (TypeSpec)var3561.next();
                     } catch (Throwable var3496) {
                        var10000 = var3496;
                        var10001 = false;
                        break label27872;
                     }

                     if (!var5) {
                        try {
                           var1.emit("\n");
                        } catch (Throwable var3494) {
                           var10000 = var3494;
                           var10001 = false;
                           break label27872;
                        }
                     }

                     try {
                        var3559.emit(var1, (String)null, this.kind.implicitTypeModifiers);
                     } catch (Throwable var3493) {
                        var10000 = var3493;
                        var10001 = false;
                        break label27872;
                     }

                     var5 = false;
                  }

                  try {
                     var1.unindent();
                     var1.popType();
                     var1.emit("}");
                  } catch (Throwable var3492) {
                     var10000 = var3492;
                     var10001 = false;
                     break;
                  }

                  if (var2 != null) {
                     break label27971;
                  }

                  try {
                     if (this.anonymousTypeArguments == null) {
                        var1.emit("\n");
                     }
                     break label27971;
                  } catch (Throwable var3491) {
                     var10000 = var3491;
                     var10001 = false;
                     break;
                  }
               }

               Map.Entry var3554;
               try {
                  var3554 = (Map.Entry)var3561.next();
               } catch (Throwable var3523) {
                  var10000 = var3523;
                  var10001 = false;
                  break;
               }

               if (!var5) {
                  try {
                     var1.emit("\n");
                  } catch (Throwable var3522) {
                     var10000 = var3522;
                     var10001 = false;
                     break;
                  }
               }

               label27985: {
                  try {
                     ((TypeSpec)var3554.getValue()).emit(var1, (String)var3554.getKey(), Collections.emptySet());
                     if (var3561.hasNext()) {
                        var1.emit(",\n");
                        break label27985;
                     }
                  } catch (Throwable var3526) {
                     var10000 = var3526;
                     var10001 = false;
                     break;
                  }

                  label28000: {
                     label27860:
                     try {
                        if (this.fieldSpecs.isEmpty() && this.methodSpecs.isEmpty() && this.typeSpecs.isEmpty()) {
                           break label27860;
                        }
                        break label28000;
                     } catch (Throwable var3525) {
                        var10000 = var3525;
                        var10001 = false;
                        break;
                     }

                     try {
                        var1.emit("\n");
                        break label27985;
                     } catch (Throwable var3521) {
                        var10000 = var3521;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var1.emit(";\n");
                  } catch (Throwable var3520) {
                     var10000 = var3520;
                     var10001 = false;
                     break;
                  }
               }

               var5 = false;
            }
         }

         Throwable var3550 = var10000;
         var1.statementLine = var6;
         throw var3550;
      }

      var1.statementLine = var6;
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

   public boolean hasModifier(Modifier var1) {
      return this.modifiers.contains(var1);
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public Builder toBuilder() {
      Builder var1 = new Builder(this.kind, this.name, this.anonymousTypeArguments);
      var1.javadoc.add(this.javadoc);
      var1.annotations.addAll(this.annotations);
      var1.modifiers.addAll(this.modifiers);
      var1.typeVariables.addAll(this.typeVariables);
      var1.superclass = this.superclass;
      var1.superinterfaces.addAll(this.superinterfaces);
      var1.enumConstants.putAll(this.enumConstants);
      var1.fieldSpecs.addAll(this.fieldSpecs);
      var1.methodSpecs.addAll(this.methodSpecs);
      var1.typeSpecs.addAll(this.typeSpecs);
      var1.initializerBlock.add(this.initializerBlock);
      var1.staticBlock.add(this.staticBlock);
      return var1;
   }

   public String toString() {
      StringWriter var1 = new StringWriter();

      try {
         CodeWriter var2 = new CodeWriter(var1);
         this.emit(var2, (String)null, Collections.emptySet());
         String var4 = var1.toString();
         return var4;
      } catch (IOException var3) {
         throw new AssertionError();
      }
   }

   public static final class Builder {
      private final List<AnnotationSpec> annotations;
      private final CodeBlock anonymousTypeArguments;
      private final Map<String, TypeSpec> enumConstants;
      private final List<FieldSpec> fieldSpecs;
      private final CodeBlock.Builder initializerBlock;
      private final CodeBlock.Builder javadoc;
      private final Kind kind;
      private final List<MethodSpec> methodSpecs;
      private final List<Modifier> modifiers;
      private final String name;
      private final List<Element> originatingElements;
      private final CodeBlock.Builder staticBlock;
      private TypeName superclass;
      private final List<TypeName> superinterfaces;
      private final List<TypeSpec> typeSpecs;
      private final List<TypeVariableName> typeVariables;

      private Builder(Kind var1, String var2, CodeBlock var3) {
         this.javadoc = CodeBlock.builder();
         this.annotations = new ArrayList();
         this.modifiers = new ArrayList();
         this.typeVariables = new ArrayList();
         this.superclass = ClassName.OBJECT;
         this.superinterfaces = new ArrayList();
         this.enumConstants = new LinkedHashMap();
         this.fieldSpecs = new ArrayList();
         this.staticBlock = CodeBlock.builder();
         this.initializerBlock = CodeBlock.builder();
         this.methodSpecs = new ArrayList();
         this.typeSpecs = new ArrayList();
         this.originatingElements = new ArrayList();
         boolean var4;
         if (var2 != null && !SourceVersion.isName(var2)) {
            var4 = false;
         } else {
            var4 = true;
         }

         Util.checkArgument(var4, "not a valid name: %s", var2);
         this.kind = var1;
         this.name = var2;
         this.anonymousTypeArguments = var3;
      }

      // $FF: synthetic method
      Builder(Kind var1, String var2, CodeBlock var3, Object var4) {
         this(var1, var2, var3);
      }

      public Builder addAnnotation(AnnotationSpec var1) {
         this.annotations.add(var1);
         return this;
      }

      public Builder addAnnotation(ClassName var1) {
         return this.addAnnotation(AnnotationSpec.builder(var1).build());
      }

      public Builder addAnnotation(Class<?> var1) {
         return this.addAnnotation(ClassName.get(var1));
      }

      public Builder addAnnotations(Iterable<AnnotationSpec> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "annotationSpecs == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            AnnotationSpec var4 = (AnnotationSpec)var3.next();
            this.annotations.add(var4);
         }

         return this;
      }

      public Builder addEnumConstant(String var1) {
         return this.addEnumConstant(var1, TypeSpec.anonymousClassBuilder("").build());
      }

      public Builder addEnumConstant(String var1, TypeSpec var2) {
         boolean var3;
         if (this.kind == TypeSpec.Kind.ENUM) {
            var3 = true;
         } else {
            var3 = false;
         }

         Util.checkState(var3, "%s is not enum", this.name);
         if (var2.anonymousTypeArguments != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Util.checkArgument(var3, "enum constants must have anonymous type arguments");
         Util.checkArgument(SourceVersion.isName(var1), "not a valid enum constant: %s", var1);
         this.enumConstants.put(var1, var2);
         return this;
      }

      public Builder addField(FieldSpec var1) {
         if (this.kind == TypeSpec.Kind.INTERFACE || this.kind == TypeSpec.Kind.ANNOTATION) {
            Util.requireExactlyOneOf(var1.modifiers, Modifier.PUBLIC, Modifier.PRIVATE);
            EnumSet var2 = EnumSet.of(Modifier.STATIC, Modifier.FINAL);
            Util.checkState(var1.modifiers.containsAll(var2), "%s %s.%s requires modifiers %s", this.kind, this.name, var1.name, var2);
         }

         this.fieldSpecs.add(var1);
         return this;
      }

      public Builder addField(TypeName var1, String var2, Modifier... var3) {
         return this.addField(FieldSpec.builder(var1, var2, var3).build());
      }

      public Builder addField(Type var1, String var2, Modifier... var3) {
         return this.addField(TypeName.get(var1), var2, var3);
      }

      public Builder addFields(Iterable<FieldSpec> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "fieldSpecs == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addField((FieldSpec)var3.next());
         }

         return this;
      }

      public Builder addInitializerBlock(CodeBlock var1) {
         if (this.kind != TypeSpec.Kind.CLASS && this.kind != TypeSpec.Kind.ENUM) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.kind);
            var2.append(" can't have initializer blocks");
            throw new UnsupportedOperationException(var2.toString());
         } else {
            this.initializerBlock.add("{\n").indent().add(var1).unindent().add("}\n");
            return this;
         }
      }

      public Builder addJavadoc(CodeBlock var1) {
         this.javadoc.add(var1);
         return this;
      }

      public Builder addJavadoc(String var1, Object... var2) {
         this.javadoc.add(var1, var2);
         return this;
      }

      public Builder addMethod(MethodSpec var1) {
         if (this.kind == TypeSpec.Kind.INTERFACE) {
            Util.requireExactlyOneOf(var1.modifiers, Modifier.ABSTRACT, Modifier.STATIC, Util.DEFAULT);
            Util.requireExactlyOneOf(var1.modifiers, Modifier.PUBLIC, Modifier.PRIVATE);
         } else if (this.kind == TypeSpec.Kind.ANNOTATION) {
            Util.checkState(var1.modifiers.equals(this.kind.implicitMethodModifiers), "%s %s.%s requires modifiers %s", this.kind, this.name, var1.name, this.kind.implicitMethodModifiers);
         }

         if (this.kind != TypeSpec.Kind.ANNOTATION) {
            boolean var2;
            if (var1.defaultValue == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            Util.checkState(var2, "%s %s.%s cannot have a default value", this.kind, this.name, var1.name);
         }

         if (this.kind != TypeSpec.Kind.INTERFACE) {
            Util.checkState(Util.hasDefaultModifier(var1.modifiers) ^ true, "%s %s.%s cannot be default", this.kind, this.name, var1.name);
         }

         this.methodSpecs.add(var1);
         return this;
      }

      public Builder addMethods(Iterable<MethodSpec> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "methodSpecs == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addMethod((MethodSpec)var3.next());
         }

         return this;
      }

      public Builder addModifiers(Modifier... var1) {
         boolean var4;
         if (this.anonymousTypeArguments == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Util.checkState(var4, "forbidden on anonymous types.");
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            Modifier var5 = var1[var2];
            if (var5 != null) {
               var4 = true;
            } else {
               var4 = false;
            }

            Util.checkArgument(var4, "modifiers contain null");
            this.modifiers.add(var5);
         }

         return this;
      }

      public Builder addOriginatingElement(Element var1) {
         this.originatingElements.add(var1);
         return this;
      }

      public Builder addStaticBlock(CodeBlock var1) {
         this.staticBlock.beginControlFlow("static").add(var1).endControlFlow();
         return this;
      }

      public Builder addSuperinterface(TypeName var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "superinterface == null");
         this.superinterfaces.add(var1);
         return this;
      }

      public Builder addSuperinterface(Type var1) {
         return this.addSuperinterface(TypeName.get(var1));
      }

      public Builder addSuperinterfaces(Iterable<? extends TypeName> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "superinterfaces == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addSuperinterface((TypeName)var3.next());
         }

         return this;
      }

      public Builder addType(TypeSpec var1) {
         Util.checkArgument(var1.modifiers.containsAll(this.kind.implicitTypeModifiers), "%s %s.%s requires modifiers %s", this.kind, this.name, var1.name, this.kind.implicitTypeModifiers);
         this.typeSpecs.add(var1);
         return this;
      }

      public Builder addTypeVariable(TypeVariableName var1) {
         boolean var2;
         if (this.anonymousTypeArguments == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkState(var2, "forbidden on anonymous types.");
         this.typeVariables.add(var1);
         return this;
      }

      public Builder addTypeVariables(Iterable<TypeVariableName> var1) {
         CodeBlock var4 = this.anonymousTypeArguments;
         boolean var3 = true;
         boolean var2;
         if (var4 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkState(var2, "forbidden on anonymous types.");
         if (var1 != null) {
            var2 = var3;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "typeVariables == null");
         Iterator var6 = var1.iterator();

         while(var6.hasNext()) {
            TypeVariableName var5 = (TypeVariableName)var6.next();
            this.typeVariables.add(var5);
         }

         return this;
      }

      public Builder addTypes(Iterable<TypeSpec> var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Util.checkArgument(var2, "typeSpecs == null");
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addType((TypeSpec)var3.next());
         }

         return this;
      }

      public TypeSpec build() {
         Kind var6 = this.kind;
         Kind var5 = TypeSpec.Kind.ENUM;
         boolean var3 = true;
         boolean var2;
         if (var6 == var5 && this.enumConstants.isEmpty()) {
            var2 = false;
         } else {
            var2 = true;
         }

         Util.checkArgument(var2, "at least one enum constant is required for %s", this.name);
         boolean var1;
         if (!this.modifiers.contains(Modifier.ABSTRACT) && this.kind == TypeSpec.Kind.CLASS) {
            var1 = false;
         } else {
            var1 = true;
         }

         MethodSpec var9;
         for(Iterator var8 = this.methodSpecs.iterator(); var8.hasNext(); Util.checkArgument(var2, "non-abstract type %s cannot declare abstract method %s", this.name, var9.name)) {
            var9 = (MethodSpec)var8.next();
            if (!var1 && var9.hasModifier(Modifier.ABSTRACT)) {
               var2 = false;
            } else {
               var2 = true;
            }
         }

         byte var4 = this.superclass.equals(ClassName.OBJECT);
         int var7 = this.superinterfaces.size();
         var2 = var3;
         if (this.anonymousTypeArguments != null) {
            if ((var4 ^ 1) + var7 <= 1) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         Util.checkArgument(var2, "anonymous type has too many supertypes");
         return new TypeSpec(this);
      }

      public Builder superclass(TypeName var1) {
         boolean var2;
         if (this.kind == TypeSpec.Kind.CLASS) {
            var2 = true;
         } else {
            var2 = false;
         }

         StringBuilder var3 = new StringBuilder();
         var3.append("only classes have super classes, not ");
         var3.append(this.kind);
         Util.checkState(var2, var3.toString());
         if (this.superclass == ClassName.OBJECT) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3 = new StringBuilder();
         var3.append("superclass already set to ");
         var3.append(this.superclass);
         Util.checkState(var2, var3.toString());
         Util.checkArgument(var1.isPrimitive() ^ true, "superclass may not be a primitive");
         this.superclass = var1;
         return this;
      }

      public Builder superclass(Type var1) {
         return this.superclass(TypeName.get(var1));
      }
   }

   public static enum Kind {
      private static final Kind[] $VALUES;
      ANNOTATION,
      CLASS,
      ENUM,
      INTERFACE;

      private final Set<Modifier> asMemberModifiers;
      private final Set<Modifier> implicitFieldModifiers;
      private final Set<Modifier> implicitMethodModifiers;
      private final Set<Modifier> implicitTypeModifiers;

      static {
         Kind var0 = new Kind("CLASS", 0, Collections.emptySet(), Collections.emptySet(), Collections.emptySet(), Collections.emptySet());
         CLASS = var0;
         Kind var1 = new Kind("INTERFACE", 1, Util.immutableSet(Arrays.asList(Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)), Util.immutableSet(Arrays.asList(Modifier.PUBLIC, Modifier.ABSTRACT)), Util.immutableSet(Arrays.asList(Modifier.PUBLIC, Modifier.STATIC)), Util.immutableSet(Arrays.asList(Modifier.STATIC)));
         INTERFACE = var1;
         Kind var2 = new Kind("ENUM", 2, Collections.emptySet(), Collections.emptySet(), Collections.emptySet(), Collections.singleton(Modifier.STATIC));
         ENUM = var2;
         Kind var3 = new Kind("ANNOTATION", 3, Util.immutableSet(Arrays.asList(Modifier.PUBLIC, Modifier.STATIC, Modifier.FINAL)), Util.immutableSet(Arrays.asList(Modifier.PUBLIC, Modifier.ABSTRACT)), Util.immutableSet(Arrays.asList(Modifier.PUBLIC, Modifier.STATIC)), Util.immutableSet(Arrays.asList(Modifier.STATIC)));
         ANNOTATION = var3;
         $VALUES = new Kind[]{var0, var1, var2, var3};
      }

      private Kind(Set var3, Set var4, Set var5, Set var6) {
         this.implicitFieldModifiers = var3;
         this.implicitMethodModifiers = var4;
         this.implicitTypeModifiers = var5;
         this.asMemberModifiers = var6;
      }
   }
}
