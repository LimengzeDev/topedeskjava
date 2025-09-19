package com.noober.background.drawable;

import android.content.res.TypedArray;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import com.noober.background.R;

public class AnimationDrawableCreator implements ICreateDrawable {
   private TypedArray animationTa;
   private AnimationDrawable drawable = new AnimationDrawable();
   private int duration = 0;

   public AnimationDrawableCreator(TypedArray var1) {
      this.animationTa = var1;
   }

   private void addFrame(int var1, int var2) {
      if (this.animationTa.hasValue(var1)) {
         Drawable var3 = this.animationTa.getDrawable(var1);
         if (var3 != null) {
            if (this.animationTa.hasValue(var2)) {
               this.drawable.addFrame(var3, this.animationTa.getInt(var2, 0));
            } else {
               this.drawable.addFrame(var3, this.duration);
            }
         }
      }

   }

   public Drawable create() throws Exception {
      for(int var1 = 0; var1 < this.animationTa.getIndexCount(); ++var1) {
         int var2 = this.animationTa.getIndex(var1);
         if (var2 == R.styleable.bl_anim_bl_duration) {
            this.duration = this.animationTa.getInt(var2, 0);
         } else if (var2 == R.styleable.bl_anim_bl_oneshot) {
            this.drawable.setOneShot(this.animationTa.getBoolean(var2, false));
         }
      }

      if (this.animationTa.hasValue(R.styleable.bl_anim_bl_frame_drawable_item0)) {
         Drawable var3 = this.animationTa.getDrawable(R.styleable.bl_anim_bl_frame_drawable_item0);
         if (var3 != null) {
            if (this.animationTa.hasValue(R.styleable.bl_anim_bl_duration_item0)) {
               this.drawable.addFrame(var3, this.animationTa.getInt(R.styleable.bl_anim_bl_duration_item0, 0));
            } else {
               this.drawable.addFrame(var3, this.duration);
            }
         }
      }

      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item0, R.styleable.bl_anim_bl_duration_item0);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item1, R.styleable.bl_anim_bl_duration_item1);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item2, R.styleable.bl_anim_bl_duration_item2);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item3, R.styleable.bl_anim_bl_duration_item3);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item4, R.styleable.bl_anim_bl_duration_item4);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item5, R.styleable.bl_anim_bl_duration_item5);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item6, R.styleable.bl_anim_bl_duration_item6);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item7, R.styleable.bl_anim_bl_duration_item7);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item8, R.styleable.bl_anim_bl_duration_item8);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item9, R.styleable.bl_anim_bl_duration_item9);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item10, R.styleable.bl_anim_bl_duration_item10);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item11, R.styleable.bl_anim_bl_duration_item11);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item12, R.styleable.bl_anim_bl_duration_item12);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item13, R.styleable.bl_anim_bl_duration_item13);
      this.addFrame(R.styleable.bl_anim_bl_frame_drawable_item14, R.styleable.bl_anim_bl_duration_item14);
      return this.drawable;
   }
}
