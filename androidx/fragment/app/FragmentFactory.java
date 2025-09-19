package androidx.fragment.app;

import androidx.collection.SimpleArrayMap;
import java.lang.reflect.InvocationTargetException;

public class FragmentFactory {
   private static final SimpleArrayMap<ClassLoader, SimpleArrayMap<String, Class<?>>> sClassCacheMap = new SimpleArrayMap();

   static boolean isFragmentClass(ClassLoader var0, String var1) {
      try {
         boolean var2 = Fragment.class.isAssignableFrom(loadClass(var0, var1));
         return var2;
      } catch (ClassNotFoundException var3) {
         return false;
      }
   }

   private static Class<?> loadClass(ClassLoader var0, String var1) throws ClassNotFoundException {
      SimpleArrayMap var4 = sClassCacheMap;
      SimpleArrayMap var3 = (SimpleArrayMap)var4.get(var0);
      SimpleArrayMap var2 = var3;
      if (var3 == null) {
         var2 = new SimpleArrayMap();
         var4.put(var0, var2);
      }

      Class var6 = (Class)var2.get(var1);
      Class var5 = var6;
      if (var6 == null) {
         var5 = Class.forName(var1, false, var0);
         var2.put(var1, var5);
      }

      return var5;
   }

   public static Class<? extends Fragment> loadFragmentClass(ClassLoader var0, String var1) {
      StringBuilder var5;
      try {
         Class var6 = loadClass(var0, var1);
         return var6;
      } catch (ClassNotFoundException var3) {
         var5 = new StringBuilder();
         var5.append("Unable to instantiate fragment ");
         var5.append(var1);
         var5.append(": make sure class name exists");
         throw new Fragment.InstantiationException(var5.toString(), var3);
      } catch (ClassCastException var4) {
         var5 = new StringBuilder();
         var5.append("Unable to instantiate fragment ");
         var5.append(var1);
         var5.append(": make sure class is a valid subclass of Fragment");
         throw new Fragment.InstantiationException(var5.toString(), var4);
      }
   }

   public Fragment instantiate(ClassLoader var1, String var2) {
      StringBuilder var3;
      try {
         Fragment var9 = (Fragment)loadFragmentClass(var1, var2).getConstructor().newInstance();
         return var9;
      } catch (InstantiationException var4) {
         var3 = new StringBuilder();
         var3.append("Unable to instantiate fragment ");
         var3.append(var2);
         var3.append(": make sure class name exists, is public, and has an empty constructor that is public");
         throw new Fragment.InstantiationException(var3.toString(), var4);
      } catch (IllegalAccessException var5) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unable to instantiate fragment ");
         var8.append(var2);
         var8.append(": make sure class name exists, is public, and has an empty constructor that is public");
         throw new Fragment.InstantiationException(var8.toString(), var5);
      } catch (NoSuchMethodException var6) {
         var3 = new StringBuilder();
         var3.append("Unable to instantiate fragment ");
         var3.append(var2);
         var3.append(": could not find Fragment constructor");
         throw new Fragment.InstantiationException(var3.toString(), var6);
      } catch (InvocationTargetException var7) {
         var3 = new StringBuilder();
         var3.append("Unable to instantiate fragment ");
         var3.append(var2);
         var3.append(": calling Fragment constructor caused an exception");
         throw new Fragment.InstantiationException(var3.toString(), var7);
      }
   }
}
