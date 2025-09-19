package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class FilteredAnnotations implements Annotations {
   private final Annotations delegate;
   private final Function1<FqName, Boolean> fqNameFilter;
   private final boolean isDefinitelyNewInference;

   public FilteredAnnotations(Annotations var1, Function1<? super FqName, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "fqNameFilter");
      this(var1, false, var2);
   }

   public FilteredAnnotations(Annotations var1, boolean var2, Function1<? super FqName, Boolean> var3) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var3, "fqNameFilter");
      super();
      this.delegate = var1;
      this.isDefinitelyNewInference = var2;
      this.fqNameFilter = var3;
   }

   private final boolean shouldBeReturned(AnnotationDescriptor var1) {
      FqName var3 = var1.getFqName();
      boolean var2;
      if (var3 != null && (Boolean)this.fqNameFilter.invoke(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public AnnotationDescriptor findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      AnnotationDescriptor var2;
      if ((Boolean)this.fqNameFilter.invoke(var1)) {
         var2 = this.delegate.findAnnotation(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public boolean hasAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      boolean var2;
      if ((Boolean)this.fqNameFilter.invoke(var1)) {
         var2 = this.delegate.hasAnnotation(var1);
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isEmpty() {
      boolean var1;
      boolean var2;
      label35: {
         Iterable var3 = (Iterable)this.delegate;
         var1 = var3 instanceof Collection;
         var2 = true;
         if (!var1 || !((Collection)var3).isEmpty()) {
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
               if (this.shouldBeReturned((AnnotationDescriptor)var4.next())) {
                  var1 = true;
                  break label35;
               }
            }
         }

         var1 = false;
      }

      if (this.isDefinitelyNewInference) {
         if (!var1) {
            var1 = var2;
         } else {
            var1 = false;
         }
      }

      return var1;
   }

   public Iterator<AnnotationDescriptor> iterator() {
      Iterable var2 = (Iterable)this.delegate;
      Collection var1 = (Collection)(new ArrayList());
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         Object var3 = var4.next();
         if (this.shouldBeReturned((AnnotationDescriptor)var3)) {
            var1.add(var3);
         }
      }

      return ((List)var1).iterator();
   }
}
