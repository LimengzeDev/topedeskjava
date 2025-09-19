package com.sensorsdata.analytics.android.sdk.visual.model;

import java.io.Serializable;
import java.util.List;

public class WebNode implements Serializable {
   private static final long serialVersionUID = -5865016149609340219L;
   private String $element_content;
   private String $element_selector;
   private String $title;
   private String $url;
   private float height;
   private String id;
   private float left;
   private float scale;
   private float scrollX;
   private float scrollY;
   private List<String> subelements;
   private String tagName;
   private float top;
   private boolean visibility;
   private float width;
   private int zIndex;

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof WebNode)) {
         return false;
      } else {
         WebNode var3 = (WebNode)var1;
         if (Float.compare(var3.getTop(), this.getTop()) != 0) {
            return false;
         } else if (Float.compare(var3.getLeft(), this.getLeft()) != 0) {
            return false;
         } else if (Float.compare(var3.getWidth(), this.getWidth()) != 0) {
            return false;
         } else if (Float.compare(var3.getHeight(), this.getHeight()) != 0) {
            return false;
         } else if (this.isVisibility() != var3.isVisibility()) {
            return false;
         } else if (Float.compare(var3.getScrollX(), this.getScrollX()) != 0) {
            return false;
         } else if (Float.compare(var3.getScrollY(), this.getScrollY()) != 0) {
            return false;
         } else if (Float.compare(var3.getScale(), this.getScale()) != 0) {
            return false;
         } else if (this.getzIndex() != var3.getzIndex()) {
            return false;
         } else if (!this.getId().equals(var3.getId())) {
            return false;
         } else {
            if (this.getTagName() != null) {
               if (!this.getTagName().equals(var3.getTagName())) {
                  return false;
               }
            } else if (var3.getTagName() != null) {
               return false;
            }

            if (this.get$element_selector() != null) {
               if (!this.get$element_selector().equals(var3.get$element_selector())) {
                  return false;
               }
            } else if (var3.get$element_selector() != null) {
               return false;
            }

            label87: {
               if (this.get$element_content() != null) {
                  if (this.get$element_content().equals(var3.get$element_content())) {
                     break label87;
                  }
               } else if (var3.get$element_content() == null) {
                  break label87;
               }

               return false;
            }

            label80: {
               if (this.get$title() != null) {
                  if (this.get$title().equals(var3.get$title())) {
                     break label80;
                  }
               } else if (var3.get$title() == null) {
                  break label80;
               }

               return false;
            }

            if (this.get$url() != null) {
               if (!this.get$url().equals(var3.get$url())) {
                  return false;
               }
            } else if (var3.get$url() != null) {
               return false;
            }

            if (this.getSubelements() != null) {
               var2 = this.getSubelements().equals(var3.getSubelements());
            } else if (var3.getSubelements() != null) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   public String get$element_content() {
      return this.$element_content;
   }

   public String get$element_selector() {
      return this.$element_selector;
   }

   public String get$title() {
      return this.$title;
   }

   public String get$url() {
      return this.$url;
   }

   public float getHeight() {
      return this.height;
   }

   public String getId() {
      return this.id;
   }

   public float getLeft() {
      return this.left;
   }

   public float getScale() {
      return this.scale;
   }

   public float getScrollX() {
      return this.scrollX;
   }

   public float getScrollY() {
      return this.scrollY;
   }

   public List<String> getSubelements() {
      return this.subelements;
   }

   public String getTagName() {
      return this.tagName;
   }

   public float getTop() {
      return this.top;
   }

   public float getWidth() {
      return this.width;
   }

   public int getzIndex() {
      return this.zIndex;
   }

   public int hashCode() {
      int var14 = this.getId().hashCode();
      String var17 = this.getTagName();
      int var13 = 0;
      int var1;
      if (var17 != null) {
         var1 = this.getTagName().hashCode();
      } else {
         var1 = 0;
      }

      int var2;
      if (this.get$element_selector() != null) {
         var2 = this.get$element_selector().hashCode();
      } else {
         var2 = 0;
      }

      int var3;
      if (this.get$element_content() != null) {
         var3 = this.get$element_content().hashCode();
      } else {
         var3 = 0;
      }

      int var4;
      if (this.get$title() != null) {
         var4 = this.get$title().hashCode();
      } else {
         var4 = 0;
      }

      int var5;
      if (this.getTop() != 0.0F) {
         var5 = Float.floatToIntBits(this.getTop());
      } else {
         var5 = 0;
      }

      int var6;
      if (this.getLeft() != 0.0F) {
         var6 = Float.floatToIntBits(this.getLeft());
      } else {
         var6 = 0;
      }

      int var7;
      if (this.getWidth() != 0.0F) {
         var7 = Float.floatToIntBits(this.getWidth());
      } else {
         var7 = 0;
      }

      int var8;
      if (this.getHeight() != 0.0F) {
         var8 = Float.floatToIntBits(this.getHeight());
      } else {
         var8 = 0;
      }

      byte var15 = this.isVisibility();
      int var9;
      if (this.getScrollX() != 0.0F) {
         var9 = Float.floatToIntBits(this.getScrollX());
      } else {
         var9 = 0;
      }

      int var10;
      if (this.getScrollY() != 0.0F) {
         var10 = Float.floatToIntBits(this.getScrollY());
      } else {
         var10 = 0;
      }

      int var11;
      if (this.getScale() != 0.0F) {
         var11 = Float.floatToIntBits(this.getScale());
      } else {
         var11 = 0;
      }

      int var12;
      if (this.get$url() != null) {
         var12 = this.get$url().hashCode();
      } else {
         var12 = 0;
      }

      int var16 = this.getzIndex();
      if (this.getSubelements() != null) {
         var13 = this.getSubelements().hashCode();
      }

      return ((((((((((((((var14 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var15) * 31 + var9) * 31 + var10) * 31 + var11) * 31 + var12) * 31 + var16) * 31 + var13;
   }

   public boolean isVisibility() {
      return this.visibility;
   }

   public void set$element_content(String var1) {
      this.$element_content = var1;
   }

   public void set$element_selector(String var1) {
      this.$element_selector = var1;
   }

   public void set$title(String var1) {
      this.$title = var1;
   }

   public void set$url(String var1) {
      this.$url = var1;
   }

   public void setHeight(float var1) {
      this.height = var1;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public void setLeft(float var1) {
      this.left = var1;
   }

   public void setScale(float var1) {
      this.scale = var1;
   }

   public void setScrollX(float var1) {
      this.scrollX = var1;
   }

   public void setScrollY(float var1) {
      this.scrollY = var1;
   }

   public void setSubelements(List<String> var1) {
      this.subelements = var1;
   }

   public void setTagName(String var1) {
      this.tagName = var1;
   }

   public void setTop(float var1) {
      this.top = var1;
   }

   public void setVisibility(boolean var1) {
      this.visibility = var1;
   }

   public void setWidth(float var1) {
      this.width = var1;
   }

   public void setzIndex(int var1) {
      this.zIndex = var1;
   }
}
