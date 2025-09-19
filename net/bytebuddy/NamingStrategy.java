package net.bytebuddy;

import net.bytebuddy.build.HashCodeAndEqualsPlugin.Enhance;
import net.bytebuddy.build.HashCodeAndEqualsPlugin.ValueHandling;
import net.bytebuddy.build.HashCodeAndEqualsPlugin.ValueHandling.Sort;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface NamingStrategy {
   String BYTE_BUDDY_RENAME_PACKAGE = "net.bytebuddy.renamed";
   String NO_PREFIX = "";

   String rebase(TypeDescription var1);

   String redefine(TypeDescription var1);

   String subclass(TypeDescription.Generic var1);

   public abstract static class AbstractBase implements NamingStrategy {
      protected abstract String name(TypeDescription var1);

      public String rebase(TypeDescription var1) {
         return var1.getName();
      }

      public String redefine(TypeDescription var1) {
         return var1.getName();
      }

      public String subclass(TypeDescription.Generic var1) {
         return this.name(var1.asErasure());
      }
   }

   @Enhance
   public static class PrefixingRandom extends AbstractBase {
      private final String prefix;
      @ValueHandling(Sort.IGNORE)
      private final RandomString randomString;

      public PrefixingRandom(String var1) {
         this.prefix = var1;
         this.randomString = new RandomString();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.prefix.equals(((PrefixingRandom)var1).prefix);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.prefix.hashCode();
      }

      protected String name(TypeDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.prefix);
         var2.append(".");
         var2.append(var1.getName());
         var2.append("$");
         var2.append(this.randomString.nextString());
         return var2.toString();
      }
   }

   @Enhance
   public static class Suffixing extends AbstractBase {
      private static final String JAVA_PACKAGE = "java.";
      private final BaseNameResolver baseNameResolver;
      private final String javaLangPackagePrefix;
      private final String suffix;

      public Suffixing(String var1) {
         this(var1, (BaseNameResolver)NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE);
      }

      public Suffixing(String var1, String var2) {
         this(var1, NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, var2);
      }

      public Suffixing(String var1, BaseNameResolver var2) {
         this(var1, var2, "net.bytebuddy.renamed");
      }

      public Suffixing(String var1, BaseNameResolver var2, String var3) {
         this.suffix = var1;
         this.baseNameResolver = var2;
         this.javaLangPackagePrefix = var3;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            String var2 = this.suffix;
            Suffixing var3 = (Suffixing)var1;
            if (!var2.equals(var3.suffix)) {
               return false;
            } else if (!this.javaLangPackagePrefix.equals(var3.javaLangPackagePrefix)) {
               return false;
            } else {
               return this.baseNameResolver.equals(var3.baseNameResolver);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.suffix.hashCode()) * 31 + this.javaLangPackagePrefix.hashCode()) * 31 + this.baseNameResolver.hashCode();
      }

      protected String name(TypeDescription var1) {
         String var2 = this.baseNameResolver.resolve(var1);
         String var3 = var2;
         if (var2.startsWith("java.")) {
            var3 = var2;
            if (!this.javaLangPackagePrefix.equals("")) {
               StringBuilder var4 = new StringBuilder();
               var4.append(this.javaLangPackagePrefix);
               var4.append(".");
               var4.append(var2);
               var3 = var4.toString();
            }
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append("$");
         var5.append(this.suffix);
         return var5.toString();
      }

      public interface BaseNameResolver {
         String resolve(TypeDescription var1);

         @Enhance
         public static class ForFixedValue implements BaseNameResolver {
            private final String name;

            public ForFixedValue(String var1) {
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
                  return this.name.equals(((ForFixedValue)var1).name);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.name.hashCode();
            }

            public String resolve(TypeDescription var1) {
               return this.name;
            }
         }

         @Enhance
         public static class ForGivenType implements BaseNameResolver {
            private final TypeDescription typeDescription;

            public ForGivenType(TypeDescription var1) {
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
                  return this.typeDescription.equals(((ForGivenType)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public String resolve(TypeDescription var1) {
               return this.typeDescription.getName();
            }
         }

         public static enum ForUnnamedType implements BaseNameResolver {
            private static final ForUnnamedType[] $VALUES;
            INSTANCE;

            static {
               ForUnnamedType var0 = new ForUnnamedType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForUnnamedType[]{var0};
            }

            public String resolve(TypeDescription var1) {
               return var1.getName();
            }
         }

         @Enhance
         public static class WithCallerSuffix implements BaseNameResolver {
            private final BaseNameResolver delegate;

            public WithCallerSuffix(BaseNameResolver var1) {
               this.delegate = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.delegate.equals(((WithCallerSuffix)var1).delegate);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.delegate.hashCode();
            }

            public String resolve(TypeDescription var1) {
               StackTraceElement[] var7 = (new Throwable()).getStackTrace();
               int var5 = var7.length;
               int var2 = 0;
               boolean var3 = false;

               String var9;
               StringBuilder var10;
               while(true) {
                  if (var2 >= var5) {
                     var9 = null;
                     break;
                  }

                  StackTraceElement var6 = var7[var2];
                  boolean var4;
                  if (var6.getClassName().equals(ByteBuddy.class.getName())) {
                     var4 = true;
                  } else {
                     var4 = var3;
                     if (var3) {
                        var10 = new StringBuilder();
                        var10.append(var6.getClassName());
                        var10.append(".");
                        var10.append(var6.getMethodName());
                        var9 = var10.toString();
                        break;
                     }
                  }

                  ++var2;
                  var3 = var4;
               }

               if (var9 != null) {
                  var10 = new StringBuilder();
                  var10.append(this.delegate.resolve(var1));
                  var10.append("$");
                  var10.append(var9.replace('.', '$'));
                  return var10.toString();
               } else {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Base name resolver not invoked via ");
                  var8.append(ByteBuddy.class);
                  throw new IllegalStateException(var8.toString());
               }
            }
         }
      }
   }

   @Enhance
   public static class SuffixingRandom extends Suffixing {
      @ValueHandling(Sort.IGNORE)
      private final RandomString randomString;

      public SuffixingRandom(String var1) {
         this(var1, (Suffixing.BaseNameResolver)NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE);
      }

      public SuffixingRandom(String var1, String var2) {
         this(var1, (Suffixing.BaseNameResolver)NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, var2);
      }

      public SuffixingRandom(String var1, Suffixing.BaseNameResolver var2) {
         this(var1, var2, "net.bytebuddy.renamed");
      }

      public SuffixingRandom(String var1, Suffixing.BaseNameResolver var2, String var3) {
         this(var1, var2, var3, new RandomString());
      }

      public SuffixingRandom(String var1, Suffixing.BaseNameResolver var2, String var3, RandomString var4) {
         super(var1, var2, var3);
         this.randomString = var4;
      }

      @Deprecated
      public SuffixingRandom(String var1, BaseNameResolver var2) {
         this(var1, (Suffixing.BaseNameResolver)var2);
      }

      @Deprecated
      public SuffixingRandom(String var1, BaseNameResolver var2, String var3) {
         this(var1, (Suffixing.BaseNameResolver)var2, var3);
      }

      @Deprecated
      public SuffixingRandom(String var1, BaseNameResolver var2, String var3, RandomString var4) {
         this(var1, (Suffixing.BaseNameResolver)var2, var3, var4);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (!super.equals(var1)) {
            return false;
         } else if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            return this.getClass() == var1.getClass();
         }
      }

      public int hashCode() {
         return super.hashCode();
      }

      protected String name(TypeDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(super.name(var1));
         var2.append("$");
         var2.append(this.randomString.nextString());
         return var2.toString();
      }

      @Deprecated
      public interface BaseNameResolver extends Suffixing.BaseNameResolver {
         @Deprecated
         @Enhance
         public static class ForFixedValue extends Suffixing.ForFixedValue implements BaseNameResolver {
            public ForFixedValue(String var1) {
               super(var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else {
                  return this.getClass() == var1.getClass();
               }
            }

            public int hashCode() {
               return super.hashCode();
            }
         }

         @Deprecated
         @Enhance
         public static class ForGivenType extends Suffixing.ForGivenType implements BaseNameResolver {
            public ForGivenType(TypeDescription var1) {
               super(var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else {
                  return this.getClass() == var1.getClass();
               }
            }

            public int hashCode() {
               return super.hashCode();
            }
         }

         @Deprecated
         public static enum ForUnnamedType implements BaseNameResolver {
            private static final ForUnnamedType[] $VALUES;
            INSTANCE;

            static {
               ForUnnamedType var0 = new ForUnnamedType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForUnnamedType[]{var0};
            }

            public String resolve(TypeDescription var1) {
               return var1.getName();
            }
         }
      }
   }
}
