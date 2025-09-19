package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kotlin.text.StringsKt;

public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {
   private final AnnotationDeserializer annotationDeserializer;
   private final ModuleDescriptor module;
   private final NotFoundClasses notFoundClasses;

   public BinaryClassAnnotationAndConstantLoaderImpl(ModuleDescriptor var1, NotFoundClasses var2, StorageManager var3, KotlinClassFinder var4) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var3, "storageManager");
      Intrinsics.checkNotNullParameter(var4, "kotlinClassFinder");
      super(var3, var4);
      this.module = var1;
      this.notFoundClasses = var2;
      this.annotationDeserializer = new AnnotationDeserializer(var1, var2);
   }

   private final ConstantValue<?> createConstant(Name var1, Object var2) {
      ConstantValue var3 = ConstantValueFactory.INSTANCE.createConstantValue(var2);
      ConstantValue var4 = var3;
      if (var3 == null) {
         ErrorValue.Companion var6 = ErrorValue.Companion;
         StringBuilder var5 = new StringBuilder();
         var5.append("Unsupported annotation argument: ");
         var5.append(var1);
         var4 = (ConstantValue)var6.create(var5.toString());
      }

      return var4;
   }

   private final ClassDescriptor resolveClass(ClassId var1) {
      return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, var1, this.notFoundClasses);
   }

   protected KotlinJvmBinaryClass.AnnotationArgumentVisitor loadAnnotation(ClassId var1, SourceElement var2, List<AnnotationDescriptor> var3) {
      Intrinsics.checkNotNullParameter(var1, "annotationClassId");
      Intrinsics.checkNotNullParameter(var2, "source");
      Intrinsics.checkNotNullParameter(var3, "result");
      return (KotlinJvmBinaryClass.AnnotationArgumentVisitor)(new AbstractAnnotationArgumentVisitor(this, this.resolveClass(var1), var1, var3, var2) {
         final ClassDescriptor $annotationClass;
         final ClassId $annotationClassId;
         final List<AnnotationDescriptor> $result;
         final SourceElement $source;
         private final HashMap<Name, ConstantValue<?>> arguments;
         final BinaryClassAnnotationAndConstantLoaderImpl this$0;

         {
            this.this$0 = var1;
            this.$annotationClass = var2;
            this.$annotationClassId = var3;
            this.$result = var4;
            this.$source = var5;
            this.arguments = new HashMap();
         }

         public void visitArrayValue(Name var1, ArrayList<ConstantValue<?>> var2) {
            Intrinsics.checkNotNullParameter(var2, "elements");
            if (var1 != null) {
               ValueParameterDescriptor var5 = DescriptorResolverUtils.getAnnotationParameterByName(var1, this.$annotationClass);
               if (var5 != null) {
                  Map var3 = (Map)this.arguments;
                  ConstantValueFactory var4 = ConstantValueFactory.INSTANCE;
                  List var7 = CollectionsKt.compact(var2);
                  KotlinType var11 = var5.getType();
                  Intrinsics.checkNotNullExpressionValue(var11, "parameter.type");
                  var3.put(var1, var4.createArrayValue(var7, var11));
               } else if (this.this$0.isImplicitRepeatableContainer(this.$annotationClassId) && Intrinsics.areEqual(var1.asString(), "value")) {
                  Iterable var8 = (Iterable)var2;
                  Collection var6 = (Collection)(new ArrayList());
                  Iterator var9 = var8.iterator();

                  while(var9.hasNext()) {
                     Object var10 = var9.next();
                     if (var10 instanceof AnnotationValue) {
                        var6.add(var10);
                     }
                  }

                  var8 = (Iterable)((List)var6);
                  var6 = (Collection)this.$result;
                  var9 = var8.iterator();

                  while(var9.hasNext()) {
                     var6.add((AnnotationDescriptor)((AnnotationValue)var9.next()).getValue());
                  }
               }

            }
         }

         public void visitConstantValue(Name var1, ConstantValue<?> var2) {
            Intrinsics.checkNotNullParameter(var2, "value");
            if (var1 != null) {
               ((Map)this.arguments).put(var1, var2);
            }

         }

         public void visitEnd() {
            if (!this.this$0.isRepeatableWithImplicitContainer(this.$annotationClassId, (Map)this.arguments)) {
               if (!this.this$0.isImplicitRepeatableContainer(this.$annotationClassId)) {
                  this.$result.add(new AnnotationDescriptorImpl((KotlinType)this.$annotationClass.getDefaultType(), (Map)this.arguments, this.$source));
               }
            }
         }
      });
   }

   protected ConstantValue<?> loadConstant(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "desc");
      Intrinsics.checkNotNullParameter(var2, "initializer");
      CharSequence var7 = (CharSequence)"ZBCS";
      CharSequence var8 = (CharSequence)var1;
      boolean var5 = false;
      Object var6 = var2;
      if (StringsKt.contains$default(var7, var8, false, 2, (Object)null)) {
         int var3 = (Integer)var2;
         int var4 = var1.hashCode();
         if (var4 != 66) {
            if (var4 != 67) {
               if (var4 != 83) {
                  if (var4 != 90 || !var1.equals("Z")) {
                     throw new AssertionError(var1);
                  }

                  if (var3 != 0) {
                     var5 = true;
                  }

                  var6 = var5;
               } else {
                  if (!var1.equals("S")) {
                     throw new AssertionError(var1);
                  }

                  var6 = (short)var3;
               }
            } else {
               if (!var1.equals("C")) {
                  throw new AssertionError(var1);
               }

               var6 = (char)var3;
            }
         } else {
            if (!var1.equals("B")) {
               throw new AssertionError(var1);
            }

            var6 = (byte)var3;
         }
      }

      return ConstantValueFactory.INSTANCE.createConstantValue(var6);
   }

   protected AnnotationDescriptor loadTypeAnnotation(ProtoBuf.Annotation var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      return this.annotationDeserializer.deserializeAnnotation(var1, var2);
   }

   protected ConstantValue<?> transformToUnsignedConstant(ConstantValue<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "constant");
      ConstantValue var2;
      if (var1 instanceof ByteValue) {
         var2 = (ConstantValue)(new UByteValue(((Number)((ByteValue)var1).getValue()).byteValue()));
      } else if (var1 instanceof ShortValue) {
         var2 = (ConstantValue)(new UShortValue(((Number)((ShortValue)var1).getValue()).shortValue()));
      } else if (var1 instanceof IntValue) {
         var2 = (ConstantValue)(new UIntValue(((Number)((IntValue)var1).getValue()).intValue()));
      } else {
         var2 = var1;
         if (var1 instanceof LongValue) {
            var2 = (ConstantValue)(new ULongValue(((Number)((LongValue)var1).getValue()).longValue()));
         }
      }

      return var2;
   }

   private abstract class AbstractAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
      final BinaryClassAnnotationAndConstantLoaderImpl this$0;

      public AbstractAnnotationArgumentVisitor(BinaryClassAnnotationAndConstantLoaderImpl var1) {
         this.this$0 = var1;
      }

      public void visit(Name var1, Object var2) {
         this.visitConstantValue(var1, this.this$0.createConstant(var1, var2));
      }

      public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
         Intrinsics.checkNotNullParameter(var2, "classId");
         ArrayList var3 = new ArrayList();
         BinaryClassAnnotationAndConstantLoaderImpl var4 = this.this$0;
         SourceElement var5 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var5, "NO_SOURCE");
         KotlinJvmBinaryClass.AnnotationArgumentVisitor var6 = var4.loadAnnotation(var2, var5, (List)var3);
         Intrinsics.checkNotNull(var6);
         return (KotlinJvmBinaryClass.AnnotationArgumentVisitor)(new KotlinJvmBinaryClass.AnnotationArgumentVisitor(var6, this, var1, var3) {
            private final KotlinJvmBinaryClass.AnnotationArgumentVisitor $$delegate_0;
            final ArrayList<AnnotationDescriptor> $list;
            final Name $name;
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor $visitor;
            final AbstractAnnotationArgumentVisitor this$0;

            {
               this.$visitor = var1;
               this.this$0 = var2;
               this.$name = var3;
               this.$list = var4;
               this.$$delegate_0 = var1;
            }

            public void visit(Name var1, Object var2) {
               this.$$delegate_0.visit(var1, var2);
            }

            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
               Intrinsics.checkNotNullParameter(var2, "classId");
               return this.$$delegate_0.visitAnnotation(var1, var2);
            }

            public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
               return this.$$delegate_0.visitArray(var1);
            }

            public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
               Intrinsics.checkNotNullParameter(var2, "value");
               this.$$delegate_0.visitClassLiteral(var1, var2);
            }

            public void visitEnd() {
               this.$visitor.visitEnd();
               this.this$0.visitConstantValue(this.$name, (ConstantValue)(new AnnotationValue((AnnotationDescriptor)kotlin.collections.CollectionsKt.single((List)this.$list))));
            }

            public void visitEnum(Name var1, ClassId var2, Name var3) {
               Intrinsics.checkNotNullParameter(var2, "enumClassId");
               Intrinsics.checkNotNullParameter(var3, "enumEntryName");
               this.$$delegate_0.visitEnum(var1, var2, var3);
            }
         });
      }

      public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
         return (KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor)(new KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor(this.this$0, var1, this) {
            final Name $name;
            private final ArrayList<ConstantValue<?>> elements;
            final BinaryClassAnnotationAndConstantLoaderImpl this$0;
            final AbstractAnnotationArgumentVisitor this$1;

            {
               this.this$0 = var1;
               this.$name = var2;
               this.this$1 = var3;
               this.elements = new ArrayList();
            }

            public void visit(Object var1) {
               this.elements.add(this.this$0.createConstant(this.$name, var1));
            }

            public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(ClassId var1) {
               Intrinsics.checkNotNullParameter(var1, "classId");
               ArrayList var2 = new ArrayList();
               BinaryClassAnnotationAndConstantLoaderImpl var3 = this.this$0;
               SourceElement var4 = SourceElement.NO_SOURCE;
               Intrinsics.checkNotNullExpressionValue(var4, "NO_SOURCE");
               KotlinJvmBinaryClass.AnnotationArgumentVisitor var5 = var3.loadAnnotation(var1, var4, (List)var2);
               Intrinsics.checkNotNull(var5);
               return (KotlinJvmBinaryClass.AnnotationArgumentVisitor)(new KotlinJvmBinaryClass.AnnotationArgumentVisitor(var5, this, var2) {
                  private final KotlinJvmBinaryClass.AnnotationArgumentVisitor $$delegate_0;
                  final ArrayList<AnnotationDescriptor> $list;
                  final KotlinJvmBinaryClass.AnnotationArgumentVisitor $visitor;
                  final <undefinedtype> this$0;

                  {
                     this.$visitor = var1;
                     this.this$0 = var2;
                     this.$list = var3;
                     this.$$delegate_0 = var1;
                  }

                  public void visit(Name var1, Object var2) {
                     this.$$delegate_0.visit(var1, var2);
                  }

                  public KotlinJvmBinaryClass.AnnotationArgumentVisitor visitAnnotation(Name var1, ClassId var2) {
                     Intrinsics.checkNotNullParameter(var2, "classId");
                     return this.$$delegate_0.visitAnnotation(var1, var2);
                  }

                  public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor visitArray(Name var1) {
                     return this.$$delegate_0.visitArray(var1);
                  }

                  public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
                     Intrinsics.checkNotNullParameter(var2, "value");
                     this.$$delegate_0.visitClassLiteral(var1, var2);
                  }

                  public void visitEnd() {
                     this.$visitor.visitEnd();
                     this.this$0.elements.add(new AnnotationValue((AnnotationDescriptor)kotlin.collections.CollectionsKt.single((List)this.$list)));
                  }

                  public void visitEnum(Name var1, ClassId var2, Name var3) {
                     Intrinsics.checkNotNullParameter(var2, "enumClassId");
                     Intrinsics.checkNotNullParameter(var3, "enumEntryName");
                     this.$$delegate_0.visitEnum(var1, var2, var3);
                  }
               });
            }

            public void visitClassLiteral(ClassLiteralValue var1) {
               Intrinsics.checkNotNullParameter(var1, "value");
               this.elements.add(new KClassValue(var1));
            }

            public void visitEnd() {
               this.this$1.visitArrayValue(this.$name, this.elements);
            }

            public void visitEnum(ClassId var1, Name var2) {
               Intrinsics.checkNotNullParameter(var1, "enumClassId");
               Intrinsics.checkNotNullParameter(var2, "enumEntryName");
               this.elements.add(new EnumValue(var1, var2));
            }
         });
      }

      public abstract void visitArrayValue(Name var1, ArrayList<ConstantValue<?>> var2);

      public void visitClassLiteral(Name var1, ClassLiteralValue var2) {
         Intrinsics.checkNotNullParameter(var2, "value");
         this.visitConstantValue(var1, (ConstantValue)(new KClassValue(var2)));
      }

      public abstract void visitConstantValue(Name var1, ConstantValue<?> var2);

      public void visitEnum(Name var1, ClassId var2, Name var3) {
         Intrinsics.checkNotNullParameter(var2, "enumClassId");
         Intrinsics.checkNotNullParameter(var3, "enumEntryName");
         this.visitConstantValue(var1, (ConstantValue)(new EnumValue(var2, var3)));
      }
   }
}
