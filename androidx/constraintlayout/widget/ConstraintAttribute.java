package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;

public class ConstraintAttribute {
   private static final String TAG = "TransitionLayout";
   boolean mBooleanValue;
   private int mColorValue;
   private float mFloatValue;
   private int mIntegerValue;
   String mName;
   private String mStringValue;
   private AttributeType mType;

   public ConstraintAttribute(ConstraintAttribute var1, Object var2) {
      this.mName = var1.mName;
      this.mType = var1.mType;
      this.setValue(var2);
   }

   public ConstraintAttribute(String var1, AttributeType var2) {
      this.mName = var1;
      this.mType = var2;
   }

   public ConstraintAttribute(String var1, AttributeType var2, Object var3) {
      this.mName = var1;
      this.mType = var2;
      this.setValue(var3);
   }

   private static int clamp(int var0) {
      var0 = (var0 & ~(var0 >> 31)) - 255;
      return (var0 & var0 >> 31) + 255;
   }

   public static HashMap<String, ConstraintAttribute> extractAttributes(HashMap<String, ConstraintAttribute> var0, View var1) {
      HashMap var3 = new HashMap();
      Class var5 = var1.getClass();
      Iterator var4 = var0.keySet().iterator();

      while(var4.hasNext()) {
         String var6 = (String)var4.next();
         ConstraintAttribute var7 = (ConstraintAttribute)var0.get(var6);

         try {
            ConstraintAttribute var8;
            if (var6.equals("BackgroundColor")) {
               int var2 = ((ColorDrawable)var1.getBackground()).getColor();
               var8 = new ConstraintAttribute(var7, var2);
               var3.put(var6, var8);
            } else {
               StringBuilder var13 = new StringBuilder();
               var13.append("getMap");
               var13.append(var6);
               Object var9 = var5.getMethod(var13.toString()).invoke(var1);
               var8 = new ConstraintAttribute(var7, var9);
               var3.put(var6, var8);
            }
         } catch (NoSuchMethodException var10) {
            var10.printStackTrace();
         } catch (IllegalAccessException var11) {
            var11.printStackTrace();
         } catch (InvocationTargetException var12) {
            var12.printStackTrace();
         }
      }

      return var3;
   }

   public static void parse(Context var0, XmlPullParser var1, HashMap<String, ConstraintAttribute> var2) {
      TypedArray var11 = var0.obtainStyledAttributes(Xml.asAttributeSet(var1), R.styleable.CustomAttribute);
      int var4 = var11.getIndexCount();
      String var8 = null;
      Object var10 = null;
      AttributeType var9 = null;

      AttributeType var7;
      for(int var3 = 0; var3 < var4; var9 = var7) {
         int var5 = var11.getIndex(var3);
         Object var6;
         String var13;
         if (var5 == R.styleable.CustomAttribute_attributeName) {
            var8 = var11.getString(var5);
            var13 = var8;
            var6 = var10;
            var7 = var9;
            if (var8 != null) {
               var13 = var8;
               var6 = var10;
               var7 = var9;
               if (var8.length() > 0) {
                  StringBuilder var14 = new StringBuilder();
                  var14.append(Character.toUpperCase(var8.charAt(0)));
                  var14.append(var8.substring(1));
                  var13 = var14.toString();
                  var6 = var10;
                  var7 = var9;
               }
            }
         } else if (var5 == R.styleable.CustomAttribute_customBoolean) {
            var6 = var11.getBoolean(var5, false);
            var7 = ConstraintAttribute.AttributeType.BOOLEAN_TYPE;
            var13 = var8;
         } else {
            label59: {
               AttributeType var12;
               if (var5 == R.styleable.CustomAttribute_customColorValue) {
                  var12 = ConstraintAttribute.AttributeType.COLOR_TYPE;
                  var6 = var11.getColor(var5, 0);
               } else if (var5 == R.styleable.CustomAttribute_customColorDrawableValue) {
                  var12 = ConstraintAttribute.AttributeType.COLOR_DRAWABLE_TYPE;
                  var6 = var11.getColor(var5, 0);
               } else if (var5 == R.styleable.CustomAttribute_customPixelDimension) {
                  var12 = ConstraintAttribute.AttributeType.DIMENSION_TYPE;
                  var6 = TypedValue.applyDimension(1, var11.getDimension(var5, 0.0F), var0.getResources().getDisplayMetrics());
               } else if (var5 == R.styleable.CustomAttribute_customDimension) {
                  var12 = ConstraintAttribute.AttributeType.DIMENSION_TYPE;
                  var6 = var11.getDimension(var5, 0.0F);
               } else if (var5 == R.styleable.CustomAttribute_customFloatValue) {
                  var12 = ConstraintAttribute.AttributeType.FLOAT_TYPE;
                  var6 = var11.getFloat(var5, Float.NaN);
               } else if (var5 == R.styleable.CustomAttribute_customIntegerValue) {
                  var12 = ConstraintAttribute.AttributeType.INT_TYPE;
                  var6 = var11.getInteger(var5, -1);
               } else {
                  var13 = var8;
                  var6 = var10;
                  var7 = var9;
                  if (var5 != R.styleable.CustomAttribute_customStringValue) {
                     break label59;
                  }

                  var12 = ConstraintAttribute.AttributeType.STRING_TYPE;
                  var6 = var11.getString(var5);
               }

               var7 = var12;
               var13 = var8;
            }
         }

         ++var3;
         var8 = var13;
         var10 = var6;
      }

      if (var8 != null && var10 != null) {
         var2.put(var8, new ConstraintAttribute(var8, var9, var10));
      }

      var11.recycle();
   }

