package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.util.Preconditions;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

class DefaultSpecialEffectsController extends SpecialEffectsController {
   DefaultSpecialEffectsController(ViewGroup var1) {
      super(var1);
   }

   private void startAnimations(List<AnimationInfo> var1, List<SpecialEffectsController.Operation> var2, boolean var3, Map<SpecialEffectsController.Operation, Boolean> var4) {
      ViewGroup var8 = this.getContainer();
      Context var7 = var8.getContext();
      ArrayList var9 = new ArrayList();
      Iterator var10 = var1.iterator();
      boolean var5 = false;

      AnimationInfo var14;
      while(var10.hasNext()) {
         var14 = (AnimationInfo)var10.next();
         if (var14.isVisibilityUnchanged()) {
            var14.completeSpecialEffect();
         } else {
            FragmentAnim.AnimationOrAnimator var11 = var14.getAnimation(var7);
            if (var11 == null) {
               var14.completeSpecialEffect();
            } else {
               Animator var22 = var11.animator;
               if (var22 == null) {
                  var9.add(var14);
               } else {
                  SpecialEffectsController.Operation var13 = var14.getOperation();
                  Fragment var12 = var13.getFragment();
                  if (Boolean.TRUE.equals(var4.get(var13))) {
                     if (FragmentManager.isLoggingEnabled(2)) {
                        StringBuilder var23 = new StringBuilder();
                        var23.append("Ignoring Animator set on ");
                        var23.append(var12);
                        var23.append(" as this Fragment was involved in a Transition.");
                        Log.v("FragmentManager", var23.toString());
                     }

                     var14.completeSpecialEffect();
                  } else {
                     boolean var6;
                     if (var13.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                        var6 = true;
                     } else {
                        var6 = false;
                     }

                     if (var6) {
                        var2.remove(var13);
                     }

                     View var24 = var12.mView;
                     var8.startViewTransition(var24);
                     var22.addListener(new AnimatorListenerAdapter(this, var8, var24, var6, var13, var14) {
                        final DefaultSpecialEffectsController this$0;
                        final AnimationInfo val$animationInfo;
                        final ViewGroup val$container;
                        final boolean val$isHideOperation;
                        final SpecialEffectsController.Operation val$operation;
                        final View val$viewToAnimate;

                        {
                           this.this$0 = var1;
                           this.val$container = var2;
                           this.val$viewToAnimate = var3;
                           this.val$isHideOperation = var4;
                           this.val$operation = var5;
                           this.val$animationInfo = var6;
                        }

                        public void onAnimationEnd(Animator var1) {
                           this.val$container.endViewTransition(this.val$viewToAnimate);
                           if (this.val$isHideOperation) {
                              this.val$operation.getFinalState().applyState(this.val$viewToAnimate);
                           }

                           this.val$animationInfo.completeSpecialEffect();
                        }
                     });
                     var22.setTarget(var24);
                     var22.start();
                     var14.getSignal().setOnCancelListener(new CancellationSignal.OnCancelListener(this, var22) {
                        final DefaultSpecialEffectsController this$0;
                        final Animator val$animator;

                        {
                           this.this$0 = var1;
                           this.val$animator = var2;
                        }

                        public void onCancel() {
                           this.val$animator.end();
                        }
                     });
                     var5 = true;
                  }
               }
            }
         }
      }

      Iterator var15 = var9.iterator();

      while(var15.hasNext()) {
         var14 = (AnimationInfo)var15.next();
         SpecialEffectsController.Operation var18 = var14.getOperation();
         Fragment var16 = var18.getFragment();
         StringBuilder var19;
         if (var3) {
            if (FragmentManager.isLoggingEnabled(2)) {
               var19 = new StringBuilder();
               var19.append("Ignoring Animation set on ");
               var19.append(var16);
               var19.append(" as Animations cannot run alongside Transitions.");
               Log.v("FragmentManager", var19.toString());
            }

            var14.completeSpecialEffect();
         } else if (var5) {
            if (FragmentManager.isLoggingEnabled(2)) {
               var19 = new StringBuilder();
               var19.append("Ignoring Animation set on ");
               var19.append(var16);
               var19.append(" as Animations cannot run alongside Animators.");
               Log.v("FragmentManager", var19.toString());
            }

            var14.completeSpecialEffect();
         } else {
            View var17 = var16.mView;
            Animation var20 = (Animation)Preconditions.checkNotNull(((FragmentAnim.AnimationOrAnimator)Preconditions.checkNotNull(var14.getAnimation(var7))).animation);
            if (var18.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
               var17.startAnimation(var20);
               var14.completeSpecialEffect();
            } else {
               var8.startViewTransition(var17);
               FragmentAnim.EndViewTransitionAnimation var21 = new FragmentAnim.EndViewTransitionAnimation(var20, var8, var17);
               var21.setAnimationListener(new Animation.AnimationListener(this, var8, var17, var14) {
                  final DefaultSpecialEffectsController this$0;
                  final AnimationInfo val$animationInfo;
                  final ViewGroup val$container;
                  final View val$viewToAnimate;

                  {
                     this.this$0 = var1;
                     this.val$container = var2;
                     this.val$viewToAnimate = var3;
                     this.val$animationInfo = var4;
                  }

                  public void onAnimationEnd(Animation var1) {
                     this.val$container.post(new Runnable(this) {
                        final <undefinedtype> this$1;

                        {
                           this.this$1 = var1;
                        }

                        public void run() {
                           this.this$1.val$container.endViewTransition(this.this$1.val$viewToAnimate);
                           this.this$1.val$animationInfo.completeSpecialEffect();
                        }
                     });
                  }

                  public void onAnimationRepeat(Animation var1) {
                  }

                  public void onAnimationStart(Animation var1) {
                  }
               });
               var17.startAnimation(var21);
            }

            var14.getSignal().setOnCancelListener(new CancellationSignal.OnCancelListener(this, var17, var8, var14) {
               final DefaultSpecialEffectsController this$0;
               final AnimationInfo val$animationInfo;
               final ViewGroup val$container;
               final View val$viewToAnimate;

               {
                  this.this$0 = var1;
                  this.val$viewToAnimate = var2;
                  this.val$container = var3;
                  this.val$animationInfo = var4;
               }

               public void onCancel() {
                  this.val$viewToAnimate.clearAnimation();
                  this.val$container.endViewTransition(this.val$viewToAnimate);
                  this.val$animationInfo.completeSpecialEffect();
               }
            });
         }
      }

   }

