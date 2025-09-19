package net.bytebuddy.build;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.commons.ClassRemapper;
import net.bytebuddy.jar.asm.commons.Remapper;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class RenamingPlugin extends AsmVisitorWrapper.AbstractBase implements Plugin {
   private final ElementMatcher<? super TypeDescription> matcher;
   private final Renaming renaming;

   public RenamingPlugin(String var1, String var2) {
      this(new Renaming.ForPattern(Pattern.compile(var1), var2));
   }

   public RenamingPlugin(String var1, String var2, String var3) {
      this((Renaming)(new Renaming.ForPattern(Pattern.compile(var1), var2)), (ElementMatcher)ElementMatchers.nameStartsWith(var3));
   }

   public RenamingPlugin(Renaming var1) {
      this((Renaming)var1, (ElementMatcher)ElementMatchers.any());
   }

   public RenamingPlugin(Renaming var1, ElementMatcher<? super TypeDescription> var2) {
      this.renaming = var1;
      this.matcher = var2;
   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      return var1.visit(this);
   }

   public void close() {
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         Renaming var2 = this.renaming;
         RenamingPlugin var3 = (RenamingPlugin)var1;
         if (!var2.equals(var3.renaming)) {
            return false;
         } else {
            return this.matcher.equals(var3.matcher);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.renaming.hashCode()) * 31 + this.matcher.hashCode();
   }

   public boolean matches(TypeDescription var1) {
      return this.matcher.matches(var1);
   }

   public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
      return new ClassRemapper(var2, new RenamingRemapper(this.renaming));
   }

   public interface Renaming {
      String apply(String var1);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements Renaming {
         private final List<Renaming> renamings;

         public Compound(List<? extends Renaming> var1) {
            this.renamings = new ArrayList(var1.size());
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               Renaming var2 = (Renaming)var3.next();
               if (var2 instanceof Compound) {
                  this.renamings.addAll(((Compound)var2).renamings);
               } else if (!(var2 instanceof NoOp)) {
                  this.renamings.add(var2);
               }
            }

         }

         public Compound(Renaming... var1) {
            this(Arrays.asList(var1));
         }

         public String apply(String var1) {
            for(Iterator var2 = this.renamings.iterator(); var2.hasNext(); var1 = ((Renaming)var2.next()).apply(var1)) {
            }

            return var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.renamings.equals(((Compound)var1).renamings);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.renamings.hashCode();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForPattern implements Renaming {
         private final Pattern pattern;
         private final String replacement;

         public ForPattern(Pattern var1, String var2) {
            this.pattern = var1;
            this.replacement = var2;
         }

         public String apply(String var1) {
            Matcher var2 = this.pattern.matcher(var1);
            if (var2.find()) {
               StringBuffer var3 = new StringBuffer();

               do {
                  var2.appendReplacement(var3, this.replacement);
               } while(var2.find());

               var1 = var2.appendTail(var3).toString();
            }

            return var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               String var2 = this.replacement;
               ForPattern var3 = (ForPattern)var1;
               if (!var2.equals(var3.replacement)) {
                  return false;
               } else {
                  return this.pattern.equals(var3.pattern);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.pattern.hashCode()) * 31 + this.replacement.hashCode();
         }
      }

      public static enum NoOp implements Renaming {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public String apply(String var1) {
            return var1;
         }
      }
   }

   protected static class RenamingRemapper extends Remapper {
      private final Map<String, String> cache = new HashMap();
      private final Renaming renaming;

      protected RenamingRemapper(Renaming var1) {
         this.renaming = var1;
      }

      public String map(String var1) {
         String var2 = (String)this.cache.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            var2 = this.renaming.apply(var1.replace('/', '.')).replace('.', '/');
            this.cache.put(var1, var2);
            return var2;
         }
      }
   }
}
