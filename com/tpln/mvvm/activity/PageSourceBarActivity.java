package com.tpln.mvvm.activity;

import android.app.Activity;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.base.widget.state.StatusView;
import com.tpln.core.databinding.ActivityFullStateLayoutBinding;
import com.tpln.core.databinding.ActivityRootStateLayoutBinding;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.FooterController;
import com.tpln.core.utils.HeaderController;
import com.tpln.mvvm.R;
import com.tpln.mvvm.bean.PageState;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.mvvm.viewmodel.PageViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H&J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\b\u0010\u001a\u001a\u00020\u0010H\u0014J!\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0002\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001f\u0010$\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010\u00162\u0006\u0010%\u001a\u00020&H\u0016¢\u0006\u0002\u0010'J\u001b\u0010(\u001a\u00020\u0010\"\u0004\b\u0002\u0010\u00012\u0006\u0010\u0014\u001a\u0002H\u0001H\u0016¢\u0006\u0002\u0010)R@\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0018\u00010\b2\u0014\u0010\u0007\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0018\u00010\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006*"},
   d2 = {"Lcom/tpln/mvvm/activity/PageSourceBarActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Data", "", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "()V", "value", "Lcom/tpln/mvvm/viewmodel/PageViewModel;", "", "pageViewModel", "getPageViewModel", "()Lcom/tpln/mvvm/viewmodel/PageViewModel;", "setPageViewModel", "(Lcom/tpln/mvvm/viewmodel/PageViewModel;)V", "bindAction", "", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "doSomeThing", "t", "getEmptyImage", "", "getEmptyText", "initData", "initView", "onDestroy", "showEmpty", "emptyText", "emptyImage", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "showError", "code", "", "message", "", "showLoading", "isShowDialog", "", "(Ljava/lang/Integer;Z)V", "showSuccess", "(Ljava/lang/Object;)V", "mvvm_release"},
   k = 1,
   mv = {1, 4, 0}
)
public abstract class PageSourceBarActivity<T extends ViewDataBinding, Data> extends UiBarStateActivity<T> {
   private PageViewModel<List<Data>> pageViewModel;

   public void bindAction() {
      this.setPageViewModel((PageViewModel)this.bindVm());
   }

   public abstract XRecyclerView bindXRecyclerView();

   public void doSomeThing(Object var1) {
   }

   public int getEmptyImage() {
      return 0;
   }

   public int getEmptyText() {
      return 0;
   }

   public final PageViewModel<List<Data>> getPageViewModel() {
      return this.pageViewModel;
   }

   public void initData() {
      PageViewModel var1 = this.pageViewModel;
      if (var1 != null) {
         var1.startLoad(R.string.laoding, this.getEmptyText(), this.getEmptyImage());
      }

   }

