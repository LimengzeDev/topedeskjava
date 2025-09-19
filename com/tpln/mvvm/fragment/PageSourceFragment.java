package com.tpln.mvvm.fragment;

import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.base.widget.state.StatusView;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.L;
import com.tpln.mvvm.R;
import com.tpln.mvvm.bean.PageState;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.mvvm.viewmodel.PageViewModel;
import com.tpln.network.entity.BasePageData;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u0004\b\u0001\u0010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H&J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0016J\u0016\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0002J\u0012\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0016\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0002J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0016J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\"H\u0016R0\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006#"},
   d2 = {"Lcom/tpln/mvvm/fragment/PageSourceFragment;", "T", "Landroidx/databinding/ViewDataBinding;", "Data", "Lcom/tpln/mvvm/fragment/UiStateFragment;", "()V", "value", "Lcom/tpln/mvvm/viewmodel/PageViewModel;", "pageViewModel", "getPageViewModel", "()Lcom/tpln/mvvm/viewmodel/PageViewModel;", "setPageViewModel", "(Lcom/tpln/mvvm/viewmodel/PageViewModel;)V", "bindAction", "", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "checkData", "", "list", "doMore", "doSomeThing", "t", "", "doStart", "getEmptyImage", "", "getEmptyText", "increaseIndex", "initData", "initView", "onDestroy", "showNoNet", "isShowDialog", "", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class PageSourceFragment<T extends ViewDataBinding, Data> extends UiStateFragment<T> {
   private PageViewModel<?> pageViewModel;

   private final void doMore(List<? extends Data> var1) {
      PageViewModel var5 = this.pageViewModel;
      if (var5 != null) {
         boolean var2 = Intrinsics.areEqual(var5.getPageState(), PageState.Refresh.INSTANCE);
         RecyclerView.Adapter var3 = null;
         RecyclerView.Adapter var4 = null;
         BaseRVSimpleAdapter var6;
         if (var2) {
            this.bindXRecyclerView().refreshComplete();
            var3 = this.bindXRecyclerView().getAdapter();
            if (!(var3 instanceof BaseRVSimpleAdapter)) {
               var3 = var4;
            }

            var6 = (BaseRVSimpleAdapter)var3;
            if (var6 != null) {
               var6.setData(var1);
            }
         } else {
            this.bindXRecyclerView().loadMoreComplete();
            var4 = this.bindXRecyclerView().getAdapter();
            if (var4 instanceof BaseRVSimpleAdapter) {
               var3 = var4;
            }

            var6 = (BaseRVSimpleAdapter)var3;
            if (var6 != null) {
               var6.addMoreData(this.checkData(var1));
            }
         }

         if (var1.size() >= var5.getPageSize()) {
            this.bindXRecyclerView().setNoMore(false);
            this.increaseIndex();
         } else {
            this.bindXRecyclerView().setNoMore(true);
         }

         this.doSomeThing(var1);
      }

   }

   private final void doStart(List<? extends Data> var1) {
      this.bindXRecyclerView().refreshComplete();
      if (((Collection)var1).isEmpty() ^ true) {
         RecyclerView.Adapter var4 = this.bindXRecyclerView().getAdapter();
         RecyclerView.Adapter var3 = var4;
         if (!(var4 instanceof BaseRVSimpleAdapter)) {
            var3 = null;
         }

         BaseRVSimpleAdapter var7 = (BaseRVSimpleAdapter)var3;
         if (var7 != null) {
            var7.setData(var1);
         }

         int var2 = var1.size();
         PageViewModel var5 = this.pageViewModel;
         Intrinsics.checkNotNull(var5);
         if (var2 >= var5.getPageSize()) {
            this.bindXRecyclerView().setNoMore(false);
            var5 = this.pageViewModel;
            if (var5 != null) {
               var5.setPageIndex(1);
            }

            this.increaseIndex();
         } else {
            this.bindXRecyclerView().setNoMore(true);
         }
      } else {
         FrameLayout var6 = this.getContent();
         Intrinsics.checkNotNullExpressionValue(var6, "content");
         ((View)var6).setVisibility(8);
         this.showEmpty(this.getEmptyText(), this.getEmptyImage());
      }

   }

   private final void increaseIndex() {
      PageViewModel var1 = this.pageViewModel;
      if (var1 != null) {
         var1.setPageIndex(var1.getPageIndex() + 1);
      }

   }

   public void bindAction() {
      this.setPageViewModel((PageViewModel)this.bindVm());
   }

   public abstract XRecyclerView bindXRecyclerView();

   public List<Data> checkData(List<? extends Data> var1) {
      Intrinsics.checkNotNullParameter(var1, "list");
      return var1;
   }

   public void doSomeThing(Object var1) {
   }

   public int getEmptyImage() {
      return 0;
   }

   public int getEmptyText() {
      return 0;
   }

   public final PageViewModel<?> getPageViewModel() {
      return this.pageViewModel;
   }

   public void initData() {
      PageViewModel var1 = this.pageViewModel;
      if (var1 != null) {
         var1.setPageIndex(1);
      }

      var1 = this.pageViewModel;
      if (var1 != null) {
         var1.startLoad(R.string.laoding, this.getEmptyText(), this.getEmptyImage());
      }

   }

   public void initView() {
      this.bindXRecyclerView().setLoadingListener((XRecyclerView.LoadingListener)(new XRecyclerView.LoadingListener(this) {
         final PageSourceFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onLoadMore() {
            PageViewModel var1 = this.this$0.getPageViewModel();
            if (var1 != null) {
               var1.loadMore();
            }

         }

         public void onRefresh() {
            PageViewModel var1 = this.this$0.getPageViewModel();
            if (var1 != null) {
               var1.refresh();
            }

         }
      }));
   }

   public void onDestroy() {
      super.onDestroy();
      this.bindXRecyclerView().destroy();
   }

   public final void setPageViewModel(PageViewModel<?> var1) {
      this.dismissLoadingDialog();
      L.dl("tp-mvvm", "PageSourceFragment pageViewModel 设置viewmodel");
      PageViewModel var2 = this.pageViewModel;
      BaseViewModel var5;
      if (var2 != null) {
         var5 = (BaseViewModel)var2;
         if (var5.getMData().get("page_key") != null) {
            var5.getMData().remove("page_key");
         }

         MutableLiveData var3 = new MutableLiveData();
         ((Map)var5.getMData()).put("page_key", var3);
         var3.removeObservers((LifecycleOwner)this);
      }

      var2 = this.pageViewModel;
      if (var2 != null) {
         var2.removeLiveData("page_key");
      }

      this.pageViewModel = var1;
      this.setBaseViewModel((BaseViewModel)var1);
      var1 = this.pageViewModel;
      if (var1 != null) {
         var5 = (BaseViewModel)var1;
         if (var5.getMData().get("page_key") != null) {
            var5.getMData().remove("page_key");
         }

         MutableLiveData var4 = new MutableLiveData();
         ((Map)var5.getMData()).put("page_key", var4);
         ((LiveData)var4).observe((LifecycleOwner)this, (Observer)(new Observer<T>(this) {
            final PageSourceFragment this$0;

            public {
               this.this$0 = var1;
            }

            public final void onChanged(T var1) {
               Result var6 = (Result)var1;
               boolean var2 = var6 instanceof Result.Loading;
               PageViewModel var5 = null;
               PageViewModel var4 = null;
               PageViewModel var3 = null;
               PageState var7 = null;
               PageSourceFragment var8;
               if (var2) {
                  var3 = this.this$0.getPageViewModel();
                  if (var3 != null) {
                     var7 = var3.getPageState();
                  }

                  if (Intrinsics.areEqual(var7, PageState.Start.INSTANCE)) {
                     var8 = this.this$0;
                     Result.Loading var10 = (Result.Loading)var6;
                     var8.showLoading(var10.getShowLoading(), var10.isShowDialog());
                  }
               } else {
                  PageViewModel var9;
                  if (var6 instanceof Result.Success) {
                     var8 = this.this$0;
                     Result.Success var11 = (Result.Success)var6;
                     var8.showSuccess(var11.getData());
                     Object var12 = var11.getData();
                     var9 = this.this$0.getPageViewModel();
                     if (var9 != null) {
                        var7 = var9.getPageState();
                     } else {
                        var7 = null;
                     }

                     label160: {
                        BasePageData var13;
                        List var14;
                        if (!Intrinsics.areEqual(var7, PageState.Start.INSTANCE)) {
                           var4 = this.this$0.getPageViewModel();
                           var7 = var5;
                           if (var4 != null) {
                              var7 = var4.getPageState();
                           }

                           if (!Intrinsics.areEqual(var7, PageState.Refresh.INSTANCE)) {
                              if (var12 != null && var12 instanceof List) {
                                 this.this$0.doMore((List)var12);
                              } else {
                                 label158: {
                                    if (var12 != null && var12 instanceof BasePageData) {
                                       var13 = (BasePageData)var12;
                                       if (var13.getRecords() != null && var13.getRecords() instanceof List) {
                                          var8 = this.this$0;
                                          var14 = var13.getRecords();
                                          Objects.requireNonNull(var14, "null cannot be cast to non-null type kotlin.collections.List<Data>");
                                          var8.doMore(var14);
                                          break label158;
                                       }
                                    }

                                    if (var12 == null) {
                                       this.this$0.doMore((List)(new ArrayList()));
                                    }
                                 }
                              }

                              this.this$0.doSomeThing(var12);
                              break label160;
                           }
                        }

                        if (var12 != null && var12 instanceof List) {
                           this.this$0.doStart((List)var12);
                        } else {
                           label159: {
                              if (var12 != null && var12 instanceof BasePageData) {
                                 var13 = (BasePageData)var12;
                                 if (var13.getRecords() != null && var13.getRecords() instanceof List) {
                                    var8 = this.this$0;
                                    var14 = var13.getRecords();
                                    Objects.requireNonNull(var14, "null cannot be cast to non-null type kotlin.collections.List<Data>");
                                    var8.doStart(var14);
                                    break label159;
                                 }
                              }

                              if (var12 == null) {
                                 this.this$0.doStart((List)(new ArrayList()));
                              }
                           }
                        }

                        this.this$0.doSomeThing(var12);
                     }

                     var9 = this.this$0.getPageViewModel();
                     if (var9 != null) {
                        var9.setPageState((PageState)PageState.Start.INSTANCE);
                     }
                  } else if (var6 instanceof Result.NoData) {
                     var9 = this.this$0.getPageViewModel();
                     if (var9 != null) {
                        var7 = var9.getPageState();
                     } else {
                        var7 = null;
                     }

                     label155: {
                        if (!Intrinsics.areEqual(var7, PageState.Start.INSTANCE)) {
                           var9 = this.this$0.getPageViewModel();
                           if (var9 != null) {
                              var7 = var9.getPageState();
                           } else {
                              var7 = null;
                           }

                           if (!Intrinsics.areEqual(var7, PageState.Refresh.INSTANCE)) {
                              this.this$0.bindXRecyclerView().setNoMore(true);
                              break label155;
                           }
                        }

                        var3 = this.this$0.getPageViewModel();
                        var7 = var4;
                        if (var3 != null) {
                           var7 = var3.getPageState();
                        }

                        if (Intrinsics.areEqual(var7, PageState.Refresh.INSTANCE)) {
                           this.this$0.bindXRecyclerView().refreshComplete();
                        }

                        StatusView.showEmpty$default(this.this$0.getStateView(), this.this$0.getEmptyText(), this.this$0.getEmptyImage(), false, (String)null, (Function0)null, 28, (Object)null);
                     }

                     var9 = this.this$0.getPageViewModel();
                     if (var9 != null) {
                        var9.setPageState((PageState)PageState.Start.INSTANCE);
                     }
                  } else if (var6 instanceof Result.Error) {
                     var8 = this.this$0;
                     Result.Error var15 = (Result.Error)var6;
                     if (!var8.checkToLogin(var15.getCode(), var15.getMessage())) {
                        var9 = this.this$0.getPageViewModel();
                        if (var9 != null) {
                           var7 = var9.getPageState();
                        } else {
                           var7 = null;
                        }

                        label157: {
                           if (!Intrinsics.areEqual(var7, PageState.Start.INSTANCE)) {
                              var9 = this.this$0.getPageViewModel();
                              if (var9 != null) {
                                 var7 = var9.getPageState();
                              } else {
                                 var7 = null;
                              }

                              if (!Intrinsics.areEqual(var7, PageState.Refresh.INSTANCE)) {
                                 this.this$0.bindXRecyclerView().loadMoreComplete();
                                 UIExtsKt.toast((Fragment)this.this$0, R.string.load_error);
                                 break label157;
                              }
                           }

                           var5 = this.this$0.getPageViewModel();
                           var7 = var3;
                           if (var5 != null) {
                              var7 = var5.getPageState();
                           }

                           if (Intrinsics.areEqual(var7, PageState.Start.INSTANCE)) {
                              this.this$0.showError(var15.getCode(), var15.getMessage());
                           } else {
                              this.this$0.bindXRecyclerView().refreshComplete();
                              UIExtsKt.toast((Fragment)this.this$0, R.string.load_error);
                           }
                        }

                        var9 = this.this$0.getPageViewModel();
                        if (var9 != null) {
                           var9.setPageState((PageState)PageState.Start.INSTANCE);
                        }
                     }
                  }
               }

               L.dl("tp-mvvm", "PageSourceFragment observe 接收完成");
            }
         }));
      }

   }

   public void showNoNet(boolean var1) {
      super.showNoNet(var1);
      this.bindXRecyclerView().loadMoreComplete();
   }
}
