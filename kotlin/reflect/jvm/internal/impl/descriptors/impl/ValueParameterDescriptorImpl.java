package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public class ValueParameterDescriptorImpl extends VariableDescriptorImpl implements ValueParameterDescriptor {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final boolean declaresDefaultValue;
   private final int index;
   private final boolean isCrossinline;
   private final boolean isNoinline;
   private final ValueParameterDescriptor original;
   private final KotlinType varargElementType;

   public ValueParameterDescriptorImpl(CallableDescriptor var1, ValueParameterDescriptor var2, int var3, Annotations var4, Name var5, KotlinType var6, boolean var7, boolean var8, boolean var9, KotlinType var10, SourceElement var11) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var4, "annotations");
      Intrinsics.checkNotNullParameter(var5, "name");
      Intrinsics.checkNotNullParameter(var6, "outType");
      Intrinsics.checkNotNullParameter(var11, "source");
      super((DeclarationDescriptor)var1, var4, var5, var6, var11);
      this.index = var3;
      this.declaresDefaultValue = var7;
      this.isCrossinline = var8;
      this.isNoinline = var9;
      this.varargElementType = var10;
      if (var2 == null) {
         var2 = (ValueParameterDescriptor)this;
      }

      this.original = var2;
   }

   @JvmStatic
   public static final ValueParameterDescriptorImpl createWithDestructuringDeclarations(CallableDescriptor var0, ValueParameterDescriptor var1, int var2, Annotations var3, Name var4, KotlinType var5, boolean var6, boolean var7, boolean var8, KotlinType var9, SourceElement var10, Function0<? extends List<? extends VariableDescriptor>> var11) {
      return Companion.createWithDestructuringDeclarations(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return var1.visitValueParameterDescriptor((ValueParameterDescriptor)this, var2);
   }

   public ValueParameterDescriptor copy(CallableDescriptor var1, Name var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var2, "newName");
      Annotations var7 = this.getAnnotations();
      Intrinsics.checkNotNullExpressionValue(var7, "annotations");
      KotlinType var10 = this.getType();
      Intrinsics.checkNotNullExpressionValue(var10, "type");
      boolean var5 = this.declaresDefaultValue();
      boolean var6 = this.isCrossinline();
      boolean var4 = this.isNoinline();
      KotlinType var9 = this.getVarargElementType();
      SourceElement var8 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var8, "NO_SOURCE");
      return (ValueParameterDescriptor)(new ValueParameterDescriptorImpl(var1, (ValueParameterDescriptor)null, var3, var7, var2, var10, var5, var6, var4, var9, var8));
   }

   public boolean declaresDefaultValue() {
      boolean var1;
      if (this.declaresDefaultValue) {
         CallableDescriptor var2 = this.getContainingDeclaration();
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
         if (((CallableMemberDescriptor)var2).getKind().isReal()) {
            var1 = true;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   public Void getCompileTimeInitializer() {
      return null;
   }

   public CallableDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = super.getContainingDeclaration();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
      return (CallableDescriptor)var1;
   }

   public int getIndex() {
      return this.index;
   }

   public ValueParameterDescriptor getOriginal() {
      ValueParameterDescriptor var1 = this.original;
      if (var1 == this) {
         var1 = (ValueParameterDescriptor)this;
      } else {
         var1 = var1.getOriginal();
      }

      return var1;
   }

   public Collection<ValueParameterDescriptor> getOverriddenDescriptors() {
      Collection var1 = this.getContainingDeclaration().getOverriddenDescriptors();
      Intrinsics.checkNotNullExpressionValue(var1, "containingDeclaration.overriddenDescriptors");
      Iterable var2 = (Iterable)var1;
      var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         var1.add((ValueParameterDescriptor)((CallableDescriptor)var3.next()).getValueParameters().get(this.getIndex()));
      }

      return (Collection)((List)var1);
   }

   public KotlinType getVarargElementType() {
      return this.varargElementType;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.LOCAL;
      Intrinsics.checkNotNullExpressionValue(var1, "LOCAL");
      return var1;
   }

   public boolean isCrossinline() {
      return this.isCrossinline;
   }

   public boolean isLateInit() {
      return ValueParameterDescriptor.DefaultImpls.isLateInit(this);
   }

   public boolean isNoinline() {
      return this.isNoinline;
   }

   public boolean isVar() {
      return false;
   }

   public ValueParameterDescriptor substitute(TypeSubstitutor var1) {
      Intrinsics.checkNotNullParameter(var1, "substitutor");
      if (var1.isEmpty()) {
         return (ValueParameterDescriptor)this;
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final ValueParameterDescriptorImpl createWithDestructuringDeclarations(CallableDescriptor var1, ValueParameterDescriptor var2, int var3, Annotations var4, Name var5, KotlinType var6, boolean var7, boolean var8, boolean var9, KotlinType var10, SourceElement var11, Function0<? extends List<? extends VariableDescriptor>> var12) {
         Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
         Intrinsics.checkNotNullParameter(var4, "annotations");
         Intrinsics.checkNotNullParameter(var5, "name");
         Intrinsics.checkNotNullParameter(var6, "outType");
         Intrinsics.checkNotNullParameter(var11, "source");
         ValueParameterDescriptorImpl var13;
         if (var12 == null) {
            var13 = new ValueParameterDescriptorImpl(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         } else {
            var13 = (ValueParameterDescriptorImpl)(new WithDestructuringDeclaration(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12));
         }

         return var13;
      }
   }

   public static final class WithDestructuringDeclaration extends ValueParameterDescriptorImpl {
      private final Lazy destructuringVariables$delegate;

      public WithDestructuringDeclaration(CallableDescriptor var1, ValueParameterDescriptor var2, int var3, Annotations var4, Name var5, KotlinType var6, boolean var7, boolean var8, boolean var9, KotlinType var10, SourceElement var11, Function0<? extends List<? extends VariableDescriptor>> var12) {
         Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
         Intrinsics.checkNotNullParameter(var4, "annotations");
         Intrinsics.checkNotNullParameter(var5, "name");
         Intrinsics.checkNotNullParameter(var6, "outType");
         Intrinsics.checkNotNullParameter(var11, "source");
         Intrinsics.checkNotNullParameter(var12, "destructuringVariables");
         super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         this.destructuringVariables$delegate = LazyKt.lazy(var12);
      }

      public ValueParameterDescriptor copy(CallableDescriptor var1, Name var2, int var3) {
         Intrinsics.checkNotNullParameter(var1, "newOwner");
         Intrinsics.checkNotNullParameter(var2, "newName");
         Annotations var8 = this.getAnnotations();
         Intrinsics.checkNotNullExpressionValue(var8, "annotations");
         KotlinType var9 = this.getType();
         Intrinsics.checkNotNullExpressionValue(var9, "type");
         boolean var4 = this.declaresDefaultValue();
         boolean var5 = this.isCrossinline();
         boolean var6 = this.isNoinline();
         KotlinType var7 = this.getVarargElementType();
         SourceElement var10 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var10, "NO_SOURCE");
         return (ValueParameterDescriptor)(new WithDestructuringDeclaration(var1, (ValueParameterDescriptor)null, var3, var8, var2, var9, var4, var5, var6, var7, var10, (Function0)(new Function0<List<? extends VariableDescriptor>>(this) {
            final WithDestructuringDeclaration this$0;

            {
               this.this$0 = var1;
            }

            public final List<VariableDescriptor> invoke() {
               return this.this$0.getDestructuringVariables();
            }
         })));
      }

      public final List<VariableDescriptor> getDestructuringVariables() {
         return (List)this.destructuringVariables$delegate.getValue();
      }
   }
}
