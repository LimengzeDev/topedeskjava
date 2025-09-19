package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PossiblyInnerType;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbbreviatedType;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.WrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

public final class DescriptorRendererImpl extends DescriptorRenderer implements DescriptorRendererOptions {
   private final Lazy functionTypeAnnotationsRenderer$delegate;
   private final DescriptorRendererOptionsImpl options;

   public DescriptorRendererImpl(DescriptorRendererOptionsImpl var1) {
      Intrinsics.checkNotNullParameter(var1, "options");
      super();
      this.options = var1;
      var1.isLocked();
      this.functionTypeAnnotationsRenderer$delegate = LazyKt.lazy((Function0)(new Function0<DescriptorRendererImpl>(this) {
         final DescriptorRendererImpl this$0;

         {
            this.this$0 = var1;
         }

         public final DescriptorRendererImpl invoke() {
            DescriptorRenderer var1 = this.this$0.withOptions((Function1)null.INSTANCE);
            Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
            return (DescriptorRendererImpl)var1;
         }
      }));
   }

   private final void appendDefinedIn(StringBuilder var1, DeclarationDescriptor var2) {
      if (!(var2 instanceof PackageFragmentDescriptor) && !(var2 instanceof PackageViewDescriptor)) {
         DeclarationDescriptor var4 = var2.getContainingDeclaration();
         if (var4 != null && !(var4 instanceof ModuleDescriptor)) {
            var1.append(" ");
            var1.append(this.renderMessage("defined in"));
            var1.append(" ");
            FqNameUnsafe var3 = DescriptorUtils.getFqName(var4);
            Intrinsics.checkNotNullExpressionValue(var3, "getFqName(containingDeclaration)");
            String var6;
            if (var3.isRoot()) {
               var6 = "root package";
            } else {
               var6 = this.renderFqName(var3);
            }

            var1.append(var6);
            if (this.getWithSourceFileForTopLevel() && var4 instanceof PackageFragmentDescriptor && var2 instanceof DeclarationDescriptorWithSource) {
               String var5 = ((DeclarationDescriptorWithSource)var2).getSource().getContainingFile().getName();
               if (var5 != null) {
                  var1.append(" ");
                  var1.append(this.renderMessage("in file"));
                  var1.append(" ");
                  var1.append(var5);
               }
            }
         }
      }

   }

