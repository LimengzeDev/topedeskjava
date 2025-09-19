package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.checker.TypeRefinementSupport;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public final class DescriptorUtilsKt {
   private static final Name RETENTION_PARAMETER_NAME;

   static {
      Name var0 = Name.identifier("value");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"value\")");
      RETENTION_PARAMETER_NAME = var0;
   }

   public static final boolean declaresOrInheritsDefaultValue(ValueParameterDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Boolean var1 = DFS.ifAny((Collection)CollectionsKt.listOf(var0), (DFS.Neighbors)null.INSTANCE, (Function1)null.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var1, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
      return var1;
   }

   public static final CallableMemberDescriptor firstOverridden(CallableMemberDescriptor var0, boolean var1, Function1<? super CallableMemberDescriptor, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "predicate");
      Ref.ObjectRef var3 = new Ref.ObjectRef();
      return (CallableMemberDescriptor)DFS.dfs((Collection)CollectionsKt.listOf(var0), (DFS.Neighbors)(new DFS.Neighbors(var1) {
         final boolean $useOriginal;

         {
            this.$useOriginal = var1;
         }

         public final Iterable<CallableMemberDescriptor> getNeighbors(CallableMemberDescriptor var1) {
            boolean var2 = this.$useOriginal;
            Object var4 = null;
            CallableMemberDescriptor var3 = var1;
            if (var2) {
               if (var1 != null) {
                  var3 = var1.getOriginal();
               } else {
                  var3 = null;
               }
            }

            Collection var5 = (Collection)var4;
            if (var3 != null) {
               var5 = var3.getOverriddenDescriptors();
            }

            Iterable var6;
            if (var5 == null) {
               var6 = (Iterable)CollectionsKt.emptyList();
            } else {
               var6 = (Iterable)var5;
            }

            return var6;
         }
      }), (DFS.NodeHandler)(new DFS.AbstractNodeHandler<CallableMemberDescriptor, CallableMemberDescriptor>(var3, var2) {
         final Function1<CallableMemberDescriptor, Boolean> $predicate;
         final Ref.ObjectRef<CallableMemberDescriptor> $result;

         {
            this.$result = var1;
            this.$predicate = var2;
         }

         public void afterChildren(CallableMemberDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            if (this.$result.element == null && (Boolean)this.$predicate.invoke(var1)) {
               this.$result.element = var1;
            }

         }

         public boolean beforeChildren(CallableMemberDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            boolean var2;
            if (this.$result.element == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public CallableMemberDescriptor result() {
            return (CallableMemberDescriptor)this.$result.element;
         }
      }));
   }

   // $FF: synthetic method
   public static CallableMemberDescriptor firstOverridden$default(CallableMemberDescriptor var0, boolean var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = false;
      }

      return firstOverridden(var0, var1, var2);
   }

   public static final FqName fqNameOrNull(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FqNameUnsafe var3 = getFqNameUnsafe(var0);
      boolean var1 = var3.isSafe();
      FqName var2 = null;
      if (!var1) {
         var3 = null;
      }

      if (var3 != null) {
         var2 = var3.toSafe();
      }

      return var2;
   }

   public static final ClassDescriptor getAnnotationClass(AnnotationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var1 = var0.getType().getConstructor().getDeclarationDescriptor();
      ClassDescriptor var2;
      if (var1 instanceof ClassDescriptor) {
         var2 = (ClassDescriptor)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final KotlinBuiltIns getBuiltIns(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return getModule(var0).getBuiltIns();
   }

   public static final ClassId getClassId(ClassifierDescriptor var0) {
      Object var2 = null;
      ClassId var1 = (ClassId)var2;
      if (var0 != null) {
         DeclarationDescriptor var3 = var0.getContainingDeclaration();
         var1 = (ClassId)var2;
         if (var3 != null) {
            if (var3 instanceof PackageFragmentDescriptor) {
               var1 = new ClassId(((PackageFragmentDescriptor)var3).getFqName(), var0.getName());
            } else {
               var1 = (ClassId)var2;
               if (var3 instanceof ClassifierDescriptorWithTypeParameters) {
                  ClassId var4 = getClassId((ClassifierDescriptor)var3);
                  var1 = (ClassId)var2;
                  if (var4 != null) {
                     var1 = var4.createNestedClassId(var0.getName());
                  }
               }
            }
         }
      }

      return var1;
   }

   public static final FqName getFqNameSafe(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FqName var1 = DescriptorUtils.getFqNameSafe(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "getFqNameSafe(this)");
      return var1;
   }

   public static final FqNameUnsafe getFqNameUnsafe(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FqNameUnsafe var1 = DescriptorUtils.getFqName(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "getFqName(this)");
      return var1;
   }

   public static final InlineClassRepresentation<SimpleType> getInlineClassRepresentation(ClassDescriptor var0) {
      InlineClassRepresentation var1 = null;
      ValueClassRepresentation var2;
      if (var0 != null) {
         var2 = var0.getValueClassRepresentation();
      } else {
         var2 = null;
      }

      if (var2 instanceof InlineClassRepresentation) {
         var1 = (InlineClassRepresentation)var2;
      }

      return var1;
   }

   public static final KotlinTypeRefiner getKotlinTypeRefiner(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      kotlin.reflect.jvm.internal.impl.types.checker.Ref var1 = (kotlin.reflect.jvm.internal.impl.types.checker.Ref)var0.getCapability(KotlinTypeRefinerKt.getREFINER_CAPABILITY());
      TypeRefinementSupport var2;
      if (var1 != null) {
         var2 = (TypeRefinementSupport)var1.getValue();
      } else {
         var2 = null;
      }

      KotlinTypeRefiner var3;
      if (var2 instanceof TypeRefinementSupport.Enabled) {
         var3 = ((TypeRefinementSupport.Enabled)var2).getTypeRefiner();
      } else {
         var3 = (KotlinTypeRefiner)KotlinTypeRefiner.Default.INSTANCE;
      }

      return var3;
   }

   public static final ModuleDescriptor getModule(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ModuleDescriptor var1 = DescriptorUtils.getContainingModule(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "getContainingModule(this)");
      return var1;
   }

   public static final Sequence<DeclarationDescriptor> getParents(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.drop(getParentsWithSelf(var0), 1);
   }

   public static final Sequence<DeclarationDescriptor> getParentsWithSelf(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return SequencesKt.generateSequence(var0, (Function1)null.INSTANCE);
   }

   public static final CallableMemberDescriptor getPropertyIfAccessor(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CallableMemberDescriptor var1 = var0;
      if (var0 instanceof PropertyAccessorDescriptor) {
         PropertyDescriptor var2 = ((PropertyAccessorDescriptor)var0).getCorrespondingProperty();
         Intrinsics.checkNotNullExpressionValue(var2, "correspondingProperty");
         var1 = (CallableMemberDescriptor)var2;
      }

      return var1;
   }

   public static final ClassDescriptor getSuperClassNotAny(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var2 = var0.getDefaultType().getConstructor().getSupertypes().iterator();

      while(var2.hasNext()) {
         KotlinType var1 = (KotlinType)var2.next();
         if (!KotlinBuiltIns.isAnyOrNullableAny(var1)) {
            ClassifierDescriptor var3 = var1.getConstructor().getDeclarationDescriptor();
            if (DescriptorUtils.isClassOrEnumClass((DeclarationDescriptor)var3)) {
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
               return (ClassDescriptor)var3;
            }
         }
      }

      return null;
   }

   public static final boolean isTypeRefinementEnabled(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      kotlin.reflect.jvm.internal.impl.types.checker.Ref var2 = (kotlin.reflect.jvm.internal.impl.types.checker.Ref)var0.getCapability(KotlinTypeRefinerKt.getREFINER_CAPABILITY());
      boolean var1 = true;
      if (var2 != null) {
         TypeRefinementSupport var3 = (TypeRefinementSupport)var2.getValue();
         if (var3 != null && var3.isEnabled()) {
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   public static final ClassDescriptor resolveTopLevelClass(ModuleDescriptor var0, FqName var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "topLevelClassFqName");
      Intrinsics.checkNotNullParameter(var2, "location");
      var1.isRoot();
      FqName var3 = var1.parent();
      Intrinsics.checkNotNullExpressionValue(var3, "topLevelClassFqName.parent()");
      MemberScope var4 = var0.getPackage(var3).getMemberScope();
      Name var7 = var1.shortName();
      Intrinsics.checkNotNullExpressionValue(var7, "topLevelClassFqName.shortName()");
      ClassifierDescriptor var5 = var4.getContributedClassifier(var7, var2);
      ClassDescriptor var6;
      if (var5 instanceof ClassDescriptor) {
         var6 = (ClassDescriptor)var5;
      } else {
         var6 = null;
      }

      return var6;
   }
}
