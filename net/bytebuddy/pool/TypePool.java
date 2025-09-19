package net.bytebuddy.pool;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.ref.SoftReference;
import java.lang.reflect.GenericSignatureFormatError;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nonnull;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.TypeVariableSource;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.PackageDescription;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.RecordComponentList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.ClassReader;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.FieldVisitor;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.RecordComponentVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.jar.asm.TypePath;
import net.bytebuddy.jar.asm.TypeReference;
import net.bytebuddy.jar.asm.signature.SignatureReader;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.nullability.UnknownNull;

public interface TypePool {
   void clear();

   Resolution describe(String var1);

   @HashCodeAndEqualsPlugin.Enhance
   public abstract static class AbstractBase implements TypePool {
      private static final String ARRAY_SYMBOL = "[";
      protected static final Map<String, String> PRIMITIVE_DESCRIPTORS;
      protected static final Map<String, TypeDescription> PRIMITIVE_TYPES;
      protected final CacheProvider cacheProvider;

      static {
         HashMap var6 = new HashMap();
         HashMap var12 = new HashMap();
         Class var2 = Boolean.TYPE;
         int var0 = 0;
         Class var7 = Byte.TYPE;
         Class var3 = Short.TYPE;
         Class var9 = Character.TYPE;
         Class var4 = Integer.TYPE;
         Class var1 = Long.TYPE;
         Class var10 = Float.TYPE;
         Class var11 = Double.TYPE;

         for(Class var8 = Void.TYPE; var0 < 9; ++var0) {
            Class var5 = (new Class[]{var2, var7, var3, var9, var4, var1, var10, var11, var8})[var0];
            var6.put(var5.getName(), TypeDescription.ForLoadedType.of(var5));
            var12.put(Type.getDescriptor(var5), var5.getName());
         }

         PRIMITIVE_TYPES = Collections.unmodifiableMap(var6);
         PRIMITIVE_DESCRIPTORS = Collections.unmodifiableMap(var12);
      }

      protected AbstractBase(CacheProvider var1) {
         this.cacheProvider = var1;
      }

      public void clear() {
         this.cacheProvider.clear();
      }

