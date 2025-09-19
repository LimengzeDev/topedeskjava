package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.text.StringsKt;

public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
   public SimpleType() {
      super((DefaultConstructorMarker)null);
   }

   public abstract SimpleType makeNullableAsSpecified(boolean var1);

   public abstract SimpleType replaceAttributes(TypeAttributes var1);

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      Iterator var2 = this.getAnnotations().iterator();

      while(var2.hasNext()) {
         AnnotationDescriptor var1 = (AnnotationDescriptor)var2.next();
         StringsKt.append(var3, new String[]{"[", DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.DEBUG_TEXT, var1, (AnnotationUseSiteTarget)null, 2, (Object)null), "] "});
      }

      var3.append(this.getConstructor());
      if (((Collection)this.getArguments()).isEmpty() ^ true) {
         CollectionsKt.joinTo$default((Iterable)this.getArguments(), (Appendable)var3, (CharSequence)", ", (CharSequence)"<", (CharSequence)">", 0, (CharSequence)null, (Function1)null, 112, (Object)null);
      }

      if (this.isMarkedNullable()) {
         var3.append("?");
      }

      String var4 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
      return var4;
   }
}
