package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

public class NodeTraversor {
   private NodeVisitor visitor;

   public NodeTraversor(NodeVisitor var1) {
      this.visitor = var1;
   }

   public static NodeFilter.FilterResult filter(NodeFilter var0, Node var1) {
      Node var5 = var1;
      int var2 = 0;

      while(true) {
         while(var5 != null) {
            NodeFilter.FilterResult var7 = var0.head(var5, var2);
            if (var7 == NodeFilter.FilterResult.STOP) {
               return var7;
            }

            Node var6 = var5;
            int var3 = var2;
            NodeFilter.FilterResult var4 = var7;
            if (var7 == NodeFilter.FilterResult.CONTINUE) {
               var6 = var5;
               var3 = var2;
               var4 = var7;
               if (var5.childNodeSize() > 0) {
                  var5 = var5.childNode(0);
                  ++var2;
                  continue;
               }
            }

            NodeFilter.FilterResult var8;
            while(var6.nextSibling() == null && var3 > 0) {
               label57: {
                  if (var4 != NodeFilter.FilterResult.CONTINUE) {
                     var8 = var4;
                     if (var4 != NodeFilter.FilterResult.SKIP_CHILDREN) {
                        break label57;
                     }
                  }

                  var4 = var0.tail(var6, var3);
                  var8 = var4;
                  if (var4 == NodeFilter.FilterResult.STOP) {
                     return var4;
                  }
               }

               Node var10 = var6.parentNode();
               --var3;
               if (var8 == NodeFilter.FilterResult.REMOVE) {
                  var6.remove();
               }

               var4 = NodeFilter.FilterResult.CONTINUE;
               var6 = var10;
            }

            label48: {
               if (var4 != NodeFilter.FilterResult.CONTINUE) {
                  var8 = var4;
                  if (var4 != NodeFilter.FilterResult.SKIP_CHILDREN) {
                     break label48;
                  }
               }

               var4 = var0.tail(var6, var3);
               var8 = var4;
               if (var4 == NodeFilter.FilterResult.STOP) {
                  return var4;
               }
            }

            if (var6 == var1) {
               return var8;
            }

            Node var9 = var6.nextSibling();
            if (var8 == NodeFilter.FilterResult.REMOVE) {
               var6.remove();
            }

            var5 = var9;
            var2 = var3;
         }

         return NodeFilter.FilterResult.CONTINUE;
      }
   }

   public static void filter(NodeFilter var0, Elements var1) {
      Validate.notNull(var0);
      Validate.notNull(var1);
      Iterator var2 = var1.iterator();

      while(var2.hasNext() && filter(var0, (Node)((Element)var2.next())) != NodeFilter.FilterResult.STOP) {
      }

   }

   public static void traverse(NodeVisitor var0, Node var1) {
      Node var4 = var1;
      int var2 = 0;

      while(var4 != null) {
         var0.head(var4, var2);
         Node var5 = var4;
         int var3 = var2;
         if (var4.childNodeSize() > 0) {
            var4 = var4.childNode(0);
            ++var2;
         } else {
            while(var5.nextSibling() == null && var3 > 0) {
               var0.tail(var5, var3);
               var5 = var5.parentNode();
               --var3;
            }

            var0.tail(var5, var3);
            if (var5 == var1) {
               break;
            }

            var4 = var5.nextSibling();
            var2 = var3;
         }
      }

   }

   public static void traverse(NodeVisitor var0, Elements var1) {
      Validate.notNull(var0);
      Validate.notNull(var1);
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         traverse(var0, (Node)((Element)var2.next()));
      }

   }

   public void traverse(Node var1) {
      traverse(this.visitor, var1);
   }
}