   public static void setAttributes(View var0, HashMap<String, ConstraintAttribute> var1) {
      Class var3 = var0.getClass();
      Iterator var2 = var1.keySet().iterator();

      while(var2.hasNext()) {
         String var4 = (String)var2.next();
         ConstraintAttribute var6 = (ConstraintAttribute)var1.get(var4);
         StringBuilder var5 = new StringBuilder();
         var5.append("set");
         var5.append(var4);
         String var13 = var5.toString();

         try {
            switch (null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[var6.mType.ordinal()]) {
               case 1:
                  var3.getMethod(var13, Integer.TYPE).invoke(var0, var6.mColorValue);
                  break;
               case 2:
                  Method var7 = var3.getMethod(var13, Drawable.class);
                  ColorDrawable var8 = new ColorDrawable();
                  var8.setColor(var6.mColorValue);
                  var7.invoke(var0, var8);
                  break;
               case 3:
                  var3.getMethod(var13, Integer.TYPE).invoke(var0, var6.mIntegerValue);
                  break;
               case 4:
                  var3.getMethod(var13, Float.TYPE).invoke(var0, var6.mFloatValue);
                  break;
               case 5:
                  var3.getMethod(var13, CharSequence.class).invoke(var0, var6.mStringValue);
                  break;
               case 6:
                  var3.getMethod(var13, Boolean.TYPE).invoke(var0, var6.mBooleanValue);
                  break;
               case 7:
                  var3.getMethod(var13, Float.TYPE).invoke(var0, var6.mFloatValue);
            }
         } catch (NoSuchMethodException var9) {
            Log.e("TransitionLayout", var9.getMessage());
            StringBuilder var14 = new StringBuilder();
            var14.append(" Custom Attribute \"");
            var14.append(var4);
            var14.append("\" not found on ");
            var14.append(var3.getName());
            Log.e("TransitionLayout", var14.toString());
            StringBuilder var12 = new StringBuilder();
            var12.append(var3.getName());
            var12.append(" must have a method ");
            var12.append(var13);
            Log.e("TransitionLayout", var12.toString());
         } catch (IllegalAccessException var10) {
            var5 = new StringBuilder();
            var5.append(" Custom Attribute \"");
            var5.append(var4);
            var5.append("\" not found on ");
            var5.append(var3.getName());
            Log.e("TransitionLayout", var5.toString());
            var10.printStackTrace();
         } catch (InvocationTargetException var11) {
            var5 = new StringBuilder();
            var5.append(" Custom Attribute \"");
            var5.append(var4);
            var5.append("\" not found on ");
            var5.append(var3.getName());
            Log.e("TransitionLayout", var5.toString());
            var11.printStackTrace();
         }
      }

   }

