package org.mp4parser.aspectj.lang;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class Aspects14 {
   private static final String ASPECTOF = "aspectOf";
   private static final Class[] EMPTY_CLASS_ARRAY = new Class[0];
   private static final Object[] EMPTY_OBJECT_ARRAY;
   private static final String HASASPECT = "hasAspect";
   private static final Class[] PEROBJECT_CLASS_ARRAY;
   private static final Class[] PERTYPEWITHIN_CLASS_ARRAY;
   static Class class$java$lang$Class;
   static Class class$java$lang$Object;

   static {
      Class var1 = class$java$lang$Object;
      Class var0 = var1;
      if (var1 == null) {
         var0 = class$("java.lang.Object");
         class$java$lang$Object = var0;
      }

      PEROBJECT_CLASS_ARRAY = new Class[]{var0};
      var1 = class$java$lang$Class;
      var0 = var1;
      if (var1 == null) {
         var0 = class$("java.lang.Class");
         class$java$lang$Class = var0;
      }

      PERTYPEWITHIN_CLASS_ARRAY = new Class[]{var0};
      EMPTY_OBJECT_ARRAY = new Object[0];
   }

   public static Object aspectOf(Class var0) throws NoAspectBoundException {
      try {
         Object var1 = getSingletonOrThreadAspectOf(var0).invoke((Object)null, EMPTY_OBJECT_ARRAY);
         return var1;
      } catch (InvocationTargetException var2) {
         throw new NoAspectBoundException(var0.getName(), var2);
      } catch (Exception var3) {
         throw new NoAspectBoundException(var0.getName(), var3);
      }
   }

   public static Object aspectOf(Class var0, Class var1) throws NoAspectBoundException {
      try {
         Object var4 = getPerTypeWithinAspectOf(var0).invoke((Object)null, var1);
         return var4;
      } catch (InvocationTargetException var2) {
         throw new NoAspectBoundException(var0.getName(), var2);
      } catch (Exception var3) {
         throw new NoAspectBoundException(var0.getName(), var3);
      }
   }

   public static Object aspectOf(Class var0, Object var1) throws NoAspectBoundException {
      try {
         var1 = getPerObjectAspectOf(var0).invoke((Object)null, var1);
         return var1;
      } catch (InvocationTargetException var2) {
         throw new NoAspectBoundException(var0.getName(), var2);
      } catch (Exception var3) {
         throw new NoAspectBoundException(var0.getName(), var3);
      }
   }

   private static Method checkAspectOf(Method var0, Class var1) throws NoSuchMethodException {
      var0.setAccessible(true);
      if (var0.isAccessible() && Modifier.isPublic(var0.getModifiers()) && Modifier.isStatic(var0.getModifiers())) {
         return var0;
      } else {
         StringBuffer var2 = new StringBuffer();
         var2.append(var1.getName());
         var2.append(".aspectOf(..) is not accessible public static");
         throw new NoSuchMethodException(var2.toString());
      }
   }

   private static Method checkHasAspect(Method var0, Class var1) throws NoSuchMethodException {
      var0.setAccessible(true);
      if (var0.isAccessible() && Modifier.isPublic(var0.getModifiers()) && Modifier.isStatic(var0.getModifiers())) {
         return var0;
      } else {
         StringBuffer var2 = new StringBuffer();
         var2.append(var1.getName());
         var2.append(".hasAspect(..) is not accessible public static");
         throw new NoSuchMethodException(var2.toString());
      }
   }

   // $FF: synthetic method
   static Class class$(String var0) {
      try {
         Class var2 = Class.forName(var0);
         return var2;
      } catch (ClassNotFoundException var1) {
         throw new NoClassDefFoundError(var1.getMessage());
      }
   }

   private static Method getPerObjectAspectOf(Class var0) throws NoSuchMethodException {
      return checkAspectOf(var0.getDeclaredMethod("aspectOf", PEROBJECT_CLASS_ARRAY), var0);
   }

   private static Method getPerObjectHasAspect(Class var0) throws NoSuchMethodException {
      return checkHasAspect(var0.getDeclaredMethod("hasAspect", PEROBJECT_CLASS_ARRAY), var0);
   }

   private static Method getPerTypeWithinAspectOf(Class var0) throws NoSuchMethodException {
      return checkAspectOf(var0.getDeclaredMethod("aspectOf", PERTYPEWITHIN_CLASS_ARRAY), var0);
   }

   private static Method getPerTypeWithinHasAspect(Class var0) throws NoSuchMethodException {
      return checkHasAspect(var0.getDeclaredMethod("hasAspect", PERTYPEWITHIN_CLASS_ARRAY), var0);
   }

   private static Method getSingletonOrThreadAspectOf(Class var0) throws NoSuchMethodException {
      return checkAspectOf(var0.getDeclaredMethod("aspectOf", EMPTY_CLASS_ARRAY), var0);
   }

   private static Method getSingletonOrThreadHasAspect(Class var0) throws NoSuchMethodException {
      return checkHasAspect(var0.getDeclaredMethod("hasAspect", EMPTY_CLASS_ARRAY), var0);
   }

   public static boolean hasAspect(Class var0) throws NoAspectBoundException {
      try {
         boolean var1 = (Boolean)getSingletonOrThreadHasAspect(var0).invoke((Object)null, EMPTY_OBJECT_ARRAY);
         return var1;
      } catch (Exception var2) {
         return false;
      }
   }

   public static boolean hasAspect(Class var0, Class var1) throws NoAspectBoundException {
      try {
         boolean var2 = (Boolean)getPerTypeWithinHasAspect(var0).invoke((Object)null, var1);
         return var2;
      } catch (Exception var3) {
         return false;
      }
   }

   public static boolean hasAspect(Class var0, Object var1) throws NoAspectBoundException {
      try {
         boolean var2 = (Boolean)getPerObjectHasAspect(var0).invoke((Object)null, var1);
         return var2;
      } catch (Exception var3) {
         return false;
      }
   }
}