   private Map<SpecialEffectsController.Operation, Boolean> startTransitions(List<TransitionInfo> var1, List<SpecialEffectsController.Operation> var2, boolean var3, SpecialEffectsController.Operation var4, SpecialEffectsController.Operation var5) {
      DefaultSpecialEffectsController var11 = this;
      SpecialEffectsController.Operation var12 = var4;
      SpecialEffectsController.Operation var13 = var5;
      HashMap var15 = new HashMap();
      Iterator var14 = var1.iterator();
      FragmentTransitionImpl var9 = null;

      while(var14.hasNext()) {
         TransitionInfo var16 = (TransitionInfo)var14.next();
         if (!var16.isVisibilityUnchanged()) {
            FragmentTransitionImpl var10 = var16.getHandlingImpl();
            if (var9 == null) {
               var9 = var10;
            } else if (var10 != null && var9 != var10) {
               StringBuilder var28 = new StringBuilder();
               var28.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
               var28.append(var16.getOperation().getFragment());
               var28.append(" returned Transition ");
               var28.append(var16.getTransition());
               var28.append(" which uses a different Transition  type than other Fragments.");
               throw new IllegalArgumentException(var28.toString());
            }
         }
      }

      if (var9 == null) {
         Iterator var31 = var1.iterator();

         while(var31.hasNext()) {
            TransitionInfo var33 = (TransitionInfo)var31.next();
            var15.put(var33.getOperation(), false);
            var33.completeSpecialEffect();
         }

         return var15;
      } else {
         View var21 = new View(this.getContainer().getContext());
         Rect var20 = new Rect();
         ArrayList var49 = new ArrayList();
         ArrayList var55 = new ArrayList();
         ArrayMap var19 = new ArrayMap();
         Iterator var22 = var1.iterator();
         Object var17 = null;
         View var41 = null;
         boolean var6 = false;
         FragmentTransitionImpl var18 = var9;

         ArrayList var23;
         View var40;
         for(var40 = var21; var22.hasNext(); var15 = var15) {
            TransitionInfo var63 = (TransitionInfo)var22.next();
            if (var63.hasSharedElementTransition() && var12 != null && var13 != null) {
               Object var65 = var18.wrapTransitionInSet(var18.cloneTransition(var63.getSharedElementTransition()));
               ArrayList var46 = var5.getFragment().getSharedElementSourceNames();
               ArrayList var59 = var4.getFragment().getSharedElementSourceNames();
               ArrayList var47 = var4.getFragment().getSharedElementTargetNames();

               int var7;
               int var8;
               for(var7 = 0; var7 < var47.size(); ++var7) {
                  var8 = var46.indexOf(var47.get(var7));
                  if (var8 != -1) {
                     var46.set(var8, var59.get(var7));
                  }
               }

               var23 = var5.getFragment().getSharedElementTargetNames();
               SharedElementCallback var48;
               SharedElementCallback var60;
               if (!var3) {
                  var60 = var4.getFragment().getExitTransitionCallback();
                  var48 = var5.getFragment().getEnterTransitionCallback();
               } else {
                  var60 = var4.getFragment().getEnterTransitionCallback();
                  var48 = var5.getFragment().getExitTransitionCallback();
               }

               var7 = var46.size();

               for(var8 = 0; var8 < var7; ++var8) {
                  var19.put((String)var46.get(var8), (String)var23.get(var8));
               }

               ArrayMap var24 = new ArrayMap();
               var11.findNamedViews(var24, var4.getFragment().mView);
               var24.retainAll(var46);
               String var25;
               if (var60 != null) {
                  var60.onMapSharedElements(var46, var24);

                  for(var7 = var46.size() - 1; var7 >= 0; --var7) {
                     var25 = (String)var46.get(var7);
                     View var61 = (View)var24.get(var25);
                     if (var61 == null) {
                        var19.remove(var25);
                     } else if (!var25.equals(ViewCompat.getTransitionName(var61))) {
                        var25 = (String)var19.remove(var25);
                        var19.put(ViewCompat.getTransitionName(var61), var25);
                     }
                  }
               } else {
                  var19.retainAll(var24.keySet());
               }

               ArrayMap var62 = new ArrayMap();
               var11.findNamedViews(var62, var5.getFragment().mView);
               var62.retainAll(var23);
               var62.retainAll(var19.values());
               if (var48 != null) {
                  var48.onMapSharedElements(var23, var62);

                  for(var7 = var23.size() - 1; var7 >= 0; --var7) {
                     var25 = (String)var23.get(var7);
                     View var51 = (View)var62.get(var25);
                     if (var51 == null) {
                        String var53 = FragmentTransition.findKeyForValue(var19, var25);
                        if (var53 != null) {
                           var19.remove(var53);
                        }
                     } else if (!var25.equals(ViewCompat.getTransitionName(var51))) {
                        var25 = FragmentTransition.findKeyForValue(var19, var25);
                        if (var25 != null) {
                           var19.put(var25, ViewCompat.getTransitionName(var51));
                        }
                     }
                  }
               } else {
                  FragmentTransition.retainValues(var19, var62);
               }

               var11.retainMatchingViews(var24, var19.keySet());
               var11.retainMatchingViews(var62, var19.values());
               if (var19.isEmpty()) {
                  var49.clear();
                  var55.clear();
                  var17 = null;
                  var12 = var5;
                  var13 = var4;
               } else {
                  FragmentTransition.callSharedElementStartEnd(var5.getFragment(), var4.getFragment(), var3, var24, true);
                  ViewGroup var44 = this.getContainer();
                  OneShotPreDrawListener.add(var44, new Runnable(this, var5, var4, var3, var62) {
                     final DefaultSpecialEffectsController this$0;
                     final SpecialEffectsController.Operation val$firstOut;
                     final boolean val$isPop;
                     final SpecialEffectsController.Operation val$lastIn;
                     final ArrayMap val$lastInViews;

                     {
                        this.this$0 = var1;
                        this.val$lastIn = var2;
                        this.val$firstOut = var3;
                        this.val$isPop = var4;
                        this.val$lastInViews = var5;
                     }

                     public void run() {
                        FragmentTransition.callSharedElementStartEnd(this.val$lastIn.getFragment(), this.val$firstOut.getFragment(), this.val$isPop, this.val$lastInViews, false);
                     }
                  });
                  var49.addAll(var24.values());
                  if (!var46.isEmpty()) {
                     var41 = (View)var24.get((String)var46.get(0));
                     var18.setEpicenter(var65, var41);
                  }

                  var55.addAll(var62.values());
                  if (!var23.isEmpty()) {
                     View var45 = (View)var62.get((String)var23.get(0));
                     if (var45 != null) {
                        OneShotPreDrawListener.add(this.getContainer(), new Runnable(this, var18, var45, var20) {
                           final DefaultSpecialEffectsController this$0;
                           final FragmentTransitionImpl val$impl;
                           final Rect val$lastInEpicenterRect;
                           final View val$lastInEpicenterView;

                           {
                              this.this$0 = var1;
                              this.val$impl = var2;
                              this.val$lastInEpicenterView = var3;
                              this.val$lastInEpicenterRect = var4;
                           }

                           public void run() {
                              this.val$impl.getBoundsOnScreen(this.val$lastInEpicenterView, this.val$lastInEpicenterRect);
                           }
                        });
                        var6 = true;
                     }
                  }

                  var11 = this;
                  var18.setSharedElementTargets(var65, var40, var49);
                  var18.scheduleRemoveTargets(var65, (Object)null, (ArrayList)null, (Object)null, (ArrayList)null, var65, var55);
                  var13 = var4;
                  var15.put(var4, true);
                  var12 = var5;
                  var15.put(var5, true);
                  var17 = var65;
               }
            } else {
               SpecialEffectsController.Operation var64 = var13;
               var13 = var12;
               var12 = var64;
            }

            SpecialEffectsController.Operation var52 = var12;
            var12 = var13;
            var13 = var52;
         }

         var3 = false;
         View var54 = var40;
         ArrayList var71 = new ArrayList();
         Iterator var68 = var1.iterator();
         var9 = null;
         var23 = null;
         View var57 = var41;
         HashMap var50 = var15;
         Object var38 = var23;
         Object var35 = var9;
         ArrayList var42 = var55;
         ArrayList var43 = var49;

         while(true) {
            while(var68.hasNext()) {
               TransitionInfo var69 = (TransitionInfo)var68.next();
               if (var69.isVisibilityUnchanged()) {
                  var50.put(var69.getOperation(), var3);
                  var69.completeSpecialEffect();
               } else {
                  Object var72 = var18.cloneTransition(var69.getTransition());
                  SpecialEffectsController.Operation var70 = var69.getOperation();
                  boolean var39;
                  if (var17 == null || var70 != var12 && var70 != var13) {
                     var39 = false;
                  } else {
                     var39 = true;
                  }

                  if (var72 == null) {
                     if (!var39) {
                        var50.put(var70, var3);
                        var69.completeSpecialEffect();
                     }
                  } else {
                     ArrayList var26 = new ArrayList();
                     var11.captureTransitioningViews(var26, var70.getFragment().mView);
                     if (var39) {
                        if (var70 == var12) {
                           var26.removeAll(var43);
                        } else {
                           var26.removeAll(var42);
                        }
                     }

                     if (var26.isEmpty()) {
                        var18.addTarget(var72, var54);
                     } else {
                        var18.addTargets(var72, var26);
                        var18.scheduleRemoveTargets(var72, var72, var26, (Object)null, (ArrayList)null, (Object)null, (ArrayList)null);
                        if (var70.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                           var2.remove(var70);
                           ArrayList var27 = new ArrayList(var26);
                           var27.remove(var70.getFragment().mView);
                           var18.scheduleHideFragmentView(var72, var70.getFragment().mView, var27);
                           OneShotPreDrawListener.add(this.getContainer(), new Runnable(var11, var26) {
                              final DefaultSpecialEffectsController this$0;
                              final ArrayList val$transitioningViews;

                              {
                                 this.this$0 = var1;
                                 this.val$transitioningViews = var2;
                              }

                              public void run() {
                                 FragmentTransition.setViewVisibility(this.val$transitioningViews, 4);
                              }
                           });
                        }
                     }

                     if (var70.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                        var71.addAll(var26);
                        if (var6) {
                           var18.setEpicenter(var72, var20);
                        }
                     } else {
                        var18.setEpicenter(var72, var57);
                     }

                     var50.put(var70, true);
                     if (var69.isOverlapAllowed()) {
                        var38 = var18.mergeTransitionsTogether(var38, var72, (Object)null);
                     } else {
                        var35 = var18.mergeTransitionsTogether(var35, var72, (Object)null);
                     }
                  }

                  var3 = false;
               }
            }

            Object var32 = var18.mergeTransitionsInSequence(var38, var35, var17);
            Iterator var37 = var1.iterator();

            while(true) {
               TransitionInfo var29;
               Object var56;
               do {
                  do {
                     if (!var37.hasNext()) {
                        if (!ViewCompat.isLaidOut(this.getContainer())) {
                           return var50;
                        }

                        FragmentTransition.setViewVisibility(var71, 4);
                        ArrayList var30 = var18.prepareSetNameOverridesReordered(var42);
                        var18.beginDelayedTransition(this.getContainer(), var32);
                        var18.setNameOverridesReordered(this.getContainer(), var43, var42, var30, var19);
                        FragmentTransition.setViewVisibility(var71, 0);
                        var18.swapSharedElementTargets(var17, var43, var42);
                        return var50;
                     }

                     var29 = (TransitionInfo)var37.next();
                  } while(var29.isVisibilityUnchanged());

                  var56 = var29.getTransition();
                  var5 = var29.getOperation();
                  if (var17 == null || var5 != var12 && var5 != var13) {
                     var6 = false;
                  } else {
                     var6 = true;
                  }
               } while(var56 == null && !var6);

               if (!ViewCompat.isLaidOut(this.getContainer())) {
                  if (FragmentManager.isLoggingEnabled(2)) {
                     StringBuilder var58 = new StringBuilder();
                     var58.append("SpecialEffectsController: Container ");
                     var58.append(this.getContainer());
                     var58.append(" has not been laid out. Completing operation ");
                     var58.append(var5);
                     Log.v("FragmentManager", var58.toString());
                  }

                  var29.completeSpecialEffect();
               } else {
                  var18.setListenerForTransitionEnd(var29.getOperation().getFragment(), var32, var29.getSignal(), new Runnable(var11, var29) {
                     final DefaultSpecialEffectsController this$0;
                     final TransitionInfo val$transitionInfo;

                     {
                        this.this$0 = var1;
                        this.val$transitionInfo = var2;
                     }

                     public void run() {
                        this.val$transitionInfo.completeSpecialEffect();
                     }
                  });
               }
            }
         }
      }
   }

