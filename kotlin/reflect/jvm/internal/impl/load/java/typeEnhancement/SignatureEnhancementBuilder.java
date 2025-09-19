package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

final class SignatureEnhancementBuilder {
   private final Map<String, PredefinedFunctionEnhancementInfo> signatures = (Map)(new LinkedHashMap());

   public SignatureEnhancementBuilder() {
   }

   public final Map<String, PredefinedFunctionEnhancementInfo> build() {
      return this.signatures;
   }

   public final class ClassEnhancementBuilder {
      private final String className;
      final SignatureEnhancementBuilder this$0;

      public ClassEnhancementBuilder(SignatureEnhancementBuilder var1, String var2) {
         Intrinsics.checkNotNullParameter(var2, "className");
         this.this$0 = var1;
         super();
         this.className = var2;
      }

      public final void function(String var1, Function1<? super FunctionEnhancementBuilder, Unit> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "block");
         Map var3 = this.this$0.signatures;
         FunctionEnhancementBuilder var4 = new FunctionEnhancementBuilder(this, var1);
         var2.invoke(var4);
         Pair var5 = var4.build();
         var3.put(var5.getFirst(), var5.getSecond());
      }

      public final String getClassName() {
         return this.className;
      }

      public final class FunctionEnhancementBuilder {
         private final String functionName;
         private final List<Pair<String, TypeEnhancementInfo>> parameters;
         private Pair<String, TypeEnhancementInfo> returnType;
         final ClassEnhancementBuilder this$0;

         public FunctionEnhancementBuilder(ClassEnhancementBuilder var1, String var2) {
            Intrinsics.checkNotNullParameter(var2, "functionName");
            this.this$0 = var1;
            super();
            this.functionName = var2;
            this.parameters = (List)(new ArrayList());
            this.returnType = TuplesKt.to("V", (Object)null);
         }

         public final Pair<String, PredefinedFunctionEnhancementInfo> build() {
            SignatureBuildingComponents var2 = SignatureBuildingComponents.INSTANCE;
            String var4 = this.this$0.getClassName();
            String var3 = this.functionName;
            Iterable var5 = (Iterable)this.parameters;
            Collection var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
            Iterator var10 = var5.iterator();

            while(var10.hasNext()) {
               var1.add((String)((Pair)var10.next()).getFirst());
            }

            var3 = var2.signature(var4, var2.jvmDescriptor(var3, (List)var1, (String)this.returnType.getFirst()));
            TypeEnhancementInfo var6 = (TypeEnhancementInfo)this.returnType.getSecond();
            Iterable var8 = (Iterable)this.parameters;
            Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
            Iterator var9 = var8.iterator();

            while(var9.hasNext()) {
               var7.add((TypeEnhancementInfo)((Pair)var9.next()).getSecond());
            }

            return TuplesKt.to(var3, new PredefinedFunctionEnhancementInfo(var6, (List)var7));
         }

         public final void parameter(String var1, JavaTypeQualifiers... var2) {
            Intrinsics.checkNotNullParameter(var1, "type");
            Intrinsics.checkNotNullParameter(var2, "qualifiers");
            Collection var4 = (Collection)this.parameters;
            boolean var3;
            if (var2.length == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            TypeEnhancementInfo var7;
            if (var3) {
               var7 = null;
            } else {
               Iterable var5 = ArraysKt.withIndex(var2);
               Map var8 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var5, 10)), 16)));
               Iterator var6 = var5.iterator();

               while(var6.hasNext()) {
                  IndexedValue var9 = (IndexedValue)var6.next();
                  var8.put(var9.getIndex(), (JavaTypeQualifiers)var9.getValue());
               }

               var7 = new TypeEnhancementInfo(var8);
            }

            var4.add(TuplesKt.to(var1, var7));
         }

         public final void returns(String var1, JavaTypeQualifiers... var2) {
            Intrinsics.checkNotNullParameter(var1, "type");
            Intrinsics.checkNotNullParameter(var2, "qualifiers");
            Iterable var3 = ArraysKt.withIndex(var2);
            Map var5 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var3, 10)), 16)));
            Iterator var4 = var3.iterator();

            while(var4.hasNext()) {
               IndexedValue var6 = (IndexedValue)var4.next();
               var5.put(var6.getIndex(), (JavaTypeQualifiers)var6.getValue());
            }

            this.returnType = TuplesKt.to(var1, new TypeEnhancementInfo(var5));
         }

         public final void returns(JvmPrimitiveType var1) {
            Intrinsics.checkNotNullParameter(var1, "type");
            String var2 = var1.getDesc();
            Intrinsics.checkNotNullExpressionValue(var2, "type.desc");
            this.returnType = TuplesKt.to(var2, (Object)null);
         }
      }
   }
}
