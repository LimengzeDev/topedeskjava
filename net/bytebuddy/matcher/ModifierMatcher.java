package net.bytebuddy.matcher;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ModifierMatcher<T extends ModifierReviewable> extends ElementMatcher.Junction.ForNonNullValues<T> {
   private final Mode mode;

   public ModifierMatcher(Mode var1) {
      this.mode = var1;
   }

   public static <T extends ModifierReviewable> ElementMatcher.Junction<T> of(Mode var0) {
      return var0.getMatcher();
   }

   protected boolean doMatch(T var1) {
      int var2 = this.mode.getModifiers();
      boolean var3;
      if ((var1.getModifiers() & var2) != 0) {
         var3 = true;
      } else {
         var3 = false;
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
         return this.mode.equals(((ModifierMatcher)var1).mode);
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.mode.hashCode();
   }

   public String toString() {
      return this.mode.getDescription();
   }

   public static enum Mode {
      private static final Mode[] $VALUES;
      ABSTRACT,
      ANNOTATION,
      BRIDGE,
      ENUMERATION,
      FINAL,
      INTERFACE,
      MANDATED,
      NATIVE,
      PRIVATE,
      PROTECTED,
      PUBLIC,
      STATIC,
      STRICT,
      SYNCHRONIZED,
      SYNTHETIC,
      TRANSIENT,
      VAR_ARGS,
      VOLATILE;

      private final String description;
      private final ModifierMatcher<?> matcher;
      private final int modifiers;

      static {
         Mode var4 = new Mode("PUBLIC", 0, 1, "isPublic()");
         PUBLIC = var4;
         Mode var7 = new Mode("PROTECTED", 1, 4, "isProtected()");
         PROTECTED = var7;
         Mode var6 = new Mode("PRIVATE", 2, 2, "isPrivate()");
         PRIVATE = var6;
         Mode var16 = new Mode("FINAL", 3, 16, "isFinal()");
         FINAL = var16;
         Mode var0 = new Mode("STATIC", 4, 8, "isStatic()");
         STATIC = var0;
         Mode var12 = new Mode("SYNCHRONIZED", 5, 32, "isSynchronized()");
         SYNCHRONIZED = var12;
         Mode var13 = new Mode("NATIVE", 6, 256, "isNative()");
         NATIVE = var13;
         Mode var5 = new Mode("STRICT", 7, 2048, "isStrict()");
         STRICT = var5;
         Mode var10 = new Mode("VAR_ARGS", 8, 128, "isVarArgs()");
         VAR_ARGS = var10;
         Mode var14 = new Mode("SYNTHETIC", 9, 4096, "isSynthetic()");
         SYNTHETIC = var14;
         Mode var2 = new Mode("BRIDGE", 10, 64, "isBridge()");
         BRIDGE = var2;
         Mode var11 = new Mode("ABSTRACT", 11, 1024, "isAbstract()");
         ABSTRACT = var11;
         Mode var15 = new Mode("INTERFACE", 12, 512, "isInterface()");
         INTERFACE = var15;
         Mode var1 = new Mode("ANNOTATION", 13, 8192, "isAnnotation()");
         ANNOTATION = var1;
         Mode var17 = new Mode("VOLATILE", 14, 64, "isVolatile()");
         VOLATILE = var17;
         Mode var8 = new Mode("TRANSIENT", 15, 128, "isTransient()");
         TRANSIENT = var8;
         Mode var9 = new Mode("MANDATED", 16, 32768, "isMandated()");
         MANDATED = var9;
         Mode var3 = new Mode("ENUMERATION", 17, 16384, "isEnum()");
         ENUMERATION = var3;
         $VALUES = new Mode[]{var4, var7, var6, var16, var0, var12, var13, var5, var10, var14, var2, var11, var15, var1, var17, var8, var9, var3};
      }

      private Mode(int var3, String var4) {
         this.modifiers = var3;
         this.description = var4;
         this.matcher = new ModifierMatcher(this);
      }

      protected String getDescription() {
         return this.description;
      }

      protected ModifierMatcher<?> getMatcher() {
         return this.matcher;
      }

      protected int getModifiers() {
         return this.modifiers;
      }
   }
}