   void applyContainerChanges(SpecialEffectsController.Operation var1) {
      View var2 = var1.getFragment().mView;
      var1.getFinalState().applyState(var2);
   }

   void captureTransitioningViews(ArrayList<View> var1, View var2) {
      if (var2 instanceof ViewGroup) {
         ViewGroup var5 = (ViewGroup)var2;
         if (ViewGroupCompat.isTransitionGroup(var5)) {
            if (!var1.contains(var2)) {
               var1.add(var5);
            }
         } else {
            int var4 = var5.getChildCount();

            for(int var3 = 0; var3 < var4; ++var3) {
               var2 = var5.getChildAt(var3);
               if (var2.getVisibility() == 0) {
                  this.captureTransitioningViews(var1, var2);
               }
            }
         }
      } else if (!var1.contains(var2)) {
         var1.add(var2);
      }

   }

   void executeOperations(List<SpecialEffectsController.Operation> var1, boolean var2) {
      Iterator var8 = var1.iterator();
      SpecialEffectsController.Operation var6 = null;
      SpecialEffectsController.Operation var5 = null;

      while(true) {
         while(var8.hasNext()) {
            SpecialEffectsController.Operation var7 = (SpecialEffectsController.Operation)var8.next();
            SpecialEffectsController.Operation.State var9 = SpecialEffectsController.Operation.State.from(var7.getFragment().mView);
            int var3 = null.$SwitchMap$androidx$fragment$app$SpecialEffectsController$Operation$State[var7.getFinalState().ordinal()];
            if (var3 != 1 && var3 != 2 && var3 != 3) {
               if (var3 == 4 && var9 != SpecialEffectsController.Operation.State.VISIBLE) {
                  var5 = var7;
               }
            } else if (var9 == SpecialEffectsController.Operation.State.VISIBLE && var6 == null) {
               var6 = var7;
            }
         }

         ArrayList var16 = new ArrayList();
         ArrayList var17 = new ArrayList();
         ArrayList var15 = new ArrayList(var1);
         Iterator var10 = var1.iterator();

         while(var10.hasNext()) {
            boolean var4;
            CancellationSignal var11;
            SpecialEffectsController.Operation var12;
            label43: {
               var12 = (SpecialEffectsController.Operation)var10.next();
               var11 = new CancellationSignal();
               var12.markStartedSpecialEffect(var11);
               var16.add(new AnimationInfo(var12, var11, var2));
               var11 = new CancellationSignal();
               var12.markStartedSpecialEffect(var11);
               var4 = false;
               if (var2) {
                  if (var12 != var6) {
                     break label43;
                  }
               } else if (var12 != var5) {
                  break label43;
               }

               var4 = true;
            }

            var17.add(new TransitionInfo(var12, var11, var2, var4));
            var12.addCompletionListener(new Runnable(this, var15, var12) {
               final DefaultSpecialEffectsController this$0;
               final List val$awaitingContainerChanges;
               final SpecialEffectsController.Operation val$operation;

               {
                  this.this$0 = var1;
                  this.val$awaitingContainerChanges = var2;
                  this.val$operation = var3;
               }

               public void run() {
                  if (this.val$awaitingContainerChanges.contains(this.val$operation)) {
                     this.val$awaitingContainerChanges.remove(this.val$operation);
                     this.this$0.applyContainerChanges(this.val$operation);
                  }

               }
            });
         }

         Map var13 = this.startTransitions(var17, var15, var2, var6, var5);
         this.startAnimations(var16, var15, var13.containsValue(true), var13);
         Iterator var14 = var15.iterator();

         while(var14.hasNext()) {
            this.applyContainerChanges((SpecialEffectsController.Operation)var14.next());
         }

         var15.clear();
         return;
      }
   }