   public void initView() {
      this.bindXRecyclerView().setLoadingListener((XRecyclerView.LoadingListener)(new XRecyclerView.LoadingListener(this) {
         final PageSourceBarActivity this$0;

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

   protected void onDestroy() {
      super.onDestroy();
      this.bindXRecyclerView().destroy();
   }

   public final void setPageViewModel(PageViewModel<List<Data>> var1) {
      PageViewModel var2 = this.pageViewModel;
      if (var2 != null) {
         BaseViewModel var5 = (BaseViewModel)var2;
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
         BaseViewModel var4 = (BaseViewModel)var1;
         if (var4.getMData().get("page_key") != null) {
            var4.getMData().remove("page_key");
         }

         MutableLiveData var6 = new MutableLiveData();
         ((Map)var4.getMData()).put("page_key", var6);
         ((LiveData)var6).observe((LifecycleOwner)this, (Observer)(new Observer<T>(this) {
            final PageSourceBarActivity this$0;

            public {
               this.this$0 = var1;
            }

            public final void onChanged(T var1) {
               Result var9 = (Result)var1;
               boolean var4 = var9 instanceof Result.Loading;
               PageViewModel var7 = null;
               Result.Error var6 = null;
               Object var8 = null;
               PageViewModel var5 = null;
               PageState var10 = null;
               PageSourceBarActivity var11;
               if (var4) {
                  var5 = this.this$0.getPageViewModel();
                  if (var5 != null) {
                     var10 = var5.getPageState();
                  }

                  if (Intrinsics.areEqual(var10, PageState.Start.INSTANCE)) {
                     var11 = this.this$0;
                     Result.Loading var14 = (Result.Loading)var9;
                     var11.showLoading(var14.getShowLoading(), var14.isShowDialog());
                  }
               } else {
                  PageViewModel var12;
                  if (var9 instanceof Result.Success) {
                     Object var15 = ((Result.Success)var9).getData();
                     this.this$0.showSuccess(var15);
                     var12 = this.this$0.getPageViewModel();
                     if (var12 != null) {
                        var10 = var12.getPageState();
                     } else {
                        var10 = null;
                     }

                     label163: {
                        int var2;
                        int var3;
                        RecyclerView.Adapter var13;
                        BaseRVSimpleAdapter var16;
                        if (!Intrinsics.areEqual(var10, PageState.Start.INSTANCE)) {
                           var12 = this.this$0.getPageViewModel();
                           if (var12 != null) {
                              var10 = var12.getPageState();
                           } else {
                              var10 = null;
                           }

                           if (!Intrinsics.areEqual(var10, PageState.Refresh.INSTANCE)) {
                              if (var15 instanceof List) {
                                 this.this$0.bindXRecyclerView().loadMoreComplete();
                                 var13 = this.this$0.bindXRecyclerView().getAdapter();
                                 if (!(var13 instanceof BaseRVSimpleAdapter)) {
                                    var13 = var7;
                                 }

                                 var16 = (BaseRVSimpleAdapter)var13;
                                 if (var16 != null) {
                                    var16.addMoreData((List)var15);
                                 }

                                 var3 = ((List)var15).size();
                                 var12 = this.this$0.getPageViewModel();
                                 if (var12 != null) {
                                    var2 = var12.getPageSize();
                                 } else {
                                    var2 = 0;
                                 }

                                 if (var3 >= var2) {
                                    this.this$0.bindXRecyclerView().setNoMore(false);
                                    var12 = this.this$0.getPageViewModel();
                                    if (var12 != null) {
                                       var12.inCreaseIndex();
                                    }
                                 } else {
                                    this.this$0.bindXRecyclerView().setNoMore(true);
                                 }
                              }

                              this.this$0.doSomeThing(var15);
                              break label163;
                           }
                        }

                        this.this$0.bindXRecyclerView().refreshComplete();
                        if (var15 != null && var15 instanceof List) {
                           var13 = this.this$0.bindXRecyclerView().getAdapter();
                           if (!(var13 instanceof BaseRVSimpleAdapter)) {
                              var13 = var6;
                           }

                           var16 = (BaseRVSimpleAdapter)var13;
                           if (var16 != null) {
                              var16.setData((List)var15);
                           }

                           var3 = ((List)var15).size();
                           var12 = this.this$0.getPageViewModel();
                           if (var12 != null) {
                              var2 = var12.getPageSize();
                           } else {
                              var2 = 0;
                           }

                           if (var3 >= var2) {
                              this.this$0.bindXRecyclerView().setNoMore(false);
                              var12 = this.this$0.getPageViewModel();
                              if (var12 != null) {
                                 var12.inCreaseIndex();
                              }
                           } else {
                              this.this$0.bindXRecyclerView().setNoMore(true);
                           }
                        }

                        this.this$0.doSomeThing(var15);
                     }

                     var12 = this.this$0.getPageViewModel();
                     if (var12 != null) {
                        var12.setPageState((PageState)PageState.Start.INSTANCE);
                     }
                  } else if (var9 instanceof Result.NoData) {
                     var12 = this.this$0.getPageViewModel();
                     if (var12 != null) {
                        var10 = var12.getPageState();
                     } else {
                        var10 = null;
                     }

                     label167: {
                        if (!Intrinsics.areEqual(var10, PageState.Start.INSTANCE)) {
                           var12 = this.this$0.getPageViewModel();
                           if (var12 != null) {
                              var10 = var12.getPageState();
                           } else {
                              var10 = null;
                           }

                           if (!Intrinsics.areEqual(var10, PageState.Refresh.INSTANCE)) {
                              this.this$0.bindXRecyclerView().loadMoreComplete();
                              break label167;
                           }
                        }

                        var5 = this.this$0.getPageViewModel();
                        var10 = (PageState)var8;
                        if (var5 != null) {
                           var10 = var5.getPageState();
                        }

                        if (Intrinsics.areEqual(var10, PageState.Refresh.INSTANCE)) {
                           this.this$0.bindXRecyclerView().refreshComplete();
                        }

                        var11 = this.this$0;
                        if (!(var11 instanceof HeaderController) && !(var11 instanceof FooterController)) {
                           StatusView.showEmpty$default(((ActivityFullStateLayoutBinding)var11.getRootBinding()).stateView, this.this$0.getEmptyText(), this.this$0.getEmptyImage(), false, (String)null, (Function0)null, 28, (Object)null);
                        } else {
                           StatusView.showEmpty$default(((ActivityRootStateLayoutBinding)var11.getRootBinding()).stateView, this.this$0.getEmptyText(), this.this$0.getEmptyImage(), false, (String)null, (Function0)null, 28, (Object)null);
                        }
                     }

                     var12 = this.this$0.getPageViewModel();
                     if (var12 != null) {
                        var12.setPageState((PageState)PageState.Start.INSTANCE);
                     }
                  } else if (var9 instanceof Result.Error) {
                     var11 = this.this$0;
                     var6 = (Result.Error)var9;
                     if (!var11.checkToLogin(var6.getCode(), var6.getMessage())) {
                        var12 = this.this$0.getPageViewModel();
                        if (var12 != null) {
                           var10 = var12.getPageState();
                        } else {
                           var10 = null;
                        }

                        label169: {
                           if (!Intrinsics.areEqual(var10, PageState.Start.INSTANCE)) {
                              var12 = this.this$0.getPageViewModel();
                              if (var12 != null) {
                                 var10 = var12.getPageState();
                              } else {
                                 var10 = null;
                              }

                              if (!Intrinsics.areEqual(var10, PageState.Refresh.INSTANCE)) {
                                 this.this$0.bindXRecyclerView().loadMoreComplete();
                                 UIExtsKt.toast((Activity)this.this$0, R.string.load_error);
                                 break label169;
                              }
                           }

                           var7 = this.this$0.getPageViewModel();
                           var10 = var5;
                           if (var7 != null) {
                              var10 = var7.getPageState();
                           }

                           if (Intrinsics.areEqual(var10, PageState.Start.INSTANCE)) {
                              this.this$0.showError(var6.getCode(), var6.getMessage());
                           } else {
                              this.this$0.bindXRecyclerView().refreshComplete();
                              UIExtsKt.toast((Activity)this.this$0, R.string.load_error);
                           }

                           this.this$0.showError(var6.getCode(), var6.getMessage());
                        }

                        var12 = this.this$0.getPageViewModel();
                        if (var12 != null) {
                           var12.setPageState((PageState)PageState.Start.INSTANCE);
                        }
                     }
                  }
               }

            }
         }));
      }

   }

   public void showEmpty(Integer var1, Integer var2) {
      PageViewModel var3 = this.pageViewModel;
      Object var4 = null;
      PageState var8;
      if (var3 != null) {
         var8 = var3.getPageState();
      } else {
         var8 = null;
      }

      if (Intrinsics.areEqual(var8, PageState.Start.INSTANCE)) {
         super.showEmpty(var1, var2);
      } else {
         PageViewModel var6 = this.pageViewModel;
         PageState var5 = (PageState)var4;
         if (var6 != null) {
            var5 = var6.getPageState();
         }

         if (Intrinsics.areEqual(var5, PageState.Refresh.INSTANCE)) {
            this.bindXRecyclerView().refreshComplete();
         } else {
            this.bindXRecyclerView().loadMoreComplete();
         }
      }

      PageViewModel var7 = this.pageViewModel;
      if (var7 != null) {
         var7.setPageState((PageState)PageState.Start.INSTANCE);
      }

   }

   public void showError(long var1, String var3) {
      PageViewModel var4 = this.pageViewModel;
      Object var5 = null;
      PageState var7;
      if (var4 != null) {
         var7 = var4.getPageState();
      } else {
         var7 = null;
      }

      if (Intrinsics.areEqual(var7, PageState.Start.INSTANCE)) {
         super.showError(var1, var3);
      } else {
         var4 = this.pageViewModel;
         PageState var6 = (PageState)var5;
         if (var4 != null) {
            var6 = var4.getPageState();
         }

         if (Intrinsics.areEqual(var6, PageState.Refresh.INSTANCE)) {
            this.bindXRecyclerView().refreshComplete();
         } else {
            this.bindXRecyclerView().loadMoreComplete();
         }

         UIExtsKt.toast((Activity)this, R.string.load_error);
      }

      PageViewModel var8 = this.pageViewModel;
      if (var8 != null) {
         var8.setPageState((PageState)PageState.Start.INSTANCE);
      }

   }

   public void showLoading(Integer var1, boolean var2) {
      PageViewModel var3 = this.pageViewModel;
      PageState var4;
      if (var3 != null) {
         var4 = var3.getPageState();
      } else {
         var4 = null;
      }

      if (Intrinsics.areEqual(var4, PageState.Start.INSTANCE)) {
         super.showLoading(var1, var2);
      }

   }

   public <T> void showSuccess(T var1) {
      PageViewModel var6 = this.pageViewModel;
      if (var6 != null) {
         super.showSuccess(var1);
         boolean var2 = Intrinsics.areEqual(var6.getPageState(), PageState.Start.INSTANCE);
         Object var5 = null;
         RecyclerView.Adapter var4 = null;
         RecyclerView.Adapter var3 = null;
         BaseRVSimpleAdapter var8;
         if (var2) {
            if (var1 != null && var1 instanceof List) {
               var4 = this.bindXRecyclerView().getAdapter();
               if (var4 instanceof BaseRVSimpleAdapter) {
                  var3 = var4;
               }

               var8 = (BaseRVSimpleAdapter)var3;
               if (var8 != null) {
                  var8.setData((List)var1);
               }

               if (((List)var1).size() >= var6.getPageSize()) {
                  this.bindXRecyclerView().setNoMore(false);
                  var6.inCreaseIndex();
               } else {
                  this.bindXRecyclerView().setNoMore(true);
               }
            }
         } else if (var1 instanceof List) {
            if (Intrinsics.areEqual(var6.getPageState(), PageState.Refresh.INSTANCE)) {
               this.bindXRecyclerView().refreshComplete();
               var3 = this.bindXRecyclerView().getAdapter();
               if (!(var3 instanceof BaseRVSimpleAdapter)) {
                  var3 = (RecyclerView.Adapter)var5;
               }

               var8 = (BaseRVSimpleAdapter)var3;
               if (var8 != null) {
                  var8.setData((List)var1);
               }
            } else {
               this.bindXRecyclerView().loadMoreComplete();
               var3 = this.bindXRecyclerView().getAdapter();
               if (!(var3 instanceof BaseRVSimpleAdapter)) {
                  var3 = var4;
               }

               var8 = (BaseRVSimpleAdapter)var3;
               if (var8 != null) {
                  var8.addMoreData((List)var1);
               }
            }

            if (((List)var1).size() >= var6.getPageSize()) {
               this.bindXRecyclerView().setNoMore(false);
               var6.inCreaseIndex();
            } else {
               this.bindXRecyclerView().setNoMore(true);
            }
         }

         PageViewModel var7 = this.pageViewModel;
         if (var7 != null) {
            var7.setPageState((PageState)PageState.Start.INSTANCE);
         }
      }

   }
}
