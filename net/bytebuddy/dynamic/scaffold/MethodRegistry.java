package net.bytebuddy.dynamic.scaffold;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodRegistry {
   MethodRegistry append(LatentMatcher<? super MethodDescription> var1, Handler var2, MethodAttributeAppender.Factory var3, Transformer<MethodDescription> var4);

   Prepared prepare(InstrumentedType var1, MethodGraph.Compiler var2, TypeValidation var3, VisibilityBridgeStrategy var4, LatentMatcher<? super MethodDescription> var5);

   MethodRegistry prepend(LatentMatcher<? super MethodDescription> var1, Handler var2, MethodAttributeAppender.Factory var3, Transformer<MethodDescription> var4);

   public interface Compiled extends TypeWriter.MethodPool {
      MethodList<?> getInstrumentedMethods();

      TypeDescription getInstrumentedType();

      LoadedTypeInitializer getLoadedTypeInitializer();

      MethodList<?> getMethods();

      TypeInitializer getTypeInitializer();
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements MethodRegistry {
      private final List<Entry> entries;

      public Default() {
         this.entries = Collections.emptyList();
      }

      private Default(List<Entry> var1) {
         this.entries = var1;
      }

      public MethodRegistry append(LatentMatcher<? super MethodDescription> var1, Handler var2, MethodAttributeAppender.Factory var3, Transformer<MethodDescription> var4) {
         return new Default(CompoundList.of((List)this.entries, (Object)(new Entry(var1, var2, var3, var4))));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.entries.equals(((Default)var1).entries);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.entries.hashCode();
      }

      public Prepared prepare(InstrumentedType var1, MethodGraph.Compiler var2, TypeValidation var3, VisibilityBridgeStrategy var4, LatentMatcher<? super MethodDescription> var5) {
         LinkedHashMap var10 = new LinkedHashMap();
         HashSet var12 = new HashSet();
         HashSet var11 = new HashSet(var1.getDeclaredMethods());
         Iterator var13 = this.entries.iterator();

         while(true) {
            InstrumentedType var9;
            Entry var14;
            Iterator var15;
            do {
               do {
                  if (!var13.hasNext()) {
                     MethodGraph.Linked var23 = var2.compile((TypeDefinition)var1);
                     ElementMatcher.Junction var24 = ElementMatchers.failSafe(ElementMatchers.not(ElementMatchers.anyOf((Iterable)var10.keySet())).and(ElementMatchers.returns((ElementMatcher)ElementMatchers.isVisibleTo((TypeDescription)var1))).and(ElementMatchers.hasParameters(ElementMatchers.whereNone(ElementMatchers.hasType(ElementMatchers.not(ElementMatchers.isVisibleTo((TypeDescription)var1))))))).and(var5.resolve(var1));
                     ArrayList var22 = new ArrayList();

                     MethodDescription var30;
                     for(Iterator var17 = var23.listNodes().iterator(); var17.hasNext(); var22.add(var30)) {
                        MethodGraph.Node var27 = (MethodGraph.Node)var17.next();
                        var30 = var27.getRepresentative();
                        boolean var8 = var1.isPublic();
                        boolean var7 = false;
                        boolean var6;
                        if (var8 && !var1.isInterface()) {
                           var6 = true;
                        } else {
                           var6 = false;
                        }

                        if (var24.matches(var30)) {
                           var15 = this.entries.iterator();

                           while(var15.hasNext()) {
                              Entry var29 = (Entry)var15.next();
                              if (var29.resolve(var1).matches(var30)) {
                                 var10.put(var30, var29.asPreparedEntry(var1, var30, var27.getMethodTypes(), var27.getVisibility()));
                                 var6 = var7;
                                 break;
                              }
                           }
                        }

                        if (var6 && !var27.getSort().isMadeVisible() && var30.isPublic() && !var30.isAbstract() && !var30.isFinal() && var30.getDeclaringType().isPackagePrivate() && var4.generateVisibilityBridge(var30)) {
                           var10.put(var30, MethodRegistry.Default.Prepared.Entry.forVisibilityBridge(var30, var27.getVisibility()));
                        }
                     }

                     MethodDescription var18;
                     for(Iterator var28 = CompoundList.of((List)var1.getDeclaredMethods().filter(ElementMatchers.not(ElementMatchers.isVirtual()).and(var24)), (Object)(new MethodDescription.Latent.TypeInitializer(var1))).iterator(); var28.hasNext(); var22.add(var18)) {
                        var18 = (MethodDescription)var28.next();
                        Iterator var20 = this.entries.iterator();

                        while(var20.hasNext()) {
                           Entry var25 = (Entry)var20.next();
                           if (var25.resolve(var1).matches(var18)) {
                              var10.put(var18, var25.asPreparedEntry(var1, var18, var18.getVisibility()));
                              break;
                           }
                        }
                     }

                     LoadedTypeInitializer var21 = var1.getLoadedTypeInitializer();
                     TypeInitializer var26 = var1.getTypeInitializer();
                     Object var19 = var1;
                     if (var3.isEnabled()) {
                        var19 = var1.validated();
                     }

                     return new Prepared(var10, var21, var26, (TypeDescription)var19, var23, new MethodList.Explicit(var22));
                  }

                  var14 = (Entry)var13.next();
               } while(!var12.add(var14.getHandler()));

               var9 = var14.getHandler().prepare(var1);
            } while(var1 == var9);

            var15 = var9.getDeclaredMethods().iterator();

            while(var15.hasNext()) {
               MethodDescription var16 = (MethodDescription)var15.next();
               if (!var11.contains(var16)) {
                  var10.put(var16, var14.asSupplementaryEntry(var16));
                  var11.add(var16);
               }
            }

            var1 = var9;
         }
      }

      public MethodRegistry prepend(LatentMatcher<? super MethodDescription> var1, Handler var2, MethodAttributeAppender.Factory var3, Transformer<MethodDescription> var4) {
         return new Default(CompoundList.of((Object)(new Entry(var1, var2, var3, var4)), (List)this.entries));
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Compiled implements Compiled {
         private final LinkedHashMap<MethodDescription, Entry> implementations;
         private final TypeDescription instrumentedType;
         private final LoadedTypeInitializer loadedTypeInitializer;
         private final MethodList<?> methods;
         private final boolean supportsBridges;
         private final TypeInitializer typeInitializer;

         protected Compiled(TypeDescription var1, LoadedTypeInitializer var2, TypeInitializer var3, MethodList<?> var4, LinkedHashMap<MethodDescription, Entry> var5, boolean var6) {
            this.instrumentedType = var1;
            this.loadedTypeInitializer = var2;
            this.typeInitializer = var3;
            this.methods = var4;
            this.implementations = var5;
            this.supportsBridges = var6;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.supportsBridges;
               Compiled var3 = (Compiled)var1;
               if (var2 != var3.supportsBridges) {
                  return false;
               } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                  return false;
               } else if (!this.loadedTypeInitializer.equals(var3.loadedTypeInitializer)) {
                  return false;
               } else if (!this.typeInitializer.equals(var3.typeInitializer)) {
                  return false;
               } else if (!this.methods.equals(var3.methods)) {
                  return false;
               } else {
                  return this.implementations.equals(var3.implementations);
               }
            }
         }

         public MethodList<?> getInstrumentedMethods() {
            return (MethodList)(new MethodList.Explicit(new ArrayList(this.implementations.keySet()))).filter(ElementMatchers.not(ElementMatchers.isTypeInitializer()));
         }

         public TypeDescription getInstrumentedType() {
            return this.instrumentedType;
         }

         public LoadedTypeInitializer getLoadedTypeInitializer() {
            return this.loadedTypeInitializer;
         }

         public MethodList<?> getMethods() {
            return this.methods;
         }

         public TypeInitializer getTypeInitializer() {
            return this.typeInitializer;
         }

         public int hashCode() {
            return (((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.typeInitializer.hashCode()) * 31 + this.methods.hashCode()) * 31 + this.implementations.hashCode()) * 31 + this.supportsBridges;
         }

         public TypeWriter.MethodPool.Record target(MethodDescription var1) {
            Entry var2 = (Entry)this.implementations.get(var1);
            Object var3;
            if (var2 == null) {
               var3 = new TypeWriter.MethodPool.Record.ForNonImplementedMethod(var1);
            } else {
               var3 = var2.bind(this.instrumentedType, this.supportsBridges);
            }

            return (TypeWriter.MethodPool.Record)var3;
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Entry {
            private final MethodAttributeAppender attributeAppender;
            private final boolean bridgeMethod;
            private final Set<MethodDescription.TypeToken> bridgeTypes;
            private final Handler.Compiled handler;
            private final MethodDescription methodDescription;
            private final Visibility visibility;

            protected Entry(Handler.Compiled var1, MethodAttributeAppender var2, MethodDescription var3, Set<MethodDescription.TypeToken> var4, Visibility var5, boolean var6) {
               this.handler = var1;
               this.attributeAppender = var2;
               this.methodDescription = var3;
               this.bridgeTypes = var4;
               this.visibility = var5;
               this.bridgeMethod = var6;
            }

            protected TypeWriter.MethodPool.Record bind(TypeDescription var1, boolean var2) {
               if (this.bridgeMethod && !var2) {
                  return new TypeWriter.MethodPool.Record.ForNonImplementedMethod(this.methodDescription);
               } else {
                  TypeWriter.MethodPool.Record var4 = this.handler.assemble(this.methodDescription, this.attributeAppender, this.visibility);
                  TypeWriter.MethodPool.Record var3 = var4;
                  if (var2) {
                     var3 = TypeWriter.MethodPool.Record.AccessBridgeWrapper.of(var4, var1, this.methodDescription, this.bridgeTypes, this.attributeAppender);
                  }

                  return var3;
               }
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  boolean var2 = this.bridgeMethod;
                  Entry var3 = (Entry)var1;
                  if (var2 != var3.bridgeMethod) {
                     return false;
                  } else if (!this.visibility.equals(var3.visibility)) {
                     return false;
                  } else if (!this.handler.equals(var3.handler)) {
                     return false;
                  } else if (!this.attributeAppender.equals(var3.attributeAppender)) {
                     return false;
                  } else if (!this.methodDescription.equals(var3.methodDescription)) {
                     return false;
                  } else {
                     return this.bridgeTypes.equals(var3.bridgeTypes);
                  }
               }
            }

            public int hashCode() {
               return (((((this.getClass().hashCode() * 31 + this.handler.hashCode()) * 31 + this.attributeAppender.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.bridgeTypes.hashCode()) * 31 + this.visibility.hashCode()) * 31 + this.bridgeMethod;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Entry implements LatentMatcher<MethodDescription> {
         private final MethodAttributeAppender.Factory attributeAppenderFactory;
         private final Handler handler;
         private final LatentMatcher<? super MethodDescription> matcher;
         private final Transformer<MethodDescription> transformer;

         protected Entry(LatentMatcher<? super MethodDescription> var1, Handler var2, MethodAttributeAppender.Factory var3, Transformer<MethodDescription> var4) {
            this.matcher = var1;
            this.handler = var2;
            this.attributeAppenderFactory = var3;
            this.transformer = var4;
         }

         protected Prepared.Entry asPreparedEntry(TypeDescription var1, MethodDescription var2, Set<MethodDescription.TypeToken> var3, Visibility var4) {
            return new Prepared.Entry(this.handler, this.attributeAppenderFactory, (MethodDescription)this.transformer.transform(var1, var2), var3, var4, false);
         }

         protected Prepared.Entry asPreparedEntry(TypeDescription var1, MethodDescription var2, Visibility var3) {
            return this.asPreparedEntry(var1, var2, Collections.emptySet(), var3);
         }

         protected Prepared.Entry asSupplementaryEntry(MethodDescription var1) {
            return new Prepared.Entry(this.handler, MethodAttributeAppender.Explicit.of(var1), var1, Collections.emptySet(), var1.getVisibility(), false);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               LatentMatcher var2 = this.matcher;
               Entry var3 = (Entry)var1;
               if (!var2.equals(var3.matcher)) {
                  return false;
               } else if (!this.handler.equals(var3.handler)) {
                  return false;
               } else if (!this.attributeAppenderFactory.equals(var3.attributeAppenderFactory)) {
                  return false;
               } else {
                  return this.transformer.equals(var3.transformer);
               }
            }
         }

         protected Handler getHandler() {
            return this.handler;
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.handler.hashCode()) * 31 + this.attributeAppenderFactory.hashCode()) * 31 + this.transformer.hashCode();
         }

         public ElementMatcher<? super MethodDescription> resolve(TypeDescription var1) {
            return this.matcher.resolve(var1);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Prepared implements Prepared {
         private final LinkedHashMap<MethodDescription, Entry> implementations;
         private final TypeDescription instrumentedType;
         private final LoadedTypeInitializer loadedTypeInitializer;
         private final MethodGraph.Linked methodGraph;
         private final MethodList<?> methods;
         private final TypeInitializer typeInitializer;

         protected Prepared(LinkedHashMap<MethodDescription, Entry> var1, LoadedTypeInitializer var2, TypeInitializer var3, TypeDescription var4, MethodGraph.Linked var5, MethodList<?> var6) {
            this.implementations = var1;
            this.loadedTypeInitializer = var2;
            this.typeInitializer = var3;
            this.instrumentedType = var4;
            this.methodGraph = var5;
            this.methods = var6;
         }

         public Compiled compile(Implementation.Target.Factory var1, ClassFileVersion var2) {
            HashMap var6 = new HashMap();
            HashMap var7 = new HashMap();
            LinkedHashMap var5 = new LinkedHashMap();
            Implementation.Target var9 = var1.make(this.instrumentedType, this.methodGraph, var2);

            Map.Entry var8;
            Handler.Compiled var11;
            MethodAttributeAppender var12;
            for(Iterator var10 = this.implementations.entrySet().iterator(); var10.hasNext(); var5.put(var8.getKey(), new Compiled.Entry(var11, var12, ((Entry)var8.getValue()).getMethodDescription(), ((Entry)var8.getValue()).resolveBridgeTypes(), ((Entry)var8.getValue()).getVisibility(), ((Entry)var8.getValue()).isBridgeMethod()))) {
               var8 = (Map.Entry)var10.next();
               Handler.Compiled var3 = (Handler.Compiled)var6.get(((Entry)var8.getValue()).getHandler());
               var11 = var3;
               if (var3 == null) {
                  var11 = ((Entry)var8.getValue()).getHandler().compile(var9);
                  var6.put(((Entry)var8.getValue()).getHandler(), var11);
               }

               MethodAttributeAppender var4 = (MethodAttributeAppender)var7.get(((Entry)var8.getValue()).getAppenderFactory());
               var12 = var4;
               if (var4 == null) {
                  var12 = ((Entry)var8.getValue()).getAppenderFactory().make(this.instrumentedType);
                  var7.put(((Entry)var8.getValue()).getAppenderFactory(), var12);
               }
            }

            return new Compiled(this.instrumentedType, this.loadedTypeInitializer, this.typeInitializer, this.methods, var5, var2.isAtLeast(ClassFileVersion.JAVA_V5));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               LinkedHashMap var2 = this.implementations;
               Prepared var3 = (Prepared)var1;
               if (!var2.equals(var3.implementations)) {
                  return false;
               } else if (!this.loadedTypeInitializer.equals(var3.loadedTypeInitializer)) {
                  return false;
               } else if (!this.typeInitializer.equals(var3.typeInitializer)) {
                  return false;
               } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                  return false;
               } else if (!this.methodGraph.equals(var3.methodGraph)) {
                  return false;
               } else {
                  return this.methods.equals(var3.methods);
               }
            }
         }

         public MethodList<?> getInstrumentedMethods() {
            return (MethodList)(new MethodList.Explicit(new ArrayList(this.implementations.keySet()))).filter(ElementMatchers.not(ElementMatchers.isTypeInitializer()));
         }

         public TypeDescription getInstrumentedType() {
            return this.instrumentedType;
         }

         public LoadedTypeInitializer getLoadedTypeInitializer() {
            return this.loadedTypeInitializer;
         }

         public MethodList<?> getMethods() {
            return this.methods;
         }

         public TypeInitializer getTypeInitializer() {
            return this.typeInitializer;
         }

         public int hashCode() {
            return (((((this.getClass().hashCode() * 31 + this.implementations.hashCode()) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.typeInitializer.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.methodGraph.hashCode()) * 31 + this.methods.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Entry {
            private final MethodAttributeAppender.Factory attributeAppenderFactory;
            private final boolean bridgeMethod;
            private final Handler handler;
            private final MethodDescription methodDescription;
            private final Set<MethodDescription.TypeToken> typeTokens;
            private final Visibility visibility;

            protected Entry(Handler var1, MethodAttributeAppender.Factory var2, MethodDescription var3, Set<MethodDescription.TypeToken> var4, Visibility var5, boolean var6) {
               this.handler = var1;
               this.attributeAppenderFactory = var2;
               this.methodDescription = var3;
               this.typeTokens = var4;
               this.visibility = var5;
               this.bridgeMethod = var6;
            }

            protected static Entry forVisibilityBridge(MethodDescription var0, Visibility var1) {
               return new Entry(MethodRegistry.Handler.ForVisibilityBridge.INSTANCE, MethodAttributeAppender.Explicit.of(var0), var0, Collections.emptySet(), var1, true);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  boolean var2 = this.bridgeMethod;
                  Entry var3 = (Entry)var1;
                  if (var2 != var3.bridgeMethod) {
                     return false;
                  } else if (!this.visibility.equals(var3.visibility)) {
                     return false;
                  } else if (!this.handler.equals(var3.handler)) {
                     return false;
                  } else if (!this.attributeAppenderFactory.equals(var3.attributeAppenderFactory)) {
                     return false;
                  } else if (!this.methodDescription.equals(var3.methodDescription)) {
                     return false;
                  } else {
                     return this.typeTokens.equals(var3.typeTokens);
                  }
               }
            }

            protected MethodAttributeAppender.Factory getAppenderFactory() {
               return this.attributeAppenderFactory;
            }

            protected Handler getHandler() {
               return this.handler;
            }

            protected MethodDescription getMethodDescription() {
               return this.methodDescription;
            }

            protected Visibility getVisibility() {
               return this.visibility;
            }

            public int hashCode() {
               return (((((this.getClass().hashCode() * 31 + this.handler.hashCode()) * 31 + this.attributeAppenderFactory.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.typeTokens.hashCode()) * 31 + this.visibility.hashCode()) * 31 + this.bridgeMethod;
            }

            protected boolean isBridgeMethod() {
               return this.bridgeMethod;
            }

            protected Set<MethodDescription.TypeToken> resolveBridgeTypes() {
               HashSet var1 = new HashSet(this.typeTokens);
               var1.remove(this.methodDescription.asTypeToken());
               return var1;
            }
         }
      }
   }

   public interface Handler extends InstrumentedType.Prepareable {
      Compiled compile(Implementation.Target var1);

      public interface Compiled {
         TypeWriter.MethodPool.Record assemble(MethodDescription var1, MethodAttributeAppender var2, Visibility var3);
      }

      public static enum ForAbstractMethod implements Handler, Compiled {
         private static final ForAbstractMethod[] $VALUES;
         INSTANCE;

         static {
            ForAbstractMethod var0 = new ForAbstractMethod("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForAbstractMethod[]{var0};
         }

         public TypeWriter.MethodPool.Record assemble(MethodDescription var1, MethodAttributeAppender var2, Visibility var3) {
            return new TypeWriter.MethodPool.Record.ForDefinedMethod.WithoutBody(var1, var2, var3);
         }

         public Compiled compile(Implementation.Target var1) {
            return this;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForAnnotationValue implements Handler, Compiled {
         private final AnnotationValue<?, ?> annotationValue;

         public ForAnnotationValue(AnnotationValue<?, ?> var1) {
            this.annotationValue = var1;
         }

         public TypeWriter.MethodPool.Record assemble(MethodDescription var1, MethodAttributeAppender var2, Visibility var3) {
            return new TypeWriter.MethodPool.Record.ForDefinedMethod.WithAnnotationDefaultValue(var1, this.annotationValue, var2);
         }

         public Compiled compile(Implementation.Target var1) {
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
               return this.annotationValue.equals(((ForAnnotationValue)var1).annotationValue);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.annotationValue.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForImplementation implements Handler {
         private final Implementation implementation;

         public ForImplementation(Implementation var1) {
            this.implementation = var1;
         }

         public Compiled compile(Implementation.Target var1) {
            return new Compiled(this.implementation.appender(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.implementation.equals(((ForImplementation)var1).implementation);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.implementation.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return this.implementation.prepare(var1);
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Compiled implements Compiled {
            private final ByteCodeAppender byteCodeAppender;

            protected Compiled(ByteCodeAppender var1) {
               this.byteCodeAppender = var1;
            }

            public TypeWriter.MethodPool.Record assemble(MethodDescription var1, MethodAttributeAppender var2, Visibility var3) {
               return new TypeWriter.MethodPool.Record.ForDefinedMethod.WithBody(var1, this.byteCodeAppender, var2, var3);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.byteCodeAppender.equals(((Compiled)var1).byteCodeAppender);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.byteCodeAppender.hashCode();
            }
         }
      }

      public static enum ForVisibilityBridge implements Handler {
         private static final ForVisibilityBridge[] $VALUES;
         INSTANCE;

         static {
            ForVisibilityBridge var0 = new ForVisibilityBridge("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForVisibilityBridge[]{var0};
         }

         public Compiled compile(Implementation.Target var1) {
            return new Compiled(var1.getInstrumentedType());
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            throw new IllegalStateException("A visibility bridge handler must not apply any preparations");
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Compiled implements Compiled {
            private final TypeDescription instrumentedType;

            protected Compiled(TypeDescription var1) {
               this.instrumentedType = var1;
            }

            public TypeWriter.MethodPool.Record assemble(MethodDescription var1, MethodAttributeAppender var2, Visibility var3) {
               return TypeWriter.MethodPool.Record.ForDefinedMethod.OfVisibilityBridge.of(this.instrumentedType, var1, var2);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.instrumentedType.equals(((Compiled)var1).instrumentedType);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }
         }
      }
   }

   public interface Prepared {
      Compiled compile(Implementation.Target.Factory var1, ClassFileVersion var2);

      MethodList<?> getInstrumentedMethods();

      TypeDescription getInstrumentedType();

      LoadedTypeInitializer getLoadedTypeInitializer();

      MethodList<?> getMethods();

      TypeInitializer getTypeInitializer();
   }
}