   void findNamedViews(Map<String, View> var1, View var2) {
      String var5 = ViewCompat.getTransitionName(var2);
      if (var5 != null) {
         var1.put(var5, var2);
      }

      if (var2 instanceof ViewGroup) {
         ViewGroup var7 = (ViewGroup)var2;
         int var4 = var7.getChildCount();

         for(int var3 = 0; var3 < var4; ++var3) {
            View var6 = var7.getChildAt(var3);
            if (var6.getVisibility() == 0) {
               this.findNamedViews(var1, var6);
            }
         }
      }

   }

   void retainMatchingViews(ArrayMap<String, View> var1, Collection<String> var2) {
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         if (!var2.contains(ViewCompat.getTransitionName((View)((Map.Entry)var3.next()).getValue()))) {
            var3.remove();
         }
      }

   }

   private static class AnimationInfo extends SpecialEffectsInfo {
      private FragmentAnim.AnimationOrAnimator mAnimation;
      private boolean mIsPop;
      private boolean mLoadedAnim = false;

      AnimationInfo(SpecialEffectsController.Operation var1, CancellationSignal var2, boolean var3) {
         super(var1, var2);
         this.mIsPop = var3;
      }

      FragmentAnim.AnimationOrAnimator getAnimation(Context var1) {
         if (this.mLoadedAnim) {
            return this.mAnimation;
         } else {
            Fragment var3 = this.getOperation().getFragment();
            boolean var2;
            if (this.getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
               var2 = true;
            } else {
               var2 = false;
            }

            FragmentAnim.AnimationOrAnimator var4 = FragmentAnim.loadAnimation(var1, var3, var2, this.mIsPop);
            this.mAnimation = var4;
            this.mLoadedAnim = true;
            return var4;
         }
      }
   }

   private static class SpecialEffectsInfo {
      private final SpecialEffectsController.Operation mOperation;
      private final CancellationSignal mSignal;

      SpecialEffectsInfo(SpecialEffectsController.Operation var1, CancellationSignal var2) {
         this.mOperation = var1;
         this.mSignal = var2;
      }

      void completeSpecialEffect() {
         this.mOperation.completeSpecialEffect(this.mSignal);
      }

      SpecialEffectsController.Operation getOperation() {
         return this.mOperation;
      }

      CancellationSignal getSignal() {
         return this.mSignal;
      }

      boolean isVisibilityUnchanged() {
         SpecialEffectsController.Operation.State var2 = SpecialEffectsController.Operation.State.from(this.mOperation.getFragment().mView);
         SpecialEffectsController.Operation.State var3 = this.mOperation.getFinalState();
         boolean var1;
         if (var2 == var3 || var2 != SpecialEffectsController.Operation.State.VISIBLE && var3 != SpecialEffectsController.Operation.State.VISIBLE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private static class TransitionInfo extends SpecialEffectsInfo {
      private final boolean mOverlapAllowed;
      private final Object mSharedElementTransition;
      private final Object mTransition;

      TransitionInfo(SpecialEffectsController.Operation var1, CancellationSignal var2, boolean var3, boolean var4) {
         super(var1, var2);
         Object var6;
         if (var1.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
            if (var3) {
               var6 = var1.getFragment().getReenterTransition();
            } else {
               var6 = var1.getFragment().getEnterTransition();
            }

            this.mTransition = var6;
            boolean var5;
            if (var3) {
               var5 = var1.getFragment().getAllowReturnTransitionOverlap();
            } else {
               var5 = var1.getFragment().getAllowEnterTransitionOverlap();
            }

            this.mOverlapAllowed = var5;
         } else {
            if (var3) {
               var6 = var1.getFragment().getReturnTransition();
            } else {
               var6 = var1.getFragment().getExitTransition();
            }

            this.mTransition = var6;
            this.mOverlapAllowed = true;
         }

         if (var4) {
            if (var3) {
               this.mSharedElementTransition = var1.getFragment().getSharedElementReturnTransition();
            } else {
               this.mSharedElementTransition = var1.getFragment().getSharedElementEnterTransition();
            }
         } else {
            this.mSharedElementTransition = null;
         }

      }

      private FragmentTransitionImpl getHandlingImpl(Object var1) {
         if (var1 == null) {
            return null;
         } else if (FragmentTransition.PLATFORM_IMPL != null && FragmentTransition.PLATFORM_IMPL.canHandle(var1)) {
            return FragmentTransition.PLATFORM_IMPL;
         } else if (FragmentTransition.SUPPORT_IMPL != null && FragmentTransition.SUPPORT_IMPL.canHandle(var1)) {
            return FragmentTransition.SUPPORT_IMPL;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Transition ");
            var2.append(var1);
            var2.append(" for fragment ");
            var2.append(this.getOperation().getFragment());
            var2.append(" is not a valid framework Transition or AndroidX Transition");
            throw new IllegalArgumentException(var2.toString());
         }
      }

      FragmentTransitionImpl getHandlingImpl() {
         FragmentTransitionImpl var2 = this.getHandlingImpl(this.mTransition);
         FragmentTransitionImpl var1 = this.getHandlingImpl(this.mSharedElementTransition);
         if (var2 != null && var1 != null && var2 != var1) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Mixing framework transitions and AndroidX transitions is not allowed. Fragment ");
            var3.append(this.getOperation().getFragment());
            var3.append(" returned Transition ");
            var3.append(this.mTransition);
            var3.append(" which uses a different Transition  type than its shared element transition ");
            var3.append(this.mSharedElementTransition);
            throw new IllegalArgumentException(var3.toString());
         } else {
            if (var2 != null) {
               var1 = var2;
            }

            return var1;
         }
      }

      public Object getSharedElementTransition() {
         return this.mSharedElementTransition;
      }

      Object getTransition() {
         return this.mTransition;
      }

      public boolean hasSharedElementTransition() {
         boolean var1;
         if (this.mSharedElementTransition != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean isOverlapAllowed() {
         return this.mOverlapAllowed;
      }
   }
}
