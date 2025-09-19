package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.SequencesKt;

public final class CompositeAnnotations implements Annotations {
   private final List<Annotations> delegates;

   public CompositeAnnotations(List<? extends Annotations> var1) {
      Intrinsics.checkNotNullParameter(var1, "delegates");
      super();
      this.delegates = var1;
   }

   public CompositeAnnotations(Annotations... var1) {
      Intrinsics.checkNotNullParameter(var1, "delegates");
      this(ArraysKt.toList(var1));
   }

   public AnnotationDescriptor findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return (AnnotationDescriptor)SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence((Iterable)this.delegates), (Function1)(new Function1<Annotations, AnnotationDescriptor>(var1) {
         final FqName $fqName;

         {
            this.$fqName = var1;
         }

         public final AnnotationDescriptor invoke(Annotations var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            return var1.findAnnotation(this.$fqName);
         }
      })));
   }

   public boolean hasAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Iterator var3 = CollectionsKt.asSequence((Iterable)this.delegates).iterator();

      boolean var2;
      while(true) {
         if (var3.hasNext()) {
            if (!((Annotations)var3.next()).hasAnnotation(var1)) {
               continue;
            }

            var2 = true;
            break;
         }

         var2 = false;
         break;
      }

      return var2;
   }

   public boolean isEmpty() {
      Iterable var3 = (Iterable)this.delegates;
      boolean var1 = var3 instanceof Collection;
      boolean var2 = true;
      if (var1 && ((Collection)var3).isEmpty()) {
         var1 = var2;
      } else {
         Iterator var4 = var3.iterator();

         while(true) {
            var1 = var2;
            if (!var4.hasNext()) {
               break;
            }

            if (!((Annotations)var4.next()).isEmpty()) {
               var1 = false;
               break;
            }
         }
      }

      return var1;
   }

   public Iterator<AnnotationDescriptor> iterator() {
      return SequencesKt.flatMap(CollectionsKt.asSequence((Iterable)this.delegates), (Function1)null.INSTANCE).iterator();
   }
}