   public boolean diff(ConstraintAttribute var1) {
      boolean var8 = false;
      boolean var6 = false;
      boolean var5 = false;
      boolean var3 = false;
      boolean var7 = false;
      boolean var4 = false;
      boolean var2 = var7;
      if (var1 != null) {
         if (this.mType != var1.mType) {
            var2 = var7;
         } else {
            switch (null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
               case 1:
               case 2:
                  var2 = var7;
                  if (this.mColorValue == var1.mColorValue) {
                     var2 = true;
                  }
                  break;
               case 3:
                  var2 = var3;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var2 = true;
                  }

                  return var2;
               case 4:
                  var2 = var5;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var2 = true;
                  }

                  return var2;
               case 5:
                  var2 = var6;
                  if (this.mIntegerValue == var1.mIntegerValue) {
                     var2 = true;
                  }

                  return var2;
               case 6:
                  var2 = var8;
                  if (this.mBooleanValue == var1.mBooleanValue) {
                     var2 = true;
                  }

                  return var2;
               case 7:
                  var2 = var4;
                  if (this.mFloatValue == var1.mFloatValue) {
                     var2 = true;
                  }

                  return var2;
               default:
                  return false;
            }
         }
      }

      return var2;
   }

   public AttributeType getType() {
      return this.mType;
   }

   public float getValueToInterpolate() {
      switch (null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
         case 1:
         case 2:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 3:
            return (float)this.mIntegerValue;
         case 4:
            return this.mFloatValue;
         case 5:
            throw new RuntimeException("Cannot interpolate String");
         case 6:
            float var1;
            if (this.mBooleanValue) {
               var1 = 1.0F;
            } else {
               var1 = 0.0F;
            }

            return var1;
         case 7:
            return this.mFloatValue;
         default:
            return Float.NaN;
      }
   }

   public void getValuesToInterpolate(float[] var1) {
      float var2;
      switch (null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
         case 1:
         case 2:
            int var5 = this.mColorValue;
            var2 = (float)Math.pow((double)((float)(var5 >> 16 & 255) / 255.0F), 2.2);
            float var4 = (float)Math.pow((double)((float)(var5 >> 8 & 255) / 255.0F), 2.2);
            float var3 = (float)Math.pow((double)((float)(var5 & 255) / 255.0F), 2.2);
            var1[0] = var2;
            var1[1] = var4;
            var1[2] = var3;
            var1[3] = (float)(var5 >> 24 & 255) / 255.0F;
            break;
         case 3:
            var1[0] = (float)this.mIntegerValue;
            break;
         case 4:
            var1[0] = this.mFloatValue;
            break;
         case 5:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 6:
            if (this.mBooleanValue) {
               var2 = 1.0F;
            } else {
               var2 = 0.0F;
            }

            var1[0] = var2;
            break;
         case 7:
            var1[0] = this.mFloatValue;
      }

   }

   public int noOfInterpValues() {
      int var1 = null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
      return var1 != 1 && var1 != 2 ? 1 : 4;
   }

   public void setColorValue(int var1) {
      this.mColorValue = var1;
   }

   public void setFloatValue(float var1) {
      this.mFloatValue = var1;
   }

   public void setIntValue(int var1) {
      this.mIntegerValue = var1;
   }

   public void setInterpolatedValue(View var1, float[] var2) {
      Class var9 = var1.getClass();
      StringBuilder var8 = new StringBuilder();
      var8.append("set");
      var8.append(this.mName);
      String var41 = var8.toString();

      NoSuchMethodException var47;
      label147: {
         StringBuilder var38;
         IllegalAccessException var46;
         label148: {
            InvocationTargetException var10000;
            label114: {
               int var3;
               boolean var10001;
               try {
                  var3 = null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
               } catch (NoSuchMethodException var34) {
                  var47 = var34;
                  var10001 = false;
                  break label147;
               } catch (IllegalAccessException var35) {
                  var46 = var35;
                  var10001 = false;
                  break label148;
               } catch (InvocationTargetException var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label114;
               }

               boolean var7 = true;
               int var4;
               int var5;
               Method var42;
               switch (var3) {
                  case 1:
                     try {
                        var42 = var9.getMethod(var41, Integer.TYPE);
                        var3 = clamp((int)((float)Math.pow((double)var2[0], 0.45454545454545453) * 255.0F));
                        var5 = clamp((int)((float)Math.pow((double)var2[1], 0.45454545454545453) * 255.0F));
                        var4 = clamp((int)((float)Math.pow((double)var2[2], 0.45454545454545453) * 255.0F));
                        var42.invoke(var1, var3 << 16 | clamp((int)(var2[3] * 255.0F)) << 24 | var5 << 8 | var4);
                        return;
                     } catch (NoSuchMethodException var31) {
                        var47 = var31;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var32) {
                        var46 = var32;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var33) {
                        var10000 = var33;
                        var10001 = false;
                        break;
                     }
                  case 2:
                     try {
                        var42 = var9.getMethod(var41, Drawable.class);
                        var5 = clamp((int)((float)Math.pow((double)var2[0], 0.45454545454545453) * 255.0F));
                        var3 = clamp((int)((float)Math.pow((double)var2[1], 0.45454545454545453) * 255.0F));
                        int var6 = clamp((int)((float)Math.pow((double)var2[2], 0.45454545454545453) * 255.0F));
                        var4 = clamp((int)(var2[3] * 255.0F));
                        ColorDrawable var39 = new ColorDrawable();
                        var39.setColor(var5 << 16 | var4 << 24 | var3 << 8 | var6);
                        var42.invoke(var1, var39);
                        return;
                     } catch (NoSuchMethodException var28) {
                        var47 = var28;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var29) {
                        var46 = var29;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var30) {
                        var10000 = var30;
                        var10001 = false;
                        break;
                     }
                  case 3:
                     try {
                        var9.getMethod(var41, Integer.TYPE).invoke(var1, (int)var2[0]);
                        return;
                     } catch (NoSuchMethodException var25) {
                        var47 = var25;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var26) {
                        var46 = var26;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var27) {
                        var10000 = var27;
                        var10001 = false;
                        break;
                     }
                  case 4:
                     try {
                        var9.getMethod(var41, Float.TYPE).invoke(var1, var2[0]);
                        return;
                     } catch (NoSuchMethodException var22) {
                        var47 = var22;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var23) {
                        var46 = var23;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var24) {
                        var10000 = var24;
                        var10001 = false;
                        break;
                     }
                  case 5:
                     try {
                        var38 = new StringBuilder();
                        var38.append("unable to interpolate strings ");
                        var38.append(this.mName);
                        RuntimeException var43 = new RuntimeException(var38.toString());
                        throw var43;
                     } catch (NoSuchMethodException var19) {
                        var47 = var19;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var20) {
                        var46 = var20;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var21) {
                        var10000 = var21;
                        var10001 = false;
                        break;
                     }
                  case 6:
                     try {
                        var42 = var9.getMethod(var41, Boolean.TYPE);
                     } catch (NoSuchMethodException var16) {
                        var47 = var16;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var17) {
                        var46 = var17;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break;
                     }

                     if (!(var2[0] > 0.5F)) {
                        var7 = false;
                     }

                     try {
                        var42.invoke(var1, var7);
                        return;
                     } catch (NoSuchMethodException var13) {
                        var47 = var13;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var14) {
                        var46 = var14;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break;
                     }
                  case 7:
                     try {
                        var9.getMethod(var41, Float.TYPE).invoke(var1, var2[0]);
                        return;
                     } catch (NoSuchMethodException var10) {
                        var47 = var10;
                        var10001 = false;
                        break label147;
                     } catch (IllegalAccessException var11) {
                        var46 = var11;
                        var10001 = false;
                        break label148;
                     } catch (InvocationTargetException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break;
                     }
                  default:
                     return;
               }
            }

            InvocationTargetException var37 = var10000;
            var37.printStackTrace();
            return;
         }

         IllegalAccessException var44 = var46;
         var38 = new StringBuilder();
         var38.append("cannot access method ");
         var38.append(var41);
         var38.append("on View \"");
         var38.append(Debug.getName(var1));
         var38.append("\"");
         Log.e("TransitionLayout", var38.toString());
         var44.printStackTrace();
         return;
      }

      NoSuchMethodException var40 = var47;
      StringBuilder var45 = new StringBuilder();
      var45.append("no method ");
      var45.append(var41);
      var45.append("on View \"");
      var45.append(Debug.getName(var1));
      var45.append("\"");
      Log.e("TransitionLayout", var45.toString());
      var40.printStackTrace();
   }

   public void setStringValue(String var1) {
      this.mStringValue = var1;
   }

   public void setValue(Object var1) {
      switch (null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()]) {
         case 1:
         case 2:
            this.mColorValue = (Integer)var1;
            break;
         case 3:
            this.mIntegerValue = (Integer)var1;
            break;
         case 4:
            this.mFloatValue = (Float)var1;
            break;
         case 5:
            this.mStringValue = (String)var1;
            break;
         case 6:
            this.mBooleanValue = (Boolean)var1;
            break;
         case 7:
            this.mFloatValue = (Float)var1;
      }

   }

   public void setValue(float[] var1) {
      int var2 = null.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType[this.mType.ordinal()];
      boolean var3 = false;
      switch (var2) {
         case 1:
         case 2:
            var2 = Color.HSVToColor(var1);
            this.mColorValue = var2;
            this.mColorValue = clamp((int)(var1[3] * 255.0F)) << 24 | var2 & 16777215;
            break;
         case 3:
            this.mIntegerValue = (int)var1[0];
            break;
         case 4:
            this.mFloatValue = var1[0];
            break;
         case 5:
            throw new RuntimeException("Color does not have a single color to interpolate");
         case 6:
            if ((double)var1[0] > 0.5) {
               var3 = true;
            }

            this.mBooleanValue = var3;
            break;
         case 7:
            this.mFloatValue = var1[0];
      }

   }

   public static enum AttributeType {
      private static final AttributeType[] $VALUES;
      BOOLEAN_TYPE,
      COLOR_DRAWABLE_TYPE,
      COLOR_TYPE,
      DIMENSION_TYPE,
      FLOAT_TYPE,
      INT_TYPE,
      STRING_TYPE;

      static {
         AttributeType var4 = new AttributeType("INT_TYPE", 0);
         INT_TYPE = var4;
         AttributeType var2 = new AttributeType("FLOAT_TYPE", 1);
         FLOAT_TYPE = var2;
         AttributeType var6 = new AttributeType("COLOR_TYPE", 2);
         COLOR_TYPE = var6;
         AttributeType var1 = new AttributeType("COLOR_DRAWABLE_TYPE", 3);
         COLOR_DRAWABLE_TYPE = var1;
         AttributeType var0 = new AttributeType("STRING_TYPE", 4);
         STRING_TYPE = var0;
         AttributeType var3 = new AttributeType("BOOLEAN_TYPE", 5);
         BOOLEAN_TYPE = var3;
         AttributeType var5 = new AttributeType("DIMENSION_TYPE", 6);
         DIMENSION_TYPE = var5;
         $VALUES = new AttributeType[]{var4, var2, var6, var1, var0, var3, var5};
      }
   }
}
