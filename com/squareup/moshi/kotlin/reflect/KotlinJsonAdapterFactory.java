package com.squareup.moshi.kotlin.reflect;

import com.squareup.moshi.Json;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.reflect.jvm.KCallablesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;

@Metadata(
   bv = {1, 0, 2},
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"},
   d2 = {"Lcom/squareup/moshi/kotlin/reflect/KotlinJsonAdapterFactory;", "Lcom/squareup/moshi/JsonAdapter$Factory;", "()V", "create", "Lcom/squareup/moshi/JsonAdapter;", "type", "Ljava/lang/reflect/Type;", "annotations", "", "", "moshi", "Lcom/squareup/moshi/Moshi;", "moshi-kotlin"},
   k = 1,
   mv = {1, 1, 11}
)
public final class KotlinJsonAdapterFactory implements JsonAdapter.Factory {
   public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
      Intrinsics.checkParameterIsNotNull(var1, "type");
      Intrinsics.checkParameterIsNotNull(var2, "annotations");
      Intrinsics.checkParameterIsNotNull(var3, "moshi");
      if (!var2.isEmpty()) {
         return null;
      } else {
         Class var9 = Types.getRawType(var1);
         Intrinsics.checkExpressionValueIsNotNull(var9, "rawType");
         if (var9.isInterface()) {
            return null;
         } else if (var9.isEnum()) {
            return null;
         } else if (!var9.isAnnotationPresent(KotlinJsonAdapterKt.access$getKOTLIN_METADATA$p())) {
            return null;
         } else if (Util.isPlatformType(var9)) {
            return null;
         } else {
            label184: {
               JsonAdapter var18;
               try {
                  var18 = Util.generatedAdapter(var3, var1, var9);
               } catch (RuntimeException var15) {
                  if (var15.getCause() instanceof ClassNotFoundException) {
                     break label184;
                  }

                  throw (Throwable)var15;
               }

               if (var18 != null) {
                  return var18;
               }
            }

            StringBuilder var16;
            if (var9.isLocalClass()) {
               var16 = new StringBuilder();
               var16.append("Cannot serialize local class or object expression ");
               var16.append(var9.getName());
               throw (Throwable)(new IllegalArgumentException(var16.toString()));
            } else {
               KClass var20 = JvmClassMappingKt.getKotlinClass(var9);
               if (var20.isAbstract()) {
                  var16 = new StringBuilder();
                  var16.append("Cannot serialize abstract class ");
                  var16.append(var9.getName());
                  throw (Throwable)(new IllegalArgumentException(var16.toString()));
               } else if (var20.isInner()) {
                  var16 = new StringBuilder();
                  var16.append("Cannot serialize inner class ");
                  var16.append(var9.getName());
                  throw (Throwable)(new IllegalArgumentException(var16.toString()));
               } else if (var20.getObjectInstance() != null) {
                  var16 = new StringBuilder();
                  var16.append("Cannot serialize object declaration ");
                  var16.append(var9.getName());
                  throw (Throwable)(new IllegalArgumentException(var16.toString()));
               } else {
                  KFunction var8 = KClasses.getPrimaryConstructor(var20);
                  if (var8 == null) {
                     return null;
                  } else {
                     Iterable var5 = (Iterable)var8.getParameters();
                     Map var11 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var5, 10)), 16)));
                     Iterator var32 = var5.iterator();

                     while(var32.hasNext()) {
                        Object var6 = var32.next();
                        var11.put(((KParameter)var6).getName(), var6);
                     }

                     KCallablesJvm.setAccessible((KCallable)var8, true);
                     LinkedHashMap var10 = new LinkedHashMap();
                     Iterator var14 = KClasses.getMemberProperties(var20).iterator();

