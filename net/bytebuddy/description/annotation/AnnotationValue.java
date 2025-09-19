package net.bytebuddy.description.annotation;

import java.lang.annotation.Annotation;
import java.lang.annotation.AnnotationTypeMismatchException;
import java.lang.annotation.IncompleteAnnotationException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface AnnotationValue<T, S> {
   @AlwaysNull
   AnnotationValue<?, ?> UNDEFINED;

   AnnotationValue<T, S> filter(MethodDescription.InDefinedShape var1);

   AnnotationValue<T, S> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2);

   Sort getSort();

   State getState();

   Loaded<S> load(@MaybeNull ClassLoader var1);

   T resolve();

   <W> W resolve(Class<? extends W> var1);

   public abstract static class AbstractBase<U, V> implements AnnotationValue<U, V> {
      public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1) {
         return this.filter(var1, var1.getReturnType());
      }

      public <W> W resolve(Class<? extends W> var1) {
         return var1.cast(this.resolve());
      }
   }

   public static class ForAnnotationDescription<U extends Annotation> extends AbstractBase<AnnotationDescription, U> {
      private final AnnotationDescription annotationDescription;

      public ForAnnotationDescription(AnnotationDescription var1) {
         this.annotationDescription = var1;
      }

      public static <V extends Annotation> AnnotationValue<AnnotationDescription, V> of(TypeDescription var0, Map<String, ? extends AnnotationValue<?, ?>> var1) {
         return new ForAnnotationDescription(new AnnotationDescription.Latent(var0, var1));
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2;
         if (this == var1 || var1 instanceof AnnotationValue && this.annotationDescription.equals(((AnnotationValue)var1).resolve())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public AnnotationValue<AnnotationDescription, U> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         Object var3;
         if (var2.asErasure().equals(this.annotationDescription.getAnnotationType())) {
            var3 = this;
         } else {
            String var4;
            if (var1.getReturnType().isArray()) {
               var4 = AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(AnnotationValue.Sort.ANNOTATION);
            } else {
               var4 = this.annotationDescription.toString();
            }

            var3 = new ForMismatchedType(var1, var4);
         }

         return (AnnotationValue)var3;
      }

      public Sort getSort() {
         return AnnotationValue.Sort.ANNOTATION;
      }

      public State getState() {
         return AnnotationValue.State.RESOLVED;
      }

      public int hashCode() {
         return this.annotationDescription.hashCode();
      }

      public Loaded<U> load(@MaybeNull ClassLoader var1) {
         try {
            AnnotationDescription var2 = this.annotationDescription;
            Loaded var4 = new Loaded(var2.prepare(Class.forName(var2.getAnnotationType().getName(), false, var1)).load());
            return var4;
         } catch (ClassNotFoundException var3) {
            return new ForMissingType.Loaded(this.annotationDescription.getAnnotationType().getName(), var3);
         }
      }

      public AnnotationDescription resolve() {
         return this.annotationDescription;
      }

      public String toString() {
         return this.annotationDescription.toString();
      }

      public static class Loaded<V extends Annotation> extends Loaded.AbstractBase<V> {
         private final V annotation;

         public Loaded(V var1) {
            this.annotation = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Loaded)) {
               return false;
            } else {
               Loaded var3 = (Loaded)var1;
               if (!var3.getState().isResolved() || !this.annotation.equals(var3.resolve())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public State getState() {
            return AnnotationValue.State.RESOLVED;
         }

         public int hashCode() {
            return this.annotation.hashCode();
         }

         public boolean represents(Object var1) {
            return this.annotation.equals(var1);
         }

         public V resolve() {
            return this.annotation;
         }

         public String toString() {
            return this.annotation.toString();
         }
      }
   }

   public static class ForConstant<U> extends AbstractBase<U, U> {
      private transient int hashCode;
      private final PropertyDelegate propertyDelegate;
      private final U value;

      protected ForConstant(U var1, PropertyDelegate var2) {
         this.value = var1;
         this.propertyDelegate = var2;
      }

      public static AnnotationValue<Byte, Byte> of(byte var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.BYTE);
      }

      public static AnnotationValue<Character, Character> of(char var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.CHARACTER);
      }

      public static AnnotationValue<Double, Double> of(double var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.DOUBLE);
      }

      public static AnnotationValue<Float, Float> of(float var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.FLOAT);
      }

      public static AnnotationValue<Integer, Integer> of(int var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.INTEGER);
      }

      public static AnnotationValue<Long, Long> of(long var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.LONG);
      }

      public static AnnotationValue<?, ?> of(Object var0) {
         if (var0 instanceof Boolean) {
            return of((Boolean)var0);
         } else if (var0 instanceof Byte) {
            return of((Byte)var0);
         } else if (var0 instanceof Short) {
            return of((Short)var0);
         } else if (var0 instanceof Character) {
            return of((Character)var0);
         } else if (var0 instanceof Integer) {
            return of((Integer)var0);
         } else if (var0 instanceof Long) {
            return of((Long)var0);
         } else if (var0 instanceof Float) {
            return of((Float)var0);
         } else if (var0 instanceof Double) {
            return of((Double)var0);
         } else if (var0 instanceof String) {
            return of((String)var0);
         } else if (var0 instanceof boolean[]) {
            return of((boolean[])var0);
         } else if (var0 instanceof byte[]) {
            return of((byte[])var0);
         } else if (var0 instanceof short[]) {
            return of((short[])var0);
         } else if (var0 instanceof char[]) {
            return of((char[])var0);
         } else if (var0 instanceof int[]) {
            return of((int[])var0);
         } else if (var0 instanceof long[]) {
            return of((long[])var0);
         } else if (var0 instanceof float[]) {
            return of((float[])var0);
         } else if (var0 instanceof double[]) {
            return of((double[])var0);
         } else if (var0 instanceof String[]) {
            return of((String[])var0);
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not a constant annotation value: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public static AnnotationValue<String, String> of(String var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.STRING);
      }

      public static AnnotationValue<Short, Short> of(short var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.SHORT);
      }

      public static AnnotationValue<Boolean, Boolean> of(boolean var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.BOOLEAN);
      }

      public static AnnotationValue<byte[], byte[]> of(byte... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.BYTE);
      }

      public static AnnotationValue<char[], char[]> of(char... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.CHARACTER);
      }

      public static AnnotationValue<double[], double[]> of(double... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.DOUBLE);
      }

      public static AnnotationValue<float[], float[]> of(float... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.FLOAT);
      }

      public static AnnotationValue<int[], int[]> of(int... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.INTEGER);
      }

      public static AnnotationValue<long[], long[]> of(long... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.LONG);
      }

      public static AnnotationValue<String[], String[]> of(String... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.STRING);
      }

      public static AnnotationValue<short[], short[]> of(short... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.SHORT);
      }

      public static AnnotationValue<boolean[], boolean[]> of(boolean... var0) {
         return new ForConstant(var0, AnnotationValue.ForConstant.PropertyDelegate.ForArrayType.BOOLEAN);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2;
         if (this == var1 || var1 instanceof AnnotationValue && this.propertyDelegate.equals(this.value, ((AnnotationValue)var1).resolve())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public AnnotationValue<U, U> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         if (var2.asErasure().asBoxed().represents(this.value.getClass())) {
            return this;
         } else if (this.value.getClass().isArray()) {
            return new ForMismatchedType(var1, AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(AnnotationValue.Sort.of(TypeDescription.ForLoadedType.of(this.value.getClass().getComponentType()))));
         } else {
            StringBuilder var3;
            if (this.value instanceof Enum) {
               var3 = new StringBuilder();
               var3.append(this.value.getClass().getName());
               var3.append('.');
               var3.append(((Enum)this.value).name());
               return new ForMismatchedType(var1, var3.toString());
            } else {
               var3 = new StringBuilder();
               var3.append(AnnotationValue.RenderingDispatcher.CURRENT.toTypeErrorString(this.value.getClass()));
               var3.append('[');
               var3.append(this.value);
               var3.append(']');
               return new ForMismatchedType(var1, var3.toString());
            }
         }
      }

      public Sort getSort() {
         return AnnotationValue.Sort.of(TypeDescription.ForLoadedType.of(this.value.getClass()).asUnboxed());
      }

      public State getState() {
         return AnnotationValue.State.RESOLVED;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.propertyDelegate.hashCode(this.value);
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public Loaded<U> load(@MaybeNull ClassLoader var1) {
         return new Loaded(this.value, this.propertyDelegate);
      }

      public U resolve() {
         return this.value;
      }

      public String toString() {
         return this.propertyDelegate.toString(this.value);
      }

      protected static class Loaded<V> extends Loaded.AbstractBase<V> {
         private transient int hashCode;
         private final PropertyDelegate propertyDelegate;
         private final V value;

         protected Loaded(V var1, PropertyDelegate var2) {
            this.value = var1;
            this.propertyDelegate = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Loaded)) {
               return false;
            } else {
               Loaded var3 = (Loaded)var1;
               if (!var3.getState().isResolved() || !this.propertyDelegate.equals(this.value, var3.resolve())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public State getState() {
            return AnnotationValue.State.RESOLVED;
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               var1 = this.propertyDelegate.hashCode(this.value);
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean represents(Object var1) {
            return this.propertyDelegate.equals(this.value, var1);
         }

         public V resolve() {
            return this.propertyDelegate.copy(this.value);
         }

         public String toString() {
            return this.propertyDelegate.toString(this.value);
         }
      }

      protected interface PropertyDelegate {
         <S> S copy(S var1);

         boolean equals(Object var1, Object var2);

         int hashCode(Object var1);

         String toString(Object var1);

         public static enum ForArrayType implements PropertyDelegate {
            private static final ForArrayType[] $VALUES;
            BOOLEAN,
            BYTE,
            CHARACTER,
            DOUBLE,
            FLOAT,
            INTEGER,
            LONG,
            SHORT,
            STRING;

            static {
               ForArrayType var8 = new ForArrayType("BOOLEAN", 0) {
                  protected Object doCopy(Object var1) {
                     return ((boolean[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof boolean[] && Arrays.equals((boolean[])var1, (boolean[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((boolean[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.BOOLEAN.toString(Array.getBoolean(var1, var2));
                  }
               };
               BOOLEAN = var8;
               ForArrayType var3 = new ForArrayType("BYTE", 1) {
                  protected Object doCopy(Object var1) {
                     return ((byte[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof byte[] && Arrays.equals((byte[])var1, (byte[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((byte[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.BYTE.toString(Array.getByte(var1, var2));
                  }
               };
               BYTE = var3;
               ForArrayType var6 = new ForArrayType("SHORT", 2) {
                  protected Object doCopy(Object var1) {
                     return ((short[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof short[] && Arrays.equals((short[])var1, (short[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((short[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.SHORT.toString(Array.getShort(var1, var2));
                  }
               };
               SHORT = var6;
               ForArrayType var4 = new ForArrayType("CHARACTER", 3) {
                  protected Object doCopy(Object var1) {
                     return ((char[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof char[] && Arrays.equals((char[])var1, (char[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((char[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.CHARACTER.toString(Array.getChar(var1, var2));
                  }
               };
               CHARACTER = var4;
               ForArrayType var0 = new ForArrayType("INTEGER", 4) {
                  protected Object doCopy(Object var1) {
                     return ((int[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof int[] && Arrays.equals((int[])var1, (int[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((int[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.INTEGER.toString(Array.getInt(var1, var2));
                  }
               };
               INTEGER = var0;
               ForArrayType var7 = new ForArrayType("LONG", 5) {
                  protected Object doCopy(Object var1) {
                     return ((long[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof long[] && Arrays.equals((long[])var1, (long[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((long[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.LONG.toString(Array.getLong(var1, var2));
                  }
               };
               LONG = var7;
               ForArrayType var5 = new ForArrayType("FLOAT", 6) {
                  protected Object doCopy(Object var1) {
                     return ((float[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof float[] && Arrays.equals((float[])var1, (float[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((float[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.FLOAT.toString(Array.getFloat(var1, var2));
                  }
               };
               FLOAT = var5;
               ForArrayType var2 = new ForArrayType("DOUBLE", 7) {
                  protected Object doCopy(Object var1) {
                     return ((double[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof double[] && Arrays.equals((double[])var1, (double[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((double[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.DOUBLE.toString(Array.getDouble(var1, var2));
                  }
               };
               DOUBLE = var2;
               ForArrayType var1 = new ForArrayType("STRING", 8) {
                  protected Object doCopy(Object var1) {
                     return ((String[])var1).clone();
                  }

                  public boolean equals(Object var1, Object var2) {
                     boolean var3;
                     if (var2 instanceof String[] && Arrays.equals((String[])var1, (String[])var2)) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     return var3;
                  }

                  public int hashCode(Object var1) {
                     return Arrays.hashCode((String[])var1);
                  }

                  protected String toString(Object var1, int var2) {
                     return AnnotationValue.ForConstant.PropertyDelegate.ForNonArrayType.STRING.toString(Array.get(var1, var2));
                  }
               };
               STRING = var1;
               $VALUES = new ForArrayType[]{var8, var3, var6, var4, var0, var7, var5, var2, var1};
            }

            private ForArrayType() {
            }

            // $FF: synthetic method
            ForArrayType(Object var3) {
               this();
            }

            public <S> S copy(S var1) {
               return this.doCopy(var1);
            }

            protected abstract Object doCopy(Object var1);

            public String toString(Object var1) {
               ArrayList var3 = new ArrayList(Array.getLength(var1));

               for(int var2 = 0; var2 < Array.getLength(var1); ++var2) {
                  var3.add(this.toString(var1, var2));
               }

               return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((List)var3);
            }

            protected abstract String toString(Object var1, int var2);
         }

         public static enum ForNonArrayType implements PropertyDelegate {
            private static final ForNonArrayType[] $VALUES;
            BOOLEAN,
            BYTE,
            CHARACTER,
            DOUBLE,
            FLOAT,
            INTEGER,
            LONG,
            SHORT,
            STRING;

            static {
               ForNonArrayType var4 = new ForNonArrayType("BOOLEAN", 0) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Boolean)var1);
                  }
               };
               BOOLEAN = var4;
               ForNonArrayType var5 = new ForNonArrayType("BYTE", 1) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Byte)var1);
                  }
               };
               BYTE = var5;
               ForNonArrayType var3 = new ForNonArrayType("SHORT", 2) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Short)var1);
                  }
               };
               SHORT = var3;
               ForNonArrayType var7 = new ForNonArrayType("CHARACTER", 3) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Character)var1);
                  }
               };
               CHARACTER = var7;
               ForNonArrayType var0 = new ForNonArrayType("INTEGER", 4) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Integer)var1);
                  }
               };
               INTEGER = var0;
               ForNonArrayType var2 = new ForNonArrayType("LONG", 5) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Long)var1);
                  }
               };
               LONG = var2;
               ForNonArrayType var8 = new ForNonArrayType("FLOAT", 6) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Float)var1);
                  }
               };
               FLOAT = var8;
               ForNonArrayType var1 = new ForNonArrayType("DOUBLE", 7) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((Double)var1);
                  }
               };
               DOUBLE = var1;
               ForNonArrayType var6 = new ForNonArrayType("STRING", 8) {
                  public String toString(Object var1) {
                     return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString((String)var1);
                  }
               };
               STRING = var6;
               $VALUES = new ForNonArrayType[]{var4, var5, var3, var7, var0, var2, var8, var1, var6};
            }

            private ForNonArrayType() {
            }

            // $FF: synthetic method
            ForNonArrayType(Object var3) {
               this();
            }

            public <S> S copy(S var1) {
               return var1;
            }

            public boolean equals(Object var1, Object var2) {
               return var1.equals(var2);
            }

            public int hashCode(Object var1) {
               return var1.hashCode();
            }
         }
      }
   }

   public static class ForDescriptionArray<U, V> extends AbstractBase<U, V> {
      private final TypeDescription componentType;
      private transient int hashCode;
      private final Class<?> unloadedComponentType;
      private final List<? extends AnnotationValue<?, ?>> values;

      public ForDescriptionArray(Class<?> var1, TypeDescription var2, List<? extends AnnotationValue<?, ?>> var3) {
         this.unloadedComponentType = var1;
         this.componentType = var2;
         this.values = var3;
      }

      public static <W extends Annotation> AnnotationValue<AnnotationDescription[], W[]> of(TypeDescription var0, AnnotationDescription[] var1) {
         ArrayList var5 = new ArrayList(var1.length);
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            AnnotationDescription var4 = var1[var2];
            if (!var4.getAnnotationType().equals(var0)) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var4);
               var6.append(" is not of ");
               var6.append(var0);
               throw new IllegalArgumentException(var6.toString());
            }

            var5.add(new ForAnnotationDescription(var4));
         }

         return new ForDescriptionArray(AnnotationDescription.class, var0, var5);
      }

      public static <W extends Enum<W>> AnnotationValue<EnumerationDescription[], W[]> of(TypeDescription var0, EnumerationDescription[] var1) {
         ArrayList var5 = new ArrayList(var1.length);
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            EnumerationDescription var4 = var1[var2];
            if (!var4.getEnumerationType().equals(var0)) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var4);
               var6.append(" is not of ");
               var6.append(var0);
               throw new IllegalArgumentException(var6.toString());
            }

            var5.add(AnnotationValue.ForEnumerationDescription.of(var4));
         }

         return new ForDescriptionArray(EnumerationDescription.class, var0, var5);
      }

      public static AnnotationValue<TypeDescription[], Class<?>[]> of(TypeDescription[] var0) {
         ArrayList var3 = new ArrayList(var0.length);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.add(AnnotationValue.ForTypeDescription.of(var0[var1]));
         }

         return new ForDescriptionArray(TypeDescription.class, TypeDescription.ForLoadedType.of(Class.class), var3);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof AnnotationValue)) {
            return false;
         } else {
            var1 = ((AnnotationValue)var1).resolve();
            if (!var1.getClass().isArray()) {
               return false;
            } else if (this.values.size() != Array.getLength(var1)) {
               return false;
            } else {
               Iterator var3 = this.values.iterator();

               for(int var2 = 0; var2 < this.values.size(); ++var2) {
                  if (!((AnnotationValue)var3.next()).resolve().equals(Array.get(var1, var2))) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         if (var2.isArray() && var2.getComponentType().asErasure().equals(this.componentType)) {
            Iterator var3 = this.values.iterator();

            AnnotationValue var4;
            do {
               if (!var3.hasNext()) {
                  return this;
               }

               var4 = ((AnnotationValue)var3.next()).filter(var1, var2.getComponentType());
            } while(var4.getState() == AnnotationValue.State.RESOLVED);

            return var4;
         } else {
            return new ForMismatchedType(var1, AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(AnnotationValue.Sort.of(this.componentType)));
         }
      }

      public Sort getSort() {
         return AnnotationValue.Sort.ARRAY;
      }

      public State getState() {
         return AnnotationValue.State.RESOLVED;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            int var2 = 1;
            Iterator var3 = this.values.iterator();

            while(true) {
               var1 = var2;
               if (!var3.hasNext()) {
                  break;
               }

               var2 = var2 * 31 + ((AnnotationValue)var3.next()).hashCode();
            }
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public Loaded<V> load(@MaybeNull ClassLoader var1) {
         ArrayList var2 = new ArrayList(this.values.size());
         Iterator var3 = this.values.iterator();

         while(var3.hasNext()) {
            var2.add(((AnnotationValue)var3.next()).load(var1));
         }

         try {
            Loaded var5 = new Loaded(Class.forName(this.componentType.getName(), false, var1), var2);
            return var5;
         } catch (ClassNotFoundException var4) {
            return new ForMissingType.Loaded(this.componentType.getName(), var4);
         }
      }

      public U resolve() {
         Object var3 = Array.newInstance(this.unloadedComponentType, this.values.size());
         Iterator var2 = this.values.iterator();

         for(int var1 = 0; var2.hasNext(); ++var1) {
            Array.set(var3, var1, ((AnnotationValue)var2.next()).resolve());
         }

         return var3;
      }

      public String toString() {
         return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString(this.values);
      }

      protected static class Loaded<W> extends Loaded.AbstractBase<W> {
         private final Class<W> componentType;
         private transient int hashCode;
         private final List<Loaded<?>> values;

         protected Loaded(Class<W> var1, List<Loaded<?>> var2) {
            this.componentType = var1;
            this.values = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Loaded)) {
               return false;
            } else {
               Loaded var7 = (Loaded)var1;
               if (!var7.getState().isResolved()) {
                  return false;
               } else {
                  var1 = var7.resolve();
                  if (!(var1 instanceof Object[])) {
                     return false;
                  } else {
                     Object[] var8 = (Object[])var1;
                     if (this.values.size() != var8.length) {
                        return false;
                     } else {
                        Iterator var5 = this.values.iterator();
                        int var3 = var8.length;

                        for(int var2 = 0; var2 < var3; ++var2) {
                           Object var6 = var8[var2];
                           Loaded var4 = (Loaded)var5.next();
                           if (!var4.getState().isResolved() || !var4.resolve().equals(var6)) {
                              return false;
                           }
                        }

                        return true;
                     }
                  }
               }
            }
         }

         public State getState() {
            Iterator var1 = this.values.iterator();

            do {
               if (!var1.hasNext()) {
                  return AnnotationValue.State.RESOLVED;
               }
            } while(((Loaded)var1.next()).getState().isResolved());

            return AnnotationValue.State.UNRESOLVED;
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               int var2 = 1;
               Iterator var3 = this.values.iterator();

               while(true) {
                  var1 = var2;
                  if (!var3.hasNext()) {
                     break;
                  }

                  var2 = var2 * 31 + ((Loaded)var3.next()).hashCode();
               }
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean represents(Object var1) {
            if (!(var1 instanceof Object[])) {
               return false;
            } else if (var1.getClass().getComponentType() != this.componentType) {
               return false;
            } else {
               Object[] var6 = (Object[])var1;
               if (this.values.size() != var6.length) {
                  return false;
               } else {
                  Iterator var5 = this.values.iterator();
                  int var3 = var6.length;

                  for(int var2 = 0; var2 < var3; ++var2) {
                     Object var4 = var6[var2];
                     if (!((Loaded)var5.next()).represents(var4)) {
                        return false;
                     }
                  }

                  return true;
               }
            }
         }

         public W resolve() {
            Object var3 = Array.newInstance(this.componentType, this.values.size());
            Iterator var2 = this.values.iterator();

            for(int var1 = 0; var2.hasNext(); ++var1) {
               Array.set(var3, var1, ((Loaded)var2.next()).resolve());
            }

            return var3;
         }

         public String toString() {
            return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString(this.values);
         }
      }
   }

   public static class ForEnumerationDescription<U extends Enum<U>> extends AbstractBase<EnumerationDescription, U> {
      private final EnumerationDescription enumerationDescription;

      public ForEnumerationDescription(EnumerationDescription var1) {
         this.enumerationDescription = var1;
      }

      public static <V extends Enum<V>> AnnotationValue<EnumerationDescription, V> of(EnumerationDescription var0) {
         return new ForEnumerationDescription(var0);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2;
         if (this == var1 || var1 instanceof AnnotationValue && this.enumerationDescription.equals(((AnnotationValue)var1).resolve())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public AnnotationValue<EnumerationDescription, U> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         Object var3;
         if (var2.asErasure().equals(this.enumerationDescription.getEnumerationType())) {
            var3 = this;
         } else {
            String var4;
            if (var1.getReturnType().isArray()) {
               var4 = AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(AnnotationValue.Sort.ENUMERATION);
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append(this.enumerationDescription.getEnumerationType().getName());
               var5.append('.');
               var5.append(this.enumerationDescription.getValue());
               var4 = var5.toString();
            }

            var3 = new ForMismatchedType(var1, var4);
         }

         return (AnnotationValue)var3;
      }

      public Sort getSort() {
         return AnnotationValue.Sort.ENUMERATION;
      }

      public State getState() {
         return AnnotationValue.State.RESOLVED;
      }

      public int hashCode() {
         return this.enumerationDescription.hashCode();
      }

      public Loaded<U> load(@MaybeNull ClassLoader var1) {
         try {
            EnumerationDescription var2 = this.enumerationDescription;
            Loaded var4 = new Loaded(var2.load(Class.forName(var2.getEnumerationType().getName(), false, var1)));
            return var4;
         } catch (ClassNotFoundException var3) {
            return new ForMissingType.Loaded(this.enumerationDescription.getEnumerationType().getName(), var3);
         }
      }

      public EnumerationDescription resolve() {
         return this.enumerationDescription;
      }

      public String toString() {
         return this.enumerationDescription.toString();
      }

      public static class Loaded<V extends Enum<V>> extends Loaded.AbstractBase<V> {
         private final V enumeration;

         public Loaded(V var1) {
            this.enumeration = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Loaded)) {
               return false;
            } else {
               Loaded var3 = (Loaded)var1;
               if (!var3.getState().isResolved() || !this.enumeration.equals(var3.resolve())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public State getState() {
            return AnnotationValue.State.RESOLVED;
         }

         public int hashCode() {
            return this.enumeration.hashCode();
         }

         public boolean represents(Object var1) {
            return this.enumeration.equals(var1);
         }

         public V resolve() {
            return this.enumeration;
         }

         public String toString() {
            return this.enumeration.toString();
         }

         public static class WithIncompatibleRuntimeType extends Loaded.AbstractBase<Enum<?>> {
            private final Class<?> type;

            public WithIncompatibleRuntimeType(Class<?> var1) {
               this.type = var1;
            }

            public State getState() {
               return AnnotationValue.State.UNRESOLVED;
            }

            public boolean represents(Object var1) {
               return false;
            }

            public Enum<?> resolve() {
               StringBuilder var1 = new StringBuilder();
               var1.append("Not an enumeration type: ");
               var1.append(this.type.getName());
               throw new IncompatibleClassChangeError(var1.toString());
            }
         }
      }

      public static class WithUnknownConstant<U extends Enum<U>> extends AbstractBase<EnumerationDescription, U> {
         private final TypeDescription typeDescription;
         private final String value;

         public WithUnknownConstant(TypeDescription var1, String var2) {
            this.typeDescription = var1;
            this.value = var2;
         }

         public AnnotationValue<EnumerationDescription, U> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
            return this;
         }

         public Sort getSort() {
            return AnnotationValue.Sort.NONE;
         }

         public State getState() {
            return AnnotationValue.State.UNRESOLVED;
         }

         public Loaded<U> load(@MaybeNull ClassLoader var1) {
            try {
               Loaded var2 = new Loaded(Class.forName(this.typeDescription.getName(), false, var1), this.value);
               Loaded var4 = (Loaded)var2;
               return var4;
            } catch (ClassNotFoundException var3) {
               return new ForMissingType.Loaded(this.typeDescription.getName(), var3);
            }
         }

         public EnumerationDescription resolve() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.typeDescription);
            var1.append(" does not declare enumeration constant ");
            var1.append(this.value);
            throw new IllegalStateException(var1.toString());
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.value);
            var1.append(" /* Warning: constant not present! */");
            return var1.toString();
         }

         public static class Loaded extends Loaded.AbstractBase.ForUnresolvedProperty<Enum<?>> {
            private final Class<? extends Enum<?>> enumType;
            private final String value;

            public Loaded(Class<? extends Enum<?>> var1, String var2) {
               this.enumType = var1;
               this.value = var2;
            }

            public Enum<?> resolve() {
               throw new EnumConstantNotPresentException(this.enumType, this.value);
            }

            public String toString() {
               StringBuilder var1 = new StringBuilder();
               var1.append(this.value);
               var1.append(" /* Warning: constant not present! */");
               return var1.toString();
            }
         }
      }
   }

   public static class ForIncompatibleType<U, V> extends AbstractBase<U, V> {
      private final TypeDescription typeDescription;

      public ForIncompatibleType(TypeDescription var1) {
         this.typeDescription = var1;
      }

      public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         return this;
      }

      public Sort getSort() {
         return AnnotationValue.Sort.NONE;
      }

      public State getState() {
         return AnnotationValue.State.UNRESOLVED;
      }

      public Loaded<V> load(@MaybeNull ClassLoader var1) {
         try {
            Loaded var3 = new Loaded(Class.forName(this.typeDescription.getName(), false, var1));
            return var3;
         } catch (ClassNotFoundException var2) {
            return new ForMissingType.Loaded(this.typeDescription.getName(), var2);
         }
      }

      public U resolve() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Property is defined with an incompatible runtime type: ");
         var1.append(this.typeDescription);
         throw new IllegalStateException(var1.toString());
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("/* Warning type incompatibility! \"");
         var1.append(this.typeDescription.getName());
         var1.append("\" */");
         return var1.toString();
      }

      public static class Loaded<W> extends Loaded.AbstractBase.ForUnresolvedProperty<W> {
         private final Class<?> type;

         public Loaded(Class<?> var1) {
            this.type = var1;
         }

         public W resolve() {
            throw new IncompatibleClassChangeError(this.type.toString());
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("/* Warning type incompatibility! \"");
            var1.append(this.type.getName());
            var1.append("\" */");
            return var1.toString();
         }
      }
   }

   public static class ForMismatchedType<U, V> extends AbstractBase<U, V> {
      private final MethodDescription.InDefinedShape property;
      private final String value;

      public ForMismatchedType(MethodDescription.InDefinedShape var1, String var2) {
         this.property = var1;
         this.value = var2;
      }

      public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         return new ForMismatchedType(var1, this.value);
      }

      public Sort getSort() {
         return AnnotationValue.Sort.NONE;
      }

      public State getState() {
         return AnnotationValue.State.UNRESOLVED;
      }

      public Loaded<V> load(@MaybeNull ClassLoader var1) {
         try {
            Class var5 = Class.forName(this.property.getDeclaringType().getName(), false, var1);

            try {
               Loaded var2 = new Loaded(var5.getMethod(this.property.getName()), this.value);
               return var2;
            } catch (NoSuchMethodException var3) {
               ForIncompatibleType.Loaded var6 = new ForIncompatibleType.Loaded(var5);
               return var6;
            }
         } catch (ClassNotFoundException var4) {
            return new ForMissingType.Loaded(this.property.getDeclaringType().getName(), var4);
         }
      }

      public U resolve() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.value);
         var1.append(" cannot be used as value for ");
         var1.append(this.property);
         throw new IllegalStateException(var1.toString());
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("/* Warning type mismatch! \"");
         var1.append(this.value);
         var1.append("\" */");
         return var1.toString();
      }

      public static class Loaded<W> extends Loaded.AbstractBase.ForUnresolvedProperty<W> {
         private final Method property;
         private final String value;

         public Loaded(Method var1, String var2) {
            this.property = var1;
            this.value = var2;
         }

         public W resolve() {
            throw new AnnotationTypeMismatchException(this.property, this.value);
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("/* Warning type mismatch! \"");
            var1.append(this.value);
            var1.append("\" */");
            return var1.toString();
         }
      }
   }

   public static class ForMissingType<U, V> extends AbstractBase<U, V> {
      private final String typeName;

      public ForMissingType(String var1) {
         this.typeName = var1;
      }

      public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         return this;
      }

      public Sort getSort() {
         return AnnotationValue.Sort.NONE;
      }

      public State getState() {
         return AnnotationValue.State.UNRESOLVED;
      }

      public Loaded<V> load(@MaybeNull ClassLoader var1) {
         return new Loaded(this.typeName, new ClassNotFoundException(this.typeName));
      }

      public U resolve() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Type not found: ");
         var1.append(this.typeName);
         throw new IllegalStateException(var1.toString());
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.typeName);
         var1.append(".class /* Warning: type not present! */");
         return var1.toString();
      }

      public static class Loaded<U> extends Loaded.AbstractBase.ForUnresolvedProperty<U> {
         private final ClassNotFoundException exception;
         private final String typeName;

         public Loaded(String var1, ClassNotFoundException var2) {
            this.typeName = var1;
            this.exception = var2;
         }

         public U resolve() {
            throw new TypeNotPresentException(this.typeName, this.exception);
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append(this.typeName);
            var1.append(".class /* Warning: type not present! */");
            return var1.toString();
         }
      }
   }

   public static class ForMissingValue<U, V> extends AbstractBase<U, V> {
      private final String property;
      private final TypeDescription typeDescription;

      public ForMissingValue(TypeDescription var1, String var2) {
         this.typeDescription = var1;
         this.property = var2;
      }

      public AnnotationValue<U, V> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         return this;
      }

      public Sort getSort() {
         return AnnotationValue.Sort.NONE;
      }

      public State getState() {
         return AnnotationValue.State.UNDEFINED;
      }

      public Loaded<V> load(@MaybeNull ClassLoader var1) {
         try {
            Class var3 = Class.forName(this.typeDescription.getName(), false, var1);
            Object var4;
            if (var3.isAnnotation()) {
               var4 = new Loaded(var3, this.property);
            } else {
               var4 = new ForIncompatibleType.Loaded(var3);
            }

            return (Loaded)var4;
         } catch (ClassNotFoundException var2) {
            return new ForMissingType.Loaded(this.typeDescription.getName(), var2);
         }
      }

      public U resolve() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.typeDescription);
         var1.append(" does not define ");
         var1.append(this.property);
         throw new IllegalStateException(var1.toString());
      }

      public static class Loaded<W> extends Loaded.AbstractBase<W> {
         private final String property;
         private final Class<? extends Annotation> type;

         public Loaded(Class<? extends Annotation> var1, String var2) {
            this.type = var1;
            this.property = var2;
         }

         public State getState() {
            return AnnotationValue.State.UNDEFINED;
         }

         public boolean represents(Object var1) {
            return false;
         }

         public W resolve() {
            throw new IncompleteAnnotationException(this.type, this.property);
         }
      }
   }

   public static class ForTypeDescription<U extends Class<U>> extends AbstractBase<TypeDescription, U> {
      private static final boolean NO_INITIALIZATION = false;
      private static final Map<TypeDescription, Class<?>> PRIMITIVE_TYPES = new HashMap();
      private final TypeDescription typeDescription;

      static {
         Class var5 = Boolean.TYPE;
         int var0 = 0;
         Class var2 = Byte.TYPE;
         Class var3 = Short.TYPE;
         Class var6 = Character.TYPE;
         Class var4 = Integer.TYPE;
         Class var8 = Long.TYPE;
         Class var9 = Float.TYPE;
         Class var7 = Double.TYPE;

         for(Class var1 = Void.TYPE; var0 < 9; ++var0) {
            Class var10 = (new Class[]{var5, var2, var3, var6, var4, var8, var9, var7, var1})[var0];
            PRIMITIVE_TYPES.put(TypeDescription.ForLoadedType.of(var10), var10);
         }

      }

      public ForTypeDescription(TypeDescription var1) {
         this.typeDescription = var1;
      }

      public static <V extends Class<V>> AnnotationValue<TypeDescription, V> of(TypeDescription var0) {
         return new ForTypeDescription(var0);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2;
         if (this == var1 || var1 instanceof AnnotationValue && this.typeDescription.equals(((AnnotationValue)var1).resolve())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public AnnotationValue<TypeDescription, U> filter(MethodDescription.InDefinedShape var1, TypeDefinition var2) {
         Object var3;
         if (var2.asErasure().represents(Class.class)) {
            var3 = this;
         } else {
            String var4;
            if (var1.getReturnType().isArray()) {
               var4 = AnnotationValue.RenderingDispatcher.CURRENT.toArrayErrorString(AnnotationValue.Sort.TYPE);
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append(Class.class.getName());
               var5.append('[');
               var5.append(this.typeDescription.getName());
               var5.append(']');
               var4 = var5.toString();
            }

            var3 = new ForMismatchedType(var1, var4);
         }

         return (AnnotationValue)var3;
      }

      public Sort getSort() {
         return AnnotationValue.Sort.TYPE;
      }

      public State getState() {
         return AnnotationValue.State.RESOLVED;
      }

      public int hashCode() {
         return this.typeDescription.hashCode();
      }

      public Loaded<U> load(@MaybeNull ClassLoader param1) {
         // $FF: Couldn't be decompiled
      }

      public TypeDescription resolve() {
         return this.typeDescription;
      }

      public String toString() {
         return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString(this.typeDescription);
      }

      protected static class Loaded<U extends Class<U>> extends Loaded.AbstractBase<U> {
         private final U type;

         public Loaded(U var1) {
            this.type = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Loaded)) {
               return false;
            } else {
               Loaded var3 = (Loaded)var1;
               if (!var3.getState().isResolved() || !this.type.equals(var3.resolve())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public State getState() {
            return AnnotationValue.State.RESOLVED;
         }

         public int hashCode() {
            return this.type.hashCode();
         }

         public boolean represents(Object var1) {
            return this.type.equals(var1);
         }

         public U resolve() {
            return this.type;
         }

         public String toString() {
            return AnnotationValue.RenderingDispatcher.CURRENT.toSourceString(TypeDescription.ForLoadedType.of(this.type));
         }
      }
   }

   public interface Loaded<U> {
      State getState();

      boolean represents(Object var1);

      U resolve();

      <V> V resolve(Class<? extends V> var1);

      public abstract static class AbstractBase<W> implements Loaded<W> {
         public <X> X resolve(Class<? extends X> var1) {
            return var1.cast(this.resolve());
         }

         public abstract static class ForUnresolvedProperty<Z> extends AbstractBase<Z> {
            public State getState() {
               return AnnotationValue.State.UNRESOLVED;
            }

            public boolean represents(Object var1) {
               return false;
            }
         }
      }
   }

   public static enum RenderingDispatcher {
      private static final RenderingDispatcher[] $VALUES;
      private static final String ARRAY_PREFIX = "Array with component tag: ";
      public static final RenderingDispatcher CURRENT;
      JAVA_14_CAPABLE_VM,
      JAVA_17_CAPABLE_VM,
      JAVA_19_CAPABLE_VM,
      JAVA_9_CAPABLE_VM,
      LEGACY_VM;

      private final char closingBrace;
      private final boolean componentAsInteger;
      private final char openingBrace;

      static {
         RenderingDispatcher var2 = new RenderingDispatcher("LEGACY_VM", 0, '[', ']', true) {
            public String toSourceString(char var1) {
               return Character.toString(var1);
            }

            public String toSourceString(double var1) {
               return Double.toString(var1);
            }

            public String toSourceString(float var1) {
               return Float.toString(var1);
            }

            public String toSourceString(long var1) {
               return Long.toString(var1);
            }

            public String toSourceString(String var1) {
               return var1;
            }

            public String toSourceString(TypeDescription var1) {
               return var1.toString();
            }
         };
         LEGACY_VM = var2;
         RenderingDispatcher var3 = new RenderingDispatcher("JAVA_9_CAPABLE_VM", 1, '{', '}', true) {
            public String toSourceString(char var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append('\'');
               if (var1 == '\'') {
                  var2.append("\\'");
               } else {
                  var2.append(var1);
               }

               var2.append('\'');
               return var2.toString();
            }

            public String toSourceString(double var1) {
               String var3;
               if (Math.abs(var1) <= Double.MAX_VALUE) {
                  var3 = Double.toString(var1);
               } else if (Double.isInfinite(var1)) {
                  if (var1 < 0.0) {
                     var3 = "-1.0/0.0";
                  } else {
                     var3 = "1.0/0.0";
                  }
               } else {
                  var3 = "0.0/0.0";
               }

               return var3;
            }

            public String toSourceString(float var1) {
               String var3;
               if (Math.abs(var1) <= Float.MAX_VALUE) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append("f");
                  var3 = var2.toString();
               } else if (Float.isInfinite(var1)) {
                  if (var1 < 0.0F) {
                     var3 = "-1.0f/0.0f";
                  } else {
                     var3 = "1.0f/0.0f";
                  }
               } else {
                  var3 = "0.0f/0.0f";
               }

               return var3;
            }

            public String toSourceString(long var1) {
               String var3;
               if (Math.abs(var1) <= 2147483647L) {
                  var3 = String.valueOf(var1);
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(var1);
                  var4.append("L");
                  var3 = var4.toString();
               }

               return var3;
            }

            public String toSourceString(String var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("\"");
               if (var1.indexOf(34) != -1) {
                  var1 = var1.replace("\"", "\\\"");
               }

               var2.append(var1);
               var2.append("\"");
               return var2.toString();
            }

            public String toSourceString(TypeDescription var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append(var1.getActualName());
               var2.append(".class");
               return var2.toString();
            }
         };
         JAVA_9_CAPABLE_VM = var3;
         RenderingDispatcher var0 = new RenderingDispatcher("JAVA_14_CAPABLE_VM", 2, '{', '}', true) {
            public String toSourceString(byte var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("(byte)0x");
               var2.append(Integer.toHexString(var1 & 255));
               return var2.toString();
            }

            public String toSourceString(char var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append('\'');
               if (var1 == '\'') {
                  var2.append("\\'");
               } else {
                  var2.append(var1);
               }

               var2.append('\'');
               return var2.toString();
            }

            public String toSourceString(double var1) {
               String var3;
               if (Math.abs(var1) <= Double.MAX_VALUE) {
                  var3 = Double.toString(var1);
               } else if (Double.isInfinite(var1)) {
                  if (var1 < 0.0) {
                     var3 = "-1.0/0.0";
                  } else {
                     var3 = "1.0/0.0";
                  }
               } else {
                  var3 = "0.0/0.0";
               }

               return var3;
            }

            public String toSourceString(float var1) {
               String var3;
               if (Math.abs(var1) <= Float.MAX_VALUE) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append("f");
                  var3 = var2.toString();
               } else if (Float.isInfinite(var1)) {
                  if (var1 < 0.0F) {
                     var3 = "-1.0f/0.0f";
                  } else {
                     var3 = "1.0f/0.0f";
                  }
               } else {
                  var3 = "0.0f/0.0f";
               }

               return var3;
            }

            public String toSourceString(long var1) {
               StringBuilder var3 = new StringBuilder();
               var3.append(var1);
               var3.append("L");
               return var3.toString();
            }

            public String toSourceString(String var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("\"");
               if (var1.indexOf(34) != -1) {
                  var1 = var1.replace("\"", "\\\"");
               }

               var2.append(var1);
               var2.append("\"");
               return var2.toString();
            }

            public String toSourceString(TypeDescription var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append(var1.getActualName());
               var2.append(".class");
               return var2.toString();
            }
         };
         JAVA_14_CAPABLE_VM = var0;
         RenderingDispatcher var4 = new RenderingDispatcher("JAVA_17_CAPABLE_VM", 3, '{', '}', false) {
            public String toSourceString(byte var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("(byte)0x");
               var2.append(Integer.toHexString(var1 & 255));
               return var2.toString();
            }

            public String toSourceString(char var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append('\'');
               if (var1 == '\'') {
                  var2.append("\\'");
               } else {
                  var2.append(var1);
               }

               var2.append('\'');
               return var2.toString();
            }

            public String toSourceString(double var1) {
               String var3;
               if (Math.abs(var1) <= Double.MAX_VALUE) {
                  var3 = Double.toString(var1);
               } else if (Double.isInfinite(var1)) {
                  if (var1 < 0.0) {
                     var3 = "-1.0/0.0";
                  } else {
                     var3 = "1.0/0.0";
                  }
               } else {
                  var3 = "0.0/0.0";
               }

               return var3;
            }

            public String toSourceString(float var1) {
               String var3;
               if (Math.abs(var1) <= Float.MAX_VALUE) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append("f");
                  var3 = var2.toString();
               } else if (Float.isInfinite(var1)) {
                  if (var1 < 0.0F) {
                     var3 = "-1.0f/0.0f";
                  } else {
                     var3 = "1.0f/0.0f";
                  }
               } else {
                  var3 = "0.0f/0.0f";
               }

               return var3;
            }

            public String toSourceString(long var1) {
               StringBuilder var3 = new StringBuilder();
               var3.append(var1);
               var3.append("L");
               return var3.toString();
            }

            public String toSourceString(String var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("\"");
               if (var1.indexOf(34) != -1) {
                  var1 = var1.replace("\"", "\\\"");
               }

               var2.append(var1);
               var2.append("\"");
               return var2.toString();
            }

            public String toSourceString(TypeDescription var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append(var1.getActualName());
               var2.append(".class");
               return var2.toString();
            }

            public String toTypeErrorString(Class<?> var1) {
               return var1.getName();
            }
         };
         JAVA_17_CAPABLE_VM = var4;
         RenderingDispatcher var1 = new RenderingDispatcher("JAVA_19_CAPABLE_VM", 4, '{', '}', ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isLessThan(ClassFileVersion.JAVA_V17)) {
            public String toSourceString(byte var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("(byte)0x");
               var2.append(Integer.toHexString(var1 & 255));
               return var2.toString();
            }

            public String toSourceString(char var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append('\'');
               if (var1 == '\'') {
                  var2.append("\\'");
               } else {
                  var2.append(var1);
               }

               var2.append('\'');
               return var2.toString();
            }

            public String toSourceString(double var1) {
               String var3;
               if (Math.abs(var1) <= Double.MAX_VALUE) {
                  var3 = Double.toString(var1);
               } else if (Double.isInfinite(var1)) {
                  if (var1 < 0.0) {
                     var3 = "-1.0/0.0";
                  } else {
                     var3 = "1.0/0.0";
                  }
               } else {
                  var3 = "0.0/0.0";
               }

               return var3;
            }

            public String toSourceString(float var1) {
               String var3;
               if (Math.abs(var1) <= Float.MAX_VALUE) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(var1);
                  var2.append("f");
                  var3 = var2.toString();
               } else if (Float.isInfinite(var1)) {
                  if (var1 < 0.0F) {
                     var3 = "-1.0f/0.0f";
                  } else {
                     var3 = "1.0f/0.0f";
                  }
               } else {
                  var3 = "0.0f/0.0f";
               }

               return var3;
            }

            public String toSourceString(long var1) {
               StringBuilder var3 = new StringBuilder();
               var3.append(var1);
               var3.append("L");
               return var3.toString();
            }

            public String toSourceString(String var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("\"");
               if (var1.indexOf(34) != -1) {
                  var1 = var1.replace("\"", "\\\"");
               }

               var2.append(var1);
               var2.append("\"");
               return var2.toString();
            }

            public String toSourceString(TypeDescription var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append(var1.getCanonicalName());
               var2.append(".class");
               return var2.toString();
            }

            public String toTypeErrorString(Class<?> var1) {
               return var1.getName();
            }
         };
         JAVA_19_CAPABLE_VM = var1;
         $VALUES = new RenderingDispatcher[]{var2, var3, var0, var4, var1};
         ClassFileVersion var5 = ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5);
         if (var5.isAtLeast(ClassFileVersion.JAVA_V19)) {
            CURRENT = var1;
         } else if (var5.isAtLeast(ClassFileVersion.JAVA_V17)) {
            CURRENT = var4;
         } else if (var5.isAtLeast(ClassFileVersion.JAVA_V14)) {
            CURRENT = var0;
         } else if (var5.isAtLeast(ClassFileVersion.JAVA_V9)) {
            CURRENT = var3;
         } else {
            CURRENT = var2;
         }

      }

      private RenderingDispatcher(char var3, char var4, boolean var5) {
         this.openingBrace = var3;
         this.closingBrace = var4;
         this.componentAsInteger = var5;
      }

      // $FF: synthetic method
      RenderingDispatcher(char var3, char var4, boolean var5, Object var6) {
         this(var3, var4, var5);
      }

      public String toArrayErrorString(Sort var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Array with component tag: ");
         String var3;
         if (!this.componentAsInteger && var1.isDefined()) {
            var3 = Character.toString((char)var1.getTag());
         } else {
            var3 = Integer.toString(var1.getTag());
         }

         var2.append(var3);
         return var2.toString();
      }

      public String toSourceString(byte var1) {
         return Byte.toString(var1);
      }

      public abstract String toSourceString(char var1);

      public abstract String toSourceString(double var1);

      public abstract String toSourceString(float var1);

      public String toSourceString(int var1) {
         return Integer.toString(var1);
      }

      public abstract String toSourceString(long var1);

      public abstract String toSourceString(String var1);

      public String toSourceString(List<?> var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.openingBrace);
         Iterator var5 = var1.iterator();

         Object var4;
         for(boolean var2 = true; var5.hasNext(); var3.append(var4)) {
            var4 = var5.next();
            if (var2) {
               var2 = false;
            } else {
               var3.append(", ");
            }
         }

         var3.append(this.closingBrace);
         return var3.toString();
      }

      public abstract String toSourceString(TypeDescription var1);

      public String toSourceString(short var1) {
         return Short.toString(var1);
      }

      public String toSourceString(boolean var1) {
         return Boolean.toString(var1);
      }

      public String toTypeErrorString(Class<?> var1) {
         return var1.toString();
      }
   }

   public static enum Sort {
      private static final Sort[] $VALUES;
      ANNOTATION,
      ARRAY,
      BOOLEAN,
      BYTE,
      CHARACTER,
      DOUBLE,
      ENUMERATION,
      FLOAT,
      INTEGER,
      LONG,
      NONE,
      SHORT,
      STRING,
      TYPE;

      private final int tag;

      static {
         Sort var5 = new Sort("BOOLEAN", 0, 90);
         BOOLEAN = var5;
         Sort var10 = new Sort("BYTE", 1, 66);
         BYTE = var10;
         Sort var2 = new Sort("SHORT", 2, 83);
         SHORT = var2;
         Sort var12 = new Sort("CHARACTER", 3, 67);
         CHARACTER = var12;
         Sort var11 = new Sort("INTEGER", 4, 73);
         INTEGER = var11;
         Sort var3 = new Sort("LONG", 5, 74);
         LONG = var3;
         Sort var6 = new Sort("FLOAT", 6, 70);
         FLOAT = var6;
         Sort var9 = new Sort("DOUBLE", 7, 68);
         DOUBLE = var9;
         Sort var7 = new Sort("STRING", 8, 115);
         STRING = var7;
         Sort var8 = new Sort("TYPE", 9, 99);
         TYPE = var8;
         Sort var1 = new Sort("ENUMERATION", 10, 101);
         ENUMERATION = var1;
         Sort var0 = new Sort("ANNOTATION", 11, 64);
         ANNOTATION = var0;
         Sort var13 = new Sort("ARRAY", 12, 91);
         ARRAY = var13;
         Sort var4 = new Sort("NONE", 13, 0);
         NONE = var4;
         $VALUES = new Sort[]{var5, var10, var2, var12, var11, var3, var6, var9, var7, var8, var1, var0, var13, var4};
      }

      private Sort(int var3) {
         this.tag = var3;
      }

      public static Sort of(TypeDefinition var0) {
         if (var0.represents(Boolean.TYPE)) {
            return BOOLEAN;
         } else if (var0.represents(Byte.TYPE)) {
            return BYTE;
         } else if (var0.represents(Short.TYPE)) {
            return SHORT;
         } else if (var0.represents(Character.TYPE)) {
            return CHARACTER;
         } else if (var0.represents(Integer.TYPE)) {
            return INTEGER;
         } else if (var0.represents(Long.TYPE)) {
            return LONG;
         } else if (var0.represents(Float.TYPE)) {
            return FLOAT;
         } else if (var0.represents(Double.TYPE)) {
            return DOUBLE;
         } else if (var0.represents(String.class)) {
            return STRING;
         } else if (var0.represents(Class.class)) {
            return TYPE;
         } else if (var0.isEnum()) {
            return ENUMERATION;
         } else if (var0.isAnnotation()) {
            return ANNOTATION;
         } else {
            return var0.isArray() ? ARRAY : NONE;
         }
      }

      protected int getTag() {
         return this.tag;
      }

      public boolean isDefined() {
         boolean var1;
         if (this != NONE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public static enum State {
      private static final State[] $VALUES;
      RESOLVED,
      UNDEFINED,
      UNRESOLVED;

      static {
         State var0 = new State("UNDEFINED", 0);
         UNDEFINED = var0;
         State var2 = new State("UNRESOLVED", 1);
         UNRESOLVED = var2;
         State var1 = new State("RESOLVED", 2);
         RESOLVED = var1;
         $VALUES = new State[]{var0, var2, var1};
      }

      public boolean isDefined() {
         boolean var1;
         if (this != UNDEFINED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isResolved() {
         boolean var1;
         if (this == RESOLVED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
