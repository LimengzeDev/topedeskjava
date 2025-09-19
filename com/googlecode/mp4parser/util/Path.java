package com.googlecode.mp4parser.util;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.AbstractContainerBox;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Path {
   static final boolean $assertionsDisabled = false;
   static Pattern component = Pattern.compile("(....|\\.\\.)(\\[(.*)\\])?");

   private Path() {
   }

   public static String createPath(Box var0) {
      return createPath(var0, "");
   }

   private static String createPath(Box var0, String var1) {
      Container var3 = var0.getParent();
      Iterator var4 = var3.getBoxes().iterator();
      int var2 = 0;

      while(var4.hasNext()) {
         Box var5 = (Box)var4.next();
         if (var5.getType().equals(var0.getType())) {
            if (var5 == var0) {
               break;
            }

            ++var2;
         }
      }

      StringBuilder var6 = new StringBuilder(String.valueOf(String.format("/%s[%d]", var0.getType(), var2)));
      var6.append(var1);
      var1 = var6.toString();
      String var7 = var1;
      if (var3 instanceof Box) {
         var7 = createPath((Box)var3, var1);
      }

      return var7;
   }

   public static <T extends Box> T getPath(Box var0, String var1) {
      List var2 = getPaths(var0, var1, true);
      if (var2.isEmpty()) {
         var0 = null;
      } else {
         var0 = (Box)var2.get(0);
      }

      return var0;
   }

   public static <T extends Box> T getPath(Container var0, String var1) {
      List var2 = getPaths(var0, var1, true);
      Box var3;
      if (var2.isEmpty()) {
         var3 = null;
      } else {
         var3 = (Box)var2.get(0);
      }

      return var3;
   }

   public static <T extends Box> T getPath(AbstractContainerBox var0, String var1) {
      List var2 = getPaths(var0, var1, true);
      Box var3;
      if (var2.isEmpty()) {
         var3 = null;
      } else {
         var3 = (Box)var2.get(0);
      }

      return var3;
   }

   public static <T extends Box> List<T> getPaths(Box var0, String var1) {
      return getPaths(var0, var1, false);
   }

   private static <T extends Box> List<T> getPaths(Box var0, String var1, boolean var2) {
      return getPaths((Object)var0, var1, var2);
   }

   public static <T extends Box> List<T> getPaths(Container var0, String var1) {
      return getPaths(var0, var1, false);
   }

   private static <T extends Box> List<T> getPaths(Container var0, String var1, boolean var2) {
      return getPaths((Object)var0, var1, var2);
   }

   private static <T extends Box> List<T> getPaths(AbstractContainerBox var0, String var1, boolean var2) {
      return getPaths((Object)var0, var1, var2);
   }

   private static <T extends Box> List<T> getPaths(Object var0, String var1, boolean var2) {
      Object var8 = var0;
      String var7 = var1;
      if (var1.startsWith("/")) {
         for(var7 = var1.substring(1); var0 instanceof Box; var0 = ((Box)var0).getParent()) {
         }

         var8 = var0;
      }

      if (var7.length() == 0) {
         if (var8 instanceof Box) {
            return Collections.singletonList((Box)var8);
         } else {
            throw new RuntimeException("Result of path expression seems to be the root container. This is not allowed!");
         }
      } else {
         boolean var6 = var7.contains("/");
         int var5 = 0;
         String var10;
         if (var6) {
            var10 = var7.substring(var7.indexOf(47) + 1);
            var7 = var7.substring(0, var7.indexOf(47));
         } else {
            var10 = "";
         }

         Matcher var9 = component.matcher(var7);
         if (!var9.matches()) {
            StringBuilder var11 = new StringBuilder(String.valueOf(var7));
            var11.append(" is invalid path.");
            throw new RuntimeException(var11.toString());
         } else {
            var1 = var9.group(1);
            if ("..".equals(var1)) {
               return var8 instanceof Box ? getPaths(((Box)var8).getParent(), var10, var2) : Collections.emptyList();
            } else if (!(var8 instanceof Container)) {
               return Collections.emptyList();
            } else {
               int var3;
               if (var9.group(2) != null) {
                  var3 = Integer.parseInt(var9.group(3));
               } else {
                  var3 = -1;
               }

               LinkedList var12 = new LinkedList();
               Iterator var13 = ((Container)var8).getBoxes().iterator();

               do {
                  int var4;
                  do {
                     if (!var13.hasNext()) {
                        return var12;
                     }

                     Box var14 = (Box)var13.next();
                     var4 = var5;
                     if (var14.getType().matches(var1)) {
                        if (var3 == -1 || var3 == var5) {
                           var12.addAll(getPaths(var14, var10, var2));
                        }

                        var4 = var5 + 1;
                     }

                     if (var2) {
                        break;
                     }

                     var5 = var4;
                  } while(var3 < 0);

                  var5 = var4;
               } while(var12.isEmpty());

               return var12;
            }
         }
      }
   }

   public static boolean isContained(Box var0, String var1) {
      return getPaths(var0, var1).contains(var0);
   }
}
