package net.bytebuddy.dynamic.scaffold;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface FieldRegistry {
   Compiled compile(TypeDescription var1);

   FieldRegistry prepend(LatentMatcher<? super FieldDescription> var1, FieldAttributeAppender.Factory var2, @MaybeNull Object var3, Transformer<FieldDescription> var4);

   public interface Compiled extends TypeWriter.FieldPool {
      public static enum NoOp implements Compiled {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public TypeWriter.FieldPool.Record target(FieldDescription var1) {
            return new TypeWriter.FieldPool.Record.ForImplicitField(var1);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements FieldRegistry {
      private final List<Entry> entries;

      public Default() {
         this(Collections.emptyList());
      }

      private Default(List<Entry> var1) {
         this.entries = var1;
      }

      public Compiled compile(TypeDescription var1) {
         ArrayList var6 = new ArrayList(this.entries.size());
         HashMap var5 = new HashMap();

         FieldAttributeAppender var2;
         Entry var4;
         for(Iterator var7 = this.entries.iterator(); var7.hasNext(); var6.add(new Compiled.Entry(var4.resolve(var1), var2, var4.getDefaultValue(), var4.getTransformer()))) {
            var4 = (Entry)var7.next();
            FieldAttributeAppender var3 = (FieldAttributeAppender)var5.get(var4.getFieldAttributeAppenderFactory());
            var2 = var3;
            if (var3 == null) {
               var2 = var4.getFieldAttributeAppenderFactory().make(var1);
               var5.put(var4.getFieldAttributeAppenderFactory(), var2);
            }
         }

         return new Compiled(var1, var6);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.entries.equals(((Default)var1).entries);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.entries.hashCode();
      }

      public FieldRegistry prepend(LatentMatcher<? super FieldDescription> var1, FieldAttributeAppender.Factory var2, @MaybeNull Object var3, Transformer<FieldDescription> var4) {
         ArrayList var5 = new ArrayList(this.entries.size() + 1);
         var5.add(new Entry(var1, var2, var3, var4));
         var5.addAll(this.entries);
         return new Default(var5);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Compiled implements Compiled {
         private final List<Entry> entries;
         private final TypeDescription instrumentedType;

         protected Compiled(TypeDescription var1, List<Entry> var2) {
            this.instrumentedType = var1;
            this.entries = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.instrumentedType;
               Compiled var3 = (Compiled)var1;
               if (!var2.equals(var3.instrumentedType)) {
                  return false;
               } else {
                  return this.entries.equals(var3.entries);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.entries.hashCode();
         }

         public TypeWriter.FieldPool.Record target(FieldDescription var1) {
            Iterator var2 = this.entries.iterator();

            Entry var3;
            do {
               if (!var2.hasNext()) {
                  return new TypeWriter.FieldPool.Record.ForImplicitField(var1);
               }

               var3 = (Entry)var2.next();
            } while(!var3.matches(var1));

            return var3.bind(this.instrumentedType, var1);
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Entry implements ElementMatcher<FieldDescription> {
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Object defaultValue;
            private final FieldAttributeAppender fieldAttributeAppender;
            private final ElementMatcher<? super FieldDescription> matcher;
            private final Transformer<FieldDescription> transformer;

            protected Entry(ElementMatcher<? super FieldDescription> var1, FieldAttributeAppender var2, @MaybeNull Object var3, Transformer<FieldDescription> var4) {
               this.matcher = var1;
               this.fieldAttributeAppender = var2;
               this.defaultValue = var3;
               this.transformer = var4;
            }

            protected TypeWriter.FieldPool.Record bind(TypeDescription var1, FieldDescription var2) {
               return new TypeWriter.FieldPool.Record.ForExplicitField(this.fieldAttributeAppender, this.defaultValue, (FieldDescription)this.transformer.transform(var1, var2));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  ElementMatcher var2 = this.matcher;
                  Entry var4 = (Entry)var1;
                  if (!var2.equals(var4.matcher)) {
                     return false;
                  } else if (!this.fieldAttributeAppender.equals(var4.fieldAttributeAppender)) {
                     return false;
                  } else {
                     Object var5 = this.defaultValue;
                     Object var3 = var4.defaultValue;
                     if (var3 != null) {
                        if (var5 == null) {
                           return false;
                        }

                        if (!var5.equals(var3)) {
                           return false;
                        }
                     } else if (var5 != null) {
                        return false;
                     }

                     if (!this.transformer.equals(var4.transformer)) {
                        return false;
                     } else {
                        return true;
                     }
                  }
               }
            }

            public int hashCode() {
               int var2 = ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fieldAttributeAppender.hashCode()) * 31;
               Object var3 = this.defaultValue;
               int var1 = var2;
               if (var3 != null) {
                  var1 = var2 + var3.hashCode();
               }

               return var1 * 31 + this.transformer.hashCode();
            }

            public boolean matches(@MaybeNull FieldDescription var1) {
               return this.matcher.matches(var1);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Entry implements LatentMatcher<FieldDescription> {
         @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
         @MaybeNull
         private final Object defaultValue;
         private final FieldAttributeAppender.Factory fieldAttributeAppenderFactory;
         private final LatentMatcher<? super FieldDescription> matcher;
         private final Transformer<FieldDescription> transformer;

         protected Entry(LatentMatcher<? super FieldDescription> var1, FieldAttributeAppender.Factory var2, @MaybeNull Object var3, Transformer<FieldDescription> var4) {
            this.matcher = var1;
            this.fieldAttributeAppenderFactory = var2;
            this.defaultValue = var3;
            this.transformer = var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               LatentMatcher var2 = this.matcher;
               Entry var4 = (Entry)var1;
               if (!var2.equals(var4.matcher)) {
                  return false;
               } else if (!this.fieldAttributeAppenderFactory.equals(var4.fieldAttributeAppenderFactory)) {
                  return false;
               } else {
                  Object var5 = this.defaultValue;
                  Object var3 = var4.defaultValue;
                  if (var3 != null) {
                     if (var5 == null) {
                        return false;
                     }

                     if (!var5.equals(var3)) {
                        return false;
                     }
                  } else if (var5 != null) {
                     return false;
                  }

                  if (!this.transformer.equals(var4.transformer)) {
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }

         @MaybeNull
         protected Object getDefaultValue() {
            return this.defaultValue;
         }

         protected FieldAttributeAppender.Factory getFieldAttributeAppenderFactory() {
            return this.fieldAttributeAppenderFactory;
         }

         protected Transformer<FieldDescription> getTransformer() {
            return this.transformer;
         }

         public int hashCode() {
            int var2 = ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.fieldAttributeAppenderFactory.hashCode()) * 31;
            Object var3 = this.defaultValue;
            int var1 = var2;
            if (var3 != null) {
               var1 = var2 + var3.hashCode();
            }

            return var1 * 31 + this.transformer.hashCode();
         }

         public ElementMatcher<? super FieldDescription> resolve(TypeDescription var1) {
            return this.matcher.resolve(var1);
         }
      }
   }
}
