package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.StateSet;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class MotionScene {
   static final int ANTICIPATE = 4;
   static final int BOUNCE = 5;
   private static final boolean DEBUG = false;
   static final int EASE_IN = 1;
   static final int EASE_IN_OUT = 0;
   static final int EASE_OUT = 2;
   private static final int INTERPOLATOR_REFRENCE_ID = -2;
   public static final int LAYOUT_HONOR_REQUEST = 1;
   public static final int LAYOUT_IGNORE_REQUEST = 0;
   static final int LINEAR = 3;
   private static final int SPLINE_STRING = -1;
   public static final String TAG = "MotionScene";
   static final int TRANSITION_BACKWARD = 0;
   static final int TRANSITION_FORWARD = 1;
   public static final int UNSET = -1;
   private boolean DEBUG_DESKTOP = false;
   private ArrayList<Transition> mAbstractTransitionList = new ArrayList();
   private HashMap<String, Integer> mConstraintSetIdMap = new HashMap();
   private SparseArray<ConstraintSet> mConstraintSetMap = new SparseArray();
   Transition mCurrentTransition = null;
   private int mDefaultDuration = 400;
   private Transition mDefaultTransition = null;
   private SparseIntArray mDeriveMap = new SparseIntArray();
   private boolean mDisableAutoTransition = false;
   private boolean mIgnoreTouch = false;
   private MotionEvent mLastTouchDown;
   float mLastTouchX;
   float mLastTouchY;
   private int mLayoutDuringTransition = 0;
   private final MotionLayout mMotionLayout;
   private boolean mMotionOutsideRegion = false;
   private boolean mRtl;
   StateSet mStateSet = null;
   private ArrayList<Transition> mTransitionList = new ArrayList();
   private MotionLayout.MotionTracker mVelocityTracker;

   MotionScene(Context var1, MotionLayout var2, int var3) {
      this.mMotionLayout = var2;
      this.load(var1, var3);
      this.mConstraintSetMap.put(R.id.motion_base, new ConstraintSet());
      this.mConstraintSetIdMap.put("motion_base", R.id.motion_base);
   }

   public MotionScene(MotionLayout var1) {
      this.mMotionLayout = var1;
   }

   private int getId(Context var1, String var2) {
      int var3;
      int var4;
      if (var2.contains("/")) {
         String var5 = var2.substring(var2.indexOf(47) + 1);
         var4 = var1.getResources().getIdentifier(var5, "id", var1.getPackageName());
         var3 = var4;
         if (this.DEBUG_DESKTOP) {
            PrintStream var6 = System.out;
            StringBuilder var7 = new StringBuilder();
            var7.append("id getMap res = ");
            var7.append(var4);
            var6.println(var7.toString());
            var3 = var4;
         }
      } else {
         var3 = -1;
      }

      var4 = var3;
      if (var3 == -1) {
         if (var2 != null && var2.length() > 1) {
            var4 = Integer.parseInt(var2.substring(1));
         } else {
            Log.e("MotionScene", "error in parsing id");
            var4 = var3;
         }
      }

      return var4;
   }

   private int getIndex(Transition var1) {
      int var3 = var1.mId;
      if (var3 != -1) {
         for(int var2 = 0; var2 < this.mTransitionList.size(); ++var2) {
            if (((Transition)this.mTransitionList.get(var2)).mId == var3) {
               return var2;
            }
         }

         return -1;
      } else {
         throw new IllegalArgumentException("The transition must have an id");
      }
   }

   private int getRealID(int var1) {
      StateSet var3 = this.mStateSet;
      if (var3 != null) {
         int var2 = var3.stateGetConstraintID(var1, -1, -1);
         if (var2 != -1) {
            return var2;
         }
      }

      return var1;
   }

   private boolean hasCycleDependency(int var1) {
      int var3 = this.mDeriveMap.get(var1);

      for(int var2 = this.mDeriveMap.size(); var3 > 0; --var2) {
         if (var3 == var1) {
            return true;
         }

         if (var2 < 0) {
            return true;
         }

         var3 = this.mDeriveMap.get(var3);
      }

      return false;
   }

   private boolean isProcessingTouch() {
      boolean var1;
      if (this.mVelocityTracker != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void load(Context var1, int var2) {
      XmlResourceParser var6 = var1.getResources().getXml(var2);
      Transition var5 = null;

      XmlPullParserException var66;
      label272: {
         IOException var10000;
         label253: {
            int var3;
            boolean var10001;
            try {
               var3 = var6.getEventType();
            } catch (XmlPullParserException var56) {
               var66 = var56;
               var10001 = false;
               break label272;
            } catch (IOException var57) {
               var10000 = var57;
               var10001 = false;
               break label253;
            }

            label250:
            while(true) {
               byte var4 = 1;
               if (var3 == 1) {
                  return;
               }

               if (var3 != 0) {
                  if (var3 == 2) {
                     String var7;
                     try {
                        var7 = var6.getName();
                        if (this.DEBUG_DESKTOP) {
                           PrintStream var8 = System.out;
                           StringBuilder var9 = new StringBuilder();
                           var9.append("parsing = ");
                           var9.append(var7);
                           var8.println(var9.toString());
                        }
                     } catch (XmlPullParserException var54) {
                        var66 = var54;
                        var10001 = false;
                        break label272;
                     } catch (IOException var55) {
                        var10000 = var55;
                        var10001 = false;
                        break;
                     }

                     try {
                        var3 = var7.hashCode();
                     } catch (XmlPullParserException var36) {
                        var66 = var36;
                        var10001 = false;
                        break label272;
                     } catch (IOException var37) {
                        var10000 = var37;
                        var10001 = false;
                        break;
                     }

                     byte var60;
                     label238: {
                        label237: {
                           label236: {
                              label235: {
                                 label234: {
                                    label233: {
                                       switch (var3) {
                                          case -1349929691:
                                             try {
                                                if (var7.equals("ConstraintSet")) {
                                                   break label233;
                                                }
                                                break;
                                             } catch (XmlPullParserException var48) {
                                                var66 = var48;
                                                var10001 = false;
                                                break label272;
                                             } catch (IOException var49) {
                                                var10000 = var49;
                                                var10001 = false;
                                                break label250;
                                             }
                                          case -1239391468:
                                             try {
                                                if (var7.equals("KeyFrameSet")) {
                                                   break label234;
                                                }
                                                break;
                                             } catch (XmlPullParserException var46) {
                                                var66 = var46;
                                                var10001 = false;
                                                break label272;
                                             } catch (IOException var47) {
                                                var10000 = var47;
                                                var10001 = false;
                                                break label250;
                                             }
                                          case 269306229:
                                             try {
                                                if (var7.equals("Transition")) {
                                                   break label235;
                                                }
                                                break;
                                             } catch (XmlPullParserException var44) {
                                                var66 = var44;
                                                var10001 = false;
                                                break label272;
                                             } catch (IOException var45) {
                                                var10000 = var45;
                                                var10001 = false;
                                                break label250;
                                             }
                                          case 312750793:
                                             try {
                                                if (var7.equals("OnClick")) {
                                                   break label236;
                                                }
                                                break;
                                             } catch (XmlPullParserException var42) {
                                                var66 = var42;
                                                var10001 = false;
                                                break label272;
                                             } catch (IOException var43) {
                                                var10000 = var43;
                                                var10001 = false;
                                                break label250;
                                             }
                                          case 327855227:
                                             try {
                                                if (var7.equals("OnSwipe")) {
                                                   break label237;
                                                }
                                                break;
                                             } catch (XmlPullParserException var40) {
                                                var66 = var40;
                                                var10001 = false;
                                                break label272;
                                             } catch (IOException var41) {
                                                var10000 = var41;
                                                var10001 = false;
                                                break label250;
                                             }
                                          case 793277014:
                                             try {
                                                if (!var7.equals("MotionScene")) {
                                                   break;
                                                }
                                             } catch (XmlPullParserException var52) {
                                                var66 = var52;
                                                var10001 = false;
                                                break label272;
                                             } catch (IOException var53) {
                                                var10000 = var53;
                                                var10001 = false;
                                                break label250;
                                             }

                                             var60 = 0;
                                             break label238;
                                          case 1382829617:
                                             label226: {
                                                try {
                                                   if (!var7.equals("StateSet")) {
                                                      break label226;
                                                   }
                                                } catch (XmlPullParserException var50) {
                                                   var66 = var50;
                                                   var10001 = false;
                                                   break label272;
                                                } catch (IOException var51) {
                                                   var10000 = var51;
                                                   var10001 = false;
                                                   break label250;
                                                }

                                                var60 = 4;
                                                break label238;
                                             }
                                       }

                                       var60 = -1;
                                       break label238;
                                    }

                                    var60 = 5;
                                    break label238;
                                 }

                                 var60 = 6;
                                 break label238;
                              }

                              var60 = var4;
                              break label238;
                           }

                           var60 = 3;
                           break label238;
                        }

                        var60 = 2;
                     }

                     StringBuilder var63;
                     switch (var60) {
                        case 0:
                           try {
                              this.parseMotionSceneTags(var1, var6);
                              break;
                           } catch (XmlPullParserException var16) {
                              var66 = var16;
                              var10001 = false;
                              break label272;
                           } catch (IOException var17) {
                              var10000 = var17;
                              var10001 = false;
                              break label250;
                           }
                        case 1:
                           try {
                              ArrayList var65 = this.mTransitionList;
                              var5 = new Transition(this, var1, var6);
                              var65.add(var5);
                              if (this.mCurrentTransition == null && !var5.mIsAbstract) {
                                 this.mCurrentTransition = var5;
                                 if (var5.mTouchResponse != null) {
                                    this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
                                 }
                              }
                           } catch (XmlPullParserException var22) {
                              var66 = var22;
                              var10001 = false;
                              break label272;
                           } catch (IOException var23) {
                              var10000 = var23;
                              var10001 = false;
                              break label250;
                           }

                           label201: {
                              try {
                                 if (!var5.mIsAbstract) {
                                    break;
                                 }

                                 if (var5.mConstraintSetEnd == -1) {
                                    this.mDefaultTransition = var5;
                                    break label201;
                                 }
                              } catch (XmlPullParserException var38) {
                                 var66 = var38;
                                 var10001 = false;
                                 break label272;
                              } catch (IOException var39) {
                                 var10000 = var39;
                                 var10001 = false;
                                 break label250;
                              }

                              try {
                                 this.mAbstractTransitionList.add(var5);
                              } catch (XmlPullParserException var20) {
                                 var66 = var20;
                                 var10001 = false;
                                 break label272;
                              } catch (IOException var21) {
                                 var10000 = var21;
                                 var10001 = false;
                                 break label250;
                              }
                           }

                           try {
                              this.mTransitionList.remove(var5);
                              break;
                           } catch (XmlPullParserException var18) {
                              var66 = var18;
                              var10001 = false;
                              break label272;
                           } catch (IOException var19) {
                              var10000 = var19;
                              var10001 = false;
                              break label250;
                           }
                        case 2:
                           if (var5 == null) {
                              try {
                                 var7 = var1.getResources().getResourceEntryName(var2);
                                 var3 = var6.getLineNumber();
                                 var63 = new StringBuilder();
                                 var63.append(" OnSwipe (");
                                 var63.append(var7);
                                 var63.append(".xml:");
                                 var63.append(var3);
                                 var63.append(")");
                                 Log.v("MotionScene", var63.toString());
                              } catch (XmlPullParserException var26) {
                                 var66 = var26;
                                 var10001 = false;
                                 break label272;
                              } catch (IOException var27) {
                                 var10000 = var27;
                                 var10001 = false;
                                 break label250;
                              }
                           }

                           try {
                              TouchResponse var64 = new TouchResponse(var1, this.mMotionLayout, var6);
                              var5.mTouchResponse = var64;
                              break;
                           } catch (XmlPullParserException var24) {
                              var66 = var24;
                              var10001 = false;
                              break label272;
                           } catch (IOException var25) {
                              var10000 = var25;
                              var10001 = false;
                              break label250;
                           }
                        case 3:
                           try {
                              var5.addOnClick(var1, var6);
                              break;
                           } catch (XmlPullParserException var28) {
                              var66 = var28;
                              var10001 = false;
                              break label272;
                           } catch (IOException var29) {
                              var10000 = var29;
                              var10001 = false;
                              break label250;
                           }
                        case 4:
                           try {
                              StateSet var62 = new StateSet(var1, var6);
                              this.mStateSet = var62;
                              break;
                           } catch (XmlPullParserException var30) {
                              var66 = var30;
                              var10001 = false;
                              break label272;
                           } catch (IOException var31) {
                              var10000 = var31;
                              var10001 = false;
                              break label250;
                           }
                        case 5:
                           try {
                              this.parseConstraintSet(var1, var6);
                              break;
                           } catch (XmlPullParserException var32) {
                              var66 = var32;
                              var10001 = false;
                              break label272;
                           } catch (IOException var33) {
                              var10000 = var33;
                              var10001 = false;
                              break label250;
                           }
                        case 6:
                           try {
                              KeyFrames var61 = new KeyFrames(var1, var6);
                              var5.mKeyFramesList.add(var61);
                              break;
                           } catch (XmlPullParserException var34) {
                              var66 = var34;
                              var10001 = false;
                              break label272;
                           } catch (IOException var35) {
                              var10000 = var35;
                              var10001 = false;
                              break label250;
                           }
                        default:
                           try {
                              var63 = new StringBuilder();
                              var63.append("WARNING UNKNOWN ATTRIBUTE ");
                              var63.append(var7);
                              Log.v("MotionScene", var63.toString());
                           } catch (XmlPullParserException var14) {
                              var66 = var14;
                              var10001 = false;
                              break label272;
                           } catch (IOException var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label250;
                           }
                     }
                  }
               } else {
                  try {
                     var6.getName();
                  } catch (XmlPullParserException var12) {
                     var66 = var12;
                     var10001 = false;
                     break label272;
                  } catch (IOException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var3 = var6.next();
               } catch (XmlPullParserException var10) {
                  var66 = var10;
                  var10001 = false;
                  break label272;
               } catch (IOException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }
            }
         }

         IOException var58 = var10000;
         var58.printStackTrace();
         return;
      }

      XmlPullParserException var59 = var66;
      var59.printStackTrace();
   }

   private void parseConstraintSet(Context var1, XmlPullParser var2) {
      ConstraintSet var10 = new ConstraintSet();
      int var4 = 0;
      var10.setForceId(false);
      int var6 = var2.getAttributeCount();
      int var5 = -1;

      int var3;
      for(var3 = -1; var4 < var6; ++var4) {
         String var8 = var2.getAttributeName(var4);
         String var11 = var2.getAttributeValue(var4);
         if (this.DEBUG_DESKTOP) {
            PrintStream var9 = System.out;
            StringBuilder var7 = new StringBuilder();
            var7.append("id string = ");
            var7.append(var11);
            var9.println(var7.toString());
         }

         var8.hashCode();
         if (!var8.equals("deriveConstraintsFrom")) {
            if (var8.equals("id")) {
               var5 = this.getId(var1, var11);
               this.mConstraintSetIdMap.put(stripID(var11), var5);
            }
         } else {
            var3 = this.getId(var1, var11);
         }
      }

      if (var5 != -1) {
         if (this.mMotionLayout.mDebugPath != 0) {
            var10.setValidateOnParse(true);
         }

         var10.load(var1, var2);
         if (var3 != -1) {
            this.mDeriveMap.put(var5, var3);
         }

         this.mConstraintSetMap.put(var5, var10);
      }

   }

   private void parseMotionSceneTags(Context var1, XmlPullParser var2) {
      TypedArray var6 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.MotionScene);
      int var4 = var6.getIndexCount();

      for(int var3 = 0; var3 < var4; ++var3) {
         int var5 = var6.getIndex(var3);
         if (var5 == R.styleable.MotionScene_defaultDuration) {
            this.mDefaultDuration = var6.getInt(var5, this.mDefaultDuration);
         } else if (var5 == R.styleable.MotionScene_layoutDuringTransition) {
            this.mLayoutDuringTransition = var6.getInteger(var5, 0);
         }
      }

      var6.recycle();
   }

   private void readConstraintChain(int var1) {
      int var2 = this.mDeriveMap.get(var1);
      if (var2 > 0) {
         this.readConstraintChain(this.mDeriveMap.get(var1));
         ConstraintSet var3 = (ConstraintSet)this.mConstraintSetMap.get(var1);
         ConstraintSet var4 = (ConstraintSet)this.mConstraintSetMap.get(var2);
         if (var4 == null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("ERROR! invalid deriveConstraintsFrom: @id/");
            var5.append(Debug.getName(this.mMotionLayout.getContext(), var2));
            Log.e("MotionScene", var5.toString());
            return;
         }

         var3.readFallback(var4);
         this.mDeriveMap.put(var1, -1);
      }

   }

   public static String stripID(String var0) {
      if (var0 == null) {
         return "";
      } else {
         int var1 = var0.indexOf(47);
         return var1 < 0 ? var0 : var0.substring(var1 + 1);
      }
   }

   public void addOnClickListeners(MotionLayout var1, int var2) {
      Iterator var3 = this.mTransitionList.iterator();

      while(true) {
         Transition var4;
         Iterator var7;
         do {
            if (!var3.hasNext()) {
               var3 = this.mAbstractTransitionList.iterator();

               while(true) {
                  do {
                     if (!var3.hasNext()) {
                        Iterator var5 = this.mTransitionList.iterator();

                        while(true) {
                           Transition var6;
                           do {
                              if (!var5.hasNext()) {
                                 var7 = this.mAbstractTransitionList.iterator();

                                 while(true) {
                                    do {
                                       if (!var7.hasNext()) {
                                          return;
                                       }

                                       var6 = (Transition)var7.next();
                                    } while(var6.mOnClicks.size() <= 0);

                                    var5 = var6.mOnClicks.iterator();

                                    while(var5.hasNext()) {
                                       ((Transition.TransitionOnClick)var5.next()).addOnClickListeners(var1, var2, var6);
                                    }
                                 }
                              }

                              var6 = (Transition)var5.next();
                           } while(var6.mOnClicks.size() <= 0);

                           var7 = var6.mOnClicks.iterator();

                           while(var7.hasNext()) {
                              ((Transition.TransitionOnClick)var7.next()).addOnClickListeners(var1, var2, var6);
                           }
                        }
                     }

                     var4 = (Transition)var3.next();
                  } while(var4.mOnClicks.size() <= 0);

                  var7 = var4.mOnClicks.iterator();

                  while(var7.hasNext()) {
                     ((Transition.TransitionOnClick)var7.next()).removeOnClickListeners(var1);
                  }
               }
            }

            var4 = (Transition)var3.next();
         } while(var4.mOnClicks.size() <= 0);

         var7 = var4.mOnClicks.iterator();

         while(var7.hasNext()) {
            ((Transition.TransitionOnClick)var7.next()).removeOnClickListeners(var1);
         }
      }
   }

   public void addTransition(Transition var1) {
      int var2 = this.getIndex(var1);
      if (var2 == -1) {
         this.mTransitionList.add(var1);
      } else {
         this.mTransitionList.set(var2, var1);
      }

   }

   boolean autoTransition(MotionLayout var1, int var2) {
      if (this.isProcessingTouch()) {
         return false;
      } else if (this.mDisableAutoTransition) {
         return false;
      } else {
         Iterator var4 = this.mTransitionList.iterator();

         Transition var3;
         do {
            do {
               do {
                  if (!var4.hasNext()) {
                     return false;
                  }

                  var3 = (Transition)var4.next();
               } while(var3.mAutoTransition == 0);
            } while(this.mCurrentTransition == var3);

            if (var2 == var3.mConstraintSetStart && (var3.mAutoTransition == 4 || var3.mAutoTransition == 2)) {
               var1.setState(MotionLayout.TransitionState.FINISHED);
               var1.setTransition(var3);
               if (var3.mAutoTransition == 4) {
                  var1.transitionToEnd();
                  var1.setState(MotionLayout.TransitionState.SETUP);
                  var1.setState(MotionLayout.TransitionState.MOVING);
               } else {
                  var1.setProgress(1.0F);
                  var1.evaluate(true);
                  var1.setState(MotionLayout.TransitionState.SETUP);
                  var1.setState(MotionLayout.TransitionState.MOVING);
                  var1.setState(MotionLayout.TransitionState.FINISHED);
                  var1.onNewStateAttachHandlers();
               }

               return true;
            }
         } while(var2 != var3.mConstraintSetEnd || var3.mAutoTransition != 3 && var3.mAutoTransition != 1);

         var1.setState(MotionLayout.TransitionState.FINISHED);
         var1.setTransition(var3);
         if (var3.mAutoTransition == 3) {
            var1.transitionToStart();
            var1.setState(MotionLayout.TransitionState.SETUP);
            var1.setState(MotionLayout.TransitionState.MOVING);
         } else {
            var1.setProgress(0.0F);
            var1.evaluate(true);
            var1.setState(MotionLayout.TransitionState.SETUP);
            var1.setState(MotionLayout.TransitionState.MOVING);
            var1.setState(MotionLayout.TransitionState.FINISHED);
            var1.onNewStateAttachHandlers();
         }

         return true;
      }
   }

   public Transition bestTransitionFor(int var1, float var2, float var3, MotionEvent var4) {
      if (var1 == -1) {
         return this.mCurrentTransition;
      } else {
         List var9 = this.getTransitionsWithState(var1);
         float var5 = 0.0F;
         Transition var8 = null;
         RectF var10 = new RectF();
         Iterator var11 = var9.iterator();

         while(true) {
            RectF var12;
            Transition var13;
            do {
               do {
                  do {
                     do {
                        if (!var11.hasNext()) {
                           return var8;
                        }

                        var13 = (Transition)var11.next();
                     } while(var13.mDisable);
                  } while(var13.mTouchResponse == null);

                  var13.mTouchResponse.setRTL(this.mRtl);
                  var12 = var13.mTouchResponse.getTouchRegion(this.mMotionLayout, var10);
               } while(var12 != null && var4 != null && !var12.contains(var4.getX(), var4.getY()));

               var12 = var13.mTouchResponse.getTouchRegion(this.mMotionLayout, var10);
            } while(var12 != null && var4 != null && !var12.contains(var4.getX(), var4.getY()));

            float var7 = var13.mTouchResponse.dot(var2, var3);
            float var6;
            if (var13.mConstraintSetEnd == var1) {
               var6 = -1.0F;
            } else {
               var6 = 1.1F;
            }

            var6 = var7 * var6;
            if (var6 > var5) {
               var8 = var13;
               var5 = var6;
            }
         }
      }
   }

   public void disableAutoTransition(boolean var1) {
      this.mDisableAutoTransition = var1;
   }

   public int gatPathMotionArc() {
      Transition var2 = this.mCurrentTransition;
      int var1;
      if (var2 != null) {
         var1 = var2.mPathMotionArc;
      } else {
         var1 = -1;
      }

      return var1;
   }

   ConstraintSet getConstraintSet(int var1) {
      return this.getConstraintSet(var1, -1, -1);
   }

   ConstraintSet getConstraintSet(int var1, int var2, int var3) {
      StringBuilder var5;
      if (this.DEBUG_DESKTOP) {
         PrintStream var6 = System.out;
         var5 = new StringBuilder();
         var5.append("id ");
         var5.append(var1);
         var6.println(var5.toString());
         var6 = System.out;
         var5 = new StringBuilder();
         var5.append("size ");
         var5.append(this.mConstraintSetMap.size());
         var6.println(var5.toString());
      }

      StateSet var7 = this.mStateSet;
      int var4 = var1;
      if (var7 != null) {
         var2 = var7.stateGetConstraintID(var1, var2, var3);
         var4 = var1;
         if (var2 != -1) {
            var4 = var2;
         }
      }

      if (this.mConstraintSetMap.get(var4) == null) {
         var5 = new StringBuilder();
         var5.append("Warning could not find ConstraintSet id/");
         var5.append(Debug.getName(this.mMotionLayout.getContext(), var4));
         var5.append(" In MotionScene");
         Log.e("MotionScene", var5.toString());
         SparseArray var8 = this.mConstraintSetMap;
         return (ConstraintSet)var8.get(var8.keyAt(0));
      } else {
         return (ConstraintSet)this.mConstraintSetMap.get(var4);
      }
   }

   public ConstraintSet getConstraintSet(Context var1, String var2) {
      StringBuilder var6;
      if (this.DEBUG_DESKTOP) {
         PrintStream var5 = System.out;
         var6 = new StringBuilder();
         var6.append("id ");
         var6.append(var2);
         var5.println(var6.toString());
         var5 = System.out;
         var6 = new StringBuilder();
         var6.append("size ");
         var6.append(this.mConstraintSetMap.size());
         var5.println(var6.toString());
      }

      for(int var3 = 0; var3 < this.mConstraintSetMap.size(); ++var3) {
         int var4 = this.mConstraintSetMap.keyAt(var3);
         String var8 = var1.getResources().getResourceName(var4);
         if (this.DEBUG_DESKTOP) {
            PrintStream var7 = System.out;
            var6 = new StringBuilder();
            var6.append("Id for <");
            var6.append(var3);
            var6.append("> is <");
            var6.append(var8);
            var6.append("> looking for <");
            var6.append(var2);
            var6.append(">");
            var7.println(var6.toString());
         }

         if (var2.equals(var8)) {
            return (ConstraintSet)this.mConstraintSetMap.get(var4);
         }
      }

      return null;
   }

   public int[] getConstraintSetIds() {
      int var2 = this.mConstraintSetMap.size();
      int[] var3 = new int[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = this.mConstraintSetMap.keyAt(var1);
      }

      return var3;
   }

   public ArrayList<Transition> getDefinedTransitions() {
      return this.mTransitionList;
   }

   public int getDuration() {
      Transition var1 = this.mCurrentTransition;
      return var1 != null ? var1.mDuration : this.mDefaultDuration;
   }

   int getEndId() {
      Transition var1 = this.mCurrentTransition;
      return var1 == null ? -1 : var1.mConstraintSetEnd;
   }

   public Interpolator getInterpolator() {
      int var1 = this.mCurrentTransition.mDefaultInterpolator;
      if (var1 != -2) {
         if (var1 != -1) {
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 4) {
                        return var1 != 5 ? null : new BounceInterpolator();
                     } else {
                        return new AnticipateInterpolator();
                     }
                  } else {
                     return new DecelerateInterpolator();
                  }
               } else {
                  return new AccelerateInterpolator();
               }
            } else {
               return new AccelerateDecelerateInterpolator();
            }
         } else {
            return new Interpolator(this, Easing.getInterpolator(this.mCurrentTransition.mDefaultInterpolatorString)) {
               final MotionScene this$0;
               final Easing val$easing;

               {
                  this.this$0 = var1;
                  this.val$easing = var2;
               }

               public float getInterpolation(float var1) {
                  return (float)this.val$easing.get((double)var1);
               }
            };
         }
      } else {
         return AnimationUtils.loadInterpolator(this.mMotionLayout.getContext(), this.mCurrentTransition.mDefaultInterpolatorID);
      }
   }

   Key getKeyFrame(Context var1, int var2, int var3, int var4) {
      Transition var9 = this.mCurrentTransition;
      if (var9 == null) {
         return null;
      } else {
         Iterator var5 = var9.mKeyFramesList.iterator();

         label37:
         while(var5.hasNext()) {
            KeyFrames var10 = (KeyFrames)var5.next();
            Iterator var6 = var10.getKeys().iterator();

            while(true) {
               Integer var7;
               do {
                  if (!var6.hasNext()) {
                     continue label37;
                  }

                  var7 = (Integer)var6.next();
               } while(var3 != var7);

               Iterator var11 = var10.getKeyFramesForView(var7).iterator();

               while(var11.hasNext()) {
                  Key var8 = (Key)var11.next();
                  if (var8.mFramePosition == var4 && var8.mType == var2) {
                     return var8;
                  }
               }
            }
         }

         return null;
      }
   }

   public void getKeyFrames(MotionController var1) {
      Transition var2 = this.mCurrentTransition;
      Iterator var3;
      if (var2 == null) {
         var2 = this.mDefaultTransition;
         if (var2 != null) {
            var3 = var2.mKeyFramesList.iterator();

            while(var3.hasNext()) {
               ((KeyFrames)var3.next()).addFrames(var1);
            }
         }

      } else {
         var3 = var2.mKeyFramesList.iterator();

         while(var3.hasNext()) {
            ((KeyFrames)var3.next()).addFrames(var1);
         }

      }
   }

   float getMaxAcceleration() {
      Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getMaxAcceleration() : 0.0F;
   }

   float getMaxVelocity() {
      Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getMaxVelocity() : 0.0F;
   }

   boolean getMoveWhenScrollAtTop() {
      Transition var1 = this.mCurrentTransition;
      return var1 != null && var1.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getMoveWhenScrollAtTop() : false;
   }

   public float getPathPercent(View var1, int var2) {
      return 0.0F;
   }

   float getProgressDirection(float var1, float var2) {
      Transition var3 = this.mCurrentTransition;
      return var3 != null && var3.mTouchResponse != null ? this.mCurrentTransition.mTouchResponse.getProgressDirection(var1, var2) : 0.0F;
   }

   public float getStaggered() {
      Transition var1 = this.mCurrentTransition;
      return var1 != null ? var1.mStagger : 0.0F;
   }

   int getStartId() {
      Transition var1 = this.mCurrentTransition;
      return var1 == null ? -1 : var1.mConstraintSetStart;
   }

   public Transition getTransitionById(int var1) {
      Iterator var2 = this.mTransitionList.iterator();

      Transition var3;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         var3 = (Transition)var2.next();
      } while(var3.mId != var1);

      return var3;
   }

   int getTransitionDirection(int var1) {
      Iterator var2 = this.mTransitionList.iterator();

      do {
         if (!var2.hasNext()) {
            return 1;
         }
      } while(((Transition)var2.next()).mConstraintSetStart != var1);

      return 0;
   }

   public List<Transition> getTransitionsWithState(int var1) {
      var1 = this.getRealID(var1);
      ArrayList var3 = new ArrayList();
      Iterator var2 = this.mTransitionList.iterator();

      while(true) {
         Transition var4;
         do {
            if (!var2.hasNext()) {
               return var3;
            }

            var4 = (Transition)var2.next();
         } while(var4.mConstraintSetStart != var1 && var4.mConstraintSetEnd != var1);

         var3.add(var4);
      }
   }

   boolean hasKeyFramePosition(View var1, int var2) {
      Transition var3 = this.mCurrentTransition;
      if (var3 == null) {
         return false;
      } else {
         Iterator var4 = var3.mKeyFramesList.iterator();

         while(var4.hasNext()) {
            Iterator var5 = ((KeyFrames)var4.next()).getKeyFramesForView(var1.getId()).iterator();

            while(var5.hasNext()) {
               if (((Key)var5.next()).mFramePosition == var2) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public int lookUpConstraintId(String var1) {
      return (Integer)this.mConstraintSetIdMap.get(var1);
   }

   public String lookUpConstraintName(int var1) {
      Iterator var3 = this.mConstraintSetIdMap.entrySet().iterator();

      Map.Entry var2;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         var2 = (Map.Entry)var3.next();
      } while((Integer)var2.getValue() != var1);

      return (String)var2.getKey();
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
   }

   void processScrollMove(float var1, float var2) {
      Transition var3 = this.mCurrentTransition;
      if (var3 != null && var3.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.scrollMove(var1, var2);
      }

   }

   void processScrollUp(float var1, float var2) {
      Transition var3 = this.mCurrentTransition;
      if (var3 != null && var3.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.scrollUp(var1, var2);
      }

   }

   void processTouchEvent(MotionEvent var1, int var2, MotionLayout var3) {
      RectF var9 = new RectF();
      if (this.mVelocityTracker == null) {
         this.mVelocityTracker = this.mMotionLayout.obtainVelocityTracker();
      }

      this.mVelocityTracker.addMovement(var1);
      if (var2 != -1) {
         int var6 = var1.getAction();
         boolean var8 = false;
         if (var6 == 0) {
            this.mLastTouchX = var1.getRawX();
            this.mLastTouchY = var1.getRawY();
            this.mLastTouchDown = var1;
            this.mIgnoreTouch = false;
            if (this.mCurrentTransition.mTouchResponse != null) {
               RectF var12 = this.mCurrentTransition.mTouchResponse.getLimitBoundsTo(this.mMotionLayout, var9);
               if (var12 != null && !var12.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY())) {
                  this.mLastTouchDown = null;
                  this.mIgnoreTouch = true;
                  return;
               }

               var12 = this.mCurrentTransition.mTouchResponse.getTouchRegion(this.mMotionLayout, var9);
               if (var12 != null && !var12.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY())) {
                  this.mMotionOutsideRegion = true;
               } else {
                  this.mMotionOutsideRegion = false;
               }

               this.mCurrentTransition.mTouchResponse.setDown(this.mLastTouchX, this.mLastTouchY);
            }

            return;
         }

         if (var6 == 2 && !this.mIgnoreTouch) {
            label94: {
               float var4 = var1.getRawY() - this.mLastTouchY;
               float var5 = var1.getRawX() - this.mLastTouchX;
               if ((double)var5 != 0.0 || (double)var4 != 0.0) {
                  MotionEvent var10 = this.mLastTouchDown;
                  if (var10 != null) {
                     Transition var14 = this.bestTransitionFor(var2, var5, var4, var10);
                     if (var14 != null) {
                        var3.setTransition(var14);
                        var9 = this.mCurrentTransition.mTouchResponse.getTouchRegion(this.mMotionLayout, var9);
                        boolean var7 = var8;
                        if (var9 != null) {
                           var7 = var8;
                           if (!var9.contains(this.mLastTouchDown.getX(), this.mLastTouchDown.getY())) {
                              var7 = true;
                           }
                        }

                        this.mMotionOutsideRegion = var7;
                        this.mCurrentTransition.mTouchResponse.setUpTouchEvent(this.mLastTouchX, this.mLastTouchY);
                     }
                     break label94;
                  }
               }

               return;
            }
         }
      }

      if (!this.mIgnoreTouch) {
         Transition var13 = this.mCurrentTransition;
         if (var13 != null && var13.mTouchResponse != null && !this.mMotionOutsideRegion) {
            this.mCurrentTransition.mTouchResponse.processTouchEvent(var1, this.mVelocityTracker, var2, this);
         }

         this.mLastTouchX = var1.getRawX();
         this.mLastTouchY = var1.getRawY();
         if (var1.getAction() == 1) {
            MotionLayout.MotionTracker var11 = this.mVelocityTracker;
            if (var11 != null) {
               var11.recycle();
               this.mVelocityTracker = null;
               if (var3.mCurrentState != -1) {
                  this.autoTransition(var3, var3.mCurrentState);
               }
            }
         }

      }
   }

   void readFallback(MotionLayout var1) {
      byte var4 = 0;
      int var2 = 0;

      while(true) {
         int var3 = var4;
         if (var2 >= this.mConstraintSetMap.size()) {
            while(var3 < this.mConstraintSetMap.size()) {
               ((ConstraintSet)this.mConstraintSetMap.valueAt(var3)).readFallback((ConstraintLayout)var1);
               ++var3;
            }

            return;
         }

         var3 = this.mConstraintSetMap.keyAt(var2);
         if (this.hasCycleDependency(var3)) {
            Log.e("MotionScene", "Cannot be derived from yourself");
            return;
         }

         this.readConstraintChain(var3);
         ++var2;
      }
   }

   public void removeTransition(Transition var1) {
      int var2 = this.getIndex(var1);
      if (var2 != -1) {
         this.mTransitionList.remove(var2);
      }

   }

   public void setConstraintSet(int var1, ConstraintSet var2) {
      this.mConstraintSetMap.put(var1, var2);
   }

   public void setDuration(int var1) {
      Transition var2 = this.mCurrentTransition;
      if (var2 != null) {
         var2.setDuration(var1);
      } else {
         this.mDefaultDuration = var1;
      }

   }

   public void setKeyframe(View var1, int var2, String var3, Object var4) {
      Transition var5 = this.mCurrentTransition;
      if (var5 != null) {
         Iterator var7 = var5.mKeyFramesList.iterator();

         while(var7.hasNext()) {
            Iterator var6 = ((KeyFrames)var7.next()).getKeyFramesForView(var1.getId()).iterator();

            while(var6.hasNext()) {
               if (((Key)var6.next()).mFramePosition == var2) {
                  if (var4 != null) {
                     (Float)var4;
                  }

                  var3.equalsIgnoreCase("app:PerpendicularPath_percent");
               }
            }
         }

      }
   }

   public void setRtl(boolean var1) {
      this.mRtl = var1;
      Transition var2 = this.mCurrentTransition;
      if (var2 != null && var2.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
      }

   }

   void setTransition(int var1, int var2) {
      int var3;
      int var4;
      label56: {
         StateSet var6 = this.mStateSet;
         if (var6 != null) {
            var3 = var6.stateGetConstraintID(var1, -1, -1);
            if (var3 == -1) {
               var3 = var1;
            }

            int var5 = this.mStateSet.stateGetConstraintID(var2, -1, -1);
            var4 = var3;
            if (var5 != -1) {
               var4 = var3;
               var3 = var5;
               break label56;
            }
         } else {
            var4 = var1;
         }

         var3 = var2;
      }

      Iterator var7 = this.mTransitionList.iterator();

      Transition var9;
      do {
         if (!var7.hasNext()) {
            var9 = this.mDefaultTransition;
            Iterator var8 = this.mAbstractTransitionList.iterator();

            while(var8.hasNext()) {
               Transition var10 = (Transition)var8.next();
               if (var10.mConstraintSetEnd == var2) {
                  var9 = var10;
               }
            }

            var9 = new Transition(this, var9);
            var9.mConstraintSetStart = var4;
            var9.mConstraintSetEnd = var3;
            if (var4 != -1) {
               this.mTransitionList.add(var9);
            }

            this.mCurrentTransition = var9;
            return;
         }

         var9 = (Transition)var7.next();
      } while((var9.mConstraintSetEnd != var3 || var9.mConstraintSetStart != var4) && (var9.mConstraintSetEnd != var2 || var9.mConstraintSetStart != var1));

      this.mCurrentTransition = var9;
      if (var9 != null && var9.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
      }

   }

   public void setTransition(Transition var1) {
      this.mCurrentTransition = var1;
      if (var1 != null && var1.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setRTL(this.mRtl);
      }

   }

   void setupTouch() {
      Transition var1 = this.mCurrentTransition;
      if (var1 != null && var1.mTouchResponse != null) {
         this.mCurrentTransition.mTouchResponse.setupTouch();
      }

   }

   boolean supportTouch() {
      Iterator var3 = this.mTransitionList.iterator();

      do {
         boolean var2 = var3.hasNext();
         boolean var1 = true;
         if (!var2) {
            Transition var4 = this.mCurrentTransition;
            if (var4 == null || var4.mTouchResponse == null) {
               var1 = false;
            }

            return var1;
         }
      } while(((Transition)var3.next()).mTouchResponse == null);

      return true;
   }

   public boolean validateLayout(MotionLayout var1) {
      boolean var2;
      if (var1 == this.mMotionLayout && var1.mScene == this) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static class Transition {
      public static final int AUTO_ANIMATE_TO_END = 4;
      public static final int AUTO_ANIMATE_TO_START = 3;
      public static final int AUTO_JUMP_TO_END = 2;
      public static final int AUTO_JUMP_TO_START = 1;
      public static final int AUTO_NONE = 0;
      static final int TRANSITION_FLAG_FIRST_DRAW = 1;
      private int mAutoTransition = 0;
      private int mConstraintSetEnd = -1;
      private int mConstraintSetStart = -1;
      private int mDefaultInterpolator = 0;
      private int mDefaultInterpolatorID = -1;
      private String mDefaultInterpolatorString = null;
      private boolean mDisable = false;
      private int mDuration = 400;
      private int mId = -1;
      private boolean mIsAbstract = false;
      private ArrayList<KeyFrames> mKeyFramesList = new ArrayList();
      private int mLayoutDuringTransition = 0;
      private final MotionScene mMotionScene;
      private ArrayList<TransitionOnClick> mOnClicks = new ArrayList();
      private int mPathMotionArc = -1;
      private float mStagger = 0.0F;
      private TouchResponse mTouchResponse = null;
      private int mTransitionFlags = 0;

      public Transition(int var1, MotionScene var2, int var3, int var4) {
         this.mId = var1;
         this.mMotionScene = var2;
         this.mConstraintSetStart = var3;
         this.mConstraintSetEnd = var4;
         this.mDuration = var2.mDefaultDuration;
         this.mLayoutDuringTransition = var2.mLayoutDuringTransition;
      }

      Transition(MotionScene var1, Context var2, XmlPullParser var3) {
         this.mDuration = var1.mDefaultDuration;
         this.mLayoutDuringTransition = var1.mLayoutDuringTransition;
         this.mMotionScene = var1;
         this.fillFromAttributeList(var1, var2, Xml.asAttributeSet(var3));
      }

      Transition(MotionScene var1, Transition var2) {
         this.mMotionScene = var1;
         if (var2 != null) {
            this.mPathMotionArc = var2.mPathMotionArc;
            this.mDefaultInterpolator = var2.mDefaultInterpolator;
            this.mDefaultInterpolatorString = var2.mDefaultInterpolatorString;
            this.mDefaultInterpolatorID = var2.mDefaultInterpolatorID;
            this.mDuration = var2.mDuration;
            this.mKeyFramesList = var2.mKeyFramesList;
            this.mStagger = var2.mStagger;
            this.mLayoutDuringTransition = var2.mLayoutDuringTransition;
         }

      }

      private void fill(MotionScene var1, Context var2, TypedArray var3) {
         int var5 = var3.getIndexCount();

         for(int var4 = 0; var4 < var5; ++var4) {
            int var6 = var3.getIndex(var4);
            ConstraintSet var7;
            if (var6 == R.styleable.Transition_constraintSetEnd) {
               this.mConstraintSetEnd = var3.getResourceId(var6, this.mConstraintSetEnd);
               if ("layout".equals(var2.getResources().getResourceTypeName(this.mConstraintSetEnd))) {
                  var7 = new ConstraintSet();
                  var7.load(var2, this.mConstraintSetEnd);
                  var1.mConstraintSetMap.append(this.mConstraintSetEnd, var7);
               }
            } else if (var6 == R.styleable.Transition_constraintSetStart) {
               this.mConstraintSetStart = var3.getResourceId(var6, this.mConstraintSetStart);
               if ("layout".equals(var2.getResources().getResourceTypeName(this.mConstraintSetStart))) {
                  var7 = new ConstraintSet();
                  var7.load(var2, this.mConstraintSetStart);
                  var1.mConstraintSetMap.append(this.mConstraintSetStart, var7);
               }
            } else if (var6 == R.styleable.Transition_motionInterpolator) {
               TypedValue var8 = var3.peekValue(var6);
               if (var8.type == 1) {
                  var6 = var3.getResourceId(var6, -1);
                  this.mDefaultInterpolatorID = var6;
                  if (var6 != -1) {
                     this.mDefaultInterpolator = -2;
                  }
               } else if (var8.type == 3) {
                  String var9 = var3.getString(var6);
                  this.mDefaultInterpolatorString = var9;
                  if (var9.indexOf("/") > 0) {
                     this.mDefaultInterpolatorID = var3.getResourceId(var6, -1);
                     this.mDefaultInterpolator = -2;
                  } else {
                     this.mDefaultInterpolator = -1;
                  }
               } else {
                  this.mDefaultInterpolator = var3.getInteger(var6, this.mDefaultInterpolator);
               }
            } else if (var6 == R.styleable.Transition_duration) {
               this.mDuration = var3.getInt(var6, this.mDuration);
            } else if (var6 == R.styleable.Transition_staggered) {
               this.mStagger = var3.getFloat(var6, this.mStagger);
            } else if (var6 == R.styleable.Transition_autoTransition) {
               this.mAutoTransition = var3.getInteger(var6, this.mAutoTransition);
            } else if (var6 == R.styleable.Transition_android_id) {
               this.mId = var3.getResourceId(var6, this.mId);
            } else if (var6 == R.styleable.Transition_transitionDisable) {
               this.mDisable = var3.getBoolean(var6, this.mDisable);
            } else if (var6 == R.styleable.Transition_pathMotionArc) {
               this.mPathMotionArc = var3.getInteger(var6, -1);
            } else if (var6 == R.styleable.Transition_layoutDuringTransition) {
               this.mLayoutDuringTransition = var3.getInteger(var6, 0);
            } else if (var6 == R.styleable.Transition_transitionFlags) {
               this.mTransitionFlags = var3.getInteger(var6, 0);
            }
         }

         if (this.mConstraintSetStart == -1) {
            this.mIsAbstract = true;
         }

      }

      private void fillFromAttributeList(MotionScene var1, Context var2, AttributeSet var3) {
         TypedArray var4 = var2.obtainStyledAttributes(var3, R.styleable.Transition);
         this.fill(var1, var2, var4);
         var4.recycle();
      }

      public void addOnClick(Context var1, XmlPullParser var2) {
         this.mOnClicks.add(new TransitionOnClick(var1, this, var2));
      }

      public String debugString(Context var1) {
         String var2;
         if (this.mConstraintSetStart == -1) {
            var2 = "null";
         } else {
            var2 = var1.getResources().getResourceEntryName(this.mConstraintSetStart);
         }

         String var5;
         if (this.mConstraintSetEnd == -1) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var2);
            var4.append(" -> null");
            var5 = var4.toString();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var2);
            var3.append(" -> ");
            var3.append(var1.getResources().getResourceEntryName(this.mConstraintSetEnd));
            var5 = var3.toString();
         }

         return var5;
      }

      public int getAutoTransition() {
         return this.mAutoTransition;
      }

      public int getDuration() {
         return this.mDuration;
      }

      public int getEndConstraintSetId() {
         return this.mConstraintSetEnd;
      }

      public int getId() {
         return this.mId;
      }

      public List<KeyFrames> getKeyFrameList() {
         return this.mKeyFramesList;
      }

      public int getLayoutDuringTransition() {
         return this.mLayoutDuringTransition;
      }

      public List<TransitionOnClick> getOnClickList() {
         return this.mOnClicks;
      }

      public int getPathMotionArc() {
         return this.mPathMotionArc;
      }

      public float getStagger() {
         return this.mStagger;
      }

      public int getStartConstraintSetId() {
         return this.mConstraintSetStart;
      }

      public TouchResponse getTouchResponse() {
         return this.mTouchResponse;
      }

      public boolean isEnabled() {
         return this.mDisable ^ true;
      }

      public boolean isTransitionFlag(int var1) {
         boolean var2;
         if ((var1 & this.mTransitionFlags) != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public void setAutoTransition(int var1) {
         this.mAutoTransition = var1;
      }

      public void setDuration(int var1) {
         this.mDuration = var1;
      }

      public void setEnable(boolean var1) {
         this.mDisable = var1 ^ true;
      }

      public void setPathMotionArc(int var1) {
         this.mPathMotionArc = var1;
      }

      public void setStagger(float var1) {
         this.mStagger = var1;
      }

      static class TransitionOnClick implements View.OnClickListener {
         public static final int ANIM_TOGGLE = 17;
         public static final int ANIM_TO_END = 1;
         public static final int ANIM_TO_START = 16;
         public static final int JUMP_TO_END = 256;
         public static final int JUMP_TO_START = 4096;
         int mMode = 17;
         int mTargetId = -1;
         private final Transition mTransition;

         public TransitionOnClick(Context var1, Transition var2, XmlPullParser var3) {
            this.mTransition = var2;
            TypedArray var7 = var1.obtainStyledAttributes(Xml.asAttributeSet(var3), R.styleable.OnClick);
            int var5 = var7.getIndexCount();

            for(int var4 = 0; var4 < var5; ++var4) {
               int var6 = var7.getIndex(var4);
               if (var6 == R.styleable.OnClick_targetId) {
                  this.mTargetId = var7.getResourceId(var6, this.mTargetId);
               } else if (var6 == R.styleable.OnClick_clickAction) {
                  this.mMode = var7.getInt(var6, this.mMode);
               }
            }

            var7.recycle();
         }

         public void addOnClickListeners(MotionLayout var1, int var2, Transition var3) {
            int var4 = this.mTargetId;
            if (var4 != -1) {
               var1 = ((MotionLayout)var1).findViewById(var4);
            }

            if (var1 == null) {
               StringBuilder var12 = new StringBuilder();
               var12.append("OnClick could not find id ");
               var12.append(this.mTargetId);
               Log.e("MotionScene", var12.toString());
            } else {
               int var6 = var3.mConstraintSetStart;
               int var10 = var3.mConstraintSetEnd;
               if (var6 == -1) {
                  ((View)var1).setOnClickListener(this);
               } else {
                  int var11 = this.mMode;
                  boolean var9 = false;
                  boolean var13;
                  if ((var11 & 1) != 0 && var2 == var6) {
                     var13 = true;
                  } else {
                     var13 = false;
                  }

                  boolean var5;
                  if ((var11 & 256) != 0 && var2 == var6) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  boolean var14;
                  if ((var11 & 1) != 0 && var2 == var6) {
                     var14 = true;
                  } else {
                     var14 = false;
                  }

                  boolean var7;
                  if ((var11 & 16) != 0 && var2 == var10) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  boolean var8 = var9;
                  if ((var11 & 4096) != 0) {
                     var8 = var9;
                     if (var2 == var10) {
                        var8 = true;
                     }
                  }

                  if (var14 | var13 | var5 | var7 | var8) {
                     ((View)var1).setOnClickListener(this);
                  }

               }
            }
         }

         boolean isTransitionViable(Transition var1, MotionLayout var2) {
            Transition var7 = this.mTransition;
            boolean var6 = true;
            boolean var5 = true;
            if (var7 == var1) {
               return true;
            } else {
               int var3 = var7.mConstraintSetEnd;
               int var4 = this.mTransition.mConstraintSetStart;
               if (var4 == -1) {
                  if (var2.mCurrentState == var3) {
                     var5 = false;
                  }

                  return var5;
               } else {
                  var5 = var6;
                  if (var2.mCurrentState != var4) {
                     if (var2.mCurrentState == var3) {
                        var5 = var6;
                     } else {
                        var5 = false;
                     }
                  }

                  return var5;
               }
            }
         }

         public void onClick(View var1) {
            MotionLayout var10 = this.mTransition.mMotionScene.mMotionLayout;
            if (var10.isInteractionEnabled()) {
               Transition var7;
               if (this.mTransition.mConstraintSetStart == -1) {
                  int var11 = var10.getCurrentState();
                  if (var11 == -1) {
                     var10.transitionToState(this.mTransition.mConstraintSetEnd);
                  } else {
                     var7 = new Transition(this.mTransition.mMotionScene, this.mTransition);
                     var7.mConstraintSetStart = var11;
                     var7.mConstraintSetEnd = this.mTransition.mConstraintSetEnd;
                     var10.setTransition(var7);
                     var10.transitionToEnd();
                  }
               } else {
                  Transition var9 = this.mTransition.mMotionScene.mCurrentTransition;
                  int var3 = this.mMode;
                  boolean var6 = false;
                  boolean var2;
                  if ((var3 & 1) == 0 && (var3 & 256) == 0) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  boolean var12;
                  if ((var3 & 16) == 0 && (var3 & 4096) == 0) {
                     var12 = false;
                  } else {
                     var12 = true;
                  }

                  boolean var4;
                  if (var2 && var12) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  boolean var5;
                  if (var4) {
                     Transition var8 = this.mTransition.mMotionScene.mCurrentTransition;
                     var7 = this.mTransition;
                     if (var8 != var7) {
                        var10.setTransition(var7);
                     }

                     var5 = var12;
                     var4 = var6;
                     if (var10.getCurrentState() != var10.getEndState()) {
                        if (var10.getProgress() > 0.5F) {
                           var5 = var12;
                           var4 = var6;
                        } else {
                           var5 = false;
                           var4 = var2;
                        }
                     }
                  } else {
                     var4 = var2;
                     var5 = var12;
                  }

                  if (this.isTransitionViable(var9, var10)) {
                     if (var4 && (this.mMode & 1) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.transitionToEnd();
                     } else if (var5 && (this.mMode & 16) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.transitionToStart();
                     } else if (var4 && (this.mMode & 256) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.setProgress(1.0F);
                     } else if (var5 && (this.mMode & 4096) != 0) {
                        var10.setTransition(this.mTransition);
                        var10.setProgress(0.0F);
                     }
                  }

               }
            }
         }

         public void removeOnClickListeners(MotionLayout var1) {
            int var2 = this.mTargetId;
            if (var2 != -1) {
               View var3 = var1.findViewById(var2);
               if (var3 == null) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(" (*)  could not find id ");
                  var4.append(this.mTargetId);
                  Log.e("MotionScene", var4.toString());
               } else {
                  var3.setOnClickListener((View.OnClickListener)null);
               }
            }
         }
      }
   }
}
