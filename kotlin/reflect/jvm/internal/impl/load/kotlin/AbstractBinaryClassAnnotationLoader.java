package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.text.StringsKt;

public abstract class AbstractBinaryClassAnnotationLoader<A, S extends AnnotationsContainer<? extends A>> implements AnnotationLoader<A> {
   private final KotlinClassFinder kotlinClassFinder;

   public AbstractBinaryClassAnnotationLoader(KotlinClassFinder var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClassFinder");
      super();
      this.kotlinClassFinder = var1;
   }

   private final int computeJvmParameterIndexShift(ProtoContainer var1, MessageLite var2) {
      boolean var4 = var2 instanceof ProtoBuf.Function;
      byte var3 = 1;
      if (var4) {
         if (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Function)var2)) {
            return var3;
         }
      } else if (var2 instanceof ProtoBuf.Property) {
         if (ProtoTypeTableUtilKt.hasReceiver((ProtoBuf.Property)var2)) {
            return var3;
         }
      } else {
         if (!(var2 instanceof ProtoBuf.Constructor)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Unsupported message: ");
            var6.append(var2.getClass());
            throw new UnsupportedOperationException(var6.toString());
         }

         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
         ProtoContainer.Class var5 = (ProtoContainer.Class)var1;
         if (var5.getKind() == ProtoBuf.Class.Kind.ENUM_CLASS) {
            var3 = 2;
            return var3;
         }

         if (var5.isInner()) {
            return var3;
         }
      }

      var3 = 0;
      return var3;
   }

   private final List<A> findClassAndLoadMemberAnnotations(ProtoContainer var1, MemberSignature var2, boolean var3, boolean var4, Boolean var5, boolean var6) {
      KotlinJvmBinaryClass var7 = this.findClassWithAnnotationsAndInitializers(var1, this.getSpecialCaseContainerClass(var1, var3, var4, var5, var6));
      if (var7 == null) {
         return CollectionsKt.emptyList();
      } else {
         List var9 = (List)this.getAnnotationsContainer(var7).getMemberAnnotations().get(var2);
         List var8 = var9;
         if (var9 == null) {
            var8 = CollectionsKt.emptyList();
         }

         return var8;
      }
   }

   // $FF: synthetic method
   static List findClassAndLoadMemberAnnotations$default(AbstractBinaryClassAnnotationLoader var0, ProtoContainer var1, MemberSignature var2, boolean var3, boolean var4, Boolean var5, boolean var6, int var7, Object var8) {
      if (var8 == null) {
         if ((var7 & 4) != 0) {
            var3 = false;
         }

         if ((var7 & 8) != 0) {
            var4 = false;
         }

         if ((var7 & 16) != 0) {
            var5 = null;
         }

         if ((var7 & 32) != 0) {
            var6 = false;
         }

         return var0.findClassAndLoadMemberAnnotations(var1, var2, var3, var4, var5, var6);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
      }
   }

   // $FF: synthetic method
   public static MemberSignature getCallableSignature$default(AbstractBinaryClassAnnotationLoader var0, MessageLite var1, NameResolver var2, TypeTable var3, AnnotatedCallableKind var4, boolean var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 16) != 0) {
            var5 = false;
         }

         return var0.getCallableSignature(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
      }
   }

   // $FF: synthetic method
   public static MemberSignature getPropertySignature$default(AbstractBinaryClassAnnotationLoader var0, ProtoBuf.Property var1, NameResolver var2, TypeTable var3, boolean var4, boolean var5, boolean var6, int var7, Object var8) {
      if (var8 == null) {
         if ((var7 & 8) != 0) {
            var4 = false;
         }

         if ((var7 & 16) != 0) {
            var5 = false;
         }

         if ((var7 & 32) != 0) {
            var6 = true;
         }

         return var0.getPropertySignature(var1, var2, var3, var4, var5, var6);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPropertySignature");
      }
   }

   private final List<A> loadPropertyAnnotations(ProtoContainer var1, ProtoBuf.Property var2, PropertyRelatedElement var3) {
      Boolean var8 = Flags.IS_CONST.get(var2.getFlags());
      Intrinsics.checkNotNullExpressionValue(var8, "IS_CONST.get(proto.flags)");
      boolean var5 = var8;
      boolean var7 = JvmProtoBufUtil.isMovedFromInterfaceCompanion(var2);
      MemberSignature var10;
      if (var3 == AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.PROPERTY) {
         var10 = getPropertySignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), false, true, false, 40, (Object)null);
         return var10 == null ? CollectionsKt.emptyList() : findClassAndLoadMemberAnnotations$default(this, var1, var10, true, false, var5, var7, 8, (Object)null);
      } else {
         var10 = getPropertySignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), true, false, false, 48, (Object)null);
         if (var10 == null) {
            return CollectionsKt.emptyList();
         } else {
            CharSequence var9 = (CharSequence)var10.getSignature();
            CharSequence var11 = (CharSequence)"$delegate";
            boolean var4 = false;
            boolean var6 = StringsKt.contains$default(var9, var11, false, 2, (Object)null);
            if (var3 == AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.DELEGATE_FIELD) {
               var4 = true;
            }

            return var6 != var4 ? CollectionsKt.emptyList() : this.findClassAndLoadMemberAnnotations(var1, var10, true, true, var5, var7);
         }
      }
   }

   private final KotlinJvmBinaryClass toBinaryClass(ProtoContainer.Class var1) {
      SourceElement var4 = var1.getSource();
      boolean var2 = var4 instanceof KotlinJvmBinarySourceElement;
      KotlinJvmBinaryClass var3 = null;
      KotlinJvmBinarySourceElement var5;
      if (var2) {
         var5 = (KotlinJvmBinarySourceElement)var4;
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var3 = var5.getBinaryClass();
      }

      return var3;
   }

   protected final KotlinJvmBinaryClass findClassWithAnnotationsAndInitializers(ProtoContainer var1, KotlinJvmBinaryClass var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      KotlinJvmBinaryClass var3 = var2;
      if (var2 == null) {
         if (var1 instanceof ProtoContainer.Class) {
            var3 = this.toBinaryClass((ProtoContainer.Class)var1);
         } else {
            var3 = null;
         }
      }

      return var3;
   }

   protected abstract S getAnnotationsContainer(KotlinJvmBinaryClass var1);

   protected byte[] getCachedFileContent(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      return null;
   }

   protected final MemberSignature getCallableSignature(MessageLite var1, NameResolver var2, TypeTable var3, AnnotatedCallableKind var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      Intrinsics.checkNotNullParameter(var4, "kind");
      boolean var7 = var1 instanceof ProtoBuf.Constructor;
      Object var9 = null;
      MemberSignature var8;
      JvmMemberSignature.Method var11;
      MemberSignature.Companion var14;
      if (var7) {
         var14 = MemberSignature.Companion;
         var11 = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)var1, var2, var3);
         if (var11 == null) {
            return null;
         }

         var8 = var14.fromJvmMemberSignature((JvmMemberSignature)var11);
      } else if (var1 instanceof ProtoBuf.Function) {
         var14 = MemberSignature.Companion;
         var11 = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)var1, var2, var3);
         if (var11 == null) {
            return null;
         }

         var8 = var14.fromJvmMemberSignature((JvmMemberSignature)var11);
      } else {
         var8 = (MemberSignature)var9;
         if (var1 instanceof ProtoBuf.Property) {
            GeneratedMessageLite.ExtendableMessage var15 = (GeneratedMessageLite.ExtendableMessage)var1;
            GeneratedMessageLite.GeneratedExtension var10 = JvmProtoBuf.propertySignature;
            Intrinsics.checkNotNullExpressionValue(var10, "propertySignature");
            JvmProtoBuf.JvmPropertySignature var16 = (JvmProtoBuf.JvmPropertySignature)ProtoBufUtilKt.getExtensionOrNull(var15, var10);
            if (var16 == null) {
               return null;
            }

            int var6 = AbstractBinaryClassAnnotationLoader.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
            MemberSignature.Companion var12;
            JvmProtoBuf.JvmMethodSignature var13;
            if (var6 != 1) {
               if (var6 != 2) {
                  if (var6 != 3) {
                     var8 = (MemberSignature)var9;
                  } else {
                     var8 = this.getPropertySignature((ProtoBuf.Property)var1, var2, var3, true, true, var5);
                  }
               } else {
                  var8 = (MemberSignature)var9;
                  if (var16.hasSetter()) {
                     var12 = MemberSignature.Companion;
                     var13 = var16.getSetter();
                     Intrinsics.checkNotNullExpressionValue(var13, "signature.setter");
                     var8 = var12.fromMethod(var2, var13);
                  }
               }
            } else {
               var8 = (MemberSignature)var9;
               if (var16.hasGetter()) {
                  var12 = MemberSignature.Companion;
                  var13 = var16.getGetter();
                  Intrinsics.checkNotNullExpressionValue(var13, "signature.getter");
                  var8 = var12.fromMethod(var2, var13);
               }
            }
         }
      }

      return var8;
   }

   protected final MemberSignature getPropertySignature(ProtoBuf.Property var1, NameResolver var2, TypeTable var3, boolean var4, boolean var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      GeneratedMessageLite.ExtendableMessage var8 = (GeneratedMessageLite.ExtendableMessage)var1;
      GeneratedMessageLite.GeneratedExtension var7 = JvmProtoBuf.propertySignature;
      Intrinsics.checkNotNullExpressionValue(var7, "propertySignature");
      JvmProtoBuf.JvmPropertySignature var12 = (JvmProtoBuf.JvmPropertySignature)ProtoBufUtilKt.getExtensionOrNull(var8, var7);
      if (var12 == null) {
         return null;
      } else if (var4) {
         JvmMemberSignature.Field var10 = JvmProtoBufUtil.INSTANCE.getJvmFieldSignature(var1, var2, var3, var6);
         return var10 == null ? null : MemberSignature.Companion.fromJvmMemberSignature((JvmMemberSignature)var10);
      } else if (var5 && var12.hasSyntheticMethod()) {
         MemberSignature.Companion var9 = MemberSignature.Companion;
         JvmProtoBuf.JvmMethodSignature var11 = var12.getSyntheticMethod();
         Intrinsics.checkNotNullExpressionValue(var11, "signature.syntheticMethod");
         return var9.fromMethod(var2, var11);
      } else {
         return null;
      }
   }

   protected final KotlinJvmBinaryClass getSpecialCaseContainerClass(ProtoContainer var1, boolean var2, boolean var3, Boolean var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "container");
      if (var2) {
         if (var4 == null) {
            StringBuilder var18 = new StringBuilder();
            var18.append("isConst should not be null for property (container=");
            var18.append(var1);
            var18.append(')');
            throw new IllegalStateException(var18.toString().toString());
         }

         KotlinClassFinder var9;
         ClassId var17;
         if (var1 instanceof ProtoContainer.Class) {
            ProtoContainer.Class var6 = (ProtoContainer.Class)var1;
            if (var6.getKind() == ProtoBuf.Class.Kind.INTERFACE) {
               var9 = this.kotlinClassFinder;
               var17 = var6.getClassId().createNestedClassId(Name.identifier("DefaultImpls"));
               Intrinsics.checkNotNullExpressionValue(var17, "container.classId.create…EFAULT_IMPLS_CLASS_NAME))");
               return KotlinClassFinderKt.findKotlinClass(var9, var17);
            }
         }

         if (var4 && var1 instanceof ProtoContainer.Package) {
            SourceElement var10 = var1.getSource();
            JvmPackagePartSource var11;
            if (var10 instanceof JvmPackagePartSource) {
               var11 = (JvmPackagePartSource)var10;
            } else {
               var11 = null;
            }

            JvmClassName var12;
            if (var11 != null) {
               var12 = var11.getFacadeClassName();
            } else {
               var12 = null;
            }

            if (var12 != null) {
               var9 = this.kotlinClassFinder;
               String var16 = var12.getInternalName();
               Intrinsics.checkNotNullExpressionValue(var16, "facadeClassName.internalName");
               var17 = ClassId.topLevel(new FqName(StringsKt.replace$default(var16, '/', '.', false, 4, (Object)null)));
               Intrinsics.checkNotNullExpressionValue(var17, "topLevel(FqName(facadeCl…lName.replace('/', '.')))");
               return KotlinClassFinderKt.findKotlinClass(var9, var17);
            }
         }
      }

      if (var3 && var1 instanceof ProtoContainer.Class) {
         ProtoContainer.Class var14 = (ProtoContainer.Class)var1;
         if (var14.getKind() == ProtoBuf.Class.Kind.COMPANION_OBJECT) {
            var14 = var14.getOuterClass();
            if (var14 != null && (var14.getKind() == ProtoBuf.Class.Kind.CLASS || var14.getKind() == ProtoBuf.Class.Kind.ENUM_CLASS || var5 && (var14.getKind() == ProtoBuf.Class.Kind.INTERFACE || var14.getKind() == ProtoBuf.Class.Kind.ANNOTATION_CLASS))) {
               return this.toBinaryClass(var14);
            }
         }
      }

      if (var1 instanceof ProtoContainer.Package && var1.getSource() instanceof JvmPackagePartSource) {
         SourceElement var7 = var1.getSource();
         Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
         JvmPackagePartSource var13 = (JvmPackagePartSource)var7;
         KotlinJvmBinaryClass var15 = var13.getKnownJvmBinaryClass();
         KotlinJvmBinaryClass var8 = var15;
         if (var15 == null) {
            var8 = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, var13.getClassId());
         }

         return var8;
      } else {
         return null;
      }
   }

   protected final boolean isImplicitRepeatableContainer(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      ClassId var4 = var1.getOuterClassId();
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         if (!Intrinsics.areEqual(var1.getShortClassName().asString(), "Container")) {
            var2 = var3;
         } else {
            KotlinJvmBinaryClass var5 = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, var1);
            var2 = var3;
            if (var5 != null) {
               var2 = var3;
               if (SpecialJvmAnnotations.INSTANCE.isAnnotatedWithContainerMetaAnnotation(var5)) {
                  var2 = true;
               }
            }
         }
      }

      return var2;
   }

   protected abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(ClassId var1, SourceElement var2, List<A> var3);

   protected final KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotationIfNotSpecial(ClassId var1, SourceElement var2, List<A> var3) {
      Intrinsics.checkNotNullParameter(var1, "annotationClassId");
      Intrinsics.checkNotNullParameter(var2, "source");
      Intrinsics.checkNotNullParameter(var3, "result");
      return SpecialJvmAnnotations.INSTANCE.getSPECIAL_ANNOTATIONS().contains(var1) ? null : this.loadAnnotation(var1, var2, var3);
   }

   public List<A> loadCallableAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      if (var3 == AnnotatedCallableKind.PROPERTY) {
         return this.loadPropertyAnnotations(var1, (ProtoBuf.Property)var2, AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.PROPERTY);
      } else {
         MemberSignature var4 = getCallableSignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), var3, false, 16, (Object)null);
         return var4 == null ? CollectionsKt.emptyList() : findClassAndLoadMemberAnnotations$default(this, var1, var4, false, false, (Boolean)null, false, 60, (Object)null);
      }
   }

   public List<A> loadClassAnnotations(ProtoContainer.Class var1) {
      Intrinsics.checkNotNullParameter(var1, "container");
      KotlinJvmBinaryClass var2 = this.toBinaryClass(var1);
      if (var2 != null) {
         ArrayList var3 = new ArrayList(1);
         var2.loadClassAnnotations((KotlinJvmBinaryClass.AnnotationVisitor)(new KotlinJvmBinaryClass.AnnotationVisitor(this, var3) {
            final ArrayList<A> $result;
            final AbstractBinaryClassAnnotationLoader<A, S> this$0;

            {
               this.this$0 = var1;
               this.$result = var2;
            }

            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
               Intrinsics.checkNotNullParameter(var1, "classId");
               Intrinsics.checkNotNullParameter(var2, "source");
               return this.this$0.loadAnnotationIfNotSpecial(var1, var2, (List)this.$result);
            }

            public void visitEnd() {
            }
         }), this.getCachedFileContent(var2));
         return (List)var3;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Class for loading annotations is not found: ");
         var4.append(var1.debugFqName());
         throw new IllegalStateException(var4.toString().toString());
      }
   }

   public List<A> loadEnumEntryAnnotations(ProtoContainer var1, ProtoBuf.EnumEntry var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      MemberSignature.Companion var3 = MemberSignature.Companion;
      String var5 = var1.getNameResolver().getString(var2.getName());
      String var4 = ((ProtoContainer.Class)var1).getClassId().asString();
      Intrinsics.checkNotNullExpressionValue(var4, "container as ProtoContai…Class).classId.asString()");
      return findClassAndLoadMemberAnnotations$default(this, var1, var3.fromFieldNameAndDesc(var5, ClassMapperLite.mapClass(var4)), false, false, (Boolean)null, false, 60, (Object)null);
   }

   public List<A> loadExtensionReceiverParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      MemberSignature var4 = getCallableSignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), var3, false, 16, (Object)null);
      return var4 != null ? findClassAndLoadMemberAnnotations$default(this, var1, MemberSignature.Companion.fromMethodSignatureAndParameterIndex(var4, 0), false, false, (Boolean)null, false, 60, (Object)null) : CollectionsKt.emptyList();
   }

   public List<A> loadPropertyBackingFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return this.loadPropertyAnnotations(var1, var2, AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.BACKING_FIELD);
   }

   public List<A> loadPropertyDelegateFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return this.loadPropertyAnnotations(var1, var2, AbstractBinaryClassAnnotationLoader.PropertyRelatedElement.DELEGATE_FIELD);
   }

   protected abstract A loadTypeAnnotation(ProtoBuf.Annotation var1, NameResolver var2);

   public List<A> loadTypeAnnotations(ProtoBuf.Type var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Object var5 = var1.getExtension(JvmProtoBuf.typeAnnotation);
      Intrinsics.checkNotNullExpressionValue(var5, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
      Iterable var3 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         ProtoBuf.Annotation var4 = (ProtoBuf.Annotation)var7.next();
         Intrinsics.checkNotNullExpressionValue(var4, "it");
         var6.add(this.loadTypeAnnotation(var4, var2));
      }

      return (List)var6;
   }

   public List<A> loadTypeParameterAnnotations(ProtoBuf.TypeParameter var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Object var5 = var1.getExtension(JvmProtoBuf.typeParameterAnnotation);
      Intrinsics.checkNotNullExpressionValue(var5, "proto.getExtension(JvmPr….typeParameterAnnotation)");
      Iterable var3 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         ProtoBuf.Annotation var4 = (ProtoBuf.Annotation)var7.next();
         Intrinsics.checkNotNullExpressionValue(var4, "it");
         var6.add(this.loadTypeAnnotation(var4, var2));
      }

      return (List)var6;
   }

   public List<A> loadValueParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3, int var4, ProtoBuf.ValueParameter var5) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "callableProto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "proto");
      MemberSignature var7 = getCallableSignature$default(this, var2, var1.getNameResolver(), var1.getTypeTable(), var3, false, 16, (Object)null);
      if (var7 != null) {
         int var6 = this.computeJvmParameterIndexShift(var1, var2);
         return findClassAndLoadMemberAnnotations$default(this, var1, MemberSignature.Companion.fromMethodSignatureAndParameterIndex(var7, var4 + var6), false, false, (Boolean)null, false, 60, (Object)null);
      } else {
         return CollectionsKt.emptyList();
      }
   }

   public abstract static class AnnotationsContainer<A> {
      public abstract Map<MemberSignature, List<A>> getMemberAnnotations();
   }

   private static enum PropertyRelatedElement {
      private static final PropertyRelatedElement[] $VALUES = $values();
      BACKING_FIELD,
      DELEGATE_FIELD,
      PROPERTY;

      // $FF: synthetic method
      private static final PropertyRelatedElement[] $values() {
         return new PropertyRelatedElement[]{PROPERTY, BACKING_FIELD, DELEGATE_FIELD};
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[AnnotatedCallableKind.values().length];
         var0[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
         var0[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
         var0[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
