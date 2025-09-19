package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

public class ViewModelProvider {
   private static final String DEFAULT_KEY = "androidx.lifecycle.ViewModelProvider.DefaultKey";
   private final Factory mFactory;
   private final ViewModelStore mViewModelStore;

   public ViewModelProvider(ViewModelStore var1, Factory var2) {
      this.mFactory = var2;
      this.mViewModelStore = var1;
   }

   public ViewModelProvider(ViewModelStoreOwner var1) {
      ViewModelStore var2 = var1.getViewModelStore();
      Object var3;
      if (var1 instanceof HasDefaultViewModelProviderFactory) {
         var3 = ((HasDefaultViewModelProviderFactory)var1).getDefaultViewModelProviderFactory();
      } else {
         var3 = ViewModelProvider.NewInstanceFactory.getInstance();
      }

      this((ViewModelStore)var2, (Factory)var3);
   }

   public ViewModelProvider(ViewModelStoreOwner var1, Factory var2) {
      this(var1.getViewModelStore(), var2);
   }

   public <T extends ViewModel> T get(Class<T> var1) {
      String var3 = var1.getCanonicalName();
      if (var3 != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("androidx.lifecycle.ViewModelProvider.DefaultKey:");
         var2.append(var3);
         return this.get(var2.toString(), var1);
      } else {
         throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
      }
   }

   public <T extends ViewModel> T get(String var1, Class<T> var2) {
      ViewModel var3 = this.mViewModelStore.get(var1);
      if (var2.isInstance(var3)) {
         Factory var4 = this.mFactory;
         if (var4 instanceof OnRequeryFactory) {
            ((OnRequeryFactory)var4).onRequery(var3);
         }

         return var3;
      } else {
         Factory var6 = this.mFactory;
         ViewModel var5;
         if (var6 instanceof KeyedFactory) {
            var5 = ((KeyedFactory)var6).create(var1, var2);
         } else {
            var5 = var6.create(var2);
         }

         this.mViewModelStore.put(var1, var5);
         return var5;
      }
   }

   public static class AndroidViewModelFactory extends NewInstanceFactory {
      private static AndroidViewModelFactory sInstance;
      private Application mApplication;

      public AndroidViewModelFactory(Application var1) {
         this.mApplication = var1;
      }

      public static AndroidViewModelFactory getInstance(Application var0) {
         if (sInstance == null) {
            sInstance = new AndroidViewModelFactory(var0);
         }

         return sInstance;
      }

      public <T extends ViewModel> T create(Class<T> var1) {
         if (AndroidViewModel.class.isAssignableFrom(var1)) {
            StringBuilder var3;
            try {
               ViewModel var8 = (ViewModel)var1.getConstructor(Application.class).newInstance(this.mApplication);
               return var8;
            } catch (NoSuchMethodException var4) {
               var3 = new StringBuilder();
               var3.append("Cannot create an instance of ");
               var3.append(var1);
               throw new RuntimeException(var3.toString(), var4);
            } catch (IllegalAccessException var5) {
               var3 = new StringBuilder();
               var3.append("Cannot create an instance of ");
               var3.append(var1);
               throw new RuntimeException(var3.toString(), var5);
            } catch (InstantiationException var6) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot create an instance of ");
               var2.append(var1);
               throw new RuntimeException(var2.toString(), var6);
            } catch (InvocationTargetException var7) {
               var3 = new StringBuilder();
               var3.append("Cannot create an instance of ");
               var3.append(var1);
               throw new RuntimeException(var3.toString(), var7);
            }
         } else {
            return super.create(var1);
         }
      }
   }

   public interface Factory {
      <T extends ViewModel> T create(Class<T> var1);
   }

   abstract static class KeyedFactory extends OnRequeryFactory implements Factory {
      public <T extends ViewModel> T create(Class<T> var1) {
         throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
      }

      public abstract <T extends ViewModel> T create(String var1, Class<T> var2);
   }

   public static class NewInstanceFactory implements Factory {
      private static NewInstanceFactory sInstance;

      static NewInstanceFactory getInstance() {
         if (sInstance == null) {
            sInstance = new NewInstanceFactory();
         }

         return sInstance;
      }

      public <T extends ViewModel> T create(Class<T> var1) {
         StringBuilder var3;
         try {
            ViewModel var2 = (ViewModel)var1.newInstance();
            return var2;
         } catch (InstantiationException var4) {
            var3 = new StringBuilder();
            var3.append("Cannot create an instance of ");
            var3.append(var1);
            throw new RuntimeException(var3.toString(), var4);
         } catch (IllegalAccessException var5) {
            var3 = new StringBuilder();
            var3.append("Cannot create an instance of ");
            var3.append(var1);
            throw new RuntimeException(var3.toString(), var5);
         }
      }
   }

   static class OnRequeryFactory {
      void onRequery(ViewModel var1) {
      }
   }
}
