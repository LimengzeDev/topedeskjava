package net.bytebuddy.description.annotation;

import java.lang.annotation.Annotation;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface AnnotationList extends FilterableList<AnnotationDescription, AnnotationList> {
   TypeList asTypeList();

   AnnotationList inherited(Set<? extends TypeDescription> var1);

   boolean isAnnotationPresent(Class<? extends Annotation> var1);

   boolean isAnnotationPresent(TypeDescription var1);

   @MaybeNull
   <T extends Annotation> AnnotationDescription.Loadable<T> ofType(Class<T> var1);

   AnnotationDescription ofType(TypeDescription var1);

   AnnotationList visibility(ElementMatcher<? super RetentionPolicy> var1);

   public abstract static class AbstractBase extends FilterableList.AbstractBase<AnnotationDescription, AnnotationList> implements AnnotationList {
      public TypeList asTypeList() {
         ArrayList var2 = new ArrayList(this.size());
         Iterator var1 = this.iterator();

         while(var1.hasNext()) {
            var2.add(((AnnotationDescription)var1.next()).getAnnotationType());
         }

         return new TypeList.Explicit(var2);
      }

      public AnnotationList inherited(Set<? extends TypeDescription> var1) {
         ArrayList var3 = new ArrayList(this.size());
         Iterator var4 = this.iterator();

         while(var4.hasNext()) {
            AnnotationDescription var2 = (AnnotationDescription)var4.next();
            if (!var1.contains(var2.getAnnotationType()) && var2.isInherited()) {
               var3.add(var2);
            }
         }

         return this.wrap(var3);
      }

      public boolean isAnnotationPresent(Class<? extends Annotation> var1) {
         Iterator var2 = this.iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!((AnnotationDescription)var2.next()).getAnnotationType().represents(var1));

         return true;
      }

      public boolean isAnnotationPresent(TypeDescription var1) {
         Iterator var2 = this.iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!((AnnotationDescription)var2.next()).getAnnotationType().equals(var1));

         return true;
      }

      @MaybeNull
      public <T extends Annotation> AnnotationDescription.Loadable<T> ofType(Class<T> var1) {
         Iterator var2 = this.iterator();

         AnnotationDescription var3;
         do {
            if (!var2.hasNext()) {
               return AnnotationDescription.UNDEFINED;
            }

            var3 = (AnnotationDescription)var2.next();
         } while(!var3.getAnnotationType().represents(var1));

         return var3.prepare(var1);
      }

      @MaybeNull
      public AnnotationDescription ofType(TypeDescription var1) {
         Iterator var3 = this.iterator();

         AnnotationDescription var2;
         do {
            if (!var3.hasNext()) {
               return AnnotationDescription.UNDEFINED;
            }

            var2 = (AnnotationDescription)var3.next();
         } while(!var2.getAnnotationType().equals(var1));

         return var2;
      }

      public AnnotationList visibility(ElementMatcher<? super RetentionPolicy> var1) {
         ArrayList var4 = new ArrayList(this.size());
         Iterator var2 = this.iterator();

         while(var2.hasNext()) {
            AnnotationDescription var3 = (AnnotationDescription)var2.next();
            if (var1.matches(var3.getRetention())) {
               var4.add(var3);
            }
         }

         return this.wrap(var4);
      }

      protected AnnotationList wrap(List<AnnotationDescription> var1) {
         return new Explicit(var1);
      }
   }

   public static class Empty extends FilterableList.Empty<AnnotationDescription, AnnotationList> implements AnnotationList {
      public static List<AnnotationList> asList(int var0) {
         ArrayList var2 = new ArrayList(var0);

         for(int var1 = 0; var1 < var0; ++var1) {
            var2.add(new Empty());
         }

         return var2;
      }

      public TypeList asTypeList() {
         return new TypeList.Empty();
      }

      public AnnotationList inherited(Set<? extends TypeDescription> var1) {
         return this;
      }

      public boolean isAnnotationPresent(Class<? extends Annotation> var1) {
         return false;
      }

      public boolean isAnnotationPresent(TypeDescription var1) {
         return false;
      }

      @AlwaysNull
      public <T extends Annotation> AnnotationDescription.Loadable<T> ofType(Class<T> var1) {
         return AnnotationDescription.UNDEFINED;
      }

      @AlwaysNull
      public AnnotationDescription ofType(TypeDescription var1) {
         return AnnotationDescription.UNDEFINED;
      }

      public AnnotationList visibility(ElementMatcher<? super RetentionPolicy> var1) {
         return this;
      }
   }

   public static class Explicit extends AbstractBase {
      private final List<? extends AnnotationDescription> annotationDescriptions;

      public Explicit(List<? extends AnnotationDescription> var1) {
         this.annotationDescriptions = var1;
      }

      public Explicit(AnnotationDescription... var1) {
         this(Arrays.asList(var1));
      }

      public static List<AnnotationList> asList(List<? extends List<? extends AnnotationDescription>> var0) {
         ArrayList var1 = new ArrayList(var0.size());
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            var1.add(new Explicit((List)var2.next()));
         }

         return var1;
      }

      public AnnotationDescription get(int var1) {
         return (AnnotationDescription)this.annotationDescriptions.get(var1);
      }

      public int size() {
         return this.annotationDescriptions.size();
      }
   }

   public static class ForLoadedAnnotations extends AbstractBase {
      private final List<? extends Annotation> annotations;

      public ForLoadedAnnotations(List<? extends Annotation> var1) {
         this.annotations = var1;
      }

      public ForLoadedAnnotations(Annotation... var1) {
         this(Arrays.asList(var1));
      }

      public static List<AnnotationList> asList(Annotation[][] var0) {
         ArrayList var3 = new ArrayList(var0.length);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.add(new ForLoadedAnnotations(var0[var1]));
         }

         return var3;
      }

      public AnnotationDescription get(int var1) {
         return AnnotationDescription.ForLoadedAnnotation.of((Annotation)this.annotations.get(var1));
      }

      public int size() {
         return this.annotations.size();
      }
   }
}
