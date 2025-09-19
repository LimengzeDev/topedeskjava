package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public enum KotlinTarget {
   private static final KotlinTarget[] $VALUES = $values();
   private static final Set<KotlinTarget> ALL_TARGET_SET;
   ANNOTATION_CLASS("annotation class", false, 2, (DefaultConstructorMarker)null);

   private static final List<KotlinTarget> ANNOTATION_CLASS_LIST;
   ANONYMOUS_FUNCTION("anonymous function", false),
   BACKING_FIELD("backing field", false, 2, (DefaultConstructorMarker)null),
   CLASS("class", false, 2, (DefaultConstructorMarker)null);

   private static final List<KotlinTarget> CLASS_LIST;
   CLASS_ONLY("class", false),
   COMPANION_OBJECT("companion object", false);

   private static final List<KotlinTarget> COMPANION_OBJECT_LIST;
   CONSTRUCTOR("constructor", false, 2, (DefaultConstructorMarker)null);

   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Set<KotlinTarget> DEFAULT_TARGET_SET;
   DESTRUCTURING_DECLARATION("destructuring declaration", false),
   ENUM_CLASS("enum class", false),
   ENUM_ENTRY("enum entry", false);

   private static final List<KotlinTarget> ENUM_ENTRY_LIST;
   private static final List<KotlinTarget> ENUM_LIST;
   EXPRESSION("expression", false),
   FIELD("field", false, 2, (DefaultConstructorMarker)null),
   FILE("file", false);

   private static final List<KotlinTarget> FILE_LIST;
   FUNCTION("function", false, 2, (DefaultConstructorMarker)null);

   private static final List<KotlinTarget> FUNCTION_LIST;
   INITIALIZER("initializer", false),
   INTERFACE("interface", false);

   private static final List<KotlinTarget> INTERFACE_LIST;
   LAMBDA_EXPRESSION("lambda expression", false),
   LOCAL_CLASS("local class", false);

   private static final List<KotlinTarget> LOCAL_CLASS_LIST;
   LOCAL_FUNCTION("local function", false),
   LOCAL_VARIABLE("local variable", false, 2, (DefaultConstructorMarker)null),
   MEMBER_FUNCTION("member function", false),
   MEMBER_PROPERTY("member property", false),
   MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
   MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
   MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
   OBJECT("object", false);

   private static final List<KotlinTarget> OBJECT_LIST;
   OBJECT_LITERAL("object literal", false),
   PROPERTY("property", false, 2, (DefaultConstructorMarker)null),
   PROPERTY_GETTER("getter", false, 2, (DefaultConstructorMarker)null);

   private static final List<KotlinTarget> PROPERTY_GETTER_LIST;
   PROPERTY_PARAMETER("property constructor parameter", false),
   PROPERTY_SETTER("setter", false, 2, (DefaultConstructorMarker)null);

   private static final List<KotlinTarget> PROPERTY_SETTER_LIST;
   STAR_PROJECTION("star projection", false),
   TOP_LEVEL_FUNCTION("top level function", false),
   TOP_LEVEL_PROPERTY("top level property", false),
   TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
   TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
   TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
   TYPE("type usage", false),
   TYPEALIAS("typealias", false),
   TYPE_PARAMETER("type parameter", false),
   TYPE_PROJECTION("type projection", false);

   private static final Map<AnnotationUseSiteTarget, KotlinTarget> USE_SITE_MAPPING;
   VALUE_PARAMETER("value parameter", false, 2, (DefaultConstructorMarker)null);

   private static final HashMap<String, KotlinTarget> map = new HashMap();
   private final String description;
   private final boolean isDefault;

   // $FF: synthetic method
   private static final KotlinTarget[] $values() {
      return new KotlinTarget[]{CLASS, ANNOTATION_CLASS, TYPE_PARAMETER, PROPERTY, FIELD, LOCAL_VARIABLE, VALUE_PARAMETER, CONSTRUCTOR, FUNCTION, PROPERTY_GETTER, PROPERTY_SETTER, TYPE, EXPRESSION, FILE, TYPEALIAS, TYPE_PROJECTION, STAR_PROJECTION, PROPERTY_PARAMETER, CLASS_ONLY, OBJECT, COMPANION_OBJECT, INTERFACE, ENUM_CLASS, ENUM_ENTRY, LOCAL_CLASS, LOCAL_FUNCTION, MEMBER_FUNCTION, TOP_LEVEL_FUNCTION, MEMBER_PROPERTY, MEMBER_PROPERTY_WITH_BACKING_FIELD, MEMBER_PROPERTY_WITH_DELEGATE, MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, TOP_LEVEL_PROPERTY, TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD, TOP_LEVEL_PROPERTY_WITH_DELEGATE, TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, BACKING_FIELD, INITIALIZER, DESTRUCTURING_DECLARATION, LAMBDA_EXPRESSION, ANONYMOUS_FUNCTION, OBJECT_LITERAL};
   }

   static {
      KotlinTarget[] var3 = values();
      int var1 = var3.length;

      int var0;
      KotlinTarget var2;
      for(var0 = 0; var0 < var1; ++var0) {
         var2 = var3[var0];
         ((Map)map).put(var2.name(), var2);
      }

      KotlinTarget[] var4 = values();
      Collection var9 = (Collection)(new ArrayList());
      var1 = var4.length;

      KotlinTarget var10;
      for(var0 = 0; var0 < var1; ++var0) {
         var10 = var4[var0];
         if (var10.isDefault) {
            var9.add(var10);
         }
      }

      DEFAULT_TARGET_SET = CollectionsKt.toSet((Iterable)((List)var9));
      ALL_TARGET_SET = ArraysKt.toSet(values());
      var10 = ANNOTATION_CLASS;
      var2 = CLASS;
      ANNOTATION_CLASS_LIST = CollectionsKt.listOf(new KotlinTarget[]{var10, var2});
      LOCAL_CLASS_LIST = CollectionsKt.listOf(new KotlinTarget[]{LOCAL_CLASS, var2});
      CLASS_LIST = CollectionsKt.listOf(new KotlinTarget[]{CLASS_ONLY, var2});
      var10 = COMPANION_OBJECT;
      KotlinTarget var11 = OBJECT;
      COMPANION_OBJECT_LIST = CollectionsKt.listOf(new KotlinTarget[]{var10, var11, var2});
      OBJECT_LIST = CollectionsKt.listOf(new KotlinTarget[]{var11, var2});
      INTERFACE_LIST = CollectionsKt.listOf(new KotlinTarget[]{INTERFACE, var2});
      ENUM_LIST = CollectionsKt.listOf(new KotlinTarget[]{ENUM_CLASS, var2});
      var11 = ENUM_ENTRY;
      var10 = PROPERTY;
      var2 = FIELD;
      ENUM_ENTRY_LIST = CollectionsKt.listOf(new KotlinTarget[]{var11, var10, var2});
      var11 = PROPERTY_SETTER;
      PROPERTY_SETTER_LIST = CollectionsKt.listOf(var11);
      KotlinTarget var6 = PROPERTY_GETTER;
      PROPERTY_GETTER_LIST = CollectionsKt.listOf(var6);
      FUNCTION_LIST = CollectionsKt.listOf(FUNCTION);
      KotlinTarget var8 = FILE;
      FILE_LIST = CollectionsKt.listOf(var8);
      AnnotationUseSiteTarget var7 = AnnotationUseSiteTarget.CONSTRUCTOR_PARAMETER;
      KotlinTarget var5 = VALUE_PARAMETER;
      USE_SITE_MAPPING = MapsKt.mapOf(new Pair[]{TuplesKt.to(var7, var5), TuplesKt.to(AnnotationUseSiteTarget.FIELD, var2), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY, var10), TuplesKt.to(AnnotationUseSiteTarget.FILE, var8), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_GETTER, var6), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_SETTER, var11), TuplesKt.to(AnnotationUseSiteTarget.RECEIVER, var5), TuplesKt.to(AnnotationUseSiteTarget.SETTER_PARAMETER, var5), TuplesKt.to(AnnotationUseSiteTarget.PROPERTY_DELEGATE_FIELD, var2)});
   }

   private KotlinTarget(String var3, boolean var4) {
      this.description = var3;
      this.isDefault = var4;
   }

   // $FF: synthetic method
   KotlinTarget(String var3, boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var4 = true;
      }

      this(var3, var4);
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
