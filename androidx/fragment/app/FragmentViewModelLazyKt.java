package androidx.fragment.app;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0087\bø\u0001\u0000\u001aJ\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007\u001aD\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00042\u000e\b\n\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0010\b\n\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0087\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0010"},
   d2 = {"activityViewModels", "Lkotlin/Lazy;", "VM", "Landroidx/lifecycle/ViewModel;", "Landroidx/fragment/app/Fragment;", "factoryProducer", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "createViewModelLazy", "viewModelClass", "Lkotlin/reflect/KClass;", "storeProducer", "Landroidx/lifecycle/ViewModelStore;", "viewModels", "ownerProducer", "Landroidx/lifecycle/ViewModelStoreOwner;", "fragment-ktx_release"},
   k = 2,
   mv = {1, 4, 1}
)
public final class FragmentViewModelLazyKt {
   // $FF: synthetic method
   public static final <VM extends ViewModel> Lazy<VM> activityViewModels(Fragment var0, Function0<? extends ViewModelProvider.Factory> var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$activityViewModels");
      Intrinsics.reifiedOperationMarker(4, "VM");
      KClass var2 = Reflection.getOrCreateKotlinClass(ViewModel.class);
      Function0 var3 = (Function0)(new Function0<ViewModelStore>(var0) {
         final Fragment $this_activityViewModels;

         public {
            this.$this_activityViewModels = var1;
         }

         public final ViewModelStore invoke() {
            FragmentActivity var1 = this.$this_activityViewModels.requireActivity();
            Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
            ViewModelStore var2 = var1.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var2, "requireActivity().viewModelStore");
            return var2;
         }
      });
      if (var1 == null) {
         var1 = (Function0)(new Function0<ViewModelProvider.Factory>(var0) {
            final Fragment $this_activityViewModels;

            public {
               this.$this_activityViewModels = var1;
            }

            public final ViewModelProvider.Factory invoke() {
               FragmentActivity var1 = this.$this_activityViewModels.requireActivity();
               Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
               return var1.getDefaultViewModelProviderFactory();
            }
         });
      }

      return createViewModelLazy(var0, var2, var3, var1);
   }

   // $FF: synthetic method
   public static Lazy activityViewModels$default(Fragment var0, Function0 var1, int var2, Object var3) {
      Function0 var5;
      if ((var2 & 1) != 0) {
         var1 = null;
         var5 = (Function0)null;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$activityViewModels");
      Intrinsics.reifiedOperationMarker(4, "VM");
      KClass var4 = Reflection.getOrCreateKotlinClass(ViewModel.class);
      var5 = (Function0)(new Function0<ViewModelStore>(var0) {
         final Fragment $this_activityViewModels;

         public {
            this.$this_activityViewModels = var1;
         }

         public final ViewModelStore invoke() {
            FragmentActivity var1 = this.$this_activityViewModels.requireActivity();
            Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
            ViewModelStore var2 = var1.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var2, "requireActivity().viewModelStore");
            return var2;
         }
      });
      if (var1 == null) {
         var1 = (Function0)(new Function0<ViewModelProvider.Factory>(var0) {
            final Fragment $this_activityViewModels;

            public {
               this.$this_activityViewModels = var1;
            }

            public final ViewModelProvider.Factory invoke() {
               FragmentActivity var1 = this.$this_activityViewModels.requireActivity();
               Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
               return var1.getDefaultViewModelProviderFactory();
            }
         });
      }

      return createViewModelLazy(var0, var4, var5, var1);
   }

   public static final <VM extends ViewModel> Lazy<VM> createViewModelLazy(Fragment var0, KClass<VM> var1, Function0<? extends ViewModelStore> var2, Function0<? extends ViewModelProvider.Factory> var3) {
      Intrinsics.checkNotNullParameter(var0, "$this$createViewModelLazy");
      Intrinsics.checkNotNullParameter(var1, "viewModelClass");
      Intrinsics.checkNotNullParameter(var2, "storeProducer");
      if (var3 == null) {
         var3 = (Function0)(new Function0<ViewModelProvider.Factory>(var0) {
            final Fragment $this_createViewModelLazy;

            {
               this.$this_createViewModelLazy = var1;
            }

            public final ViewModelProvider.Factory invoke() {
               return this.$this_createViewModelLazy.getDefaultViewModelProviderFactory();
            }
         });
      }

      return (Lazy)(new ViewModelLazy(var1, var2, var3));
   }

   // $FF: synthetic method
   public static Lazy createViewModelLazy$default(Fragment var0, KClass var1, Function0 var2, Function0 var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
         Function0 var6 = (Function0)null;
      }

      return createViewModelLazy(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static final <VM extends ViewModel> Lazy<VM> viewModels(Fragment var0, Function0<? extends ViewModelStoreOwner> var1, Function0<? extends ViewModelProvider.Factory> var2) {
      Intrinsics.checkNotNullParameter(var0, "$this$viewModels");
      Intrinsics.checkNotNullParameter(var1, "ownerProducer");
      Intrinsics.reifiedOperationMarker(4, "VM");
      return createViewModelLazy(var0, Reflection.getOrCreateKotlinClass(ViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
         final Function0 $ownerProducer;

         public {
            this.$ownerProducer = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = ((ViewModelStoreOwner)this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "ownerProducer().viewModelStore");
            return var1;
         }
      }), var2);
   }

   // $FF: synthetic method
   public static Lazy viewModels$default(Fragment var0, Function0 var1, Function0 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (Function0)(new Function0<Fragment>(var0) {
            final Fragment $this_viewModels;

            public {
               this.$this_viewModels = var1;
            }

            public final Fragment invoke() {
               return this.$this_viewModels;
            }
         });
      }

      if ((var3 & 2) != 0) {
         var2 = null;
         Function0 var5 = (Function0)null;
      }

      Intrinsics.checkNotNullParameter(var0, "$this$viewModels");
      Intrinsics.checkNotNullParameter(var1, "ownerProducer");
      Intrinsics.reifiedOperationMarker(4, "VM");
      return createViewModelLazy(var0, Reflection.getOrCreateKotlinClass(ViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
         final Function0 $ownerProducer;

         public {
            this.$ownerProducer = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = ((ViewModelStoreOwner)this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "ownerProducer().viewModelStore");
            return var1;
         }
      }), var2);
   }
}
