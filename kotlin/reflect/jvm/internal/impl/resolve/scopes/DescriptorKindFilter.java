package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DescriptorKindFilter {
   public static final DescriptorKindFilter ALL;
   private static final int ALL_KINDS_MASK;
   public static final DescriptorKindFilter CALLABLES;
   private static final int CALLABLES_MASK;
   public static final DescriptorKindFilter CLASSIFIERS;
   private static final int CLASSIFIERS_MASK;
   public static final Companion Companion;
   private static final List<Companion.MaskToName> DEBUG_MASK_BIT_NAMES;
   private static final List<Companion.MaskToName> DEBUG_PREDEFINED_FILTERS_MASK_NAMES;
   public static final DescriptorKindFilter FUNCTIONS;
   private static final int FUNCTIONS_MASK;
   public static final DescriptorKindFilter NON_SINGLETON_CLASSIFIERS;
   private static final int NON_SINGLETON_CLASSIFIERS_MASK;
   public static final DescriptorKindFilter PACKAGES;
   private static final int PACKAGES_MASK;
   public static final DescriptorKindFilter SINGLETON_CLASSIFIERS;
   private static final int SINGLETON_CLASSIFIERS_MASK;
   public static final DescriptorKindFilter TYPE_ALIASES;
   private static final int TYPE_ALIASES_MASK;
   public static final DescriptorKindFilter VALUES;
   private static final int VALUES_MASK;
   public static final DescriptorKindFilter VARIABLES;
   private static final int VARIABLES_MASK;
   private static int nextMaskValue;
   private final List<DescriptorKindExclude> excludes;
   private final int kindMask;

   static {
      Class var11 = DescriptorKindFilter.class;
      Companion var10 = new Companion((DefaultConstructorMarker)null);
      Companion = var10;
      nextMaskValue = 1;
      int var7 = var10.nextMask();
      NON_SINGLETON_CLASSIFIERS_MASK = var7;
      int var6 = var10.nextMask();
      SINGLETON_CLASSIFIERS_MASK = var6;
      int var9 = var10.nextMask();
      TYPE_ALIASES_MASK = var9;
      int var4 = var10.nextMask();
      PACKAGES_MASK = var4;
      int var0 = var10.nextMask();
      FUNCTIONS_MASK = var0;
      int var1 = var10.nextMask();
      VARIABLES_MASK = var1;
      int var8 = var10.nextMask() - 1;
      ALL_KINDS_MASK = var8;
      int var2 = var7 | var6 | var9;
      CLASSIFIERS_MASK = var2;
      int var3 = var6 | var0 | var1;
      VALUES_MASK = var3;
      int var5 = var0 | var1;
      CALLABLES_MASK = var5;
      ALL = new DescriptorKindFilter(var8, (List)null, 2, (DefaultConstructorMarker)null);
      CALLABLES = new DescriptorKindFilter(var5, (List)null, 2, (DefaultConstructorMarker)null);
      NON_SINGLETON_CLASSIFIERS = new DescriptorKindFilter(var7, (List)null, 2, (DefaultConstructorMarker)null);
      SINGLETON_CLASSIFIERS = new DescriptorKindFilter(var6, (List)null, 2, (DefaultConstructorMarker)null);
      TYPE_ALIASES = new DescriptorKindFilter(var9, (List)null, 2, (DefaultConstructorMarker)null);
      CLASSIFIERS = new DescriptorKindFilter(var2, (List)null, 2, (DefaultConstructorMarker)null);
      PACKAGES = new DescriptorKindFilter(var4, (List)null, 2, (DefaultConstructorMarker)null);
      FUNCTIONS = new DescriptorKindFilter(var0, (List)null, 2, (DefaultConstructorMarker)null);
      VARIABLES = new DescriptorKindFilter(var1, (List)null, 2, (DefaultConstructorMarker)null);
      VALUES = new DescriptorKindFilter(var3, (List)null, 2, (DefaultConstructorMarker)null);
      Field[] var16 = var11.getFields();
      Intrinsics.checkNotNullExpressionValue(var16, "T::class.java.fields");
      Object[] var13 = (Object[])var16;
      Collection var17 = (Collection)(new ArrayList());
      var1 = var13.length;

      Object var12;
      for(var0 = 0; var0 < var1; ++var0) {
         var12 = var13[var0];
         if (Modifier.isStatic(((Field)var12).getModifiers())) {
            var17.add(var12);
         }
      }

      Iterable var18 = (Iterable)((List)var17);
      Collection var24 = (Collection)(new ArrayList());
      Iterator var29 = var18.iterator();

      Object var20;
      String var26;
      Companion.MaskToName var28;
      while(var29.hasNext()) {
         Field var14 = (Field)var29.next();
         var20 = var14.get((Object)null);
         DescriptorKindFilter var21;
         if (var20 instanceof DescriptorKindFilter) {
            var21 = (DescriptorKindFilter)var20;
         } else {
            var21 = null;
         }

         if (var21 != null) {
            var0 = var21.kindMask;
            var26 = var14.getName();
            Intrinsics.checkNotNullExpressionValue(var26, "field.name");
            var28 = new Companion.MaskToName(var0, var26);
         } else {
            var28 = null;
         }

         if (var28 != null) {
            var24.add(var28);
         }
      }

      DEBUG_PREDEFINED_FILTERS_MASK_NAMES = (List)var24;
      var16 = var11.getFields();
      Intrinsics.checkNotNullExpressionValue(var16, "T::class.java.fields");
      Object[] var19 = (Object[])var16;
      var17 = (Collection)(new ArrayList());
      var1 = var19.length;

      for(var0 = 0; var0 < var1; ++var0) {
         var12 = var19[var0];
         if (Modifier.isStatic(((Field)var12).getModifiers())) {
            var17.add(var12);
         }
      }

      Iterable var22 = (Iterable)((List)var17);
      var17 = (Collection)(new ArrayList());
      Iterator var27 = var22.iterator();

      while(var27.hasNext()) {
         Object var23 = var27.next();
         if (Intrinsics.areEqual(((Field)var23).getType(), Integer.TYPE)) {
            var17.add(var23);
         }
      }

      var18 = (Iterable)((List)var17);
      Collection var25 = (Collection)(new ArrayList());
      var27 = var18.iterator();

      while(var27.hasNext()) {
         Field var30 = (Field)var27.next();
         var20 = var30.get((Object)null);
         Intrinsics.checkNotNull(var20, "null cannot be cast to non-null type kotlin.Int");
         var1 = (Integer)var20;
         boolean var15;
         if (var1 == (-var1 & var1)) {
            var15 = true;
         } else {
            var15 = false;
         }

         if (var15) {
            var26 = var30.getName();
            Intrinsics.checkNotNullExpressionValue(var26, "field.name");
            var28 = new Companion.MaskToName(var1, var26);
         } else {
            var28 = null;
         }

         if (var28 != null) {
            var25.add(var28);
         }
      }

      DEBUG_MASK_BIT_NAMES = (List)var25;
   }

   public DescriptorKindFilter(int var1, List<? extends DescriptorKindExclude> var2) {
      Intrinsics.checkNotNullParameter(var2, "excludes");
      super();
      this.excludes = var2;

      for(Iterator var3 = ((Iterable)var2).iterator(); var3.hasNext(); var1 &= ~((DescriptorKindExclude)var3.next()).getFullyExcludedDescriptorKinds()) {
      }

      this.kindMask = var1;
   }

   // $FF: synthetic method
   public DescriptorKindFilter(int var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = CollectionsKt.emptyList();
      }

      this(var1, var2);
   }

   public final boolean acceptsKinds(int var1) {
      boolean var2;
      if ((var1 & this.kindMask) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         Class var3 = this.getClass();
         Class var2;
         if (var1 != null) {
            var2 = var1.getClass();
         } else {
            var2 = null;
         }

         if (!Intrinsics.areEqual(var3, var2)) {
            return false;
         } else {
            Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
            DescriptorKindFilter var4 = (DescriptorKindFilter)var1;
            if (!Intrinsics.areEqual(this.excludes, var4.excludes)) {
               return false;
            } else {
               return this.kindMask == var4.kindMask;
            }
         }
      }
   }

   public final List<DescriptorKindExclude> getExcludes() {
      return this.excludes;
   }

   public final int getKindMask() {
      return this.kindMask;
   }

   public int hashCode() {
      return this.excludes.hashCode() * 31 + this.kindMask;
   }

   public final DescriptorKindFilter restrictedToKindsOrNull(int var1) {
      var1 &= this.kindMask;
      return var1 == 0 ? null : new DescriptorKindFilter(var1, this.excludes);
   }

   public String toString() {
      Iterator var3 = ((Iterable)DEBUG_PREDEFINED_FILTERS_MASK_NAMES).iterator();

      boolean var1;
      Object var2;
      do {
         if (!var3.hasNext()) {
            var2 = null;
            break;
         }

         var2 = var3.next();
         if (((Companion.MaskToName)var2).getMask() == this.kindMask) {
            var1 = true;
         } else {
            var1 = false;
         }
      } while(!var1);

      Companion.MaskToName var5 = (Companion.MaskToName)var2;
      String var6;
      if (var5 != null) {
         var6 = var5.getName();
      } else {
         var6 = null;
      }

      String var7 = var6;
      if (var6 == null) {
         Iterable var9 = (Iterable)DEBUG_MASK_BIT_NAMES;
         Collection var8 = (Collection)(new ArrayList());
         Iterator var4 = var9.iterator();

         while(var4.hasNext()) {
            var5 = (Companion.MaskToName)var4.next();
            if (this.acceptsKinds(var5.getMask())) {
               var6 = var5.getName();
            } else {
               var6 = null;
            }

            if (var6 != null) {
               var8.add(var6);
            }
         }

         var7 = CollectionsKt.joinToString$default((Iterable)((List)var8), (CharSequence)" | ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      }

      StringBuilder var10 = new StringBuilder();
      var10.append("DescriptorKindFilter(");
      var10.append(var7);
      var10.append(", ");
      var10.append(this.excludes);
      var10.append(')');
      return var10.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final int nextMask() {
         int var1 = DescriptorKindFilter.nextMaskValue;
         Companion var2 = DescriptorKindFilter.Companion;
         DescriptorKindFilter.nextMaskValue = DescriptorKindFilter.nextMaskValue << 1;
         return var1;
      }

      public final int getALL_KINDS_MASK() {
         return DescriptorKindFilter.ALL_KINDS_MASK;
      }

      public final int getCLASSIFIERS_MASK() {
         return DescriptorKindFilter.CLASSIFIERS_MASK;
      }

      public final int getFUNCTIONS_MASK() {
         return DescriptorKindFilter.FUNCTIONS_MASK;
      }

      public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
         return DescriptorKindFilter.NON_SINGLETON_CLASSIFIERS_MASK;
      }

      public final int getPACKAGES_MASK() {
         return DescriptorKindFilter.PACKAGES_MASK;
      }

      public final int getSINGLETON_CLASSIFIERS_MASK() {
         return DescriptorKindFilter.SINGLETON_CLASSIFIERS_MASK;
      }

      public final int getTYPE_ALIASES_MASK() {
         return DescriptorKindFilter.TYPE_ALIASES_MASK;
      }

      public final int getVARIABLES_MASK() {
         return DescriptorKindFilter.VARIABLES_MASK;
      }

      private static final class MaskToName {
         private final int mask;
         private final String name;

         public MaskToName(int var1, String var2) {
            Intrinsics.checkNotNullParameter(var2, "name");
            super();
            this.mask = var1;
            this.name = var2;
         }

         public final int getMask() {
            return this.mask;
         }

         public final String getName() {
            return this.name;
         }
      }
   }
}