   private final void appendTypeProjections(StringBuilder var1, List<? extends TypeProjection> var2) {
      CollectionsKt.joinTo$default((Iterable)var2, (Appendable)var1, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)(new Function1<TypeProjection, CharSequence>(this) {
         final DescriptorRendererImpl this$0;

         {
            this.this$0 = var1;
         }

         public final CharSequence invoke(TypeProjection var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            CharSequence var4;
            if (var1.isStarProjection()) {
               var4 = (CharSequence)"*";
            } else {
               DescriptorRendererImpl var3 = this.this$0;
               KotlinType var2 = var1.getType();
               Intrinsics.checkNotNullExpressionValue(var2, "it.type");
               String var6 = var3.renderType(var2);
               String var5;
               if (var1.getProjectionKind() == Variance.INVARIANT) {
                  var5 = var6;
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(var1.getProjectionKind());
                  var7.append(' ');
                  var7.append(var6);
                  var5 = var7.toString();
               }

               var4 = (CharSequence)var5;
            }

            return var4;
         }
      }), 60, (Object)null);
   }

   private final String arrow() {
      RenderingFormat var2 = this.getTextFormat();
      int var1 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      String var3;
      if (var1 != 1) {
         if (var1 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         var3 = "&rarr;";
      } else {
         var3 = this.escape("->");
      }

      return var3;
   }

   private final boolean differsOnlyInNullability(String var1, String var2) {
      boolean var4 = Intrinsics.areEqual(var1, StringsKt.replace$default(var2, "?", "", false, 4, (Object)null));
      boolean var3 = false;
      if (!var4) {
         label15: {
            StringBuilder var5;
            if (StringsKt.endsWith$default(var2, "?", false, 2, (Object)null)) {
               var5 = new StringBuilder();
               var5.append(var1);
               var5.append('?');
               if (Intrinsics.areEqual(var5.toString(), var2)) {
                  break label15;
               }
            }

            var5 = new StringBuilder();
            var5.append('(');
            var5.append(var1);
            var5.append(")?");
            if (!Intrinsics.areEqual(var5.toString(), var2)) {
               return var3;
            }
         }
      }

      var3 = true;
      return var3;
   }

   private final String escape(String var1) {
      return this.getTextFormat().escape(var1);
   }

   private final DescriptorRendererImpl getFunctionTypeAnnotationsRenderer() {
      return (DescriptorRendererImpl)this.functionTypeAnnotationsRenderer$delegate.getValue();
   }

   private final String gt() {
      return this.escape(">");
   }

   private final boolean hasModifiersOrAnnotations(KotlinType var1) {
      boolean var2;
      if (!FunctionTypesKt.isSuspendFunctionType(var1) && var1.getAnnotations().isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final Modality implicitModalityWithoutExtensions(MemberDescriptor var1) {
      Modality var5;
      if (var1 instanceof ClassDescriptor) {
         if (((ClassDescriptor)var1).getKind() == ClassKind.INTERFACE) {
            var5 = Modality.ABSTRACT;
         } else {
            var5 = Modality.FINAL;
         }

         return var5;
      } else {
         DeclarationDescriptor var2 = var1.getContainingDeclaration();
         ClassDescriptor var6;
         if (var2 instanceof ClassDescriptor) {
            var6 = (ClassDescriptor)var2;
         } else {
            var6 = null;
         }

         if (var6 == null) {
            return Modality.FINAL;
         } else if (!(var1 instanceof CallableMemberDescriptor)) {
            return Modality.FINAL;
         } else {
            CallableMemberDescriptor var3 = (CallableMemberDescriptor)var1;
            Collection var4 = var3.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(var4, "this.overriddenDescriptors");
            if (var4.isEmpty() ^ true && var6.getModality() != Modality.FINAL) {
               return Modality.OPEN;
            } else {
               if (var6.getKind() == ClassKind.INTERFACE && !Intrinsics.areEqual(var3.getVisibility(), DescriptorVisibilities.PRIVATE)) {
                  if (var3.getModality() == Modality.ABSTRACT) {
                     var5 = Modality.ABSTRACT;
                  } else {
                     var5 = Modality.OPEN;
                  }
               } else {
                  var5 = Modality.FINAL;
               }

               return var5;
            }
         }
      }
   }

   private final boolean isParameterName(AnnotationDescriptor var1) {
      return Intrinsics.areEqual(var1.getFqName(), StandardNames.FqNames.parameterName);
   }

   private final String lt() {
      return this.escape("<");
   }

   private final boolean overridesSomething(CallableMemberDescriptor var1) {
      return var1.getOverriddenDescriptors().isEmpty() ^ true;
   }

   private final void renderAbbreviatedTypeExpansion(StringBuilder var1, AbbreviatedType var2) {
      if (this.getTextFormat() == RenderingFormat.HTML) {
         var1.append("<font color=\"808080\"><i>");
      }

      var1.append(" /* = ");
      this.renderNormalizedTypeAsIs(var1, (KotlinType)var2.getExpandedType());
      var1.append(" */");
      if (this.getTextFormat() == RenderingFormat.HTML) {
         var1.append("</i></font>");
      }

   }

   private final void renderAccessorModifiers(PropertyAccessorDescriptor var1, StringBuilder var2) {
      this.renderMemberModifiers((MemberDescriptor)var1, var2);
   }

   private final void renderAdditionalModifiers(FunctionDescriptor var1, StringBuilder var2) {
      boolean var3;
      boolean var4;
      boolean var6;
      Collection var7;
      Iterable var8;
      Iterator var9;
      label68: {
         var4 = var1.isOperator();
         var6 = false;
         if (var4) {
            label58: {
               var7 = var1.getOverriddenDescriptors();
               Intrinsics.checkNotNullExpressionValue(var7, "functionDescriptor.overriddenDescriptors");
               var8 = (Iterable)var7;
               if (!((Collection)var8).isEmpty()) {
                  var9 = var8.iterator();

                  while(var9.hasNext()) {
                     if (((FunctionDescriptor)var9.next()).isOperator()) {
                        var3 = false;
                        break label58;
                     }
                  }
               }

               var3 = true;
            }

            if (var3 || this.getAlwaysRenderModifiers()) {
               var4 = true;
               break label68;
            }
         }

         var4 = false;
      }

      boolean var5 = var6;
      if (var1.isInfix()) {
         label66: {
            label38: {
               var7 = var1.getOverriddenDescriptors();
               Intrinsics.checkNotNullExpressionValue(var7, "functionDescriptor.overriddenDescriptors");
               var8 = (Iterable)var7;
               if (!((Collection)var8).isEmpty()) {
                  var9 = var8.iterator();

                  while(var9.hasNext()) {
                     if (((FunctionDescriptor)var9.next()).isInfix()) {
                        var3 = false;
                        break label38;
                     }
                  }
               }

               var3 = true;
            }

            if (!var3) {
               var5 = var6;
               if (!this.getAlwaysRenderModifiers()) {
                  break label66;
               }
            }

            var5 = true;
         }
      }

      this.renderModifier(var2, var1.isTailrec(), "tailrec");
      this.renderSuspendModifier(var1, var2);
      this.renderModifier(var2, var1.isInline(), "inline");
      this.renderModifier(var2, var5, "infix");
      this.renderModifier(var2, var4, "operator");
   }

   private final List<String> renderAndSortAnnotationArguments(AnnotationDescriptor var1) {
      Map var5 = var1.getAllValueArguments();
      boolean var2 = this.getRenderDefaultAnnotationArguments();
      Iterator var4 = null;
      ClassDescriptor var3;
      if (var2) {
         var3 = DescriptorUtilsKt.getAnnotationClass(var1);
      } else {
         var3 = null;
      }

      List var9 = var4;
      Collection var10;
      List var12;
      if (var3 != null) {
         ClassConstructorDescriptor var11 = var3.getUnsubstitutedPrimaryConstructor();
         var9 = var4;
         if (var11 != null) {
            var12 = var11.getValueParameters();
            var9 = var4;
            if (var12 != null) {
               Iterable var15 = (Iterable)var12;
               var10 = (Collection)(new ArrayList());
               var4 = var15.iterator();

               while(var4.hasNext()) {
                  Object var18 = var4.next();
                  if (((ValueParameterDescriptor)var18).declaresDefaultValue()) {
                     var10.add(var18);
                  }
               }

               var15 = (Iterable)((List)var10);
               var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
               Iterator var21 = var15.iterator();

               while(var21.hasNext()) {
                  var10.add(((ValueParameterDescriptor)var21.next()).getName());
               }

               var9 = (List)var10;
            }
         }
      }

      var12 = var9;
      if (var9 == null) {
         var12 = CollectionsKt.emptyList();
      }

      Iterable var14 = (Iterable)var12;
      var10 = (Collection)(new ArrayList());
      Iterator var6 = var14.iterator();

      Name var7;
      while(var6.hasNext()) {
         Object var17 = var6.next();
         var7 = (Name)var17;
         Intrinsics.checkNotNullExpressionValue(var7, "it");
         if (var5.containsKey(var7) ^ true) {
            var10.add(var17);
         }
      }

      var14 = (Iterable)((List)var10);
      var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10)));
      var6 = var14.iterator();

      while(var6.hasNext()) {
         var7 = (Name)var6.next();
         StringBuilder var22 = new StringBuilder();
         var22.append(var7.asString());
         var22.append(" = ...");
         var10.add(var22.toString());
      }

      List var23 = (List)var10;
      Iterable var13 = (Iterable)var5.entrySet();
      Collection var20 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var13, 10)));
      var6 = var13.iterator();

      while(var6.hasNext()) {
         Map.Entry var24 = (Map.Entry)var6.next();
         Name var16 = (Name)var24.getKey();
         ConstantValue var8 = (ConstantValue)var24.getValue();
         StringBuilder var25 = new StringBuilder();
         var25.append(var16.asString());
         var25.append(" = ");
         String var19;
         if (!var12.contains(var16)) {
            var19 = this.renderConstant(var8);
         } else {
            var19 = "...";
         }

         var25.append(var19);
         var20.add(var25.toString());
      }

      var9 = (List)var20;
      return CollectionsKt.sorted((Iterable)CollectionsKt.plus((Collection)var23, (Iterable)var9));
   }

   private final void renderAnnotations(StringBuilder var1, Annotated var2, AnnotationUseSiteTarget var3) {
      if (this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
         Set var4;
         if (var2 instanceof KotlinType) {
            var4 = this.getExcludedTypeAnnotationClasses();
         } else {
            var4 = this.getExcludedAnnotationClasses();
         }

         Function1 var5 = this.getAnnotationFilter();
         Iterator var7 = var2.getAnnotations().iterator();

         while(true) {
            AnnotationDescriptor var6;
            do {
               do {
                  do {
                     if (!var7.hasNext()) {
                        return;
                     }

                     var6 = (AnnotationDescriptor)var7.next();
                  } while(CollectionsKt.contains((Iterable)var4, var6.getFqName()));
               } while(this.isParameterName(var6));
            } while(var5 != null && !(Boolean)var5.invoke(var6));

            var1.append(this.renderAnnotation(var6, var3));
            if (this.getEachAnnotationOnNewLine()) {
               var1.append('\n');
               Intrinsics.checkNotNullExpressionValue(var1, "append('\\n')");
            } else {
               var1.append(" ");
            }
         }
      }
   }

   // $FF: synthetic method
   static void renderAnnotations$default(DescriptorRendererImpl var0, StringBuilder var1, Annotated var2, AnnotationUseSiteTarget var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var3 = null;
      }

      var0.renderAnnotations(var1, var2, var3);
   }

   private final void renderCapturedTypeParametersIfRequired(ClassifierDescriptorWithTypeParameters var1, StringBuilder var2) {
      List var3 = var1.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "classifier.declaredTypeParameters");
      List var4 = var1.getTypeConstructor().getParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "classifier.typeConstructor.parameters");
      if (this.getVerbose() && var1.isInner() && var4.size() > var3.size()) {
         var2.append(" /*captured type parameters: ");
         this.renderTypeParameterList(var2, var4.subList(var3.size(), var4.size()));
         var2.append("*/");
      }

   }

   private final void renderClass(ClassDescriptor var1, StringBuilder var2) {
      boolean var3;
      if (var1.getKind() == ClassKind.ENUM_ENTRY) {
         var3 = true;
      } else {
         var3 = false;
      }

      List var5;
      if (!this.getStartFromName()) {
         renderAnnotations$default(this, var2, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
         var5 = var1.getContextReceivers();
         Intrinsics.checkNotNullExpressionValue(var5, "klass.contextReceivers");
         this.renderContextReceivers(var5, var2);
         if (!var3) {
            DescriptorVisibility var8 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var8, "klass.visibility");
            this.renderVisibility(var8, var2);
         }

         if ((var1.getKind() != ClassKind.INTERFACE || var1.getModality() != Modality.ABSTRACT) && (!var1.getKind().isSingleton() || var1.getModality() != Modality.FINAL)) {
            Modality var9 = var1.getModality();
            Intrinsics.checkNotNullExpressionValue(var9, "klass.modality");
            this.renderModality(var9, var2, this.implicitModalityWithoutExtensions((MemberDescriptor)var1));
         }

         this.renderMemberModifiers((MemberDescriptor)var1, var2);
         boolean var4;
         if (this.getModifiers().contains(DescriptorRendererModifier.INNER) && var1.isInner()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "inner");
         if (this.getModifiers().contains(DescriptorRendererModifier.DATA) && var1.isData()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "data");
         if (this.getModifiers().contains(DescriptorRendererModifier.INLINE) && var1.isInline()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "inline");
         if (this.getModifiers().contains(DescriptorRendererModifier.VALUE) && var1.isValue()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "value");
         if (this.getModifiers().contains(DescriptorRendererModifier.FUN) && var1.isFun()) {
            var4 = true;
         } else {
            var4 = false;
         }

         this.renderModifier(var2, var4, "fun");
         this.renderClassKindPrefix(var1, var2);
      }

      DeclarationDescriptor var10 = (DeclarationDescriptor)var1;
      if (!DescriptorUtils.isCompanionObject(var10)) {
         if (!this.getStartFromName()) {
            this.renderSpaceIfNeeded(var2);
         }

         this.renderName(var10, var2, true);
      } else {
         this.renderCompanionObjectName(var10, var2);
      }

      if (!var3) {
         var5 = var1.getDeclaredTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "klass.declaredTypeParameters");
         this.renderTypeParameters(var5, var2, false);
         this.renderCapturedTypeParametersIfRequired((ClassifierDescriptorWithTypeParameters)var1, var2);
         if (!var1.getKind().isSingleton() && this.getClassWithPrimaryConstructor()) {
            ClassConstructorDescriptor var6 = var1.getUnsubstitutedPrimaryConstructor();
            if (var6 != null) {
               var2.append(" ");
               renderAnnotations$default(this, var2, (Annotated)var6, (AnnotationUseSiteTarget)null, 2, (Object)null);
               DescriptorVisibility var7 = var6.getVisibility();
               Intrinsics.checkNotNullExpressionValue(var7, "primaryConstructor.visibility");
               this.renderVisibility(var7, var2);
               var2.append(this.renderKeyword("constructor"));
               List var11 = var6.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var11, "primaryConstructor.valueParameters");
               this.renderValueParameters((Collection)var11, var6.hasSynthesizedParameterNames(), var2);
            }
         }

         this.renderSuperTypes(var1, var2);
         this.renderWhereSuffix(var5, var2);
      }
   }

   private final void renderClassKindPrefix(ClassDescriptor var1, StringBuilder var2) {
      var2.append(this.renderKeyword(DescriptorRenderer.Companion.getClassifierKindPrefix((ClassifierDescriptorWithTypeParameters)var1)));
   }

   private final void renderCompanionObjectName(DeclarationDescriptor var1, StringBuilder var2) {
      if (this.getRenderCompanionObjectName()) {
         if (this.getStartFromName()) {
            var2.append("companion object");
         }

         this.renderSpaceIfNeeded(var2);
         DeclarationDescriptor var3 = var1.getContainingDeclaration();
         if (var3 != null) {
            var2.append("of ");
            Name var5 = var3.getName();
            Intrinsics.checkNotNullExpressionValue(var5, "containingDeclaration.name");
            var2.append(this.renderName(var5, false));
         }
      }

      if (this.getVerbose() || !Intrinsics.areEqual(var1.getName(), SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT)) {
         if (!this.getStartFromName()) {
            this.renderSpaceIfNeeded(var2);
         }

         Name var4 = var1.getName();
         Intrinsics.checkNotNullExpressionValue(var4, "descriptor.name");
         var2.append(this.renderName(var4, true));
      }

   }

   private final String renderConstant(ConstantValue<?> var1) {
      String var5;
      if (var1 instanceof ArrayValue) {
         var5 = CollectionsKt.joinToString$default((Iterable)((ArrayValue)var1).getValue(), (CharSequence)", ", (CharSequence)"{", (CharSequence)"}", 0, (CharSequence)null, (Function1)(new Function1<ConstantValue<?>, CharSequence>(this) {
            final DescriptorRendererImpl this$0;

            {
               this.this$0 = var1;
            }

            public final CharSequence invoke(ConstantValue<?> var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return (CharSequence)this.this$0.renderConstant(var1);
            }
         }), 24, (Object)null);
      } else if (var1 instanceof AnnotationValue) {
         var5 = StringsKt.removePrefix(DescriptorRenderer.renderAnnotation$default((DescriptorRenderer)this, (AnnotationDescriptor)((AnnotationValue)var1).getValue(), (AnnotationUseSiteTarget)null, 2, (Object)null), (CharSequence)"@");
      } else if (var1 instanceof KClassValue) {
         KClassValue.Value var4 = (KClassValue.Value)((KClassValue)var1).getValue();
         if (var4 instanceof KClassValue.Value.LocalClass) {
            StringBuilder var6 = new StringBuilder();
            var6.append(((KClassValue.Value.LocalClass)var4).getType());
            var6.append("::class");
            var5 = var6.toString();
         } else {
            if (!(var4 instanceof KClassValue.Value.NormalClass)) {
               throw new NoWhenBranchMatchedException();
            }

            KClassValue.Value.NormalClass var7 = (KClassValue.Value.NormalClass)var4;
            var5 = var7.getClassId().asSingleFqName().asString();
            Intrinsics.checkNotNullExpressionValue(var5, "classValue.classId.asSingleFqName().asString()");
            int var3 = var7.getArrayDimensions();

            StringBuilder var8;
            for(int var2 = 0; var2 < var3; ++var2) {
               var8 = new StringBuilder();
               var8.append("kotlin.Array<");
               var8.append(var5);
               var8.append('>');
               var5 = var8.toString();
            }

            var8 = new StringBuilder();
            var8.append(var5);
            var8.append("::class");
            var5 = var8.toString();
         }
      } else {
         var5 = var1.toString();
      }

      return var5;
   }

   private final void renderConstructor(ConstructorDescriptor var1, StringBuilder var2) {
      boolean var3;
      label83: {
         renderAnnotations$default(this, var2, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
         if (this.options.getRenderDefaultVisibility() || var1.getConstructedClass().getModality() != Modality.SEALED) {
            DescriptorVisibility var4 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var4, "constructor.visibility");
            if (this.renderVisibility(var4, var2)) {
               var3 = true;
               break label83;
            }
         }

         var3 = false;
      }

      this.renderMemberKind((CallableMemberDescriptor)var1, var2);
      if (!this.getRenderConstructorKeyword() && var1.isPrimary() && !var3) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (var3) {
         var2.append(this.renderKeyword("constructor"));
      }

      ClassifierDescriptorWithTypeParameters var9 = var1.getContainingDeclaration();
      Intrinsics.checkNotNullExpressionValue(var9, "constructor.containingDeclaration");
      List var5;
      if (this.getSecondaryConstructorsAsPrimary()) {
         if (var3) {
            var2.append(" ");
         }

         this.renderName((DeclarationDescriptor)var9, var2, true);
         var5 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "constructor.typeParameters");
         this.renderTypeParameters(var5, var2, false);
      }

      var5 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var5, "constructor.valueParameters");
      this.renderValueParameters((Collection)var5, var1.hasSynthesizedParameterNames(), var2);
      if (this.getRenderConstructorDelegation() && !var1.isPrimary() && var9 instanceof ClassDescriptor) {
         ClassConstructorDescriptor var10 = ((ClassDescriptor)var9).getUnsubstitutedPrimaryConstructor();
         if (var10 != null) {
            List var11 = var10.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var11, "primaryConstructor.valueParameters");
            Iterable var13 = (Iterable)var11;
            Collection var12 = (Collection)(new ArrayList());
            Iterator var6 = var13.iterator();

            while(var6.hasNext()) {
               Object var14 = var6.next();
               ValueParameterDescriptor var7 = (ValueParameterDescriptor)var14;
               if (!var7.declaresDefaultValue() && var7.getVarargElementType() == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var12.add(var14);
               }
            }

            var11 = (List)var12;
            if (((Collection)var11).isEmpty() ^ true) {
               var2.append(" : ");
               var2.append(this.renderKeyword("this"));
               var2.append(CollectionsKt.joinToString$default((Iterable)var11, (CharSequence)", ", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null.INSTANCE, 24, (Object)null));
            }
         }
      }

      if (this.getSecondaryConstructorsAsPrimary()) {
         List var8 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var8, "constructor.typeParameters");
         this.renderWhereSuffix(var8, var2);
      }

   }

   private final void renderContextReceivers(List<? extends ReceiverParameterDescriptor> var1, StringBuilder var2) {
      if (((Collection)var1).isEmpty() ^ true) {
         var2.append("context(");
         Iterator var4 = var1.iterator();

         for(int var3 = 0; var4.hasNext(); ++var3) {
            ReceiverParameterDescriptor var5 = (ReceiverParameterDescriptor)var4.next();
            this.renderAnnotations(var2, (Annotated)var5, AnnotationUseSiteTarget.RECEIVER);
            KotlinType var6 = var5.getType();
            Intrinsics.checkNotNullExpressionValue(var6, "contextReceiver.type");
            var2.append(this.renderForReceiver(var6));
            if (var3 == CollectionsKt.getLastIndex(var1)) {
               var2.append(") ");
            } else {
               var2.append(", ");
            }
         }
      }

   }

   private final void renderDefaultType(StringBuilder var1, KotlinType var2) {
      renderAnnotations$default(this, var1, (Annotated)var2, (AnnotationUseSiteTarget)null, 2, (Object)null);
      boolean var3 = var2 instanceof DefinitelyNotNullType;
      SimpleType var5 = null;
      DefinitelyNotNullType var4;
      if (var3) {
         var4 = (DefinitelyNotNullType)var2;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         var5 = var4.getOriginal();
      }

      if (KotlinTypeKt.isError(var2)) {
         if (TypeUtilsKt.isUnresolvedType(var2) && this.getPresentableUnresolvedTypes()) {
            var1.append(((ErrorType)var2).getDebugMessage());
         } else if (var2 instanceof ErrorType && !this.getInformativeErrorType()) {
            var1.append(((ErrorType)var2).getDebugMessage());
         } else {
            var1.append(var2.getConstructor().toString());
         }

         var1.append(this.renderTypeArguments(var2.getArguments()));
      } else if (var2 instanceof StubTypeForBuilderInference) {
         var1.append(((StubTypeForBuilderInference)var2).getOriginalTypeVariable().toString());
      } else if (var5 instanceof StubTypeForBuilderInference) {
         var1.append(((StubTypeForBuilderInference)var5).getOriginalTypeVariable().toString());
      } else {
         renderTypeConstructorAndArguments$default(this, var1, var2, (TypeConstructor)null, 2, (Object)null);
      }

      if (var2.isMarkedNullable()) {
         var1.append("?");
      }

      if (SpecialTypesKt.isDefinitelyNotNullType(var2)) {
         var1.append(" & Any");
      }

   }

   private final String renderError(String var1) {
      RenderingFormat var3 = this.getTextFormat();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var4 = var1;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("<font color=red><b>");
         var5.append(var1);
         var5.append("</b></font>");
         var4 = var5.toString();
      }

      return var4;
   }

   private final String renderForReceiver(KotlinType var1) {
      String var3 = this.renderType(var1);
      String var2 = var3;
      if (this.shouldRenderAsPrettyFunctionType(var1)) {
         var2 = var3;
         if (!TypeUtils.isNullableType(var1)) {
            StringBuilder var4 = new StringBuilder();
            var4.append('(');
            var4.append(var3);
            var4.append(')');
            var2 = var4.toString();
         }
      }

      return var2;
   }

   private final String renderFqName(List<Name> var1) {
      return this.escape(RenderingUtilsKt.renderFqName(var1));
   }

   private final void renderFunction(FunctionDescriptor var1, StringBuilder var2) {
      List var3;
      if (!this.getStartFromName()) {
         if (!this.getStartFromDeclarationKeyword()) {
            renderAnnotations$default(this, var2, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
            var3 = var1.getContextReceiverParameters();
            Intrinsics.checkNotNullExpressionValue(var3, "function.contextReceiverParameters");
            this.renderContextReceivers(var3, var2);
            DescriptorVisibility var5 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var5, "function.visibility");
            this.renderVisibility(var5, var2);
            CallableMemberDescriptor var6 = (CallableMemberDescriptor)var1;
            this.renderModalityForCallable(var6, var2);
            if (this.getIncludeAdditionalModifiers()) {
               this.renderMemberModifiers((MemberDescriptor)var1, var2);
            }

            this.renderOverride(var6, var2);
            if (this.getIncludeAdditionalModifiers()) {
               this.renderAdditionalModifiers(var1, var2);
            } else {
               this.renderSuspendModifier(var1, var2);
            }

            this.renderMemberKind(var6, var2);
            if (this.getVerbose()) {
               if (var1.isHiddenToOvercomeSignatureClash()) {
                  var2.append("/*isHiddenToOvercomeSignatureClash*/ ");
               }

               if (var1.isHiddenForResolutionEverywhereBesideSupercalls()) {
                  var2.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
               }
            }
         }

         var2.append(this.renderKeyword("fun"));
         var2.append(" ");
         var3 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var3, "function.typeParameters");
         this.renderTypeParameters(var3, var2, true);
         this.renderReceiver((CallableDescriptor)var1, var2);
      }

      this.renderName((DeclarationDescriptor)var1, var2, true);
      var3 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "function.valueParameters");
      this.renderValueParameters((Collection)var3, var1.hasSynthesizedParameterNames(), var2);
      this.renderReceiverAfterName((CallableDescriptor)var1, var2);
      KotlinType var7 = var1.getReturnType();
      if (!this.getWithoutReturnType() && (this.getUnitReturnType() || var7 == null || !KotlinBuiltIns.isUnit(var7))) {
         var2.append(": ");
         String var8;
         if (var7 == null) {
            var8 = "[NULL]";
         } else {
            var8 = this.renderType(var7);
         }

         var2.append(var8);
      }

      List var4 = var1.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "function.typeParameters");
      this.renderWhereSuffix(var4, var2);
   }

   private final void renderFunctionType(StringBuilder var1, KotlinType var2) {
      int var5 = var1.length();
      renderAnnotations$default(this.getFunctionTypeAnnotationsRenderer(), var1, (Annotated)var2, (AnnotationUseSiteTarget)null, 2, (Object)null);
      boolean var4;
      if (var1.length() != var5) {
         var4 = true;
      } else {
         var4 = false;
      }

      KotlinType var8 = FunctionTypesKt.getReceiverTypeFromFunctionType(var2);
      List var9 = FunctionTypesKt.getContextReceiverTypesFromFunctionType(var2);
      Iterator var10;
      if (((Collection)var9).isEmpty() ^ true) {
         var1.append("context(");
         var10 = var9.subList(0, CollectionsKt.getLastIndex(var9)).iterator();

         while(var10.hasNext()) {
            this.renderNormalizedType(var1, (KotlinType)var10.next());
            var1.append(", ");
         }

         this.renderNormalizedType(var1, (KotlinType)CollectionsKt.last(var9));
         var1.append(") ");
      }

      boolean var6 = FunctionTypesKt.isSuspendFunctionType(var2);
      boolean var7 = var2.isMarkedNullable();
      boolean var3;
      if (var7 || var4 && var8 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (var6) {
            var1.insert(var5, '(');
         } else {
            if (var4) {
               CharSequence var13 = (CharSequence)var1;
               CharsKt.isWhitespace(StringsKt.last(var13));
               if (var1.charAt(StringsKt.getLastIndex(var13) - 1) != ')') {
                  var1.insert(StringsKt.getLastIndex(var13), "()");
               }
            }

            var1.append("(");
         }
      }

      this.renderModifier(var1, var6, "suspend");
      if (var8 != null) {
         if ((!this.shouldRenderAsPrettyFunctionType(var8) || var8.isMarkedNullable()) && !this.hasModifiersOrAnnotations(var8)) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (var4) {
            var1.append("(");
         }

         this.renderNormalizedType(var1, var8);
         if (var4) {
            var1.append(")");
         }

         var1.append(".");
      }

      var1.append("(");
      if (FunctionTypesKt.isBuiltinExtensionFunctionalType(var2) && var2.getArguments().size() <= 1) {
         var1.append("???");
      } else {
         var10 = FunctionTypesKt.getValueParameterTypesFromFunctionType(var2).iterator();

         for(int var11 = 0; var10.hasNext(); ++var11) {
            TypeProjection var14 = (TypeProjection)var10.next();
            if (var11 > 0) {
               var1.append(", ");
            }

            Name var12;
            if (this.getParameterNamesInFunctionalTypes()) {
               var8 = var14.getType();
               Intrinsics.checkNotNullExpressionValue(var8, "typeProjection.type");
               var12 = FunctionTypesKt.extractParameterNameFromFunctionTypeArgument(var8);
            } else {
               var12 = null;
            }

            if (var12 != null) {
               var1.append(this.renderName(var12, false));
               var1.append(": ");
            }

            var1.append(this.renderTypeProjection(var14));
         }
      }

      var1.append(") ");
      var1.append(this.arrow());
      var1.append(" ");
      this.renderNormalizedType(var1, FunctionTypesKt.getReturnTypeFromFunctionType(var2));
      if (var3) {
         var1.append(")");
      }

      if (var7) {
         var1.append("?");
      }

   }

   private final void renderInitializer(VariableDescriptor var1, StringBuilder var2) {
      if (this.getIncludePropertyConstant()) {
         ConstantValue var3 = var1.getCompileTimeInitializer();
         if (var3 != null) {
            var2.append(" = ");
            var2.append(this.escape(this.renderConstant(var3)));
         }
      }

   }

   private final String renderKeyword(String var1) {
      RenderingFormat var3 = this.getTextFormat();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var4 = var1;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         if (this.getBoldOnlyForNamesInHtml()) {
            var4 = var1;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("<b>");
            var5.append(var1);
            var5.append("</b>");
            var4 = var5.toString();
         }
      }

      return var4;
   }

   private final void renderMemberKind(CallableMemberDescriptor var1, StringBuilder var2) {
      if (this.getModifiers().contains(DescriptorRendererModifier.MEMBER_KIND)) {
         if (this.getVerbose() && var1.getKind() != CallableMemberDescriptor.Kind.DECLARATION) {
            var2.append("/*");
            var2.append(CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(var1.getKind().name()));
            var2.append("*/ ");
         }

      }
   }

   private final void renderMemberModifiers(MemberDescriptor var1, StringBuilder var2) {
      this.renderModifier(var2, var1.isExternal(), "external");
      boolean var3 = this.getModifiers().contains(DescriptorRendererModifier.EXPECT);
      boolean var4 = true;
      if (var3 && var1.isExpect()) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.renderModifier(var2, var3, "expect");
      if (this.getModifiers().contains(DescriptorRendererModifier.ACTUAL) && var1.isActual()) {
         var3 = var4;
      } else {
         var3 = false;
      }

      this.renderModifier(var2, var3, "actual");
   }

   private final void renderModality(Modality var1, StringBuilder var2, Modality var3) {
      if (this.getRenderDefaultModality() || var1 != var3) {
         this.renderModifier(var2, this.getModifiers().contains(DescriptorRendererModifier.MODALITY), CapitalizeDecapitalizeKt.toLowerCaseAsciiOnly(var1.name()));
      }
   }

   private final void renderModalityForCallable(CallableMemberDescriptor var1, StringBuilder var2) {
      if (!DescriptorUtils.isTopLevelDeclaration((DeclarationDescriptor)var1) || var1.getModality() != Modality.FINAL) {
         if (this.getOverrideRenderingPolicy() == OverrideRenderingPolicy.RENDER_OVERRIDE && var1.getModality() == Modality.OPEN && this.overridesSomething(var1)) {
            return;
         }

         Modality var3 = var1.getModality();
         Intrinsics.checkNotNullExpressionValue(var3, "callable.modality");
         this.renderModality(var3, var2, this.implicitModalityWithoutExtensions((MemberDescriptor)var1));
      }

   }

   private final void renderModifier(StringBuilder var1, boolean var2, String var3) {
      if (var2) {
         var1.append(this.renderKeyword(var3));
         var1.append(" ");
      }

   }

   private final void renderName(DeclarationDescriptor var1, StringBuilder var2, boolean var3) {
      Name var4 = var1.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "descriptor.name");
      var2.append(this.renderName(var4, var3));
   }

   private final void renderNormalizedType(StringBuilder var1, KotlinType var2) {
      UnwrappedType var3 = var2.unwrap();
      AbbreviatedType var4;
      if (var3 instanceof AbbreviatedType) {
         var4 = (AbbreviatedType)var3;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         if (this.getRenderTypeExpansions()) {
            this.renderNormalizedTypeAsIs(var1, (KotlinType)var4.getExpandedType());
         } else {
            this.renderNormalizedTypeAsIs(var1, (KotlinType)var4.getAbbreviation());
            if (this.getRenderUnabbreviatedType()) {
               this.renderAbbreviatedTypeExpansion(var1, var4);
            }
         }

      } else {
         this.renderNormalizedTypeAsIs(var1, var2);
      }
   }

   private final void renderNormalizedTypeAsIs(StringBuilder var1, KotlinType var2) {
      if (var2 instanceof WrappedType && this.getDebugMode() && !((WrappedType)var2).isComputed()) {
         var1.append("<Not computed yet>");
      } else {
         UnwrappedType var3 = var2.unwrap();
         if (var3 instanceof FlexibleType) {
            var1.append(((FlexibleType)var3).render((DescriptorRenderer)this, (DescriptorRendererOptions)this));
         } else if (var3 instanceof SimpleType) {
            this.renderSimpleType(var1, (SimpleType)var3);
         }

      }
   }

   private final void renderOverride(CallableMemberDescriptor var1, StringBuilder var2) {
      if (this.getModifiers().contains(DescriptorRendererModifier.OVERRIDE)) {
         if (this.overridesSomething(var1) && this.getOverrideRenderingPolicy() != OverrideRenderingPolicy.RENDER_OPEN) {
            this.renderModifier(var2, true, "override");
            if (this.getVerbose()) {
               var2.append("/*");
               var2.append(var1.getOverriddenDescriptors().size());
               var2.append("*/ ");
            }
         }

      }
   }

   private final void renderPackageFragment(PackageFragmentDescriptor var1, StringBuilder var2) {
      this.renderPackageHeader(var1.getFqName(), "package-fragment", var2);
      if (this.getDebugMode()) {
         var2.append(" in ");
         this.renderName((DeclarationDescriptor)var1.getContainingDeclaration(), var2, false);
      }

   }

   private final void renderPackageHeader(FqName var1, String var2, StringBuilder var3) {
      var3.append(this.renderKeyword(var2));
      FqNameUnsafe var5 = var1.toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var5, "fqName.toUnsafe()");
      String var6 = this.renderFqName(var5);
      boolean var4;
      if (((CharSequence)var6).length() > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var3.append(" ");
         var3.append(var6);
      }

   }

   private final void renderPackageView(PackageViewDescriptor var1, StringBuilder var2) {
      this.renderPackageHeader(var1.getFqName(), "package", var2);
      if (this.getDebugMode()) {
         var2.append(" in context of ");
         this.renderName((DeclarationDescriptor)var1.getModule(), var2, false);
      }

   }

   private final void renderPossiblyInnerType(StringBuilder var1, PossiblyInnerType var2) {
      label11: {
         PossiblyInnerType var3 = var2.getOuterType();
         if (var3 != null) {
            this.renderPossiblyInnerType(var1, var3);
            var1.append('.');
            Name var4 = var2.getClassifierDescriptor().getName();
            Intrinsics.checkNotNullExpressionValue(var4, "possiblyInnerType.classifierDescriptor.name");
            var1.append(this.renderName(var4, false));
            if (var1 != null) {
               break label11;
            }
         }

         TypeConstructor var5 = var2.getClassifierDescriptor().getTypeConstructor();
         Intrinsics.checkNotNullExpressionValue(var5, "possiblyInnerType.classi…escriptor.typeConstructor");
         var1.append(this.renderTypeConstructor(var5));
      }

      var1.append(this.renderTypeArguments(var2.getArguments()));
   }

   private final void renderProperty(PropertyDescriptor var1, StringBuilder var2) {
      if (!this.getStartFromName()) {
         List var5;
         if (!this.getStartFromDeclarationKeyword()) {
            this.renderPropertyAnnotations(var1, var2);
            var5 = var1.getContextReceiverParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "property.contextReceiverParameters");
            this.renderContextReceivers(var5, var2);
            DescriptorVisibility var7 = var1.getVisibility();
            Intrinsics.checkNotNullExpressionValue(var7, "property.visibility");
            this.renderVisibility(var7, var2);
            boolean var3 = this.getModifiers().contains(DescriptorRendererModifier.CONST);
            boolean var4 = false;
            if (var3 && var1.isConst()) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.renderModifier(var2, var3, "const");
            this.renderMemberModifiers((MemberDescriptor)var1, var2);
            CallableMemberDescriptor var8 = (CallableMemberDescriptor)var1;
            this.renderModalityForCallable(var8, var2);
            this.renderOverride(var8, var2);
            var3 = var4;
            if (this.getModifiers().contains(DescriptorRendererModifier.LATEINIT)) {
               var3 = var4;
               if (var1.isLateInit()) {
                  var3 = true;
               }
            }

            this.renderModifier(var2, var3, "lateinit");
            this.renderMemberKind(var8, var2);
         }

         renderValVarPrefix$default(this, (VariableDescriptor)var1, var2, false, 4, (Object)null);
         var5 = var1.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var5, "property.typeParameters");
         this.renderTypeParameters(var5, var2, true);
         this.renderReceiver((CallableDescriptor)var1, var2);
      }

      this.renderName((DeclarationDescriptor)var1, var2, true);
      var2.append(": ");
      KotlinType var9 = var1.getType();
      Intrinsics.checkNotNullExpressionValue(var9, "property.type");
      var2.append(this.renderType(var9));
      this.renderReceiverAfterName((CallableDescriptor)var1, var2);
      this.renderInitializer((VariableDescriptor)var1, var2);
      List var6 = var1.getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var6, "property.typeParameters");
      this.renderWhereSuffix(var6, var2);
   }

   private final void renderPropertyAnnotations(PropertyDescriptor var1, StringBuilder var2) {
      if (this.getModifiers().contains(DescriptorRendererModifier.ANNOTATIONS)) {
         renderAnnotations$default(this, var2, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
         FieldDescriptor var3 = var1.getBackingField();
         if (var3 != null) {
            this.renderAnnotations(var2, (Annotated)var3, AnnotationUseSiteTarget.FIELD);
         }

         var3 = var1.getDelegateField();
         if (var3 != null) {
            this.renderAnnotations(var2, (Annotated)var3, AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD);
         }

         if (this.getPropertyAccessorRenderingPolicy() == PropertyAccessorRenderingPolicy.NONE) {
            PropertyGetterDescriptor var7 = var1.getGetter();
            if (var7 != null) {
               this.renderAnnotations(var2, (Annotated)var7, AnnotationUseSiteTarget.PROPERTY_GETTER);
            }

            PropertySetterDescriptor var4 = var1.getSetter();
            if (var4 != null) {
               this.renderAnnotations(var2, (Annotated)var4, AnnotationUseSiteTarget.PROPERTY_SETTER);
               List var5 = var4.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var5, "setter.valueParameters");
               ValueParameterDescriptor var6 = (ValueParameterDescriptor)CollectionsKt.single(var5);
               Intrinsics.checkNotNullExpressionValue(var6, "it");
               this.renderAnnotations(var2, (Annotated)var6, AnnotationUseSiteTarget.SETTER_PARAMETER);
            }
         }

      }
   }

   private final void renderReceiver(CallableDescriptor var1, StringBuilder var2) {
      ReceiverParameterDescriptor var3 = var1.getExtensionReceiverParameter();
      if (var3 != null) {
         this.renderAnnotations(var2, (Annotated)var3, AnnotationUseSiteTarget.RECEIVER);
         KotlinType var4 = var3.getType();
         Intrinsics.checkNotNullExpressionValue(var4, "receiver.type");
         var2.append(this.renderForReceiver(var4));
         var2.append(".");
      }

   }

   private final void renderReceiverAfterName(CallableDescriptor var1, StringBuilder var2) {
      if (this.getReceiverAfterName()) {
         ReceiverParameterDescriptor var3 = var1.getExtensionReceiverParameter();
         if (var3 != null) {
            var2.append(" on ");
            KotlinType var4 = var3.getType();
            Intrinsics.checkNotNullExpressionValue(var4, "receiver.type");
            var2.append(this.renderType(var4));
         }

      }
   }

   private final void renderSimpleType(StringBuilder var1, SimpleType var2) {
      if (!Intrinsics.areEqual(var2, TypeUtils.CANNOT_INFER_FUNCTION_PARAM_TYPE)) {
         KotlinType var3 = (KotlinType)var2;
         if (!TypeUtils.isDontCarePlaceholder(var3)) {
            if (ErrorUtils.isUninferredTypeVariable(var3)) {
               if (this.getUninferredTypeParameterAsName()) {
                  TypeConstructor var4 = var2.getConstructor();
                  Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
                  var1.append(this.renderError(((ErrorTypeConstructor)var4).getParam(0)));
               } else {
                  var1.append("???");
               }

               return;
            }

            if (KotlinTypeKt.isError(var3)) {
               this.renderDefaultType(var1, var3);
               return;
            }

            if (this.shouldRenderAsPrettyFunctionType(var3)) {
               this.renderFunctionType(var1, var3);
            } else {
               this.renderDefaultType(var1, var3);
            }

            return;
         }
      }

      var1.append("???");
   }

   private final void renderSpaceIfNeeded(StringBuilder var1) {
      int var2 = var1.length();
      if (var2 == 0 || var1.charAt(var2 - 1) != ' ') {
         var1.append(' ');
      }

   }

   private final void renderSuperTypes(ClassDescriptor var1, StringBuilder var2) {
      if (!this.getWithoutSuperTypes()) {
         if (!KotlinBuiltIns.isNothing((KotlinType)var1.getDefaultType())) {
            Collection var3 = var1.getTypeConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var3, "klass.typeConstructor.supertypes");
            if (!var3.isEmpty() && (var3.size() != 1 || !KotlinBuiltIns.isAnyOrNullableAny((KotlinType)var3.iterator().next()))) {
               this.renderSpaceIfNeeded(var2);
               var2.append(": ");
               CollectionsKt.joinTo$default((Iterable)var3, (Appendable)var2, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)(new Function1<KotlinType, CharSequence>(this) {
                  final DescriptorRendererImpl this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final CharSequence invoke(KotlinType var1) {
                     DescriptorRendererImpl var2 = this.this$0;
                     Intrinsics.checkNotNullExpressionValue(var1, "it");
                     return (CharSequence)var2.renderType(var1);
                  }
               }), 60, (Object)null);
            }

         }
      }
   }

   private final void renderSuspendModifier(FunctionDescriptor var1, StringBuilder var2) {
      this.renderModifier(var2, var1.isSuspend(), "suspend");
   }

   private final void renderTypeAlias(TypeAliasDescriptor var1, StringBuilder var2) {
      renderAnnotations$default(this, var2, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
      DescriptorVisibility var3 = var1.getVisibility();
      Intrinsics.checkNotNullExpressionValue(var3, "typeAlias.visibility");
      this.renderVisibility(var3, var2);
      this.renderMemberModifiers((MemberDescriptor)var1, var2);
      var2.append(this.renderKeyword("typealias"));
      var2.append(" ");
      this.renderName((DeclarationDescriptor)var1, var2, true);
      List var4 = var1.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var4, "typeAlias.declaredTypeParameters");
      this.renderTypeParameters(var4, var2, false);
      this.renderCapturedTypeParametersIfRequired((ClassifierDescriptorWithTypeParameters)var1, var2);
      var2.append(" = ");
      var2.append(this.renderType((KotlinType)var1.getUnderlyingType()));
   }

   private final void renderTypeConstructorAndArguments(StringBuilder var1, KotlinType var2, TypeConstructor var3) {
      PossiblyInnerType var4 = TypeParameterUtilsKt.buildPossiblyInnerType(var2);
      if (var4 == null) {
         var1.append(this.renderTypeConstructor(var3));
         var1.append(this.renderTypeArguments(var2.getArguments()));
      } else {
         this.renderPossiblyInnerType(var1, var4);
      }
   }

   // $FF: synthetic method
   static void renderTypeConstructorAndArguments$default(DescriptorRendererImpl var0, StringBuilder var1, KotlinType var2, TypeConstructor var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var3 = var2.getConstructor();
      }

      var0.renderTypeConstructorAndArguments(var1, var2, var3);
   }

   private final void renderTypeParameter(TypeParameterDescriptor var1, StringBuilder var2, boolean var3) {
      if (var3) {
         var2.append(this.lt());
      }

      if (this.getVerbose()) {
         var2.append("/*");
         var2.append(var1.getIndex());
         var2.append("*/ ");
      }

      this.renderModifier(var2, var1.isReified(), "reified");
      String var7 = var1.getVariance().getLabel();
      int var5 = ((CharSequence)var7).length();
      boolean var4 = true;
      boolean var6;
      if (var5 > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.renderModifier(var2, var6, var7);
      renderAnnotations$default(this, var2, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
      this.renderName((DeclarationDescriptor)var1, var2, var3);
      var5 = var1.getUpperBounds().size();
      if ((var5 <= 1 || var3) && var5 != 1) {
         if (var3) {
            Iterator var9 = var1.getUpperBounds().iterator();

            while(var9.hasNext()) {
               KotlinType var10 = (KotlinType)var9.next();
               if (!KotlinBuiltIns.isDefaultBound(var10)) {
                  if (var4) {
                     var2.append(" : ");
                  } else {
                     var2.append(" & ");
                  }

                  Intrinsics.checkNotNullExpressionValue(var10, "upperBound");
                  var2.append(this.renderType(var10));
                  var4 = false;
               }
            }
         }
      } else {
         KotlinType var8 = (KotlinType)var1.getUpperBounds().iterator().next();
         if (!KotlinBuiltIns.isDefaultBound(var8)) {
            var2.append(" : ");
            Intrinsics.checkNotNullExpressionValue(var8, "upperBound");
            var2.append(this.renderType(var8));
         }
      }

      if (var3) {
         var2.append(this.gt());
      }

   }

   private final void renderTypeParameterList(StringBuilder var1, List<? extends TypeParameterDescriptor> var2) {
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         this.renderTypeParameter((TypeParameterDescriptor)var3.next(), var1, false);
         if (var3.hasNext()) {
            var1.append(", ");
         }
      }

   }

   private final void renderTypeParameters(List<? extends TypeParameterDescriptor> var1, StringBuilder var2, boolean var3) {
      if (!this.getWithoutTypeParameters()) {
         if (((Collection)var1).isEmpty() ^ true) {
            var2.append(this.lt());
            this.renderTypeParameterList(var2, var1);
            var2.append(this.gt());
            if (var3) {
               var2.append(" ");
            }
         }

      }
   }

   private final void renderValVarPrefix(VariableDescriptor var1, StringBuilder var2, boolean var3) {
      if (var3 || !(var1 instanceof ValueParameterDescriptor)) {
         String var4;
         if (var1.isVar()) {
            var4 = "var";
         } else {
            var4 = "val";
         }

         var2.append(this.renderKeyword(var4));
         var2.append(" ");
      }

   }

   // $FF: synthetic method
   static void renderValVarPrefix$default(DescriptorRendererImpl var0, VariableDescriptor var1, StringBuilder var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      var0.renderValVarPrefix(var1, var2, var3);
   }

   private final void renderValueParameter(ValueParameterDescriptor var1, boolean var2, StringBuilder var3, boolean var4) {
      if (var4) {
         var3.append(this.renderKeyword("value-parameter"));
         var3.append(" ");
      }

      if (this.getVerbose()) {
         var3.append("/*");
         var3.append(var1.getIndex());
         var3.append("*/ ");
      }

      boolean var5;
      boolean var6;
      boolean var7;
      label53: {
         renderAnnotations$default(this, var3, (Annotated)var1, (AnnotationUseSiteTarget)null, 2, (Object)null);
         this.renderModifier(var3, var1.isCrossinline(), "crossinline");
         this.renderModifier(var3, var1.isNoinline(), "noinline");
         var7 = this.getRenderPrimaryConstructorParametersAsProperties();
         var6 = true;
         if (var7) {
            CallableDescriptor var8 = var1.getContainingDeclaration();
            ClassConstructorDescriptor var10;
            if (var8 instanceof ClassConstructorDescriptor) {
               var10 = (ClassConstructorDescriptor)var8;
            } else {
               var10 = null;
            }

            if (var10 != null && var10.isPrimary()) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5) {
               var7 = true;
               break label53;
            }
         }

         var7 = false;
      }

      if (var7) {
         this.renderModifier(var3, this.getActualPropertiesInPrimaryConstructor(), "actual");
      }

      label41: {
         this.renderVariable((VariableDescriptor)var1, var2, var3, var4, var7);
         if (this.getDefaultParameterValueRenderer() != null) {
            if (this.getDebugMode()) {
               var2 = var1.declaresDefaultValue();
            } else {
               var2 = DescriptorUtilsKt.declaresOrInheritsDefaultValue(var1);
            }

            if (var2) {
               var5 = var6;
               break label41;
            }
         }

         var5 = false;
      }

      if (var5) {
         StringBuilder var11 = new StringBuilder();
         var11.append(" = ");
         Function1 var9 = this.getDefaultParameterValueRenderer();
         Intrinsics.checkNotNull(var9);
         var11.append((String)var9.invoke(var1));
         var3.append(var11.toString());
      }

   }

   private final void renderValueParameters(Collection<? extends ValueParameterDescriptor> var1, boolean var2, StringBuilder var3) {
      var2 = this.shouldRenderParameterNames(var2);
      int var5 = var1.size();
      this.getValueParametersHandler().appendBeforeValueParameters(var5, var3);
      Iterator var6 = var1.iterator();

      for(int var4 = 0; var6.hasNext(); ++var4) {
         ValueParameterDescriptor var7 = (ValueParameterDescriptor)var6.next();
         this.getValueParametersHandler().appendBeforeValueParameter(var7, var4, var5, var3);
         this.renderValueParameter(var7, var2, var3, false);
         this.getValueParametersHandler().appendAfterValueParameter(var7, var4, var5, var3);
      }

      this.getValueParametersHandler().appendAfterValueParameters(var5, var3);
   }

   private final void renderVariable(VariableDescriptor var1, boolean var2, StringBuilder var3, boolean var4, boolean var5) {
      KotlinType var9 = var1.getType();
      Intrinsics.checkNotNullExpressionValue(var9, "variable.type");
      boolean var6 = var1 instanceof ValueParameterDescriptor;
      KotlinType var7 = null;
      ValueParameterDescriptor var8;
      if (var6) {
         var8 = (ValueParameterDescriptor)var1;
      } else {
         var8 = null;
      }

      if (var8 != null) {
         var7 = var8.getVarargElementType();
      }

      KotlinType var10;
      if (var7 == null) {
         var10 = var9;
      } else {
         var10 = var7;
      }

      if (var7 != null) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.renderModifier(var3, var6, "vararg");
      if (var5 || var4 && !this.getStartFromName()) {
         this.renderValVarPrefix(var1, var3, var5);
      }

      if (var2) {
         this.renderName((DeclarationDescriptor)var1, var3, var4);
         var3.append(": ");
      }

      var3.append(this.renderType(var10));
      this.renderInitializer(var1, var3);
      if (this.getVerbose() && var7 != null) {
         var3.append(" /*");
         var3.append(this.renderType(var9));
         var3.append("*/");
      }

   }

   private final boolean renderVisibility(DescriptorVisibility var1, StringBuilder var2) {
      if (!this.getModifiers().contains(DescriptorRendererModifier.VISIBILITY)) {
         return false;
      } else {
         DescriptorVisibility var3 = var1;
         if (this.getNormalizedVisibilities()) {
            var3 = var1.normalize();
         }

         if (!this.getRenderDefaultVisibility() && Intrinsics.areEqual(var3, DescriptorVisibilities.DEFAULT_VISIBILITY)) {
            return false;
         } else {
            var2.append(this.renderKeyword(var3.getInternalDisplayName()));
            var2.append(" ");
            return true;
         }
      }
   }

   private final void renderWhereSuffix(List<? extends TypeParameterDescriptor> var1, StringBuilder var2) {
      if (!this.getWithoutTypeParameters()) {
         ArrayList var3 = new ArrayList(0);

         Collection var11;
         for(Iterator var10 = var1.iterator(); var10.hasNext(); var11 = (Collection)var3) {
            TypeParameterDescriptor var4 = (TypeParameterDescriptor)var10.next();
            List var5 = var4.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(var5, "typeParameter.upperBounds");
            Iterator var12 = ((Iterable)CollectionsKt.drop((Iterable)var5, 1)).iterator();

            while(var12.hasNext()) {
               Object var7 = var12.next();
               Collection var6 = (Collection)var3;
               KotlinType var9 = (KotlinType)var7;
               StringBuilder var8 = new StringBuilder();
               Name var13 = var4.getName();
               Intrinsics.checkNotNullExpressionValue(var13, "typeParameter.name");
               var8.append(this.renderName(var13, false));
               var8.append(" : ");
               Intrinsics.checkNotNullExpressionValue(var9, "it");
               var8.append(this.renderType(var9));
               var6.add(var8.toString());
            }
         }

         if (((Collection)var3).isEmpty() ^ true) {
            var2.append(" ");
            var2.append(this.renderKeyword("where"));
            var2.append(" ");
            CollectionsKt.joinTo$default((Iterable)var3, (Appendable)var2, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 124, (Object)null);
         }

      }
   }

   private final String replacePrefixes(String var1, String var2, String var3, String var4, String var5) {
      if (StringsKt.startsWith$default(var1, var2, false, 2, (Object)null) && StringsKt.startsWith$default(var3, var4, false, 2, (Object)null)) {
         var1 = var1.substring(var2.length());
         Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
         var2 = var3.substring(var4.length());
         Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).substring(startIndex)");
         StringBuilder var7 = new StringBuilder();
         var7.append(var5);
         var7.append(var1);
         var3 = var7.toString();
         if (Intrinsics.areEqual(var1, var2)) {
            return var3;
         }

         if (this.differsOnlyInNullability(var1, var2)) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var3);
            var6.append('!');
            return var6.toString();
         }
      }

      return null;
   }

   private final boolean shouldRenderAsPrettyFunctionType(KotlinType var1) {
      boolean var5 = FunctionTypesKt.isBuiltinFunctionalType(var1);
      boolean var4 = false;
      boolean var3 = var4;
      if (var5) {
         boolean var2;
         label33: {
            Iterable var6 = (Iterable)var1.getArguments();
            if (!(var6 instanceof Collection) || !((Collection)var6).isEmpty()) {
               Iterator var7 = var6.iterator();

               while(var7.hasNext()) {
                  if (((TypeProjection)var7.next()).isStarProjection()) {
                     var2 = false;
                     break label33;
                  }
               }
            }

            var2 = true;
         }

         var3 = var4;
         if (var2) {
            var3 = true;
         }
      }

      return var3;
   }

   private final boolean shouldRenderParameterNames(boolean var1) {
      ParameterNameRenderingPolicy var4 = this.getParameterNameRenderingPolicy();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$1[var4.ordinal()];
      boolean var3 = false;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            return var3;
         }

         if (var1) {
            return var3;
         }
      }

      var3 = true;
      return var3;
   }

   public boolean getActualPropertiesInPrimaryConstructor() {
      return this.options.getActualPropertiesInPrimaryConstructor();
   }

   public boolean getAlwaysRenderModifiers() {
      return this.options.getAlwaysRenderModifiers();
   }

   public AnnotationArgumentsRenderingPolicy getAnnotationArgumentsRenderingPolicy() {
      return this.options.getAnnotationArgumentsRenderingPolicy();
   }

   public Function1<AnnotationDescriptor, Boolean> getAnnotationFilter() {
      return this.options.getAnnotationFilter();
   }

   public boolean getBoldOnlyForNamesInHtml() {
      return this.options.getBoldOnlyForNamesInHtml();
   }

   public boolean getClassWithPrimaryConstructor() {
      return this.options.getClassWithPrimaryConstructor();
   }

   public ClassifierNamePolicy getClassifierNamePolicy() {
      return this.options.getClassifierNamePolicy();
   }

   public boolean getDebugMode() {
      return this.options.getDebugMode();
   }

   public Function1<ValueParameterDescriptor, String> getDefaultParameterValueRenderer() {
      return this.options.getDefaultParameterValueRenderer();
   }

   public boolean getEachAnnotationOnNewLine() {
      return this.options.getEachAnnotationOnNewLine();
   }

   public boolean getEnhancedTypes() {
      return this.options.getEnhancedTypes();
   }

   public Set<FqName> getExcludedAnnotationClasses() {
      return this.options.getExcludedAnnotationClasses();
   }

   public Set<FqName> getExcludedTypeAnnotationClasses() {
      return this.options.getExcludedTypeAnnotationClasses();
   }

   public boolean getIncludeAdditionalModifiers() {
      return this.options.getIncludeAdditionalModifiers();
   }

   public boolean getIncludeAnnotationArguments() {
      return this.options.getIncludeAnnotationArguments();
   }

   public boolean getIncludeEmptyAnnotationArguments() {
      return this.options.getIncludeEmptyAnnotationArguments();
   }

   public boolean getIncludePropertyConstant() {
      return this.options.getIncludePropertyConstant();
   }

   public boolean getInformativeErrorType() {
      return this.options.getInformativeErrorType();
   }

   public Set<DescriptorRendererModifier> getModifiers() {
      return this.options.getModifiers();
   }

   public boolean getNormalizedVisibilities() {
      return this.options.getNormalizedVisibilities();
   }

   public final DescriptorRendererOptionsImpl getOptions() {
      return this.options;
   }

   public OverrideRenderingPolicy getOverrideRenderingPolicy() {
      return this.options.getOverrideRenderingPolicy();
   }

   public ParameterNameRenderingPolicy getParameterNameRenderingPolicy() {
      return this.options.getParameterNameRenderingPolicy();
   }

   public boolean getParameterNamesInFunctionalTypes() {
      return this.options.getParameterNamesInFunctionalTypes();
   }

   public boolean getPresentableUnresolvedTypes() {
      return this.options.getPresentableUnresolvedTypes();
   }

   public PropertyAccessorRenderingPolicy getPropertyAccessorRenderingPolicy() {
      return this.options.getPropertyAccessorRenderingPolicy();
   }

   public boolean getReceiverAfterName() {
      return this.options.getReceiverAfterName();
   }

   public boolean getRenderCompanionObjectName() {
      return this.options.getRenderCompanionObjectName();
   }

   public boolean getRenderConstructorDelegation() {
      return this.options.getRenderConstructorDelegation();
   }

   public boolean getRenderConstructorKeyword() {
      return this.options.getRenderConstructorKeyword();
   }

   public boolean getRenderDefaultAnnotationArguments() {
      return this.options.getRenderDefaultAnnotationArguments();
   }

   public boolean getRenderDefaultModality() {
      return this.options.getRenderDefaultModality();
   }

   public boolean getRenderDefaultVisibility() {
      return this.options.getRenderDefaultVisibility();
   }

   public boolean getRenderPrimaryConstructorParametersAsProperties() {
      return this.options.getRenderPrimaryConstructorParametersAsProperties();
   }

   public boolean getRenderTypeExpansions() {
      return this.options.getRenderTypeExpansions();
   }

   public boolean getRenderUnabbreviatedType() {
      return this.options.getRenderUnabbreviatedType();
   }

   public boolean getSecondaryConstructorsAsPrimary() {
      return this.options.getSecondaryConstructorsAsPrimary();
   }

   public boolean getStartFromDeclarationKeyword() {
      return this.options.getStartFromDeclarationKeyword();
   }

   public boolean getStartFromName() {
      return this.options.getStartFromName();
   }

   public RenderingFormat getTextFormat() {
      return this.options.getTextFormat();
   }

   public Function1<KotlinType, KotlinType> getTypeNormalizer() {
      return this.options.getTypeNormalizer();
   }

   public boolean getUninferredTypeParameterAsName() {
      return this.options.getUninferredTypeParameterAsName();
   }

   public boolean getUnitReturnType() {
      return this.options.getUnitReturnType();
   }

   public DescriptorRenderer.ValueParametersHandler getValueParametersHandler() {
      return this.options.getValueParametersHandler();
   }

   public boolean getVerbose() {
      return this.options.getVerbose();
   }

   public boolean getWithDefinedIn() {
      return this.options.getWithDefinedIn();
   }

   public boolean getWithSourceFileForTopLevel() {
      return this.options.getWithSourceFileForTopLevel();
   }

   public boolean getWithoutReturnType() {
      return this.options.getWithoutReturnType();
   }

   public boolean getWithoutSuperTypes() {
      return this.options.getWithoutSuperTypes();
   }

   public boolean getWithoutTypeParameters() {
      return this.options.getWithoutTypeParameters();
   }

   public String render(DeclarationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "declarationDescriptor");
      StringBuilder var2 = new StringBuilder();
      var1.accept((DeclarationDescriptorVisitor)(new RenderDeclarationDescriptorVisitor(this)), var2);
      if (this.getWithDefinedIn()) {
         this.appendDefinedIn(var2, var1);
      }

      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   public String renderAnnotation(AnnotationDescriptor var1, AnnotationUseSiteTarget var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      StringBuilder var3 = new StringBuilder();
      var3.append('@');
      if (var2 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var2.getRenderName());
         var4.append(':');
         var3.append(var4.toString());
      }

      KotlinType var7 = var1.getType();
      var3.append(this.renderType(var7));
      if (this.getIncludeAnnotationArguments()) {
         List var5 = this.renderAndSortAnnotationArguments(var1);
         if (this.getIncludeEmptyAnnotationArguments() || ((Collection)var5).isEmpty() ^ true) {
            CollectionsKt.joinTo$default((Iterable)var5, (Appendable)var3, (CharSequence)", ", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null, 112, (Object)null);
         }
      }

      if (this.getVerbose() && (KotlinTypeKt.isError(var7) || var7.getConstructor().getDeclarationDescriptor() instanceof NotFoundClasses.MockClassDescriptor)) {
         var3.append(" /* annotation class not found */");
      }

      String var6 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var6, "StringBuilder().apply(builderAction).toString()");
      return var6;
   }

   public String renderClassifierName(ClassifierDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      String var2;
      if (ErrorUtils.isError((DeclarationDescriptor)var1)) {
         var2 = var1.getTypeConstructor().toString();
      } else {
         var2 = this.getClassifierNamePolicy().renderClassifier(var1, (DescriptorRenderer)this);
      }

      return var2;
   }

   public String renderFlexibleType(String var1, String var2, KotlinBuiltIns var3) {
      Intrinsics.checkNotNullParameter(var1, "lowerRendered");
      Intrinsics.checkNotNullParameter(var2, "upperRendered");
      Intrinsics.checkNotNullParameter(var3, "builtIns");
      if (this.differsOnlyInNullability(var1, var2)) {
         StringBuilder var9;
         if (StringsKt.startsWith$default(var2, "(", false, 2, (Object)null)) {
            var9 = new StringBuilder();
            var9.append('(');
            var9.append(var1);
            var9.append(")!");
            return var9.toString();
         } else {
            var9 = new StringBuilder();
            var9.append(var1);
            var9.append('!');
            return var9.toString();
         }
      } else {
         ClassifierNamePolicy var5 = this.getClassifierNamePolicy();
         ClassDescriptor var4 = var3.getCollection();
         Intrinsics.checkNotNullExpressionValue(var4, "builtIns.collection");
         ClassifierDescriptor var6 = (ClassifierDescriptor)var4;
         DescriptorRenderer var12 = (DescriptorRenderer)this;
         String var16 = StringsKt.substringBefore$default(var5.renderClassifier(var6, var12), "Collection", (String)null, 2, (Object)null);
         StringBuilder var17 = new StringBuilder();
         var17.append(var16);
         var17.append("Mutable");
         String var19 = var17.toString();
         StringBuilder var7 = new StringBuilder();
         var7.append(var16);
         var7.append('(');
         var7.append("Mutable");
         var7.append(')');
         var19 = this.replacePrefixes(var1, var19, var2, var16, var7.toString());
         if (var19 != null) {
            return var19;
         } else {
            var17 = new StringBuilder();
            var17.append(var16);
            var17.append("MutableMap.MutableEntry");
            var19 = var17.toString();
            var7 = new StringBuilder();
            var7.append(var16);
            var7.append("Map.Entry");
            String var20 = var7.toString();
            StringBuilder var8 = new StringBuilder();
            var8.append(var16);
            var8.append("(Mutable)Map.(Mutable)Entry");
            var16 = this.replacePrefixes(var1, var19, var2, var20, var8.toString());
            if (var16 != null) {
               return var16;
            } else {
               var5 = this.getClassifierNamePolicy();
               ClassDescriptor var10 = var3.getArray();
               Intrinsics.checkNotNullExpressionValue(var10, "builtIns.array");
               String var11 = StringsKt.substringBefore$default(var5.renderClassifier((ClassifierDescriptor)var10, var12), "Array", (String)null, 2, (Object)null);
               StringBuilder var14 = new StringBuilder();
               var14.append(var11);
               var14.append(this.escape("Array<"));
               String var15 = var14.toString();
               StringBuilder var18 = new StringBuilder();
               var18.append(var11);
               var18.append(this.escape("Array<out "));
               var16 = var18.toString();
               var17 = new StringBuilder();
               var17.append(var11);
               var17.append(this.escape("Array<(out) "));
               var11 = this.replacePrefixes(var1, var15, var2, var16, var17.toString());
               if (var11 != null) {
                  return var11;
               } else {
                  StringBuilder var13 = new StringBuilder();
                  var13.append('(');
                  var13.append(var1);
                  var13.append("..");
                  var13.append(var2);
                  var13.append(')');
                  return var13.toString();
               }
            }
         }
      }
   }

   public String renderFqName(FqNameUnsafe var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      List var2 = var1.pathSegments();
      Intrinsics.checkNotNullExpressionValue(var2, "fqName.pathSegments()");
      return this.renderFqName(var2);
   }

   public String renderMessage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "message");
      RenderingFormat var3 = this.getTextFormat();
      int var2 = DescriptorRendererImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      String var4 = var1;
      if (var2 != 1) {
         if (var2 != 2) {
            throw new NoWhenBranchMatchedException();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("<i>");
         var5.append(var1);
         var5.append("</i>");
         var4 = var5.toString();
      }

      return var4;
   }

   public String renderName(Name var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      String var3 = this.escape(RenderingUtilsKt.render(var1));
      String var4 = var3;
      if (this.getBoldOnlyForNamesInHtml()) {
         var4 = var3;
         if (this.getTextFormat() == RenderingFormat.HTML) {
            var4 = var3;
            if (var2) {
               StringBuilder var5 = new StringBuilder();
               var5.append("<b>");
               var5.append(var3);
               var5.append("</b>");
               var4 = var5.toString();
            }
         }
      }

      return var4;
   }

   public String renderType(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      StringBuilder var2 = new StringBuilder();
      this.renderNormalizedType(var2, (KotlinType)this.getTypeNormalizer().invoke(var1));
      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   public String renderTypeArguments(List<? extends TypeProjection> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeArguments");
      String var3;
      if (var1.isEmpty()) {
         var3 = "";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.lt());
         this.appendTypeProjections(var2, var1);
         var2.append(this.gt());
         var3 = var2.toString();
         Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      }

      return var3;
   }

   public String renderTypeConstructor(TypeConstructor var1) {
      Intrinsics.checkNotNullParameter(var1, "typeConstructor");
      ClassifierDescriptor var4 = var1.getDeclarationDescriptor();
      boolean var2 = var4 instanceof TypeParameterDescriptor;
      boolean var3 = true;
      if (var2) {
         var2 = true;
      } else {
         var2 = var4 instanceof ClassDescriptor;
      }

      if (var2) {
         var2 = var3;
      } else {
         var2 = var4 instanceof TypeAliasDescriptor;
      }

      String var5;
      if (var2) {
         var5 = this.renderClassifierName(var4);
      } else {
         if (var4 != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Unexpected classifier: ");
            var6.append(var4.getClass());
            throw new IllegalStateException(var6.toString().toString());
         }

         if (var1 instanceof IntersectionTypeConstructor) {
            var5 = ((IntersectionTypeConstructor)var1).makeDebugNameForIntersectionType((Function1)null.INSTANCE);
         } else {
            var5 = var1.toString();
         }
      }

      return var5;
   }

   public String renderTypeProjection(TypeProjection var1) {
      Intrinsics.checkNotNullParameter(var1, "typeProjection");
      StringBuilder var2 = new StringBuilder();
      this.appendTypeProjections(var2, CollectionsKt.listOf(var1));
      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   public void setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setAnnotationArgumentsRenderingPolicy(var1);
   }

   public void setClassifierNamePolicy(ClassifierNamePolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setClassifierNamePolicy(var1);
   }

   public void setDebugMode(boolean var1) {
      this.options.setDebugMode(var1);
   }

   public void setExcludedTypeAnnotationClasses(Set<FqName> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setExcludedTypeAnnotationClasses(var1);
   }

   public void setModifiers(Set<? extends DescriptorRendererModifier> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setModifiers(var1);
   }

   public void setParameterNameRenderingPolicy(ParameterNameRenderingPolicy var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setParameterNameRenderingPolicy(var1);
   }

   public void setReceiverAfterName(boolean var1) {
      this.options.setReceiverAfterName(var1);
   }

   public void setRenderCompanionObjectName(boolean var1) {
      this.options.setRenderCompanionObjectName(var1);
   }

   public void setStartFromName(boolean var1) {
      this.options.setStartFromName(var1);
   }

   public void setTextFormat(RenderingFormat var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.options.setTextFormat(var1);
   }

   public void setVerbose(boolean var1) {
      this.options.setVerbose(var1);
   }

   public void setWithDefinedIn(boolean var1) {
      this.options.setWithDefinedIn(var1);
   }

   public void setWithoutSuperTypes(boolean var1) {
      this.options.setWithoutSuperTypes(var1);
   }

   public void setWithoutTypeParameters(boolean var1) {
      this.options.setWithoutTypeParameters(var1);
   }

   private final class RenderDeclarationDescriptorVisitor implements DeclarationDescriptorVisitor<Unit, StringBuilder> {
      final DescriptorRendererImpl this$0;

      public RenderDeclarationDescriptorVisitor(DescriptorRendererImpl var1) {
         this.this$0 = var1;
      }

      private final void visitPropertyAccessorDescriptor(PropertyAccessorDescriptor var1, StringBuilder var2, String var3) {
         PropertyAccessorRenderingPolicy var5 = this.this$0.getPropertyAccessorRenderingPolicy();
         int var4 = DescriptorRendererImpl.RenderDeclarationDescriptorVisitor.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
         if (var4 != 1) {
            if (var4 == 2) {
               this.visitFunctionDescriptor((FunctionDescriptor)var1, var2);
            }
         } else {
            this.this$0.renderAccessorModifiers(var1, var2);
            StringBuilder var6 = new StringBuilder();
            var6.append(var3);
            var6.append(" for ");
            var2.append(var6.toString());
            DescriptorRendererImpl var8 = this.this$0;
            PropertyDescriptor var7 = var1.getCorrespondingProperty();
            Intrinsics.checkNotNullExpressionValue(var7, "descriptor.correspondingProperty");
            var8.renderProperty(var7, var2);
         }

      }

      public void visitClassDescriptor(ClassDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderClass(var1, var2);
      }

      public void visitConstructorDescriptor(ConstructorDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "constructorDescriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderConstructor(var1, var2);
      }

      public void visitFunctionDescriptor(FunctionDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderFunction(var1, var2);
      }

      public void visitModuleDeclaration(ModuleDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderName((DeclarationDescriptor)var1, var2, true);
      }

      public void visitPackageFragmentDescriptor(PackageFragmentDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderPackageFragment(var1, var2);
      }

      public void visitPackageViewDescriptor(PackageViewDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderPackageView(var1, var2);
      }

      public void visitPropertyDescriptor(PropertyDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderProperty(var1, var2);
      }

      public void visitPropertyGetterDescriptor(PropertyGetterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.visitPropertyAccessorDescriptor((PropertyAccessorDescriptor)var1, var2, "getter");
      }

      public void visitPropertySetterDescriptor(PropertySetterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.visitPropertyAccessorDescriptor((PropertyAccessorDescriptor)var1, var2, "setter");
      }

      public void visitReceiverParameterDescriptor(ReceiverParameterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         var2.append(var1.getName());
      }

      public void visitTypeAliasDescriptor(TypeAliasDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderTypeAlias(var1, var2);
      }

      public void visitTypeParameterDescriptor(TypeParameterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderTypeParameter(var1, var2, true);
      }

      public void visitValueParameterDescriptor(ValueParameterDescriptor var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "builder");
         this.this$0.renderValueParameter(var1, true, var2, true);
      }

      // $FF: synthetic class
      public final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[PropertyAccessorRenderingPolicy.values().length];
            var0[PropertyAccessorRenderingPolicy.PRETTY.ordinal()] = 1;
            var0[PropertyAccessorRenderingPolicy.DEBUG.ordinal()] = 2;
            var0[PropertyAccessorRenderingPolicy.NONE.ordinal()] = 3;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] var0 = new int[RenderingFormat.values().length];
         var0[RenderingFormat.PLAIN.ordinal()] = 1;
         var0[RenderingFormat.HTML.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
         var0 = new int[ParameterNameRenderingPolicy.values().length];
         var0[ParameterNameRenderingPolicy.ALL.ordinal()] = 1;
         var0[ParameterNameRenderingPolicy.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
         var0[ParameterNameRenderingPolicy.NONE.ordinal()] = 3;
         $EnumSwitchMapping$1 = var0;
      }
   }
}
