package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.util.OperatorNameConventions;

public final class FunctionInvokeDescriptor extends SimpleFunctionDescriptorImpl {
   public static final Factory Factory = new Factory((DefaultConstructorMarker)null);

   private FunctionInvokeDescriptor(DeclarationDescriptor var1, FunctionInvokeDescriptor var2, CallableMemberDescriptor.Kind var3, boolean var4) {
      super(var1, (SimpleFunctionDescriptor)var2, Annotations.Companion.getEMPTY(), OperatorNameConventions.INVOKE, var3, SourceElement.NO_SOURCE);
      this.setOperator(true);
      this.setSuspend(var4);
      this.setHasStableParameterNames(false);
   }

   // $FF: synthetic method
   public FunctionInvokeDescriptor(DeclarationDescriptor var1, FunctionInvokeDescriptor var2, CallableMemberDescriptor.Kind var3, boolean var4, DefaultConstructorMarker var5) {
      this(var1, var2, var3, var4);
   }

   private final FunctionDescriptor replaceParameterNames(List<Name> var1) {
      int var3 = this.getValueParameters().size() - var1.size();
      boolean var5 = true;
      boolean var2;
      List var6;
      Iterable var17;
      if (var3 == 0) {
         label77: {
            Iterable var7 = (Iterable)var1;
            var6 = this.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var6, "valueParameters");
            var17 = (Iterable)CollectionsKt.zip(var7, (Iterable)var6);
            if (!(var17 instanceof Collection) || !((Collection)var17).isEmpty()) {
               Iterator var19 = var17.iterator();

               while(var19.hasNext()) {
                  Pair var18 = (Pair)var19.next();
                  if (!Intrinsics.areEqual((Name)var18.component1(), ((ValueParameterDescriptor)var18.component2()).getName())) {
                     var2 = false;
                     break label77;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            return (FunctionDescriptor)this;
         }
      }

      var6 = this.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var6, "valueParameters");
      var17 = (Iterable)var6;
      Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10)));

      ValueParameterDescriptor var10;
      int var16;
      Name var20;
      for(Iterator var11 = var17.iterator(); var11.hasNext(); var9.add(var10.copy((CallableDescriptor)this, var20, var16))) {
         var10 = (ValueParameterDescriptor)var11.next();
         Name var8 = var10.getName();
         Intrinsics.checkNotNullExpressionValue(var8, "it.name");
         var16 = var10.getIndex();
         int var4 = var16 - var3;
         var20 = var8;
         if (var4 >= 0) {
            Name var21 = (Name)var1.get(var4);
            var20 = var8;
            if (var21 != null) {
               var20 = var21;
            }
         }
      }

      List var22;
      FunctionDescriptorImpl.CopyConfiguration var23;
      label78: {
         var22 = (List)var9;
         var23 = this.newCopyBuilder(TypeSubstitutor.EMPTY);
         Iterable var12 = (Iterable)var1;
         if (!(var12 instanceof Collection) || !((Collection)var12).isEmpty()) {
            Iterator var13 = var12.iterator();

            while(var13.hasNext()) {
               if ((Name)var13.next() == null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  break label78;
               }
            }
         }

         var5 = false;
      }

      FunctionDescriptorImpl.CopyConfiguration var14 = var23.setHasSynthesizedParameterNames(var5).setValueParameters(var22).setOriginal((CallableMemberDescriptor)this.getOriginal());
      Intrinsics.checkNotNullExpressionValue(var14, "newCopyBuilder(TypeSubst…   .setOriginal(original)");
      FunctionDescriptor var15 = super.doSubstitute(var14);
      Intrinsics.checkNotNull(var15);
      return var15;
   }

   protected FunctionDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      return (FunctionDescriptorImpl)(new FunctionInvokeDescriptor(var1, (FunctionInvokeDescriptor)var2, var3, this.isSuspend()));
   }

   protected FunctionDescriptor doSubstitute(FunctionDescriptorImpl.CopyConfiguration var1) {
      Intrinsics.checkNotNullParameter(var1, "configuration");
      FunctionInvokeDescriptor var8 = (FunctionInvokeDescriptor)super.doSubstitute(var1);
      if (var8 == null) {
         return null;
      } else {
         boolean var2;
         List var5;
         label53: {
            var5 = var8.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "substituted.valueParameters");
            Iterable var9 = (Iterable)var5;
            boolean var4 = var9 instanceof Collection;
            boolean var3 = false;
            if (!var4 || !((Collection)var9).isEmpty()) {
               Iterator var6 = var9.iterator();

               while(var6.hasNext()) {
                  KotlinType var10 = ((ValueParameterDescriptor)var6.next()).getType();
                  Intrinsics.checkNotNullExpressionValue(var10, "it.type");
                  if (FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(var10) != null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var2) {
                     var2 = var3;
                     break label53;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            return (FunctionDescriptor)var8;
         } else {
            var5 = var8.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "substituted.valueParameters");
            Iterable var11 = (Iterable)var5;
            Collection var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));
            Iterator var7 = var11.iterator();

            while(var7.hasNext()) {
               KotlinType var13 = ((ValueParameterDescriptor)var7.next()).getType();
               Intrinsics.checkNotNullExpressionValue(var13, "it.type");
               var12.add(FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(var13));
            }

            return var8.replaceParameterNames((List)var12);
         }
      }
   }

   public boolean isExternal() {
      return false;
   }

   public boolean isInline() {
      return false;
   }

   public boolean isTailrec() {
      return false;
   }

   public static final class Factory {
      private Factory() {
      }

      // $FF: synthetic method
      public Factory(DefaultConstructorMarker var1) {
         this();
      }

      private final ValueParameterDescriptor createValueParameter(FunctionInvokeDescriptor var1, int var2, TypeParameterDescriptor var3) {
         String var4 = var3.getName().asString();
         Intrinsics.checkNotNullExpressionValue(var4, "typeParameter.name.asString()");
         if (Intrinsics.areEqual(var4, "T")) {
            var4 = "instance";
         } else if (Intrinsics.areEqual(var4, "E")) {
            var4 = "receiver";
         } else {
            var4 = var4.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
         }

         CallableDescriptor var7 = (CallableDescriptor)var1;
         Annotations var5 = Annotations.Companion.getEMPTY();
         Name var10 = Name.identifier(var4);
         Intrinsics.checkNotNullExpressionValue(var10, "identifier(name)");
         SimpleType var8 = var3.getDefaultType();
         Intrinsics.checkNotNullExpressionValue(var8, "typeParameter.defaultType");
         KotlinType var6 = (KotlinType)var8;
         SourceElement var9 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var9, "NO_SOURCE");
         return (ValueParameterDescriptor)(new ValueParameterDescriptorImpl(var7, (ValueParameterDescriptor)null, var2, var5, var10, var6, false, false, false, (KotlinType)null, var9));
      }

      public final FunctionInvokeDescriptor create(FunctionClassDescriptor var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "functionClass");
         List var5 = var1.getDeclaredTypeParameters();
         FunctionInvokeDescriptor var4 = new FunctionInvokeDescriptor((DeclarationDescriptor)var1, (FunctionInvokeDescriptor)null, CallableMemberDescriptor.Kind.DECLARATION, var2, (DefaultConstructorMarker)null);
         ReceiverParameterDescriptor var11 = var1.getThisAsReceiverParameter();
         List var7 = CollectionsKt.emptyList();
         List var6 = CollectionsKt.emptyList();
         Iterable var9 = (Iterable)var5;
         ArrayList var8 = new ArrayList();
         Iterator var10 = var9.iterator();

         while(var10.hasNext()) {
            Object var13 = var10.next();
            boolean var3;
            if (((TypeParameterDescriptor)var13).getVariance() == Variance.IN_VARIANCE) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               break;
            }

            var8.add(var13);
         }

         var9 = CollectionsKt.withIndex((Iterable)((List)var8));
         Collection var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
         var10 = var9.iterator();

         while(var10.hasNext()) {
            IndexedValue var14 = (IndexedValue)var10.next();
            var12.add(FunctionInvokeDescriptor.Factory.createValueParameter(var4, var14.getIndex(), (TypeParameterDescriptor)var14.getValue()));
         }

         var4.initialize((ReceiverParameterDescriptor)null, var11, var7, var6, (List)var12, (KotlinType)((TypeParameterDescriptor)CollectionsKt.last(var5)).getDefaultType(), Modality.ABSTRACT, DescriptorVisibilities.PUBLIC);
         var4.setHasSynthesizedParameterNames(true);
         return var4;
      }
   }
}
