package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, AnnotationsContainerWithConstants<? extends A, ? extends C>> implements AnnotationAndConstantLoader<A, C> {
   private final MemoizedFunctionToNotNull<KotlinJvmBinaryClass, AnnotationsContainerWithConstants<A, C>> storage;

   public AbstractBinaryClassAnnotationAndConstantLoader(StorageManager var1, KotlinClassFinder var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "kotlinClassFinder");
      super(var2);
      this.storage = var1.createMemoizedFunction((Function1)(new Function1<KotlinJvmBinaryClass, AnnotationsContainerWithConstants<? extends A, ? extends C>>(this) {
         final AbstractBinaryClassAnnotationAndConstantLoader<A, C> this$0;

         {
            this.this$0 = var1;
         }

         public final AnnotationsContainerWithConstants<A, C> invoke(KotlinJvmBinaryClass var1) {
            Intrinsics.checkNotNullParameter(var1, "kotlinClass");
            return this.this$0.loadAnnotationsAndInitializers(var1);
         }
      }));
   }

   private final AnnotationsContainerWithConstants<A, C> loadAnnotationsAndInitializers(KotlinJvmBinaryClass var1) {
      HashMap var3 = new HashMap();
      HashMap var4 = new HashMap();
      HashMap var2 = new HashMap();
      var1.visitMembers((KotlinJvmBinaryClass.MemberVisitor)(new KotlinJvmBinaryClass.MemberVisitor(this, var3, var1, var2, var4) {
         final HashMap<MemberSignature, C> $annotationParametersDefaultValues;
         final KotlinJvmBinaryClass $kotlinClass;
         final HashMap<MemberSignature, List<A>> $memberAnnotations;
         final HashMap<MemberSignature, C> $propertyConstants;
         final AbstractBinaryClassAnnotationAndConstantLoader<A, C> this$0;

         {
            this.this$0 = var1;
            this.$memberAnnotations = var2;
            this.$kotlinClass = var3;
            this.$annotationParametersDefaultValues = var4;
            this.$propertyConstants = var5;
         }

         public KotlinJvmBinaryClass.AnnotationVisitor visitField(Name var1, String var2, Object var3) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "desc");
            MemberSignature.Companion var4 = MemberSignature.Companion;
            String var5 = var1.asString();
            Intrinsics.checkNotNullExpressionValue(var5, "name.asString()");
            MemberSignature var6 = var4.fromFieldNameAndDesc(var5, var2);
            if (var3 != null) {
               Object var7 = this.this$0.loadConstant(var2, var3);
               if (var7 != null) {
                  ((Map)this.$propertyConstants).put(var6, var7);
               }
            }

            return (KotlinJvmBinaryClass.AnnotationVisitor)(new null.MemberAnnotationVisitor(this, var6));
         }

         public KotlinJvmBinaryClass.MethodAnnotationVisitor visitMethod(Name var1, String var2) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "desc");
            MemberSignature.Companion var3 = MemberSignature.Companion;
            String var4 = var1.asString();
            Intrinsics.checkNotNullExpressionValue(var4, "name.asString()");
            return (KotlinJvmBinaryClass.MethodAnnotationVisitor)(new null.AnnotationVisitorForMethod(this, var3.fromMethodNameAndDesc(var4, var2)));
         }

         public final class AnnotationVisitorForMethod extends null.MemberAnnotationVisitor implements KotlinJvmBinaryClass.MethodAnnotationVisitor {
            final <undefinedtype> this$0;

            public AnnotationVisitorForMethod(Object var1, MemberSignature var2) {
               Intrinsics.checkNotNullParameter(var2, "signature");
               this.this$0 = var1;
               super(var1, var2);
            }

            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitParameterAnnotation(int var1, ClassId var2, SourceElement var3) {
               Intrinsics.checkNotNullParameter(var2, "classId");
               Intrinsics.checkNotNullParameter(var3, "source");
               MemberSignature var6 = MemberSignature.Companion.fromMethodSignatureAndParameterIndex(this.getSignature(), var1);
               List var5 = (List)this.this$0.$memberAnnotations.get(var6);
               List var4 = var5;
               if (var5 == null) {
                  var4 = (List)(new ArrayList());
                  ((Map)this.this$0.$memberAnnotations).put(var6, var4);
               }

               return this.this$0.this$0.loadAnnotationIfNotSpecial(var2, var3, var4);
            }
         }

         public class MemberAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {
            private final ArrayList<A> result;
            private final MemberSignature signature;
            final <undefinedtype> this$0;

            public MemberAnnotationVisitor(Object var1, MemberSignature var2) {
               Intrinsics.checkNotNullParameter(var2, "signature");
               this.this$0 = var1;
               super();
               this.signature = var2;
               this.result = new ArrayList();
            }

            protected final MemberSignature getSignature() {
               return this.signature;
            }

            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1, SourceElement var2) {
               Intrinsics.checkNotNullParameter(var1, "classId");
               Intrinsics.checkNotNullParameter(var2, "source");
               return this.this$0.this$0.loadAnnotationIfNotSpecial(var1, var2, (List)this.result);
            }

            public void visitEnd() {
               if (((Collection)this.result).isEmpty() ^ true) {
                  ((Map)this.this$0.$memberAnnotations).put(this.signature, this.result);
               }

            }
         }
      }), this.getCachedFileContent(var1));
      return new AnnotationsContainerWithConstants((Map)var3, (Map)var4, (Map)var2);
   }

   private final C loadConstantFromProperty(ProtoContainer var1, ProtoBuf.Property var2, AnnotatedCallableKind var3, KotlinType var4, Function2<? super AnnotationsContainerWithConstants<? extends A, ? extends C>, ? super MemberSignature, ? extends C> var5) {
      KotlinJvmBinaryClass var7 = this.findClassWithAnnotationsAndInitializers(var1, this.getSpecialCaseContainerClass(var1, true, true, Flags.IS_CONST.get(var2.getFlags()), JvmProtoBufUtil.isMovedFromInterfaceCompanion(var2)));
      if (var7 == null) {
         return null;
      } else {
         boolean var6 = var7.getClassHeader().getMetadataVersion().isAtLeast((BinaryVersion)DeserializedDescriptorResolver.Companion.getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm());
         MemberSignature var8 = this.getCallableSignature((MessageLite)var2, var1.getNameResolver(), var1.getTypeTable(), var3, var6);
         if (var8 == null) {
            return null;
         } else {
            Object var10 = var5.invoke(this.storage.invoke(var7), var8);
            if (var10 == null) {
               return null;
            } else {
               Object var9 = var10;
               if (UnsignedTypes.isUnsignedType(var4)) {
                  var9 = this.transformToUnsignedConstant(var10);
               }

               return var9;
            }
         }
      }
   }

   protected AnnotationsContainerWithConstants<A, C> getAnnotationsContainer(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "binaryClass");
      return (AnnotationsContainerWithConstants)this.storage.invoke(var1);
   }

   protected final boolean isRepeatableWithImplicitContainer(ClassId var1, Map<Name, ? extends ConstantValue<?>> var2) {
      Intrinsics.checkNotNullParameter(var1, "annotationClassId");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      if (!Intrinsics.areEqual(var1, SpecialJvmAnnotations.INSTANCE.getJAVA_LANG_ANNOTATION_REPEATABLE())) {
         return false;
      } else {
         Object var5 = var2.get(Name.identifier("value"));
         boolean var3 = var5 instanceof KClassValue;
         var2 = null;
         KClassValue var6;
         if (var3) {
            var6 = (KClassValue)var5;
         } else {
            var6 = null;
         }

         if (var6 == null) {
            return false;
         } else {
            Object var4 = var6.getValue();
            KClassValue.Value.NormalClass var7 = var2;
            if (var4 instanceof KClassValue.Value.NormalClass) {
               var7 = (KClassValue.Value.NormalClass)var4;
            }

            return var7 == null ? false : this.isImplicitRepeatableContainer(var7.getClassId());
         }
      }
   }

   public C loadAnnotationDefaultValue(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "expectedType");
      return this.loadConstantFromProperty(var1, var2, AnnotatedCallableKind.PROPERTY_GETTER, var3, (Function2)null.INSTANCE);
   }

   protected abstract C loadConstant(String var1, Object var2);

   public C loadPropertyConstant(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "expectedType");
      return this.loadConstantFromProperty(var1, var2, AnnotatedCallableKind.PROPERTY, var3, (Function2)null.INSTANCE);
   }

   protected abstract C transformToUnsignedConstant(C var1);

   public static final class AnnotationsContainerWithConstants<A, C> extends AbstractBinaryClassAnnotationLoader.AnnotationsContainer<A> {
      private final Map<MemberSignature, C> annotationParametersDefaultValues;
      private final Map<MemberSignature, List<A>> memberAnnotations;
      private final Map<MemberSignature, C> propertyConstants;

      public AnnotationsContainerWithConstants(Map<MemberSignature, ? extends List<? extends A>> var1, Map<MemberSignature, ? extends C> var2, Map<MemberSignature, ? extends C> var3) {
         Intrinsics.checkNotNullParameter(var1, "memberAnnotations");
         Intrinsics.checkNotNullParameter(var2, "propertyConstants");
         Intrinsics.checkNotNullParameter(var3, "annotationParametersDefaultValues");
         super();
         this.memberAnnotations = var1;
         this.propertyConstants = var2;
         this.annotationParametersDefaultValues = var3;
      }

      public final Map<MemberSignature, C> getAnnotationParametersDefaultValues() {
         return this.annotationParametersDefaultValues;
      }

      public Map<MemberSignature, List<A>> getMemberAnnotations() {
         return this.memberAnnotations;
      }

      public final Map<MemberSignature, C> getPropertyConstants() {
         return this.propertyConstants;
      }
   }
}
