package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.text.StringsKt;

public final class RawTypeImpl extends FlexibleType implements RawType {
   public RawTypeImpl(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "lowerBound");
      Intrinsics.checkNotNullParameter(var2, "upperBound");
      this(var1, var2, false);
   }

   private RawTypeImpl(SimpleType var1, SimpleType var2, boolean var3) {
      super(var1, var2);
      if (!var3) {
         KotlinTypeChecker.DEFAULT.isSubtypeOf((KotlinType)var1, (KotlinType)var2);
      }

   }

   private static final boolean render$onlyOutDiffers(String var0, String var1) {
      boolean var2;
      if (!Intrinsics.areEqual(var0, StringsKt.removePrefix(var1, (CharSequence)"out ")) && !Intrinsics.areEqual(var1, "*")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static final List<String> render$renderArguments(DescriptorRenderer var0, KotlinType var1) {
      Iterable var2 = (Iterable)var1.getArguments();
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         var3.add(var0.renderTypeProjection((TypeProjection)var4.next()));
      }

      return (List)var3;
   }

   private static final String render$replaceArgs(String var0, String var1) {
      if (!StringsKt.contains$default((CharSequence)var0, '<', false, 2, (Object)null)) {
         return var0;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(StringsKt.substringBefore$default(var0, '<', (String)null, 2, (Object)null));
         var2.append('<');
         var2.append(var1);
         var2.append('>');
         var2.append(StringsKt.substringAfterLast$default(var0, '>', (String)null, 2, (Object)null));
         return var2.toString();
      }
   }

   public SimpleType getDelegate() {
      return this.getLowerBound();
   }

   public MemberScope getMemberScope() {
      ClassifierDescriptor var1 = this.getConstructor().getDeclarationDescriptor();
      ClassDescriptor var2;
      if (var1 instanceof ClassDescriptor) {
         var2 = (ClassDescriptor)var1;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         MemberScope var4 = var2.getMemberScope((TypeSubstitution)(new RawSubstitution((TypeParameterUpperBoundEraser)null, 1, (DefaultConstructorMarker)null)));
         Intrinsics.checkNotNullExpressionValue(var4, "classDescriptor.getMemberScope(RawSubstitution())");
         return var4;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Incorrect classifier: ");
         var3.append(this.getConstructor().getDeclarationDescriptor());
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   public RawTypeImpl makeNullableAsSpecified(boolean var1) {
      return new RawTypeImpl(this.getLowerBound().makeNullableAsSpecified(var1), this.getUpperBound().makeNullableAsSpecified(var1));
   }

   public FlexibleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      KotlinType var2 = var1.refineType((KotlinTypeMarker)this.getLowerBound());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      SimpleType var4 = (SimpleType)var2;
      KotlinType var3 = var1.refineType((KotlinTypeMarker)this.getUpperBound());
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return (FlexibleType)(new RawTypeImpl(var4, (SimpleType)var3, true));
   }

   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      String var7 = var1.renderType((KotlinType)this.getLowerBound());
      String var6 = var1.renderType((KotlinType)this.getUpperBound());
      if (var2.getDebugMode()) {
         StringBuilder var10 = new StringBuilder();
         var10.append("raw (");
         var10.append(var7);
         var10.append("..");
         var10.append(var6);
         var10.append(')');
         return var10.toString();
      } else if (this.getUpperBound().getArguments().isEmpty()) {
         return var1.renderFlexibleType(var7, var6, TypeUtilsKt.getBuiltIns((KotlinType)this));
      } else {
         List var8 = render$renderArguments(var1, (KotlinType)this.getLowerBound());
         List var11 = render$renderArguments(var1, (KotlinType)this.getUpperBound());
         Iterable var9 = (Iterable)var8;
         String var15 = CollectionsKt.joinToString$default(var9, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 30, (Object)null);
         Iterable var12 = (Iterable)CollectionsKt.zip(var9, (Iterable)var11);
         boolean var5 = var12 instanceof Collection;
         boolean var4 = true;
         boolean var3;
         if (var5 && ((Collection)var12).isEmpty()) {
            var3 = var4;
         } else {
            Iterator var16 = var12.iterator();

            while(true) {
               var3 = var4;
               if (!var16.hasNext()) {
                  break;
               }

               Pair var13 = (Pair)var16.next();
               if (!render$onlyOutDiffers((String)var13.getFirst(), (String)var13.getSecond())) {
                  var3 = false;
                  break;
               }
            }
         }

         String var14 = var6;
         if (var3) {
            var14 = render$replaceArgs(var6, var15);
         }

         var6 = render$replaceArgs(var7, var15);
         return Intrinsics.areEqual(var6, var14) ? var6 : var1.renderFlexibleType(var6, var14, TypeUtilsKt.getBuiltIns((KotlinType)this));
      }
   }

   public RawTypeImpl replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return new RawTypeImpl(this.getLowerBound().replaceAttributes(var1), this.getUpperBound().replaceAttributes(var1));
   }
}
