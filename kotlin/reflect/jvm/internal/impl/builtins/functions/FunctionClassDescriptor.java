package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class FunctionClassDescriptor extends AbstractClassDescriptor {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final ClassId functionClassId;
   private static final ClassId kFunctionClassId;
   private final int arity;
   private final PackageFragmentDescriptor containingDeclaration;
   private final FunctionClassKind functionKind;
   private final FunctionClassScope memberScope;
   private final List<TypeParameterDescriptor> parameters;
   private final StorageManager storageManager;
   private final FunctionTypeConstructor typeConstructor;

   static {
      functionClassId = new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, Name.identifier("Function"));
      kFunctionClassId = new ClassId(StandardNames.KOTLIN_REFLECT_FQ_NAME, Name.identifier("KFunction"));
   }

   public FunctionClassDescriptor(StorageManager var1, PackageFragmentDescriptor var2, FunctionClassKind var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "functionKind");
      super(var1, var3.numberedClassName(var4));
      this.storageManager = var1;
      this.containingDeclaration = var2;
      this.functionKind = var3;
      this.arity = var4;
      this.typeConstructor = new FunctionTypeConstructor(this);
      this.memberScope = new FunctionClassScope(var1, this);
      ArrayList var7 = new ArrayList();
      Iterable var10 = (Iterable)(new IntRange(1, var4));
      Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10)));
      Iterator var11 = var10.iterator();

      while(var11.hasNext()) {
         var4 = ((IntIterator)var11).nextInt();
         Variance var5 = Variance.IN_VARIANCE;
         StringBuilder var6 = new StringBuilder();
         var6.append('P');
         var6.append(var4);
         _init_$typeParameter(var7, this, var5, var6.toString());
         var8.add(Unit.INSTANCE);
      }

      List var9 = (List)var8;
      _init_$typeParameter(var7, this, Variance.OUT_VARIANCE, "R");
      this.parameters = CollectionsKt.toList((Iterable)var7);
   }

   private static final void _init_$typeParameter(ArrayList<TypeParameterDescriptor> var0, FunctionClassDescriptor var1, Variance var2, String var3) {
      var0.add(TypeParameterDescriptorImpl.createWithDefaultBound((DeclarationDescriptor)var1, Annotations.Companion.getEMPTY(), false, var2, Name.identifier(var3), var0.size(), var1.storageManager));
   }

   public Annotations getAnnotations() {
      return Annotations.Companion.getEMPTY();
   }

   public final int getArity() {
      return this.arity;
   }

   public Void getCompanionObjectDescriptor() {
      return null;
   }

   public List<ClassConstructorDescriptor> getConstructors() {
      return CollectionsKt.emptyList();
   }

   public PackageFragmentDescriptor getContainingDeclaration() {
      return this.containingDeclaration;
   }

   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      return this.parameters;
   }

   public final FunctionClassKind getFunctionKind() {
      return this.functionKind;
   }

   public ClassKind getKind() {
      return ClassKind.INTERFACE;
   }

   public Modality getModality() {
      return Modality.ABSTRACT;
   }

   public List<ClassDescriptor> getSealedSubclasses() {
      return CollectionsKt.emptyList();
   }

   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE");
      return var1;
   }

   public MemberScope.Empty getStaticScope() {
      return MemberScope.Empty.INSTANCE;
   }

   public TypeConstructor getTypeConstructor() {
      return (TypeConstructor)this.typeConstructor;
   }

   protected FunctionClassScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this.memberScope;
   }

   public Void getUnsubstitutedPrimaryConstructor() {
      return null;
   }

   public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
      return null;
   }

   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
      Intrinsics.checkNotNullExpressionValue(var1, "PUBLIC");
      return var1;
   }

   public boolean isActual() {
      return false;
   }

   public boolean isCompanionObject() {
      return false;
   }

   public boolean isData() {
      return false;
   }

   public boolean isExpect() {
      return false;
   }

   public boolean isExternal() {
      return false;
   }

   public boolean isFun() {
      return false;
   }

   public boolean isInline() {
      return false;
   }

   public boolean isInner() {
      return false;
   }

   public boolean isValue() {
      return false;
   }

   public String toString() {
      String var1 = this.getName().asString();
      Intrinsics.checkNotNullExpressionValue(var1, "name.asString()");
      return var1;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   private final class FunctionTypeConstructor extends AbstractClassTypeConstructor {
      final FunctionClassDescriptor this$0;

      public FunctionTypeConstructor(FunctionClassDescriptor var1) {
         super(var1.storageManager);
         this.this$0 = var1;
      }

      protected Collection<KotlinType> computeSupertypes() {
         FunctionClassKind var2 = this.this$0.getFunctionKind();
         int var1 = FunctionClassDescriptor.FunctionTypeConstructor.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
         List var8;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var8 = CollectionsKt.listOf(new ClassId[]{FunctionClassDescriptor.kFunctionClassId, new ClassId(StandardNames.COROUTINES_PACKAGE_FQ_NAME, FunctionClassKind.SuspendFunction.numberedClassName(this.this$0.getArity()))});
               } else {
                  var8 = CollectionsKt.listOf(FunctionClassDescriptor.functionClassId);
               }
            } else {
               var8 = CollectionsKt.listOf(new ClassId[]{FunctionClassDescriptor.kFunctionClassId, new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, FunctionClassKind.Function.numberedClassName(this.this$0.getArity()))});
            }
         } else {
            var8 = CollectionsKt.listOf(FunctionClassDescriptor.functionClassId);
         }

         ModuleDescriptor var3 = this.this$0.containingDeclaration.getContainingDeclaration();
         Iterable var4 = (Iterable)var8;
         Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
         Iterator var10 = var4.iterator();

         while(var10.hasNext()) {
            ClassId var6 = (ClassId)var10.next();
            ClassDescriptor var5 = FindClassInModuleKt.findClassAcrossModuleDependencies(var3, var6);
            if (var5 == null) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Built-in class ");
               var11.append(var6);
               var11.append(" not found");
               throw new IllegalStateException(var11.toString().toString());
            }

            Iterable var7 = (Iterable)CollectionsKt.takeLast(this.getParameters(), var5.getTypeConstructor().getParameters().size());
            Collection var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
            Iterator var14 = var7.iterator();

            while(var14.hasNext()) {
               var12.add(new TypeProjectionImpl((KotlinType)((TypeParameterDescriptor)var14.next()).getDefaultType()));
            }

            List var13 = (List)var12;
            var9.add(KotlinTypeFactory.simpleNotNullType(TypeAttributes.Companion.getEmpty(), var5, var13));
         }

         return (Collection)CollectionsKt.toList((Iterable)((List)var9));
      }

      public FunctionClassDescriptor getDeclarationDescriptor() {
         return this.this$0;
      }

      public List<TypeParameterDescriptor> getParameters() {
         return this.this$0.parameters;
      }

      protected SupertypeLoopChecker getSupertypeLoopChecker() {
         return (SupertypeLoopChecker)SupertypeLoopChecker.EMPTY.INSTANCE;
      }

      public boolean isDenotable() {
         return true;
      }

      public String toString() {
         return this.getDeclarationDescriptor().toString();
      }

      // $FF: synthetic class
      public final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[FunctionClassKind.values().length];
            var0[FunctionClassKind.Function.ordinal()] = 1;
            var0[FunctionClassKind.KFunction.ordinal()] = 2;
            var0[FunctionClassKind.SuspendFunction.ordinal()] = 3;
            var0[FunctionClassKind.KSuspendFunction.ordinal()] = 4;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }
}