                     List var29;
                     while(var14.hasNext()) {
                        KProperty1 var13 = (KProperty1)var14.next();
                        KParameter var12 = (KParameter)var11.get(var13.getName());
                        Field var22 = ReflectJvmMapping.getJavaField((KProperty)var13);
                        int var4;
                        if (var22 != null) {
                           var4 = var22.getModifiers();
                        } else {
                           var4 = 0;
                        }

                        if (Modifier.isTransient(var4)) {
                           if (var12 != null && !var12.isOptional()) {
                              var16 = new StringBuilder();
                              var16.append("No default value for transient constructor ");
                              var16.append(var12);
                              throw (Throwable)(new IllegalArgumentException(var16.toString()));
                           }
                        } else {
                           if (var12 != null && Intrinsics.areEqual(var12.getType(), var13.getReturnType()) ^ true) {
                              var16 = new StringBuilder();
                              var16.append('\'');
                              var16.append(var13.getName());
                              var16.append("' has a constructor parameter of type ");
                              var16.append(var12.getType());
                              var16.append(" but a property of type ");
                              var16.append(var13.getReturnType());
                              var16.append('.');
                              throw (Throwable)(new IllegalArgumentException(var16.toString()));
                           }

                           if (var13 instanceof KMutableProperty1 || var12 != null) {
                              KCallablesJvm.setAccessible((KCallable)var13, true);
                              List var34 = var13.getAnnotations();
                              var32 = ((Iterable)((KAnnotatedElement)var13).getAnnotations()).iterator();

                              Object var26;
                              do {
                                 if (!var32.hasNext()) {
                                    var26 = null;
                                    break;
                                 }

                                 var26 = var32.next();
                              } while(!((Annotation)var26 instanceof Json));

                              Json var7 = (Json)var26;
                              var29 = var34;
                              Json var33 = var7;
                              if (var12 != null) {
                                 var34 = CollectionsKt.plus((Collection)var34, (Iterable)var12.getAnnotations());
                                 var29 = var34;
                                 var33 = var7;
                                 if (var7 == null) {
                                    var32 = ((Iterable)((KAnnotatedElement)var12).getAnnotations()).iterator();

                                    do {
                                       if (!var32.hasNext()) {
                                          var26 = null;
                                          break;
                                       }

                                       var26 = var32.next();
                                    } while(!((Annotation)var26 instanceof Json));

                                    var33 = (Json)var26;
                                    var29 = var34;
                                 }
                              }

                              String var43;
                              label152: {
                                 if (var33 != null) {
                                    var43 = var33.name();
                                    if (var43 != null) {
                                       break label152;
                                    }
                                 }

                                 var43 = var13.getName();
                              }

                              Type var36 = Util.resolve(var1, var9, ReflectJvmMapping.getJavaType(var13.getReturnType()));
                              Collection var35 = (Collection)var29;
                              if (var35 == null) {
                                 throw new TypeCastException("null cannot be cast to non-null type java.util.Collection<T>");
                              }

                              Object[] var37 = var35.toArray(new Annotation[0]);
                              if (var37 == null) {
                                 throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                              }

                              JsonAdapter var38 = var3.adapter(var36, Util.jsonAnnotations((Annotation[])var37), var13.getName());
                              Map var39 = (Map)var10;
                              String var40 = var13.getName();
                              Intrinsics.checkExpressionValueIsNotNull(var38, "adapter");
                              if (var13 == null) {
                                 throw new TypeCastException("null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Any, kotlin.Any?>");
                              }

                              var39.put(var40, new KotlinJsonAdapter.Binding(var43, var38, var13, var12));
                           }
                        }
                     }

                     ArrayList var41 = new ArrayList();
                     Iterator var24 = var8.getParameters().iterator();

                     while(var24.hasNext()) {
                        KParameter var17 = (KParameter)var24.next();
                        Map var45 = (Map)var10;
                        String var42 = var17.getName();
                        KotlinJsonAdapter.Binding var46 = (KotlinJsonAdapter.Binding)TypeIntrinsics.asMutableMap(var45).remove(var42);
                        if (var46 == null && !var17.isOptional()) {
                           StringBuilder var44 = new StringBuilder();
                           var44.append("No property for required constructor ");
                           var44.append(var17);
                           throw (Throwable)(new IllegalArgumentException(var44.toString()));
                        }

                        ((Collection)var41).add(var46);
                     }

                     Collection var19 = (Collection)var41;
                     Collection var27 = var10.values();
                     Intrinsics.checkExpressionValueIsNotNull(var27, "bindingsByName.values");
                     CollectionsKt.addAll(var19, (Iterable)var27);
                     Iterable var21 = (Iterable)var41;
                     var27 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var21, 10)));

                     String var25;
                     for(var32 = var21.iterator(); var32.hasNext(); var27.add(var25)) {
                        KotlinJsonAdapter.Binding var23 = (KotlinJsonAdapter.Binding)var32.next();
                        if (var23 != null) {
                           var25 = var23.getName();
                           if (var25 != null) {
                              continue;
                           }
                        }

                        var25 = "\u0000";
                     }

                     Object[] var28 = ((Collection)((List)var27)).toArray(new String[0]);
                     if (var28 != null) {
                        String[] var30 = (String[])var28;
                        JsonReader.Options var31 = JsonReader.Options.of((String[])Arrays.copyOf(var30, var30.length));
                        var29 = (List)var41;
                        Intrinsics.checkExpressionValueIsNotNull(var31, "options");
                        return (new KotlinJsonAdapter(var8, var29, var31)).nullSafe();
                     } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                     }
                  }
               }
            }
         }
      }
   }
}