      public Resolution describe(String var1) {
         if (var1.contains("/")) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var1);
            var7.append(" contains the illegal character '/'");
            throw new IllegalArgumentException(var7.toString());
         } else {
            int var2 = 0;

            String var3;
            for(var3 = var1; var3.startsWith("["); var3 = var3.substring(1)) {
               ++var2;
            }

            var1 = var3;
            if (var2 > 0) {
               var1 = (String)PRIMITIVE_DESCRIPTORS.get(var3);
               if (var1 == null) {
                  var1 = var3.substring(1, var3.length() - 1);
               }
            }

            TypeDescription var5 = (TypeDescription)PRIMITIVE_TYPES.get(var1);
            Object var6;
            if (var5 == null) {
               var6 = this.cacheProvider.find(var1);
            } else {
               var6 = new Resolution.Simple(var5);
            }

            Object var4 = var6;
            if (var6 == null) {
               var4 = this.doCache(var1, this.doDescribe(var1));
            }

            return TypePool.AbstractBase.ArrayTypeResolution.of((Resolution)var4, var2);
         }
      }

      protected Resolution doCache(String var1, Resolution var2) {
         return this.cacheProvider.register(var1, var2);
      }

      protected abstract Resolution doDescribe(String var1);

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.cacheProvider.equals(((AbstractBase)var1).cacheProvider);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.cacheProvider.hashCode();
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ArrayTypeResolution implements Resolution {
         private final int arity;
         private final Resolution resolution;

         protected ArrayTypeResolution(Resolution var1, int var2) {
            this.resolution = var1;
            this.arity = var2;
         }

         protected static Resolution of(Resolution var0, int var1) {
            if (var1 != 0) {
               var0 = new ArrayTypeResolution((Resolution)var0, var1);
            }

            return (Resolution)var0;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.arity;
               ArrayTypeResolution var3 = (ArrayTypeResolution)var1;
               if (var2 != var3.arity) {
                  return false;
               } else {
                  return this.resolution.equals(var3.resolution);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.resolution.hashCode()) * 31 + this.arity;
         }

         public boolean isResolved() {
            return this.resolution.isResolved();
         }

         public TypeDescription resolve() {
            return TypeDescription.ArrayProjection.of(this.resolution.resolve(), this.arity);
         }
      }

      protected interface ComponentTypeReference {
         @MaybeNull
         String NO_ARRAY;

         @MaybeNull
         String resolve();
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class Hierarchical extends AbstractBase {
         private final TypePool parent;

         protected Hierarchical(CacheProvider var1, TypePool var2) {
            super(var1);
            this.parent = var2;
         }

         public void clear() {
            try {
               this.parent.clear();
            } finally {
               super.clear();
            }

         }

         public Resolution describe(String var1) {
            Resolution var2 = this.parent.describe(var1);
            Resolution var3;
            if (var2.isResolved()) {
               var3 = var2;
            } else {
               var3 = super.describe(var1);
            }

            return var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (!super.equals(var1)) {
               return false;
            } else if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.parent.equals(((Hierarchical)var1).parent);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.parent.hashCode();
         }
      }
   }

   public interface CacheProvider {
      @MaybeNull
      Resolution UNRESOLVED;

      void clear();

      @MaybeNull
      Resolution find(String var1);

      Resolution register(String var1, Resolution var2);

      public static class Discriminating implements CacheProvider {
         private final CacheProvider matched;
         private final ElementMatcher<String> matcher;
         private final CacheProvider unmatched;

         public Discriminating(ElementMatcher<String> var1, CacheProvider var2, CacheProvider var3) {
            this.matcher = var1;
            this.matched = var2;
            this.unmatched = var3;
         }

         public void clear() {
            try {
               this.unmatched.clear();
            } finally {
               this.matched.clear();
            }

         }

         @MaybeNull
         public Resolution find(String var1) {
            CacheProvider var2;
            if (this.matcher.matches(var1)) {
               var2 = this.matched;
            } else {
               var2 = this.unmatched;
            }

            return var2.find(var1);
         }

         public Resolution register(String var1, Resolution var2) {
            CacheProvider var3;
            if (this.matcher.matches(var1)) {
               var3 = this.matched;
            } else {
               var3 = this.unmatched;
            }

            return var3.register(var1, var2);
         }
      }

      public static enum NoOp implements CacheProvider {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public void clear() {
         }

         @MaybeNull
         public Resolution find(String var1) {
            return UNRESOLVED;
         }

         public Resolution register(String var1, Resolution var2) {
            return var2;
         }
      }

      public static class Simple implements CacheProvider {
         private final ConcurrentMap<String, Resolution> storage;

         public Simple() {
            this(new ConcurrentHashMap());
         }

         public Simple(ConcurrentMap<String, Resolution> var1) {
            this.storage = var1;
         }

         public static CacheProvider withObjectType() {
            Simple var0 = new Simple();
            var0.register(Object.class.getName(), new Resolution.Simple(TypeDescription.ForLoadedType.of(Object.class)));
            return var0;
         }

         public void clear() {
            this.storage.clear();
         }

         @MaybeNull
         public Resolution find(String var1) {
            return (Resolution)this.storage.get(var1);
         }

         public ConcurrentMap<String, Resolution> getStorage() {
            return this.storage;
         }

         public Resolution register(String var1, Resolution var2) {
            Resolution var3 = (Resolution)this.storage.putIfAbsent(var1, var2);
            if (var3 == null) {
               var3 = var2;
            }

            return var3;
         }

         public static class UsingSoftReference implements CacheProvider {
            private final AtomicReference<SoftReference<Simple>> delegate = new AtomicReference(new SoftReference(new Simple()));

            public void clear() {
               CacheProvider var1 = (CacheProvider)((SoftReference)this.delegate.get()).get();
               if (var1 != null) {
                  var1.clear();
               }

            }

            @MaybeNull
            public Resolution find(String var1) {
               CacheProvider var2 = (CacheProvider)((SoftReference)this.delegate.get()).get();
               Resolution var3;
               if (var2 == null) {
                  var3 = UNRESOLVED;
               } else {
                  var3 = var2.find(var1);
               }

               return var3;
            }

            public Resolution register(String var1, Resolution var2) {
               SoftReference var4 = (SoftReference)this.delegate.get();
               Simple var5 = (Simple)var4.get();
               Simple var3 = var5;
               if (var5 == null) {
                  var5 = new Simple();

                  do {
                     var3 = var5;
                     if (this.delegate.compareAndSet(var4, new SoftReference(var5))) {
                        break;
                     }

                     var4 = (SoftReference)this.delegate.get();
                     var3 = (Simple)var4.get();
                  } while(var3 == null);
               }

               return var3.register(var1, var2);
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ClassLoading extends AbstractBase.Hierarchical {
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ClassLoader classLoader;

      public ClassLoading(CacheProvider var1, TypePool var2, @MaybeNull ClassLoader var3) {
         super(var1, var2);
         this.classLoader = var3;
      }

      public static TypePool of(@MaybeNull ClassLoader var0) {
         return of(var0, TypePool.Empty.INSTANCE);
      }

      public static TypePool of(@MaybeNull ClassLoader var0, TypePool var1) {
         return new ClassLoading(new CacheProvider.Simple(), var1, var0);
      }

      public static TypePool ofBootLoader() {
         return of(ClassLoadingStrategy.BOOTSTRAP_LOADER);
      }

      public static TypePool ofPlatformLoader() {
         return of(ClassLoader.getSystemClassLoader().getParent());
      }

      public static TypePool ofSystemLoader() {
         return of(ClassLoader.getSystemClassLoader());
      }

      protected Resolution doDescribe(String var1) {
         try {
            Resolution.Simple var2 = new Resolution.Simple(TypeDescription.ForLoadedType.of(Class.forName(var1, false, this.classLoader)));
            return var2;
         } catch (ClassNotFoundException var3) {
            return new Resolution.Illegal(var1);
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ClassLoader var2 = this.classLoader;
            ClassLoader var3 = ((ClassLoading)var1).classLoader;
            if (var3 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var3)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            return true;
         }
      }

      public int hashCode() {
         int var2 = super.hashCode() * 31;
         ClassLoader var3 = this.classLoader;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         return var1;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default extends AbstractBase.Hierarchical {
      @AlwaysNull
      private static final MethodVisitor IGNORE_METHOD;
      protected final ClassFileLocator classFileLocator;
      protected final ReaderMode readerMode;

      public Default(CacheProvider var1, ClassFileLocator var2, ReaderMode var3) {
         this(var1, var2, var3, TypePool.Empty.INSTANCE);
      }

      public Default(CacheProvider var1, ClassFileLocator var2, ReaderMode var3, TypePool var4) {
         super(var1, var4);
         this.classFileLocator = var2;
         this.readerMode = var3;
      }

      public static TypePool of(@MaybeNull ClassLoader var0) {
         return of(ClassFileLocator.ForClassLoader.of(var0));
      }

      public static TypePool of(ClassFileLocator var0) {
         return new Default(new CacheProvider.Simple(), var0, TypePool.Default.ReaderMode.FAST);
      }

      public static TypePool ofBootLoader() {
         return of(ClassFileLocator.ForClassLoader.ofBootLoader());
      }

      public static TypePool ofPlatformLoader() {
         return of(ClassFileLocator.ForClassLoader.ofPlatformLoader());
      }

      public static TypePool ofSystemLoader() {
         return of(ClassFileLocator.ForClassLoader.ofSystemLoader());
      }

      private TypeDescription parse(byte[] var1) {
         ClassReader var3 = OpenedClassReader.of(var1);
         TypeExtractor var2 = new TypeExtractor(this);
         var3.accept(var2, this.readerMode.getFlags());
         return var2.toTypeDescription();
      }

      protected Resolution doDescribe(String var1) {
         try {
            ClassFileLocator.Resolution var2 = this.classFileLocator.locate(var1);
            Object var4;
            if (var2.isResolved()) {
               var4 = new Resolution.Simple(this.parse(var2.resolve()));
            } else {
               var4 = new Resolution.Illegal(var1);
            }

            return (Resolution)var4;
         } catch (IOException var3) {
            throw new IllegalStateException("Error while reading class file", var3);
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ReaderMode var2 = this.readerMode;
            Default var3 = (Default)var1;
            if (!var2.equals(var3.readerMode)) {
               return false;
            } else {
               return this.classFileLocator.equals(var3.classFileLocator);
            }
         }
      }

      public int hashCode() {
         return (super.hashCode() * 31 + this.classFileLocator.hashCode()) * 31 + this.readerMode.hashCode();
      }

      protected interface AnnotationRegistrant {
         void onComplete();

         void register(String var1, AnnotationValue<?, ?> var2);

         public abstract static class AbstractBase implements AnnotationRegistrant {
            private final String descriptor;
            private final Map<String, AnnotationValue<?, ?>> values;

            protected AbstractBase(String var1) {
               this.descriptor = var1;
               this.values = new HashMap();
            }

            protected abstract List<LazyTypeDescription.AnnotationToken> getTokens();

            public void onComplete() {
               this.getTokens().add(new LazyTypeDescription.AnnotationToken(this.descriptor, this.values));
            }

            public void register(String var1, AnnotationValue<?, ?> var2) {
               this.values.put(var1, var2);
            }

            protected abstract static class ForTypeVariable extends AbstractBase {
               private final String typePath;

               protected ForTypeVariable(String var1, @MaybeNull TypePath var2) {
                  super(var1);
                  if (var2 == null) {
                     var1 = "";
                  } else {
                     var1 = var2.toString();
                  }

                  this.typePath = var1;
               }

               protected abstract Map<String, List<LazyTypeDescription.AnnotationToken>> getPathMap();

               protected List<LazyTypeDescription.AnnotationToken> getTokens() {
                  Map var3 = this.getPathMap();
                  List var2 = (List)var3.get(this.typePath);
                  Object var1 = var2;
                  if (var2 == null) {
                     var1 = new ArrayList();
                     var3.put(this.typePath, var1);
                  }

                  return (List)var1;
               }

               protected abstract static class WithIndex extends ForTypeVariable {
                  private final int index;

                  protected WithIndex(String var1, @MaybeNull TypePath var2, int var3) {
                     super(var1, var2);
                     this.index = var3;
                  }

                  protected abstract Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> getIndexedPathMap();

                  protected Map<String, List<LazyTypeDescription.AnnotationToken>> getPathMap() {
                     Map var3 = this.getIndexedPathMap();
                     Map var2 = (Map)var3.get(this.index);
                     Object var1 = var2;
                     if (var2 == null) {
                        var1 = new HashMap();
                        var3.put(this.index, var1);
                     }

                     return (Map)var1;
                  }

                  protected abstract static class DoubleIndexed extends WithIndex {
                     private final int preIndex;

                     protected DoubleIndexed(String var1, @MaybeNull TypePath var2, int var3, int var4) {
                        super(var1, var2, var3);
                        this.preIndex = var4;
                     }

                     protected abstract Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> getDoubleIndexedPathMap();

                     protected Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> getIndexedPathMap() {
                        Map var3 = this.getDoubleIndexedPathMap();
                        Map var2 = (Map)var3.get(this.preIndex);
                        Object var1 = var2;
                        if (var2 == null) {
                           var1 = new HashMap();
                           var3.put(this.preIndex, var1);
                        }

                        return (Map)var1;
                     }
                  }
               }
            }
         }

         public static class ForByteCodeElement extends AbstractBase {
            private final List<LazyTypeDescription.AnnotationToken> annotationTokens;

            protected ForByteCodeElement(String var1, List<LazyTypeDescription.AnnotationToken> var2) {
               super(var1);
               this.annotationTokens = var2;
            }

            protected List<LazyTypeDescription.AnnotationToken> getTokens() {
               return this.annotationTokens;
            }

            public static class WithIndex extends AbstractBase {
               private final Map<Integer, List<LazyTypeDescription.AnnotationToken>> annotationTokens;
               private final int index;

               protected WithIndex(String var1, int var2, Map<Integer, List<LazyTypeDescription.AnnotationToken>> var3) {
                  super(var1);
                  this.index = var2;
                  this.annotationTokens = var3;
               }

               protected List<LazyTypeDescription.AnnotationToken> getTokens() {
                  List var2 = (List)this.annotationTokens.get(this.index);
                  Object var1 = var2;
                  if (var2 == null) {
                     var1 = new ArrayList();
                     this.annotationTokens.put(this.index, var1);
                  }

                  return (List)var1;
               }
            }
         }

         public static class ForTypeVariable extends AbstractBase.ForTypeVariable {
            private final Map<String, List<LazyTypeDescription.AnnotationToken>> pathMap;

            protected ForTypeVariable(String var1, @MaybeNull TypePath var2, Map<String, List<LazyTypeDescription.AnnotationToken>> var3) {
               super(var1, var2);
               this.pathMap = var3;
            }

            protected Map<String, List<LazyTypeDescription.AnnotationToken>> getPathMap() {
               return this.pathMap;
            }

            public static class WithIndex extends AbstractBase.ForTypeVariable.WithIndex {
               private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> indexedPathMap;

               protected WithIndex(String var1, @MaybeNull TypePath var2, int var3, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> var4) {
                  super(var1, var2, var3);
                  this.indexedPathMap = var4;
               }

               protected Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> getIndexedPathMap() {
                  return this.indexedPathMap;
               }

               public static class DoubleIndexed extends AbstractBase.ForTypeVariable.WithIndex.DoubleIndexed {
                  private final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> doubleIndexedPathMap;

                  protected DoubleIndexed(String var1, @MaybeNull TypePath var2, int var3, int var4, Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> var5) {
                     super(var1, var2, var3, var4);
                     this.doubleIndexedPathMap = var5;
                  }

                  protected Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> getDoubleIndexedPathMap() {
                     return this.doubleIndexedPathMap;
                  }
               }
            }
         }
      }

      protected interface ComponentTypeLocator {
         AbstractBase.ComponentTypeReference bind(String var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForAnnotationProperty implements ComponentTypeLocator {
            private final String annotationName;
            private final TypePool typePool;

            public ForAnnotationProperty(TypePool var1, String var2) {
               this.typePool = var1;
               this.annotationName = var2.substring(1, var2.length() - 1).replace('/', '.');
            }

            public AbstractBase.ComponentTypeReference bind(String var1) {
               return new Bound(this, var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.annotationName;
                  ForAnnotationProperty var3 = (ForAnnotationProperty)var1;
                  if (!var2.equals(var3.annotationName)) {
                     return false;
                  } else {
                     return this.typePool.equals(var3.typePool);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.typePool.hashCode()) * 31 + this.annotationName.hashCode();
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class Bound implements AbstractBase.ComponentTypeReference {
               private final String name;
               final ForAnnotationProperty this$0;

               protected Bound(ForAnnotationProperty var1, String var2) {
                  this.this$0 = var1;
                  this.name = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.name;
                     Bound var3 = (Bound)var1;
                     if (!var2.equals(var3.name)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.this$0.hashCode();
               }

               @MaybeNull
               public String resolve() {
                  TypeDescription var1 = ((MethodDescription.InDefinedShape)((MethodList)this.this$0.typePool.describe(this.this$0.annotationName).resolve().getDeclaredMethods().filter(ElementMatchers.named(this.name))).getOnly()).getReturnType().asErasure().getComponentType();
                  String var2;
                  if (var1 == null) {
                     var2 = NO_ARRAY;
                  } else {
                     var2 = var1.getName();
                  }

                  return var2;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForArrayType implements ComponentTypeLocator, AbstractBase.ComponentTypeReference {
            private final String componentType;

            public ForArrayType(String var1) {
               var1 = Type.getMethodType(var1).getReturnType().getClassName();
               this.componentType = var1.substring(0, var1.length() - 2);
            }

            public AbstractBase.ComponentTypeReference bind(String var1) {
               return this;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.componentType.equals(((ForArrayType)var1).componentType);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.componentType.hashCode();
            }

            public String resolve() {
               return this.componentType;
            }
         }

         public static enum Illegal implements ComponentTypeLocator {
            private static final Illegal[] $VALUES;
            INSTANCE;

            static {
               Illegal var0 = new Illegal("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Illegal[]{var0};
            }

            public AbstractBase.ComponentTypeReference bind(String var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unexpected lookup of component type for ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            }
         }
      }

      protected static class GenericTypeExtractor extends GenericTypeRegistrant.RejectingSignatureVisitor implements GenericTypeRegistrant {
         private final GenericTypeRegistrant genericTypeRegistrant;
         @UnknownNull
         private IncompleteToken incompleteToken;

         protected GenericTypeExtractor(GenericTypeRegistrant var1) {
            this.genericTypeRegistrant = var1;
         }

         public void register(LazyTypeDescription.GenericTypeToken var1) {
            this.genericTypeRegistrant.register(new LazyTypeDescription.GenericTypeToken.ForGenericArray(var1));
         }

         public SignatureVisitor visitArrayType() {
            return new GenericTypeExtractor(this);
         }

         public void visitBaseType(char var1) {
            this.genericTypeRegistrant.register(TypePool.Default.LazyTypeDescription.GenericTypeToken.ForPrimitiveType.of(var1));
         }

         public void visitClassType(String var1) {
            this.incompleteToken = new IncompleteToken.ForTopLevelType(var1);
         }

         public void visitEnd() {
            this.genericTypeRegistrant.register(this.incompleteToken.toToken());
         }

         public void visitInnerClassType(String var1) {
            this.incompleteToken = new IncompleteToken.ForInnerClass(var1, this.incompleteToken);
         }

         public SignatureVisitor visitTypeArgument(char var1) {
            if (var1 != '+') {
               if (var1 != '-') {
                  if (var1 == '=') {
                     return this.incompleteToken.appendDirectBound();
                  } else {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Unknown wildcard: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
                  }
               } else {
                  return this.incompleteToken.appendLowerBound();
               }
            } else {
               return this.incompleteToken.appendUpperBound();
            }
         }

         public void visitTypeArgument() {
            this.incompleteToken.appendPlaceholder();
         }

         public void visitTypeVariable(String var1) {
            this.genericTypeRegistrant.register(new LazyTypeDescription.GenericTypeToken.ForTypeVariable(var1));
         }

         protected abstract static class ForSignature<T extends LazyTypeDescription.GenericTypeToken.Resolution> extends GenericTypeRegistrant.RejectingSignatureVisitor implements GenericTypeRegistrant {
            @UnknownNull
            protected List<LazyTypeDescription.GenericTypeToken> currentBounds;
            @MaybeNull
            protected String currentTypeParameter;
            protected final List<LazyTypeDescription.GenericTypeToken.OfFormalTypeVariable> typeVariableTokens = new ArrayList();

            public ForSignature() {
            }

            protected static <S extends LazyTypeDescription.GenericTypeToken.Resolution> S extract(String var0, ForSignature<S> var1) {
               (new SignatureReader(var0)).accept(var1);
               return var1.resolve();
            }

            protected void collectTypeParameter() {
               String var1 = this.currentTypeParameter;
               if (var1 != null) {
                  this.typeVariableTokens.add(new LazyTypeDescription.GenericTypeToken.ForTypeVariable.Formal(var1, this.currentBounds));
               }

            }

            public void register(LazyTypeDescription.GenericTypeToken var1) {
               List var2 = this.currentBounds;
               if (var2 != null) {
                  var2.add(var1);
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Did not expect ");
                  var3.append(var1);
                  var3.append(" before finding formal parameter");
                  throw new IllegalStateException(var3.toString());
               }
            }

            public abstract T resolve();

            public SignatureVisitor visitClassBound() {
               return new GenericTypeExtractor(this);
            }

            public void visitFormalTypeParameter(String var1) {
               this.collectTypeParameter();
               this.currentTypeParameter = var1;
               this.currentBounds = new ArrayList();
            }

            public SignatureVisitor visitInterfaceBound() {
               return new GenericTypeExtractor(this);
            }

            protected static class OfField implements GenericTypeRegistrant {
               @UnknownNull
               private LazyTypeDescription.GenericTypeToken fieldTypeToken;

               public static LazyTypeDescription.GenericTypeToken.Resolution.ForField extract(@MaybeNull String var0) {
                  if (var0 == null) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
                  } else {
                     SignatureReader var2 = new SignatureReader(var0);
                     OfField var4 = new OfField();

                     try {
                        GenericTypeExtractor var1 = new GenericTypeExtractor(var4);
                        var2.acceptType(var1);
                        LazyTypeDescription.GenericTypeToken.Resolution.ForField var5 = var4.resolve();
                        return var5;
                     } catch (RuntimeException var3) {
                        return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                     }
                  }
               }

               public void register(LazyTypeDescription.GenericTypeToken var1) {
                  this.fieldTypeToken = var1;
               }

               protected LazyTypeDescription.GenericTypeToken.Resolution.ForField resolve() {
                  return new LazyTypeDescription.GenericTypeToken.Resolution.ForField.Tokenized(this.fieldTypeToken);
               }
            }

            protected static class OfMethod extends ForSignature<LazyTypeDescription.GenericTypeToken.Resolution.ForMethod> {
               private final List<LazyTypeDescription.GenericTypeToken> exceptionTypeTokens = new ArrayList();
               private final List<LazyTypeDescription.GenericTypeToken> parameterTypeTokens = new ArrayList();
               @UnknownNull
               private LazyTypeDescription.GenericTypeToken returnTypeToken;

               public OfMethod() {
               }

               public static LazyTypeDescription.GenericTypeToken.Resolution.ForMethod extract(@MaybeNull String var0) {
                  boolean var10001;
                  Object var5;
                  if (var0 == null) {
                     try {
                        var5 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
                     } catch (RuntimeException var4) {
                        var10001 = false;
                        return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                     }
                  } else {
                     try {
                        OfMethod var1 = new OfMethod();
                        var5 = (LazyTypeDescription.GenericTypeToken.Resolution.ForMethod)TypePool.Default.GenericTypeExtractor.ForSignature.extract(var0, var1);
                     } catch (RuntimeException var3) {
                        var10001 = false;
                        return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                     }
                  }

                  try {
                     return (LazyTypeDescription.GenericTypeToken.Resolution.ForMethod)var5;
                  } catch (RuntimeException var2) {
                     var10001 = false;
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                  }
               }

               public LazyTypeDescription.GenericTypeToken.Resolution.ForMethod resolve() {
                  return new LazyTypeDescription.GenericTypeToken.Resolution.ForMethod.Tokenized(this.returnTypeToken, this.parameterTypeTokens, this.exceptionTypeTokens, this.typeVariableTokens);
               }

               public SignatureVisitor visitExceptionType() {
                  return new GenericTypeExtractor(new ExceptionTypeRegistrant(this));
               }

               public SignatureVisitor visitParameterType() {
                  return new GenericTypeExtractor(new ParameterTypeRegistrant(this));
               }

               public SignatureVisitor visitReturnType() {
                  this.collectTypeParameter();
                  return new GenericTypeExtractor(new ReturnTypeTypeRegistrant(this));
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class ExceptionTypeRegistrant implements GenericTypeRegistrant {
                  final OfMethod this$0;

                  protected ExceptionTypeRegistrant(OfMethod var1) {
                     this.this$0 = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.this$0.equals(((ExceptionTypeRegistrant)var1).this$0);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.this$0.hashCode();
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.exceptionTypeTokens.add(var1);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class ParameterTypeRegistrant implements GenericTypeRegistrant {
                  final OfMethod this$0;

                  protected ParameterTypeRegistrant(OfMethod var1) {
                     this.this$0 = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.this$0.equals(((ParameterTypeRegistrant)var1).this$0);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.this$0.hashCode();
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.parameterTypeTokens.add(var1);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class ReturnTypeTypeRegistrant implements GenericTypeRegistrant {
                  final OfMethod this$0;

                  protected ReturnTypeTypeRegistrant(OfMethod var1) {
                     this.this$0 = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.this$0.equals(((ReturnTypeTypeRegistrant)var1).this$0);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.this$0.hashCode();
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.returnTypeToken = var1;
                  }
               }
            }

            protected static class OfRecordComponent implements GenericTypeRegistrant {
               @UnknownNull
               private LazyTypeDescription.GenericTypeToken recordComponentType;

               public static LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent extract(@MaybeNull String var0) {
                  if (var0 == null) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
                  } else {
                     SignatureReader var1 = new SignatureReader(var0);
                     OfRecordComponent var4 = new OfRecordComponent();

                     try {
                        GenericTypeExtractor var2 = new GenericTypeExtractor(var4);
                        var1.acceptType(var2);
                        LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent var5 = var4.resolve();
                        return var5;
                     } catch (RuntimeException var3) {
                        return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                     }
                  }
               }

               public void register(LazyTypeDescription.GenericTypeToken var1) {
                  this.recordComponentType = var1;
               }

               protected LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent resolve() {
                  return new LazyTypeDescription.GenericTypeToken.Resolution.ForRecordComponent.Tokenized(this.recordComponentType);
               }
            }

            protected static class OfType extends ForSignature<LazyTypeDescription.GenericTypeToken.Resolution.ForType> {
               private final List<LazyTypeDescription.GenericTypeToken> interfaceTypeTokens = new ArrayList();
               @UnknownNull
               private LazyTypeDescription.GenericTypeToken superClassToken;

               public static LazyTypeDescription.GenericTypeToken.Resolution.ForType extract(@MaybeNull String var0) {
                  boolean var10001;
                  Object var5;
                  if (var0 == null) {
                     try {
                        var5 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
                     } catch (RuntimeException var4) {
                        var10001 = false;
                        return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                     }
                  } else {
                     try {
                        OfType var1 = new OfType();
                        var5 = (LazyTypeDescription.GenericTypeToken.Resolution.ForType)TypePool.Default.GenericTypeExtractor.ForSignature.extract(var0, var1);
                     } catch (RuntimeException var3) {
                        var10001 = false;
                        return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                     }
                  }

                  try {
                     return (LazyTypeDescription.GenericTypeToken.Resolution.ForType)var5;
                  } catch (RuntimeException var2) {
                     var10001 = false;
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Malformed.INSTANCE;
                  }
               }

               public LazyTypeDescription.GenericTypeToken.Resolution.ForType resolve() {
                  return new LazyTypeDescription.GenericTypeToken.Resolution.ForType.Tokenized(this.superClassToken, this.interfaceTypeTokens, this.typeVariableTokens);
               }

               public SignatureVisitor visitInterface() {
                  return new GenericTypeExtractor(new InterfaceTypeRegistrant(this));
               }

               public SignatureVisitor visitSuperclass() {
                  this.collectTypeParameter();
                  return new GenericTypeExtractor(new SuperClassRegistrant(this));
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class InterfaceTypeRegistrant implements GenericTypeRegistrant {
                  final OfType this$0;

                  protected InterfaceTypeRegistrant(OfType var1) {
                     this.this$0 = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.this$0.equals(((InterfaceTypeRegistrant)var1).this$0);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.this$0.hashCode();
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.interfaceTypeTokens.add(var1);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class SuperClassRegistrant implements GenericTypeRegistrant {
                  final OfType this$0;

                  protected SuperClassRegistrant(OfType var1) {
                     this.this$0 = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.this$0.equals(((SuperClassRegistrant)var1).this$0);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.this$0.hashCode();
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.superClassToken = var1;
                  }
               }
            }
         }

         protected interface IncompleteToken {
            SignatureVisitor appendDirectBound();

            SignatureVisitor appendLowerBound();

            void appendPlaceholder();

            SignatureVisitor appendUpperBound();

            String getName();

            boolean isParameterized();

            LazyTypeDescription.GenericTypeToken toToken();

            public abstract static class AbstractBase implements IncompleteToken {
               protected final List<LazyTypeDescription.GenericTypeToken> parameters = new ArrayList();

               public SignatureVisitor appendDirectBound() {
                  return new GenericTypeExtractor(new ForDirectBound(this));
               }

               public SignatureVisitor appendLowerBound() {
                  return new GenericTypeExtractor(new ForLowerBound(this));
               }

               public void appendPlaceholder() {
                  this.parameters.add(TypePool.Default.LazyTypeDescription.GenericTypeToken.ForUnboundWildcard.INSTANCE);
               }

               public SignatureVisitor appendUpperBound() {
                  return new GenericTypeExtractor(new ForUpperBound(this));
               }

               protected class ForDirectBound implements GenericTypeRegistrant {
                  final AbstractBase this$0;

                  protected ForDirectBound(AbstractBase var1) {
                     this.this$0 = var1;
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.parameters.add(var1);
                  }
               }

               protected class ForLowerBound implements GenericTypeRegistrant {
                  final AbstractBase this$0;

                  protected ForLowerBound(AbstractBase var1) {
                     this.this$0 = var1;
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.parameters.add(new LazyTypeDescription.GenericTypeToken.ForLowerBoundWildcard(var1));
                  }
               }

               protected class ForUpperBound implements GenericTypeRegistrant {
                  final AbstractBase this$0;

                  protected ForUpperBound(AbstractBase var1) {
                     this.this$0 = var1;
                  }

                  public void register(LazyTypeDescription.GenericTypeToken var1) {
                     this.this$0.parameters.add(new LazyTypeDescription.GenericTypeToken.ForUpperBoundWildcard(var1));
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForInnerClass extends AbstractBase {
               private static final char INNER_CLASS_SEPARATOR = '$';
               private final String internalName;
               private final IncompleteToken outerTypeToken;

               public ForInnerClass(String var1, IncompleteToken var2) {
                  this.internalName = var1;
                  this.outerTypeToken = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.internalName;
                     ForInnerClass var3 = (ForInnerClass)var1;
                     if (!var2.equals(var3.internalName)) {
                        return false;
                     } else {
                        return this.outerTypeToken.equals(var3.outerTypeToken);
                     }
                  }
               }

               public String getName() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append(this.outerTypeToken.getName());
                  var1.append('$');
                  var1.append(this.internalName.replace('/', '.'));
                  return var1.toString();
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.internalName.hashCode()) * 31 + this.outerTypeToken.hashCode();
               }

               public boolean isParameterized() {
                  boolean var1;
                  if (this.parameters.isEmpty() && this.outerTypeToken.isParameterized()) {
                     var1 = false;
                  } else {
                     var1 = true;
                  }

                  return var1;
               }

               public LazyTypeDescription.GenericTypeToken toToken() {
                  Object var1;
                  if (!this.isParameterized() && !this.outerTypeToken.isParameterized()) {
                     var1 = new LazyTypeDescription.GenericTypeToken.ForRawType(this.getName());
                  } else {
                     var1 = new LazyTypeDescription.GenericTypeToken.ForParameterizedType.Nested(this.getName(), this.parameters, this.outerTypeToken.toToken());
                  }

                  return (LazyTypeDescription.GenericTypeToken)var1;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTopLevelType extends AbstractBase {
               private final String internalName;

               public ForTopLevelType(String var1) {
                  this.internalName = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.internalName.equals(((ForTopLevelType)var1).internalName);
                  }
               }

               public String getName() {
                  return this.internalName.replace('/', '.');
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.internalName.hashCode();
               }

               public boolean isParameterized() {
                  return this.parameters.isEmpty() ^ true;
               }

               public LazyTypeDescription.GenericTypeToken toToken() {
                  Object var1;
                  if (this.isParameterized()) {
                     var1 = new LazyTypeDescription.GenericTypeToken.ForParameterizedType(this.getName(), this.parameters);
                  } else {
                     var1 = new LazyTypeDescription.GenericTypeToken.ForRawType(this.getName());
                  }

                  return (LazyTypeDescription.GenericTypeToken)var1;
               }
            }
         }
      }

      protected interface GenericTypeRegistrant {
         void register(LazyTypeDescription.GenericTypeToken var1);

         public static class RejectingSignatureVisitor extends SignatureVisitor {
            private static final String MESSAGE = "Unexpected token in generic signature";

            public RejectingSignatureVisitor() {
               super(OpenedClassReader.ASM_API);
            }

            public SignatureVisitor visitArrayType() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitBaseType(char var1) {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitClassBound() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitClassType(String var1) {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitEnd() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitExceptionType() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitFormalTypeParameter(String var1) {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitInnerClassType(String var1) {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitInterface() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitInterfaceBound() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitParameterType() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitReturnType() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitSuperclass() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public SignatureVisitor visitTypeArgument(char var1) {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitTypeArgument() {
               throw new IllegalStateException("Unexpected token in generic signature");
            }

            public void visitTypeVariable(String var1) {
               throw new IllegalStateException("Unexpected token in generic signature");
            }
         }
      }

      protected static class LazyTypeDescription extends TypeDescription.AbstractBase.OfSimpleType {
         @AlwaysNull
         private static final String NO_TYPE;
         private final int actualModifiers;
         private final List<AnnotationToken> annotationTokens;
         private final boolean anonymousType;
         private final ClassFileVersion classFileVersion;
         private final List<String> declaredTypes;
         @MaybeNull
         private final String declaringTypeName;
         private final List<FieldToken> fieldTokens;
         @MaybeNull
         private final String genericSignature;
         private final Map<Integer, Map<String, List<AnnotationToken>>> interfaceAnnotationTokens;
         private final List<String> interfaceTypeDescriptors;
         private final List<MethodToken> methodTokens;
         private final int modifiers;
         private final String name;
         @MaybeNull
         private final String nestHost;
         private final List<String> nestMembers;
         private final List<String> permittedSubclasses;
         private final List<RecordComponentToken> recordComponentTokens;
         private final GenericTypeToken.Resolution.ForType signatureResolution;
         private final Map<String, List<AnnotationToken>> superClassAnnotationTokens;
         @MaybeNull
         private final String superClassDescriptor;
         private final TypeContainment typeContainment;
         private final TypePool typePool;
         private final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens;
         private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundsAnnotationTokens;

         protected LazyTypeDescription(TypePool var1, int var2, int var3, String var4, @MaybeNull String var5, @MaybeNull String[] var6, @MaybeNull String var7, TypeContainment var8, @MaybeNull String var9, List<String> var10, boolean var11, @MaybeNull String var12, List<String> var13, Map<String, List<AnnotationToken>> var14, Map<Integer, Map<String, List<AnnotationToken>>> var15, Map<Integer, Map<String, List<AnnotationToken>>> var16, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var17, List<AnnotationToken> var18, List<FieldToken> var19, List<MethodToken> var20, List<RecordComponentToken> var21, List<String> var22, ClassFileVersion var23) {
            this.typePool = var1;
            this.actualModifiers = var2 & -33;
            this.modifiers = -131105 & var3;
            this.name = Type.getObjectType(var4).getClassName();
            String var24;
            if (var5 == null) {
               var24 = NO_TYPE;
            } else {
               var24 = Type.getObjectType(var5).getDescriptor();
            }

            this.superClassDescriptor = var24;
            this.genericSignature = var7;
            Object var25;
            if (RAW_TYPES) {
               var25 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
            } else {
               var25 = TypePool.Default.GenericTypeExtractor.ForSignature.OfType.extract(var7);
            }

            this.signatureResolution = (GenericTypeToken.Resolution.ForType)var25;
            if (var6 == null) {
               this.interfaceTypeDescriptors = Collections.emptyList();
            } else {
               this.interfaceTypeDescriptors = new ArrayList(var6.length);
               var3 = var6.length;

               for(var2 = 0; var2 < var3; ++var2) {
                  var24 = var6[var2];
                  this.interfaceTypeDescriptors.add(Type.getObjectType(var24).getDescriptor());
               }
            }

            this.typeContainment = var8;
            if (var9 == null) {
               var24 = NO_TYPE;
            } else {
               var24 = var9.replace('/', '.');
            }

            this.declaringTypeName = var24;
            this.declaredTypes = var10;
            this.anonymousType = var11;
            if (var12 == null) {
               var24 = NO_TYPE;
            } else {
               var24 = Type.getObjectType(var12).getClassName();
            }

            this.nestHost = var24;
            this.nestMembers = new ArrayList(var13.size());
            Iterator var27 = var13.iterator();

            while(var27.hasNext()) {
               var4 = (String)var27.next();
               this.nestMembers.add(Type.getObjectType(var4).getClassName());
            }

            this.superClassAnnotationTokens = var14;
            this.interfaceAnnotationTokens = var15;
            this.typeVariableAnnotationTokens = var16;
            this.typeVariableBoundsAnnotationTokens = var17;
            this.annotationTokens = var18;
            this.fieldTokens = var19;
            this.methodTokens = var20;
            this.recordComponentTokens = var21;
            this.permittedSubclasses = new ArrayList(var22.size());
            Iterator var26 = var22.iterator();

            while(var26.hasNext()) {
               var24 = (String)var26.next();
               this.permittedSubclasses.add(Type.getObjectType(var24).getDescriptor());
            }

            this.classFileVersion = var23;
         }

         public int getActualModifiers(boolean var1) {
            int var2;
            if (var1) {
               var2 = this.actualModifiers | 32;
            } else {
               var2 = this.actualModifiers;
            }

            return var2;
         }

         public ClassFileVersion getClassFileVersion() {
            return this.classFileVersion;
         }

         public AnnotationList getDeclaredAnnotations() {
            return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asList(this.typePool, this.annotationTokens);
         }

         public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
            return new FieldTokenList(this);
         }

         public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
            return new MethodTokenList(this);
         }

         public TypeList getDeclaredTypes() {
            return new LazyTypeList(this.typePool, this.declaredTypes);
         }

         @MaybeNull
         public TypeDescription getDeclaringType() {
            String var1 = this.declaringTypeName;
            TypeDescription var2;
            if (var1 == null) {
               var2 = TypeDescription.UNDEFINED;
            } else {
               var2 = this.typePool.describe(var1).resolve();
            }

            return var2;
         }

         @MaybeNull
         public MethodDescription.InDefinedShape getEnclosingMethod() {
            return this.typeContainment.getEnclosingMethod(this.typePool);
         }

         @MaybeNull
         public TypeDescription getEnclosingType() {
            return this.typeContainment.getEnclosingType(this.typePool);
         }

         @MaybeNull
         public String getGenericSignature() {
            return this.genericSignature;
         }

         public TypeList.Generic getInterfaces() {
            return this.signatureResolution.resolveInterfaceTypes(this.interfaceTypeDescriptors, this.typePool, this.interfaceAnnotationTokens, this);
         }

         public int getModifiers() {
            return this.modifiers;
         }

         public String getName() {
            return this.name;
         }

         public TypeDescription getNestHost() {
            String var1 = this.nestHost;
            Object var2;
            if (var1 == null) {
               var2 = this;
            } else {
               var2 = this.typePool.describe(var1).resolve();
            }

            return (TypeDescription)var2;
         }

         public TypeList getNestMembers() {
            String var1 = this.nestHost;
            Object var2;
            if (var1 == null) {
               var2 = new LazyNestMemberList(this, this.typePool, this.nestMembers);
            } else {
               var2 = this.typePool.describe(var1).resolve().getNestMembers();
            }

            return (TypeList)var2;
         }

         @MaybeNull
         public PackageDescription getPackage() {
            String var2 = this.getName();
            int var1 = var2.lastIndexOf(46);
            TypePool var3 = this.typePool;
            if (var1 == -1) {
               var2 = "";
            } else {
               var2 = var2.substring(0, var1);
            }

            return new LazyPackageDescription(var3, var2);
         }

         public TypeList getPermittedSubtypes() {
            return new LazyTypeList(this.typePool, this.permittedSubclasses);
         }

         public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
            return new RecordComponentTokenList(this);
         }

         @MaybeNull
         public TypeDescription.Generic getSuperClass() {
            TypeDescription.Generic var1;
            if (this.superClassDescriptor != null && !this.isInterface()) {
               var1 = this.signatureResolution.resolveSuperClass(this.superClassDescriptor, this.typePool, this.superClassAnnotationTokens, this);
            } else {
               var1 = TypeDescription.Generic.UNDEFINED;
            }

            return var1;
         }

         public TypeList.Generic getTypeVariables() {
            return this.signatureResolution.resolveTypeVariables(this.typePool, this, this.typeVariableAnnotationTokens, this.typeVariableBoundsAnnotationTokens);
         }

         public boolean isAnonymousType() {
            return this.anonymousType;
         }

         public boolean isLocalType() {
            boolean var1;
            if (!this.anonymousType && this.typeContainment.isLocalType()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean isRecord() {
            boolean var1;
            if ((this.actualModifiers & 65536) != 0 && JavaType.RECORD.getTypeStub().getDescriptor().equals(this.superClassDescriptor)) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean isSealed() {
            return this.permittedSubclasses.isEmpty() ^ true;
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class AnnotationToken {
            private final String descriptor;
            private final Map<String, AnnotationValue<?, ?>> values;

            protected AnnotationToken(String var1, Map<String, AnnotationValue<?, ?>> var2) {
               this.descriptor = var1;
               this.values = var2;
            }

            private Resolution toAnnotationDescription(TypePool var1) {
               Resolution var2 = var1.describe(this.getBinaryName());
               Object var3;
               if (var2.isResolved()) {
                  var3 = new Resolution.Simple(new LazyAnnotationDescription(var1, var2.resolve(), this.values));
               } else {
                  var3 = new Resolution.Illegal(this.getBinaryName());
               }

               return (Resolution)var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.descriptor;
                  AnnotationToken var3 = (AnnotationToken)var1;
                  if (!var2.equals(var3.descriptor)) {
                     return false;
                  } else {
                     return this.values.equals(var3.values);
                  }
               }
            }

            protected String getBinaryName() {
               String var1 = this.descriptor;
               return var1.substring(1, var1.length() - 1).replace('/', '.');
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.descriptor.hashCode()) * 31 + this.values.hashCode();
            }

            protected interface Resolution {
               boolean isResolved();

               AnnotationDescription resolve();

               @HashCodeAndEqualsPlugin.Enhance
               public static class Illegal implements Resolution {
                  private final String annotationType;

                  public Illegal(String var1) {
                     this.annotationType = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.annotationType.equals(((Illegal)var1).annotationType);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.annotationType.hashCode();
                  }

                  public boolean isResolved() {
                     return false;
                  }

                  public AnnotationDescription resolve() {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Annotation type is not available: ");
                     var1.append(this.annotationType);
                     throw new IllegalStateException(var1.toString());
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Simple implements Resolution {
                  private final AnnotationDescription annotationDescription;

                  protected Simple(AnnotationDescription var1) {
                     this.annotationDescription = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.annotationDescription.equals(((Simple)var1).annotationDescription);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.annotationDescription.hashCode();
                  }

                  public boolean isResolved() {
                     return true;
                  }

                  public AnnotationDescription resolve() {
                     return this.annotationDescription;
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class FieldToken {
            private final List<AnnotationToken> annotationTokens;
            private final String descriptor;
            @UnknownNull
            private final String genericSignature;
            private final int modifiers;
            private final String name;
            private final GenericTypeToken.Resolution.ForField signatureResolution;
            private final Map<String, List<AnnotationToken>> typeAnnotationTokens;

            protected FieldToken(String var1, int var2, String var3, @MaybeNull String var4, Map<String, List<AnnotationToken>> var5, List<AnnotationToken> var6) {
               this.modifiers = var2 & -131073;
               this.name = var1;
               this.descriptor = var3;
               this.genericSignature = var4;
               Object var7;
               if (TypeDescription.AbstractBase.RAW_TYPES) {
                  var7 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
               } else {
                  var7 = TypePool.Default.GenericTypeExtractor.ForSignature.OfField.extract(var4);
               }

               this.signatureResolution = (GenericTypeToken.Resolution.ForField)var7;
               this.typeAnnotationTokens = var5;
               this.annotationTokens = var6;
            }

            private LazyFieldDescription toFieldDescription(LazyTypeDescription var1) {
               return var1.new LazyFieldDescription(var1, this.name, this.modifiers, this.descriptor, this.genericSignature, this.signatureResolution, this.typeAnnotationTokens, this.annotationTokens);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.modifiers;
                  FieldToken var3 = (FieldToken)var1;
                  if (var2 != var3.modifiers) {
                     return false;
                  } else if (!this.name.equals(var3.name)) {
                     return false;
                  } else if (!this.descriptor.equals(var3.descriptor)) {
                     return false;
                  } else if (!this.genericSignature.equals(var3.genericSignature)) {
                     return false;
                  } else if (!this.signatureResolution.equals(var3.signatureResolution)) {
                     return false;
                  } else if (!this.typeAnnotationTokens.equals(var3.typeAnnotationTokens)) {
                     return false;
                  } else {
                     return this.annotationTokens.equals(var3.annotationTokens);
                  }
               }
            }

            public int hashCode() {
               return ((((((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.modifiers) * 31 + this.descriptor.hashCode()) * 31 + this.genericSignature.hashCode()) * 31 + this.signatureResolution.hashCode()) * 31 + this.typeAnnotationTokens.hashCode()) * 31 + this.annotationTokens.hashCode();
            }
         }

         protected class FieldTokenList extends FieldList.AbstractBase<FieldDescription.InDefinedShape> {
            final LazyTypeDescription this$0;

            protected FieldTokenList(LazyTypeDescription var1) {
               this.this$0 = var1;
            }

            public FieldDescription.InDefinedShape get(int var1) {
               return ((FieldToken)this.this$0.fieldTokens.get(var1)).toFieldDescription(this.this$0);
            }

            public int size() {
               return this.this$0.fieldTokens.size();
            }
         }

         protected interface GenericTypeToken {
            char COMPONENT_TYPE_PATH = '[';
            String EMPTY_TYPE_PATH = "";
            char INDEXED_TYPE_DELIMITER = ';';
            char INNER_CLASS_PATH = '.';
            char WILDCARD_TYPE_PATH = '*';

            String getTypePathPrefix();

            boolean isPrimaryBound(TypePool var1);

            TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForGenericArray implements GenericTypeToken {
               private final GenericTypeToken componentTypeToken;

               protected ForGenericArray(GenericTypeToken var1) {
                  this.componentTypeToken = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.componentTypeToken.equals(((ForGenericArray)var1).componentTypeToken);
                  }
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("A generic array type cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.componentTypeToken.hashCode();
               }

               public boolean isPrimaryBound(TypePool var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("A generic array type cannot be a type variable bound: ");
                  var2.append(this);
                  throw new IllegalStateException(var2.toString());
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  return new LazyGenericArray(var1, var2, var3, var4, this.componentTypeToken);
               }

               protected static class LazyGenericArray extends TypeDescription.Generic.OfGenericArray {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final GenericTypeToken componentTypeToken;
                  private final String typePath;
                  private final TypePool typePool;
                  private final TypeVariableSource typeVariableSource;

                  protected LazyGenericArray(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, GenericTypeToken var5) {
                     this.typePool = var1;
                     this.typeVariableSource = var2;
                     this.typePath = var3;
                     this.annotationTokens = var4;
                     this.componentTypeToken = var5;
                  }

                  public TypeDescription.Generic getComponentType() {
                     GenericTypeToken var1 = this.componentTypeToken;
                     TypePool var3 = this.typePool;
                     TypeVariableSource var2 = this.typeVariableSource;
                     StringBuilder var4 = new StringBuilder();
                     var4.append(this.typePath);
                     var4.append('[');
                     return var1.toGenericType(var3, var2, var4.toString(), this.annotationTokens);
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(this.typePath));
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForLowerBoundWildcard implements GenericTypeToken {
               private final GenericTypeToken boundTypeToken;

               protected ForLowerBoundWildcard(GenericTypeToken var1) {
                  this.boundTypeToken = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.boundTypeToken.equals(((ForLowerBoundWildcard)var1).boundTypeToken);
                  }
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("A lower bound wildcard cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.boundTypeToken.hashCode();
               }

               public boolean isPrimaryBound(TypePool var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("A wildcard type cannot be a type variable bound: ");
                  var2.append(this);
                  throw new IllegalStateException(var2.toString());
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  return new LazyLowerBoundWildcard(var1, var2, var3, var4, this.boundTypeToken);
               }

               protected static class LazyLowerBoundWildcard extends TypeDescription.Generic.OfWildcardType {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final GenericTypeToken boundTypeToken;
                  private final String typePath;
                  private final TypePool typePool;
                  private final TypeVariableSource typeVariableSource;

                  protected LazyLowerBoundWildcard(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, GenericTypeToken var5) {
                     this.typePool = var1;
                     this.typeVariableSource = var2;
                     this.typePath = var3;
                     this.annotationTokens = var4;
                     this.boundTypeToken = var5;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(this.typePath));
                  }

                  public TypeList.Generic getLowerBounds() {
                     return new LazyTokenList.ForWildcardBound(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens, this.boundTypeToken);
                  }

                  public TypeList.Generic getUpperBounds() {
                     return new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)});
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForParameterizedType implements GenericTypeToken {
               private final String name;
               private final List<GenericTypeToken> parameterTypeTokens;

               protected ForParameterizedType(String var1, List<GenericTypeToken> var2) {
                  this.name = var1;
                  this.parameterTypeTokens = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.name;
                     ForParameterizedType var3 = (ForParameterizedType)var1;
                     if (!var2.equals(var3.name)) {
                        return false;
                     } else {
                        return this.parameterTypeTokens.equals(var3.parameterTypeTokens);
                     }
                  }
               }

               public String getTypePathPrefix() {
                  return String.valueOf('.');
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.parameterTypeTokens.hashCode();
               }

               public boolean isPrimaryBound(TypePool var1) {
                  return var1.describe(this.name).resolve().isInterface() ^ true;
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  return new LazyParameterizedType(var1, var2, var3, var4, this.name, this.parameterTypeTokens);
               }

               protected static class LazyParameterizedType extends TypeDescription.Generic.OfParameterizedType {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final String name;
                  private final List<GenericTypeToken> parameterTypeTokens;
                  private final String typePath;
                  private final TypePool typePool;
                  private final TypeVariableSource typeVariableSource;

                  protected LazyParameterizedType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, String var5, List<GenericTypeToken> var6) {
                     this.typePool = var1;
                     this.typeVariableSource = var2;
                     this.typePath = var3;
                     this.annotationTokens = var4;
                     this.name = var5;
                     this.parameterTypeTokens = var6;
                  }

                  public TypeDescription asErasure() {
                     return this.typePool.describe(this.name).resolve();
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(this.typePath));
                  }

                  @MaybeNull
                  public TypeDescription.Generic getOwnerType() {
                     TypeDescription var1 = this.typePool.describe(this.name).resolve().getEnclosingType();
                     TypeDescription.Generic var2;
                     if (var1 == null) {
                        var2 = TypeDescription.Generic.UNDEFINED;
                     } else {
                        var2 = var1.asGenericType();
                     }

                     return var2;
                  }

                  public TypeList.Generic getTypeArguments() {
                     return new LazyTokenList(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens, this.parameterTypeTokens);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Nested implements GenericTypeToken {
                  private final String name;
                  private final GenericTypeToken ownerTypeToken;
                  private final List<GenericTypeToken> parameterTypeTokens;

                  protected Nested(String var1, List<GenericTypeToken> var2, GenericTypeToken var3) {
                     this.name = var1;
                     this.parameterTypeTokens = var2;
                     this.ownerTypeToken = var3;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        String var2 = this.name;
                        Nested var3 = (Nested)var1;
                        if (!var2.equals(var3.name)) {
                           return false;
                        } else if (!this.parameterTypeTokens.equals(var3.parameterTypeTokens)) {
                           return false;
                        } else {
                           return this.ownerTypeToken.equals(var3.ownerTypeToken);
                        }
                     }
                  }

                  public String getTypePathPrefix() {
                     StringBuilder var1 = new StringBuilder();
                     var1.append(this.ownerTypeToken.getTypePathPrefix());
                     var1.append('.');
                     return var1.toString();
                  }

                  public int hashCode() {
                     return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.parameterTypeTokens.hashCode()) * 31 + this.ownerTypeToken.hashCode();
                  }

                  public boolean isPrimaryBound(TypePool var1) {
                     return var1.describe(this.name).resolve().isInterface() ^ true;
                  }

                  public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                     return new LazyParameterizedType(var1, var2, var3, var4, this.name, this.parameterTypeTokens, this.ownerTypeToken);
                  }

                  protected static class LazyParameterizedType extends TypeDescription.Generic.OfParameterizedType {
                     private final Map<String, List<AnnotationToken>> annotationTokens;
                     private final String name;
                     private final GenericTypeToken ownerTypeToken;
                     private final List<GenericTypeToken> parameterTypeTokens;
                     private final String typePath;
                     private final TypePool typePool;
                     private final TypeVariableSource typeVariableSource;

                     protected LazyParameterizedType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, String var5, List<GenericTypeToken> var6, GenericTypeToken var7) {
                        this.typePool = var1;
                        this.typeVariableSource = var2;
                        this.typePath = var3;
                        this.annotationTokens = var4;
                        this.name = var5;
                        this.parameterTypeTokens = var6;
                        this.ownerTypeToken = var7;
                     }

                     public TypeDescription asErasure() {
                        return this.typePool.describe(this.name).resolve();
                     }

                     public AnnotationList getDeclaredAnnotations() {
                        TypePool var1 = this.typePool;
                        Map var2 = this.annotationTokens;
                        StringBuilder var3 = new StringBuilder();
                        var3.append(this.typePath);
                        var3.append(this.ownerTypeToken.getTypePathPrefix());
                        return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(var1, (List)var2.get(var3.toString()));
                     }

                     @MaybeNull
                     public TypeDescription.Generic getOwnerType() {
                        return this.ownerTypeToken.toGenericType(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens);
                     }

                     public TypeList.Generic getTypeArguments() {
                        TypePool var1 = this.typePool;
                        TypeVariableSource var3 = this.typeVariableSource;
                        StringBuilder var2 = new StringBuilder();
                        var2.append(this.typePath);
                        var2.append(this.ownerTypeToken.getTypePathPrefix());
                        return new LazyTokenList(var1, var3, var2.toString(), this.annotationTokens, this.parameterTypeTokens);
                     }
                  }
               }
            }

            public static enum ForPrimitiveType implements GenericTypeToken {
               private static final ForPrimitiveType[] $VALUES;
               BOOLEAN,
               BYTE,
               CHAR,
               DOUBLE,
               FLOAT,
               INTEGER,
               LONG,
               SHORT,
               VOID;

               private final TypeDescription typeDescription;

               static {
                  ForPrimitiveType var2 = new ForPrimitiveType("BOOLEAN", 0, Boolean.TYPE);
                  BOOLEAN = var2;
                  ForPrimitiveType var4 = new ForPrimitiveType("BYTE", 1, Byte.TYPE);
                  BYTE = var4;
                  ForPrimitiveType var7 = new ForPrimitiveType("SHORT", 2, Short.TYPE);
                  SHORT = var7;
                  ForPrimitiveType var6 = new ForPrimitiveType("CHAR", 3, Character.TYPE);
                  CHAR = var6;
                  ForPrimitiveType var5 = new ForPrimitiveType("INTEGER", 4, Integer.TYPE);
                  INTEGER = var5;
                  ForPrimitiveType var0 = new ForPrimitiveType("LONG", 5, Long.TYPE);
                  LONG = var0;
                  ForPrimitiveType var8 = new ForPrimitiveType("FLOAT", 6, Float.TYPE);
                  FLOAT = var8;
                  ForPrimitiveType var1 = new ForPrimitiveType("DOUBLE", 7, Double.TYPE);
                  DOUBLE = var1;
                  ForPrimitiveType var3 = new ForPrimitiveType("VOID", 8, Void.TYPE);
                  VOID = var3;
                  $VALUES = new ForPrimitiveType[]{var2, var4, var7, var6, var5, var0, var8, var1, var3};
               }

               private ForPrimitiveType(Class var3) {
                  this.typeDescription = TypeDescription.ForLoadedType.of(var3);
               }

               public static GenericTypeToken of(char var0) {
                  if (var0 != 'F') {
                     if (var0 != 'S') {
                        if (var0 != 'V') {
                           if (var0 != 'Z') {
                              if (var0 != 'I') {
                                 if (var0 != 'J') {
                                    switch (var0) {
                                       case 'B':
                                          return BYTE;
                                       case 'C':
                                          return CHAR;
                                       case 'D':
                                          return DOUBLE;
                                       default:
                                          StringBuilder var1 = new StringBuilder();
                                          var1.append("Not a valid primitive type descriptor: ");
                                          var1.append(var0);
                                          throw new IllegalArgumentException(var1.toString());
                                    }
                                 } else {
                                    return LONG;
                                 }
                              } else {
                                 return INTEGER;
                              }
                           } else {
                              return BOOLEAN;
                           }
                        } else {
                           return VOID;
                        }
                     } else {
                        return SHORT;
                     }
                  } else {
                     return FLOAT;
                  }
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("A primitive type cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public boolean isPrimaryBound(TypePool var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("A primitive type cannot be a type variable bound: ");
                  var2.append(this);
                  throw new IllegalStateException(var2.toString());
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  return new LazyPrimitiveType(var1, var3, var4, this.typeDescription);
               }

               protected static class LazyPrimitiveType extends TypeDescription.Generic.OfNonGenericType {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final TypeDescription typeDescription;
                  private final String typePath;
                  private final TypePool typePool;

                  protected LazyPrimitiveType(TypePool var1, String var2, Map<String, List<AnnotationToken>> var3, TypeDescription var4) {
                     this.typePool = var1;
                     this.typePath = var2;
                     this.annotationTokens = var3;
                     this.typeDescription = var4;
                  }

                  public TypeDescription asErasure() {
                     return this.typeDescription;
                  }

                  @MaybeNull
                  public TypeDescription.Generic getComponentType() {
                     return TypeDescription.Generic.UNDEFINED;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(this.typePath));
                  }

                  @MaybeNull
                  public TypeDescription.Generic getOwnerType() {
                     return TypeDescription.Generic.UNDEFINED;
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForRawType implements GenericTypeToken {
               private final String name;

               protected ForRawType(String var1) {
                  this.name = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.name.equals(((ForRawType)var1).name);
                  }
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("A non-generic type cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.name.hashCode();
               }

               public boolean isPrimaryBound(TypePool var1) {
                  return var1.describe(this.name).resolve().isInterface() ^ true;
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  return new Resolution.Raw.RawAnnotatedType(var1, var3, var4, var1.describe(this.name).resolve());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTypeVariable implements GenericTypeToken {
               private final String symbol;

               protected ForTypeVariable(String var1) {
                  this.symbol = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.symbol.equals(((ForTypeVariable)var1).symbol);
                  }
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("A type variable cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.symbol.hashCode();
               }

               public boolean isPrimaryBound(TypePool var1) {
                  return true;
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  TypeDescription.Generic var5 = var2.findVariable(this.symbol);
                  Object var6;
                  if (var5 == null) {
                     var6 = new UnresolvedTypeVariable(var2, var1, this.symbol, (List)var4.get(var3));
                  } else {
                     var6 = new AnnotatedTypeVariable(var1, (List)var4.get(var3), var5);
                  }

                  return (TypeDescription.Generic)var6;
               }

               protected static class AnnotatedTypeVariable extends TypeDescription.Generic.OfTypeVariable {
                  private final List<AnnotationToken> annotationTokens;
                  private final TypePool typePool;
                  private final TypeDescription.Generic typeVariable;

                  protected AnnotatedTypeVariable(TypePool var1, List<AnnotationToken> var2, TypeDescription.Generic var3) {
                     this.typePool = var1;
                     this.annotationTokens = var2;
                     this.typeVariable = var3;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens);
                  }

                  public String getSymbol() {
                     return this.typeVariable.getSymbol();
                  }

                  public TypeVariableSource getTypeVariableSource() {
                     return this.typeVariable.getTypeVariableSource();
                  }

                  public TypeList.Generic getUpperBounds() {
                     return this.typeVariable.getUpperBounds();
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class Formal implements OfFormalTypeVariable {
                  private final List<GenericTypeToken> boundTypeTokens;
                  private final String symbol;

                  protected Formal(String var1, List<GenericTypeToken> var2) {
                     this.symbol = var1;
                     this.boundTypeTokens = var2;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        String var2 = this.symbol;
                        Formal var3 = (Formal)var1;
                        if (!var2.equals(var3.symbol)) {
                           return false;
                        } else {
                           return this.boundTypeTokens.equals(var3.boundTypeTokens);
                        }
                     }
                  }

                  public int hashCode() {
                     return (this.getClass().hashCode() * 31 + this.symbol.hashCode()) * 31 + this.boundTypeTokens.hashCode();
                  }

                  public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, @MaybeNull Map<String, List<AnnotationToken>> var3, @MaybeNull Map<Integer, Map<String, List<AnnotationToken>>> var4) {
                     Map var5 = var3;
                     if (var3 == null) {
                        var5 = Collections.emptyMap();
                     }

                     var3 = var4;
                     if (var4 == null) {
                        var3 = Collections.emptyMap();
                     }

                     return new LazyTypeVariable(var1, var2, var5, var3, this.symbol, this.boundTypeTokens);
                  }

                  protected static class LazyTypeVariable extends TypeDescription.Generic.OfTypeVariable {
                     private final Map<String, List<AnnotationToken>> annotationTokens;
                     private final List<GenericTypeToken> boundTypeTokens;
                     private final Map<Integer, Map<String, List<AnnotationToken>>> boundaryAnnotationTokens;
                     private final String symbol;
                     private final TypePool typePool;
                     private final TypeVariableSource typeVariableSource;

                     protected LazyTypeVariable(TypePool var1, TypeVariableSource var2, Map<String, List<AnnotationToken>> var3, Map<Integer, Map<String, List<AnnotationToken>>> var4, String var5, List<GenericTypeToken> var6) {
                        this.typePool = var1;
                        this.typeVariableSource = var2;
                        this.annotationTokens = var3;
                        this.boundaryAnnotationTokens = var4;
                        this.symbol = var5;
                        this.boundTypeTokens = var6;
                     }

                     public AnnotationList getDeclaredAnnotations() {
                        return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(""));
                     }

                     public String getSymbol() {
                        return this.symbol;
                     }

                     public TypeVariableSource getTypeVariableSource() {
                        return this.typeVariableSource;
                     }

                     public TypeList.Generic getUpperBounds() {
                        return new LazyBoundTokenList(this.typePool, this.typeVariableSource, this.boundaryAnnotationTokens, this.boundTypeTokens);
                     }

                     protected static class LazyBoundTokenList extends TypeList.Generic.AbstractBase {
                        private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
                        private final List<GenericTypeToken> boundTypeTokens;
                        private final TypePool typePool;
                        private final TypeVariableSource typeVariableSource;

                        protected LazyBoundTokenList(TypePool var1, TypeVariableSource var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, List<GenericTypeToken> var4) {
                           this.typePool = var1;
                           this.typeVariableSource = var2;
                           this.annotationTokens = var3;
                           this.boundTypeTokens = var4;
                        }

                        public TypeDescription.Generic get(int var1) {
                           Map var2;
                           if (!this.annotationTokens.containsKey(var1) && !this.annotationTokens.containsKey(var1 + 1)) {
                              var2 = Collections.emptyMap();
                           } else {
                              var2 = (Map)this.annotationTokens.get((((GenericTypeToken)this.boundTypeTokens.get(0)).isPrimaryBound(this.typePool) ^ 1) + var1);
                           }

                           GenericTypeToken var4 = (GenericTypeToken)this.boundTypeTokens.get(var1);
                           TypePool var5 = this.typePool;
                           TypeVariableSource var6 = this.typeVariableSource;
                           Map var3 = var2;
                           if (var2 == null) {
                              var3 = Collections.emptyMap();
                           }

                           return var4.toGenericType(var5, var6, "", var3);
                        }

                        public int size() {
                           return this.boundTypeTokens.size();
                        }
                     }
                  }
               }

               protected static class UnresolvedTypeVariable extends TypeDescription.Generic.OfTypeVariable {
                  private final List<AnnotationToken> annotationTokens;
                  private final String symbol;
                  private final TypePool typePool;
                  private final TypeVariableSource typeVariableSource;

                  protected UnresolvedTypeVariable(TypeVariableSource var1, TypePool var2, String var3, List<AnnotationToken> var4) {
                     this.typeVariableSource = var1;
                     this.typePool = var2;
                     this.symbol = var3;
                     this.annotationTokens = var4;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, this.annotationTokens);
                  }

                  public String getSymbol() {
                     return this.symbol;
                  }

                  public TypeVariableSource getTypeVariableSource() {
                     return this.typeVariableSource;
                  }

                  public TypeList.Generic getUpperBounds() {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Cannot resolve bounds of unresolved type variable ");
                     var1.append(this);
                     var1.append(" by ");
                     var1.append(this.typeVariableSource);
                     throw new IllegalStateException(var1.toString());
                  }
               }
            }

            public static enum ForUnboundWildcard implements GenericTypeToken {
               private static final ForUnboundWildcard[] $VALUES;
               INSTANCE;

               static {
                  ForUnboundWildcard var0 = new ForUnboundWildcard("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForUnboundWildcard[]{var0};
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("An unbound wildcard cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public boolean isPrimaryBound(TypePool var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("A wildcard type cannot be a type variable bound: ");
                  var2.append(this);
                  throw new IllegalStateException(var2.toString());
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, @MaybeNull Map<String, List<AnnotationToken>> var4) {
                  Map var5 = var4;
                  if (var4 == null) {
                     var5 = Collections.emptyMap();
                  }

                  return new LazyUnboundWildcard(var1, var3, var5);
               }

               protected static class LazyUnboundWildcard extends TypeDescription.Generic.OfWildcardType {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final String typePath;
                  private final TypePool typePool;

                  protected LazyUnboundWildcard(TypePool var1, String var2, Map<String, List<AnnotationToken>> var3) {
                     this.typePool = var1;
                     this.typePath = var2;
                     this.annotationTokens = var3;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(this.typePath));
                  }

                  public TypeList.Generic getLowerBounds() {
                     return new TypeList.Generic.Empty();
                  }

                  public TypeList.Generic getUpperBounds() {
                     return new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)});
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForUpperBoundWildcard implements GenericTypeToken {
               private final GenericTypeToken boundTypeToken;

               protected ForUpperBoundWildcard(GenericTypeToken var1) {
                  this.boundTypeToken = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.boundTypeToken.equals(((ForUpperBoundWildcard)var1).boundTypeToken);
                  }
               }

               public String getTypePathPrefix() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("An upper bound wildcard cannot be the owner of a nested type: ");
                  var1.append(this);
                  throw new IllegalStateException(var1.toString());
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.boundTypeToken.hashCode();
               }

               public boolean isPrimaryBound(TypePool var1) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("A wildcard type cannot be a type variable bound: ");
                  var2.append(this);
                  throw new IllegalStateException(var2.toString());
               }

               public TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4) {
                  return new LazyUpperBoundWildcard(var1, var2, var3, var4, this.boundTypeToken);
               }

               protected static class LazyUpperBoundWildcard extends TypeDescription.Generic.OfWildcardType {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final GenericTypeToken boundTypeToken;
                  private final String typePath;
                  private final TypePool typePool;
                  private final TypeVariableSource typeVariableSource;

                  protected LazyUpperBoundWildcard(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, GenericTypeToken var5) {
                     this.typePool = var1;
                     this.typeVariableSource = var2;
                     this.typePath = var3;
                     this.annotationTokens = var4;
                     this.boundTypeToken = var5;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(this.typePath));
                  }

                  public TypeList.Generic getLowerBounds() {
                     return new TypeList.Generic.Empty();
                  }

                  public TypeList.Generic getUpperBounds() {
                     return new LazyTokenList.ForWildcardBound(this.typePool, this.typeVariableSource, this.typePath, this.annotationTokens, this.boundTypeToken);
                  }
               }
            }

            public static class LazyTokenList extends TypeList.Generic.AbstractBase {
               private final Map<String, List<AnnotationToken>> annotationTokens;
               private final List<GenericTypeToken> genericTypeTokens;
               private final String typePath;
               private final TypePool typePool;
               private final TypeVariableSource typeVariableSource;

               protected LazyTokenList(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, List<GenericTypeToken> var5) {
                  this.typePool = var1;
                  this.typeVariableSource = var2;
                  this.typePath = var3;
                  this.annotationTokens = var4;
                  this.genericTypeTokens = var5;
               }

               public TypeDescription.Generic get(int var1) {
                  GenericTypeToken var4 = (GenericTypeToken)this.genericTypeTokens.get(var1);
                  TypePool var3 = this.typePool;
                  TypeVariableSource var2 = this.typeVariableSource;
                  StringBuilder var5 = new StringBuilder();
                  var5.append(this.typePath);
                  var5.append(var1);
                  var5.append(';');
                  return var4.toGenericType(var3, var2, var5.toString(), this.annotationTokens);
               }

               public int size() {
                  return this.genericTypeTokens.size();
               }

               protected static class ForWildcardBound extends TypeList.Generic.AbstractBase {
                  private final Map<String, List<AnnotationToken>> annotationTokens;
                  private final GenericTypeToken genericTypeToken;
                  private final String typePath;
                  private final TypePool typePool;
                  private final TypeVariableSource typeVariableSource;

                  protected ForWildcardBound(TypePool var1, TypeVariableSource var2, String var3, Map<String, List<AnnotationToken>> var4, GenericTypeToken var5) {
                     this.typePool = var1;
                     this.typeVariableSource = var2;
                     this.typePath = var3;
                     this.annotationTokens = var4;
                     this.genericTypeToken = var5;
                  }

                  public TypeDescription.Generic get(int var1) {
                     if (var1 == 0) {
                        GenericTypeToken var4 = this.genericTypeToken;
                        TypePool var6 = this.typePool;
                        TypeVariableSource var5 = this.typeVariableSource;
                        StringBuilder var3 = new StringBuilder();
                        var3.append(this.typePath);
                        var3.append('*');
                        return var4.toGenericType(var6, var5, var3.toString(), this.annotationTokens);
                     } else {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("index = ");
                        var2.append(var1);
                        throw new IndexOutOfBoundsException(var2.toString());
                     }
                  }

                  public int size() {
                     return 1;
                  }
               }
            }

            public interface OfFormalTypeVariable {
               TypeDescription.Generic toGenericType(TypePool var1, TypeVariableSource var2, Map<String, List<AnnotationToken>> var3, Map<Integer, Map<String, List<AnnotationToken>>> var4);
            }

            public interface Resolution {
               TypeList.Generic resolveTypeVariables(TypePool var1, TypeVariableSource var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var4);

               public interface ForField {
                  TypeDescription.Generic resolveFieldType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, FieldDescription.InDefinedShape var4);

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Tokenized implements ForField {
                     private final GenericTypeToken fieldTypeToken;

                     protected Tokenized(GenericTypeToken var1) {
                        this.fieldTypeToken = var1;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.fieldTypeToken.equals(((Tokenized)var1).fieldTypeToken);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.fieldTypeToken.hashCode();
                     }

                     public TypeDescription.Generic resolveFieldType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, FieldDescription.InDefinedShape var4) {
                        return TypePool.Default.LazyTypeDescription.TokenizedGenericType.of(var2, this.fieldTypeToken, var1, var3, var4.getDeclaringType());
                     }
                  }
               }

               public interface ForMethod extends Resolution {
                  TypeList.Generic resolveExceptionTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4);

                  TypeList.Generic resolveParameterTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4);

                  TypeDescription.Generic resolveReturnType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, MethodDescription.InDefinedShape var4);

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Tokenized implements ForMethod {
                     private final List<GenericTypeToken> exceptionTypeTokens;
                     private final List<GenericTypeToken> parameterTypeTokens;
                     private final GenericTypeToken returnTypeToken;
                     private final List<OfFormalTypeVariable> typeVariableTokens;

                     protected Tokenized(GenericTypeToken var1, List<GenericTypeToken> var2, List<GenericTypeToken> var3, List<OfFormalTypeVariable> var4) {
                        this.returnTypeToken = var1;
                        this.parameterTypeTokens = var2;
                        this.exceptionTypeTokens = var3;
                        this.typeVariableTokens = var4;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           GenericTypeToken var2 = this.returnTypeToken;
                           Tokenized var3 = (Tokenized)var1;
                           if (!var2.equals(var3.returnTypeToken)) {
                              return false;
                           } else if (!this.parameterTypeTokens.equals(var3.parameterTypeTokens)) {
                              return false;
                           } else if (!this.exceptionTypeTokens.equals(var3.exceptionTypeTokens)) {
                              return false;
                           } else {
                              return this.typeVariableTokens.equals(var3.typeVariableTokens);
                           }
                        }
                     }

                     public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.returnTypeToken.hashCode()) * 31 + this.parameterTypeTokens.hashCode()) * 31 + this.exceptionTypeTokens.hashCode()) * 31 + this.typeVariableTokens.hashCode();
                     }

                     public TypeList.Generic resolveExceptionTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4) {
                        Object var5;
                        if (this.exceptionTypeTokens.isEmpty()) {
                           var5 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE.resolveExceptionTypes(var1, var2, var3, var4);
                        } else {
                           var5 = new TokenizedGenericType.TokenList(var2, this.exceptionTypeTokens, var3, var1, var4);
                        }

                        return (TypeList.Generic)var5;
                     }

                     public TypeList.Generic resolveParameterTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4) {
                        return new TokenizedGenericType.TokenList(var2, this.parameterTypeTokens, var3, var1, var4);
                     }

                     public TypeDescription.Generic resolveReturnType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, MethodDescription.InDefinedShape var4) {
                        return TypePool.Default.LazyTypeDescription.TokenizedGenericType.of(var2, this.returnTypeToken, var1, var3, var4);
                     }

                     public TypeList.Generic resolveTypeVariables(TypePool var1, TypeVariableSource var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var4) {
                        return new TokenizedGenericType.TypeVariableList(var1, this.typeVariableTokens, var2, var3, var4);
                     }
                  }
               }

               public interface ForRecordComponent {
                  TypeDescription.Generic resolveRecordType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, RecordComponentDescription.InDefinedShape var4);

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Tokenized implements ForRecordComponent {
                     private final GenericTypeToken recordComponentTypeToken;

                     protected Tokenized(GenericTypeToken var1) {
                        this.recordComponentTypeToken = var1;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.recordComponentTypeToken.equals(((Tokenized)var1).recordComponentTypeToken);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.recordComponentTypeToken.hashCode();
                     }

                     public TypeDescription.Generic resolveRecordType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, RecordComponentDescription.InDefinedShape var4) {
                        return TypePool.Default.LazyTypeDescription.TokenizedGenericType.of(var2, this.recordComponentTypeToken, var1, var3, var4.getDeclaringType());
                     }
                  }
               }

               public interface ForType extends Resolution {
                  TypeList.Generic resolveInterfaceTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, TypeDescription var4);

                  TypeDescription.Generic resolveSuperClass(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, TypeDescription var4);

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Tokenized implements ForType {
                     private final List<GenericTypeToken> interfaceTypeTokens;
                     private final GenericTypeToken superClassToken;
                     private final List<OfFormalTypeVariable> typeVariableTokens;

                     protected Tokenized(GenericTypeToken var1, List<GenericTypeToken> var2, List<OfFormalTypeVariable> var3) {
                        this.superClassToken = var1;
                        this.interfaceTypeTokens = var2;
                        this.typeVariableTokens = var3;
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           GenericTypeToken var2 = this.superClassToken;
                           Tokenized var3 = (Tokenized)var1;
                           if (!var2.equals(var3.superClassToken)) {
                              return false;
                           } else if (!this.interfaceTypeTokens.equals(var3.interfaceTypeTokens)) {
                              return false;
                           } else {
                              return this.typeVariableTokens.equals(var3.typeVariableTokens);
                           }
                        }
                     }

                     public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.superClassToken.hashCode()) * 31 + this.interfaceTypeTokens.hashCode()) * 31 + this.typeVariableTokens.hashCode();
                     }

                     public TypeList.Generic resolveInterfaceTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, TypeDescription var4) {
                        return new TokenizedGenericType.TokenList(var2, this.interfaceTypeTokens, var3, var1, var4);
                     }

                     public TypeDescription.Generic resolveSuperClass(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, TypeDescription var4) {
                        return TypePool.Default.LazyTypeDescription.TokenizedGenericType.of(var2, this.superClassToken, var1, var3, var4);
                     }

                     public TypeList.Generic resolveTypeVariables(TypePool var1, TypeVariableSource var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var4) {
                        return new TokenizedGenericType.TypeVariableList(var1, this.typeVariableTokens, var2, var3, var4);
                     }
                  }
               }

               public static enum Malformed implements ForType, ForField, ForMethod, ForRecordComponent {
                  private static final Malformed[] $VALUES;
                  INSTANCE;

                  static {
                     Malformed var0 = new Malformed("INSTANCE", 0);
                     INSTANCE = var0;
                     $VALUES = new Malformed[]{var0};
                  }

                  public TypeList.Generic resolveExceptionTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4) {
                     return new TokenizedGenericType.Malformed.TokenList(var2, var1);
                  }

                  public TypeDescription.Generic resolveFieldType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, FieldDescription.InDefinedShape var4) {
                     return new TokenizedGenericType.Malformed(var2, var1);
                  }

                  public TypeList.Generic resolveInterfaceTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, TypeDescription var4) {
                     return new TokenizedGenericType.Malformed.TokenList(var2, var1);
                  }

                  public TypeList.Generic resolveParameterTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4) {
                     return new TokenizedGenericType.Malformed.TokenList(var2, var1);
                  }

                  public TypeDescription.Generic resolveRecordType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, RecordComponentDescription.InDefinedShape var4) {
                     return new TokenizedGenericType.Malformed(var2, var1);
                  }

                  public TypeDescription.Generic resolveReturnType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, MethodDescription.InDefinedShape var4) {
                     return new TokenizedGenericType.Malformed(var2, var1);
                  }

                  public TypeDescription.Generic resolveSuperClass(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, TypeDescription var4) {
                     return new TokenizedGenericType.Malformed(var2, var1);
                  }

                  public TypeList.Generic resolveTypeVariables(TypePool var1, TypeVariableSource var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var4) {
                     throw new GenericSignatureFormatError();
                  }
               }

               public static enum Raw implements ForType, ForField, ForMethod, ForRecordComponent {
                  private static final Raw[] $VALUES;
                  INSTANCE;

                  static {
                     Raw var0 = new Raw("INSTANCE", 0);
                     INSTANCE = var0;
                     $VALUES = new Raw[]{var0};
                  }

                  public TypeList.Generic resolveExceptionTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.LazyRawAnnotatedTypeList.of(var2, var3, var1);
                  }

                  public TypeDescription.Generic resolveFieldType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, FieldDescription.InDefinedShape var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.of(var2, var3, var1);
                  }

                  public TypeList.Generic resolveInterfaceTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, TypeDescription var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.LazyRawAnnotatedTypeList.of(var2, var3, var1);
                  }

                  public TypeList.Generic resolveParameterTypes(List<String> var1, TypePool var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, MethodDescription.InDefinedShape var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.LazyRawAnnotatedTypeList.of(var2, var3, var1);
                  }

                  public TypeDescription.Generic resolveRecordType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, RecordComponentDescription.InDefinedShape var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.of(var2, var3, var1);
                  }

                  public TypeDescription.Generic resolveReturnType(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, MethodDescription.InDefinedShape var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.of(var2, var3, var1);
                  }

                  public TypeDescription.Generic resolveSuperClass(String var1, TypePool var2, Map<String, List<AnnotationToken>> var3, TypeDescription var4) {
                     return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.of(var2, var3, var1);
                  }

                  public TypeList.Generic resolveTypeVariables(TypePool var1, TypeVariableSource var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var4) {
                     return new TypeList.Generic.Empty();
                  }

                  protected static class RawAnnotatedType extends TypeDescription.Generic.OfNonGenericType {
                     private final Map<String, List<AnnotationToken>> annotationTokens;
                     private final TypeDescription typeDescription;
                     private final String typePath;
                     private final TypePool typePool;

                     protected RawAnnotatedType(TypePool var1, String var2, Map<String, List<AnnotationToken>> var3, TypeDescription var4) {
                        this.typePool = var1;
                        this.typePath = var2;
                        this.annotationTokens = var3;
                        this.typeDescription = var4;
                     }

                     protected static TypeDescription.Generic of(TypePool var0, @MaybeNull Map<String, List<AnnotationToken>> var1, String var2) {
                        Map var3 = var1;
                        if (var1 == null) {
                           var3 = Collections.emptyMap();
                        }

                        return new RawAnnotatedType(var0, "", var3, TypePool.Default.LazyTypeDescription.TokenizedGenericType.toErasure(var0, var2));
                     }

                     public TypeDescription asErasure() {
                        return this.typeDescription;
                     }

                     @MaybeNull
                     public TypeDescription.Generic getComponentType() {
                        TypeDescription var2 = this.typeDescription.getComponentType();
                        Object var1;
                        if (var2 == null) {
                           var1 = TypeDescription.Generic.UNDEFINED;
                        } else {
                           TypePool var4 = this.typePool;
                           StringBuilder var3 = new StringBuilder();
                           var3.append(this.typePath);
                           var3.append('[');
                           var1 = new RawAnnotatedType(var4, var3.toString(), this.annotationTokens, var2);
                        }

                        return (TypeDescription.Generic)var1;
                     }

                     public AnnotationList getDeclaredAnnotations() {
                        StringBuilder var2 = new StringBuilder(this.typePath);

                        for(int var1 = 0; var1 < this.typeDescription.getInnerClassCount(); ++var1) {
                           var2.append('.');
                        }

                        return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.typePool, (List)this.annotationTokens.get(var2.toString()));
                     }

                     @MaybeNull
                     public TypeDescription.Generic getOwnerType() {
                        TypeDescription var1 = this.typeDescription.getDeclaringType();
                        Object var2;
                        if (var1 == null) {
                           var2 = TypeDescription.Generic.UNDEFINED;
                        } else {
                           var2 = new RawAnnotatedType(this.typePool, this.typePath, this.annotationTokens, var1);
                        }

                        return (TypeDescription.Generic)var2;
                     }

                     protected static class LazyRawAnnotatedTypeList extends TypeList.Generic.AbstractBase {
                        private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
                        private final List<String> descriptors;
                        private final TypePool typePool;

                        protected LazyRawAnnotatedTypeList(TypePool var1, Map<Integer, Map<String, List<AnnotationToken>>> var2, List<String> var3) {
                           this.typePool = var1;
                           this.annotationTokens = var2;
                           this.descriptors = var3;
                        }

                        protected static TypeList.Generic of(TypePool var0, @MaybeNull Map<Integer, Map<String, List<AnnotationToken>>> var1, List<String> var2) {
                           Map var3 = var1;
                           if (var1 == null) {
                              var3 = Collections.emptyMap();
                           }

                           return new LazyRawAnnotatedTypeList(var0, var3, var2);
                        }

                        public TypeList asErasures() {
                           return new LazyTypeList(this.typePool, this.descriptors);
                        }

                        public TypeList.Generic asRawTypes() {
                           return this;
                        }

                        public TypeDescription.Generic get(int var1) {
                           return TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.RawAnnotatedType.of(this.typePool, (Map)this.annotationTokens.get(var1), (String)this.descriptors.get(var1));
                        }

                        public int getStackSize() {
                           Iterator var2 = this.descriptors.iterator();

                           int var1;
                           for(var1 = 0; var2.hasNext(); var1 += Type.getType((String)var2.next()).getSize()) {
                           }

                           return var1;
                        }

                        public int size() {
                           return this.descriptors.size();
                        }
                     }
                  }
               }
            }
         }

         private static class LazyAnnotationDescription extends AnnotationDescription.AbstractBase {
            private final TypeDescription annotationType;
            protected final TypePool typePool;
            protected final Map<String, AnnotationValue<?, ?>> values;

            private LazyAnnotationDescription(TypePool var1, TypeDescription var2, Map<String, AnnotationValue<?, ?>> var3) {
               this.typePool = var1;
               this.annotationType = var2;
               this.values = var3;
            }

            // $FF: synthetic method
            LazyAnnotationDescription(TypePool var1, TypeDescription var2, Map var3, Object var4) {
               this(var1, var2, var3);
            }

            protected static AnnotationList asList(TypePool var0, List<? extends AnnotationToken> var1) {
               ArrayList var2 = new ArrayList(var1.size());
               Iterator var3 = var1.iterator();

               while(var3.hasNext()) {
                  AnnotationToken.Resolution var4 = ((AnnotationToken)var3.next()).toAnnotationDescription(var0);
                  if (var4.isResolved() && var4.resolve().getAnnotationType().isAnnotation()) {
                     var2.add(var4.resolve());
                  }
               }

               return new AnnotationList.Explicit(var2);
            }

            protected static AnnotationList asListOfNullable(TypePool var0, @MaybeNull List<? extends AnnotationToken> var1) {
               Object var2;
               if (var1 == null) {
                  var2 = new AnnotationList.Empty();
               } else {
                  var2 = asList(var0, var1);
               }

               return (AnnotationList)var2;
            }

            public TypeDescription getAnnotationType() {
               return this.annotationType;
            }

            public AnnotationValue<?, ?> getValue(MethodDescription.InDefinedShape var1) {
               if (var1.getDeclaringType().asErasure().equals(this.annotationType)) {
                  AnnotationValue var4 = (AnnotationValue)this.values.get(var1.getName());
                  if (var4 != null) {
                     return var4.filter(var1);
                  } else {
                     AnnotationValue var3 = ((MethodDescription.InDefinedShape)((MethodList)this.getAnnotationType().getDeclaredMethods().filter(ElementMatchers.is(var1))).getOnly()).getDefaultValue();
                     Object var5 = var3;
                     if (var3 == null) {
                        var5 = new AnnotationValue.ForMissingValue(this.annotationType, var1.getName());
                     }

                     return (AnnotationValue)var5;
                  }
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append(" is not declared by ");
                  var2.append(this.getAnnotationType());
                  throw new IllegalArgumentException(var2.toString());
               }
            }

            public <T extends Annotation> Loadable<T> prepare(Class<T> var1) {
               if (this.annotationType.represents(var1)) {
                  return new Loadable(this.typePool, var1, this.values);
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append(" does not represent ");
                  var2.append(this.annotationType);
                  throw new IllegalArgumentException(var2.toString());
               }
            }

            private static class Loadable<S extends Annotation> extends LazyAnnotationDescription implements AnnotationDescription.Loadable<S> {
               private final Class<S> annotationType;

               private Loadable(TypePool var1, Class<S> var2, Map<String, AnnotationValue<?, ?>> var3) {
                  super(var1, TypeDescription.ForLoadedType.of(var2), var3, null);
                  this.annotationType = var2;
               }

               // $FF: synthetic method
               Loadable(TypePool var1, Class var2, Map var3, Object var4) {
                  this(var1, var2, var3);
               }

               public S load() {
                  return AnnotationDescription.AnnotationInvocationHandler.of(this.annotationType.getClassLoader(), this.annotationType, this.values);
               }
            }
         }

         private abstract static class LazyAnnotationValue<U, V> extends AnnotationValue.AbstractBase<U, V> {
            private transient int hashCode;

            private LazyAnnotationValue() {
            }

            // $FF: synthetic method
            LazyAnnotationValue(Object var1) {
               this();
            }

            protected abstract AnnotationValue<U, V> doResolve();

            public boolean equals(@MaybeNull Object var1) {
               return this.doResolve().equals(var1);
            }

            public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
               return this.doResolve().filter(var1, var2);
            }

            public AnnotationValue.State getState() {
               return this.doResolve().getState();
            }

            @CachedReturnPlugin.Enhance("hashCode")
            public int hashCode() {
               int var1;
               if (this.hashCode != 0) {
                  var1 = 0;
               } else {
                  var1 = this.doResolve().hashCode();
               }

               if (var1 == 0) {
                  var1 = this.hashCode;
               } else {
                  this.hashCode = var1;
               }

               return var1;
            }

            public AnnotationValue.Loaded<V> load(@MaybeNull ClassLoader var1) {
               return this.doResolve().load(var1);
            }

            public U resolve() {
               return this.doResolve().resolve();
            }

            public String toString() {
               return this.doResolve().toString();
            }

            private static class ForAnnotationValue extends LazyAnnotationValue<AnnotationDescription, Annotation> {
               private final AnnotationToken annotationToken;
               private transient AnnotationValue resolved;
               private final TypePool typePool;

               private ForAnnotationValue(TypePool var1, AnnotationToken var2) {
                  super(null);
                  this.typePool = var1;
                  this.annotationToken = var2;
               }

               // $FF: synthetic method
               ForAnnotationValue(TypePool var1, AnnotationToken var2, Object var3) {
                  this(var1, var2);
               }

               @CachedReturnPlugin.Enhance("resolved")
               protected AnnotationValue<AnnotationDescription, Annotation> doResolve() {
                  AnnotationValue var2 = this.resolved;
                  Object var1 = null;
                  if (var2 == null) {
                     AnnotationToken.Resolution var3 = this.annotationToken.toAnnotationDescription(this.typePool);
                     if (!var3.isResolved()) {
                        var1 = new AnnotationValue.ForMissingType(this.annotationToken.getBinaryName());
                     } else if (!var3.resolve().getAnnotationType().isAnnotation()) {
                        var1 = new ForMismatchedType(var3.resolve().getAnnotationType().getName(), AnnotationValue.Sort.ANNOTATION);
                     } else {
                        var1 = new AnnotationValue.ForAnnotationDescription(var3.resolve());
                     }
                  }

                  if (var1 == null) {
                     var1 = this.resolved;
                     var2 = (AnnotationValue)var1;
                  } else {
                     this.resolved = (AnnotationValue)var1;
                  }

                  return (AnnotationValue)var1;
               }

               public AnnotationValue.Sort getSort() {
                  return AnnotationValue.Sort.ANNOTATION;
               }
            }

            private static class ForArray extends LazyAnnotationValue<Object, Object> {
               private final AbstractBase.ComponentTypeReference componentTypeReference;
               private transient AnnotationValue resolved;
               private final TypePool typePool;
               private final List<AnnotationValue<?, ?>> values;

               private ForArray(TypePool var1, AbstractBase.ComponentTypeReference var2, List<AnnotationValue<?, ?>> var3) {
                  super(null);
                  this.typePool = var1;
                  this.componentTypeReference = var2;
                  this.values = var3;
               }

               // $FF: synthetic method
               ForArray(TypePool var1, AbstractBase.ComponentTypeReference var2, List var3, Object var4) {
                  this(var1, var2, var3);
               }

               @CachedReturnPlugin.Enhance("resolved")
               protected AnnotationValue<Object, Object> doResolve() {
                  AnnotationValue var2 = this.resolved;
                  Object var1 = null;
                  if (var2 == null) {
                     label83: {
                        String var3 = this.componentTypeReference.resolve();
                        if (var3 != null) {
                           Resolution var5 = this.typePool.describe(var3);
                           if (!var5.isResolved()) {
                              var1 = new AnnotationValue.ForMissingType(var3);
                              break label83;
                           }

                           if (var5.resolve().isEnum()) {
                              var1 = new AnnotationValue.ForDescriptionArray(EnumerationDescription.class, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().isAnnotation()) {
                              var1 = new AnnotationValue.ForDescriptionArray(AnnotationDescription.class, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Class.class)) {
                              var1 = new AnnotationValue.ForDescriptionArray(TypeDescription.class, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(String.class)) {
                              var1 = new AnnotationValue.ForDescriptionArray(String.class, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Boolean.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Boolean.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Byte.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Byte.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Short.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Short.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Character.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Character.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Integer.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Integer.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Long.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Long.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Float.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Float.TYPE, var5.resolve(), this.values);
                              break label83;
                           }

                           if (var5.resolve().represents(Double.TYPE)) {
                              var1 = new AnnotationValue.ForDescriptionArray(Double.TYPE, var5.resolve(), this.values);
                              break label83;
                           }
                        }

                        AnnotationValue.Sort var4 = AnnotationValue.Sort.NONE;
                        List var6 = this.values;

                        for(ListIterator var7 = var6.listIterator(var6.size()); var7.hasPrevious() && !var4.isDefined(); var4 = ((AnnotationValue)var7.previous()).getSort()) {
                        }

                        var1 = new ForMismatchedType(AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(var4), var4);
                     }
                  }

                  if (var1 == null) {
                     var1 = this.resolved;
                     var2 = (AnnotationValue)var1;
                  } else {
                     this.resolved = (AnnotationValue)var1;
                  }

                  return (AnnotationValue)var1;
               }

               public AnnotationValue.Sort getSort() {
                  return AnnotationValue.Sort.ARRAY;
               }
            }

            private static class ForEnumerationValue extends LazyAnnotationValue<EnumerationDescription, Enum<?>> {
               private transient AnnotationValue resolved;
               private final String typeName;
               private final TypePool typePool;
               private final String value;

               private ForEnumerationValue(TypePool var1, String var2, String var3) {
                  super(null);
                  this.typePool = var1;
                  this.typeName = var2;
                  this.value = var3;
               }

               // $FF: synthetic method
               ForEnumerationValue(TypePool var1, String var2, String var3, Object var4) {
                  this(var1, var2, var3);
               }

               @CachedReturnPlugin.Enhance("resolved")
               protected AnnotationValue<EnumerationDescription, Enum<?>> doResolve() {
                  AnnotationValue var2 = this.resolved;
                  Object var1 = null;
                  if (var2 == null) {
                     Resolution var3 = this.typePool.describe(this.typeName);
                     if (!var3.isResolved()) {
                        var1 = new AnnotationValue.ForMissingType(this.typeName);
                     } else if (!var3.resolve().isEnum()) {
                        StringBuilder var4 = new StringBuilder();
                        var4.append(this.typeName);
                        var4.append(".");
                        var4.append(this.value);
                        var1 = new ForMismatchedType(var4.toString(), AnnotationValue.Sort.ENUMERATION);
                     } else if (((FieldList)var3.resolve().getDeclaredFields().filter(ElementMatchers.named(this.value))).isEmpty()) {
                        var1 = new AnnotationValue.ForEnumerationDescription.WithUnknownConstant(var3.resolve(), this.value);
                     } else {
                        var1 = new AnnotationValue.ForEnumerationDescription(new EnumerationDescription.Latent(var3.resolve(), this.value));
                     }
                  }

                  if (var1 == null) {
                     var1 = this.resolved;
                     var2 = (AnnotationValue)var1;
                  } else {
                     this.resolved = (AnnotationValue)var1;
                  }

                  return (AnnotationValue)var1;
               }

               public AnnotationValue.Sort getSort() {
                  return AnnotationValue.Sort.ENUMERATION;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            private static class ForMismatchedType<W, X> extends AnnotationValue.AbstractBase<W, X> {
               private final AnnotationValue.Sort sort;
               private final String value;

               private ForMismatchedType(String var1, AnnotationValue.Sort var2) {
                  this.value = var1;
                  this.sort = var2;
               }

               // $FF: synthetic method
               ForMismatchedType(String var1, AnnotationValue.Sort var2, Object var3) {
                  this(var1, var2);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     AnnotationValue.Sort var2 = this.sort;
                     ForMismatchedType var3 = (ForMismatchedType)var1;
                     if (!var2.equals(var3.sort)) {
                        return false;
                     } else {
                        return this.value.equals(var3.value);
                     }
                  }
               }

               public AnnotationValue<W, X> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
                  String var3;
                  if (var1.getReturnType().isArray()) {
                     var3 = AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(this.sort);
                  } else {
                     var3 = this.value;
                  }

                  return new AnnotationValue.ForMismatchedType(var1, var3);
               }

               public AnnotationValue.Sort getSort() {
                  return AnnotationValue.Sort.NONE;
               }

               public AnnotationValue.State getState() {
                  return AnnotationValue.State.UNRESOLVED;
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.value.hashCode()) * 31 + this.sort.hashCode();
               }

               public AnnotationValue.Loaded<X> load(@MaybeNull ClassLoader var1) {
                  throw new IllegalStateException("Expected filtering of this unresolved property");
               }

               public W resolve() {
                  throw new IllegalStateException("Expected filtering of this unresolved property");
               }
            }

            private static class ForTypeValue extends LazyAnnotationValue<TypeDescription, Class<?>> {
               private transient AnnotationValue resolved;
               private final String typeName;
               private final TypePool typePool;

               private ForTypeValue(TypePool var1, String var2) {
                  super(null);
                  this.typePool = var1;
                  this.typeName = var2;
               }

               // $FF: synthetic method
               ForTypeValue(TypePool var1, String var2, Object var3) {
                  this(var1, var2);
               }

               @CachedReturnPlugin.Enhance("resolved")
               protected AnnotationValue<TypeDescription, Class<?>> doResolve() {
                  Object var1;
                  if (this.resolved != null) {
                     var1 = null;
                  } else {
                     Resolution var3 = this.typePool.describe(this.typeName);
                     if (var3.isResolved()) {
                        var1 = new AnnotationValue.ForTypeDescription(var3.resolve());
                     } else {
                        var1 = new AnnotationValue.ForMissingType(this.typeName);
                     }
                  }

                  if (var1 == null) {
                     var1 = this.resolved;
                     AnnotationValue var2 = (AnnotationValue)var1;
                  } else {
                     this.resolved = (AnnotationValue)var1;
                  }

                  return (AnnotationValue)var1;
               }

               public AnnotationValue.Sort getSort() {
                  return AnnotationValue.Sort.TYPE;
               }
            }
         }

         private class LazyFieldDescription extends FieldDescription.InDefinedShape.AbstractBase {
            private final List<AnnotationToken> annotationTokens;
            private final String descriptor;
            @MaybeNull
            private final String genericSignature;
            private final int modifiers;
            private final String name;
            private final GenericTypeToken.Resolution.ForField signatureResolution;
            final LazyTypeDescription this$0;
            private final Map<String, List<AnnotationToken>> typeAnnotationTokens;

            private LazyFieldDescription(LazyTypeDescription var1, String var2, int var3, @MaybeNull String var4, String var5, GenericTypeToken.Resolution.ForField var6, Map var7, List var8) {
               this.this$0 = var1;
               this.modifiers = var3;
               this.name = var2;
               this.descriptor = var4;
               this.genericSignature = var5;
               this.signatureResolution = var6;
               this.typeAnnotationTokens = var7;
               this.annotationTokens = var8;
            }

            // $FF: synthetic method
            LazyFieldDescription(LazyTypeDescription var1, String var2, int var3, String var4, String var5, GenericTypeToken.Resolution.ForField var6, Map var7, List var8, Object var9) {
               this(var1, var2, var3, var4, var5, var6, var7, var8);
            }

            public AnnotationList getDeclaredAnnotations() {
               return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.this$0.typePool, this.annotationTokens);
            }

            @Nonnull
            public TypeDescription getDeclaringType() {
               return this.this$0;
            }

            @MaybeNull
            public String getGenericSignature() {
               return this.genericSignature;
            }

            public int getModifiers() {
               return this.modifiers;
            }

            public String getName() {
               return this.name;
            }

            public TypeDescription.Generic getType() {
               return this.signatureResolution.resolveFieldType(this.descriptor, this.this$0.typePool, this.typeAnnotationTokens, this);
            }
         }

         private class LazyMethodDescription extends MethodDescription.InDefinedShape.AbstractBase {
            private final List<AnnotationToken> annotationTokens;
            @MaybeNull
            private final AnnotationValue<?, ?> defaultValue;
            private final Map<Integer, Map<String, List<AnnotationToken>>> exceptionTypeAnnotationTokens;
            private final List<String> exceptionTypeDescriptors;
            @MaybeNull
            private final String genericSignature;
            private final String internalName;
            private final int modifiers;
            private final Map<Integer, List<AnnotationToken>> parameterAnnotationTokens;
            private final Integer[] parameterModifiers;
            private final String[] parameterNames;
            private final Map<Integer, Map<String, List<AnnotationToken>>> parameterTypeAnnotationTokens;
            private final List<String> parameterTypeDescriptors;
            private final Map<String, List<AnnotationToken>> receiverTypeAnnotationTokens;
            private final Map<String, List<AnnotationToken>> returnTypeAnnotationTokens;
            private final String returnTypeDescriptor;
            private final GenericTypeToken.Resolution.ForMethod signatureResolution;
            final LazyTypeDescription this$0;
            private final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens;
            private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundAnnotationTokens;

            private LazyMethodDescription(LazyTypeDescription var1, String var2, int var3, @MaybeNull String var4, String var5, @MaybeNull GenericTypeToken.Resolution.ForMethod var6, String[] var7, Map var8, Map var9, Map var10, Map var11, Map var12, Map var13, List var14, Map var15, @MaybeNull List var16, AnnotationValue var17) {
               this.this$0 = var1;
               this.modifiers = var3;
               this.internalName = var2;
               Type var20 = Type.getMethodType(var4);
               Type var23 = var20.getReturnType();
               Type[] var21 = var20.getArgumentTypes();
               this.returnTypeDescriptor = var23.getDescriptor();
               this.parameterTypeDescriptors = new ArrayList(var21.length);
               int var19 = var21.length;
               byte var18 = 0;

               for(var3 = 0; var3 < var19; ++var3) {
                  var23 = var21[var3];
                  this.parameterTypeDescriptors.add(var23.getDescriptor());
               }

               this.genericSignature = var5;
               this.signatureResolution = var6;
               if (var7 == null) {
                  this.exceptionTypeDescriptors = Collections.emptyList();
               } else {
                  this.exceptionTypeDescriptors = new ArrayList(var7.length);
                  var19 = var7.length;

                  for(var3 = 0; var3 < var19; ++var3) {
                     var2 = var7[var3];
                     this.exceptionTypeDescriptors.add(Type.getObjectType(var2).getDescriptor());
                  }
               }

               this.typeVariableAnnotationTokens = var8;
               this.typeVariableBoundAnnotationTokens = var9;
               this.returnTypeAnnotationTokens = var10;
               this.parameterTypeAnnotationTokens = var11;
               this.exceptionTypeAnnotationTokens = var12;
               this.receiverTypeAnnotationTokens = var13;
               this.annotationTokens = var14;
               this.parameterAnnotationTokens = var15;
               this.parameterNames = new String[var21.length];
               this.parameterModifiers = new Integer[var21.length];
               if (var16.size() == var21.length) {
                  Iterator var22 = var16.iterator();

                  for(var3 = var18; var22.hasNext(); ++var3) {
                     MethodToken.ParameterToken var24 = (MethodToken.ParameterToken)var22.next();
                     this.parameterNames[var3] = var24.getName();
                     this.parameterModifiers[var3] = var24.getModifiers();
                  }
               }

               this.defaultValue = var17;
            }

            // $FF: synthetic method
            LazyMethodDescription(LazyTypeDescription var1, String var2, int var3, String var4, String var5, GenericTypeToken.Resolution.ForMethod var6, String[] var7, Map var8, Map var9, Map var10, Map var11, Map var12, Map var13, List var14, Map var15, List var16, AnnotationValue var17, Object var18) {
               this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
            }

            public AnnotationList getDeclaredAnnotations() {
               return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asList(this.this$0.typePool, this.annotationTokens);
            }

            @Nonnull
            public TypeDescription getDeclaringType() {
               return this.this$0;
            }

            @MaybeNull
            public AnnotationValue<?, ?> getDefaultValue() {
               return this.defaultValue;
            }

            public TypeList.Generic getExceptionTypes() {
               return this.signatureResolution.resolveExceptionTypes(this.exceptionTypeDescriptors, this.this$0.typePool, this.exceptionTypeAnnotationTokens, this);
            }

            @MaybeNull
            public String getGenericSignature() {
               return this.genericSignature;
            }

            public String getInternalName() {
               return this.internalName;
            }

            public int getModifiers() {
               return this.modifiers;
            }

            public ParameterList<ParameterDescription.InDefinedShape> getParameters() {
               return new LazyParameterList(this);
            }

            @MaybeNull
            public TypeDescription.Generic getReceiverType() {
               if (this.isStatic()) {
                  return TypeDescription.Generic.UNDEFINED;
               } else {
                  Object var1;
                  if (this.isConstructor()) {
                     TypeDescription var2 = this.getDeclaringType();
                     TypeDescription var3 = var2.getEnclosingType();
                     if (var3 == null) {
                        if (var2.isGenerified()) {
                           var1 = new LazyParameterizedReceiverType(this, var2);
                        } else {
                           var1 = new LazyNonGenericReceiverType(this, var2);
                        }

                        return (TypeDescription.Generic)var1;
                     } else {
                        if (!var2.isStatic() && var2.isGenerified()) {
                           var1 = new LazyParameterizedReceiverType(this, var3);
                        } else {
                           var1 = new LazyNonGenericReceiverType(this, var3);
                        }

                        return (TypeDescription.Generic)var1;
                     }
                  } else {
                     if (this.this$0.isGenerified()) {
                        var1 = new LazyParameterizedReceiverType(this);
                     } else {
                        var1 = new LazyNonGenericReceiverType(this);
                     }

                     return (TypeDescription.Generic)var1;
                  }
               }
            }

            public TypeDescription.Generic getReturnType() {
               return this.signatureResolution.resolveReturnType(this.returnTypeDescriptor, this.this$0.typePool, this.returnTypeAnnotationTokens, this);
            }

            public TypeList.Generic getTypeVariables() {
               return this.signatureResolution.resolveTypeVariables(this.this$0.typePool, this, this.typeVariableAnnotationTokens, this.typeVariableBoundAnnotationTokens);
            }

            protected class LazyNonGenericReceiverType extends TypeDescription.Generic.OfNonGenericType {
               final LazyMethodDescription this$1;
               private final TypeDescription typeDescription;

               protected LazyNonGenericReceiverType(LazyMethodDescription var1) {
                  this(var1, var1.this$0);
               }

               protected LazyNonGenericReceiverType(LazyMethodDescription var1, TypeDescription var2) {
                  this.this$1 = var1;
                  this.typeDescription = var2;
               }

               public TypeDescription asErasure() {
                  return this.typeDescription;
               }

               @MaybeNull
               public TypeDescription.Generic getComponentType() {
                  return TypeDescription.Generic.UNDEFINED;
               }

               public AnnotationList getDeclaredAnnotations() {
                  StringBuilder var2 = new StringBuilder();

                  for(int var1 = 0; var1 < this.typeDescription.getInnerClassCount(); ++var1) {
                     var2.append('.');
                  }

                  return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.this$1.this$0.typePool, (List)this.this$1.receiverTypeAnnotationTokens.get(var2.toString()));
               }

               @MaybeNull
               public TypeDescription.Generic getOwnerType() {
                  TypeDescription var1 = this.typeDescription.getDeclaringType();
                  Object var2;
                  if (var1 == null) {
                     var2 = TypeDescription.Generic.UNDEFINED;
                  } else {
                     var2 = this.this$1.new LazyNonGenericReceiverType(this.this$1, var1);
                  }

                  return (TypeDescription.Generic)var2;
               }
            }

            private class LazyParameterDescription extends ParameterDescription.InDefinedShape.AbstractBase {
               private final int index;
               final LazyMethodDescription this$1;

               protected LazyParameterDescription(LazyMethodDescription var1, int var2) {
                  this.this$1 = var1;
                  this.index = var2;
               }

               public AnnotationList getDeclaredAnnotations() {
                  return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.this$1.this$0.typePool, (List)this.this$1.parameterAnnotationTokens.get(this.index));
               }

               public MethodDescription.InDefinedShape getDeclaringMethod() {
                  return this.this$1;
               }

               public int getIndex() {
                  return this.index;
               }

               public int getModifiers() {
                  int var1;
                  if (this.hasModifiers()) {
                     var1 = this.this$1.parameterModifiers[this.index];
                  } else {
                     var1 = super.getModifiers();
                  }

                  return var1;
               }

               public String getName() {
                  String var1;
                  if (this.isNamed()) {
                     var1 = this.this$1.parameterNames[this.index];
                  } else {
                     var1 = super.getName();
                  }

                  return var1;
               }

               public TypeDescription.Generic getType() {
                  return (TypeDescription.Generic)this.this$1.signatureResolution.resolveParameterTypes(this.this$1.parameterTypeDescriptors, this.this$1.this$0.typePool, this.this$1.parameterTypeAnnotationTokens, this.this$1).get(this.index);
               }

               public boolean hasModifiers() {
                  boolean var1;
                  if (this.this$1.parameterModifiers[this.index] != null) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }

               public boolean isNamed() {
                  boolean var1;
                  if (this.this$1.parameterNames[this.index] != null) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }
            }

            private class LazyParameterList extends ParameterList.AbstractBase<ParameterDescription.InDefinedShape> {
               final LazyMethodDescription this$1;

               private LazyParameterList(LazyMethodDescription var1) {
                  this.this$1 = var1;
               }

               // $FF: synthetic method
               LazyParameterList(LazyMethodDescription var1, Object var2) {
                  this(var1);
               }

               public TypeList.Generic asTypeList() {
                  return this.this$1.signatureResolution.resolveParameterTypes(this.this$1.parameterTypeDescriptors, this.this$1.this$0.typePool, this.this$1.parameterTypeAnnotationTokens, this.this$1);
               }

               public ParameterDescription.InDefinedShape get(int var1) {
                  return this.this$1.new LazyParameterDescription(this.this$1, var1);
               }

               public boolean hasExplicitMetaData() {
                  for(int var1 = 0; var1 < this.size(); ++var1) {
                     if (this.this$1.parameterNames[var1] == null || this.this$1.parameterModifiers[var1] == null) {
                        return false;
                     }
                  }

                  return true;
               }

               public int size() {
                  return this.this$1.parameterTypeDescriptors.size();
               }
            }

            private class LazyParameterizedReceiverType extends TypeDescription.Generic.OfParameterizedType {
               final LazyMethodDescription this$1;
               private final TypeDescription typeDescription;

               protected LazyParameterizedReceiverType(LazyMethodDescription var1) {
                  this(var1, var1.this$0);
               }

               protected LazyParameterizedReceiverType(LazyMethodDescription var1, TypeDescription var2) {
                  this.this$1 = var1;
                  this.typeDescription = var2;
               }

               private String getTypePath() {
                  StringBuilder var2 = new StringBuilder();

                  for(int var1 = 0; var1 < this.typeDescription.getInnerClassCount(); ++var1) {
                     var2.append('.');
                  }

                  return var2.toString();
               }

               public TypeDescription asErasure() {
                  return this.typeDescription;
               }

               public AnnotationList getDeclaredAnnotations() {
                  return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(this.this$1.this$0.typePool, (List)this.this$1.receiverTypeAnnotationTokens.get(this.getTypePath()));
               }

               @MaybeNull
               public TypeDescription.Generic getOwnerType() {
                  TypeDescription var1 = this.typeDescription.getDeclaringType();
                  if (var1 == null) {
                     return TypeDescription.Generic.UNDEFINED;
                  } else {
                     Object var2;
                     if (!this.typeDescription.isStatic() && var1.isGenerified()) {
                        var2 = this.this$1.new LazyParameterizedReceiverType(this.this$1, var1);
                     } else {
                        var2 = this.this$1.new LazyNonGenericReceiverType(this.this$1, var1);
                     }

                     return (TypeDescription.Generic)var2;
                  }
               }

               public TypeList.Generic getTypeArguments() {
                  return new TypeArgumentList(this, this.typeDescription.getTypeVariables());
               }

               protected class TypeArgumentList extends TypeList.Generic.AbstractBase {
                  final LazyParameterizedReceiverType this$2;
                  private final List<? extends TypeDescription.Generic> typeVariables;

                  protected TypeArgumentList(LazyParameterizedReceiverType var1, List var2) {
                     this.this$2 = var1;
                     this.typeVariables = var2;
                  }

                  public TypeDescription.Generic get(int var1) {
                     return new AnnotatedTypeVariable(this, (TypeDescription.Generic)this.typeVariables.get(var1), var1);
                  }

                  public int size() {
                     return this.typeVariables.size();
                  }

                  protected class AnnotatedTypeVariable extends TypeDescription.Generic.OfTypeVariable {
                     private final int index;
                     final TypeArgumentList this$3;
                     private final TypeDescription.Generic typeVariable;

                     protected AnnotatedTypeVariable(TypeArgumentList var1, TypeDescription.Generic var2, int var3) {
                        this.this$3 = var1;
                        this.typeVariable = var2;
                        this.index = var3;
                     }

                     public AnnotationList getDeclaredAnnotations() {
                        TypePool var1 = this.this$3.this$2.this$1.this$0.typePool;
                        Map var2 = this.this$3.this$2.this$1.receiverTypeAnnotationTokens;
                        StringBuilder var3 = new StringBuilder();
                        var3.append(this.this$3.this$2.getTypePath());
                        var3.append(this.index);
                        var3.append(';');
                        return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asListOfNullable(var1, (List)var2.get(var3.toString()));
                     }

                     public String getSymbol() {
                        return this.typeVariable.getSymbol();
                     }

                     public TypeVariableSource getTypeVariableSource() {
                        return this.typeVariable.getTypeVariableSource();
                     }

                     public TypeList.Generic getUpperBounds() {
                        return this.typeVariable.getUpperBounds();
                     }
                  }
               }
            }
         }

         protected static class LazyNestMemberList extends TypeList.AbstractBase {
            private final List<String> nestMembers;
            private final TypeDescription typeDescription;
            private final TypePool typePool;

            protected LazyNestMemberList(TypeDescription var1, TypePool var2, List<String> var3) {
               this.typeDescription = var1;
               this.typePool = var2;
               this.nestMembers = var3;
            }

            public TypeDescription get(int var1) {
               TypeDescription var2;
               if (var1 == 0) {
                  var2 = this.typeDescription;
               } else {
                  var2 = this.typePool.describe((String)this.nestMembers.get(var1 - 1)).resolve();
               }

               return var2;
            }

            public int getStackSize() {
               return this.nestMembers.size() + 1;
            }

            public int size() {
               return this.nestMembers.size() + 1;
            }

            public String[] toInternalNames() {
               int var2 = this.nestMembers.size();
               int var1 = 1;
               String[] var4 = new String[var2 + 1];
               var4[0] = this.typeDescription.getInternalName();

               for(Iterator var3 = this.nestMembers.iterator(); var3.hasNext(); ++var1) {
                  var4[var1] = ((String)var3.next()).replace('.', '/');
               }

               return var4;
            }
         }

         private static class LazyPackageDescription extends PackageDescription.AbstractBase {
            private final String name;
            private final TypePool typePool;

            private LazyPackageDescription(TypePool var1, String var2) {
               this.typePool = var1;
               this.name = var2;
            }

            // $FF: synthetic method
            LazyPackageDescription(TypePool var1, String var2, Object var3) {
               this(var1, var2);
            }

            public AnnotationList getDeclaredAnnotations() {
               TypePool var1 = this.typePool;
               StringBuilder var2 = new StringBuilder();
               var2.append(this.name);
               var2.append(".");
               var2.append("package-info");
               Resolution var3 = var1.describe(var2.toString());
               Object var4;
               if (var3.isResolved()) {
                  var4 = var3.resolve().getDeclaredAnnotations();
               } else {
                  var4 = new AnnotationList.Empty();
               }

               return (AnnotationList)var4;
            }

            public String getName() {
               return this.name;
            }
         }

         private class LazyRecordComponentDescription extends RecordComponentDescription.InDefinedShape.AbstractBase {
            private final List<AnnotationToken> annotationTokens;
            private final String descriptor;
            @MaybeNull
            private final String genericSignature;
            private final String name;
            private final GenericTypeToken.Resolution.ForRecordComponent signatureResolution;
            final LazyTypeDescription this$0;
            private final Map<String, List<AnnotationToken>> typeAnnotationTokens;

            private LazyRecordComponentDescription(LazyTypeDescription var1, String var2, @MaybeNull String var3, String var4, GenericTypeToken.Resolution.ForRecordComponent var5, Map var6, List var7) {
               this.this$0 = var1;
               this.name = var2;
               this.descriptor = var3;
               this.genericSignature = var4;
               this.signatureResolution = var5;
               this.typeAnnotationTokens = var6;
               this.annotationTokens = var7;
            }

            // $FF: synthetic method
            LazyRecordComponentDescription(LazyTypeDescription var1, String var2, String var3, String var4, GenericTypeToken.Resolution.ForRecordComponent var5, Map var6, List var7, Object var8) {
               this(var1, var2, var3, var4, var5, var6, var7);
            }

            public String getActualName() {
               return this.name;
            }

            public AnnotationList getDeclaredAnnotations() {
               return TypePool.Default.LazyTypeDescription.LazyAnnotationDescription.asList(this.this$0.typePool, this.annotationTokens);
            }

            @Nonnull
            public TypeDescription getDeclaringType() {
               return this.this$0;
            }

            @MaybeNull
            public String getGenericSignature() {
               return this.genericSignature;
            }

            public TypeDescription.Generic getType() {
               return this.signatureResolution.resolveRecordType(this.descriptor, this.this$0.typePool, this.typeAnnotationTokens, this);
            }
         }

         protected static class LazyTypeList extends TypeList.AbstractBase {
            private final List<String> descriptors;
            private final TypePool typePool;

            protected LazyTypeList(TypePool var1, List<String> var2) {
               this.typePool = var1;
               this.descriptors = var2;
            }

            public TypeDescription get(int var1) {
               return TypePool.Default.LazyTypeDescription.TokenizedGenericType.toErasure(this.typePool, (String)this.descriptors.get(var1));
            }

            public int getStackSize() {
               Iterator var2 = this.descriptors.iterator();

               int var1;
               for(var1 = 0; var2.hasNext(); var1 += Type.getType((String)var2.next()).getSize()) {
               }

               return var1;
            }

            public int size() {
               return this.descriptors.size();
            }

            @MaybeNull
            public String[] toInternalNames() {
               int var2 = this.descriptors.size();
               String[] var3 = new String[var2];
               Iterator var4 = this.descriptors.iterator();

               for(int var1 = 0; var4.hasNext(); ++var1) {
                  var3[var1] = Type.getType((String)var4.next()).getInternalName();
               }

               if (var2 == 0) {
                  var3 = NO_INTERFACES;
               }

               return var3;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class MethodToken {
            private final List<AnnotationToken> annotationTokens;
            @UnknownNull
            private final AnnotationValue<?, ?> defaultValue;
            private final String descriptor;
            @MaybeNull
            private final String[] exceptionName;
            private final Map<Integer, Map<String, List<AnnotationToken>>> exceptionTypeAnnotationTokens;
            @UnknownNull
            private final String genericSignature;
            private final int modifiers;
            private final String name;
            private final Map<Integer, List<AnnotationToken>> parameterAnnotationTokens;
            private final List<ParameterToken> parameterTokens;
            private final Map<Integer, Map<String, List<AnnotationToken>>> parameterTypeAnnotationTokens;
            private final Map<String, List<AnnotationToken>> receiverTypeAnnotationTokens;
            private final Map<String, List<AnnotationToken>> returnTypeAnnotationTokens;
            private final GenericTypeToken.Resolution.ForMethod signatureResolution;
            private final Map<Integer, Map<String, List<AnnotationToken>>> typeVariableAnnotationTokens;
            private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> typeVariableBoundAnnotationTokens;

            protected MethodToken(String var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5, Map<Integer, Map<String, List<AnnotationToken>>> var6, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var7, Map<String, List<AnnotationToken>> var8, Map<Integer, Map<String, List<AnnotationToken>>> var9, Map<Integer, Map<String, List<AnnotationToken>>> var10, Map<String, List<AnnotationToken>> var11, List<AnnotationToken> var12, Map<Integer, List<AnnotationToken>> var13, List<ParameterToken> var14, @MaybeNull AnnotationValue<?, ?> var15) {
               this.modifiers = -131073 & var2;
               this.name = var1;
               this.descriptor = var3;
               this.genericSignature = var4;
               Object var16;
               if (TypeDescription.AbstractBase.RAW_TYPES) {
                  var16 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
               } else {
                  var16 = TypePool.Default.GenericTypeExtractor.ForSignature.OfMethod.extract(var4);
               }

               this.signatureResolution = (GenericTypeToken.Resolution.ForMethod)var16;
               this.exceptionName = var5;
               this.typeVariableAnnotationTokens = var6;
               this.typeVariableBoundAnnotationTokens = var7;
               this.returnTypeAnnotationTokens = var8;
               this.parameterTypeAnnotationTokens = var9;
               this.exceptionTypeAnnotationTokens = var10;
               this.receiverTypeAnnotationTokens = var11;
               this.annotationTokens = var12;
               this.parameterAnnotationTokens = var13;
               this.parameterTokens = var14;
               this.defaultValue = var15;
            }

            private MethodDescription.InDefinedShape toMethodDescription(LazyTypeDescription var1) {
               return var1.new LazyMethodDescription(var1, this.name, this.modifiers, this.descriptor, this.genericSignature, this.signatureResolution, this.exceptionName, this.typeVariableAnnotationTokens, this.typeVariableBoundAnnotationTokens, this.returnTypeAnnotationTokens, this.parameterTypeAnnotationTokens, this.exceptionTypeAnnotationTokens, this.receiverTypeAnnotationTokens, this.annotationTokens, this.parameterAnnotationTokens, this.parameterTokens, this.defaultValue);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.modifiers;
                  MethodToken var3 = (MethodToken)var1;
                  if (var2 != var3.modifiers) {
                     return false;
                  } else if (!this.name.equals(var3.name)) {
                     return false;
                  } else if (!this.descriptor.equals(var3.descriptor)) {
                     return false;
                  } else if (!this.genericSignature.equals(var3.genericSignature)) {
                     return false;
                  } else if (!this.signatureResolution.equals(var3.signatureResolution)) {
                     return false;
                  } else if (!Arrays.equals(this.exceptionName, var3.exceptionName)) {
                     return false;
                  } else if (!this.typeVariableAnnotationTokens.equals(var3.typeVariableAnnotationTokens)) {
                     return false;
                  } else if (!this.typeVariableBoundAnnotationTokens.equals(var3.typeVariableBoundAnnotationTokens)) {
                     return false;
                  } else if (!this.returnTypeAnnotationTokens.equals(var3.returnTypeAnnotationTokens)) {
                     return false;
                  } else if (!this.parameterTypeAnnotationTokens.equals(var3.parameterTypeAnnotationTokens)) {
                     return false;
                  } else if (!this.exceptionTypeAnnotationTokens.equals(var3.exceptionTypeAnnotationTokens)) {
                     return false;
                  } else if (!this.receiverTypeAnnotationTokens.equals(var3.receiverTypeAnnotationTokens)) {
                     return false;
                  } else if (!this.annotationTokens.equals(var3.annotationTokens)) {
                     return false;
                  } else if (!this.parameterAnnotationTokens.equals(var3.parameterAnnotationTokens)) {
                     return false;
                  } else if (!this.parameterTokens.equals(var3.parameterTokens)) {
                     return false;
                  } else {
                     return this.defaultValue.equals(var3.defaultValue);
                  }
               }
            }

            public int hashCode() {
               return (((((((((((((((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.modifiers) * 31 + this.descriptor.hashCode()) * 31 + this.genericSignature.hashCode()) * 31 + this.signatureResolution.hashCode()) * 31 + Arrays.hashCode(this.exceptionName)) * 31 + this.typeVariableAnnotationTokens.hashCode()) * 31 + this.typeVariableBoundAnnotationTokens.hashCode()) * 31 + this.returnTypeAnnotationTokens.hashCode()) * 31 + this.parameterTypeAnnotationTokens.hashCode()) * 31 + this.exceptionTypeAnnotationTokens.hashCode()) * 31 + this.receiverTypeAnnotationTokens.hashCode()) * 31 + this.annotationTokens.hashCode()) * 31 + this.parameterAnnotationTokens.hashCode()) * 31 + this.parameterTokens.hashCode()) * 31 + this.defaultValue.hashCode();
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ParameterToken {
               @AlwaysNull
               protected static final Integer NO_MODIFIERS;
               @AlwaysNull
               protected static final String NO_NAME;
               @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
               @MaybeNull
               private final Integer modifiers;
               @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
               @MaybeNull
               private final String name;

               protected ParameterToken() {
                  this(NO_NAME);
               }

               protected ParameterToken(@MaybeNull String var1) {
                  this(var1, NO_MODIFIERS);
               }

               protected ParameterToken(@MaybeNull String var1, @MaybeNull Integer var2) {
                  this.name = var1;
                  this.modifiers = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     ParameterToken var4;
                     label40: {
                        Integer var2 = this.modifiers;
                        var4 = (ParameterToken)var1;
                        Integer var3 = var4.modifiers;
                        if (var3 != null) {
                           if (var2 != null) {
                              if (!var2.equals(var3)) {
                                 return false;
                              }
                              break label40;
                           }
                        } else if (var2 == null) {
                           break label40;
                        }

                        return false;
                     }

                     String var6 = this.name;
                     String var5 = var4.name;
                     if (var5 != null) {
                        if (var6 == null) {
                           return false;
                        }

                        if (!var6.equals(var5)) {
                           return false;
                        }
                     } else if (var6 != null) {
                        return false;
                     }

                     return true;
                  }
               }

               @MaybeNull
               protected Integer getModifiers() {
                  return this.modifiers;
               }

               @MaybeNull
               protected String getName() {
                  return this.name;
               }

               public int hashCode() {
                  int var2 = this.getClass().hashCode() * 31;
                  String var3 = this.name;
                  int var1 = var2;
                  if (var3 != null) {
                     var1 = var2 + var3.hashCode();
                  }

                  var2 = var1 * 31;
                  Integer var4 = this.modifiers;
                  var1 = var2;
                  if (var4 != null) {
                     var1 = var2 + var4.hashCode();
                  }

                  return var1;
               }
            }
         }

         protected class MethodTokenList extends MethodList.AbstractBase<MethodDescription.InDefinedShape> {
            final LazyTypeDescription this$0;

            protected MethodTokenList(LazyTypeDescription var1) {
               this.this$0 = var1;
            }

            public MethodDescription.InDefinedShape get(int var1) {
               return ((MethodToken)this.this$0.methodTokens.get(var1)).toMethodDescription(this.this$0);
            }

            public int size() {
               return this.this$0.methodTokens.size();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class RecordComponentToken {
            private final List<AnnotationToken> annotationTokens;
            private final String descriptor;
            @UnknownNull
            private final String genericSignature;
            private final String name;
            private final GenericTypeToken.Resolution.ForRecordComponent signatureResolution;
            private final Map<String, List<AnnotationToken>> typeAnnotationTokens;

            protected RecordComponentToken(String var1, String var2, @MaybeNull String var3, Map<String, List<AnnotationToken>> var4, List<AnnotationToken> var5) {
               this.name = var1;
               this.descriptor = var2;
               this.genericSignature = var3;
               Object var6;
               if (TypeDescription.AbstractBase.RAW_TYPES) {
                  var6 = TypePool.Default.LazyTypeDescription.GenericTypeToken.Resolution.Raw.INSTANCE;
               } else {
                  var6 = TypePool.Default.GenericTypeExtractor.ForSignature.OfRecordComponent.extract(var3);
               }

               this.signatureResolution = (GenericTypeToken.Resolution.ForRecordComponent)var6;
               this.typeAnnotationTokens = var4;
               this.annotationTokens = var5;
            }

            private RecordComponentDescription.InDefinedShape toRecordComponentDescription(LazyTypeDescription var1) {
               return var1.new LazyRecordComponentDescription(var1, this.name, this.descriptor, this.genericSignature, this.signatureResolution, this.typeAnnotationTokens, this.annotationTokens);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.name;
                  RecordComponentToken var3 = (RecordComponentToken)var1;
                  if (!var2.equals(var3.name)) {
                     return false;
                  } else if (!this.descriptor.equals(var3.descriptor)) {
                     return false;
                  } else if (!this.genericSignature.equals(var3.genericSignature)) {
                     return false;
                  } else if (!this.signatureResolution.equals(var3.signatureResolution)) {
                     return false;
                  } else if (!this.typeAnnotationTokens.equals(var3.typeAnnotationTokens)) {
                     return false;
                  } else {
                     return this.annotationTokens.equals(var3.annotationTokens);
                  }
               }
            }

            public int hashCode() {
               return (((((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.descriptor.hashCode()) * 31 + this.genericSignature.hashCode()) * 31 + this.signatureResolution.hashCode()) * 31 + this.typeAnnotationTokens.hashCode()) * 31 + this.annotationTokens.hashCode();
            }
         }

         protected class RecordComponentTokenList extends RecordComponentList.AbstractBase<RecordComponentDescription.InDefinedShape> {
            final LazyTypeDescription this$0;

            protected RecordComponentTokenList(LazyTypeDescription var1) {
               this.this$0 = var1;
            }

            public RecordComponentDescription.InDefinedShape get(int var1) {
               return ((RecordComponentToken)this.this$0.recordComponentTokens.get(var1)).toRecordComponentDescription(this.this$0);
            }

            public int size() {
               return this.this$0.recordComponentTokens.size();
            }
         }

         protected static class TokenizedGenericType extends TypeDescription.Generic.LazyProjection.WithEagerNavigation {
            private final Map<String, List<AnnotationToken>> annotationTokens;
            private transient TypeDescription erasure;
            private final GenericTypeToken genericTypeToken;
            private final String rawTypeDescriptor;
            private transient TypeDescription.Generic resolved;
            private final TypePool typePool;
            private final TypeVariableSource typeVariableSource;

            protected TokenizedGenericType(TypePool var1, GenericTypeToken var2, String var3, Map<String, List<AnnotationToken>> var4, TypeVariableSource var5) {
               this.typePool = var1;
               this.genericTypeToken = var2;
               this.rawTypeDescriptor = var3;
               this.annotationTokens = var4;
               this.typeVariableSource = var5;
            }

            protected static TypeDescription.Generic of(TypePool var0, GenericTypeToken var1, String var2, @MaybeNull Map<String, List<AnnotationToken>> var3, TypeVariableSource var4) {
               Map var5 = var3;
               if (var3 == null) {
                  var5 = Collections.emptyMap();
               }

               return new TokenizedGenericType(var0, var1, var2, var5, var4);
            }

            protected static TypeDescription toErasure(TypePool var0, String var1) {
               Type var2 = Type.getType(var1);
               if (var2.getSort() == 9) {
                  var1 = var2.getInternalName().replace('/', '.');
               } else {
                  var1 = var2.getClassName();
               }

               return var0.describe(var1).resolve();
            }

            @CachedReturnPlugin.Enhance("erasure")
            public TypeDescription asErasure() {
               TypeDescription var1;
               if (this.erasure != null) {
                  var1 = null;
               } else {
                  var1 = toErasure(this.typePool, this.rawTypeDescriptor);
               }

               if (var1 == null) {
                  var1 = this.erasure;
                  TypeDescription var2 = (TypeDescription)var1;
               } else {
                  this.erasure = var1;
               }

               return var1;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.resolve().getDeclaredAnnotations();
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected TypeDescription.Generic resolve() {
               TypeDescription.Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  var1 = this.genericTypeToken.toGenericType(this.typePool, this.typeVariableSource, "", this.annotationTokens);
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  TypeDescription.Generic var2 = (TypeDescription.Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }

            protected static class Malformed extends TypeDescription.Generic.LazyProjection.WithEagerNavigation {
               private final String rawTypeDescriptor;
               private final TypePool typePool;

               protected Malformed(TypePool var1, String var2) {
                  this.typePool = var1;
                  this.rawTypeDescriptor = var2;
               }

               public TypeDescription asErasure() {
                  return TypePool.Default.LazyTypeDescription.TokenizedGenericType.toErasure(this.typePool, this.rawTypeDescriptor);
               }

               public AnnotationList getDeclaredAnnotations() {
                  throw new GenericSignatureFormatError();
               }

               protected TypeDescription.Generic resolve() {
                  throw new GenericSignatureFormatError();
               }

               protected static class TokenList extends TypeList.Generic.AbstractBase {
                  private final List<String> rawTypeDescriptors;
                  private final TypePool typePool;

                  protected TokenList(TypePool var1, List<String> var2) {
                     this.typePool = var1;
                     this.rawTypeDescriptors = var2;
                  }

                  public TypeList asErasures() {
                     return new LazyTypeList(this.typePool, this.rawTypeDescriptors);
                  }

                  public TypeDescription.Generic get(int var1) {
                     return new Malformed(this.typePool, (String)this.rawTypeDescriptors.get(var1));
                  }

                  public int size() {
                     return this.rawTypeDescriptors.size();
                  }
               }
            }

            protected static class TokenList extends TypeList.Generic.AbstractBase {
               private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
               private final List<GenericTypeToken> genericTypeTokens;
               private final List<String> rawTypeDescriptors;
               private final TypePool typePool;
               private final TypeVariableSource typeVariableSource;

               private TokenList(TypePool var1, List<GenericTypeToken> var2, Map<Integer, Map<String, List<AnnotationToken>>> var3, List<String> var4, TypeVariableSource var5) {
                  this.typePool = var1;
                  this.genericTypeTokens = var2;
                  this.annotationTokens = var3;
                  this.rawTypeDescriptors = var4;
                  this.typeVariableSource = var5;
               }

               // $FF: synthetic method
               TokenList(TypePool var1, List var2, Map var3, List var4, TypeVariableSource var5, Object var6) {
                  this(var1, var2, var3, var4, var5);
               }

               public TypeList asErasures() {
                  return new LazyTypeList(this.typePool, this.rawTypeDescriptors);
               }

               public TypeDescription.Generic get(int var1) {
                  TypeDescription.Generic var2;
                  if (this.rawTypeDescriptors.size() == this.genericTypeTokens.size()) {
                     var2 = TypePool.Default.LazyTypeDescription.TokenizedGenericType.of(this.typePool, (GenericTypeToken)this.genericTypeTokens.get(var1), (String)this.rawTypeDescriptors.get(var1), (Map)this.annotationTokens.get(var1), this.typeVariableSource);
                  } else {
                     var2 = TypePool.Default.LazyTypeDescription.TokenizedGenericType.toErasure(this.typePool, (String)this.rawTypeDescriptors.get(var1)).asGenericType();
                  }

                  return var2;
               }

               public int size() {
                  return this.rawTypeDescriptors.size();
               }
            }

            protected static class TypeVariableList extends TypeList.Generic.AbstractBase {
               private final Map<Integer, Map<String, List<AnnotationToken>>> annotationTokens;
               private final Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> boundAnnotationTokens;
               private final TypePool typePool;
               private final TypeVariableSource typeVariableSource;
               private final List<GenericTypeToken.OfFormalTypeVariable> typeVariables;

               protected TypeVariableList(TypePool var1, List<GenericTypeToken.OfFormalTypeVariable> var2, TypeVariableSource var3, Map<Integer, Map<String, List<AnnotationToken>>> var4, Map<Integer, Map<Integer, Map<String, List<AnnotationToken>>>> var5) {
                  this.typePool = var1;
                  this.typeVariables = var2;
                  this.typeVariableSource = var3;
                  this.annotationTokens = var4;
                  this.boundAnnotationTokens = var5;
               }

               public TypeDescription.Generic get(int var1) {
                  return ((GenericTypeToken.OfFormalTypeVariable)this.typeVariables.get(var1)).toGenericType(this.typePool, this.typeVariableSource, (Map)this.annotationTokens.get(var1), (Map)this.boundAnnotationTokens.get(var1));
               }

               public int size() {
                  return this.typeVariables.size();
               }
            }
         }

         protected interface TypeContainment {
            @MaybeNull
            MethodDescription.InDefinedShape getEnclosingMethod(TypePool var1);

            @MaybeNull
            TypeDescription getEnclosingType(TypePool var1);

            boolean isLocalType();

            boolean isSelfContained();

            public static enum SelfContained implements TypeContainment {
               private static final SelfContained[] $VALUES;
               INSTANCE;

               static {
                  SelfContained var0 = new SelfContained("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new SelfContained[]{var0};
               }

               @MaybeNull
               public MethodDescription.InDefinedShape getEnclosingMethod(TypePool var1) {
                  return MethodDescription.UNDEFINED;
               }

               @MaybeNull
               public TypeDescription getEnclosingType(TypePool var1) {
                  return TypeDescription.UNDEFINED;
               }

               public boolean isLocalType() {
                  return false;
               }

               public boolean isSelfContained() {
                  return true;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithinMethod implements TypeContainment {
               private final String methodDescriptor;
               private final String methodName;
               private final String name;

               protected WithinMethod(String var1, String var2, String var3) {
                  this.name = var1.replace('/', '.');
                  this.methodName = var2;
                  this.methodDescriptor = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.name;
                     WithinMethod var3 = (WithinMethod)var1;
                     if (!var2.equals(var3.name)) {
                        return false;
                     } else if (!this.methodName.equals(var3.methodName)) {
                        return false;
                     } else {
                        return this.methodDescriptor.equals(var3.methodDescriptor);
                     }
                  }
               }

               public MethodDescription.InDefinedShape getEnclosingMethod(TypePool var1) {
                  TypeDescription var3 = this.getEnclosingType(var1);
                  if (var3 != null) {
                     MethodList var2 = (MethodList)var3.getDeclaredMethods().filter(ElementMatchers.hasMethodName(this.methodName).and(ElementMatchers.hasDescriptor(this.methodDescriptor)));
                     if (!var2.isEmpty()) {
                        return (MethodDescription.InDefinedShape)var2.getOnly();
                     } else {
                        StringBuilder var5 = new StringBuilder();
                        var5.append(this.methodName);
                        var5.append(this.methodDescriptor);
                        var5.append(" not declared by ");
                        var5.append(var3);
                        throw new IllegalStateException(var5.toString());
                     }
                  } else {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Could not resolve enclosing type ");
                     var4.append(this.name);
                     throw new IllegalStateException(var4.toString());
                  }
               }

               public TypeDescription getEnclosingType(TypePool var1) {
                  return var1.describe(this.name).resolve();
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.methodName.hashCode()) * 31 + this.methodDescriptor.hashCode();
               }

               public boolean isLocalType() {
                  return true;
               }

               public boolean isSelfContained() {
                  return false;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class WithinType implements TypeContainment {
               private final boolean localType;
               private final String name;

               protected WithinType(String var1, boolean var2) {
                  this.name = var1.replace('/', '.');
                  this.localType = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     boolean var2 = this.localType;
                     WithinType var3 = (WithinType)var1;
                     if (var2 != var3.localType) {
                        return false;
                     } else {
                        return this.name.equals(var3.name);
                     }
                  }
               }

               @MaybeNull
               public MethodDescription.InDefinedShape getEnclosingMethod(TypePool var1) {
                  return MethodDescription.UNDEFINED;
               }

               public TypeDescription getEnclosingType(TypePool var1) {
                  return var1.describe(this.name).resolve();
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.localType;
               }

               public boolean isLocalType() {
                  return this.localType;
               }

               public boolean isSelfContained() {
                  return false;
               }
            }
         }
      }

      protected static class ParameterBag {
         private final Map<Integer, String> parameterRegistry;
         private final Type[] parameterType;

         protected ParameterBag(Type[] var1) {
            this.parameterType = var1;
            this.parameterRegistry = new HashMap();
         }

         protected void register(int var1, String var2) {
            this.parameterRegistry.put(var1, var2);
         }

         protected List<LazyTypeDescription.MethodToken.ParameterToken> resolve(boolean var1) {
            ArrayList var8 = new ArrayList(this.parameterType.length);
            int var2;
            if (var1) {
               var2 = StackSize.ZERO.getSize();
            } else {
               var2 = StackSize.SINGLE.getSize();
            }

            Type[] var7 = this.parameterType;
            int var5 = var7.length;
            byte var4 = 0;
            int var3 = var2;

            for(var2 = var4; var2 < var5; ++var2) {
               Type var9 = var7[var2];
               String var6 = (String)this.parameterRegistry.get(var3);
               LazyTypeDescription.MethodToken.ParameterToken var10;
               if (var6 == null) {
                  var10 = new LazyTypeDescription.MethodToken.ParameterToken();
               } else {
                  var10 = new LazyTypeDescription.MethodToken.ParameterToken(var6);
               }

               var8.add(var10);
               var3 += var9.getSize();
            }

            return var8;
         }
      }

      public static enum ReaderMode {
         private static final ReaderMode[] $VALUES;
         EXTENDED,
         FAST;

         private final int flags;

         static {
            ReaderMode var0 = new ReaderMode("EXTENDED", 0, 4);
            EXTENDED = var0;
            ReaderMode var1 = new ReaderMode("FAST", 1, 1);
            FAST = var1;
            $VALUES = new ReaderMode[]{var0, var1};
         }

         private ReaderMode(int var3) {
            this.flags = var3;
         }

         protected int getFlags() {
            return this.flags;
         }

         public boolean isExtended() {
            boolean var1;
            if (this == EXTENDED) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }
      }

      protected class TypeExtractor extends ClassVisitor {
         private static final int REAL_MODIFIER_MASK = 65535;
         private static final int SUPER_CLASS_INDEX = -1;
         private int actualModifiers;
         private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
         private boolean anonymousType;
         @MaybeNull
         private ClassFileVersion classFileVersion;
         private final List<String> declaredTypes;
         @MaybeNull
         private String declaringTypeName;
         private final List<LazyTypeDescription.FieldToken> fieldTokens;
         @MaybeNull
         private String genericSignature;
         @MaybeNull
         private String[] interfaceName;
         @MaybeNull
         private String internalName;
         private final List<LazyTypeDescription.MethodToken> methodTokens;
         private int modifiers;
         @MaybeNull
         private String nestHost;
         private final List<String> nestMembers;
         private final List<String> permittedSubclasses;
         private final List<LazyTypeDescription.RecordComponentToken> recordComponentTokens;
         @MaybeNull
         private String superClassName;
         private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> superTypeAnnotationTokens;
         final Default this$0;
         private LazyTypeDescription.TypeContainment typeContainment;
         private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> typeVariableAnnotationTokens;
         private final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> typeVariableBoundsAnnotationTokens;

         protected TypeExtractor(Default var1) {
            super(OpenedClassReader.ASM_API);
            this.this$0 = var1;
            this.superTypeAnnotationTokens = new HashMap();
            this.typeVariableAnnotationTokens = new HashMap();
            this.typeVariableBoundsAnnotationTokens = new HashMap();
            this.annotationTokens = new ArrayList();
            this.fieldTokens = new ArrayList();
            this.methodTokens = new ArrayList();
            this.recordComponentTokens = new ArrayList();
            this.anonymousType = false;
            this.typeContainment = TypePool.Default.LazyTypeDescription.TypeContainment.SelfContained.INSTANCE;
            this.nestMembers = new ArrayList();
            this.declaredTypes = new ArrayList();
            this.permittedSubclasses = new ArrayList();
         }

         protected TypeDescription toTypeDescription() {
            if (this.internalName != null && this.classFileVersion != null) {
               Map var5 = (Map)this.superTypeAnnotationTokens.remove(-1);
               Default var6 = this.this$0;
               int var2 = this.actualModifiers;
               int var1 = this.modifiers;
               String var12 = this.internalName;
               String var7 = this.superClassName;
               String[] var9 = this.interfaceName;
               String var11 = this.genericSignature;
               LazyTypeDescription.TypeContainment var8 = this.typeContainment;
               String var13 = this.declaringTypeName;
               List var15 = this.declaredTypes;
               boolean var3 = this.anonymousType;
               String var14 = this.nestHost;
               List var10 = this.nestMembers;
               Map var4 = var5;
               if (var5 == null) {
                  var4 = Collections.emptyMap();
               }

               return new LazyTypeDescription(var6, var2, var1, var12, var7, var9, var11, var8, var13, var15, var3, var14, var10, var4, this.superTypeAnnotationTokens, this.typeVariableAnnotationTokens, this.typeVariableBoundsAnnotationTokens, this.annotationTokens, this.fieldTokens, this.methodTokens, this.recordComponentTokens, this.permittedSubclasses, this.classFileVersion);
            } else {
               throw new IllegalStateException("Internal name or class file version were not set");
            }
         }

         public void visit(int var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String[] var6) {
            this.modifiers = '\uffff' & var2;
            this.actualModifiers = var2;
            this.internalName = var3;
            this.genericSignature = var4;
            this.superClassName = var5;
            this.interfaceName = var6;
            this.classFileVersion = ClassFileVersion.ofMinorMajor(var1);
         }

         public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
            return new AnnotationExtractor(this, var1, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(this.this$0, var1));
         }

         public FieldVisitor visitField(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull Object var5) {
            return new FieldExtractor(this, var1 & '\uffff', var2, var3, var4);
         }

         public void visitInnerClass(String var1, @MaybeNull String var2, @MaybeNull String var3, int var4) {
            if (var1.equals(this.internalName)) {
               if (var2 != null) {
                  this.declaringTypeName = var2;
                  if (this.typeContainment.isSelfContained()) {
                     this.typeContainment = new LazyTypeDescription.TypeContainment.WithinType(var2, false);
                  }
               }

               if (var3 == null && !this.typeContainment.isSelfContained()) {
                  this.anonymousType = true;
               }

               this.modifiers = '\uffff' & var4;
            } else if (var2 != null && var3 != null && var2.equals(this.internalName)) {
               List var5 = this.declaredTypes;
               StringBuilder var6 = new StringBuilder();
               var6.append("L");
               var6.append(var1);
               var6.append(";");
               var5.add(var6.toString());
            }

         }

         @MaybeNull
         public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
            Object var6;
            if (var2.equals("<clinit>")) {
               var6 = TypePool.Default.IGNORE_METHOD;
            } else {
               var6 = new MethodExtractor(this, var1 & '\uffff', var2, var3, var4, var5);
            }

            return (MethodVisitor)var6;
         }

         public void visitNestHost(String var1) {
            this.nestHost = var1;
         }

         public void visitNestMember(String var1) {
            this.nestMembers.add(var1);
         }

         public void visitOuterClass(@MaybeNull String var1, @MaybeNull String var2, String var3) {
            if (var2 != null && !var2.equals("<clinit>")) {
               this.typeContainment = new LazyTypeDescription.TypeContainment.WithinMethod(var1, var2, var3);
            } else if (var1 != null) {
               this.typeContainment = new LazyTypeDescription.TypeContainment.WithinType(var1, true);
            }

         }

         public void visitPermittedSubclass(String var1) {
            this.permittedSubclasses.add(var1);
         }

         public RecordComponentVisitor visitRecordComponent(String var1, String var2, @MaybeNull String var3) {
            return new RecordComponentExtractor(this, var1, var2, var3);
         }

         public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
            TypeReference var5 = new TypeReference(var1);
            var1 = var5.getSort();
            Object var6;
            if (var1 != 0) {
               if (var1 != 16) {
                  if (var1 != 17) {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Unexpected type reference: ");
                     var7.append(var5.getSort());
                     throw new IllegalArgumentException(var7.toString());
                  }

                  var6 = new AnnotationRegistrant.ForTypeVariable.WithIndex.DoubleIndexed(var3, var2, var5.getTypeParameterBoundIndex(), var5.getTypeParameterIndex(), this.typeVariableBoundsAnnotationTokens);
               } else {
                  var6 = new AnnotationRegistrant.ForTypeVariable.WithIndex(var3, var2, var5.getSuperTypeIndex(), this.superTypeAnnotationTokens);
               }
            } else {
               var6 = new AnnotationRegistrant.ForTypeVariable.WithIndex(var3, var2, var5.getTypeParameterIndex(), this.typeVariableAnnotationTokens);
            }

            return new AnnotationExtractor(this, (AnnotationRegistrant)var6, new ComponentTypeLocator.ForAnnotationProperty(this.this$0, var3));
         }

         protected class AnnotationExtractor extends AnnotationVisitor {
            private final AnnotationRegistrant annotationRegistrant;
            private final ComponentTypeLocator componentTypeLocator;
            final TypeExtractor this$1;

            protected AnnotationExtractor(TypeExtractor var1, String var2, int var3, Map var4, ComponentTypeLocator var5) {
               this(var1, new AnnotationRegistrant.ForByteCodeElement.WithIndex(var2, var3, var4), var5);
            }

            protected AnnotationExtractor(TypeExtractor var1, String var2, List var3, ComponentTypeLocator var4) {
               this(var1, new AnnotationRegistrant.ForByteCodeElement(var2, var3), var4);
            }

            protected AnnotationExtractor(TypeExtractor var1, AnnotationRegistrant var2, ComponentTypeLocator var3) {
               super(OpenedClassReader.ASM_API);
               this.this$1 = var1;
               this.annotationRegistrant = var2;
               this.componentTypeLocator = var3;
            }

            public void visit(String var1, Object var2) {
               if (var2 instanceof Type) {
                  Type var5 = (Type)var2;
                  AnnotationRegistrant var3 = this.annotationRegistrant;
                  Default var4 = this.this$1.this$0;
                  String var6;
                  if (var5.getSort() == 9) {
                     var6 = var5.getInternalName().replace('/', '.');
                  } else {
                     var6 = var5.getClassName();
                  }

                  var3.register(var1, new LazyTypeDescription.LazyAnnotationValue.ForTypeValue(var4, var6));
               } else {
                  this.annotationRegistrant.register(var1, AnnotationValue.ForConstant.of(var2));
               }

            }

            public AnnotationVisitor visitAnnotation(String var1, String var2) {
               return this.this$1.new AnnotationExtractor(this.this$1, new AnnotationLookup(this, var2, var1), new ComponentTypeLocator.ForAnnotationProperty(this.this$1.this$0, var2));
            }

            public AnnotationVisitor visitArray(String var1) {
               return this.this$1.new AnnotationExtractor(this.this$1, new ArrayLookup(this, var1, this.componentTypeLocator.bind(var1)), TypePool.Default.ComponentTypeLocator.Illegal.INSTANCE);
            }

            public void visitEnd() {
               this.annotationRegistrant.onComplete();
            }

            public void visitEnum(String var1, String var2, String var3) {
               this.annotationRegistrant.register(var1, new LazyTypeDescription.LazyAnnotationValue.ForEnumerationValue(this.this$1.this$0, var2.substring(1, var2.length() - 1).replace('/', '.'), var3));
            }

            protected class AnnotationLookup implements AnnotationRegistrant {
               private final String descriptor;
               private final String name;
               final AnnotationExtractor this$2;
               private final Map<String, AnnotationValue<?, ?>> values;

               protected AnnotationLookup(AnnotationExtractor var1, String var2, String var3) {
                  this.this$2 = var1;
                  this.descriptor = var2;
                  this.name = var3;
                  this.values = new HashMap();
               }

               public void onComplete() {
                  this.this$2.annotationRegistrant.register(this.name, new LazyTypeDescription.LazyAnnotationValue.ForAnnotationValue(this.this$2.this$1.this$0, new LazyTypeDescription.AnnotationToken(this.descriptor, this.values)));
               }

               public void register(String var1, AnnotationValue<?, ?> var2) {
                  this.values.put(var1, var2);
               }
            }

            protected class ArrayLookup implements AnnotationRegistrant {
               private final AbstractBase.ComponentTypeReference componentTypeReference;
               private final String name;
               final AnnotationExtractor this$2;
               private final List<AnnotationValue<?, ?>> values;

               private ArrayLookup(AnnotationExtractor var1, String var2, AbstractBase.ComponentTypeReference var3) {
                  this.this$2 = var1;
                  this.name = var2;
                  this.componentTypeReference = var3;
                  this.values = new ArrayList();
               }

               // $FF: synthetic method
               ArrayLookup(AnnotationExtractor var1, String var2, AbstractBase.ComponentTypeReference var3, Object var4) {
                  this(var1, var2, var3);
               }

               public void onComplete() {
                  this.this$2.annotationRegistrant.register(this.name, new LazyTypeDescription.LazyAnnotationValue.ForArray(this.this$2.this$1.this$0, this.componentTypeReference, this.values));
               }

               public void register(String var1, AnnotationValue<?, ?> var2) {
                  this.values.add(var2);
               }
            }
         }

         protected class FieldExtractor extends FieldVisitor {
            private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
            private final String descriptor;
            @MaybeNull
            private final String genericSignature;
            private final String internalName;
            private final int modifiers;
            final TypeExtractor this$1;
            private final Map<String, List<LazyTypeDescription.AnnotationToken>> typeAnnotationTokens;

            protected FieldExtractor(TypeExtractor var1, int var2, String var3, @MaybeNull String var4, String var5) {
               super(OpenedClassReader.ASM_API);
               this.this$1 = var1;
               this.modifiers = var2;
               this.internalName = var3;
               this.descriptor = var4;
               this.genericSignature = var5;
               this.typeAnnotationTokens = new HashMap();
               this.annotationTokens = new ArrayList();
            }

            public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
               TypeExtractor var3 = this.this$1;
               return var3.new AnnotationExtractor(var3, var1, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(var3.this$0, var1));
            }

            public void visitEnd() {
               this.this$1.fieldTokens.add(new LazyTypeDescription.FieldToken(this.internalName, this.modifiers, this.descriptor, this.genericSignature, this.typeAnnotationTokens, this.annotationTokens));
            }

            @MaybeNull
            public AnnotationVisitor visitTypeAnnotation(int var1, @MaybeNull TypePath var2, String var3, boolean var4) {
               TypeReference var5 = new TypeReference(var1);
               if (var5.getSort() == 19) {
                  AnnotationRegistrant.ForTypeVariable var8 = new AnnotationRegistrant.ForTypeVariable(var3, var2, this.typeAnnotationTokens);
                  TypeExtractor var6 = this.this$1;
                  return var6.new AnnotationExtractor(var6, var8, new ComponentTypeLocator.ForAnnotationProperty(var6.this$0, var3));
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Unexpected type reference on field: ");
                  var7.append(var5.getSort());
                  throw new IllegalStateException(var7.toString());
               }
            }
         }

         protected class MethodExtractor extends MethodVisitor implements AnnotationRegistrant {
            private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
            @MaybeNull
            private AnnotationValue<?, ?> defaultValue;
            private final String descriptor;
            @MaybeNull
            private final String[] exceptionName;
            private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> exceptionTypeAnnotationTokens;
            @MaybeNull
            private Label firstLabel;
            @MaybeNull
            private final String genericSignature;
            private final String internalName;
            private int invisibleParameterShift;
            private final ParameterBag legacyParameterBag;
            private final int modifiers;
            private final Map<Integer, List<LazyTypeDescription.AnnotationToken>> parameterAnnotationTokens;
            private final List<LazyTypeDescription.MethodToken.ParameterToken> parameterTokens;
            private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> parameterTypeAnnotationTokens;
            private final Map<String, List<LazyTypeDescription.AnnotationToken>> receiverTypeAnnotationTokens;
            private final Map<String, List<LazyTypeDescription.AnnotationToken>> returnTypeAnnotationTokens;
            final TypeExtractor this$1;
            private final Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>> typeVariableAnnotationTokens;
            private final Map<Integer, Map<Integer, Map<String, List<LazyTypeDescription.AnnotationToken>>>> typeVariableBoundAnnotationTokens;
            private int visibleParameterShift;

            protected MethodExtractor(TypeExtractor var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String var5, String[] var6) {
               super(OpenedClassReader.ASM_API);
               this.this$1 = var1;
               this.modifiers = var2;
               this.internalName = var3;
               this.descriptor = var4;
               this.genericSignature = var5;
               this.exceptionName = var6;
               this.typeVariableAnnotationTokens = new HashMap();
               this.typeVariableBoundAnnotationTokens = new HashMap();
               this.returnTypeAnnotationTokens = new HashMap();
               this.parameterTypeAnnotationTokens = new HashMap();
               this.exceptionTypeAnnotationTokens = new HashMap();
               this.receiverTypeAnnotationTokens = new HashMap();
               this.annotationTokens = new ArrayList();
               this.parameterAnnotationTokens = new HashMap();
               this.parameterTokens = new ArrayList();
               this.legacyParameterBag = new ParameterBag(Type.getMethodType(var4).getArgumentTypes());
            }

            public void onComplete() {
            }

            public void register(String var1, AnnotationValue<?, ?> var2) {
               this.defaultValue = var2;
            }

            public void visitAnnotableParameterCount(int var1, boolean var2) {
               if (var2) {
                  this.visibleParameterShift = Type.getMethodType(this.descriptor).getArgumentTypes().length - var1;
               } else {
                  this.invisibleParameterShift = Type.getMethodType(this.descriptor).getArgumentTypes().length - var1;
               }

            }

            public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
               TypeExtractor var3 = this.this$1;
               return var3.new AnnotationExtractor(var3, var1, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(var3.this$0, var1));
            }

            public AnnotationVisitor visitAnnotationDefault() {
               return this.this$1.new AnnotationExtractor(this.this$1, this, new ComponentTypeLocator.ForArrayType(this.descriptor));
            }

            public void visitEnd() {
               List var11 = this.this$1.methodTokens;
               String var4 = this.internalName;
               int var1 = this.modifiers;
               String var16 = this.descriptor;
               String var13 = this.genericSignature;
               String[] var5 = this.exceptionName;
               Map var12 = this.typeVariableAnnotationTokens;
               Map var7 = this.typeVariableBoundAnnotationTokens;
               Map var15 = this.returnTypeAnnotationTokens;
               Map var6 = this.parameterTypeAnnotationTokens;
               Map var10 = this.exceptionTypeAnnotationTokens;
               Map var14 = this.receiverTypeAnnotationTokens;
               List var9 = this.annotationTokens;
               Map var8 = this.parameterAnnotationTokens;
               List var17;
               if (this.parameterTokens.isEmpty()) {
                  ParameterBag var3 = this.legacyParameterBag;
                  boolean var2;
                  if ((this.modifiers & 8) != 0) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  var17 = var3.resolve(var2);
               } else {
                  var17 = this.parameterTokens;
               }

               var11.add(new LazyTypeDescription.MethodToken(var4, var1, var16, var13, var5, var12, var7, var15, var6, var10, var14, var9, var8, var17, this.defaultValue));
            }

            public void visitLabel(Label var1) {
               if (this.this$1.this$0.readerMode.isExtended() && this.firstLabel == null) {
                  this.firstLabel = var1;
               }

            }

            public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
               if (this.this$1.this$0.readerMode.isExtended() && var4 == this.firstLabel) {
                  this.legacyParameterBag.register(var6, var1);
               }

            }

            public void visitParameter(String var1, int var2) {
               this.parameterTokens.add(new LazyTypeDescription.MethodToken.ParameterToken(var1, var2));
            }

            public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
               TypeExtractor var5 = this.this$1;
               int var4;
               if (var3) {
                  var4 = this.visibleParameterShift;
               } else {
                  var4 = this.invisibleParameterShift;
               }

               return var5.new AnnotationExtractor(var5, var2, var1 + var4, this.parameterAnnotationTokens, new ComponentTypeLocator.ForAnnotationProperty(var5.this$0, var2));
            }

            @MaybeNull
            public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
               TypeReference var5 = new TypeReference(var1);
               var1 = var5.getSort();
               Object var7;
               if (var1 != 1) {
                  switch (var1) {
                     case 18:
                        var7 = new AnnotationRegistrant.ForTypeVariable.WithIndex.DoubleIndexed(var3, var2, var5.getTypeParameterBoundIndex(), var5.getTypeParameterIndex(), this.typeVariableBoundAnnotationTokens);
                        break;
                     case 19:
                        return null;
                     case 20:
                        var7 = new AnnotationRegistrant.ForTypeVariable(var3, var2, this.returnTypeAnnotationTokens);
                        break;
                     case 21:
                        var7 = new AnnotationRegistrant.ForTypeVariable(var3, var2, this.receiverTypeAnnotationTokens);
                        break;
                     case 22:
                        var7 = new AnnotationRegistrant.ForTypeVariable.WithIndex(var3, var2, var5.getFormalParameterIndex(), this.parameterTypeAnnotationTokens);
                        break;
                     case 23:
                        var7 = new AnnotationRegistrant.ForTypeVariable.WithIndex(var3, var2, var5.getExceptionIndex(), this.exceptionTypeAnnotationTokens);
                        break;
                     default:
                        StringBuilder var8 = new StringBuilder();
                        var8.append("Unexpected type reference on method: ");
                        var8.append(var5.getSort());
                        throw new IllegalStateException(var8.toString());
                  }
               } else {
                  var7 = new AnnotationRegistrant.ForTypeVariable.WithIndex(var3, var2, var5.getTypeParameterIndex(), this.typeVariableAnnotationTokens);
               }

               TypeExtractor var6 = this.this$1;
               return var6.new AnnotationExtractor(var6, (AnnotationRegistrant)var7, new ComponentTypeLocator.ForAnnotationProperty(var6.this$0, var3));
            }
         }

         protected class RecordComponentExtractor extends RecordComponentVisitor {
            private final List<LazyTypeDescription.AnnotationToken> annotationTokens;
            private final String descriptor;
            @MaybeNull
            private final String genericSignature;
            private final String name;
            final TypeExtractor this$1;
            private final Map<String, List<LazyTypeDescription.AnnotationToken>> typeAnnotationTokens;

            protected RecordComponentExtractor(TypeExtractor var1, String var2, @MaybeNull String var3, String var4) {
               super(OpenedClassReader.ASM_API);
               this.this$1 = var1;
               this.name = var2;
               this.descriptor = var3;
               this.genericSignature = var4;
               this.typeAnnotationTokens = new HashMap();
               this.annotationTokens = new ArrayList();
            }

            public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
               TypeExtractor var3 = this.this$1;
               return var3.new AnnotationExtractor(var3, var1, this.annotationTokens, new ComponentTypeLocator.ForAnnotationProperty(var3.this$0, var1));
            }

            public void visitEnd() {
               this.this$1.recordComponentTokens.add(new LazyTypeDescription.RecordComponentToken(this.name, this.descriptor, this.genericSignature, this.typeAnnotationTokens, this.annotationTokens));
            }

            public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
               TypeReference var5 = new TypeReference(var1);
               if (var5.getSort() == 19) {
                  AnnotationRegistrant.ForTypeVariable var8 = new AnnotationRegistrant.ForTypeVariable(var3, var2, this.typeAnnotationTokens);
                  TypeExtractor var6 = this.this$1;
                  return var6.new AnnotationExtractor(var6, var8, new ComponentTypeLocator.ForAnnotationProperty(var6.this$0, var3));
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Unexpected type reference on record component: ");
                  var7.append(var5.getSort());
                  throw new IllegalStateException(var7.toString());
               }
            }
         }
      }

      public static class WithLazyResolution extends Default {
         public WithLazyResolution(CacheProvider var1, ClassFileLocator var2, ReaderMode var3) {
            this(var1, var2, var3, TypePool.Empty.INSTANCE);
         }

         public WithLazyResolution(CacheProvider var1, ClassFileLocator var2, ReaderMode var3, TypePool var4) {
            super(var1, var2, var3, var4);
         }

         // $FF: synthetic method
         static Resolution access$001(WithLazyResolution var0, String var1) {
            return var0.doDescribe(var1);
         }

         public static TypePool of(@MaybeNull ClassLoader var0) {
            return of(ClassFileLocator.ForClassLoader.of(var0));
         }

         public static TypePool of(ClassFileLocator var0) {
            return new WithLazyResolution(new CacheProvider.Simple(), var0, TypePool.Default.ReaderMode.FAST);
         }

         public static TypePool ofBootLoader() {
            return of(ClassFileLocator.ForClassLoader.ofBootLoader());
         }

         public static TypePool ofPlatformLoader() {
            return of(ClassFileLocator.ForClassLoader.ofPlatformLoader());
         }

         public static TypePool ofSystemLoader() {
            return of(ClassFileLocator.ForClassLoader.ofSystemLoader());
         }

         protected Resolution doCache(String var1, Resolution var2) {
            return var2;
         }

         protected Resolution doDescribe(String var1) {
            return new LazyResolution(this, var1);
         }

         protected Resolution doResolve(String var1) {
            Resolution var3 = this.cacheProvider.find(var1);
            Resolution var2 = var3;
            if (var3 == null) {
               var2 = this.cacheProvider.register(var1, access$001(this, var1));
            }

            return var2;
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class LazyResolution implements Resolution {
            private final String name;
            final WithLazyResolution this$0;

            protected LazyResolution(WithLazyResolution var1, String var2) {
               this.this$0 = var1;
               this.name = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.name;
                  LazyResolution var3 = (LazyResolution)var1;
                  if (!var2.equals(var3.name)) {
                     return false;
                  } else {
                     return this.this$0.equals(var3.this$0);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.this$0.hashCode();
            }

            public boolean isResolved() {
               return this.this$0.doResolve(this.name).isResolved();
            }

            public TypeDescription resolve() {
               return this.this$0.new LazyTypeDescription(this.this$0, this.name);
            }
         }

         protected class LazyTypeDescription extends TypeDescription.AbstractBase.OfSimpleType.WithDelegation {
            private transient TypeDescription delegate;
            private final String name;
            final WithLazyResolution this$0;

            protected LazyTypeDescription(WithLazyResolution var1, String var2) {
               this.this$0 = var1;
               this.name = var2;
            }

            @CachedReturnPlugin.Enhance("delegate")
            protected TypeDescription delegate() {
               TypeDescription var1;
               if (this.delegate != null) {
                  var1 = null;
               } else {
                  var1 = this.this$0.doResolve(this.name).resolve();
               }

               if (var1 == null) {
                  var1 = this.delegate;
                  TypeDescription var2 = (TypeDescription)var1;
               } else {
                  this.delegate = var1;
               }

               return var1;
            }

            public String getName() {
               return this.name;
            }
         }
      }
   }

   public static enum Empty implements TypePool {
      private static final Empty[] $VALUES;
      INSTANCE;

      static {
         Empty var0 = new Empty("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Empty[]{var0};
      }

      public void clear() {
      }

      public Resolution describe(String var1) {
         return new Resolution.Illegal(var1);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Explicit extends AbstractBase.Hierarchical {
      private final Map<String, TypeDescription> types;

      public Explicit(Map<String, TypeDescription> var1) {
         this(TypePool.Empty.INSTANCE, var1);
      }

      public Explicit(TypePool var1, Map<String, TypeDescription> var2) {
         super(TypePool.CacheProvider.NoOp.INSTANCE, var1);
         this.types = var2;
      }

      public static TypePool wrap(TypeDescription var0, List<? extends DynamicType> var1, TypePool var2) {
         HashMap var3 = new HashMap();
         var3.put(var0.getName(), var0);
         Iterator var5 = var1.iterator();

         while(var5.hasNext()) {
            Iterator var4 = ((DynamicType)var5.next()).getAllTypes().keySet().iterator();

            while(var4.hasNext()) {
               TypeDescription var6 = (TypeDescription)var4.next();
               var3.put(var6.getName(), var6);
            }
         }

         return new Explicit(var2, var3);
      }

      protected Resolution doDescribe(String var1) {
         TypeDescription var2 = (TypeDescription)this.types.get(var1);
         Object var3;
         if (var2 == null) {
            var3 = new Resolution.Illegal(var1);
         } else {
            var3 = new Resolution.Simple(var2);
         }

         return (Resolution)var3;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.types.equals(((Explicit)var1).types);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.types.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class LazyFacade extends AbstractBase {
      private final TypePool typePool;

      public LazyFacade(TypePool var1) {
         super(TypePool.CacheProvider.NoOp.INSTANCE);
         this.typePool = var1;
      }

      public void clear() {
         this.typePool.clear();
      }

      protected Resolution doDescribe(String var1) {
         return new LazyResolution(this.typePool, var1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.typePool.equals(((LazyFacade)var1).typePool);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.typePool.hashCode();
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class LazyResolution implements Resolution {
         private final String name;
         private final TypePool typePool;

         protected LazyResolution(TypePool var1, String var2) {
            this.typePool = var1;
            this.name = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               String var2 = this.name;
               LazyResolution var3 = (LazyResolution)var1;
               if (!var2.equals(var3.name)) {
                  return false;
               } else {
                  return this.typePool.equals(var3.typePool);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typePool.hashCode()) * 31 + this.name.hashCode();
         }

         public boolean isResolved() {
            return this.typePool.describe(this.name).isResolved();
         }

         public TypeDescription resolve() {
            return new LazyTypeDescription(this.typePool, this.name);
         }
      }

      protected static class LazyTypeDescription extends TypeDescription.AbstractBase.OfSimpleType.WithDelegation {
         private transient TypeDescription delegate;
         private final String name;
         private final TypePool typePool;

         protected LazyTypeDescription(TypePool var1, String var2) {
            this.typePool = var1;
            this.name = var2;
         }

         @CachedReturnPlugin.Enhance("delegate")
         protected TypeDescription delegate() {
            TypeDescription var1;
            if (this.delegate != null) {
               var1 = null;
            } else {
               var1 = this.typePool.describe(this.name).resolve();
            }

            if (var1 == null) {
               var1 = this.delegate;
               TypeDescription var2 = (TypeDescription)var1;
            } else {
               this.delegate = var1;
            }

            return var1;
         }

         public String getName() {
            return this.name;
         }
      }
   }

   public interface Resolution {
      boolean isResolved();

      TypeDescription resolve();

      @HashCodeAndEqualsPlugin.Enhance
      public static class Illegal implements Resolution {
         private final String name;

         public Illegal(String var1) {
            this.name = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.name.equals(((Illegal)var1).name);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.name.hashCode();
         }

         public boolean isResolved() {
            return false;
         }

         public TypeDescription resolve() {
            throw new NoSuchTypeException(this.name);
         }
      }

      public static class NoSuchTypeException extends IllegalStateException {
         private static final long serialVersionUID = 1L;
         private final String name;

         public NoSuchTypeException(String var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Cannot resolve type description for ");
            var2.append(var1);
            super(var2.toString());
            this.name = var1;
         }

         public String getName() {
            return this.name;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements Resolution {
         private final TypeDescription typeDescription;

         public Simple(TypeDescription var1) {
            this.typeDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.typeDescription.equals(((Simple)var1).typeDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
         }

         public boolean isResolved() {
            return true;
         }

         public TypeDescription resolve() {
            return this.typeDescription;
         }
      }
   }
}
