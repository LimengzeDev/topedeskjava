package kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0002 !B?\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006¢\u0006\u0002\u0010\u000eJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0016¢\u0006\u0002\u0010\u001fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\""},
   d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller;", "Lkotlin/reflect/jvm/internal/calls/Caller;", "", "jClass", "Ljava/lang/Class;", "parameterNames", "", "", "callMode", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "origin", "Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "methods", "Ljava/lang/reflect/Method;", "(Ljava/lang/Class;Ljava/util/List;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;Ljava/util/List;)V", "defaultValues", "", "erasedParameterTypes", "member", "getMember", "()Ljava/lang/Void;", "parameterTypes", "Ljava/lang/reflect/Type;", "getParameterTypes", "()Ljava/util/List;", "returnType", "getReturnType", "()Ljava/lang/reflect/Type;", "call", "args", "", "([Ljava/lang/Object;)Ljava/lang/Object;", "CallMode", "Origin", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AnnotationConstructorCaller implements Caller {
   private final CallMode callMode;
   private final List<Object> defaultValues;
   private final List<Class<?>> erasedParameterTypes;
   private final Class<?> jClass;
   private final List<Method> methods;
   private final List<String> parameterNames;
   private final List<Type> parameterTypes;

   public AnnotationConstructorCaller(Class<?> var1, List<String> var2, CallMode var3, Origin var4, List<Method> var5) {
      Intrinsics.checkNotNullParameter(var1, "jClass");
      Intrinsics.checkNotNullParameter(var2, "parameterNames");
      Intrinsics.checkNotNullParameter(var3, "callMode");
      Intrinsics.checkNotNullParameter(var4, "origin");
      Intrinsics.checkNotNullParameter(var5, "methods");
      super();
      this.jClass = var1;
      this.parameterNames = var2;
      this.callMode = var3;
      this.methods = var5;
      Iterable var8 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
      Iterator var9 = var8.iterator();

      while(var9.hasNext()) {
         var6.add(((Method)var9.next()).getGenericReturnType());
      }

      this.parameterTypes = (List)var6;
      Iterable var7 = (Iterable)this.methods;
      Collection var11 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));

      for(Iterator var12 = var7.iterator(); var12.hasNext(); var11.add(var1)) {
         Class var10 = ((Method)var12.next()).getReturnType();
         Intrinsics.checkNotNullExpressionValue(var10, "it");
         var1 = ReflectClassUtilKt.getWrapperByPrimitive(var10);
         if (var1 == null) {
            var1 = var10;
         }
      }

      this.erasedParameterTypes = (List)var11;
      var8 = (Iterable)this.methods;
      var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
      var9 = var8.iterator();

      while(var9.hasNext()) {
         var6.add(((Method)var9.next()).getDefaultValue());
      }

      this.defaultValues = (List)var6;
      if (this.callMode == AnnotationConstructorCaller.CallMode.POSITIONAL_CALL && var4 == AnnotationConstructorCaller.Origin.JAVA && ((Collection)CollectionsKt.minus((Iterable)this.parameterNames, "value")).isEmpty() ^ true) {
         throw new UnsupportedOperationException("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
      }
   }

   // $FF: synthetic method
   public AnnotationConstructorCaller(Class var1, List var2, CallMode var3, Origin var4, List var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 16) != 0) {
         Iterable var9 = (Iterable)var2;
         Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
         Iterator var10 = var9.iterator();

         while(var10.hasNext()) {
            var8.add(var1.getDeclaredMethod((String)var10.next()));
         }

         var5 = (List)var8;
      }

      this(var1, var2, var3, var4, var5);
   }

   public Object call(Object[] var1) {
      Intrinsics.checkNotNullParameter(var1, "args");
      this.checkArguments(var1);
      Collection var6 = (Collection)(new ArrayList(var1.length));
      int var4 = var1.length;
      int var3 = 0;

      for(int var2 = 0; var3 < var4; ++var2) {
         Object var5 = var1[var3];
         if (var5 == null && this.callMode == AnnotationConstructorCaller.CallMode.CALL_BY_NAME) {
            var5 = this.defaultValues.get(var2);
         } else {
            var5 = AnnotationConstructorCallerKt.access$transformKotlinToJvm(var5, (Class)this.erasedParameterTypes.get(var2));
         }

         if (var5 == null) {
            AnnotationConstructorCallerKt.access$throwIllegalArgumentType(var2, (String)this.parameterNames.get(var2), (Class)this.erasedParameterTypes.get(var2));
            throw null;
         }

         var6.add(var5);
         ++var3;
      }

      List var7 = (List)var6;
      return AnnotationConstructorCallerKt.createAnnotationInstance(this.jClass, MapsKt.toMap((Iterable)CollectionsKt.zip((Iterable)this.parameterNames, (Iterable)var7)), this.methods);
   }

   public void checkArguments(Object[] var1) {
      Caller.DefaultImpls.checkArguments(this, var1);
   }

   public Void getMember() {
      return null;
   }

   public List<Type> getParameterTypes() {
      return this.parameterTypes;
   }

   public Type getReturnType() {
      return (Type)this.jClass;
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$CallMode;", "", "(Ljava/lang/String;I)V", "CALL_BY_NAME", "POSITIONAL_CALL", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum CallMode {
      private static final CallMode[] $VALUES = $values();
      CALL_BY_NAME,
      POSITIONAL_CALL;

      // $FF: synthetic method
      private static final CallMode[] $values() {
         return new CallMode[]{CALL_BY_NAME, POSITIONAL_CALL};
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"},
      d2 = {"Lkotlin/reflect/jvm/internal/calls/AnnotationConstructorCaller$Origin;", "", "(Ljava/lang/String;I)V", "JAVA", "KOTLIN", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum Origin {
      private static final Origin[] $VALUES = $values();
      JAVA,
      KOTLIN;

      // $FF: synthetic method
      private static final Origin[] $values() {
         return new Origin[]{JAVA, KOTLIN};
      }
   }
}
