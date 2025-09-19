package net.bytebuddy.dynamic.scaffold;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.FilterableList;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodGraph {
   NodeList listNodes();

   Node locate(MethodDescription.SignatureToken var1);

   public interface Compiler {
      Compiler DEFAULT = MethodGraph.Compiler.Default.forJavaHierarchy();

      Linked compile(TypeDefinition var1);

      Linked compile(TypeDefinition var1, TypeDescription var2);

      @Deprecated
      Linked compile(TypeDescription var1);

      @Deprecated
      Linked compile(TypeDescription var1, TypeDescription var2);

      public abstract static class AbstractBase implements Compiler {
         public Linked compile(TypeDefinition var1) {
            return this.compile(var1, var1.asErasure());
         }

         @Deprecated
         public Linked compile(TypeDescription var1) {
            return this.compile(var1, var1);
         }

         @Deprecated
         public Linked compile(TypeDescription var1, TypeDescription var2) {
            return this.compile(var1, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Default<T> extends AbstractBase {
         private final Harmonizer<T> harmonizer;
         private final ElementMatcher<? super MethodDescription> matcher;
         private final Merger merger;
         private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

         protected Default(Harmonizer<T> var1, Merger var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
            this(var1, var2, var3, ElementMatchers.any());
         }

         public Default(Harmonizer<T> var1, Merger var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3, ElementMatcher<? super MethodDescription> var4) {
            this.harmonizer = var1;
            this.merger = var2;
            this.visitor = var3;
            this.matcher = var4;
         }

         public static Compiler forJVMHierarchy() {
            return of(MethodGraph.Compiler.Default.Harmonizer.ForJVMMethod.INSTANCE, MethodGraph.Compiler.Default.Merger.Directional.LEFT);
         }

         public static Compiler forJavaHierarchy() {
            return of(MethodGraph.Compiler.Default.Harmonizer.ForJavaMethod.INSTANCE, MethodGraph.Compiler.Default.Merger.Directional.LEFT);
         }

         public static <S> Compiler of(Harmonizer<S> var0, Merger var1) {
            return new Default(var0, var1, TypeDescription.Generic.Visitor.Reifying.INITIATING);
         }

         public static <S> Compiler of(Harmonizer<S> var0, Merger var1, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var2) {
            return new Default(var0, var1, var2);
         }

         public static <S> Compiler of(Harmonizer<S> var0, Merger var1, ElementMatcher<? super MethodDescription> var2) {
            return new Default(var0, var1, TypeDescription.Generic.Visitor.Reifying.INITIATING, var2);
         }

         protected Key.Store<T> analyze(TypeDefinition var1, TypeDefinition var2, Map<TypeDefinition, Key.Store<T>> var3, ElementMatcher<? super MethodDescription> var4) {
            Key.Store var6 = (Key.Store)var3.get(var2);
            Key.Store var5 = var6;
            if (var6 == null) {
               var5 = this.doAnalyze(var1, var3, var4);
               var3.put(var2, var5);
            }

            return var5;
         }

         protected Key.Store<T> analyzeNullable(@MaybeNull TypeDescription.Generic var1, Map<TypeDefinition, Key.Store<T>> var2, ElementMatcher<? super MethodDescription> var3) {
            Key.Store var4;
            if (var1 == null) {
               var4 = new Key.Store();
            } else {
               var4 = this.analyze((TypeDefinition)var1.accept(this.visitor), var1, var2, var3);
            }

            return var4;
         }

         public Linked compile(TypeDefinition var1, TypeDescription var2) {
            HashMap var3 = new HashMap();
            Key.Store var4 = this.doAnalyze(var1, var3, ElementMatchers.isVirtual().and(ElementMatchers.isVisibleTo(var2)).and(this.matcher));
            TypeDescription.Generic var5 = var1.getSuperClass();
            TypeList.Generic var8 = var1.getInterfaces();
            HashMap var11 = new HashMap();
            Iterator var6 = var8.iterator();

            while(var6.hasNext()) {
               TypeDescription.Generic var9 = (TypeDescription.Generic)var6.next();
               Key.Store var7 = (Key.Store)var3.get(var9);
               if (var7 == null) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("Failed to resolve interface type ");
                  var12.append(var9);
                  var12.append(" from ");
                  var12.append(var3.keySet());
                  throw new IllegalStateException(var12.toString());
               }

               var11.put(var9.asErasure(), var7.asGraph(this.merger));
            }

            Key.Store var10;
            if (var5 == null) {
               var10 = null;
            } else {
               var10 = (Key.Store)var3.get(var5);
               if (var10 == null) {
                  StringBuilder var15 = new StringBuilder();
                  var15.append("Failed to resolve super class ");
                  var15.append(var5);
                  var15.append(" from ");
                  var15.append(var3.keySet());
                  throw new IllegalStateException(var15.toString());
               }
            }

            MethodGraph var14 = var4.asGraph(this.merger);
            Object var13;
            if (var10 == null) {
               var13 = MethodGraph.Empty.INSTANCE;
            } else {
               var13 = var10.asGraph(this.merger);
            }

            return new Linked.Delegation(var14, (MethodGraph)var13, var11);
         }

         protected Key.Store<T> doAnalyze(TypeDefinition var1, Map<TypeDefinition, Key.Store<T>> var2, ElementMatcher<? super MethodDescription> var3) {
            Key.Store var5 = this.analyzeNullable(var1.getSuperClass(), var2, var3);
            Key.Store var4 = new Key.Store();

            TypeDescription.Generic var7;
            for(Iterator var6 = var1.getInterfaces().iterator(); var6.hasNext(); var4 = var4.combineWith(this.analyze((TypeDefinition)var7.accept(this.visitor), var7, var2, var3))) {
               var7 = (TypeDescription.Generic)var6.next();
            }

            return var5.inject(var4).registerTopLevel(var1.getDeclaredMethods().filter(var3), this.harmonizer);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Harmonizer var2 = this.harmonizer;
               Default var3 = (Default)var1;
               if (!var2.equals(var3.harmonizer)) {
                  return false;
               } else if (!this.merger.equals(var3.merger)) {
                  return false;
               } else if (!this.visitor.equals(var3.visitor)) {
                  return false;
               } else {
                  return this.matcher.equals(var3.matcher);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.harmonizer.hashCode()) * 31 + this.merger.hashCode()) * 31 + this.visitor.hashCode()) * 31 + this.matcher.hashCode();
         }

         public interface Harmonizer<S> {
            S harmonize(MethodDescription.TypeToken var1);

            public static enum ForJVMMethod implements Harmonizer<Token> {
               private static final ForJVMMethod[] $VALUES;
               INSTANCE;

               static {
                  ForJVMMethod var0 = new ForJVMMethod("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForJVMMethod[]{var0};
               }

               public Token harmonize(MethodDescription.TypeToken var1) {
                  return new Token(var1);
               }

               protected static class Token {
                  private final int hashCode;
                  private final MethodDescription.TypeToken typeToken;

                  public Token(MethodDescription.TypeToken var1) {
                     this.typeToken = var1;
                     this.hashCode = var1.getReturnType().hashCode() + var1.getParameterTypes().hashCode() * 31;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     boolean var2 = true;
                     if (this == var1) {
                        return true;
                     } else if (!(var1 instanceof Token)) {
                        return false;
                     } else {
                        Token var3 = (Token)var1;
                        if (!this.typeToken.getReturnType().equals(var3.typeToken.getReturnType()) || !this.typeToken.getParameterTypes().equals(var3.typeToken.getParameterTypes())) {
                           var2 = false;
                        }

                        return var2;
                     }
                  }

                  public int hashCode() {
                     return this.hashCode;
                  }

                  public String toString() {
                     return this.typeToken.toString();
                  }
               }
            }

            public static enum ForJavaMethod implements Harmonizer<Token> {
               private static final ForJavaMethod[] $VALUES;
               INSTANCE;

               static {
                  ForJavaMethod var0 = new ForJavaMethod("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForJavaMethod[]{var0};
               }

               public Token harmonize(MethodDescription.TypeToken var1) {
                  return new Token(var1);
               }

               protected static class Token {
                  private final int hashCode;
                  private final MethodDescription.TypeToken typeToken;

                  protected Token(MethodDescription.TypeToken var1) {
                     this.typeToken = var1;
                     this.hashCode = var1.getParameterTypes().hashCode();
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     boolean var2;
                     if (this == var1 || var1 instanceof Token && this.typeToken.getParameterTypes().equals(((Token)var1).typeToken.getParameterTypes())) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }

                  public int hashCode() {
                     return this.hashCode;
                  }

                  public String toString() {
                     return this.typeToken.getParameterTypes().toString();
                  }
               }
            }
         }

         protected abstract static class Key<S> {
            protected final String internalName;
            protected final int parameterCount;

            protected Key(String var1, int var2) {
               this.internalName = var1;
               this.parameterCount = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               boolean var2 = true;
               if (this == var1) {
                  return true;
               } else if (!(var1 instanceof Key)) {
                  return false;
               } else {
                  Key var3 = (Key)var1;
                  if (!this.internalName.equals(var3.internalName) || this.parameterCount != var3.parameterCount || Collections.disjoint(this.getIdentifiers(), var3.getIdentifiers())) {
                     var2 = false;
                  }

                  return var2;
               }
            }

            protected abstract Set<S> getIdentifiers();

            public int hashCode() {
               return this.internalName.hashCode() + this.parameterCount * 31;
            }

            protected static class Detached extends Key<MethodDescription.TypeToken> {
               private final Set<MethodDescription.TypeToken> identifiers;

               protected Detached(String var1, int var2, Set<MethodDescription.TypeToken> var3) {
                  super(var1, var2);
                  this.identifiers = var3;
               }

               protected static Detached of(MethodDescription.SignatureToken var0) {
                  return new Detached(var0.getName(), var0.getParameterTypes().size(), Collections.singleton(var0.asTypeToken()));
               }

               protected Set<MethodDescription.TypeToken> getIdentifiers() {
                  return this.identifiers;
               }
            }

            protected static class Harmonized<V> extends Key<V> {
               private final Map<V, Set<MethodDescription.TypeToken>> identifiers;

               protected Harmonized(String var1, int var2, Map<V, Set<MethodDescription.TypeToken>> var3) {
                  super(var1, var2);
                  this.identifiers = var3;
               }

               protected static <Q> Harmonized<Q> of(MethodDescription var0, Harmonizer<Q> var1) {
                  MethodDescription.TypeToken var2 = var0.asTypeToken();
                  return new Harmonized(var0.getInternalName(), var0.getParameters().size(), Collections.singletonMap(var1.harmonize(var2), Collections.emptySet()));
               }

               protected Harmonized<V> combineWith(Harmonized<V> var1) {
                  HashMap var2 = new HashMap(this.identifiers);
                  Iterator var3 = var1.identifiers.entrySet().iterator();

                  while(var3.hasNext()) {
                     Map.Entry var5 = (Map.Entry)var3.next();
                     Set var4 = (Set)var2.get(var5.getKey());
                     if (var4 == null) {
                        var2.put(var5.getKey(), var5.getValue());
                     } else {
                        HashSet var6 = new HashSet(var4);
                        var6.addAll((Collection)var5.getValue());
                        var2.put(var5.getKey(), var6);
                     }
                  }

                  return new Harmonized(this.internalName, this.parameterCount, var2);
               }

               protected Detached detach(MethodDescription.TypeToken var1) {
                  HashSet var2 = new HashSet();
                  Iterator var3 = this.identifiers.values().iterator();

                  while(var3.hasNext()) {
                     var2.addAll((Set)var3.next());
                  }

                  var2.add(var1);
                  return new Detached(this.internalName, this.parameterCount, var2);
               }

               protected Harmonized<V> extend(MethodDescription.InDefinedShape var1, Harmonizer<V> var2) {
                  HashMap var3 = new HashMap(this.identifiers);
                  MethodDescription.TypeToken var5 = var1.asTypeToken();
                  Object var6 = var2.harmonize(var5);
                  Set var4 = (Set)var3.get(var6);
                  if (var4 == null) {
                     var3.put(var6, Collections.singleton(var5));
                  } else {
                     HashSet var7 = new HashSet(var4);
                     var7.add(var5);
                     var3.put(var6, var7);
                  }

                  return new Harmonized(this.internalName, this.parameterCount, var3);
               }

               protected Set<V> getIdentifiers() {
                  return this.identifiers.keySet();
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Store<V> {
               private final LinkedHashMap<Harmonized<V>, Entry<V>> entries;

               protected Store() {
                  this(new LinkedHashMap());
               }

               private Store(LinkedHashMap<Harmonized<V>, Entry<V>> var1) {
                  this.entries = var1;
               }

               private static <W> Entry<W> combine(Entry<W> var0, Entry<W> var1) {
                  Set var4 = var0.getCandidates();
                  Set var3 = var1.getCandidates();
                  LinkedHashSet var2 = new LinkedHashSet();
                  var2.addAll(var4);
                  var2.addAll(var3);
                  Iterator var7 = var4.iterator();

                  while(true) {
                     while(var7.hasNext()) {
                        MethodDescription var5 = (MethodDescription)var7.next();
                        TypeDescription var9 = var5.getDeclaringType().asErasure();
                        Iterator var6 = var3.iterator();

                        while(var6.hasNext()) {
                           MethodDescription var13 = (MethodDescription)var6.next();
                           TypeDescription var8 = var13.getDeclaringType().asErasure();
                           if (var9.equals(var8)) {
                              break;
                           }

                           if (var9.isAssignableTo(var8)) {
                              var2.remove(var13);
                              break;
                           }

                           if (var9.isAssignableFrom(var8)) {
                              var2.remove(var5);
                              break;
                           }
                        }
                     }

                     Harmonized var12 = var0.getKey().combineWith(var1.getKey());
                     Visibility var10 = var0.getVisibility().expandTo(var1.getVisibility());
                     Object var11;
                     if (var2.size() == 1) {
                        var11 = new Entry.Resolved(var12, (MethodDescription)var2.iterator().next(), var10, false);
                     } else {
                        var11 = new Entry.Ambiguous(var12, var2, var10);
                     }

                     return (Entry)var11;
                  }
               }

               protected MethodGraph asGraph(Merger var1) {
                  LinkedHashMap var3 = new LinkedHashMap();
                  Iterator var2 = this.entries.values().iterator();

                  while(var2.hasNext()) {
                     Entry var5 = (Entry)var2.next();
                     Node var4 = var5.asNode(var1);
                     var3.put(var5.getKey().detach(var4.getRepresentative().asTypeToken()), var4);
                  }

                  return new Graph(var3);
               }

               protected Store<V> combineWith(Store<V> var1) {
                  if (this.entries.isEmpty()) {
                     return var1;
                  } else if (var1.entries.isEmpty()) {
                     return this;
                  } else {
                     LinkedHashMap var2 = new LinkedHashMap(this.entries);

                     Entry var5;
                     for(Iterator var3 = var1.entries.values().iterator(); var3.hasNext(); var2.put(var5.getKey(), var5)) {
                        var5 = (Entry)var3.next();
                        Entry var4 = (Entry)var2.remove(var5.getKey());
                        if (var4 != null) {
                           var5 = combine(var4, var5);
                        }
                     }

                     return new Store(var2);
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
                     return this.entries.equals(((Store)var1).entries);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.entries.hashCode();
               }

               protected Store<V> inject(Store<V> var1) {
                  if (this.entries.isEmpty()) {
                     return var1;
                  } else if (var1.entries.isEmpty()) {
                     return this;
                  } else {
                     LinkedHashMap var2 = new LinkedHashMap(this.entries);

                     Entry var5;
                     for(Iterator var3 = var1.entries.values().iterator(); var3.hasNext(); var2.put(var5.getKey(), var5)) {
                        var5 = (Entry)var3.next();
                        Entry var4 = (Entry)var2.remove(var5.getKey());
                        if (var4 != null) {
                           var5 = var4.inject(var5);
                        }
                     }

                     return new Store(var2);
                  }
               }

               protected Store<V> registerTopLevel(List<? extends MethodDescription> var1, Harmonizer<V> var2) {
                  if (var1.isEmpty()) {
                     return this;
                  } else {
                     LinkedHashMap var4 = new LinkedHashMap(this.entries);
                     Iterator var5 = var1.iterator();

                     while(var5.hasNext()) {
                        MethodDescription var6 = (MethodDescription)var5.next();
                        Harmonized var7 = MethodGraph.Compiler.Default.Key.Harmonized.of(var6, var2);
                        Entry var3 = (Entry)var4.remove(var7);
                        Object var8 = var3;
                        if (var3 == null) {
                           var8 = new Entry.Initial(var7);
                        }

                        Entry var9 = ((Entry)var8).extendBy(var6, var2);
                        var4.put(var9.getKey(), var9);
                     }

                     return new Store(var4);
                  }
               }

               protected interface Entry<W> {
                  Node asNode(Merger var1);

                  Entry<W> extendBy(MethodDescription var1, Harmonizer<W> var2);

                  Set<MethodDescription> getCandidates();

                  Harmonized<W> getKey();

                  Visibility getVisibility();

                  Entry<W> inject(Entry<W> var1);

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Ambiguous<U> implements Entry<U> {
                     private final Harmonized<U> key;
                     private final LinkedHashSet<MethodDescription> methodDescriptions;
                     private final Visibility visibility;

                     protected Ambiguous(Harmonized<U> var1, LinkedHashSet<MethodDescription> var2, Visibility var3) {
                        this.key = var1;
                        this.methodDescriptions = var2;
                        this.visibility = var3;
                     }

                     protected static <Q> Entry<Q> of(Harmonized<Q> var0, MethodDescription var1, MethodDescription var2, Visibility var3) {
                        Visibility var4 = var3.expandTo(var1.getVisibility()).expandTo(var2.getVisibility());
                        Object var5;
                        if (var1.isBridge() ^ var2.isBridge()) {
                           MethodDescription var6 = var1;
                           if (var1.isBridge()) {
                              var6 = var2;
                           }

                           var5 = new Resolved(var0, var6, var4, false);
                        } else {
                           var5 = new Ambiguous(var0, new LinkedHashSet(Arrays.asList(var1, var2)), var4);
                        }

                        return (Entry)var5;
                     }

                     public Node asNode(Merger var1) {
                        Iterator var3 = this.methodDescriptions.iterator();

                        MethodDescription var2;
                        for(var2 = (MethodDescription)var3.next(); var3.hasNext(); var2 = var1.merge(var2, (MethodDescription)var3.next())) {
                        }

                        return new Node(this.key.detach(var2.asTypeToken()), var2, this.visibility);
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           Visibility var2 = this.visibility;
                           Ambiguous var3 = (Ambiguous)var1;
                           if (!var2.equals(var3.visibility)) {
                              return false;
                           } else if (!this.key.equals(var3.key)) {
                              return false;
                           } else {
                              return this.methodDescriptions.equals(var3.methodDescriptions);
                           }
                        }
                     }

                     public Entry<U> extendBy(MethodDescription var1, Harmonizer<U> var2) {
                        Harmonized var6 = this.key.extend((MethodDescription.InDefinedShape)var1.asDefined(), var2);
                        LinkedHashSet var9 = new LinkedHashSet();
                        TypeDescription var7 = var1.getDeclaringType().asErasure();
                        boolean var3 = var1.isBridge();
                        Visibility var10 = this.visibility;

                        MethodDescription var5;
                        for(Iterator var8 = this.methodDescriptions.iterator(); var8.hasNext(); var10 = var10.expandTo(var5.getVisibility())) {
                           var5 = (MethodDescription)var8.next();
                           if (var5.getDeclaringType().asErasure().equals(var7)) {
                              if (var5.isBridge() ^ var3) {
                                 MethodDescription var4;
                                 if (var3) {
                                    var4 = var5;
                                 } else {
                                    var4 = var1;
                                 }

                                 var9.add(var4);
                              } else {
                                 var9.add(var1);
                                 var9.add(var5);
                              }
                           }
                        }

                        if (var9.isEmpty()) {
                           return new Resolved(var6, var1, var10, var3);
                        } else if (var9.size() == 1) {
                           return new Resolved(var6, (MethodDescription)var9.iterator().next(), var10, false);
                        } else {
                           return new Ambiguous(var6, var9, var10);
                        }
                     }

                     public Set<MethodDescription> getCandidates() {
                        return this.methodDescriptions;
                     }

                     public Harmonized<U> getKey() {
                        return this.key;
                     }

                     public Visibility getVisibility() {
                        return this.visibility;
                     }

                     public int hashCode() {
                        return ((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescriptions.hashCode()) * 31 + this.visibility.hashCode();
                     }

                     public Entry<U> inject(Entry<U> var1) {
                        LinkedHashSet var2 = new LinkedHashSet();
                        Iterator var6 = this.methodDescriptions.iterator();

                        while(true) {
                           label46:
                           while(var6.hasNext()) {
                              MethodDescription var5 = (MethodDescription)var6.next();
                              TypeDescription var3 = var5.getDeclaringType().asErasure();
                              Iterator var7 = var1.getCandidates().iterator();

                              while(var7.hasNext()) {
                                 TypeDescription var4 = ((MethodDescription)var7.next()).getDeclaringType().asErasure();
                                 if (!var4.equals(var3) && var4.isAssignableTo(var3)) {
                                    continue label46;
                                 }
                              }

                              var2.add(var5);
                           }

                           Iterator var10 = var1.getCandidates().iterator();

                           while(true) {
                              label33:
                              while(var10.hasNext()) {
                                 MethodDescription var12 = (MethodDescription)var10.next();
                                 TypeDescription var11 = var12.getDeclaringType().asErasure();
                                 Iterator var9 = this.methodDescriptions.iterator();

                                 while(var9.hasNext()) {
                                    if (((MethodDescription)var9.next()).getDeclaringType().asErasure().isAssignableTo(var11)) {
                                       continue label33;
                                    }
                                 }

                                 var2.add(var12);
                              }

                              Object var8;
                              if (var2.size() == 1) {
                                 var8 = new Resolved(this.key.combineWith(var1.getKey()), (MethodDescription)var2.iterator().next(), this.visibility.expandTo(var1.getVisibility()));
                              } else {
                                 var8 = new Ambiguous(this.key.combineWith(var1.getKey()), var2, this.visibility.expandTo(var1.getVisibility()));
                              }

                              return (Entry)var8;
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Node implements Node {
                        private final Detached key;
                        private final MethodDescription methodDescription;
                        private final Visibility visibility;

                        protected Node(Detached var1, MethodDescription var2, Visibility var3) {
                           this.key = var1;
                           this.methodDescription = var2;
                           this.visibility = var3;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              Visibility var2 = this.visibility;
                              Node var3 = (Node)var1;
                              if (!var2.equals(var3.visibility)) {
                                 return false;
                              } else if (!this.key.equals(var3.key)) {
                                 return false;
                              } else {
                                 return this.methodDescription.equals(var3.methodDescription);
                              }
                           }
                        }

                        public Set<MethodDescription.TypeToken> getMethodTypes() {
                           return this.key.getIdentifiers();
                        }

                        public MethodDescription getRepresentative() {
                           return this.methodDescription;
                        }

                        public Node.Sort getSort() {
                           return MethodGraph.Node.Sort.AMBIGUOUS;
                        }

                        public Visibility getVisibility() {
                           return this.visibility;
                        }

                        public int hashCode() {
                           return ((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode();
                        }
                     }
                  }

                  public static class Initial<U> implements Entry<U> {
                     private final Harmonized<U> key;

                     protected Initial(Harmonized<U> var1) {
                        this.key = var1;
                     }

                     public Node asNode(Merger var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("Cannot transform initial entry without a registered method: ");
                        var2.append(this);
                        throw new IllegalStateException(var2.toString());
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 != null && this.getClass() == var1.getClass()) {
                           Initial var2 = (Initial)var1;
                           return this.key.equals(var2.key);
                        } else {
                           return false;
                        }
                     }

                     public Entry<U> extendBy(MethodDescription var1, Harmonizer<U> var2) {
                        return new Resolved(this.key.extend((MethodDescription.InDefinedShape)var1.asDefined(), var2), var1, var1.getVisibility(), false);
                     }

                     public Set<MethodDescription> getCandidates() {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("Cannot extract method from initial entry:");
                        var1.append(this);
                        throw new IllegalStateException(var1.toString());
                     }

                     public Harmonized<U> getKey() {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("Cannot extract key from initial entry:");
                        var1.append(this);
                        throw new IllegalStateException(var1.toString());
                     }

                     public Visibility getVisibility() {
                        StringBuilder var1 = new StringBuilder();
                        var1.append("Cannot extract visibility from initial entry:");
                        var1.append(this);
                        throw new IllegalStateException(var1.toString());
                     }

                     public int hashCode() {
                        return this.key.hashCode();
                     }

                     public Entry<U> inject(Entry<U> var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("Cannot inject into initial entry without a registered method: ");
                        var2.append(this);
                        throw new IllegalStateException(var2.toString());
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class Resolved<U> implements Entry<U> {
                     private static final int MADE_VISIBLE = 5;
                     private static final boolean NOT_MADE_VISIBLE = false;
                     private final Harmonized<U> key;
                     private final boolean madeVisible;
                     private final MethodDescription methodDescription;
                     private final Visibility visibility;

                     protected Resolved(Harmonized<U> var1, MethodDescription var2, Visibility var3) {
                        this(var1, var2, var3, false);
                     }

                     protected Resolved(Harmonized<U> var1, MethodDescription var2, Visibility var3, boolean var4) {
                        this.key = var1;
                        this.methodDescription = var2;
                        this.visibility = var3;
                        this.madeVisible = var4;
                     }

                     private static <V> Entry<V> of(Harmonized<V> var0, MethodDescription var1, MethodDescription var2, Visibility var3) {
                        var3 = var3.expandTo(var2.getVisibility()).expandTo(var1.getVisibility());
                        boolean var5 = var1.isBridge();
                        boolean var4 = false;
                        Resolved var6;
                        if (var5) {
                           if ((var2.getDeclaringType().getModifiers() & 5) == 0) {
                              var4 = true;
                           }

                           var6 = new Resolved(var0, var2, var3, var4);
                        } else {
                           var6 = new Resolved(var0, var1, var3, false);
                        }

                        return var6;
                     }

                     public Node asNode(Merger var1) {
                        return new Node(this.key.detach(this.methodDescription.asTypeToken()), this.methodDescription, this.visibility, this.madeVisible);
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           boolean var2 = this.madeVisible;
                           Resolved var3 = (Resolved)var1;
                           if (var2 != var3.madeVisible) {
                              return false;
                           } else if (!this.visibility.equals(var3.visibility)) {
                              return false;
                           } else if (!this.key.equals(var3.key)) {
                              return false;
                           } else {
                              return this.methodDescription.equals(var3.methodDescription);
                           }
                        }
                     }

                     public Entry<U> extendBy(MethodDescription var1, Harmonizer<U> var2) {
                        Harmonized var5 = this.key.extend((MethodDescription.InDefinedShape)var1.asDefined(), var2);
                        Visibility var3 = this.visibility.expandTo(var1.getVisibility());
                        Entry var4;
                        if (var1.getDeclaringType().equals(this.methodDescription.getDeclaringType())) {
                           var4 = MethodGraph.Compiler.Default.Key.Store.Entry.Ambiguous.of(var5, var1, this.methodDescription, var3);
                        } else {
                           var4 = of(var5, var1, this.methodDescription, var3);
                        }

                        return var4;
                     }

                     public Set<MethodDescription> getCandidates() {
                        return Collections.singleton(this.methodDescription);
                     }

                     public Harmonized<U> getKey() {
                        return this.key;
                     }

                     public Visibility getVisibility() {
                        return this.visibility;
                     }

                     public int hashCode() {
                        return (((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode()) * 31 + this.madeVisible;
                     }

                     public Entry<U> inject(Entry<U> var1) {
                        if (this.methodDescription.getDeclaringType().isInterface()) {
                           LinkedHashSet var5 = new LinkedHashSet();
                           var5.add(this.methodDescription);
                           TypeDescription var2 = this.methodDescription.getDeclaringType().asErasure();
                           Iterator var3 = var1.getCandidates().iterator();

                           while(var3.hasNext()) {
                              MethodDescription var4 = (MethodDescription)var3.next();
                              if (var4.getDeclaringType().asErasure().isAssignableTo(var2)) {
                                 var5.remove(this.methodDescription);
                                 var5.add(var4);
                              } else if (!var4.getDeclaringType().asErasure().isAssignableFrom(var2)) {
                                 var5.add(var4);
                              }
                           }

                           Object var6;
                           if (var5.size() == 1) {
                              var6 = new Resolved(this.key.combineWith(var1.getKey()), (MethodDescription)var5.iterator().next(), this.visibility.expandTo(var1.getVisibility()), this.madeVisible);
                           } else {
                              var6 = new Ambiguous(this.key.combineWith(var1.getKey()), var5, this.visibility.expandTo(var1.getVisibility()));
                           }

                           return (Entry)var6;
                        } else {
                           return new Resolved(this.key.combineWith(var1.getKey()), this.methodDescription, this.visibility.expandTo(var1.getVisibility()), this.madeVisible);
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class Node implements Node {
                        private final Detached key;
                        private final MethodDescription methodDescription;
                        private final Visibility visibility;
                        private final boolean visible;

                        protected Node(Detached var1, MethodDescription var2, Visibility var3, boolean var4) {
                           this.key = var1;
                           this.methodDescription = var2;
                           this.visibility = var3;
                           this.visible = var4;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              boolean var2 = this.visible;
                              Node var3 = (Node)var1;
                              if (var2 != var3.visible) {
                                 return false;
                              } else if (!this.visibility.equals(var3.visibility)) {
                                 return false;
                              } else if (!this.key.equals(var3.key)) {
                                 return false;
                              } else {
                                 return this.methodDescription.equals(var3.methodDescription);
                              }
                           }
                        }

                        public Set<MethodDescription.TypeToken> getMethodTypes() {
                           return this.key.getIdentifiers();
                        }

                        public MethodDescription getRepresentative() {
                           return this.methodDescription;
                        }

                        public Node.Sort getSort() {
                           Node.Sort var1;
                           if (this.visible) {
                              var1 = MethodGraph.Node.Sort.VISIBLE;
                           } else {
                              var1 = MethodGraph.Node.Sort.RESOLVED;
                           }

                           return var1;
                        }

                        public Visibility getVisibility() {
                           return this.visibility;
                        }

                        public int hashCode() {
                           return (((this.getClass().hashCode() * 31 + this.key.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.visibility.hashCode()) * 31 + this.visible;
                        }
                     }
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class Graph implements MethodGraph {
                  private final LinkedHashMap<Key<MethodDescription.TypeToken>, Node> entries;

                  protected Graph(LinkedHashMap<Key<MethodDescription.TypeToken>, Node> var1) {
                     this.entries = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.entries.equals(((Graph)var1).entries);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.entries.hashCode();
                  }

                  public NodeList listNodes() {
                     return new NodeList(new ArrayList(this.entries.values()));
                  }

                  public Node locate(MethodDescription.SignatureToken var1) {
                     Node var2 = (Node)this.entries.get(MethodGraph.Compiler.Default.Key.Detached.of(var1));
                     Object var3 = var2;
                     if (var2 == null) {
                        var3 = MethodGraph.Node.Unresolved.INSTANCE;
                     }

                     return (Node)var3;
                  }
               }
            }
         }

         public interface Merger {
            MethodDescription merge(MethodDescription var1, MethodDescription var2);

            public static enum Directional implements Merger {
               private static final Directional[] $VALUES;
               LEFT,
               RIGHT;

               private final boolean left;

               static {
                  Directional var0 = new Directional("LEFT", 0, true);
                  LEFT = var0;
                  Directional var1 = new Directional("RIGHT", 1, false);
                  RIGHT = var1;
                  $VALUES = new Directional[]{var0, var1};
               }

               private Directional(boolean var3) {
                  this.left = var3;
               }

               public MethodDescription merge(MethodDescription var1, MethodDescription var2) {
                  if (!this.left) {
                     var1 = var2;
                  }

                  return var1;
               }
            }
         }
      }

      public static enum ForDeclaredMethods implements Compiler {
         private static final ForDeclaredMethods[] $VALUES;
         INSTANCE;

         static {
            ForDeclaredMethods var0 = new ForDeclaredMethods("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForDeclaredMethods[]{var0};
         }

         public Linked compile(TypeDefinition var1) {
            return this.compile(var1, var1.asErasure());
         }

         public Linked compile(TypeDefinition var1, TypeDescription var2) {
            LinkedHashMap var3 = new LinkedHashMap();
            Iterator var4 = ((MethodList)var1.getDeclaredMethods().filter(ElementMatchers.isVirtual().and(ElementMatchers.not(ElementMatchers.isBridge())).and(ElementMatchers.isVisibleTo(var2)))).iterator();

            while(var4.hasNext()) {
               MethodDescription var5 = (MethodDescription)var4.next();
               var3.put(var5.asSignatureToken(), new Node.Simple(var5));
            }

            return new Linked.Delegation(new Simple(var3), MethodGraph.Empty.INSTANCE, Collections.emptyMap());
         }

         @Deprecated
         public Linked compile(TypeDescription var1) {
            return this.compile((TypeDefinition)var1, var1);
         }

         @Deprecated
         public Linked compile(TypeDescription var1, TypeDescription var2) {
            return this.compile((TypeDefinition)var1, var2);
         }
      }
   }

   public static enum Empty implements Linked, Compiler {
      private static final Empty[] $VALUES;
      INSTANCE;

      static {
         Empty var0 = new Empty("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Empty[]{var0};
      }

      public Linked compile(TypeDefinition var1) {
         return this;
      }

      public Linked compile(TypeDefinition var1, TypeDescription var2) {
         return this;
      }

      @Deprecated
      public Linked compile(TypeDescription var1) {
         return this;
      }

      @Deprecated
      public Linked compile(TypeDescription var1, TypeDescription var2) {
         return this;
      }

      public MethodGraph getInterfaceGraph(TypeDescription var1) {
         return this;
      }

      public MethodGraph getSuperClassGraph() {
         return this;
      }

      public NodeList listNodes() {
         return new NodeList(Collections.emptyList());
      }

      public Node locate(MethodDescription.SignatureToken var1) {
         return MethodGraph.Node.Unresolved.INSTANCE;
      }
   }

   public interface Linked extends MethodGraph {
      MethodGraph getInterfaceGraph(TypeDescription var1);

      MethodGraph getSuperClassGraph();

      @HashCodeAndEqualsPlugin.Enhance
      public static class Delegation implements Linked {
         private final Map<TypeDescription, MethodGraph> interfaceGraphs;
         private final MethodGraph methodGraph;
         private final MethodGraph superClassGraph;

         public Delegation(MethodGraph var1, MethodGraph var2, Map<TypeDescription, MethodGraph> var3) {
            this.methodGraph = var1;
            this.superClassGraph = var2;
            this.interfaceGraphs = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               MethodGraph var2 = this.methodGraph;
               Delegation var3 = (Delegation)var1;
               if (!var2.equals(var3.methodGraph)) {
                  return false;
               } else if (!this.superClassGraph.equals(var3.superClassGraph)) {
                  return false;
               } else {
                  return this.interfaceGraphs.equals(var3.interfaceGraphs);
               }
            }
         }

         public MethodGraph getInterfaceGraph(TypeDescription var1) {
            MethodGraph var2 = (MethodGraph)this.interfaceGraphs.get(var1);
            Object var3 = var2;
            if (var2 == null) {
               var3 = MethodGraph.Empty.INSTANCE;
            }

            return (MethodGraph)var3;
         }

         public MethodGraph getSuperClassGraph() {
            return this.superClassGraph;
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.methodGraph.hashCode()) * 31 + this.superClassGraph.hashCode()) * 31 + this.interfaceGraphs.hashCode();
         }

         public NodeList listNodes() {
            return this.methodGraph.listNodes();
         }

         public Node locate(MethodDescription.SignatureToken var1) {
            return this.methodGraph.locate(var1);
         }
      }
   }

   public interface Node {
      Set<MethodDescription.TypeToken> getMethodTypes();

      MethodDescription getRepresentative();

      Sort getSort();

      Visibility getVisibility();

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements Node {
         private final MethodDescription methodDescription;

         public Simple(MethodDescription var1) {
            this.methodDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.methodDescription.equals(((Simple)var1).methodDescription);
            }
         }

         public Set<MethodDescription.TypeToken> getMethodTypes() {
            return Collections.emptySet();
         }

         public MethodDescription getRepresentative() {
            return this.methodDescription;
         }

         public Sort getSort() {
            return MethodGraph.Node.Sort.RESOLVED;
         }

         public Visibility getVisibility() {
            return this.methodDescription.getVisibility();
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
         }
      }

      public static enum Sort {
         private static final Sort[] $VALUES;
         AMBIGUOUS,
         RESOLVED,
         UNRESOLVED,
         VISIBLE;

         private final boolean madeVisible;
         private final boolean resolved;
         private final boolean unique;

         static {
            Sort var1 = new Sort("VISIBLE", 0, true, true, true);
            VISIBLE = var1;
            Sort var3 = new Sort("RESOLVED", 1, true, true, false);
            RESOLVED = var3;
            Sort var2 = new Sort("AMBIGUOUS", 2, true, false, false);
            AMBIGUOUS = var2;
            Sort var0 = new Sort("UNRESOLVED", 3, false, false, false);
            UNRESOLVED = var0;
            $VALUES = new Sort[]{var1, var3, var2, var0};
         }

         private Sort(boolean var3, boolean var4, boolean var5) {
            this.resolved = var3;
            this.unique = var4;
            this.madeVisible = var5;
         }

         public boolean isMadeVisible() {
            return this.madeVisible;
         }

         public boolean isResolved() {
            return this.resolved;
         }

         public boolean isUnique() {
            return this.unique;
         }
      }

      public static enum Unresolved implements Node {
         private static final Unresolved[] $VALUES;
         INSTANCE;

         static {
            Unresolved var0 = new Unresolved("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Unresolved[]{var0};
         }

         public Set<MethodDescription.TypeToken> getMethodTypes() {
            throw new IllegalStateException("Cannot resolve bridge method of an illegal node");
         }

         public MethodDescription getRepresentative() {
            throw new IllegalStateException("Cannot resolve the method of an illegal node");
         }

         public Sort getSort() {
            return MethodGraph.Node.Sort.UNRESOLVED;
         }

         public Visibility getVisibility() {
            throw new IllegalStateException("Cannot resolve visibility of an illegal node");
         }
      }
   }

   public static class NodeList extends FilterableList.AbstractBase<Node, NodeList> {
      private final List<? extends Node> nodes;

      public NodeList(List<? extends Node> var1) {
         this.nodes = var1;
      }

      public MethodList<?> asMethodList() {
         ArrayList var1 = new ArrayList(this.size());
         Iterator var2 = this.nodes.iterator();

         while(var2.hasNext()) {
            var1.add(((Node)var2.next()).getRepresentative());
         }

         return new MethodList.Explicit(var1);
      }

      public Node get(int var1) {
         return (Node)this.nodes.get(var1);
      }

      public int size() {
         return this.nodes.size();
      }

      protected NodeList wrap(List<Node> var1) {
         return new NodeList(var1);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple implements MethodGraph {
      private final LinkedHashMap<MethodDescription.SignatureToken, Node> nodes;

      public Simple(LinkedHashMap<MethodDescription.SignatureToken, Node> var1) {
         this.nodes = var1;
      }

      public static MethodGraph of(List<? extends MethodDescription> var0) {
         LinkedHashMap var1 = new LinkedHashMap();
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            MethodDescription var3 = (MethodDescription)var2.next();
            var1.put(var3.asSignatureToken(), new Node.Simple(var3));
         }

         return new Simple(var1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.nodes.equals(((Simple)var1).nodes);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.nodes.hashCode();
      }

      public NodeList listNodes() {
         return new NodeList(new ArrayList(this.nodes.values()));
      }

      public Node locate(MethodDescription.SignatureToken var1) {
         Node var2 = (Node)this.nodes.get(var1);
         Object var3 = var2;
         if (var2 == null) {
            var3 = MethodGraph.Node.Unresolved.INSTANCE;
         }

         return (Node)var3;
      }
   }
}
