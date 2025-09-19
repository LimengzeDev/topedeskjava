package net.bytebuddy.implementation;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ToStringMethod implements Implementation {
   private static final MethodDescription.InDefinedShape STRING_BUILDER_CONSTRUCTOR = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(StringBuilder.class).getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(String.class)))).getOnly();
   private static final MethodDescription.InDefinedShape TO_STRING = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(StringBuilder.class).getDeclaredMethods().filter(ElementMatchers.isToString())).getOnly();
   private final String definer;
   private final String end;
   private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored;
   private final PrefixResolver prefixResolver;
   private final String separator;
   private final String start;

   protected ToStringMethod(PrefixResolver var1) {
      this(var1, "{", "}", ", ", "=", ElementMatchers.none());
   }

   private ToStringMethod(PrefixResolver var1, String var2, String var3, String var4, String var5, ElementMatcher.Junction<? super FieldDescription.InDefinedShape> var6) {
      this.prefixResolver = var1;
      this.start = var2;
      this.end = var3;
      this.separator = var4;
      this.definer = var5;
      this.ignored = var6;
   }

   public static ToStringMethod prefixedBy(String var0) {
      if (var0 != null) {
         return prefixedBy((PrefixResolver)(new PrefixResolver.ForFixedValue(var0)));
      } else {
         throw new IllegalArgumentException("Prefix cannot be null");
      }
   }

   public static ToStringMethod prefixedBy(PrefixResolver var0) {
      return new ToStringMethod(var0);
   }

   public static ToStringMethod prefixedByCanonicalClassName() {
      return prefixedBy((PrefixResolver)ToStringMethod.PrefixResolver.Default.CANONICAL_CLASS_NAME);
   }

   public static ToStringMethod prefixedByFullyQualifiedClassName() {
      return prefixedBy((PrefixResolver)ToStringMethod.PrefixResolver.Default.FULLY_QUALIFIED_CLASS_NAME);
   }

   public static ToStringMethod prefixedBySimpleClassName() {
      return prefixedBy((PrefixResolver)ToStringMethod.PrefixResolver.Default.SIMPLE_CLASS_NAME);
   }

   public Appender appender(Implementation.Target var1) {
      if (!var1.getInstrumentedType().isInterface()) {
         String var3 = this.prefixResolver.resolve(var1.getInstrumentedType());
         if (var3 != null) {
            return new Appender(var3, this.start, this.end, this.separator, this.definer, var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic().or(this.ignored))));
         } else {
            throw new IllegalStateException("Prefix for toString method cannot be null");
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot implement meaningful toString method for ");
         var2.append(var1.getInstrumentedType());
         throw new IllegalStateException(var2.toString());
      }
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         String var2 = this.start;
         ToStringMethod var3 = (ToStringMethod)var1;
         if (!var2.equals(var3.start)) {
            return false;
         } else if (!this.end.equals(var3.end)) {
            return false;
         } else if (!this.separator.equals(var3.separator)) {
            return false;
         } else if (!this.definer.equals(var3.definer)) {
            return false;
         } else if (!this.prefixResolver.equals(var3.prefixResolver)) {
            return false;
         } else {
            return this.ignored.equals(var3.ignored);
         }
      }
   }

   public int hashCode() {
      return (((((this.getClass().hashCode() * 31 + this.prefixResolver.hashCode()) * 31 + this.start.hashCode()) * 31 + this.end.hashCode()) * 31 + this.separator.hashCode()) * 31 + this.definer.hashCode()) * 31 + this.ignored.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }

   public ToStringMethod withIgnoredFields(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new ToStringMethod(this.prefixResolver, this.start, this.end, this.separator, this.definer, this.ignored.or(var1));
   }

   public Implementation withTokens(String var1, String var2, String var3, String var4) {
      if (var1 != null && var2 != null && var3 != null && var4 != null) {
         return new ToStringMethod(this.prefixResolver, var1, var2, var3, var4, this.ignored);
      } else {
         throw new IllegalArgumentException("Token values cannot be null");
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final String definer;
      private final String end;
      private final List<? extends FieldDescription.InDefinedShape> fieldDescriptions;
      private final String prefix;
      private final String separator;
      private final String start;

      protected Appender(String var1, String var2, String var3, String var4, String var5, List<? extends FieldDescription.InDefinedShape> var6) {
         this.prefix = var1;
         this.start = var2;
         this.end = var3;
         this.separator = var4;
         this.definer = var5;
         this.fieldDescriptions = var6;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         StringBuilder var9;
         if (!var3.isStatic()) {
            if (var3.getReturnType().asErasure().isAssignableFrom(String.class)) {
               ArrayList var5 = new ArrayList(Math.max(0, this.fieldDescriptions.size() * 7 - 2) + 10);
               var5.add(TypeCreation.of(TypeDescription.ForLoadedType.of(StringBuilder.class)));
               var5.add(Duplication.SINGLE);
               var5.add(new TextConstant(this.prefix));
               var5.add(MethodInvocation.invoke(ToStringMethod.STRING_BUILDER_CONSTRUCTOR));
               var5.add(new TextConstant(this.start));
               var5.add(ToStringMethod.ValueConsumer.STRING);
               boolean var4 = true;
               Iterator var6 = this.fieldDescriptions.iterator();

               while(var6.hasNext()) {
                  FieldDescription.InDefinedShape var7 = (FieldDescription.InDefinedShape)var6.next();
                  if (var4) {
                     var4 = false;
                  } else {
                     var5.add(new TextConstant(this.separator));
                     var5.add(ToStringMethod.ValueConsumer.STRING);
                  }

                  StringBuilder var8 = new StringBuilder();
                  var8.append(var7.getName());
                  var8.append(this.definer);
                  var5.add(new TextConstant(var8.toString()));
                  var5.add(ToStringMethod.ValueConsumer.STRING);
                  var5.add(MethodVariableAccess.loadThis());
                  var5.add(FieldAccess.forField(var7).read());
                  var5.add(ToStringMethod.ValueConsumer.of(var7.getType().asErasure()));
               }

               var5.add(new TextConstant(this.end));
               var5.add(ToStringMethod.ValueConsumer.STRING);
               var5.add(MethodInvocation.invoke(ToStringMethod.TO_STRING));
               var5.add(MethodReturn.REFERENCE);
               return new ByteCodeAppender.Size((new StackManipulation.Compound(var5)).apply(var1, var2).getMaximalSize(), var3.getStackSize());
            } else {
               var9 = new StringBuilder();
               var9.append("toString method does not return String-compatible type: ");
               var9.append(var3);
               throw new IllegalStateException(var9.toString());
            }
         } else {
            var9 = new StringBuilder();
            var9.append("toString method must not be static: ");
            var9.append(var3);
            throw new IllegalStateException(var9.toString());
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            String var2 = this.prefix;
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.prefix)) {
               return false;
            } else if (!this.start.equals(var3.start)) {
               return false;
            } else if (!this.end.equals(var3.end)) {
               return false;
            } else if (!this.separator.equals(var3.separator)) {
               return false;
            } else if (!this.definer.equals(var3.definer)) {
               return false;
            } else {
               return this.fieldDescriptions.equals(var3.fieldDescriptions);
            }
         }
      }

      public int hashCode() {
         return (((((this.getClass().hashCode() * 31 + this.prefix.hashCode()) * 31 + this.start.hashCode()) * 31 + this.end.hashCode()) * 31 + this.separator.hashCode()) * 31 + this.definer.hashCode()) * 31 + this.fieldDescriptions.hashCode();
      }
   }

   public interface PrefixResolver {
      @MaybeNull
      String resolve(TypeDescription var1);

      public static enum Default implements PrefixResolver {
         private static final Default[] $VALUES;
         CANONICAL_CLASS_NAME,
         FULLY_QUALIFIED_CLASS_NAME,
         SIMPLE_CLASS_NAME;

         static {
            Default var2 = new Default("FULLY_QUALIFIED_CLASS_NAME", 0) {
               public String resolve(TypeDescription var1) {
                  return var1.getName();
               }
            };
            FULLY_QUALIFIED_CLASS_NAME = var2;
            Default var1 = new Default("CANONICAL_CLASS_NAME", 1) {
               @MaybeNull
               public String resolve(TypeDescription var1) {
                  return var1.getCanonicalName();
               }
            };
            CANONICAL_CLASS_NAME = var1;
            Default var0 = new Default("SIMPLE_CLASS_NAME", 2) {
               public String resolve(TypeDescription var1) {
                  return var1.getSimpleName();
               }
            };
            SIMPLE_CLASS_NAME = var0;
            $VALUES = new Default[]{var2, var1, var0};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForFixedValue implements PrefixResolver {
         private final String prefix;

         protected ForFixedValue(String var1) {
            this.prefix = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.prefix.equals(((ForFixedValue)var1).prefix);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.prefix.hashCode();
         }

         public String resolve(TypeDescription var1) {
            return this.prefix;
         }
      }
   }

   protected static enum ValueConsumer implements StackManipulation {
      private static final ValueConsumer[] $VALUES;
      BOOLEAN,
      BOOLEAN_ARRAY,
      BYTE_ARRAY,
      CHARACTER,
      CHARACTER_ARRAY,
      CHARACTER_SEQUENCE,
      DOUBLE,
      DOUBLE_ARRAY,
      FLOAT,
      FLOAT_ARRAY,
      INTEGER,
      INTEGER_ARRAY,
      LONG,
      LONG_ARRAY,
      NESTED_ARRAY,
      OBJECT,
      REFERENCE_ARRAY,
      SHORT_ARRAY,
      STRING;

      static {
         ValueConsumer var10 = new ValueConsumer("BOOLEAN", 0) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Z)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         BOOLEAN = var10;
         ValueConsumer var9 = new ValueConsumer("CHARACTER", 1) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(C)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         CHARACTER = var9;
         ValueConsumer var0 = new ValueConsumer("INTEGER", 2) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(I)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         INTEGER = var0;
         ValueConsumer var14 = new ValueConsumer("LONG", 3) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(J)Ljava/lang/StringBuilder;", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         LONG = var14;
         ValueConsumer var6 = new ValueConsumer("FLOAT", 4) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(F)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         FLOAT = var6;
         ValueConsumer var15 = new ValueConsumer("DOUBLE", 5) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(D)Ljava/lang/StringBuilder;", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         DOUBLE = var15;
         ValueConsumer var7 = new ValueConsumer("STRING", 6) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         STRING = var7;
         ValueConsumer var5 = new ValueConsumer("CHARACTER_SEQUENCE", 7) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         CHARACTER_SEQUENCE = var5;
         ValueConsumer var11 = new ValueConsumer("OBJECT", 8) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         OBJECT = var11;
         ValueConsumer var8 = new ValueConsumer("BOOLEAN_ARRAY", 9) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([Z)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         BOOLEAN_ARRAY = var8;
         ValueConsumer var3 = new ValueConsumer("BYTE_ARRAY", 10) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([B)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         BYTE_ARRAY = var3;
         ValueConsumer var13 = new ValueConsumer("SHORT_ARRAY", 11) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([S)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         SHORT_ARRAY = var13;
         ValueConsumer var17 = new ValueConsumer("CHARACTER_ARRAY", 12) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([C)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         CHARACTER_ARRAY = var17;
         ValueConsumer var4 = new ValueConsumer("INTEGER_ARRAY", 13) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([I)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         INTEGER_ARRAY = var4;
         ValueConsumer var12 = new ValueConsumer("LONG_ARRAY", 14) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([J)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         LONG_ARRAY = var12;
         ValueConsumer var2 = new ValueConsumer("FLOAT_ARRAY", 15) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([F)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         FLOAT_ARRAY = var2;
         ValueConsumer var16 = new ValueConsumer("DOUBLE_ARRAY", 16) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([D)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         DOUBLE_ARRAY = var16;
         ValueConsumer var18 = new ValueConsumer("REFERENCE_ARRAY", 17) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "toString", "([Ljava/lang/Object;)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         REFERENCE_ARRAY = var18;
         ValueConsumer var1 = new ValueConsumer("NESTED_ARRAY", 18) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "deepToString", "([Ljava/lang/Object;)Ljava/lang/String;", false);
               var1.visitMethodInsn(182, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
               return StackManipulation.Size.ZERO;
            }
         };
         NESTED_ARRAY = var1;
         $VALUES = new ValueConsumer[]{var10, var9, var0, var14, var6, var15, var7, var5, var11, var8, var3, var13, var17, var4, var12, var2, var16, var18, var1};
      }

      private ValueConsumer() {
      }

      // $FF: synthetic method
      ValueConsumer(Object var3) {
         this();
      }

      protected static StackManipulation of(TypeDescription var0) {
         if (var0.represents(Boolean.TYPE)) {
            return BOOLEAN;
         } else if (var0.represents(Character.TYPE)) {
            return CHARACTER;
         } else if (!var0.represents(Byte.TYPE) && !var0.represents(Short.TYPE) && !var0.represents(Integer.TYPE)) {
            if (var0.represents(Long.TYPE)) {
               return LONG;
            } else if (var0.represents(Float.TYPE)) {
               return FLOAT;
            } else if (var0.represents(Double.TYPE)) {
               return DOUBLE;
            } else if (var0.represents(String.class)) {
               return STRING;
            } else if (var0.isAssignableTo(CharSequence.class)) {
               return CHARACTER_SEQUENCE;
            } else if (var0.represents(boolean[].class)) {
               return BOOLEAN_ARRAY;
            } else if (var0.represents(byte[].class)) {
               return BYTE_ARRAY;
            } else if (var0.represents(short[].class)) {
               return SHORT_ARRAY;
            } else if (var0.represents(char[].class)) {
               return CHARACTER_ARRAY;
            } else if (var0.represents(int[].class)) {
               return INTEGER_ARRAY;
            } else if (var0.represents(long[].class)) {
               return LONG_ARRAY;
            } else if (var0.represents(float[].class)) {
               return FLOAT_ARRAY;
            } else if (var0.represents(double[].class)) {
               return DOUBLE_ARRAY;
            } else if (var0.isArray()) {
               ValueConsumer var1;
               if (var0.getComponentType().isArray()) {
                  var1 = NESTED_ARRAY;
               } else {
                  var1 = REFERENCE_ARRAY;
               }

               return var1;
            } else {
               return OBJECT;
            }
         } else {
            return INTEGER;
         }
      }

      public boolean isValid() {
         return true;
      }
   }
}
