package net.bytebuddy.dynamic.scaffold;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.implementation.attribute.RecordComponentAttributeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface RecordComponentRegistry {
   Compiled compile(TypeDescription var1);

   RecordComponentRegistry prepend(LatentMatcher<? super RecordComponentDescription> var1, RecordComponentAttributeAppender.Factory var2, Transformer<RecordComponentDescription> var3);

   public interface Compiled extends TypeWriter.RecordComponentPool {
      public static enum NoOp implements Compiled {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public TypeWriter.RecordComponentPool.Record target(RecordComponentDescription var1) {
            return new TypeWriter.RecordComponentPool.Record.ForImplicitRecordComponent(var1);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements RecordComponentRegistry {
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

         RecordComponentAttributeAppender var2;
         Entry var7;
         for(Iterator var4 = this.entries.iterator(); var4.hasNext(); var6.add(new Compiled.Entry(var7.resolve(var1), var2, var7.getTransformer()))) {
            var7 = (Entry)var4.next();
            RecordComponentAttributeAppender var3 = (RecordComponentAttributeAppender)var5.get(var7.getRecordComponentAttributeAppender());
            var2 = var3;
            if (var3 == null) {
               var2 = var7.getRecordComponentAttributeAppender().make(var1);
               var5.put(var7.getRecordComponentAttributeAppender(), var2);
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

      public RecordComponentRegistry prepend(LatentMatcher<? super RecordComponentDescription> var1, RecordComponentAttributeAppender.Factory var2, Transformer<RecordComponentDescription> var3) {
         ArrayList var4 = new ArrayList(this.entries.size() + 1);
         var4.add(new Entry(var1, var2, var3));
         var4.addAll(this.entries);
         return new Default(var4);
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

         public TypeWriter.RecordComponentPool.Record target(RecordComponentDescription var1) {
            Iterator var3 = this.entries.iterator();

            Entry var2;
            do {
               if (!var3.hasNext()) {
                  return new TypeWriter.RecordComponentPool.Record.ForImplicitRecordComponent(var1);
               }

               var2 = (Entry)var3.next();
            } while(!var2.matches(var1));

            return var2.bind(this.instrumentedType, var1);
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Entry implements ElementMatcher<RecordComponentDescription> {
            private final ElementMatcher<? super RecordComponentDescription> matcher;
            private final RecordComponentAttributeAppender recordComponentAttributeAppender;
            private final Transformer<RecordComponentDescription> transformer;

            protected Entry(ElementMatcher<? super RecordComponentDescription> var1, RecordComponentAttributeAppender var2, Transformer<RecordComponentDescription> var3) {
               this.matcher = var1;
               this.recordComponentAttributeAppender = var2;
               this.transformer = var3;
            }

            protected TypeWriter.RecordComponentPool.Record bind(TypeDescription var1, RecordComponentDescription var2) {
               return new TypeWriter.RecordComponentPool.Record.ForExplicitRecordComponent(this.recordComponentAttributeAppender, (RecordComponentDescription)this.transformer.transform(var1, var2));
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
                  Entry var3 = (Entry)var1;
                  if (!var2.equals(var3.matcher)) {
                     return false;
                  } else if (!this.recordComponentAttributeAppender.equals(var3.recordComponentAttributeAppender)) {
                     return false;
                  } else {
                     return this.transformer.equals(var3.transformer);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.recordComponentAttributeAppender.hashCode()) * 31 + this.transformer.hashCode();
            }

            public boolean matches(@MaybeNull RecordComponentDescription var1) {
               return this.matcher.matches(var1);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Entry implements LatentMatcher<RecordComponentDescription> {
         private final LatentMatcher<? super RecordComponentDescription> matcher;
         private final RecordComponentAttributeAppender.Factory recordComponentAttributeAppender;
         private final Transformer<RecordComponentDescription> transformer;

         protected Entry(LatentMatcher<? super RecordComponentDescription> var1, RecordComponentAttributeAppender.Factory var2, Transformer<RecordComponentDescription> var3) {
            this.matcher = var1;
            this.recordComponentAttributeAppender = var2;
            this.transformer = var3;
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
               Entry var3 = (Entry)var1;
               if (!var2.equals(var3.matcher)) {
                  return false;
               } else if (!this.recordComponentAttributeAppender.equals(var3.recordComponentAttributeAppender)) {
                  return false;
               } else {
                  return this.transformer.equals(var3.transformer);
               }
            }
         }

         protected RecordComponentAttributeAppender.Factory getRecordComponentAttributeAppender() {
            return this.recordComponentAttributeAppender;
         }

         protected Transformer<RecordComponentDescription> getTransformer() {
            return this.transformer;
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.recordComponentAttributeAppender.hashCode()) * 31 + this.transformer.hashCode();
         }

         public ElementMatcher<? super RecordComponentDescription> resolve(TypeDescription var1) {
            return this.matcher.resolve(var1);
         }
      }
   }
}
