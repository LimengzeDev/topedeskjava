package com.tpln.view.adapter.adapterHelper;

import androidx.recyclerview.widget.DiffUtil;
import com.tpln.view.adapter.adapterHelper.entity.node.BaseExpandNode;
import com.tpln.view.adapter.adapterHelper.entity.node.BaseNode;
import com.tpln.view.adapter.adapterHelper.entity.node.NodeFooterImp;
import com.tpln.view.adapter.adapterHelper.provider.BaseItemProvider;
import com.tpln.view.adapter.adapterHelper.provider.BaseNodeProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J\u0016\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012J2\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J<\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J2\u0010\u001e\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J2\u0010\u001f\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J<\u0010\u001f\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010 \u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J2\u0010!\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007JR\u0010\"\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\u00192\b\b\u0002\u0010$\u001a\u00020\u00192\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001cH\u0007J2\u0010'\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\u000e\u0010(\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0002J\u0010\u0010(\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\bJ-\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0002\u0010-J\u0010\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\bH\u0014J\u0016\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002J\u001e\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002J$\u00100\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fJ\u0016\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0002J\u0016\u00103\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\bJ\u001c\u00105\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fJ\u001e\u00106\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002J\u0010\u00107\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u00108\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0010\u00109\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002J\u0018\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\u001e\u0010<\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020>2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0016J\u0018\u0010<\u001a\u00020\u000b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016J\u0018\u0010?\u001a\u00020\u000b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fH\u0016J\u0018\u0010@\u001a\u00020\u000b2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H\u0016R\u001e\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"},
   d2 = {"Lcom/tpln/view/adapter/adapterHelper/BaseNodeAdapter;", "Lcom/tpln/view/adapter/adapterHelper/BaseProviderMultiAdapter;", "Lcom/tpln/view/adapter/adapterHelper/entity/node/BaseNode;", "nodeList", "", "(Ljava/util/List;)V", "fullSpanNodeTypeSet", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "addData", "", "data", "position", "newData", "", "addFooterNodeProvider", "provider", "Lcom/tpln/view/adapter/adapterHelper/provider/BaseNodeProvider;", "addFullSpanNodeProvider", "addItemProvider", "Lcom/tpln/view/adapter/adapterHelper/provider/BaseItemProvider;", "addNodeProvider", "collapse", "animate", "", "notify", "parentPayload", "", "isChangeChildCollapse", "collapseAndChild", "expand", "isChangeChildExpand", "expandAndChild", "expandAndCollapseOther", "isExpandedChild", "isCollapseChild", "expandPayload", "collapsePayload", "expandOrCollapse", "findParentNode", "node", "flatData", "list", "isExpanded", "(Ljava/util/Collection;Ljava/lang/Boolean;)Ljava/util/List;", "isFixedViewType", "type", "nodeAddData", "parentNode", "childIndex", "nodeRemoveData", "childNode", "nodeReplaceChildData", "nodeSetData", "removeAt", "removeChildAt", "removeNodesAt", "setData", "index", "setDiffNewData", "diffResult", "Landroidx/recyclerview/widget/DiffUtil$DiffResult;", "setList", "setNewInstance", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseNodeAdapter extends BaseProviderMultiAdapter<BaseNode> {
   private final HashSet<Integer> fullSpanNodeTypeSet;

   public BaseNodeAdapter() {
      this((List)null, 1, (DefaultConstructorMarker)null);
   }

   public BaseNodeAdapter(List<BaseNode> var1) {
      super((List)null);
      this.fullSpanNodeTypeSet = new HashSet();
      Collection var3 = (Collection)var1;
      boolean var2;
      if (var3 != null && !var3.isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         var1 = flatData$default(this, var3, (Boolean)null, 2, (Object)null);
         this.getData().addAll((Collection)var1);
      }

   }

   // $FF: synthetic method
   public BaseNodeAdapter(List var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   private final int collapse(int var1, boolean var2, boolean var3, boolean var4, Object var5) {
      BaseNode var7 = (BaseNode)this.getData().get(var1);
      if (var7 instanceof BaseExpandNode) {
         BaseExpandNode var8 = (BaseExpandNode)var7;
         if (var8.isExpanded()) {
            int var6 = var1 + this.getHeaderLayoutCount();
            var8.setExpanded(false);
            Collection var12 = (Collection)var7.getChildNode();
            boolean var9;
            if (var12 != null && !var12.isEmpty()) {
               var9 = false;
            } else {
               var9 = true;
            }

            if (var9) {
               this.notifyItemChanged(var6, var5);
               return 0;
            }

            List var10 = var7.getChildNode();
            Intrinsics.checkNotNull(var10);
            var12 = (Collection)var10;
            Boolean var11;
            if (var2) {
               var11 = false;
            } else {
               var11 = null;
            }

            var10 = this.flatData(var12, var11);
            var1 = var10.size();
            this.getData().removeAll((Collection)var10);
            if (var4) {
               if (var3) {
                  this.notifyItemChanged(var6, var5);
                  this.notifyItemRangeRemoved(var6 + 1, var1);
               } else {
                  this.notifyDataSetChanged();
               }
            }

            return var1;
         }
      }

      return 0;
   }

   // $FF: synthetic method
   public static int collapse$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, Object var4, int var5, Object var6) {
      if (var6 == null) {
         if ((var5 & 2) != 0) {
            var2 = true;
         }

         if ((var5 & 4) != 0) {
            var3 = true;
         }

         if ((var5 & 8) != 0) {
            var4 = null;
         }

         return var0.collapse(var1, var2, var3, var4);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
      }
   }

   // $FF: synthetic method
   static int collapse$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, boolean var4, Object var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = true;
         }

         if ((var6 & 8) != 0) {
            var4 = true;
         }

         if ((var6 & 16) != 0) {
            var5 = null;
         }

         return var0.collapse(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapse");
      }
   }

   // $FF: synthetic method
   public static int collapseAndChild$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, Object var4, int var5, Object var6) {
      if (var6 == null) {
         if ((var5 & 2) != 0) {
            var2 = true;
         }

         if ((var5 & 4) != 0) {
            var3 = true;
         }

         if ((var5 & 8) != 0) {
            var4 = null;
         }

         return var0.collapseAndChild(var1, var2, var3, var4);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: collapseAndChild");
      }
   }

   private final int expand(int var1, boolean var2, boolean var3, boolean var4, Object var5) {
      BaseNode var8 = (BaseNode)this.getData().get(var1);
      if (var8 instanceof BaseExpandNode) {
         BaseExpandNode var9 = (BaseExpandNode)var8;
         if (!var9.isExpanded()) {
            int var7 = this.getHeaderLayoutCount() + var1;
            var9.setExpanded(true);
            Collection var13 = (Collection)var8.getChildNode();
            boolean var6;
            if (var13 != null && !var13.isEmpty()) {
               var6 = false;
            } else {
               var6 = true;
            }

            if (var6) {
               this.notifyItemChanged(var7, var5);
               return 0;
            }

            List var11 = var8.getChildNode();
            Intrinsics.checkNotNull(var11);
            var13 = (Collection)var11;
            Boolean var12;
            if (var2) {
               var12 = true;
            } else {
               var12 = null;
            }

            var11 = this.flatData(var13, var12);
            int var10 = var11.size();
            this.getData().addAll(var1 + 1, (Collection)var11);
            if (var4) {
               if (var3) {
                  this.notifyItemChanged(var7, var5);
                  this.notifyItemRangeInserted(var7 + 1, var10);
               } else {
                  this.notifyDataSetChanged();
               }
            }

            return var10;
         }
      }

      return 0;
   }

   // $FF: synthetic method
   public static int expand$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, Object var4, int var5, Object var6) {
      if (var6 == null) {
         if ((var5 & 2) != 0) {
            var2 = true;
         }

         if ((var5 & 4) != 0) {
            var3 = true;
         }

         if ((var5 & 8) != 0) {
            var4 = null;
         }

         return var0.expand(var1, var2, var3, var4);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
      }
   }

   // $FF: synthetic method
   static int expand$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, boolean var4, Object var5, int var6, Object var7) {
      if (var7 == null) {
         if ((var6 & 2) != 0) {
            var2 = false;
         }

         if ((var6 & 4) != 0) {
            var3 = true;
         }

         if ((var6 & 8) != 0) {
            var4 = true;
         }

         if ((var6 & 16) != 0) {
            var5 = null;
         }

         return var0.expand(var1, var2, var3, var4, var5);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expand");
      }
   }

   // $FF: synthetic method
   public static int expandAndChild$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, Object var4, int var5, Object var6) {
      if (var6 == null) {
         if ((var5 & 2) != 0) {
            var2 = true;
         }

         if ((var5 & 4) != 0) {
            var3 = true;
         }

         if ((var5 & 8) != 0) {
            var4 = null;
         }

         return var0.expandAndChild(var1, var2, var3, var4);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndChild");
      }
   }

   // $FF: synthetic method
   public static void expandAndCollapseOther$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, boolean var4, boolean var5, Object var6, Object var7, int var8, Object var9) {
      if (var9 == null) {
         if ((var8 & 2) != 0) {
            var2 = false;
         }

         boolean var10 = true;
         if ((var8 & 4) != 0) {
            var3 = true;
         }

         if ((var8 & 8) != 0) {
            var4 = true;
         }

         if ((var8 & 16) != 0) {
            var5 = var10;
         }

         var9 = null;
         if ((var8 & 32) != 0) {
            var6 = null;
         }

         if ((var8 & 64) != 0) {
            var7 = var9;
         }

         var0.expandAndCollapseOther(var1, var2, var3, var4, var5, var6, var7);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandAndCollapseOther");
      }
   }

   // $FF: synthetic method
   public static int expandOrCollapse$default(BaseNodeAdapter var0, int var1, boolean var2, boolean var3, Object var4, int var5, Object var6) {
      if (var6 == null) {
         if ((var5 & 2) != 0) {
            var2 = true;
         }

         if ((var5 & 4) != 0) {
            var3 = true;
         }

         if ((var5 & 8) != 0) {
            var4 = null;
         }

         return var0.expandOrCollapse(var1, var2, var3, var4);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: expandOrCollapse");
      }
   }

   private final List<BaseNode> flatData(Collection<? extends BaseNode> var1, Boolean var2) {
      ArrayList var6 = new ArrayList();
      Iterator var9 = var1.iterator();

      while(var9.hasNext()) {
         BaseNode var7 = (BaseNode)var9.next();
         var6.add(var7);
         boolean var5 = var7 instanceof BaseExpandNode;
         boolean var4 = false;
         boolean var3 = false;
         Collection var8;
         if (var5) {
            if (Intrinsics.areEqual((Object)var2, (Object)true) || ((BaseExpandNode)var7).isExpanded()) {
               var8 = (Collection)var7.getChildNode();
               if (var8 == null || var8.isEmpty()) {
                  var3 = true;
               }

               if (!var3) {
                  var6.addAll((Collection)this.flatData(var8, var2));
               }
            }

            if (var2 != null) {
               var5 = var2;
               ((BaseExpandNode)var7).setExpanded(var5);
            }
         } else {
            label47: {
               var8 = (Collection)var7.getChildNode();
               if (var8 != null) {
                  var3 = var4;
                  if (!var8.isEmpty()) {
                     break label47;
                  }
               }

               var3 = true;
            }

            if (!var3) {
               var6.addAll((Collection)this.flatData(var8, var2));
            }
         }

         if (var7 instanceof NodeFooterImp) {
            var7 = ((NodeFooterImp)var7).getFooterNode();
            if (var7 != null) {
               var6.add(var7);
            }
         }
      }

      return (List)var6;
   }

   // $FF: synthetic method
   static List flatData$default(BaseNodeAdapter var0, Collection var1, Boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = null;
         }

         return var0.flatData(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
      }
   }

   private final int removeChildAt(int var1) {
      int var2 = this.getData().size();
      byte var3 = 0;
      if (var1 >= var2) {
         return 0;
      } else {
         BaseNode var4 = (BaseNode)this.getData().get(var1);
         Collection var5 = (Collection)var4.getChildNode();
         boolean var6;
         if (var5 != null && !var5.isEmpty()) {
            var6 = false;
         } else {
            var6 = true;
         }

         var1 = var3;
         if (!var6) {
            List var7;
            if (var4 instanceof BaseExpandNode) {
               var1 = var3;
               if (((BaseExpandNode)var4).isExpanded()) {
                  var7 = var4.getChildNode();
                  Intrinsics.checkNotNull(var7);
                  var7 = flatData$default(this, (Collection)var7, (Boolean)null, 2, (Object)null);
                  this.getData().removeAll((Collection)var7);
                  var1 = var7.size();
               }
            } else {
               var7 = var4.getChildNode();
               Intrinsics.checkNotNull(var7);
               var7 = flatData$default(this, (Collection)var7, (Boolean)null, 2, (Object)null);
               this.getData().removeAll((Collection)var7);
               var1 = var7.size();
            }
         }

         return var1;
      }
   }

   private final int removeNodesAt(int var1) {
      if (var1 >= this.getData().size()) {
         return 0;
      } else {
         int var2 = this.removeChildAt(var1);
         this.getData().remove(var1);
         int var3 = var2 + 1;
         BaseNode var4 = (BaseNode)this.getData().get(var1);
         var2 = var3;
         if (var4 instanceof NodeFooterImp) {
            var2 = var3;
            if (((NodeFooterImp)var4).getFooterNode() != null) {
               this.getData().remove(var1);
               var2 = var3 + 1;
            }
         }

         return var2;
      }
   }

   public void addData(int var1, BaseNode var2) {
      Intrinsics.checkNotNullParameter(var2, "data");
      this.addData(var1, (Collection)CollectionsKt.arrayListOf(new BaseNode[]{var2}));
   }

   public void addData(int var1, Collection<? extends BaseNode> var2) {
      Intrinsics.checkNotNullParameter(var2, "newData");
      super.addData(var1, (Collection)flatData$default(this, var2, (Boolean)null, 2, (Object)null));
   }

   public void addData(BaseNode var1) {
      Intrinsics.checkNotNullParameter(var1, "data");
      this.addData((Collection)CollectionsKt.arrayListOf(new BaseNode[]{var1}));
   }

   public void addData(Collection<? extends BaseNode> var1) {
      Intrinsics.checkNotNullParameter(var1, "newData");
      super.addData((Collection)flatData$default(this, var1, (Boolean)null, 2, (Object)null));
   }

   public final void addFooterNodeProvider(BaseNodeProvider var1) {
      Intrinsics.checkNotNullParameter(var1, "provider");
      this.addFullSpanNodeProvider(var1);
   }

   public final void addFullSpanNodeProvider(BaseNodeProvider var1) {
      Intrinsics.checkNotNullParameter(var1, "provider");
      this.fullSpanNodeTypeSet.add(var1.getItemViewType());
      this.addItemProvider((BaseItemProvider)var1);
   }

   public void addItemProvider(BaseItemProvider<BaseNode> var1) {
      Intrinsics.checkNotNullParameter(var1, "provider");
      if (var1 instanceof BaseNodeProvider) {
         super.addItemProvider(var1);
      } else {
         throw new IllegalStateException("Please add BaseNodeProvider, no BaseItemProvider!");
      }
   }

   public final void addNodeProvider(BaseNodeProvider var1) {
      Intrinsics.checkNotNullParameter(var1, "provider");
      this.addItemProvider((BaseItemProvider)var1);
   }

   public final int collapse(int var1) {
      return collapse$default(this, var1, false, false, (Object)null, 14, (Object)null);
   }

   public final int collapse(int var1, boolean var2) {
      return collapse$default(this, var1, var2, false, (Object)null, 12, (Object)null);
   }

   public final int collapse(int var1, boolean var2, boolean var3) {
      return collapse$default(this, var1, var2, var3, (Object)null, 8, (Object)null);
   }

   public final int collapse(int var1, boolean var2, boolean var3, Object var4) {
      return this.collapse(var1, false, var2, var3, var4);
   }

   public final int collapseAndChild(int var1) {
      return collapseAndChild$default(this, var1, false, false, (Object)null, 14, (Object)null);
   }

   public final int collapseAndChild(int var1, boolean var2) {
      return collapseAndChild$default(this, var1, var2, false, (Object)null, 12, (Object)null);
   }

   public final int collapseAndChild(int var1, boolean var2, boolean var3) {
      return collapseAndChild$default(this, var1, var2, var3, (Object)null, 8, (Object)null);
   }

   public final int collapseAndChild(int var1, boolean var2, boolean var3, Object var4) {
      return this.collapse(var1, true, var2, var3, var4);
   }

   public final int expand(int var1) {
      return expand$default(this, var1, false, false, (Object)null, 14, (Object)null);
   }

   public final int expand(int var1, boolean var2) {
      return expand$default(this, var1, var2, false, (Object)null, 12, (Object)null);
   }

   public final int expand(int var1, boolean var2, boolean var3) {
      return expand$default(this, var1, var2, var3, (Object)null, 8, (Object)null);
   }

   public final int expand(int var1, boolean var2, boolean var3, Object var4) {
      return this.expand(var1, false, var2, var3, var4);
   }

   public final int expandAndChild(int var1) {
      return expandAndChild$default(this, var1, false, false, (Object)null, 14, (Object)null);
   }

   public final int expandAndChild(int var1, boolean var2) {
      return expandAndChild$default(this, var1, var2, false, (Object)null, 12, (Object)null);
   }

   public final int expandAndChild(int var1, boolean var2, boolean var3) {
      return expandAndChild$default(this, var1, var2, var3, (Object)null, 8, (Object)null);
   }

   public final int expandAndChild(int var1, boolean var2, boolean var3, Object var4) {
      return this.expand(var1, true, var2, var3, var4);
   }

   public final void expandAndCollapseOther(int var1) {
      expandAndCollapseOther$default(this, var1, false, false, false, false, (Object)null, (Object)null, 126, (Object)null);
   }

   public final void expandAndCollapseOther(int var1, boolean var2) {
      expandAndCollapseOther$default(this, var1, var2, false, false, false, (Object)null, (Object)null, 124, (Object)null);
   }

   public final void expandAndCollapseOther(int var1, boolean var2, boolean var3) {
      expandAndCollapseOther$default(this, var1, var2, var3, false, false, (Object)null, (Object)null, 120, (Object)null);
   }

   public final void expandAndCollapseOther(int var1, boolean var2, boolean var3, boolean var4) {
      expandAndCollapseOther$default(this, var1, var2, var3, var4, false, (Object)null, (Object)null, 112, (Object)null);
   }

   public final void expandAndCollapseOther(int var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      expandAndCollapseOther$default(this, var1, var2, var3, var4, var5, (Object)null, (Object)null, 96, (Object)null);
   }

   public final void expandAndCollapseOther(int var1, boolean var2, boolean var3, boolean var4, boolean var5, Object var6) {
      expandAndCollapseOther$default(this, var1, var2, var3, var4, var5, var6, (Object)null, 64, (Object)null);
   }

   public final void expandAndCollapseOther(int var1, boolean var2, boolean var3, boolean var4, boolean var5, Object var6, Object var7) {
      int var12 = this.expand(var1, var2, var4, var5, var6);
      if (var12 != 0) {
         int var13 = this.findParentNode(var1);
         byte var10 = 0;
         int var8;
         if (var13 == -1) {
            var8 = 0;
         } else {
            var8 = var13 + 1;
         }

         int var9;
         if (var1 - var8 > 0) {
            var9 = var8;
            var8 = var1;
            var1 = var9;

            int var11;
            do {
               var9 = this.collapse(var1, var3, var4, var5, var7);
               var11 = var1 + 1;
               var9 = var8 - var9;
               var8 = var9;
               var1 = var11;
            } while(var11 < var9);

            var8 = var9;
         } else {
            var8 = var1;
         }

         if (var13 == -1) {
            var1 = this.getData().size() - 1;
         } else {
            List var14 = ((BaseNode)this.getData().get(var13)).getChildNode();
            var1 = var10;
            if (var14 != null) {
               var1 = var14.size();
            }

            var1 = var13 + var1 + var12;
         }

         var8 += var12;
         if (var8 < var1) {
            ++var8;

            while(var8 <= var1) {
               var9 = this.collapse(var8, var3, var4, var5, var7);
               ++var8;
               var1 -= var9;
            }
         }

      }
   }

   public final int expandOrCollapse(int var1) {
      return expandOrCollapse$default(this, var1, false, false, (Object)null, 14, (Object)null);
   }

   public final int expandOrCollapse(int var1, boolean var2) {
      return expandOrCollapse$default(this, var1, var2, false, (Object)null, 12, (Object)null);
   }

   public final int expandOrCollapse(int var1, boolean var2, boolean var3) {
      return expandOrCollapse$default(this, var1, var2, var3, (Object)null, 8, (Object)null);
   }

   public final int expandOrCollapse(int var1, boolean var2, boolean var3, Object var4) {
      BaseNode var5 = (BaseNode)this.getData().get(var1);
      if (var5 instanceof BaseExpandNode) {
         if (((BaseExpandNode)var5).isExpanded()) {
            var1 = this.collapse(var1, false, var2, var3, var4);
         } else {
            var1 = this.expand(var1, false, var2, var3, var4);
         }

         return var1;
      } else {
         return 0;
      }
   }

   public final int findParentNode(int var1) {
      if (var1 == 0) {
         return -1;
      } else {
         BaseNode var5 = (BaseNode)this.getData().get(var1);
         --var1;

         while(-1 < var1) {
            List var4 = ((BaseNode)this.getData().get(var1)).getChildNode();
            boolean var3 = false;
            boolean var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.contains(var5)) {
                  var2 = true;
               }
            }

            if (var2) {
               return var1;
            }

            --var1;
         }

         return -1;
      }
   }

   public final int findParentNode(BaseNode var1) {
      Intrinsics.checkNotNullParameter(var1, "node");
      int var2 = this.getData().indexOf(var1);
      if (var2 != -1 && var2 != 0) {
         --var2;

         while(-1 < var2) {
            List var5 = ((BaseNode)this.getData().get(var2)).getChildNode();
            boolean var4 = false;
            boolean var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.contains(var1)) {
                  var3 = true;
               }
            }

            if (var3) {
               return var2;
            }

            --var2;
         }
      }

      return -1;
   }

   protected boolean isFixedViewType(int var1) {
      boolean var2;
      if (!super.isFixedViewType(var1) && !this.fullSpanNodeTypeSet.contains(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public final void nodeAddData(BaseNode var1, int var2, BaseNode var3) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      Intrinsics.checkNotNullParameter(var3, "data");
      List var4 = var1.getChildNode();
      if (var4 != null) {
         var4.add(var2, var3);
         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            return;
         }

         this.addData(this.getData().indexOf(var1) + 1 + var2, var3);
      }

   }

   public final void nodeAddData(BaseNode var1, int var2, Collection<? extends BaseNode> var3) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      Intrinsics.checkNotNullParameter(var3, "newData");
      List var4 = var1.getChildNode();
      if (var4 != null) {
         var4.addAll(var2, var3);
         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            return;
         }

         this.addData(this.getData().indexOf(var1) + 1 + var2, var3);
      }

   }

   public final void nodeAddData(BaseNode var1, BaseNode var2) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      Intrinsics.checkNotNullParameter(var2, "data");
      List var3 = var1.getChildNode();
      if (var3 != null) {
         var3.add(var2);
         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            return;
         }

         this.addData(this.getData().indexOf(var1) + var3.size(), var2);
      }

   }

   public final void nodeRemoveData(BaseNode var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      List var3 = var1.getChildNode();
      if (var3 != null) {
         if (var2 >= var3.size()) {
            return;
         }

         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            var3.remove(var2);
            return;
         }

         this.remove(this.getData().indexOf(var1) + 1 + var2);
         var1 = (BaseNode)var3.remove(var2);
      }

   }

   public final void nodeRemoveData(BaseNode var1, BaseNode var2) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      Intrinsics.checkNotNullParameter(var2, "childNode");
      List var3 = var1.getChildNode();
      if (var3 != null) {
         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            var3.remove(var2);
            return;
         }

         this.remove(var2);
         var3.remove(var2);
      }

   }

   public final void nodeReplaceChildData(BaseNode var1, Collection<? extends BaseNode> var2) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      Intrinsics.checkNotNullParameter(var2, "newData");
      List var5 = var1.getChildNode();
      if (var5 != null) {
         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            var5.clear();
            var5.addAll(var2);
            return;
         }

         int var4 = this.getData().indexOf(var1);
         int var3 = this.removeChildAt(var4);
         var5.clear();
         var5.addAll(var2);
         List var6 = flatData$default(this, var2, (Boolean)null, 2, (Object)null);
         List var7 = this.getData();
         ++var4;
         var7.addAll(var4, (Collection)var6);
         var4 += this.getHeaderLayoutCount();
         if (var3 == var6.size()) {
            this.notifyItemRangeChanged(var4, var3);
         } else {
            this.notifyItemRangeRemoved(var4, var3);
            this.notifyItemRangeInserted(var4, var6.size());
         }
      }

   }

   public final void nodeSetData(BaseNode var1, int var2, BaseNode var3) {
      Intrinsics.checkNotNullParameter(var1, "parentNode");
      Intrinsics.checkNotNullParameter(var3, "data");
      List var4 = var1.getChildNode();
      if (var4 != null) {
         if (var2 >= var4.size()) {
            return;
         }

         if (var1 instanceof BaseExpandNode && !((BaseExpandNode)var1).isExpanded()) {
            var4.set(var2, var3);
            return;
         }

         this.setData(this.getData().indexOf(var1) + 1 + var2, var3);
         var4.set(var2, var3);
      }

   }

   public void removeAt(int var1) {
      int var2 = this.removeNodesAt(var1);
      this.notifyItemRangeRemoved(var1 + this.getHeaderLayoutCount(), var2);
      this.compatibilityDataSizeChanged(0);
   }

   public void setData(int var1, BaseNode var2) {
      Intrinsics.checkNotNullParameter(var2, "data");
      int var3 = this.removeNodesAt(var1);
      List var4 = flatData$default(this, (Collection)CollectionsKt.arrayListOf(new BaseNode[]{var2}), (Boolean)null, 2, (Object)null);
      this.getData().addAll(var1, (Collection)var4);
      if (var3 == var4.size()) {
         this.notifyItemRangeChanged(var1 + this.getHeaderLayoutCount(), var3);
      } else {
         this.notifyItemRangeRemoved(this.getHeaderLayoutCount() + var1, var3);
         this.notifyItemRangeInserted(var1 + this.getHeaderLayoutCount(), var4.size());
      }

   }

   public void setDiffNewData(DiffUtil.DiffResult var1, List<BaseNode> var2) {
      Intrinsics.checkNotNullParameter(var1, "diffResult");
      Intrinsics.checkNotNullParameter(var2, "list");
      if (this.hasEmptyView()) {
         this.setNewInstance(var2);
      } else {
         super.setDiffNewData(var1, flatData$default(this, (Collection)var2, (Boolean)null, 2, (Object)null));
      }
   }

   public void setDiffNewData(List<BaseNode> var1) {
      if (this.hasEmptyView()) {
         this.setNewInstance((List)var1);
      } else {
         if (var1 == null) {
            var1 = new ArrayList();
         }

         super.setDiffNewData(flatData$default(this, (Collection)var1, (Boolean)null, 2, (Object)null));
      }
   }

   public void setList(Collection<? extends BaseNode> var1) {
      Collection var2 = var1;
      if (var1 == null) {
         var2 = (Collection)(new ArrayList());
      }

      super.setList((Collection)flatData$default(this, var2, (Boolean)null, 2, (Object)null));
   }

   public void setNewInstance(List<BaseNode> var1) {
      if (var1 == null) {
         var1 = new ArrayList();
      }

      super.setNewInstance(flatData$default(this, (Collection)var1, (Boolean)null, 2, (Object)null));
   }
}
