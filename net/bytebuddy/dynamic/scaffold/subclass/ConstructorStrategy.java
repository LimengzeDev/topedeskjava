package net.bytebuddy.dynamic.scaffold.subclass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.dynamic.scaffold.MethodRegistry;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.implementation.SuperMethodCall;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ConstructorStrategy {
   List<MethodDescription.Token> extractConstructors(TypeDescription var1);

   MethodRegistry inject(TypeDescription var1, MethodRegistry var2);

   public static enum Default implements ConstructorStrategy {
      private static final Default[] $VALUES;
      DEFAULT_CONSTRUCTOR,
      IMITATE_SUPER_CLASS,
      IMITATE_SUPER_CLASS_OPENING,
      IMITATE_SUPER_CLASS_PUBLIC,
      NO_CONSTRUCTORS;

      static {
         Default var0 = new Default("NO_CONSTRUCTORS", 0) {
            protected List<MethodDescription.Token> doExtractConstructors(TypeDescription var1) {
               return Collections.emptyList();
            }

            protected MethodRegistry doInject(MethodRegistry var1, MethodAttributeAppender.Factory var2) {
               return var1;
            }
         };
         NO_CONSTRUCTORS = var0;
         Default var3 = new Default("DEFAULT_CONSTRUCTOR", 1) {
            protected List<MethodDescription.Token> doExtractConstructors(TypeDescription var1) {
               TypeDescription.Generic var2 = var1.getSuperClass();
               Object var3;
               if (var2 == null) {
                  var3 = new MethodList.Empty();
               } else {
                  var3 = (MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(0)).and(ElementMatchers.isVisibleTo(var1)));
               }

               if (((MethodList)var3).size() == 1) {
                  return Collections.singletonList(new MethodDescription.Token(1));
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(var1.getSuperClass());
                  var4.append(" declares no constructor that is visible to ");
                  var4.append(var1);
                  throw new IllegalArgumentException(var4.toString());
               }
            }

            protected MethodRegistry doInject(MethodRegistry var1, MethodAttributeAppender.Factory var2) {
               return var1.append(new LatentMatcher.Resolved(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), var2, Transformer.NoOp.make());
            }
         };
         DEFAULT_CONSTRUCTOR = var3;
         Default var1 = new Default("IMITATE_SUPER_CLASS", 2) {
            protected List<MethodDescription.Token> doExtractConstructors(TypeDescription var1) {
               TypeDescription.Generic var2 = var1.getSuperClass();
               Object var3;
               if (var2 == null) {
                  var3 = new MethodList.Empty();
               } else {
                  var3 = (MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.isVisibleTo(var1)));
               }

               return ((MethodList)var3).asTokenList(ElementMatchers.is((Object)var1));
            }

            public MethodRegistry doInject(MethodRegistry var1, MethodAttributeAppender.Factory var2) {
               return var1.append(new LatentMatcher.Resolved(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), var2, Transformer.NoOp.make());
            }
         };
         IMITATE_SUPER_CLASS = var1;
         Default var4 = new Default("IMITATE_SUPER_CLASS_PUBLIC", 3) {
            protected List<MethodDescription.Token> doExtractConstructors(TypeDescription var1) {
               TypeDescription.Generic var2 = var1.getSuperClass();
               Object var3;
               if (var2 == null) {
                  var3 = new MethodList.Empty();
               } else {
                  var3 = (MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isPublic().and(ElementMatchers.isConstructor()));
               }

               return ((MethodList)var3).asTokenList(ElementMatchers.is((Object)var1));
            }

            public MethodRegistry doInject(MethodRegistry var1, MethodAttributeAppender.Factory var2) {
               return var1.append(new LatentMatcher.Resolved(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), var2, Transformer.NoOp.make());
            }
         };
         IMITATE_SUPER_CLASS_PUBLIC = var4;
         Default var2 = new Default("IMITATE_SUPER_CLASS_OPENING", 4) {
            protected List<MethodDescription.Token> doExtractConstructors(TypeDescription var1) {
               TypeDescription.Generic var2 = var1.getSuperClass();
               Object var3;
               if (var2 == null) {
                  var3 = new MethodList.Empty();
               } else {
                  var3 = (MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.isVisibleTo(var1)));
               }

               return ((MethodList)var3).asTokenList(ElementMatchers.is((Object)var1));
            }

            public MethodRegistry doInject(MethodRegistry var1, MethodAttributeAppender.Factory var2) {
               return var1.append(new LatentMatcher.Resolved(ElementMatchers.isConstructor()), new MethodRegistry.Handler.ForImplementation(SuperMethodCall.INSTANCE), var2, Transformer.NoOp.make());
            }

            protected int resolveModifier(int var1) {
               return 1;
            }
         };
         IMITATE_SUPER_CLASS_OPENING = var2;
         $VALUES = new Default[]{var0, var3, var1, var4, var2};
      }

      private Default() {
      }

      // $FF: synthetic method
      Default(Object var3) {
         this();
      }

      protected abstract List<MethodDescription.Token> doExtractConstructors(TypeDescription var1);

      protected abstract MethodRegistry doInject(MethodRegistry var1, MethodAttributeAppender.Factory var2);

      public List<MethodDescription.Token> extractConstructors(TypeDescription var1) {
         List var2 = this.doExtractConstructors(var1);
         ArrayList var4 = new ArrayList(var2.size());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            MethodDescription.Token var5 = (MethodDescription.Token)var3.next();
            var4.add(new MethodDescription.Token(var5.getName(), this.resolveModifier(var5.getModifiers()), var5.getTypeVariableTokens(), var5.getReturnType(), var5.getParameterTokens(), var5.getExceptionTypes(), var5.getAnnotations(), var5.getDefaultValue(), TypeDescription.Generic.UNDEFINED));
         }

         return var4;
      }

      public MethodRegistry inject(TypeDescription var1, MethodRegistry var2) {
         return this.doInject(var2, MethodAttributeAppender.NoOp.INSTANCE);
      }

      protected int resolveModifier(int var1) {
         return var1;
      }

      public ConstructorStrategy with(MethodAttributeAppender.Factory var1) {
         return new WithMethodAttributeAppenderFactory(this, var1);
      }

      public ConstructorStrategy withInheritedAnnotations() {
         return new WithMethodAttributeAppenderFactory(this, MethodAttributeAppender.ForInstrumentedMethod.EXCLUDING_RECEIVER);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class WithMethodAttributeAppenderFactory implements ConstructorStrategy {
         private final Default delegate;
         private final MethodAttributeAppender.Factory methodAttributeAppenderFactory;

         protected WithMethodAttributeAppenderFactory(Default var1, MethodAttributeAppender.Factory var2) {
            this.delegate = var1;
            this.methodAttributeAppenderFactory = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Default var2 = this.delegate;
               WithMethodAttributeAppenderFactory var3 = (WithMethodAttributeAppenderFactory)var1;
               if (!var2.equals(var3.delegate)) {
                  return false;
               } else {
                  return this.methodAttributeAppenderFactory.equals(var3.methodAttributeAppenderFactory);
               }
            }
         }

         public List<MethodDescription.Token> extractConstructors(TypeDescription var1) {
            return this.delegate.extractConstructors(var1);
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.methodAttributeAppenderFactory.hashCode();
         }

         public MethodRegistry inject(TypeDescription var1, MethodRegistry var2) {
            return this.delegate.doInject(var2, this.methodAttributeAppenderFactory);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForDefaultConstructor implements ConstructorStrategy {
      private final ElementMatcher<? super MethodDescription> elementMatcher;
      private final MethodAttributeAppender.Factory methodAttributeAppenderFactory;

      public ForDefaultConstructor() {
         this((ElementMatcher)ElementMatchers.any());
      }

      public ForDefaultConstructor(MethodAttributeAppender.Factory var1) {
         this(ElementMatchers.any(), var1);
      }

      public ForDefaultConstructor(ElementMatcher<? super MethodDescription> var1) {
         this(var1, MethodAttributeAppender.NoOp.INSTANCE);
      }

      public ForDefaultConstructor(ElementMatcher<? super MethodDescription> var1, MethodAttributeAppender.Factory var2) {
         this.elementMatcher = var1;
         this.methodAttributeAppenderFactory = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ElementMatcher var2 = this.elementMatcher;
            ForDefaultConstructor var3 = (ForDefaultConstructor)var1;
            if (!var2.equals(var3.elementMatcher)) {
               return false;
            } else {
               return this.methodAttributeAppenderFactory.equals(var3.methodAttributeAppenderFactory);
            }
         }
      }

      public List<MethodDescription.Token> extractConstructors(TypeDescription var1) {
         TypeDescription.Generic var2 = var1.getSuperClass();
         if (var2 != null) {
            if (!((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.isConstructor())).isEmpty()) {
               return Collections.singletonList(new MethodDescription.Token(1));
            } else {
               throw new IllegalStateException("Cannot define default constructor for class without super class constructor");
            }
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Cannot extract constructors for ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.elementMatcher.hashCode()) * 31 + this.methodAttributeAppenderFactory.hashCode();
      }

      public MethodRegistry inject(TypeDescription var1, MethodRegistry var2) {
         TypeDescription.Generic var3 = var1.getSuperClass();
         StringBuilder var7;
         if (var3 == null) {
            var7 = new StringBuilder();
            var7.append("Cannot inject constructors for ");
            var7.append(var1);
            throw new IllegalArgumentException(var7.toString());
         } else {
            MethodList var5 = (MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(this.elementMatcher));
            if (var5.isEmpty()) {
               StringBuilder var8 = new StringBuilder();
               var8.append("No possible candidate for super constructor invocation in ");
               var8.append(var3);
               throw new IllegalStateException(var8.toString());
            } else {
               if (!((MethodList)var5.filter(ElementMatchers.takesArguments(0))).isEmpty()) {
                  var5 = (MethodList)var5.filter(ElementMatchers.takesArguments(0));
               } else if (var5.size() > 1) {
                  var7 = new StringBuilder();
                  var7.append("More than one possible super constructor for constructor delegation: ");
                  var7.append(var5);
                  throw new IllegalStateException(var7.toString());
               }

               MethodCall.WithoutSpecifiedTarget var9 = MethodCall.invoke((MethodDescription)var5.getOnly());
               Iterator var4 = ((MethodDescription)var5.getOnly()).getParameters().asTypeList().asErasures().iterator();

               Object var6;
               for(var6 = var9; var4.hasNext(); var6 = ((MethodCall)var6).with(((TypeDescription)var4.next()).getDefaultValue())) {
               }

               return var2.append(new LatentMatcher.Resolved(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(0))), new MethodRegistry.Handler.ForImplementation((Implementation)var6), this.methodAttributeAppenderFactory, Transformer.NoOp.make());
            }
         }
      }
   }
}
